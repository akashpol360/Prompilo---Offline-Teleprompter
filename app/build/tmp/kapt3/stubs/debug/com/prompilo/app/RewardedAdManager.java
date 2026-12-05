package com.prompilo.app;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0018\u001a\u00020\u0019J0\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00190\u001e2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00190 J\b\u0010\"\u001a\u00020\u0019H\u0002J\b\u0010#\u001a\u00020\u0019H\u0002J:\u0010$\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\u00072\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00190\u001e2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00190 H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R+\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t8F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015\u00a8\u0006\'"}, d2 = {"Lcom/prompilo/app/RewardedAdManager;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "cachedAd", "Lcom/google/android/gms/ads/rewarded/RewardedAd;", "loading", "", "pending", "Lcom/prompilo/app/RewardedAdManager$PendingShow;", "handler", "Landroid/os/Handler;", "timeout", "Ljava/lang/Runnable;", "<set-?>", "waitingForAd", "getWaitingForAd", "()Z", "setWaitingForAd", "(Z)V", "waitingForAd$delegate", "Landroidx/compose/runtime/MutableState;", "preload", "", "show", "activity", "Landroid/app/Activity;", "onReward", "Lkotlin/Function0;", "onFailure", "Lkotlin/Function1;", "Lcom/prompilo/app/AdFailure;", "clearPending", "failPending", "present", "ad", "PendingShow", "app_debug"})
public final class RewardedAdManager {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.Nullable()
    private com.google.android.gms.ads.rewarded.RewardedAd cachedAd;
    private boolean loading = false;
    @org.jetbrains.annotations.Nullable()
    private com.prompilo.app.RewardedAdManager.PendingShow pending;
    @org.jetbrains.annotations.NotNull()
    private final android.os.Handler handler = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.Runnable timeout = null;
    
    /**
     * True while the user has tapped "watch ad" and we are waiting for the ad to load. The UI shows "Loading ad…".
     */
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.runtime.MutableState waitingForAd$delegate = null;
    
    public RewardedAdManager(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    /**
     * True while the user has tapped "watch ad" and we are waiting for the ad to load. The UI shows "Loading ad…".
     */
    public final boolean getWaitingForAd() {
        return false;
    }
    
    private final void setWaitingForAd(boolean p0) {
    }
    
    public final void preload() {
    }
    
    public final void show(@org.jetbrains.annotations.NotNull()
    android.app.Activity activity, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onReward, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.prompilo.app.AdFailure, kotlin.Unit> onFailure) {
    }
    
    private final void clearPending() {
    }
    
    private final void failPending() {
    }
    
    private final void present(android.app.Activity activity, com.google.android.gms.ads.rewarded.RewardedAd ad, kotlin.jvm.functions.Function0<kotlin.Unit> onReward, kotlin.jvm.functions.Function1<? super com.prompilo.app.AdFailure, kotlin.Unit> onFailure) {
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\b\u00a2\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\u0012"}, d2 = {"Lcom/prompilo/app/RewardedAdManager$PendingShow;", "", "activity", "Landroid/app/Activity;", "onReward", "Lkotlin/Function0;", "", "onFailure", "Lkotlin/Function1;", "Lcom/prompilo/app/AdFailure;", "<init>", "(Landroid/app/Activity;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "getActivity", "()Landroid/app/Activity;", "getOnReward", "()Lkotlin/jvm/functions/Function0;", "getOnFailure", "()Lkotlin/jvm/functions/Function1;", "app_debug"})
    static final class PendingShow {
        @org.jetbrains.annotations.NotNull()
        private final android.app.Activity activity = null;
        @org.jetbrains.annotations.NotNull()
        private final kotlin.jvm.functions.Function0<kotlin.Unit> onReward = null;
        @org.jetbrains.annotations.NotNull()
        private final kotlin.jvm.functions.Function1<com.prompilo.app.AdFailure, kotlin.Unit> onFailure = null;
        
        public PendingShow(@org.jetbrains.annotations.NotNull()
        android.app.Activity activity, @org.jetbrains.annotations.NotNull()
        kotlin.jvm.functions.Function0<kotlin.Unit> onReward, @org.jetbrains.annotations.NotNull()
        kotlin.jvm.functions.Function1<? super com.prompilo.app.AdFailure, kotlin.Unit> onFailure) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final android.app.Activity getActivity() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final kotlin.jvm.functions.Function0<kotlin.Unit> getOnReward() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final kotlin.jvm.functions.Function1<com.prompilo.app.AdFailure, kotlin.Unit> getOnFailure() {
            return null;
        }
    }
}