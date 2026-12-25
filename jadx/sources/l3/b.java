package l3;

import F.F;
import java.io.IOException;
import java.net.ProtocolException;
import u3.C0834h;
import u3.H;
import u3.p;

/* JADX INFO: loaded from: classes.dex */
public final class b extends p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f8856e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8857f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f8858g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f8859h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ F f8860i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(F f4, H h4, long j4) {
        super(h4);
        E2.l.e("delegate", h4);
        this.f8860i = f4;
        this.f8856e = j4;
    }

    @Override // u3.p, u3.H
    public final void O(C0834h c0834h, long j4) throws IOException {
        E2.l.e("source", c0834h);
        if (this.f8859h) {
            throw new IllegalStateException("closed");
        }
        long j5 = this.f8856e;
        if (j5 == -1 || this.f8858g + j4 <= j5) {
            try {
                super.O(c0834h, j4);
                this.f8858g += j4;
                return;
            } catch (IOException e4) {
                throw b(e4);
            }
        }
        throw new ProtocolException("expected " + j5 + " bytes but received " + (this.f8858g + j4));
    }

    public final IOException b(IOException iOException) {
        if (this.f8857f) {
            return iOException;
        }
        this.f8857f = true;
        return this.f8860i.a(false, true, iOException);
    }

    @Override // u3.p, u3.H, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f8859h) {
            return;
        }
        this.f8859h = true;
        long j4 = this.f8856e;
        if (j4 != -1 && this.f8858g != j4) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            super.close();
            b(null);
        } catch (IOException e4) {
            throw b(e4);
        }
    }

    @Override // u3.p, u3.H, java.io.Flushable
    public final void flush() throws IOException {
        try {
            super.flush();
        } catch (IOException e4) {
            throw b(e4);
        }
    }
}
