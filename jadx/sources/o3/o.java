package o3;

import V1.Y1;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import u3.C;
import u3.C0834h;
import u3.D;

/* JADX INFO: loaded from: classes.dex */
public final class o implements Closeable {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final A f9644C;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final Y1 f9645A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final LinkedHashSet f9646B;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f9647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f9648e = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f9649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9650g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9651h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f9652i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final k3.e f9653j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final k3.c f9654k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final k3.c f9655l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final k3.c f9656m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final z f9657n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f9658o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f9659p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f9660q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f9661r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final A f9662s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public A f9663t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f9664u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f9665v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f9666w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f9667x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Socket f9668y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final x f9669z;

    static {
        A a3 = new A();
        a3.c(7, 65535);
        a3.c(5, 16384);
        f9644C = a3;
    }

    public o(g gVar) {
        this.f9647d = (i) gVar.f9625f;
        String str = (String) gVar.f9622c;
        if (str == null) {
            E2.l.i("connectionName");
            throw null;
        }
        this.f9649f = str;
        this.f9651h = 3;
        k3.e eVar = (k3.e) gVar.f9620a;
        this.f9653j = eVar;
        this.f9654k = eVar.e();
        this.f9655l = eVar.e();
        this.f9656m = eVar.e();
        this.f9657n = z.f9722a;
        A a3 = new A();
        a3.c(7, 16777216);
        this.f9662s = a3;
        A a4 = f9644C;
        this.f9663t = a4;
        this.f9667x = a4.a();
        Socket socket = (Socket) gVar.f9621b;
        if (socket == null) {
            E2.l.i("socket");
            throw null;
        }
        this.f9668y = socket;
        C c4 = (C) gVar.f9624e;
        if (c4 == null) {
            E2.l.i("sink");
            throw null;
        }
        this.f9669z = new x(c4);
        D d4 = (D) gVar.f9623d;
        if (d4 == null) {
            E2.l.i("source");
            throw null;
        }
        this.f9645A = new Y1(this, new s(d4));
        this.f9646B = new LinkedHashSet();
    }

    public final void b(int i4, int i5, IOException iOException) {
        int i6;
        Object[] array;
        B.j.s(i4, "connectionCode");
        B.j.s(i5, "streamCode");
        byte[] bArr = i3.b.f8574a;
        try {
            i(i4);
        } catch (IOException unused) {
        }
        synchronized (this) {
            if (this.f9648e.isEmpty()) {
                array = null;
            } else {
                array = this.f9648e.values().toArray(new w[0]);
                this.f9648e.clear();
            }
        }
        w[] wVarArr = (w[]) array;
        if (wVarArr != null) {
            for (w wVar : wVarArr) {
                try {
                    wVar.c(iOException, i5);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.f9669z.close();
        } catch (IOException unused3) {
        }
        try {
            this.f9668y.close();
        } catch (IOException unused4) {
        }
        this.f9654k.e();
        this.f9655l.e();
        this.f9656m.e();
    }

    public final synchronized w c(int i4) {
        return (w) this.f9648e.get(Integer.valueOf(i4));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        b(1, 9, null);
    }

    public final synchronized w f(int i4) {
        w wVar;
        wVar = (w) this.f9648e.remove(Integer.valueOf(i4));
        notifyAll();
        return wVar;
    }

    public final void flush() {
        this.f9669z.flush();
    }

    public final void i(int i4) {
        B.j.s(i4, "statusCode");
        synchronized (this.f9669z) {
            synchronized (this) {
                if (this.f9652i) {
                    return;
                }
                this.f9652i = true;
                this.f9669z.i(i3.b.f8574a, this.f9650g, i4);
            }
        }
    }

    public final synchronized void j(long j4) {
        long j5 = this.f9664u + j4;
        this.f9664u = j5;
        long j6 = j5 - this.f9665v;
        if (j6 >= this.f9662s.a() / 2) {
            u(0, j6);
            this.f9665v += j6;
        }
    }

    public final void k(int i4, boolean z3, C0834h c0834h, long j4) {
        long j5;
        long j6;
        int iMin;
        long j7;
        if (j4 == 0) {
            this.f9669z.c(z3, i4, c0834h, 0);
            return;
        }
        while (j4 > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            j5 = this.f9666w;
                            j6 = this.f9667x;
                            if (j5 >= j6) {
                                if (!this.f9648e.containsKey(Integer.valueOf(i4))) {
                                    throw new IOException("stream closed");
                                }
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                iMin = Math.min((int) Math.min(j4, j6 - j5), this.f9669z.f9716f);
                j7 = iMin;
                this.f9666w += j7;
            }
            j4 -= j7;
            this.f9669z.c(z3 && j4 == 0, i4, c0834h, iMin);
        }
    }

    public final void n(int i4, int i5) {
        B.j.s(i5, "errorCode");
        this.f9654k.c(new k(this.f9649f + '[' + i4 + "] writeSynReset", this, i4, i5, 2), 0L);
    }

    public final void u(int i4, long j4) {
        this.f9654k.c(new n(this.f9649f + '[' + i4 + "] windowUpdate", this, i4, j4), 0L);
    }
}
