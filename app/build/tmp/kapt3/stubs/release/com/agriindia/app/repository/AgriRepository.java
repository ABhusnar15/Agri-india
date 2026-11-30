package com.agriindia.app.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\rH\u0002J\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\nJ\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\nJ\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\nJ\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\nH\u0086@\u00a2\u0006\u0002\u0010\u001aJ\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\nJ\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\nJ\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\nH\u0086@\u00a2\u0006\u0002\u0010\u001aJ\u000e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#J\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\nJ\u0016\u0010%\u001a\u00020&2\u0006\u0010\'\u001a\u00020\u0018H\u0086@\u00a2\u0006\u0002\u0010(R\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006)"}, d2 = {"Lcom/agriindia/app/repository/AgriRepository;", "", "()V", "firestore", "Lcom/google/firebase/firestore/FirebaseFirestore;", "getFirestore", "()Lcom/google/firebase/firestore/FirebaseFirestore;", "firestore$delegate", "Lkotlin/Lazy;", "generate24HourForecast", "", "Lcom/agriindia/app/model/HourlyForecast;", "baseTemp", "", "baseRain", "generate30DayPriceHistory", "Lcom/agriindia/app/model/MandiPriceHistoryPoint;", "basePrice", "trendDelta", "getArticles", "Lcom/agriindia/app/model/Article;", "getBazaarProducts", "Lcom/agriindia/app/model/Product;", "getCommunityPosts", "Lcom/agriindia/app/model/CommunityPost;", "getCommunityPostsAsync", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGovernmentSchemes", "Lcom/agriindia/app/model/YojnaScheme;", "getMandiPrices", "Lcom/agriindia/app/model/MandiPrice;", "getMandiPricesAsync", "getWeatherData", "Lcom/agriindia/app/model/WeatherData;", "location", "", "getWeatherLocations", "publishCommunityPostToFirestore", "", "post", "(Lcom/agriindia/app/model/CommunityPost;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"})
public final class AgriRepository {
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy firestore$delegate = null;
    
    public AgriRepository() {
        super();
    }
    
    private final com.google.firebase.firestore.FirebaseFirestore getFirestore() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> getWeatherLocations() {
        return null;
    }
    
    private final java.util.List<com.agriindia.app.model.MandiPriceHistoryPoint> generate30DayPriceHistory(int basePrice, int trendDelta) {
        return null;
    }
    
    private final java.util.List<com.agriindia.app.model.HourlyForecast> generate24HourForecast(int baseTemp, int baseRain) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.agriindia.app.model.WeatherData getWeatherData(@org.jetbrains.annotations.NotNull()
    java.lang.String location) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.agriindia.app.model.YojnaScheme> getGovernmentSchemes() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.agriindia.app.model.MandiPrice> getMandiPrices() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.agriindia.app.model.Product> getBazaarProducts() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.agriindia.app.model.CommunityPost> getCommunityPosts() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.agriindia.app.model.Article> getArticles() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getMandiPricesAsync(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.agriindia.app.model.MandiPrice>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getCommunityPostsAsync(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.agriindia.app.model.CommunityPost>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object publishCommunityPostToFirestore(@org.jetbrains.annotations.NotNull()
    com.agriindia.app.model.CommunityPost post, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}