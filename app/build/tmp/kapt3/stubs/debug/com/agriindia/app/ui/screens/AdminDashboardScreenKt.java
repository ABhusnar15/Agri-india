package com.agriindia.app.ui.screens;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000r\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H\u0003\u001a*\u0010\u0007\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003\u001a*\u0010\t\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u0005H\u0003\u001a8\u0010\u000b\u001a\u00020\u00012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u0005H\u0003\u001a\u008e\u0002\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\r2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\r2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\r2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\r2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u00052\u001c\b\u0002\u0010 \u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0001\u0018\u00010!2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0007\u001a\b\u0010\"\u001a\u00020\u0001H\u0003\u001a8\u0010#\u001a\u00020\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u0005H\u0003\u001a*\u0010$\u001a\u00020\u00012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\r2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u0005H\u0003\u001a4\u0010&\u001a\u00020\u00012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\r2\u001c\b\u0002\u0010 \u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0001\u0018\u00010!H\u0003\u001a<\u0010\'\u001a\u00020\u00012\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020)2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00010\u0005H\u0003\u001a8\u0010.\u001a\u00020\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u0005H\u0003\u001a.\u0010/\u001a\u00020\u00012\u0006\u00100\u001a\u00020\u00102\u0006\u00101\u001a\u00020\u00102\u0006\u00102\u001a\u0002032\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003\u001aV\u00105\u001a\u00020\u00012\u0006\u00100\u001a\u00020\u00102\u0006\u00106\u001a\u00020\u00102\u0006\u00107\u001a\u00020\u00102\u0006\u00102\u001a\u0002032\u0006\u00108\u001a\u0002092\b\b\u0002\u0010:\u001a\u00020;2\u0010\b\u0002\u00104\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003H\u0003\u00f8\u0001\u0000\u00a2\u0006\u0004\b<\u0010=\u0082\u0002\u0007\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006>"}, d2 = {"AddMandiDialog", "", "onDismiss", "Lkotlin/Function0;", "onAdd", "Lkotlin/Function1;", "Lcom/agriindia/app/model/MandiPrice;", "AddProductDialog", "Lcom/agriindia/app/model/Product;", "AddYojnaDialog", "Lcom/agriindia/app/model/YojnaScheme;", "AdminBazaarTab", "products", "", "onOpenAddDialog", "onDeleteProduct", "", "AdminDashboardScreen", "language", "Lcom/agriindia/app/model/AppLanguage;", "mandiPrices", "yojnas", "orders", "Lcom/agriindia/app/model/Order;", "communityPosts", "Lcom/agriindia/app/model/CommunityPost;", "onAddMandiPrice", "onDeleteMandiPrice", "onAddProduct", "onAddYojna", "onDeleteYojna", "onDeleteCommunityPost", "onUpdateOrderStatus", "Lkotlin/Function2;", "AdminFarmersTab", "AdminMandiTab", "AdminModerationTab", "onDeletePost", "AdminOrdersTab", "AdminOverviewTab", "mandiCount", "", "productCount", "yojnaCount", "orderCount", "onNavigateTab", "AdminYojnaTab", "QuickActionRow", "title", "desc", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "onClick", "StatMetricCard", "value", "subtitle", "color", "Landroidx/compose/ui/graphics/Color;", "modifier", "Landroidx/compose/ui/Modifier;", "StatMetricCard-qFjXxE8", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;JLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;)V", "app_debug"})
public final class AdminDashboardScreenKt {
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void AdminDashboardScreen(@org.jetbrains.annotations.NotNull()
    com.agriindia.app.model.AppLanguage language, @org.jetbrains.annotations.NotNull()
    java.util.List<com.agriindia.app.model.MandiPrice> mandiPrices, @org.jetbrains.annotations.NotNull()
    java.util.List<com.agriindia.app.model.Product> products, @org.jetbrains.annotations.NotNull()
    java.util.List<com.agriindia.app.model.YojnaScheme> yojnas, @org.jetbrains.annotations.NotNull()
    java.util.List<com.agriindia.app.model.Order> orders, @org.jetbrains.annotations.NotNull()
    java.util.List<com.agriindia.app.model.CommunityPost> communityPosts, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.agriindia.app.model.MandiPrice, kotlin.Unit> onAddMandiPrice, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onDeleteMandiPrice, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.agriindia.app.model.Product, kotlin.Unit> onAddProduct, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onDeleteProduct, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.agriindia.app.model.YojnaScheme, kotlin.Unit> onAddYojna, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onDeleteYojna, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onDeleteCommunityPost, @org.jetbrains.annotations.Nullable()
    kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.String, kotlin.Unit> onUpdateOrderStatus, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onDismiss) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void AdminOverviewTab(int mandiCount, int productCount, int yojnaCount, int orderCount, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> onNavigateTab) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void QuickActionRow(java.lang.String title, java.lang.String desc, androidx.compose.ui.graphics.vector.ImageVector icon, kotlin.jvm.functions.Function0<kotlin.Unit> onClick) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void AdminMandiTab(java.util.List<com.agriindia.app.model.MandiPrice> mandiPrices, kotlin.jvm.functions.Function0<kotlin.Unit> onOpenAddDialog, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onDeleteMandiPrice) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void AdminBazaarTab(java.util.List<com.agriindia.app.model.Product> products, kotlin.jvm.functions.Function0<kotlin.Unit> onOpenAddDialog, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onDeleteProduct) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void AdminYojnaTab(java.util.List<com.agriindia.app.model.YojnaScheme> yojnas, kotlin.jvm.functions.Function0<kotlin.Unit> onOpenAddDialog, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onDeleteYojna) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void AdminOrdersTab(java.util.List<com.agriindia.app.model.Order> orders, kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.String, kotlin.Unit> onUpdateOrderStatus) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void AdminFarmersTab() {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void AdminModerationTab(java.util.List<com.agriindia.app.model.CommunityPost> communityPosts, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onDeletePost) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void AddMandiDialog(kotlin.jvm.functions.Function0<kotlin.Unit> onDismiss, kotlin.jvm.functions.Function1<? super com.agriindia.app.model.MandiPrice, kotlin.Unit> onAdd) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void AddProductDialog(kotlin.jvm.functions.Function0<kotlin.Unit> onDismiss, kotlin.jvm.functions.Function1<? super com.agriindia.app.model.Product, kotlin.Unit> onAdd) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void AddYojnaDialog(kotlin.jvm.functions.Function0<kotlin.Unit> onDismiss, kotlin.jvm.functions.Function1<? super com.agriindia.app.model.YojnaScheme, kotlin.Unit> onAdd) {
    }
}