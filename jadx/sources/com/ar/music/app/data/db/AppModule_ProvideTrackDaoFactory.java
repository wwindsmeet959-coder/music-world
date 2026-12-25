package com.ar.music.app.data.db;

import p013d1.L;
import p056o2.c;
import p060p2.a;

/* JADX INFO: loaded from: classes.dex */
public final class AppModule_ProvideTrackDaoFactory implements c {
    private final a dbProvider;

    public AppModule_ProvideTrackDaoFactory(a aVar) {
        this.dbProvider = aVar;
    }

    public static AppModule_ProvideTrackDaoFactory create(a aVar) {
        return new AppModule_ProvideTrackDaoFactory(aVar);
    }

    public static TrackDao provideTrackDao(ArDatabase arDatabase) {
        TrackDao trackDaoProvideTrackDao = AppModule.INSTANCE.provideTrackDao(arDatabase);
        L.f(trackDaoProvideTrackDao);
        return trackDaoProvideTrackDao;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: get()Ljava/lang/Object; */
    @Override // p060p2.a
    public TrackDao get() {
        return provideTrackDao((ArDatabase) this.dbProvider.get());
    }
}
