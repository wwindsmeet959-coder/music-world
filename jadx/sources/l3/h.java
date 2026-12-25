package l3;

import F.F;
import h3.s;
import h3.u;
import h3.w;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p028h1.C0603m;
import p067r2.r;
import p3.n;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Cloneable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s f8881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u f8882e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f8883f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g f8884g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f8885h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f8886i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public d f8887j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public j f8888k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public F f8889l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f8890m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f8891n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f8892o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public volatile boolean f8893p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile F f8894q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile j f8895r;

    public h(s sVar, u uVar) {
        E2.l.e("client", sVar);
        E2.l.e("originalRequest", uVar);
        this.f8881d = sVar;
        this.f8882e = uVar;
        this.f8883f = (k) sVar.f8300e.f30e;
        sVar.f8303h.getClass();
        g gVar = new g(this);
        gVar.g(sVar.f8320y, TimeUnit.MILLISECONDS);
        this.f8884g = gVar;
        this.f8885h = new AtomicBoolean();
        this.f8892o = true;
    }

    public static final String a(h hVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(hVar.f8893p ? "canceled " : "");
        sb.append("call");
        sb.append(" to ");
        sb.append(hVar.f8882e.f8330a.g());
        return sb.toString();
    }

    public final void b(j jVar) {
        byte[] bArr = i3.b.f8574a;
        if (this.f8888k != null) {
            throw new IllegalStateException("Check failed.");
        }
        this.f8888k = jVar;
        jVar.f8911p.add(new f(this, this.f8886i));
    }

    public final IOException c(IOException iOException) {
        IOException interruptedIOException;
        Socket socketJ;
        byte[] bArr = i3.b.f8574a;
        j jVar = this.f8888k;
        if (jVar != null) {
            synchronized (jVar) {
                socketJ = j();
            }
            if (this.f8888k == null) {
                if (socketJ != null) {
                    i3.b.e(socketJ);
                }
            } else if (socketJ != null) {
                throw new IllegalStateException("Check failed.");
            }
        }
        if (this.f8884g.i()) {
            interruptedIOException = new InterruptedIOException("timeout");
            if (iOException != null) {
                interruptedIOException.initCause(iOException);
            }
        } else {
            interruptedIOException = iOException;
        }
        if (iOException != null) {
            E2.l.b(interruptedIOException);
        }
        return interruptedIOException;
    }

    public final Object clone() {
        return new h(this.f8881d, this.f8882e);
    }

    public final void d() {
        Socket socket;
        if (this.f8893p) {
            return;
        }
        this.f8893p = true;
        F f4 = this.f8894q;
        if (f4 != null) {
            ((m3.d) f4.f899d).cancel();
        }
        j jVar = this.f8895r;
        if (jVar == null || (socket = jVar.f8898c) == null) {
            return;
        }
        i3.b.e(socket);
    }

    public final w e() {
        if (!this.f8885h.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        this.f8884g.h();
        n nVar = n.f10053a;
        this.f8886i = n.f10053a.g();
        try {
            C0603m c0603m = this.f8881d.f8299d;
            synchronized (c0603m) {
                ((ArrayDeque) c0603m.f8136g).add(this);
            }
            w wVarG = g();
            C0603m c0603m2 = this.f8881d.f8299d;
            c0603m2.getClass();
            c0603m2.c((ArrayDeque) c0603m2.f8136g, this);
            return wVarG;
        } catch (Throwable th) {
            C0603m c0603m3 = this.f8881d.f8299d;
            c0603m3.getClass();
            c0603m3.c((ArrayDeque) c0603m3.f8136g, this);
            throw th;
        }
    }

    public final void f(boolean z3) {
        F f4;
        synchronized (this) {
            if (!this.f8892o) {
                throw new IllegalStateException("released");
            }
        }
        if (z3 && (f4 = this.f8894q) != null) {
            ((m3.d) f4.f899d).cancel();
            ((h) f4.f897b).h(f4, true, true, null);
        }
        this.f8889l = null;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0085  */
    public final w g() throws Throwable {
        ArrayList arrayList = new ArrayList();
        r.B(this.f8881d.f8301f, arrayList);
        arrayList.add(new m3.a(this.f8881d));
        arrayList.add(new m3.a(this.f8881d.f8308m));
        this.f8881d.getClass();
        arrayList.add(new j3.b());
        arrayList.add(a.f8855a);
        r.B(this.f8881d.f8302g, arrayList);
        arrayList.add(new m3.b());
        u uVar = this.f8882e;
        s sVar = this.f8881d;
        boolean z3 = false;
        try {
            w wVarB = new m3.f(this, arrayList, 0, null, uVar, sVar.f8321z, sVar.f8296A, sVar.f8297B).b(this.f8882e);
            if (this.f8893p) {
                i3.b.d(wVarB);
                throw new IOException("Canceled");
            }
            i(null);
            return wVarB;
        } catch (IOException e4) {
            try {
                IOException iOExceptionI = i(e4);
                E2.l.c("null cannot be cast to non-null type kotlin.Throwable", iOExceptionI);
                throw iOExceptionI;
            } catch (Throwable th) {
                th = th;
                z3 = true;
                if (!z3) {
                    i(null);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            if (!z3) {
                i(null);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0020 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0022 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:8:0x0013, B:17:0x0022, B:19:0x0026, B:20:0x0028, B:22:0x002c, B:27:0x0035, B:29:0x0039, B:14:0x001c), top: B:53:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0026 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:8:0x0013, B:17:0x0022, B:19:0x0026, B:20:0x0028, B:22:0x002c, B:27:0x0035, B:29:0x0039, B:14:0x001c), top: B:53:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0032  */
    public final IOException h(F f4, boolean z3, boolean z4, IOException iOException) {
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        E2.l.e("exchange", f4);
        if (!f4.equals(this.f8894q)) {
            return iOException;
        }
        synchronized (this) {
            z5 = false;
            if (z3) {
                try {
                    if (this.f8890m) {
                        if (z3) {
                            this.f8890m = false;
                        }
                        if (z4) {
                            this.f8891n = false;
                        }
                        z7 = this.f8890m;
                        if (z7) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        if (!z7) {
                            z5 = true;
                        }
                        z6 = z5;
                        z5 = z8;
                    } else if (z4 || !this.f8891n) {
                        z6 = false;
                    } else {
                        if (z3) {
                            this.f8890m = false;
                        }
                        if (z4) {
                            this.f8891n = false;
                        }
                        z7 = this.f8890m;
                        if (z7 || this.f8891n) {
                            z8 = false;
                        } else {
                            z8 = true;
                        }
                        if (!z7 && !this.f8891n && !this.f8892o) {
                            z5 = true;
                        }
                        z6 = z5;
                        z5 = z8;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                if (z4) {
                }
                z6 = false;
            }
        }
        if (z5) {
            this.f8894q = null;
            j jVar = this.f8888k;
            if (jVar != null) {
                synchronized (jVar) {
                    jVar.f8908m++;
                }
            }
        }
        return z6 ? c(iOException) : iOException;
    }

    public final IOException i(IOException iOException) {
        boolean z3;
        synchronized (this) {
            z3 = false;
            if (this.f8892o) {
                this.f8892o = false;
                if (!this.f8890m && !this.f8891n) {
                    z3 = true;
                }
            }
        }
        return z3 ? c(iOException) : iOException;
    }

    public final Socket j() {
        j jVar = this.f8888k;
        E2.l.b(jVar);
        byte[] bArr = i3.b.f8574a;
        ArrayList arrayList = jVar.f8911p;
        Iterator it = arrayList.iterator();
        int i4 = 0;
        while (true) {
            if (!it.hasNext()) {
                i4 = -1;
                break;
            }
            if (E2.l.a(((Reference) it.next()).get(), this)) {
                break;
            }
            i4++;
        }
        if (i4 == -1) {
            throw new IllegalStateException("Check failed.");
        }
        arrayList.remove(i4);
        this.f8888k = null;
        if (arrayList.isEmpty()) {
            jVar.f8912q = System.nanoTime();
            k kVar = this.f8883f;
            kVar.getClass();
            byte[] bArr2 = i3.b.f8574a;
            boolean z3 = jVar.f8905j;
            k3.c cVar = kVar.f8914b;
            if (z3) {
                jVar.f8905j = true;
                ConcurrentLinkedQueue concurrentLinkedQueue = kVar.f8916d;
                concurrentLinkedQueue.remove(jVar);
                if (concurrentLinkedQueue.isEmpty()) {
                    cVar.a();
                }
                Socket socket = jVar.f8899d;
                E2.l.b(socket);
                return socket;
            }
            cVar.c(kVar.f8915c, 0L);
        }
        return null;
    }
}
