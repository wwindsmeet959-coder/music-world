package V1;

import G.AbstractC0078n;
import J.C0103d;
import J.C0127p;
import J.InterfaceC0124n0;
import androidx.media3.extractor.metadata.dvbsi.AppInfoTableDecoder;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p031i0.C0620e;
import p031i0.C0621f;
import p072t.AbstractC0778b;
import p072t.AbstractC0785i;
import p072t.AbstractC0790n;
import p072t.AbstractC0796u;
import p072t.C0798w;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: renamed from: V1.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0242h implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f4621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ W1.b f4622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ W1.a f4623f;

    public C0242h(boolean z3, W1.b bVar, W1.a aVar) {
        this.f4621d = z3;
        this.f4622e = bVar;
        this.f4623f = aVar;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        C0809h c0809h;
        C0127p c0127p = (C0127p) obj2;
        int iIntValue = ((Number) obj3).intValue();
        E2.l.e("$this$GlassPanel", (p072t.r) obj);
        if ((iIntValue & 17) == 16 && c0127p.C()) {
            c0127p.Q();
        } else {
            V.g gVar = V.b.f3674q;
            V.n nVar = V.n.f3688a;
            V.q qVarH = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
            C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, gVar, c0127p, 48);
            int i4 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            V.q qVarD = V.a.d(c0127p, qVarH);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0809h c0809h2 = C0811j.f11351f;
            C0103d.V(c0809h2, c0127p, c0798wA);
            C0809h c0809h3 = C0811j.f11350e;
            C0103d.V(c0809h3, c0127p, interfaceC0124n0N);
            C0809h c0809h4 = C0811j.f11352g;
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i4))) {
                p046m0.a.h(i4, c0127p, i4, c0809h4);
            }
            C0809h c0809h5 = C0811j.f11349d;
            C0103d.V(c0809h5, c0127p, qVarD);
            boolean z3 = this.f4621d;
            V.q qVarT = androidx.compose.foundation.layout.a.t(nVar, z3 ? 96 : AppInfoTableDecoder.APPLICATION_INFORMATION_TABLE_ID);
            p086x.d dVar = p086x.e.f12236a;
            long j4 = C0518u.f7295d;
            V.q qVarD2 = p013d1.S.d(androidx.compose.foundation.a.a(G2.a.n(qVarT, dVar), new p009c0.C(p067r2.m.u(new C0518u(AbstractC0514p.d(4292896059L)), new C0518u(AbstractC0514p.d(4289019676L)), new C0518u(AbstractC0514p.d(4284162611L))), null, 0L, 9187343241974906880L, 0)), (float) 1.5d, C0518u.c(0.35f, j4), dVar);
            p069s0.H hE = AbstractC0790n.e(V.b.f3665h, false);
            int i5 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
            V.q qVarD3 = V.a.d(c0127p, qVarD2);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h2, c0127p, hE);
            C0103d.V(c0809h3, c0127p, interfaceC0124n0N2);
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i5))) {
                c0809h = c0809h4;
                p046m0.a.h(i5, c0127p, i5, c0809h);
            } else {
                c0809h = c0809h4;
            }
            C0103d.V(c0809h5, c0127p, qVarD3);
            W1.b bVar = this.f4622e;
            C0809h c0809h6 = c0809h;
            G.M.b("N", null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar.f5200g, 0L, p3.l.M(z3 ? 40 : 48), null, new I0.s(1), null, 0L, 0L, null, null, 16777205), c0127p, 390, 0, 65530);
            c0127p.q(true);
            float f4 = 14;
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f4));
            D0.J jB = D0.J.b(bVar.f5200g, 0L, p3.l.M(z3 ? 28 : 34), null, null, null, 0L, 0L, null, null, 16777213);
            W1.a aVar = this.f4623f;
            G.M.b("Nishant", null, aVar.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, jB, c0127p, 6, 0, 65530);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 4));
            V.q qVarO = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.b(G2.a.n(nVar, dVar), aVar.f5181j, AbstractC0514p.f7286a), 12, 5);
            p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.h(6), V.b.f3671n, c0127p, 54);
            int i6 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
            V.q qVarD4 = V.a.d(c0127p, qVarO);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h2, c0127p, e0VarB);
            C0103d.V(c0809h3, c0127p, interfaceC0124n0N3);
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i6))) {
                p046m0.a.h(i6, c0127p, i6, c0809h6);
            }
            C0103d.V(c0809h5, c0127p, qVarD4);
            C0621f c0621fB = p000a.a.f5551k;
            if (c0621fB == null) {
                C0620e c0620e = new C0620e("Rounded.Star", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i7 = p031i0.G.f8411a;
                p009c0.S s3 = new p009c0.S(C0518u.f7293b);
                E2.z zVar = new E2.z(3, false);
                zVar.m(12.0f, 17.27f);
                zVar.l(4.15f, 2.51f);
                zVar.h(0.76f, 0.46f, 1.69f, -0.22f, 1.49f, -1.08f);
                zVar.l(-1.1f, -4.72f);
                zVar.l(3.67f, -3.18f);
                zVar.h(0.67f, -0.58f, 0.31f, -1.68f, -0.57f, -1.75f);
                zVar.l(-4.83f, -0.41f);
                zVar.l(-1.89f, -4.46f);
                zVar.h(-0.34f, -0.81f, -1.5f, -0.81f, -1.84f, 0.0f);
                zVar.k(9.19f, 8.63f);
                zVar.k(4.36f, 9.04f);
                zVar.h(-0.88f, 0.07f, -1.24f, 1.17f, -0.57f, 1.75f);
                zVar.l(3.67f, 3.18f);
                zVar.l(-1.1f, 4.72f);
                zVar.h(-0.2f, 0.86f, 0.73f, 1.54f, 1.49f, 1.08f);
                zVar.k(12.0f, 17.27f);
                zVar.f();
                C0620e.a(c0620e, zVar.f883d, s3);
                c0621fB = c0620e.b();
                p000a.a.f5551k = c0621fB;
            }
            AbstractC0078n.a(c0621fB, null, androidx.compose.foundation.layout.a.t(nVar, f4), aVar.f5179h, c0127p, 432);
            G.M.b("Founder & Creator of AR MUSIC", null, aVar.f5179h, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar.f5198e, 0L, p3.l.M(10), null, null, null, p3.l.L(0.7d), 0L, null, null, 16777085), c0127p, 6, 0, 65530);
            c0127p.q(true);
            c0127p.q(true);
        }
        return p064q2.y.f10150a;
    }
}
