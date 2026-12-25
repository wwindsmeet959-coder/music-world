package p053o;

import E2.l;
import J.AbstractC0099b;
import J.C0103d;
import J.C0108f0;
import J.C0112h0;
import J.C0116j0;
import J.W;
import J.X0;
import T.t;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements X0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n0 f9306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0116j0 f9307e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0116j0 f9308f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0116j0 f9309g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0116j0 f9310h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0108f0 f9311i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f9312j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0116j0 f9313k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public r f9314l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0112h0 f9315m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f9316n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final S f9317o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ h0 f9318p;

    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object, java.util.Map] */
    public d0(h0 h0Var, Object obj, r rVar, n0 n0Var) {
        this.f9318p = h0Var;
        this.f9306d = n0Var;
        W w3 = W.f1975i;
        C0116j0 c0116j0N = C0103d.N(obj, w3);
        this.f9307e = c0116j0N;
        Object objInvoke = null;
        this.f9308f = C0103d.N(AbstractC0644e.l(0.0f, 0.0f, null, 7), w3);
        this.f9309g = C0103d.N(new Z(d(), n0Var, obj, c0116j0N.getValue(), rVar), w3);
        this.f9310h = C0103d.N(Boolean.TRUE, w3);
        this.f9311i = C0103d.L(-1.0f);
        this.f9313k = C0103d.N(obj, w3);
        this.f9314l = rVar;
        long jC = a().c();
        int i4 = AbstractC0099b.f1987b;
        this.f9315m = new C0112h0(jC);
        Float f4 = (Float) t0.f9412a.get(n0Var);
        if (f4 != null) {
            float fFloatValue = f4.floatValue();
            r rVar2 = (r) n0Var.f9383a.invoke(obj);
            int iB = rVar2.b();
            for (int i5 = 0; i5 < iB; i5++) {
                rVar2.e(fFloatValue, i5);
            }
            objInvoke = this.f9306d.f9384b.invoke(rVar2);
        }
        this.f9317o = AbstractC0644e.l(0.0f, 0.0f, objInvoke, 3);
    }

    public final Z a() {
        return (Z) this.f9309g.getValue();
    }

    public final InterfaceC0664z d() {
        return (InterfaceC0664z) this.f9308f.getValue();
    }

    public final void e() {
        if (this.f9311i.f() == -1.0f) {
            this.f9316n = true;
            boolean zA = l.a(a().f9265c, a().f9266d);
            C0116j0 c0116j0 = this.f9313k;
            if (zA) {
                c0116j0.setValue(a().f9265c);
            } else {
                c0116j0.setValue(a().b(0L));
                this.f9314l = a().f(0L);
            }
        }
    }

    public final void f(Object obj, boolean z3) {
        C0116j0 c0116j0 = this.f9307e;
        boolean zA = l.a(null, c0116j0.getValue());
        C0112h0 c0112h0 = this.f9315m;
        C0116j0 c0116j1 = this.f9309g;
        n0 n0Var = this.f9306d;
        if (zA) {
            c0116j1.setValue(new Z(this.f9317o, n0Var, obj, obj, this.f9314l.c()));
            this.f9312j = true;
            c0112h0.i(a().c());
            return;
        }
        InterfaceC0664z interfaceC0664zD = (!z3 || this.f9316n || (d() instanceof S)) ? d() : this.f9317o;
        h0 h0Var = this.f9318p;
        long jMax = 0;
        c0116j1.setValue(new Z(h0Var.e() <= 0 ? interfaceC0664zD : new T(interfaceC0664zD, h0Var.e()), n0Var, obj, c0116j0.getValue(), this.f9314l));
        c0112h0.i(a().c());
        this.f9312j = false;
        Boolean bool = Boolean.TRUE;
        C0116j0 c0116j2 = h0Var.f9353h;
        c0116j2.setValue(bool);
        if (h0Var.g()) {
            t tVar = h0Var.f9354i;
            int size = tVar.size();
            for (int i4 = 0; i4 < size; i4++) {
                d0 d0Var = (d0) tVar.get(i4);
                jMax = Math.max(jMax, d0Var.f9315m.f());
                d0Var.e();
            }
            c0116j2.setValue(Boolean.FALSE);
        }
    }

    public final void g(Object obj, Object obj2, InterfaceC0664z interfaceC0664z) {
        this.f9307e.setValue(obj2);
        this.f9308f.setValue(interfaceC0664z);
        if (l.a(a().f9266d, obj) && l.a(a().f9265c, obj2)) {
            return;
        }
        f(obj, false);
    }

    @Override // J.X0
    public final Object getValue() {
        return this.f9313k.getValue();
    }

    public final void h(Object obj, InterfaceC0664z interfaceC0664z) {
        if (this.f9312j && l.a(obj, null)) {
            return;
        }
        C0116j0 c0116j0 = this.f9307e;
        boolean zA = l.a(c0116j0.getValue(), obj);
        C0108f0 c0108f0 = this.f9311i;
        if (zA && c0108f0.f() == -1.0f) {
            return;
        }
        c0116j0.setValue(obj);
        this.f9308f.setValue(interfaceC0664z);
        float f4 = c0108f0.f();
        C0116j0 c0116j1 = this.f9313k;
        Object value = f4 == -3.0f ? obj : c0116j1.getValue();
        C0116j0 c0116j2 = this.f9310h;
        f(value, !((Boolean) c0116j2.getValue()).booleanValue());
        c0116j2.setValue(Boolean.valueOf(c0108f0.f() == -3.0f));
        if (c0108f0.f() >= 0.0f) {
            c0116j1.setValue(a().b((long) (c0108f0.f() * a().c())));
        } else if (c0108f0.f() == -3.0f) {
            c0116j1.setValue(obj);
        }
        this.f9312j = false;
        c0108f0.i(-1.0f);
    }

    public final String toString() {
        return "current value: " + this.f9313k.getValue() + ", target: " + this.f9307e.getValue() + ", spec: " + d();
    }
}
