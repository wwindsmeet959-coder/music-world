package com.ar.music.app.playback;

import com.ar.music.app.data.remote.StreamResolver;
import h3.s;
import p056o2.c;

/* JADX INFO: loaded from: classes.dex */
public final class ArStreamDataSourceFactory_Factory implements c {
    private final p060p2.a clientProvider;
    private final p060p2.a resolverProvider;

    public ArStreamDataSourceFactory_Factory(p060p2.a aVar, p060p2.a aVar2) {
        this.resolverProvider = aVar;
        this.clientProvider = aVar2;
    }

    public static ArStreamDataSourceFactory_Factory create(p060p2.a aVar, p060p2.a aVar2) {
        return new ArStreamDataSourceFactory_Factory(aVar, aVar2);
    }

    public static ArStreamDataSourceFactory newInstance(StreamResolver streamResolver, s sVar) {
        return new ArStreamDataSourceFactory(streamResolver, sVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: get()Ljava/lang/Object; */
    @Override // p060p2.a
    public ArStreamDataSourceFactory get() {
        return newInstance((StreamResolver) this.resolverProvider.get(), (s) this.clientProvider.get());
    }
}
