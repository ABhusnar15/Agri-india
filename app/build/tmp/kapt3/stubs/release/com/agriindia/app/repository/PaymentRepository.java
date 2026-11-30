package com.agriindia.app.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J4\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0086@\u00a2\u0006\u0002\u0010\u0015J\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0086@\u00a2\u0006\u0002\u0010\u0017J>\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u00132\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020\u00132\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0013R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0005\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b\u00a8\u0006#"}, d2 = {"Lcom/agriindia/app/repository/PaymentRepository;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "orderDao", "Lcom/agriindia/app/data/OrderDao;", "getOrderDao", "()Lcom/agriindia/app/data/OrderDao;", "orderDao$delegate", "Lkotlin/Lazy;", "createOrder", "Lcom/agriindia/app/model/Order;", "items", "", "Lcom/agriindia/app/model/CartItem;", "totalAmount", "", "paymentId", "", "userId", "(Ljava/util/List;DLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOrdersByUser", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initiatePayment", "", "activity", "Landroid/app/Activity;", "amount", "orderId", "user", "Lcom/agriindia/app/model/User;", "description", "customKey", "Companion", "app_release"})
public final class PaymentRepository {
    @org.jetbrains.annotations.Nullable()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy orderDao$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private static java.lang.String RAZORPAY_KEY = "rzp_test_XXXXXXXXX";
    @org.jetbrains.annotations.NotNull()
    public static final com.agriindia.app.repository.PaymentRepository.Companion Companion = null;
    
    public PaymentRepository(@org.jetbrains.annotations.Nullable()
    android.content.Context context) {
        super();
    }
    
    private final com.agriindia.app.data.OrderDao getOrderDao() {
        return null;
    }
    
    public final void initiatePayment(@org.jetbrains.annotations.NotNull()
    android.app.Activity activity, double amount, @org.jetbrains.annotations.NotNull()
    java.lang.String orderId, @org.jetbrains.annotations.Nullable()
    com.agriindia.app.model.User user, @org.jetbrains.annotations.NotNull()
    java.lang.String description, @org.jetbrains.annotations.Nullable()
    java.lang.String customKey) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object createOrder(@org.jetbrains.annotations.NotNull()
    java.util.List<com.agriindia.app.model.CartItem> items, double totalAmount, @org.jetbrains.annotations.NotNull()
    java.lang.String paymentId, @org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.agriindia.app.model.Order> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getOrdersByUser(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.agriindia.app.model.Order>> $completion) {
        return null;
    }
    
    public PaymentRepository() {
        super();
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b\u00a8\u0006\t"}, d2 = {"Lcom/agriindia/app/repository/PaymentRepository$Companion;", "", "()V", "RAZORPAY_KEY", "", "getRAZORPAY_KEY", "()Ljava/lang/String;", "setRAZORPAY_KEY", "(Ljava/lang/String;)V", "app_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getRAZORPAY_KEY() {
            return null;
        }
        
        public final void setRAZORPAY_KEY(@org.jetbrains.annotations.NotNull()
        java.lang.String p0) {
        }
    }
}