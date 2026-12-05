package com.prompilo.app;

/**
 * Play Store products supply the localized prices; product IDs must exist and be active in Play Console.
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010&\u001a\u00020\'J\u0006\u0010*\u001a\u00020\'J\b\u0010+\u001a\u00020\'H\u0002J\b\u0010,\u001a\u00020\'H\u0002J\b\u0010-\u001a\u00020\'H\u0002J\u000e\u0010.\u001a\u00020\'2\u0006\u0010/\u001a\u00020\bJ\u0010\u00100\u001a\u00020\'2\b\b\u0002\u00101\u001a\u00020\u0018J\u0016\u00102\u001a\u00020\'2\f\u00103\u001a\b\u0012\u0004\u0012\u00020504H\u0002J\u0010\u00106\u001a\u00020\u00182\u0006\u00107\u001a\u00020\bH\u0002J\u0006\u00108\u001a\u00020\'R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000RC\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00078F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00118F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R+\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u00188F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u001d\u0010\u0010\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR/\u0010\u001e\u001a\u0004\u0018\u00010\b2\b\u0010\u0006\u001a\u0004\u0018\u00010\b8F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b#\u0010\u0010\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u000e\u0010$\u001a\u00020\u0018X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0018X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00069"}, d2 = {"Lcom/prompilo/app/PlayBillingManager;", "", "activity", "Landroid/app/Activity;", "<init>", "(Landroid/app/Activity;)V", "<set-?>", "", "", "Lcom/android/billingclient/api/ProductDetails;", "products", "getProducts", "()Ljava/util/Map;", "setProducts", "(Ljava/util/Map;)V", "products$delegate", "Landroidx/compose/runtime/MutableState;", "Lcom/prompilo/app/PlansState;", "plansState", "getPlansState", "()Lcom/prompilo/app/PlansState;", "setPlansState", "(Lcom/prompilo/app/PlansState;)V", "plansState$delegate", "", "isPro", "()Z", "setPro", "(Z)V", "isPro$delegate", "notice", "getNotice", "()Ljava/lang/String;", "setNotice", "(Ljava/lang/String;)V", "notice$delegate", "connecting", "closed", "dismissNotice", "", "client", "Lcom/android/billingclient/api/BillingClient;", "refresh", "connect", "onConnected", "queryProducts", "buy", "productId", "restore", "silent", "processPurchases", "purchases", "", "Lcom/android/billingclient/api/Purchase;", "isProProduct", "id", "close", "app_debug"})
public final class PlayBillingManager {
    @org.jetbrains.annotations.NotNull()
    private final android.app.Activity activity = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.runtime.MutableState products$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.runtime.MutableState plansState$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.runtime.MutableState isPro$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.runtime.MutableState notice$delegate = null;
    private boolean connecting = false;
    private boolean closed = false;
    @org.jetbrains.annotations.NotNull()
    private final com.android.billingclient.api.BillingClient client = null;
    
    public PlayBillingManager(@org.jetbrains.annotations.NotNull()
    android.app.Activity activity) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.Map<java.lang.String, com.android.billingclient.api.ProductDetails> getProducts() {
        return null;
    }
    
    private final void setProducts(java.util.Map<java.lang.String, com.android.billingclient.api.ProductDetails> p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.prompilo.app.PlansState getPlansState() {
        return null;
    }
    
    private final void setPlansState(com.prompilo.app.PlansState p0) {
    }
    
    public final boolean isPro() {
        return false;
    }
    
    private final void setPro(boolean p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getNotice() {
        return null;
    }
    
    private final void setNotice(java.lang.String p0) {
    }
    
    public final void dismissNotice() {
    }
    
    /**
     * Re-checks plans and purchases; used by the "Try again" buttons.
     */
    public final void refresh() {
    }
    
    private final void connect() {
    }
    
    private final void onConnected() {
    }
    
    private final void queryProducts() {
    }
    
    public final void buy(@org.jetbrains.annotations.NotNull()
    java.lang.String productId) {
    }
    
    public final void restore(boolean silent) {
    }
    
    private final void processPurchases(java.util.List<? extends com.android.billingclient.api.Purchase> purchases) {
    }
    
    private final boolean isProProduct(java.lang.String id) {
        return false;
    }
    
    public final void close() {
    }
}