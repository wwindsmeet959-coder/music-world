package com.ar.music.app.playback;

import E2.l;
import androidx.media3.datasource.DataSource;
import com.ar.music.app.data.remote.StreamResolver;
import h3.s;

/* JADX INFO: loaded from: classes.dex */
public final class ArStreamDataSourceFactory implements DataSource.Factory {
    public static final int $stable = 8;
    private final s client;
    private final StreamResolver resolver;

    public ArStreamDataSourceFactory(StreamResolver streamResolver, s sVar) {
        l.e("resolver", streamResolver);
        l.e("client", sVar);
        this.resolver = streamResolver;
        this.client = sVar;
    }

    @Override // androidx.media3.datasource.DataSource.Factory
    public DataSource createDataSource() {
        return new ArStreamDataSource(this.resolver, this.client);
    }
}
