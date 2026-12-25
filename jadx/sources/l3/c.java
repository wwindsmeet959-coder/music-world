package l3;

import F.F;
import java.io.IOException;
import java.net.ProtocolException;
import u3.C0834h;
import u3.J;
import u3.q;

/* JADX INFO: loaded from: classes.dex */
public final class c extends q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f8861e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f8862f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8863g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f8864h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f8865i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ F f8866j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(F f4, J j4, long j5) {
        super(j4);
        E2.l.e("delegate", j4);
        this.f8866j = f4;
        this.f8861e = j5;
        this.f8863g = true;
        if (j5 == 0) {
            b(null);
        }
    }

    public final IOException b(IOException iOException) {
        if (this.f8864h) {
            return iOException;
        }
        this.f8864h = true;
        F f4 = this.f8866j;
        if (iOException == null && this.f8863g) {
            this.f8863g = false;
            f4.getClass();
            E2.l.e("call", (h) f4.f897b);
        }
        return f4.a(true, false, iOException);
    }

    @Override // u3.q, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f8865i) {
            return;
        }
        this.f8865i = true;
        try {
            super.close();
            b(null);
        } catch (IOException e4) {
            throw b(e4);
        }
    }

    @Override // u3.q, u3.J
    public final long m(C0834h c0834h, long j4) throws IOException {
        E2.l.e("sink", c0834h);
        if (this.f8865i) {
            throw new IllegalStateException("closed");
        }
        try {
            long jM = this.f11510d.m(c0834h, j4);
            if (this.f8863g) {
                this.f8863g = false;
                F f4 = this.f8866j;
                f4.getClass();
                E2.l.e("call", (h) f4.f897b);
            }
            if (jM == -1) {
                b(null);
                return -1L;
            }
            long j5 = this.f8862f + jM;
            long j6 = this.f8861e;
            if (j6 == -1 || j5 <= j6) {
                this.f8862f = j5;
                if (j5 == j6) {
                    b(null);
                }
                return jM;
            }
            throw new ProtocolException("expected " + j6 + " bytes but received " + j5);
        } catch (IOException e4) {
            throw b(e4);
        }
    }
}
