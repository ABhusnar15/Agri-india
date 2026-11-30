package com.agriindia.app.model;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b/\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u00b1\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001d\u00a2\u0006\u0002\u0010\u001eJ\t\u00109\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u00c6\u0003J\u000f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00110\u000eH\u00c6\u0003J\t\u0010<\u001a\u00020\u0013H\u00c6\u0003J\t\u0010=\u001a\u00020\u0015H\u00c6\u0003J\t\u0010>\u001a\u00020\u0017H\u00c6\u0003J\t\u0010?\u001a\u00020\u0019H\u00c6\u0003J\t\u0010@\u001a\u00020\u0005H\u00c6\u0003J\t\u0010A\u001a\u00020\u0005H\u00c6\u0003J\t\u0010B\u001a\u00020\u001dH\u00c6\u0003J\t\u0010C\u001a\u00020\u0005H\u00c6\u0003J\t\u0010D\u001a\u00020\u0003H\u00c6\u0003J\t\u0010E\u001a\u00020\u0005H\u00c6\u0003J\t\u0010F\u001a\u00020\u0005H\u00c6\u0003J\t\u0010G\u001a\u00020\u0005H\u00c6\u0003J\t\u0010H\u001a\u00020\u0005H\u00c6\u0003J\t\u0010I\u001a\u00020\u0003H\u00c6\u0003J\t\u0010J\u001a\u00020\u0003H\u00c6\u0003J\u00c9\u0001\u0010K\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00052\b\b\u0002\u0010\u001b\u001a\u00020\u00052\b\b\u0002\u0010\u001c\u001a\u00020\u001dH\u00c6\u0001J\u0013\u0010L\u001a\u00020M2\b\u0010N\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010O\u001a\u00020\u0005H\u00d6\u0001J\t\u0010P\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u001a\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010 R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\'\u0010(R\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010%R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010 R\u0011\u0010\u001b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010%R\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010%R\u0011\u0010\u0016\u001a\u00020\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\n\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u0010%R\u0011\u0010\u0014\u001a\u00020\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0018\u001a\u00020\u0019\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u0010%R\u0011\u0010\u001c\u001a\u00020\u001d\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u0010(R\u0011\u0010\t\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b8\u0010%\u00a8\u0006Q"}, d2 = {"Lcom/agriindia/app/model/WeatherData;", "", "location", "", "temperature", "", "condition", "humidity", "rainProbability", "windSpeed", "soilMoisture", "advisory", "advisoryHi", "weeklyForecast", "", "Lcom/agriindia/app/model/DayForecast;", "hourlyForecast", "Lcom/agriindia/app/model/HourlyForecast;", "airQuality", "Lcom/agriindia/app/model/AirQualityData;", "sprayAdvisory", "Lcom/agriindia/app/model/SprayAdvisory;", "soilAgronomy", "Lcom/agriindia/app/model/SoilAgronomyData;", "sunAstronomy", "Lcom/agriindia/app/model/SunAstronomy;", "cloudCoverPercent", "pressureHpa", "visibilityKm", "", "(Ljava/lang/String;ILjava/lang/String;IIIILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/agriindia/app/model/AirQualityData;Lcom/agriindia/app/model/SprayAdvisory;Lcom/agriindia/app/model/SoilAgronomyData;Lcom/agriindia/app/model/SunAstronomy;IID)V", "getAdvisory", "()Ljava/lang/String;", "getAdvisoryHi", "getAirQuality", "()Lcom/agriindia/app/model/AirQualityData;", "getCloudCoverPercent", "()I", "getCondition", "getHourlyForecast", "()Ljava/util/List;", "getHumidity", "getLocation", "getPressureHpa", "getRainProbability", "getSoilAgronomy", "()Lcom/agriindia/app/model/SoilAgronomyData;", "getSoilMoisture", "getSprayAdvisory", "()Lcom/agriindia/app/model/SprayAdvisory;", "getSunAstronomy", "()Lcom/agriindia/app/model/SunAstronomy;", "getTemperature", "getVisibilityKm", "()D", "getWeeklyForecast", "getWindSpeed", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "app_release"})
public final class WeatherData {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String location = null;
    private final int temperature = 0;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String condition = null;
    private final int humidity = 0;
    private final int rainProbability = 0;
    private final int windSpeed = 0;
    private final int soilMoisture = 0;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String advisory = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String advisoryHi = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.agriindia.app.model.DayForecast> weeklyForecast = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.agriindia.app.model.HourlyForecast> hourlyForecast = null;
    @org.jetbrains.annotations.NotNull()
    private final com.agriindia.app.model.AirQualityData airQuality = null;
    @org.jetbrains.annotations.NotNull()
    private final com.agriindia.app.model.SprayAdvisory sprayAdvisory = null;
    @org.jetbrains.annotations.NotNull()
    private final com.agriindia.app.model.SoilAgronomyData soilAgronomy = null;
    @org.jetbrains.annotations.NotNull()
    private final com.agriindia.app.model.SunAstronomy sunAstronomy = null;
    private final int cloudCoverPercent = 0;
    private final int pressureHpa = 0;
    private final double visibilityKm = 0.0;
    
