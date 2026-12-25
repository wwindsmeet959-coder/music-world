package H1;

import u3.InterfaceC0836j;
import u3.v;

/* JADX INFO: loaded from: classes.dex */
public final class p extends n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p3.l f1487d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1488e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InterfaceC0836j f1489f;

    public p(InterfaceC0836j interfaceC0836j, p3.l lVar) {
        this.f1487d = lVar;
        this.f1489f = interfaceC0836j;
    }

    @Override // H1.n, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f1488e = true;
        InterfaceC0836j interfaceC0836j = this.f1489f;
        if (interfaceC0836j != null) {
            S1.e.a(interfaceC0836j);
        }
    }

    @Override // H1.n
    public final p3.l f() {
        return this.f1487d;
    }

    @Override // H1.n
    public final synchronized InterfaceC0836j i() {
        InterfaceC0836j interfaceC0836j;
        try {
            if (this.f1488e) {
                throw new IllegalStateException("closed");
            }
            interfaceC0836j = this.f1489f;
            if (interfaceC0836j == null) {
                v vVar = u3.o.f11508a;
                E2.l.b(null);
                vVar.k(null);
                throw null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return interfaceC0836j;
    }
}
