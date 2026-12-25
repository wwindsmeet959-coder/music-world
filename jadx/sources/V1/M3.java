package V1;

import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.InterfaceC0124n0;
import com.ar.music.app.data.ModelsKt;
import java.util.List;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p072t.AbstractC0778b;
import p072t.AbstractC0785i;
import p072t.AbstractC0790n;
import p072t.AbstractC0796u;
import p072t.C0798w;
import p077u0.C0809h;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: loaded from: classes.dex */
public final class M3 implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f4062d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ W1.b f4063e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ W1.a f4064f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ S2 f4065g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f4066h;

    public M3(List list, W1.b bVar, W1.a aVar, S2 s3, long j4) {
        this.f4062d = list;
        this.f4063e = bVar;
        this.f4064f = aVar;
        this.f4065g = s3;
        this.f4066h = j4;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v10, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r3v46, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r3v51, resolved type: boolean */
    /* JADX WARN: Code duplicated, block: B:52:0x0308  */
    /* JADX WARN: Code duplicated, block: B:54:0x030c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0374  */
    /* JADX WARN: Code duplicated, block: B:59:0x037c  */
    /* JADX WARN: Code duplicated, block: B:64:0x039a  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        boolean z3;
        float f4;
        C0127p c0127p;
        int i4;
        int i5;
        C0127p c0127p2;
        C0127p c0127p3 = (C0127p) obj2;
        int iIntValue = ((Number) obj3).intValue();
        E2.l.e("$this$GlassPanel", (p072t.r) obj);
        if ((iIntValue & 17) == 16 && c0127p3.C()) {
            c0127p3.Q();
        } else {
            V.n nVar = V.n.f3688a;
            C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p3, 0);
            int i6 = c0127p3.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p3.n();
            V.q qVarD = V.a.d(c0127p3, nVar);
            InterfaceC0812k.f11355c.getClass();
            D2.a aVar = C0811j.f11347b;
            c0127p3.Z();
            if (c0127p3.f2058O) {
                c0127p3.m(aVar);
            } else {
                c0127p3.i0();
            }
            C0809h c0809h = C0811j.f11351f;
            C0103d.V(c0809h, c0127p3, c0798wA);
            C0809h c0809h2 = C0811j.f11350e;
            C0103d.V(c0809h2, c0127p3, interfaceC0124n0N);
            C0809h c0809h3 = C0811j.f11352g;
            if (c0127p3.f2058O || !E2.l.a(c0127p3.L(), Integer.valueOf(i6))) {
                p046m0.a.h(i6, c0127p3, i6, c0809h3);
            }
            C0809h c0809h4 = C0811j.f11349d;
            C0103d.V(c0809h4, c0127p3, qVarD);
            V.q qVarH = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
            p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.f10864f, V.b.f3672o, c0127p3, 54);
            int i7 = c0127p3.f2059P;
            InterfaceC0124n0 interfaceC0124n0N2 = c0127p3.n();
            V.q qVarD2 = V.a.d(c0127p3, qVarH);
            c0127p3.Z();
            if (c0127p3.f2058O) {
                c0127p3.m(aVar);
            } else {
                c0127p3.i0();
            }
            C0103d.V(c0809h, c0127p3, e0VarB);
            C0103d.V(c0809h2, c0127p3, interfaceC0124n0N2);
            if (c0127p3.f2058O || !E2.l.a(c0127p3.L(), Integer.valueOf(i7))) {
                p046m0.a.h(i7, c0127p3, i7, c0809h3);
            }
            C0103d.V(c0809h4, c0127p3, qVarD2);
            C0.i("Most played artists", null, null, c0127p3, 6, 6);
            W1.b bVar = this.f4063e;
            D0.J jB = D0.J.b(bVar.f5204k, 0L, p3.l.M(11), null, null, null, 0L, 0L, null, null, 16777213);
            W1.a aVar2 = this.f4064f;
            G.M.b("by minutes in your library", null, aVar2.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, jB, c0127p3, 6, 0, 65530);
            c0127p3.q(true);
            AbstractC0778b.b(c0127p3, androidx.compose.foundation.layout.a.j(nVar, 12));
            List list = this.f4062d;
            if (list.isEmpty()) {
                c0127p3.V(-395047033);
                G.M.b("Play and like a few songs to see your top artists here.", null, aVar2.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar.f5203j, c0127p3, 6, 0, 65530);
                c0127p3.q(false);
                z3 = 1;
                c0127p2 = c0127p3;
            } else {
                int i8 = 1;
                W1.b bVar2 = bVar;
                W1.a aVar3 = aVar2;
                C0127p c0127p4 = c0127p3;
                boolean z4 = false;
                c0127p4.V(-394830374);
                int i9 = 0;
                for (Object obj4 : list) {
                    int i10 = i9 + 1;
                    if (i9 < 0) {
                        p067r2.m.x();
                        throw null;
                    }
                    p064q2.o oVar = (p064q2.o) obj4;
                    String str = (String) oVar.f10138d;
                    String str2 = (String) oVar.f10139e;
                    long jLongValue = ((Number) oVar.f10140f).longValue();
                    float f5 = 10;
                    V.q qVarN = G2.a.n(androidx.compose.foundation.layout.a.h(nVar, 1.0f), p086x.e.a(f5));
                    c0127p4.V(123856416);
                    S2 s3 = this.f4065g;
                    boolean zI = c0127p4.i(s3) | c0127p4.g(str);
                    Object objL = c0127p4.L();
                    if (zI || objL == C0119l.f2024a) {
                        objL = new P1(s3, str, 1);
                        c0127p4.f0(objL);
                    }
                    c0127p4.q(z4);
                    float f6 = 7;
                    V.q qVarP = androidx.compose.foundation.layout.a.p(androidx.compose.foundation.a.f(qVarN, false, null, null, (D2.a) objL, 7), 0.0f, f6, i8);
                    p072t.e0 e0VarB2 = p072t.d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p4, 48);
                    int i11 = c0127p4.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N3 = c0127p4.n();
                    V.q qVarD3 = V.a.d(c0127p4, qVarP);
                    InterfaceC0812k.f11355c.getClass();
                    D2.a aVar4 = C0811j.f11347b;
                    c0127p4.Z();
                    if (c0127p4.f2058O) {
                        c0127p4.m(aVar4);
                    } else {
                        c0127p4.i0();
                    }
                    C0809h c0809h5 = C0811j.f11351f;
                    C0103d.V(c0809h5, c0127p4, e0VarB2);
                    C0809h c0809h6 = C0811j.f11350e;
                    C0103d.V(c0809h6, c0127p4, interfaceC0124n0N3);
                    C0809h c0809h7 = C0811j.f11352g;
                    if (c0127p4.f2058O) {
                        f4 = f6;
                    } else {
                        f4 = f6;
                        if (!E2.l.a(c0127p4.L(), Integer.valueOf(i11))) {
                        }
                        C0809h c0809h8 = C0811j.f11349d;
                        C0103d.V(c0809h8, c0127p4, qVarD3);
                        float f7 = f4;
                        W1.b bVar3 = bVar2;
                        W1.a aVar5 = aVar3;
                        c0127p = c0127p4;
                        G.M.b("0" + i10, androidx.compose.foundation.layout.a.x(nVar, 24), aVar3.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar2.f5198e, 0L, p3.l.L(9.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 48, 0, 65528);
                        D0.J jB2 = D0.J.b(bVar3.f5204k, 0L, 0L, I0.y.f1773i, null, null, 0L, 0L, null, null, 16777211);
                        if (C0.w(c0127p)) {
                            i4 = 92;
                        } else {
                            i4 = 150;
                        }
                        G.M.b(str2, androidx.compose.foundation.layout.a.x(nVar, i4), aVar5.f5173b, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB2, c0127p, 0, 3120, 55288);
                        V.q qVarJ = androidx.compose.foundation.layout.a.j(p072t.g0.f10851b.g(1.0f, true), f7);
                        p086x.d dVar = p086x.e.f12236a;
                        V.q qVarB = androidx.compose.foundation.a.b(G2.a.n(qVarJ, dVar), aVar5.f5177f, AbstractC0514p.f7286a);
                        p069s0.H hE = AbstractC0790n.e(V.b.f3661d, false);
                        i5 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N4 = c0127p.n();
                        V.q qVarD4 = V.a.d(c0127p, qVarB);
                        c0127p.Z();
                        if (c0127p.f2058O) {
                            c0127p.m(aVar4);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(c0809h5, c0127p, hE);
                        C0103d.V(c0809h6, c0127p, interfaceC0124n0N4);
                        if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i5))) {
                            p046m0.a.h(i5, c0127p, i5, c0809h7);
                        }
                        C0103d.V(c0809h8, c0127p, qVarD4);
                        AbstractC0790n.a(androidx.compose.foundation.a.a(G2.a.n(androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.a.h(nVar, E1.b.B(jLongValue / this.f4066h, 0.08f, 1.0f)), f7), dVar), I0.E.m(p067r2.m.u(new C0518u(aVar5.f5179h), new C0518u(aVar5.f5180i)))), c0127p, 0);
                        c0127p.q(true);
                        AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, f5));
                        G.M.b(ModelsKt.formatDuration(Long.valueOf(jLongValue)), androidx.compose.foundation.layout.a.x(nVar, 38), aVar5.f5175d, 0L, null, null, null, 0L, null, new O0.g(6), 0L, 0, false, 0, 0, null, D0.J.b(bVar3.f5198e, 0L, p3.l.L(9.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 48, 0, 65016);
                        c0127p.q(true);
                        c0127p4 = c0127p;
                        i8 = 1;
                        bVar2 = bVar3;
                        i9 = i10;
                        aVar3 = aVar5;
                        z4 = false;
                    }
                    p046m0.a.h(i11, c0127p4, i11, c0809h7);
                    C0809h c0809h9 = C0811j.f11349d;
                    C0103d.V(c0809h9, c0127p4, qVarD3);
                    float f8 = f4;
                    W1.b bVar4 = bVar2;
                    W1.a aVar6 = aVar3;
                    c0127p = c0127p4;
                    G.M.b("0" + i10, androidx.compose.foundation.layout.a.x(nVar, 24), aVar3.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar2.f5198e, 0L, p3.l.L(9.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 48, 0, 65528);
                    D0.J jB3 = D0.J.b(bVar4.f5204k, 0L, 0L, I0.y.f1773i, null, null, 0L, 0L, null, null, 16777211);
                    if (C0.w(c0127p)) {
                        i4 = 92;
                    } else {
                        i4 = 150;
                    }
                    G.M.b(str2, androidx.compose.foundation.layout.a.x(nVar, i4), aVar6.f5173b, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB3, c0127p, 0, 3120, 55288);
                    V.q qVarJ2 = androidx.compose.foundation.layout.a.j(p072t.g0.f10851b.g(1.0f, true), f8);
                    p086x.d dVar2 = p086x.e.f12236a;
                    V.q qVarB2 = androidx.compose.foundation.a.b(G2.a.n(qVarJ2, dVar2), aVar6.f5177f, AbstractC0514p.f7286a);
                    p069s0.H hE2 = AbstractC0790n.e(V.b.f3661d, false);
                    i5 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N5 = c0127p.n();
                    V.q qVarD5 = V.a.d(c0127p, qVarB2);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(aVar4);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h5, c0127p, hE2);
                    C0103d.V(c0809h6, c0127p, interfaceC0124n0N5);
                    if (c0127p.f2058O) {
                        p046m0.a.h(i5, c0127p, i5, c0809h7);
                    } else {
                        p046m0.a.h(i5, c0127p, i5, c0809h7);
                    }
                    C0103d.V(c0809h9, c0127p, qVarD5);
                    AbstractC0790n.a(androidx.compose.foundation.a.a(G2.a.n(androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.a.h(nVar, E1.b.B(jLongValue / this.f4066h, 0.08f, 1.0f)), f8), dVar2), I0.E.m(p067r2.m.u(new C0518u(aVar6.f5179h), new C0518u(aVar6.f5180i)))), c0127p, 0);
                    c0127p.q(true);
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, f5));
                    G.M.b(ModelsKt.formatDuration(Long.valueOf(jLongValue)), androidx.compose.foundation.layout.a.x(nVar, 38), aVar6.f5175d, 0L, null, null, null, 0L, null, new O0.g(6), 0L, 0, false, 0, 0, null, D0.J.b(bVar4.f5198e, 0L, p3.l.L(9.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 48, 0, 65016);
                    c0127p.q(true);
                    c0127p4 = c0127p;
                    i8 = 1;
                    bVar2 = bVar4;
                    i9 = i10;
                    aVar3 = aVar6;
                    z4 = false;
                }
                z3 = i8;
                C0127p c0127p5 = c0127p4;
                c0127p5.q(z4);
                c0127p2 = c0127p5;
            }
            c0127p2.q(z3);
        }
        return p064q2.y.f10150a;
    }
}
