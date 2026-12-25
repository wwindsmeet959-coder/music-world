package V1;

import G.AbstractC0078n;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.C0133s0;
import J.InterfaceC0102c0;
import J.InterfaceC0124n0;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.ar.music.app.data.Settings;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p031i0.C0621f;
import p072t.AbstractC0778b;
import p072t.AbstractC0785i;
import p072t.AbstractC0790n;
import p072t.AbstractC0796u;
import p072t.C0779c;
import p072t.C0782f;
import p072t.C0798w;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: loaded from: classes.dex */
public abstract class g4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f4618a = p067r2.m.u(new p064q2.i(new p064q2.o("karaoke", "Karaoke", "Word fill"), "Word-by-word fill sweeps across each line in sync with the song."), new p064q2.i(new p064q2.o("apple", "Apple", "Soft focus"), "Bold focus line blooms and sharpens while neighbours soften away."), new p064q2.i(new p064q2.o("holo", "Holo", "Iridescent"), "Iridescent chrome gradient with a travelling glass shimmer on the active words."), new p064q2.i(new p064q2.o("classic", "Classic", "Editorial"), "Editorial serif lyric sheet with a warm ink highlight — quiet and refined."), new p064q2.i(new p064q2.o("minimal", "Minimal", "Mono"), "Monospaced centre column with a single accent marker on the current line."));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f4619b = p067r2.m.u(new p064q2.o("scatter", "Scatter", "Tiles burst apart and snap back together as the new cover."), new p064q2.o("paper-crush", "Paper Crush", "The sleeve crumples into a paper ball, then unfolds."), new p064q2.o("disappear", "Disappear", "A soft cross-dissolve with a gentle liquid drift."), new p064q2.o("liquid-morph", "Liquid Morph", "A fluid warp field dissolves one cover into the next."));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final List f4620c = p067r2.m.u("60 Hz", "240 Hz", "1 kHz", "3.5 kHz", "9 kHz");

    public static final void a(String str, String str2, String str3, String str4, boolean z3, D2.a aVar, C0127p c0127p, int i4) {
        int i5;
        long j4;
        float f4;
        long jC;
        long j5;
        float f5;
        E2.l.e(TtmlNode.ATTR_ID, str);
        E2.l.e("label", str2);
        E2.l.e("tag", str3);
        E2.l.e("blurb", str4);
        E2.l.e("onSelect", aVar);
        c0127p.X(-326139502);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.g(str) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.g(str2) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.g(str3) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= c0127p.g(str4) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= c0127p.h(z3) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i5 |= c0127p.i(aVar) ? 131072 : androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        int i6 = i5;
        if ((i6 & 74899) == 74898 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.a aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
            V.n nVar = V.n.f3688a;
            float f6 = 18;
            V.q qVarN = G2.a.n(androidx.compose.foundation.layout.a.h(nVar, 1.0f), p086x.e.a(f6));
            if (z3) {
                jC = aVar2.f5181j;
            } else {
                if (aVar2.f5172a) {
                    j4 = C0518u.f7295d;
                    f4 = 0.04f;
                } else {
                    j4 = C0518u.f7295d;
                    f4 = 0.46f;
                }
                jC = C0518u.c(f4, j4);
            }
            I0.E e4 = AbstractC0514p.f7286a;
            V.q qVarN2 = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.a.f(p013d1.S.d(androidx.compose.foundation.a.b(qVarN, jC, e4), 1, z3 ? C0518u.c(0.45f, aVar2.f5179h) : aVar2.f5177f, p086x.e.a(f6)), false, null, null, aVar, 7), 11);
            V.h hVar = V.b.f3671n;
            p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.f10859a, hVar, c0127p, 48);
            int i7 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            V.q qVarD = V.a.d(c0127p, qVarN2);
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
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i7))) {
                p046m0.a.h(i7, c0127p, i7, c0809h3);
            }
            C0809h c0809h4 = C0811j.f11349d;
            C0103d.V(c0809h4, c0127p, qVarD);
            b(str, androidx.compose.foundation.layout.a.u(nVar, 58, 46), c0127p, (i6 & 14) | 48);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 12));
            V.q qVarG = p072t.g0.f10851b.g(1.0f, true);
            C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
            int i8 = c0127p.f2059P;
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
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i8))) {
                p046m0.a.h(i8, c0127p, i8, c0809h3);
            }
            C0103d.V(c0809h4, c0127p, qVarD2);
            float f7 = 7;
            p072t.e0 e0VarB2 = p072t.d0.b(AbstractC0785i.h(f7), hVar, c0127p, 54);
            int i9 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
            V.q qVarD3 = V.a.d(c0127p, nVar);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h, c0127p, e0VarB2);
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N3);
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i9))) {
                p046m0.a.h(i9, c0127p, i9, c0809h3);
            }
            C0103d.V(c0809h4, c0127p, qVarD3);
            G.M.b(str2, null, z3 ? aVar2.f5179h : aVar2.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar.f5203j, 0L, 0L, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777211), c0127p, (i6 >> 3) & 14, 0, 65530);
            V.q qVarN3 = G2.a.n(nVar, p086x.e.f12236a);
            if (aVar2.f5172a) {
                j5 = C0518u.f7295d;
                f5 = 0.08f;
            } else {
                j5 = C0518u.f7293b;
                f5 = 0.05f;
            }
            float f8 = 2;
            V.q qVarO = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.b(qVarN3, C0518u.c(f5, j5), e4), f7, f8);
            p069s0.H hE = AbstractC0790n.e(V.b.f3661d, false);
            int i10 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N4 = c0127p.n();
            V.q qVarD4 = V.a.d(c0127p, qVarO);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h, c0127p, hE);
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N4);
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i10))) {
                p046m0.a.h(i10, c0127p, i10, c0809h3);
            }
            C0103d.V(c0809h4, c0127p, qVarD4);
            String upperCase = str3.toUpperCase(Locale.ROOT);
            E2.l.d("toUpperCase(...)", upperCase);
            G.M.b(upperCase, null, aVar2.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar.f5198e, 0L, p3.l.M(8), null, null, null, p3.l.L(0.8d), 0L, null, null, 16777085), c0127p, 0, 0, 65530);
            c0127p.q(true);
            c0127p.q(true);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f8));
            G.M.b(str4, null, aVar2.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar.f5204k, 0L, p3.l.L(11.5d), null, null, null, 0L, p3.l.M(15), null, null, 16646141), c0127p, (i6 >> 9) & 14, 0, 65530);
            c0127p.q(true);
            c0127p.V(1639006556);
            if (z3) {
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 6));
                AbstractC0078n.a(android.support.v4.media.session.b.M(), null, androidx.compose.foundation.layout.a.t(nVar, 17), aVar2.f5179h, c0127p, 432);
            }
            c0127p.q(false);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new L1(str, str2, str3, str4, z3, aVar, i4);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:41:0x0139  */
    /* JADX WARN: Code duplicated, block: B:69:0x0234  */
    /* JADX WARN: Code duplicated, block: B:92:0x028c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0291  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void b(String str, V.q qVar, C0127p c0127p, int i4) {
        p009c0.C cR;
        long jD;
        long jC;
        W1.a aVar;
        int i5;
        E2.l.e(TtmlNode.TAG_STYLE, str);
        c0127p.X(-288011247);
        int i6 = (i4 & 6) == 0 ? (c0127p.g(str) ? 4 : 2) | i4 : i4;
        if ((i4 & 48) == 0) {
            i6 |= c0127p.g(qVar) ? 32 : 16;
        }
        if ((i6 & 19) == 18 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.a aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
            switch (str) {
                case "holo":
                    cR = new p009c0.C(p067r2.m.u(new C0518u(AbstractC0514p.d(4288464895L)), new C0518u(AbstractC0514p.d(4293113343L)), new C0518u(AbstractC0514p.d(4294956712L))), null, 0L, 9187343241974906880L, 0);
                    break;
                case "apple":
                    cR = I0.E.r(p067r2.m.u(new C0518u(AbstractC0514p.d(4294111990L)), new C0518u(AbstractC0514p.d(4292532962L))), 0.0f, 14);
                    break;
                case "classic":
                    cR = I0.E.r(p067r2.m.u(new C0518u(AbstractC0514p.d(4294964968L)), new C0518u(AbstractC0514p.d(4293977036L))), 0.0f, 14);
                    break;
                case "minimal":
                    cR = I0.E.r(p067r2.m.u(new C0518u(AbstractC0514p.d(4279571735L)), new C0518u(AbstractC0514p.d(4279571735L))), 0.0f, 14);
                    break;
                default:
                    cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.22f, aVar2.f5179h)), new C0518u(C0518u.c(0.1f, aVar2.f5179h))), 0.0f, 14);
                    break;
            }
            float f4 = 14;
            V.q qVarN = androidx.compose.foundation.layout.a.n(p013d1.S.d(androidx.compose.foundation.a.a(G2.a.n(qVar, p086x.e.a(f4)), cR), 1, aVar2.f5177f, p086x.e.a(f4)), 8);
            p069s0.H hE = AbstractC0790n.e(V.b.f3665h, false);
            int i7 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            V.q qVarD = V.a.d(c0127p, qVarN);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0809h c0809h = C0811j.f11351f;
            C0103d.V(c0809h, c0127p, hE);
            C0809h c0809h2 = C0811j.f11350e;
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N);
            C0809h c0809h3 = C0811j.f11352g;
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i7))) {
                p046m0.a.h(i7, c0127p, i7, c0809h3);
            }
            C0809h c0809h4 = C0811j.f11349d;
            C0103d.V(c0809h4, c0127p, qVarD);
            float f5 = 5;
            C0782f c0782fH = AbstractC0785i.h(f5);
            V.g gVar = V.b.f3674q;
            V.n nVar = V.n.f3688a;
            C0798w c0798wA = AbstractC0796u.a(c0782fH, gVar, c0127p, 54);
            int i8 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
            W1.a aVar3 = aVar2;
            V.q qVarD2 = V.a.d(c0127p, nVar);
            c0127p.Z();
            V.n nVar2 = nVar;
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h, c0127p, c0798wA);
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N2);
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i8))) {
                p046m0.a.h(i8, c0127p, i8, c0809h3);
            }
            C0103d.V(c0809h4, c0127p, qVarD2);
            c0127p.V(1780647720);
            int i9 = 0;
            while (i9 < 3) {
                float f6 = i9 == 1 ? 0.95f : 0.72f;
                switch (str.hashCode()) {
                    case 3208394:
                        if (!str.equals("holo")) {
                            i5 = 1;
                            aVar = aVar3;
                            if (i9 == 1) {
                                jC = aVar.f5179h;
                            } else {
                                jC = C0518u.c(0.45f, aVar.f5174c);
                            }
                        } else {
                            jD = AbstractC0514p.d(4280949342L);
                            jC = jD;
                            aVar = aVar3;
                            i5 = 1;
                        }
                        break;
                    case 93029210:
                        if (!str.equals("apple")) {
                            i5 = 1;
                            aVar = aVar3;
                            if (i9 == 1) {
                                jC = aVar.f5179h;
                            } else {
                                jC = C0518u.c(0.45f, aVar.f5174c);
                            }
                        } else {
                            jD = AbstractC0514p.d(i9 == 1 ? 4280032286L : 4287532691L);
                            jC = jD;
                            aVar = aVar3;
                            i5 = 1;
                        }
                        break;
                    case 853620882:
                        if (!str.equals("classic")) {
                            i5 = 1;
                            aVar = aVar3;
                            if (i9 == 1) {
                                jC = aVar.f5179h;
                            } else {
                                jC = C0518u.c(0.45f, aVar.f5174c);
                            }
                        } else {
                            jD = AbstractC0514p.d(4283054632L);
                            jC = jD;
                            aVar = aVar3;
                            i5 = 1;
                        }
                        break;
                    case 1064537505:
                        if (!str.equals("minimal")) {
                            i5 = 1;
                            aVar = aVar3;
                            if (i9 == 1) {
                                jC = aVar.f5179h;
                            } else {
                                jC = C0518u.c(0.45f, aVar.f5174c);
                            }
                        } else {
                            jD = AbstractC0514p.d(4293454060L);
                            jC = jD;
                            aVar = aVar3;
                            i5 = 1;
                        }
                        break;
                    default:
                        i5 = 1;
                        aVar = aVar3;
                        if (i9 == 1) {
                            jC = aVar.f5179h;
                        } else {
                            jC = C0518u.c(0.45f, aVar.f5174c);
                        }
                        break;
                }
                AbstractC0790n.a(androidx.compose.foundation.a.b(G2.a.n(androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.a.h(nVar2, f6), i9 == i5 ? f5 : 3), p086x.e.f12236a), C0518u.c(i9 == i5 ? 1.0f : 0.55f, jC), AbstractC0514p.f7286a), c0127p, 0);
                i9++;
                aVar3 = aVar;
                nVar2 = nVar2;
            }
            c0127p.q(false);
            c0127p.q(true);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new T(str, qVar, i4, 2);
        }
    }

    public static final void c(String str, D2.a aVar, C0127p c0127p, int i4) {
        int i5;
        long j4;
        float f4;
        p072t.g0 g0Var = p072t.g0.f10851b;
        c0127p.X(821335004);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.g(g0Var) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.g(str) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.i(aVar) ? 256 : 128;
        }
        int i6 = i5;
        if ((i6 & 147) == 146 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.a aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
            V.q qVarG = p072t.g0.f10851b.g(1.0f, true);
            p086x.d dVar = p086x.e.f12236a;
            V.q qVarN = G2.a.n(qVarG, dVar);
            if (aVar2.f5172a) {
                j4 = C0518u.f7295d;
                f4 = 0.07f;
            } else {
                j4 = C0518u.f7295d;
                f4 = 0.6f;
            }
            V.q qVarP = androidx.compose.foundation.layout.a.p(androidx.compose.foundation.a.f(p013d1.S.d(androidx.compose.foundation.a.b(qVarN, C0518u.c(f4, j4), AbstractC0514p.f7286a), 1, aVar2.f5177f, dVar), false, null, null, aVar, 7), 0.0f, 8, 1);
            p069s0.H hE = AbstractC0790n.e(V.b.f3665h, false);
            int i7 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            V.q qVarD = V.a.d(c0127p, qVarP);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, hE);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
            C0809h c0809h = C0811j.f11352g;
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i7))) {
                p046m0.a.h(i7, c0127p, i7, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD);
            G.M.b(str, null, aVar2.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(bVar.f5205l, 0L, p3.l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p, (i6 >> 3) & 14, 3072, 57338);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0227e(str, aVar, i4);
        }
    }

    public static final void d(List list, String str, D2.c cVar, C0127p c0127p, int i4) {
        int i5;
        long j4;
        float f4;
        long jD;
        c0127p.X(1550161915);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(list) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.g(str) ? 32 : 16;
        }
        int i6 = 256;
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.i(cVar) ? 256 : 128;
        }
        int i7 = i5;
        if ((i7 & 147) == 146 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.a aVar = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
            V.n nVar = V.n.f3688a;
            p086x.d dVar = p086x.e.f12236a;
            V.q qVarN = G2.a.n(nVar, dVar);
            if (aVar.f5172a) {
                j4 = C0518u.f7295d;
                f4 = 0.06f;
            } else {
                j4 = C0518u.f7295d;
                f4 = 0.55f;
            }
            long jC = C0518u.c(f4, j4);
            I0.E e4 = AbstractC0514p.f7286a;
            I0.E e5 = e4;
            V.q qVarN2 = androidx.compose.foundation.layout.a.n(p013d1.S.d(androidx.compose.foundation.a.b(qVarN, jC, e4), 1, aVar.f5177f, dVar), 3);
            p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.h(2), V.b.f3670m, c0127p, 6);
            int i8 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            V.q qVarD = V.a.d(c0127p, qVarN2);
            InterfaceC0812k.f11355c.getClass();
            D2.a aVar2 = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(aVar2);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, e0VarB);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
            C0809h c0809h = C0811j.f11352g;
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i8))) {
                p046m0.a.h(i8, c0127p, i8, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD);
            c0127p.V(964706092);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                p064q2.i iVar = (p064q2.i) it.next();
                String str2 = (String) iVar.f10128d;
                String str3 = (String) iVar.f10129e;
                boolean zA = E2.l.a(str, str2);
                I0.E e6 = e5;
                V.q qVarB = androidx.compose.foundation.a.b(G2.a.n(nVar, p086x.e.f12236a), zA ? aVar.f5173b : C0518u.f7298g, e6);
                c0127p.V(823253903);
                boolean zG = ((i7 & 896) == i6) | c0127p.g(str2);
                Object objL = c0127p.L();
                if (zG || objL == C0119l.f2024a) {
                    objL = new S1(1, str2, cVar);
                    c0127p.f0(objL);
                }
                c0127p.q(false);
                V.q qVarO = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(qVarB, false, null, null, (D2.a) objL, 7), 11, 6);
                p069s0.H hE = AbstractC0790n.e(V.b.f3665h, false);
                int i9 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                V.q qVarD2 = V.a.d(c0127p, qVarO);
                InterfaceC0812k.f11355c.getClass();
                D2.a aVar3 = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(aVar3);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, hE);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N2);
                C0809h c0809h2 = C0811j.f11352g;
                if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i9))) {
                    p046m0.a.h(i9, c0127p, i9, c0809h2);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD2);
                D0.J jB = D0.J.b(bVar.f5205l, 0L, p3.l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213);
                if (zA) {
                    jD = aVar.f5172a ? AbstractC0514p.d(4279505942L) : C0518u.f7295d;
                } else {
                    jD = aVar.f5174c;
                }
                G.M.b(str3, null, jD, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, jB, c0127p, 0, 0, 65530);
                c0127p.q(true);
                e5 = e6;
                bVar = bVar;
                nVar = nVar;
                i6 = 256;
                aVar = aVar;
                i7 = i7;
            }
            c0127p.q(false);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new R3(list, str, cVar, i4, 3);
        }
    }

    public static final void e(String str, String str2, R.a aVar, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(-1463124984);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.g(str) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.g(str2) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.i(aVar) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
            W1.a aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
            V.n nVar = V.n.f3688a;
            V.q qVarP = androidx.compose.foundation.layout.a.p(androidx.compose.foundation.layout.a.h(nVar, 1.0f), 0.0f, 7, 1);
            p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.h(12), V.b.f3671n, c0127p, 54);
            int i6 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            V.q qVarD = V.a.d(c0127p, qVarP);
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
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i6))) {
                p046m0.a.h(i6, c0127p, i6, c0809h3);
            }
            C0809h c0809h4 = C0811j.f11349d;
            C0103d.V(c0809h4, c0127p, qVarD);
            V.q qVarG = p072t.g0.f10851b.g(1.0f, true);
            C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
            int i7 = c0127p.f2059P;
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
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i7))) {
                p046m0.a.h(i7, c0127p, i7, c0809h3);
            }
            C0103d.V(c0809h4, c0127p, qVarD2);
            int i8 = i5;
            G.M.b(str, null, aVar2.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar.f5203j, 0L, 0L, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777211), c0127p, i5 & 14, 0, 65530);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 2));
            G.M.b(str2, null, aVar2.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar.f5204k, 0L, p3.l.L(11.5d), null, null, null, 0L, p3.l.M(16), null, null, 16646141), c0127p, (i8 >> 3) & 14, 0, 65530);
            c0127p.q(true);
            aVar.invoke(c0127p, Integer.valueOf((i8 >> 6) & 14));
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new R3(str, str2, aVar, i4, 2);
        }
    }

    public static final void f(j4 j4Var, S2 s3, C0127p c0127p, int i4) {
        int i5;
        int i6;
        E2.l.e("state", j4Var);
        E2.l.e("vm", s3);
        c0127p.X(6580016);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(j4Var) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.i(s3) ? 32 : 16;
        }
        if ((i5 & 19) == 18 && c0127p.C()) {
            c0127p.Q();
            i6 = i4;
        } else {
            W1.a aVar = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
            boolean zW = C0.w(c0127p);
            InterfaceC0102c0 interfaceC0102c0X = C0103d.x(s3.f4232r, c0127p);
            c0127p.V(296053878);
            boolean zI = c0127p.i(s3);
            Object objL = c0127p.L();
            J.W w3 = C0119l.f2024a;
            if (zI || objL == w3) {
                objL = new C0246h3(s3, 27);
                c0127p.f0(objL);
            }
            c0127p.q(false);
            p3.l.c(false, (D2.a) objL, c0127p, 0, 1);
            V.n nVar = V.n.f3688a;
            V.q qVarB = androidx.compose.foundation.a.b(androidx.compose.foundation.layout.a.f5764c, aVar.f5192u, AbstractC0514p.f7286a);
            c0127p.V(296059008);
            Object objL2 = c0127p.L();
            if (objL2 == w3) {
                objL2 = new p068s.i();
                c0127p.f0(objL2);
            }
            p068s.i iVar = (p068s.i) objL2;
            c0127p.q(false);
            c0127p.V(296060918);
            boolean zI2 = c0127p.i(s3);
            Object objL3 = c0127p.L();
            if (zI2 || objL3 == w3) {
                objL3 = new C0246h3(s3, 28);
                c0127p.f0(objL3);
            }
            c0127p.q(false);
            V.q qVarE = androidx.compose.foundation.a.e(qVarB, iVar, null, false, (D2.a) objL3, 28);
            p069s0.H hE = AbstractC0790n.e(V.b.f3665h, false);
            int i7 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            V.q qVarD = V.a.d(c0127p, qVarE);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, hE);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
            C0809h c0809h = C0811j.f11352g;
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i7))) {
                p046m0.a.h(i7, c0127p, i7, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD);
            V.q qVarF = androidx.compose.foundation.layout.a.f(androidx.compose.foundation.layout.a.y(androidx.compose.foundation.layout.a.h(androidx.compose.foundation.layout.a.o(nVar, zW ? 8 : 24, zW ? 10 : 26), 1.0f), 920), 0.96f);
            c0127p.V(40095295);
            Object objL4 = c0127p.L();
            if (objL4 == w3) {
                objL4 = new p068s.i();
                c0127p.f0(objL4);
            }
            p068s.i iVar2 = (p068s.i) objL4;
            Object objF = B.j.f(c0127p, false, 40097179);
            if (objF == w3) {
                objF = new F1.e(6);
                c0127p.f0(objF);
            }
            c0127p.q(false);
            V.q qVarE2 = androidx.compose.foundation.a.e(qVarF, iVar2, null, false, (D2.a) objF, 28);
            float f4 = 0;
            i6 = i4;
            C0.l(qVarE2, zW ? 28 : 36, new p072t.Z(f4, f4, f4, f4), 24, 0.0f, R.f.b(670094265, new C0277o(zW, s3, bVar, aVar, j4Var.f4697b, j4Var, interfaceC0102c0X), c0127p), c0127p, 200064, 16);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0237g(j4Var, s3, i6, 21);
        }
    }

    public static final void g(C0621f c0621f, String str, String str2, R.a aVar, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(-1843741862);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.g(c0621f) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.g(str) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.g(str2) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= c0127p.i(aVar) ? 2048 : 1024;
        }
        if ((i5 & 1171) == 1170 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.a aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
            V.q qVarH = androidx.compose.foundation.layout.a.h(V.n.f3688a, 1.0f);
            float f4 = 26;
            float f5 = C0.w(c0127p) ? 14 : 18;
            C0.l(qVarH, f4, new p072t.Z(f5, f5, f5, f5), 4, 0.0f, R.f.b(1255716457, new C0330y3(bVar, aVar2, str2, str, c0621f, aVar), c0127p), c0127p, 199734, 16);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new L(c0621f, str, str2, aVar, i4);
        }
    }

    public static final void h(final String str, final String str2, final float f4, final String str3, K2.a aVar, final D2.c cVar, C0127p c0127p, final int i4, final int i5) {
        int i6;
        K2.a aVar2;
        final K2.a aVar3;
        c0127p.X(394968915);
        if ((i4 & 6) == 0) {
            i6 = (c0127p.g(str) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= c0127p.g(str2) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i6 |= c0127p.d(f4) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= c0127p.g(str3) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            if ((i5 & 16) == 0) {
                aVar2 = aVar;
                int i7 = c0127p.g(aVar2) ? 16384 : 8192;
                i6 |= i7;
            } else {
                aVar2 = aVar;
            }
            i6 |= i7;
        } else {
            aVar2 = aVar;
        }
        if ((196608 & i4) == 0) {
            i6 |= c0127p.i(cVar) ? 131072 : androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((74899 & i6) == 74898 && c0127p.C()) {
            c0127p.Q();
            aVar3 = aVar2;
        } else {
            c0127p.S();
            if ((i4 & 1) != 0 && !c0127p.A()) {
                c0127p.Q();
                if ((i5 & 16) != 0) {
                    i6 &= -57345;
                }
            } else if ((i5 & 16) != 0) {
                aVar2 = new K2.a(0.0f, 1.0f);
                i6 &= -57345;
            }
            int i8 = i6;
            K2.a aVar4 = aVar2;
            c0127p.r();
            W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
            W1.a aVar5 = (W1.a) c0127p.l(W1.c.f5208c);
            V.n nVar = V.n.f3688a;
            V.q qVarP = androidx.compose.foundation.layout.a.p(androidx.compose.foundation.layout.a.h(nVar, 1.0f), 0.0f, 5, 1);
            C0779c c0779c = AbstractC0785i.f10861c;
            V.g gVar = V.b.f3673p;
            C0798w c0798wA = AbstractC0796u.a(c0779c, gVar, c0127p, 0);
            int i9 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            V.q qVarD = V.a.d(c0127p, qVarP);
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
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i9))) {
                p046m0.a.h(i9, c0127p, i9, c0809h3);
            }
            C0809h c0809h4 = C0811j.f11349d;
            C0103d.V(c0809h4, c0127p, qVarD);
            p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.f10859a, V.b.f3672o, c0127p, 48);
            int i10 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
            V.q qVarD2 = V.a.d(c0127p, nVar);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h, c0127p, e0VarB);
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N2);
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i10))) {
                p046m0.a.h(i10, c0127p, i10, c0809h3);
            }
            C0103d.V(c0809h4, c0127p, qVarD2);
            V.q qVarG = p072t.g0.f10851b.g(1.0f, true);
            C0798w c0798wA2 = AbstractC0796u.a(c0779c, gVar, c0127p, 0);
            int i11 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
            V.q qVarD3 = V.a.d(c0127p, qVarG);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h, c0127p, c0798wA2);
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N3);
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i11))) {
                p046m0.a.h(i11, c0127p, i11, c0809h3);
            }
            C0103d.V(c0809h4, c0127p, qVarD3);
            G.M.b(str, null, aVar5.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar.f5203j, 0L, 0L, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777211), c0127p, i8 & 14, 0, 65530);
            int i12 = i8 >> 3;
            G.M.b(str2, null, aVar5.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar.f5204k, 0L, p3.l.L(11.5d), null, null, null, 0L, p3.l.M(16), null, null, 16646141), c0127p, i12 & 14, 0, 65530);
            c0127p.q(true);
            G.M.b(str3, null, aVar5.f5179h, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar.f5198e, 0L, p3.l.M(10), null, null, null, p3.l.L(0.4d), 0L, null, null, 16777085), c0127p, (i8 >> 9) & 14, 0, 65530);
            c0127p.q(true);
            C0.m(f4, cVar, B.j.e(nVar, 2, c0127p, nVar, 1.0f), aVar4, false, 0.0f, c0127p, ((i8 >> 6) & 14) | RendererCapabilities.DECODER_SUPPORT_MASK | ((i8 >> 12) & 112) | (i12 & 7168), 48);
            c0127p.q(true);
            aVar3 = aVar4;
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new D2.e() { // from class: V1.Z3
                @Override // D2.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = C0103d.Z(i4 | 1);
                    String str4 = str;
                    String str5 = str2;
                    D2.c cVar2 = cVar;
                    g4.h(str4, str5, f4, str3, aVar3, cVar2, (C0127p) obj, iZ, i5);
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    public static final void i(final float f4, final boolean z3, final D2.c cVar, C0127p c0127p, final int i4) {
        int i5;
        long j4;
        float f5;
        String str;
        long jD;
        C0127p c0127p2 = c0127p;
        E2.l.e("onSelect", cVar);
        c0127p2.X(-1885558811);
        if ((i4 & 6) == 0) {
            i5 = (c0127p2.d(f4) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p2.h(z3) ? 32 : 16;
        }
        int i6 = 256;
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p2.i(cVar) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.a aVar = (W1.a) c0127p2.l(W1.c.f5208c);
            W1.b bVar = (W1.b) c0127p2.l(W1.c.f5209d);
            V.n nVar = V.n.f3688a;
            p086x.d dVar = p086x.e.f12236a;
            V.q qVarN = G2.a.n(nVar, dVar);
            if (aVar.f5172a) {
                j4 = C0518u.f7295d;
                f5 = 0.06f;
            } else {
                j4 = C0518u.f7295d;
                f5 = 0.55f;
            }
            long jC = C0518u.c(f5, j4);
            I0.E e4 = AbstractC0514p.f7286a;
            I0.E e5 = e4;
            V.q qVarN2 = androidx.compose.foundation.layout.a.n(p013d1.S.d(androidx.compose.foundation.a.b(qVarN, jC, e4), 1, aVar.f5177f, dVar), 3);
            p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.h(2), V.b.f3670m, c0127p2, 6);
            int i7 = c0127p2.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            V.q qVarD = V.a.d(c0127p2, qVarN2);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p2.f2058O) {
                c0127p2.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p2, e0VarB);
            C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N);
            C0809h c0809h = C0811j.f11352g;
            if (c0127p2.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i7))) {
                p046m0.a.h(i7, c0127p2, i7, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p2, qVarD);
            c0127p2.V(-325361229);
            Iterator<T> it = Settings.Companion.getSPEEDS().iterator();
            while (it.hasNext()) {
                final float fFloatValue = ((Number) it.next()).floatValue();
                boolean z4 = Math.abs(f4 - fFloatValue) < 0.01f;
                I0.E e6 = e5;
                V.q qVarB = androidx.compose.foundation.a.b(G2.a.n(nVar, p086x.e.f12236a), z4 ? aVar.f5173b : C0518u.f7298g, e6);
                c0127p2.V(-2058000236);
                boolean zD = ((i5 & 896) == i6) | c0127p2.d(fFloatValue);
                Object objL = c0127p.L();
                if (zD || objL == C0119l.f2024a) {
                    objL = new D2.a() { // from class: V1.X3
                        @Override // D2.a
                        public final Object a() {
                            cVar.invoke(Float.valueOf(fFloatValue));
                            return p064q2.y.f10150a;
                        }
                    };
                    c0127p2.f0(objL);
                }
                c0127p2.q(false);
                V.q qVarO = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(qVarB, false, null, null, (D2.a) objL, 7), z3 ? 8 : 11, z3 ? 5 : 7);
                p069s0.H hE = AbstractC0790n.e(V.b.f3661d, false);
                int i8 = c0127p2.f2059P;
                InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                V.q qVarD2 = V.a.d(c0127p2, qVarO);
                InterfaceC0812k.f11355c.getClass();
                int i9 = i5;
                C0810i c0810i2 = C0811j.f11347b;
                c0127p.Z();
                if (c0127p2.f2058O) {
                    c0127p2.m(c0810i2);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p2, hE);
                C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N2);
                C0809h c0809h2 = C0811j.f11352g;
                if (c0127p2.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i8))) {
                    p046m0.a.h(i8, c0127p2, i8, c0809h2);
                }
                C0103d.V(C0811j.f11349d, c0127p2, qVarD2);
                int i10 = (int) fFloatValue;
                if (fFloatValue == i10) {
                    str = i10 + "×";
                } else {
                    str = fFloatValue + "×";
                }
                D0.J jB = D0.J.b(bVar.f5198e, 0L, p3.l.L(z3 ? 9.5d : 10.5d), null, null, null, p3.l.M(0), 0L, null, null, 16777085);
                if (z4) {
                    jD = aVar.f5172a ? AbstractC0514p.d(4279505942L) : C0518u.f7295d;
                } else {
                    jD = aVar.f5174c;
                }
                G.M.b(str, null, jD, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, jB, c0127p, 0, 0, 65530);
                c0127p.q(true);
                c0127p2 = c0127p;
                e5 = e6;
                bVar = bVar;
                nVar = nVar;
                aVar = aVar;
                i6 = 256;
                i5 = i9;
            }
            C0127p c0127p3 = c0127p2;
            c0127p3.q(false);
            c0127p3.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new D2.e() { // from class: V1.Y3
                @Override // D2.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = C0103d.Z(i4 | 1);
                    boolean z5 = z3;
                    D2.c cVar2 = cVar;
                    g4.i(f4, z5, cVar2, (C0127p) obj, iZ);
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00d8  */
    public static final void j(String str, V.q qVar, C0127p c0127p, int i4) {
        int i5;
        List listU;
        c0127p.X(-1491425196);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.g(str) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.g(qVar) ? 32 : 16;
        }
        if ((i5 & 19) == 18 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.a aVar = (W1.a) c0127p.l(W1.c.f5208c);
            int iHashCode = str.hashCode();
            if (iHashCode != -177721437) {
                if (iHashCode != 1856142138) {
                    if (iHashCode == 1911146174 && str.equals("scatter")) {
                        listU = p067r2.m.u(new C0518u(AbstractC0514p.d(4292896059L)), new C0518u(AbstractC0514p.d(4294099278L)), new C0518u(AbstractC0514p.d(4281298831L)));
                    } else {
                        listU = p067r2.m.u(new C0518u(AbstractC0514p.d(4282886562L)), new C0518u(AbstractC0514p.d(4284388312L)), new C0518u(AbstractC0514p.d(4292911434L)));
                    }
                } else if (str.equals("paper-crush")) {
                    listU = p067r2.m.u(new C0518u(AbstractC0514p.d(4294176483L)), new C0518u(AbstractC0514p.d(4292266420L)), new C0518u(AbstractC0514p.d(4288318582L)));
                } else {
                    listU = p067r2.m.u(new C0518u(AbstractC0514p.d(4282886562L)), new C0518u(AbstractC0514p.d(4284388312L)), new C0518u(AbstractC0514p.d(4292911434L)));
                }
            } else if (str.equals("disappear")) {
                listU = p067r2.m.u(new C0518u(AbstractC0514p.d(4287604936L)), new C0518u(AbstractC0514p.d(4291274441L)), new C0518u(AbstractC0514p.d(4293450176L)));
            } else {
                listU = p067r2.m.u(new C0518u(AbstractC0514p.d(4282886562L)), new C0518u(AbstractC0514p.d(4284388312L)), new C0518u(AbstractC0514p.d(4292911434L)));
            }
            float f4 = 13;
            V.q qVarN = androidx.compose.foundation.layout.a.n(p013d1.S.d(androidx.compose.foundation.a.b(G2.a.n(qVar, p086x.e.a(f4)), C0518u.c(0.25f, ((C0518u) listU.get(0)).f7301a), AbstractC0514p.f7286a), 1, aVar.f5177f, p086x.e.a(f4)), 7);
            p069s0.H hE = AbstractC0790n.e(V.b.f3661d, false);
            int i6 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            V.q qVarD = V.a.d(c0127p, qVarN);
            InterfaceC0812k.f11355c.getClass();
            D2.a aVar2 = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(aVar2);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, hE);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
            C0809h c0809h = C0811j.f11352g;
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i6))) {
                p046m0.a.h(i6, c0127p, i6, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD);
            c0127p.V(-2127633946);
            boolean zI = ((i5 & 14) == 4) | c0127p.i(listU);
            Object objL = c0127p.L();
            if (zI || objL == C0119l.f2024a) {
                objL = new R2.c(str, listU, 8);
                c0127p.f0(objL);
            }
            c0127p.q(false);
            p016e1.f.a(androidx.compose.foundation.layout.a.f5764c, (D2.c) objL, c0127p, 6);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new T(str, qVar, i4, 1);
        }
    }
}
