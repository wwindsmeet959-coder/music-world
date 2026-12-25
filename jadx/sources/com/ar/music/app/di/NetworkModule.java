package com.ar.music.app.di;

import E2.l;
import h3.r;
import h3.s;
import i3.b;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class NetworkModule {
    public static final int $stable = 0;
    public static final NetworkModule INSTANCE = new NetworkModule();

    private NetworkModule() {
    }

    public final s provideOkHttpClient() {
        r rVar = new r();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        l.e("unit", timeUnit);
        rVar.f8293s = b.b(20L, timeUnit);
        rVar.f8294t = b.b(90L, timeUnit);
        rVar.f8295u = b.b(30L, timeUnit);
        rVar.f8292r = b.b(0L, timeUnit);
        rVar.f8280f = true;
        return new s(rVar);
    }
}
