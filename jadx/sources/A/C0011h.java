package A;

import Q2.AbstractC0180y;
import Q2.EnumC0179x;
import android.graphics.Rect;
import android.view.View;
import java.lang.ref.WeakReference;
import p077u0.AbstractC0807f;
import p081v0.AbstractC0871f0;
import p081v0.C0873g0;
import p081v0.I0;
import p090y.J0;

/* JADX INFO: renamed from: A.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0011h implements J0.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C f85a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Q2.B f86b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public H f87c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public T2.E f88d;

    @Override // J0.r
    public final void a() {
        j(null);
    }

    @Override // J0.r
    public final void b(J0.w wVar, J0.w wVar2) {
        H h4 = this.f87c;
        if (h4 != null) {
            boolean z3 = (D0.I.a(h4.f38h.f2272b, wVar2.f2272b) && E2.l.a(h4.f38h.f2273c, wVar2.f2273c)) ? false : true;
            h4.f38h = wVar2;
            int size = h4.f40j.size();
            for (int i4 = 0; i4 < size; i4++) {
                K k4 = (K) ((WeakReference) h4.f40j.get(i4)).get();
                if (k4 != null) {
                    k4.f53g = wVar2;
                }
            }
            D d4 = h4.f43m;
            synchronized (d4.f12c) {
                d4.f19j = null;
                d4.f21l = null;
                d4.f20k = null;
                d4.f22m = null;
                d4.f23n = null;
            }
            if (E2.l.a(wVar, wVar2)) {
                if (z3) {
                    A a3 = h4.f32b;
                    int iE = D0.I.e(wVar2.f2272b);
                    int iD = D0.I.d(wVar2.f2272b);
                    D0.I i5 = h4.f38h.f2273c;
                    int iE2 = i5 != null ? D0.I.e(i5.f627a) : -1;
                    D0.I i6 = h4.f38h.f2273c;
                    a3.x().updateSelection((View) a3.f1e, iE, iD, iE2, i6 != null ? D0.I.d(i6.f627a) : -1);
                    return;
                }
                return;
            }
            if (wVar != null && (!E2.l.a(wVar.f2271a.f655a, wVar2.f2271a.f655a) || (D0.I.a(wVar.f2272b, wVar2.f2272b) && !E2.l.a(wVar.f2273c, wVar2.f2273c)))) {
                A a4 = h4.f32b;
                a4.x().restartInput((View) a4.f1e);
                return;
            }
            int size2 = h4.f40j.size();
            for (int i7 = 0; i7 < size2; i7++) {
                K k5 = (K) ((WeakReference) h4.f40j.get(i7)).get();
                if (k5 != null) {
                    J0.w wVar3 = h4.f38h;
                    A a5 = h4.f32b;
                    if (k5.f57k) {
                        k5.f53g = wVar3;
                        if (k5.f55i) {
                            a5.x().updateExtractedText((View) a5.f1e, k5.f54h, p000a.a.V(wVar3));
                        }
                        D0.I i8 = wVar3.f2273c;
                        int iE3 = i8 != null ? D0.I.e(i8.f627a) : -1;
                        D0.I i9 = wVar3.f2273c;
                        int iD2 = i9 != null ? D0.I.d(i9.f627a) : -1;
                        long j4 = wVar3.f2272b;
                        a5.x().updateSelection((View) a5.f1e, D0.I.e(j4), D0.I.d(j4), iE3, iD2);
                    }
                }
            }
        }
    }

    @Override // J0.r
    public final void c(p005b0.d dVar) {
        Rect rect;
        H h4 = this.f87c;
        if (h4 != null) {
            h4.f42l = new Rect(G2.a.H(dVar.f7062a), G2.a.H(dVar.f7063b), G2.a.H(dVar.f7064c), G2.a.H(dVar.f7065d));
            if (!h4.f40j.isEmpty() || (rect = h4.f42l) == null) {
                return;
            }
            h4.f31a.requestRectangleOnScreen(new Rect(rect));
        }
    }

    @Override // J0.r
    public final void d() {
        I0 i1;
        C c4 = this.f85a;
        if (c4 == null || (i1 = (I0) AbstractC0807f.i(c4, AbstractC0871f0.f11914n)) == null) {
            return;
        }
        ((C0873g0) i1).b();
    }

    @Override // J0.r
    public final void e(J0.w wVar, J0 j4, D0.G g4, p069s0.A a3, p005b0.d dVar, p005b0.d dVar2) {
        H h4 = this.f87c;
        if (h4 != null) {
            D d4 = h4.f43m;
            synchronized (d4.f12c) {
                try {
                    d4.f19j = wVar;
                    d4.f21l = j4;
                    d4.f20k = g4;
                    d4.f22m = dVar;
                    d4.f23n = dVar2;
                    if (d4.f14e || d4.f13d) {
                        d4.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // J0.r
    public final void f() {
        I0 i1;
        C c4 = this.f85a;
        if (c4 == null || (i1 = (I0) AbstractC0807f.i(c4, AbstractC0871f0.f11914n)) == null) {
            return;
        }
        ((C0873g0) i1).a();
    }

    @Override // J0.r
    public final void g(J0.w wVar, J0.m mVar, S.h hVar, p090y.A a3) {
        j(new C0004a(wVar, this, mVar, hVar, a3, 0));
    }

    @Override // J0.r
    public final void h() {
        Q2.B b4 = this.f86b;
        if (b4 != null) {
            b4.b(null);
        }
        this.f86b = null;
        T2.x xVarI = i();
        if (xVarI != null) {
            ((T2.E) xVarI).g();
        }
    }

    public final T2.x i() {
        T2.E e4 = this.f88d;
        if (e4 != null) {
            return e4;
        }
        if (!p094z.d.f12715a) {
            return null;
        }
        T2.E eA = T2.F.a(1, 0, S2.a.f3185f);
        this.f88d = eA;
        return eA;
    }

    public final void j(C0004a c0004a) {
        C c4 = this.f85a;
        if (c4 == null) {
            return;
        }
        this.f86b = c4.f3701p ? AbstractC0180y.q(c4.w0(), null, EnumC0179x.f2999g, new B(c4, new C0010g(c0004a, this, c4, null), null), 1) : null;
    }

    public final void k(C c4) {
        if (this.f85a == c4) {
            this.f85a = null;
            return;
        }
        throw new IllegalStateException(("Expected textInputModifierNode to be " + c4 + " but was " + this.f85a).toString());
    }
}
