package com.prompilo.app

import android.app.Activity
import android.content.Context
import android.os.Handler
import android.os.Looper
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.android.billingclient.api.AcknowledgePurchaseParams
import com.android.billingclient.api.BillingClient
import com.android.billingclient.api.BillingClientStateListener
import com.android.billingclient.api.BillingFlowParams
import com.android.billingclient.api.BillingResult
import com.android.billingclient.api.PendingPurchasesParams
import com.android.billingclient.api.ProductDetails
import com.android.billingclient.api.Purchase
import com.android.billingclient.api.QueryProductDetailsParams
import com.android.billingclient.api.QueryPurchasesParams
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.rewarded.RewardedAd
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback

internal const val YEARLY_PRODUCT_ID = "pro_yearly"
internal const val MONTHLY_PRODUCT_ID = "pro_monthly"
internal const val LIFETIME_PRODUCT_ID = "pro_lifetime"
private const val REWARDED_AD_UNIT_ID = "ca-app-pub-3940256099942544/5224354917"
private const val AD_WAIT_TIMEOUT_MS = 8_000L

/** Where the Pro plans stand, so the screen can always show something meaningful. */
internal enum class PlansState { LOADING, READY, UNAVAILABLE }

/** Why a rewarded ad did not give a reward. */
internal enum class AdFailure { NOT_READY, CLOSED_EARLY }

internal fun adFailureMessage(failure: AdFailure): String = when (failure) {
    AdFailure.NOT_READY -> "The ad could not be loaded right now. Check your internet connection and try again in a moment."
    AdFailure.CLOSED_EARLY -> "The ad was closed before it finished, so no recording was added. Watch the full ad to earn one."
}

/** The base plan offer (no promotional offer id) is what the price on screen refers to. */
internal fun basePlanOffer(details: ProductDetails): ProductDetails.SubscriptionOfferDetails? =
    details.subscriptionOfferDetails?.let { offers -> offers.firstOrNull { it.offerId == null } ?: offers.firstOrNull() }

/** Play Store products supply the localized prices; product IDs must exist and be active in Play Console. */
internal class PlayBillingManager(private val activity: Activity) {
    var products by mutableStateOf<Map<String, ProductDetails>>(emptyMap())
        private set
    var plansState by mutableStateOf(PlansState.LOADING)
        private set
    var isPro by mutableStateOf(false)
        private set
    var notice by mutableStateOf<String?>(null)
        private set

    private var connecting = false
    private var closed = false

    fun dismissNotice() { notice = null }

    private val client: BillingClient = BillingClient.newBuilder(activity)
        .setListener { result, purchases ->
            when (result.responseCode) {
                BillingClient.BillingResponseCode.OK -> if (!purchases.isNullOrEmpty()) {
                    processPurchases(purchases)
                    notice = if (purchases.any { it.purchaseState == Purchase.PurchaseState.PENDING })
                        "Your purchase is pending. Pro unlocks after Google Play confirms payment."
                    else "Prompilo Pro is ready. Ads are now disabled."
                }
                BillingClient.BillingResponseCode.USER_CANCELED -> Unit
                BillingClient.BillingResponseCode.ITEM_ALREADY_OWNED -> restore()
                else -> notice = "Google Play couldn’t complete the purchase. Please try again."
            }
        }
        .enablePendingPurchases(PendingPurchasesParams.newBuilder().enableOneTimeProducts().build())
        .build()

    init { connect() }

    /** Re-checks plans and purchases; used by the "Try again" buttons. */
    fun refresh() {
        if (client.isReady) {
            if (products.isEmpty()) plansState = PlansState.LOADING
            queryProducts()
            restore(silent = true)
        } else connect()
    }

