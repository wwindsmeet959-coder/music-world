package V1;

import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.InterfaceC0124n0;
import androidx.media3.exoplayer.RendererCapabilities;
import com.ar.music.app.data.ModelsKt;
import com.ar.music.app.data.MoodsKt;
import com.ar.music.app.data.Settings;
import com.ar.music.app.data.Track;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p031i0.C0621f;
import p072t.AbstractC0778b;
import p072t.AbstractC0785i;
import p072t.AbstractC0796u;
import p072t.C0779c;
import p072t.C0798w;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: renamed from: V1.q3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0291q3 implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j4 f4865d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ W1.a f4866e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S2 f4867f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Track f4868g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ W1.b f4869h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f4870i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Settings f4871j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f4872k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f4873l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f4874m;

    public C0291q3(j4 j4Var, W1.a aVar, S2 s3, Track track, W1.b bVar, boolean z3, Settings settings, boolean z4, boolean z5, int i4) {
        this.f4865d = j4Var;
        this.f4866e = aVar;
        this.f4867f = s3;
        this.f4868g = track;
        this.f4869h = bVar;
        this.f4870i = z3;
        this.f4871j = settings;
        this.f4872k = z4;
        this.f4873l = z5;
        this.f4874m = i4;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:103:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:107:0x054f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:108:0x0551  */
    /* JADX WARN: Code duplicated, block: B:111:0x0595  */
    /* JADX WARN: Code duplicated, block: B:113:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:115:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:118:0x0604  */
    /* JADX WARN: Code duplicated, block: B:120:0x0612  */
    /* JADX WARN: Code duplicated, block: B:126:0x068c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x068e  */
    /* JADX WARN: Code duplicated, block: B:129:0x06af  */
    /* JADX WARN: Code duplicated, block: B:132:0x0723  */
    /* JADX WARN: Code duplicated, block: B:134:0x072b  */
    /* JADX WARN: Code duplicated, block: B:137:0x073d  */
    /* JADX WARN: Code duplicated, block: B:139:0x074b  */
    /* JADX WARN: Code duplicated, block: B:144:0x0763  */
    /* JADX WARN: Code duplicated, block: B:149:0x0776  */
    /* JADX WARN: Code duplicated, block: B:152:0x078f  */
    /* JADX WARN: Code duplicated, block: B:153:0x0794  */
    /* JADX WARN: Code duplicated, block: B:156:0x079e  */
    /* JADX WARN: Code duplicated, block: B:158:0x07a3  */
    /* JADX WARN: Code duplicated, block: B:161:0x07b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:162:0x07ba  */
    /* JADX WARN: Code duplicated, block: B:165:0x0815  */
    /* JADX WARN: Code duplicated, block: B:166:0x0817  */
    /* JADX WARN: Code duplicated, block: B:169:0x082d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:170:0x082f  */
    /* JADX WARN: Code duplicated, block: B:173:0x085e  */
    /* JADX WARN: Code duplicated, block: B:174:0x0860  */
    /* JADX WARN: Code duplicated, block: B:177:0x0963  */
    /* JADX WARN: Code duplicated, block: B:179:0x096b  */
    /* JADX WARN: Code duplicated, block: B:182:0x097b  */
    /* JADX WARN: Code duplicated, block: B:184:0x0989  */
    /* JADX WARN: Code duplicated, block: B:189:0x09aa  */
    /* JADX WARN: Code duplicated, block: B:192:0x09af  */
    /* JADX WARN: Code duplicated, block: B:196:0x09cd  */
    /* JADX WARN: Code duplicated, block: B:197:0x09d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:198:0x09d2  */
    /* JADX WARN: Code duplicated, block: B:199:0x09e8  */
    /* JADX WARN: Code duplicated, block: B:202:0x09f2  */
    /* JADX WARN: Code duplicated, block: B:203:0x09f7  */
    /* JADX WARN: Code duplicated, block: B:206:0x0a10 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:207:0x0a12  */
    /* JADX WARN: Code duplicated, block: B:76:0x0420  */
    /* JADX WARN: Code duplicated, block: B:78:0x0428  */
    /* JADX WARN: Code duplicated, block: B:83:0x0448  */
    /* JADX WARN: Code duplicated, block: B:88:0x045f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0464  */
    /* JADX WARN: Code duplicated, block: B:92:0x047e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0480  */
    /* JADX WARN: Code duplicated, block: B:95:0x0484  */
    /* JADX WARN: Code duplicated, block: B:97:0x0489  */
    /* JADX WARN: Instruction removed from duplicated block: B:198:0x09d2, please report this as an issue */
    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        C0810i c0810i;
        C0809h c0809h;
        J.W w3;
        J.W w4;
        C0127p c0127p;
        int i4;
        C0810i c0810i2;
        C0809h c0809h2;
        boolean z3;
        C0621f c0621fB;
        long j4;
        long j5;
        String str;
        boolean zI;
        C0809h c0809h3;
        Object objL;
        long j6;
        J.W w5;
        J.W w6;
        long j7;
        C0810i c0810i3;
        boolean zI2;
        Object objL2;
        j4 j4Var;
        W1.b bVar;
        C0809h c0809h4;
        C0809h c0809h5;
        C0809h c0809h6;
        C0809h c0809h7;
        C0810i c0810i4;
        p072t.g0 g0Var;
        W1.a aVar;
        V.h hVar;
        J.W w7;
        S2 s3;
        boolean z4;
        int i5;
        C0810i c0810i5;
        C0809h c0809h8;
        Settings settings;
        C0621f c0621fP;
        W1.a aVar2;
        long j8;
        String str2;
        boolean zI3;
        Object objL3;
        C0810i c0810i6;
        W1.a aVar3;
        C0809h c0809h9;
        J.W w8;
        S2 s4;
        float volume;
        boolean zI4;
        Object objL4;
        float volume2;
        C0127p c0127p2;
        int i6;
        boolean zI5;
        Object objL5;
        J.W w9;
        boolean z5;
        boolean z6;
        String str3;
        long j9;
        boolean zI6;
        Object objL6;
        int i7;
        C0810i c0810i7;
        C0809h c0809h10;
        boolean zI7;
        Object objL7;
        C0127p c0127p3 = (C0127p) obj2;
        int iIntValue = ((Number) obj3).intValue();
        E2.l.e("$this$GlassPanel", (p072t.r) obj);
        if ((iIntValue & 17) == 16 && c0127p3.C()) {
            c0127p3.Q();
        } else {
            V.n nVar = V.n.f3688a;
            C0779c c0779c = AbstractC0785i.f10861c;
            V.g gVar = V.b.f3673p;
            C0798w c0798wA = AbstractC0796u.a(c0779c, gVar, c0127p3, 0);
            int i8 = c0127p3.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p3.n();
            V.q qVarD = V.a.d(c0127p3, nVar);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i8 = C0811j.f11347b;
            c0127p3.Z();
            if (c0127p3.f2058O) {
                c0127p3.m(c0810i8);
            } else {
                c0127p3.i0();
            }
            C0809h c0809h11 = C0811j.f11351f;
            C0103d.V(c0809h11, c0127p3, c0798wA);
            C0809h c0809h12 = C0811j.f11350e;
            C0103d.V(c0809h12, c0127p3, interfaceC0124n0N);
            C0809h c0809h13 = C0811j.f11352g;
            if (c0127p3.f2058O || !E2.l.a(c0127p3.L(), Integer.valueOf(i8))) {
                p046m0.a.h(i8, c0127p3, i8, c0809h13);
            }
            C0809h c0809h14 = C0811j.f11349d;
            C0103d.V(c0809h14, c0127p3, qVarD);
            V.q qVarH = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
            V.h hVar2 = V.b.f3670m;
            p072t.g0 g0Var2 = AbstractC0785i.f10859a;
            p072t.e0 e0VarB = p072t.d0.b(g0Var2, hVar2, c0127p3, 48);
            int i9 = c0127p3.f2059P;
            InterfaceC0124n0 interfaceC0124n0N2 = c0127p3.n();
            V.q qVarD2 = V.a.d(c0127p3, qVarH);
            c0127p3.Z();
            if (c0127p3.f2058O) {
                c0127p3.m(c0810i8);
            } else {
                c0127p3.i0();
            }
            C0103d.V(c0809h11, c0127p3, e0VarB);
            C0103d.V(c0809h12, c0127p3, interfaceC0124n0N2);
            if (c0127p3.f2058O || !E2.l.a(c0127p3.L(), Integer.valueOf(i9))) {
                p046m0.a.h(i9, c0127p3, i9, c0809h13);
            }
            C0103d.V(c0809h14, c0127p3, qVarD2);
            p072t.g0 g0Var3 = p072t.g0.f10851b;
            V.q qVarG = p072t.g0.f10851b.g(1.0f, true);
            C0798w c0798wA2 = AbstractC0796u.a(c0779c, gVar, c0127p3, 0);
            int i10 = c0127p3.f2059P;
            InterfaceC0124n0 interfaceC0124n0N3 = c0127p3.n();
            V.q qVarD3 = V.a.d(c0127p3, qVarG);
            c0127p3.Z();
            if (c0127p3.f2058O) {
                c0127p3.m(c0810i8);
            } else {
                c0127p3.i0();
            }
            C0103d.V(c0809h11, c0127p3, c0798wA2);
            C0103d.V(c0809h12, c0127p3, interfaceC0124n0N3);
            if (c0127p3.f2058O || !E2.l.a(c0127p3.L(), Integer.valueOf(i10))) {
                p046m0.a.h(i10, c0127p3, i10, c0809h13);
            }
            C0103d.V(c0809h14, c0127p3, qVarD3);
            Track track = this.f4868g;
            String albumTitle = track.getAlbumTitle();
            if (N2.o.G0(albumTitle)) {
                albumTitle = "Single";
            }
            C0.i(((Object) albumTitle) + " · " + ModelsKt.moodLabel(MoodsKt.resolveTrackMood(track)), null, null, c0127p3, 0, 6);
            float f4 = (float) 5;
            AbstractC0778b.b(c0127p3, androidx.compose.foundation.layout.a.j(nVar, f4));
            String title = track.getTitle();
            W1.b bVar2 = this.f4869h;
            D0.J jB = D0.J.b(bVar2.f5200g, 0L, p3.l.M(C0.w(c0127p3) ? 27 : 32), null, null, null, 0L, p3.l.M(C0.w(c0127p3) ? 30 : 35), null, null, 16646141);
            W1.a aVar4 = this.f4866e;
            G.M.b(title, null, aVar4.f5173b, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, jB, c0127p3, 0, 3120, 55290);
            AbstractC0778b.b(c0127p3, androidx.compose.foundation.layout.a.j(nVar, f4));
            V.h hVar3 = V.b.f3671n;
            float f5 = 6;
            p072t.e0 e0VarB2 = p072t.d0.b(AbstractC0785i.h(f5), hVar3, c0127p3, 54);
            int i11 = c0127p3.f2059P;
            InterfaceC0124n0 interfaceC0124n0N4 = c0127p3.n();
            V.q qVarD4 = V.a.d(c0127p3, nVar);
            c0127p3.Z();
            if (c0127p3.f2058O) {
                c0810i = c0810i8;
                c0127p3.m(c0810i);
            } else {
                c0810i = c0810i8;
                c0127p3.i0();
            }
            C0103d.V(c0809h11, c0127p3, e0VarB2);
            C0103d.V(c0809h12, c0127p3, interfaceC0124n0N4);
            if (c0127p3.f2058O || !E2.l.a(c0127p3.L(), Integer.valueOf(i11))) {
                c0809h = c0809h13;
                p046m0.a.h(i11, c0127p3, i11, c0809h);
            } else {
                c0809h = c0809h13;
            }
            C0103d.V(r46, c0127p3, qVarD4);
            String artistLineDisplay = track.getArtistLineDisplay();
            D0.J jB2 = D0.J.b(bVar2.f5204k, 0L, 0L, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777211);
            V.q qVarN = G2.a.n(g0Var3.g(1.0f, false), p086x.e.a(f5));
            c0127p3.V(883327147);
            S2 s5 = this.f4867f;
            boolean zI8 = c0127p3.i(s5) | c0127p3.i(track);
            Object objL8 = c0127p3.L();
            C0810i c0810i9 = c0810i;
            J.W w10 = C0119l.f2024a;
            if (zI8 || objL8 == w10) {
                objL8 = new P(s5, track, 10);
                c0127p3.f0(objL8);
            }
            c0127p3.q(false);
            float f6 = 2;
            C0809h c0809h15 = c0809h;
            G.M.b(artistLineDisplay, androidx.compose.foundation.layout.a.p(androidx.compose.foundation.a.f(qVarN, false, null, null, (D2.a) objL8, 7), 0.0f, f6, 1), aVar4.f5179h, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB2, c0127p3, 0, 3120, 55288);
            G.M.b("·", null, aVar4.f5176e, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar2.f5204k, c0127p3, 6, 0, 65530);
            String albumTitle2 = track.getAlbumTitle();
            if (N2.o.G0(albumTitle2)) {
                albumTitle2 = "Single";
            }
            V.q qVarN2 = G2.a.n(g0Var3.g(1.0f, false), p086x.e.a(f5));
            c0127p3.V(883345353);
            boolean zI9 = c0127p3.i(s5) | c0127p3.i(track);
            Object objL9 = c0127p3.L();
            if (zI9) {
                w3 = w10;
            } else {
                w3 = w10;
                if (objL9 == w3) {
                }
                c0127p3.q(false);
                w4 = w3;
                G.M.b(albumTitle2, androidx.compose.foundation.layout.a.p(androidx.compose.foundation.a.f(qVarN2, false, null, null, (D2.a) objL9, 7), 0.0f, f6, 1), aVar4.f5174c, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, bVar2.f5204k, c0127p3, 0, 3120, 55288);
                c0127p = c0127p3;
                c0127p.q(true);
                c0127p.q(true);
                float f7 = 8;
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, f7));
                p072t.e0 e0VarB3 = p072t.d0.b(g0Var2, hVar3, c0127p, 48);
                i4 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N5 = c0127p.n();
                V.q qVarD5 = V.a.d(c0127p, nVar);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0810i2 = c0810i9;
                    c0127p.m(c0810i2);
                } else {
                    c0810i2 = c0810i9;
                    c0127p.i0();
                }
                C0103d.V(c0809h11, c0127p, e0VarB3);
                C0103d.V(c0809h12, c0127p, interfaceC0124n0N5);
                if (c0127p.f2058O && E2.l.a(c0127p.L(), Integer.valueOf(i4))) {
                    c0809h2 = c0809h15;
                } else {
                    c0809h2 = c0809h15;
                    p046m0.a.h(i4, c0127p, i4, c0809h2);
                }
                C0103d.V(r57, c0127p, qVarD5);
                z3 = this.f4870i;
                if (z3) {
                    c0621fB = p3.l.E();
                } else {
                    c0621fB = p3.d.B();
                }
                float f8 = 40;
                float f9 = 19;
                j4 = aVar4.f5179h;
                if (z3) {
                    j5 = j4;
                } else {
                    j5 = aVar4.f5173b;
                }
                if (z3) {
                    str = "Remove from Liked Songs";
                } else {
                    str = "Add to Liked Songs";
                }
                String str4 = str;
                c0127p.V(-465103940);
                zI = c0127p.i(s5) | c0127p.i(track);
                c0809h3 = c0809h2;
                objL = c0127p.L();
                if (zI) {
                    j6 = j4;
                    w5 = w4;
                } else {
                    j6 = j4;
                    w5 = w4;
                    if (objL == w5) {
                    }
                    c0127p.q(false);
                    w6 = w5;
                    j7 = j6;
                    c0810i3 = c0810i2;
                    C0.k(c0621fB, (D2.a) objL, null, str4, false, false, f8, f9, new C0518u(j5), false, c0127p, 14155776, 564);
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, f7));
                    C0621f c0621fN = E1.b.N();
                    float f10 = 20;
                    String str5 = "More options for " + track.getTitle();
                    c0127p.V(-465088609);
                    zI2 = c0127p.i(s5) | c0127p.i(track);
                    objL2 = c0127p.L();
                    if (zI2 || objL2 == w6) {
                        objL2 = new P(s5, track, 13);
                        c0127p.f0(objL2);
                    }
                    c0127p.q(false);
                    C0.k(c0621fN, (D2.a) objL2, null, str5, false, false, f8, f10, null, false, c0127p, 14155776, 820);
                    c0127p.q(true);
                    c0127p.q(true);
                    c0127p.V(633165905);
                    j4Var = this.f4865d;
                    if (j4Var.f4689P != null) {
                        float f11 = 12;
                        float f12 = 16;
                        V.q qVarN3 = G2.a.n(B.j.e(nVar, f11, c0127p, nVar, 1.0f), p086x.e.a(f12));
                        long j10 = aVar4.f5183l;
                        V.q qVarO = androidx.compose.foundation.layout.a.o(p013d1.S.d(androidx.compose.foundation.a.b(qVarN3, C0518u.c(0.12f, j10), AbstractC0514p.f7286a), 1, C0518u.c(0.28f, j10), p086x.e.a(f12)), f11, 9);
                        p072t.e0 e0VarB4 = p072t.d0.b(g0Var2, hVar3, c0127p, 48);
                        i7 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N6 = c0127p.n();
                        V.q qVarD6 = V.a.d(c0127p, qVarO);
                        c0127p.Z();
                        if (c0127p.f2058O) {
                            c0810i7 = c0810i3;
                            c0127p.m(c0810i7);
                        } else {
                            c0810i7 = c0810i3;
                            c0127p.i0();
                        }
                        C0103d.V(c0809h11, c0127p, e0VarB4);
                        C0103d.V(c0809h12, c0127p, interfaceC0124n0N6);
                        if (c0127p.f2058O && E2.l.a(c0127p.L(), Integer.valueOf(i7))) {
                            c0809h10 = c0809h3;
                        } else {
                            c0809h10 = c0809h3;
                            p046m0.a.h(i7, c0127p, i7, c0809h10);
                        }
                        C0103d.V(c0809h14, c0127p, qVarD6);
                        c0809h5 = c0809h14;
                        c0809h6 = c0809h12;
                        hVar = hVar3;
                        c0810i4 = c0810i7;
                        g0Var = g0Var2;
                        aVar = aVar4;
                        c0809h4 = c0809h10;
                        c0809h7 = c0809h11;
                        bVar = bVar2;
                        G.M.b(j4Var.f4689P, p072t.g0.f10851b.g(1.0f, true), aVar4.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar2.f5204k, c0127p, 0, 0, 65528);
                        c0127p = c0127p;
                        c0127p.V(599155129);
                        s3 = s5;
                        zI7 = c0127p.i(s3);
                        objL7 = c0127p.L();
                        w7 = w6;
                        if (zI7 || objL7 == w7) {
                            objL7 = new C0246h3(s3, 6);
                            c0127p.f0(objL7);
                        }
                        z4 = false;
                        c0127p.q(false);
                        C0.t("Retry", (D2.a) objL7, null, null, null, false, c0127p, 6, 60);
                        c0127p.q(true);
                    } else {
                        bVar = bVar2;
                        c0809h4 = c0809h3;
                        c0809h5 = c0809h14;
                        c0809h6 = c0809h12;
                        c0809h7 = c0809h11;
                        c0810i4 = c0810i3;
                        g0Var = g0Var2;
                        aVar = aVar4;
                        hVar = hVar3;
                        w7 = w6;
                        s3 = s5;
                        z4 = false;
                    }
                    c0127p.q(z4);
                    float f13 = 12;
                    p046m0.d.k(j4Var, s3, B.j.e(nVar, f13, c0127p, nVar, 1.0f), c0127p, RendererCapabilities.DECODER_SUPPORT_MASK);
                    float f14 = 4;
                    p046m0.d.s(j4Var, s3, B.j.e(nVar, f14, c0127p, nVar, 1.0f), C0.w(c0127p), c0127p, RendererCapabilities.DECODER_SUPPORT_MASK);
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f6));
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f5));
                    V.q qVarH2 = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
                    V.h hVar4 = hVar;
                    p072t.e0 e0VarB5 = p072t.d0.b(g0Var, hVar4, c0127p, 48);
                    i5 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N7 = c0127p.n();
                    V.q qVarD7 = V.a.d(c0127p, qVarH2);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0810i5 = c0810i4;
                        c0127p.m(c0810i5);
                    } else {
                        c0810i5 = c0810i4;
                        c0127p.i0();
                    }
                    C0809h c0809h16 = c0809h7;
                    C0103d.V(c0809h16, c0127p, e0VarB5);
                    C0809h c0809h17 = c0809h6;
                    C0103d.V(c0809h17, c0127p, interfaceC0124n0N7);
                    if (c0127p.f2058O && E2.l.a(c0127p.L(), Integer.valueOf(i5))) {
                        c0809h8 = c0809h4;
                    } else {
                        c0809h8 = c0809h4;
                        p046m0.a.h(i5, c0127p, i5, c0809h8);
                    }
                    C0103d.V(c0809h5, c0127p, qVarD7);
                    settings = this.f4871j;
                    if (!settings.getMuted() || settings.getVolume() <= 0.001f) {
                        c0621fP = p3.l.P();
                    } else {
                        c0621fP = E1.b.T();
                    }
                    float f15 = 34;
                    float f16 = 18;
                    C0809h c0809h18 = c0809h5;
                    if (settings.getMuted()) {
                        j8 = j7;
                        aVar2 = aVar;
                    } else {
                        aVar2 = aVar;
                        j8 = aVar2.f5174c;
                    }
                    if (settings.getMuted()) {
                        str2 = "Unmute";
                    } else {
                        str2 = "Mute";
                    }
                    c0127p.V(599181429);
                    zI3 = c0127p.i(s3);
                    objL3 = c0127p.L();
                    if (zI3 || objL3 == w7) {
                        objL3 = new C0246h3(s3, 7);
                        c0127p.f0(objL3);
                    }
                    c0127p.q(false);
                    c0810i6 = c0810i5;
                    aVar3 = aVar2;
                    c0809h9 = c0809h8;
                    w8 = w7;
                    s4 = s3;
                    C0.k(c0621fP, (D2.a) objL3, null, str2, false, false, f15, f16, new C0518u(j8), false, c0127p, 819462144, 52);
                    if (settings.getMuted()) {
                        volume = 0.0f;
                    } else {
                        volume = settings.getVolume();
                    }
                    c0127p.V(599195510);
                    zI4 = c0127p.i(s4);
                    objL4 = c0127p.L();
                    if (zI4 || objL4 == w8) {
                        objL4 = new A(s4, 4);
                        c0127p.f0(objL4);
                    }
                    c0127p.q(false);
                    C0.m(volume, (D2.c) objL4, androidx.compose.foundation.layout.a.p(p072t.g0.f10851b.g(1.0f, true), f14, 0.0f, 2), null, false, 26, c0127p, 196608, 24);
                    if (settings.getMuted()) {
                        volume2 = 0.0f;
                    } else {
                        volume2 = settings.getVolume();
                    }
                    c0127p2 = c0127p;
                    G.M.b(Math.round(volume2 * 100) + "%", androidx.compose.foundation.layout.a.x(nVar, f15), aVar3.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar.f5198e, 0L, p3.l.L(9.5d), null, null, null, p3.l.L(0.3d), 0L, null, null, 16777085), c0127p2, 48, 0, 65528);
                    c0127p2.q(true);
                    AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar, f14));
                    p072t.I.a(null, AbstractC0785i.h(f5), AbstractC0785i.h(f5), 0, 0, null, R.f.b(1831314853, new G3(3, settings), c0127p2), c0127p2, 1573296, 57);
                    AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar, f13));
                    C0.e(0, 1, c0127p2, null);
                    float f17 = 10;
                    AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar, f17));
                    p000a.a.H(j4Var, s4, c0127p2, 0);
                    AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar, f17));
                    C0.e(0, 1, c0127p2, null);
                    V.q qVarE = B.j.e(nVar, f17, c0127p2, nVar, 1.0f);
                    p072t.e0 e0VarB6 = p072t.d0.b(AbstractC0785i.f10864f, hVar4, c0127p2, 54);
                    i6 = c0127p2.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N8 = c0127p2.n();
                    V.q qVarD8 = V.a.d(c0127p2, qVarE);
                    c0127p2.Z();
                    if (c0127p2.f2058O) {
                        c0127p2.m(c0810i6);
                    } else {
                        c0127p2.i0();
                    }
                    C0103d.V(c0809h16, c0127p2, e0VarB6);
                    C0103d.V(c0809h17, c0127p2, interfaceC0124n0N8);
                    if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i6))) {
                        p046m0.a.h(i6, c0127p2, i6, c0809h9);
                    }
                    C0103d.V(c0809h18, c0127p2, qVarD8);
                    float playbackSpeed = settings.getPlaybackSpeed();
                    c0127p2.V(599248319);
                    zI5 = c0127p2.i(s4);
                    objL5 = c0127p2.L();
                    if (zI5) {
                        w9 = w8;
                    } else {
                        w9 = w8;
                        if (objL5 == w9) {
                        }
                        c0127p2.q(false);
                        g4.i(playbackSpeed, true, (D2.c) objL5, c0127p2, 48);
                        z5 = this.f4872k;
                        z6 = this.f4873l;
                        if (z5) {
                            str3 = "Downloaded";
                        } else if (z6) {
                            str3 = "Downloading… " + this.f4874m + "%";
                        } else {
                            str3 = "Download";
                        }
                        C0621f c0621fY = G2.a.y();
                        boolean z7 = !z6;
                        if (z5) {
                            j9 = aVar3.f5182k;
                        } else {
                            j9 = j7;
                        }
                        c0127p2.V(599263041);
                        zI6 = c0127p2.i(s4) | c0127p2.i(track);
                        objL6 = c0127p2.L();
                        if (zI6 || objL6 == w9) {
                            objL6 = new P(s4, track, 14);
                            c0127p2.f0(objL6);
                        }
                        c0127p2.q(false);
                        C0.t(str3, (D2.a) objL6, null, c0621fY, new C0518u(j9), z7, c0127p2, 0, 4);
                        c0127p2.q(true);
                        c0127p2.q(true);
                    }
                    objL5 = new A(s4, 5);
                    c0127p2.f0(objL5);
                    c0127p2.q(false);
                    g4.i(playbackSpeed, true, (D2.c) objL5, c0127p2, 48);
                    z5 = this.f4872k;
                    z6 = this.f4873l;
                    if (z5) {
                        str3 = "Downloaded";
                    } else if (z6) {
                        str3 = "Downloading… " + this.f4874m + "%";
                    } else {
                        str3 = "Download";
                    }
                    C0621f c0621fY2 = G2.a.y();
                    boolean z8 = !z6;
                    if (z5) {
                        j9 = aVar3.f5182k;
                    } else {
                        j9 = j7;
                    }
                    c0127p2.V(599263041);
                    zI6 = c0127p2.i(s4) | c0127p2.i(track);
                    objL6 = c0127p2.L();
                    if (zI6) {
                        objL6 = new P(s4, track, 14);
                        c0127p2.f0(objL6);
                    } else {
                        objL6 = new P(s4, track, 14);
                        c0127p2.f0(objL6);
                    }
                    c0127p2.q(false);
                    C0.t(str3, (D2.a) objL6, null, c0621fY2, new C0518u(j9), z8, c0127p2, 0, 4);
                    c0127p2.q(true);
                    c0127p2.q(true);
                }
                objL = new P(s5, track, 12);
                c0127p.f0(objL);
                c0127p.q(false);
                w6 = w5;
                j7 = j6;
                c0810i3 = c0810i2;
                C0.k(c0621fB, (D2.a) objL, null, str4, false, false, f8, f9, new C0518u(j5), false, c0127p, 14155776, 564);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, f7));
                C0621f c0621fN2 = E1.b.N();
                float f18 = 20;
                String str6 = "More options for " + track.getTitle();
                c0127p.V(-465088609);
                zI2 = c0127p.i(s5) | c0127p.i(track);
                objL2 = c0127p.L();
                if (zI2) {
                    objL2 = new P(s5, track, 13);
                    c0127p.f0(objL2);
                } else {
                    objL2 = new P(s5, track, 13);
                    c0127p.f0(objL2);
                }
                c0127p.q(false);
                C0.k(c0621fN2, (D2.a) objL2, null, str6, false, false, f8, f18, null, false, c0127p, 14155776, 820);
                c0127p.q(true);
                c0127p.q(true);
                c0127p.V(633165905);
                j4Var = this.f4865d;
                if (j4Var.f4689P != null) {
                    float f19 = 12;
                    float f110 = 16;
                    V.q qVarN4 = G2.a.n(B.j.e(nVar, f19, c0127p, nVar, 1.0f), p086x.e.a(f110));
                    long j11 = aVar4.f5183l;
                    V.q qVarO2 = androidx.compose.foundation.layout.a.o(p013d1.S.d(androidx.compose.foundation.a.b(qVarN4, C0518u.c(0.12f, j11), AbstractC0514p.f7286a), 1, C0518u.c(0.28f, j11), p086x.e.a(f110)), f19, 9);
                    p072t.e0 e0VarB7 = p072t.d0.b(g0Var2, hVar3, c0127p, 48);
                    i7 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N9 = c0127p.n();
                    V.q qVarD9 = V.a.d(c0127p, qVarO2);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0810i7 = c0810i3;
                        c0127p.m(c0810i7);
                    } else {
                        c0810i7 = c0810i3;
                        c0127p.i0();
                    }
                    C0103d.V(c0809h11, c0127p, e0VarB7);
                    C0103d.V(c0809h12, c0127p, interfaceC0124n0N9);
                    if (c0127p.f2058O) {
                        c0809h10 = c0809h3;
                        p046m0.a.h(i7, c0127p, i7, c0809h10);
                    } else {
                        c0809h10 = c0809h3;
                        p046m0.a.h(i7, c0127p, i7, c0809h10);
                    }
                    C0103d.V(c0809h14, c0127p, qVarD9);
                    c0809h5 = c0809h14;
                    c0809h6 = c0809h12;
                    hVar = hVar3;
                    c0810i4 = c0810i7;
                    g0Var = g0Var2;
                    aVar = aVar4;
                    c0809h4 = c0809h10;
                    c0809h7 = c0809h11;
                    bVar = bVar2;
                    G.M.b(j4Var.f4689P, p072t.g0.f10851b.g(1.0f, true), aVar4.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar2.f5204k, c0127p, 0, 0, 65528);
                    c0127p = c0127p;
                    c0127p.V(599155129);
                    s3 = s5;
                    zI7 = c0127p.i(s3);
                    objL7 = c0127p.L();
                    w7 = w6;
                    if (zI7) {
                        objL7 = new C0246h3(s3, 6);
                        c0127p.f0(objL7);
                    } else {
                        objL7 = new C0246h3(s3, 6);
                        c0127p.f0(objL7);
                    }
                    z4 = false;
                    c0127p.q(false);
                    C0.t("Retry", (D2.a) objL7, null, null, null, false, c0127p, 6, 60);
                    c0127p.q(true);
                } else {
                    bVar = bVar2;
                    c0809h4 = c0809h3;
                    c0809h5 = c0809h14;
                    c0809h6 = c0809h12;
                    c0809h7 = c0809h11;
                    c0810i4 = c0810i3;
                    g0Var = g0Var2;
                    aVar = aVar4;
                    hVar = hVar3;
                    w7 = w6;
                    s3 = s5;
                    z4 = false;
                }
                c0127p.q(z4);
                float f111 = 12;
                p046m0.d.k(j4Var, s3, B.j.e(nVar, f111, c0127p, nVar, 1.0f), c0127p, RendererCapabilities.DECODER_SUPPORT_MASK);
                float f112 = 4;
                p046m0.d.s(j4Var, s3, B.j.e(nVar, f112, c0127p, nVar, 1.0f), C0.w(c0127p), c0127p, RendererCapabilities.DECODER_SUPPORT_MASK);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f6));
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f5));
                V.q qVarH3 = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
                V.h hVar5 = hVar;
                p072t.e0 e0VarB8 = p072t.d0.b(g0Var, hVar5, c0127p, 48);
                i5 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N10 = c0127p.n();
                V.q qVarD10 = V.a.d(c0127p, qVarH3);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0810i5 = c0810i4;
                    c0127p.m(c0810i5);
                } else {
                    c0810i5 = c0810i4;
                    c0127p.i0();
                }
                C0809h c0809h19 = c0809h7;
                C0103d.V(c0809h19, c0127p, e0VarB8);
                C0809h c0809h110 = c0809h6;
                C0103d.V(c0809h110, c0127p, interfaceC0124n0N10);
                if (c0127p.f2058O) {
                    c0809h8 = c0809h4;
                    p046m0.a.h(i5, c0127p, i5, c0809h8);
                } else {
                    c0809h8 = c0809h4;
                    p046m0.a.h(i5, c0127p, i5, c0809h8);
                }
                C0103d.V(c0809h5, c0127p, qVarD10);
                settings = this.f4871j;
                if (settings.getMuted()) {
                    c0621fP = p3.l.P();
                } else {
                    c0621fP = p3.l.P();
                }
                float f113 = 34;
                float f114 = 18;
                C0809h c0809h111 = c0809h5;
                if (settings.getMuted()) {
                    j8 = j7;
                    aVar2 = aVar;
                } else {
                    aVar2 = aVar;
                    j8 = aVar2.f5174c;
                }
                if (settings.getMuted()) {
                    str2 = "Unmute";
                } else {
                    str2 = "Mute";
                }
                c0127p.V(599181429);
                zI3 = c0127p.i(s3);
                objL3 = c0127p.L();
                if (zI3) {
                    objL3 = new C0246h3(s3, 7);
                    c0127p.f0(objL3);
                } else {
                    objL3 = new C0246h3(s3, 7);
                    c0127p.f0(objL3);
                }
                c0127p.q(false);
                c0810i6 = c0810i5;
                aVar3 = aVar2;
                c0809h9 = c0809h8;
                w8 = w7;
                s4 = s3;
                C0.k(c0621fP, (D2.a) objL3, null, str2, false, false, f113, f114, new C0518u(j8), false, c0127p, 819462144, 52);
                if (settings.getMuted()) {
                    volume = 0.0f;
                } else {
                    volume = settings.getVolume();
                }
                c0127p.V(599195510);
                zI4 = c0127p.i(s4);
                objL4 = c0127p.L();
                if (zI4) {
                    objL4 = new A(s4, 4);
                    c0127p.f0(objL4);
                } else {
                    objL4 = new A(s4, 4);
                    c0127p.f0(objL4);
                }
                c0127p.q(false);
                C0.m(volume, (D2.c) objL4, androidx.compose.foundation.layout.a.p(p072t.g0.f10851b.g(1.0f, true), f112, 0.0f, 2), null, false, 26, c0127p, 196608, 24);
                if (settings.getMuted()) {
                    volume2 = 0.0f;
                } else {
                    volume2 = settings.getVolume();
                }
                c0127p2 = c0127p;
                G.M.b(Math.round(volume2 * 100) + "%", androidx.compose.foundation.layout.a.x(nVar, f113), aVar3.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar.f5198e, 0L, p3.l.L(9.5d), null, null, null, p3.l.L(0.3d), 0L, null, null, 16777085), c0127p2, 48, 0, 65528);
                c0127p2.q(true);
                AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar, f112));
                p072t.I.a(null, AbstractC0785i.h(f5), AbstractC0785i.h(f5), 0, 0, null, R.f.b(1831314853, new G3(3, settings), c0127p2), c0127p2, 1573296, 57);
                AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar, f111));
                C0.e(0, 1, c0127p2, null);
                float f115 = 10;
                AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar, f115));
                p000a.a.H(j4Var, s4, c0127p2, 0);
                AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar, f115));
                C0.e(0, 1, c0127p2, null);
                V.q qVarE2 = B.j.e(nVar, f115, c0127p2, nVar, 1.0f);
                p072t.e0 e0VarB9 = p072t.d0.b(AbstractC0785i.f10864f, hVar5, c0127p2, 54);
                i6 = c0127p2.f2059P;
                InterfaceC0124n0 interfaceC0124n0N11 = c0127p2.n();
                V.q qVarD11 = V.a.d(c0127p2, qVarE2);
                c0127p2.Z();
                if (c0127p2.f2058O) {
                    c0127p2.m(c0810i6);
                } else {
                    c0127p2.i0();
                }
                C0103d.V(c0809h19, c0127p2, e0VarB9);
                C0103d.V(c0809h110, c0127p2, interfaceC0124n0N11);
                if (c0127p2.f2058O) {
                    p046m0.a.h(i6, c0127p2, i6, c0809h9);
                } else {
                    p046m0.a.h(i6, c0127p2, i6, c0809h9);
                }
                C0103d.V(c0809h111, c0127p2, qVarD11);
                float playbackSpeed2 = settings.getPlaybackSpeed();
                c0127p2.V(599248319);
                zI5 = c0127p2.i(s4);
                objL5 = c0127p2.L();
                if (zI5) {
                    w9 = w8;
                    if (objL5 == w9) {
                    }
                    c0127p2.q(false);
                    g4.i(playbackSpeed2, true, (D2.c) objL5, c0127p2, 48);
                    z5 = this.f4872k;
                    z6 = this.f4873l;
                    if (z5) {
                        str3 = "Downloaded";
                    } else if (z6) {
                        str3 = "Downloading… " + this.f4874m + "%";
                    } else {
                        str3 = "Download";
                    }
                    C0621f c0621fY3 = G2.a.y();
                    boolean z9 = !z6;
                    if (z5) {
                        j9 = aVar3.f5182k;
                    } else {
                        j9 = j7;
                    }
                    c0127p2.V(599263041);
                    zI6 = c0127p2.i(s4) | c0127p2.i(track);
                    objL6 = c0127p2.L();
                    if (zI6) {
                        objL6 = new P(s4, track, 14);
                        c0127p2.f0(objL6);
                    } else {
                        objL6 = new P(s4, track, 14);
                        c0127p2.f0(objL6);
                    }
                    c0127p2.q(false);
                    C0.t(str3, (D2.a) objL6, null, c0621fY3, new C0518u(j9), z9, c0127p2, 0, 4);
                    c0127p2.q(true);
                    c0127p2.q(true);
                } else {
                    w9 = w8;
                }
                objL5 = new A(s4, 5);
                c0127p2.f0(objL5);
                c0127p2.q(false);
                g4.i(playbackSpeed2, true, (D2.c) objL5, c0127p2, 48);
                z5 = this.f4872k;
                z6 = this.f4873l;
                if (z5) {
                    str3 = "Downloaded";
                } else if (z6) {
                    str3 = "Downloading… " + this.f4874m + "%";
                } else {
                    str3 = "Download";
                }
                C0621f c0621fY4 = G2.a.y();
                boolean z10 = !z6;
                if (z5) {
                    j9 = aVar3.f5182k;
                } else {
                    j9 = j7;
                }
                c0127p2.V(599263041);
                zI6 = c0127p2.i(s4) | c0127p2.i(track);
                objL6 = c0127p2.L();
                if (zI6) {
                    objL6 = new P(s4, track, 14);
                    c0127p2.f0(objL6);
                } else {
                    objL6 = new P(s4, track, 14);
                    c0127p2.f0(objL6);
                }
                c0127p2.q(false);
                C0.t(str3, (D2.a) objL6, null, c0621fY4, new C0518u(j9), z10, c0127p2, 0, 4);
                c0127p2.q(true);
                c0127p2.q(true);
            }
            objL9 = new P(s5, track, 11);
            c0127p3.f0(objL9);
            c0127p3.q(false);
            w4 = w3;
            G.M.b(albumTitle2, androidx.compose.foundation.layout.a.p(androidx.compose.foundation.a.f(qVarN2, false, null, null, (D2.a) objL9, 7), 0.0f, f6, 1), aVar4.f5174c, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, bVar2.f5204k, c0127p3, 0, 3120, 55288);
            c0127p = c0127p3;
            c0127p.q(true);
            c0127p.q(true);
            float f20 = 8;
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, f20));
            p072t.e0 e0VarB10 = p072t.d0.b(g0Var2, hVar3, c0127p, 48);
            i4 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N12 = c0127p.n();
            V.q qVarD12 = V.a.d(c0127p, nVar);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0810i2 = c0810i9;
                c0127p.m(c0810i2);
            } else {
                c0810i2 = c0810i9;
                c0127p.i0();
            }
            C0103d.V(c0809h11, c0127p, e0VarB10);
            C0103d.V(c0809h12, c0127p, interfaceC0124n0N12);
            if (c0127p.f2058O) {
                c0809h2 = c0809h15;
                p046m0.a.h(i4, c0127p, i4, c0809h2);
            } else {
                c0809h2 = c0809h15;
                p046m0.a.h(i4, c0127p, i4, c0809h2);
            }
            C0103d.V(r57, c0127p, qVarD12);
            z3 = this.f4870i;
            if (z3) {
                c0621fB = p3.l.E();
            } else {
                c0621fB = p3.d.B();
            }
            float f21 = 40;
            float f22 = 19;
            j4 = aVar4.f5179h;
            if (z3) {
                j5 = j4;
            } else {
                j5 = aVar4.f5173b;
            }
            if (z3) {
                str = "Remove from Liked Songs";
            } else {
                str = "Add to Liked Songs";
            }
            String str7 = str;
            c0127p.V(-465103940);
            zI = c0127p.i(s5) | c0127p.i(track);
            c0809h3 = c0809h2;
            objL = c0127p.L();
            if (zI) {
                j6 = j4;
                w5 = w4;
                if (objL == w5) {
                }
                c0127p.q(false);
                w6 = w5;
                j7 = j6;
                c0810i3 = c0810i2;
                C0.k(c0621fB, (D2.a) objL, null, str7, false, false, f21, f22, new C0518u(j5), false, c0127p, 14155776, 564);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, f20));
                C0621f c0621fN3 = E1.b.N();
                float f116 = 20;
                String str8 = "More options for " + track.getTitle();
                c0127p.V(-465088609);
                zI2 = c0127p.i(s5) | c0127p.i(track);
                objL2 = c0127p.L();
                if (zI2) {
                    objL2 = new P(s5, track, 13);
                    c0127p.f0(objL2);
                } else {
                    objL2 = new P(s5, track, 13);
                    c0127p.f0(objL2);
                }
                c0127p.q(false);
                C0.k(c0621fN3, (D2.a) objL2, null, str8, false, false, f21, f116, null, false, c0127p, 14155776, 820);
                c0127p.q(true);
                c0127p.q(true);
                c0127p.V(633165905);
                j4Var = this.f4865d;
                if (j4Var.f4689P != null) {
                    float f117 = 12;
                    float f118 = 16;
                    V.q qVarN5 = G2.a.n(B.j.e(nVar, f117, c0127p, nVar, 1.0f), p086x.e.a(f118));
                    long j12 = aVar4.f5183l;
                    V.q qVarO3 = androidx.compose.foundation.layout.a.o(p013d1.S.d(androidx.compose.foundation.a.b(qVarN5, C0518u.c(0.12f, j12), AbstractC0514p.f7286a), 1, C0518u.c(0.28f, j12), p086x.e.a(f118)), f117, 9);
                    p072t.e0 e0VarB11 = p072t.d0.b(g0Var2, hVar3, c0127p, 48);
                    i7 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N13 = c0127p.n();
                    V.q qVarD13 = V.a.d(c0127p, qVarO3);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0810i7 = c0810i3;
                        c0127p.m(c0810i7);
                    } else {
                        c0810i7 = c0810i3;
                        c0127p.i0();
                    }
                    C0103d.V(c0809h11, c0127p, e0VarB11);
                    C0103d.V(c0809h12, c0127p, interfaceC0124n0N13);
                    if (c0127p.f2058O) {
                        c0809h10 = c0809h3;
                        p046m0.a.h(i7, c0127p, i7, c0809h10);
                    } else {
                        c0809h10 = c0809h3;
                        p046m0.a.h(i7, c0127p, i7, c0809h10);
                    }
                    C0103d.V(c0809h14, c0127p, qVarD13);
                    c0809h5 = c0809h14;
                    c0809h6 = c0809h12;
                    hVar = hVar3;
                    c0810i4 = c0810i7;
                    g0Var = g0Var2;
                    aVar = aVar4;
                    c0809h4 = c0809h10;
                    c0809h7 = c0809h11;
                    bVar = bVar2;
                    G.M.b(j4Var.f4689P, p072t.g0.f10851b.g(1.0f, true), aVar4.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar2.f5204k, c0127p, 0, 0, 65528);
                    c0127p = c0127p;
                    c0127p.V(599155129);
                    s3 = s5;
                    zI7 = c0127p.i(s3);
                    objL7 = c0127p.L();
                    w7 = w6;
                    if (zI7) {
                        objL7 = new C0246h3(s3, 6);
                        c0127p.f0(objL7);
                    } else {
                        objL7 = new C0246h3(s3, 6);
                        c0127p.f0(objL7);
                    }
                    z4 = false;
                    c0127p.q(false);
                    C0.t("Retry", (D2.a) objL7, null, null, null, false, c0127p, 6, 60);
                    c0127p.q(true);
                } else {
                    bVar = bVar2;
                    c0809h4 = c0809h3;
                    c0809h5 = c0809h14;
                    c0809h6 = c0809h12;
                    c0809h7 = c0809h11;
                    c0810i4 = c0810i3;
                    g0Var = g0Var2;
                    aVar = aVar4;
                    hVar = hVar3;
                    w7 = w6;
                    s3 = s5;
                    z4 = false;
                }
                c0127p.q(z4);
                float f119 = 12;
                p046m0.d.k(j4Var, s3, B.j.e(nVar, f119, c0127p, nVar, 1.0f), c0127p, RendererCapabilities.DECODER_SUPPORT_MASK);
                float f1110 = 4;
                p046m0.d.s(j4Var, s3, B.j.e(nVar, f1110, c0127p, nVar, 1.0f), C0.w(c0127p), c0127p, RendererCapabilities.DECODER_SUPPORT_MASK);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f6));
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f5));
                V.q qVarH4 = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
                V.h hVar6 = hVar;
                p072t.e0 e0VarB12 = p072t.d0.b(g0Var, hVar6, c0127p, 48);
                i5 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N14 = c0127p.n();
                V.q qVarD14 = V.a.d(c0127p, qVarH4);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0810i5 = c0810i4;
                    c0127p.m(c0810i5);
                } else {
                    c0810i5 = c0810i4;
                    c0127p.i0();
                }
                C0809h c0809h112 = c0809h7;
                C0103d.V(c0809h112, c0127p, e0VarB12);
                C0809h c0809h113 = c0809h6;
                C0103d.V(c0809h113, c0127p, interfaceC0124n0N14);
                if (c0127p.f2058O) {
                    c0809h8 = c0809h4;
                    p046m0.a.h(i5, c0127p, i5, c0809h8);
                } else {
                    c0809h8 = c0809h4;
                    p046m0.a.h(i5, c0127p, i5, c0809h8);
                }
                C0103d.V(c0809h5, c0127p, qVarD14);
                settings = this.f4871j;
                if (settings.getMuted()) {
                    c0621fP = p3.l.P();
                } else {
                    c0621fP = p3.l.P();
                }
                float f1111 = 34;
                float f1112 = 18;
                C0809h c0809h114 = c0809h5;
                if (settings.getMuted()) {
                    j8 = j7;
                    aVar2 = aVar;
                } else {
                    aVar2 = aVar;
                    j8 = aVar2.f5174c;
                }
                if (settings.getMuted()) {
                    str2 = "Unmute";
                } else {
                    str2 = "Mute";
                }
                c0127p.V(599181429);
                zI3 = c0127p.i(s3);
                objL3 = c0127p.L();
                if (zI3) {
                    objL3 = new C0246h3(s3, 7);
                    c0127p.f0(objL3);
                } else {
                    objL3 = new C0246h3(s3, 7);
                    c0127p.f0(objL3);
                }
                c0127p.q(false);
                c0810i6 = c0810i5;
                aVar3 = aVar2;
                c0809h9 = c0809h8;
                w8 = w7;
                s4 = s3;
                C0.k(c0621fP, (D2.a) objL3, null, str2, false, false, f1111, f1112, new C0518u(j8), false, c0127p, 819462144, 52);
                if (settings.getMuted()) {
                    volume = 0.0f;
                } else {
                    volume = settings.getVolume();
                }
                c0127p.V(599195510);
                zI4 = c0127p.i(s4);
                objL4 = c0127p.L();
                if (zI4) {
                    objL4 = new A(s4, 4);
                    c0127p.f0(objL4);
                } else {
                    objL4 = new A(s4, 4);
                    c0127p.f0(objL4);
                }
                c0127p.q(false);
                C0.m(volume, (D2.c) objL4, androidx.compose.foundation.layout.a.p(p072t.g0.f10851b.g(1.0f, true), f1110, 0.0f, 2), null, false, 26, c0127p, 196608, 24);
                if (settings.getMuted()) {
                    volume2 = 0.0f;
                } else {
                    volume2 = settings.getVolume();
                }
                c0127p2 = c0127p;
                G.M.b(Math.round(volume2 * 100) + "%", androidx.compose.foundation.layout.a.x(nVar, f1111), aVar3.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar.f5198e, 0L, p3.l.L(9.5d), null, null, null, p3.l.L(0.3d), 0L, null, null, 16777085), c0127p2, 48, 0, 65528);
                c0127p2.q(true);
                AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar, f1110));
                p072t.I.a(null, AbstractC0785i.h(f5), AbstractC0785i.h(f5), 0, 0, null, R.f.b(1831314853, new G3(3, settings), c0127p2), c0127p2, 1573296, 57);
                AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar, f119));
                C0.e(0, 1, c0127p2, null);
                float f1113 = 10;
                AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar, f1113));
                p000a.a.H(j4Var, s4, c0127p2, 0);
                AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar, f1113));
                C0.e(0, 1, c0127p2, null);
                V.q qVarE3 = B.j.e(nVar, f1113, c0127p2, nVar, 1.0f);
                p072t.e0 e0VarB13 = p072t.d0.b(AbstractC0785i.f10864f, hVar6, c0127p2, 54);
                i6 = c0127p2.f2059P;
                InterfaceC0124n0 interfaceC0124n0N15 = c0127p2.n();
                V.q qVarD15 = V.a.d(c0127p2, qVarE3);
                c0127p2.Z();
                if (c0127p2.f2058O) {
                    c0127p2.m(c0810i6);
                } else {
                    c0127p2.i0();
                }
                C0103d.V(c0809h112, c0127p2, e0VarB13);
                C0103d.V(c0809h113, c0127p2, interfaceC0124n0N15);
                if (c0127p2.f2058O) {
                    p046m0.a.h(i6, c0127p2, i6, c0809h9);
                } else {
                    p046m0.a.h(i6, c0127p2, i6, c0809h9);
                }
                C0103d.V(c0809h114, c0127p2, qVarD15);
                float playbackSpeed3 = settings.getPlaybackSpeed();
                c0127p2.V(599248319);
                zI5 = c0127p2.i(s4);
                objL5 = c0127p2.L();
                if (zI5) {
                    w9 = w8;
                    if (objL5 == w9) {
                    }
                    c0127p2.q(false);
                    g4.i(playbackSpeed3, true, (D2.c) objL5, c0127p2, 48);
                    z5 = this.f4872k;
                    z6 = this.f4873l;
                    if (z5) {
                        str3 = "Downloaded";
                    } else if (z6) {
                        str3 = "Downloading… " + this.f4874m + "%";
                    } else {
                        str3 = "Download";
                    }
                    C0621f c0621fY5 = G2.a.y();
                    boolean z11 = !z6;
                    if (z5) {
                        j9 = aVar3.f5182k;
                    } else {
                        j9 = j7;
                    }
                    c0127p2.V(599263041);
                    zI6 = c0127p2.i(s4) | c0127p2.i(track);
                    objL6 = c0127p2.L();
                    if (zI6) {
                        objL6 = new P(s4, track, 14);
                        c0127p2.f0(objL6);
                    } else {
                        objL6 = new P(s4, track, 14);
                        c0127p2.f0(objL6);
                    }
                    c0127p2.q(false);
                    C0.t(str3, (D2.a) objL6, null, c0621fY5, new C0518u(j9), z11, c0127p2, 0, 4);
                    c0127p2.q(true);
                    c0127p2.q(true);
                } else {
                    w9 = w8;
                }
                objL5 = new A(s4, 5);
                c0127p2.f0(objL5);
                c0127p2.q(false);
                g4.i(playbackSpeed3, true, (D2.c) objL5, c0127p2, 48);
                z5 = this.f4872k;
                z6 = this.f4873l;
                if (z5) {
                    str3 = "Downloaded";
                } else if (z6) {
                    str3 = "Downloading… " + this.f4874m + "%";
                } else {
                    str3 = "Download";
                }
                C0621f c0621fY6 = G2.a.y();
                boolean z12 = !z6;
                if (z5) {
                    j9 = aVar3.f5182k;
                } else {
                    j9 = j7;
                }
                c0127p2.V(599263041);
                zI6 = c0127p2.i(s4) | c0127p2.i(track);
                objL6 = c0127p2.L();
                if (zI6) {
                    objL6 = new P(s4, track, 14);
                    c0127p2.f0(objL6);
                } else {
                    objL6 = new P(s4, track, 14);
                    c0127p2.f0(objL6);
                }
                c0127p2.q(false);
                C0.t(str3, (D2.a) objL6, null, c0621fY6, new C0518u(j9), z12, c0127p2, 0, 4);
                c0127p2.q(true);
                c0127p2.q(true);
            } else {
                j6 = j4;
                w5 = w4;
            }
            objL = new P(s5, track, 12);
            c0127p.f0(objL);
            c0127p.q(false);
            w6 = w5;
            j7 = j6;
            c0810i3 = c0810i2;
            C0.k(c0621fB, (D2.a) objL, null, str7, false, false, f21, f22, new C0518u(j5), false, c0127p, 14155776, 564);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, f20));
            C0621f c0621fN4 = E1.b.N();
            float f1114 = 20;
            String str9 = "More options for " + track.getTitle();
            c0127p.V(-465088609);
            zI2 = c0127p.i(s5) | c0127p.i(track);
            objL2 = c0127p.L();
            if (zI2) {
                objL2 = new P(s5, track, 13);
                c0127p.f0(objL2);
            } else {
                objL2 = new P(s5, track, 13);
                c0127p.f0(objL2);
            }
            c0127p.q(false);
            C0.k(c0621fN4, (D2.a) objL2, null, str9, false, false, f21, f1114, null, false, c0127p, 14155776, 820);
            c0127p.q(true);
            c0127p.q(true);
            c0127p.V(633165905);
            j4Var = this.f4865d;
            if (j4Var.f4689P != null) {
                float f1115 = 12;
                float f1116 = 16;
                V.q qVarN6 = G2.a.n(B.j.e(nVar, f1115, c0127p, nVar, 1.0f), p086x.e.a(f1116));
                long j13 = aVar4.f5183l;
                V.q qVarO4 = androidx.compose.foundation.layout.a.o(p013d1.S.d(androidx.compose.foundation.a.b(qVarN6, C0518u.c(0.12f, j13), AbstractC0514p.f7286a), 1, C0518u.c(0.28f, j13), p086x.e.a(f1116)), f1115, 9);
                p072t.e0 e0VarB14 = p072t.d0.b(g0Var2, hVar3, c0127p, 48);
                i7 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N16 = c0127p.n();
                V.q qVarD16 = V.a.d(c0127p, qVarO4);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0810i7 = c0810i3;
                    c0127p.m(c0810i7);
                } else {
                    c0810i7 = c0810i3;
                    c0127p.i0();
                }
                C0103d.V(c0809h11, c0127p, e0VarB14);
                C0103d.V(c0809h12, c0127p, interfaceC0124n0N16);
                if (c0127p.f2058O) {
                    c0809h10 = c0809h3;
                    p046m0.a.h(i7, c0127p, i7, c0809h10);
                } else {
                    c0809h10 = c0809h3;
                    p046m0.a.h(i7, c0127p, i7, c0809h10);
                }
                C0103d.V(c0809h14, c0127p, qVarD16);
                c0809h5 = c0809h14;
                c0809h6 = c0809h12;
                hVar = hVar3;
                c0810i4 = c0810i7;
                g0Var = g0Var2;
                aVar = aVar4;
                c0809h4 = c0809h10;
                c0809h7 = c0809h11;
                bVar = bVar2;
                G.M.b(j4Var.f4689P, p072t.g0.f10851b.g(1.0f, true), aVar4.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar2.f5204k, c0127p, 0, 0, 65528);
                c0127p = c0127p;
                c0127p.V(599155129);
                s3 = s5;
                zI7 = c0127p.i(s3);
                objL7 = c0127p.L();
                w7 = w6;
                if (zI7) {
                    objL7 = new C0246h3(s3, 6);
                    c0127p.f0(objL7);
                } else {
                    objL7 = new C0246h3(s3, 6);
                    c0127p.f0(objL7);
                }
                z4 = false;
                c0127p.q(false);
                C0.t("Retry", (D2.a) objL7, null, null, null, false, c0127p, 6, 60);
                c0127p.q(true);
            } else {
                bVar = bVar2;
                c0809h4 = c0809h3;
                c0809h5 = c0809h14;
                c0809h6 = c0809h12;
                c0809h7 = c0809h11;
                c0810i4 = c0810i3;
                g0Var = g0Var2;
                aVar = aVar4;
                hVar = hVar3;
                w7 = w6;
                s3 = s5;
                z4 = false;
            }
            c0127p.q(z4);
            float f1117 = 12;
            p046m0.d.k(j4Var, s3, B.j.e(nVar, f1117, c0127p, nVar, 1.0f), c0127p, RendererCapabilities.DECODER_SUPPORT_MASK);
            float f1118 = 4;
            p046m0.d.s(j4Var, s3, B.j.e(nVar, f1118, c0127p, nVar, 1.0f), C0.w(c0127p), c0127p, RendererCapabilities.DECODER_SUPPORT_MASK);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f6));
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f5));
            V.q qVarH5 = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
            V.h hVar7 = hVar;
            p072t.e0 e0VarB15 = p072t.d0.b(g0Var, hVar7, c0127p, 48);
            i5 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N17 = c0127p.n();
            V.q qVarD17 = V.a.d(c0127p, qVarH5);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0810i5 = c0810i4;
                c0127p.m(c0810i5);
            } else {
                c0810i5 = c0810i4;
                c0127p.i0();
            }
            C0809h c0809h115 = c0809h7;
            C0103d.V(c0809h115, c0127p, e0VarB15);
            C0809h c0809h116 = c0809h6;
            C0103d.V(c0809h116, c0127p, interfaceC0124n0N17);
            if (c0127p.f2058O) {
                c0809h8 = c0809h4;
                p046m0.a.h(i5, c0127p, i5, c0809h8);
            } else {
                c0809h8 = c0809h4;
                p046m0.a.h(i5, c0127p, i5, c0809h8);
            }
            C0103d.V(c0809h5, c0127p, qVarD17);
            settings = this.f4871j;
            if (settings.getMuted()) {
                c0621fP = p3.l.P();
            } else {
                c0621fP = p3.l.P();
            }
            float f1119 = 34;
            float f11110 = 18;
            C0809h c0809h117 = c0809h5;
            if (settings.getMuted()) {
                j8 = j7;
                aVar2 = aVar;
            } else {
                aVar2 = aVar;
                j8 = aVar2.f5174c;
            }
            if (settings.getMuted()) {
                str2 = "Unmute";
            } else {
                str2 = "Mute";
            }
            c0127p.V(599181429);
            zI3 = c0127p.i(s3);
            objL3 = c0127p.L();
            if (zI3) {
                objL3 = new C0246h3(s3, 7);
                c0127p.f0(objL3);
            } else {
                objL3 = new C0246h3(s3, 7);
                c0127p.f0(objL3);
            }
            c0127p.q(false);
            c0810i6 = c0810i5;
            aVar3 = aVar2;
            c0809h9 = c0809h8;
            w8 = w7;
            s4 = s3;
            C0.k(c0621fP, (D2.a) objL3, null, str2, false, false, f1119, f11110, new C0518u(j8), false, c0127p, 819462144, 52);
            if (settings.getMuted()) {
                volume = 0.0f;
            } else {
                volume = settings.getVolume();
            }
            c0127p.V(599195510);
            zI4 = c0127p.i(s4);
            objL4 = c0127p.L();
            if (zI4) {
                objL4 = new A(s4, 4);
                c0127p.f0(objL4);
            } else {
                objL4 = new A(s4, 4);
                c0127p.f0(objL4);
            }
            c0127p.q(false);
            C0.m(volume, (D2.c) objL4, androidx.compose.foundation.layout.a.p(p072t.g0.f10851b.g(1.0f, true), f1118, 0.0f, 2), null, false, 26, c0127p, 196608, 24);
            if (settings.getMuted()) {
                volume2 = 0.0f;
            } else {
                volume2 = settings.getVolume();
            }
            c0127p2 = c0127p;
            G.M.b(Math.round(volume2 * 100) + "%", androidx.compose.foundation.layout.a.x(nVar, f1119), aVar3.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar.f5198e, 0L, p3.l.L(9.5d), null, null, null, p3.l.L(0.3d), 0L, null, null, 16777085), c0127p2, 48, 0, 65528);
            c0127p2.q(true);
            AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar, f1118));
            p072t.I.a(null, AbstractC0785i.h(f5), AbstractC0785i.h(f5), 0, 0, null, R.f.b(1831314853, new G3(3, settings), c0127p2), c0127p2, 1573296, 57);
            AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar, f1117));
            C0.e(0, 1, c0127p2, null);
            float f11111 = 10;
            AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar, f11111));
            p000a.a.H(j4Var, s4, c0127p2, 0);
            AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar, f11111));
            C0.e(0, 1, c0127p2, null);
            V.q qVarE4 = B.j.e(nVar, f11111, c0127p2, nVar, 1.0f);
            p072t.e0 e0VarB16 = p072t.d0.b(AbstractC0785i.f10864f, hVar7, c0127p2, 54);
            i6 = c0127p2.f2059P;
            InterfaceC0124n0 interfaceC0124n0N18 = c0127p2.n();
            V.q qVarD18 = V.a.d(c0127p2, qVarE4);
            c0127p2.Z();
            if (c0127p2.f2058O) {
                c0127p2.m(c0810i6);
            } else {
                c0127p2.i0();
            }
            C0103d.V(c0809h115, c0127p2, e0VarB16);
            C0103d.V(c0809h116, c0127p2, interfaceC0124n0N18);
            if (c0127p2.f2058O) {
                p046m0.a.h(i6, c0127p2, i6, c0809h9);
            } else {
                p046m0.a.h(i6, c0127p2, i6, c0809h9);
            }
            C0103d.V(c0809h117, c0127p2, qVarD18);
            float playbackSpeed4 = settings.getPlaybackSpeed();
            c0127p2.V(599248319);
            zI5 = c0127p2.i(s4);
            objL5 = c0127p2.L();
            if (zI5) {
                w9 = w8;
                if (objL5 == w9) {
                }
                c0127p2.q(false);
                g4.i(playbackSpeed4, true, (D2.c) objL5, c0127p2, 48);
                z5 = this.f4872k;
                z6 = this.f4873l;
                if (z5) {
                    str3 = "Downloaded";
                } else if (z6) {
                    str3 = "Downloading… " + this.f4874m + "%";
                } else {
                    str3 = "Download";
                }
                C0621f c0621fY7 = G2.a.y();
                boolean z13 = !z6;
                if (z5) {
                    j9 = aVar3.f5182k;
                } else {
                    j9 = j7;
                }
                c0127p2.V(599263041);
                zI6 = c0127p2.i(s4) | c0127p2.i(track);
                objL6 = c0127p2.L();
                if (zI6) {
                    objL6 = new P(s4, track, 14);
                    c0127p2.f0(objL6);
                } else {
                    objL6 = new P(s4, track, 14);
                    c0127p2.f0(objL6);
                }
                c0127p2.q(false);
                C0.t(str3, (D2.a) objL6, null, c0621fY7, new C0518u(j9), z13, c0127p2, 0, 4);
                c0127p2.q(true);
                c0127p2.q(true);
            } else {
                w9 = w8;
            }
            objL5 = new A(s4, 5);
            c0127p2.f0(objL5);
            c0127p2.q(false);
            g4.i(playbackSpeed4, true, (D2.c) objL5, c0127p2, 48);
            z5 = this.f4872k;
            z6 = this.f4873l;
            if (z5) {
                str3 = "Downloaded";
            } else if (z6) {
                str3 = "Downloading… " + this.f4874m + "%";
            } else {
                str3 = "Download";
            }
            C0621f c0621fY8 = G2.a.y();
            boolean z14 = !z6;
            if (z5) {
                j9 = aVar3.f5182k;
            } else {
                j9 = j7;
            }
            c0127p2.V(599263041);
            zI6 = c0127p2.i(s4) | c0127p2.i(track);
            objL6 = c0127p2.L();
            if (zI6) {
                objL6 = new P(s4, track, 14);
                c0127p2.f0(objL6);
            } else {
                objL6 = new P(s4, track, 14);
                c0127p2.f0(objL6);
            }
            c0127p2.q(false);
            C0.t(str3, (D2.a) objL6, null, c0621fY8, new C0518u(j9), z14, c0127p2, 0, 4);
            c0127p2.q(true);
            c0127p2.q(true);
        }
        return p064q2.y.f10150a;
    }
}
