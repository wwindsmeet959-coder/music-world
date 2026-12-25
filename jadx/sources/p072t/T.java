package p072t;

import J.C0103d;
import J.C0116j0;
import J.W;
import V.o;
import p057p.D0;
import p067r2.u;
import p069s0.G;
import p069s0.I;
import p069s0.InterfaceC0769s;
import p069s0.J;
import p069s0.Q;
import p073t0.e;
import p073t0.f;
import p073t0.g;
import p3.l;

/* JADX INFO: loaded from: classes.dex */
public final class T implements InterfaceC0769s, e, o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0777a f10809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0116j0 f10810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0116j0 f10811c;

    public T(C0777a c0777a) {
        this.f10809a = c0777a;
        W w3 = W.f1975i;
        this.f10810b = C0103d.N(c0777a, w3);
        this.f10811c = C0103d.N(c0777a, w3);
    }

    @Override // p069s0.InterfaceC0769s
    public final I e(J j4, G g4, long j5) {
        C0116j0 c0116j0 = this.f10810b;
        int iD = ((l0) c0116j0.getValue()).d(j4, j4.getLayoutDirection());
        int iA = ((l0) c0116j0.getValue()).a(j4);
        int iC = ((l0) c0116j0.getValue()).c(j4, j4.getLayoutDirection()) + iD;
        int iB = ((l0) c0116j0.getValue()).b(j4) + iA;
        Q qC = g4.c(l.V(-iC, j5, -iB));
        return j4.R(l.A(qC.f10624d + iC, j5), l.z(qC.f10625e + iB, j5), u.f10571d, new D0(iD, iA, 1, qC));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof T) {
            return E2.l.a(((T) obj).f10809a, this.f10809a);
        }
        return false;
    }

    public final void f(f fVar) {
        l0 l0Var = (l0) fVar.c(o0.f10914a);
        C0777a c0777a = this.f10809a;
        this.f10810b.setValue(new A(c0777a, l0Var));
        this.f10811c.setValue(new i0(l0Var, c0777a));
    }

    @Override // p073t0.e
    public final g getKey() {
        return o0.f10914a;
    }

    @Override // p073t0.e
    public final Object getValue() {
        return (l0) this.f10811c.getValue();
    }

    public final int hashCode() {
        return this.f10809a.hashCode();
    }
}
