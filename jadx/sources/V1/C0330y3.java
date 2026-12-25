package V1;

import G.AbstractC0078n;
import G1.C0082c;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.InterfaceC0102c0;
import J.InterfaceC0124n0;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import com.ar.music.app.data.DownloadRecord;
import com.ar.music.app.data.LibrarySnapshot;
import com.ar.music.app.data.ModelsKt;
import com.ar.music.app.data.ProfileKt;
import java.util.Iterator;
import java.util.List;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p013d1.AbstractC0551d;
import p031i0.C0620e;
import p031i0.C0621f;
import p072t.AbstractC0778b;
import p072t.AbstractC0785i;
import p072t.AbstractC0790n;
import p072t.AbstractC0796u;
import p072t.C0779c;
import p072t.C0798w;
import p072t.C0799x;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: renamed from: V1.y3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0330y3 implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f5058d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f5059e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f5060f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ W1.b f5061g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ W1.a f5062h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f5063i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f5064j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0330y3(InterfaceC0102c0 interfaceC0102c0, InterfaceC0102c0 interfaceC0102c1, InterfaceC0102c0 interfaceC0102c2, InterfaceC0102c0 interfaceC0102c3, W1.b bVar, W1.a aVar) {
        this.f5059e = interfaceC0102c0;
        this.f5060f = interfaceC0102c1;
        this.f5063i = interfaceC0102c2;
        this.f5064j = interfaceC0102c3;
        this.f5061g = bVar;
        this.f5062h = aVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x0132  */
    /* JADX WARN: Code duplicated, block: B:41:0x013d  */
    private final Object d(Object obj, Object obj2, Object obj3) {
        String str;
        float f4;
        C0621f c0621f;
        C0621f c0621f2;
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
            j4 j4Var = (j4) this.f5063i;
            Iterator it = j4Var.f4702g.iterator();
            long sizeBytes = 0;
            while (it.hasNext()) {
                sizeBytes += ((DownloadRecord) it.next()).getSizeBytes();
            }
            E1.b.a("Plan", "AR MUSIC Listener", c0127p, 54);
            E1.b.a("Profiles on this device", String.valueOf(j4Var.f4703h.size()), c0127p, 6);
            E1.b.a("Library storage", "This device only", c0127p, 54);
            LibrarySnapshot librarySnapshot = j4Var.f4699d;
            E1.b.a("Saved albums", String.valueOf(librarySnapshot.getSavedAlbumIds().size()), c0127p, 6);
            E1.b.a("Downloaded songs", j4Var.f4702g.size() + (sizeBytes > 0 ? B.j.y(" · ", ModelsKt.formatBytes(sizeBytes)) : ""), c0127p, 6);
            E1.b.a("Recent searches", String.valueOf(librarySnapshot.getRecentSearches().size()), c0127p, 6);
            U1.n nVar2 = j4Var.f4695V;
            switch (nVar2.f3588a) {
                case "balanced":
                    str = "Balanced";
                    break;
                case "battery":
                case "low":
                    str = "Battery saver";
                    break;
                case "high":
                    str = "High performance";
                    break;
                default:
                    str = "Auto";
                    break;
            }
            E1.b.a("Performance", str + " · " + p067r2.l.M(nVar2.f3591d.f3542c, "/", null, null, new C0082c(3), 30).concat(" Hz"), c0127p, 6);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, (float) 12));
            V.q qVarH = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
            p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.h((float) 8), V.b.f3670m, c0127p, 6);
            int i5 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
            V.q qVarD2 = V.a.d(c0127p, qVarH);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i2 = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i2);
            } else {
                c0127p.i0();
            }
            C0809h c0809h2 = C0811j.f11351f;
            C0103d.V(c0809h2, c0127p, e0VarB);
            C0809h c0809h3 = C0811j.f11350e;
            C0103d.V(c0809h3, c0127p, interfaceC0124n0N2);
            C0809h c0809h4 = C0811j.f11352g;
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i5))) {
                p046m0.a.h(i5, c0127p, i5, c0809h4);
            }
            C0809h c0809h5 = C0811j.f11349d;
            C0103d.V(c0809h5, c0127p, qVarD2);
            C0621f c0621f3 = p3.d.f10020i;
            if (c0621f3 != null) {
                c0621f = c0621f3;
                f4 = 1.0f;
            } else {
                C0620e c0620e = new C0620e("Rounded.Upload", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i6 = p031i0.G.f8411a;
                p009c0.S s3 = new p009c0.S(C0518u.f7293b);
                E2.z zVar = new E2.z(3, false);
                zVar.m(10.0f, 16.0f);
                zVar.j(4.0f);
                zVar.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                zVar.r(-5.0f);
                zVar.j(1.59f);
                zVar.h(0.89f, 0.0f, 1.34f, -1.08f, 0.71f, -1.71f);
                zVar.k(12.71f, 3.7f);
                zVar.h(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
                zVar.k(6.71f, 8.29f);
                zVar.h(-0.63f, 0.63f, -0.19f, 1.71f, 0.7f, 1.71f);
                zVar.k(9.0f, 10.0f);
                zVar.r(5.0f);
                zVar.h(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                zVar.f();
                zVar.m(6.0f, 18.0f);
                zVar.j(12.0f);
                zVar.h(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                zVar.o(-0.45f, 1.0f, -1.0f, 1.0f);
                zVar.k(6.0f, 20.0f);
                zVar.h(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                f4 = 1.0f;
                zVar.o(0.45f, -1.0f, 1.0f, -1.0f);
                zVar.f();
                C0620e.a(c0620e, zVar.f883d, s3);
                C0621f c0621fB = c0620e.b();
                p3.d.f10020i = c0621fB;
                c0621f = c0621fB;
            }
            V.q qVarG = p072t.g0.f10851b.g(f4, true);
            c0127p.V(124233677);
            d.i iVar = (d.i) this.f5059e;
            boolean zI = c0127p.i(iVar);
            Object objL = c0127p.L();
            J.W w3 = C0119l.f2024a;
            if (zI || objL == w3) {
                objL = new H3(iVar, 1);
                c0127p.f0(objL);
            }
            c0127p.q(false);
            float f5 = f4;
            C0.j("Export library", (D2.a) objL, qVarG, c0621f, null, true, false, false, false, false, c0127p, 196614, 976);
            C0621f c0621f4 = E1.b.f831c;
            if (c0621f4 != null) {
                c0621f2 = c0621f4;
            } else {
                C0620e c0620e2 = new C0620e("Rounded.FileUpload", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i7 = p031i0.G.f8411a;
                p009c0.S s4 = new p009c0.S(C0518u.f7293b);
                E2.z zVar2 = new E2.z(3, false);
                zVar2.m(7.4f, 10.0f);
                zVar2.j(1.59f);
                zVar2.r(5.0f);
                zVar2.h(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                zVar2.j(4.0f);
                zVar2.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                zVar2.r(-5.0f);
                zVar2.j(1.59f);
                zVar2.h(0.89f, 0.0f, 1.34f, -1.08f, 0.71f, -1.71f);
                zVar2.k(12.7f, 3.7f);
                zVar2.h(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
                zVar2.k(6.7f, 8.29f);
                zVar2.g(6.07f, 8.92f, 6.51f, 10.0f, 7.4f, 10.0f);
                zVar2.f();
                zVar2.m(5.0f, 19.0f);
                zVar2.h(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                zVar2.j(12.0f);
                zVar2.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                zVar2.o(-0.45f, -1.0f, -1.0f, -1.0f);
                zVar2.i(6.0f);
                zVar2.g(5.45f, 18.0f, 5.0f, 18.45f, 5.0f, 19.0f);
                zVar2.f();
                C0620e.a(c0620e2, zVar2.f883d, s4);
                C0621f c0621fB2 = c0620e2.b();
                E1.b.f831c = c0621fB2;
                c0621f2 = c0621fB2;
            }
            V.q qVarG2 = p072t.g0.f10851b.g(f5, true);
            c0127p.V(124239910);
            d.i iVar2 = (d.i) this.f5060f;
            boolean zI2 = c0127p.i(iVar2);
            Object objL2 = c0127p.L();
            if (zI2 || objL2 == w3) {
                objL2 = new H3(iVar2, 2);
                c0127p.f0(objL2);
            }
            c0127p.q(false);
            C0.j("Import web library", (D2.a) objL2, qVarG2, c0621f2, null, false, false, false, false, false, c0127p, 6, AnalyticsListener.EVENT_AUDIO_DECODER_INITIALIZED);
            c0127p.q(true);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 6));
            V.q qVarH2 = androidx.compose.foundation.layout.a.h(nVar, f5);
            p072t.e0 e0VarB2 = p072t.d0.b(AbstractC0785i.f10864f, V.b.f3671n, c0127p, 54);
            int i8 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
            V.q qVarD3 = V.a.d(c0127p, qVarH2);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i2);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h2, c0127p, e0VarB2);
            C0103d.V(c0809h3, c0127p, interfaceC0124n0N3);
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i8))) {
                p046m0.a.h(i8, c0127p, i8, c0809h4);
            }
            C0103d.V(c0809h5, c0127p, qVarD3);
            G.M.b("Import reads the JSON exported from AR MUSIC on the web.", p072t.g0.f10851b.g(f5, true), this.f5062h.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(this.f5061g.f5204k, 0L, p3.l.M(11), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 6, 0, 65528);
            c0127p.V(124259543);
            S2 s5 = (S2) this.f5064j;
            boolean zI3 = c0127p.i(s5);
            Object objL3 = c0127p.L();
            if (zI3 || objL3 == w3) {
                objL3 = new C0246h3(s5, 23);
                c0127p.f0(objL3);
            }
            c0127p.q(false);
            C0.t("Clear searches", (D2.a) objL3, null, null, null, !librarySnapshot.getRecentSearches().isEmpty(), c0127p, 6, 28);
            c0127p.q(true);
            c0127p.q(true);
        }
        return p064q2.y.f10150a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [J.p] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [int] */
    /* JADX WARN: Type inference failed for: r13v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r23v3, types: [J.p] */
    /* JADX WARN: Type inference failed for: r23v4, types: [J.p] */
    /* JADX WARN: Type inference failed for: r23v5, types: [J.p] */
    /* JADX WARN: Type inference failed for: r23v6, types: [J.p] */
    /* JADX WARN: Type inference failed for: r2v54, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v37, types: [J.p] */
    /* JADX WARN: Type inference failed for: r8v12, types: [J.p] */
    /* JADX WARN: Type inference failed for: r8v28, types: [J.p] */
    /* JADX WARN: Type inference failed for: r8v29, types: [J.p] */
    /* JADX WARN: Type inference failed for: r8v8, types: [J.p] */
    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        float f4;
        C0127p c0127p;
        C0809h c0809h;
        C0809h c0809h2;
        C0810i c0810i;
        C0809h c0809h3;
        W1.a aVar;
        W1.b bVar;
        ?? r0;
        ?? r13;
        float f5;
        float f6;
        p072t.g0 g0Var;
        Object obj4;
        S2 s3;
        C0809h c0809h4;
        C0809h c0809h5;
        C0809h c0809h6;
        C0810i c0810i2;
        V.h hVar;
        W1.b bVar2;
        boolean z3;
        C0810i c0810i3;
        C0809h c0809h7;
        C0809h c0809h8;
        C0809h c0809h9;
        C0809h c0809h10;
        C0810i c0810i4;
        C0809h c0809h11;
        float f7;
        S2 s4;
        W1.b bVar3;
        V.n nVar;
        float f8;
        W1.a aVar2;
        int i4;
        ?? r12;
        C0810i c0810i5;
        C0809h c0809h12;
        W1.a aVar3;
        Object obj5;
        boolean z4;
        long j4;
        int i5;
        long j5;
        float f9;
        InterfaceC0102c0 interfaceC0102c0;
        InterfaceC0102c0 interfaceC0102c1;
        C0810i c0810i6;
        C0809h c0809h13;
        C0810i c0810i7;
        C0809h c0809h14;
        switch (this.f5058d) {
            case 0:
                C0127p c0127p2 = (C0127p) obj2;
                int iIntValue = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((iIntValue & 17) == 16 && c0127p2.C()) {
                    c0127p2.Q();
                } else {
                    V.n nVar2 = V.n.f3688a;
                    C0779c c0779c = AbstractC0785i.f10861c;
                    V.g gVar = V.b.f3673p;
                    C0798w c0798wA = AbstractC0796u.a(c0779c, gVar, c0127p2, 0);
                    int i6 = c0127p2.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N = c0127p2.n();
                    V.q qVarD = V.a.d(c0127p2, androidx.compose.foundation.layout.a.f5764c);
                    InterfaceC0812k.f11355c.getClass();
                    C0810i c0810i8 = C0811j.f11347b;
                    c0127p2.Z();
                    if (c0127p2.f2058O) {
                        c0127p2.m(c0810i8);
                    } else {
                        c0127p2.i0();
                    }
                    C0809h c0809h15 = C0811j.f11351f;
                    C0103d.V(c0809h15, c0127p2, c0798wA);
                    C0809h c0809h16 = C0811j.f11350e;
                    C0103d.V(c0809h16, c0127p2, interfaceC0124n0N);
                    C0809h c0809h17 = C0811j.f11352g;
                    if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i6))) {
                        p046m0.a.h(i6, c0127p2, i6, c0809h17);
                    }
                    C0809h c0809h18 = C0811j.f11349d;
                    C0103d.V(c0809h18, c0127p2, qVarD);
                    float f10 = 20;
                    float f11 = 12;
                    float f12 = 6;
                    V.q qVarQ = androidx.compose.foundation.layout.a.q(androidx.compose.foundation.layout.a.h(nVar2, 1.0f), f10, 18, f11, f12);
                    V.h hVar2 = V.b.f3670m;
                    p072t.g0 g0Var2 = AbstractC0785i.f10859a;
                    p072t.e0 e0VarB = p072t.d0.b(g0Var2, hVar2, c0127p2, 48);
                    int i7 = c0127p2.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N2 = c0127p2.n();
                    V.q qVarD2 = V.a.d(c0127p2, qVarQ);
                    c0127p2.Z();
                    if (c0127p2.f2058O) {
                        c0127p2.m(c0810i8);
                    } else {
                        c0127p2.i0();
                    }
                    C0103d.V(c0809h15, c0127p2, e0VarB);
                    C0103d.V(c0809h16, c0127p2, interfaceC0124n0N2);
                    if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i7))) {
                        p046m0.a.h(i7, c0127p2, i7, c0809h17);
                    }
                    C0103d.V(c0809h18, c0127p2, qVarD2);
                    V.q qVarG = p072t.g0.f10851b.g(1.0f, true);
                    C0798w c0798wA2 = AbstractC0796u.a(c0779c, gVar, c0127p2, 0);
                    int i8 = c0127p2.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N3 = c0127p2.n();
                    V.q qVarD3 = V.a.d(c0127p2, qVarG);
                    c0127p2.Z();
                    if (c0127p2.f2058O) {
                        c0127p2.m(c0810i8);
                    } else {
                        c0127p2.i0();
                    }
                    C0103d.V(c0809h15, c0127p2, c0798wA2);
                    C0103d.V(c0809h16, c0127p2, interfaceC0124n0N3);
                    if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i8))) {
                        p046m0.a.h(i8, c0127p2, i8, c0809h17);
                    }
                    C0103d.V(c0809h18, c0127p2, qVarD3);
                    C0.i("Playback", null, null, c0127p2, 6, 6);
                    float f13 = 3;
                    AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar2, f13));
                    W1.b bVar4 = this.f5061g;
                    D0.J j6 = bVar4.f5201h;
                    W1.a aVar4 = this.f5062h;
                    G.M.b("In the queue", null, aVar4.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j6, c0127p2, 6, 0, 65530);
                    AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar2, f13));
                    j4 j4Var = (j4) this.f5063i;
                    int size = j4Var.f4681H.size();
                    List list = j4Var.f4681H;
                    int size2 = (list.size() - j4Var.f4682I) - 1;
                    if (size2 < 0) {
                        size2 = 0;
                    }
                    boolean z5 = j4Var.f4687N;
                    G.M.b(size + " tracks · " + size2 + " up next" + (j4Var.f4685L ? " · Mood radio".concat(z5 ? " · adding more…" : "") : ""), null, aVar4.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar4.f5204k, c0127p2, 0, 0, 65530);
                    c0127p2.q(true);
                    C0621f c0621fF = p3.l.F();
                    float f14 = (float) 38;
                    c0127p2.V(-58729320);
                    S2 s5 = (S2) this.f5064j;
                    boolean zI = c0127p2.i(s5);
                    Object objL = c0127p2.L();
                    Object obj6 = C0119l.f2024a;
                    if (zI || objL == obj6) {
                        objL = new C0246h3(s5, 9);
                        c0127p2.f0(objL);
                    }
                    c0127p2.q(false);
                    C0.k(c0621fF, (D2.a) objL, null, "Close queue", false, false, f14, f10, null, false, c0127p2, 14158848, 820);
                    c0127p2.q(true);
                    c0127p2.V(-1628253498);
                    V.h hVar3 = V.b.f3671n;
                    if (z5) {
                        V.q qVarO = androidx.compose.foundation.layout.a.o(nVar2, f10, 4);
                        p072t.e0 e0VarB2 = p072t.d0.b(AbstractC0785i.h(8), hVar3, c0127p2, 54);
                        int i9 = c0127p2.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N4 = c0127p2.n();
                        V.q qVarD4 = V.a.d(c0127p2, qVarO);
                        c0127p2.Z();
                        if (c0127p2.f2058O) {
                            c0810i7 = c0810i8;
                            c0127p2.m(c0810i7);
                        } else {
                            c0810i7 = c0810i8;
                            c0127p2.i0();
                        }
                        C0103d.V(c0809h15, c0127p2, e0VarB2);
                        C0103d.V(c0809h16, c0127p2, interfaceC0124n0N4);
                        if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i9))) {
                            c0809h14 = c0809h17;
                            p046m0.a.h(i9, c0127p2, i9, c0809h14);
                        } else {
                            c0809h14 = c0809h17;
                        }
                        C0103d.V(r58, c0127p2, qVarD4);
                        aVar = aVar4;
                        c0809h3 = c0809h14;
                        C0.o(aVar4.f5179h, 0.0f, c0127p2, 0, 2);
                        c0809h = c0809h16;
                        c0809h2 = c0809h15;
                        c0810i = c0810i7;
                        f4 = f10;
                        bVar = bVar4;
                        G.M.b("Finding more songs in the same mood…", null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar4.f5204k, c0127p2, 6, 0, 65530);
                        c0127p = c0127p2;
                        c0127p.q(true);
                    } else {
                        f4 = f10;
                        c0127p = c0127p2;
                        c0809h = c0809h16;
                        c0809h2 = c0809h15;
                        c0810i = c0810i8;
                        c0809h3 = c0809h17;
                        aVar = aVar4;
                        bVar = bVar4;
                    }
                    c0127p.q(false);
                    c0127p.V(-1628240240);
                    I0.E e4 = AbstractC0514p.f7286a;
                    String str = j4Var.f4688O;
                    if (str != null) {
                        V.q qVarO2 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.b(G2.a.n(androidx.compose.foundation.layout.a.o(androidx.compose.foundation.layout.a.h(nVar2, 1.0f), 16, f12), p086x.e.a(14)), C0518u.c(0.12f, aVar.f5183l), e4), f11, 8);
                        p072t.e0 e0VarB3 = p072t.d0.b(g0Var2, hVar3, c0127p, 48);
                        int i10 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N5 = c0127p.n();
                        V.q qVarD5 = V.a.d(c0127p, qVarO2);
                        c0127p.Z();
                        if (c0127p.f2058O) {
                            c0810i6 = c0810i;
                            c0127p.m(c0810i6);
                        } else {
                            c0810i6 = c0810i;
                            c0127p.i0();
                        }
                        C0810i c0810i9 = c0810i6;
                        C0809h c0809h19 = c0809h2;
                        C0103d.V(c0809h19, c0127p, e0VarB3);
                        C0809h c0809h20 = c0809h;
                        C0103d.V(c0809h20, c0127p, interfaceC0124n0N5);
                        if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i10))) {
                            c0809h13 = c0809h3;
                            p046m0.a.h(i10, c0127p, i10, c0809h13);
                        } else {
                            c0809h13 = c0809h3;
                        }
                        C0103d.V(r58, c0127p, qVarD5);
                        g0Var = g0Var2;
                        hVar = hVar3;
                        f5 = f11;
                        f6 = f12;
                        c0809h5 = c0809h20;
                        c0809h4 = c0809h13;
                        c0809h6 = c0809h19;
                        c0810i2 = c0810i9;
                        W1.b bVar5 = bVar;
                        C0127p c0127p3 = c0127p;
                        bVar2 = bVar5;
                        C0127p c0127p4 = c0127p3;
                        G.M.b("Radio: " + str, p072t.g0.f10851b.g(1.0f, true), aVar.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar5.f5204k, c0127p3, 0, 0, 65528);
                        c0127p4.V(-58695055);
                        s3 = s5;
                        boolean zI2 = c0127p4.i(s3);
                        Object objL2 = c0127p4.L();
                        obj4 = obj6;
                        if (zI2 || objL2 == obj4) {
                            objL2 = new C0246h3(s3, 10);
                            c0127p4.f0(objL2);
                        }
                        r13 = 0;
                        c0127p4.q(false);
                        C0.t("Try again", (D2.a) objL2, null, null, null, false, c0127p4, 6, 60);
                        z3 = true;
                        c0127p4.q(true);
                        r0 = c0127p4;
                    } else {
                        r0 = c0127p;
                        r13 = 0;
                        f5 = f11;
                        f6 = f12;
                        g0Var = g0Var2;
                        obj4 = obj6;
                        s3 = s5;
                        c0809h4 = c0809h3;
                        c0809h5 = c0809h;
                        c0809h6 = c0809h2;
                        c0810i2 = c0810i;
                        hVar = hVar3;
                        bVar2 = bVar;
                        z3 = true;
                    }
                    r0.q(r13);
                    float f15 = 16;
                    float f16 = f6;
                    C0.e(6, r13, r0, androidx.compose.foundation.layout.a.o(nVar2, f15, f16));
                    InterfaceC0102c0 interfaceC0102c2 = (InterfaceC0102c0) this.f5059e;
                    if (E2.l.a((String) interfaceC0102c2.getValue(), "queue")) {
                        r0.V(1064853398);
                        S2 s6 = s3;
                        p046m0.d.m(j4Var, s3, androidx.compose.foundation.layout.a.p(C0799x.a(nVar2), f5, 0.0f, 2), false, 0, r0, 0, 24);
                        r0.q(r13);
                        nVar = nVar2;
                        f7 = f15;
                        r12 = r13;
                        aVar2 = aVar;
                        s4 = s6;
                        c0809h9 = c0809h5;
                        c0809h10 = c0809h4;
                        c0809h8 = c0809h18;
                        c0810i4 = c0810i2;
                        c0809h11 = c0809h6;
                        bVar3 = bVar2;
                        f8 = 1.0f;
                        i4 = 1;
                    } else {
                        S2 s7 = s3;
                        r0.V(1065011808);
                        V.q qVarO3 = androidx.compose.foundation.layout.a.o(AbstractC0551d.r(C0799x.a(nVar2), AbstractC0551d.o(r0)), f4, 10);
                        C0798w c0798wA3 = AbstractC0796u.a(AbstractC0785i.h(f5), gVar, r0, 6);
                        int i11 = r0.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N6 = r0.n();
                        V.q qVarD6 = V.a.d(r0, qVarO3);
                        r0.Z();
                        if (r0.f2058O) {
                            c0810i3 = c0810i2;
                            r0.m(c0810i3);
                        } else {
                            c0810i3 = c0810i2;
                            r0.i0();
                        }
                        C0809h c0809h21 = c0809h6;
                        C0103d.V(c0809h21, r0, c0798wA3);
                        C0809h c0809h22 = c0809h5;
                        C0103d.V(c0809h22, r0, interfaceC0124n0N6);
                        if (r0.f2058O || !E2.l.a(r0.L(), Integer.valueOf(i11))) {
                            c0809h7 = c0809h4;
                            p046m0.a.h(i11, r0, i11, c0809h7);
                        } else {
                            c0809h7 = c0809h4;
                        }
                        C0103d.V(r58, r0, qVarD6);
                        W1.a aVar5 = aVar;
                        c0809h8 = r58;
                        c0809h9 = c0809h22;
                        c0809h10 = c0809h7;
                        c0810i4 = c0810i3;
                        c0809h11 = c0809h21;
                        f7 = f15;
                        s4 = s7;
                        W1.b bVar6 = bVar2;
                        bVar3 = bVar6;
                        G.M.b("Songs are found and streamed in high quality directly on this device through AR Stream. Downloaded songs are stored on this device for offline listening.", null, aVar5.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar6.f5203j, r0, 6, 0, 65530);
                        G.M.b("Lyrics are matched by title, artist, album and duration via LRCLIB. Queue, library and settings are stored on this device (Room + DataStore).", null, aVar5.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar3.f5203j, r0, 6, 0, 65530);
                        nVar = nVar2;
                        f8 = 1.0f;
                        float f17 = 14;
                        aVar2 = aVar5;
                        C0.l(androidx.compose.foundation.layout.a.h(nVar, 1.0f), 22, new p072t.Z(f17, f17, f17, f17), f13, 0.0f, R.f.b(1386868143, new C0224d1(bVar3, aVar2, (Object) r13, 2), r0), r0, 200118, 16);
                        i4 = 1;
                        r0.q(true);
                        r12 = 0;
                        r0.q(false);
                    }
                    C0.e(r12, i4, r0, null);
                    V.q qVarO4 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.layout.a.h(nVar, f8), f7, 10);
                    V.h hVar4 = hVar;
                    p072t.e0 e0VarB4 = p072t.d0.b(AbstractC0785i.f10864f, hVar4, r0, 54);
                    int i12 = r0.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N7 = r0.n();
                    V.q qVarD7 = V.a.d(r0, qVarO4);
                    r0.Z();
                    if (r0.f2058O) {
                        c0810i5 = c0810i4;
                        r0.m(c0810i5);
                    } else {
                        c0810i5 = c0810i4;
                        r0.i0();
                    }
                    C0809h c0809h23 = c0809h11;
                    C0103d.V(c0809h23, r0, e0VarB4);
                    C0809h c0809h24 = c0809h9;
                    C0103d.V(c0809h24, r0, interfaceC0124n0N7);
                    if (r0.f2058O || !E2.l.a(r0.L(), Integer.valueOf(i12))) {
                        c0809h12 = c0809h10;
                        p046m0.a.h(i12, r0, i12, c0809h12);
                    } else {
                        c0809h12 = c0809h10;
                    }
                    C0103d.V(c0809h8, r0, qVarD7);
                    InterfaceC0102c0 interfaceC0102c3 = (InterfaceC0102c0) this.f5060f;
                    boolean zBooleanValue = ((Boolean) interfaceC0102c3.getValue()).booleanValue();
                    long j7 = aVar2.f5174c;
                    if (zBooleanValue) {
                        r0.V(-1817376579);
                        p072t.e0 e0VarB5 = p072t.d0.b(g0Var, hVar4, r0, 48);
                        int i13 = r0.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N8 = r0.n();
                        V.q qVarD8 = V.a.d(r0, nVar);
                        r0.Z();
                        if (r0.f2058O) {
                            r0.m(c0810i5);
                        } else {
                            r0.i0();
                        }
                        C0103d.V(c0809h23, r0, e0VarB5);
                        C0103d.V(c0809h24, r0, interfaceC0124n0N8);
                        if (r0.f2058O || !E2.l.a(r0.L(), Integer.valueOf(i13))) {
                            p046m0.a.h(i13, r0, i13, c0809h12);
                        }
                        C0103d.V(c0809h8, r0, qVarD8);
                        W1.a aVar6 = aVar2;
                        G.M.b("Clear all?", null, aVar2.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar3.f5204k, r0, 6, 0, 65530);
                        r0.V(-1824628482);
                        S2 s8 = s4;
                        boolean zI3 = r0.i(s8);
                        Object objL3 = r0.L();
                        obj5 = obj4;
                        if (zI3 || objL3 == obj5) {
                            interfaceC0102c1 = interfaceC0102c3;
                            objL3 = new B(s8, interfaceC0102c1, 3);
                            r0.f0(objL3);
                        } else {
                            interfaceC0102c1 = interfaceC0102c3;
                        }
                        z4 = false;
                        r0.q(false);
                        aVar3 = aVar6;
                        C0.t("Yes", (D2.a) objL3, null, null, new C0518u(aVar3.f5179h), false, r0, 6, 44);
                        r0.V(-1824624363);
                        Object objL4 = r0.L();
                        if (objL4 == obj5) {
                            objL4 = new C0267m(interfaceC0102c1, 13);
                            r0.f0(objL4);
                        }
                        r0.q(false);
                        C0.t("Keep", (D2.a) objL4, null, null, new C0518u(j7), false, r0, 54, 44);
                        r0.q(true);
                        r0.q(false);
                        j4 = j7;
                        i5 = 1;
                    } else {
                        aVar3 = aVar2;
                        obj5 = obj4;
                        z4 = false;
                        r0.V(-1816959536);
                        boolean z6 = !list.isEmpty();
                        r0.V(-58610123);
                        Object objL5 = r0.L();
                        if (objL5 == obj5) {
                            objL5 = new C0267m(interfaceC0102c3, 14);
                            r0.f0(objL5);
                        }
                        r0.q(false);
                        j4 = j7;
                        i5 = 1;
                        C0.t("Clear queue", (D2.a) objL5, null, null, new C0518u(j7), z6, r0, 54, 12);
                        r0.q(false);
                    }
                    p086x.d dVar = p086x.e.f12236a;
                    V.n nVar3 = nVar;
                    V.q qVarN = G2.a.n(nVar3, dVar);
                    boolean z7 = aVar3.f5172a;
                    if (z7) {
                        j5 = C0518u.f7295d;
                        f9 = 0.06f;
                    } else {
                        j5 = C0518u.f7295d;
                        f9 = 0.55f;
                    }
                    I0.E e5 = e4;
                    V.q qVarN2 = androidx.compose.foundation.layout.a.n(p013d1.S.d(androidx.compose.foundation.a.b(qVarN, C0518u.c(f9, j5), e5), i5, aVar3.f5177f, dVar), f13);
                    p072t.e0 e0VarB6 = p072t.d0.b(AbstractC0785i.h(2), hVar2, r0, 6);
                    int i14 = r0.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N9 = r0.n();
                    V.q qVarD9 = V.a.d(r0, qVarN2);
                    r0.Z();
                    if (r0.f2058O) {
                        r0.m(c0810i5);
                    } else {
                        r0.i0();
                    }
                    C0103d.V(c0809h23, r0, e0VarB6);
                    C0103d.V(c0809h24, r0, interfaceC0124n0N9);
                    if (r0.f2058O || !E2.l.a(r0.L(), Integer.valueOf(i14))) {
                        p046m0.a.h(i14, r0, i14, c0809h12);
                    }
                    C0103d.V(c0809h8, r0, qVarD9);
                    r0.V(-1824599651);
                    for (p064q2.i iVar : p067r2.m.u(new p064q2.i("queue", "Queue"), new p064q2.i("info", "Info"))) {
                        String str2 = (String) iVar.f10128d;
                        String str3 = (String) iVar.f10129e;
                        boolean zA = E2.l.a((String) interfaceC0102c2.getValue(), str2);
                        V.q qVarB = androidx.compose.foundation.a.b(G2.a.n(nVar3, p086x.e.f12236a), zA ? aVar3.f5173b : C0518u.f7298g, e5);
                        r0.V(98650153);
                        boolean zG = r0.g(str2);
                        Object objL6 = r0.L();
                        if (zG || objL6 == obj5) {
                            interfaceC0102c0 = interfaceC0102c2;
                            objL6 = new C0325x3(str2, interfaceC0102c0, 0);
                            r0.f0(objL6);
                        } else {
                            interfaceC0102c0 = interfaceC0102c2;
                        }
                        r0.q(z4);
                        float f18 = f16;
                        V.q qVarO5 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(qVarB, false, null, null, (D2.a) objL6, 7), 13, f18);
                        p069s0.H hE = AbstractC0790n.e(V.b.f3665h, z4);
                        int i15 = r0.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N10 = r0.n();
                        V.q qVarD10 = V.a.d(r0, qVarO5);
                        InterfaceC0812k.f11355c.getClass();
                        C0810i c0810i10 = C0811j.f11347b;
                        r0.Z();
                        V.n nVar4 = nVar3;
                        if (r0.f2058O) {
                            r0.m(c0810i10);
                        } else {
                            r0.i0();
                        }
                        C0103d.V(C0811j.f11351f, r0, hE);
                        C0103d.V(C0811j.f11350e, r0, interfaceC0124n0N10);
                        C0809h c0809h25 = C0811j.f11352g;
                        if (r0.f2058O || !E2.l.a(r0.L(), Integer.valueOf(i15))) {
                            p046m0.a.h(i15, r0, i15, c0809h25);
                        }
                        C0103d.V(C0811j.f11349d, r0, qVarD10);
                        D0.J jB = D0.J.b(bVar3.f5205l, 0L, p3.l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213);
                        G.M.b(str3, null, zA ? z7 ? AbstractC0514p.d(4279505942L) : C0518u.f7295d : j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, jB, r0, 0, 0, 65530);
                        r0.q(true);
                        i5 = 1;
                        f16 = f18;
                        interfaceC0102c2 = interfaceC0102c0;
                        e5 = e5;
                        aVar3 = aVar3;
                        obj5 = obj5;
                        nVar3 = nVar4;
                        z7 = z7;
                        z4 = false;
                    }
                    ?? r4 = i5;
                    r0.q(z4);
                    r0.q(r4);
                    r0.q(r4);
                    r0.q(r4);
                }
                return p064q2.y.f10150a;
            case 1:
                C0127p c0127p5 = (C0127p) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((iIntValue2 & 17) == 16 && c0127p5.C()) {
                    c0127p5.Q();
                } else {
                    V.n nVar5 = V.n.f3688a;
                    C0798w c0798wA4 = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p5, 0);
                    int i16 = c0127p5.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N11 = c0127p5.n();
                    V.q qVarD11 = V.a.d(c0127p5, nVar5);
                    InterfaceC0812k.f11355c.getClass();
                    C0810i c0810i11 = C0811j.f11347b;
                    c0127p5.Z();
                    if (c0127p5.f2058O) {
                        c0127p5.m(c0810i11);
                    } else {
                        c0127p5.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p5, c0798wA4);
                    C0103d.V(C0811j.f11350e, c0127p5, interfaceC0124n0N11);
                    C0809h c0809h26 = C0811j.f11352g;
                    if (c0127p5.f2058O || !E2.l.a(c0127p5.L(), Integer.valueOf(i16))) {
                        p046m0.a.h(i16, c0127p5, i16, c0809h26);
                    }
                    C0103d.V(C0811j.f11349d, c0127p5, qVarD11);
                    C0.i("Privacy", null, null, c0127p5, 6, 6);
                    float f19 = 8;
                    AbstractC0778b.b(c0127p5, androidx.compose.foundation.layout.a.j(nVar5, f19));
                    InterfaceC0102c0 interfaceC0102c4 = (InterfaceC0102c0) this.f5059e;
                    boolean zBooleanValue2 = ((Boolean) interfaceC0102c4.getValue()).booleanValue();
                    c0127p5.V(-968832774);
                    boolean zG2 = c0127p5.g(interfaceC0102c4);
                    Object objL7 = c0127p5.L();
                    J.W w3 = C0119l.f2024a;
                    if (zG2 || objL7 == w3) {
                        objL7 = new C0262l(interfaceC0102c4, 9);
                        c0127p5.f0(objL7);
                    }
                    c0127p5.q(false);
                    p3.l.k("Private local presentation", "Hides your listening stats, top artists and recently played from the profile screen.", zBooleanValue2, false, (D2.c) objL7, c0127p5, 54, 8);
                    InterfaceC0102c0 interfaceC0102c5 = (InterfaceC0102c0) this.f5060f;
                    boolean zBooleanValue3 = ((Boolean) interfaceC0102c5.getValue()).booleanValue();
                    boolean z8 = !((Boolean) interfaceC0102c4.getValue()).booleanValue();
                    c0127p5.V(-968826724);
                    boolean zG3 = c0127p5.g(interfaceC0102c5);
                    Object objL8 = c0127p5.L();
                    if (zG3 || objL8 == w3) {
                        objL8 = new C0262l(interfaceC0102c5, 10);
                        c0127p5.f0(objL8);
                    }
                    c0127p5.q(false);
                    p3.l.k("Show listening history", "Allows top artists and mood stats to appear on your profile.", zBooleanValue3, z8, (D2.c) objL8, c0127p5, 54, 0);
                    InterfaceC0102c0 interfaceC0102c6 = (InterfaceC0102c0) this.f5063i;
                    boolean zBooleanValue4 = ((Boolean) interfaceC0102c6.getValue()).booleanValue();
                    boolean z9 = !((Boolean) interfaceC0102c4.getValue()).booleanValue();
                    c0127p5.V(-968820773);
                    boolean zG4 = c0127p5.g(interfaceC0102c6);
                    Object objL9 = c0127p5.L();
                    if (zG4 || objL9 == w3) {
                        objL9 = new C0262l(interfaceC0102c6, 11);
                        c0127p5.f0(objL9);
                    }
                    c0127p5.q(false);
                    p3.l.k("Show recently played", "Allows the Recently played list to appear on your profile.", zBooleanValue4, z9, (D2.c) objL9, c0127p5, 54, 0);
                    InterfaceC0102c0 interfaceC0102c7 = (InterfaceC0102c0) this.f5064j;
                    boolean zBooleanValue5 = ((Boolean) interfaceC0102c7.getValue()).booleanValue();
                    c0127p5.V(-968815236);
                    boolean zG5 = c0127p5.g(interfaceC0102c7);
                    Object objL10 = c0127p5.L();
                    if (zG5 || objL10 == w3) {
                        objL10 = new C0262l(interfaceC0102c7, 12);
                        c0127p5.f0(objL10);
                    }
                    c0127p5.q(false);
                    p3.l.k("Show profile picture", "Shows your picture; when off, your theme monogram is shown instead.", zBooleanValue5, false, (D2.c) objL10, c0127p5, 54, 8);
                    AbstractC0778b.b(c0127p5, androidx.compose.foundation.layout.a.j(nVar5, f19));
                    G.M.b(ProfileKt.consentLine(), null, this.f5062h.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(this.f5061g.f5204k, 0L, p3.l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p5, 0, 0, 65530);
                    c0127p5.q(true);
                }
                return p064q2.y.f10150a;
            case 2:
                return d(obj, obj2, obj3);
            default:
                C0127p c0127p6 = (C0127p) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((iIntValue3 & 17) == 16 && c0127p6.C()) {
                    c0127p6.Q();
                } else {
                    V.n nVar6 = V.n.f3688a;
                    C0779c c0779c2 = AbstractC0785i.f10861c;
                    V.g gVar2 = V.b.f3673p;
                    C0798w c0798wA5 = AbstractC0796u.a(c0779c2, gVar2, c0127p6, 0);
                    int i17 = c0127p6.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N12 = c0127p6.n();
                    V.q qVarD12 = V.a.d(c0127p6, nVar6);
                    InterfaceC0812k.f11355c.getClass();
                    C0810i c0810i12 = C0811j.f11347b;
                    c0127p6.Z();
                    if (c0127p6.f2058O) {
                        c0127p6.m(c0810i12);
                    } else {
                        c0127p6.i0();
                    }
                    C0809h c0809h27 = C0811j.f11351f;
                    C0103d.V(c0809h27, c0127p6, c0798wA5);
                    C0809h c0809h28 = C0811j.f11350e;
                    C0103d.V(c0809h28, c0127p6, interfaceC0124n0N12);
                    C0809h c0809h29 = C0811j.f11352g;
                    if (c0127p6.f2058O || !E2.l.a(c0127p6.L(), Integer.valueOf(i17))) {
                        p046m0.a.h(i17, c0127p6, i17, c0809h29);
                    }
                    C0809h c0809h30 = C0811j.f11349d;
                    C0103d.V(c0809h30, c0127p6, qVarD12);
                    p072t.e0 e0VarB7 = p072t.d0.b(AbstractC0785i.h(9), V.b.f3671n, c0127p6, 54);
                    int i18 = c0127p6.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N13 = c0127p6.n();
                    V.q qVarD13 = V.a.d(c0127p6, nVar6);
                    c0127p6.Z();
                    if (c0127p6.f2058O) {
                        c0127p6.m(c0810i12);
                    } else {
                        c0127p6.i0();
                    }
                    C0103d.V(c0809h27, c0127p6, e0VarB7);
                    C0103d.V(c0809h28, c0127p6, interfaceC0124n0N13);
                    if (c0127p6.f2058O || !E2.l.a(c0127p6.L(), Integer.valueOf(i18))) {
                        p046m0.a.h(i18, c0127p6, i18, c0809h29);
                    }
                    C0103d.V(c0809h30, c0127p6, qVarD13);
                    V.q qVarN3 = G2.a.n(androidx.compose.foundation.layout.a.t(nVar6, 32), p086x.e.f12236a);
                    W1.a aVar7 = this.f5062h;
                    V.q qVarB2 = androidx.compose.foundation.a.b(qVarN3, aVar7.f5181j, AbstractC0514p.f7286a);
                    p069s0.H hE2 = AbstractC0790n.e(V.b.f3665h, false);
                    int i19 = c0127p6.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N14 = c0127p6.n();
                    V.q qVarD14 = V.a.d(c0127p6, qVarB2);
                    c0127p6.Z();
                    if (c0127p6.f2058O) {
                        c0127p6.m(c0810i12);
                    } else {
                        c0127p6.i0();
                    }
                    C0103d.V(c0809h27, c0127p6, hE2);
                    C0103d.V(c0809h28, c0127p6, interfaceC0124n0N14);
                    if (c0127p6.f2058O || !E2.l.a(c0127p6.L(), Integer.valueOf(i19))) {
                        p046m0.a.h(i19, c0127p6, i19, c0809h29);
                    }
                    C0103d.V(c0809h30, c0127p6, qVarD14);
                    AbstractC0078n.a((C0621f) this.f5059e, null, androidx.compose.foundation.layout.a.t(nVar6, 16), aVar7.f5179h, c0127p6, 432);
                    c0127p6.q(true);
                    W1.b bVar7 = this.f5061g;
                    G.M.b((String) this.f5064j, null, aVar7.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar7.f5202i, 0L, p3.l.M(16), null, null, null, 0L, 0L, null, null, 16777213), c0127p6, 0, 0, 65530);
                    c0127p6.q(true);
                    float f20 = 4;
                    AbstractC0778b.b(c0127p6, androidx.compose.foundation.layout.a.j(nVar6, f20));
                    G.M.b((String) this.f5063i, null, aVar7.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar7.f5204k, 0L, p3.l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p6, 0, 0, 65530);
                    AbstractC0778b.b(c0127p6, androidx.compose.foundation.layout.a.j(nVar6, 10));
                    C0798w c0798wA6 = AbstractC0796u.a(AbstractC0785i.h(f20), gVar2, c0127p6, 6);
                    int i20 = c0127p6.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N15 = c0127p6.n();
                    V.q qVarD15 = V.a.d(c0127p6, nVar6);
                    c0127p6.Z();
                    if (c0127p6.f2058O) {
                        c0127p6.m(c0810i12);
                    } else {
                        c0127p6.i0();
                    }
                    C0103d.V(c0809h27, c0127p6, c0798wA6);
                    C0103d.V(c0809h28, c0127p6, interfaceC0124n0N15);
                    if (c0127p6.f2058O || !E2.l.a(c0127p6.L(), Integer.valueOf(i20))) {
                        p046m0.a.h(i20, c0127p6, i20, c0809h29);
                    }
                    C0103d.V(c0809h30, c0127p6, qVarD15);
                    ((R.a) this.f5060f).invoke(c0127p6, 0);
                    c0127p6.q(true);
                    c0127p6.q(true);
                }
                return p064q2.y.f10150a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public C0330y3(S2 s3, j4 j4Var, W1.a aVar, W1.b bVar, d.i iVar, d.i iVar2) {
        this.f5063i = j4Var;
        this.f5059e = iVar;
        this.f5060f = iVar2;
        this.f5061g = bVar;
        this.f5062h = aVar;
        this.f5064j = s3;
    }

    public C0330y3(j4 j4Var, W1.a aVar, S2 s3, W1.b bVar, InterfaceC0102c0 interfaceC0102c0, InterfaceC0102c0 interfaceC0102c1) {
        this.f5063i = j4Var;
        this.f5062h = aVar;
        this.f5064j = s3;
        this.f5061g = bVar;
        this.f5059e = interfaceC0102c0;
        this.f5060f = interfaceC0102c1;
    }

    public C0330y3(W1.b bVar, W1.a aVar, String str, String str2, C0621f c0621f, R.a aVar2) {
        this.f5061g = bVar;
        this.f5062h = aVar;
        this.f5063i = str;
        this.f5064j = str2;
        this.f5059e = c0621f;
        this.f5060f = aVar2;
    }
}
