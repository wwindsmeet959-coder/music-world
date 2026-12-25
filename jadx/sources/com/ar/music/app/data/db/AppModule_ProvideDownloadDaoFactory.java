package com.ar.music.app.data.db;

import p013d1.L;
import p056o2.c;
import p060p2.a;

/* JADX INFO: loaded from: classes.dex */
public final class AppModule_ProvideDownloadDaoFactory implements c {
    private final a dbProvider;

    public AppModule_ProvideDownloadDaoFactory(a aVar) {
        this.dbProvider = aVar;
    }

    public static AppModule_ProvideDownloadDaoFactory create(a aVar) {
        return new AppModule_ProvideDownloadDaoFactory(aVar);
    }

    public static DownloadDao provideDownloadDao(ArDatabase arDatabase) {
        DownloadDao downloadDaoProvideDownloadDao = AppModule.INSTANCE.provideDownloadDao(arDatabase);
        L.f(downloadDaoProvideDownloadDao);
        return downloadDaoProvideDownloadDao;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: get()Ljava/lang/Object; */
    @Override // p060p2.a
    public DownloadDao get() {
        return provideDownloadDao((ArDatabase) this.dbProvider.get());
    }
}
