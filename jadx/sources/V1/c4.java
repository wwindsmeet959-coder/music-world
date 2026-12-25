package V1;

import G.AbstractC0078n;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.InterfaceC0124n0;
import com.ar.music.app.data.Settings;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p072t.AbstractC0778b;
import p072t.AbstractC0785i;
import p072t.AbstractC0796u;
import p072t.C0782f;
import p072t.C0798w;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: loaded from: classes.dex */
public final class c4 implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Settings f4507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ W1.a f4508e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S2 f4509f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ W1.b f4510g;

    public c4(S2 s3, W1.a aVar, W1.b bVar, Settings settings) {
        this.f4507d = settings;
        this.f4508e = aVar;
        this.f4509f = s3;
        this.f4510g = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:51:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:56:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:59:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:60:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:63:0x028e  */
    /* JADX WARN: Code duplicated, block: B:65:0x02a8  */
    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        long j4;
        float f4;
        long jC;
        long j5;
        int i4;
        long j6;
        C0127p c0127p;
        V.n nVar;
        V.n nVar2;
        C0127p c0127p2 = (C0127p) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0127p2.C()) {
            c0127p2.Q();
        } else {
            C0782f c0782fH = AbstractC0785i.h(8);
            V.n nVar3 = V.n.f3688a;
            V.g gVar = V.b.f3673p;
            C0798w c0798wA = AbstractC0796u.a(c0782fH, gVar, c0127p2, 6);
            int i5 = c0127p2.f2059P;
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
            C0103d.V(C0811j.f11351f, c0127p2, c0798wA);
            C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N);
            C0809h c0809h = C0811j.f11352g;
            if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i5))) {
                p046m0.a.h(i5, c0127p2, i5, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p2, qVarD);
            c0127p2.V(261447893);
            for (p064q2.o oVar : g4.f4619b) {
                String str = (String) oVar.f10138d;
                String str2 = (String) oVar.f10139e;
                String str3 = (String) oVar.f10140f;
                boolean zA = E2.l.a(this.f4507d.getArtworkTransition(), str);
                float f5 = 18;
                V.q qVarN = G2.a.n(androidx.compose.foundation.layout.a.h(nVar3, 1.0f), p086x.e.a(f5));
                W1.a aVar = this.f4508e;
                if (zA) {
                    jC = aVar.f5181j;
                } else {
                    if (aVar.f5172a) {
                        j4 = C0518u.f7295d;
                        f4 = 0.04f;
                    } else {
                        j4 = C0518u.f7295d;
                        f4 = 0.46f;
                    }
                    jC = C0518u.c(f4, j4);
                }
                V.q qVarB = androidx.compose.foundation.a.b(qVarN, jC, AbstractC0514p.f7286a);
                float f6 = 1;
                long j7 = aVar.f5179h;
                V.q qVarD2 = p013d1.S.d(qVarB, f6, zA ? C0518u.c(0.45f, j7) : aVar.f5177f, p086x.e.a(f5));
                c0127p2.V(524770373);
                S2 s3 = this.f4509f;
                boolean zI = c0127p2.i(s3) | c0127p2.g(str);
                Object objL = c0127p2.L();
                if (zI || objL == C0119l.f2024a) {
                    objL = new P1(s3, str, 4);
                    c0127p2.f0(objL);
                }
                c0127p2.q(false);
                float f7 = 12;
                V.q qVarN2 = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.a.f(qVarD2, false, null, null, (D2.a) objL, 7), f7);
                p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p2, 48);
                int i6 = c0127p2.f2059P;
                InterfaceC0124n0 interfaceC0124n0N2 = c0127p2.n();
                V.q qVarD3 = V.a.d(c0127p2, qVarN2);
                InterfaceC0812k.f11355c.getClass();
                C0810i c0810i2 = C0811j.f11347b;
                c0127p2.Z();
                if (c0127p2.f2058O) {
                    c0127p2.m(c0810i2);
                } else {
                    c0127p2.i0();
                }
                C0809h c0809h2 = C0811j.f11351f;
                C0103d.V(c0809h2, c0127p2, e0VarB);
                C0809h c0809h3 = C0811j.f11350e;
                C0103d.V(c0809h3, c0127p2, interfaceC0124n0N2);
                C0809h c0809h4 = C0811j.f11352g;
                if (c0127p2.f2058O) {
                    j5 = j7;
                } else {
                    j5 = j7;
                    if (!E2.l.a(c0127p2.L(), Integer.valueOf(i6))) {
                    }
                    C0809h c0809h5 = C0811j.f11349d;
                    C0103d.V(c0809h5, c0127p2, qVarD3);
                    g4.j(str, androidx.compose.foundation.layout.a.t(nVar3, 44), c0127p2, 48);
                    AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.x(nVar3, f7));
                    V.q qVarG = p072t.g0.f10851b.g(1.0f, true);
                    C0798w c0798wA2 = AbstractC0796u.a(AbstractC0785i.f10861c, gVar, c0127p2, 0);
                    i4 = c0127p2.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N3 = c0127p2.n();
                    V.q qVarD4 = V.a.d(c0127p2, qVarG);
                    c0127p2.Z();
                    if (c0127p2.f2058O) {
                        c0127p2.m(c0810i2);
                    } else {
                        c0127p2.i0();
                    }
                    C0103d.V(c0809h2, c0127p2, c0798wA2);
                    C0103d.V(c0809h3, c0127p2, interfaceC0124n0N3);
                    if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i4))) {
                        p046m0.a.h(i4, c0127p2, i4, c0809h4);
                    }
                    C0103d.V(c0809h5, c0127p2, qVarD4);
                    W1.b bVar = this.f4510g;
                    D0.J jB = D0.J.b(bVar.f5203j, 0L, 0L, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777211);
                    if (zA) {
                        j6 = j5;
                    } else {
                        j6 = aVar.f5173b;
                    }
                    V.g gVar2 = gVar;
                    c0127p = c0127p2;
                    nVar = nVar3;
                    G.M.b(str2, null, j6, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, jB, c0127p, 0, 0, 65530);
                    G.M.b(str3, null, aVar.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar.f5204k, 0L, p3.l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 0, 0, 65530);
                    c0127p.q(true);
                    c0127p.V(199107598);
                    if (zA) {
                        nVar2 = nVar;
                        AbstractC0078n.a(android.support.v4.media.session.b.M(), null, androidx.compose.foundation.layout.a.t(nVar2, 17), aVar.f5179h, c0127p, 432);
                    } else {
                        nVar2 = nVar;
                    }
                    c0127p.q(false);
                    c0127p.q(true);
                    c0127p2 = c0127p;
                    nVar3 = nVar2;
                    gVar = gVar2;
                }
                p046m0.a.h(i6, c0127p2, i6, c0809h4);
                C0809h c0809h6 = C0811j.f11349d;
                C0103d.V(c0809h6, c0127p2, qVarD3);
                g4.j(str, androidx.compose.foundation.layout.a.t(nVar3, 44), c0127p2, 48);
                AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.x(nVar3, f7));
                V.q qVarG2 = p072t.g0.f10851b.g(1.0f, true);
                C0798w c0798wA3 = AbstractC0796u.a(AbstractC0785i.f10861c, gVar, c0127p2, 0);
                i4 = c0127p2.f2059P;
                InterfaceC0124n0 interfaceC0124n0N4 = c0127p2.n();
                V.q qVarD5 = V.a.d(c0127p2, qVarG2);
                c0127p2.Z();
                if (c0127p2.f2058O) {
                    c0127p2.m(c0810i2);
                } else {
                    c0127p2.i0();
                }
                C0103d.V(c0809h2, c0127p2, c0798wA3);
                C0103d.V(c0809h3, c0127p2, interfaceC0124n0N4);
                if (c0127p2.f2058O) {
                    p046m0.a.h(i4, c0127p2, i4, c0809h4);
                } else {
                    p046m0.a.h(i4, c0127p2, i4, c0809h4);
                }
                C0103d.V(c0809h6, c0127p2, qVarD5);
                W1.b bVar2 = this.f4510g;
                D0.J jB2 = D0.J.b(bVar2.f5203j, 0L, 0L, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777211);
                if (zA) {
                    j6 = j5;
                } else {
                    j6 = aVar.f5173b;
                }
                V.g gVar3 = gVar;
                c0127p = c0127p2;
                nVar = nVar3;
                G.M.b(str2, null, j6, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, jB2, c0127p, 0, 0, 65530);
                G.M.b(str3, null, aVar.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar2.f5204k, 0L, p3.l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 0, 0, 65530);
                c0127p.q(true);
                c0127p.V(199107598);
                if (zA) {
                    nVar2 = nVar;
                    AbstractC0078n.a(android.support.v4.media.session.b.M(), null, androidx.compose.foundation.layout.a.t(nVar2, 17), aVar.f5179h, c0127p, 432);
                } else {
                    nVar2 = nVar;
                }
                c0127p.q(false);
                c0127p.q(true);
                c0127p2 = c0127p;
                nVar3 = nVar2;
                gVar = gVar3;
            }
            C0127p c0127p3 = c0127p2;
            c0127p3.q(false);
            c0127p3.q(true);
        }
        return p064q2.y.f10150a;
    }
}
