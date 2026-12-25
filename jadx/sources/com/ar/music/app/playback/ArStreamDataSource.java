package com.ar.music.app.playback;

import B.j;
import B1.c;
import D0.p;
import E2.l;
import H1.n;
import N2.o;
import N2.v;
import android.net.Uri;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.DefaultHttpDataSource;
import androidx.media3.datasource.TransferListener;
import com.ar.music.app.data.remote.ResolvedStream;
import com.ar.music.app.data.remote.StreamOutcome;
import com.ar.music.app.data.remote.StreamResolver;
import com.ar.music.app.data.remote.StreamResolverKt;
import h3.s;
import h3.u;
import h3.w;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import l3.h;
import p064q2.i;

/* JADX INFO: loaded from: classes.dex */
final class ArStreamDataSource implements DataSource {
    private long bytesRemaining;
    private final s client;
    private Uri currentUri;
    private DataSource delegate;
    private InputStream input;
    private final List<TransferListener> listeners;
    private final StreamResolver resolver;
    private w response;
    private DataSpec transferSpec;
    private boolean transferStarted;

    public ArStreamDataSource(StreamResolver streamResolver, s sVar) {
        l.e("resolver", streamResolver);
        l.e("client", sVar);
        this.resolver = streamResolver;
        this.client = sVar;
        this.listeners = new ArrayList();
        Uri uri = Uri.EMPTY;
        l.d("EMPTY", uri);
        this.currentUri = uri;
        this.bytesRemaining = -1L;
    }

    private final i buildRequest(ResolvedStream resolvedStream, DataSpec dataSpec) {
        long j4 = dataSpec.position;
        long j5 = dataSpec.length;
        p pVar = new p();
        pVar.q(resolvedStream.getUrl());
        pVar.n("User-Agent", resolvedStream.getUserAgent());
        pVar.n("Accept-Encoding", "identity");
        pVar.n("Accept", "*/*");
        if (j5 != -1 && j5 >= 0) {
            pVar.n("Range", "bytes=" + j4 + "-" + ((j5 + j4) - 1));
        } else if (j4 > 0) {
            pVar.n("Range", "bytes=" + j4 + "-");
        }
        pVar.p("GET", null);
        u uVarH = pVar.h();
        return new i(uVarH, this.client.a(uVarH));
    }

    @Override // androidx.media3.datasource.DataSource
    public void addTransferListener(TransferListener transferListener) {
        l.e("transferListener", transferListener);
        this.listeners.add(transferListener);
    }

