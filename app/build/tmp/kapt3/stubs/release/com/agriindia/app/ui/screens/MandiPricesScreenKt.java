package com.agriindia.app.ui.screens;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u00006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a(\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007\u001a\u008c\u0001\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\u0006\u0010\r\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u00102\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00102\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007\u00a8\u0006\u0015"}, d2 = {"MandiPriceCard", "", "mandi", "Lcom/agriindia/app/model/MandiPrice;", "isHi", "", "onOpenTrend", "Lkotlin/Function0;", "MandiPricesScreen", "language", "Lcom/agriindia/app/model/AppLanguage;", "mandiPrices", "", "searchQuery", "", "onSearchQueryChange", "Lkotlin/Function1;", "selectedState", "onSelectState", "onTriggerLiveUpdate", "onVoiceSearch", "app_release"})
public final class MandiPricesScreenKt {
    
    @androidx.compose.runtime.Composable()
    public static final void MandiPricesScreen(@org.jetbrains.annotations.NotNull()
    com.agriindia.app.model.AppLanguage language, @org.jetbrains.annotations.NotNull()
    java.util.List<com.agriindia.app.model.MandiPrice> mandiPrices, @org.jetbrains.annotations.NotNull()
    java.lang.String searchQuery, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onSearchQueryChange, @org.jetbrains.annotations.NotNull()
    java.lang.String selectedState, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onSelectState, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.agriindia.app.model.MandiPrice, kotlin.Unit> onOpenTrend, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onTriggerLiveUpdate, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onVoiceSearch) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void MandiPriceCard(@org.jetbrains.annotations.NotNull()
    com.agriindia.app.model.MandiPrice mandi, boolean isHi, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onOpenTrend) {
    }
}