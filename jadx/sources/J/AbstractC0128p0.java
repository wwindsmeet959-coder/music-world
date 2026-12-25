package J;

/* JADX INFO: renamed from: J.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0128p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U f2086a;

    public AbstractC0128p0(D2.a aVar) {
        this.f2086a = new U(aVar);
    }

    public abstract C0130q0 a(Object obj);

    public a1 b() {
        return this.f2086a;
    }

    public final a1 c(C0130q0 c0130q0, a1 a1Var) {
        a1 z3;
        a1 a1Var2 = null;
        a1Var2 = null;
        a1Var2 = null;
        a1Var2 = null;
        a1Var2 = null;
        a1Var2 = null;
        if (a1Var instanceof K) {
            if (c0130q0.f2090d) {
                K k4 = (K) a1Var;
                k4.f1910a.setValue(c0130q0.a());
                a1Var2 = k4;
            }
        } else if (a1Var instanceof Z0) {
            if ((c0130q0.f2088b || c0130q0.f2091e != null) && !c0130q0.f2090d) {
                Z0 z4 = (Z0) a1Var;
                if (E2.l.a(c0130q0.a(), z4.f1982a)) {
                    a1Var2 = z4;
                }
            }
        } else if (a1Var instanceof A) {
            c0130q0.getClass();
            ((A) a1Var).getClass();
        }
        if (a1Var2 != null) {
            return a1Var2;
        }
        if (c0130q0.f2090d) {
            M0 m4 = c0130q0.f2089c;
            if (m4 == null) {
                m4 = W.f1975i;
            }
            z3 = new K(C0103d.N(c0130q0.f2091e, m4));
        } else {
            z3 = new Z0(c0130q0.a());
        }
        return z3;
    }
}
