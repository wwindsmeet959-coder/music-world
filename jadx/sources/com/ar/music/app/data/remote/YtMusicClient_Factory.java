package com.ar.music.app.data.remote;

import h3.s;
import p056o2.c;

/* JADX INFO: loaded from: classes.dex */
public final class YtMusicClient_Factory implements c {
    private final p060p2.a clientProvider;

    public YtMusicClient_Factory(p060p2.a aVar) {
        this.clientProvider = aVar;
    }

    public static YtMusicClient_Factory create(p060p2.a aVar) {
        return new YtMusicClient_Factory(aVar);
    }

    public static YtMusicClient newInstance(s sVar) {
        return new YtMusicClient(sVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: get()Ljava/lang/Object; */
    @Override // p060p2.a
    public YtMusicClient get() {
        return newInstance((s) this.clientProvider.get());
    }
}
