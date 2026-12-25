package T;

import A.J;
import J.Y;

/* JADX INFO: renamed from: T.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0184c extends C0185d {
    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    public C0184c(int i4, n nVar) {
        D2.c j4;
        synchronized (p.f3300b) {
            ?? r4 = p.f3306h;
            E2.l.e("<this>", r4);
            j4 = (D2.c) (r4.size() == 1 ? r4.get(0) : null);
            j4 = j4 == null ? new J(9, r4) : j4;
        }
        super(i4, nVar, null, j4);
    }

    @Override // T.C0185d
    public final C0185d B(D2.c cVar, D2.c cVar2) {
        return (C0185d) ((i) p.f(new Y(1, new C0182a(cVar, cVar2, 0))));
    }

    @Override // T.C0185d, T.i
    public final void c() {
        synchronized (p.f3300b) {
            int i4 = this.f3278d;
            if (i4 >= 0) {
                p.u(i4);
                this.f3278d = -1;
            }
        }
    }

    @Override // T.C0185d, T.i
    public final void k() {
        u.g();
        throw null;
    }

    @Override // T.C0185d, T.i
    public final void l() {
        u.g();
        throw null;
    }

    @Override // T.C0185d, T.i
    public final void m() {
        p.a();
    }

    @Override // T.C0185d, T.i
    public final i t(D2.c cVar) {
        return (i) p.f(new Y(1, new C0183b(0, cVar)));
    }

    @Override // T.C0185d
    public final u v() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }
}
