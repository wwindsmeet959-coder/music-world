package C;

import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.InterfaceC0124n0;
import p072t.AbstractC0778b;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: renamed from: C.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0019c extends E2.m implements D2.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f459f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ V.q f460g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0030n f461h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0019c(long j4, boolean z3, V.q qVar, InterfaceC0030n interfaceC0030n) {
        super(2);
        this.f458e = j4;
        this.f459f = z3;
        this.f460g = qVar;
        this.f461h = interfaceC0030n;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        C0127p c0127p = (C0127p) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0127p.C()) {
            c0127p.Q();
        } else {
            long j4 = this.f458e;
            J.W w3 = C0119l.f2024a;
            InterfaceC0030n interfaceC0030n = this.f461h;
            boolean z3 = this.f459f;
            if (j4 != 9205357640488583168L) {
                c0127p.V(-837727128);
                p072t.g0 g0Var = z3 ? AbstractC0778b.f10838b : AbstractC0778b.f10837a;
                V.q qVarS = androidx.compose.foundation.layout.a.s(this.f460g, Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)), 0.0f, 0.0f, 12);
                p072t.e0 e0VarB = p072t.d0.b(g0Var, V.b.f3670m, c0127p, 0);
                int i4 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
                V.q qVarD = V.a.d(c0127p, qVarS);
                InterfaceC0812k.f11355c.getClass();
                C0810i c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, e0VarB);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
                C0809h c0809h = C0811j.f11352g;
                if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i4))) {
                    p046m0.a.h(i4, c0127p, i4, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD);
                V.n nVar = V.n.f3688a;
                boolean zI = c0127p.i(interfaceC0030n);
                Object objL = c0127p.L();
                if (zI || objL == w3) {
                    objL = new C0018b(interfaceC0030n, 0);
                    c0127p.f0(objL);
                }
                p3.d.l(nVar, (D2.a) objL, z3, c0127p, 6);
                c0127p.q(true);
                c0127p.q(false);
            } else {
                c0127p.V(-836867312);
                boolean zI2 = c0127p.i(interfaceC0030n);
                Object objL2 = c0127p.L();
                if (zI2 || objL2 == w3) {
                    objL2 = new C0018b(interfaceC0030n, 1);
                    c0127p.f0(objL2);
                }
                p3.d.l(this.f460g, (D2.a) objL2, z3, c0127p, 0);
                c0127p.q(false);
            }
        }
        return p064q2.y.f10150a;
    }
}
