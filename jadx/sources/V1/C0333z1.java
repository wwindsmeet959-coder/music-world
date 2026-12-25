package V1;

import G.AbstractC0069e;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.InterfaceC0102c0;
import J.InterfaceC0124n0;
import com.ar.music.app.data.ProfileKt;
import java.util.Set;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p072t.AbstractC0778b;
import p072t.AbstractC0785i;
import p072t.AbstractC0790n;
import p072t.AbstractC0796u;
import p072t.C0780d;
import p072t.C0798w;
import p072t.C0799x;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: renamed from: V1.z1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0333z1 implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f5075d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ W1.a f5076e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f5077f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f5078g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ W1.b f5079h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0333z1(W1.a aVar, InterfaceC0102c0 interfaceC0102c0, InterfaceC0102c0 interfaceC0102c1, W1.b bVar) {
        this.f5075d = 1;
        this.f5076e = aVar;
        this.f5077f = interfaceC0102c0;
        this.f5078g = interfaceC0102c1;
        this.f5079h = bVar;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        long j4;
        float f4;
        long jC;
        switch (this.f5075d) {
            case 0:
                C0127p c0127p = (C0127p) obj2;
                int iIntValue = ((Number) obj3).intValue();
                E2.l.e("$this$DropdownMenu", (C0799x) obj);
                if ((iIntValue & 17) == 16 && c0127p.C()) {
                    c0127p.Q();
                } else {
                    for (p064q2.i iVar : B1.f3742b) {
                        String str = (String) iVar.f10128d;
                        String str2 = (String) iVar.f10129e;
                        W1.b bVar = this.f5079h;
                        W1.a aVar = this.f5076e;
                        InterfaceC0102c0 interfaceC0102c0 = this.f5077f;
                        R.a aVarB = R.f.b(-1090829179, new C0328y1(bVar, str, aVar, str2, interfaceC0102c0), c0127p);
                        c0127p.V(1673815704);
                        boolean zG = c0127p.g(str);
                        Object objL = c0127p.L();
                        if (zG || objL == C0119l.f2024a) {
                            objL = new P0(str, interfaceC0102c0, this.f5078g, 2);
                            c0127p.f0(objL);
                        }
                        c0127p.q(false);
                        AbstractC0069e.b(aVarB, (D2.a) objL, null, null, null, false, null, null, null, c0127p, 6);
                    }
                }
                break;
            case 1:
                C0127p c0127p2 = (C0127p) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                E2.l.e("$this$FlowRow", (p072t.P) obj);
                if ((iIntValue2 & 17) == 16 && c0127p2.C()) {
                    c0127p2.Q();
                } else {
                    for (String str3 : ProfileKt.getPROFILE_GENRES()) {
                        InterfaceC0102c0 interfaceC0102c1 = this.f5077f;
                        boolean zContains = ((Set) interfaceC0102c1.getValue()).contains(str3);
                        V.n nVar = V.n.f3688a;
                        p086x.d dVar = p086x.e.f12236a;
                        V.q qVarN = G2.a.n(nVar, dVar);
                        W1.a aVar2 = this.f5076e;
                        if (zContains) {
                            jC = aVar2.f5181j;
                        } else {
                            if (aVar2.f5172a) {
                                j4 = C0518u.f7295d;
                                f4 = 0.05f;
                            } else {
                                j4 = C0518u.f7295d;
                                f4 = 0.5f;
                            }
                            jC = C0518u.c(f4, j4);
                        }
                        V.q qVarB = androidx.compose.foundation.a.b(qVarN, jC, AbstractC0514p.f7286a);
                        float f5 = 1;
                        long j5 = aVar2.f5179h;
                        V.q qVarD = p013d1.S.d(qVarB, f5, zContains ? C0518u.c(0.55f, j5) : aVar2.f5177f, dVar);
                        c0127p2.V(1167040411);
                        boolean zG2 = c0127p2.g(interfaceC0102c1) | c0127p2.h(zContains) | c0127p2.g(str3);
                        InterfaceC0102c0 interfaceC0102c2 = this.f5078g;
                        boolean zG3 = zG2 | c0127p2.g(interfaceC0102c2);
                        Object objL2 = c0127p2.L();
                        if (zG3 || objL2 == C0119l.f2024a) {
                            Z z3 = new Z(zContains, str3, interfaceC0102c1, interfaceC0102c2, 1);
                            c0127p2.f0(z3);
                            objL2 = z3;
                        }
                        c0127p2.q(false);
                        V.q qVarO = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(qVarD, false, null, null, (D2.a) objL2, 7), 12, 7);
                        p069s0.H hE = AbstractC0790n.e(V.b.f3661d, false);
                        int i4 = c0127p2.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N = c0127p2.n();
                        V.q qVarD2 = V.a.d(c0127p2, qVarO);
                        InterfaceC0812k.f11355c.getClass();
                        C0810i c0810i = C0811j.f11347b;
                        c0127p2.Z();
                        if (c0127p2.f2058O) {
                            c0127p2.m(c0810i);
                        } else {
                            c0127p2.i0();
                        }
                        C0103d.V(C0811j.f11351f, c0127p2, hE);
                        C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N);
                        C0809h c0809h = C0811j.f11352g;
                        if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i4))) {
                            p046m0.a.h(i4, c0127p2, i4, c0809h);
                        }
                        C0103d.V(C0811j.f11349d, c0127p2, qVarD2);
                        C0127p c0127p3 = c0127p2;
                        G.M.b(str3, null, zContains ? j5 : aVar2.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(this.f5079h.f5204k, 0L, p3.l.L(12.5d), zContains ? I0.y.f1774j : I0.y.f1772h, null, null, 0L, 0L, null, null, 16777209), c0127p3, 0, 0, 65530);
                        c0127p3.q(true);
                        c0127p2 = c0127p3;
                    }
                }
                break;
            default:
                C0127p c0127p4 = (C0127p) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((iIntValue3 & 17) == 16 && c0127p4.C()) {
                    c0127p4.Q();
                } else {
                    V.n nVar2 = V.n.f3688a;
                    C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p4, 0);
                    int i5 = c0127p4.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N2 = c0127p4.n();
                    V.q qVarD3 = V.a.d(c0127p4, nVar2);
                    InterfaceC0812k.f11355c.getClass();
                    C0810i c0810i2 = C0811j.f11347b;
                    c0127p4.Z();
                    if (c0127p4.f2058O) {
                        c0127p4.m(c0810i2);
                    } else {
                        c0127p4.i0();
                    }
                    C0809h c0809h2 = C0811j.f11351f;
                    C0103d.V(c0809h2, c0127p4, c0798wA);
                    C0809h c0809h3 = C0811j.f11350e;
                    C0103d.V(c0809h3, c0127p4, interfaceC0124n0N2);
                    C0809h c0809h4 = C0811j.f11352g;
                    if (c0127p4.f2058O || !E2.l.a(c0127p4.L(), Integer.valueOf(i5))) {
                        p046m0.a.h(i5, c0127p4, i5, c0809h4);
                    }
                    C0809h c0809h5 = C0811j.f11349d;
                    C0103d.V(c0809h5, c0127p4, qVarD3);
                    V.h hVar = V.b.f3671n;
                    C0780d c0780d = AbstractC0785i.f10864f;
                    V.q qVarH = androidx.compose.foundation.layout.a.h(nVar2, 1.0f);
                    p072t.e0 e0VarB = p072t.d0.b(c0780d, hVar, c0127p4, 54);
                    int i6 = c0127p4.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N3 = c0127p4.n();
                    V.q qVarD4 = V.a.d(c0127p4, qVarH);
                    c0127p4.Z();
                    if (c0127p4.f2058O) {
                        c0127p4.m(c0810i2);
                    } else {
                        c0127p4.i0();
                    }
                    C0103d.V(c0809h2, c0127p4, e0VarB);
                    C0103d.V(c0809h3, c0127p4, interfaceC0124n0N3);
                    if (c0127p4.f2058O || !E2.l.a(c0127p4.L(), Integer.valueOf(i6))) {
                        p046m0.a.h(i6, c0127p4, i6, c0809h4);
                    }
                    C0103d.V(c0809h5, c0127p4, qVarD4);
                    C0.i("Favourite genres", null, null, c0127p4, 6, 6);
                    InterfaceC0102c0 interfaceC0102c3 = this.f5077f;
                    String str4 = ((Set) interfaceC0102c3.getValue()).size() + "/6";
                    W1.b bVar2 = this.f5079h;
                    D0.J jB = D0.J.b(bVar2.f5198e, 0L, p3.l.L(9.5d), null, null, null, 0L, 0L, null, null, 16777213);
                    W1.a aVar3 = this.f5076e;
                    G.M.b(str4, null, aVar3.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, jB, c0127p4, 0, 0, 65530);
                    c0127p4.q(true);
                    AbstractC0778b.b(c0127p4, androidx.compose.foundation.layout.a.j(nVar2, 10));
                    float f6 = 7;
                    p072t.I.a(null, AbstractC0785i.h(f6), AbstractC0785i.h(f6), 0, 0, null, R.f.b(-599204519, new C0333z1(aVar3, interfaceC0102c3, this.f5078g, bVar2), c0127p4), c0127p4, 1573296, 57);
                    c0127p4.q(true);
                }
                break;
        }
        return p064q2.y.f10150a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ C0333z1(W1.b bVar, W1.a aVar, InterfaceC0102c0 interfaceC0102c0, InterfaceC0102c0 interfaceC0102c1, int i4) {
        this.f5075d = i4;
        this.f5079h = bVar;
        this.f5076e = aVar;
        this.f5077f = interfaceC0102c0;
        this.f5078g = interfaceC0102c1;
    }
}
