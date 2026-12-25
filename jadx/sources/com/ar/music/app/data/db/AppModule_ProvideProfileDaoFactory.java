package com.ar.music.app.data.db;

import p013d1.L;
import p056o2.c;
import p060p2.a;

/* JADX INFO: loaded from: classes.dex */
public final class AppModule_ProvideProfileDaoFactory implements c {
    private final a dbProvider;

    public AppModule_ProvideProfileDaoFactory(a aVar) {
        this.dbProvider = aVar;
    }

    public static AppModule_ProvideProfileDaoFactory create(a aVar) {
        return new AppModule_ProvideProfileDaoFactory(aVar);
    }

    public static ProfileDao provideProfileDao(ArDatabase arDatabase) {
        ProfileDao profileDaoProvideProfileDao = AppModule.INSTANCE.provideProfileDao(arDatabase);
        L.f(profileDaoProvideProfileDao);
        return profileDaoProvideProfileDao;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: get()Ljava/lang/Object; */
    @Override // p060p2.a
    public ProfileDao get() {
        return provideProfileDao((ArDatabase) this.dbProvider.get());
    }
}
