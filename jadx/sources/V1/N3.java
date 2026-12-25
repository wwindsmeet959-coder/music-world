package V1;

import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.InterfaceC0124n0;
import com.ar.music.app.data.ModelsKt;
import com.ar.music.app.data.MoodDef;
import java.util.List;
import p009c0.C0518u;
import p072t.AbstractC0778b;
import p072t.AbstractC0785i;
import p072t.AbstractC0790n;
import p072t.AbstractC0796u;
import p072t.C0780d;
import p072t.C0798w;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: loaded from: classes.dex */
public final class N3 implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f4075d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ W1.b f4076e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ W1.a f4077f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f4078g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ S2 f4079h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f4080i;

    public N3(List list, W1.b bVar, W1.a aVar, List list2, S2 s3, int i4) {
        this.f4075d = list;
        this.f4076e = bVar;
        this.f4077f = aVar;
        this.f4078g = list2;
        this.f4079h = s3;
        this.f4080i = i4;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        boolean z3;
        C0127p c0127p;
        String label;
        boolean z4 = true;
        C0127p c0127p2 = (C0127p) obj2;
        int iIntValue = ((Number) obj3).intValue();
        E2.l.e("$this$GlassPanel", (p072t.r) obj);
        if ((iIntValue & 17) == 16 && c0127p2.C()) {
            c0127p2.Q();
        } else {
            V.n nVar = V.n.f3688a;
            C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p2, 0);
            int i4 = c0127p2.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p2.n();
            V.q qVarD = V.a.d(c0127p2, nVar);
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
            V.q qVarH = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
            C0780d c0780d = AbstractC0785i.f10864f;
            V.h hVar = V.b.f3672o;
            p072t.e0 e0VarB = p072t.d0.b(c0780d, hVar, c0127p2, 54);
            int i5 = c0127p2.f2059P;
            InterfaceC0124n0 interfaceC0124n0N2 = c0127p2.n();
            V.q qVarD2 = V.a.d(c0127p2, qVarH);
            c0127p2.Z();
            if (c0127p2.f2058O) {
                c0127p2.m(c0810i);
            } else {
                c0127p2.i0();
            }
            C0103d.V(c0809h, c0127p2, e0VarB);
            C0103d.V(c0809h2, c0127p2, interfaceC0124n0N2);
            if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i5))) {
                p046m0.a.h(i5, c0127p2, i5, c0809h3);
            }
            C0103d.V(c0809h4, c0127p2, qVarD2);
            C0.i("Moods in rotation", null, null, c0127p2, 6, 6);
            String strJ = B.j.j("across ", " tracks", this.f4078g.size());
            W1.b bVar = this.f4076e;
            D0.J jB = D0.J.b(bVar.f5204k, 0L, p3.l.M(11), null, null, null, 0L, 0L, null, null, 16777213);
            W1.a aVar = this.f4077f;
            G.M.b(strJ, null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, jB, c0127p2, 0, 0, 65530);
            C0127p c0127p3 = c0127p2;
            c0127p3.q(true);
            AbstractC0778b.b(c0127p3, androidx.compose.foundation.layout.a.j(nVar, 12));
            List list = this.f4075d;
            if (list.isEmpty()) {
                c0127p3.V(-392316646);
                G.M.b("Your mood mix appears as you listen.", null, aVar.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar.f5203j, c0127p3, 6, 0, 65530);
                c0127p3.q(false);
                z3 = true;
                c0127p = c0127p3;
            } else {
                W1.b bVar2 = bVar;
                W1.a aVar2 = aVar;
                boolean z5 = false;
                c0127p3.V(-392113937);
                float f4 = 1.0f;
                float f5 = 112;
                V.q qVarJ = androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.a.h(nVar, 1.0f), f5);
                int i6 = 54;
                p072t.e0 e0VarB2 = p072t.d0.b(AbstractC0785i.f10863e, hVar, c0127p3, 54);
                int i7 = c0127p3.f2059P;
                InterfaceC0124n0 interfaceC0124n0N3 = c0127p3.n();
                V.q qVarD3 = V.a.d(c0127p3, qVarJ);
                c0127p3.Z();
                if (c0127p3.f2058O) {
                    c0127p3.m(c0810i);
                } else {
                    c0127p3.i0();
                }
                C0103d.V(c0809h, c0127p3, e0VarB2);
                C0103d.V(c0809h2, c0127p3, interfaceC0124n0N3);
                if (c0127p3.f2058O || !E2.l.a(c0127p3.L(), Integer.valueOf(i7))) {
                    p046m0.a.h(i7, c0127p3, i7, c0809h3);
                }
                C0103d.V(c0809h4, c0127p3, qVarD3);
                c0127p3.V(123944670);
                int i8 = 0;
                for (Object obj4 : list) {
                    int i9 = i8 + 1;
                    if (i8 < 0) {
                        p067r2.m.x();
                        throw null;
                    }
                    p064q2.i iVar = (p064q2.i) obj4;
                    Object obj5 = iVar.f10128d;
                    E2.l.d("component1(...)", obj5);
                    String str = (String) obj5;
                    Object obj6 = iVar.f10129e;
                    E2.l.d("component2(...)", obj6);
                    Integer num = (Integer) obj6;
                    V.q qVarJ2 = androidx.compose.foundation.layout.a.j(p072t.g0.f10851b.g(f4, true), f5);
                    c0127p3.V(1331466104);
                    S2 s3 = this.f4079h;
                    boolean zI = c0127p3.i(s3);
                    Object objL = c0127p3.L();
                    if (zI || objL == C0119l.f2024a) {
                        objL = new C0246h3(s3, 21);
                        c0127p3.f0(objL);
                    }
                    c0127p3.q(z5);
                    V.q qVarF = androidx.compose.foundation.a.f(qVarJ2, false, null, null, (D2.a) objL, 7);
                    C0798w c0798wA2 = AbstractC0796u.a(AbstractC0785i.f10862d, V.b.f3674q, c0127p3, i6);
                    int i10 = c0127p3.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N4 = c0127p3.n();
                    V.q qVarD4 = V.a.d(c0127p3, qVarF);
                    InterfaceC0812k.f11355c.getClass();
                    C0810i c0810i2 = C0811j.f11347b;
                    c0127p3.Z();
                    if (c0127p3.f2058O) {
                        c0127p3.m(c0810i2);
                    } else {
                        c0127p3.i0();
                    }
                    C0809h c0809h5 = C0811j.f11351f;
                    C0103d.V(c0809h5, c0127p3, c0798wA2);
                    C0809h c0809h6 = C0811j.f11350e;
                    C0103d.V(c0809h6, c0127p3, interfaceC0124n0N4);
                    C0809h c0809h7 = C0811j.f11352g;
                    if (c0127p3.f2058O || !E2.l.a(c0127p3.L(), Integer.valueOf(i10))) {
                        p046m0.a.h(i10, c0127p3, i10, c0809h7);
                    }
                    C0809h c0809h8 = C0811j.f11349d;
                    C0103d.V(c0809h8, c0127p3, qVarD4);
                    V.q qVarH2 = androidx.compose.foundation.layout.a.h(androidx.compose.foundation.layout.a.j(nVar, 74), 1.0f);
                    p069s0.H hE = AbstractC0790n.e(V.b.f3668k, false);
                    int i11 = c0127p3.f2059P;
                    float f6 = f5;
                    InterfaceC0124n0 interfaceC0124n0N5 = c0127p3.n();
                    V.q qVarD5 = V.a.d(c0127p3, qVarH2);
                    c0127p3.Z();
                    W1.b bVar3 = bVar2;
                    if (c0127p3.f2058O) {
                        c0127p3.m(c0810i2);
                    } else {
                        c0127p3.i0();
                    }
                    C0103d.V(c0809h5, c0127p3, hE);
                    C0103d.V(c0809h6, c0127p3, interfaceC0124n0N5);
                    if (c0127p3.f2058O || !E2.l.a(c0127p3.L(), Integer.valueOf(i11))) {
                        p046m0.a.h(i11, c0127p3, i11, c0809h7);
                    }
                    C0103d.V(c0809h8, c0127p3, qVarD5);
                    V.q qVarF2 = androidx.compose.foundation.layout.a.f(androidx.compose.foundation.layout.a.x(nVar, 22), E1.b.B(num.intValue() / this.f4080i, 0.14f, 1.0f));
                    float f7 = 8;
                    float f8 = 0;
                    p086x.d dVar = p086x.e.f12236a;
                    V.q qVarN = G2.a.n(qVarF2, new p086x.d(new p086x.b(f7), new p086x.b(f7), new p086x.b(f8), new p086x.b(f8)));
                    float fY = E1.b.y(1.0f - (i8 * 0.08f), 0.4f);
                    long j4 = aVar2.f5179h;
                    AbstractC0790n.a(androidx.compose.foundation.a.a(qVarN, I0.E.r(p067r2.m.u(new C0518u(C0518u.c(fY, j4)), new C0518u(C0518u.c(0.35f, j4))), 0.0f, 14)), c0127p3, 0);
                    c0127p3.q(true);
                    AbstractC0778b.b(c0127p3, androidx.compose.foundation.layout.a.j(nVar, 6));
                    MoodDef moodDef = ModelsKt.getMOOD_DEFS().get(str);
                    if (moodDef == null || (label = moodDef.getLabel()) == null) {
                        label = str;
                    }
                    W1.a aVar3 = aVar2;
                    C0127p c0127p4 = c0127p3;
                    G.M.b(label, null, aVar2.f5174c, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, D0.J.b(bVar3.f5204k, 0L, p3.l.M(11), null, null, null, 0L, 0L, null, null, 16777213), c0127p4, 0, 3120, 55290);
                    G.M.b(String.valueOf(num.intValue()), null, aVar3.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar3.f5198e, 0L, p3.l.M(9), null, null, null, 0L, 0L, null, null, 16777213), c0127p4, 0, 0, 65530);
                    c0127p4.q(true);
                    bVar2 = bVar3;
                    c0127p3 = c0127p4;
                    z4 = true;
                    i8 = i9;
                    aVar2 = aVar3;
                    i6 = 54;
                    f5 = f6;
                    f4 = 1.0f;
                    z5 = false;
                }
                z3 = z4;
                boolean z6 = z5;
                c0127p = c0127p3;
                c0127p.q(z6);
                c0127p.q(z3);
                c0127p.q(z6);
            }
            c0127p.q(z3);
        }
        return p064q2.y.f10150a;
    }
}
