package p000a;

import B.j;
import C.f0;
import D0.F;
import D0.I;
import D0.J;
import D0.w;
import E2.A;
import E2.l;
import E2.x;
import E2.z;
import F0.e;
import G.AbstractC0078n;
import G.M;
import I0.AbstractC0095l;
import I0.C0085b;
import I0.C0086c;
import I0.C0096m;
import I0.E;
import I0.s;
import I0.y;
import J.C0103d;
import J.C0116j0;
import J.C0119l;
import J.C0127p;
import J.C0133s0;
import J.InterfaceC0102c0;
import J.InterfaceC0124n0;
import J.W;
import J.X0;
import N2.o;
import N2.v;
import P0.m;
import Q2.AbstractC0180y;
import Q2.C0172p;
import V.g;
import V.i;
import V.n;
import V.q;
import V1.C0;
import V1.C0210a2;
import V1.C0219c1;
import V1.C0237g;
import V1.C0253j0;
import V1.C0267m;
import V1.C0306u;
import V1.G1;
import V1.I0;
import V1.I1;
import V1.L1;
import V1.M1;
import V1.N1;
import V1.O0;
import V1.O1;
import V1.R1;
import V1.S2;
import V1.T1;
import V1.X2;
import V1.j4;
import V2.r;
import W1.b;
import W1.c;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Process;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.view.inputmethod.ExtractedText;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.HorizontalAlignElement;
import androidx.compose.ui.draw.ShadowGraphicsLayerElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import androidx.media3.extractor.WavUtil;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.ar.music.app.data.LyricCue;
import com.ar.music.app.data.LyricsDoc;
import com.ar.music.app.data.LyricsKt;
import com.ar.music.app.data.Palette;
import com.ar.music.app.data.Settings;
import com.ar.music.app.data.Track;
import d3.Q;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import p009c0.AbstractC0514p;
import p009c0.C;
import p009c0.C0518u;
import p009c0.S;
import p013d1.AbstractC0551d;
import p016e1.f;
import p031i0.C0620e;
import p031i0.C0621f;
import p031i0.C0625j;
import p031i0.G;
import p031i0.u;
import p049n.B;
import p053o.AbstractC0644e;
import p053o.AbstractC0647h;
import p053o.AbstractC0663y;
import p067r2.k;
import p069s0.H;
import p072t.AbstractC0778b;
import p072t.AbstractC0785i;
import p072t.AbstractC0790n;
import p072t.AbstractC0796u;
import p072t.C0779c;
import p072t.C0798w;
import p072t.C0799x;
import p072t.Z;
import p072t.d0;
import p072t.e0;
import p072t.g0;
import p072t.m0;
import p072t.o0;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;
import p081v0.AbstractC0871f0;
import p086x.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements e, Decoder, c3.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static C0621f f5544d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static C0621f f5545e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static C0621f f5546f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static C0621f f5547g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static C0621f f5548h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static C0621f f5549i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static C0621f f5550j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static C0621f f5551k;

    public static final Object A0(r rVar, r rVar2, D2.e eVar) throws Throwable {
        Object c0172p;
        Object objR;
        try {
            A.d(2, eVar);
            c0172p = eVar.invoke(rVar2, rVar);
        } catch (Throwable th) {
            c0172p = new C0172p(th, false);
        }
        p083v2.a aVar = p083v2.a.f12117d;
        if (c0172p == aVar || (objR = rVar.R(c0172p)) == AbstractC0180y.f3005e) {
            return aVar;
        }
        if (objR instanceof C0172p) {
            throw ((C0172p) objR).f2981a;
        }
        return AbstractC0180y.w(objR);
    }

    public static final void B0(String str) {
        throw new IllegalArgumentException(str);
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.compose.foundation.a.c(long, V.q):V.q */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.compose.foundation.layout.a.i(V.q):V.q */
    /* JADX DEBUG: Class process forced to load method for inline: c0.u.a(long):c0.u */
    /* JADX DEBUG: Class process forced to load method for inline: t.f0.c(float):V.q */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:108:0x0165  */
    /* JADX WARN: Code duplicated, block: B:128:0x019a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x019c  */
    /* JADX WARN: Code duplicated, block: B:178:0x0277  */
    /* JADX WARN: Code duplicated, block: B:179:0x027c  */
    /* JADX WARN: Code duplicated, block: B:213:0x037f A[PHI: r14
      0x037f: PHI (r14v24 W1.b) = (r14v15 W1.b), (r14v16 W1.b), (r14v17 W1.b), (r14v25 W1.b) binds: [B:212:0x037d, B:203:0x0345, B:199:0x0317, B:192:0x02e2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:257:0x0455  */
    /* JADX WARN: Code duplicated, block: B:259:0x045c  */
    /* JADX WARN: Code duplicated, block: B:262:0x0468  */
    /* JADX WARN: Code duplicated, block: B:263:0x046c  */
    /* JADX WARN: Code duplicated, block: B:268:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:270:0x04c0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:272:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:275:0x0559  */
    /* JADX WARN: Code duplicated, block: B:276:0x055d  */
    /* JADX WARN: Code duplicated, block: B:281:0x0586  */
    /* JADX WARN: Code duplicated, block: B:285:0x05af  */
    /* JADX WARN: Code duplicated, block: B:307:0x0627  */
    /* JADX WARN: Code duplicated, block: B:308:0x062b  */
    /* JADX WARN: Code duplicated, block: B:313:0x0654  */
    /* JADX WARN: Code duplicated, block: B:316:0x0669  */
    /* JADX WARN: Code duplicated, block: B:318:0x0671  */
    /* JADX WARN: Code duplicated, block: B:319:0x0675  */
    /* JADX WARN: Code duplicated, block: B:322:0x067c  */
    /* JADX WARN: Code duplicated, block: B:324:0x0681  */
    /* JADX WARN: Code duplicated, block: B:327:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:328:0x06b1  */
    /* JADX WARN: Code duplicated, block: B:333:0x06da  */
    /* JADX WARN: Code duplicated, block: B:336:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:337:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:340:0x06f8  */
    /* JADX WARN: Code duplicated, block: B:341:0x06fd  */
    /* JADX WARN: Code duplicated, block: B:343:0x0720  */
    /* JADX WARN: Code duplicated, block: B:345:0x0726  */
    /* JADX WARN: Code duplicated, block: B:347:0x073e  */
    /* JADX WARN: Code duplicated, block: B:349:0x0747  */
    /* JADX WARN: Code duplicated, block: B:352:0x076e  */
    /* JADX WARN: Code duplicated, block: B:354:0x0775  */
    /* JADX WARN: Code duplicated, block: B:356:0x077a  */
    /* JADX WARN: Code duplicated, block: B:357:0x077c  */
    /* JADX WARN: Code duplicated, block: B:360:0x0785  */
    /* JADX WARN: Code duplicated, block: B:362:0x0789  */
    /* JADX WARN: Code duplicated, block: B:364:0x07ce  */
    /* JADX WARN: Code duplicated, block: B:371:0x0837 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:372:0x0839  */
    /* JADX WARN: Code duplicated, block: B:373:0x084d  */
    /* JADX WARN: Code duplicated, block: B:377:0x087b  */
    /* JADX WARN: Code duplicated, block: B:378:0x087f  */
    /* JADX WARN: Code duplicated, block: B:383:0x08a8  */
    /* JADX WARN: Code duplicated, block: B:391:0x08c8  */
    /* JADX WARN: Code duplicated, block: B:417:0x09d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:419:0x0a1c  */
    public static final void G(final LyricCue lyricCue, final int i4, final int i5, final double d4, final String str, final boolean z3, final boolean z4, final D2.a aVar, C0127p c0127p, final int i6) {
        float f4;
        float f5;
        float f6;
        Object obj;
        Object obj2;
        long jM;
        long jM2;
        long jW;
        b bVar;
        J jB;
        float fA;
        Z zB;
        int i7;
        float f7;
        int i8;
        float f8;
        float f9;
        b bVar2;
        W1.a aVar2;
        C c4;
        i iVar;
        int iH;
        C0810i c0810iA;
        C0809h c0809hB;
        boolean zG;
        Object objL;
        q qVarA;
        int iH2;
        C0810i c0810iA2;
        C0809h c0809hB2;
        n nVar;
        W1.a aVar3;
        int i9;
        long jL;
        long jA;
        float f10;
        float f11;
        int iH3;
        C0810i c0810iA3;
        C0809h c0809hB3;
        float f12;
        float f13;
        int iH4;
        C0810i c0810iA4;
        C0809h c0809hB4;
        float f14;
        long jC;
        n nVar2 = n.f3688a;
        c0127p.X(698012954);
        int i10 = (i6 & 6) == 0 ? i6 | ((i6 & 8) == 0 ? c0127p.g(lyricCue) : c0127p.i(lyricCue) ? 4 : 2) : i6;
        if ((i6 & 48) == 0) {
            i10 |= c0127p.e(i4) ? 32 : 16;
        }
        if ((i6 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i10 |= c0127p.e(i5) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i10 |= c0127p.c(d4) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i10 |= c0127p.g(str) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i10 |= c0127p.h(z3) ? 131072 : androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i6) == 0) {
            i10 |= c0127p.h(z4) ? ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((12582912 & i6) == 0) {
            i10 |= c0127p.i(aVar) ? 8388608 : 4194304;
        }
        if ((i10 & 4793491) == 4793490 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.a aVar4 = (W1.a) c0127p.l(c.f5208c);
            b bVar3 = (b) c0127p.l(c.f5209d);
            int i11 = i4 == i5 ? 1 : 0;
            boolean z5 = i4 < i5;
            boolean z6 = i4 > i5 + 4;
            if (i11 != 0) {
                f5 = 1.0f;
            } else {
                if (l.a(str, "apple") && z6) {
                    f4 = 0.16f;
                } else if (l.a(str, "apple") && z5) {
                    f4 = 0.28f;
                } else if (l.a(str, "apple")) {
                    f4 = 0.36f;
                } else if (z6) {
                    f4 = 0.24f;
                } else {
                    f4 = z5 ? 0.42f : 0.56f;
                }
                f5 = f4;
            }
            X0 x0A = AbstractC0647h.a(f5, AbstractC0644e.m(z4 ? 0 : 420, 0, AbstractC0663y.f9427a, 2), "lyricAlpha", c0127p);
            switch (str.hashCode()) {
                case -936045084:
                    if (!str.equals("karaoke")) {
                        f6 = 1.0f;
                    } else if (i11 != 0) {
                        f6 = 1.0f;
                    } else {
                        f6 = 1.02f;
                    }
                    break;
                case 3208394:
                    if (!str.equals("holo")) {
                        f6 = 1.0f;
                    } else if (i11 != 0) {
                        f6 = 1.0f;
                    } else {
                        f6 = 1.02f;
                    }
                    break;
                case 93029210:
                    if (!str.equals("apple")) {
                        f6 = 1.0f;
                    } else if (i11 == 0) {
                        f6 = !z6 ? 0.97f : 0.95f;
                    } else {
                        f6 = 1.035f;
                    }
                    break;
                case 853620882:
                    if (!str.equals("classic") || i11 == 0) {
                        f6 = 1.0f;
                    } else {
                        f6 = 1.012f;
                    }
                    break;
                case 1064537505:
                    str.equals("minimal");
                    f6 = 1.0f;
                    break;
                default:
                    f6 = 1.0f;
                    break;
            }
            X0 x0A2 = AbstractC0647h.a(f6, z4 ? AbstractC0644e.m(0, 0, null, 6) : AbstractC0644e.l(0.72f, 300.0f, null, 4), "lyricScale", c0127p);
            long j4 = (!str.equals("classic") || i11 == 0) ? ((!str.equals("minimal") || i11 == 0) && i11 == 0) ? aVar4.f5174c : aVar4.f5173b : aVar4.f5179h;
            n nVar3 = nVar2;
            X0 x0A3 = B.a(j4, AbstractC0644e.m(z4 ? 0 : 420, 0, null, 6), "lyricColor", c0127p, 8);
            switch (str.hashCode()) {
                case 3208394:
                    obj = "apple";
                    obj2 = "holo";
                    if (!str.equals(obj2)) {
                        if (!z3) {
                            jM = p3.l.M(27);
                        } else {
                            jM = p3.l.M(16);
                        }
                    } else if (!z3) {
                        jM = p3.l.M(28);
                    } else {
                        jM = p3.l.M(16);
                    }
                    break;
                case 93029210:
                    obj = "apple";
                    if (str.equals(obj)) {
                        jM = p3.l.M(z3 ? 17 : 30);
                        obj2 = "holo";
                    }
                    obj2 = "holo";
                    if (!z3) {
                        jM = p3.l.M(27);
                    } else {
                        jM = p3.l.M(16);
                    }
                    break;
                case 853620882:
                    if (!str.equals("classic")) {
                        obj = "apple";
                        obj2 = "holo";
                        if (!z3) {
                            jM = p3.l.M(27);
                        } else {
                            jM = p3.l.M(16);
                        }
                    } else {
                        jM2 = z3 ? p3.l.M(18) : p3.l.M(34);
                        jM = jM2;
                        obj = "apple";
                        obj2 = "holo";
                    }
                    break;
                case 1064537505:
                    if (!str.equals("minimal")) {
                        obj = "apple";
                        obj2 = "holo";
                        if (!z3) {
                            jM = p3.l.M(27);
                        } else {
                            jM = p3.l.M(16);
                        }
                    } else {
                        jM2 = z3 ? p3.l.M(12) : p3.l.M(15);
                        jM = jM2;
                        obj = "apple";
                        obj2 = "holo";
                    }
                    break;
                default:
                    obj = "apple";
                    obj2 = "holo";
                    if (!z3) {
                        jM = p3.l.M(27);
                    } else {
                        jM = p3.l.M(16);
                    }
                    break;
            }
            if (str.equals("classic")) {
                p3.l.v(jM);
                jW = p3.l.W(m.c(jM) * 1.16f, jM & 1095216660480L);
            } else if (str.equals("minimal")) {
                p3.l.v(jM);
                jW = p3.l.W(m.c(jM) * 1.5f, jM & 1095216660480L);
            } else {
                p3.l.v(jM);
                jW = p3.l.W(m.c(jM) * 1.24f, jM & 1095216660480L);
            }
            switch (str.hashCode()) {
                case 3208394:
                    bVar = bVar3;
                    if (!str.equals(obj2)) {
                        jB = J.b(bVar.f5203j, 0L, jM, y.f1775k, null, bVar.f5195b, 0L, jW, null, null, 16646105);
                    } else {
                        jB = J.b(bVar.f5203j, 0L, jM, y.f1775k, null, bVar.f5195b, 0L, jW, null, null, 16646105);
                    }
                    break;
                case 93029210:
                    bVar = bVar3;
                    if (!str.equals(obj)) {
                        jB = J.b(bVar.f5203j, 0L, jM, y.f1775k, null, bVar.f5195b, 0L, jW, null, null, 16646105);
                    } else {
                        jB = J.b(bVar.f5203j, 0L, jM, i11 != 0 ? y.f1775k : y.f1774j, null, bVar.f5195b, p3.l.L(-0.7d), jW, null, null, 16645977);
                    }
                    break;
                case 853620882:
                    bVar = bVar3;
                    if (!str.equals("classic")) {
                        jB = J.b(bVar.f5203j, 0L, jM, y.f1775k, null, bVar.f5195b, 0L, jW, null, null, 16646105);
                    } else {
                        jB = new J(0L, jM, y.f1772h, new s(i11), bVar.f5194a, p3.l.L(-0.2d), 0, jW, 16645969);
                    }
                    break;
                case 1064537505:
                    if (str.equals("minimal")) {
                        bVar = bVar3;
                        jB = new J(0L, jM, y.f1773i, null, bVar.f5196c, p3.l.L(-0.2d), 0, jW, 16645977);
                        break;
                    }
                default:
                    bVar = bVar3;
                    jB = J.b(bVar.f5203j, 0L, jM, y.f1775k, null, bVar.f5195b, 0L, jW, null, null, 16646105);
                    break;
            }
            J j5 = jB;
            double startMs = lyricCue.getStartMs();
            Object obj3 = obj2;
            double endMs = lyricCue.getEndMs() > lyricCue.getStartMs() ? lyricCue.getEndMs() : 4200.0d + startMs;
            if (i11 != 0) {
                double d5 = d4 - startMs;
                double d6 = endMs - startMs;
                if (d6 < 1.0d) {
                    d6 = 1.0d;
                }
                fA = (float) E1.b.A(d5 / d6, 0.0d, 1.0d);
            } else {
                fA = z5 ? 1.0f : 0.0f;
            }
            if (str.equals("minimal")) {
                float f15 = z3 ? 6 : 12;
                float f16 = z3 ? 3 : 7;
                zB = new Z(f15, f16, f15, f16);
            } else {
                if (l.a(str, "classic")) {
                    if (z3) {
                        i7 = 6;
                        f7 = 6;
                    } else {
                        i7 = 6;
                        f7 = 14;
                    }
                    zB = androidx.compose.foundation.layout.a.b(f7, z3 ? 2 : i7);
                } else {
                    zB = androidx.compose.foundation.layout.a.b(z3 ? 4 : 8, z3 ? 3 : 6);
                }
                q qVarH = androidx.compose.foundation.layout.a.h(nVar3, 1.0f);
                if (z3) {
                    i8 = 1;
                    f8 = 1;
                } else {
                    i8 = 1;
                    f8 = 2;
                }
                q qVarP = androidx.compose.foundation.layout.a.p(qVarH, 0.0f, f8, i8);
                if (z3) {
                    f9 = 12;
                } else {
                    f9 = 18;
                }
                q qVarN = G2.a.n(qVarP, p086x.e.a(f9));
                if (l.a(str, "minimal") || i11 == 0) {
                    bVar2 = bVar;
                    aVar2 = aVar4;
                    if (l.a(str, "classic") || i11 == 0) {
                        int i12 = C0518u.f7300i;
                        c4 = new C(p067r2.m.u(C0518u.a(AbstractC0514p.v()), C0518u.a(AbstractC0514p.v())), null, 0L, 9187343241974906880L, 0);
                    } else {
                        c4 = new C(p067r2.m.u(C0518u.a(C0518u.c(0.55f, aVar2.f5181j)), C0518u.a(AbstractC0514p.v())), null, 0L, 9187343241974906880L, 0);
                    }
                } else {
                    bVar2 = bVar;
                    aVar2 = aVar4;
                    c4 = new C(p067r2.m.u(C0518u.a(C0518u.c(0.05f, aVar2.f5173b)), C0518u.a(C0518u.c(0.05f, aVar2.b()))), null, 0L, 9187343241974906880L, 0);
                }
                q qVarM = androidx.compose.foundation.layout.a.m(androidx.compose.foundation.a.f(androidx.compose.foundation.a.a(qVarN, c4), false, null, null, aVar, 7), zB);
                iVar = V.b.f3661d;
                H hE = AbstractC0790n.e(iVar, false);
                iH = C0103d.H(c0127p);
                InterfaceC0124n0 interfaceC0124n0Y = c0127p.y();
                q qVarD = V.a.d(c0127p, qVarM);
                InterfaceC0812k.f11355c.getClass();
                c0810iA = C0811j.a();
                c0127p.Z();
                if (c0127p.B()) {
                    c0127p.m(c0810iA);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.c(), c0127p, hE);
                C0103d.V(C0811j.e(), c0127p, interfaceC0124n0Y);
                c0809hB = C0811j.b();
                if (c0127p.B() || !l.a(c0127p.L(), Integer.valueOf(iH))) {
                    p046m0.a.h(iH, c0127p, iH, c0809hB);
                }
                C0103d.V(C0811j.d(), c0127p, qVarD);
                q qVarH2 = androidx.compose.foundation.layout.a.h(nVar3, 1.0f);
                c0127p.V(1112319459);
                zG = c0127p.g(x0A2) | c0127p.g(x0A);
                objL = c0127p.L();
                W w3 = C0119l.f2024a;
                if (zG || objL == w3) {
                    objL = new R2.c(x0A2, x0A, 3);
                    c0127p.f0(objL);
                }
                c0127p.t();
                q qVarA2 = androidx.compose.ui.graphics.a.a(qVarH2, (D2.c) objL);
                if (l.a(str, obj) || z4 || z3) {
                    qVarA = nVar3;
                } else {
                    float f17 = i11 != 0 ? 0 : (float) (z6 ? 3.2d : 1.6d);
                    float f18 = 0;
                    if (Float.compare(f17, f18) > 0) {
                        Float.compare(f17, f18);
                    }
                    Z.a aVar5 = new Z.a(f17, f17, 0, true);
                    nVar3 = nVar3;
                    qVarA = androidx.compose.ui.graphics.a.a(nVar3, aVar5);
                }
                q qVarC = qVarA2.c(qVarA);
                e0 e0VarB = d0.b(AbstractC0785i.f10859a, V.b.f3670m, c0127p, 48);
                iH2 = C0103d.H(c0127p);
                InterfaceC0124n0 interfaceC0124n0Y2 = c0127p.y();
                q qVarD2 = V.a.d(c0127p, qVarC);
                c0810iA2 = C0811j.a();
                c0127p.Z();
                if (c0127p.B()) {
                    c0127p.m(c0810iA2);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.c(), c0127p, e0VarB);
                C0103d.V(C0811j.e(), c0127p, interfaceC0124n0Y2);
                c0809hB2 = C0811j.b();
                if (c0127p.B() || !l.a(c0127p.L(), Integer.valueOf(iH2))) {
                    p046m0.a.h(iH2, c0127p, iH2, c0809hB2);
                }
                C0103d.V(C0811j.d(), c0127p, qVarD2);
                if (l.a(str, "minimal")) {
                    c0127p.V(433793348);
                    if (z3) {
                        f12 = 14;
                    } else {
                        f12 = 20;
                    }
                    q qVarX = androidx.compose.foundation.layout.a.x(nVar3, f12);
                    if (z3) {
                        f13 = 6;
                    } else {
                        f13 = 9;
                    }
                    q qVarR = androidx.compose.foundation.layout.a.r(qVarX, 0.0f, f13, 0.0f, 0.0f, 13);
                    H hE2 = AbstractC0790n.e(iVar, false);
                    iH4 = C0103d.H(c0127p);
                    InterfaceC0124n0 interfaceC0124n0Y3 = c0127p.y();
                    q qVarD3 = V.a.d(c0127p, qVarR);
                    c0810iA4 = C0811j.a();
                    c0127p.Z();
                    if (c0127p.B()) {
                        c0127p.m(c0810iA4);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.c(), c0127p, hE2);
                    C0103d.V(C0811j.e(), c0127p, interfaceC0124n0Y3);
                    c0809hB4 = C0811j.b();
                    if (c0127p.B() || !l.a(c0127p.L(), Integer.valueOf(iH4))) {
                        p046m0.a.h(iH4, c0127p, iH4, c0809hB4);
                    }
                    C0103d.V(C0811j.d(), c0127p, qVarD3);
                    if (i11 != 0) {
                        f14 = 7;
                    } else {
                        f14 = 5;
                    }
                    q qVarN2 = G2.a.n(androidx.compose.foundation.layout.a.t(nVar3, f14), p086x.e.b());
                    if (i11 != 0) {
                        jC = aVar2.a();
                    } else {
                        jC = C0518u.c(0.65f, aVar2.d());
                    }
                    AbstractC0790n.a(androidx.compose.foundation.a.b(qVarN2, jC, AbstractC0514p.f7286a), c0127p, 0);
                    c0127p.s();
                    c0127p.t();
                    nVar = nVar3;
                    aVar3 = aVar2;
                    i9 = i11;
                } else if (l.a(str, "classic")) {
                    c0127p.V(434324843);
                    String strL0 = o.L0(2, String.valueOf(i4 + 1));
                    J jD = bVar2.d();
                    if (z3) {
                        jL = p3.l.M(8);
                    } else {
                        jL = p3.l.L(9.5d);
                    }
                    J jB2 = J.b(jD, 0L, jL, null, null, null, p3.l.L(0.4d), 0L, null, null, 16777085);
                    if (i11 != 0) {
                        jA = aVar2.a();
                    } else {
                        jA = aVar2.f5176e;
                    }
                    long j6 = jA;
                    if (z3) {
                        f10 = 20;
                    } else {
                        f10 = 28;
                    }
                    q qVarX2 = androidx.compose.foundation.layout.a.x(nVar3, f10);
                    if (z3) {
                        f11 = 5;
                    } else {
                        f11 = 9;
                    }
                    i9 = i11;
                    nVar = nVar3;
                    aVar3 = aVar2;
                    M.b(strL0, androidx.compose.foundation.layout.a.r(qVarX2, 0.0f, f11, 0.0f, 0.0f, 13), j6, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, jB2, c0127p, 0, 0, 65528);
                    c0127p.t();
                } else {
                    nVar = nVar3;
                    aVar3 = aVar2;
                    i9 = i11;
                    c0127p.V(434790897);
                    if (i9 == 0 && !z3) {
                        c0127p.V(434924755);
                        q qVarX3 = androidx.compose.foundation.layout.a.x(nVar, 3);
                        P0.e eVar = new P0.e(m.c(jM) * 1.1f);
                        P0.e eVar2 = new P0.e(18);
                        if (eVar.compareTo(eVar2) < 0) {
                            eVar = eVar2;
                        }
                        AbstractC0790n.a(androidx.compose.foundation.a.b(G2.a.n(androidx.compose.foundation.layout.a.j(qVarX3, eVar.f2761d), p086x.e.b()), C0518u.c(0.85f, aVar3.a()), AbstractC0514p.f7286a), c0127p, 0);
                        AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 10));
                        c0127p.t();
                    } else if (z3) {
                        c0127p.V(435433248);
                        c0127p.t();
                    } else {
                        c0127p.V(435359251);
                        AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 13));
                        c0127p.t();
                    }
                    c0127p.t();
                }
                q qVarG = g0.f10851b.g(1.0f, true);
                H hE3 = AbstractC0790n.e(iVar, false);
                iH3 = C0103d.H(c0127p);
                InterfaceC0124n0 interfaceC0124n0Y4 = c0127p.y();
                q qVarD4 = V.a.d(c0127p, qVarG);
                c0810iA3 = C0811j.a();
                c0127p.Z();
                if (c0127p.B()) {
                    c0127p.m(c0810iA3);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.c(), c0127p, hE3);
                C0103d.V(C0811j.e(), c0127p, interfaceC0124n0Y4);
                c0809hB3 = C0811j.b();
                if (c0127p.B() || !l.a(c0127p.L(), Integer.valueOf(iH3))) {
                    p046m0.a.h(iH3, c0127p, iH3, c0809hB3);
                }
                C0103d.V(C0811j.d(), c0127p, qVarD4);
                if (i9 == 0 && (l.a(str, "karaoke") || l.a(str, obj3))) {
                    c0127p.V(-83903748);
                    M.b(lyricCue.getText(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(j5, C0518u.c(l.a(str, obj3) ? 0.3f : 0.34f, aVar3.d()), 0L, null, null, null, 0L, 0L, null, null, 16777214), c0127p, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
                    float f19 = fA;
                    if (f19 > 0.0f) {
                        J jA2 = l.a(str, obj3) ? J.a(j5, p0((float) (d4 / 1000.0d))) : J.b(j5, aVar3.f() ? AbstractC0514p.d(4294440432L) : aVar3.b(), 0L, null, null, null, 0L, 0L, null, null, 16777214);
                        String text = lyricCue.getText();
                        c0127p.V(-1526701873);
                        boolean zD = c0127p.d(f19);
                        Object objL2 = c0127p.L();
                        if (zD || objL2 == w3) {
                            objL2 = new G1(f19, 0);
                            c0127p.f0(objL2);
                        }
                        c0127p.t();
                        M.b(text, androidx.compose.ui.draw.a.c(nVar, (D2.c) objL2), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, jA2, c0127p, 0, 0, 65532);
                    }
                    c0127p.t();
                } else if (l.a(str, obj3) || i9 == 0) {
                    c0127p.V(-82663841);
                    M.b(lyricCue.getText(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(j5, ((C0518u) x0A3.getValue()).f7301a, 0L, null, null, null, 0L, 0L, null, null, 16777214), c0127p, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
                    c0127p.t();
                } else {
                    c0127p.V(-82810254);
                    M.b(lyricCue.getText(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.a(j5, p0((float) (d4 / 1000.0d))), c0127p, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
                    c0127p.t();
                }
                c0127p.s();
                c0127p.s();
                c0127p.s();
            }
            q qVarH3 = androidx.compose.foundation.layout.a.h(nVar3, 1.0f);
            if (z3) {
                i8 = 1;
                f8 = 1;
            } else {
                i8 = 1;
                f8 = 2;
            }
            q qVarP2 = androidx.compose.foundation.layout.a.p(qVarH3, 0.0f, f8, i8);
            if (z3) {
                f9 = 12;
            } else {
                f9 = 18;
            }
            q qVarN3 = G2.a.n(qVarP2, p086x.e.a(f9));
            if (l.a(str, "minimal")) {
                bVar2 = bVar;
                aVar2 = aVar4;
                if (l.a(str, "classic")) {
                    int i13 = C0518u.f7300i;
                    c4 = new C(p067r2.m.u(C0518u.a(AbstractC0514p.v()), C0518u.a(AbstractC0514p.v())), null, 0L, 9187343241974906880L, 0);
                } else {
                    int i14 = C0518u.f7300i;
                    c4 = new C(p067r2.m.u(C0518u.a(AbstractC0514p.v()), C0518u.a(AbstractC0514p.v())), null, 0L, 9187343241974906880L, 0);
                }
            } else {
                bVar2 = bVar;
                aVar2 = aVar4;
                if (l.a(str, "classic")) {
                    int i15 = C0518u.f7300i;
                    c4 = new C(p067r2.m.u(C0518u.a(AbstractC0514p.v()), C0518u.a(AbstractC0514p.v())), null, 0L, 9187343241974906880L, 0);
                } else {
                    int i16 = C0518u.f7300i;
                    c4 = new C(p067r2.m.u(C0518u.a(AbstractC0514p.v()), C0518u.a(AbstractC0514p.v())), null, 0L, 9187343241974906880L, 0);
                }
            }
            q qVarM2 = androidx.compose.foundation.layout.a.m(androidx.compose.foundation.a.f(androidx.compose.foundation.a.a(qVarN3, c4), false, null, null, aVar, 7), zB);
            iVar = V.b.f3661d;
            H hE4 = AbstractC0790n.e(iVar, false);
            iH = C0103d.H(c0127p);
            InterfaceC0124n0 interfaceC0124n0Y5 = c0127p.y();
            q qVarD5 = V.a.d(c0127p, qVarM2);
            InterfaceC0812k.f11355c.getClass();
            c0810iA = C0811j.a();
            c0127p.Z();
            if (c0127p.B()) {
                c0127p.m(c0810iA);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.c(), c0127p, hE4);
            C0103d.V(C0811j.e(), c0127p, interfaceC0124n0Y5);
            c0809hB = C0811j.b();
            if (c0127p.B()) {
                p046m0.a.h(iH, c0127p, iH, c0809hB);
            } else {
                p046m0.a.h(iH, c0127p, iH, c0809hB);
            }
            C0103d.V(C0811j.d(), c0127p, qVarD5);
            q qVarH4 = androidx.compose.foundation.layout.a.h(nVar3, 1.0f);
            c0127p.V(1112319459);
            zG = c0127p.g(x0A2) | c0127p.g(x0A);
            objL = c0127p.L();
            W w4 = C0119l.f2024a;
            if (zG) {
                objL = new R2.c(x0A2, x0A, 3);
                c0127p.f0(objL);
            } else {
                objL = new R2.c(x0A2, x0A, 3);
                c0127p.f0(objL);
            }
            c0127p.t();
            q qVarA3 = androidx.compose.ui.graphics.a.a(qVarH4, (D2.c) objL);
            if (l.a(str, obj)) {
            }
            qVarA = nVar3;
            q qVarC2 = qVarA3.c(qVarA);
            e0 e0VarB2 = d0.b(AbstractC0785i.f10859a, V.b.f3670m, c0127p, 48);
            iH2 = C0103d.H(c0127p);
            InterfaceC0124n0 interfaceC0124n0Y6 = c0127p.y();
            q qVarD6 = V.a.d(c0127p, qVarC2);
            c0810iA2 = C0811j.a();
            c0127p.Z();
            if (c0127p.B()) {
                c0127p.m(c0810iA2);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.c(), c0127p, e0VarB2);
            C0103d.V(C0811j.e(), c0127p, interfaceC0124n0Y6);
            c0809hB2 = C0811j.b();
            if (c0127p.B()) {
                p046m0.a.h(iH2, c0127p, iH2, c0809hB2);
            } else {
                p046m0.a.h(iH2, c0127p, iH2, c0809hB2);
            }
            C0103d.V(C0811j.d(), c0127p, qVarD6);
            if (l.a(str, "minimal")) {
                c0127p.V(433793348);
                if (z3) {
                    f12 = 14;
                } else {
                    f12 = 20;
                }
                q qVarX4 = androidx.compose.foundation.layout.a.x(nVar3, f12);
                if (z3) {
                    f13 = 6;
                } else {
                    f13 = 9;
                }
                q qVarR2 = androidx.compose.foundation.layout.a.r(qVarX4, 0.0f, f13, 0.0f, 0.0f, 13);
                H hE5 = AbstractC0790n.e(iVar, false);
                iH4 = C0103d.H(c0127p);
                InterfaceC0124n0 interfaceC0124n0Y7 = c0127p.y();
                q qVarD7 = V.a.d(c0127p, qVarR2);
                c0810iA4 = C0811j.a();
                c0127p.Z();
                if (c0127p.B()) {
                    c0127p.m(c0810iA4);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.c(), c0127p, hE5);
                C0103d.V(C0811j.e(), c0127p, interfaceC0124n0Y7);
                c0809hB4 = C0811j.b();
                if (c0127p.B()) {
                    p046m0.a.h(iH4, c0127p, iH4, c0809hB4);
                } else {
                    p046m0.a.h(iH4, c0127p, iH4, c0809hB4);
                }
                C0103d.V(C0811j.d(), c0127p, qVarD7);
                if (i11 != 0) {
                    f14 = 7;
                } else {
                    f14 = 5;
                }
                q qVarN4 = G2.a.n(androidx.compose.foundation.layout.a.t(nVar3, f14), p086x.e.b());
                if (i11 != 0) {
                    jC = aVar2.a();
                } else {
                    jC = C0518u.c(0.65f, aVar2.d());
                }
                AbstractC0790n.a(androidx.compose.foundation.a.b(qVarN4, jC, AbstractC0514p.f7286a), c0127p, 0);
                c0127p.s();
                c0127p.t();
                nVar = nVar3;
                aVar3 = aVar2;
                i9 = i11;
            } else if (l.a(str, "classic")) {
                c0127p.V(434324843);
                String strL1 = o.L0(2, String.valueOf(i4 + 1));
                J jD2 = bVar2.d();
                if (z3) {
                    jL = p3.l.M(8);
                } else {
                    jL = p3.l.L(9.5d);
                }
                J jB3 = J.b(jD2, 0L, jL, null, null, null, p3.l.L(0.4d), 0L, null, null, 16777085);
                if (i11 != 0) {
                    jA = aVar2.a();
                } else {
                    jA = aVar2.f5176e;
                }
                long j7 = jA;
                if (z3) {
                    f10 = 20;
                } else {
                    f10 = 28;
                }
                q qVarX5 = androidx.compose.foundation.layout.a.x(nVar3, f10);
                if (z3) {
                    f11 = 5;
                } else {
                    f11 = 9;
                }
                i9 = i11;
                nVar = nVar3;
                aVar3 = aVar2;
                M.b(strL1, androidx.compose.foundation.layout.a.r(qVarX5, 0.0f, f11, 0.0f, 0.0f, 13), j7, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, jB3, c0127p, 0, 0, 65528);
                c0127p.t();
            } else {
                nVar = nVar3;
                aVar3 = aVar2;
                i9 = i11;
                c0127p.V(434790897);
                if (i9 == 0) {
                    if (z3) {
                        c0127p.V(435359251);
                        AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 13));
                        c0127p.t();
                    } else {
                        c0127p.V(435433248);
                        c0127p.t();
                    }
                } else if (z3) {
                    c0127p.V(435359251);
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 13));
                    c0127p.t();
                } else {
                    c0127p.V(435433248);
                    c0127p.t();
                }
                c0127p.t();
            }
            q qVarG2 = g0.f10851b.g(1.0f, true);
            H hE6 = AbstractC0790n.e(iVar, false);
            iH3 = C0103d.H(c0127p);
            InterfaceC0124n0 interfaceC0124n0Y8 = c0127p.y();
            q qVarD8 = V.a.d(c0127p, qVarG2);
            c0810iA3 = C0811j.a();
            c0127p.Z();
            if (c0127p.B()) {
                c0127p.m(c0810iA3);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.c(), c0127p, hE6);
            C0103d.V(C0811j.e(), c0127p, interfaceC0124n0Y8);
            c0809hB3 = C0811j.b();
            if (c0127p.B()) {
                p046m0.a.h(iH3, c0127p, iH3, c0809hB3);
            } else {
                p046m0.a.h(iH3, c0127p, iH3, c0809hB3);
            }
            C0103d.V(C0811j.d(), c0127p, qVarD8);
            if (i9 == 0) {
                if (l.a(str, obj3)) {
                    c0127p.V(-82663841);
                    M.b(lyricCue.getText(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(j5, ((C0518u) x0A3.getValue()).f7301a, 0L, null, null, null, 0L, 0L, null, null, 16777214), c0127p, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
                    c0127p.t();
                } else {
                    c0127p.V(-82663841);
                    M.b(lyricCue.getText(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(j5, ((C0518u) x0A3.getValue()).f7301a, 0L, null, null, null, 0L, 0L, null, null, 16777214), c0127p, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
                    c0127p.t();
                }
            } else if (l.a(str, obj3)) {
                c0127p.V(-82663841);
                M.b(lyricCue.getText(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(j5, ((C0518u) x0A3.getValue()).f7301a, 0L, null, null, null, 0L, 0L, null, null, 16777214), c0127p, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
                c0127p.t();
            } else {
                c0127p.V(-82663841);
                M.b(lyricCue.getText(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(j5, ((C0518u) x0A3.getValue()).f7301a, 0L, null, null, null, 0L, 0L, null, null, 16777214), c0127p, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
                c0127p.t();
            }
            c0127p.s();
            c0127p.s();
            c0127p.s();
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f(new D2.e() { // from class: V1.H1
                @Override // D2.e
                public final Object invoke(Object obj4, Object obj5) {
                    ((Integer) obj5).intValue();
                    p000a.a.G(lyricCue, i4, i5, d4, str, z3, z4, aVar, (C0127p) obj4, C0103d.Z(i6 | 1));
                    return p064q2.y.f10150a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x022d  */
    /* JADX WARN: Code duplicated, block: B:106:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:109:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:111:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:114:0x031c  */
    /* JADX WARN: Code duplicated, block: B:116:0x0324  */
    /* JADX WARN: Code duplicated, block: B:121:0x0342  */
    /* JADX WARN: Code duplicated, block: B:127:0x036d  */
    /* JADX WARN: Code duplicated, block: B:131:0x038e  */
    /* JADX WARN: Code duplicated, block: B:87:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:88:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:96:0x020e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0212  */
    public static final void H(j4 j4Var, S2 s3, C0127p c0127p, int i4) {
        int i5;
        String strLyricStyleLabel;
        Track track;
        int i6;
        int i7;
        boolean zI;
        Object objL;
        int i8;
        int i9;
        boolean zI2;
        Object objL2;
        boolean zI3;
        Object objL3;
        l.e("state", j4Var);
        l.e("vm", s3);
        c0127p.X(-1026033444);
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
        } else {
            Track track2 = (Track) j4Var.f4700e.get(j4Var.E);
            if (track2 == null) {
                C0133s0 c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new C0237g(j4Var, s3, i4, 7);
                    return;
                }
                return;
            }
            W1.a aVar = (W1.a) c0127p.l(c.f5208c);
            b bVar = (b) c0127p.l(c.f5209d);
            Settings settings = j4Var.f4697b;
            String lyricStyle = settings.getLyricStyle();
            C0210a2 c0210a2 = j4Var.f4693T;
            LyricsDoc lyricsDoc = c0210a2.f4455c;
            LyricsDoc lyricsDoc2 = (lyricsDoc == null || !l.a(lyricsDoc.getTrackId(), track2.getId())) ? null : lyricsDoc;
            String id = track2.getId();
            String str = c0210a2.f4453a;
            boolean z3 = !l.a(str, id) || c0210a2.f4454b;
            String str2 = l.a(str, track2.getId()) ? c0210a2.f4456d : null;
            InterfaceC0102c0 interfaceC0102c0X = C0103d.x(s3.f4230p, c0127p);
            String id2 = track2.getId();
            Boolean boolValueOf = Boolean.valueOf(j4Var.f4710o);
            c0127p.V(274111040);
            boolean zI4 = c0127p.i(j4Var) | c0127p.i(s3) | c0127p.i(track2);
            Object objL4 = c0127p.L();
            Object obj = C0119l.f2024a;
            if (zI4 || objL4 == obj) {
                objL4 = new M1(j4Var, s3, track2, null);
                c0127p.f0(objL4);
            }
            c0127p.q(false);
            C0103d.h(id2, boolValueOf, (D2.e) objL4, c0127p);
            if (l.a(lyricsDoc2 != null ? lyricsDoc2.getStatus() : null, "synced")) {
                strLyricStyleLabel = j.i(lyricsDoc2.getHasWordSync() ? "word-synced · " : "synced · ", LyricsKt.lyricStyleLabel(lyricStyle));
            } else {
                if (l.a(lyricsDoc2 != null ? lyricsDoc2.getStatus() : null, "plain")) {
                    strLyricStyleLabel = "plain text";
                } else {
                    strLyricStyleLabel = "instrumental";
                    if (!l.a(lyricsDoc2 != null ? lyricsDoc2.getStatus() : null, "instrumental")) {
                        strLyricStyleLabel = LyricsKt.lyricStyleLabel(lyricStyle);
                    }
                }
            }
            String str3 = strLyricStyleLabel;
            n nVar = n.f3688a;
            q qVarH = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
            C0779c c0779c = AbstractC0785i.f10861c;
            g gVar = V.b.f3673p;
            C0798w c0798wA = AbstractC0796u.a(c0779c, gVar, c0127p, 0);
            int i10 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            q qVarD = V.a.d(c0127p, qVarH);
            InterfaceC0812k.f11355c.getClass();
            D2.a aVar2 = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(aVar2);
            } else {
                c0127p.i0();
            }
            C0809h c0809h = C0811j.f11351f;
            C0103d.V(c0809h, c0127p, c0798wA);
            C0809h c0809h2 = C0811j.f11350e;
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N);
            C0809h c0809h3 = C0811j.f11352g;
            if (c0127p.f2058O) {
                track = track2;
            } else {
                track = track2;
                if (!l.a(c0127p.L(), Integer.valueOf(i10))) {
                }
                C0809h c0809h4 = C0811j.f11349d;
                C0103d.V(c0809h4, c0127p, qVarD);
                q qVarH2 = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
                e0 e0VarB = d0.b(AbstractC0785i.f10864f, V.b.f3671n, c0127p, 54);
                i6 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                q qVarD2 = V.a.d(c0127p, qVarH2);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(aVar2);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h, c0127p, e0VarB);
                C0103d.V(c0809h2, c0127p, interfaceC0124n0N2);
                if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i6))) {
                    p046m0.a.h(i6, c0127p, i6, c0809h3);
                }
                C0103d.V(c0809h4, c0127p, qVarD2);
                q qVarG = g0.f10851b.g(1.0f, true);
                C0798w c0798wA2 = AbstractC0796u.a(c0779c, gVar, c0127p, 0);
                i7 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
                q qVarD3 = V.a.d(c0127p, qVarG);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(aVar2);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h, c0127p, c0798wA2);
                C0103d.V(c0809h2, c0127p, interfaceC0124n0N3);
                if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i7))) {
                    p046m0.a.h(i7, c0127p, i7, c0809h3);
                }
                C0103d.V(c0809h4, c0127p, qVarD3);
                C0.i("Lyrics", null, null, c0127p, 6, 6);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 2));
                Track track3 = track;
                M.b(str3, null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, J.b(bVar.f5204k, 0L, p3.l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 0, 3120, 55290);
                c0127p.q(true);
                c0127p.V(1119040321);
                zI = c0127p.i(s3);
                objL = c0127p.L();
                if (zI || objL == obj) {
                    objL = new C0219c1(s3, 11);
                    c0127p.f0(objL);
                }
                c0127p.q(false);
                C0.t("Lyric screen", (D2.a) objL, null, android.support.v4.media.session.b.O(), null, false, c0127p, 6, 52);
                c0127p.q(true);
                q qVarE = j.e(nVar, 6, c0127p, nVar, 1.0f);
                if (C0.w(c0127p)) {
                    i8 = 150;
                } else {
                    i8 = 170;
                }
                q qVarJ = androidx.compose.foundation.layout.a.j(qVarE, i8);
                H hE = AbstractC0790n.e(V.b.f3661d, false);
                i9 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N4 = c0127p.n();
                q qVarD4 = V.a.d(c0127p, qVarJ);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(aVar2);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h, c0127p, hE);
                C0103d.V(c0809h2, c0127p, interfaceC0124n0N4);
                if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i9))) {
                    p046m0.a.h(i9, c0127p, i9, c0809h3);
                }
                C0103d.V(c0809h4, c0127p, qVarD4);
                double d4 = ((X2) interfaceC0102c0X.getValue()).f4372a;
                boolean reducedMotion = settings.getReducedMotion();
                c0127p.V(1119056703);
                zI2 = c0127p.i(s3);
                objL2 = c0127p.L();
                if (zI2 || objL2 == obj) {
                    objL2 = new V1.A(s3, 2);
                    c0127p.f0(objL2);
                }
                D2.c cVar = (D2.c) objL2;
                c0127p.q(false);
                c0127p.V(1119058146);
                zI3 = c0127p.i(s3);
                objL3 = c0127p.L();
                if (zI3 || objL3 == obj) {
                    objL3 = new C0219c1(s3, 12);
                    c0127p.f0(objL3);
                }
                c0127p.q(false);
                O(track3, lyricsDoc2, z3, str2, lyricStyle, d4, reducedMotion, cVar, (D2.a) objL3, "compact", androidx.compose.foundation.layout.a.f5764c, c0127p, (LyricsDoc.$stable << 3) | 805306368, 6);
                c0127p.q(true);
                c0127p.q(true);
            }
            p046m0.a.h(i10, c0127p, i10, c0809h3);
            C0809h c0809h5 = C0811j.f11349d;
            C0103d.V(c0809h5, c0127p, qVarD);
            q qVarH3 = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
            e0 e0VarB2 = d0.b(AbstractC0785i.f10864f, V.b.f3671n, c0127p, 54);
            i6 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N5 = c0127p.n();
            q qVarD5 = V.a.d(c0127p, qVarH3);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(aVar2);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h, c0127p, e0VarB2);
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N5);
            if (c0127p.f2058O) {
                p046m0.a.h(i6, c0127p, i6, c0809h3);
            } else {
                p046m0.a.h(i6, c0127p, i6, c0809h3);
            }
            C0103d.V(c0809h5, c0127p, qVarD5);
            q qVarG2 = g0.f10851b.g(1.0f, true);
            C0798w c0798wA3 = AbstractC0796u.a(c0779c, gVar, c0127p, 0);
            i7 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N6 = c0127p.n();
            q qVarD6 = V.a.d(c0127p, qVarG2);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(aVar2);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h, c0127p, c0798wA3);
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N6);
            if (c0127p.f2058O) {
                p046m0.a.h(i7, c0127p, i7, c0809h3);
            } else {
                p046m0.a.h(i7, c0127p, i7, c0809h3);
            }
            C0103d.V(c0809h5, c0127p, qVarD6);
            C0.i("Lyrics", null, null, c0127p, 6, 6);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 2));
            Track track4 = track;
            M.b(str3, null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, J.b(bVar.f5204k, 0L, p3.l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 0, 3120, 55290);
            c0127p.q(true);
            c0127p.V(1119040321);
            zI = c0127p.i(s3);
            objL = c0127p.L();
            if (zI) {
                objL = new C0219c1(s3, 11);
                c0127p.f0(objL);
            } else {
                objL = new C0219c1(s3, 11);
                c0127p.f0(objL);
            }
            c0127p.q(false);
            C0.t("Lyric screen", (D2.a) objL, null, android.support.v4.media.session.b.O(), null, false, c0127p, 6, 52);
            c0127p.q(true);
            q qVarE2 = j.e(nVar, 6, c0127p, nVar, 1.0f);
            if (C0.w(c0127p)) {
                i8 = 150;
            } else {
                i8 = 170;
            }
            q qVarJ2 = androidx.compose.foundation.layout.a.j(qVarE2, i8);
            H hE2 = AbstractC0790n.e(V.b.f3661d, false);
            i9 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N7 = c0127p.n();
            q qVarD7 = V.a.d(c0127p, qVarJ2);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(aVar2);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h, c0127p, hE2);
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N7);
            if (c0127p.f2058O) {
                p046m0.a.h(i9, c0127p, i9, c0809h3);
            } else {
                p046m0.a.h(i9, c0127p, i9, c0809h3);
            }
            C0103d.V(c0809h5, c0127p, qVarD7);
            double d5 = ((X2) interfaceC0102c0X.getValue()).f4372a;
            boolean reducedMotion2 = settings.getReducedMotion();
            c0127p.V(1119056703);
            zI2 = c0127p.i(s3);
            objL2 = c0127p.L();
            if (zI2) {
                objL2 = new V1.A(s3, 2);
                c0127p.f0(objL2);
            } else {
                objL2 = new V1.A(s3, 2);
                c0127p.f0(objL2);
            }
            D2.c cVar2 = (D2.c) objL2;
            c0127p.q(false);
            c0127p.V(1119058146);
            zI3 = c0127p.i(s3);
            objL3 = c0127p.L();
            if (zI3) {
                objL3 = new C0219c1(s3, 12);
                c0127p.f0(objL3);
            } else {
                objL3 = new C0219c1(s3, 12);
                c0127p.f0(objL3);
            }
            c0127p.q(false);
            O(track4, lyricsDoc2, z3, str2, lyricStyle, d5, reducedMotion2, cVar2, (D2.a) objL3, "compact", androidx.compose.foundation.layout.a.f5764c, c0127p, (LyricsDoc.$stable << 3) | 805306368, 6);
            c0127p.q(true);
            c0127p.q(true);
        }
        C0133s0 c0133s0U2 = c0127p.u();
        if (c0133s0U2 != null) {
            c0133s0U2.f2101d = new C0237g(j4Var, s3, i4, 8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x027c  */
    /* JADX WARN: Code duplicated, block: B:111:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:113:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:116:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:117:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:122:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:125:0x0318  */
    /* JADX WARN: Code duplicated, block: B:126:0x031c  */
    /* JADX WARN: Code duplicated, block: B:131:0x0337  */
    /* JADX WARN: Code duplicated, block: B:135:0x0359  */
    /* JADX WARN: Code duplicated, block: B:138:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:140:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:145:0x0409  */
    /* JADX WARN: Code duplicated, block: B:150:0x04be  */
    /* JADX WARN: Code duplicated, block: B:151:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:154:0x0534  */
    /* JADX WARN: Code duplicated, block: B:156:0x0587  */
    /* JADX WARN: Code duplicated, block: B:159:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:161:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:163:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:168:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:173:0x0621  */
    /* JADX WARN: Code duplicated, block: B:174:0x0625  */
    /* JADX WARN: Code duplicated, block: B:179:0x0640  */
    /* JADX WARN: Code duplicated, block: B:182:0x068d  */
    /* JADX WARN: Code duplicated, block: B:184:0x0691  */
    /* JADX WARN: Code duplicated, block: B:186:0x06d6  */
    /* JADX WARN: Code duplicated, block: B:188:0x0706  */
    /* JADX WARN: Code duplicated, block: B:189:0x070a  */
    /* JADX WARN: Code duplicated, block: B:194:0x0725  */
    /* JADX WARN: Code duplicated, block: B:200:0x077c  */
    /* JADX WARN: Code duplicated, block: B:75:0x0189  */
    public static final void I(j4 j4Var, S2 s3, C0127p c0127p, int i4) {
        int i5;
        LyricsDoc lyricsDoc;
        String strConcat;
        String str;
        Track track;
        C0809h c0809h;
        boolean zG;
        boolean z3;
        Object obj;
        float f4;
        C0779c c0779c;
        g gVar;
        int i6;
        int i7;
        boolean zI;
        Object obj2;
        Track track2;
        int i8;
        C0809h c0809h2;
        int i9;
        Object objL;
        InterfaceC0102c0 interfaceC0102c0;
        Object obj3;
        C0809h c0809h3;
        InterfaceC0102c0 interfaceC0102c1;
        int i10;
        int i11;
        final int i12;
        float f5;
        C0127p c0127p2;
        int i13;
        boolean zI2;
        Object objL2;
        boolean z4;
        int i14;
        C0809h c0809h4;
        int i15;
        boolean zI3;
        Object objL3;
        Object obj4;
        int i16 = 9;
        int i17 = 1;
        l.e("state", j4Var);
        l.e("vm", s3);
        c0127p.X(1234938208);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(j4Var) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.i(s3) ? 32 : 16;
        }
        int i18 = i5;
        if ((i18 & 19) == 18 && c0127p.C()) {
            c0127p.Q();
        } else {
            Track track3 = (Track) j4Var.f4700e.get(j4Var.E);
            W1.a aVar = (W1.a) c0127p.l(c.f5208c);
            b bVar = (b) c0127p.l(c.f5209d);
            boolean z5 = ((Configuration) c0127p.l(AndroidCompositionLocals_androidKt.f5870a)).screenWidthDp >= 980;
            String lyricStyle = j4Var.f4697b.getLyricStyle();
            final p081v0.W w3 = (p081v0.W) c0127p.l(AbstractC0871f0.f11916p);
            C0210a2 c0210a2 = j4Var.f4693T;
            if (track3 != null) {
                LyricsDoc lyricsDoc2 = c0210a2.f4455c;
                if (lyricsDoc2 == null || !l.a(lyricsDoc2.getTrackId(), track3.getId())) {
                    lyricsDoc2 = null;
                }
                lyricsDoc = lyricsDoc2;
            } else {
                lyricsDoc = null;
            }
            boolean z6 = track3 != null && (!l.a(c0210a2.f4453a, track3.getId()) || c0210a2.f4454b);
            String str2 = (track3 == null || !l.a(c0210a2.f4453a, track3.getId())) ? null : c0210a2.f4456d;
            C0103d.x(s3.f4230p, c0127p);
            c0127p.V(-222897994);
            Object objL4 = c0127p.L();
            W w4 = C0119l.f2024a;
            Object obj5 = objL4;
            if (objL4 == w4) {
                C0116j0 c0116j0N = C0103d.N(Boolean.FALSE, W.f1975i);
                c0127p.f0(c0116j0N);
                obj5 = c0116j0N;
            }
            InterfaceC0102c0 interfaceC0102c2 = (InterfaceC0102c0) obj5;
            c0127p.q(false);
            c0127p.V(-222896292);
            boolean zI4 = c0127p.i(s3);
            Object objL5 = c0127p.L();
            Object obj6 = objL5;
            if (zI4 || objL5 == w4) {
                V1.B b4 = new V1.B(s3, interfaceC0102c2, i17);
                c0127p.f0(b4);
                obj6 = b4;
            }
            c0127p.q(false);
            p3.l.c(false, (D2.a) obj6, c0127p, 0, 1);
            c0127p.V(-222893777);
            if (track3 == null) {
                p064q2.y yVar = p064q2.y.f10150a;
                c0127p.V(-222892248);
                boolean zI5 = c0127p.i(s3);
                Object objL6 = c0127p.L();
                Object obj7 = objL6;
                if (zI5 || objL6 == w4) {
                    N1 n4 = new N1(s3, null);
                    c0127p.f0(n4);
                    obj7 = n4;
                }
                c0127p.q(false);
                C0103d.g((D2.e) obj7, c0127p, yVar);
                c0127p.q(false);
                C0133s0 c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new C0237g(j4Var, s3, i4, i16);
                    return;
                }
                return;
            }
            c0127p.q(false);
            Palette palette = track3.getPalette();
            String artistLineDisplay = track3.getArtistLineDisplay();
            o.G0(track3.getAlbumTitle());
            String attributionName = lyricsDoc != null ? lyricsDoc.getAttributionName() : null;
            String attributionUrl = lyricsDoc != null ? lyricsDoc.getAttributionUrl() : null;
            if (lyricsDoc != null) {
                if (l.a(lyricsDoc.getSource(), "lrclib")) {
                    strConcat = (attributionName == null || o.G0(attributionName)) ? "Lyrics via LRCLIB" : "Lyrics via ".concat(attributionName);
                } else if (l.a(lyricsDoc.getStatus(), "plain")) {
                    strConcat = "Plain lyrics";
                } else {
                    str = "Lyric library";
                }
                str = strConcat;
            } else {
                str = "Lyric library";
            }
            String id = track3.getId();
            c0127p.V(-222874066);
            boolean zI6 = c0127p.i(s3) | c0127p.i(track3);
            Object objL7 = c0127p.L();
            Object obj8 = objL7;
            if (zI6 || objL7 == w4) {
                O1 o4 = new O1(s3, track3, null);
                c0127p.f0(o4);
                obj8 = o4;
            }
            c0127p.q(false);
            C0103d.g((D2.e) obj8, c0127p, id);
            n nVar = n.f3688a;
            C cR = E.r(p067r2.m.u(new C0518u(aVar.f5184m), new C0518u(aVar.f5185n)), 0.0f, 14);
            FillElement fillElement = androidx.compose.foundation.layout.a.f5764c;
            q qVarA = androidx.compose.foundation.a.a(fillElement, cR);
            H hE = AbstractC0790n.e(V.b.f3661d, false);
            int i19 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            q qVarD = V.a.d(c0127p, qVarA);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0809h c0809h5 = C0811j.f11351f;
            C0103d.V(c0809h5, c0127p, hE);
            C0809h c0809h6 = C0811j.f11350e;
            C0103d.V(c0809h6, c0127p, interfaceC0124n0N);
            C0809h c0809h7 = C0811j.f11352g;
            if (c0127p.f2058O) {
                track = track3;
            } else {
                track = track3;
                if (!l.a(c0127p.L(), Integer.valueOf(i19))) {
                }
                c0809h = C0811j.f11349d;
                C0103d.V(c0809h, c0127p, qVarD);
                c0127p.V(903840056);
                zG = c0127p.g(palette);
                Object objL8 = c0127p.L();
                if (!zG || objL8 == w4) {
                    z3 = false;
                    I1 i1 = new I1(palette, false ? 1 : 0);
                    c0127p.f0(i1);
                    obj = i1;
                } else {
                    z3 = false;
                    obj = objL8;
                }
                c0127p.q(z3);
                f.a(fillElement, (D2.c) obj, c0127p, 6);
                WeakHashMap weakHashMap = m0.f10883u;
                m0 m0VarF = g0.f(c0127p);
                p073t0.g gVar2 = o0.f10914a;
                q qVarB = V.a.b(fillElement, new f0(3, m0VarF.f10890g));
                if (z5) {
                    f4 = 26;
                } else {
                    f4 = 12;
                }
                q qVarO = androidx.compose.foundation.layout.a.o(qVarB, f4, 6);
                c0779c = AbstractC0785i.f10861c;
                gVar = V.b.f3673p;
                C0798w c0798wA = AbstractC0796u.a(c0779c, gVar, c0127p, 0);
                i6 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                q qVarD2 = V.a.d(c0127p, qVarO);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h5, c0127p, c0798wA);
                C0103d.V(c0809h6, c0127p, interfaceC0124n0N2);
                if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i6))) {
                    p046m0.a.h(i6, c0127p, i6, c0809h7);
                }
                C0103d.V(c0809h, c0127p, qVarD2);
                q qVarH = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
                e0 e0VarB = d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p, 48);
                i7 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
                q qVarD3 = V.a.d(c0127p, qVarH);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h5, c0127p, e0VarB);
                C0103d.V(c0809h6, c0127p, interfaceC0124n0N3);
                if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i7))) {
                    p046m0.a.h(i7, c0127p, i7, c0809h7);
                }
                C0103d.V(c0809h, c0127p, qVarD3);
                C0621f c0621fF = p3.l.F();
                float f6 = 42;
                float f7 = 24;
                c0127p.V(1114840645);
                zI = c0127p.i(s3);
                Object objL9 = c0127p.L();
                obj2 = objL9;
                if (zI || objL9 == w4) {
                    C0219c1 c0219c1 = new C0219c1(s3, 13);
                    c0127p.f0(c0219c1);
                    obj2 = c0219c1;
                }
                c0127p.q(false);
                track2 = track;
                C0.k(c0621fF, (D2.a) obj2, null, "Close lyrics", false, false, f6, f7, null, false, c0127p, 14158848, 820);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 12));
                q qVarG = g0.f10851b.g(1.0f, true);
                C0798w c0798wA2 = AbstractC0796u.a(c0779c, gVar, c0127p, 0);
                i8 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N4 = c0127p.n();
                q qVarD4 = V.a.d(c0127p, qVarG);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h5, c0127p, c0798wA2);
                C0103d.V(c0809h6, c0127p, interfaceC0124n0N4);
                if (c0127p.f2058O && l.a(c0127p.L(), Integer.valueOf(i8))) {
                    c0809h2 = c0809h7;
                } else {
                    c0809h2 = c0809h7;
                    p046m0.a.h(i8, c0127p, i8, c0809h2);
                }
                C0103d.V(c0809h, c0127p, qVarD4);
                C0.i("Lyrics", null, null, c0127p, 6, 6);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 2));
                M.b(track2.getTitle() + " · " + artistLineDisplay, null, aVar.f5174c, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, J.b(bVar.f5204k, 0L, 0L, y.f1773i, null, null, 0L, 0L, null, null, 16777211), c0127p, 0, 3120, 55290);
                c0127p.q(true);
                i9 = 8;
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 8));
                String str3 = "Style · " + LyricsKt.lyricStyleLabel(lyricStyle);
                c0127p.V(1114865485);
                objL = c0127p.L();
                if (objL == w4) {
                    interfaceC0102c0 = interfaceC0102c2;
                    C0267m c0267m = new C0267m(interfaceC0102c0, i9);
                    c0127p.f0(c0267m);
                    obj3 = c0267m;
                } else {
                    interfaceC0102c0 = interfaceC0102c2;
                    obj3 = objL;
                }
                c0127p.q(false);
                c0809h3 = c0809h2;
                interfaceC0102c1 = interfaceC0102c0;
                C0.j(str3, (D2.a) obj3, null, G2.a.x(), null, false, J(interfaceC0102c0), false, false, true, c0127p, 805306416, 436);
                c0127p.q(true);
                c0127p.V(-1411925787);
                if (((Boolean) interfaceC0102c1.getValue()).booleanValue()) {
                    i11 = 10;
                    float f8 = 16;
                    i10 = 18;
                    C0.l(androidx.compose.foundation.layout.a.y(j.e(nVar, 10, c0127p, nVar, 1.0f), 760).c(new HorizontalAlignElement()), 28, new Z(f8, f8, f8, f8), 18, 0.0f, R.f.b(-1634695368, new O0(aVar, bVar, interfaceC0102c1, lyricStyle, s3), c0127p), c0127p, 200112, 16);
                } else {
                    i10 = 18;
                    i11 = 10;
                }
                i12 = 0;
                c0127p.q(false);
                f5 = i11;
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f5));
                if (z5) {
                    c0127p.V(-818243780);
                    e0 e0VarB2 = d0.b(AbstractC0785i.h(i10), V.b.f3670m, c0127p, 6);
                    i14 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N5 = c0127p.n();
                    q qVarD5 = V.a.d(c0127p, fillElement);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h5, c0127p, e0VarB2);
                    C0103d.V(c0809h6, c0127p, interfaceC0124n0N5);
                    if (c0127p.f2058O && l.a(c0127p.L(), Integer.valueOf(i14))) {
                        c0809h4 = c0809h3;
                    } else {
                        c0809h4 = c0809h3;
                        p046m0.a.h(i14, c0127p, i14, c0809h4);
                    }
                    C0103d.V(r18, c0127p, qVarD5);
                    q qVarF = androidx.compose.foundation.layout.a.f(androidx.compose.foundation.layout.a.x(nVar, 330), 1.0f);
                    C0798w c0798wA3 = AbstractC0796u.a(c0779c, gVar, c0127p, 0);
                    i15 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N6 = c0127p.n();
                    q qVarD6 = V.a.d(c0127p, qVarF);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h5, c0127p, c0798wA3);
                    C0103d.V(c0809h6, c0127p, interfaceC0124n0N6);
                    if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i15))) {
                        p046m0.a.h(i15, c0127p, i15, c0809h4);
                    }
                    C0103d.V(c0809h, c0127p, qVarD6);
                    int i20 = LyricsDoc.$stable << 3;
                    int i21 = i18 << 9;
                    K(track2, lyricsDoc, lyricStyle, j4Var, s3, false, c0127p, 196608 | i20 | (i21 & 7168) | (57344 & i21));
                    c0127p.q(true);
                    boolean zBooleanValue = ((Boolean) interfaceC0102c1.getValue()).booleanValue();
                    q qVarF2 = androidx.compose.foundation.layout.a.f(g0.f10851b.g(1.0f, true), 1.0f);
                    c0127p.V(1114944879);
                    zI3 = c0127p.i(w3);
                    objL3 = c0127p.L();
                    if (zI3) {
                        D2.c cVar = new D2.c() { // from class: V1.J1
                            @Override // D2.c
                            public final Object invoke(Object obj9) {
                                switch (i12) {
                                    case 0:
                                        p081v0.W w5 = w3;
                                        String str4 = (String) obj9;
                                        E2.l.e("url", str4);
                                        try {
                                            w5.a(str4);
                                        } catch (Throwable th) {
                                            p064q2.a.b(th);
                                        }
                                        break;
                                    default:
                                        p081v0.W w6 = w3;
                                        String str5 = (String) obj9;
                                        E2.l.e("url", str5);
                                        try {
                                            w6.a(str5);
                                        } catch (Throwable th2) {
                                            p064q2.a.b(th2);
                                        }
                                        break;
                                }
                                return p064q2.y.f10150a;
                            }
                        };
                        c0127p.f0(cVar);
                        obj4 = cVar;
                    } else {
                        obj4 = objL3;
                        if (objL3 == w4) {
                            D2.c cVar2 = new D2.c() { // from class: V1.J1
                                @Override // D2.c
                                public final Object invoke(Object obj9) {
                                    switch (i12) {
                                        case 0:
                                            p081v0.W w5 = w3;
                                            String str4 = (String) obj9;
                                            E2.l.e("url", str4);
                                            try {
                                                w5.a(str4);
                                            } catch (Throwable th) {
                                                p064q2.a.b(th);
                                            }
                                            break;
                                        default:
                                            p081v0.W w6 = w3;
                                            String str5 = (String) obj9;
                                            E2.l.e("url", str5);
                                            try {
                                                w6.a(str5);
                                            } catch (Throwable th2) {
                                                p064q2.a.b(th2);
                                            }
                                            break;
                                    }
                                    return p064q2.y.f10150a;
                                }
                            };
                            c0127p.f0(cVar2);
                            obj4 = cVar2;
                        }
                    }
                    c0127p.q(false);
                    int i22 = i18 << 21;
                    c0127p2 = c0127p;
                    M(track2, lyricsDoc, z6, str2, lyricStyle, str, attributionUrl, j4Var, s3, zBooleanValue, qVarF2, (D2.c) obj4, c0127p, (i22 & 29360128) | i20 | (i22 & 234881024), 0);
                    c0127p2.q(true);
                    c0127p2.q(false);
                    z4 = true;
                } else {
                    c0127p2 = c0127p;
                    c0127p2.V(-817681316);
                    C0798w c0798wA4 = AbstractC0796u.a(c0779c, gVar, c0127p2, 0);
                    i13 = c0127p2.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N7 = c0127p.n();
                    q qVarD7 = V.a.d(c0127p2, fillElement);
                    c0127p.Z();
                    if (c0127p2.f2058O) {
                        c0127p2.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h5, c0127p2, c0798wA4);
                    C0103d.V(c0809h6, c0127p2, interfaceC0124n0N7);
                    if (c0127p2.f2058O || !l.a(c0127p.L(), Integer.valueOf(i13))) {
                        p046m0.a.h(i13, c0127p2, i13, c0809h3);
                    }
                    C0103d.V(c0809h, c0127p2, qVarD7);
                    int i23 = LyricsDoc.$stable << 3;
                    int i24 = i18 << 9;
                    K(track2, lyricsDoc, lyricStyle, j4Var, s3, true, c0127p, i23 | 196608 | (i24 & 7168) | (i24 & 57344));
                    AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar, f5));
                    boolean zBooleanValue2 = ((Boolean) interfaceC0102c1.getValue()).booleanValue();
                    q qVarA2 = C0799x.a(androidx.compose.foundation.layout.a.h(nVar, 1.0f));
                    c0127p2.V(1114960047);
                    zI2 = c0127p2.i(w3);
                    objL2 = c0127p.L();
                    if (zI2 || objL2 == w4) {
                        final int i25 = 1;
                        objL2 = new D2.c() { // from class: V1.J1
                            @Override // D2.c
                            public final Object invoke(Object obj9) {
                                switch (i25) {
                                    case 0:
                                        p081v0.W w5 = w3;
                                        String str4 = (String) obj9;
                                        E2.l.e("url", str4);
                                        try {
                                            w5.a(str4);
                                        } catch (Throwable th) {
                                            p064q2.a.b(th);
                                        }
                                        break;
                                    default:
                                        p081v0.W w6 = w3;
                                        String str5 = (String) obj9;
                                        E2.l.e("url", str5);
                                        try {
                                            w6.a(str5);
                                        } catch (Throwable th2) {
                                            p064q2.a.b(th2);
                                        }
                                        break;
                                }
                                return p064q2.y.f10150a;
                            }
                        };
                        c0127p2.f0(objL2);
                    }
                    c0127p2.q(false);
                    int i26 = i18 << 21;
                    M(track2, lyricsDoc, z6, str2, lyricStyle, str, attributionUrl, j4Var, s3, zBooleanValue2, qVarA2, (D2.c) objL2, c0127p, (i26 & 29360128) | i23 | (i26 & 234881024), 0);
                    z4 = true;
                    c0127p2.q(true);
                    c0127p2.q(false);
                }
                c0127p2.q(z4);
                c0127p2.q(z4);
            }
            p046m0.a.h(i19, c0127p, i19, c0809h7);
            c0809h = C0811j.f11349d;
            C0103d.V(c0809h, c0127p, qVarD);
            c0127p.V(903840056);
            zG = c0127p.g(palette);
            Object objL10 = c0127p.L();
            if (zG) {
                z3 = false;
                I1 i27 = new I1(palette, false ? 1 : 0);
                c0127p.f0(i27);
                obj = i27;
            } else {
                z3 = false;
                I1 i28 = new I1(palette, false ? 1 : 0);
                c0127p.f0(i28);
                obj = i28;
            }
            c0127p.q(z3);
            f.a(fillElement, (D2.c) obj, c0127p, 6);
            WeakHashMap weakHashMap2 = m0.f10883u;
            m0 m0VarF2 = g0.f(c0127p);
            p073t0.g gVar3 = o0.f10914a;
            q qVarB2 = V.a.b(fillElement, new f0(3, m0VarF2.f10890g));
            if (z5) {
                f4 = 26;
            } else {
                f4 = 12;
            }
            q qVarO2 = androidx.compose.foundation.layout.a.o(qVarB2, f4, 6);
            c0779c = AbstractC0785i.f10861c;
            gVar = V.b.f3673p;
            C0798w c0798wA5 = AbstractC0796u.a(c0779c, gVar, c0127p, 0);
            i6 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N8 = c0127p.n();
            q qVarD8 = V.a.d(c0127p, qVarO2);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h5, c0127p, c0798wA5);
            C0103d.V(c0809h6, c0127p, interfaceC0124n0N8);
            if (c0127p.f2058O) {
                p046m0.a.h(i6, c0127p, i6, c0809h7);
            } else {
                p046m0.a.h(i6, c0127p, i6, c0809h7);
            }
            C0103d.V(c0809h, c0127p, qVarD8);
            q qVarH2 = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
            e0 e0VarB3 = d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p, 48);
            i7 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N9 = c0127p.n();
            q qVarD9 = V.a.d(c0127p, qVarH2);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h5, c0127p, e0VarB3);
            C0103d.V(c0809h6, c0127p, interfaceC0124n0N9);
            if (c0127p.f2058O) {
                p046m0.a.h(i7, c0127p, i7, c0809h7);
            } else {
                p046m0.a.h(i7, c0127p, i7, c0809h7);
            }
            C0103d.V(c0809h, c0127p, qVarD9);
            C0621f c0621fF2 = p3.l.F();
            float f9 = 42;
            float f10 = 24;
            c0127p.V(1114840645);
            zI = c0127p.i(s3);
            Object objL11 = c0127p.L();
            obj2 = objL11;
            if (zI) {
                C0219c1 c0219c2 = new C0219c1(s3, 13);
                c0127p.f0(c0219c2);
                obj2 = c0219c2;
            } else {
                C0219c1 c0219c3 = new C0219c1(s3, 13);
                c0127p.f0(c0219c3);
                obj2 = c0219c3;
            }
            c0127p.q(false);
            track2 = track;
            C0.k(c0621fF2, (D2.a) obj2, null, "Close lyrics", false, false, f9, f10, null, false, c0127p, 14158848, 820);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 12));
            q qVarG2 = g0.f10851b.g(1.0f, true);
            C0798w c0798wA6 = AbstractC0796u.a(c0779c, gVar, c0127p, 0);
            i8 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N10 = c0127p.n();
            q qVarD10 = V.a.d(c0127p, qVarG2);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h5, c0127p, c0798wA6);
            C0103d.V(c0809h6, c0127p, interfaceC0124n0N10);
            if (c0127p.f2058O) {
                c0809h2 = c0809h7;
                p046m0.a.h(i8, c0127p, i8, c0809h2);
            } else {
                c0809h2 = c0809h7;
                p046m0.a.h(i8, c0127p, i8, c0809h2);
            }
            C0103d.V(c0809h, c0127p, qVarD10);
            C0.i("Lyrics", null, null, c0127p, 6, 6);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 2));
            M.b(track2.getTitle() + " · " + artistLineDisplay, null, aVar.f5174c, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, J.b(bVar.f5204k, 0L, 0L, y.f1773i, null, null, 0L, 0L, null, null, 16777211), c0127p, 0, 3120, 55290);
            c0127p.q(true);
            i9 = 8;
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 8));
            String str4 = "Style · " + LyricsKt.lyricStyleLabel(lyricStyle);
            c0127p.V(1114865485);
            objL = c0127p.L();
            if (objL == w4) {
                interfaceC0102c0 = interfaceC0102c2;
                C0267m c0267m2 = new C0267m(interfaceC0102c0, i9);
                c0127p.f0(c0267m2);
                obj3 = c0267m2;
            } else {
                interfaceC0102c0 = interfaceC0102c2;
                obj3 = objL;
            }
            c0127p.q(false);
            c0809h3 = c0809h2;
            interfaceC0102c1 = interfaceC0102c0;
            C0.j(str4, (D2.a) obj3, null, G2.a.x(), null, false, J(interfaceC0102c0), false, false, true, c0127p, 805306416, 436);
            c0127p.q(true);
            c0127p.V(-1411925787);
            if (((Boolean) interfaceC0102c1.getValue()).booleanValue()) {
                i11 = 10;
                float f11 = 16;
                i10 = 18;
                C0.l(androidx.compose.foundation.layout.a.y(j.e(nVar, 10, c0127p, nVar, 1.0f), 760).c(new HorizontalAlignElement()), 28, new Z(f11, f11, f11, f11), 18, 0.0f, R.f.b(-1634695368, new O0(aVar, bVar, interfaceC0102c1, lyricStyle, s3), c0127p), c0127p, 200112, 16);
            } else {
                i10 = 18;
                i11 = 10;
            }
            i12 = 0;
            c0127p.q(false);
            f5 = i11;
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f5));
            if (z5) {
                c0127p.V(-818243780);
                e0 e0VarB4 = d0.b(AbstractC0785i.h(i10), V.b.f3670m, c0127p, 6);
                i14 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N11 = c0127p.n();
                q qVarD11 = V.a.d(c0127p, fillElement);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h5, c0127p, e0VarB4);
                C0103d.V(c0809h6, c0127p, interfaceC0124n0N11);
                if (c0127p.f2058O) {
                    c0809h4 = c0809h3;
                    p046m0.a.h(i14, c0127p, i14, c0809h4);
                } else {
                    c0809h4 = c0809h3;
                    p046m0.a.h(i14, c0127p, i14, c0809h4);
                }
                C0103d.V(r18, c0127p, qVarD11);
                q qVarF3 = androidx.compose.foundation.layout.a.f(androidx.compose.foundation.layout.a.x(nVar, 330), 1.0f);
                C0798w c0798wA7 = AbstractC0796u.a(c0779c, gVar, c0127p, 0);
                i15 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N12 = c0127p.n();
                q qVarD12 = V.a.d(c0127p, qVarF3);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h5, c0127p, c0798wA7);
                C0103d.V(c0809h6, c0127p, interfaceC0124n0N12);
                if (c0127p.f2058O) {
                    p046m0.a.h(i15, c0127p, i15, c0809h4);
                } else {
                    p046m0.a.h(i15, c0127p, i15, c0809h4);
                }
                C0103d.V(c0809h, c0127p, qVarD12);
                int i29 = LyricsDoc.$stable << 3;
                int i210 = i18 << 9;
                K(track2, lyricsDoc, lyricStyle, j4Var, s3, false, c0127p, 196608 | i29 | (i210 & 7168) | (57344 & i210));
                c0127p.q(true);
                boolean zBooleanValue3 = ((Boolean) interfaceC0102c1.getValue()).booleanValue();
                q qVarF4 = androidx.compose.foundation.layout.a.f(g0.f10851b.g(1.0f, true), 1.0f);
                c0127p.V(1114944879);
                zI3 = c0127p.i(w3);
                objL3 = c0127p.L();
                if (zI3) {
                    obj4 = objL3;
                    if (objL3 == w4) {
                        D2.c cVar3 = new D2.c() { // from class: V1.J1
                            @Override // D2.c
                            public final Object invoke(Object obj9) {
                                switch (i12) {
                                    case 0:
                                        p081v0.W w5 = w3;
                                        String str5 = (String) obj9;
                                        E2.l.e("url", str5);
                                        try {
                                            w5.a(str5);
                                        } catch (Throwable th) {
                                            p064q2.a.b(th);
                                        }
                                        break;
                                    default:
                                        p081v0.W w6 = w3;
                                        String str6 = (String) obj9;
                                        E2.l.e("url", str6);
                                        try {
                                            w6.a(str6);
                                        } catch (Throwable th2) {
                                            p064q2.a.b(th2);
                                        }
                                        break;
                                }
                                return p064q2.y.f10150a;
                            }
                        };
                        c0127p.f0(cVar3);
                        obj4 = cVar3;
                    }
                } else {
                    D2.c cVar4 = new D2.c() { // from class: V1.J1
                        @Override // D2.c
                        public final Object invoke(Object obj9) {
                            switch (i12) {
                                case 0:
                                    p081v0.W w5 = w3;
                                    String str5 = (String) obj9;
                                    E2.l.e("url", str5);
                                    try {
                                        w5.a(str5);
                                    } catch (Throwable th) {
                                        p064q2.a.b(th);
                                    }
                                    break;
                                default:
                                    p081v0.W w6 = w3;
                                    String str6 = (String) obj9;
                                    E2.l.e("url", str6);
                                    try {
                                        w6.a(str6);
                                    } catch (Throwable th2) {
                                        p064q2.a.b(th2);
                                    }
                                    break;
                            }
                            return p064q2.y.f10150a;
                        }
                    };
                    c0127p.f0(cVar4);
                    obj4 = cVar4;
                }
                c0127p.q(false);
                int i211 = i18 << 21;
                c0127p2 = c0127p;
                M(track2, lyricsDoc, z6, str2, lyricStyle, str, attributionUrl, j4Var, s3, zBooleanValue3, qVarF4, (D2.c) obj4, c0127p, (i211 & 29360128) | i29 | (i211 & 234881024), 0);
                c0127p2.q(true);
                c0127p2.q(false);
                z4 = true;
            } else {
                c0127p2 = c0127p;
                c0127p2.V(-817681316);
                C0798w c0798wA8 = AbstractC0796u.a(c0779c, gVar, c0127p2, 0);
                i13 = c0127p2.f2059P;
                InterfaceC0124n0 interfaceC0124n0N13 = c0127p.n();
                q qVarD13 = V.a.d(c0127p2, fillElement);
                c0127p.Z();
                if (c0127p2.f2058O) {
                    c0127p2.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h5, c0127p2, c0798wA8);
                C0103d.V(c0809h6, c0127p2, interfaceC0124n0N13);
                if (c0127p2.f2058O) {
                    p046m0.a.h(i13, c0127p2, i13, c0809h3);
                } else {
                    p046m0.a.h(i13, c0127p2, i13, c0809h3);
                }
                C0103d.V(c0809h, c0127p2, qVarD13);
                int i212 = LyricsDoc.$stable << 3;
                int i213 = i18 << 9;
                K(track2, lyricsDoc, lyricStyle, j4Var, s3, true, c0127p, i212 | 196608 | (i213 & 7168) | (i213 & 57344));
                AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar, f5));
                boolean zBooleanValue4 = ((Boolean) interfaceC0102c1.getValue()).booleanValue();
                q qVarA3 = C0799x.a(androidx.compose.foundation.layout.a.h(nVar, 1.0f));
                c0127p2.V(1114960047);
                zI2 = c0127p2.i(w3);
                objL2 = c0127p.L();
                if (zI2) {
                    final int i214 = 1;
                    objL2 = new D2.c() { // from class: V1.J1
                        @Override // D2.c
                        public final Object invoke(Object obj9) {
                            switch (i214) {
                                case 0:
                                    p081v0.W w5 = w3;
                                    String str5 = (String) obj9;
                                    E2.l.e("url", str5);
                                    try {
                                        w5.a(str5);
                                    } catch (Throwable th) {
                                        p064q2.a.b(th);
                                    }
                                    break;
                                default:
                                    p081v0.W w6 = w3;
                                    String str6 = (String) obj9;
                                    E2.l.e("url", str6);
                                    try {
                                        w6.a(str6);
                                    } catch (Throwable th2) {
                                        p064q2.a.b(th2);
                                    }
                                    break;
                            }
                            return p064q2.y.f10150a;
                        }
                    };
                    c0127p2.f0(objL2);
                } else {
                    final int i215 = 1;
                    objL2 = new D2.c() { // from class: V1.J1
                        @Override // D2.c
                        public final Object invoke(Object obj9) {
                            switch (i215) {
                                case 0:
                                    p081v0.W w5 = w3;
                                    String str5 = (String) obj9;
                                    E2.l.e("url", str5);
                                    try {
                                        w5.a(str5);
                                    } catch (Throwable th) {
                                        p064q2.a.b(th);
                                    }
                                    break;
                                default:
                                    p081v0.W w6 = w3;
                                    String str6 = (String) obj9;
                                    E2.l.e("url", str6);
                                    try {
                                        w6.a(str6);
                                    } catch (Throwable th2) {
                                        p064q2.a.b(th2);
                                    }
                                    break;
                            }
                            return p064q2.y.f10150a;
                        }
                    };
                    c0127p2.f0(objL2);
                }
                c0127p2.q(false);
                int i216 = i18 << 21;
                M(track2, lyricsDoc, z6, str2, lyricStyle, str, attributionUrl, j4Var, s3, zBooleanValue4, qVarA3, (D2.c) objL2, c0127p, (i216 & 29360128) | i212 | (i216 & 234881024), 0);
                z4 = true;
                c0127p2.q(true);
                c0127p2.q(false);
            }
            c0127p2.q(z4);
            c0127p2.q(z4);
        }
        C0133s0 c0133s0U2 = c0127p.u();
        if (c0133s0U2 != null) {
            c0133s0U2.f2101d = new C0237g(j4Var, s3, i4, 10);
        }
    }

    public static final boolean J(InterfaceC0102c0 interfaceC0102c0) {
        return ((Boolean) interfaceC0102c0.getValue()).booleanValue();
    }

    public static final void K(Track track, LyricsDoc lyricsDoc, String str, j4 j4Var, S2 s3, boolean z3, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(-1213202813);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(track) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= (i4 & 64) == 0 ? c0127p.g(lyricsDoc) : c0127p.i(lyricsDoc) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.g(str) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= c0127p.i(j4Var) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= c0127p.i(s3) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i5 |= c0127p.h(z3) ? 131072 : androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((i5 & 74899) == 74898 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.a aVar = (W1.a) c0127p.l(c.f5208c);
            b bVar = (b) c0127p.l(c.f5209d);
            String albumTitle = track.getAlbumTitle();
            if (o.G0(albumTitle)) {
                albumTitle = "Single";
            }
            String str2 = albumTitle;
            String str3 = j4Var.f4689P;
            q qVarH = androidx.compose.foundation.layout.a.h(n.f3688a, 1.0f);
            float f4 = z3 ? 26 : 34;
            float f5 = z3 ? 13 : 20;
            C0.l(qVarH, f4, new Z(f5, f5, f5, f5), 12, 0.0f, R.f.b(1542649108, new R1(z3, str3, j4Var, s3, track, str2, bVar, aVar, lyricsDoc, str), c0127p), c0127p, 199686, 16);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new L1(track, lyricsDoc, str, j4Var, s3, z3, i4);
        }
    }

    public static final void L(boolean z3, q qVar, C0127p c0127p, int i4) {
        int i5;
        n nVar;
        boolean z4;
        int i6;
        c0127p.X(-213175182);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.h(z3) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.g(qVar) ? 32 : 16;
        }
        if ((i5 & 19) == 18 && c0127p.C()) {
            c0127p.Q();
            i6 = 1;
        } else {
            W1.a aVar = (W1.a) c0127p.l(c.f5208c);
            p053o.E eD = AbstractC0644e.d(AbstractC0644e.k("lyricsSkeleton", c0127p), 0.35f, 0.9f, AbstractC0644e.j(AbstractC0644e.m(850, 0, AbstractC0663y.f9427a, 2), 2), "pulse", c0127p, 29112);
            List listU = p067r2.m.u(Float.valueOf(0.62f), Float.valueOf(0.84f), Float.valueOf(0.48f), Float.valueOf(0.74f), Float.valueOf(0.56f), Float.valueOf(0.8f), Float.valueOf(0.42f));
            q qVarO = androidx.compose.foundation.layout.a.o(qVar.c(androidx.compose.foundation.layout.a.f5764c), z3 ? 10 : 22, z3 ? 10 : 26);
            g0 g0Var = AbstractC0785i.f10859a;
            C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.h(z3 ? 10 : 16), V.b.f3673p, c0127p, 0);
            int i7 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            q qVarD = V.a.d(c0127p, qVarO);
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
            if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i7))) {
                p046m0.a.h(i7, c0127p, i7, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD);
            c0127p.V(-1879028808);
            if (z3) {
                listU = p067r2.l.U(listU, 4);
            }
            Iterator it = listU.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                nVar = n.f3688a;
                if (!zHasNext) {
                    break;
                } else {
                    AbstractC0790n.a(androidx.compose.foundation.a.b(G2.a.n(androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.a.h(nVar, ((Number) it.next()).floatValue()), z3 ? 12 : 18), p086x.e.f12236a), C0518u.c((((Number) eD.f9167f.getValue()).floatValue() * 0.22f) + 0.12f, aVar.f5175d), AbstractC0514p.f7286a), c0127p, 0);
                }
            }
            c0127p.q(false);
            c0127p.V(-1879019303);
            if (z3) {
                z4 = false;
            } else {
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 4));
                M.b("Finding lyrics on LRCLIB…", null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((b) c0127p.l(c.f5209d)).f5204k, c0127p, 6, 0, 65530);
                z4 = false;
            }
            c0127p.q(z4);
            i6 = 1;
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0306u(z3, qVar, i4, i6);
        }
    }

    public static final void M(final Track track, final LyricsDoc lyricsDoc, final boolean z3, final String str, final String str2, final String str3, final String str4, final j4 j4Var, final S2 s3, final boolean z4, final q qVar, final D2.c cVar, C0127p c0127p, final int i4, final int i5) {
        int i6;
        int i7;
        c0127p.X(384391075);
        if ((i4 & 6) == 0) {
            i6 = (c0127p.i(track) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= (i4 & 64) == 0 ? c0127p.g(lyricsDoc) : c0127p.i(lyricsDoc) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i6 |= c0127p.h(z3) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= c0127p.g(str) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i6 |= c0127p.g(str2) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i6 |= c0127p.g(str3) ? 131072 : androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i4) == 0) {
            i6 |= c0127p.g(str4) ? ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((12582912 & i4) == 0) {
            i6 |= c0127p.i(j4Var) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i6 |= c0127p.i(s3) ? androidx.media3.common.C.BUFFER_FLAG_NOT_DEPENDED_ON : 33554432;
        }
        if ((i5 & 6) == 0) {
            i7 = i5 | (c0127p.g(qVar) ? 4 : 2);
        } else {
            i7 = i5;
        }
        if ((i5 & 48) == 0) {
            i7 |= c0127p.i(cVar) ? 32 : 16;
        }
        int i8 = i7;
        if ((i6 & 38347923) == 38347922 && (i8 & 19) == 18 && c0127p.C()) {
            c0127p.Q();
        } else {
            float f4 = 0;
            C0.l(qVar, 34, new Z(f4, f4, f4, f4), 14, 0.0f, R.f.b(1460578292, new T1(str4, cVar, (b) c0127p.l(c.f5209d), (W1.a) c0127p.l(c.f5208c), str3, str2, track, lyricsDoc, z3, str, j4Var, s3, C0103d.x(s3.f4230p, c0127p)), c0127p), c0127p, (i8 & 14) | 200112, 16);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new D2.e() { // from class: V1.K1
                @Override // D2.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = C0103d.Z(i4 | 1);
                    int iZ2 = C0103d.Z(i5);
                    Track track2 = track;
                    V.q qVar2 = qVar;
                    D2.c cVar2 = cVar;
                    p000a.a.M(track2, lyricsDoc, z3, str, str2, str3, str4, j4Var, s3, z4, qVar2, cVar2, (C0127p) obj, iZ, iZ2);
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    public static final void N(C0621f c0621f, String str, String str2, String str3, D2.a aVar, boolean z3, q qVar, C0127p c0127p, int i4) {
        int i5;
        int i6;
        float f4;
        J j4;
        long jM;
        w wVar;
        O0.e eVar;
        long j5;
        y yVar;
        s sVar;
        AbstractC0095l abstractC0095l;
        long j6;
        long j7;
        int i7;
        c0127p.X(956340464);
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
            i5 |= c0127p.g(str3) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= c0127p.i(aVar) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i5 |= c0127p.h(z3) ? 131072 : androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i4) == 0) {
            i5 |= c0127p.g(qVar) ? ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        int i8 = i5;
        if ((i8 & 599187) == 599186 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.a aVar2 = (W1.a) c0127p.l(c.f5208c);
            b bVar = (b) c0127p.l(c.f5209d);
            q qVarC = qVar.c(androidx.compose.foundation.layout.a.f5764c);
            i iVar = V.b.f3665h;
            H hE = AbstractC0790n.e(iVar, false);
            int i9 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            q qVarD = V.a.d(c0127p, qVarC);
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
            if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i9))) {
                p046m0.a.h(i9, c0127p, i9, c0809h3);
            }
            C0809h c0809h4 = C0811j.f11349d;
            C0103d.V(c0809h4, c0127p, qVarD);
            n nVar = n.f3688a;
            q qVarO = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.layout.a.h(nVar, 1.0f), z3 ? 8 : 24, z3 ? 6 : 16);
            C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3674q, c0127p, 48);
            int i10 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
            q qVarD2 = V.a.d(c0127p, qVarO);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h, c0127p, c0798wA);
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N2);
            if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i10))) {
                p046m0.a.h(i10, c0127p, i10, c0809h3);
            }
            C0103d.V(c0809h4, c0127p, qVarD2);
            q qVarB = androidx.compose.foundation.a.b(G2.a.n(androidx.compose.foundation.layout.a.t(nVar, z3 ? 34 : 52), p086x.e.f12236a), aVar2.f5181j, AbstractC0514p.f7286a);
            H hE2 = AbstractC0790n.e(iVar, false);
            int i11 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
            q qVarD3 = V.a.d(c0127p, qVarB);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h, c0127p, hE2);
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N3);
            if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i11))) {
                p046m0.a.h(i11, c0127p, i11, c0809h3);
            }
            C0103d.V(c0809h4, c0127p, qVarD3);
            AbstractC0078n.a(c0621f, null, androidx.compose.foundation.layout.a.t(nVar, z3 ? 17 : 24), aVar2.f5179h, c0127p, (i8 & 14) | 48);
            c0127p.q(true);
            if (z3) {
                i6 = 6;
                f4 = 6;
            } else {
                i6 = 6;
                f4 = 12;
            }
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f4));
            if (z3) {
                j4 = bVar.f5203j;
                yVar = y.f1774j;
                wVar = null;
                eVar = null;
                j5 = 0;
                jM = 0;
                sVar = null;
                abstractC0095l = null;
                j6 = 0;
                j7 = 0;
                i7 = 16777211;
            } else {
                j4 = bVar.f5202i;
                jM = p3.l.M(20);
                wVar = null;
                eVar = null;
                j5 = 0;
                yVar = null;
                sVar = null;
                abstractC0095l = null;
                j6 = 0;
                j7 = 0;
                i7 = 16777213;
            }
            int i12 = i6;
            M.b(str, null, aVar2.f5173b, 0L, null, null, null, 0L, null, new O0.g(3), 0L, 0, false, 0, 0, null, J.b(j4, j5, jM, yVar, sVar, abstractC0095l, j6, j7, wVar, eVar, i7), c0127p, (i8 >> 3) & 14, 0, 65018);
            float f5 = 4;
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f5));
            M.b(str2, androidx.compose.foundation.layout.a.y(nVar, 420), aVar2.f5174c, 0L, null, null, null, 0L, null, new O0.g(3), 0L, 2, false, z3 ? 3 : i12, 0, null, z3 ? J.b(bVar.f5204k, 0L, p3.l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213) : bVar.f5203j, c0127p, ((i8 >> 6) & 14) | 48, 48, 54776);
            c0127p.V(1542459921);
            if (str3 != null && aVar != null) {
                if (!z3) {
                    f5 = 12;
                }
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f5));
                C0621f c0621fB = p3.l.f10047l;
                if (c0621fB == null) {
                    C0620e c0620e = new C0620e("Rounded.Refresh", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i13 = G.f8411a;
                    S s3 = new S(C0518u.f7293b);
                    z zVarD = j.d(17.65f, 6.35f);
                    zVarD.h(-1.63f, -1.63f, -3.94f, -2.57f, -6.48f, -2.31f);
                    zVarD.h(-3.67f, 0.37f, -6.69f, 3.35f, -7.1f, 7.02f);
                    zVarD.g(3.52f, 15.91f, 7.27f, 20.0f, 12.0f, 20.0f);
                    zVarD.h(3.19f, 0.0f, 5.93f, -1.87f, 7.21f, -4.56f);
                    zVarD.h(0.32f, -0.67f, -0.16f, -1.44f, -0.9f, -1.44f);
                    zVarD.h(-0.37f, 0.0f, -0.72f, 0.2f, -0.88f, 0.53f);
                    zVarD.h(-1.13f, 2.43f, -3.84f, 3.97f, -6.8f, 3.31f);
                    zVarD.h(-2.22f, -0.49f, -4.01f, -2.3f, -4.48f, -4.52f);
                    zVarD.g(5.31f, 9.44f, 8.26f, 6.0f, 12.0f, 6.0f);
                    zVarD.h(1.66f, 0.0f, 3.14f, 0.69f, 4.22f, 1.78f);
                    zVarD.l(-1.51f, 1.51f);
                    zVarD.h(-0.63f, 0.63f, -0.19f, 1.71f, 0.7f, 1.71f);
                    zVarD.i(19.0f);
                    zVarD.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                    zVarD.q(6.41f);
                    zVarD.h(0.0f, -0.89f, -1.08f, -1.34f, -1.71f, -0.71f);
                    zVarD.l(-0.64f, 0.65f);
                    zVarD.f();
                    C0620e.a(c0620e, zVarD.f883d, s3);
                    c0621fB = c0620e.b();
                    p3.l.f10047l = c0621fB;
                }
                C0.t(str3, aVar, null, c0621fB, null, false, c0127p, (i8 >> 9) & 126, 52);
            }
            r8.q(false);
            r8.q(r6);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new I0(c0621f, str, str2, str3, aVar, z3, qVar, i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0277  */
    /* JADX WARN: Code duplicated, block: B:128:? A[RETURN, SYNTHETIC] */
    public static final void O(final Track track, final LyricsDoc lyricsDoc, final boolean z3, final String str, final String str2, final double d4, final boolean z4, final D2.c cVar, final D2.a aVar, final String str3, final q qVar, C0127p c0127p, final int i4, final int i5) {
        int i6;
        int i7;
        String strK;
        C0133s0 c0133s0U;
        l.e(TtmlNode.TAG_STYLE, str2);
        l.e("onSeek", cVar);
        c0127p.X(1461855896);
        if ((i4 & 6) == 0) {
            i6 = (c0127p.i(track) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= (i4 & 64) == 0 ? c0127p.g(lyricsDoc) : c0127p.i(lyricsDoc) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i6 |= c0127p.h(z3) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= c0127p.g(str) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i6 |= c0127p.g(str2) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i6 |= c0127p.c(d4) ? 131072 : androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i4) == 0) {
            i6 |= c0127p.h(z4) ? ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((i4 & 12582912) == 0) {
            i6 |= c0127p.i(cVar) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i6 |= c0127p.i(aVar) ? androidx.media3.common.C.BUFFER_FLAG_NOT_DEPENDED_ON : 33554432;
        }
        if ((i4 & 805306368) == 0) {
            i6 |= c0127p.g(str3) ? androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE : 268435456;
        }
        if ((i5 & 6) == 0) {
            i7 = i5 | (c0127p.g(qVar) ? 4 : 2);
        } else {
            i7 = i5;
        }
        if ((i6 & 306783379) != 306783378 || (i7 & 3) != 2 || !c0127p.C()) {
            boolean zA = l.a(str3, "compact");
            if (z3 || (lyricsDoc == null && str == null)) {
                c0127p.V(453659246);
                L(zA, qVar, c0127p, (i7 << 3) & 112);
                c0127p.q(false);
            } else if (str != null) {
                c0127p.V(453661378);
                N(p3.l.G(), "Lyrics couldn’t be loaded", str, "Try again", aVar, zA, qVar, c0127p, ((i6 >> 12) & 57344) | ((i6 >> 3) & 896) | 3120 | ((i7 << 18) & 3670016));
                c0127p.q(false);
            } else if (lyricsDoc == null || l.a(lyricsDoc.getStatus(), "not_found")) {
                c0127p.V(453672024);
                C0621f c0621fG = p3.l.G();
                if (lyricsDoc == null || (strK = lyricsDoc.getMessage()) == null) {
                    strK = j.k("We couldn’t find a match for “", track.getTitle(), "” in the lyrics library.");
                }
                N(c0621fG, "No lyrics for this track yet", strK, "Check again", aVar, zA, qVar, c0127p, ((i6 >> 12) & 57344) | 3120 | ((i7 << 18) & 3670016));
                c0127p.q(false);
            } else if (l.a(lyricsDoc.getStatus(), "instrumental")) {
                c0127p.V(453684890);
                N(G2.a.x(), "Instrumental", "This track has no words — let the music speak.", null, null, zA, qVar, c0127p, ((i7 << 18) & 3670016) | 28080);
                c0127p.q(false);
            } else if (l.a(lyricsDoc.getStatus(), "plain") || lyricsDoc.getLines().isEmpty()) {
                c0127p.V(453696080);
                Q(lyricsDoc, zA, qVar, c0127p, ((i6 >> 3) & 14) | LyricsDoc.$stable | ((i7 << 6) & 896));
                c0127p.q(false);
            } else {
                c0127p.V(453697806);
                List<LyricCue> lines = lyricsDoc.getLines();
                int i8 = (i6 & 14) | (LyricsDoc.$stable << 3) | (i6 & 112);
                int i9 = i6 >> 3;
                R(track, lyricsDoc, lines, str2, d4, z4, cVar, zA, qVar, c0127p, (i9 & 3670016) | i8 | (i9 & 7168) | (i9 & 57344) | (458752 & i9) | ((i7 << 24) & 234881024));
                c0127p.q(false);
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new D2.e() { // from class: V1.D1
                    @Override // D2.e
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iZ = C0103d.Z(i4 | 1);
                        int iZ2 = C0103d.Z(i5);
                        Track track2 = track;
                        String str4 = str3;
                        V.q qVar2 = qVar;
                        p000a.a.O(track2, lyricsDoc, z3, str, str2, d4, z4, cVar, aVar, str4, qVar2, (C0127p) obj, iZ, iZ2);
                        return p064q2.y.f10150a;
                    }
                };
            }
        }
        c0127p.Q();
        c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new D2.e() { // from class: V1.D1
                @Override // D2.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = C0103d.Z(i4 | 1);
                    int iZ2 = C0103d.Z(i5);
                    Track track2 = track;
                    String str4 = str3;
                    V.q qVar2 = qVar;
                    p000a.a.O(track2, lyricsDoc, z3, str, str2, d4, z4, cVar, aVar, str4, qVar2, (C0127p) obj, iZ, iZ2);
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    public static final long P(float f4, float f5) {
        return (((long) Float.floatToRawIntBits(f5)) & 4294967295L) | (Float.floatToRawIntBits(f4) << 32);
    }

    public static final void Q(LyricsDoc lyricsDoc, boolean z3, q qVar, C0127p c0127p, int i4) {
        int i5;
        n nVar;
        C0127p c0127p2;
        boolean z4;
        C0127p c0127p3 = c0127p;
        c0127p3.X(-520682343);
        int i6 = 2;
        if ((i4 & 6) == 0) {
            i5 = ((i4 & 8) == 0 ? c0127p3.g(lyricsDoc) : c0127p3.i(lyricsDoc) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p3.h(z3) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p3.g(qVar) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.a aVar = (W1.a) c0127p3.l(c.f5208c);
            b bVar = (b) c0127p3.l(c.f5209d);
            q qVarO = androidx.compose.foundation.layout.a.o(AbstractC0551d.r(qVar.c(androidx.compose.foundation.layout.a.f5764c), AbstractC0551d.o(c0127p)), z3 ? 8 : 22, z3 ? 4 : 14);
            boolean z5 = false;
            C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p3, 0);
            int i7 = c0127p3.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            q qVarD = V.a.d(c0127p3, qVarO);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p3.f2058O) {
                c0127p3.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p3, c0798wA);
            C0103d.V(C0811j.f11350e, c0127p3, interfaceC0124n0N);
            C0809h c0809h = C0811j.f11352g;
            if (c0127p3.f2058O || !l.a(c0127p.L(), Integer.valueOf(i7))) {
                p046m0.a.h(i7, c0127p3, i7, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p3, qVarD);
            c0127p3.V(-800689950);
            Iterator<T> it = lyricsDoc.getPlain().iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                nVar = n.f3688a;
                if (!zHasNext) {
                    break;
                }
                String str = (String) it.next();
                if (o.b1(str).toString().length() == 0 ? true : z5) {
                    c0127p3.V(1660872037);
                    AbstractC0778b.b(c0127p3, androidx.compose.foundation.layout.a.j(nVar, z3 ? 6 : 12));
                    c0127p3.q(z5);
                    c0127p2 = c0127p3;
                    z4 = z5;
                } else {
                    c0127p3.V(1660975391);
                    M.b(str, androidx.compose.foundation.layout.a.p(nVar, 0.0f, z3 ? i6 : 5, 1), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new J(aVar.f5173b, p3.l.M(z3 ? 17 : 26), y.f1772h, null, bVar.f5194a, 0L, 0, p3.l.M(z3 ? 23 : 34), 16646104), c0127p, 0, 0, 65532);
                    c0127p2 = c0127p;
                    z4 = false;
                    c0127p2.q(false);
                }
                z5 = z4;
                c0127p3 = c0127p2;
                i6 = i6;
                aVar = aVar;
                bVar = bVar;
            }
            C0127p c0127p4 = c0127p3;
            c0127p4.q(z5);
            AbstractC0778b.b(c0127p4, androidx.compose.foundation.layout.a.j(nVar, 8));
            M.b("Plain lyrics · not time-synced", null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5198e, 0L, p3.l.M(9), null, null, null, p3.l.M(1), 0L, null, null, 16777085), c0127p, 6, 0, 65530);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0253j0(lyricsDoc, z3, qVar, i4);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v47 ??, still in use, count: 1, list:
          (r0v47 ?? I:java.lang.Object) from 0x033d: INVOKE (r5v15 ?? I:J.p), (r0v47 ?? I:java.lang.Object) VIRTUAL call: J.p.f0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public static final void R(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v47 ??, still in use, count: 1, list:
          (r0v47 ?? I:java.lang.Object) from 0x033d: INVOKE (r5v15 ?? I:J.p), (r0v47 ?? I:java.lang.Object) VIRTUAL call: J.p.f0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r31v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    /* JADX DEBUG: Class process forced to load method for inline: r2.k.C(int, int, int, java.lang.Object[], java.lang.Object[]):void */
    public static final Object[] S(Object[] objArr, int i4, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        k.C(0, i4, 6, objArr, objArr2);
        k.y(i4 + 2, i4, objArr.length, objArr, objArr2);
        objArr2[i4] = obj;
        objArr2[i4 + 1] = obj2;
        return objArr2;
    }

    public static final Object[] T(Object[] objArr, int i4) {
        Object[] objArr2 = new Object[objArr.length - 2];
        k.C(0, i4, 6, objArr, objArr2);
        k.y(i4, i4 + 2, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public static final Object[] U(Object[] objArr, int i4) {
        Object[] objArr2 = new Object[objArr.length - 1];
        k.C(0, i4, 6, objArr, objArr2);
        k.y(i4, i4 + 1, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public static final ExtractedText V(J0.w wVar) {
        ExtractedText extractedText = new ExtractedText();
        String str = wVar.f2271a.f655a;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j4 = wVar.f2272b;
        extractedText.selectionStart = I.e(j4);
        extractedText.selectionEnd = I.d(j4);
        extractedText.flags = !o.w0(wVar.f2271a.f655a, '\n') ? 1 : 0;
        return extractedText;
    }

    public static final void W(int i4, int i5) {
        if (i4 < 0 || i4 >= i5) {
            throw new IndexOutOfBoundsException(p046m0.a.d(i4, i5, "index: ", ", size: "));
        }
    }

    public static void X(String str, long j4) {
        if (j4 >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " (" + j4 + ") must be >= 0");
    }

    public static final void Y(int i4, int i5) {
        if (i4 < 0 || i4 > i5) {
            throw new IndexOutOfBoundsException(p046m0.a.d(i4, i5, "index: ", ", size: "));
        }
    }

    public static final void Z(int i4, int i5, int i6) {
        if (i4 >= 0 && i5 <= i6) {
            if (i4 > i5) {
                throw new IllegalArgumentException(p046m0.a.d(i4, i5, "fromIndex: ", " > toIndex: "));
            }
            return;
        }
        throw new IndexOutOfBoundsException("fromIndex: " + i4 + ", toIndex: " + i5 + ", size: " + i6);
    }

    public static int a0(Context context, String str) {
        if (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        return new androidx.core.app.C(context).f5896b.areNotificationsEnabled() ? 0 : -1;
    }

    public static h3.m b0(h3.m mVar, h3.m mVar2) {
        z zVar = new z(2, false);
        int size = mVar.size();
        for (int i4 = 0; i4 < size; i4++) {
            String strG = mVar.g(i4);
            String strI = mVar.i(i4);
            if ((!"Warning".equalsIgnoreCase(strG) || !v.s0(strI, false, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) && ("Content-Length".equalsIgnoreCase(strG) || "Content-Encoding".equalsIgnoreCase(strG) || "Content-Type".equalsIgnoreCase(strG) || !r0(strG) || mVar2.a(strG) == null)) {
                zVar.c(strG, strI);
            }
        }
        int size2 = mVar2.size();
        for (int i5 = 0; i5 < size2; i5++) {
            String strG2 = mVar2.g(i5);
            if (!"Content-Length".equalsIgnoreCase(strG2) && !"Content-Encoding".equalsIgnoreCase(strG2) && !"Content-Type".equalsIgnoreCase(strG2) && r0(strG2)) {
                zVar.c(strG2, mVar2.i(i5));
            }
        }
        return zVar.e();
    }

    public static final long c0(FileInputStream fileInputStream, OutputStream outputStream, int i4) throws IOException {
        byte[] bArr = new byte[i4];
        int i5 = fileInputStream.read(bArr);
        long j4 = 0;
        while (i5 >= 0) {
            outputStream.write(bArr, 0, i5);
            j4 += (long) i5;
            i5 = fileInputStream.read(bArr);
        }
        return j4;
    }

    public static final C0096m d0(Context context) {
        return new C0096m(new C0085b(context, 0), new C0086c(Build.VERSION.SDK_INT >= 31 ? I0.z.f1777a.a(context) : 0));
    }

    public static boolean f0(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static final boolean g0(int i4, int i5) {
        return i4 == i5;
    }

    public static final int h0(int i4, List list) {
        byte b4;
        int size = list.size() - 1;
        int i5 = 0;
        while (i5 <= size) {
            int i6 = (i5 + size) >>> 1;
            D0.q qVar = (D0.q) list.get(i6);
            if (qVar.f693b > i4) {
                b4 = 1;
            } else {
                b4 = qVar.f694c <= i4 ? (byte) -1 : (byte) 0;
            }
            if (b4 < 0) {
                i5 = i6 + 1;
            } else {
                if (b4 <= 0) {
                    return i6;
                }
                size = i6 - 1;
            }
        }
        return -(i5 + 1);
    }

    public static final int i0(int i4, ArrayList arrayList) {
        byte b4;
        int size = arrayList.size() - 1;
        int i5 = 0;
        while (i5 <= size) {
            int i6 = (i5 + size) >>> 1;
            D0.q qVar = (D0.q) arrayList.get(i6);
            if (qVar.f695d > i4) {
                b4 = 1;
            } else {
                b4 = qVar.f696e <= i4 ? (byte) -1 : (byte) 0;
            }
            if (b4 < 0) {
                i5 = i6 + 1;
            } else {
                if (b4 <= 0) {
                    return i6;
                }
                size = i6 - 1;
            }
        }
        return -(i5 + 1);
    }

    public static final int j0(ArrayList arrayList, float f4) {
        byte b4;
        if (f4 <= 0.0f) {
            return 0;
        }
        if (f4 >= ((D0.q) p067r2.l.N(arrayList)).f698g) {
            return p067r2.m.t(arrayList);
        }
        int size = arrayList.size() - 1;
        int i4 = 0;
        while (i4 <= size) {
            int i5 = (i4 + size) >>> 1;
            D0.q qVar = (D0.q) arrayList.get(i5);
            if (qVar.f697f > f4) {
                b4 = 1;
            } else {
                b4 = qVar.f698g <= f4 ? (byte) -1 : (byte) 0;
            }
            if (b4 < 0) {
                i4 = i5 + 1;
            } else {
                if (b4 <= 0) {
                    return i5;
                }
                size = i5 - 1;
            }
        }
        return -(i4 + 1);
    }

    public static final void k0(ArrayList arrayList, long j4, D2.c cVar) {
        int size = arrayList.size();
        for (int iH0 = h0(I.e(j4), arrayList); iH0 < size; iH0++) {
            D0.q qVar = (D0.q) arrayList.get(iH0);
            if (qVar.f693b >= I.d(j4)) {
                return;
            }
            if (qVar.f693b != qVar.f694c) {
                cVar.invoke(qVar);
            }
        }
    }

    public static final C0621f l0() {
        C0621f c0621f = f5547g;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.List", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = G.f8411a;
        S s3 = new S(C0518u.f7293b);
        z zVarD = j.d(4.0f, 13.0f);
        zVarD.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        zVarD.o(-0.45f, -1.0f, -1.0f, -1.0f);
        zVarD.o(-1.0f, 0.45f, -1.0f, 1.0f);
        zVarD.o(0.45f, 1.0f, 1.0f, 1.0f);
        zVarD.f();
        zVarD.m(4.0f, 17.0f);
        zVarD.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        zVarD.o(-0.45f, -1.0f, -1.0f, -1.0f);
        zVarD.o(-1.0f, 0.45f, -1.0f, 1.0f);
        zVarD.o(0.45f, 1.0f, 1.0f, 1.0f);
        zVarD.f();
        zVarD.m(4.0f, 9.0f);
        zVarD.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        zVarD.o(-0.45f, -1.0f, -1.0f, -1.0f);
        zVarD.o(-1.0f, 0.45f, -1.0f, 1.0f);
        zVarD.o(0.45f, 1.0f, 1.0f, 1.0f);
        zVarD.f();
        zVarD.m(8.0f, 13.0f);
        zVarD.j(12.0f);
        zVarD.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        zVarD.o(-0.45f, -1.0f, -1.0f, -1.0f);
        zVarD.k(8.0f, 11.0f);
        zVarD.h(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        zVarD.o(0.45f, 1.0f, 1.0f, 1.0f);
        zVarD.f();
        zVarD.m(8.0f, 17.0f);
        zVarD.j(12.0f);
        zVarD.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        zVarD.o(-0.45f, -1.0f, -1.0f, -1.0f);
        zVarD.k(8.0f, 15.0f);
        zVarD.h(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        zVarD.o(0.45f, 1.0f, 1.0f, 1.0f);
        zVarD.f();
        zVarD.m(7.0f, 8.0f);
        zVarD.h(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        zVarD.j(12.0f);
        zVarD.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        zVarD.o(-0.45f, -1.0f, -1.0f, -1.0f);
        zVarD.k(8.0f, 7.0f);
        zVarD.h(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        zVarD.f();
        zVarD.m(4.0f, 13.0f);
        zVarD.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        zVarD.o(-0.45f, -1.0f, -1.0f, -1.0f);
        zVarD.o(-1.0f, 0.45f, -1.0f, 1.0f);
        zVarD.o(0.45f, 1.0f, 1.0f, 1.0f);
        zVarD.f();
        zVarD.m(4.0f, 17.0f);
        zVarD.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        zVarD.o(-0.45f, -1.0f, -1.0f, -1.0f);
        zVarD.o(-1.0f, 0.45f, -1.0f, 1.0f);
        zVarD.o(0.45f, 1.0f, 1.0f, 1.0f);
        zVarD.f();
        zVarD.m(4.0f, 9.0f);
        zVarD.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        zVarD.o(-0.45f, -1.0f, -1.0f, -1.0f);
        zVarD.o(-1.0f, 0.45f, -1.0f, 1.0f);
        zVarD.o(0.45f, 1.0f, 1.0f, 1.0f);
        zVarD.f();
        zVarD.m(8.0f, 13.0f);
        zVarD.j(12.0f);
        zVarD.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        zVarD.o(-0.45f, -1.0f, -1.0f, -1.0f);
        zVarD.k(8.0f, 11.0f);
        zVarD.h(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        zVarD.o(0.45f, 1.0f, 1.0f, 1.0f);
        zVarD.f();
        zVarD.m(8.0f, 17.0f);
        zVarD.j(12.0f);
        zVarD.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        zVarD.o(-0.45f, -1.0f, -1.0f, -1.0f);
        zVarD.k(8.0f, 15.0f);
        zVarD.h(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        zVarD.o(0.45f, 1.0f, 1.0f, 1.0f);
        zVarD.f();
        zVarD.m(7.0f, 8.0f);
        zVarD.h(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        zVarD.j(12.0f);
        zVarD.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        zVarD.o(-0.45f, -1.0f, -1.0f, -1.0f);
        zVarD.k(8.0f, 7.0f);
        zVarD.h(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        zVarD.f();
        C0620e.a(c0620e, zVarD.f883d, s3);
        C0621f c0621fB = c0620e.b();
        f5547g = c0621fB;
        return c0621fB;
    }

    public static final C0621f m0() {
        C0621f c0621f = f5548h;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.NorthEast", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = G.f8411a;
        S s3 = new S(C0518u.f7293b);
        z zVar = new z(3, false);
        zVar.m(9.0f, 6.0f);
        zVar.k(9.0f, 6.0f);
        zVar.h(0.0f, 0.56f, 0.45f, 1.0f, 1.0f, 1.0f);
        zVar.j(5.59f);
        zVar.k(4.7f, 17.89f);
        zVar.h(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        zVar.j(0.0f);
        zVar.h(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        zVar.k(17.0f, 8.41f);
        zVar.q(14.0f);
        zVar.h(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        zVar.i(18.0f);
        zVar.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        zVar.q(6.0f);
        zVar.h(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        zVar.i(10.0f);
        zVar.g(9.45f, 5.0f, 9.0f, 5.45f, 9.0f, 6.0f);
        zVar.f();
        C0620e.a(c0620e, zVar.f883d, s3);
        C0621f c0621fB = c0620e.b();
        f5548h = c0621fB;
        return c0621fB;
    }

    public static final C0621f n0() {
        C0621f c0621f = f5549i;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.PlayArrow", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = G.f8411a;
        S s3 = new S(C0518u.f7293b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new p031i0.n(8.0f, 6.82f));
        arrayList.add(new p031i0.z(10.36f));
        arrayList.add(new p031i0.s(0.0f, 0.79f, 0.87f, 1.27f, 1.54f, 0.84f));
        arrayList.add(new u(8.14f, -5.18f));
        arrayList.add(new p031i0.s(0.62f, -0.39f, 0.62f, -1.29f, 0.0f, -1.69f));
        arrayList.add(new p031i0.m(9.54f, 5.98f));
        arrayList.add(new p031i0.k(8.87f, 5.55f, 8.0f, 6.03f, 8.0f, 6.82f));
        arrayList.add(C0625j.f8520c);
        C0620e.a(c0620e, arrayList, s3);
        C0621f c0621fB = c0620e.b();
        f5549i = c0621fB;
        return c0621fB;
    }

    public static final O0.f o0(D0.G g4, int i4) {
        F f4 = g4.f615a;
        if (f4.f605a.f655a.length() != 0) {
            int iE = g4.e(i4);
            if ((i4 != 0 && iE == g4.e(i4 - 1)) || (i4 != f4.f605a.f655a.length() && iE == g4.e(i4 + 1))) {
                return g4.a(i4);
            }
        }
        return g4.i(i4);
    }

    public static final C p0(float f4) {
        float f5 = (f4 * 140.0f) % 900.0f;
        return new C(p067r2.m.u(new C0518u(AbstractC0514p.d(4294933081L)), new C0518u(AbstractC0514p.d(4294950763L)), new C0518u(AbstractC0514p.d(4284670162L)), new C0518u(AbstractC0514p.d(4286228479L)), new C0518u(AbstractC0514p.d(4292250879L)), new C0518u(AbstractC0514p.d(4294938552L)), new C0518u(AbstractC0514p.d(4294950763L))), null, P((-360.0f) - f5, 0.0f), P(660.0f - f5, 120.0f), 0);
    }

    public static final int q0(int i4, int i5) {
        return (i4 >> i5) & 31;
    }

    public static boolean r0(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    public static final boolean s0(long j4) {
        long j5 = (j4 & 9187343241974906880L) ^ 9187343241974906880L;
        return (((~j5) & (j5 - 4294967297L)) & (-9223372034707292160L)) == 0;
    }

    public static final boolean t0(long j4) {
        return (j4 & 9223372034707292159L) != 9205357640488583168L;
    }

    public static final boolean u0(long j4) {
        return (j4 & 9223372034707292159L) == 9205357640488583168L;
    }

    public static final void x0(Spannable spannable, long j4, int i4, int i5) {
        if (j4 != 16) {
            spannable.setSpan(new ForegroundColorSpan(AbstractC0514p.F(j4)), i4, i5, 33);
        }
    }

    public static final void y0(Spannable spannable, long j4, P0.b bVar, int i4, int i5) {
        long jB = m.b(j4);
        if (P0.n.a(jB, 4294967296L)) {
            spannable.setSpan(new AbsoluteSizeSpan(G2.a.H(bVar.c0(j4)), false), i4, i5, 33);
        } else if (P0.n.a(jB, 8589934592L)) {
            spannable.setSpan(new RelativeSizeSpan(m.c(j4)), i4, i5, 33);
        }
    }

    public static q z0(q qVar, float f4, d dVar, int i4) {
        boolean z3;
        if ((i4 & 4) != 0) {
            z3 = Float.compare(f4, (float) 0) > 0;
        } else {
            z3 = false;
        }
        long j4 = p009c0.A.f7193a;
        return (Float.compare(f4, (float) 0) > 0 || z3) ? qVar.c(new ShadowGraphicsLayerElement(f4, dVar, z3, j4, j4)) : qVar;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public float A() {
        e0();
        throw null;
    }

    @Override // c3.a
    public char B(Q q4, int i4) {
        l.e("descriptor", q4);
        return k();
    }

    @Override // c3.a
    public float C(SerialDescriptor serialDescriptor, int i4) {
        l.e("descriptor", serialDescriptor);
        return A();
    }

    @Override // F0.e
    public int D(int i4) {
        int iV0 = v0(i4);
        if (iV0 == -1 || v0(iV0) == -1) {
            return -1;
        }
        return iV0;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public double E() {
        e0();
        throw null;
    }

    @Override // F0.e
    public int F(int i4) {
        int iW0 = w0(i4);
        if (iW0 == -1 || w0(iW0) == -1) {
            return -1;
        }
        return iW0;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public c3.a a(SerialDescriptor serialDescriptor) {
        l.e("descriptor", serialDescriptor);
        return this;
    }

    @Override // c3.a
    public void b(SerialDescriptor serialDescriptor) {
        l.e("descriptor", serialDescriptor);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public abstract long d();

    @Override // c3.a
    public boolean e(SerialDescriptor serialDescriptor, int i4) {
        l.e("descriptor", serialDescriptor);
        return g();
    }

    public void e0() {
        throw new Z2.c(x.a(getClass()) + " can't retrieve untyped values");
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public Object f(KSerializer kSerializer) {
        l.e("deserializer", kSerializer);
        return kSerializer.deserialize(this);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public boolean g() {
        e0();
        throw null;
    }

    @Override // c3.a
    public String h(SerialDescriptor serialDescriptor, int i4) {
        l.e("descriptor", serialDescriptor);
        return z();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public boolean i() {
        return true;
    }

    @Override // c3.a
    public double j(Q q4, int i4) {
        l.e("descriptor", q4);
        return E();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public char k() {
        e0();
        throw null;
    }

    @Override // c3.a
    public Decoder l(Q q4, int i4) {
        l.e("descriptor", q4);
        return r(q4.k(i4));
    }

    @Override // F0.e
    public int n(int i4) {
        return w0(i4);
    }

    @Override // c3.a
    public long o(SerialDescriptor serialDescriptor, int i4) {
        l.e("descriptor", serialDescriptor);
        return d();
    }

    @Override // F0.e
    public int p(int i4) {
        return v0(i4);
    }

    @Override // c3.a
    public Object q(SerialDescriptor serialDescriptor, int i4, KSerializer kSerializer, Object obj) {
        l.e("descriptor", serialDescriptor);
        l.e("deserializer", kSerializer);
        if (kSerializer.getDescriptor().i() || i()) {
            return f(kSerializer);
        }
        return null;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public Decoder r(SerialDescriptor serialDescriptor) {
        l.e("descriptor", serialDescriptor);
        return this;
    }

    @Override // c3.a
    public short s(Q q4, int i4) {
        l.e("descriptor", q4);
        return y();
    }

    @Override // c3.a
    public Object t(SerialDescriptor serialDescriptor, int i4, KSerializer kSerializer, Object obj) {
        l.e("descriptor", serialDescriptor);
        l.e("deserializer", kSerializer);
        return f(kSerializer);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public abstract int u();

    @Override // c3.a
    public int v(SerialDescriptor serialDescriptor, int i4) {
        l.e("descriptor", serialDescriptor);
        return u();
    }

    public abstract int v0(int i4);

    @Override // kotlinx.serialization.encoding.Decoder
    public abstract byte w();

    public abstract int w0(int i4);

    @Override // c3.a
    public byte x(Q q4, int i4) {
        l.e("descriptor", q4);
        return w();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public abstract short y();

    @Override // kotlinx.serialization.encoding.Decoder
    public String z() {
        e0();
        throw null;
    }
}
