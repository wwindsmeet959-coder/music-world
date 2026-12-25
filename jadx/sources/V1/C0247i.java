package V1;

import J.C0103d;
import J.C0127p;
import J.InterfaceC0124n0;
import java.util.Calendar;
import p072t.AbstractC0778b;
import p072t.AbstractC0785i;
import p072t.AbstractC0796u;
import p072t.C0798w;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: renamed from: V1.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0247i implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ W1.b f4641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ W1.a f4642f;

    public /* synthetic */ C0247i(W1.b bVar, W1.a aVar, int i4) {
        this.f4640d = i4;
        this.f4641e = bVar;
        this.f4642f = aVar;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        switch (this.f4640d) {
            case 0:
                C0127p c0127p = (C0127p) obj2;
                int iIntValue = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((iIntValue & 17) == 16 && c0127p.C()) {
                    c0127p.Q();
                } else {
                    V.n nVar = V.n.f3688a;
                    C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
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
                    C0103d.V(C0811j.f11351f, c0127p, c0798wA);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
                    C0809h c0809h = C0811j.f11352g;
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i4))) {
                        p046m0.a.h(i4, c0127p, i4, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD);
                    C0.i("App & credits", null, null, c0127p, 6, 6);
                    float f4 = 10;
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f4));
                    AbstractC0287q.c("App", "AR MUSIC", c0127p, 54);
                    AbstractC0287q.c("Version", "1.0.0 (build 1)", c0127p, 6);
                    AbstractC0287q.c("Design & development", "Nishant", c0127p, 54);
                    AbstractC0287q.c("Playback engine", "AndroidX Media3 / ExoPlayer", c0127p, 54);
                    AbstractC0287q.c("Interface", "Jetpack Compose · Liquid Glass", c0127p, 54);
                    AbstractC0287q.c("Catalogue & lyrics", "On-device streaming engine, catalogue search and LRCLIB lyrics", c0127p, 54);
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f4));
                    String strJ = B.j.j("© ", " AR MUSIC. All rights reserved.", Calendar.getInstance().get(1));
                    W1.b bVar = this.f4641e;
                    D0.J jB = D0.J.b(bVar.f5204k, 0L, p3.l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213);
                    W1.a aVar = this.f4642f;
                    G.M.b(strJ, null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, jB, c0127p, 0, 0, 65530);
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 8));
                    G.M.b("Nishant has not supplied official social or contact links yet. None are invented here — official channels will appear on this screen only when provided.", null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar.f5204k, 0L, p3.l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 6, 0, 65530);
                    c0127p.q(true);
                }
                break;
            case 1:
                C0127p c0127p2 = (C0127p) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((iIntValue2 & 17) == 16 && c0127p2.C()) {
                    c0127p2.Q();
                } else {
                    G.M.b("Loading fresh songs…", null, this.f4642f.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, this.f4641e.f5203j, c0127p2, 6, 0, 65530);
                }
                break;
            case 2:
                C0127p c0127p3 = (C0127p) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((iIntValue3 & 17) == 16 && c0127p3.C()) {
                    c0127p3.Q();
                } else {
                    G.M.b("The queue is empty. Play a song to start a radio queue.", null, this.f4642f.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, this.f4641e.f5204k, c0127p3, 6, 0, 65530);
                }
                break;
            default:
                C0127p c0127p4 = (C0127p) obj2;
                int iIntValue4 = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((iIntValue4 & 17) == 16 && c0127p4.C()) {
                    c0127p4.Q();
                } else {
                    G.M.b("Nothing played yet. Start a song and it will appear here.", null, this.f4642f.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, this.f4641e.f5203j, c0127p4, 6, 0, 65530);
                }
                break;
        }
        return p064q2.y.f10150a;
    }
}
