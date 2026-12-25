package V1;

import J.C0103d;
import J.C0127p;
import J.InterfaceC0124n0;
import androidx.media3.exoplayer.RendererCapabilities;
import com.ar.music.app.data.Palette;
import p072t.AbstractC0778b;
import p072t.AbstractC0785i;
import p072t.AbstractC0790n;
import p072t.AbstractC0796u;
import p072t.C0798w;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: loaded from: classes.dex */
public final class Y implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ W1.b f4376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ W1.a f4377e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f4378f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f4379g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f4380h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f4381i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f4382j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Palette f4383k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f4384l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f4385m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ D2.a f4386n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f4387o;

    public Y(W1.b bVar, W1.a aVar, String str, String str2, String str3, boolean z3, String str4, Palette palette, String str5, String str6, D2.a aVar2, boolean z4) {
        this.f4376d = bVar;
        this.f4377e = aVar;
        this.f4378f = str;
        this.f4379g = str2;
        this.f4380h = str3;
        this.f4381i = z3;
        this.f4382j = str4;
        this.f4383k = palette;
        this.f4384l = str5;
        this.f4385m = str6;
        this.f4386n = aVar2;
        this.f4387o = z4;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        float f4;
        C0127p c0127p;
        C0127p c0127p2 = (C0127p) obj2;
        int iIntValue = ((Number) obj3).intValue();
        E2.l.e("$this$GlassPanel", (p072t.r) obj);
        if ((iIntValue & 17) == 16 && c0127p2.C()) {
            c0127p2.Q();
        } else {
            V.n nVar = V.n.f3688a;
            C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p2, 0);
            int i4 = c0127p2.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p2.n();
            V.q qVarD = V.a.d(c0127p2, nVar);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i = C0811j.f11347b;
            c0127p2.Z();
            if (c0127p2.f2058O) {
                c0127p2.m(c0810i);
            } else {
                c0127p2.i0();
            }
            C0809h c0809h = C0811j.f11351f;
            C0103d.V(c0809h, c0127p2, c0798wA);
            C0809h c0809h2 = C0811j.f11350e;
            C0103d.V(c0809h2, c0127p2, interfaceC0124n0N);
            C0809h c0809h3 = C0811j.f11352g;
            if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i4))) {
                p046m0.a.h(i4, c0127p2, i4, c0809h3);
            }
            C0809h c0809h4 = C0811j.f11349d;
            C0103d.V(c0809h4, c0127p2, qVarD);
            V.q qVarD2 = androidx.compose.foundation.layout.a.d(androidx.compose.foundation.layout.a.h(nVar, 1.0f));
            V.i iVar = V.b.f3661d;
            p069s0.H hE = AbstractC0790n.e(iVar, false);
            int i5 = c0127p2.f2059P;
            InterfaceC0124n0 interfaceC0124n0N2 = c0127p2.n();
            V.q qVarD3 = V.a.d(c0127p2, qVarD2);
            c0127p2.Z();
            if (c0127p2.f2058O) {
                c0127p2.m(c0810i);
            } else {
                c0127p2.i0();
            }
            C0103d.V(c0809h, c0127p2, hE);
            C0103d.V(c0809h2, c0127p2, interfaceC0124n0N2);
            if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i5))) {
                p046m0.a.h(i5, c0127p2, i5, c0809h3);
            }
            C0103d.V(c0809h4, c0127p2, qVarD3);
            androidx.compose.foundation.layout.b bVar = androidx.compose.foundation.layout.b.f5765a;
            float f5 = this.f4381i ? 90 : 18;
            V.q qVarD4 = androidx.compose.foundation.layout.a.d(androidx.compose.foundation.layout.a.h(nVar, 1.0f));
            String str = this.f4382j;
            Palette palette = this.f4383k;
            String str2 = this.f4384l;
            String str3 = this.f4378f;
            p046m0.d.a(str, palette, qVarD4, str2, f5, str3, c0127p2, RendererCapabilities.DECODER_SUPPORT_MASK);
            c0127p2.V(-1267410670);
            String str4 = this.f4385m;
            if (str4 != null) {
                p3.d.c(str4, androidx.compose.foundation.layout.a.n(bVar.a(nVar, iVar), 8), c0127p2, 0);
            }
            c0127p2.q(false);
            c0127p2.V(-1267407227);
            D2.a aVar = this.f4386n;
            if (aVar != null) {
                p3.d.h(this.f4387o, aVar, androidx.compose.foundation.layout.a.n(bVar.a(nVar, V.b.f3669l), 8), 0.0f, false, null, c0127p2, 0, 56);
            }
            c0127p2.q(false);
            c0127p2.q(true);
            AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar, 10));
            W1.b bVar2 = this.f4376d;
            D0.J jB = D0.J.b(bVar2.f5203j, 0L, p3.l.L(14.5d), I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209);
            W1.a aVar2 = this.f4377e;
            float f6 = 4;
            G.M.b(str3, androidx.compose.foundation.layout.a.p(nVar, f6, 0.0f, 2), aVar2.f5173b, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, jB, c0127p2, 48, 3120, 55288);
            c0127p2.V(-424430622);
            String str5 = this.f4379g;
            if (N2.o.G0(str5)) {
                f4 = f6;
                c0127p = c0127p2;
            } else {
                AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar, 2));
                f4 = f6;
                G.M.b(str5, androidx.compose.foundation.layout.a.p(nVar, f6, 0.0f, 2), aVar2.f5174c, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, bVar2.f5204k, c0127p2, 48, 3120, 55288);
                c0127p = c0127p2;
            }
            c0127p.q(false);
            c0127p.V(-424418000);
            String str6 = this.f4380h;
            if (str6 != null && !N2.o.G0(str6)) {
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 6));
                float f7 = f4;
                C0.i(str6, androidx.compose.foundation.layout.a.r(androidx.compose.foundation.layout.a.p(nVar, f7, 0.0f, 2), 0.0f, 0.0f, 0.0f, f7, 7), null, c0127p, 48, 4);
            }
            c0127p.q(false);
            c0127p.q(true);
        }
        return p064q2.y.f10150a;
    }
}