    private fun connect() {
        if (closed || connecting) return
        if (client.isReady) { onConnected(); return }
        connecting = true
        if (products.isEmpty()) plansState = PlansState.LOADING
        try {
            client.startConnection(object : BillingClientStateListener {
                override fun onBillingSetupFinished(result: BillingResult) {
                    connecting = false
                    if (closed) return
                    // No popup here: a failure is shown on the Pro screen, never as a surprise dialog at launch.
                    if (result.responseCode == BillingClient.BillingResponseCode.OK) onConnected()
                    else plansState = PlansState.UNAVAILABLE
                }
                override fun onBillingServiceDisconnected() { connecting = false }
            })
        } catch (_: Exception) {
            connecting = false
            plansState = PlansState.UNAVAILABLE
        }
    }

    private fun onConnected() {
        queryProducts()
        restore(silent = true)
    }

    private fun queryProducts() {
        val params = QueryProductDetailsParams.newBuilder().setProductList(listOf(
            QueryProductDetailsParams.Product.newBuilder().setProductId(YEARLY_PRODUCT_ID).setProductType(BillingClient.ProductType.SUBS).build(),
            QueryProductDetailsParams.Product.newBuilder().setProductId(MONTHLY_PRODUCT_ID).setProductType(BillingClient.ProductType.SUBS).build(),
            QueryProductDetailsParams.Product.newBuilder().setProductId(LIFETIME_PRODUCT_ID).setProductType(BillingClient.ProductType.INAPP).build()
        )).build()
        try {
            client.queryProductDetailsAsync(params) { result, response ->
                if (result.responseCode == BillingClient.BillingResponseCode.OK) {
                    val loaded = response.productDetailsList.associateBy { it.productId }
                    products = loaded
                    plansState = if (loaded.isEmpty()) PlansState.UNAVAILABLE else PlansState.READY
                } else if (products.isEmpty()) plansState = PlansState.UNAVAILABLE
            }
        } catch (_: Exception) {
            if (products.isEmpty()) plansState = PlansState.UNAVAILABLE
        }
    }

    fun buy(productId: String) {
        if (!client.isReady) { connect(); notice = "Connecting to Google Play. Please try again in a moment."; return }
        val details = products[productId]
        if (details == null) {
            notice = "This plan isn’t available right now. Please choose another plan or try again later."
            queryProducts()
            return
        }
        val paramsBuilder = BillingFlowParams.ProductDetailsParams.newBuilder().setProductDetails(details)
        if (productId != LIFETIME_PRODUCT_ID) {
            val offerToken = basePlanOffer(details)?.offerToken
            if (offerToken == null) { notice = "This plan isn’t available right now. Please try again later."; return }
            paramsBuilder.setOfferToken(offerToken)
        }
        try {
            val flow = BillingFlowParams.newBuilder().setProductDetailsParamsList(listOf(paramsBuilder.build())).build()
            val result = client.launchBillingFlow(activity, flow)
            if (result.responseCode != BillingClient.BillingResponseCode.OK && result.responseCode != BillingClient.BillingResponseCode.USER_CANCELED) {
                notice = "Google Play couldn’t open the purchase screen. Please try again."
            }
        } catch (_: Exception) {
            notice = "Google Play couldn’t open the purchase screen. Please try again."
        }
    }

    fun restore(silent: Boolean = false) {
        if (!client.isReady) { connect(); if (!silent) notice = "Connecting to Google Play to restore purchases. Please try again in a moment."; return }
        var remaining = 2
        var found = false
        var failed = false
        fun completeIfReady() {
            remaining--
            if (remaining > 0) return
            if (!failed) isPro = found
            if (!silent) notice = when {
                found -> "Your Prompilo Pro purchase has been restored."
                failed -> "Google Play couldn’t check your purchases right now. Please try again."
                else -> "No active Prompilo Pro purchase was found for this Google Play account."
            }
        }
        listOf(BillingClient.ProductType.SUBS, BillingClient.ProductType.INAPP).forEach { type ->
            try {
                client.queryPurchasesAsync(QueryPurchasesParams.newBuilder().setProductType(type).build()) { result, purchases ->
                    if (result.responseCode == BillingClient.BillingResponseCode.OK) {
                        if (purchases.any { purchase -> purchase.purchaseState == Purchase.PurchaseState.PURCHASED && purchase.products.any(::isProProduct) }) found = true
                        processPurchases(purchases)
                    } else failed = true
                    completeIfReady()
                }
            } catch (_: Exception) {
                failed = true
                completeIfReady()
            }
        }
    }

