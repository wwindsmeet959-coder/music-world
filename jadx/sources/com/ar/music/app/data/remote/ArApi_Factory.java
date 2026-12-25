package com.ar.music.app.data.remote;

import h3.s;
import p056o2.c;

/* JADX INFO: loaded from: classes.dex */
public final class ArApi_Factory implements c {
    private final p060p2.a clientProvider;
    private final p060p2.a lrcProvider;
    private final p060p2.a musicProvider;
    private final p060p2.a resolverProvider;

    public ArApi_Factory(p060p2.a aVar, p060p2.a aVar2, p060p2.a aVar3, p060p2.a aVar4) {
        this.clientProvider = aVar;
        this.musicProvider = aVar2;
        this.resolverProvider = aVar3;
        this.lrcProvider = aVar4;
    }

    public static ArApi_Factory create(p060p2.a aVar, p060p2.a aVar2, p060p2.a aVar3, p060p2.a aVar4) {
        return new ArApi_Factory(aVar, aVar2, aVar3, aVar4);
    }

    public static ArApi newInstance(s sVar, YtMusicClient ytMusicClient, StreamResolver streamResolver, LrcLibClient lrcLibClient) {
        return new ArApi(sVar, ytMusicClient, streamResolver, lrcLibClient);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: get()Ljava/lang/Object; */
    @Override // p060p2.a
    public ArApi get() {
        return newInstance((s) this.clientProvider.get(), (YtMusicClient) this.musicProvider.get(), (StreamResolver) this.resolverProvider.get(), (LrcLibClient) this.lrcProvider.get());
    }
}
