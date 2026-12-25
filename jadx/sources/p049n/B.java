package p049n;

import A.J;
import J.C0119l;
import J.C0127p;
import J.X0;
import p009c0.C0518u;
import p012d0.c;
import p053o.AbstractC0644e;
import p053o.AbstractC0647h;
import p053o.InterfaceC0651l;
import p053o.S;
import p053o.m0;
import p053o.n0;
import p053o.o0;

/* JADX INFO: loaded from: classes.dex */
public abstract class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final S f9021a = AbstractC0644e.l(0.0f, 0.0f, null, 7);

    public static final X0 a(long j4, m0 m0Var, String str, C0127p c0127p, int i4) {
        InterfaceC0651l interfaceC0651l = m0Var;
        if ((i4 & 2) != 0) {
            interfaceC0651l = f9021a;
        }
        InterfaceC0651l interfaceC0651l2 = interfaceC0651l;
        boolean zG = c0127p.g(C0518u.g(j4));
        Object objL = c0127p.L();
        if (zG || objL == C0119l.f2024a) {
            c cVarG = C0518u.g(j4);
            g gVar = g.f9048g;
            J j5 = new J(18, cVarG);
            n0 n0Var = o0.f9387a;
            n0 n0Var2 = new n0(gVar, j5);
            c0127p.f0(n0Var2);
            objL = n0Var2;
        }
        return AbstractC0647h.b(new C0518u(j4), (n0) objL, interfaceC0651l2, null, str, null, c0127p, 24576, 8);
    }
}
