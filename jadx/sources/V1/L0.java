package V1;

import J.C0103d;
import J.C0127p;
import J.InterfaceC0124n0;
import p013d1.AbstractC0551d;
import p072t.AbstractC0778b;
import p072t.AbstractC0785i;
import p072t.AbstractC0796u;
import p072t.C0798w;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: loaded from: classes.dex */
public final class L0 implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f4010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ W1.b f4011e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ W1.a f4012f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f4013g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f4014h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ D2.a f4015i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f4016j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f4017k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ R.a f4018l;

    public L0(String str, W1.b bVar, W1.a aVar, String str2, String str3, D2.a aVar2, String str4, String str5, R.a aVar3) {
        this.f4010d = str;
        this.f4011e = bVar;
        this.f4012f = aVar;
        this.f4013g = str2;
        this.f4014h = str3;
        this.f4015i = aVar2;
        this.f4016j = str4;
        this.f4017k = str5;
        this.f4018l = aVar3;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        W1.a aVar;
        V.n nVar;
        W1.b bVar;
        boolean z3;
        C0127p c0127p;
        V.n nVar2;
        C0127p c0127p2 = (C0127p) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0127p2.C()) {
            c0127p2.Q();
        } else {
            V.n nVar3 = V.n.f3688a;
            C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p2, 0);
            int i4 = c0127p2.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p2.n();
            V.q qVarD = V.a.d(c0127p2, nVar3);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i = C0811j.f11347b;
            c0127p2.Z();
            if (c0127p2.f2058O) {
                c0127p2.m(c0810i);
            } else {
                c0127p2.i0();
            }
            C0809h c0809h = C0811j.f11351f;
            C0103d.V(c0809h, c0127p2, c0798wA);
            C0809h c0809h2 = C0811j.f11350e;
            C0103d.V(c0809h2, c0127p2, interfaceC0124n0N);
            C0809h c0809h3 = C0811j.f11352g;
            if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i4))) {
                p046m0.a.h(i4, c0127p2, i4, c0809h3);
            }
            C0809h c0809h4 = C0811j.f11349d;
            C0103d.V(c0809h4, c0127p2, qVarD);
            C0.i(this.f4010d, null, null, c0127p2, 0, 6);
            float f4 = 8;
            AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar3, f4));
            W1.b bVar2 = this.f4011e;
            D0.J jB = D0.J.b(bVar2.f5200g, 0L, p3.l.M(C0.w(c0127p2) ? 32 : 44), null, null, null, 0L, p3.l.M(C0.w(c0127p2) ? 34 : 47), null, null, 16646141);
            W1.a aVar2 = this.f4012f;
            G.M.b(this.f4013g, null, aVar2.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, jB, c0127p2, 0, 0, 65530);
            C0127p c0127p3 = c0127p2;
            c0127p3.V(592831823);
            String str = this.f4014h;
            if (str == null || N2.o.G0(str)) {
                aVar = aVar2;
                nVar = nVar3;
                bVar = bVar2;
                z3 = false;
            } else {
                AbstractC0778b.b(c0127p3, androidx.compose.foundation.layout.a.j(nVar3, 6));
                D2.a aVar3 = this.f4015i;
                if (aVar3 != null) {
                    c0127p3.V(1198030233);
                    nVar = nVar3;
                    G.M.b(str, androidx.compose.foundation.layout.a.p(androidx.compose.foundation.a.f(G2.a.n(nVar3, p086x.e.a(f4)), false, null, null, aVar3, 7), 0.0f, 2, 1), aVar2.f5179h, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar2.f5203j, 0L, p3.l.M(15), I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209), c0127p3, 0, 0, 65528);
                    c0127p3.q(false);
                    z3 = false;
                    bVar = bVar2;
                    aVar = aVar2;
                    c0127p3 = c0127p3;
                } else {
                    nVar = nVar3;
                    c0127p3.V(1198422259);
                    aVar = aVar2;
                    bVar = bVar2;
                    G.M.b(str, null, aVar2.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar2.f5203j, 0L, p3.l.M(15), I0.y.f1773i, null, null, 0L, 0L, null, null, 16777209), c0127p3, 0, 0, 65530);
                    c0127p3 = c0127p3;
                    z3 = false;
                    c0127p3.q(false);
                }
            }
            c0127p3.q(z3);
            V.n nVar4 = nVar;
            AbstractC0778b.b(c0127p3, androidx.compose.foundation.layout.a.j(nVar4, f4));
            W1.b bVar3 = bVar;
            W1.a aVar4 = aVar;
            C0127p c0127p4 = c0127p3;
            G.M.b(this.f4016j, null, aVar4.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar3.f5198e, 0L, p3.l.M(10), null, null, null, p3.l.L(0.5d), 0L, null, null, 16777085), c0127p4, 0, 0, 65530);
            c0127p4.V(592858858);
            String str2 = this.f4017k;
            if (str2 == null || N2.o.G0(str2)) {
                c0127p = c0127p4;
                nVar2 = nVar4;
            } else {
                AbstractC0778b.b(c0127p4, androidx.compose.foundation.layout.a.j(nVar4, 10));
                c0127p = c0127p4;
                nVar2 = nVar4;
                G.M.b(str2, null, aVar4.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar3.f5203j, c0127p, 0, 0, 65530);
            }
            C0127p c0127p5 = c0127p;
            c0127p5.q(false);
            V.n nVar5 = nVar2;
            AbstractC0778b.b(c0127p5, androidx.compose.foundation.layout.a.j(nVar5, 16));
            V.q qVarL = AbstractC0551d.l(androidx.compose.foundation.layout.a.h(nVar5, 1.0f), AbstractC0551d.o(c0127p5));
            p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.h(9), V.b.f3670m, c0127p5, 6);
            int i5 = c0127p5.f2059P;
            InterfaceC0124n0 interfaceC0124n0N2 = c0127p5.n();
            V.q qVarD2 = V.a.d(c0127p5, qVarL);
            c0127p5.Z();
            if (c0127p5.f2058O) {
                c0127p5.m(c0810i);
            } else {
                c0127p5.i0();
            }
            C0103d.V(c0809h, c0127p5, e0VarB);
            C0103d.V(c0809h2, c0127p5, interfaceC0124n0N2);
            if (c0127p5.f2058O || !E2.l.a(c0127p5.L(), Integer.valueOf(i5))) {
                p046m0.a.h(i5, c0127p5, i5, c0809h3);
            }
            C0103d.V(c0809h4, c0127p5, qVarD2);
            this.f4018l.invoke(c0127p5, 0);
            c0127p5.q(true);
            c0127p5.q(true);
        }
        return p064q2.y.f10150a;
    }
}
