package com.ar.music.app.data.remote;

import h3.s;
import p056o2.c;

/* JADX INFO: loaded from: classes.dex */
public final class StreamResolver_Factory implements c {
    private final p060p2.a clientProvider;

    public StreamResolver_Factory(p060p2.a aVar) {
        this.clientProvider = aVar;
    }

    public static StreamResolver_Factory create(p060p2.a aVar) {
        return new StreamResolver_Factory(aVar);
    }

    public static StreamResolver newInstance(s sVar) {
        return new StreamResolver(sVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: get()Ljava/lang/Object; */
    @Override // p060p2.a
    public StreamResolver get() {
        return newInstance((s) this.clientProvider.get());
    }
}
