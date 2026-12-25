package G;

import J.C0103d;
import J.C0127p;
import J.InterfaceC0124n0;
import p072t.AbstractC0790n;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: loaded from: classes.dex */
public final class w extends E2.m implements D2.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1269e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ D2.e f1270f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w(D2.e eVar, int i4) {
        super(2);
        this.f1269e = i4;
        this.f1270f = eVar;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1269e) {
            case 0:
                C0127p c0127p = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p.C()) {
                    c0127p.Q();
                } else {
                    V.q qVarE = androidx.compose.foundation.layout.a.e(I.e.f1555d);
                    p069s0.H hE = AbstractC0790n.e(V.b.f3661d, false);
                    int i4 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
                    V.q qVarD = V.a.d(c0127p, qVarE);
                    InterfaceC0812k.f11355c.getClass();
                    C0810i c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, hE);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
                    C0809h c0809h = C0811j.f11352g;
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i4))) {
                        p046m0.a.h(i4, c0127p, i4, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD);
                    this.f1270f.invoke(c0127p, 0);
                    c0127p.q(true);
                }
                break;
            default:
                C0127p c0127p2 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p2.C()) {
                    c0127p2.Q();
                } else {
                    V.q qVarE2 = androidx.compose.foundation.layout.a.e(I.e.f1556e);
                    p069s0.H hE2 = AbstractC0790n.e(V.b.f3661d, false);
                    int i5 = c0127p2.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N2 = c0127p2.n();
                    V.q qVarD2 = V.a.d(c0127p2, qVarE2);
                    InterfaceC0812k.f11355c.getClass();
                    C0810i c0810i2 = C0811j.f11347b;
                    c0127p2.Z();
                    if (c0127p2.f2058O) {
                        c0127p2.m(c0810i2);
                    } else {
                        c0127p2.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p2, hE2);
                    C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N2);
                    C0809h c0809h2 = C0811j.f11352g;
                    if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i5))) {
                        p046m0.a.h(i5, c0127p2, i5, c0809h2);
                    }
                    C0103d.V(C0811j.f11349d, c0127p2, qVarD2);
                    this.f1270f.invoke(c0127p2, 0);
                    c0127p2.q(true);
                }
                break;
        }
        return p064q2.y.f10150a;
    }
}
