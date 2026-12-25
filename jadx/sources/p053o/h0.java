package p053o;

import A.w;
import C.Q;
import E2.l;
import J.AbstractC0099b;
import J.C0103d;
import J.C0112h0;
import J.C0116j0;
import J.C0119l;
import J.C0127p;
import J.C0133s0;
import J.C0144y;
import J.W;
import T.t;
import V2.c;
import p049n.C0639e;

/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M f9346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h0 f9347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9348c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0116j0 f9349d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0116j0 f9350e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0112h0 f9351f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0112h0 f9352g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0116j0 f9353h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final t f9354i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final t f9355j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0116j0 f9356k;

    public h0(M m4, h0 h0Var, String str) {
        this.f9346a = m4;
        this.f9347b = h0Var;
        this.f9348c = str;
        Object objC = c();
        W w3 = W.f1975i;
        this.f9349d = C0103d.N(objC, w3);
        this.f9350e = C0103d.N(new c0(c(), c()), w3);
        int i4 = AbstractC0099b.f1987b;
        this.f9351f = new C0112h0(0L);
        this.f9352g = new C0112h0(Long.MIN_VALUE);
        Boolean bool = Boolean.FALSE;
        this.f9353h = C0103d.N(bool, w3);
        this.f9354i = new t();
        this.f9355j = new t();
        this.f9356k = C0103d.N(bool, w3);
        C0103d.F(new C0639e(this, 1));
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0087  */
    /* JADX WARN: Code duplicated, block: B:41:0x0095  */
    /* JADX WARN: Code duplicated, block: B:45:0x00af  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ba  */
    public final void a(Object obj, C0127p c0127p, int i4) {
        int i5;
        Object objL;
        W w3;
        c cVar;
        boolean zI;
        Object objL2;
        c0127p.X(-1493585151);
        if ((i4 & 6) == 0) {
            i5 = ((i4 & 8) == 0 ? c0127p.g(obj) : c0127p.i(obj) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.g(this) ? 32 : 16;
        }
        if ((i5 & 19) == 18 && c0127p.C()) {
            c0127p.Q();
        } else if (g()) {
            c0127p.V(1823992347);
            c0127p.q(false);
        } else {
            c0127p.V(1822507602);
            l(obj);
            if (l.a(obj, c())) {
                if ((this.f9352g.f() != Long.MIN_VALUE) || ((Boolean) this.f9353h.getValue()).booleanValue()) {
                    c0127p.V(1822738893);
                    objL = c0127p.L();
                    w3 = C0119l.f2024a;
                    if (objL == w3) {
                        C0144y c0144y = new C0144y(C0103d.B(c0127p));
                        c0127p.f0(c0144y);
                        objL = c0144y;
                    }
                    cVar = ((C0144y) objL).f2163d;
                    zI = c0127p.i(cVar) | ((i5 & 112) == 32);
                    objL2 = c0127p.L();
                    if (zI) {
                        objL2 = new w(cVar, this, 18);
                        c0127p.f0(objL2);
                    } else {
                        objL2 = new w(cVar, this, 18);
                        c0127p.f0(objL2);
                    }
                    C0103d.d(cVar, this, (D2.c) objL2, c0127p);
                    c0127p.q(false);
                } else {
                    c0127p.V(1823982427);
                    c0127p.q(false);
                }
            } else {
                c0127p.V(1822738893);
                objL = c0127p.L();
                w3 = C0119l.f2024a;
                if (objL == w3) {
                    C0144y c0144y2 = new C0144y(C0103d.B(c0127p));
                    c0127p.f0(c0144y2);
                    objL = c0144y2;
                }
                cVar = ((C0144y) objL).f2163d;
                zI = c0127p.i(cVar) | ((i5 & 112) == 32);
                objL2 = c0127p.L();
                if (zI || objL2 == w3) {
                    objL2 = new w(cVar, this, 18);
                    c0127p.f0(objL2);
                }
                C0103d.d(cVar, this, (D2.c) objL2, c0127p);
                c0127p.q(false);
            }
            c0127p.q(false);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new Q(i4, 5, this, obj);
        }
    }

    public final long b() {
        t tVar = this.f9354i;
        int size = tVar.size();
        long jMax = 0;
        for (int i4 = 0; i4 < size; i4++) {
            jMax = Math.max(jMax, ((d0) tVar.get(i4)).f9315m.f());
        }
        t tVar2 = this.f9355j;
        int size2 = tVar2.size();
        for (int i5 = 0; i5 < size2; i5++) {
            jMax = Math.max(jMax, ((h0) tVar2.get(i5)).b());
        }
        return jMax;
    }

    public final Object c() {
        return this.f9346a.f9196b.getValue();
    }

    public final boolean d() {
        t tVar = this.f9354i;
        int size = tVar.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((d0) tVar.get(i4)).getClass();
        }
        t tVar2 = this.f9355j;
        int size2 = tVar2.size();
        for (int i5 = 0; i5 < size2; i5++) {
            if (((h0) tVar2.get(i5)).d()) {
                return true;
            }
        }
        return false;
    }

    public final long e() {
        h0 h0Var = this.f9347b;
        return h0Var != null ? h0Var.e() : this.f9351f.f();
    }

    public final c0 f() {
        return (c0) this.f9350e.getValue();
    }

    public final boolean g() {
        return ((Boolean) this.f9356k.getValue()).booleanValue();
    }

    public final void h(long j4, boolean z3) {
        C0112h0 c0112h0 = this.f9352g;
        long jF = c0112h0.f();
        M m4 = this.f9346a;
        if (jF == Long.MIN_VALUE) {
            c0112h0.i(j4);
            m4.f9195a.setValue(Boolean.TRUE);
        } else {
            C0116j0 c0116j0 = m4.f9195a;
            if (!((Boolean) c0116j0.getValue()).booleanValue()) {
                c0116j0.setValue(Boolean.TRUE);
            }
        }
        this.f9353h.setValue(Boolean.FALSE);
        t tVar = this.f9354i;
        int size = tVar.size();
        boolean z4 = true;
        for (int i4 = 0; i4 < size; i4++) {
            d0 d0Var = (d0) tVar.get(i4);
            boolean zBooleanValue = ((Boolean) d0Var.f9310h.getValue()).booleanValue();
            C0116j0 c0116j1 = d0Var.f9310h;
            if (!zBooleanValue) {
                long jC = z3 ? d0Var.a().c() : j4;
                d0Var.f9313k.setValue(d0Var.a().b(jC));
                d0Var.f9314l = d0Var.a().f(jC);
                if (d0Var.a().g(jC)) {
                    c0116j1.setValue(Boolean.TRUE);
                }
            }
            if (!((Boolean) c0116j1.getValue()).booleanValue()) {
                z4 = false;
            }
        }
        t tVar2 = this.f9355j;
        int size2 = tVar2.size();
        for (int i5 = 0; i5 < size2; i5++) {
            h0 h0Var = (h0) tVar2.get(i5);
            if (!l.a(h0Var.f9349d.getValue(), h0Var.c())) {
                h0Var.h(j4, z3);
            }
            if (!l.a(h0Var.f9349d.getValue(), h0Var.c())) {
                z4 = false;
            }
        }
        if (z4) {
            i();
        }
    }

    public final void i() {
        this.f9352g.i(Long.MIN_VALUE);
        M m4 = this.f9346a;
        m4.f9196b.setValue(this.f9349d.getValue());
        if (this.f9347b == null) {
            this.f9351f.i(0L);
        }
        m4.f9195a.setValue(Boolean.FALSE);
        t tVar = this.f9355j;
        int size = tVar.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((h0) tVar.get(i4)).i();
        }
    }

    public final void j() {
        t tVar = this.f9354i;
        int size = tVar.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((d0) tVar.get(i4)).f9311i.i(-2.0f);
        }
        t tVar2 = this.f9355j;
        int size2 = tVar2.size();
        for (int i5 = 0; i5 < size2; i5++) {
            ((h0) tVar2.get(i5)).j();
        }
    }

    public final void k(Object obj, Object obj2) {
        this.f9352g.i(Long.MIN_VALUE);
        M m4 = this.f9346a;
        m4.f9195a.setValue(Boolean.FALSE);
        boolean zG = g();
        C0116j0 c0116j0 = this.f9349d;
        if (!zG || !l.a(c(), obj) || !l.a(c0116j0.getValue(), obj2)) {
            if (!l.a(c(), obj)) {
                m4.f9196b.setValue(obj);
            }
            c0116j0.setValue(obj2);
            this.f9356k.setValue(Boolean.TRUE);
            this.f9350e.setValue(new c0(obj, obj2));
        }
        t tVar = this.f9355j;
        int size = tVar.size();
        for (int i4 = 0; i4 < size; i4++) {
            h0 h0Var = (h0) tVar.get(i4);
            l.c("null cannot be cast to non-null type androidx.compose.animation.core.Transition<kotlin.Any>", h0Var);
            if (h0Var.g()) {
                h0Var.k(h0Var.c(), h0Var.f9349d.getValue());
            }
        }
        t tVar2 = this.f9354i;
        int size2 = tVar2.size();
        for (int i5 = 0; i5 < size2; i5++) {
            ((d0) tVar2.get(i5)).e();
        }
    }

    public final void l(Object obj) {
        C0116j0 c0116j0 = this.f9349d;
        if (l.a(c0116j0.getValue(), obj)) {
            return;
        }
        this.f9350e.setValue(new c0(c0116j0.getValue(), obj));
        if (!l.a(c(), c0116j0.getValue())) {
            this.f9346a.f9196b.setValue(c0116j0.getValue());
        }
        c0116j0.setValue(obj);
        if (this.f9352g.f() == Long.MIN_VALUE) {
            this.f9353h.setValue(Boolean.TRUE);
        }
        j();
    }

    public final String toString() {
        t tVar = this.f9354i;
        int size = tVar.size();
        String str = "Transition animation values: ";
        for (int i4 = 0; i4 < size; i4++) {
            str = str + ((d0) tVar.get(i4)) + ", ";
        }
        return str;
    }
}
