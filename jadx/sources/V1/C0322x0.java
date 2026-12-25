package V1;

import G.AbstractC0078n;
import J.C0103d;
import J.C0127p;
import J.InterfaceC0102c0;
import J.InterfaceC0124n0;
import com.ar.music.app.data.UserProfile;
import p009c0.AbstractC0514p;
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

/* JADX INFO: renamed from: V1.x0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0322x0 implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f5015d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ W1.b f5016e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ W1.a f5017f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f5018g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f5019h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f5020i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f5021j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f5022k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0322x0(W1.b bVar, W1.a aVar, d.i iVar, UserProfile userProfile, S2 s3, InterfaceC0102c0 interfaceC0102c0, InterfaceC0102c0 interfaceC0102c1) {
        this.f5016e = bVar;
        this.f5017f = aVar;
        this.f5018g = iVar;
        this.f5019h = userProfile;
        this.f5020i = s3;
        this.f5021j = interfaceC0102c0;
        this.f5022k = interfaceC0102c1;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        boolean z3;
        D2.a aVar;
        switch (this.f5015d) {
            case 0:
                C0127p c0127p = (C0127p) obj2;
                int iIntValue = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((iIntValue & 17) == 16 && c0127p.C()) {
                    c0127p.Q();
                } else {
                    V.n nVar = V.n.f3688a;
                    V.q qVarH = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
                    C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3674q, c0127p, 48);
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
                    C0809h c0809h = C0811j.f11351f;
                    C0103d.V(c0809h, c0127p, c0798wA);
                    C0809h c0809h2 = C0811j.f11350e;
                    C0103d.V(c0809h2, c0127p, interfaceC0124n0N);
                    C0809h c0809h3 = C0811j.f11352g;
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i4))) {
                        p046m0.a.h(i4, c0127p, i4, c0809h3);
                    }
                    C0809h c0809h4 = C0811j.f11349d;
                    C0103d.V(c0809h4, c0127p, qVarD);
                    c0127p.V(85304834);
                    C0621f c0621f = (C0621f) this.f5018g;
                    W1.a aVar2 = this.f5017f;
                    if (c0621f != null) {
                        V.q qVarB = androidx.compose.foundation.a.b(G2.a.n(androidx.compose.foundation.layout.a.t(nVar, 46), p086x.e.f12236a), aVar2.f5181j, AbstractC0514p.f7286a);
                        p069s0.H hE = AbstractC0790n.e(V.b.f3665h, false);
                        int i5 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                        V.q qVarD2 = V.a.d(c0127p, qVarB);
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
                        AbstractC0078n.a(c0621f, null, androidx.compose.foundation.layout.a.t(nVar, 21), aVar2.f5179h, c0127p, 432);
                        c0127p.q(true);
                        AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 12));
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    c0127p.q(z3);
                    W1.b bVar = this.f5016e;
                    G.M.b((String) this.f5019h, null, aVar2.f5173b, 0L, null, null, null, 0L, null, new O0.g(3), 0L, 0, false, 0, 0, null, D0.J.b(bVar.f5201h, 0L, p3.l.M(24), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 0, 0, 65018);
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 6));
                    G.M.b((String) this.f5020i, androidx.compose.foundation.layout.a.y(nVar, 420), aVar2.f5174c, 0L, null, null, null, 0L, null, new O0.g(3), 0L, 0, false, 0, 0, null, bVar.f5203j, c0127p, 48, 0, 65016);
                    c0127p.V(85324548);
                    String str = (String) this.f5021j;
                    if (str != null && (aVar = (D2.a) this.f5022k) != null) {
                        AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 14));
                        C0.j(str, aVar, null, null, null, true, false, false, false, false, c0127p, 196608, 988);
                    }
                    c0127p.q(false);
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
                    V.n nVar2 = V.n.f3688a;
                    C0798w c0798wA2 = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p2, 0);
                    int i6 = c0127p2.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N3 = c0127p2.n();
                    V.q qVarD3 = V.a.d(c0127p2, nVar2);
                    InterfaceC0812k.f11355c.getClass();
                    C0810i c0810i2 = C0811j.f11347b;
                    c0127p2.Z();
                    if (c0127p2.f2058O) {
                        c0127p2.m(c0810i2);
                    } else {
                        c0127p2.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p2, c0798wA2);
                    C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N3);
                    C0809h c0809h5 = C0811j.f11352g;
                    if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i6))) {
                        p046m0.a.h(i6, c0127p2, i6, c0809h5);
                    }
                    C0103d.V(C0811j.f11349d, c0127p2, qVarD3);
                    C0.i("Profile picture", null, null, c0127p2, 6, 6);
                    AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar2, 6));
                    G.M.b("Optional. The picture is copied into app-private storage and shown only when “Show profile picture” is on.", null, this.f5017f.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(this.f5016e.f5204k, 0L, p3.l.M(12), null, null, null, 0L, 0L, null, null, 16777213), c0127p2, 6, 0, 65530);
                    AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar2, 10));
                    float f4 = 8;
                    p072t.I.a(null, AbstractC0785i.h(f4), AbstractC0785i.h(f4), 0, 0, null, R.f.b(540529788, new O0((d.i) this.f5018g, (UserProfile) this.f5019h, (S2) this.f5020i, (InterfaceC0102c0) this.f5021j, (InterfaceC0102c0) this.f5022k), c0127p2), c0127p2, 1573296, 57);
                    c0127p2.q(true);
                }
                break;
        }
        return p064q2.y.f10150a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public C0322x0(C0621f c0621f, W1.a aVar, W1.b bVar, String str, String str2, String str3, D2.a aVar2) {
        this.f5018g = c0621f;
        this.f5017f = aVar;
        this.f5016e = bVar;
        this.f5019h = str;
        this.f5020i = str2;
        this.f5021j = str3;
        this.f5022k = aVar2;
    }
}