    public WeatherData(@org.jetbrains.annotations.NotNull()
    java.lang.String location, int temperature, @org.jetbrains.annotations.NotNull()
    java.lang.String condition, int humidity, int rainProbability, int windSpeed, int soilMoisture, @org.jetbrains.annotations.NotNull()
    java.lang.String advisory, @org.jetbrains.annotations.NotNull()
    java.lang.String advisoryHi, @org.jetbrains.annotations.NotNull()
    java.util.List<com.agriindia.app.model.DayForecast> weeklyForecast, @org.jetbrains.annotations.NotNull()
    java.util.List<com.agriindia.app.model.HourlyForecast> hourlyForecast, @org.jetbrains.annotations.NotNull()
    com.agriindia.app.model.AirQualityData airQuality, @org.jetbrains.annotations.NotNull()
    com.agriindia.app.model.SprayAdvisory sprayAdvisory, @org.jetbrains.annotations.NotNull()
    com.agriindia.app.model.SoilAgronomyData soilAgronomy, @org.jetbrains.annotations.NotNull()
    com.agriindia.app.model.SunAstronomy sunAstronomy, int cloudCoverPercent, int pressureHpa, double visibilityKm) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getLocation() {
        return null;
    }
    
    public final int getTemperature() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getCondition() {
        return null;
    }
    
    public final int getHumidity() {
        return 0;
    }
    
    public final int getRainProbability() {
        return 0;
    }
    
    public final int getWindSpeed() {
        return 0;
    }
    
    public final int getSoilMoisture() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getAdvisory() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getAdvisoryHi() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.agriindia.app.model.DayForecast> getWeeklyForecast() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.agriindia.app.model.HourlyForecast> getHourlyForecast() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.agriindia.app.model.AirQualityData getAirQuality() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.agriindia.app.model.SprayAdvisory getSprayAdvisory() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.agriindia.app.model.SoilAgronomyData getSoilAgronomy() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.agriindia.app.model.SunAstronomy getSunAstronomy() {
        return null;
    }
    
    public final int getCloudCoverPercent() {
        return 0;
    }
    
    public final int getPressureHpa() {
        return 0;
    }
    
    public final double getVisibilityKm() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.agriindia.app.model.DayForecast> component10() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.agriindia.app.model.HourlyForecast> component11() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.agriindia.app.model.AirQualityData component12() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.agriindia.app.model.SprayAdvisory component13() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.agriindia.app.model.SoilAgronomyData component14() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.agriindia.app.model.SunAstronomy component15() {
        return null;
    }
    
    public final int component16() {
        return 0;
    }
    
    public final int component17() {
        return 0;
    }
    
    public final double component18() {
        return 0.0;
    }
    
    public final int component2() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component3() {
        return null;
    }
    
    public final int component4() {
        return 0;
    }
    
    public final int component5() {
        return 0;
    }
    
    public final int component6() {
        return 0;
    }
    
    public final int component7() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component8() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.agriindia.app.model.WeatherData copy(@org.jetbrains.annotations.NotNull()
    java.lang.String location, int temperature, @org.jetbrains.annotations.NotNull()
    java.lang.String condition, int humidity, int rainProbability, int windSpeed, int soilMoisture, @org.jetbrains.annotations.NotNull()
    java.lang.String advisory, @org.jetbrains.annotations.NotNull()
    java.lang.String advisoryHi, @org.jetbrains.annotations.NotNull()
    java.util.List<com.agriindia.app.model.DayForecast> weeklyForecast, @org.jetbrains.annotations.NotNull()
    java.util.List<com.agriindia.app.model.HourlyForecast> hourlyForecast, @org.jetbrains.annotations.NotNull()
    com.agriindia.app.model.AirQualityData airQuality, @org.jetbrains.annotations.NotNull()
    com.agriindia.app.model.SprayAdvisory sprayAdvisory, @org.jetbrains.annotations.NotNull()
    com.agriindia.app.model.SoilAgronomyData soilAgronomy, @org.jetbrains.annotations.NotNull()
    com.agriindia.app.model.SunAstronomy sunAstronomy, int cloudCoverPercent, int pressureHpa, double visibilityKm) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}