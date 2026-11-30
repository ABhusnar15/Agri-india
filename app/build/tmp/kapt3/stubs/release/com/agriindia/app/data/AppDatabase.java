package com.agriindia.app.data;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\'\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&\u00a8\u0006\b"}, d2 = {"Lcom/agriindia/app/data/AppDatabase;", "Landroidx/room/RoomDatabase;", "()V", "orderDao", "Lcom/agriindia/app/data/OrderDao;", "userDao", "Lcom/agriindia/app/data/UserDao;", "Companion", "app_release"})
@androidx.room.Database(entities = {com.agriindia.app.data.UserEntity.class, com.agriindia.app.data.OrderEntity.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends androidx.room.RoomDatabase {
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private static volatile com.agriindia.app.data.AppDatabase INSTANCE;
    @org.jetbrains.annotations.NotNull()
    public static final com.agriindia.app.data.AppDatabase.Companion Companion = null;
    
    public AppDatabase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.agriindia.app.data.UserDao userDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.agriindia.app.data.OrderDao orderDao();
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0082@\u00a2\u0006\u0002\u0010\fR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2 = {"Lcom/agriindia/app/data/AppDatabase$Companion;", "", "()V", "INSTANCE", "Lcom/agriindia/app/data/AppDatabase;", "getDatabase", "context", "Landroid/content/Context;", "seedDefaultUsers", "", "userDao", "Lcom/agriindia/app/data/UserDao;", "(Lcom/agriindia/app/data/UserDao;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.agriindia.app.data.AppDatabase getDatabase(@org.jetbrains.annotations.NotNull()
        android.content.Context context) {
            return null;
        }
        
        private final java.lang.Object seedDefaultUsers(com.agriindia.app.data.UserDao userDao, kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
            return null;
        }
    }
}