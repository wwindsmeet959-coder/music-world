package o3;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f9700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f9701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f9702d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f9703e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f9704f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayDeque f9705g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f9706h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final u f9707i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final t f9708j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final v f9709k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final v f9710l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9711m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public IOException f9712n;

    public w(int i4, o oVar, boolean z3, boolean z4, h3.m mVar) {
        E2.l.e("connection", oVar);
        this.f9699a = i4;
        this.f9700b = oVar;
        this.f9704f = oVar.f9663t.a();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f9705g = arrayDeque;
        this.f9707i = new u(this, oVar.f9662s.a(), z4);
        this.f9708j = new t(this, z3);
        this.f9709k = new v(this);
        this.f9710l = new v(this);
        if (mVar == null) {
            if (!g()) {
                throw new IllegalStateException("remotely-initiated streams should have headers");
            }
        } else {
            if (g()) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
            }
            arrayDeque.add(mVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x001b  */
    public final void a() {
        boolean z3;
        boolean zH;
        byte[] bArr = i3.b.f8574a;
        synchronized (this) {
            try {
                u uVar = this.f9707i;
                if (uVar.f9693e || !uVar.f9696h) {
                    z3 = false;
                } else {
                    t tVar = this.f9708j;
                    if (tVar.f9688d || tVar.f9690f) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                }
                zH = h();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z3) {
            c(null, 9);
        } else {
            if (zH) {
                return;
            }
            this.f9700b.f(this.f9699a);
        }
    }

    public final void b() throws IOException {
        t tVar = this.f9708j;
        if (tVar.f9690f) {
            throw new IOException("stream closed");
        }
        if (tVar.f9688d) {
            throw new IOException("stream finished");
        }
        if (this.f9711m != 0) {
            IOException iOException = this.f9712n;
            if (iOException != null) {
                throw iOException;
            }
            int i4 = this.f9711m;
            B.j.r(i4);
            throw new B(i4);
        }
    }

    public final void c(IOException iOException, int i4) {
        B.j.s(i4, "rstStatusCode");
        if (d(iOException, i4)) {
            o oVar = this.f9700b;
            oVar.getClass();
            B.j.s(i4, "statusCode");
            oVar.f9669z.n(this.f9699a, i4);
        }
    }

    public final boolean d(IOException iOException, int i4) {
        byte[] bArr = i3.b.f8574a;
        synchronized (this) {
            if (this.f9711m != 0) {
                return false;
            }
            this.f9711m = i4;
            this.f9712n = iOException;
            notifyAll();
            if (this.f9707i.f9693e && this.f9708j.f9688d) {
                return false;
            }
            this.f9700b.f(this.f9699a);
            return true;
        }
    }

    public final void e(int i4) {
        B.j.s(i4, "errorCode");
        if (d(null, i4)) {
            this.f9700b.n(this.f9699a, i4);
        }
    }

    public final t f() {
        synchronized (this) {
            if (!this.f9706h && !g()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.f9708j;
    }

    public final boolean g() {
        boolean z3 = (this.f9699a & 1) == 1;
        this.f9700b.getClass();
        return true == z3;
    }

    public final synchronized boolean h() {
        if (this.f9711m != 0) {
            return false;
        }
        u uVar = this.f9707i;
        if (uVar.f9693e || uVar.f9696h) {
            t tVar = this.f9708j;
            if ((tVar.f9688d || tVar.f9690f) && this.f9706h) {
                return false;
            }
        }
        return true;
    }

    public final void i(h3.m mVar, boolean z3) {
        boolean zH;
        E2.l.e("headers", mVar);
        byte[] bArr = i3.b.f8574a;
        synchronized (this) {
            try {
                if (this.f9706h && z3) {
                    this.f9707i.getClass();
                } else {
                    this.f9706h = true;
                    this.f9705g.add(mVar);
                }
                if (z3) {
                    this.f9707i.f9693e = true;
                }
                zH = h();
                notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zH) {
            return;
        }
        this.f9700b.f(this.f9699a);
    }

    public final synchronized void j(int i4) {
        B.j.s(i4, "errorCode");
        if (this.f9711m == 0) {
            this.f9711m = i4;
            notifyAll();
        }
    }

    public final void k() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }
}
