package com.ar.music.app.data.remote;

import h3.s;
import p056o2.c;

/* JADX INFO: loaded from: classes.dex */
public final class LrcLibClient_Factory implements c {
    private final p060p2.a clientProvider;

    public LrcLibClient_Factory(p060p2.a aVar) {
        this.clientProvider = aVar;
    }

    public static LrcLibClient_Factory create(p060p2.a aVar) {
        return new LrcLibClient_Factory(aVar);
    }

    public static LrcLibClient newInstance(s sVar) {
        return new LrcLibClient(sVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: get()Ljava/lang/Object; */
    @Override // p060p2.a
    public LrcLibClient get() {
        return newInstance((s) this.clientProvider.get());
    }
}
