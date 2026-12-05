package com.prompilo.app;

@kotlin.Metadata(mv = {2, 2, 0}, k = 2, xi = 48, d1 = {"\u0000$\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\tH\u0000\u001a\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0080T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2 = {"YEARLY_PRODUCT_ID", "", "MONTHLY_PRODUCT_ID", "LIFETIME_PRODUCT_ID", "REWARDED_AD_UNIT_ID", "AD_WAIT_TIMEOUT_MS", "", "adFailureMessage", "failure", "Lcom/prompilo/app/AdFailure;", "basePlanOffer", "Lcom/android/billingclient/api/ProductDetails$SubscriptionOfferDetails;", "details", "Lcom/android/billingclient/api/ProductDetails;", "app_debug"})
public final class MonetizationKt {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String YEARLY_PRODUCT_ID = "pro_yearly";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String MONTHLY_PRODUCT_ID = "pro_monthly";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String LIFETIME_PRODUCT_ID = "pro_lifetime";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String REWARDED_AD_UNIT_ID = "ca-app-pub-3940256099942544/5224354917";
    private static final long AD_WAIT_TIMEOUT_MS = 8000L;
    
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String adFailureMessage(@org.jetbrains.annotations.NotNull()
    com.prompilo.app.AdFailure failure) {
        return null;
    }
    
    /**
     * The base plan offer (no promotional offer id) is what the price on screen refers to.
     */
    @org.jetbrains.annotations.Nullable()
    public static final com.android.billingclient.api.ProductDetails.SubscriptionOfferDetails basePlanOffer(@org.jetbrains.annotations.NotNull()
    com.android.billingclient.api.ProductDetails details) {
        return null;
    }
}