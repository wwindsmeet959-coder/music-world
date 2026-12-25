package V1;

import J.C0103d;
import J.C0127p;
import J.InterfaceC0124n0;
import p072t.AbstractC0778b;
import p072t.AbstractC0785i;
import p072t.AbstractC0790n;
import p072t.AbstractC0796u;
import p072t.C0798w;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: loaded from: classes.dex */
public final class M0 implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f4045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f4046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ W1.b f4047f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ W1.a f4048g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f4049h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f4050i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ D2.a f4051j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f4052k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f4053l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ R.a f4054m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ R.a f4055n;

    public M0(boolean z3, String str, W1.b bVar, W1.a aVar, String str2, String str3, D2.a aVar2, String str4, String str5, R.a aVar3, R.a aVar4) {
        this.f4045d = z3;
        this.f4046e = str;
        this.f4047f = bVar;
        this.f4048g = aVar;
        this.f4049h = str2;
        this.f4050i = str3;
        this.f4051j = aVar2;
        this.f4052k = str4;
        this.f4053l = str5;
        this.f4054m = aVar3;
        this.f4055n = aVar4;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        C0127p c0127p = (C0127p) obj2;
        int iIntValue = ((Number) obj3).intValue();
        E2.l.e("$this$GlassPanel", (p072t.r) obj);
        if ((iIntValue & 17) == 16 && c0127p.C()) {
            c0127p.Q();
        } else {
            R.a aVarB = R.f.b(-1341727697, new L0(this.f4046e, this.f4047f, this.f4048g, this.f4049h, this.f4050i, this.f4051j, this.f4052k, this.f4053l, this.f4054m), c0127p);
            R.a aVar = this.f4055n;
            V.n nVar = V.n.f3688a;
            if (this.f4045d) {
                c0127p.V(1630466609);
                p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p, 48);
                int i4 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
                V.q qVarD = V.a.d(c0127p, nVar);
                InterfaceC0812k.f11355c.getClass();
                C0810i c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0809h c0809h = C0811j.f11351f;
                C0103d.V(c0809h, c0127p, e0VarB);
                C0809h c0809h2 = C0811j.f11350e;
                C0103d.V(c0809h2, c0127p, interfaceC0124n0N);
                C0809h c0809h3 = C0811j.f11352g;
                if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i4))) {
                    p046m0.a.h(i4, c0127p, i4, c0809h3);
                }
                C0809h c0809h4 = C0811j.f11349d;
                C0103d.V(c0809h4, c0127p, qVarD);
                aVar.invoke(c0127p, 0);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 28));
                V.q qVarG = p072t.g0.f10851b.g(1.0f, true);
                p069s0.H hE = AbstractC0790n.e(V.b.f3661d, false);
                int i5 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                V.q qVarD2 = V.a.d(c0127p, qVarG);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h, c0127p, hE);
                C0103d.V(c0809h2, c0127p, interfaceC0124n0N2);
                if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i5))) {
                    p046m0.a.h(i5, c0127p, i5, c0809h3);
                }
                C0103d.V(c0809h4, c0127p, qVarD2);
                aVarB.invoke(c0127p, 6);
                c0127p.q(true);
                c0127p.q(true);
                c0127p.q(false);
            } else {
                c0127p.V(1630681222);
                C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3674q, c0127p, 48);
                int i6 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
                V.q qVarD3 = V.a.d(c0127p, nVar);
                InterfaceC0812k.f11355c.getClass();
                C0810i c0810i2 = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i2);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, c0798wA);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N3);
                C0809h c0809h5 = C0811j.f11352g;
                if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i6))) {
                    p046m0.a.h(i6, c0127p, i6, c0809h5);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD3);
                aVar.invoke(c0127p, 0);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 18));
                aVarB.invoke(c0127p, 6);
                c0127p.q(true);
                c0127p.q(false);
            }
        }
        return p064q2.y.f10150a;
    }
}
