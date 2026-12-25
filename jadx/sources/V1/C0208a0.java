package V1;

import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.InterfaceC0124n0;
import com.ar.music.app.data.Track;
import java.util.ArrayList;
import p009c0.C0518u;
import p072t.AbstractC0778b;
import p072t.AbstractC0785i;
import p072t.AbstractC0790n;
import p072t.AbstractC0796u;
import p072t.C0798w;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: renamed from: V1.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0208a0 implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Track f4439d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ W1.b f4440e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ W1.a f4441f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Integer f4442g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f4443h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f4444i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f4445j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ S2 f4446k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ ArrayList f4447l;

    public C0208a0(Track track, W1.b bVar, W1.a aVar, Integer num, String str, boolean z3, boolean z4, S2 s3, ArrayList arrayList) {
        this.f4439d = track;
        this.f4440e = bVar;
        this.f4441f = aVar;
        this.f4442g = num;
        this.f4443h = str;
        this.f4444i = z3;
        this.f4445j = z4;
        this.f4446k = s3;
        this.f4447l = arrayList;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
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
            V.q qVarD2 = androidx.compose.foundation.layout.a.d(androidx.compose.foundation.layout.a.h(nVar, 1.0f));
            V.i iVar = V.b.f3661d;
            p069s0.H hE = AbstractC0790n.e(iVar, false);
            int i5 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
            V.q qVarD3 = V.a.d(c0127p, qVarD2);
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
            C0103d.V(c0809h4, c0127p, qVarD3);
            androidx.compose.foundation.layout.b bVar = androidx.compose.foundation.layout.b.f5765a;
            int i6 = Track.$stable | 432;
            Track track = this.f4439d;
            p046m0.d.r(track, androidx.compose.foundation.layout.a.d(androidx.compose.foundation.layout.a.h(nVar, 1.0f)), 18, c0127p, i6);
            c0127p.V(-385829997);
            Integer num = this.f4442g;
            if (num != null) {
                p3.d.c(N2.o.L0(2, num.toString()), androidx.compose.foundation.layout.a.n(bVar.a(nVar, iVar), 8), c0127p, 0);
            }
            c0127p.q(false);
            c0127p.V(-385825719);
            String str = this.f4443h;
            if (str != null) {
                p3.d.c(str, androidx.compose.foundation.layout.a.n(bVar.a(nVar, V.b.f3663f), 8), c0127p, 0);
            }
            c0127p.q(false);
            c0127p.V(-385820496);
            boolean z3 = this.f4445j;
            boolean zH = c0127p.h(z3);
            S2 s3 = this.f4446k;
            boolean zI = zH | c0127p.i(s3) | c0127p.i(track);
            ArrayList arrayList = this.f4447l;
            boolean zI2 = zI | c0127p.i(arrayList);
            Object objL = c0127p.L();
            if (zI2 || objL == C0119l.f2024a) {
                objL = new Z(z3, s3, track, arrayList, 0);
                c0127p.f0(objL);
            }
            c0127p.q(false);
            p3.d.h(this.f4444i, (D2.a) objL, androidx.compose.foundation.layout.a.n(bVar.a(nVar, V.b.f3669l), 8), 0.0f, false, null, c0127p, 0, 56);
            c0127p.q(true);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 10));
            String title = track.getTitle();
            W1.b bVar2 = this.f4440e;
            D0.J jB = D0.J.b(bVar2.f5203j, 0L, p3.l.L(14.5d), I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209);
            W1.a aVar = this.f4441f;
            float f4 = 4;
            G.M.b(title, androidx.compose.foundation.layout.a.p(nVar, f4, 0.0f, 2), aVar.f5173b, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, jB, c0127p, 48, 3120, 55288);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 2));
            G.M.b(track.getArtistLineDisplay(), androidx.compose.foundation.layout.a.p(nVar, f4, 0.0f, 2), aVar.f5174c, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, bVar2.f5204k, c0127p, 48, 3120, 55288);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 6));
            V.q qVarR = androidx.compose.foundation.layout.a.r(androidx.compose.foundation.layout.a.p(nVar, f4, 0.0f, 2), 0.0f, 0.0f, 0.0f, f4, 7);
            p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p, 48);
            int i7 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
            V.q qVarD4 = V.a.d(c0127p, qVarR);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h, c0127p, e0VarB);
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N3);
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i7))) {
                p046m0.a.h(i7, c0127p, i7, c0809h3);
            }
            C0103d.V(c0809h4, c0127p, qVarD4);
            C0.i(track.getAlbumTitle(), p072t.g0.f10851b.g(1.0f, true), null, c0127p, 0, 4);
            C0.i("AR STREAM", null, new C0518u(aVar.f5179h), c0127p, 6, 2);
            c0127p.q(true);
            c0127p.q(true);
        }
        return p064q2.y.f10150a;
    }
}
