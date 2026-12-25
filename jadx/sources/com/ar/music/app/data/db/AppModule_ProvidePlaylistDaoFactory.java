package com.ar.music.app.data.db;

import p013d1.L;
import p056o2.c;
import p060p2.a;

/* JADX INFO: loaded from: classes.dex */
public final class AppModule_ProvidePlaylistDaoFactory implements c {
    private final a dbProvider;

    public AppModule_ProvidePlaylistDaoFactory(a aVar) {
        this.dbProvider = aVar;
    }

    public static AppModule_ProvidePlaylistDaoFactory create(a aVar) {
        return new AppModule_ProvidePlaylistDaoFactory(aVar);
    }

    public static PlaylistDao providePlaylistDao(ArDatabase arDatabase) {
        PlaylistDao playlistDaoProvidePlaylistDao = AppModule.INSTANCE.providePlaylistDao(arDatabase);
        L.f(playlistDaoProvidePlaylistDao);
        return playlistDaoProvidePlaylistDao;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: get()Ljava/lang/Object; */
    @Override // p060p2.a
    public PlaylistDao get() {
        return providePlaylistDao((ArDatabase) this.dbProvider.get());
    }
}