    private fun processPurchases(purchases: List<Purchase>) {
        val purchased = purchases.filter { it.purchaseState == Purchase.PurchaseState.PURCHASED }
        if (purchased.isNotEmpty()) isPro = purchased.any { purchase -> purchase.products.any(::isProProduct) } || isPro
        purchased.filter { !it.isAcknowledged }.forEach { purchase ->
            try {
                client.acknowledgePurchase(AcknowledgePurchaseParams.newBuilder().setPurchaseToken(purchase.purchaseToken).build()) { }
            } catch (_: Exception) { /* retried on the next restore */ }
        }
    }

    private fun isProProduct(id: String) = id == YEARLY_PRODUCT_ID || id == MONTHLY_PRODUCT_ID || id == LIFETIME_PRODUCT_ID

    fun close() {
        closed = true
        try { if (client.isReady) client.endConnection() } catch (_: Exception) { }
    }
}

internal class RewardedAdManager(private val context: Context) {
    private class PendingShow(val activity: Activity, val onReward: () -> Unit, val onFailure: (AdFailure) -> Unit)

    private var cachedAd: RewardedAd? = null
    private var loading = false
    private var pending: PendingShow? = null
    private val handler = Handler(Looper.getMainLooper())
    private val timeout = Runnable { failPending() }

    /** True while the user has tapped "watch ad" and we are waiting for the ad to load. The UI shows "Loading ad…". */
    var waitingForAd by mutableStateOf(false)
        private set

    fun preload() {
        if (loading || cachedAd != null) return
        loading = true
        try {
            RewardedAd.load(context, REWARDED_AD_UNIT_ID, AdRequest.Builder().build(), object : RewardedAdLoadCallback() {
                override fun onAdLoaded(ad: RewardedAd) {
                    cachedAd = ad
                    loading = false
                    val waiting = pending
                    if (waiting != null) {
                        clearPending()
                        cachedAd = null
                        present(waiting.activity, ad, waiting.onReward, waiting.onFailure)
                    }
                }
                override fun onAdFailedToLoad(error: LoadAdError) {
                    cachedAd = null
                    loading = false
                    failPending()
                }
            })
        } catch (_: Exception) {
            loading = false
            failPending()
        }
    }

    fun show(activity: Activity, onReward: () -> Unit, onFailure: (AdFailure) -> Unit) {
        if (pending != null) return // already waiting for an ad; the button is disabled meanwhile
        val ad = cachedAd
        if (ad != null) {
            cachedAd = null
            present(activity, ad, onReward, onFailure)
            return
        }
        // Never wait forever: after the timeout the user gets a clear message and can retry.
        pending = PendingShow(activity, onReward, onFailure)
        waitingForAd = true
        handler.postDelayed(timeout, AD_WAIT_TIMEOUT_MS)
        preload()
    }

    private fun clearPending() {
        pending = null
        waitingForAd = false
        handler.removeCallbacks(timeout)
    }

    private fun failPending() {
        val waiting = pending ?: return
        clearPending()
        waiting.onFailure(AdFailure.NOT_READY)
    }

    private fun present(activity: Activity, ad: RewardedAd, onReward: () -> Unit, onFailure: (AdFailure) -> Unit) {
        if (activity.isFinishing || activity.isDestroyed) { cachedAd = ad; return }
        var earned = false
        ad.fullScreenContentCallback = object : FullScreenContentCallback() {
            // The reward is applied only AFTER the ad closes, when the app (and the camera) is active again.
            override fun onAdDismissedFullScreenContent() {
                preload()
                if (earned) onReward() else onFailure(AdFailure.CLOSED_EARLY)
            }
            override fun onAdFailedToShowFullScreenContent(error: AdError) {
                preload()
                onFailure(AdFailure.NOT_READY)
            }
        }
        try {
            ad.show(activity) { earned = true }
        } catch (_: Exception) {
            preload()
            onFailure(AdFailure.NOT_READY)
        }
    }
}
