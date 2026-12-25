package V1;

import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.InterfaceC0124n0;
import com.ar.music.app.data.Track;
import java.util.List;
import p072t.AbstractC0778b;
import p072t.AbstractC0785i;
import p072t.AbstractC0796u;
import p072t.C0779c;
import p072t.C0798w;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: loaded from: classes.dex */
public final class O3 implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f4096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f4097e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f4098f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ S2 f4099g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f4100h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ List f4101i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ W1.b f4102j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ W1.a f4103k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ long f4104l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ List f4105m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ List f4106n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f4107o;

    public O3(boolean z3, boolean z4, boolean z5, S2 s3, List list, List list2, W1.b bVar, W1.a aVar, long j4, List list3, List list4, int i4) {
        this.f4096d = z3;
        this.f4097e = z4;
        this.f4098f = z5;
        this.f4099g = s3;
        this.f4100h = list;
        this.f4101i = list2;
        this.f4102j = bVar;
        this.f4103k = aVar;
        this.f4104l = j4;
        this.f4105m = list3;
        this.f4106n = list4;
        this.f4107o = i4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        W1.b bVar;
        S2 s3;
        C0809h c0809h;
        float f4;
        boolean z3;
        boolean z4;
        C0127p c0127p = (C0127p) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0127p.C()) {
            c0127p.Q();
        } else {
            V.n nVar = V.n.f3688a;
            C0779c c0779c = AbstractC0785i.f10861c;
            V.g gVar = V.b.f3673p;
            C0798w c0798wA = AbstractC0796u.a(c0779c, gVar, c0127p, 0);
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
            boolean z5 = this.f4096d;
            S2 s4 = this.f4099g;
            W1.b bVar2 = this.f4102j;
            W1.a aVar = this.f4103k;
            if (z5) {
                c0127p.V(967572296);
                bVar = bVar2;
                s3 = s4;
                C0.r("From your library and recent plays", "Your listening at a glance", null, null, null, c0127p, 54, 28);
                float f5 = 28;
                float f6 = 18;
                c0809h = c0809h3;
                f4 = 1.0f;
                C0.l(androidx.compose.foundation.layout.a.h(nVar, 1.0f), f5, new p072t.Z(f6, f6, f6, f6), 0.0f, 0.0f, R.f.b(510502866, new M3(this.f4101i, bVar, aVar, s3, this.f4104l), c0127p), c0127p, 197046, 24);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 14));
                C0.l(androidx.compose.foundation.layout.a.h(nVar, 1.0f), f5, new p072t.Z(f6, f6, f6, f6), 0.0f, 0.0f, R.f.b(1124584521, new N3(this.f4105m, bVar, aVar, this.f4106n, s3, this.f4107o), c0127p), c0127p, 197046, 24);
                c0127p.q(false);
            } else {
                bVar = bVar2;
                s3 = s4;
                c0809h = c0809h3;
                f4 = 1.0f;
                c0127p.V(973062613);
                C0.r("Listening", "Private presentation", null, null, null, c0127p, 54, 28);
                E1.b.h(this.f4097e ? "Listening history is hidden" : "Private local presentation is on", "Top artists, moods and listening history stay off this profile screen. You can change either switch in Edit profile — your data is still saved on this device.", c0127p, 48);
                c0127p.q(false);
            }
            float f7 = 20;
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f7));
            if (this.f4098f) {
                c0127p.V(973653287);
                c0127p.V(585598917);
                S2 s5 = s3;
                boolean zI = c0127p.i(s5);
                Object objL = c0127p.L();
                J.W w3 = C0119l.f2024a;
                if (zI || objL == w3) {
                    objL = new C0246h3(s5, 20);
                    c0127p.f0(objL);
                }
                c0127p.q(false);
                J.W w4 = w3;
                S2 s6 = s5;
                C0.r("On repeat", "Recently played", null, "Your library", (D2.a) objL, c0127p, 3126, 4);
                List<Track> list = this.f4100h;
                if (list.isEmpty()) {
                    c0127p.V(973793159);
                    float f8 = 18;
                    C0.l(androidx.compose.foundation.layout.a.h(nVar, f4), 28, new p072t.Z(f8, f8, f8, f8), 0.0f, 0.0f, R.f.b(-2099820252, new C0247i(bVar, aVar, 3), c0127p), c0127p, 197046, 24);
                    c0127p.q(false);
                    z4 = false;
                    z3 = true;
                } else {
                    W1.b bVar3 = bVar;
                    c0127p.V(974122658);
                    C0798w c0798wA2 = AbstractC0796u.a(AbstractC0785i.h(8), gVar, c0127p, 6);
                    int i5 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                    V.q qVarD2 = V.a.d(c0127p, nVar);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h2, c0127p, c0798wA2);
                    C0103d.V(c0809h, c0127p, interfaceC0124n0N2);
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i5))) {
                        p046m0.a.h(i5, c0127p, i5, c0809h4);
                    }
                    C0103d.V(c0809h5, c0127p, qVarD2);
                    c0127p.V(-2014355087);
                    for (Track track : list) {
                        V.q qVarH = androidx.compose.foundation.layout.a.h(nVar, f4);
                        c0127p.V(-289637580);
                        S2 s7 = s6;
                        boolean zI2 = c0127p.i(s7) | c0127p.i(track) | c0127p.i(list);
                        Object objL2 = c0127p.L();
                        J.W w5 = w4;
                        if (zI2 || objL2 == w5) {
                            objL2 = new C0293r1(s7, track, list, 3);
                            c0127p.f0(objL2);
                        }
                        c0127p.q(false);
                        V.q qVarF = androidx.compose.foundation.a.f(qVarH, false, null, null, (D2.a) objL2, 7);
                        float f9 = 9;
                        C0.l(qVarF, f7, new p072t.Z(f9, f9, f9, f9), 4, 0.0f, R.f.b(-1353751081, new A1(track, aVar, bVar3), c0127p), c0127p, 200112, 16);
                        s6 = s7;
                        bVar3 = bVar3;
                        w4 = w5;
                        f7 = f7;
                        list = list;
                    }
                    z4 = false;
                    c0127p.q(false);
                    z3 = true;
                    c0127p.q(true);
                    c0127p.q(false);
                }
                c0127p.q(z4);
            } else {
                z3 = true;
                c0127p.V(975697334);
                C0.r("On repeat", "Recently played", null, null, null, c0127p, 54, 28);
                E1.b.h("Recently played is hidden", "The recent list does not appear on this profile screen. Turn on “Show recently played” in Edit profile to display it again.", c0127p, 54);
                c0127p.q(false);
            }
            c0127p.q(z3);
        }
        return p064q2.y.f10150a;
    }
}
