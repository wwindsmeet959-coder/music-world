package V1;

import G.AbstractC0078n;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.InterfaceC0124n0;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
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
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: renamed from: V1.x1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0323x1 implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ W1.b f5023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ W1.a f5024e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f5025f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f5026g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f5027h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ S2 f5028i;

    public C0323x1(W1.b bVar, W1.a aVar, List list, long j4, List list2, S2 s3) {
        this.f5023d = bVar;
        this.f5024e = aVar;
        this.f5025f = list;
        this.f5026g = j4;
        this.f5027h = list2;
        this.f5028i = s3;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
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
            V.q qVarA = androidx.compose.foundation.a.a(G2.a.n(androidx.compose.foundation.layout.a.t(nVar, C0.w(c0127p) ? 88 : 112), p086x.e.a(24)), new p009c0.C(p067r2.m.u(new C0518u(AbstractC0514p.d(4292896059L)), new C0518u(AbstractC0514p.d(4287442751L)), new C0518u(AbstractC0514p.d(4281998126L))), null, 0L, 9187343241974906880L, 0));
            p069s0.H hE = AbstractC0790n.e(V.b.f3665h, false);
            int i5 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
            V.q qVarD2 = V.a.d(c0127p, qVarA);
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
            AbstractC0078n.a(p3.l.E(), null, androidx.compose.foundation.layout.a.t(nVar, C0.w(c0127p) ? 36 : 44), C0518u.f7295d, c0127p, 3120);
            c0127p.q(true);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 16));
            V.q qVarG = p072t.g0.f10851b.g(1.0f, true);
            C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
            int i6 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
            V.q qVarD3 = V.a.d(c0127p, qVarG);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h, c0127p, c0798wA);
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N3);
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i6))) {
                p046m0.a.h(i6, c0127p, i6, c0809h3);
            }
            C0103d.V(c0809h4, c0127p, qVarD3);
            C0.i("Your collection", null, null, c0127p, 6, 6);
            float f4 = 4;
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f4));
            W1.b bVar = this.f5023d;
            D0.J jB = D0.J.b(bVar.f5200g, 0L, C0.w(c0127p) ? p3.l.M(29) : p3.l.M(36), null, null, null, 0L, 0L, null, null, 16777213);
            W1.a aVar = this.f5024e;
            G.M.b("Liked Songs", null, aVar.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, jB, c0127p, 6, 0, 65530);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f4));
            List list = this.f5025f;
            int size = list.size();
            String str = list.size() == 1 ? "song" : "songs";
            G.M.b(size + " " + str + " · " + ModelsKt.formatDuration(Long.valueOf(this.f5026g)), null, aVar.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar.f5204k, c0127p, 0, 0, 65530);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, (float) 12));
            p072t.e0 e0VarB2 = p072t.d0.b(AbstractC0785i.h((float) 8), V.b.f3670m, c0127p, 6);
            int i7 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N4 = c0127p.n();
            V.q qVarD4 = V.a.d(c0127p, nVar);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h, c0127p, e0VarB2);
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N4);
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i7))) {
                p046m0.a.h(i7, c0127p, i7, c0809h3);
            }
            C0103d.V(c0809h4, c0127p, qVarD4);
            c0127p.V(1673718783);
            List list2 = this.f5027h;
            boolean zI = c0127p.i(list2);
            S2 s3 = this.f5028i;
            boolean zI2 = zI | c0127p.i(s3);
            Object objL = c0127p.L();
            J.W w3 = C0119l.f2024a;
            if (zI2 || objL == w3) {
                objL = new U(list2, s3, 10);
                c0127p.f0(objL);
            }
            c0127p.q(false);
            C0.j("Play", (D2.a) objL, null, p000a.a.n0(), null, true, false, false, false, C0.w(c0127p), c0127p, 196614, 468);
            c0127p.V(1673724917);
            boolean zI3 = c0127p.i(s3) | c0127p.i(list2);
            Object objL2 = c0127p.L();
            if (zI3 || objL2 == w3) {
                objL2 = new U(s3, list2, 11);
                c0127p.f0(objL2);
            }
            c0127p.q(false);
            C0.j("Shuffle", (D2.a) objL2, null, p3.d.H(), null, false, false, false, false, C0.w(c0127p), c0127p, 6, 500);
            c0127p.V(1673728520);
            if (!C0.w(c0127p)) {
                c0127p.V(1673730009);
                boolean zI4 = c0127p.i(s3);
                Object objL3 = c0127p.L();
                if (zI4 || objL3 == w3) {
                    objL3 = new C0219c1(s3, 10);
                    c0127p.f0(objL3);
                }
                c0127p.q(false);
                C0.j("New playlist", (D2.a) objL3, null, p3.l.D(), null, false, false, false, false, false, c0127p, 6, AnalyticsListener.EVENT_AUDIO_DECODER_RELEASED);
            }
            c0127p.q(false);
            c0127p.q(true);
            c0127p.q(true);
            c0127p.q(true);
        }
        return p064q2.y.f10150a;
    }
}
