package V1;

import G.AbstractC0078n;
import J.C0103d;
import J.C0127p;
import J.InterfaceC0124n0;
import com.ar.music.app.data.Track;
import p072t.AbstractC0778b;
import p072t.AbstractC0785i;
import p072t.AbstractC0796u;
import p072t.C0798w;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: loaded from: classes.dex */
public final class A1 implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3716d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Track f3717e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ W1.a f3718f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ W1.b f3719g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public A1(Track track, W1.a aVar, W1.b bVar) {
        this.f3717e = track;
        this.f3718f = aVar;
        this.f3719g = bVar;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        switch (this.f3716d) {
            case 0:
                C0127p c0127p = (C0127p) obj2;
                int iIntValue = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((iIntValue & 17) == 16 && c0127p.C()) {
                    c0127p.Q();
                } else {
                    V.h hVar = V.b.f3671n;
                    V.n nVar = V.n.f3688a;
                    p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.f10859a, hVar, c0127p, 48);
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
                    int i5 = Track.$stable | 432;
                    Track track = this.f3717e;
                    p046m0.d.r(track, androidx.compose.foundation.layout.a.t(nVar, 48), 12, c0127p, i5);
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 10));
                    V.q qVarG = p072t.g0.f10851b.g(1.0f, true);
                    C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
                    int i6 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                    V.q qVarD2 = V.a.d(c0127p, qVarG);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h, c0127p, c0798wA);
                    C0103d.V(c0809h2, c0127p, interfaceC0124n0N2);
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i6))) {
                        p046m0.a.h(i6, c0127p, i6, c0809h3);
                    }
                    C0103d.V(c0809h4, c0127p, qVarD2);
                    String title = track.getTitle();
                    W1.b bVar = this.f3719g;
                    D0.J jB = D0.J.b(bVar.f5204k, 0L, 0L, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777211);
                    W1.a aVar = this.f3718f;
                    G.M.b(title, null, aVar.f5173b, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB, c0127p, 0, 3120, 55290);
                    G.M.b(track.getArtistLineDisplay(), null, aVar.f5174c, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, D0.J.b(bVar.f5204k, 0L, p3.l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 0, 3120, 55290);
                    c0127p.q(true);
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
                    V.h hVar2 = V.b.f3671n;
                    V.n nVar2 = V.n.f3688a;
                    p072t.e0 e0VarB2 = p072t.d0.b(AbstractC0785i.f10859a, hVar2, c0127p2, 48);
                    int i7 = c0127p2.f2059P;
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
                    C0809h c0809h5 = C0811j.f11351f;
                    C0103d.V(c0809h5, c0127p2, e0VarB2);
                    C0809h c0809h6 = C0811j.f11350e;
                    C0103d.V(c0809h6, c0127p2, interfaceC0124n0N3);
                    C0809h c0809h7 = C0811j.f11352g;
                    if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i7))) {
                        p046m0.a.h(i7, c0127p2, i7, c0809h7);
                    }
                    C0809h c0809h8 = C0811j.f11349d;
                    C0103d.V(c0809h8, c0127p2, qVarD3);
                    int i8 = Track.$stable | 432;
                    Track track2 = this.f3717e;
                    p046m0.d.r(track2, androidx.compose.foundation.layout.a.t(nVar2, 46), 12, c0127p2, i8);
                    AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.x(nVar2, 11));
                    V.q qVarG2 = p072t.g0.f10851b.g(1.0f, true);
                    C0798w c0798wA2 = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p2, 0);
                    int i9 = c0127p2.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N4 = c0127p2.n();
                    V.q qVarD4 = V.a.d(c0127p2, qVarG2);
                    c0127p2.Z();
                    if (c0127p2.f2058O) {
                        c0127p2.m(c0810i2);
                    } else {
                        c0127p2.i0();
                    }
                    C0103d.V(c0809h5, c0127p2, c0798wA2);
                    C0103d.V(c0809h6, c0127p2, interfaceC0124n0N4);
                    if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i9))) {
                        p046m0.a.h(i9, c0127p2, i9, c0809h7);
                    }
                    C0103d.V(c0809h8, c0127p2, qVarD4);
                    String title2 = track2.getTitle();
                    W1.b bVar2 = this.f3719g;
                    D0.J jB2 = D0.J.b(bVar2.f5204k, 0L, 0L, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777211);
                    W1.a aVar2 = this.f3718f;
                    G.M.b(title2, null, aVar2.f5173b, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB2, c0127p2, 0, 3120, 55290);
                    G.M.b(track2.getArtistLineDisplay(), null, aVar2.f5175d, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, D0.J.b(bVar2.f5204k, 0L, p3.l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p2, 0, 3120, 55290);
                    c0127p2.q(true);
                    AbstractC0078n.a(p3.l.E(), null, androidx.compose.foundation.layout.a.t(nVar2, 15), aVar2.f5179h, c0127p2, 432);
                    AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.x(nVar2, 6));
                    c0127p2.q(true);
                }
                break;
        }
        return p064q2.y.f10150a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public A1(Track track, W1.b bVar, W1.a aVar) {
        this.f3717e = track;
        this.f3719g = bVar;
        this.f3718f = aVar;
    }
}