    @Override // androidx.media3.datasource.DataSource
    public void close() {
        DataSource dataSource = this.delegate;
        if (dataSource != null) {
            this.delegate = null;
            dataSource.close();
        }
        try {
            InputStream inputStream = this.input;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
        this.input = null;
        w wVar = this.response;
        if (wVar != null) {
            wVar.close();
        }
        this.response = null;
        if (this.transferStarted) {
            this.transferStarted = false;
            DataSpec dataSpec = this.transferSpec;
            if (dataSpec != null) {
                Iterator<T> it = this.listeners.iterator();
                while (it.hasNext()) {
                    ((TransferListener) it.next()).onTransferEnd(this, dataSpec, true);
                }
            }
        }
        this.transferSpec = null;
    }

    @Override // androidx.media3.datasource.DataSource
    public Uri getUri() {
        return this.currentUri;
    }

    @Override // androidx.media3.datasource.DataSource
    public long open(DataSpec dataSpec) throws IOException {
        w wVarE;
        int i4;
        Long contentLength;
        l.e("dataSpec", dataSpec);
        Uri uri = dataSpec.uri;
        this.currentUri = uri;
        this.transferSpec = dataSpec;
        boolean z3 = false;
        this.transferStarted = false;
        if (!l.a(uri.getScheme(), StreamResolverKt.STREAM_SCHEME)) {
            DefaultHttpDataSource defaultHttpDataSourceCreateDataSource = new DefaultHttpDataSource.Factory().createDataSource();
            l.d("createDataSource(...)", defaultHttpDataSourceCreateDataSource);
            Iterator<T> it = this.listeners.iterator();
            while (it.hasNext()) {
                defaultHttpDataSourceCreateDataSource.addTransferListener((TransferListener) it.next());
            }
            this.delegate = defaultHttpDataSourceCreateDataSource;
            return defaultHttpDataSourceCreateDataSource.open(dataSpec);
        }
        String lastPathSegment = dataSpec.uri.getLastPathSegment();
        String string = lastPathSegment != null ? o.b1(lastPathSegment).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            throw new IOException("Missing song id.");
        }
        Iterator<T> it2 = this.listeners.iterator();
        while (it2.hasNext()) {
            ((TransferListener) it2.next()).onTransferInitializing(this, dataSpec, true);
        }
        StreamOutcome streamOutcomeResolve$default = StreamResolver.resolve$default(this.resolver, string, false, null, 6, null);
        if (!(streamOutcomeResolve$default instanceof StreamOutcome.Ok)) {
            if (streamOutcomeResolve$default instanceof StreamOutcome.Err) {
                throw new IOException(j.k("Unable to resolve stream (", ((StreamOutcome.Err) streamOutcomeResolve$default).getError().getType(), ")."));
            }
            throw new c();
        }
        ResolvedStream stream = ((StreamOutcome.Ok) streamOutcomeResolve$default).getStream();
        while (true) {
            i iVarBuildRequest = buildRequest(stream, dataSpec);
            try {
                wVarE = ((h) iVarBuildRequest.f10129e).e();
                i4 = wVarE.f8352g;
                if ((i4 != 403 && i4 != 410 && i4 != 404) || z3) {
                    break;
                }
                wVarE.close();
                this.resolver.forgetStream(string);
                StreamOutcome streamOutcomeResolve$default2 = StreamResolver.resolve$default(this.resolver, string, false, null, 6, null);
                if (!(streamOutcomeResolve$default2 instanceof StreamOutcome.Ok)) {
                    if (streamOutcomeResolve$default2 instanceof StreamOutcome.Err) {
                        throw new IOException(j.k("Unable to resolve stream (", ((StreamOutcome.Err) streamOutcomeResolve$default2).getError().getType(), ")."));
                    }
                    throw new c();
                }
                stream = ((StreamOutcome.Ok) streamOutcomeResolve$default2).getStream();
                z3 = true;
            } catch (IOException e4) {
                if (z3) {
                    throw e4;
                }
                this.resolver.forgetStream(string);
                StreamOutcome streamOutcomeResolve$default3 = StreamResolver.resolve$default(this.resolver, string, false, null, 6, null);
                if (!(streamOutcomeResolve$default3 instanceof StreamOutcome.Ok)) {
                    if (streamOutcomeResolve$default3 instanceof StreamOutcome.Err) {
                        throw new IOException(j.k("Unable to resolve stream (", ((StreamOutcome.Err) streamOutcomeResolve$default3).getError().getType(), ")."));
                    }
                    throw new c();
                }
                stream = ((StreamOutcome.Ok) streamOutcomeResolve$default3).getStream();
            }
        }
        if (!wVarE.c()) {
            wVarE.close();
            throw new IOException(j.j("Stream source answered HTTP ", ".", i4));
        }
        this.response = wVarE;
        n nVar = wVarE.f8355j;
        if (nVar == null) {
            wVarE.close();
            throw new IOException("Stream source returned an empty body.");
        }
        this.input = nVar.i().Q();
        String strB = w.b(wVarE, "Content-Length");
        long jLongValue = ((strB == null || (contentLength = v.u0(strB)) == null) && (contentLength = stream.getContentLength()) == null) ? -1L : contentLength.longValue();
        this.bytesRemaining = jLongValue >= 0 ? jLongValue : -1L;
        this.transferStarted = true;
        Iterator<T> it3 = this.listeners.iterator();
        while (it3.hasNext()) {
            ((TransferListener) it3.next()).onTransferStart(this, dataSpec, true);
        }
        return this.bytesRemaining;
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] bArr, int i4, int i5) {
        int i6;
        l.e("buffer", bArr);
        if (i5 == 0) {
            return 0;
        }
        DataSource dataSource = this.delegate;
        if (dataSource != null) {
            return dataSource.read(bArr, i4, i5);
        }
        long j4 = this.bytesRemaining;
        if (j4 == 0) {
            return -1;
        }
        if (j4 != -1) {
            i5 = (int) Math.min(i5, j4);
        }
        InputStream inputStream = this.input;
        if (inputStream == null || (i6 = inputStream.read(bArr, i4, i5)) == -1) {
            return -1;
        }
        long j5 = this.bytesRemaining;
        if (j5 != -1) {
            this.bytesRemaining = j5 - ((long) i6);
        }
        DataSpec dataSpec = this.transferSpec;
        if (dataSpec != null) {
            Iterator<T> it = this.listeners.iterator();
            while (it.hasNext()) {
                ((TransferListener) it.next()).onBytesTransferred(this, dataSpec, true, i6);
            }
        }
        return i6;
    }
}
