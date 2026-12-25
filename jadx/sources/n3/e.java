package n3;

import E2.l;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import l3.j;
import l3.m;
import u3.C0834h;

/* JADX INFO: loaded from: classes.dex */
public final class e extends b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f9149g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ m f9150h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(m mVar, long j4) {
        super(mVar);
        this.f9150h = mVar;
        this.f9149g = j4;
        if (j4 == 0) {
            b();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f9140e) {
            return;
        }
        if (this.f9149g != 0 && !i3.b.h(this, TimeUnit.MILLISECONDS)) {
            ((j) this.f9150h.f8921c).k();
            b();
        }
        this.f9140e = true;
    }

    @Override // n3.b, u3.J
    public final long m(C0834h c0834h, long j4) throws IOException {
        l.e("sink", c0834h);
        if (j4 < 0) {
            throw new IllegalArgumentException(p046m0.a.e("byteCount < 0: ", j4).toString());
        }
        if (this.f9140e) {
            throw new IllegalStateException("closed");
        }
        long j5 = this.f9149g;
        if (j5 == 0) {
            return -1L;
        }
        long jM = super.m(c0834h, Math.min(j5, j4));
        if (jM == -1) {
            ((j) this.f9150h.f8921c).k();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            b();
            throw protocolException;
        }
        long j6 = this.f9149g - jM;
        this.f9149g = j6;
        if (j6 == 0) {
            b();
        }
        return jM;
    }
}
