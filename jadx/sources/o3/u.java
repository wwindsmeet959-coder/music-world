package o3;

import java.io.IOException;
import u3.C0834h;
import u3.J;
import u3.L;

/* JADX INFO: loaded from: classes.dex */
public final class u implements J {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f9692d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9693e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0834h f9694f = new C0834h();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0834h f9695g = new C0834h();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f9696h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ w f9697i;

    public u(w wVar, long j4, boolean z3) {
        this.f9697i = wVar;
        this.f9692d = j4;
        this.f9693e = z3;
    }

    @Override // u3.J
    public final L a() {
        return this.f9697i.f9709k;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j4;
        w wVar = this.f9697i;
        synchronized (wVar) {
            this.f9696h = true;
            C0834h c0834h = this.f9695g;
            j4 = c0834h.f11489e;
            c0834h.S(j4);
            wVar.notifyAll();
        }
        if (j4 > 0) {
            byte[] bArr = i3.b.f8574a;
            this.f9697i.f9700b.j(j4);
        }
        this.f9697i.a();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0089 A[LOOP:0: B:4:0x0010->B:45:0x0089, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x0090 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0093 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x0094  */
    /* JADX WARN: Code duplicated, block: B:72:0x008c A[SYNTHETIC] */
    @Override // u3.J
    public final long m(C0834h c0834h, long j4) throws Throwable {
        int i4;
        Throwable b4;
        boolean z3;
        long jM;
        E2.l.e("sink", c0834h);
        long j5 = 0;
        if (j4 < 0) {
            throw new IllegalArgumentException(p046m0.a.e("byteCount < 0: ", j4).toString());
        }
        while (true) {
            w wVar = this.f9697i;
            synchronized (wVar) {
                wVar.f9709k.h();
                try {
                    synchronized (wVar) {
                        i4 = wVar.f9711m;
                    }
                    if (z3) {
                        if (jM != -1) {
                            return jM;
                        }
                        if (b4 == null) {
                            return -1L;
                        }
                        throw b4;
                    }
                    j5 = 0;
                } catch (Throwable th) {
                    wVar.f9709k.k();
                    throw th;
                }
            }
            if (i4 == 0 || this.f9693e) {
                b4 = null;
            } else {
                b4 = wVar.f9712n;
                if (b4 == null) {
                    synchronized (wVar) {
                        int i5 = wVar.f9711m;
                        B.j.r(i5);
                        b4 = new B(i5);
                    }
                }
            }
            if (this.f9696h) {
                throw new IOException("stream closed");
            }
            C0834h c0834h2 = this.f9695g;
            long j6 = c0834h2.f11489e;
            z3 = false;
            if (j6 > j5) {
                jM = c0834h2.m(c0834h, Math.min(j4, j6));
                long j7 = wVar.f9701c + jM;
                wVar.f9701c = j7;
                long j8 = j7 - wVar.f9702d;
                if (b4 == null && j8 >= wVar.f9700b.f9662s.a() / 2) {
                    wVar.f9700b.u(wVar.f9699a, j8);
                    wVar.f9702d = wVar.f9701c;
                }
            } else {
                if (!this.f9693e && b4 == null) {
                    wVar.k();
                    z3 = true;
                }
                jM = -1;
            }
            wVar.f9709k.k();
            if (z3) {
                if (jM != -1) {
                    return jM;
                }
                if (b4 == null) {
                    return -1L;
                }
                throw b4;
            }
            j5 = 0;
        }
    }
}
