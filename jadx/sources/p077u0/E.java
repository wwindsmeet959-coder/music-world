package p077u0;

import E2.l;
import java.util.HashMap;
import java.util.Map;
import p000a.a;
import p005b0.c;
import p009c0.M;
import p067r2.x;
import p069s0.A;
import p069s0.AbstractC0754c;
import p069s0.C0765n;
import p069s0.Q;

/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q f11150a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11153d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11154e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InterfaceC0802a f11155f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f11157h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f11151b = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f11156g = new HashMap();

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: u0.a */
    /* JADX WARN: Multi-variable type inference failed */
    public E(InterfaceC0802a interfaceC0802a, int i4) {
        this.f11157h = i4;
        this.f11150a = (Q) interfaceC0802a;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [D2.e, E2.j] */
    /* JADX WARN: Type inference failed for: r8v5, types: [s0.Q, u0.a] */
    public static final void a(E e4, C0765n c0765n, int i4, Z z3) {
        e4.getClass();
        float f4 = i4;
        long jP = a.P(f4, f4);
        while (true) {
            switch (e4.f11157h) {
                case 0:
                    M m4 = Z.f11280H;
                    jP = z3.n1(jP, true);
                    break;
                default:
                    O oT0 = z3.T0();
                    l.b(oT0);
                    long j4 = oT0.f11240p;
                    jP = c.h(a.P((int) (j4 >> 32), (int) (j4 & 4294967295L)), jP);
                    break;
            }
            z3 = z3.f11292q;
            l.b(z3);
            if (z3.equals(e4.f11150a.v())) {
                int iRound = Math.round(c0765n instanceof C0765n ? c.e(jP) : c.d(jP));
                HashMap map = e4.f11156g;
                if (map.containsKey(c0765n)) {
                    int iIntValue = ((Number) x.l(c0765n, map)).intValue();
                    C0765n c0765n2 = AbstractC0754c.f10648a;
                    iRound = ((Number) c0765n.f10665a.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iRound))).intValue();
                }
                map.put(c0765n, Integer.valueOf(iRound));
                return;
            }
            if (e4.b(z3).containsKey(c0765n)) {
                float fC = e4.c(z3, c0765n);
                jP = a.P(fC, fC);
            }
        }
    }

    public final Map b(Z z3) {
        switch (this.f11157h) {
            case 0:
                return z3.E0().l();
            default:
                O oT0 = z3.T0();
                l.b(oT0);
                return oT0.E0().l();
        }
    }

    public final int c(Z z3, C0765n c0765n) {
        switch (this.f11157h) {
            case 0:
                return z3.z0(c0765n);
            default:
                O oT0 = z3.T0();
                l.b(oT0);
                return oT0.z0(c0765n);
        }
    }

    public final boolean d() {
        return this.f11152c || this.f11153d || this.f11154e;
    }

    public final boolean e() {
        h();
        return this.f11155f != null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [s0.Q, u0.a] */
    public final void f() {
        this.f11151b = true;
        ?? r0 = this.f11150a;
        InterfaceC0802a interfaceC0802aB = r0.B();
        if (interfaceC0802aB == null) {
            return;
        }
        if (this.f11152c) {
            interfaceC0802aB.requestLayout();
        }
        if (this.f11153d) {
            r0.g0();
        }
        if (this.f11154e) {
            r0.requestLayout();
        }
        interfaceC0802aB.l().f();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [s0.Q, u0.a] */
    public final void g() {
        HashMap map = this.f11156g;
        map.clear();
        A a3 = new A(2, this);
        ?? r4 = this.f11150a;
        r4.z(a3);
        map.putAll(b(r4.v()));
        this.f11151b = false;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [s0.Q, u0.a] */
    /* JADX WARN: Type inference failed for: r1v1, types: [u0.a] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public final void h() {
        InterfaceC0802a interfaceC0802a;
        E eL;
        E eL2;
        boolean zD = d();
        ?? r4 = this.f11150a;
        ?? r5 = r4;
        if (!zD) {
            InterfaceC0802a interfaceC0802aB = r4.B();
            if (interfaceC0802aB == null) {
                return;
            }
            InterfaceC0802a interfaceC0802a2 = interfaceC0802aB.l().f11155f;
            if (interfaceC0802a2 == null) {
                interfaceC0802a = this.f11155f;
                if (interfaceC0802a != null) {
                    return;
                } else {
                    return;
                }
            }
            boolean zD2 = interfaceC0802a2.l().d();
            r5 = interfaceC0802a2;
            if (!zD2) {
                interfaceC0802a = this.f11155f;
                if (interfaceC0802a != null || interfaceC0802a.l().d()) {
                    return;
                }
                InterfaceC0802a interfaceC0802aB2 = interfaceC0802a.B();
                if (interfaceC0802aB2 != null && (eL2 = interfaceC0802aB2.l()) != null) {
                    eL2.h();
                }
                InterfaceC0802a interfaceC0802aB3 = interfaceC0802a.B();
                r5 = (interfaceC0802aB3 == null || (eL = interfaceC0802aB3.l()) == null) ? 0 : eL.f11155f;
            }
        }
        this.f11155f = r5;
    }
}
