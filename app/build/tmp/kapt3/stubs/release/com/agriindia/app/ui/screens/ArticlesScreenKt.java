package com.agriindia.app.ui.screens;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u001a4\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007\u001a&\u0010\t\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007\u001aR\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0014\u0010\u0011\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00010\u00122\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00010\u0012H\u0007\u00a8\u0006\u0014"}, d2 = {"ArticleCard", "", "article", "Lcom/agriindia/app/model/Article;", "isHi", "", "onClick", "Lkotlin/Function0;", "onToggleBookmark", "ArticleDetailDialog", "onDismiss", "ArticlesScreen", "language", "Lcom/agriindia/app/model/AppLanguage;", "articles", "", "selectedArticle", "onSelectArticle", "Lkotlin/Function1;", "", "app_release"})
public final class ArticlesScreenKt {
    
    @androidx.compose.runtime.Composable()
    public static final void ArticlesScreen(@org.jetbrains.annotations.NotNull()
    com.agriindia.app.model.AppLanguage language, @org.jetbrains.annotations.NotNull()
    java.util.List<com.agriindia.app.model.Article> articles, @org.jetbrains.annotations.Nullable()
    com.agriindia.app.model.Article selectedArticle, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.agriindia.app.model.Article, kotlin.Unit> onSelectArticle, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onToggleBookmark) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void ArticleCard(@org.jetbrains.annotations.NotNull()
    com.agriindia.app.model.Article article, boolean isHi, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onClick, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onToggleBookmark) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void ArticleDetailDialog(@org.jetbrains.annotations.NotNull()
    com.agriindia.app.model.Article article, boolean isHi, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onDismiss) {
    }
}