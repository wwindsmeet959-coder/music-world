package H1;

import java.io.Closeable;
import p013d1.r;
import u3.D;
import u3.InterfaceC0836j;
import u3.z;

/* JADX INFO: loaded from: classes.dex */
public final class m extends n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z f1480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u3.o f1481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f1482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Closeable f1483g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1484h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public D f1485i;

    public m(z zVar, u3.o oVar, String str, Closeable closeable) {
        this.f1480d = zVar;
        this.f1481e = oVar;
        this.f1482f = str;
        this.f1483g = closeable;
    }

    @Override // H1.n, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            this.f1484h = true;
            D d4 = this.f1485i;
            if (d4 != null) {
                S1.e.a(d4);
            }
            Closeable closeable = this.f1483g;
            if (closeable != null) {
                S1.e.a(closeable);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // H1.n
    public final p3.l f() {
        return null;
    }

    @Override // H1.n
    public final synchronized InterfaceC0836j i() {
        if (this.f1484h) {
            throw new IllegalStateException("closed");
        }
        D d4 = this.f1485i;
        if (d4 != null) {
            return d4;
        }
        D d5 = r.d(this.f1481e.k(this.f1480d));
        this.f1485i = d5;
        return d5;
    }
}
