package V1;

import G.AbstractC0078n;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.InterfaceC0124n0;
import p031i0.C0621f;
import p072t.AbstractC0778b;
import p072t.AbstractC0785i;
import p072t.AbstractC0796u;
import p072t.C0798w;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: renamed from: V1.a1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0209a1 implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4448d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ W1.b f4449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ W1.a f4450f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ S2 f4451g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ R0 f4452h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0209a1(R0 r0, W1.b bVar, W1.a aVar, S2 s3) {
        this.f4452h = r0;
        this.f4449e = bVar;
        this.f4450f = aVar;
        this.f4451g = s3;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        switch (this.f4448d) {
            case 0:
                C0127p c0127p = (C0127p) obj2;
                int iIntValue = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((iIntValue & 17) == 16 && c0127p.C()) {
                    c0127p.Q();
                } else {
                    V.q qVarH = androidx.compose.foundation.layout.a.h(V.n.f3688a, 1.0f);
                    p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.f10864f, V.b.f3671n, c0127p, 54);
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
                    C0103d.V(C0811j.f11351f, c0127p, e0VarB);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
                    C0809h c0809h = C0811j.f11352g;
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i4))) {
                        p046m0.a.h(i4, c0127p, i4, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD);
                    String str = this.f4452h.f4157e;
                    if (str == null) {
                        str = "Could not load fresh music right now.";
                    }
                    G.M.b(str, p072t.g0.f10851b.g(1.0f, true), this.f4450f.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, this.f4449e.f5203j, c0127p, 0, 0, 65528);
                    c0127p.V(720950096);
                    S2 s3 = this.f4451g;
                    boolean zI = c0127p.i(s3);
                    Object objL = c0127p.L();
                    if (zI || objL == C0119l.f2024a) {
                        objL = new C0232f(s3, 29);
                        c0127p.f0(objL);
                    }
                    c0127p.q(false);
                    C0.t("Try again", (D2.a) objL, null, null, null, false, c0127p, 6, 60);
                    c0127p.q(true);
                }
                break;
            default:
                C0127p c0127p2 = (C0127p) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((iIntValue2 & 17) == 16 && c0127p2.C()) {
                    c0127p2.Q();
                } else {
                    V.n nVar = V.n.f3688a;
                    C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p2, 0);
                    int i5 = c0127p2.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N2 = c0127p2.n();
                    V.q qVarD2 = V.a.d(c0127p2, nVar);
                    InterfaceC0812k.f11355c.getClass();
                    C0810i c0810i2 = C0811j.f11347b;
                    c0127p2.Z();
                    if (c0127p2.f2058O) {
                        c0127p2.m(c0810i2);
                    } else {
                        c0127p2.i0();
                    }
                    C0809h c0809h2 = C0811j.f11351f;
                    C0103d.V(c0809h2, c0127p2, c0798wA);
                    C0809h c0809h3 = C0811j.f11350e;
                    C0103d.V(c0809h3, c0127p2, interfaceC0124n0N2);
                    C0809h c0809h4 = C0811j.f11352g;
                    if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i5))) {
                        p046m0.a.h(i5, c0127p2, i5, c0809h4);
                    }
                    C0809h c0809h5 = C0811j.f11349d;
                    C0103d.V(c0809h5, c0127p2, qVarD2);
                    p072t.e0 e0VarB2 = p072t.d0.b(AbstractC0785i.h(8), V.b.f3671n, c0127p2, 54);
                    int i6 = c0127p2.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N3 = c0127p2.n();
                    V.q qVarD3 = V.a.d(c0127p2, nVar);
                    c0127p2.Z();
                    if (c0127p2.f2058O) {
                        c0127p2.m(c0810i2);
                    } else {
                        c0127p2.i0();
                    }
                    C0103d.V(c0809h2, c0127p2, e0VarB2);
                    C0103d.V(c0809h3, c0127p2, interfaceC0124n0N3);
                    if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i6))) {
                        p046m0.a.h(i6, c0127p2, i6, c0809h4);
                    }
                    C0103d.V(c0809h5, c0127p2, qVarD3);
                    C0621f c0621fX = G2.a.x();
                    W1.a aVar = this.f4450f;
                    AbstractC0078n.a(c0621fX, null, androidx.compose.foundation.layout.a.t(nVar, 15), aVar.f5179h, c0127p2, 432);
                    C0.i("Your music starts here", null, null, c0127p2, 6, 6);
                    c0127p2.q(true);
                    float f4 = 10;
                    AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar, f4));
                    W1.b bVar = this.f4449e;
                    G.M.b("Search a song. Start a radio.", null, aVar.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar.f5200g, 0L, p3.l.M(C0.w(c0127p2) ? 32 : 42), null, null, null, 0L, 0L, null, null, 16777213), c0127p2, 6, 0, 65530);
                    AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar, f4));
                    C0.p(0, 6, c0127p2, null);
                    AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar, 16));
                    c0127p2.V(720820698);
                    S2 s4 = this.f4451g;
                    boolean zI2 = c0127p2.i(s4);
                    Object objL2 = c0127p2.L();
                    if (zI2 || objL2 == C0119l.f2024a) {
                        objL2 = new C0219c1(s4, 0);
                        c0127p2.f0(objL2);
                    }
                    c0127p2.q(false);
                    C0.j("Find music", (D2.a) objL2, null, android.support.v4.media.session.b.Q(), null, true, false, false, true, false, c0127p2, 100859910, 724);
                    c0127p2.V(720824511);
                    if (E2.l.a(this.f4452h.f4153a, "loading")) {
                        AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar, f4));
                        G.M.b("Loading fresh songs…", null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar.f5204k, c0127p2, 6, 0, 65530);
                    }
                    c0127p2.q(false);
                    c0127p2.q(true);
                }
                break;
        }
        return p064q2.y.f10150a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public C0209a1(W1.b bVar, W1.a aVar, S2 s3, R0 r0) {
        this.f4449e = bVar;
        this.f4450f = aVar;
        this.f4451g = s3;
        this.f4452h = r0;
    }
}
