package com.ar.music.app.data.db;

import android.content.Context;
import p013d1.L;
import p056o2.c;
import p060p2.a;

/* JADX INFO: loaded from: classes.dex */
public final class AppModule_ProvideDatabaseFactory implements c {
    private final a contextProvider;

    public AppModule_ProvideDatabaseFactory(a aVar) {
        this.contextProvider = aVar;
    }

    public static AppModule_ProvideDatabaseFactory create(a aVar) {
        return new AppModule_ProvideDatabaseFactory(aVar);
    }

    public static ArDatabase provideDatabase(Context context) {
        ArDatabase arDatabaseProvideDatabase = AppModule.INSTANCE.provideDatabase(context);
        L.f(arDatabaseProvideDatabase);
        return arDatabaseProvideDatabase;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: get()Ljava/lang/Object; */
    @Override // p060p2.a
    public ArDatabase get() {
        return provideDatabase((Context) this.contextProvider.get());
    }
}
