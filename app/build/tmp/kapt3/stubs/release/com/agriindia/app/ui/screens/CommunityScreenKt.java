package com.agriindia.app.ui.screens;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a&\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007\u001aL\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\r2\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u0010H\u0007\u001a8\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u0018\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u0010H\u0007\u00a8\u0006\u0014"}, d2 = {"CommunityPostCard", "", "post", "Lcom/agriindia/app/model/CommunityPost;", "isHi", "", "onToggleLike", "Lkotlin/Function0;", "CommunityScreen", "language", "Lcom/agriindia/app/model/AppLanguage;", "posts", "", "Lkotlin/Function1;", "", "onAddPost", "Lkotlin/Function2;", "CreatePostDialog", "onDismiss", "onSubmit", "app_release"})
public final class CommunityScreenKt {
    
    @androidx.compose.runtime.Composable()
    public static final void CommunityScreen(@org.jetbrains.annotations.NotNull()
    com.agriindia.app.model.AppLanguage language, @org.jetbrains.annotations.NotNull()
    java.util.List<com.agriindia.app.model.CommunityPost> posts, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onToggleLike, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.String, kotlin.Unit> onAddPost) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void CommunityPostCard(@org.jetbrains.annotations.NotNull()
    com.agriindia.app.model.CommunityPost post, boolean isHi, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onToggleLike) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void CreatePostDialog(boolean isHi, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onDismiss, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.String, kotlin.Unit> onSubmit) {
    }
}