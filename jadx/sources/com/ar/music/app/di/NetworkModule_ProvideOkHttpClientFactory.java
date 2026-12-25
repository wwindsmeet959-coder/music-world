package com.ar.music.app.di;

import h3.s;
import p013d1.L;
import p056o2.c;

/* JADX INFO: loaded from: classes.dex */
public final class NetworkModule_ProvideOkHttpClientFactory implements c {

    public static final class InstanceHolder {
        private static final NetworkModule_ProvideOkHttpClientFactory INSTANCE = new NetworkModule_ProvideOkHttpClientFactory();

        private InstanceHolder() {
        }
    }

    public static NetworkModule_ProvideOkHttpClientFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static s provideOkHttpClient() {
        s sVarProvideOkHttpClient = NetworkModule.INSTANCE.provideOkHttpClient();
        L.f(sVarProvideOkHttpClient);
        return sVarProvideOkHttpClient;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: get()Ljava/lang/Object; */
    @Override // p060p2.a
    public s get() {
        return provideOkHttpClient();
    }
}
