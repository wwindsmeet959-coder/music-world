package p053o;

import A.w;
import D2.c;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import p064q2.a;
import p064q2.g;

/* JADX INFO: loaded from: classes.dex */
public abstract class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f9372a = 0;

    static {
        a.c(g.f10126e, i0.f9357e);
    }

    /* JADX WARN: Type inference failed for: r10v3, types: [D2.c, E2.m] */
    /* JADX WARN: Type inference failed for: r11v3, types: [D2.c, E2.m] */
    /* JADX WARN: Type inference failed for: r8v5, types: [D2.c, E2.m] */
    public static final b0 a(h0 h0Var, n0 n0Var, String str, C0127p c0127p, int i4) {
        a0 a0Var;
        int i5 = (i4 & 14) ^ 6;
        boolean z3 = true;
        boolean z4 = (i5 > 4 && c0127p.g(h0Var)) || (i4 & 6) == 4;
        Object objL = c0127p.L();
        Object obj = C0119l.f2024a;
        if (z4 || objL == obj) {
            objL = new b0(h0Var, n0Var, str);
            c0127p.f0(objL);
        }
        b0 b0Var = (b0) objL;
        if ((i5 <= 4 || !c0127p.g(h0Var)) && (i4 & 6) != 4) {
            z3 = false;
        }
        boolean zI = c0127p.i(b0Var) | z3;
        Object objL2 = c0127p.L();
        if (zI || objL2 == obj) {
            objL2 = new w(h0Var, b0Var, 20);
            c0127p.f0(objL2);
        }
        C0103d.c(b0Var, (c) objL2, c0127p);
        if (h0Var.g() && (a0Var = (a0) b0Var.f9290b.getValue()) != null) {
            ?? r8 = a0Var.f9279f;
            h0 h0Var2 = b0Var.f9291c;
            a0Var.f9277d.g(r8.invoke(h0Var2.f().f9294a), a0Var.f9279f.invoke(h0Var2.f().f9295b), (InterfaceC0664z) a0Var.f9278e.invoke(h0Var2.f()));
        }
        return b0Var;
    }

    public static final d0 b(h0 h0Var, Float f4, Float f5, m0 m0Var, C0127p c0127p) {
        n0 n0Var = o0.f9387a;
        boolean zG = c0127p.g(h0Var);
        Object objL = c0127p.L();
        Object obj = C0119l.f2024a;
        if (zG || objL == obj) {
            r rVar = (r) Y.f9248l.invoke(f5);
            rVar.d();
            objL = new d0(h0Var, f4, rVar, n0Var);
            c0127p.f0(objL);
        }
        d0 d0Var = (d0) objL;
        if (h0Var.g()) {
            d0Var.g(f4, f5, m0Var);
        } else {
            d0Var.h(f5, m0Var);
        }
        boolean zG2 = c0127p.g(h0Var) | c0127p.g(d0Var);
        Object objL2 = c0127p.L();
        if (zG2 || objL2 == obj) {
            objL2 = new w(h0Var, d0Var, 21);
            c0127p.f0(objL2);
        }
        C0103d.c(d0Var, (c) objL2, c0127p);
        return d0Var;
    }
}
