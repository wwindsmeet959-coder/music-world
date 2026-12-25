package V1;

import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.InterfaceC0124n0;
import androidx.media3.exoplayer.RendererCapabilities;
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
public final class Z0 implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f4406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Track f4407e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f4408f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f4409g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f4410h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f4411i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f4412j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ j4 f4413k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ S2 f4414l;

    public Z0(boolean z3, Track track, String str, String str2, String str3, boolean z4, boolean z5, j4 j4Var, S2 s3) {
        this.f4406d = z3;
        this.f4407e = track;
        this.f4408f = str;
        this.f4409g = str2;
        this.f4410h = str3;
        this.f4411i = z4;
        this.f4412j = z5;
        this.f4413k = j4Var;
        this.f4414l = s3;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        C0127p c0127p = (C0127p) obj2;
        int iIntValue = ((Number) obj3).intValue();
        E2.l.e("$this$GlassPanel", (p072t.r) obj);
        if ((iIntValue & 17) == 16 && c0127p.C()) {
            c0127p.Q();
        } else {
            J.W w3 = C0119l.f2024a;
            String str = this.f4409g;
            String str2 = this.f4408f;
            Track track = this.f4407e;
            V.n nVar = V.n.f3688a;
            if (this.f4406d) {
                c0127p.V(27881873);
                V.q qVarH = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
                p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p, 48);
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
                V.q qVarG = p072t.g0.f10851b.g(1.0f, true);
                int i5 = Track.$stable;
                String str3 = this.f4410h;
                boolean z3 = this.f4411i;
                boolean z4 = this.f4412j;
                j4 j4Var = this.f4413k;
                S2 s3 = this.f4414l;
                E1.b.e(track, str2, str, str3, z3, z4, j4Var, s3, qVarG, c0127p, i5 | 18874368);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 26));
                V.q qVarX = androidx.compose.foundation.layout.a.x(nVar, 300);
                c0127p.V(1361797652);
                boolean zH = c0127p.h(z4) | c0127p.i(s3) | c0127p.i(track);
                Object objL = c0127p.L();
                if (zH || objL == w3) {
                    objL = new U0(z4, s3, track, 2);
                    c0127p.f0(objL);
                }
                c0127p.q(false);
                E1.b.g(track, str, qVarX, (D2.a) objL, c0127p, i5 | RendererCapabilities.DECODER_SUPPORT_MASK);
                c0127p.q(true);
                c0127p.q(false);
            } else {
                c0127p.V(28295785);
                V.q qVarH2 = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
                C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
                int i6 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                V.q qVarD2 = V.a.d(c0127p, qVarH2);
                InterfaceC0812k.f11355c.getClass();
                C0810i c0810i2 = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i2);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, c0798wA);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N2);
                C0809h c0809h2 = C0811j.f11352g;
                if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i6))) {
                    p046m0.a.h(i6, c0127p, i6, c0809h2);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD2);
                V.q qVarJ = androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.a.h(nVar, 1.0f), 280);
                c0127p.V(1361805204);
                boolean z5 = this.f4412j;
                boolean zH2 = c0127p.h(z5);
                S2 s4 = this.f4414l;
                boolean zI = zH2 | c0127p.i(s4) | c0127p.i(track);
                Object objL2 = c0127p.L();
                if (zI || objL2 == w3) {
                    objL2 = new U0(z5, s4, track, 3);
                    c0127p.f0(objL2);
                }
                c0127p.q(false);
                int i7 = Track.$stable;
                E1.b.g(track, str, qVarJ, (D2.a) objL2, c0127p, i7 | RendererCapabilities.DECODER_SUPPORT_MASK);
                E1.b.e(track, str2, str, this.f4410h, this.f4411i, z5, this.f4413k, s4, B.j.e(nVar, 18, c0127p, nVar, 1.0f), c0127p, i7 | 119537664);
                c0127p.q(true);
                c0127p.q(false);
            }
        }
        return p064q2.y.f10150a;
    }
}
