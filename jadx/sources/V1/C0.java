package V1;

import D0.C0044c;
import D0.C0045d;
import D0.C0048g;
import G.AbstractC0078n;
import I0.AbstractC0095l;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.C0133s0;
import J.InterfaceC0102c0;
import J.InterfaceC0124n0;
import android.content.res.Configuration;
import androidx.compose.ui.draw.ShadowGraphicsLayerElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import androidx.media3.extractor.WavUtil;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.media3.extractor.ts.PsExtractor;
import com.ar.music.app.data.DownloadRecord;
import com.ar.music.app.data.ModelsKt;
import com.ar.music.app.data.Track;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p031i0.C0621f;
import p053o.AbstractC0644e;
import p053o.AbstractC0663y;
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
public abstract class C0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J.Y0 f3756a = new J.Y0(new F1.e(4));

    public static final void a(V.q qVar, C0127p c0127p, int i4) {
        c0127p.X(-1816301255);
        if (((i4 | 6) & 3) == 2 && c0127p.C()) {
            c0127p.Q();
        } else {
            qVar = V.n.f3688a;
            W1.a aVar = (W1.a) c0127p.l(W1.c.f5208c);
            c0127p.V(-2048112472);
            boolean zG = c0127p.g(aVar);
            Object objL = c0127p.L();
            if (zG || objL == C0119l.f2024a) {
                objL = new I1.b(1, aVar);
                c0127p.f0(objL);
            }
            c0127p.q(false);
            AbstractC0778b.b(c0127p, androidx.compose.ui.draw.a.b(androidx.compose.foundation.layout.a.f5764c, (D2.c) objL));
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0316w(qVar, i4, 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r26v0, types: [J.p] */
    /* JADX WARN: Type inference failed for: r3v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    public static final void b(final V.q qVar, final long j4, final int i4, final float f4, final float f5, C0127p c0127p, final int i5) {
        int i6;
        c0127p.X(6417248);
        if ((i5 & 6) == 0) {
            i6 = (c0127p.g(qVar) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0127p.f(j4) ? 32 : 16;
        }
        if ((i5 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i6 |= c0127p.e(i4) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= c0127p.d(f4) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i6 |= c0127p.d(f5) ? 16384 : 8192;
        }
        if ((i6 & 9363) == 9362 && c0127p.C()) {
            c0127p.Q();
        } else {
            p053o.H hK = AbstractC0644e.k("eq", c0127p);
            c0127p.V(-1568791353);
            ArrayList arrayList = new ArrayList(i4);
            int i7 = 0;
            int i8 = 0;
            while (i8 < i4) {
                int i9 = i6;
                ArrayList arrayList2 = arrayList;
                arrayList2.add(AbstractC0644e.d(hK, ((i8 % 2) * 0.1f) + 0.25f, 0.95f - ((i8 % 3) * 0.12f), AbstractC0644e.j(AbstractC0644e.m((i8 * 110) + 420, i7, AbstractC0663y.f9427a, 2), 2), B.j.g(i8, "bar"), c0127p, 4104));
                i8++;
                arrayList = arrayList2;
                i6 = i9;
                hK = hK;
                i7 = 0;
            }
            int i10 = i6;
            ?? r4 = i7;
            final ArrayList arrayList3 = arrayList;
            c0127p.q(r4);
            V.q qVarU = androidx.compose.foundation.layout.a.u(qVar, (0.9f * f4 * (i4 - 1)) + (i4 * f4), f5);
            c0127p.V(-1568776399);
            ?? r5 = (((((i10 & 7168) == 2048 ? 1 : r4 == true ? 1 : 0) | ((i10 & 896) == 256 ? 1 : r4 == true ? 1 : 0)) | (c0127p.i(arrayList3) ? 1 : 0)) == true ? 1 : 0) | ((i10 & 112) != 32 ? r4 == true ? 1 : 0 : 1);
            Object objL = c0127p.L();
            if (r5 != 0 || objL == C0119l.f2024a) {
                D2.c cVar = new D2.c() { // from class: V1.q0
                    @Override // D2.c
                    public final Object invoke(Object obj) {
                        p015e0.d dVar = (p015e0.d) obj;
                        E2.l.e("$this$Canvas", dVar);
                        float fE = dVar.E(f4);
                        float f6 = fE * 0.9f;
                        float fB = p005b0.f.b(dVar.b());
                        for (int i11 = 0; i11 < i4; i11++) {
                            float fFloatValue = ((Number) ((J.X0) arrayList3.get(i11)).getValue()).floatValue() * fB;
                            long jP = p000a.a.P((fE + f6) * i11, fB - fFloatValue);
                            long jM = p3.d.m(fE, fFloatValue);
                            float f7 = fE / 2.0f;
                            p015e0.d.Q(dVar, j4, jP, jM, p3.l.f(f7, f7), null, PsExtractor.VIDEO_STREAM_MASK);
                        }
                        return p064q2.y.f10150a;
                    }
                };
                c0127p.f0(cVar);
                objL = cVar;
            }
            c0127p.q(r4);
            p016e1.f.a(qVarU, (D2.c) objL, c0127p, r4 == true ? 1 : 0);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new D2.e() { // from class: V1.r0
                @Override // D2.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    C0.b(qVar, j4, i4, f4, f5, (C0127p) obj, C0103d.Z(i5 | 1));
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0042  */
    /* JADX WARN: Code duplicated, block: B:25:0x0047  */
    /* JADX WARN: Code duplicated, block: B:27:0x004b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0053  */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:34:0x005f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x0078  */
    /* JADX WARN: Code duplicated, block: B:43:0x007c  */
    /* JADX WARN: Code duplicated, block: B:44:0x007f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0099  */
    /* JADX WARN: Code duplicated, block: B:48:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x009e  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00db  */
    /* JADX WARN: Code duplicated, block: B:64:0x00df  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:69:0x011b  */
    /* JADX WARN: Code duplicated, block: B:70:0x011f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0132  */
    /* JADX WARN: Code duplicated, block: B:75:0x0140  */
    /* JADX WARN: Code duplicated, block: B:78:0x0170  */
    /* JADX WARN: Code duplicated, block: B:80:0x0175  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    public static final void c(final String str, V.q qVar, boolean z3, boolean z4, C0127p c0127p, final int i4, final int i5) {
        int i6;
        boolean z5;
        int i7;
        boolean z6;
        int i8;
        boolean z7;
        boolean z8;
        W1.a aVar;
        long j4;
        float f4;
        long jC;
        long j5;
        float f5;
        AbstractC0514p s3;
        long jC2;
        int i9;
        C0810i c0810i;
        C0809h c0809h;
        long j6;
        final boolean z9;
        final boolean z10;
        final V.q qVar2;
        C0133s0 c0133s0U;
        E2.l.e("text", str);
        c0127p.X(-708519452);
        if ((i4 & 6) == 0) {
            i6 = (c0127p.g(str) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        int i10 = i6 | 48;
        int i11 = i5 & 4;
        if (i11 == 0) {
            if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                z5 = z3;
                i10 |= c0127p.h(z5) ? 256 : 128;
            }
            i7 = i5 & 8;
            if (i7 != 0) {
                if ((i4 & 3072) == 0) {
                    z6 = z4;
                    if (c0127p.h(z6)) {
                        i8 = 2048;
                    } else {
                        i8 = 1024;
                    }
                    i10 |= i8;
                }
                if ((i10 & 1171) == 1170 || !c0127p.C()) {
                    V.n nVar = V.n.f3688a;
                    if (i11 != 0) {
                        z7 = false;
                    } else {
                        z7 = z5;
                    }
                    if (i7 != 0) {
                        z8 = false;
                    } else {
                        z8 = z6;
                    }
                    aVar = (W1.a) c0127p.l(W1.c.f5208c);
                    W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
                    p086x.d dVar = p086x.e.f12236a;
                    V.q qVarN = G2.a.n(nVar, dVar);
                    if (z8) {
                        jC = aVar.f5181j;
                    } else if (z7) {
                        if (aVar.f5172a) {
                            j5 = C0518u.f7295d;
                            f5 = 0.12f;
                        } else {
                            j5 = C0518u.f7295d;
                            f5 = 0.65f;
                        }
                        jC = C0518u.c(f5, j5);
                    } else {
                        if (aVar.f5172a) {
                            j4 = C0518u.f7295d;
                            f4 = 0.07f;
                        } else {
                            j4 = C0518u.f7293b;
                            f4 = 0.045f;
                        }
                        jC = C0518u.c(f4, j4);
                    }
                    V.q qVarB = androidx.compose.foundation.a.b(qVarN, jC, AbstractC0514p.f7286a);
                    float f6 = 1;
                    c0127p.V(2070071907);
                    if (z7) {
                        s3 = W1.c.e(c0127p);
                    } else {
                        if (z8) {
                            jC2 = C0518u.c(0.25f, aVar.f5179h);
                        } else {
                            jC2 = aVar.f5177f;
                        }
                        s3 = new p009c0.S(jC2);
                    }
                    c0127p.q(false);
                    V.q qVarO = androidx.compose.foundation.layout.a.o(p013d1.S.e(qVarB, f6, s3, dVar), 10, 5);
                    p069s0.H hE = AbstractC0790n.e(V.b.f3661d, false);
                    i9 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
                    V.q qVarD = V.a.d(c0127p, qVarO);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, hE);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i9))) {
                        p046m0.a.h(i9, c0127p, i9, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD);
                    D0.J jB = D0.J.b(bVar.f5198e, 0L, p3.l.M(10), I0.y.f1773i, null, null, p3.l.L(0.4d), 0L, null, null, 16777081);
                    if (z8) {
                        j6 = aVar.f5179h;
                    } else {
                        j6 = aVar.f5174c;
                    }
                    G.M.b(str, null, j6, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB, c0127p, i10 & 14, 3120, 55290);
                    c0127p.q(true);
                    z9 = z7;
                    z10 = z8;
                    qVar2 = nVar;
                } else {
                    c0127p.Q();
                    qVar2 = qVar;
                    z10 = z6;
                    z9 = z5;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new D2.e() { // from class: V1.f0
                        @Override // D2.e
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iZ = C0103d.Z(i4 | 1);
                            boolean z11 = z10;
                            C0.c(str, qVar2, z9, z11, (C0127p) obj, iZ, i5);
                            return p064q2.y.f10150a;
                        }
                    };
                }
            }
            i10 |= 3072;
            z6 = z4;
            if ((i10 & 1171) == 1170) {
                V.n nVar2 = V.n.f3688a;
                if (i11 != 0) {
                    z7 = false;
                } else {
                    z7 = z5;
                }
                if (i7 != 0) {
                    z8 = false;
                } else {
                    z8 = z6;
                }
                aVar = (W1.a) c0127p.l(W1.c.f5208c);
                W1.b bVar2 = (W1.b) c0127p.l(W1.c.f5209d);
                p086x.d dVar2 = p086x.e.f12236a;
                V.q qVarN2 = G2.a.n(nVar2, dVar2);
                if (z8) {
                    jC = aVar.f5181j;
                } else if (z7) {
                    if (aVar.f5172a) {
                        j5 = C0518u.f7295d;
                        f5 = 0.12f;
                    } else {
                        j5 = C0518u.f7295d;
                        f5 = 0.65f;
                    }
                    jC = C0518u.c(f5, j5);
                } else {
                    if (aVar.f5172a) {
                        j4 = C0518u.f7295d;
                        f4 = 0.07f;
                    } else {
                        j4 = C0518u.f7293b;
                        f4 = 0.045f;
                    }
                    jC = C0518u.c(f4, j4);
                }
                V.q qVarB2 = androidx.compose.foundation.a.b(qVarN2, jC, AbstractC0514p.f7286a);
                float f7 = 1;
                c0127p.V(2070071907);
                if (z7) {
                    s3 = W1.c.e(c0127p);
                } else {
                    if (z8) {
                        jC2 = C0518u.c(0.25f, aVar.f5179h);
                    } else {
                        jC2 = aVar.f5177f;
                    }
                    s3 = new p009c0.S(jC2);
                }
                c0127p.q(false);
                V.q qVarO2 = androidx.compose.foundation.layout.a.o(p013d1.S.e(qVarB2, f7, s3, dVar2), 10, 5);
                p069s0.H hE2 = AbstractC0790n.e(V.b.f3661d, false);
                i9 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                V.q qVarD2 = V.a.d(c0127p, qVarO2);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, hE2);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N2);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i9, c0127p, i9, c0809h);
                } else {
                    p046m0.a.h(i9, c0127p, i9, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD2);
                D0.J jB2 = D0.J.b(bVar2.f5198e, 0L, p3.l.M(10), I0.y.f1773i, null, null, p3.l.L(0.4d), 0L, null, null, 16777081);
                if (z8) {
                    j6 = aVar.f5179h;
                } else {
                    j6 = aVar.f5174c;
                }
                G.M.b(str, null, j6, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB2, c0127p, i10 & 14, 3120, 55290);
                c0127p.q(true);
                z9 = z7;
                z10 = z8;
                qVar2 = nVar2;
            } else {
                V.n nVar3 = V.n.f3688a;
                if (i11 != 0) {
                    z7 = false;
                } else {
                    z7 = z5;
                }
                if (i7 != 0) {
                    z8 = false;
                } else {
                    z8 = z6;
                }
                aVar = (W1.a) c0127p.l(W1.c.f5208c);
                W1.b bVar3 = (W1.b) c0127p.l(W1.c.f5209d);
                p086x.d dVar3 = p086x.e.f12236a;
                V.q qVarN3 = G2.a.n(nVar3, dVar3);
                if (z8) {
                    jC = aVar.f5181j;
                } else if (z7) {
                    if (aVar.f5172a) {
                        j5 = C0518u.f7295d;
                        f5 = 0.12f;
                    } else {
                        j5 = C0518u.f7295d;
                        f5 = 0.65f;
                    }
                    jC = C0518u.c(f5, j5);
                } else {
                    if (aVar.f5172a) {
                        j4 = C0518u.f7295d;
                        f4 = 0.07f;
                    } else {
                        j4 = C0518u.f7293b;
                        f4 = 0.045f;
                    }
                    jC = C0518u.c(f4, j4);
                }
                V.q qVarB3 = androidx.compose.foundation.a.b(qVarN3, jC, AbstractC0514p.f7286a);
                float f8 = 1;
                c0127p.V(2070071907);
                if (z7) {
                    s3 = W1.c.e(c0127p);
                } else {
                    if (z8) {
                        jC2 = C0518u.c(0.25f, aVar.f5179h);
                    } else {
                        jC2 = aVar.f5177f;
                    }
                    s3 = new p009c0.S(jC2);
                }
                c0127p.q(false);
                V.q qVarO3 = androidx.compose.foundation.layout.a.o(p013d1.S.e(qVarB3, f8, s3, dVar3), 10, 5);
                p069s0.H hE3 = AbstractC0790n.e(V.b.f3661d, false);
                i9 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
                V.q qVarD3 = V.a.d(c0127p, qVarO3);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, hE3);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N3);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i9, c0127p, i9, c0809h);
                } else {
                    p046m0.a.h(i9, c0127p, i9, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD3);
                D0.J jB3 = D0.J.b(bVar3.f5198e, 0L, p3.l.M(10), I0.y.f1773i, null, null, p3.l.L(0.4d), 0L, null, null, 16777081);
                if (z8) {
                    j6 = aVar.f5179h;
                } else {
                    j6 = aVar.f5174c;
                }
                G.M.b(str, null, j6, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB3, c0127p, i10 & 14, 3120, 55290);
                c0127p.q(true);
                z9 = z7;
                z10 = z8;
                qVar2 = nVar3;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new D2.e() { // from class: V1.f0
                    @Override // D2.e
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iZ = C0103d.Z(i4 | 1);
                        boolean z11 = z10;
                        C0.c(str, qVar2, z9, z11, (C0127p) obj, iZ, i5);
                        return p064q2.y.f10150a;
                    }
                };
            }
        }
        i10 = i6 | 432;
        z5 = z3;
        i7 = i5 & 8;
        if (i7 != 0) {
            if ((i4 & 3072) == 0) {
                z6 = z4;
                if (c0127p.h(z6)) {
                    i8 = 2048;
                } else {
                    i8 = 1024;
                }
                i10 |= i8;
            }
            if ((i10 & 1171) == 1170) {
                V.n nVar4 = V.n.f3688a;
                if (i11 != 0) {
                    z7 = false;
                } else {
                    z7 = z5;
                }
                if (i7 != 0) {
                    z8 = false;
                } else {
                    z8 = z6;
                }
                aVar = (W1.a) c0127p.l(W1.c.f5208c);
                W1.b bVar4 = (W1.b) c0127p.l(W1.c.f5209d);
                p086x.d dVar4 = p086x.e.f12236a;
                V.q qVarN4 = G2.a.n(nVar4, dVar4);
                if (z8) {
                    jC = aVar.f5181j;
                } else if (z7) {
                    if (aVar.f5172a) {
                        j5 = C0518u.f7295d;
                        f5 = 0.12f;
                    } else {
                        j5 = C0518u.f7295d;
                        f5 = 0.65f;
                    }
                    jC = C0518u.c(f5, j5);
                } else {
                    if (aVar.f5172a) {
                        j4 = C0518u.f7295d;
                        f4 = 0.07f;
                    } else {
                        j4 = C0518u.f7293b;
                        f4 = 0.045f;
                    }
                    jC = C0518u.c(f4, j4);
                }
                V.q qVarB4 = androidx.compose.foundation.a.b(qVarN4, jC, AbstractC0514p.f7286a);
                float f9 = 1;
                c0127p.V(2070071907);
                if (z7) {
                    s3 = W1.c.e(c0127p);
                } else {
                    if (z8) {
                        jC2 = C0518u.c(0.25f, aVar.f5179h);
                    } else {
                        jC2 = aVar.f5177f;
                    }
                    s3 = new p009c0.S(jC2);
                }
                c0127p.q(false);
                V.q qVarO4 = androidx.compose.foundation.layout.a.o(p013d1.S.e(qVarB4, f9, s3, dVar4), 10, 5);
                p069s0.H hE4 = AbstractC0790n.e(V.b.f3661d, false);
                i9 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N4 = c0127p.n();
                V.q qVarD4 = V.a.d(c0127p, qVarO4);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, hE4);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N4);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i9, c0127p, i9, c0809h);
                } else {
                    p046m0.a.h(i9, c0127p, i9, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD4);
                D0.J jB4 = D0.J.b(bVar4.f5198e, 0L, p3.l.M(10), I0.y.f1773i, null, null, p3.l.L(0.4d), 0L, null, null, 16777081);
                if (z8) {
                    j6 = aVar.f5179h;
                } else {
                    j6 = aVar.f5174c;
                }
                G.M.b(str, null, j6, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB4, c0127p, i10 & 14, 3120, 55290);
                c0127p.q(true);
                z9 = z7;
                z10 = z8;
                qVar2 = nVar4;
            } else {
                V.n nVar5 = V.n.f3688a;
                if (i11 != 0) {
                    z7 = false;
                } else {
                    z7 = z5;
                }
                if (i7 != 0) {
                    z8 = false;
                } else {
                    z8 = z6;
                }
                aVar = (W1.a) c0127p.l(W1.c.f5208c);
                W1.b bVar5 = (W1.b) c0127p.l(W1.c.f5209d);
                p086x.d dVar5 = p086x.e.f12236a;
                V.q qVarN5 = G2.a.n(nVar5, dVar5);
                if (z8) {
                    jC = aVar.f5181j;
                } else if (z7) {
                    if (aVar.f5172a) {
                        j5 = C0518u.f7295d;
                        f5 = 0.12f;
                    } else {
                        j5 = C0518u.f7295d;
                        f5 = 0.65f;
                    }
                    jC = C0518u.c(f5, j5);
                } else {
                    if (aVar.f5172a) {
                        j4 = C0518u.f7295d;
                        f4 = 0.07f;
                    } else {
                        j4 = C0518u.f7293b;
                        f4 = 0.045f;
                    }
                    jC = C0518u.c(f4, j4);
                }
                V.q qVarB5 = androidx.compose.foundation.a.b(qVarN5, jC, AbstractC0514p.f7286a);
                float f10 = 1;
                c0127p.V(2070071907);
                if (z7) {
                    s3 = W1.c.e(c0127p);
                } else {
                    if (z8) {
                        jC2 = C0518u.c(0.25f, aVar.f5179h);
                    } else {
                        jC2 = aVar.f5177f;
                    }
                    s3 = new p009c0.S(jC2);
                }
                c0127p.q(false);
                V.q qVarO5 = androidx.compose.foundation.layout.a.o(p013d1.S.e(qVarB5, f10, s3, dVar5), 10, 5);
                p069s0.H hE5 = AbstractC0790n.e(V.b.f3661d, false);
                i9 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N5 = c0127p.n();
                V.q qVarD5 = V.a.d(c0127p, qVarO5);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, hE5);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N5);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i9, c0127p, i9, c0809h);
                } else {
                    p046m0.a.h(i9, c0127p, i9, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD5);
                D0.J jB5 = D0.J.b(bVar5.f5198e, 0L, p3.l.M(10), I0.y.f1773i, null, null, p3.l.L(0.4d), 0L, null, null, 16777081);
                if (z8) {
                    j6 = aVar.f5179h;
                } else {
                    j6 = aVar.f5174c;
                }
                G.M.b(str, null, j6, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB5, c0127p, i10 & 14, 3120, 55290);
                c0127p.q(true);
                z9 = z7;
                z10 = z8;
                qVar2 = nVar5;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new D2.e() { // from class: V1.f0
                    @Override // D2.e
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iZ = C0103d.Z(i4 | 1);
                        boolean z11 = z10;
                        C0.c(str, qVar2, z9, z11, (C0127p) obj, iZ, i5);
                        return p064q2.y.f10150a;
                    }
                };
            }
        }
        i10 |= 3072;
        z6 = z4;
        if ((i10 & 1171) == 1170) {
            V.n nVar6 = V.n.f3688a;
            if (i11 != 0) {
                z7 = false;
            } else {
                z7 = z5;
            }
            if (i7 != 0) {
                z8 = false;
            } else {
                z8 = z6;
            }
            aVar = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar6 = (W1.b) c0127p.l(W1.c.f5209d);
            p086x.d dVar6 = p086x.e.f12236a;
            V.q qVarN6 = G2.a.n(nVar6, dVar6);
            if (z8) {
                jC = aVar.f5181j;
            } else if (z7) {
                if (aVar.f5172a) {
                    j5 = C0518u.f7295d;
                    f5 = 0.12f;
                } else {
                    j5 = C0518u.f7295d;
                    f5 = 0.65f;
                }
                jC = C0518u.c(f5, j5);
            } else {
                if (aVar.f5172a) {
                    j4 = C0518u.f7295d;
                    f4 = 0.07f;
                } else {
                    j4 = C0518u.f7293b;
                    f4 = 0.045f;
                }
                jC = C0518u.c(f4, j4);
            }
            V.q qVarB6 = androidx.compose.foundation.a.b(qVarN6, jC, AbstractC0514p.f7286a);
            float f11 = 1;
            c0127p.V(2070071907);
            if (z7) {
                s3 = W1.c.e(c0127p);
            } else {
                if (z8) {
                    jC2 = C0518u.c(0.25f, aVar.f5179h);
                } else {
                    jC2 = aVar.f5177f;
                }
                s3 = new p009c0.S(jC2);
            }
            c0127p.q(false);
            V.q qVarO6 = androidx.compose.foundation.layout.a.o(p013d1.S.e(qVarB6, f11, s3, dVar6), 10, 5);
            p069s0.H hE6 = AbstractC0790n.e(V.b.f3661d, false);
            i9 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N6 = c0127p.n();
            V.q qVarD6 = V.a.d(c0127p, qVarO6);
            InterfaceC0812k.f11355c.getClass();
            c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, hE6);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N6);
            c0809h = C0811j.f11352g;
            if (c0127p.f2058O) {
                p046m0.a.h(i9, c0127p, i9, c0809h);
            } else {
                p046m0.a.h(i9, c0127p, i9, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD6);
            D0.J jB6 = D0.J.b(bVar6.f5198e, 0L, p3.l.M(10), I0.y.f1773i, null, null, p3.l.L(0.4d), 0L, null, null, 16777081);
            if (z8) {
                j6 = aVar.f5179h;
            } else {
                j6 = aVar.f5174c;
            }
            G.M.b(str, null, j6, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB6, c0127p, i10 & 14, 3120, 55290);
            c0127p.q(true);
            z9 = z7;
            z10 = z8;
            qVar2 = nVar6;
        } else {
            V.n nVar7 = V.n.f3688a;
            if (i11 != 0) {
                z7 = false;
            } else {
                z7 = z5;
            }
            if (i7 != 0) {
                z8 = false;
            } else {
                z8 = z6;
            }
            aVar = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar7 = (W1.b) c0127p.l(W1.c.f5209d);
            p086x.d dVar7 = p086x.e.f12236a;
            V.q qVarN7 = G2.a.n(nVar7, dVar7);
            if (z8) {
                jC = aVar.f5181j;
            } else if (z7) {
                if (aVar.f5172a) {
                    j5 = C0518u.f7295d;
                    f5 = 0.12f;
                } else {
                    j5 = C0518u.f7295d;
                    f5 = 0.65f;
                }
                jC = C0518u.c(f5, j5);
            } else {
                if (aVar.f5172a) {
                    j4 = C0518u.f7295d;
                    f4 = 0.07f;
                } else {
                    j4 = C0518u.f7293b;
                    f4 = 0.045f;
                }
                jC = C0518u.c(f4, j4);
            }
            V.q qVarB7 = androidx.compose.foundation.a.b(qVarN7, jC, AbstractC0514p.f7286a);
            float f12 = 1;
            c0127p.V(2070071907);
            if (z7) {
                s3 = W1.c.e(c0127p);
            } else {
                if (z8) {
                    jC2 = C0518u.c(0.25f, aVar.f5179h);
                } else {
                    jC2 = aVar.f5177f;
                }
                s3 = new p009c0.S(jC2);
            }
            c0127p.q(false);
            V.q qVarO7 = androidx.compose.foundation.layout.a.o(p013d1.S.e(qVarB7, f12, s3, dVar7), 10, 5);
            p069s0.H hE7 = AbstractC0790n.e(V.b.f3661d, false);
            i9 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N7 = c0127p.n();
            V.q qVarD7 = V.a.d(c0127p, qVarO7);
            InterfaceC0812k.f11355c.getClass();
            c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, hE7);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N7);
            c0809h = C0811j.f11352g;
            if (c0127p.f2058O) {
                p046m0.a.h(i9, c0127p, i9, c0809h);
            } else {
                p046m0.a.h(i9, c0127p, i9, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD7);
            D0.J jB7 = D0.J.b(bVar7.f5198e, 0L, p3.l.M(10), I0.y.f1773i, null, null, p3.l.L(0.4d), 0L, null, null, 16777081);
            if (z8) {
                j6 = aVar.f5179h;
            } else {
                j6 = aVar.f5174c;
            }
            G.M.b(str, null, j6, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB7, c0127p, i10 & 14, 3120, 55290);
            c0127p.q(true);
            z9 = z7;
            z10 = z8;
            qVar2 = nVar7;
        }
        c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new D2.e() { // from class: V1.f0
                @Override // D2.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = C0103d.Z(i4 | 1);
                    boolean z11 = z10;
                    C0.c(str, qVar2, z9, z11, (C0127p) obj, iZ, i5);
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    public static final void d(D2.a aVar, V.q qVar, C0127p c0127p, int i4) {
        int i5;
        long j4;
        float f4;
        V.q qVar2;
        E2.l.e("onOpen", aVar);
        c0127p.X(1075064649);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(aVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if (((i5 | 48) & 19) == 18 && c0127p.C()) {
            c0127p.Q();
            qVar2 = qVar;
        } else {
            V.n nVar = V.n.f3688a;
            W1.a aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
            p086x.d dVarA = p086x.e.a(22);
            V.q qVarN = G2.a.n(androidx.compose.foundation.layout.a.r(androidx.compose.foundation.layout.a.h(nVar, 1.0f), 0.0f, 28, 0.0f, 0.0f, 13), dVarA);
            if (aVar2.f5172a) {
                j4 = C0518u.f7295d;
                f4 = 0.045f;
            } else {
                j4 = C0518u.f7295d;
                f4 = 0.52f;
            }
            long jC = C0518u.c(f4, j4);
            float f5 = 11;
            V.q qVarO = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(p013d1.S.d(androidx.compose.foundation.a.b(qVarN, jC, AbstractC0514p.f7286a), 1, aVar2.f5177f, dVarA), false, null, null, aVar, 7), 14, f5);
            p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.h(f5), V.b.f3671n, c0127p, 54);
            int i6 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            V.q qVarD = V.a.d(c0127p, qVarO);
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
            V.q qVarA = androidx.compose.foundation.a.a(G2.a.n(androidx.compose.foundation.layout.a.t(nVar, 34), p086x.e.f12236a), new p009c0.C(p067r2.m.u(new C0518u(aVar2.f5179h), new C0518u(aVar2.f5180i)), null, 0L, 9187343241974906880L, 0));
            p069s0.H hE = AbstractC0790n.e(V.b.f3665h, false);
            int i7 = c0127p.f2059P;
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
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i7))) {
                p046m0.a.h(i7, c0127p, i7, c0809h3);
            }
            C0103d.V(c0809h4, c0127p, qVarD2);
            if ("Nishant".length() == 0) {
                throw new NoSuchElementException("Char sequence is empty.");
            }
            String strValueOf = String.valueOf("Nishant".charAt(0));
            E2.l.c("null cannot be cast to non-null type java.lang.String", strValueOf);
            String upperCase = strValueOf.toUpperCase(Locale.ROOT);
            E2.l.d("toUpperCase(...)", upperCase);
            G.M.b(upperCase, null, C0518u.f7295d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar.f5201h, 0L, p3.l.M(15), I0.y.f1775k, null, null, 0L, 0L, null, null, 16777209), c0127p, RendererCapabilities.DECODER_SUPPORT_MASK, 0, 65530);
            c0127p.q(true);
            V.q qVarG = p072t.g0.f10851b.g(1.0f, true);
            C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
            int i8 = c0127p.f2059P;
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
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i8))) {
                p046m0.a.h(i8, c0127p, i8, c0809h3);
            }
            C0103d.V(c0809h4, c0127p, qVarD3);
            I0.y yVar = I0.y.f1774j;
            G.M.b("Created by Nishant", null, aVar2.f5173b, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, D0.J.b(bVar.f5204k, 0L, 0L, yVar, null, null, 0L, 0L, null, null, 16777211), c0127p, 0, 3120, 55290);
            G.M.b("Founder & Creator of AR MUSIC", null, aVar2.f5174c, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, D0.J.b(bVar.f5204k, 0L, p3.l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 6, 3120, 55290);
            c0127p.q(true);
            G.M.b("ABOUT", null, aVar2.f5179h, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar.f5198e, 0L, p3.l.L(9.5d), yVar, null, null, p3.l.L(0.7d), 0L, null, null, 16777081), c0127p, 6, 0, 65530);
            c0127p.q(true);
            qVar2 = nVar;
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0227e(i4, 1, aVar, qVar2);
        }
    }

    public static final void e(int i4, int i5, C0127p c0127p, V.q qVar) {
        int i6;
        c0127p.X(1765499656);
        int i7 = i5 & 1;
        if (i7 != 0) {
            i6 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i6 = (c0127p.g(qVar) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i6 & 3) == 2 && c0127p.C()) {
            c0127p.Q();
        } else {
            if (i7 != 0) {
                qVar = V.n.f3688a;
            }
            AbstractC0790n.a(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.a.h(qVar, 1.0f), 1), ((W1.a) c0127p.l(W1.c.f5208c)).f5177f, AbstractC0514p.f7286a), c0127p, 0);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0268m0(qVar, i4, i5, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x008d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0091  */
    /* JADX WARN: Code duplicated, block: B:51:0x0095  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    public static final void f(final String str, final String str2, V.q qVar, final String str3, final D2.a aVar, C0621f c0621f, C0127p c0127p, final int i4, final int i5) {
        int i6;
        C0621f c0621f2;
        C0621f c0621f3;
        final V.q qVar2;
        final C0621f c0621f4;
        C0133s0 c0133s0U;
        E2.l.e("title", str);
        c0127p.X(-971791306);
        if ((i4 & 6) == 0) {
            i6 = (c0127p.g(str) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= c0127p.g(str2) ? 32 : 16;
        }
        int i7 = i6 | RendererCapabilities.DECODER_SUPPORT_MASK;
        if ((i4 & 3072) == 0) {
            i7 |= c0127p.g(str3) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i7 |= c0127p.i(aVar) ? 16384 : 8192;
        }
        int i8 = i5 & 32;
        if (i8 == 0) {
            if ((196608 & i4) == 0) {
                c0621f2 = c0621f;
                i7 |= c0127p.g(c0621f2) ? 131072 : androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            if ((i7 & 74899) == 74898 || !c0127p.C()) {
                V.n nVar = V.n.f3688a;
                if (i8 != 0) {
                    c0621f3 = null;
                } else {
                    c0621f3 = c0621f2;
                }
                float f4 = 24;
                float f5 = 32;
                l(androidx.compose.foundation.layout.a.h(nVar, 1.0f), 28, new p072t.Z(f4, f5, f4, f5), 0.0f, 0.0f, R.f.b(477068997, new C0322x0(c0621f3, (W1.a) c0127p.l(W1.c.f5208c), (W1.b) c0127p.l(W1.c.f5209d), str, str2, str3, aVar), c0127p), c0127p, 197040, 24);
                qVar2 = nVar;
                c0621f4 = c0621f3;
            } else {
                c0127p.Q();
                c0621f4 = c0621f2;
                qVar2 = qVar;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new D2.e() { // from class: V1.d0
                    @Override // D2.e
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iZ = C0103d.Z(i4 | 1);
                        String str4 = str2;
                        C0621f c0621f5 = c0621f4;
                        C0.f(str, str4, qVar2, str3, aVar, c0621f5, (C0127p) obj, iZ, i5);
                        return p064q2.y.f10150a;
                    }
                };
            }
        }
        i7 |= 196608;
        c0621f2 = c0621f;
        if ((i7 & 74899) == 74898) {
            V.n nVar2 = V.n.f3688a;
            if (i8 != 0) {
                c0621f3 = null;
            } else {
                c0621f3 = c0621f2;
            }
            float f6 = 24;
            float f7 = 32;
            l(androidx.compose.foundation.layout.a.h(nVar2, 1.0f), 28, new p072t.Z(f6, f7, f6, f7), 0.0f, 0.0f, R.f.b(477068997, new C0322x0(c0621f3, (W1.a) c0127p.l(W1.c.f5208c), (W1.b) c0127p.l(W1.c.f5209d), str, str2, str3, aVar), c0127p), c0127p, 197040, 24);
            qVar2 = nVar2;
            c0621f4 = c0621f3;
        } else {
            V.n nVar3 = V.n.f3688a;
            if (i8 != 0) {
                c0621f3 = null;
            } else {
                c0621f3 = c0621f2;
            }
            float f8 = 24;
            float f9 = 32;
            l(androidx.compose.foundation.layout.a.h(nVar3, 1.0f), 28, new p072t.Z(f8, f9, f8, f9), 0.0f, 0.0f, R.f.b(477068997, new C0322x0(c0621f3, (W1.a) c0127p.l(W1.c.f5208c), (W1.b) c0127p.l(W1.c.f5209d), str, str2, str3, aVar), c0127p), c0127p, 197040, 24);
            qVar2 = nVar3;
            c0621f4 = c0621f3;
        }
        c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new D2.e() { // from class: V1.d0
                @Override // D2.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = C0103d.Z(i4 | 1);
                    String str4 = str2;
                    C0621f c0621f5 = c0621f4;
                    C0.f(str, str4, qVar2, str3, aVar, c0621f5, (C0127p) obj, iZ, i5);
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    public static final void g(final boolean z3, V.q qVar, long j4, final int i4, final float f4, final float f5, C0127p c0127p, final int i5, final int i6) {
        int i7;
        long j5;
        long j6;
        V.q qVar2;
        final V.q qVar3;
        final long j7;
        c0127p.X(-2089239295);
        if ((i5 & 6) == 0) {
            i7 = (c0127p.h(z3) ? 4 : 2) | i5;
        } else {
            i7 = i5;
        }
        int i8 = i7 | 48;
        if ((i5 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            if ((i6 & 4) == 0) {
                j5 = j4;
                int i9 = c0127p.f(j5) ? 256 : 128;
                i8 |= i9;
            } else {
                j5 = j4;
            }
            i8 |= i9;
        } else {
            j5 = j4;
        }
        if ((i5 & 3072) == 0) {
            i8 |= c0127p.e(i4) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i8 |= c0127p.d(f4) ? 16384 : 8192;
        }
        if ((196608 & i5) == 0) {
            i8 |= c0127p.d(f5) ? 131072 : androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((74899 & i8) == 74898 && c0127p.C()) {
            c0127p.Q();
            j7 = j5;
            qVar3 = qVar;
        } else {
            c0127p.S();
            if ((i5 & 1) == 0 || c0127p.A()) {
                V.n nVar = V.n.f3688a;
                if ((i6 & 4) != 0) {
                    j5 = ((W1.a) c0127p.l(W1.c.f5208c)).f5179h;
                    i8 &= -897;
                }
                j6 = j5;
                qVar2 = nVar;
            } else {
                c0127p.Q();
                if ((i6 & 4) != 0) {
                    i8 &= -897;
                }
                qVar2 = qVar;
                j6 = j5;
            }
            c0127p.r();
            U1.o oVar = ((U1.n) c0127p.l(U1.m.f3587a)).f3589b;
            c0127p.V(1227518091);
            boolean z4 = (!z3 || oVar == U1.o.BATTERY || ((Boolean) c0127p.l(f3756a)).booleanValue()) ? false : true;
            c0127p.q(false);
            if (z4) {
                c0127p.V(-601566442);
                b(qVar2, j6, i4, f4, f5, c0127p, (i8 >> 3) & WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
                c0127p.q(false);
            } else {
                c0127p.V(-601482897);
                s(z3, qVar2, j6, i4, f4, f5, c0127p, i8 & 524286);
                c0127p.q(false);
            }
            qVar3 = qVar2;
            j7 = j6;
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new D2.e() { // from class: V1.e0
                @Override // D2.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = C0103d.Z(i5 | 1);
                    float f6 = f5;
                    C0.g(z3, qVar3, j7, i4, f4, f6, (C0127p) obj, iZ, i6);
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    public static final void h(C0127p c0127p, final int i4) {
        c0127p.X(-52561745);
        if (i4 == 0 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.a aVar = (W1.a) c0127p.l(W1.c.f5208c);
            V.q qVarB = androidx.compose.foundation.a.b(G2.a.n(androidx.compose.foundation.layout.a.t(V.n.f3688a, 14), p086x.e.a(3)), C0518u.c(0.75f, aVar.f5175d), AbstractC0514p.f7286a);
            p069s0.H hE = AbstractC0790n.e(V.b.f3665h, false);
            int i5 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            V.q qVarD = V.a.d(c0127p, qVarB);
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
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i5))) {
                p046m0.a.h(i5, c0127p, i5, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD);
            G.M.b("E", null, aVar.f5172a ? C0518u.f7293b : C0518u.f7295d, 0L, null, I0.y.f1775k, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(((W1.b) c0127p.l(W1.c.f5209d)).f5198e, 0L, p3.l.M(8), null, null, null, p3.l.M(0), 0L, null, null, 16777085), c0127p, 196614, 0, 65498);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new D2.e() { // from class: V1.s0
                @Override // D2.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    C0.h((C0127p) obj, C0103d.Z(i4 | 1));
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0040  */
    /* JADX WARN: Code duplicated, block: B:25:0x0045  */
    /* JADX WARN: Code duplicated, block: B:27:0x0049  */
    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    /* JADX WARN: Code duplicated, block: B:38:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:43:0x0079  */
    /* JADX WARN: Code duplicated, block: B:46:0x0097  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    public static final void i(final String str, V.q qVar, C0518u c0518u, C0127p c0127p, final int i4, final int i5) {
        int i6;
        V.q qVar2;
        int i7;
        C0518u c0518u2;
        int i8;
        V.q qVar3;
        C0518u c0518u3;
        long j4;
        final V.q qVar4;
        final C0518u c0518u4;
        C0133s0 c0133s0U;
        E2.l.e("text", str);
        c0127p.X(-414124156);
        if ((i4 & 6) == 0) {
            i6 = (c0127p.g(str) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        int i9 = i5 & 2;
        if (i9 == 0) {
            if ((i4 & 48) == 0) {
                qVar2 = qVar;
                i6 |= c0127p.g(qVar2) ? 32 : 16;
            }
            i7 = i5 & 4;
            if (i7 != 0) {
                if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                    c0518u2 = c0518u;
                    if (c0127p.g(c0518u2)) {
                        i8 = 256;
                    } else {
                        i8 = 128;
                    }
                    i6 |= i8;
                }
                if ((i6 & 147) == 146 || !c0127p.C()) {
                    if (i9 != 0) {
                        qVar3 = V.n.f3688a;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i7 != 0) {
                        c0518u3 = null;
                    } else {
                        c0518u3 = c0518u2;
                    }
                    String upperCase = str.toUpperCase(Locale.ROOT);
                    E2.l.d("toUpperCase(...)", upperCase);
                    D0.J j5 = ((W1.b) c0127p.l(W1.c.f5209d)).f5197d;
                    c0127p.V(1171882328);
                    if (c0518u3 == null) {
                        j4 = ((W1.a) c0127p.l(W1.c.f5208c)).f5175d;
                    } else {
                        j4 = c0518u3.f7301a;
                    }
                    long j6 = j4;
                    c0127p.q(false);
                    G.M.b(upperCase, qVar3, j6, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, j5, c0127p, i6 & 112, 3120, 55288);
                    qVar4 = qVar3;
                    c0518u4 = c0518u3;
                } else {
                    c0127p.Q();
                    qVar4 = qVar2;
                    c0518u4 = c0518u2;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new D2.e() { // from class: V1.b0
                        @Override // D2.e
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iZ = C0103d.Z(i4 | 1);
                            C0518u c0518u5 = c0518u4;
                            C0.i(str, qVar4, c0518u5, (C0127p) obj, iZ, i5);
                            return p064q2.y.f10150a;
                        }
                    };
                }
            }
            i6 |= RendererCapabilities.DECODER_SUPPORT_MASK;
            c0518u2 = c0518u;
            if ((i6 & 147) == 146) {
                if (i9 != 0) {
                    qVar3 = V.n.f3688a;
                } else {
                    qVar3 = qVar2;
                }
                if (i7 != 0) {
                    c0518u3 = null;
                } else {
                    c0518u3 = c0518u2;
                }
                String upperCase2 = str.toUpperCase(Locale.ROOT);
                E2.l.d("toUpperCase(...)", upperCase2);
                D0.J j7 = ((W1.b) c0127p.l(W1.c.f5209d)).f5197d;
                c0127p.V(1171882328);
                if (c0518u3 == null) {
                    j4 = ((W1.a) c0127p.l(W1.c.f5208c)).f5175d;
                } else {
                    j4 = c0518u3.f7301a;
                }
                long j8 = j4;
                c0127p.q(false);
                G.M.b(upperCase2, qVar3, j8, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, j7, c0127p, i6 & 112, 3120, 55288);
                qVar4 = qVar3;
                c0518u4 = c0518u3;
            } else {
                if (i9 != 0) {
                    qVar3 = V.n.f3688a;
                } else {
                    qVar3 = qVar2;
                }
                if (i7 != 0) {
                    c0518u3 = null;
                } else {
                    c0518u3 = c0518u2;
                }
                String upperCase3 = str.toUpperCase(Locale.ROOT);
                E2.l.d("toUpperCase(...)", upperCase3);
                D0.J j9 = ((W1.b) c0127p.l(W1.c.f5209d)).f5197d;
                c0127p.V(1171882328);
                if (c0518u3 == null) {
                    j4 = ((W1.a) c0127p.l(W1.c.f5208c)).f5175d;
                } else {
                    j4 = c0518u3.f7301a;
                }
                long j10 = j4;
                c0127p.q(false);
                G.M.b(upperCase3, qVar3, j10, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, j9, c0127p, i6 & 112, 3120, 55288);
                qVar4 = qVar3;
                c0518u4 = c0518u3;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new D2.e() { // from class: V1.b0
                    @Override // D2.e
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iZ = C0103d.Z(i4 | 1);
                        C0518u c0518u5 = c0518u4;
                        C0.i(str, qVar4, c0518u5, (C0127p) obj, iZ, i5);
                        return p064q2.y.f10150a;
                    }
                };
            }
        }
        i6 |= 48;
        qVar2 = qVar;
        i7 = i5 & 4;
        if (i7 != 0) {
            if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                c0518u2 = c0518u;
                if (c0127p.g(c0518u2)) {
                    i8 = 256;
                } else {
                    i8 = 128;
                }
                i6 |= i8;
            }
            if ((i6 & 147) == 146) {
                if (i9 != 0) {
                    qVar3 = V.n.f3688a;
                } else {
                    qVar3 = qVar2;
                }
                if (i7 != 0) {
                    c0518u3 = null;
                } else {
                    c0518u3 = c0518u2;
                }
                String upperCase4 = str.toUpperCase(Locale.ROOT);
                E2.l.d("toUpperCase(...)", upperCase4);
                D0.J j11 = ((W1.b) c0127p.l(W1.c.f5209d)).f5197d;
                c0127p.V(1171882328);
                if (c0518u3 == null) {
                    j4 = ((W1.a) c0127p.l(W1.c.f5208c)).f5175d;
                } else {
                    j4 = c0518u3.f7301a;
                }
                long j12 = j4;
                c0127p.q(false);
                G.M.b(upperCase4, qVar3, j12, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, j11, c0127p, i6 & 112, 3120, 55288);
                qVar4 = qVar3;
                c0518u4 = c0518u3;
            } else {
                if (i9 != 0) {
                    qVar3 = V.n.f3688a;
                } else {
                    qVar3 = qVar2;
                }
                if (i7 != 0) {
                    c0518u3 = null;
                } else {
                    c0518u3 = c0518u2;
                }
                String upperCase5 = str.toUpperCase(Locale.ROOT);
                E2.l.d("toUpperCase(...)", upperCase5);
                D0.J j13 = ((W1.b) c0127p.l(W1.c.f5209d)).f5197d;
                c0127p.V(1171882328);
                if (c0518u3 == null) {
                    j4 = ((W1.a) c0127p.l(W1.c.f5208c)).f5175d;
                } else {
                    j4 = c0518u3.f7301a;
                }
                long j14 = j4;
                c0127p.q(false);
                G.M.b(upperCase5, qVar3, j14, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, j13, c0127p, i6 & 112, 3120, 55288);
                qVar4 = qVar3;
                c0518u4 = c0518u3;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new D2.e() { // from class: V1.b0
                    @Override // D2.e
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iZ = C0103d.Z(i4 | 1);
                        C0518u c0518u5 = c0518u4;
                        C0.i(str, qVar4, c0518u5, (C0127p) obj, iZ, i5);
                        return p064q2.y.f10150a;
                    }
                };
            }
        }
        i6 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        c0518u2 = c0518u;
        if ((i6 & 147) == 146) {
            if (i9 != 0) {
                qVar3 = V.n.f3688a;
            } else {
                qVar3 = qVar2;
            }
            if (i7 != 0) {
                c0518u3 = null;
            } else {
                c0518u3 = c0518u2;
            }
            String upperCase6 = str.toUpperCase(Locale.ROOT);
            E2.l.d("toUpperCase(...)", upperCase6);
            D0.J j15 = ((W1.b) c0127p.l(W1.c.f5209d)).f5197d;
            c0127p.V(1171882328);
            if (c0518u3 == null) {
                j4 = ((W1.a) c0127p.l(W1.c.f5208c)).f5175d;
            } else {
                j4 = c0518u3.f7301a;
            }
            long j16 = j4;
            c0127p.q(false);
            G.M.b(upperCase6, qVar3, j16, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, j15, c0127p, i6 & 112, 3120, 55288);
            qVar4 = qVar3;
            c0518u4 = c0518u3;
        } else {
            if (i9 != 0) {
                qVar3 = V.n.f3688a;
            } else {
                qVar3 = qVar2;
            }
            if (i7 != 0) {
                c0518u3 = null;
            } else {
                c0518u3 = c0518u2;
            }
            String upperCase7 = str.toUpperCase(Locale.ROOT);
            E2.l.d("toUpperCase(...)", upperCase7);
            D0.J j17 = ((W1.b) c0127p.l(W1.c.f5209d)).f5197d;
            c0127p.V(1171882328);
            if (c0518u3 == null) {
                j4 = ((W1.a) c0127p.l(W1.c.f5208c)).f5175d;
            } else {
                j4 = c0518u3.f7301a;
            }
            long j18 = j4;
            c0127p.q(false);
            G.M.b(upperCase7, qVar3, j18, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, j17, c0127p, i6 & 112, 3120, 55288);
            qVar4 = qVar3;
            c0518u4 = c0518u3;
        }
        c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new D2.e() { // from class: V1.b0
                @Override // D2.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = C0103d.Z(i4 | 1);
                    C0518u c0518u5 = c0518u4;
                    C0.i(str, qVar4, c0518u5, (C0127p) obj, iZ, i5);
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011d  */
    /* JADX WARN: Code duplicated, block: B:104:0x012c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0145  */
    /* JADX WARN: Code duplicated, block: B:110:0x0149  */
    /* JADX WARN: Code duplicated, block: B:113:0x014d  */
    /* JADX WARN: Code duplicated, block: B:114:0x0150  */
    /* JADX WARN: Code duplicated, block: B:116:0x0154  */
    /* JADX WARN: Code duplicated, block: B:117:0x0157  */
    /* JADX WARN: Code duplicated, block: B:119:0x015b  */
    /* JADX WARN: Code duplicated, block: B:120:0x015e  */
    /* JADX WARN: Code duplicated, block: B:122:0x0162  */
    /* JADX WARN: Code duplicated, block: B:123:0x0165  */
    /* JADX WARN: Code duplicated, block: B:126:0x016a  */
    /* JADX WARN: Code duplicated, block: B:127:0x016d  */
    /* JADX WARN: Code duplicated, block: B:129:0x0171  */
    /* JADX WARN: Code duplicated, block: B:130:0x0174  */
    /* JADX WARN: Code duplicated, block: B:132:0x0178  */
    /* JADX WARN: Code duplicated, block: B:133:0x017b  */
    /* JADX WARN: Code duplicated, block: B:136:0x018f  */
    /* JADX WARN: Code duplicated, block: B:137:0x0193  */
    /* JADX WARN: Code duplicated, block: B:140:0x019d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x019f  */
    /* JADX WARN: Code duplicated, block: B:142:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:145:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:148:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:150:0x01fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:152:0x0230  */
    /* JADX WARN: Code duplicated, block: B:154:0x0234  */
    /* JADX WARN: Code duplicated, block: B:155:0x0271  */
    /* JADX WARN: Code duplicated, block: B:159:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:160:0x02b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:161:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:162:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:165:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:166:0x02cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:167:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:168:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:170:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:172:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:176:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:179:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:181:0x030c  */
    /* JADX WARN: Code duplicated, block: B:184:0x034e  */
    /* JADX WARN: Code duplicated, block: B:185:0x0352  */
    /* JADX WARN: Code duplicated, block: B:188:0x0365  */
    /* JADX WARN: Code duplicated, block: B:190:0x0373  */
    /* JADX WARN: Code duplicated, block: B:193:0x039d  */
    /* JADX WARN: Code duplicated, block: B:194:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:197:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:199:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:202:0x03ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:203:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:205:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:208:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:211:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:213:0x0403  */
    /* JADX WARN: Code duplicated, block: B:216:0x0465  */
    /* JADX WARN: Code duplicated, block: B:218:0x0470  */
    /* JADX WARN: Code duplicated, block: B:220:0x0476  */
    /* JADX WARN: Code duplicated, block: B:225:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:227:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:36:0x006a  */
    /* JADX WARN: Code duplicated, block: B:37:0x006d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0079  */
    /* JADX WARN: Code duplicated, block: B:45:0x007d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0085  */
    /* JADX WARN: Code duplicated, block: B:48:0x0088  */
    /* JADX WARN: Code duplicated, block: B:52:0x0091  */
    /* JADX WARN: Code duplicated, block: B:54:0x0095  */
    /* JADX WARN: Code duplicated, block: B:56:0x0098  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00be  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:79:0x00df  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:88:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:93:0x0107  */
    /* JADX WARN: Code duplicated, block: B:95:0x010e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0114  */
    /* JADX WARN: Code duplicated, block: B:99:0x011a  */
    public static final void j(final String str, final D2.a aVar, V.q qVar, C0621f c0621f, C0621f c0621f2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, C0127p c0127p, final int i4, final int i5) {
        int i6;
        V.q qVar2;
        int i7;
        C0621f c0621f3;
        int i8;
        int i9;
        C0621f c0621f4;
        int i10;
        int i11;
        boolean z8;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        V.n nVar;
        C0621f c0621f5;
        C0621f c0621f6;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        W1.a aVar2;
        float f4;
        p009c0.C c4;
        long jD;
        long j4;
        float f5;
        float f6;
        float f7;
        AbstractC0514p abstractC0514pE;
        int i22;
        C0810i c0810i;
        C0809h c0809h;
        int i23;
        char c5;
        long jM;
        final C0621f c0621f7;
        final C0621f c0621f8;
        final boolean z14;
        final boolean z15;
        final boolean z16;
        final boolean z17;
        final boolean z18;
        final V.q qVar3;
        int i24;
        int i25;
        List listU;
        C0133s0 c0133s0U;
        E2.l.e("text", str);
        E2.l.e("onClick", aVar);
        c0127p.X(1008373238);
        if ((i4 & 6) == 0) {
            i6 = (c0127p.g(str) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= c0127p.i(aVar) ? 32 : 16;
        }
        int i26 = i5 & 4;
        if (i26 == 0) {
            if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                qVar2 = qVar;
                i6 |= c0127p.g(qVar2) ? 256 : 128;
            }
            i7 = i5 & 8;
            if (i7 != 0) {
                if ((i4 & 3072) == 0) {
                    c0621f3 = c0621f;
                    if (c0127p.g(c0621f3)) {
                        i8 = 2048;
                    } else {
                        i8 = 1024;
                    }
                    i6 |= i8;
                }
                i9 = i5 & 16;
                if (i9 != 0) {
                    if ((i4 & 24576) == 0) {
                        c0621f4 = c0621f2;
                        if (c0127p.g(c0621f4)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i6 |= i10;
                    }
                    i11 = i5 & 32;
                    if (i11 != 0) {
                        if ((196608 & i4) == 0) {
                            z8 = z3;
                            if (c0127p.h(z8)) {
                                i12 = 131072;
                            } else {
                                i12 = androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                            }
                            i6 |= i12;
                        }
                        i13 = i5 & 64;
                        if (i13 != 0) {
                            i6 |= 1572864;
                        } else if ((i4 & 1572864) == 0) {
                            if (c0127p.h(z4)) {
                                i14 = ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i14 = 524288;
                            }
                            i6 |= i14;
                        }
                        i15 = i5 & 128;
                        if (i15 != 0) {
                            i6 |= 12582912;
                        } else if ((i4 & 12582912) == 0) {
                            if (c0127p.h(z5)) {
                                i16 = 8388608;
                            } else {
                                i16 = 4194304;
                            }
                            i6 |= i16;
                        }
                        i17 = i5 & 256;
                        if (i17 != 0) {
                            i6 |= 100663296;
                        } else if ((i4 & 100663296) == 0) {
                            if (c0127p.h(z6)) {
                                i18 = androidx.media3.common.C.BUFFER_FLAG_NOT_DEPENDED_ON;
                            } else {
                                i18 = 33554432;
                            }
                            i6 |= i18;
                        }
                        i19 = i5 & 512;
                        if (i19 != 0) {
                            i6 |= 805306368;
                        } else if ((i4 & 805306368) == 0) {
                            if (c0127p.h(z7)) {
                                i20 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                            } else {
                                i20 = 268435456;
                            }
                            i6 |= i20;
                        }
                        i21 = i6;
                        if ((i21 & 306783379) == 306783378 || !c0127p.C()) {
                            nVar = V.n.f3688a;
                            if (i26 != 0) {
                                qVar2 = nVar;
                            }
                            if (i7 != 0) {
                                c0621f5 = null;
                            } else {
                                c0621f5 = c0621f3;
                            }
                            if (i9 != 0) {
                                c0621f6 = null;
                            } else {
                                c0621f6 = c0621f4;
                            }
                            if (i11 != 0) {
                                z9 = false;
                            } else {
                                z9 = z8;
                            }
                            if (i13 != 0) {
                                z10 = false;
                            } else {
                                z10 = z4;
                            }
                            if (i15 != 0) {
                                z11 = true;
                            } else {
                                z11 = z5;
                            }
                            if (i17 != 0) {
                                z12 = false;
                            } else {
                                z12 = z6;
                            }
                            if (i19 != 0) {
                                z13 = false;
                            } else {
                                z13 = z7;
                            }
                            aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                            W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
                            if (z12) {
                                f4 = 20;
                            } else {
                                f4 = 16;
                            }
                            p086x.d dVarA = p086x.e.a(f4);
                            if (z9) {
                                if (z10) {
                                    listU = p067r2.m.u(new C0518u(aVar2.f5173b), new C0518u(aVar2.f5173b));
                                } else {
                                    listU = p067r2.m.u(new C0518u(aVar2.f5179h), new C0518u(aVar2.f5180i));
                                }
                                c4 = new p009c0.C(listU, null, 0L, 9187343241974906880L, 0);
                                if (z10 || !aVar2.f5172a) {
                                    jD = C0518u.f7295d;
                                } else {
                                    jD = AbstractC0514p.d(4279505942L);
                                }
                            } else if (z10) {
                                c4 = new p009c0.C(p067r2.m.u(new C0518u(aVar2.f5181j), new C0518u(aVar2.f5181j)), null, 0L, 9187343241974906880L, 0);
                                jD = aVar2.f5179h;
                            } else {
                                if (aVar2.f5172a) {
                                    long j5 = C0518u.f7295d;
                                    c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.14f, j5)), new C0518u(C0518u.c(0.06f, j5))), null, 0L, 9187343241974906880L, 0);
                                } else {
                                    long j6 = C0518u.f7295d;
                                    c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.88f, j6)), new C0518u(C0518u.c(0.52f, j6))), null, 0L, 9187343241974906880L, 0);
                                }
                                jD = aVar2.f5173b;
                            }
                            j4 = jD;
                            if (z12) {
                                f5 = 22;
                            } else if (z13) {
                                f5 = 12;
                            } else {
                                f5 = 16;
                            }
                            if (z12) {
                                f6 = 14;
                            } else if (z13) {
                                f6 = 8;
                            } else {
                                f6 = 10;
                            }
                            if (z11) {
                                f7 = 1.0f;
                            } else {
                                f7 = 0.45f;
                            }
                            V.q qVarA = androidx.compose.foundation.a.a(G2.a.n(p000a.a.z0(p3.l.p(qVar2, f7), z9 ? 10 : 4, dVarA, 24), dVarA), c4);
                            float f8 = 1;
                            c0127p.V(-1115930198);
                            if (z9) {
                                abstractC0514pE = new p009c0.S(C0518u.c(0.18f, C0518u.f7295d));
                            } else {
                                abstractC0514pE = W1.c.e(c0127p);
                            }
                            c0127p.q(false);
                            V.q qVarO = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(p013d1.S.e(qVarA, f8, abstractC0514pE, dVarA), z11, null, null, aVar, 6), f5, f6);
                            p069s0.H hE = AbstractC0790n.e(V.b.f3665h, false);
                            i22 = c0127p.f2059P;
                            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
                            V.q qVarD = V.a.d(c0127p, qVarO);
                            InterfaceC0812k.f11355c.getClass();
                            c0810i = C0811j.f11347b;
                            c0127p.Z();
                            if (c0127p.f2058O) {
                                c0127p.m(c0810i);
                            } else {
                                c0127p.i0();
                            }
                            C0809h c0809h2 = C0811j.f11351f;
                            C0103d.V(c0809h2, c0127p, hE);
                            C0809h c0809h3 = C0811j.f11350e;
                            C0103d.V(c0809h3, c0127p, interfaceC0124n0N);
                            c0809h = C0811j.f11352g;
                            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i22))) {
                                p046m0.a.h(i22, c0127p, i22, c0809h);
                            }
                            C0809h c0809h4 = C0811j.f11349d;
                            C0103d.V(c0809h4, c0127p, qVarD);
                            p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.h(8), V.b.f3671n, c0127p, 54);
                            i23 = c0127p.f2059P;
                            InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                            V.q qVarD2 = V.a.d(c0127p, nVar);
                            c0127p.Z();
                            V.q qVar4 = qVar2;
                            if (c0127p.f2058O) {
                                c0127p.m(c0810i);
                            } else {
                                c0127p.i0();
                            }
                            C0103d.V(c0809h2, c0127p, e0VarB);
                            C0103d.V(c0809h3, c0127p, interfaceC0124n0N2);
                            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i23))) {
                                p046m0.a.h(i23, c0127p, i23, c0809h);
                            }
                            C0103d.V(c0809h4, c0127p, qVarD2);
                            c0127p.V(1739227575);
                            if (c0621f5 != null) {
                                if (z12) {
                                    i25 = 18;
                                } else {
                                    i25 = 16;
                                }
                                c5 = 14;
                                AbstractC0078n.a(c0621f5, null, androidx.compose.foundation.layout.a.t(nVar, i25), j4, c0127p, ((i21 >> 9) & 14) | 48);
                            } else {
                                c5 = 14;
                            }
                            c0127p.q(false);
                            D0.J j7 = bVar.f5205l;
                            if (z12) {
                                jM = p3.l.L(14.5d);
                            } else {
                                jM = p3.l.M(13);
                            }
                            G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(j7, 0L, jM, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209), c0127p, i21 & 14, 3072, 57338);
                            c0127p.V(1739236812);
                            if (c0621f6 != null) {
                                long jC = C0518u.c(0.8f, j4);
                                if (z12) {
                                    i24 = 17;
                                } else {
                                    i24 = 15;
                                }
                                AbstractC0078n.a(c0621f6, null, androidx.compose.foundation.layout.a.t(nVar, i24), jC, c0127p, ((i21 >> 12) & 14) | 48);
                            }
                            c0127p.q(false);
                            c0127p.q(true);
                            c0127p.q(true);
                            c0621f7 = c0621f5;
                            c0621f8 = c0621f6;
                            z14 = z9;
                            z15 = z10;
                            z16 = z11;
                            z17 = z12;
                            z18 = z13;
                            qVar3 = qVar4;
                        } else {
                            c0127p.Q();
                            z16 = z5;
                            z18 = z7;
                            qVar3 = qVar2;
                            c0621f7 = c0621f3;
                            c0621f8 = c0621f4;
                            z14 = z8;
                            z15 = z4;
                            z17 = z6;
                        }
                        c0133s0U = c0127p.u();
                        if (c0133s0U != null) {
                            c0133s0U.f2101d = new D2.e() { // from class: V1.v0
                                @Override // D2.e
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iZ = C0103d.Z(i4 | 1);
                                    boolean z19 = z18;
                                    C0.j(str, aVar, qVar3, c0621f7, c0621f8, z14, z15, z16, z17, z19, (C0127p) obj, iZ, i5);
                                    return p064q2.y.f10150a;
                                }
                            };
                        }
                    }
                    i6 |= 196608;
                    z8 = z3;
                    i13 = i5 & 64;
                    if (i13 != 0) {
                        i6 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (c0127p.h(z4)) {
                            i14 = ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i14 = 524288;
                        }
                        i6 |= i14;
                    }
                    i15 = i5 & 128;
                    if (i15 != 0) {
                        i6 |= 12582912;
                    } else if ((i4 & 12582912) == 0) {
                        if (c0127p.h(z5)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i6 |= i16;
                    }
                    i17 = i5 & 256;
                    if (i17 != 0) {
                        i6 |= 100663296;
                    } else if ((i4 & 100663296) == 0) {
                        if (c0127p.h(z6)) {
                            i18 = androidx.media3.common.C.BUFFER_FLAG_NOT_DEPENDED_ON;
                        } else {
                            i18 = 33554432;
                        }
                        i6 |= i18;
                    }
                    i19 = i5 & 512;
                    if (i19 != 0) {
                        i6 |= 805306368;
                    } else if ((i4 & 805306368) == 0) {
                        if (c0127p.h(z7)) {
                            i20 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                        } else {
                            i20 = 268435456;
                        }
                        i6 |= i20;
                    }
                    i21 = i6;
                    if ((i21 & 306783379) == 306783378) {
                        nVar = V.n.f3688a;
                        if (i26 != 0) {
                            qVar2 = nVar;
                        }
                        if (i7 != 0) {
                            c0621f5 = null;
                        } else {
                            c0621f5 = c0621f3;
                        }
                        if (i9 != 0) {
                            c0621f6 = null;
                        } else {
                            c0621f6 = c0621f4;
                        }
                        if (i11 != 0) {
                            z9 = false;
                        } else {
                            z9 = z8;
                        }
                        if (i13 != 0) {
                            z10 = false;
                        } else {
                            z10 = z4;
                        }
                        if (i15 != 0) {
                            z11 = true;
                        } else {
                            z11 = z5;
                        }
                        if (i17 != 0) {
                            z12 = false;
                        } else {
                            z12 = z6;
                        }
                        if (i19 != 0) {
                            z13 = false;
                        } else {
                            z13 = z7;
                        }
                        aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                        W1.b bVar2 = (W1.b) c0127p.l(W1.c.f5209d);
                        if (z12) {
                            f4 = 20;
                        } else {
                            f4 = 16;
                        }
                        p086x.d dVarA2 = p086x.e.a(f4);
                        if (z9) {
                            if (z10) {
                                listU = p067r2.m.u(new C0518u(aVar2.f5173b), new C0518u(aVar2.f5173b));
                            } else {
                                listU = p067r2.m.u(new C0518u(aVar2.f5179h), new C0518u(aVar2.f5180i));
                            }
                            c4 = new p009c0.C(listU, null, 0L, 9187343241974906880L, 0);
                            if (z10) {
                                jD = C0518u.f7295d;
                            } else {
                                jD = C0518u.f7295d;
                            }
                        } else if (z10) {
                            c4 = new p009c0.C(p067r2.m.u(new C0518u(aVar2.f5181j), new C0518u(aVar2.f5181j)), null, 0L, 9187343241974906880L, 0);
                            jD = aVar2.f5179h;
                        } else {
                            if (aVar2.f5172a) {
                                long j8 = C0518u.f7295d;
                                c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.14f, j8)), new C0518u(C0518u.c(0.06f, j8))), null, 0L, 9187343241974906880L, 0);
                            } else {
                                long j9 = C0518u.f7295d;
                                c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.88f, j9)), new C0518u(C0518u.c(0.52f, j9))), null, 0L, 9187343241974906880L, 0);
                            }
                            jD = aVar2.f5173b;
                        }
                        j4 = jD;
                        if (z12) {
                            f5 = 22;
                        } else if (z13) {
                            f5 = 12;
                        } else {
                            f5 = 16;
                        }
                        if (z12) {
                            f6 = 14;
                        } else if (z13) {
                            f6 = 8;
                        } else {
                            f6 = 10;
                        }
                        if (z11) {
                            f7 = 1.0f;
                        } else {
                            f7 = 0.45f;
                        }
                        V.q qVarA2 = androidx.compose.foundation.a.a(G2.a.n(p000a.a.z0(p3.l.p(qVar2, f7), z9 ? 10 : 4, dVarA2, 24), dVarA2), c4);
                        float f9 = 1;
                        c0127p.V(-1115930198);
                        if (z9) {
                            abstractC0514pE = new p009c0.S(C0518u.c(0.18f, C0518u.f7295d));
                        } else {
                            abstractC0514pE = W1.c.e(c0127p);
                        }
                        c0127p.q(false);
                        V.q qVarO2 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(p013d1.S.e(qVarA2, f9, abstractC0514pE, dVarA2), z11, null, null, aVar, 6), f5, f6);
                        p069s0.H hE2 = AbstractC0790n.e(V.b.f3665h, false);
                        i22 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
                        V.q qVarD3 = V.a.d(c0127p, qVarO2);
                        InterfaceC0812k.f11355c.getClass();
                        c0810i = C0811j.f11347b;
                        c0127p.Z();
                        if (c0127p.f2058O) {
                            c0127p.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0809h c0809h5 = C0811j.f11351f;
                        C0103d.V(c0809h5, c0127p, hE2);
                        C0809h c0809h6 = C0811j.f11350e;
                        C0103d.V(c0809h6, c0127p, interfaceC0124n0N3);
                        c0809h = C0811j.f11352g;
                        if (c0127p.f2058O) {
                            p046m0.a.h(i22, c0127p, i22, c0809h);
                        } else {
                            p046m0.a.h(i22, c0127p, i22, c0809h);
                        }
                        C0809h c0809h7 = C0811j.f11349d;
                        C0103d.V(c0809h7, c0127p, qVarD3);
                        p072t.e0 e0VarB2 = p072t.d0.b(AbstractC0785i.h(8), V.b.f3671n, c0127p, 54);
                        i23 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N4 = c0127p.n();
                        V.q qVarD4 = V.a.d(c0127p, nVar);
                        c0127p.Z();
                        V.q qVar5 = qVar2;
                        if (c0127p.f2058O) {
                            c0127p.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(c0809h5, c0127p, e0VarB2);
                        C0103d.V(c0809h6, c0127p, interfaceC0124n0N4);
                        if (c0127p.f2058O) {
                            p046m0.a.h(i23, c0127p, i23, c0809h);
                        } else {
                            p046m0.a.h(i23, c0127p, i23, c0809h);
                        }
                        C0103d.V(c0809h7, c0127p, qVarD4);
                        c0127p.V(1739227575);
                        if (c0621f5 != null) {
                            if (z12) {
                                i25 = 18;
                            } else {
                                i25 = 16;
                            }
                            c5 = 14;
                            AbstractC0078n.a(c0621f5, null, androidx.compose.foundation.layout.a.t(nVar, i25), j4, c0127p, ((i21 >> 9) & 14) | 48);
                        } else {
                            c5 = 14;
                        }
                        c0127p.q(false);
                        D0.J j10 = bVar2.f5205l;
                        if (z12) {
                            jM = p3.l.L(14.5d);
                        } else {
                            jM = p3.l.M(13);
                        }
                        G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(j10, 0L, jM, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209), c0127p, i21 & 14, 3072, 57338);
                        c0127p.V(1739236812);
                        if (c0621f6 != null) {
                            long jC2 = C0518u.c(0.8f, j4);
                            if (z12) {
                                i24 = 17;
                            } else {
                                i24 = 15;
                            }
                            AbstractC0078n.a(c0621f6, null, androidx.compose.foundation.layout.a.t(nVar, i24), jC2, c0127p, ((i21 >> 12) & 14) | 48);
                        }
                        c0127p.q(false);
                        c0127p.q(true);
                        c0127p.q(true);
                        c0621f7 = c0621f5;
                        c0621f8 = c0621f6;
                        z14 = z9;
                        z15 = z10;
                        z16 = z11;
                        z17 = z12;
                        z18 = z13;
                        qVar3 = qVar5;
                    } else {
                        nVar = V.n.f3688a;
                        if (i26 != 0) {
                            qVar2 = nVar;
                        }
                        if (i7 != 0) {
                            c0621f5 = null;
                        } else {
                            c0621f5 = c0621f3;
                        }
                        if (i9 != 0) {
                            c0621f6 = null;
                        } else {
                            c0621f6 = c0621f4;
                        }
                        if (i11 != 0) {
                            z9 = false;
                        } else {
                            z9 = z8;
                        }
                        if (i13 != 0) {
                            z10 = false;
                        } else {
                            z10 = z4;
                        }
                        if (i15 != 0) {
                            z11 = true;
                        } else {
                            z11 = z5;
                        }
                        if (i17 != 0) {
                            z12 = false;
                        } else {
                            z12 = z6;
                        }
                        if (i19 != 0) {
                            z13 = false;
                        } else {
                            z13 = z7;
                        }
                        aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                        W1.b bVar3 = (W1.b) c0127p.l(W1.c.f5209d);
                        if (z12) {
                            f4 = 20;
                        } else {
                            f4 = 16;
                        }
                        p086x.d dVarA3 = p086x.e.a(f4);
                        if (z9) {
                            if (z10) {
                                listU = p067r2.m.u(new C0518u(aVar2.f5173b), new C0518u(aVar2.f5173b));
                            } else {
                                listU = p067r2.m.u(new C0518u(aVar2.f5179h), new C0518u(aVar2.f5180i));
                            }
                            c4 = new p009c0.C(listU, null, 0L, 9187343241974906880L, 0);
                            if (z10) {
                                jD = C0518u.f7295d;
                            } else {
                                jD = C0518u.f7295d;
                            }
                        } else if (z10) {
                            c4 = new p009c0.C(p067r2.m.u(new C0518u(aVar2.f5181j), new C0518u(aVar2.f5181j)), null, 0L, 9187343241974906880L, 0);
                            jD = aVar2.f5179h;
                        } else {
                            if (aVar2.f5172a) {
                                long j11 = C0518u.f7295d;
                                c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.14f, j11)), new C0518u(C0518u.c(0.06f, j11))), null, 0L, 9187343241974906880L, 0);
                            } else {
                                long j12 = C0518u.f7295d;
                                c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.88f, j12)), new C0518u(C0518u.c(0.52f, j12))), null, 0L, 9187343241974906880L, 0);
                            }
                            jD = aVar2.f5173b;
                        }
                        j4 = jD;
                        if (z12) {
                            f5 = 22;
                        } else if (z13) {
                            f5 = 12;
                        } else {
                            f5 = 16;
                        }
                        if (z12) {
                            f6 = 14;
                        } else if (z13) {
                            f6 = 8;
                        } else {
                            f6 = 10;
                        }
                        if (z11) {
                            f7 = 1.0f;
                        } else {
                            f7 = 0.45f;
                        }
                        V.q qVarA3 = androidx.compose.foundation.a.a(G2.a.n(p000a.a.z0(p3.l.p(qVar2, f7), z9 ? 10 : 4, dVarA3, 24), dVarA3), c4);
                        float f10 = 1;
                        c0127p.V(-1115930198);
                        if (z9) {
                            abstractC0514pE = new p009c0.S(C0518u.c(0.18f, C0518u.f7295d));
                        } else {
                            abstractC0514pE = W1.c.e(c0127p);
                        }
                        c0127p.q(false);
                        V.q qVarO3 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(p013d1.S.e(qVarA3, f10, abstractC0514pE, dVarA3), z11, null, null, aVar, 6), f5, f6);
                        p069s0.H hE3 = AbstractC0790n.e(V.b.f3665h, false);
                        i22 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N5 = c0127p.n();
                        V.q qVarD5 = V.a.d(c0127p, qVarO3);
                        InterfaceC0812k.f11355c.getClass();
                        c0810i = C0811j.f11347b;
                        c0127p.Z();
                        if (c0127p.f2058O) {
                            c0127p.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0809h c0809h8 = C0811j.f11351f;
                        C0103d.V(c0809h8, c0127p, hE3);
                        C0809h c0809h9 = C0811j.f11350e;
                        C0103d.V(c0809h9, c0127p, interfaceC0124n0N5);
                        c0809h = C0811j.f11352g;
                        if (c0127p.f2058O) {
                            p046m0.a.h(i22, c0127p, i22, c0809h);
                        } else {
                            p046m0.a.h(i22, c0127p, i22, c0809h);
                        }
                        C0809h c0809h10 = C0811j.f11349d;
                        C0103d.V(c0809h10, c0127p, qVarD5);
                        p072t.e0 e0VarB3 = p072t.d0.b(AbstractC0785i.h(8), V.b.f3671n, c0127p, 54);
                        i23 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N6 = c0127p.n();
                        V.q qVarD6 = V.a.d(c0127p, nVar);
                        c0127p.Z();
                        V.q qVar6 = qVar2;
                        if (c0127p.f2058O) {
                            c0127p.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(c0809h8, c0127p, e0VarB3);
                        C0103d.V(c0809h9, c0127p, interfaceC0124n0N6);
                        if (c0127p.f2058O) {
                            p046m0.a.h(i23, c0127p, i23, c0809h);
                        } else {
                            p046m0.a.h(i23, c0127p, i23, c0809h);
                        }
                        C0103d.V(c0809h10, c0127p, qVarD6);
                        c0127p.V(1739227575);
                        if (c0621f5 != null) {
                            if (z12) {
                                i25 = 18;
                            } else {
                                i25 = 16;
                            }
                            c5 = 14;
                            AbstractC0078n.a(c0621f5, null, androidx.compose.foundation.layout.a.t(nVar, i25), j4, c0127p, ((i21 >> 9) & 14) | 48);
                        } else {
                            c5 = 14;
                        }
                        c0127p.q(false);
                        D0.J j13 = bVar3.f5205l;
                        if (z12) {
                            jM = p3.l.L(14.5d);
                        } else {
                            jM = p3.l.M(13);
                        }
                        G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(j13, 0L, jM, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209), c0127p, i21 & 14, 3072, 57338);
                        c0127p.V(1739236812);
                        if (c0621f6 != null) {
                            long jC3 = C0518u.c(0.8f, j4);
                            if (z12) {
                                i24 = 17;
                            } else {
                                i24 = 15;
                            }
                            AbstractC0078n.a(c0621f6, null, androidx.compose.foundation.layout.a.t(nVar, i24), jC3, c0127p, ((i21 >> 12) & 14) | 48);
                        }
                        c0127p.q(false);
                        c0127p.q(true);
                        c0127p.q(true);
                        c0621f7 = c0621f5;
                        c0621f8 = c0621f6;
                        z14 = z9;
                        z15 = z10;
                        z16 = z11;
                        z17 = z12;
                        z18 = z13;
                        qVar3 = qVar6;
                    }
                    c0133s0U = c0127p.u();
                    if (c0133s0U != null) {
                        c0133s0U.f2101d = new D2.e() { // from class: V1.v0
                            @Override // D2.e
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iZ = C0103d.Z(i4 | 1);
                                boolean z19 = z18;
                                C0.j(str, aVar, qVar3, c0621f7, c0621f8, z14, z15, z16, z17, z19, (C0127p) obj, iZ, i5);
                                return p064q2.y.f10150a;
                            }
                        };
                    }
                }
                i6 |= 24576;
                c0621f4 = c0621f2;
                i11 = i5 & 32;
                if (i11 != 0) {
                    if ((196608 & i4) == 0) {
                        z8 = z3;
                        if (c0127p.h(z8)) {
                            i12 = 131072;
                        } else {
                            i12 = androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i6 |= i12;
                    }
                    i13 = i5 & 64;
                    if (i13 != 0) {
                        i6 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (c0127p.h(z4)) {
                            i14 = ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i14 = 524288;
                        }
                        i6 |= i14;
                    }
                    i15 = i5 & 128;
                    if (i15 != 0) {
                        i6 |= 12582912;
                    } else if ((i4 & 12582912) == 0) {
                        if (c0127p.h(z5)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i6 |= i16;
                    }
                    i17 = i5 & 256;
                    if (i17 != 0) {
                        i6 |= 100663296;
                    } else if ((i4 & 100663296) == 0) {
                        if (c0127p.h(z6)) {
                            i18 = androidx.media3.common.C.BUFFER_FLAG_NOT_DEPENDED_ON;
                        } else {
                            i18 = 33554432;
                        }
                        i6 |= i18;
                    }
                    i19 = i5 & 512;
                    if (i19 != 0) {
                        i6 |= 805306368;
                    } else if ((i4 & 805306368) == 0) {
                        if (c0127p.h(z7)) {
                            i20 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                        } else {
                            i20 = 268435456;
                        }
                        i6 |= i20;
                    }
                    i21 = i6;
                    if ((i21 & 306783379) == 306783378) {
                        nVar = V.n.f3688a;
                        if (i26 != 0) {
                            qVar2 = nVar;
                        }
                        if (i7 != 0) {
                            c0621f5 = null;
                        } else {
                            c0621f5 = c0621f3;
                        }
                        if (i9 != 0) {
                            c0621f6 = null;
                        } else {
                            c0621f6 = c0621f4;
                        }
                        if (i11 != 0) {
                            z9 = false;
                        } else {
                            z9 = z8;
                        }
                        if (i13 != 0) {
                            z10 = false;
                        } else {
                            z10 = z4;
                        }
                        if (i15 != 0) {
                            z11 = true;
                        } else {
                            z11 = z5;
                        }
                        if (i17 != 0) {
                            z12 = false;
                        } else {
                            z12 = z6;
                        }
                        if (i19 != 0) {
                            z13 = false;
                        } else {
                            z13 = z7;
                        }
                        aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                        W1.b bVar4 = (W1.b) c0127p.l(W1.c.f5209d);
                        if (z12) {
                            f4 = 20;
                        } else {
                            f4 = 16;
                        }
                        p086x.d dVarA4 = p086x.e.a(f4);
                        if (z9) {
                            if (z10) {
                                listU = p067r2.m.u(new C0518u(aVar2.f5173b), new C0518u(aVar2.f5173b));
                            } else {
                                listU = p067r2.m.u(new C0518u(aVar2.f5179h), new C0518u(aVar2.f5180i));
                            }
                            c4 = new p009c0.C(listU, null, 0L, 9187343241974906880L, 0);
                            if (z10) {
                                jD = C0518u.f7295d;
                            } else {
                                jD = C0518u.f7295d;
                            }
                        } else if (z10) {
                            c4 = new p009c0.C(p067r2.m.u(new C0518u(aVar2.f5181j), new C0518u(aVar2.f5181j)), null, 0L, 9187343241974906880L, 0);
                            jD = aVar2.f5179h;
                        } else {
                            if (aVar2.f5172a) {
                                long j14 = C0518u.f7295d;
                                c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.14f, j14)), new C0518u(C0518u.c(0.06f, j14))), null, 0L, 9187343241974906880L, 0);
                            } else {
                                long j15 = C0518u.f7295d;
                                c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.88f, j15)), new C0518u(C0518u.c(0.52f, j15))), null, 0L, 9187343241974906880L, 0);
                            }
                            jD = aVar2.f5173b;
                        }
                        j4 = jD;
                        if (z12) {
                            f5 = 22;
                        } else if (z13) {
                            f5 = 12;
                        } else {
                            f5 = 16;
                        }
                        if (z12) {
                            f6 = 14;
                        } else if (z13) {
                            f6 = 8;
                        } else {
                            f6 = 10;
                        }
                        if (z11) {
                            f7 = 1.0f;
                        } else {
                            f7 = 0.45f;
                        }
                        V.q qVarA4 = androidx.compose.foundation.a.a(G2.a.n(p000a.a.z0(p3.l.p(qVar2, f7), z9 ? 10 : 4, dVarA4, 24), dVarA4), c4);
                        float f11 = 1;
                        c0127p.V(-1115930198);
                        if (z9) {
                            abstractC0514pE = new p009c0.S(C0518u.c(0.18f, C0518u.f7295d));
                        } else {
                            abstractC0514pE = W1.c.e(c0127p);
                        }
                        c0127p.q(false);
                        V.q qVarO4 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(p013d1.S.e(qVarA4, f11, abstractC0514pE, dVarA4), z11, null, null, aVar, 6), f5, f6);
                        p069s0.H hE4 = AbstractC0790n.e(V.b.f3665h, false);
                        i22 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N7 = c0127p.n();
                        V.q qVarD7 = V.a.d(c0127p, qVarO4);
                        InterfaceC0812k.f11355c.getClass();
                        c0810i = C0811j.f11347b;
                        c0127p.Z();
                        if (c0127p.f2058O) {
                            c0127p.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0809h c0809h11 = C0811j.f11351f;
                        C0103d.V(c0809h11, c0127p, hE4);
                        C0809h c0809h12 = C0811j.f11350e;
                        C0103d.V(c0809h12, c0127p, interfaceC0124n0N7);
                        c0809h = C0811j.f11352g;
                        if (c0127p.f2058O) {
                            p046m0.a.h(i22, c0127p, i22, c0809h);
                        } else {
                            p046m0.a.h(i22, c0127p, i22, c0809h);
                        }
                        C0809h c0809h13 = C0811j.f11349d;
                        C0103d.V(c0809h13, c0127p, qVarD7);
                        p072t.e0 e0VarB4 = p072t.d0.b(AbstractC0785i.h(8), V.b.f3671n, c0127p, 54);
                        i23 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N8 = c0127p.n();
                        V.q qVarD8 = V.a.d(c0127p, nVar);
                        c0127p.Z();
                        V.q qVar7 = qVar2;
                        if (c0127p.f2058O) {
                            c0127p.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(c0809h11, c0127p, e0VarB4);
                        C0103d.V(c0809h12, c0127p, interfaceC0124n0N8);
                        if (c0127p.f2058O) {
                            p046m0.a.h(i23, c0127p, i23, c0809h);
                        } else {
                            p046m0.a.h(i23, c0127p, i23, c0809h);
                        }
                        C0103d.V(c0809h13, c0127p, qVarD8);
                        c0127p.V(1739227575);
                        if (c0621f5 != null) {
                            if (z12) {
                                i25 = 18;
                            } else {
                                i25 = 16;
                            }
                            c5 = 14;
                            AbstractC0078n.a(c0621f5, null, androidx.compose.foundation.layout.a.t(nVar, i25), j4, c0127p, ((i21 >> 9) & 14) | 48);
                        } else {
                            c5 = 14;
                        }
                        c0127p.q(false);
                        D0.J j16 = bVar4.f5205l;
                        if (z12) {
                            jM = p3.l.L(14.5d);
                        } else {
                            jM = p3.l.M(13);
                        }
                        G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(j16, 0L, jM, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209), c0127p, i21 & 14, 3072, 57338);
                        c0127p.V(1739236812);
                        if (c0621f6 != null) {
                            long jC4 = C0518u.c(0.8f, j4);
                            if (z12) {
                                i24 = 17;
                            } else {
                                i24 = 15;
                            }
                            AbstractC0078n.a(c0621f6, null, androidx.compose.foundation.layout.a.t(nVar, i24), jC4, c0127p, ((i21 >> 12) & 14) | 48);
                        }
                        c0127p.q(false);
                        c0127p.q(true);
                        c0127p.q(true);
                        c0621f7 = c0621f5;
                        c0621f8 = c0621f6;
                        z14 = z9;
                        z15 = z10;
                        z16 = z11;
                        z17 = z12;
                        z18 = z13;
                        qVar3 = qVar7;
                    } else {
                        nVar = V.n.f3688a;
                        if (i26 != 0) {
                            qVar2 = nVar;
                        }
                        if (i7 != 0) {
                            c0621f5 = null;
                        } else {
                            c0621f5 = c0621f3;
                        }
                        if (i9 != 0) {
                            c0621f6 = null;
                        } else {
                            c0621f6 = c0621f4;
                        }
                        if (i11 != 0) {
                            z9 = false;
                        } else {
                            z9 = z8;
                        }
                        if (i13 != 0) {
                            z10 = false;
                        } else {
                            z10 = z4;
                        }
                        if (i15 != 0) {
                            z11 = true;
                        } else {
                            z11 = z5;
                        }
                        if (i17 != 0) {
                            z12 = false;
                        } else {
                            z12 = z6;
                        }
                        if (i19 != 0) {
                            z13 = false;
                        } else {
                            z13 = z7;
                        }
                        aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                        W1.b bVar5 = (W1.b) c0127p.l(W1.c.f5209d);
                        if (z12) {
                            f4 = 20;
                        } else {
                            f4 = 16;
                        }
                        p086x.d dVarA5 = p086x.e.a(f4);
                        if (z9) {
                            if (z10) {
                                listU = p067r2.m.u(new C0518u(aVar2.f5173b), new C0518u(aVar2.f5173b));
                            } else {
                                listU = p067r2.m.u(new C0518u(aVar2.f5179h), new C0518u(aVar2.f5180i));
                            }
                            c4 = new p009c0.C(listU, null, 0L, 9187343241974906880L, 0);
                            if (z10) {
                                jD = C0518u.f7295d;
                            } else {
                                jD = C0518u.f7295d;
                            }
                        } else if (z10) {
                            c4 = new p009c0.C(p067r2.m.u(new C0518u(aVar2.f5181j), new C0518u(aVar2.f5181j)), null, 0L, 9187343241974906880L, 0);
                            jD = aVar2.f5179h;
                        } else {
                            if (aVar2.f5172a) {
                                long j17 = C0518u.f7295d;
                                c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.14f, j17)), new C0518u(C0518u.c(0.06f, j17))), null, 0L, 9187343241974906880L, 0);
                            } else {
                                long j18 = C0518u.f7295d;
                                c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.88f, j18)), new C0518u(C0518u.c(0.52f, j18))), null, 0L, 9187343241974906880L, 0);
                            }
                            jD = aVar2.f5173b;
                        }
                        j4 = jD;
                        if (z12) {
                            f5 = 22;
                        } else if (z13) {
                            f5 = 12;
                        } else {
                            f5 = 16;
                        }
                        if (z12) {
                            f6 = 14;
                        } else if (z13) {
                            f6 = 8;
                        } else {
                            f6 = 10;
                        }
                        if (z11) {
                            f7 = 1.0f;
                        } else {
                            f7 = 0.45f;
                        }
                        V.q qVarA5 = androidx.compose.foundation.a.a(G2.a.n(p000a.a.z0(p3.l.p(qVar2, f7), z9 ? 10 : 4, dVarA5, 24), dVarA5), c4);
                        float f12 = 1;
                        c0127p.V(-1115930198);
                        if (z9) {
                            abstractC0514pE = new p009c0.S(C0518u.c(0.18f, C0518u.f7295d));
                        } else {
                            abstractC0514pE = W1.c.e(c0127p);
                        }
                        c0127p.q(false);
                        V.q qVarO5 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(p013d1.S.e(qVarA5, f12, abstractC0514pE, dVarA5), z11, null, null, aVar, 6), f5, f6);
                        p069s0.H hE5 = AbstractC0790n.e(V.b.f3665h, false);
                        i22 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N9 = c0127p.n();
                        V.q qVarD9 = V.a.d(c0127p, qVarO5);
                        InterfaceC0812k.f11355c.getClass();
                        c0810i = C0811j.f11347b;
                        c0127p.Z();
                        if (c0127p.f2058O) {
                            c0127p.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0809h c0809h14 = C0811j.f11351f;
                        C0103d.V(c0809h14, c0127p, hE5);
                        C0809h c0809h15 = C0811j.f11350e;
                        C0103d.V(c0809h15, c0127p, interfaceC0124n0N9);
                        c0809h = C0811j.f11352g;
                        if (c0127p.f2058O) {
                            p046m0.a.h(i22, c0127p, i22, c0809h);
                        } else {
                            p046m0.a.h(i22, c0127p, i22, c0809h);
                        }
                        C0809h c0809h16 = C0811j.f11349d;
                        C0103d.V(c0809h16, c0127p, qVarD9);
                        p072t.e0 e0VarB5 = p072t.d0.b(AbstractC0785i.h(8), V.b.f3671n, c0127p, 54);
                        i23 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N10 = c0127p.n();
                        V.q qVarD10 = V.a.d(c0127p, nVar);
                        c0127p.Z();
                        V.q qVar8 = qVar2;
                        if (c0127p.f2058O) {
                            c0127p.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(c0809h14, c0127p, e0VarB5);
                        C0103d.V(c0809h15, c0127p, interfaceC0124n0N10);
                        if (c0127p.f2058O) {
                            p046m0.a.h(i23, c0127p, i23, c0809h);
                        } else {
                            p046m0.a.h(i23, c0127p, i23, c0809h);
                        }
                        C0103d.V(c0809h16, c0127p, qVarD10);
                        c0127p.V(1739227575);
                        if (c0621f5 != null) {
                            if (z12) {
                                i25 = 18;
                            } else {
                                i25 = 16;
                            }
                            c5 = 14;
                            AbstractC0078n.a(c0621f5, null, androidx.compose.foundation.layout.a.t(nVar, i25), j4, c0127p, ((i21 >> 9) & 14) | 48);
                        } else {
                            c5 = 14;
                        }
                        c0127p.q(false);
                        D0.J j19 = bVar5.f5205l;
                        if (z12) {
                            jM = p3.l.L(14.5d);
                        } else {
                            jM = p3.l.M(13);
                        }
                        G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(j19, 0L, jM, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209), c0127p, i21 & 14, 3072, 57338);
                        c0127p.V(1739236812);
                        if (c0621f6 != null) {
                            long jC5 = C0518u.c(0.8f, j4);
                            if (z12) {
                                i24 = 17;
                            } else {
                                i24 = 15;
                            }
                            AbstractC0078n.a(c0621f6, null, androidx.compose.foundation.layout.a.t(nVar, i24), jC5, c0127p, ((i21 >> 12) & 14) | 48);
                        }
                        c0127p.q(false);
                        c0127p.q(true);
                        c0127p.q(true);
                        c0621f7 = c0621f5;
                        c0621f8 = c0621f6;
                        z14 = z9;
                        z15 = z10;
                        z16 = z11;
                        z17 = z12;
                        z18 = z13;
                        qVar3 = qVar8;
                    }
                    c0133s0U = c0127p.u();
                    if (c0133s0U != null) {
                        c0133s0U.f2101d = new D2.e() { // from class: V1.v0
                            @Override // D2.e
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iZ = C0103d.Z(i4 | 1);
                                boolean z19 = z18;
                                C0.j(str, aVar, qVar3, c0621f7, c0621f8, z14, z15, z16, z17, z19, (C0127p) obj, iZ, i5);
                                return p064q2.y.f10150a;
                            }
                        };
                    }
                }
                i6 |= 196608;
                z8 = z3;
                i13 = i5 & 64;
                if (i13 != 0) {
                    i6 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (c0127p.h(z4)) {
                        i14 = ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i14 = 524288;
                    }
                    i6 |= i14;
                }
                i15 = i5 & 128;
                if (i15 != 0) {
                    i6 |= 12582912;
                } else if ((i4 & 12582912) == 0) {
                    if (c0127p.h(z5)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i6 |= i16;
                }
                i17 = i5 & 256;
                if (i17 != 0) {
                    i6 |= 100663296;
                } else if ((i4 & 100663296) == 0) {
                    if (c0127p.h(z6)) {
                        i18 = androidx.media3.common.C.BUFFER_FLAG_NOT_DEPENDED_ON;
                    } else {
                        i18 = 33554432;
                    }
                    i6 |= i18;
                }
                i19 = i5 & 512;
                if (i19 != 0) {
                    i6 |= 805306368;
                } else if ((i4 & 805306368) == 0) {
                    if (c0127p.h(z7)) {
                        i20 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                    } else {
                        i20 = 268435456;
                    }
                    i6 |= i20;
                }
                i21 = i6;
                if ((i21 & 306783379) == 306783378) {
                    nVar = V.n.f3688a;
                    if (i26 != 0) {
                        qVar2 = nVar;
                    }
                    if (i7 != 0) {
                        c0621f5 = null;
                    } else {
                        c0621f5 = c0621f3;
                    }
                    if (i9 != 0) {
                        c0621f6 = null;
                    } else {
                        c0621f6 = c0621f4;
                    }
                    if (i11 != 0) {
                        z9 = false;
                    } else {
                        z9 = z8;
                    }
                    if (i13 != 0) {
                        z10 = false;
                    } else {
                        z10 = z4;
                    }
                    if (i15 != 0) {
                        z11 = true;
                    } else {
                        z11 = z5;
                    }
                    if (i17 != 0) {
                        z12 = false;
                    } else {
                        z12 = z6;
                    }
                    if (i19 != 0) {
                        z13 = false;
                    } else {
                        z13 = z7;
                    }
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    W1.b bVar6 = (W1.b) c0127p.l(W1.c.f5209d);
                    if (z12) {
                        f4 = 20;
                    } else {
                        f4 = 16;
                    }
                    p086x.d dVarA6 = p086x.e.a(f4);
                    if (z9) {
                        if (z10) {
                            listU = p067r2.m.u(new C0518u(aVar2.f5173b), new C0518u(aVar2.f5173b));
                        } else {
                            listU = p067r2.m.u(new C0518u(aVar2.f5179h), new C0518u(aVar2.f5180i));
                        }
                        c4 = new p009c0.C(listU, null, 0L, 9187343241974906880L, 0);
                        if (z10) {
                            jD = C0518u.f7295d;
                        } else {
                            jD = C0518u.f7295d;
                        }
                    } else if (z10) {
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(aVar2.f5181j), new C0518u(aVar2.f5181j)), null, 0L, 9187343241974906880L, 0);
                        jD = aVar2.f5179h;
                    } else {
                        if (aVar2.f5172a) {
                            long j110 = C0518u.f7295d;
                            c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.14f, j110)), new C0518u(C0518u.c(0.06f, j110))), null, 0L, 9187343241974906880L, 0);
                        } else {
                            long j111 = C0518u.f7295d;
                            c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.88f, j111)), new C0518u(C0518u.c(0.52f, j111))), null, 0L, 9187343241974906880L, 0);
                        }
                        jD = aVar2.f5173b;
                    }
                    j4 = jD;
                    if (z12) {
                        f5 = 22;
                    } else if (z13) {
                        f5 = 12;
                    } else {
                        f5 = 16;
                    }
                    if (z12) {
                        f6 = 14;
                    } else if (z13) {
                        f6 = 8;
                    } else {
                        f6 = 10;
                    }
                    if (z11) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.45f;
                    }
                    V.q qVarA6 = androidx.compose.foundation.a.a(G2.a.n(p000a.a.z0(p3.l.p(qVar2, f7), z9 ? 10 : 4, dVarA6, 24), dVarA6), c4);
                    float f13 = 1;
                    c0127p.V(-1115930198);
                    if (z9) {
                        abstractC0514pE = new p009c0.S(C0518u.c(0.18f, C0518u.f7295d));
                    } else {
                        abstractC0514pE = W1.c.e(c0127p);
                    }
                    c0127p.q(false);
                    V.q qVarO6 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(p013d1.S.e(qVarA6, f13, abstractC0514pE, dVarA6), z11, null, null, aVar, 6), f5, f6);
                    p069s0.H hE6 = AbstractC0790n.e(V.b.f3665h, false);
                    i22 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N11 = c0127p.n();
                    V.q qVarD11 = V.a.d(c0127p, qVarO6);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0809h c0809h17 = C0811j.f11351f;
                    C0103d.V(c0809h17, c0127p, hE6);
                    C0809h c0809h18 = C0811j.f11350e;
                    C0103d.V(c0809h18, c0127p, interfaceC0124n0N11);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i22, c0127p, i22, c0809h);
                    } else {
                        p046m0.a.h(i22, c0127p, i22, c0809h);
                    }
                    C0809h c0809h19 = C0811j.f11349d;
                    C0103d.V(c0809h19, c0127p, qVarD11);
                    p072t.e0 e0VarB6 = p072t.d0.b(AbstractC0785i.h(8), V.b.f3671n, c0127p, 54);
                    i23 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N12 = c0127p.n();
                    V.q qVarD12 = V.a.d(c0127p, nVar);
                    c0127p.Z();
                    V.q qVar9 = qVar2;
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h17, c0127p, e0VarB6);
                    C0103d.V(c0809h18, c0127p, interfaceC0124n0N12);
                    if (c0127p.f2058O) {
                        p046m0.a.h(i23, c0127p, i23, c0809h);
                    } else {
                        p046m0.a.h(i23, c0127p, i23, c0809h);
                    }
                    C0103d.V(c0809h19, c0127p, qVarD12);
                    c0127p.V(1739227575);
                    if (c0621f5 != null) {
                        if (z12) {
                            i25 = 18;
                        } else {
                            i25 = 16;
                        }
                        c5 = 14;
                        AbstractC0078n.a(c0621f5, null, androidx.compose.foundation.layout.a.t(nVar, i25), j4, c0127p, ((i21 >> 9) & 14) | 48);
                    } else {
                        c5 = 14;
                    }
                    c0127p.q(false);
                    D0.J j112 = bVar6.f5205l;
                    if (z12) {
                        jM = p3.l.L(14.5d);
                    } else {
                        jM = p3.l.M(13);
                    }
                    G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(j112, 0L, jM, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209), c0127p, i21 & 14, 3072, 57338);
                    c0127p.V(1739236812);
                    if (c0621f6 != null) {
                        long jC6 = C0518u.c(0.8f, j4);
                        if (z12) {
                            i24 = 17;
                        } else {
                            i24 = 15;
                        }
                        AbstractC0078n.a(c0621f6, null, androidx.compose.foundation.layout.a.t(nVar, i24), jC6, c0127p, ((i21 >> 12) & 14) | 48);
                    }
                    c0127p.q(false);
                    c0127p.q(true);
                    c0127p.q(true);
                    c0621f7 = c0621f5;
                    c0621f8 = c0621f6;
                    z14 = z9;
                    z15 = z10;
                    z16 = z11;
                    z17 = z12;
                    z18 = z13;
                    qVar3 = qVar9;
                } else {
                    nVar = V.n.f3688a;
                    if (i26 != 0) {
                        qVar2 = nVar;
                    }
                    if (i7 != 0) {
                        c0621f5 = null;
                    } else {
                        c0621f5 = c0621f3;
                    }
                    if (i9 != 0) {
                        c0621f6 = null;
                    } else {
                        c0621f6 = c0621f4;
                    }
                    if (i11 != 0) {
                        z9 = false;
                    } else {
                        z9 = z8;
                    }
                    if (i13 != 0) {
                        z10 = false;
                    } else {
                        z10 = z4;
                    }
                    if (i15 != 0) {
                        z11 = true;
                    } else {
                        z11 = z5;
                    }
                    if (i17 != 0) {
                        z12 = false;
                    } else {
                        z12 = z6;
                    }
                    if (i19 != 0) {
                        z13 = false;
                    } else {
                        z13 = z7;
                    }
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    W1.b bVar7 = (W1.b) c0127p.l(W1.c.f5209d);
                    if (z12) {
                        f4 = 20;
                    } else {
                        f4 = 16;
                    }
                    p086x.d dVarA7 = p086x.e.a(f4);
                    if (z9) {
                        if (z10) {
                            listU = p067r2.m.u(new C0518u(aVar2.f5173b), new C0518u(aVar2.f5173b));
                        } else {
                            listU = p067r2.m.u(new C0518u(aVar2.f5179h), new C0518u(aVar2.f5180i));
                        }
                        c4 = new p009c0.C(listU, null, 0L, 9187343241974906880L, 0);
                        if (z10) {
                            jD = C0518u.f7295d;
                        } else {
                            jD = C0518u.f7295d;
                        }
                    } else if (z10) {
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(aVar2.f5181j), new C0518u(aVar2.f5181j)), null, 0L, 9187343241974906880L, 0);
                        jD = aVar2.f5179h;
                    } else {
                        if (aVar2.f5172a) {
                            long j113 = C0518u.f7295d;
                            c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.14f, j113)), new C0518u(C0518u.c(0.06f, j113))), null, 0L, 9187343241974906880L, 0);
                        } else {
                            long j114 = C0518u.f7295d;
                            c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.88f, j114)), new C0518u(C0518u.c(0.52f, j114))), null, 0L, 9187343241974906880L, 0);
                        }
                        jD = aVar2.f5173b;
                    }
                    j4 = jD;
                    if (z12) {
                        f5 = 22;
                    } else if (z13) {
                        f5 = 12;
                    } else {
                        f5 = 16;
                    }
                    if (z12) {
                        f6 = 14;
                    } else if (z13) {
                        f6 = 8;
                    } else {
                        f6 = 10;
                    }
                    if (z11) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.45f;
                    }
                    V.q qVarA7 = androidx.compose.foundation.a.a(G2.a.n(p000a.a.z0(p3.l.p(qVar2, f7), z9 ? 10 : 4, dVarA7, 24), dVarA7), c4);
                    float f14 = 1;
                    c0127p.V(-1115930198);
                    if (z9) {
                        abstractC0514pE = new p009c0.S(C0518u.c(0.18f, C0518u.f7295d));
                    } else {
                        abstractC0514pE = W1.c.e(c0127p);
                    }
                    c0127p.q(false);
                    V.q qVarO7 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(p013d1.S.e(qVarA7, f14, abstractC0514pE, dVarA7), z11, null, null, aVar, 6), f5, f6);
                    p069s0.H hE7 = AbstractC0790n.e(V.b.f3665h, false);
                    i22 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N13 = c0127p.n();
                    V.q qVarD13 = V.a.d(c0127p, qVarO7);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0809h c0809h110 = C0811j.f11351f;
                    C0103d.V(c0809h110, c0127p, hE7);
                    C0809h c0809h111 = C0811j.f11350e;
                    C0103d.V(c0809h111, c0127p, interfaceC0124n0N13);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i22, c0127p, i22, c0809h);
                    } else {
                        p046m0.a.h(i22, c0127p, i22, c0809h);
                    }
                    C0809h c0809h112 = C0811j.f11349d;
                    C0103d.V(c0809h112, c0127p, qVarD13);
                    p072t.e0 e0VarB7 = p072t.d0.b(AbstractC0785i.h(8), V.b.f3671n, c0127p, 54);
                    i23 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N14 = c0127p.n();
                    V.q qVarD14 = V.a.d(c0127p, nVar);
                    c0127p.Z();
                    V.q qVar10 = qVar2;
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h110, c0127p, e0VarB7);
                    C0103d.V(c0809h111, c0127p, interfaceC0124n0N14);
                    if (c0127p.f2058O) {
                        p046m0.a.h(i23, c0127p, i23, c0809h);
                    } else {
                        p046m0.a.h(i23, c0127p, i23, c0809h);
                    }
                    C0103d.V(c0809h112, c0127p, qVarD14);
                    c0127p.V(1739227575);
                    if (c0621f5 != null) {
                        if (z12) {
                            i25 = 18;
                        } else {
                            i25 = 16;
                        }
                        c5 = 14;
                        AbstractC0078n.a(c0621f5, null, androidx.compose.foundation.layout.a.t(nVar, i25), j4, c0127p, ((i21 >> 9) & 14) | 48);
                    } else {
                        c5 = 14;
                    }
                    c0127p.q(false);
                    D0.J j115 = bVar7.f5205l;
                    if (z12) {
                        jM = p3.l.L(14.5d);
                    } else {
                        jM = p3.l.M(13);
                    }
                    G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(j115, 0L, jM, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209), c0127p, i21 & 14, 3072, 57338);
                    c0127p.V(1739236812);
                    if (c0621f6 != null) {
                        long jC7 = C0518u.c(0.8f, j4);
                        if (z12) {
                            i24 = 17;
                        } else {
                            i24 = 15;
                        }
                        AbstractC0078n.a(c0621f6, null, androidx.compose.foundation.layout.a.t(nVar, i24), jC7, c0127p, ((i21 >> 12) & 14) | 48);
                    }
                    c0127p.q(false);
                    c0127p.q(true);
                    c0127p.q(true);
                    c0621f7 = c0621f5;
                    c0621f8 = c0621f6;
                    z14 = z9;
                    z15 = z10;
                    z16 = z11;
                    z17 = z12;
                    z18 = z13;
                    qVar3 = qVar10;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new D2.e() { // from class: V1.v0
                        @Override // D2.e
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iZ = C0103d.Z(i4 | 1);
                            boolean z19 = z18;
                            C0.j(str, aVar, qVar3, c0621f7, c0621f8, z14, z15, z16, z17, z19, (C0127p) obj, iZ, i5);
                            return p064q2.y.f10150a;
                        }
                    };
                }
            }
            i6 |= 3072;
            c0621f3 = c0621f;
            i9 = i5 & 16;
            if (i9 != 0) {
                if ((i4 & 24576) == 0) {
                    c0621f4 = c0621f2;
                    if (c0127p.g(c0621f4)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i6 |= i10;
                }
                i11 = i5 & 32;
                if (i11 != 0) {
                    if ((196608 & i4) == 0) {
                        z8 = z3;
                        if (c0127p.h(z8)) {
                            i12 = 131072;
                        } else {
                            i12 = androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i6 |= i12;
                    }
                    i13 = i5 & 64;
                    if (i13 != 0) {
                        i6 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (c0127p.h(z4)) {
                            i14 = ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i14 = 524288;
                        }
                        i6 |= i14;
                    }
                    i15 = i5 & 128;
                    if (i15 != 0) {
                        i6 |= 12582912;
                    } else if ((i4 & 12582912) == 0) {
                        if (c0127p.h(z5)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i6 |= i16;
                    }
                    i17 = i5 & 256;
                    if (i17 != 0) {
                        i6 |= 100663296;
                    } else if ((i4 & 100663296) == 0) {
                        if (c0127p.h(z6)) {
                            i18 = androidx.media3.common.C.BUFFER_FLAG_NOT_DEPENDED_ON;
                        } else {
                            i18 = 33554432;
                        }
                        i6 |= i18;
                    }
                    i19 = i5 & 512;
                    if (i19 != 0) {
                        i6 |= 805306368;
                    } else if ((i4 & 805306368) == 0) {
                        if (c0127p.h(z7)) {
                            i20 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                        } else {
                            i20 = 268435456;
                        }
                        i6 |= i20;
                    }
                    i21 = i6;
                    if ((i21 & 306783379) == 306783378) {
                        nVar = V.n.f3688a;
                        if (i26 != 0) {
                            qVar2 = nVar;
                        }
                        if (i7 != 0) {
                            c0621f5 = null;
                        } else {
                            c0621f5 = c0621f3;
                        }
                        if (i9 != 0) {
                            c0621f6 = null;
                        } else {
                            c0621f6 = c0621f4;
                        }
                        if (i11 != 0) {
                            z9 = false;
                        } else {
                            z9 = z8;
                        }
                        if (i13 != 0) {
                            z10 = false;
                        } else {
                            z10 = z4;
                        }
                        if (i15 != 0) {
                            z11 = true;
                        } else {
                            z11 = z5;
                        }
                        if (i17 != 0) {
                            z12 = false;
                        } else {
                            z12 = z6;
                        }
                        if (i19 != 0) {
                            z13 = false;
                        } else {
                            z13 = z7;
                        }
                        aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                        W1.b bVar8 = (W1.b) c0127p.l(W1.c.f5209d);
                        if (z12) {
                            f4 = 20;
                        } else {
                            f4 = 16;
                        }
                        p086x.d dVarA8 = p086x.e.a(f4);
                        if (z9) {
                            if (z10) {
                                listU = p067r2.m.u(new C0518u(aVar2.f5173b), new C0518u(aVar2.f5173b));
                            } else {
                                listU = p067r2.m.u(new C0518u(aVar2.f5179h), new C0518u(aVar2.f5180i));
                            }
                            c4 = new p009c0.C(listU, null, 0L, 9187343241974906880L, 0);
                            if (z10) {
                                jD = C0518u.f7295d;
                            } else {
                                jD = C0518u.f7295d;
                            }
                        } else if (z10) {
                            c4 = new p009c0.C(p067r2.m.u(new C0518u(aVar2.f5181j), new C0518u(aVar2.f5181j)), null, 0L, 9187343241974906880L, 0);
                            jD = aVar2.f5179h;
                        } else {
                            if (aVar2.f5172a) {
                                long j116 = C0518u.f7295d;
                                c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.14f, j116)), new C0518u(C0518u.c(0.06f, j116))), null, 0L, 9187343241974906880L, 0);
                            } else {
                                long j117 = C0518u.f7295d;
                                c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.88f, j117)), new C0518u(C0518u.c(0.52f, j117))), null, 0L, 9187343241974906880L, 0);
                            }
                            jD = aVar2.f5173b;
                        }
                        j4 = jD;
                        if (z12) {
                            f5 = 22;
                        } else if (z13) {
                            f5 = 12;
                        } else {
                            f5 = 16;
                        }
                        if (z12) {
                            f6 = 14;
                        } else if (z13) {
                            f6 = 8;
                        } else {
                            f6 = 10;
                        }
                        if (z11) {
                            f7 = 1.0f;
                        } else {
                            f7 = 0.45f;
                        }
                        V.q qVarA8 = androidx.compose.foundation.a.a(G2.a.n(p000a.a.z0(p3.l.p(qVar2, f7), z9 ? 10 : 4, dVarA8, 24), dVarA8), c4);
                        float f15 = 1;
                        c0127p.V(-1115930198);
                        if (z9) {
                            abstractC0514pE = new p009c0.S(C0518u.c(0.18f, C0518u.f7295d));
                        } else {
                            abstractC0514pE = W1.c.e(c0127p);
                        }
                        c0127p.q(false);
                        V.q qVarO8 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(p013d1.S.e(qVarA8, f15, abstractC0514pE, dVarA8), z11, null, null, aVar, 6), f5, f6);
                        p069s0.H hE8 = AbstractC0790n.e(V.b.f3665h, false);
                        i22 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N15 = c0127p.n();
                        V.q qVarD15 = V.a.d(c0127p, qVarO8);
                        InterfaceC0812k.f11355c.getClass();
                        c0810i = C0811j.f11347b;
                        c0127p.Z();
                        if (c0127p.f2058O) {
                            c0127p.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0809h c0809h113 = C0811j.f11351f;
                        C0103d.V(c0809h113, c0127p, hE8);
                        C0809h c0809h114 = C0811j.f11350e;
                        C0103d.V(c0809h114, c0127p, interfaceC0124n0N15);
                        c0809h = C0811j.f11352g;
                        if (c0127p.f2058O) {
                            p046m0.a.h(i22, c0127p, i22, c0809h);
                        } else {
                            p046m0.a.h(i22, c0127p, i22, c0809h);
                        }
                        C0809h c0809h115 = C0811j.f11349d;
                        C0103d.V(c0809h115, c0127p, qVarD15);
                        p072t.e0 e0VarB8 = p072t.d0.b(AbstractC0785i.h(8), V.b.f3671n, c0127p, 54);
                        i23 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N16 = c0127p.n();
                        V.q qVarD16 = V.a.d(c0127p, nVar);
                        c0127p.Z();
                        V.q qVar11 = qVar2;
                        if (c0127p.f2058O) {
                            c0127p.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(c0809h113, c0127p, e0VarB8);
                        C0103d.V(c0809h114, c0127p, interfaceC0124n0N16);
                        if (c0127p.f2058O) {
                            p046m0.a.h(i23, c0127p, i23, c0809h);
                        } else {
                            p046m0.a.h(i23, c0127p, i23, c0809h);
                        }
                        C0103d.V(c0809h115, c0127p, qVarD16);
                        c0127p.V(1739227575);
                        if (c0621f5 != null) {
                            if (z12) {
                                i25 = 18;
                            } else {
                                i25 = 16;
                            }
                            c5 = 14;
                            AbstractC0078n.a(c0621f5, null, androidx.compose.foundation.layout.a.t(nVar, i25), j4, c0127p, ((i21 >> 9) & 14) | 48);
                        } else {
                            c5 = 14;
                        }
                        c0127p.q(false);
                        D0.J j118 = bVar8.f5205l;
                        if (z12) {
                            jM = p3.l.L(14.5d);
                        } else {
                            jM = p3.l.M(13);
                        }
                        G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(j118, 0L, jM, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209), c0127p, i21 & 14, 3072, 57338);
                        c0127p.V(1739236812);
                        if (c0621f6 != null) {
                            long jC8 = C0518u.c(0.8f, j4);
                            if (z12) {
                                i24 = 17;
                            } else {
                                i24 = 15;
                            }
                            AbstractC0078n.a(c0621f6, null, androidx.compose.foundation.layout.a.t(nVar, i24), jC8, c0127p, ((i21 >> 12) & 14) | 48);
                        }
                        c0127p.q(false);
                        c0127p.q(true);
                        c0127p.q(true);
                        c0621f7 = c0621f5;
                        c0621f8 = c0621f6;
                        z14 = z9;
                        z15 = z10;
                        z16 = z11;
                        z17 = z12;
                        z18 = z13;
                        qVar3 = qVar11;
                    } else {
                        nVar = V.n.f3688a;
                        if (i26 != 0) {
                            qVar2 = nVar;
                        }
                        if (i7 != 0) {
                            c0621f5 = null;
                        } else {
                            c0621f5 = c0621f3;
                        }
                        if (i9 != 0) {
                            c0621f6 = null;
                        } else {
                            c0621f6 = c0621f4;
                        }
                        if (i11 != 0) {
                            z9 = false;
                        } else {
                            z9 = z8;
                        }
                        if (i13 != 0) {
                            z10 = false;
                        } else {
                            z10 = z4;
                        }
                        if (i15 != 0) {
                            z11 = true;
                        } else {
                            z11 = z5;
                        }
                        if (i17 != 0) {
                            z12 = false;
                        } else {
                            z12 = z6;
                        }
                        if (i19 != 0) {
                            z13 = false;
                        } else {
                            z13 = z7;
                        }
                        aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                        W1.b bVar9 = (W1.b) c0127p.l(W1.c.f5209d);
                        if (z12) {
                            f4 = 20;
                        } else {
                            f4 = 16;
                        }
                        p086x.d dVarA9 = p086x.e.a(f4);
                        if (z9) {
                            if (z10) {
                                listU = p067r2.m.u(new C0518u(aVar2.f5173b), new C0518u(aVar2.f5173b));
                            } else {
                                listU = p067r2.m.u(new C0518u(aVar2.f5179h), new C0518u(aVar2.f5180i));
                            }
                            c4 = new p009c0.C(listU, null, 0L, 9187343241974906880L, 0);
                            if (z10) {
                                jD = C0518u.f7295d;
                            } else {
                                jD = C0518u.f7295d;
                            }
                        } else if (z10) {
                            c4 = new p009c0.C(p067r2.m.u(new C0518u(aVar2.f5181j), new C0518u(aVar2.f5181j)), null, 0L, 9187343241974906880L, 0);
                            jD = aVar2.f5179h;
                        } else {
                            if (aVar2.f5172a) {
                                long j119 = C0518u.f7295d;
                                c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.14f, j119)), new C0518u(C0518u.c(0.06f, j119))), null, 0L, 9187343241974906880L, 0);
                            } else {
                                long j1110 = C0518u.f7295d;
                                c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.88f, j1110)), new C0518u(C0518u.c(0.52f, j1110))), null, 0L, 9187343241974906880L, 0);
                            }
                            jD = aVar2.f5173b;
                        }
                        j4 = jD;
                        if (z12) {
                            f5 = 22;
                        } else if (z13) {
                            f5 = 12;
                        } else {
                            f5 = 16;
                        }
                        if (z12) {
                            f6 = 14;
                        } else if (z13) {
                            f6 = 8;
                        } else {
                            f6 = 10;
                        }
                        if (z11) {
                            f7 = 1.0f;
                        } else {
                            f7 = 0.45f;
                        }
                        V.q qVarA9 = androidx.compose.foundation.a.a(G2.a.n(p000a.a.z0(p3.l.p(qVar2, f7), z9 ? 10 : 4, dVarA9, 24), dVarA9), c4);
                        float f16 = 1;
                        c0127p.V(-1115930198);
                        if (z9) {
                            abstractC0514pE = new p009c0.S(C0518u.c(0.18f, C0518u.f7295d));
                        } else {
                            abstractC0514pE = W1.c.e(c0127p);
                        }
                        c0127p.q(false);
                        V.q qVarO9 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(p013d1.S.e(qVarA9, f16, abstractC0514pE, dVarA9), z11, null, null, aVar, 6), f5, f6);
                        p069s0.H hE9 = AbstractC0790n.e(V.b.f3665h, false);
                        i22 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N17 = c0127p.n();
                        V.q qVarD17 = V.a.d(c0127p, qVarO9);
                        InterfaceC0812k.f11355c.getClass();
                        c0810i = C0811j.f11347b;
                        c0127p.Z();
                        if (c0127p.f2058O) {
                            c0127p.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0809h c0809h116 = C0811j.f11351f;
                        C0103d.V(c0809h116, c0127p, hE9);
                        C0809h c0809h117 = C0811j.f11350e;
                        C0103d.V(c0809h117, c0127p, interfaceC0124n0N17);
                        c0809h = C0811j.f11352g;
                        if (c0127p.f2058O) {
                            p046m0.a.h(i22, c0127p, i22, c0809h);
                        } else {
                            p046m0.a.h(i22, c0127p, i22, c0809h);
                        }
                        C0809h c0809h118 = C0811j.f11349d;
                        C0103d.V(c0809h118, c0127p, qVarD17);
                        p072t.e0 e0VarB9 = p072t.d0.b(AbstractC0785i.h(8), V.b.f3671n, c0127p, 54);
                        i23 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N18 = c0127p.n();
                        V.q qVarD18 = V.a.d(c0127p, nVar);
                        c0127p.Z();
                        V.q qVar12 = qVar2;
                        if (c0127p.f2058O) {
                            c0127p.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(c0809h116, c0127p, e0VarB9);
                        C0103d.V(c0809h117, c0127p, interfaceC0124n0N18);
                        if (c0127p.f2058O) {
                            p046m0.a.h(i23, c0127p, i23, c0809h);
                        } else {
                            p046m0.a.h(i23, c0127p, i23, c0809h);
                        }
                        C0103d.V(c0809h118, c0127p, qVarD18);
                        c0127p.V(1739227575);
                        if (c0621f5 != null) {
                            if (z12) {
                                i25 = 18;
                            } else {
                                i25 = 16;
                            }
                            c5 = 14;
                            AbstractC0078n.a(c0621f5, null, androidx.compose.foundation.layout.a.t(nVar, i25), j4, c0127p, ((i21 >> 9) & 14) | 48);
                        } else {
                            c5 = 14;
                        }
                        c0127p.q(false);
                        D0.J j1111 = bVar9.f5205l;
                        if (z12) {
                            jM = p3.l.L(14.5d);
                        } else {
                            jM = p3.l.M(13);
                        }
                        G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(j1111, 0L, jM, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209), c0127p, i21 & 14, 3072, 57338);
                        c0127p.V(1739236812);
                        if (c0621f6 != null) {
                            long jC9 = C0518u.c(0.8f, j4);
                            if (z12) {
                                i24 = 17;
                            } else {
                                i24 = 15;
                            }
                            AbstractC0078n.a(c0621f6, null, androidx.compose.foundation.layout.a.t(nVar, i24), jC9, c0127p, ((i21 >> 12) & 14) | 48);
                        }
                        c0127p.q(false);
                        c0127p.q(true);
                        c0127p.q(true);
                        c0621f7 = c0621f5;
                        c0621f8 = c0621f6;
                        z14 = z9;
                        z15 = z10;
                        z16 = z11;
                        z17 = z12;
                        z18 = z13;
                        qVar3 = qVar12;
                    }
                    c0133s0U = c0127p.u();
                    if (c0133s0U != null) {
                        c0133s0U.f2101d = new D2.e() { // from class: V1.v0
                            @Override // D2.e
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iZ = C0103d.Z(i4 | 1);
                                boolean z19 = z18;
                                C0.j(str, aVar, qVar3, c0621f7, c0621f8, z14, z15, z16, z17, z19, (C0127p) obj, iZ, i5);
                                return p064q2.y.f10150a;
                            }
                        };
                    }
                }
                i6 |= 196608;
                z8 = z3;
                i13 = i5 & 64;
                if (i13 != 0) {
                    i6 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (c0127p.h(z4)) {
                        i14 = ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i14 = 524288;
                    }
                    i6 |= i14;
                }
                i15 = i5 & 128;
                if (i15 != 0) {
                    i6 |= 12582912;
                } else if ((i4 & 12582912) == 0) {
                    if (c0127p.h(z5)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i6 |= i16;
                }
                i17 = i5 & 256;
                if (i17 != 0) {
                    i6 |= 100663296;
                } else if ((i4 & 100663296) == 0) {
                    if (c0127p.h(z6)) {
                        i18 = androidx.media3.common.C.BUFFER_FLAG_NOT_DEPENDED_ON;
                    } else {
                        i18 = 33554432;
                    }
                    i6 |= i18;
                }
                i19 = i5 & 512;
                if (i19 != 0) {
                    i6 |= 805306368;
                } else if ((i4 & 805306368) == 0) {
                    if (c0127p.h(z7)) {
                        i20 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                    } else {
                        i20 = 268435456;
                    }
                    i6 |= i20;
                }
                i21 = i6;
                if ((i21 & 306783379) == 306783378) {
                    nVar = V.n.f3688a;
                    if (i26 != 0) {
                        qVar2 = nVar;
                    }
                    if (i7 != 0) {
                        c0621f5 = null;
                    } else {
                        c0621f5 = c0621f3;
                    }
                    if (i9 != 0) {
                        c0621f6 = null;
                    } else {
                        c0621f6 = c0621f4;
                    }
                    if (i11 != 0) {
                        z9 = false;
                    } else {
                        z9 = z8;
                    }
                    if (i13 != 0) {
                        z10 = false;
                    } else {
                        z10 = z4;
                    }
                    if (i15 != 0) {
                        z11 = true;
                    } else {
                        z11 = z5;
                    }
                    if (i17 != 0) {
                        z12 = false;
                    } else {
                        z12 = z6;
                    }
                    if (i19 != 0) {
                        z13 = false;
                    } else {
                        z13 = z7;
                    }
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    W1.b bVar10 = (W1.b) c0127p.l(W1.c.f5209d);
                    if (z12) {
                        f4 = 20;
                    } else {
                        f4 = 16;
                    }
                    p086x.d dVarA10 = p086x.e.a(f4);
                    if (z9) {
                        if (z10) {
                            listU = p067r2.m.u(new C0518u(aVar2.f5173b), new C0518u(aVar2.f5173b));
                        } else {
                            listU = p067r2.m.u(new C0518u(aVar2.f5179h), new C0518u(aVar2.f5180i));
                        }
                        c4 = new p009c0.C(listU, null, 0L, 9187343241974906880L, 0);
                        if (z10) {
                            jD = C0518u.f7295d;
                        } else {
                            jD = C0518u.f7295d;
                        }
                    } else if (z10) {
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(aVar2.f5181j), new C0518u(aVar2.f5181j)), null, 0L, 9187343241974906880L, 0);
                        jD = aVar2.f5179h;
                    } else {
                        if (aVar2.f5172a) {
                            long j1112 = C0518u.f7295d;
                            c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.14f, j1112)), new C0518u(C0518u.c(0.06f, j1112))), null, 0L, 9187343241974906880L, 0);
                        } else {
                            long j1113 = C0518u.f7295d;
                            c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.88f, j1113)), new C0518u(C0518u.c(0.52f, j1113))), null, 0L, 9187343241974906880L, 0);
                        }
                        jD = aVar2.f5173b;
                    }
                    j4 = jD;
                    if (z12) {
                        f5 = 22;
                    } else if (z13) {
                        f5 = 12;
                    } else {
                        f5 = 16;
                    }
                    if (z12) {
                        f6 = 14;
                    } else if (z13) {
                        f6 = 8;
                    } else {
                        f6 = 10;
                    }
                    if (z11) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.45f;
                    }
                    V.q qVarA10 = androidx.compose.foundation.a.a(G2.a.n(p000a.a.z0(p3.l.p(qVar2, f7), z9 ? 10 : 4, dVarA10, 24), dVarA10), c4);
                    float f17 = 1;
                    c0127p.V(-1115930198);
                    if (z9) {
                        abstractC0514pE = new p009c0.S(C0518u.c(0.18f, C0518u.f7295d));
                    } else {
                        abstractC0514pE = W1.c.e(c0127p);
                    }
                    c0127p.q(false);
                    V.q qVarO10 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(p013d1.S.e(qVarA10, f17, abstractC0514pE, dVarA10), z11, null, null, aVar, 6), f5, f6);
                    p069s0.H hE10 = AbstractC0790n.e(V.b.f3665h, false);
                    i22 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N19 = c0127p.n();
                    V.q qVarD19 = V.a.d(c0127p, qVarO10);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0809h c0809h119 = C0811j.f11351f;
                    C0103d.V(c0809h119, c0127p, hE10);
                    C0809h c0809h1110 = C0811j.f11350e;
                    C0103d.V(c0809h1110, c0127p, interfaceC0124n0N19);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i22, c0127p, i22, c0809h);
                    } else {
                        p046m0.a.h(i22, c0127p, i22, c0809h);
                    }
                    C0809h c0809h1111 = C0811j.f11349d;
                    C0103d.V(c0809h1111, c0127p, qVarD19);
                    p072t.e0 e0VarB10 = p072t.d0.b(AbstractC0785i.h(8), V.b.f3671n, c0127p, 54);
                    i23 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N110 = c0127p.n();
                    V.q qVarD110 = V.a.d(c0127p, nVar);
                    c0127p.Z();
                    V.q qVar13 = qVar2;
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h119, c0127p, e0VarB10);
                    C0103d.V(c0809h1110, c0127p, interfaceC0124n0N110);
                    if (c0127p.f2058O) {
                        p046m0.a.h(i23, c0127p, i23, c0809h);
                    } else {
                        p046m0.a.h(i23, c0127p, i23, c0809h);
                    }
                    C0103d.V(c0809h1111, c0127p, qVarD110);
                    c0127p.V(1739227575);
                    if (c0621f5 != null) {
                        if (z12) {
                            i25 = 18;
                        } else {
                            i25 = 16;
                        }
                        c5 = 14;
                        AbstractC0078n.a(c0621f5, null, androidx.compose.foundation.layout.a.t(nVar, i25), j4, c0127p, ((i21 >> 9) & 14) | 48);
                    } else {
                        c5 = 14;
                    }
                    c0127p.q(false);
                    D0.J j1114 = bVar10.f5205l;
                    if (z12) {
                        jM = p3.l.L(14.5d);
                    } else {
                        jM = p3.l.M(13);
                    }
                    G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(j1114, 0L, jM, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209), c0127p, i21 & 14, 3072, 57338);
                    c0127p.V(1739236812);
                    if (c0621f6 != null) {
                        long jC10 = C0518u.c(0.8f, j4);
                        if (z12) {
                            i24 = 17;
                        } else {
                            i24 = 15;
                        }
                        AbstractC0078n.a(c0621f6, null, androidx.compose.foundation.layout.a.t(nVar, i24), jC10, c0127p, ((i21 >> 12) & 14) | 48);
                    }
                    c0127p.q(false);
                    c0127p.q(true);
                    c0127p.q(true);
                    c0621f7 = c0621f5;
                    c0621f8 = c0621f6;
                    z14 = z9;
                    z15 = z10;
                    z16 = z11;
                    z17 = z12;
                    z18 = z13;
                    qVar3 = qVar13;
                } else {
                    nVar = V.n.f3688a;
                    if (i26 != 0) {
                        qVar2 = nVar;
                    }
                    if (i7 != 0) {
                        c0621f5 = null;
                    } else {
                        c0621f5 = c0621f3;
                    }
                    if (i9 != 0) {
                        c0621f6 = null;
                    } else {
                        c0621f6 = c0621f4;
                    }
                    if (i11 != 0) {
                        z9 = false;
                    } else {
                        z9 = z8;
                    }
                    if (i13 != 0) {
                        z10 = false;
                    } else {
                        z10 = z4;
                    }
                    if (i15 != 0) {
                        z11 = true;
                    } else {
                        z11 = z5;
                    }
                    if (i17 != 0) {
                        z12 = false;
                    } else {
                        z12 = z6;
                    }
                    if (i19 != 0) {
                        z13 = false;
                    } else {
                        z13 = z7;
                    }
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    W1.b bVar11 = (W1.b) c0127p.l(W1.c.f5209d);
                    if (z12) {
                        f4 = 20;
                    } else {
                        f4 = 16;
                    }
                    p086x.d dVarA11 = p086x.e.a(f4);
                    if (z9) {
                        if (z10) {
                            listU = p067r2.m.u(new C0518u(aVar2.f5173b), new C0518u(aVar2.f5173b));
                        } else {
                            listU = p067r2.m.u(new C0518u(aVar2.f5179h), new C0518u(aVar2.f5180i));
                        }
                        c4 = new p009c0.C(listU, null, 0L, 9187343241974906880L, 0);
                        if (z10) {
                            jD = C0518u.f7295d;
                        } else {
                            jD = C0518u.f7295d;
                        }
                    } else if (z10) {
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(aVar2.f5181j), new C0518u(aVar2.f5181j)), null, 0L, 9187343241974906880L, 0);
                        jD = aVar2.f5179h;
                    } else {
                        if (aVar2.f5172a) {
                            long j1115 = C0518u.f7295d;
                            c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.14f, j1115)), new C0518u(C0518u.c(0.06f, j1115))), null, 0L, 9187343241974906880L, 0);
                        } else {
                            long j1116 = C0518u.f7295d;
                            c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.88f, j1116)), new C0518u(C0518u.c(0.52f, j1116))), null, 0L, 9187343241974906880L, 0);
                        }
                        jD = aVar2.f5173b;
                    }
                    j4 = jD;
                    if (z12) {
                        f5 = 22;
                    } else if (z13) {
                        f5 = 12;
                    } else {
                        f5 = 16;
                    }
                    if (z12) {
                        f6 = 14;
                    } else if (z13) {
                        f6 = 8;
                    } else {
                        f6 = 10;
                    }
                    if (z11) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.45f;
                    }
                    V.q qVarA11 = androidx.compose.foundation.a.a(G2.a.n(p000a.a.z0(p3.l.p(qVar2, f7), z9 ? 10 : 4, dVarA11, 24), dVarA11), c4);
                    float f18 = 1;
                    c0127p.V(-1115930198);
                    if (z9) {
                        abstractC0514pE = new p009c0.S(C0518u.c(0.18f, C0518u.f7295d));
                    } else {
                        abstractC0514pE = W1.c.e(c0127p);
                    }
                    c0127p.q(false);
                    V.q qVarO11 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(p013d1.S.e(qVarA11, f18, abstractC0514pE, dVarA11), z11, null, null, aVar, 6), f5, f6);
                    p069s0.H hE11 = AbstractC0790n.e(V.b.f3665h, false);
                    i22 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N111 = c0127p.n();
                    V.q qVarD111 = V.a.d(c0127p, qVarO11);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0809h c0809h1112 = C0811j.f11351f;
                    C0103d.V(c0809h1112, c0127p, hE11);
                    C0809h c0809h1113 = C0811j.f11350e;
                    C0103d.V(c0809h1113, c0127p, interfaceC0124n0N111);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i22, c0127p, i22, c0809h);
                    } else {
                        p046m0.a.h(i22, c0127p, i22, c0809h);
                    }
                    C0809h c0809h1114 = C0811j.f11349d;
                    C0103d.V(c0809h1114, c0127p, qVarD111);
                    p072t.e0 e0VarB11 = p072t.d0.b(AbstractC0785i.h(8), V.b.f3671n, c0127p, 54);
                    i23 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N112 = c0127p.n();
                    V.q qVarD112 = V.a.d(c0127p, nVar);
                    c0127p.Z();
                    V.q qVar14 = qVar2;
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h1112, c0127p, e0VarB11);
                    C0103d.V(c0809h1113, c0127p, interfaceC0124n0N112);
                    if (c0127p.f2058O) {
                        p046m0.a.h(i23, c0127p, i23, c0809h);
                    } else {
                        p046m0.a.h(i23, c0127p, i23, c0809h);
                    }
                    C0103d.V(c0809h1114, c0127p, qVarD112);
                    c0127p.V(1739227575);
                    if (c0621f5 != null) {
                        if (z12) {
                            i25 = 18;
                        } else {
                            i25 = 16;
                        }
                        c5 = 14;
                        AbstractC0078n.a(c0621f5, null, androidx.compose.foundation.layout.a.t(nVar, i25), j4, c0127p, ((i21 >> 9) & 14) | 48);
                    } else {
                        c5 = 14;
                    }
                    c0127p.q(false);
                    D0.J j1117 = bVar11.f5205l;
                    if (z12) {
                        jM = p3.l.L(14.5d);
                    } else {
                        jM = p3.l.M(13);
                    }
                    G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(j1117, 0L, jM, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209), c0127p, i21 & 14, 3072, 57338);
                    c0127p.V(1739236812);
                    if (c0621f6 != null) {
                        long jC11 = C0518u.c(0.8f, j4);
                        if (z12) {
                            i24 = 17;
                        } else {
                            i24 = 15;
                        }
                        AbstractC0078n.a(c0621f6, null, androidx.compose.foundation.layout.a.t(nVar, i24), jC11, c0127p, ((i21 >> 12) & 14) | 48);
                    }
                    c0127p.q(false);
                    c0127p.q(true);
                    c0127p.q(true);
                    c0621f7 = c0621f5;
                    c0621f8 = c0621f6;
                    z14 = z9;
                    z15 = z10;
                    z16 = z11;
                    z17 = z12;
                    z18 = z13;
                    qVar3 = qVar14;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new D2.e() { // from class: V1.v0
                        @Override // D2.e
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iZ = C0103d.Z(i4 | 1);
                            boolean z19 = z18;
                            C0.j(str, aVar, qVar3, c0621f7, c0621f8, z14, z15, z16, z17, z19, (C0127p) obj, iZ, i5);
                            return p064q2.y.f10150a;
                        }
                    };
                }
            }
            i6 |= 24576;
            c0621f4 = c0621f2;
            i11 = i5 & 32;
            if (i11 != 0) {
                if ((196608 & i4) == 0) {
                    z8 = z3;
                    if (c0127p.h(z8)) {
                        i12 = 131072;
                    } else {
                        i12 = androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i6 |= i12;
                }
                i13 = i5 & 64;
                if (i13 != 0) {
                    i6 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (c0127p.h(z4)) {
                        i14 = ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i14 = 524288;
                    }
                    i6 |= i14;
                }
                i15 = i5 & 128;
                if (i15 != 0) {
                    i6 |= 12582912;
                } else if ((i4 & 12582912) == 0) {
                    if (c0127p.h(z5)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i6 |= i16;
                }
                i17 = i5 & 256;
                if (i17 != 0) {
                    i6 |= 100663296;
                } else if ((i4 & 100663296) == 0) {
                    if (c0127p.h(z6)) {
                        i18 = androidx.media3.common.C.BUFFER_FLAG_NOT_DEPENDED_ON;
                    } else {
                        i18 = 33554432;
                    }
                    i6 |= i18;
                }
                i19 = i5 & 512;
                if (i19 != 0) {
                    i6 |= 805306368;
                } else if ((i4 & 805306368) == 0) {
                    if (c0127p.h(z7)) {
                        i20 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                    } else {
                        i20 = 268435456;
                    }
                    i6 |= i20;
                }
                i21 = i6;
                if ((i21 & 306783379) == 306783378) {
                    nVar = V.n.f3688a;
                    if (i26 != 0) {
                        qVar2 = nVar;
                    }
                    if (i7 != 0) {
                        c0621f5 = null;
                    } else {
                        c0621f5 = c0621f3;
                    }
                    if (i9 != 0) {
                        c0621f6 = null;
                    } else {
                        c0621f6 = c0621f4;
                    }
                    if (i11 != 0) {
                        z9 = false;
                    } else {
                        z9 = z8;
                    }
                    if (i13 != 0) {
                        z10 = false;
                    } else {
                        z10 = z4;
                    }
                    if (i15 != 0) {
                        z11 = true;
                    } else {
                        z11 = z5;
                    }
                    if (i17 != 0) {
                        z12 = false;
                    } else {
                        z12 = z6;
                    }
                    if (i19 != 0) {
                        z13 = false;
                    } else {
                        z13 = z7;
                    }
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    W1.b bVar12 = (W1.b) c0127p.l(W1.c.f5209d);
                    if (z12) {
                        f4 = 20;
                    } else {
                        f4 = 16;
                    }
                    p086x.d dVarA12 = p086x.e.a(f4);
                    if (z9) {
                        if (z10) {
                            listU = p067r2.m.u(new C0518u(aVar2.f5173b), new C0518u(aVar2.f5173b));
                        } else {
                            listU = p067r2.m.u(new C0518u(aVar2.f5179h), new C0518u(aVar2.f5180i));
                        }
                        c4 = new p009c0.C(listU, null, 0L, 9187343241974906880L, 0);
                        if (z10) {
                            jD = C0518u.f7295d;
                        } else {
                            jD = C0518u.f7295d;
                        }
                    } else if (z10) {
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(aVar2.f5181j), new C0518u(aVar2.f5181j)), null, 0L, 9187343241974906880L, 0);
                        jD = aVar2.f5179h;
                    } else {
                        if (aVar2.f5172a) {
                            long j1118 = C0518u.f7295d;
                            c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.14f, j1118)), new C0518u(C0518u.c(0.06f, j1118))), null, 0L, 9187343241974906880L, 0);
                        } else {
                            long j1119 = C0518u.f7295d;
                            c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.88f, j1119)), new C0518u(C0518u.c(0.52f, j1119))), null, 0L, 9187343241974906880L, 0);
                        }
                        jD = aVar2.f5173b;
                    }
                    j4 = jD;
                    if (z12) {
                        f5 = 22;
                    } else if (z13) {
                        f5 = 12;
                    } else {
                        f5 = 16;
                    }
                    if (z12) {
                        f6 = 14;
                    } else if (z13) {
                        f6 = 8;
                    } else {
                        f6 = 10;
                    }
                    if (z11) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.45f;
                    }
                    V.q qVarA12 = androidx.compose.foundation.a.a(G2.a.n(p000a.a.z0(p3.l.p(qVar2, f7), z9 ? 10 : 4, dVarA12, 24), dVarA12), c4);
                    float f19 = 1;
                    c0127p.V(-1115930198);
                    if (z9) {
                        abstractC0514pE = new p009c0.S(C0518u.c(0.18f, C0518u.f7295d));
                    } else {
                        abstractC0514pE = W1.c.e(c0127p);
                    }
                    c0127p.q(false);
                    V.q qVarO12 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(p013d1.S.e(qVarA12, f19, abstractC0514pE, dVarA12), z11, null, null, aVar, 6), f5, f6);
                    p069s0.H hE12 = AbstractC0790n.e(V.b.f3665h, false);
                    i22 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N113 = c0127p.n();
                    V.q qVarD113 = V.a.d(c0127p, qVarO12);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0809h c0809h1115 = C0811j.f11351f;
                    C0103d.V(c0809h1115, c0127p, hE12);
                    C0809h c0809h1116 = C0811j.f11350e;
                    C0103d.V(c0809h1116, c0127p, interfaceC0124n0N113);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i22, c0127p, i22, c0809h);
                    } else {
                        p046m0.a.h(i22, c0127p, i22, c0809h);
                    }
                    C0809h c0809h1117 = C0811j.f11349d;
                    C0103d.V(c0809h1117, c0127p, qVarD113);
                    p072t.e0 e0VarB12 = p072t.d0.b(AbstractC0785i.h(8), V.b.f3671n, c0127p, 54);
                    i23 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N114 = c0127p.n();
                    V.q qVarD114 = V.a.d(c0127p, nVar);
                    c0127p.Z();
                    V.q qVar15 = qVar2;
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h1115, c0127p, e0VarB12);
                    C0103d.V(c0809h1116, c0127p, interfaceC0124n0N114);
                    if (c0127p.f2058O) {
                        p046m0.a.h(i23, c0127p, i23, c0809h);
                    } else {
                        p046m0.a.h(i23, c0127p, i23, c0809h);
                    }
                    C0103d.V(c0809h1117, c0127p, qVarD114);
                    c0127p.V(1739227575);
                    if (c0621f5 != null) {
                        if (z12) {
                            i25 = 18;
                        } else {
                            i25 = 16;
                        }
                        c5 = 14;
                        AbstractC0078n.a(c0621f5, null, androidx.compose.foundation.layout.a.t(nVar, i25), j4, c0127p, ((i21 >> 9) & 14) | 48);
                    } else {
                        c5 = 14;
                    }
                    c0127p.q(false);
                    D0.J j11110 = bVar12.f5205l;
                    if (z12) {
                        jM = p3.l.L(14.5d);
                    } else {
                        jM = p3.l.M(13);
                    }
                    G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(j11110, 0L, jM, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209), c0127p, i21 & 14, 3072, 57338);
                    c0127p.V(1739236812);
                    if (c0621f6 != null) {
                        long jC12 = C0518u.c(0.8f, j4);
                        if (z12) {
                            i24 = 17;
                        } else {
                            i24 = 15;
                        }
                        AbstractC0078n.a(c0621f6, null, androidx.compose.foundation.layout.a.t(nVar, i24), jC12, c0127p, ((i21 >> 12) & 14) | 48);
                    }
                    c0127p.q(false);
                    c0127p.q(true);
                    c0127p.q(true);
                    c0621f7 = c0621f5;
                    c0621f8 = c0621f6;
                    z14 = z9;
                    z15 = z10;
                    z16 = z11;
                    z17 = z12;
                    z18 = z13;
                    qVar3 = qVar15;
                } else {
                    nVar = V.n.f3688a;
                    if (i26 != 0) {
                        qVar2 = nVar;
                    }
                    if (i7 != 0) {
                        c0621f5 = null;
                    } else {
                        c0621f5 = c0621f3;
                    }
                    if (i9 != 0) {
                        c0621f6 = null;
                    } else {
                        c0621f6 = c0621f4;
                    }
                    if (i11 != 0) {
                        z9 = false;
                    } else {
                        z9 = z8;
                    }
                    if (i13 != 0) {
                        z10 = false;
                    } else {
                        z10 = z4;
                    }
                    if (i15 != 0) {
                        z11 = true;
                    } else {
                        z11 = z5;
                    }
                    if (i17 != 0) {
                        z12 = false;
                    } else {
                        z12 = z6;
                    }
                    if (i19 != 0) {
                        z13 = false;
                    } else {
                        z13 = z7;
                    }
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    W1.b bVar13 = (W1.b) c0127p.l(W1.c.f5209d);
                    if (z12) {
                        f4 = 20;
                    } else {
                        f4 = 16;
                    }
                    p086x.d dVarA13 = p086x.e.a(f4);
                    if (z9) {
                        if (z10) {
                            listU = p067r2.m.u(new C0518u(aVar2.f5173b), new C0518u(aVar2.f5173b));
                        } else {
                            listU = p067r2.m.u(new C0518u(aVar2.f5179h), new C0518u(aVar2.f5180i));
                        }
                        c4 = new p009c0.C(listU, null, 0L, 9187343241974906880L, 0);
                        if (z10) {
                            jD = C0518u.f7295d;
                        } else {
                            jD = C0518u.f7295d;
                        }
                    } else if (z10) {
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(aVar2.f5181j), new C0518u(aVar2.f5181j)), null, 0L, 9187343241974906880L, 0);
                        jD = aVar2.f5179h;
                    } else {
                        if (aVar2.f5172a) {
                            long j11111 = C0518u.f7295d;
                            c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.14f, j11111)), new C0518u(C0518u.c(0.06f, j11111))), null, 0L, 9187343241974906880L, 0);
                        } else {
                            long j11112 = C0518u.f7295d;
                            c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.88f, j11112)), new C0518u(C0518u.c(0.52f, j11112))), null, 0L, 9187343241974906880L, 0);
                        }
                        jD = aVar2.f5173b;
                    }
                    j4 = jD;
                    if (z12) {
                        f5 = 22;
                    } else if (z13) {
                        f5 = 12;
                    } else {
                        f5 = 16;
                    }
                    if (z12) {
                        f6 = 14;
                    } else if (z13) {
                        f6 = 8;
                    } else {
                        f6 = 10;
                    }
                    if (z11) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.45f;
                    }
                    V.q qVarA13 = androidx.compose.foundation.a.a(G2.a.n(p000a.a.z0(p3.l.p(qVar2, f7), z9 ? 10 : 4, dVarA13, 24), dVarA13), c4);
                    float f110 = 1;
                    c0127p.V(-1115930198);
                    if (z9) {
                        abstractC0514pE = new p009c0.S(C0518u.c(0.18f, C0518u.f7295d));
                    } else {
                        abstractC0514pE = W1.c.e(c0127p);
                    }
                    c0127p.q(false);
                    V.q qVarO13 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(p013d1.S.e(qVarA13, f110, abstractC0514pE, dVarA13), z11, null, null, aVar, 6), f5, f6);
                    p069s0.H hE13 = AbstractC0790n.e(V.b.f3665h, false);
                    i22 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N115 = c0127p.n();
                    V.q qVarD115 = V.a.d(c0127p, qVarO13);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0809h c0809h1118 = C0811j.f11351f;
                    C0103d.V(c0809h1118, c0127p, hE13);
                    C0809h c0809h1119 = C0811j.f11350e;
                    C0103d.V(c0809h1119, c0127p, interfaceC0124n0N115);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i22, c0127p, i22, c0809h);
                    } else {
                        p046m0.a.h(i22, c0127p, i22, c0809h);
                    }
                    C0809h c0809h11110 = C0811j.f11349d;
                    C0103d.V(c0809h11110, c0127p, qVarD115);
                    p072t.e0 e0VarB13 = p072t.d0.b(AbstractC0785i.h(8), V.b.f3671n, c0127p, 54);
                    i23 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N116 = c0127p.n();
                    V.q qVarD116 = V.a.d(c0127p, nVar);
                    c0127p.Z();
                    V.q qVar16 = qVar2;
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h1118, c0127p, e0VarB13);
                    C0103d.V(c0809h1119, c0127p, interfaceC0124n0N116);
                    if (c0127p.f2058O) {
                        p046m0.a.h(i23, c0127p, i23, c0809h);
                    } else {
                        p046m0.a.h(i23, c0127p, i23, c0809h);
                    }
                    C0103d.V(c0809h11110, c0127p, qVarD116);
                    c0127p.V(1739227575);
                    if (c0621f5 != null) {
                        if (z12) {
                            i25 = 18;
                        } else {
                            i25 = 16;
                        }
                        c5 = 14;
                        AbstractC0078n.a(c0621f5, null, androidx.compose.foundation.layout.a.t(nVar, i25), j4, c0127p, ((i21 >> 9) & 14) | 48);
                    } else {
                        c5 = 14;
                    }
                    c0127p.q(false);
                    D0.J j11113 = bVar13.f5205l;
                    if (z12) {
                        jM = p3.l.L(14.5d);
                    } else {
                        jM = p3.l.M(13);
                    }
                    G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(j11113, 0L, jM, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209), c0127p, i21 & 14, 3072, 57338);
                    c0127p.V(1739236812);
                    if (c0621f6 != null) {
                        long jC13 = C0518u.c(0.8f, j4);
                        if (z12) {
                            i24 = 17;
                        } else {
                            i24 = 15;
                        }
                        AbstractC0078n.a(c0621f6, null, androidx.compose.foundation.layout.a.t(nVar, i24), jC13, c0127p, ((i21 >> 12) & 14) | 48);
                    }
                    c0127p.q(false);
                    c0127p.q(true);
                    c0127p.q(true);
                    c0621f7 = c0621f5;
                    c0621f8 = c0621f6;
                    z14 = z9;
                    z15 = z10;
                    z16 = z11;
                    z17 = z12;
                    z18 = z13;
                    qVar3 = qVar16;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new D2.e() { // from class: V1.v0
                        @Override // D2.e
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iZ = C0103d.Z(i4 | 1);
                            boolean z19 = z18;
                            C0.j(str, aVar, qVar3, c0621f7, c0621f8, z14, z15, z16, z17, z19, (C0127p) obj, iZ, i5);
                            return p064q2.y.f10150a;
                        }
                    };
                }
            }
            i6 |= 196608;
            z8 = z3;
            i13 = i5 & 64;
            if (i13 != 0) {
                i6 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (c0127p.h(z4)) {
                    i14 = ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i14 = 524288;
                }
                i6 |= i14;
            }
            i15 = i5 & 128;
            if (i15 != 0) {
                i6 |= 12582912;
            } else if ((i4 & 12582912) == 0) {
                if (c0127p.h(z5)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i6 |= i16;
            }
            i17 = i5 & 256;
            if (i17 != 0) {
                i6 |= 100663296;
            } else if ((i4 & 100663296) == 0) {
                if (c0127p.h(z6)) {
                    i18 = androidx.media3.common.C.BUFFER_FLAG_NOT_DEPENDED_ON;
                } else {
                    i18 = 33554432;
                }
                i6 |= i18;
            }
            i19 = i5 & 512;
            if (i19 != 0) {
                i6 |= 805306368;
            } else if ((i4 & 805306368) == 0) {
                if (c0127p.h(z7)) {
                    i20 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                } else {
                    i20 = 268435456;
                }
                i6 |= i20;
            }
            i21 = i6;
            if ((i21 & 306783379) == 306783378) {
                nVar = V.n.f3688a;
                if (i26 != 0) {
                    qVar2 = nVar;
                }
                if (i7 != 0) {
                    c0621f5 = null;
                } else {
                    c0621f5 = c0621f3;
                }
                if (i9 != 0) {
                    c0621f6 = null;
                } else {
                    c0621f6 = c0621f4;
                }
                if (i11 != 0) {
                    z9 = false;
                } else {
                    z9 = z8;
                }
                if (i13 != 0) {
                    z10 = false;
                } else {
                    z10 = z4;
                }
                if (i15 != 0) {
                    z11 = true;
                } else {
                    z11 = z5;
                }
                if (i17 != 0) {
                    z12 = false;
                } else {
                    z12 = z6;
                }
                if (i19 != 0) {
                    z13 = false;
                } else {
                    z13 = z7;
                }
                aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                W1.b bVar14 = (W1.b) c0127p.l(W1.c.f5209d);
                if (z12) {
                    f4 = 20;
                } else {
                    f4 = 16;
                }
                p086x.d dVarA14 = p086x.e.a(f4);
                if (z9) {
                    if (z10) {
                        listU = p067r2.m.u(new C0518u(aVar2.f5173b), new C0518u(aVar2.f5173b));
                    } else {
                        listU = p067r2.m.u(new C0518u(aVar2.f5179h), new C0518u(aVar2.f5180i));
                    }
                    c4 = new p009c0.C(listU, null, 0L, 9187343241974906880L, 0);
                    if (z10) {
                        jD = C0518u.f7295d;
                    } else {
                        jD = C0518u.f7295d;
                    }
                } else if (z10) {
                    c4 = new p009c0.C(p067r2.m.u(new C0518u(aVar2.f5181j), new C0518u(aVar2.f5181j)), null, 0L, 9187343241974906880L, 0);
                    jD = aVar2.f5179h;
                } else {
                    if (aVar2.f5172a) {
                        long j11114 = C0518u.f7295d;
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.14f, j11114)), new C0518u(C0518u.c(0.06f, j11114))), null, 0L, 9187343241974906880L, 0);
                    } else {
                        long j11115 = C0518u.f7295d;
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.88f, j11115)), new C0518u(C0518u.c(0.52f, j11115))), null, 0L, 9187343241974906880L, 0);
                    }
                    jD = aVar2.f5173b;
                }
                j4 = jD;
                if (z12) {
                    f5 = 22;
                } else if (z13) {
                    f5 = 12;
                } else {
                    f5 = 16;
                }
                if (z12) {
                    f6 = 14;
                } else if (z13) {
                    f6 = 8;
                } else {
                    f6 = 10;
                }
                if (z11) {
                    f7 = 1.0f;
                } else {
                    f7 = 0.45f;
                }
                V.q qVarA14 = androidx.compose.foundation.a.a(G2.a.n(p000a.a.z0(p3.l.p(qVar2, f7), z9 ? 10 : 4, dVarA14, 24), dVarA14), c4);
                float f111 = 1;
                c0127p.V(-1115930198);
                if (z9) {
                    abstractC0514pE = new p009c0.S(C0518u.c(0.18f, C0518u.f7295d));
                } else {
                    abstractC0514pE = W1.c.e(c0127p);
                }
                c0127p.q(false);
                V.q qVarO14 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(p013d1.S.e(qVarA14, f111, abstractC0514pE, dVarA14), z11, null, null, aVar, 6), f5, f6);
                p069s0.H hE14 = AbstractC0790n.e(V.b.f3665h, false);
                i22 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N117 = c0127p.n();
                V.q qVarD117 = V.a.d(c0127p, qVarO14);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0809h c0809h11111 = C0811j.f11351f;
                C0103d.V(c0809h11111, c0127p, hE14);
                C0809h c0809h11112 = C0811j.f11350e;
                C0103d.V(c0809h11112, c0127p, interfaceC0124n0N117);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i22, c0127p, i22, c0809h);
                } else {
                    p046m0.a.h(i22, c0127p, i22, c0809h);
                }
                C0809h c0809h11113 = C0811j.f11349d;
                C0103d.V(c0809h11113, c0127p, qVarD117);
                p072t.e0 e0VarB14 = p072t.d0.b(AbstractC0785i.h(8), V.b.f3671n, c0127p, 54);
                i23 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N118 = c0127p.n();
                V.q qVarD118 = V.a.d(c0127p, nVar);
                c0127p.Z();
                V.q qVar17 = qVar2;
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h11111, c0127p, e0VarB14);
                C0103d.V(c0809h11112, c0127p, interfaceC0124n0N118);
                if (c0127p.f2058O) {
                    p046m0.a.h(i23, c0127p, i23, c0809h);
                } else {
                    p046m0.a.h(i23, c0127p, i23, c0809h);
                }
                C0103d.V(c0809h11113, c0127p, qVarD118);
                c0127p.V(1739227575);
                if (c0621f5 != null) {
                    if (z12) {
                        i25 = 18;
                    } else {
                        i25 = 16;
                    }
                    c5 = 14;
                    AbstractC0078n.a(c0621f5, null, androidx.compose.foundation.layout.a.t(nVar, i25), j4, c0127p, ((i21 >> 9) & 14) | 48);
                } else {
                    c5 = 14;
                }
                c0127p.q(false);
                D0.J j11116 = bVar14.f5205l;
                if (z12) {
                    jM = p3.l.L(14.5d);
                } else {
                    jM = p3.l.M(13);
                }
                G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(j11116, 0L, jM, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209), c0127p, i21 & 14, 3072, 57338);
                c0127p.V(1739236812);
                if (c0621f6 != null) {
                    long jC14 = C0518u.c(0.8f, j4);
                    if (z12) {
                        i24 = 17;
                    } else {
                        i24 = 15;
                    }
                    AbstractC0078n.a(c0621f6, null, androidx.compose.foundation.layout.a.t(nVar, i24), jC14, c0127p, ((i21 >> 12) & 14) | 48);
                }
                c0127p.q(false);
                c0127p.q(true);
                c0127p.q(true);
                c0621f7 = c0621f5;
                c0621f8 = c0621f6;
                z14 = z9;
                z15 = z10;
                z16 = z11;
                z17 = z12;
                z18 = z13;
                qVar3 = qVar17;
            } else {
                nVar = V.n.f3688a;
                if (i26 != 0) {
                    qVar2 = nVar;
                }
                if (i7 != 0) {
                    c0621f5 = null;
                } else {
                    c0621f5 = c0621f3;
                }
                if (i9 != 0) {
                    c0621f6 = null;
                } else {
                    c0621f6 = c0621f4;
                }
                if (i11 != 0) {
                    z9 = false;
                } else {
                    z9 = z8;
                }
                if (i13 != 0) {
                    z10 = false;
                } else {
                    z10 = z4;
                }
                if (i15 != 0) {
                    z11 = true;
                } else {
                    z11 = z5;
                }
                if (i17 != 0) {
                    z12 = false;
                } else {
                    z12 = z6;
                }
                if (i19 != 0) {
                    z13 = false;
                } else {
                    z13 = z7;
                }
                aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                W1.b bVar15 = (W1.b) c0127p.l(W1.c.f5209d);
                if (z12) {
                    f4 = 20;
                } else {
                    f4 = 16;
                }
                p086x.d dVarA15 = p086x.e.a(f4);
                if (z9) {
                    if (z10) {
                        listU = p067r2.m.u(new C0518u(aVar2.f5173b), new C0518u(aVar2.f5173b));
                    } else {
                        listU = p067r2.m.u(new C0518u(aVar2.f5179h), new C0518u(aVar2.f5180i));
                    }
                    c4 = new p009c0.C(listU, null, 0L, 9187343241974906880L, 0);
                    if (z10) {
                        jD = C0518u.f7295d;
                    } else {
                        jD = C0518u.f7295d;
                    }
                } else if (z10) {
                    c4 = new p009c0.C(p067r2.m.u(new C0518u(aVar2.f5181j), new C0518u(aVar2.f5181j)), null, 0L, 9187343241974906880L, 0);
                    jD = aVar2.f5179h;
                } else {
                    if (aVar2.f5172a) {
                        long j11117 = C0518u.f7295d;
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.14f, j11117)), new C0518u(C0518u.c(0.06f, j11117))), null, 0L, 9187343241974906880L, 0);
                    } else {
                        long j11118 = C0518u.f7295d;
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.88f, j11118)), new C0518u(C0518u.c(0.52f, j11118))), null, 0L, 9187343241974906880L, 0);
                    }
                    jD = aVar2.f5173b;
                }
                j4 = jD;
                if (z12) {
                    f5 = 22;
                } else if (z13) {
                    f5 = 12;
                } else {
                    f5 = 16;
                }
                if (z12) {
                    f6 = 14;
                } else if (z13) {
                    f6 = 8;
                } else {
                    f6 = 10;
                }
                if (z11) {
                    f7 = 1.0f;
                } else {
                    f7 = 0.45f;
                }
                V.q qVarA15 = androidx.compose.foundation.a.a(G2.a.n(p000a.a.z0(p3.l.p(qVar2, f7), z9 ? 10 : 4, dVarA15, 24), dVarA15), c4);
                float f112 = 1;
                c0127p.V(-1115930198);
                if (z9) {
                    abstractC0514pE = new p009c0.S(C0518u.c(0.18f, C0518u.f7295d));
                } else {
                    abstractC0514pE = W1.c.e(c0127p);
                }
                c0127p.q(false);
                V.q qVarO15 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(p013d1.S.e(qVarA15, f112, abstractC0514pE, dVarA15), z11, null, null, aVar, 6), f5, f6);
                p069s0.H hE15 = AbstractC0790n.e(V.b.f3665h, false);
                i22 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N119 = c0127p.n();
                V.q qVarD119 = V.a.d(c0127p, qVarO15);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0809h c0809h11114 = C0811j.f11351f;
                C0103d.V(c0809h11114, c0127p, hE15);
                C0809h c0809h11115 = C0811j.f11350e;
                C0103d.V(c0809h11115, c0127p, interfaceC0124n0N119);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i22, c0127p, i22, c0809h);
                } else {
                    p046m0.a.h(i22, c0127p, i22, c0809h);
                }
                C0809h c0809h11116 = C0811j.f11349d;
                C0103d.V(c0809h11116, c0127p, qVarD119);
                p072t.e0 e0VarB15 = p072t.d0.b(AbstractC0785i.h(8), V.b.f3671n, c0127p, 54);
                i23 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N1110 = c0127p.n();
                V.q qVarD1110 = V.a.d(c0127p, nVar);
                c0127p.Z();
                V.q qVar18 = qVar2;
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h11114, c0127p, e0VarB15);
                C0103d.V(c0809h11115, c0127p, interfaceC0124n0N1110);
                if (c0127p.f2058O) {
                    p046m0.a.h(i23, c0127p, i23, c0809h);
                } else {
                    p046m0.a.h(i23, c0127p, i23, c0809h);
                }
                C0103d.V(c0809h11116, c0127p, qVarD1110);
                c0127p.V(1739227575);
                if (c0621f5 != null) {
                    if (z12) {
                        i25 = 18;
                    } else {
                        i25 = 16;
                    }
                    c5 = 14;
                    AbstractC0078n.a(c0621f5, null, androidx.compose.foundation.layout.a.t(nVar, i25), j4, c0127p, ((i21 >> 9) & 14) | 48);
                } else {
                    c5 = 14;
                }
                c0127p.q(false);
                D0.J j11119 = bVar15.f5205l;
                if (z12) {
                    jM = p3.l.L(14.5d);
                } else {
                    jM = p3.l.M(13);
                }
                G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(j11119, 0L, jM, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209), c0127p, i21 & 14, 3072, 57338);
                c0127p.V(1739236812);
                if (c0621f6 != null) {
                    long jC15 = C0518u.c(0.8f, j4);
                    if (z12) {
                        i24 = 17;
                    } else {
                        i24 = 15;
                    }
                    AbstractC0078n.a(c0621f6, null, androidx.compose.foundation.layout.a.t(nVar, i24), jC15, c0127p, ((i21 >> 12) & 14) | 48);
                }
                c0127p.q(false);
                c0127p.q(true);
                c0127p.q(true);
                c0621f7 = c0621f5;
                c0621f8 = c0621f6;
                z14 = z9;
                z15 = z10;
                z16 = z11;
                z17 = z12;
                z18 = z13;
                qVar3 = qVar18;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new D2.e() { // from class: V1.v0
                    @Override // D2.e
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iZ = C0103d.Z(i4 | 1);
                        boolean z19 = z18;
                        C0.j(str, aVar, qVar3, c0621f7, c0621f8, z14, z15, z16, z17, z19, (C0127p) obj, iZ, i5);
                        return p064q2.y.f10150a;
                    }
                };
            }
        }
        i6 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        qVar2 = qVar;
        i7 = i5 & 8;
        if (i7 != 0) {
            if ((i4 & 3072) == 0) {
                c0621f3 = c0621f;
                if (c0127p.g(c0621f3)) {
                    i8 = 2048;
                } else {
                    i8 = 1024;
                }
                i6 |= i8;
            }
            i9 = i5 & 16;
            if (i9 != 0) {
                if ((i4 & 24576) == 0) {
                    c0621f4 = c0621f2;
                    if (c0127p.g(c0621f4)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i6 |= i10;
                }
                i11 = i5 & 32;
                if (i11 != 0) {
                    if ((196608 & i4) == 0) {
                        z8 = z3;
                        if (c0127p.h(z8)) {
                            i12 = 131072;
                        } else {
                            i12 = androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i6 |= i12;
                    }
                    i13 = i5 & 64;
                    if (i13 != 0) {
                        i6 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (c0127p.h(z4)) {
                            i14 = ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i14 = 524288;
                        }
                        i6 |= i14;
                    }
                    i15 = i5 & 128;
                    if (i15 != 0) {
                        i6 |= 12582912;
                    } else if ((i4 & 12582912) == 0) {
                        if (c0127p.h(z5)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i6 |= i16;
                    }
                    i17 = i5 & 256;
                    if (i17 != 0) {
                        i6 |= 100663296;
                    } else if ((i4 & 100663296) == 0) {
                        if (c0127p.h(z6)) {
                            i18 = androidx.media3.common.C.BUFFER_FLAG_NOT_DEPENDED_ON;
                        } else {
                            i18 = 33554432;
                        }
                        i6 |= i18;
                    }
                    i19 = i5 & 512;
                    if (i19 != 0) {
                        i6 |= 805306368;
                    } else if ((i4 & 805306368) == 0) {
                        if (c0127p.h(z7)) {
                            i20 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                        } else {
                            i20 = 268435456;
                        }
                        i6 |= i20;
                    }
                    i21 = i6;
                    if ((i21 & 306783379) == 306783378) {
                        nVar = V.n.f3688a;
                        if (i26 != 0) {
                            qVar2 = nVar;
                        }
                        if (i7 != 0) {
                            c0621f5 = null;
                        } else {
                            c0621f5 = c0621f3;
                        }
                        if (i9 != 0) {
                            c0621f6 = null;
                        } else {
                            c0621f6 = c0621f4;
                        }
                        if (i11 != 0) {
                            z9 = false;
                        } else {
                            z9 = z8;
                        }
                        if (i13 != 0) {
                            z10 = false;
                        } else {
                            z10 = z4;
                        }
                        if (i15 != 0) {
                            z11 = true;
                        } else {
                            z11 = z5;
                        }
                        if (i17 != 0) {
                            z12 = false;
                        } else {
                            z12 = z6;
                        }
                        if (i19 != 0) {
                            z13 = false;
                        } else {
                            z13 = z7;
                        }
                        aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                        W1.b bVar16 = (W1.b) c0127p.l(W1.c.f5209d);
                        if (z12) {
                            f4 = 20;
                        } else {
                            f4 = 16;
                        }
                        p086x.d dVarA16 = p086x.e.a(f4);
                        if (z9) {
                            if (z10) {
                                listU = p067r2.m.u(new C0518u(aVar2.f5173b), new C0518u(aVar2.f5173b));
                            } else {
                                listU = p067r2.m.u(new C0518u(aVar2.f5179h), new C0518u(aVar2.f5180i));
                            }
                            c4 = new p009c0.C(listU, null, 0L, 9187343241974906880L, 0);
                            if (z10) {
                                jD = C0518u.f7295d;
                            } else {
                                jD = C0518u.f7295d;
                            }
                        } else if (z10) {
                            c4 = new p009c0.C(p067r2.m.u(new C0518u(aVar2.f5181j), new C0518u(aVar2.f5181j)), null, 0L, 9187343241974906880L, 0);
                            jD = aVar2.f5179h;
                        } else {
                            if (aVar2.f5172a) {
                                long j111110 = C0518u.f7295d;
                                c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.14f, j111110)), new C0518u(C0518u.c(0.06f, j111110))), null, 0L, 9187343241974906880L, 0);
                            } else {
                                long j111111 = C0518u.f7295d;
                                c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.88f, j111111)), new C0518u(C0518u.c(0.52f, j111111))), null, 0L, 9187343241974906880L, 0);
                            }
                            jD = aVar2.f5173b;
                        }
                        j4 = jD;
                        if (z12) {
                            f5 = 22;
                        } else if (z13) {
                            f5 = 12;
                        } else {
                            f5 = 16;
                        }
                        if (z12) {
                            f6 = 14;
                        } else if (z13) {
                            f6 = 8;
                        } else {
                            f6 = 10;
                        }
                        if (z11) {
                            f7 = 1.0f;
                        } else {
                            f7 = 0.45f;
                        }
                        V.q qVarA16 = androidx.compose.foundation.a.a(G2.a.n(p000a.a.z0(p3.l.p(qVar2, f7), z9 ? 10 : 4, dVarA16, 24), dVarA16), c4);
                        float f113 = 1;
                        c0127p.V(-1115930198);
                        if (z9) {
                            abstractC0514pE = new p009c0.S(C0518u.c(0.18f, C0518u.f7295d));
                        } else {
                            abstractC0514pE = W1.c.e(c0127p);
                        }
                        c0127p.q(false);
                        V.q qVarO16 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(p013d1.S.e(qVarA16, f113, abstractC0514pE, dVarA16), z11, null, null, aVar, 6), f5, f6);
                        p069s0.H hE16 = AbstractC0790n.e(V.b.f3665h, false);
                        i22 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N1111 = c0127p.n();
                        V.q qVarD1111 = V.a.d(c0127p, qVarO16);
                        InterfaceC0812k.f11355c.getClass();
                        c0810i = C0811j.f11347b;
                        c0127p.Z();
                        if (c0127p.f2058O) {
                            c0127p.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0809h c0809h11117 = C0811j.f11351f;
                        C0103d.V(c0809h11117, c0127p, hE16);
                        C0809h c0809h11118 = C0811j.f11350e;
                        C0103d.V(c0809h11118, c0127p, interfaceC0124n0N1111);
                        c0809h = C0811j.f11352g;
                        if (c0127p.f2058O) {
                            p046m0.a.h(i22, c0127p, i22, c0809h);
                        } else {
                            p046m0.a.h(i22, c0127p, i22, c0809h);
                        }
                        C0809h c0809h11119 = C0811j.f11349d;
                        C0103d.V(c0809h11119, c0127p, qVarD1111);
                        p072t.e0 e0VarB16 = p072t.d0.b(AbstractC0785i.h(8), V.b.f3671n, c0127p, 54);
                        i23 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N1112 = c0127p.n();
                        V.q qVarD1112 = V.a.d(c0127p, nVar);
                        c0127p.Z();
                        V.q qVar19 = qVar2;
                        if (c0127p.f2058O) {
                            c0127p.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(c0809h11117, c0127p, e0VarB16);
                        C0103d.V(c0809h11118, c0127p, interfaceC0124n0N1112);
                        if (c0127p.f2058O) {
                            p046m0.a.h(i23, c0127p, i23, c0809h);
                        } else {
                            p046m0.a.h(i23, c0127p, i23, c0809h);
                        }
                        C0103d.V(c0809h11119, c0127p, qVarD1112);
                        c0127p.V(1739227575);
                        if (c0621f5 != null) {
                            if (z12) {
                                i25 = 18;
                            } else {
                                i25 = 16;
                            }
                            c5 = 14;
                            AbstractC0078n.a(c0621f5, null, androidx.compose.foundation.layout.a.t(nVar, i25), j4, c0127p, ((i21 >> 9) & 14) | 48);
                        } else {
                            c5 = 14;
                        }
                        c0127p.q(false);
                        D0.J j111112 = bVar16.f5205l;
                        if (z12) {
                            jM = p3.l.L(14.5d);
                        } else {
                            jM = p3.l.M(13);
                        }
                        G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(j111112, 0L, jM, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209), c0127p, i21 & 14, 3072, 57338);
                        c0127p.V(1739236812);
                        if (c0621f6 != null) {
                            long jC16 = C0518u.c(0.8f, j4);
                            if (z12) {
                                i24 = 17;
                            } else {
                                i24 = 15;
                            }
                            AbstractC0078n.a(c0621f6, null, androidx.compose.foundation.layout.a.t(nVar, i24), jC16, c0127p, ((i21 >> 12) & 14) | 48);
                        }
                        c0127p.q(false);
                        c0127p.q(true);
                        c0127p.q(true);
                        c0621f7 = c0621f5;
                        c0621f8 = c0621f6;
                        z14 = z9;
                        z15 = z10;
                        z16 = z11;
                        z17 = z12;
                        z18 = z13;
                        qVar3 = qVar19;
                    } else {
                        nVar = V.n.f3688a;
                        if (i26 != 0) {
                            qVar2 = nVar;
                        }
                        if (i7 != 0) {
                            c0621f5 = null;
                        } else {
                            c0621f5 = c0621f3;
                        }
                        if (i9 != 0) {
                            c0621f6 = null;
                        } else {
                            c0621f6 = c0621f4;
                        }
                        if (i11 != 0) {
                            z9 = false;
                        } else {
                            z9 = z8;
                        }
                        if (i13 != 0) {
                            z10 = false;
                        } else {
                            z10 = z4;
                        }
                        if (i15 != 0) {
                            z11 = true;
                        } else {
                            z11 = z5;
                        }
                        if (i17 != 0) {
                            z12 = false;
                        } else {
                            z12 = z6;
                        }
                        if (i19 != 0) {
                            z13 = false;
                        } else {
                            z13 = z7;
                        }
                        aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                        W1.b bVar17 = (W1.b) c0127p.l(W1.c.f5209d);
                        if (z12) {
                            f4 = 20;
                        } else {
                            f4 = 16;
                        }
                        p086x.d dVarA17 = p086x.e.a(f4);
                        if (z9) {
                            if (z10) {
                                listU = p067r2.m.u(new C0518u(aVar2.f5173b), new C0518u(aVar2.f5173b));
                            } else {
                                listU = p067r2.m.u(new C0518u(aVar2.f5179h), new C0518u(aVar2.f5180i));
                            }
                            c4 = new p009c0.C(listU, null, 0L, 9187343241974906880L, 0);
                            if (z10) {
                                jD = C0518u.f7295d;
                            } else {
                                jD = C0518u.f7295d;
                            }
                        } else if (z10) {
                            c4 = new p009c0.C(p067r2.m.u(new C0518u(aVar2.f5181j), new C0518u(aVar2.f5181j)), null, 0L, 9187343241974906880L, 0);
                            jD = aVar2.f5179h;
                        } else {
                            if (aVar2.f5172a) {
                                long j111113 = C0518u.f7295d;
                                c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.14f, j111113)), new C0518u(C0518u.c(0.06f, j111113))), null, 0L, 9187343241974906880L, 0);
                            } else {
                                long j111114 = C0518u.f7295d;
                                c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.88f, j111114)), new C0518u(C0518u.c(0.52f, j111114))), null, 0L, 9187343241974906880L, 0);
                            }
                            jD = aVar2.f5173b;
                        }
                        j4 = jD;
                        if (z12) {
                            f5 = 22;
                        } else if (z13) {
                            f5 = 12;
                        } else {
                            f5 = 16;
                        }
                        if (z12) {
                            f6 = 14;
                        } else if (z13) {
                            f6 = 8;
                        } else {
                            f6 = 10;
                        }
                        if (z11) {
                            f7 = 1.0f;
                        } else {
                            f7 = 0.45f;
                        }
                        V.q qVarA17 = androidx.compose.foundation.a.a(G2.a.n(p000a.a.z0(p3.l.p(qVar2, f7), z9 ? 10 : 4, dVarA17, 24), dVarA17), c4);
                        float f114 = 1;
                        c0127p.V(-1115930198);
                        if (z9) {
                            abstractC0514pE = new p009c0.S(C0518u.c(0.18f, C0518u.f7295d));
                        } else {
                            abstractC0514pE = W1.c.e(c0127p);
                        }
                        c0127p.q(false);
                        V.q qVarO17 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(p013d1.S.e(qVarA17, f114, abstractC0514pE, dVarA17), z11, null, null, aVar, 6), f5, f6);
                        p069s0.H hE17 = AbstractC0790n.e(V.b.f3665h, false);
                        i22 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N1113 = c0127p.n();
                        V.q qVarD1113 = V.a.d(c0127p, qVarO17);
                        InterfaceC0812k.f11355c.getClass();
                        c0810i = C0811j.f11347b;
                        c0127p.Z();
                        if (c0127p.f2058O) {
                            c0127p.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0809h c0809h111110 = C0811j.f11351f;
                        C0103d.V(c0809h111110, c0127p, hE17);
                        C0809h c0809h111111 = C0811j.f11350e;
                        C0103d.V(c0809h111111, c0127p, interfaceC0124n0N1113);
                        c0809h = C0811j.f11352g;
                        if (c0127p.f2058O) {
                            p046m0.a.h(i22, c0127p, i22, c0809h);
                        } else {
                            p046m0.a.h(i22, c0127p, i22, c0809h);
                        }
                        C0809h c0809h111112 = C0811j.f11349d;
                        C0103d.V(c0809h111112, c0127p, qVarD1113);
                        p072t.e0 e0VarB17 = p072t.d0.b(AbstractC0785i.h(8), V.b.f3671n, c0127p, 54);
                        i23 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N1114 = c0127p.n();
                        V.q qVarD1114 = V.a.d(c0127p, nVar);
                        c0127p.Z();
                        V.q qVar110 = qVar2;
                        if (c0127p.f2058O) {
                            c0127p.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(c0809h111110, c0127p, e0VarB17);
                        C0103d.V(c0809h111111, c0127p, interfaceC0124n0N1114);
                        if (c0127p.f2058O) {
                            p046m0.a.h(i23, c0127p, i23, c0809h);
                        } else {
                            p046m0.a.h(i23, c0127p, i23, c0809h);
                        }
                        C0103d.V(c0809h111112, c0127p, qVarD1114);
                        c0127p.V(1739227575);
                        if (c0621f5 != null) {
                            if (z12) {
                                i25 = 18;
                            } else {
                                i25 = 16;
                            }
                            c5 = 14;
                            AbstractC0078n.a(c0621f5, null, androidx.compose.foundation.layout.a.t(nVar, i25), j4, c0127p, ((i21 >> 9) & 14) | 48);
                        } else {
                            c5 = 14;
                        }
                        c0127p.q(false);
                        D0.J j111115 = bVar17.f5205l;
                        if (z12) {
                            jM = p3.l.L(14.5d);
                        } else {
                            jM = p3.l.M(13);
                        }
                        G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(j111115, 0L, jM, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209), c0127p, i21 & 14, 3072, 57338);
                        c0127p.V(1739236812);
                        if (c0621f6 != null) {
                            long jC17 = C0518u.c(0.8f, j4);
                            if (z12) {
                                i24 = 17;
                            } else {
                                i24 = 15;
                            }
                            AbstractC0078n.a(c0621f6, null, androidx.compose.foundation.layout.a.t(nVar, i24), jC17, c0127p, ((i21 >> 12) & 14) | 48);
                        }
                        c0127p.q(false);
                        c0127p.q(true);
                        c0127p.q(true);
                        c0621f7 = c0621f5;
                        c0621f8 = c0621f6;
                        z14 = z9;
                        z15 = z10;
                        z16 = z11;
                        z17 = z12;
                        z18 = z13;
                        qVar3 = qVar110;
                    }
                    c0133s0U = c0127p.u();
                    if (c0133s0U != null) {
                        c0133s0U.f2101d = new D2.e() { // from class: V1.v0
                            @Override // D2.e
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iZ = C0103d.Z(i4 | 1);
                                boolean z19 = z18;
                                C0.j(str, aVar, qVar3, c0621f7, c0621f8, z14, z15, z16, z17, z19, (C0127p) obj, iZ, i5);
                                return p064q2.y.f10150a;
                            }
                        };
                    }
                }
                i6 |= 196608;
                z8 = z3;
                i13 = i5 & 64;
                if (i13 != 0) {
                    i6 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (c0127p.h(z4)) {
                        i14 = ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i14 = 524288;
                    }
                    i6 |= i14;
                }
                i15 = i5 & 128;
                if (i15 != 0) {
                    i6 |= 12582912;
                } else if ((i4 & 12582912) == 0) {
                    if (c0127p.h(z5)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i6 |= i16;
                }
                i17 = i5 & 256;
                if (i17 != 0) {
                    i6 |= 100663296;
                } else if ((i4 & 100663296) == 0) {
                    if (c0127p.h(z6)) {
                        i18 = androidx.media3.common.C.BUFFER_FLAG_NOT_DEPENDED_ON;
                    } else {
                        i18 = 33554432;
                    }
                    i6 |= i18;
                }
                i19 = i5 & 512;
                if (i19 != 0) {
                    i6 |= 805306368;
                } else if ((i4 & 805306368) == 0) {
                    if (c0127p.h(z7)) {
                        i20 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                    } else {
                        i20 = 268435456;
                    }
                    i6 |= i20;
                }
                i21 = i6;
                if ((i21 & 306783379) == 306783378) {
                    nVar = V.n.f3688a;
                    if (i26 != 0) {
                        qVar2 = nVar;
                    }
                    if (i7 != 0) {
                        c0621f5 = null;
                    } else {
                        c0621f5 = c0621f3;
                    }
                    if (i9 != 0) {
                        c0621f6 = null;
                    } else {
                        c0621f6 = c0621f4;
                    }
                    if (i11 != 0) {
                        z9 = false;
                    } else {
                        z9 = z8;
                    }
                    if (i13 != 0) {
                        z10 = false;
                    } else {
                        z10 = z4;
                    }
                    if (i15 != 0) {
                        z11 = true;
                    } else {
                        z11 = z5;
                    }
                    if (i17 != 0) {
                        z12 = false;
                    } else {
                        z12 = z6;
                    }
                    if (i19 != 0) {
                        z13 = false;
                    } else {
                        z13 = z7;
                    }
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    W1.b bVar18 = (W1.b) c0127p.l(W1.c.f5209d);
                    if (z12) {
                        f4 = 20;
                    } else {
                        f4 = 16;
                    }
                    p086x.d dVarA18 = p086x.e.a(f4);
                    if (z9) {
                        if (z10) {
                            listU = p067r2.m.u(new C0518u(aVar2.f5173b), new C0518u(aVar2.f5173b));
                        } else {
                            listU = p067r2.m.u(new C0518u(aVar2.f5179h), new C0518u(aVar2.f5180i));
                        }
                        c4 = new p009c0.C(listU, null, 0L, 9187343241974906880L, 0);
                        if (z10) {
                            jD = C0518u.f7295d;
                        } else {
                            jD = C0518u.f7295d;
                        }
                    } else if (z10) {
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(aVar2.f5181j), new C0518u(aVar2.f5181j)), null, 0L, 9187343241974906880L, 0);
                        jD = aVar2.f5179h;
                    } else {
                        if (aVar2.f5172a) {
                            long j111116 = C0518u.f7295d;
                            c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.14f, j111116)), new C0518u(C0518u.c(0.06f, j111116))), null, 0L, 9187343241974906880L, 0);
                        } else {
                            long j111117 = C0518u.f7295d;
                            c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.88f, j111117)), new C0518u(C0518u.c(0.52f, j111117))), null, 0L, 9187343241974906880L, 0);
                        }
                        jD = aVar2.f5173b;
                    }
                    j4 = jD;
                    if (z12) {
                        f5 = 22;
                    } else if (z13) {
                        f5 = 12;
                    } else {
                        f5 = 16;
                    }
                    if (z12) {
                        f6 = 14;
                    } else if (z13) {
                        f6 = 8;
                    } else {
                        f6 = 10;
                    }
                    if (z11) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.45f;
                    }
                    V.q qVarA18 = androidx.compose.foundation.a.a(G2.a.n(p000a.a.z0(p3.l.p(qVar2, f7), z9 ? 10 : 4, dVarA18, 24), dVarA18), c4);
                    float f115 = 1;
                    c0127p.V(-1115930198);
                    if (z9) {
                        abstractC0514pE = new p009c0.S(C0518u.c(0.18f, C0518u.f7295d));
                    } else {
                        abstractC0514pE = W1.c.e(c0127p);
                    }
                    c0127p.q(false);
                    V.q qVarO18 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(p013d1.S.e(qVarA18, f115, abstractC0514pE, dVarA18), z11, null, null, aVar, 6), f5, f6);
                    p069s0.H hE18 = AbstractC0790n.e(V.b.f3665h, false);
                    i22 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N1115 = c0127p.n();
                    V.q qVarD1115 = V.a.d(c0127p, qVarO18);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0809h c0809h111113 = C0811j.f11351f;
                    C0103d.V(c0809h111113, c0127p, hE18);
                    C0809h c0809h111114 = C0811j.f11350e;
                    C0103d.V(c0809h111114, c0127p, interfaceC0124n0N1115);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i22, c0127p, i22, c0809h);
                    } else {
                        p046m0.a.h(i22, c0127p, i22, c0809h);
                    }
                    C0809h c0809h111115 = C0811j.f11349d;
                    C0103d.V(c0809h111115, c0127p, qVarD1115);
                    p072t.e0 e0VarB18 = p072t.d0.b(AbstractC0785i.h(8), V.b.f3671n, c0127p, 54);
                    i23 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N1116 = c0127p.n();
                    V.q qVarD1116 = V.a.d(c0127p, nVar);
                    c0127p.Z();
                    V.q qVar111 = qVar2;
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h111113, c0127p, e0VarB18);
                    C0103d.V(c0809h111114, c0127p, interfaceC0124n0N1116);
                    if (c0127p.f2058O) {
                        p046m0.a.h(i23, c0127p, i23, c0809h);
                    } else {
                        p046m0.a.h(i23, c0127p, i23, c0809h);
                    }
                    C0103d.V(c0809h111115, c0127p, qVarD1116);
                    c0127p.V(1739227575);
                    if (c0621f5 != null) {
                        if (z12) {
                            i25 = 18;
                        } else {
                            i25 = 16;
                        }
                        c5 = 14;
                        AbstractC0078n.a(c0621f5, null, androidx.compose.foundation.layout.a.t(nVar, i25), j4, c0127p, ((i21 >> 9) & 14) | 48);
                    } else {
                        c5 = 14;
                    }
                    c0127p.q(false);
                    D0.J j111118 = bVar18.f5205l;
                    if (z12) {
                        jM = p3.l.L(14.5d);
                    } else {
                        jM = p3.l.M(13);
                    }
                    G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(j111118, 0L, jM, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209), c0127p, i21 & 14, 3072, 57338);
                    c0127p.V(1739236812);
                    if (c0621f6 != null) {
                        long jC18 = C0518u.c(0.8f, j4);
                        if (z12) {
                            i24 = 17;
                        } else {
                            i24 = 15;
                        }
                        AbstractC0078n.a(c0621f6, null, androidx.compose.foundation.layout.a.t(nVar, i24), jC18, c0127p, ((i21 >> 12) & 14) | 48);
                    }
                    c0127p.q(false);
                    c0127p.q(true);
                    c0127p.q(true);
                    c0621f7 = c0621f5;
                    c0621f8 = c0621f6;
                    z14 = z9;
                    z15 = z10;
                    z16 = z11;
                    z17 = z12;
                    z18 = z13;
                    qVar3 = qVar111;
                } else {
                    nVar = V.n.f3688a;
                    if (i26 != 0) {
                        qVar2 = nVar;
                    }
                    if (i7 != 0) {
                        c0621f5 = null;
                    } else {
                        c0621f5 = c0621f3;
                    }
                    if (i9 != 0) {
                        c0621f6 = null;
                    } else {
                        c0621f6 = c0621f4;
                    }
                    if (i11 != 0) {
                        z9 = false;
                    } else {
                        z9 = z8;
                    }
                    if (i13 != 0) {
                        z10 = false;
                    } else {
                        z10 = z4;
                    }
                    if (i15 != 0) {
                        z11 = true;
                    } else {
                        z11 = z5;
                    }
                    if (i17 != 0) {
                        z12 = false;
                    } else {
                        z12 = z6;
                    }
                    if (i19 != 0) {
                        z13 = false;
                    } else {
                        z13 = z7;
                    }
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    W1.b bVar19 = (W1.b) c0127p.l(W1.c.f5209d);
                    if (z12) {
                        f4 = 20;
                    } else {
                        f4 = 16;
                    }
                    p086x.d dVarA19 = p086x.e.a(f4);
                    if (z9) {
                        if (z10) {
                            listU = p067r2.m.u(new C0518u(aVar2.f5173b), new C0518u(aVar2.f5173b));
                        } else {
                            listU = p067r2.m.u(new C0518u(aVar2.f5179h), new C0518u(aVar2.f5180i));
                        }
                        c4 = new p009c0.C(listU, null, 0L, 9187343241974906880L, 0);
                        if (z10) {
                            jD = C0518u.f7295d;
                        } else {
                            jD = C0518u.f7295d;
                        }
                    } else if (z10) {
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(aVar2.f5181j), new C0518u(aVar2.f5181j)), null, 0L, 9187343241974906880L, 0);
                        jD = aVar2.f5179h;
                    } else {
                        if (aVar2.f5172a) {
                            long j111119 = C0518u.f7295d;
                            c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.14f, j111119)), new C0518u(C0518u.c(0.06f, j111119))), null, 0L, 9187343241974906880L, 0);
                        } else {
                            long j1111110 = C0518u.f7295d;
                            c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.88f, j1111110)), new C0518u(C0518u.c(0.52f, j1111110))), null, 0L, 9187343241974906880L, 0);
                        }
                        jD = aVar2.f5173b;
                    }
                    j4 = jD;
                    if (z12) {
                        f5 = 22;
                    } else if (z13) {
                        f5 = 12;
                    } else {
                        f5 = 16;
                    }
                    if (z12) {
                        f6 = 14;
                    } else if (z13) {
                        f6 = 8;
                    } else {
                        f6 = 10;
                    }
                    if (z11) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.45f;
                    }
                    V.q qVarA19 = androidx.compose.foundation.a.a(G2.a.n(p000a.a.z0(p3.l.p(qVar2, f7), z9 ? 10 : 4, dVarA19, 24), dVarA19), c4);
                    float f116 = 1;
                    c0127p.V(-1115930198);
                    if (z9) {
                        abstractC0514pE = new p009c0.S(C0518u.c(0.18f, C0518u.f7295d));
                    } else {
                        abstractC0514pE = W1.c.e(c0127p);
                    }
                    c0127p.q(false);
                    V.q qVarO19 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(p013d1.S.e(qVarA19, f116, abstractC0514pE, dVarA19), z11, null, null, aVar, 6), f5, f6);
                    p069s0.H hE19 = AbstractC0790n.e(V.b.f3665h, false);
                    i22 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N1117 = c0127p.n();
                    V.q qVarD1117 = V.a.d(c0127p, qVarO19);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0809h c0809h111116 = C0811j.f11351f;
                    C0103d.V(c0809h111116, c0127p, hE19);
                    C0809h c0809h111117 = C0811j.f11350e;
                    C0103d.V(c0809h111117, c0127p, interfaceC0124n0N1117);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i22, c0127p, i22, c0809h);
                    } else {
                        p046m0.a.h(i22, c0127p, i22, c0809h);
                    }
                    C0809h c0809h111118 = C0811j.f11349d;
                    C0103d.V(c0809h111118, c0127p, qVarD1117);
                    p072t.e0 e0VarB19 = p072t.d0.b(AbstractC0785i.h(8), V.b.f3671n, c0127p, 54);
                    i23 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N1118 = c0127p.n();
                    V.q qVarD1118 = V.a.d(c0127p, nVar);
                    c0127p.Z();
                    V.q qVar112 = qVar2;
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h111116, c0127p, e0VarB19);
                    C0103d.V(c0809h111117, c0127p, interfaceC0124n0N1118);
                    if (c0127p.f2058O) {
                        p046m0.a.h(i23, c0127p, i23, c0809h);
                    } else {
                        p046m0.a.h(i23, c0127p, i23, c0809h);
                    }
                    C0103d.V(c0809h111118, c0127p, qVarD1118);
                    c0127p.V(1739227575);
                    if (c0621f5 != null) {
                        if (z12) {
                            i25 = 18;
                        } else {
                            i25 = 16;
                        }
                        c5 = 14;
                        AbstractC0078n.a(c0621f5, null, androidx.compose.foundation.layout.a.t(nVar, i25), j4, c0127p, ((i21 >> 9) & 14) | 48);
                    } else {
                        c5 = 14;
                    }
                    c0127p.q(false);
                    D0.J j1111111 = bVar19.f5205l;
                    if (z12) {
                        jM = p3.l.L(14.5d);
                    } else {
                        jM = p3.l.M(13);
                    }
                    G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(j1111111, 0L, jM, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209), c0127p, i21 & 14, 3072, 57338);
                    c0127p.V(1739236812);
                    if (c0621f6 != null) {
                        long jC19 = C0518u.c(0.8f, j4);
                        if (z12) {
                            i24 = 17;
                        } else {
                            i24 = 15;
                        }
                        AbstractC0078n.a(c0621f6, null, androidx.compose.foundation.layout.a.t(nVar, i24), jC19, c0127p, ((i21 >> 12) & 14) | 48);
                    }
                    c0127p.q(false);
                    c0127p.q(true);
                    c0127p.q(true);
                    c0621f7 = c0621f5;
                    c0621f8 = c0621f6;
                    z14 = z9;
                    z15 = z10;
                    z16 = z11;
                    z17 = z12;
                    z18 = z13;
                    qVar3 = qVar112;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new D2.e() { // from class: V1.v0
                        @Override // D2.e
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iZ = C0103d.Z(i4 | 1);
                            boolean z19 = z18;
                            C0.j(str, aVar, qVar3, c0621f7, c0621f8, z14, z15, z16, z17, z19, (C0127p) obj, iZ, i5);
                            return p064q2.y.f10150a;
                        }
                    };
                }
            }
            i6 |= 24576;
            c0621f4 = c0621f2;
            i11 = i5 & 32;
            if (i11 != 0) {
                if ((196608 & i4) == 0) {
                    z8 = z3;
                    if (c0127p.h(z8)) {
                        i12 = 131072;
                    } else {
                        i12 = androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i6 |= i12;
                }
                i13 = i5 & 64;
                if (i13 != 0) {
                    i6 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (c0127p.h(z4)) {
                        i14 = ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i14 = 524288;
                    }
                    i6 |= i14;
                }
                i15 = i5 & 128;
                if (i15 != 0) {
                    i6 |= 12582912;
                } else if ((i4 & 12582912) == 0) {
                    if (c0127p.h(z5)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i6 |= i16;
                }
                i17 = i5 & 256;
                if (i17 != 0) {
                    i6 |= 100663296;
                } else if ((i4 & 100663296) == 0) {
                    if (c0127p.h(z6)) {
                        i18 = androidx.media3.common.C.BUFFER_FLAG_NOT_DEPENDED_ON;
                    } else {
                        i18 = 33554432;
                    }
                    i6 |= i18;
                }
                i19 = i5 & 512;
                if (i19 != 0) {
                    i6 |= 805306368;
                } else if ((i4 & 805306368) == 0) {
                    if (c0127p.h(z7)) {
                        i20 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                    } else {
                        i20 = 268435456;
                    }
                    i6 |= i20;
                }
                i21 = i6;
                if ((i21 & 306783379) == 306783378) {
                    nVar = V.n.f3688a;
                    if (i26 != 0) {
                        qVar2 = nVar;
                    }
                    if (i7 != 0) {
                        c0621f5 = null;
                    } else {
                        c0621f5 = c0621f3;
                    }
                    if (i9 != 0) {
                        c0621f6 = null;
                    } else {
                        c0621f6 = c0621f4;
                    }
                    if (i11 != 0) {
                        z9 = false;
                    } else {
                        z9 = z8;
                    }
                    if (i13 != 0) {
                        z10 = false;
                    } else {
                        z10 = z4;
                    }
                    if (i15 != 0) {
                        z11 = true;
                    } else {
                        z11 = z5;
                    }
                    if (i17 != 0) {
                        z12 = false;
                    } else {
                        z12 = z6;
                    }
                    if (i19 != 0) {
                        z13 = false;
                    } else {
                        z13 = z7;
                    }
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    W1.b bVar110 = (W1.b) c0127p.l(W1.c.f5209d);
                    if (z12) {
                        f4 = 20;
                    } else {
                        f4 = 16;
                    }
                    p086x.d dVarA110 = p086x.e.a(f4);
                    if (z9) {
                        if (z10) {
                            listU = p067r2.m.u(new C0518u(aVar2.f5173b), new C0518u(aVar2.f5173b));
                        } else {
                            listU = p067r2.m.u(new C0518u(aVar2.f5179h), new C0518u(aVar2.f5180i));
                        }
                        c4 = new p009c0.C(listU, null, 0L, 9187343241974906880L, 0);
                        if (z10) {
                            jD = C0518u.f7295d;
                        } else {
                            jD = C0518u.f7295d;
                        }
                    } else if (z10) {
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(aVar2.f5181j), new C0518u(aVar2.f5181j)), null, 0L, 9187343241974906880L, 0);
                        jD = aVar2.f5179h;
                    } else {
                        if (aVar2.f5172a) {
                            long j1111112 = C0518u.f7295d;
                            c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.14f, j1111112)), new C0518u(C0518u.c(0.06f, j1111112))), null, 0L, 9187343241974906880L, 0);
                        } else {
                            long j1111113 = C0518u.f7295d;
                            c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.88f, j1111113)), new C0518u(C0518u.c(0.52f, j1111113))), null, 0L, 9187343241974906880L, 0);
                        }
                        jD = aVar2.f5173b;
                    }
                    j4 = jD;
                    if (z12) {
                        f5 = 22;
                    } else if (z13) {
                        f5 = 12;
                    } else {
                        f5 = 16;
                    }
                    if (z12) {
                        f6 = 14;
                    } else if (z13) {
                        f6 = 8;
                    } else {
                        f6 = 10;
                    }
                    if (z11) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.45f;
                    }
                    V.q qVarA110 = androidx.compose.foundation.a.a(G2.a.n(p000a.a.z0(p3.l.p(qVar2, f7), z9 ? 10 : 4, dVarA110, 24), dVarA110), c4);
                    float f117 = 1;
                    c0127p.V(-1115930198);
                    if (z9) {
                        abstractC0514pE = new p009c0.S(C0518u.c(0.18f, C0518u.f7295d));
                    } else {
                        abstractC0514pE = W1.c.e(c0127p);
                    }
                    c0127p.q(false);
                    V.q qVarO110 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(p013d1.S.e(qVarA110, f117, abstractC0514pE, dVarA110), z11, null, null, aVar, 6), f5, f6);
                    p069s0.H hE110 = AbstractC0790n.e(V.b.f3665h, false);
                    i22 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N1119 = c0127p.n();
                    V.q qVarD1119 = V.a.d(c0127p, qVarO110);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0809h c0809h111119 = C0811j.f11351f;
                    C0103d.V(c0809h111119, c0127p, hE110);
                    C0809h c0809h1111110 = C0811j.f11350e;
                    C0103d.V(c0809h1111110, c0127p, interfaceC0124n0N1119);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i22, c0127p, i22, c0809h);
                    } else {
                        p046m0.a.h(i22, c0127p, i22, c0809h);
                    }
                    C0809h c0809h1111111 = C0811j.f11349d;
                    C0103d.V(c0809h1111111, c0127p, qVarD1119);
                    p072t.e0 e0VarB110 = p072t.d0.b(AbstractC0785i.h(8), V.b.f3671n, c0127p, 54);
                    i23 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N11110 = c0127p.n();
                    V.q qVarD11110 = V.a.d(c0127p, nVar);
                    c0127p.Z();
                    V.q qVar113 = qVar2;
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h111119, c0127p, e0VarB110);
                    C0103d.V(c0809h1111110, c0127p, interfaceC0124n0N11110);
                    if (c0127p.f2058O) {
                        p046m0.a.h(i23, c0127p, i23, c0809h);
                    } else {
                        p046m0.a.h(i23, c0127p, i23, c0809h);
                    }
                    C0103d.V(c0809h1111111, c0127p, qVarD11110);
                    c0127p.V(1739227575);
                    if (c0621f5 != null) {
                        if (z12) {
                            i25 = 18;
                        } else {
                            i25 = 16;
                        }
                        c5 = 14;
                        AbstractC0078n.a(c0621f5, null, androidx.compose.foundation.layout.a.t(nVar, i25), j4, c0127p, ((i21 >> 9) & 14) | 48);
                    } else {
                        c5 = 14;
                    }
                    c0127p.q(false);
                    D0.J j1111114 = bVar110.f5205l;
                    if (z12) {
                        jM = p3.l.L(14.5d);
                    } else {
                        jM = p3.l.M(13);
                    }
                    G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(j1111114, 0L, jM, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209), c0127p, i21 & 14, 3072, 57338);
                    c0127p.V(1739236812);
                    if (c0621f6 != null) {
                        long jC110 = C0518u.c(0.8f, j4);
                        if (z12) {
                            i24 = 17;
                        } else {
                            i24 = 15;
                        }
                        AbstractC0078n.a(c0621f6, null, androidx.compose.foundation.layout.a.t(nVar, i24), jC110, c0127p, ((i21 >> 12) & 14) | 48);
                    }
                    c0127p.q(false);
                    c0127p.q(true);
                    c0127p.q(true);
                    c0621f7 = c0621f5;
                    c0621f8 = c0621f6;
                    z14 = z9;
                    z15 = z10;
                    z16 = z11;
                    z17 = z12;
                    z18 = z13;
                    qVar3 = qVar113;
                } else {
                    nVar = V.n.f3688a;
                    if (i26 != 0) {
                        qVar2 = nVar;
                    }
                    if (i7 != 0) {
                        c0621f5 = null;
                    } else {
                        c0621f5 = c0621f3;
                    }
                    if (i9 != 0) {
                        c0621f6 = null;
                    } else {
                        c0621f6 = c0621f4;
                    }
                    if (i11 != 0) {
                        z9 = false;
                    } else {
                        z9 = z8;
                    }
                    if (i13 != 0) {
                        z10 = false;
                    } else {
                        z10 = z4;
                    }
                    if (i15 != 0) {
                        z11 = true;
                    } else {
                        z11 = z5;
                    }
                    if (i17 != 0) {
                        z12 = false;
                    } else {
                        z12 = z6;
                    }
                    if (i19 != 0) {
                        z13 = false;
                    } else {
                        z13 = z7;
                    }
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    W1.b bVar111 = (W1.b) c0127p.l(W1.c.f5209d);
                    if (z12) {
                        f4 = 20;
                    } else {
                        f4 = 16;
                    }
                    p086x.d dVarA111 = p086x.e.a(f4);
                    if (z9) {
                        if (z10) {
                            listU = p067r2.m.u(new C0518u(aVar2.f5173b), new C0518u(aVar2.f5173b));
                        } else {
                            listU = p067r2.m.u(new C0518u(aVar2.f5179h), new C0518u(aVar2.f5180i));
                        }
                        c4 = new p009c0.C(listU, null, 0L, 9187343241974906880L, 0);
                        if (z10) {
                            jD = C0518u.f7295d;
                        } else {
                            jD = C0518u.f7295d;
                        }
                    } else if (z10) {
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(aVar2.f5181j), new C0518u(aVar2.f5181j)), null, 0L, 9187343241974906880L, 0);
                        jD = aVar2.f5179h;
                    } else {
                        if (aVar2.f5172a) {
                            long j1111115 = C0518u.f7295d;
                            c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.14f, j1111115)), new C0518u(C0518u.c(0.06f, j1111115))), null, 0L, 9187343241974906880L, 0);
                        } else {
                            long j1111116 = C0518u.f7295d;
                            c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.88f, j1111116)), new C0518u(C0518u.c(0.52f, j1111116))), null, 0L, 9187343241974906880L, 0);
                        }
                        jD = aVar2.f5173b;
                    }
                    j4 = jD;
                    if (z12) {
                        f5 = 22;
                    } else if (z13) {
                        f5 = 12;
                    } else {
                        f5 = 16;
                    }
                    if (z12) {
                        f6 = 14;
                    } else if (z13) {
                        f6 = 8;
                    } else {
                        f6 = 10;
                    }
                    if (z11) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.45f;
                    }
                    V.q qVarA111 = androidx.compose.foundation.a.a(G2.a.n(p000a.a.z0(p3.l.p(qVar2, f7), z9 ? 10 : 4, dVarA111, 24), dVarA111), c4);
                    float f118 = 1;
                    c0127p.V(-1115930198);
                    if (z9) {
                        abstractC0514pE = new p009c0.S(C0518u.c(0.18f, C0518u.f7295d));
                    } else {
                        abstractC0514pE = W1.c.e(c0127p);
                    }
                    c0127p.q(false);
                    V.q qVarO111 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(p013d1.S.e(qVarA111, f118, abstractC0514pE, dVarA111), z11, null, null, aVar, 6), f5, f6);
                    p069s0.H hE111 = AbstractC0790n.e(V.b.f3665h, false);
                    i22 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N11111 = c0127p.n();
                    V.q qVarD11111 = V.a.d(c0127p, qVarO111);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0809h c0809h1111112 = C0811j.f11351f;
                    C0103d.V(c0809h1111112, c0127p, hE111);
                    C0809h c0809h1111113 = C0811j.f11350e;
                    C0103d.V(c0809h1111113, c0127p, interfaceC0124n0N11111);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i22, c0127p, i22, c0809h);
                    } else {
                        p046m0.a.h(i22, c0127p, i22, c0809h);
                    }
                    C0809h c0809h1111114 = C0811j.f11349d;
                    C0103d.V(c0809h1111114, c0127p, qVarD11111);
                    p072t.e0 e0VarB111 = p072t.d0.b(AbstractC0785i.h(8), V.b.f3671n, c0127p, 54);
                    i23 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N11112 = c0127p.n();
                    V.q qVarD11112 = V.a.d(c0127p, nVar);
                    c0127p.Z();
                    V.q qVar114 = qVar2;
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h1111112, c0127p, e0VarB111);
                    C0103d.V(c0809h1111113, c0127p, interfaceC0124n0N11112);
                    if (c0127p.f2058O) {
                        p046m0.a.h(i23, c0127p, i23, c0809h);
                    } else {
                        p046m0.a.h(i23, c0127p, i23, c0809h);
                    }
                    C0103d.V(c0809h1111114, c0127p, qVarD11112);
                    c0127p.V(1739227575);
                    if (c0621f5 != null) {
                        if (z12) {
                            i25 = 18;
                        } else {
                            i25 = 16;
                        }
                        c5 = 14;
                        AbstractC0078n.a(c0621f5, null, androidx.compose.foundation.layout.a.t(nVar, i25), j4, c0127p, ((i21 >> 9) & 14) | 48);
                    } else {
                        c5 = 14;
                    }
                    c0127p.q(false);
                    D0.J j1111117 = bVar111.f5205l;
                    if (z12) {
                        jM = p3.l.L(14.5d);
                    } else {
                        jM = p3.l.M(13);
                    }
                    G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(j1111117, 0L, jM, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209), c0127p, i21 & 14, 3072, 57338);
                    c0127p.V(1739236812);
                    if (c0621f6 != null) {
                        long jC111 = C0518u.c(0.8f, j4);
                        if (z12) {
                            i24 = 17;
                        } else {
                            i24 = 15;
                        }
                        AbstractC0078n.a(c0621f6, null, androidx.compose.foundation.layout.a.t(nVar, i24), jC111, c0127p, ((i21 >> 12) & 14) | 48);
                    }
                    c0127p.q(false);
                    c0127p.q(true);
                    c0127p.q(true);
                    c0621f7 = c0621f5;
                    c0621f8 = c0621f6;
                    z14 = z9;
                    z15 = z10;
                    z16 = z11;
                    z17 = z12;
                    z18 = z13;
                    qVar3 = qVar114;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new D2.e() { // from class: V1.v0
                        @Override // D2.e
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iZ = C0103d.Z(i4 | 1);
                            boolean z19 = z18;
                            C0.j(str, aVar, qVar3, c0621f7, c0621f8, z14, z15, z16, z17, z19, (C0127p) obj, iZ, i5);
                            return p064q2.y.f10150a;
                        }
                    };
                }
            }
            i6 |= 196608;
            z8 = z3;
            i13 = i5 & 64;
            if (i13 != 0) {
                i6 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (c0127p.h(z4)) {
                    i14 = ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i14 = 524288;
                }
                i6 |= i14;
            }
            i15 = i5 & 128;
            if (i15 != 0) {
                i6 |= 12582912;
            } else if ((i4 & 12582912) == 0) {
                if (c0127p.h(z5)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i6 |= i16;
            }
            i17 = i5 & 256;
            if (i17 != 0) {
                i6 |= 100663296;
            } else if ((i4 & 100663296) == 0) {
                if (c0127p.h(z6)) {
                    i18 = androidx.media3.common.C.BUFFER_FLAG_NOT_DEPENDED_ON;
                } else {
                    i18 = 33554432;
                }
                i6 |= i18;
            }
            i19 = i5 & 512;
            if (i19 != 0) {
                i6 |= 805306368;
            } else if ((i4 & 805306368) == 0) {
                if (c0127p.h(z7)) {
                    i20 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                } else {
                    i20 = 268435456;
                }
                i6 |= i20;
            }
            i21 = i6;
            if ((i21 & 306783379) == 306783378) {
                nVar = V.n.f3688a;
                if (i26 != 0) {
                    qVar2 = nVar;
                }
                if (i7 != 0) {
                    c0621f5 = null;
                } else {
                    c0621f5 = c0621f3;
                }
                if (i9 != 0) {
                    c0621f6 = null;
                } else {
                    c0621f6 = c0621f4;
                }
                if (i11 != 0) {
                    z9 = false;
                } else {
                    z9 = z8;
                }
                if (i13 != 0) {
                    z10 = false;
                } else {
                    z10 = z4;
                }
                if (i15 != 0) {
                    z11 = true;
                } else {
                    z11 = z5;
                }
                if (i17 != 0) {
                    z12 = false;
                } else {
                    z12 = z6;
                }
                if (i19 != 0) {
                    z13 = false;
                } else {
                    z13 = z7;
                }
                aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                W1.b bVar112 = (W1.b) c0127p.l(W1.c.f5209d);
                if (z12) {
                    f4 = 20;
                } else {
                    f4 = 16;
                }
                p086x.d dVarA112 = p086x.e.a(f4);
                if (z9) {
                    if (z10) {
                        listU = p067r2.m.u(new C0518u(aVar2.f5173b), new C0518u(aVar2.f5173b));
                    } else {
                        listU = p067r2.m.u(new C0518u(aVar2.f5179h), new C0518u(aVar2.f5180i));
                    }
                    c4 = new p009c0.C(listU, null, 0L, 9187343241974906880L, 0);
                    if (z10) {
                        jD = C0518u.f7295d;
                    } else {
                        jD = C0518u.f7295d;
                    }
                } else if (z10) {
                    c4 = new p009c0.C(p067r2.m.u(new C0518u(aVar2.f5181j), new C0518u(aVar2.f5181j)), null, 0L, 9187343241974906880L, 0);
                    jD = aVar2.f5179h;
                } else {
                    if (aVar2.f5172a) {
                        long j1111118 = C0518u.f7295d;
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.14f, j1111118)), new C0518u(C0518u.c(0.06f, j1111118))), null, 0L, 9187343241974906880L, 0);
                    } else {
                        long j1111119 = C0518u.f7295d;
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.88f, j1111119)), new C0518u(C0518u.c(0.52f, j1111119))), null, 0L, 9187343241974906880L, 0);
                    }
                    jD = aVar2.f5173b;
                }
                j4 = jD;
                if (z12) {
                    f5 = 22;
                } else if (z13) {
                    f5 = 12;
                } else {
                    f5 = 16;
                }
                if (z12) {
                    f6 = 14;
                } else if (z13) {
                    f6 = 8;
                } else {
                    f6 = 10;
                }
                if (z11) {
                    f7 = 1.0f;
                } else {
                    f7 = 0.45f;
                }
                V.q qVarA112 = androidx.compose.foundation.a.a(G2.a.n(p000a.a.z0(p3.l.p(qVar2, f7), z9 ? 10 : 4, dVarA112, 24), dVarA112), c4);
                float f119 = 1;
                c0127p.V(-1115930198);
                if (z9) {
                    abstractC0514pE = new p009c0.S(C0518u.c(0.18f, C0518u.f7295d));
                } else {
                    abstractC0514pE = W1.c.e(c0127p);
                }
                c0127p.q(false);
                V.q qVarO112 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(p013d1.S.e(qVarA112, f119, abstractC0514pE, dVarA112), z11, null, null, aVar, 6), f5, f6);
                p069s0.H hE112 = AbstractC0790n.e(V.b.f3665h, false);
                i22 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N11113 = c0127p.n();
                V.q qVarD11113 = V.a.d(c0127p, qVarO112);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0809h c0809h1111115 = C0811j.f11351f;
                C0103d.V(c0809h1111115, c0127p, hE112);
                C0809h c0809h1111116 = C0811j.f11350e;
                C0103d.V(c0809h1111116, c0127p, interfaceC0124n0N11113);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i22, c0127p, i22, c0809h);
                } else {
                    p046m0.a.h(i22, c0127p, i22, c0809h);
                }
                C0809h c0809h1111117 = C0811j.f11349d;
                C0103d.V(c0809h1111117, c0127p, qVarD11113);
                p072t.e0 e0VarB112 = p072t.d0.b(AbstractC0785i.h(8), V.b.f3671n, c0127p, 54);
                i23 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N11114 = c0127p.n();
                V.q qVarD11114 = V.a.d(c0127p, nVar);
                c0127p.Z();
                V.q qVar115 = qVar2;
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h1111115, c0127p, e0VarB112);
                C0103d.V(c0809h1111116, c0127p, interfaceC0124n0N11114);
                if (c0127p.f2058O) {
                    p046m0.a.h(i23, c0127p, i23, c0809h);
                } else {
                    p046m0.a.h(i23, c0127p, i23, c0809h);
                }
                C0103d.V(c0809h1111117, c0127p, qVarD11114);
                c0127p.V(1739227575);
                if (c0621f5 != null) {
                    if (z12) {
                        i25 = 18;
                    } else {
                        i25 = 16;
                    }
                    c5 = 14;
                    AbstractC0078n.a(c0621f5, null, androidx.compose.foundation.layout.a.t(nVar, i25), j4, c0127p, ((i21 >> 9) & 14) | 48);
                } else {
                    c5 = 14;
                }
                c0127p.q(false);
                D0.J j11111110 = bVar112.f5205l;
                if (z12) {
                    jM = p3.l.L(14.5d);
                } else {
                    jM = p3.l.M(13);
                }
                G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(j11111110, 0L, jM, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209), c0127p, i21 & 14, 3072, 57338);
                c0127p.V(1739236812);
                if (c0621f6 != null) {
                    long jC112 = C0518u.c(0.8f, j4);
                    if (z12) {
                        i24 = 17;
                    } else {
                        i24 = 15;
                    }
                    AbstractC0078n.a(c0621f6, null, androidx.compose.foundation.layout.a.t(nVar, i24), jC112, c0127p, ((i21 >> 12) & 14) | 48);
                }
                c0127p.q(false);
                c0127p.q(true);
                c0127p.q(true);
                c0621f7 = c0621f5;
                c0621f8 = c0621f6;
                z14 = z9;
                z15 = z10;
                z16 = z11;
                z17 = z12;
                z18 = z13;
                qVar3 = qVar115;
            } else {
                nVar = V.n.f3688a;
                if (i26 != 0) {
                    qVar2 = nVar;
                }
                if (i7 != 0) {
                    c0621f5 = null;
                } else {
                    c0621f5 = c0621f3;
                }
                if (i9 != 0) {
                    c0621f6 = null;
                } else {
                    c0621f6 = c0621f4;
                }
                if (i11 != 0) {
                    z9 = false;
                } else {
                    z9 = z8;
                }
                if (i13 != 0) {
                    z10 = false;
                } else {
                    z10 = z4;
                }
                if (i15 != 0) {
                    z11 = true;
                } else {
                    z11 = z5;
                }
                if (i17 != 0) {
                    z12 = false;
                } else {
                    z12 = z6;
                }
                if (i19 != 0) {
                    z13 = false;
                } else {
                    z13 = z7;
                }
                aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                W1.b bVar113 = (W1.b) c0127p.l(W1.c.f5209d);
                if (z12) {
                    f4 = 20;
                } else {
                    f4 = 16;
                }
                p086x.d dVarA113 = p086x.e.a(f4);
                if (z9) {
                    if (z10) {
                        listU = p067r2.m.u(new C0518u(aVar2.f5173b), new C0518u(aVar2.f5173b));
                    } else {
                        listU = p067r2.m.u(new C0518u(aVar2.f5179h), new C0518u(aVar2.f5180i));
                    }
                    c4 = new p009c0.C(listU, null, 0L, 9187343241974906880L, 0);
                    if (z10) {
                        jD = C0518u.f7295d;
                    } else {
                        jD = C0518u.f7295d;
                    }
                } else if (z10) {
                    c4 = new p009c0.C(p067r2.m.u(new C0518u(aVar2.f5181j), new C0518u(aVar2.f5181j)), null, 0L, 9187343241974906880L, 0);
                    jD = aVar2.f5179h;
                } else {
                    if (aVar2.f5172a) {
                        long j11111111 = C0518u.f7295d;
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.14f, j11111111)), new C0518u(C0518u.c(0.06f, j11111111))), null, 0L, 9187343241974906880L, 0);
                    } else {
                        long j11111112 = C0518u.f7295d;
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.88f, j11111112)), new C0518u(C0518u.c(0.52f, j11111112))), null, 0L, 9187343241974906880L, 0);
                    }
                    jD = aVar2.f5173b;
                }
                j4 = jD;
                if (z12) {
                    f5 = 22;
                } else if (z13) {
                    f5 = 12;
                } else {
                    f5 = 16;
                }
                if (z12) {
                    f6 = 14;
                } else if (z13) {
                    f6 = 8;
                } else {
                    f6 = 10;
                }
                if (z11) {
                    f7 = 1.0f;
                } else {
                    f7 = 0.45f;
                }
                V.q qVarA113 = androidx.compose.foundation.a.a(G2.a.n(p000a.a.z0(p3.l.p(qVar2, f7), z9 ? 10 : 4, dVarA113, 24), dVarA113), c4);
                float f1110 = 1;
                c0127p.V(-1115930198);
                if (z9) {
                    abstractC0514pE = new p009c0.S(C0518u.c(0.18f, C0518u.f7295d));
                } else {
                    abstractC0514pE = W1.c.e(c0127p);
                }
                c0127p.q(false);
                V.q qVarO113 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(p013d1.S.e(qVarA113, f1110, abstractC0514pE, dVarA113), z11, null, null, aVar, 6), f5, f6);
                p069s0.H hE113 = AbstractC0790n.e(V.b.f3665h, false);
                i22 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N11115 = c0127p.n();
                V.q qVarD11115 = V.a.d(c0127p, qVarO113);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0809h c0809h1111118 = C0811j.f11351f;
                C0103d.V(c0809h1111118, c0127p, hE113);
                C0809h c0809h1111119 = C0811j.f11350e;
                C0103d.V(c0809h1111119, c0127p, interfaceC0124n0N11115);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i22, c0127p, i22, c0809h);
                } else {
                    p046m0.a.h(i22, c0127p, i22, c0809h);
                }
                C0809h c0809h11111110 = C0811j.f11349d;
                C0103d.V(c0809h11111110, c0127p, qVarD11115);
                p072t.e0 e0VarB113 = p072t.d0.b(AbstractC0785i.h(8), V.b.f3671n, c0127p, 54);
                i23 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N11116 = c0127p.n();
                V.q qVarD11116 = V.a.d(c0127p, nVar);
                c0127p.Z();
                V.q qVar116 = qVar2;
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h1111118, c0127p, e0VarB113);
                C0103d.V(c0809h1111119, c0127p, interfaceC0124n0N11116);
                if (c0127p.f2058O) {
                    p046m0.a.h(i23, c0127p, i23, c0809h);
                } else {
                    p046m0.a.h(i23, c0127p, i23, c0809h);
                }
                C0103d.V(c0809h11111110, c0127p, qVarD11116);
                c0127p.V(1739227575);
                if (c0621f5 != null) {
                    if (z12) {
                        i25 = 18;
                    } else {
                        i25 = 16;
                    }
                    c5 = 14;
                    AbstractC0078n.a(c0621f5, null, androidx.compose.foundation.layout.a.t(nVar, i25), j4, c0127p, ((i21 >> 9) & 14) | 48);
                } else {
                    c5 = 14;
                }
                c0127p.q(false);
                D0.J j11111113 = bVar113.f5205l;
                if (z12) {
                    jM = p3.l.L(14.5d);
                } else {
                    jM = p3.l.M(13);
                }
                G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(j11111113, 0L, jM, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209), c0127p, i21 & 14, 3072, 57338);
                c0127p.V(1739236812);
                if (c0621f6 != null) {
                    long jC113 = C0518u.c(0.8f, j4);
                    if (z12) {
                        i24 = 17;
                    } else {
                        i24 = 15;
                    }
                    AbstractC0078n.a(c0621f6, null, androidx.compose.foundation.layout.a.t(nVar, i24), jC113, c0127p, ((i21 >> 12) & 14) | 48);
                }
                c0127p.q(false);
                c0127p.q(true);
                c0127p.q(true);
                c0621f7 = c0621f5;
                c0621f8 = c0621f6;
                z14 = z9;
                z15 = z10;
                z16 = z11;
                z17 = z12;
                z18 = z13;
                qVar3 = qVar116;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new D2.e() { // from class: V1.v0
                    @Override // D2.e
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iZ = C0103d.Z(i4 | 1);
                        boolean z19 = z18;
                        C0.j(str, aVar, qVar3, c0621f7, c0621f8, z14, z15, z16, z17, z19, (C0127p) obj, iZ, i5);
                        return p064q2.y.f10150a;
                    }
                };
            }
        }
        i6 |= 3072;
        c0621f3 = c0621f;
        i9 = i5 & 16;
        if (i9 != 0) {
            if ((i4 & 24576) == 0) {
                c0621f4 = c0621f2;
                if (c0127p.g(c0621f4)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i6 |= i10;
            }
            i11 = i5 & 32;
            if (i11 != 0) {
                if ((196608 & i4) == 0) {
                    z8 = z3;
                    if (c0127p.h(z8)) {
                        i12 = 131072;
                    } else {
                        i12 = androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i6 |= i12;
                }
                i13 = i5 & 64;
                if (i13 != 0) {
                    i6 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (c0127p.h(z4)) {
                        i14 = ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i14 = 524288;
                    }
                    i6 |= i14;
                }
                i15 = i5 & 128;
                if (i15 != 0) {
                    i6 |= 12582912;
                } else if ((i4 & 12582912) == 0) {
                    if (c0127p.h(z5)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i6 |= i16;
                }
                i17 = i5 & 256;
                if (i17 != 0) {
                    i6 |= 100663296;
                } else if ((i4 & 100663296) == 0) {
                    if (c0127p.h(z6)) {
                        i18 = androidx.media3.common.C.BUFFER_FLAG_NOT_DEPENDED_ON;
                    } else {
                        i18 = 33554432;
                    }
                    i6 |= i18;
                }
                i19 = i5 & 512;
                if (i19 != 0) {
                    i6 |= 805306368;
                } else if ((i4 & 805306368) == 0) {
                    if (c0127p.h(z7)) {
                        i20 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                    } else {
                        i20 = 268435456;
                    }
                    i6 |= i20;
                }
                i21 = i6;
                if ((i21 & 306783379) == 306783378) {
                    nVar = V.n.f3688a;
                    if (i26 != 0) {
                        qVar2 = nVar;
                    }
                    if (i7 != 0) {
                        c0621f5 = null;
                    } else {
                        c0621f5 = c0621f3;
                    }
                    if (i9 != 0) {
                        c0621f6 = null;
                    } else {
                        c0621f6 = c0621f4;
                    }
                    if (i11 != 0) {
                        z9 = false;
                    } else {
                        z9 = z8;
                    }
                    if (i13 != 0) {
                        z10 = false;
                    } else {
                        z10 = z4;
                    }
                    if (i15 != 0) {
                        z11 = true;
                    } else {
                        z11 = z5;
                    }
                    if (i17 != 0) {
                        z12 = false;
                    } else {
                        z12 = z6;
                    }
                    if (i19 != 0) {
                        z13 = false;
                    } else {
                        z13 = z7;
                    }
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    W1.b bVar114 = (W1.b) c0127p.l(W1.c.f5209d);
                    if (z12) {
                        f4 = 20;
                    } else {
                        f4 = 16;
                    }
                    p086x.d dVarA114 = p086x.e.a(f4);
                    if (z9) {
                        if (z10) {
                            listU = p067r2.m.u(new C0518u(aVar2.f5173b), new C0518u(aVar2.f5173b));
                        } else {
                            listU = p067r2.m.u(new C0518u(aVar2.f5179h), new C0518u(aVar2.f5180i));
                        }
                        c4 = new p009c0.C(listU, null, 0L, 9187343241974906880L, 0);
                        if (z10) {
                            jD = C0518u.f7295d;
                        } else {
                            jD = C0518u.f7295d;
                        }
                    } else if (z10) {
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(aVar2.f5181j), new C0518u(aVar2.f5181j)), null, 0L, 9187343241974906880L, 0);
                        jD = aVar2.f5179h;
                    } else {
                        if (aVar2.f5172a) {
                            long j11111114 = C0518u.f7295d;
                            c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.14f, j11111114)), new C0518u(C0518u.c(0.06f, j11111114))), null, 0L, 9187343241974906880L, 0);
                        } else {
                            long j11111115 = C0518u.f7295d;
                            c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.88f, j11111115)), new C0518u(C0518u.c(0.52f, j11111115))), null, 0L, 9187343241974906880L, 0);
                        }
                        jD = aVar2.f5173b;
                    }
                    j4 = jD;
                    if (z12) {
                        f5 = 22;
                    } else if (z13) {
                        f5 = 12;
                    } else {
                        f5 = 16;
                    }
                    if (z12) {
                        f6 = 14;
                    } else if (z13) {
                        f6 = 8;
                    } else {
                        f6 = 10;
                    }
                    if (z11) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.45f;
                    }
                    V.q qVarA114 = androidx.compose.foundation.a.a(G2.a.n(p000a.a.z0(p3.l.p(qVar2, f7), z9 ? 10 : 4, dVarA114, 24), dVarA114), c4);
                    float f1111 = 1;
                    c0127p.V(-1115930198);
                    if (z9) {
                        abstractC0514pE = new p009c0.S(C0518u.c(0.18f, C0518u.f7295d));
                    } else {
                        abstractC0514pE = W1.c.e(c0127p);
                    }
                    c0127p.q(false);
                    V.q qVarO114 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(p013d1.S.e(qVarA114, f1111, abstractC0514pE, dVarA114), z11, null, null, aVar, 6), f5, f6);
                    p069s0.H hE114 = AbstractC0790n.e(V.b.f3665h, false);
                    i22 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N11117 = c0127p.n();
                    V.q qVarD11117 = V.a.d(c0127p, qVarO114);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0809h c0809h11111111 = C0811j.f11351f;
                    C0103d.V(c0809h11111111, c0127p, hE114);
                    C0809h c0809h11111112 = C0811j.f11350e;
                    C0103d.V(c0809h11111112, c0127p, interfaceC0124n0N11117);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i22, c0127p, i22, c0809h);
                    } else {
                        p046m0.a.h(i22, c0127p, i22, c0809h);
                    }
                    C0809h c0809h11111113 = C0811j.f11349d;
                    C0103d.V(c0809h11111113, c0127p, qVarD11117);
                    p072t.e0 e0VarB114 = p072t.d0.b(AbstractC0785i.h(8), V.b.f3671n, c0127p, 54);
                    i23 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N11118 = c0127p.n();
                    V.q qVarD11118 = V.a.d(c0127p, nVar);
                    c0127p.Z();
                    V.q qVar117 = qVar2;
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h11111111, c0127p, e0VarB114);
                    C0103d.V(c0809h11111112, c0127p, interfaceC0124n0N11118);
                    if (c0127p.f2058O) {
                        p046m0.a.h(i23, c0127p, i23, c0809h);
                    } else {
                        p046m0.a.h(i23, c0127p, i23, c0809h);
                    }
                    C0103d.V(c0809h11111113, c0127p, qVarD11118);
                    c0127p.V(1739227575);
                    if (c0621f5 != null) {
                        if (z12) {
                            i25 = 18;
                        } else {
                            i25 = 16;
                        }
                        c5 = 14;
                        AbstractC0078n.a(c0621f5, null, androidx.compose.foundation.layout.a.t(nVar, i25), j4, c0127p, ((i21 >> 9) & 14) | 48);
                    } else {
                        c5 = 14;
                    }
                    c0127p.q(false);
                    D0.J j11111116 = bVar114.f5205l;
                    if (z12) {
                        jM = p3.l.L(14.5d);
                    } else {
                        jM = p3.l.M(13);
                    }
                    G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(j11111116, 0L, jM, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209), c0127p, i21 & 14, 3072, 57338);
                    c0127p.V(1739236812);
                    if (c0621f6 != null) {
                        long jC114 = C0518u.c(0.8f, j4);
                        if (z12) {
                            i24 = 17;
                        } else {
                            i24 = 15;
                        }
                        AbstractC0078n.a(c0621f6, null, androidx.compose.foundation.layout.a.t(nVar, i24), jC114, c0127p, ((i21 >> 12) & 14) | 48);
                    }
                    c0127p.q(false);
                    c0127p.q(true);
                    c0127p.q(true);
                    c0621f7 = c0621f5;
                    c0621f8 = c0621f6;
                    z14 = z9;
                    z15 = z10;
                    z16 = z11;
                    z17 = z12;
                    z18 = z13;
                    qVar3 = qVar117;
                } else {
                    nVar = V.n.f3688a;
                    if (i26 != 0) {
                        qVar2 = nVar;
                    }
                    if (i7 != 0) {
                        c0621f5 = null;
                    } else {
                        c0621f5 = c0621f3;
                    }
                    if (i9 != 0) {
                        c0621f6 = null;
                    } else {
                        c0621f6 = c0621f4;
                    }
                    if (i11 != 0) {
                        z9 = false;
                    } else {
                        z9 = z8;
                    }
                    if (i13 != 0) {
                        z10 = false;
                    } else {
                        z10 = z4;
                    }
                    if (i15 != 0) {
                        z11 = true;
                    } else {
                        z11 = z5;
                    }
                    if (i17 != 0) {
                        z12 = false;
                    } else {
                        z12 = z6;
                    }
                    if (i19 != 0) {
                        z13 = false;
                    } else {
                        z13 = z7;
                    }
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    W1.b bVar115 = (W1.b) c0127p.l(W1.c.f5209d);
                    if (z12) {
                        f4 = 20;
                    } else {
                        f4 = 16;
                    }
                    p086x.d dVarA115 = p086x.e.a(f4);
                    if (z9) {
                        if (z10) {
                            listU = p067r2.m.u(new C0518u(aVar2.f5173b), new C0518u(aVar2.f5173b));
                        } else {
                            listU = p067r2.m.u(new C0518u(aVar2.f5179h), new C0518u(aVar2.f5180i));
                        }
                        c4 = new p009c0.C(listU, null, 0L, 9187343241974906880L, 0);
                        if (z10) {
                            jD = C0518u.f7295d;
                        } else {
                            jD = C0518u.f7295d;
                        }
                    } else if (z10) {
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(aVar2.f5181j), new C0518u(aVar2.f5181j)), null, 0L, 9187343241974906880L, 0);
                        jD = aVar2.f5179h;
                    } else {
                        if (aVar2.f5172a) {
                            long j11111117 = C0518u.f7295d;
                            c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.14f, j11111117)), new C0518u(C0518u.c(0.06f, j11111117))), null, 0L, 9187343241974906880L, 0);
                        } else {
                            long j11111118 = C0518u.f7295d;
                            c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.88f, j11111118)), new C0518u(C0518u.c(0.52f, j11111118))), null, 0L, 9187343241974906880L, 0);
                        }
                        jD = aVar2.f5173b;
                    }
                    j4 = jD;
                    if (z12) {
                        f5 = 22;
                    } else if (z13) {
                        f5 = 12;
                    } else {
                        f5 = 16;
                    }
                    if (z12) {
                        f6 = 14;
                    } else if (z13) {
                        f6 = 8;
                    } else {
                        f6 = 10;
                    }
                    if (z11) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.45f;
                    }
                    V.q qVarA115 = androidx.compose.foundation.a.a(G2.a.n(p000a.a.z0(p3.l.p(qVar2, f7), z9 ? 10 : 4, dVarA115, 24), dVarA115), c4);
                    float f1112 = 1;
                    c0127p.V(-1115930198);
                    if (z9) {
                        abstractC0514pE = new p009c0.S(C0518u.c(0.18f, C0518u.f7295d));
                    } else {
                        abstractC0514pE = W1.c.e(c0127p);
                    }
                    c0127p.q(false);
                    V.q qVarO115 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(p013d1.S.e(qVarA115, f1112, abstractC0514pE, dVarA115), z11, null, null, aVar, 6), f5, f6);
                    p069s0.H hE115 = AbstractC0790n.e(V.b.f3665h, false);
                    i22 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N11119 = c0127p.n();
                    V.q qVarD11119 = V.a.d(c0127p, qVarO115);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0809h c0809h11111114 = C0811j.f11351f;
                    C0103d.V(c0809h11111114, c0127p, hE115);
                    C0809h c0809h11111115 = C0811j.f11350e;
                    C0103d.V(c0809h11111115, c0127p, interfaceC0124n0N11119);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i22, c0127p, i22, c0809h);
                    } else {
                        p046m0.a.h(i22, c0127p, i22, c0809h);
                    }
                    C0809h c0809h11111116 = C0811j.f11349d;
                    C0103d.V(c0809h11111116, c0127p, qVarD11119);
                    p072t.e0 e0VarB115 = p072t.d0.b(AbstractC0785i.h(8), V.b.f3671n, c0127p, 54);
                    i23 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N111110 = c0127p.n();
                    V.q qVarD111110 = V.a.d(c0127p, nVar);
                    c0127p.Z();
                    V.q qVar118 = qVar2;
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h11111114, c0127p, e0VarB115);
                    C0103d.V(c0809h11111115, c0127p, interfaceC0124n0N111110);
                    if (c0127p.f2058O) {
                        p046m0.a.h(i23, c0127p, i23, c0809h);
                    } else {
                        p046m0.a.h(i23, c0127p, i23, c0809h);
                    }
                    C0103d.V(c0809h11111116, c0127p, qVarD111110);
                    c0127p.V(1739227575);
                    if (c0621f5 != null) {
                        if (z12) {
                            i25 = 18;
                        } else {
                            i25 = 16;
                        }
                        c5 = 14;
                        AbstractC0078n.a(c0621f5, null, androidx.compose.foundation.layout.a.t(nVar, i25), j4, c0127p, ((i21 >> 9) & 14) | 48);
                    } else {
                        c5 = 14;
                    }
                    c0127p.q(false);
                    D0.J j11111119 = bVar115.f5205l;
                    if (z12) {
                        jM = p3.l.L(14.5d);
                    } else {
                        jM = p3.l.M(13);
                    }
                    G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(j11111119, 0L, jM, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209), c0127p, i21 & 14, 3072, 57338);
                    c0127p.V(1739236812);
                    if (c0621f6 != null) {
                        long jC115 = C0518u.c(0.8f, j4);
                        if (z12) {
                            i24 = 17;
                        } else {
                            i24 = 15;
                        }
                        AbstractC0078n.a(c0621f6, null, androidx.compose.foundation.layout.a.t(nVar, i24), jC115, c0127p, ((i21 >> 12) & 14) | 48);
                    }
                    c0127p.q(false);
                    c0127p.q(true);
                    c0127p.q(true);
                    c0621f7 = c0621f5;
                    c0621f8 = c0621f6;
                    z14 = z9;
                    z15 = z10;
                    z16 = z11;
                    z17 = z12;
                    z18 = z13;
                    qVar3 = qVar118;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new D2.e() { // from class: V1.v0
                        @Override // D2.e
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iZ = C0103d.Z(i4 | 1);
                            boolean z19 = z18;
                            C0.j(str, aVar, qVar3, c0621f7, c0621f8, z14, z15, z16, z17, z19, (C0127p) obj, iZ, i5);
                            return p064q2.y.f10150a;
                        }
                    };
                }
            }
            i6 |= 196608;
            z8 = z3;
            i13 = i5 & 64;
            if (i13 != 0) {
                i6 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (c0127p.h(z4)) {
                    i14 = ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i14 = 524288;
                }
                i6 |= i14;
            }
            i15 = i5 & 128;
            if (i15 != 0) {
                i6 |= 12582912;
            } else if ((i4 & 12582912) == 0) {
                if (c0127p.h(z5)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i6 |= i16;
            }
            i17 = i5 & 256;
            if (i17 != 0) {
                i6 |= 100663296;
            } else if ((i4 & 100663296) == 0) {
                if (c0127p.h(z6)) {
                    i18 = androidx.media3.common.C.BUFFER_FLAG_NOT_DEPENDED_ON;
                } else {
                    i18 = 33554432;
                }
                i6 |= i18;
            }
            i19 = i5 & 512;
            if (i19 != 0) {
                i6 |= 805306368;
            } else if ((i4 & 805306368) == 0) {
                if (c0127p.h(z7)) {
                    i20 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                } else {
                    i20 = 268435456;
                }
                i6 |= i20;
            }
            i21 = i6;
            if ((i21 & 306783379) == 306783378) {
                nVar = V.n.f3688a;
                if (i26 != 0) {
                    qVar2 = nVar;
                }
                if (i7 != 0) {
                    c0621f5 = null;
                } else {
                    c0621f5 = c0621f3;
                }
                if (i9 != 0) {
                    c0621f6 = null;
                } else {
                    c0621f6 = c0621f4;
                }
                if (i11 != 0) {
                    z9 = false;
                } else {
                    z9 = z8;
                }
                if (i13 != 0) {
                    z10 = false;
                } else {
                    z10 = z4;
                }
                if (i15 != 0) {
                    z11 = true;
                } else {
                    z11 = z5;
                }
                if (i17 != 0) {
                    z12 = false;
                } else {
                    z12 = z6;
                }
                if (i19 != 0) {
                    z13 = false;
                } else {
                    z13 = z7;
                }
                aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                W1.b bVar116 = (W1.b) c0127p.l(W1.c.f5209d);
                if (z12) {
                    f4 = 20;
                } else {
                    f4 = 16;
                }
                p086x.d dVarA116 = p086x.e.a(f4);
                if (z9) {
                    if (z10) {
                        listU = p067r2.m.u(new C0518u(aVar2.f5173b), new C0518u(aVar2.f5173b));
                    } else {
                        listU = p067r2.m.u(new C0518u(aVar2.f5179h), new C0518u(aVar2.f5180i));
                    }
                    c4 = new p009c0.C(listU, null, 0L, 9187343241974906880L, 0);
                    if (z10) {
                        jD = C0518u.f7295d;
                    } else {
                        jD = C0518u.f7295d;
                    }
                } else if (z10) {
                    c4 = new p009c0.C(p067r2.m.u(new C0518u(aVar2.f5181j), new C0518u(aVar2.f5181j)), null, 0L, 9187343241974906880L, 0);
                    jD = aVar2.f5179h;
                } else {
                    if (aVar2.f5172a) {
                        long j111111110 = C0518u.f7295d;
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.14f, j111111110)), new C0518u(C0518u.c(0.06f, j111111110))), null, 0L, 9187343241974906880L, 0);
                    } else {
                        long j111111111 = C0518u.f7295d;
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.88f, j111111111)), new C0518u(C0518u.c(0.52f, j111111111))), null, 0L, 9187343241974906880L, 0);
                    }
                    jD = aVar2.f5173b;
                }
                j4 = jD;
                if (z12) {
                    f5 = 22;
                } else if (z13) {
                    f5 = 12;
                } else {
                    f5 = 16;
                }
                if (z12) {
                    f6 = 14;
                } else if (z13) {
                    f6 = 8;
                } else {
                    f6 = 10;
                }
                if (z11) {
                    f7 = 1.0f;
                } else {
                    f7 = 0.45f;
                }
                V.q qVarA116 = androidx.compose.foundation.a.a(G2.a.n(p000a.a.z0(p3.l.p(qVar2, f7), z9 ? 10 : 4, dVarA116, 24), dVarA116), c4);
                float f1113 = 1;
                c0127p.V(-1115930198);
                if (z9) {
                    abstractC0514pE = new p009c0.S(C0518u.c(0.18f, C0518u.f7295d));
                } else {
                    abstractC0514pE = W1.c.e(c0127p);
                }
                c0127p.q(false);
                V.q qVarO116 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(p013d1.S.e(qVarA116, f1113, abstractC0514pE, dVarA116), z11, null, null, aVar, 6), f5, f6);
                p069s0.H hE116 = AbstractC0790n.e(V.b.f3665h, false);
                i22 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N111111 = c0127p.n();
                V.q qVarD111111 = V.a.d(c0127p, qVarO116);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0809h c0809h11111117 = C0811j.f11351f;
                C0103d.V(c0809h11111117, c0127p, hE116);
                C0809h c0809h11111118 = C0811j.f11350e;
                C0103d.V(c0809h11111118, c0127p, interfaceC0124n0N111111);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i22, c0127p, i22, c0809h);
                } else {
                    p046m0.a.h(i22, c0127p, i22, c0809h);
                }
                C0809h c0809h11111119 = C0811j.f11349d;
                C0103d.V(c0809h11111119, c0127p, qVarD111111);
                p072t.e0 e0VarB116 = p072t.d0.b(AbstractC0785i.h(8), V.b.f3671n, c0127p, 54);
                i23 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N111112 = c0127p.n();
                V.q qVarD111112 = V.a.d(c0127p, nVar);
                c0127p.Z();
                V.q qVar119 = qVar2;
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h11111117, c0127p, e0VarB116);
                C0103d.V(c0809h11111118, c0127p, interfaceC0124n0N111112);
                if (c0127p.f2058O) {
                    p046m0.a.h(i23, c0127p, i23, c0809h);
                } else {
                    p046m0.a.h(i23, c0127p, i23, c0809h);
                }
                C0103d.V(c0809h11111119, c0127p, qVarD111112);
                c0127p.V(1739227575);
                if (c0621f5 != null) {
                    if (z12) {
                        i25 = 18;
                    } else {
                        i25 = 16;
                    }
                    c5 = 14;
                    AbstractC0078n.a(c0621f5, null, androidx.compose.foundation.layout.a.t(nVar, i25), j4, c0127p, ((i21 >> 9) & 14) | 48);
                } else {
                    c5 = 14;
                }
                c0127p.q(false);
                D0.J j111111112 = bVar116.f5205l;
                if (z12) {
                    jM = p3.l.L(14.5d);
                } else {
                    jM = p3.l.M(13);
                }
                G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(j111111112, 0L, jM, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209), c0127p, i21 & 14, 3072, 57338);
                c0127p.V(1739236812);
                if (c0621f6 != null) {
                    long jC116 = C0518u.c(0.8f, j4);
                    if (z12) {
                        i24 = 17;
                    } else {
                        i24 = 15;
                    }
                    AbstractC0078n.a(c0621f6, null, androidx.compose.foundation.layout.a.t(nVar, i24), jC116, c0127p, ((i21 >> 12) & 14) | 48);
                }
                c0127p.q(false);
                c0127p.q(true);
                c0127p.q(true);
                c0621f7 = c0621f5;
                c0621f8 = c0621f6;
                z14 = z9;
                z15 = z10;
                z16 = z11;
                z17 = z12;
                z18 = z13;
                qVar3 = qVar119;
            } else {
                nVar = V.n.f3688a;
                if (i26 != 0) {
                    qVar2 = nVar;
                }
                if (i7 != 0) {
                    c0621f5 = null;
                } else {
                    c0621f5 = c0621f3;
                }
                if (i9 != 0) {
                    c0621f6 = null;
                } else {
                    c0621f6 = c0621f4;
                }
                if (i11 != 0) {
                    z9 = false;
                } else {
                    z9 = z8;
                }
                if (i13 != 0) {
                    z10 = false;
                } else {
                    z10 = z4;
                }
                if (i15 != 0) {
                    z11 = true;
                } else {
                    z11 = z5;
                }
                if (i17 != 0) {
                    z12 = false;
                } else {
                    z12 = z6;
                }
                if (i19 != 0) {
                    z13 = false;
                } else {
                    z13 = z7;
                }
                aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                W1.b bVar117 = (W1.b) c0127p.l(W1.c.f5209d);
                if (z12) {
                    f4 = 20;
                } else {
                    f4 = 16;
                }
                p086x.d dVarA117 = p086x.e.a(f4);
                if (z9) {
                    if (z10) {
                        listU = p067r2.m.u(new C0518u(aVar2.f5173b), new C0518u(aVar2.f5173b));
                    } else {
                        listU = p067r2.m.u(new C0518u(aVar2.f5179h), new C0518u(aVar2.f5180i));
                    }
                    c4 = new p009c0.C(listU, null, 0L, 9187343241974906880L, 0);
                    if (z10) {
                        jD = C0518u.f7295d;
                    } else {
                        jD = C0518u.f7295d;
                    }
                } else if (z10) {
                    c4 = new p009c0.C(p067r2.m.u(new C0518u(aVar2.f5181j), new C0518u(aVar2.f5181j)), null, 0L, 9187343241974906880L, 0);
                    jD = aVar2.f5179h;
                } else {
                    if (aVar2.f5172a) {
                        long j111111113 = C0518u.f7295d;
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.14f, j111111113)), new C0518u(C0518u.c(0.06f, j111111113))), null, 0L, 9187343241974906880L, 0);
                    } else {
                        long j111111114 = C0518u.f7295d;
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.88f, j111111114)), new C0518u(C0518u.c(0.52f, j111111114))), null, 0L, 9187343241974906880L, 0);
                    }
                    jD = aVar2.f5173b;
                }
                j4 = jD;
                if (z12) {
                    f5 = 22;
                } else if (z13) {
                    f5 = 12;
                } else {
                    f5 = 16;
                }
                if (z12) {
                    f6 = 14;
                } else if (z13) {
                    f6 = 8;
                } else {
                    f6 = 10;
                }
                if (z11) {
                    f7 = 1.0f;
                } else {
                    f7 = 0.45f;
                }
                V.q qVarA117 = androidx.compose.foundation.a.a(G2.a.n(p000a.a.z0(p3.l.p(qVar2, f7), z9 ? 10 : 4, dVarA117, 24), dVarA117), c4);
                float f1114 = 1;
                c0127p.V(-1115930198);
                if (z9) {
                    abstractC0514pE = new p009c0.S(C0518u.c(0.18f, C0518u.f7295d));
                } else {
                    abstractC0514pE = W1.c.e(c0127p);
                }
                c0127p.q(false);
                V.q qVarO117 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(p013d1.S.e(qVarA117, f1114, abstractC0514pE, dVarA117), z11, null, null, aVar, 6), f5, f6);
                p069s0.H hE117 = AbstractC0790n.e(V.b.f3665h, false);
                i22 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N111113 = c0127p.n();
                V.q qVarD111113 = V.a.d(c0127p, qVarO117);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0809h c0809h111111110 = C0811j.f11351f;
                C0103d.V(c0809h111111110, c0127p, hE117);
                C0809h c0809h111111111 = C0811j.f11350e;
                C0103d.V(c0809h111111111, c0127p, interfaceC0124n0N111113);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i22, c0127p, i22, c0809h);
                } else {
                    p046m0.a.h(i22, c0127p, i22, c0809h);
                }
                C0809h c0809h111111112 = C0811j.f11349d;
                C0103d.V(c0809h111111112, c0127p, qVarD111113);
                p072t.e0 e0VarB117 = p072t.d0.b(AbstractC0785i.h(8), V.b.f3671n, c0127p, 54);
                i23 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N111114 = c0127p.n();
                V.q qVarD111114 = V.a.d(c0127p, nVar);
                c0127p.Z();
                V.q qVar1110 = qVar2;
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h111111110, c0127p, e0VarB117);
                C0103d.V(c0809h111111111, c0127p, interfaceC0124n0N111114);
                if (c0127p.f2058O) {
                    p046m0.a.h(i23, c0127p, i23, c0809h);
                } else {
                    p046m0.a.h(i23, c0127p, i23, c0809h);
                }
                C0103d.V(c0809h111111112, c0127p, qVarD111114);
                c0127p.V(1739227575);
                if (c0621f5 != null) {
                    if (z12) {
                        i25 = 18;
                    } else {
                        i25 = 16;
                    }
                    c5 = 14;
                    AbstractC0078n.a(c0621f5, null, androidx.compose.foundation.layout.a.t(nVar, i25), j4, c0127p, ((i21 >> 9) & 14) | 48);
                } else {
                    c5 = 14;
                }
                c0127p.q(false);
                D0.J j111111115 = bVar117.f5205l;
                if (z12) {
                    jM = p3.l.L(14.5d);
                } else {
                    jM = p3.l.M(13);
                }
                G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(j111111115, 0L, jM, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209), c0127p, i21 & 14, 3072, 57338);
                c0127p.V(1739236812);
                if (c0621f6 != null) {
                    long jC117 = C0518u.c(0.8f, j4);
                    if (z12) {
                        i24 = 17;
                    } else {
                        i24 = 15;
                    }
                    AbstractC0078n.a(c0621f6, null, androidx.compose.foundation.layout.a.t(nVar, i24), jC117, c0127p, ((i21 >> 12) & 14) | 48);
                }
                c0127p.q(false);
                c0127p.q(true);
                c0127p.q(true);
                c0621f7 = c0621f5;
                c0621f8 = c0621f6;
                z14 = z9;
                z15 = z10;
                z16 = z11;
                z17 = z12;
                z18 = z13;
                qVar3 = qVar1110;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new D2.e() { // from class: V1.v0
                    @Override // D2.e
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iZ = C0103d.Z(i4 | 1);
                        boolean z19 = z18;
                        C0.j(str, aVar, qVar3, c0621f7, c0621f8, z14, z15, z16, z17, z19, (C0127p) obj, iZ, i5);
                        return p064q2.y.f10150a;
                    }
                };
            }
        }
        i6 |= 24576;
        c0621f4 = c0621f2;
        i11 = i5 & 32;
        if (i11 != 0) {
            if ((196608 & i4) == 0) {
                z8 = z3;
                if (c0127p.h(z8)) {
                    i12 = 131072;
                } else {
                    i12 = androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i6 |= i12;
            }
            i13 = i5 & 64;
            if (i13 != 0) {
                i6 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (c0127p.h(z4)) {
                    i14 = ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i14 = 524288;
                }
                i6 |= i14;
            }
            i15 = i5 & 128;
            if (i15 != 0) {
                i6 |= 12582912;
            } else if ((i4 & 12582912) == 0) {
                if (c0127p.h(z5)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i6 |= i16;
            }
            i17 = i5 & 256;
            if (i17 != 0) {
                i6 |= 100663296;
            } else if ((i4 & 100663296) == 0) {
                if (c0127p.h(z6)) {
                    i18 = androidx.media3.common.C.BUFFER_FLAG_NOT_DEPENDED_ON;
                } else {
                    i18 = 33554432;
                }
                i6 |= i18;
            }
            i19 = i5 & 512;
            if (i19 != 0) {
                i6 |= 805306368;
            } else if ((i4 & 805306368) == 0) {
                if (c0127p.h(z7)) {
                    i20 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                } else {
                    i20 = 268435456;
                }
                i6 |= i20;
            }
            i21 = i6;
            if ((i21 & 306783379) == 306783378) {
                nVar = V.n.f3688a;
                if (i26 != 0) {
                    qVar2 = nVar;
                }
                if (i7 != 0) {
                    c0621f5 = null;
                } else {
                    c0621f5 = c0621f3;
                }
                if (i9 != 0) {
                    c0621f6 = null;
                } else {
                    c0621f6 = c0621f4;
                }
                if (i11 != 0) {
                    z9 = false;
                } else {
                    z9 = z8;
                }
                if (i13 != 0) {
                    z10 = false;
                } else {
                    z10 = z4;
                }
                if (i15 != 0) {
                    z11 = true;
                } else {
                    z11 = z5;
                }
                if (i17 != 0) {
                    z12 = false;
                } else {
                    z12 = z6;
                }
                if (i19 != 0) {
                    z13 = false;
                } else {
                    z13 = z7;
                }
                aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                W1.b bVar118 = (W1.b) c0127p.l(W1.c.f5209d);
                if (z12) {
                    f4 = 20;
                } else {
                    f4 = 16;
                }
                p086x.d dVarA118 = p086x.e.a(f4);
                if (z9) {
                    if (z10) {
                        listU = p067r2.m.u(new C0518u(aVar2.f5173b), new C0518u(aVar2.f5173b));
                    } else {
                        listU = p067r2.m.u(new C0518u(aVar2.f5179h), new C0518u(aVar2.f5180i));
                    }
                    c4 = new p009c0.C(listU, null, 0L, 9187343241974906880L, 0);
                    if (z10) {
                        jD = C0518u.f7295d;
                    } else {
                        jD = C0518u.f7295d;
                    }
                } else if (z10) {
                    c4 = new p009c0.C(p067r2.m.u(new C0518u(aVar2.f5181j), new C0518u(aVar2.f5181j)), null, 0L, 9187343241974906880L, 0);
                    jD = aVar2.f5179h;
                } else {
                    if (aVar2.f5172a) {
                        long j111111116 = C0518u.f7295d;
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.14f, j111111116)), new C0518u(C0518u.c(0.06f, j111111116))), null, 0L, 9187343241974906880L, 0);
                    } else {
                        long j111111117 = C0518u.f7295d;
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.88f, j111111117)), new C0518u(C0518u.c(0.52f, j111111117))), null, 0L, 9187343241974906880L, 0);
                    }
                    jD = aVar2.f5173b;
                }
                j4 = jD;
                if (z12) {
                    f5 = 22;
                } else if (z13) {
                    f5 = 12;
                } else {
                    f5 = 16;
                }
                if (z12) {
                    f6 = 14;
                } else if (z13) {
                    f6 = 8;
                } else {
                    f6 = 10;
                }
                if (z11) {
                    f7 = 1.0f;
                } else {
                    f7 = 0.45f;
                }
                V.q qVarA118 = androidx.compose.foundation.a.a(G2.a.n(p000a.a.z0(p3.l.p(qVar2, f7), z9 ? 10 : 4, dVarA118, 24), dVarA118), c4);
                float f1115 = 1;
                c0127p.V(-1115930198);
                if (z9) {
                    abstractC0514pE = new p009c0.S(C0518u.c(0.18f, C0518u.f7295d));
                } else {
                    abstractC0514pE = W1.c.e(c0127p);
                }
                c0127p.q(false);
                V.q qVarO118 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(p013d1.S.e(qVarA118, f1115, abstractC0514pE, dVarA118), z11, null, null, aVar, 6), f5, f6);
                p069s0.H hE118 = AbstractC0790n.e(V.b.f3665h, false);
                i22 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N111115 = c0127p.n();
                V.q qVarD111115 = V.a.d(c0127p, qVarO118);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0809h c0809h111111113 = C0811j.f11351f;
                C0103d.V(c0809h111111113, c0127p, hE118);
                C0809h c0809h111111114 = C0811j.f11350e;
                C0103d.V(c0809h111111114, c0127p, interfaceC0124n0N111115);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i22, c0127p, i22, c0809h);
                } else {
                    p046m0.a.h(i22, c0127p, i22, c0809h);
                }
                C0809h c0809h111111115 = C0811j.f11349d;
                C0103d.V(c0809h111111115, c0127p, qVarD111115);
                p072t.e0 e0VarB118 = p072t.d0.b(AbstractC0785i.h(8), V.b.f3671n, c0127p, 54);
                i23 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N111116 = c0127p.n();
                V.q qVarD111116 = V.a.d(c0127p, nVar);
                c0127p.Z();
                V.q qVar1111 = qVar2;
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h111111113, c0127p, e0VarB118);
                C0103d.V(c0809h111111114, c0127p, interfaceC0124n0N111116);
                if (c0127p.f2058O) {
                    p046m0.a.h(i23, c0127p, i23, c0809h);
                } else {
                    p046m0.a.h(i23, c0127p, i23, c0809h);
                }
                C0103d.V(c0809h111111115, c0127p, qVarD111116);
                c0127p.V(1739227575);
                if (c0621f5 != null) {
                    if (z12) {
                        i25 = 18;
                    } else {
                        i25 = 16;
                    }
                    c5 = 14;
                    AbstractC0078n.a(c0621f5, null, androidx.compose.foundation.layout.a.t(nVar, i25), j4, c0127p, ((i21 >> 9) & 14) | 48);
                } else {
                    c5 = 14;
                }
                c0127p.q(false);
                D0.J j111111118 = bVar118.f5205l;
                if (z12) {
                    jM = p3.l.L(14.5d);
                } else {
                    jM = p3.l.M(13);
                }
                G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(j111111118, 0L, jM, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209), c0127p, i21 & 14, 3072, 57338);
                c0127p.V(1739236812);
                if (c0621f6 != null) {
                    long jC118 = C0518u.c(0.8f, j4);
                    if (z12) {
                        i24 = 17;
                    } else {
                        i24 = 15;
                    }
                    AbstractC0078n.a(c0621f6, null, androidx.compose.foundation.layout.a.t(nVar, i24), jC118, c0127p, ((i21 >> 12) & 14) | 48);
                }
                c0127p.q(false);
                c0127p.q(true);
                c0127p.q(true);
                c0621f7 = c0621f5;
                c0621f8 = c0621f6;
                z14 = z9;
                z15 = z10;
                z16 = z11;
                z17 = z12;
                z18 = z13;
                qVar3 = qVar1111;
            } else {
                nVar = V.n.f3688a;
                if (i26 != 0) {
                    qVar2 = nVar;
                }
                if (i7 != 0) {
                    c0621f5 = null;
                } else {
                    c0621f5 = c0621f3;
                }
                if (i9 != 0) {
                    c0621f6 = null;
                } else {
                    c0621f6 = c0621f4;
                }
                if (i11 != 0) {
                    z9 = false;
                } else {
                    z9 = z8;
                }
                if (i13 != 0) {
                    z10 = false;
                } else {
                    z10 = z4;
                }
                if (i15 != 0) {
                    z11 = true;
                } else {
                    z11 = z5;
                }
                if (i17 != 0) {
                    z12 = false;
                } else {
                    z12 = z6;
                }
                if (i19 != 0) {
                    z13 = false;
                } else {
                    z13 = z7;
                }
                aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                W1.b bVar119 = (W1.b) c0127p.l(W1.c.f5209d);
                if (z12) {
                    f4 = 20;
                } else {
                    f4 = 16;
                }
                p086x.d dVarA119 = p086x.e.a(f4);
                if (z9) {
                    if (z10) {
                        listU = p067r2.m.u(new C0518u(aVar2.f5173b), new C0518u(aVar2.f5173b));
                    } else {
                        listU = p067r2.m.u(new C0518u(aVar2.f5179h), new C0518u(aVar2.f5180i));
                    }
                    c4 = new p009c0.C(listU, null, 0L, 9187343241974906880L, 0);
                    if (z10) {
                        jD = C0518u.f7295d;
                    } else {
                        jD = C0518u.f7295d;
                    }
                } else if (z10) {
                    c4 = new p009c0.C(p067r2.m.u(new C0518u(aVar2.f5181j), new C0518u(aVar2.f5181j)), null, 0L, 9187343241974906880L, 0);
                    jD = aVar2.f5179h;
                } else {
                    if (aVar2.f5172a) {
                        long j111111119 = C0518u.f7295d;
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.14f, j111111119)), new C0518u(C0518u.c(0.06f, j111111119))), null, 0L, 9187343241974906880L, 0);
                    } else {
                        long j1111111110 = C0518u.f7295d;
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.88f, j1111111110)), new C0518u(C0518u.c(0.52f, j1111111110))), null, 0L, 9187343241974906880L, 0);
                    }
                    jD = aVar2.f5173b;
                }
                j4 = jD;
                if (z12) {
                    f5 = 22;
                } else if (z13) {
                    f5 = 12;
                } else {
                    f5 = 16;
                }
                if (z12) {
                    f6 = 14;
                } else if (z13) {
                    f6 = 8;
                } else {
                    f6 = 10;
                }
                if (z11) {
                    f7 = 1.0f;
                } else {
                    f7 = 0.45f;
                }
                V.q qVarA119 = androidx.compose.foundation.a.a(G2.a.n(p000a.a.z0(p3.l.p(qVar2, f7), z9 ? 10 : 4, dVarA119, 24), dVarA119), c4);
                float f1116 = 1;
                c0127p.V(-1115930198);
                if (z9) {
                    abstractC0514pE = new p009c0.S(C0518u.c(0.18f, C0518u.f7295d));
                } else {
                    abstractC0514pE = W1.c.e(c0127p);
                }
                c0127p.q(false);
                V.q qVarO119 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(p013d1.S.e(qVarA119, f1116, abstractC0514pE, dVarA119), z11, null, null, aVar, 6), f5, f6);
                p069s0.H hE119 = AbstractC0790n.e(V.b.f3665h, false);
                i22 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N111117 = c0127p.n();
                V.q qVarD111117 = V.a.d(c0127p, qVarO119);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0809h c0809h111111116 = C0811j.f11351f;
                C0103d.V(c0809h111111116, c0127p, hE119);
                C0809h c0809h111111117 = C0811j.f11350e;
                C0103d.V(c0809h111111117, c0127p, interfaceC0124n0N111117);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i22, c0127p, i22, c0809h);
                } else {
                    p046m0.a.h(i22, c0127p, i22, c0809h);
                }
                C0809h c0809h111111118 = C0811j.f11349d;
                C0103d.V(c0809h111111118, c0127p, qVarD111117);
                p072t.e0 e0VarB119 = p072t.d0.b(AbstractC0785i.h(8), V.b.f3671n, c0127p, 54);
                i23 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N111118 = c0127p.n();
                V.q qVarD111118 = V.a.d(c0127p, nVar);
                c0127p.Z();
                V.q qVar1112 = qVar2;
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h111111116, c0127p, e0VarB119);
                C0103d.V(c0809h111111117, c0127p, interfaceC0124n0N111118);
                if (c0127p.f2058O) {
                    p046m0.a.h(i23, c0127p, i23, c0809h);
                } else {
                    p046m0.a.h(i23, c0127p, i23, c0809h);
                }
                C0103d.V(c0809h111111118, c0127p, qVarD111118);
                c0127p.V(1739227575);
                if (c0621f5 != null) {
                    if (z12) {
                        i25 = 18;
                    } else {
                        i25 = 16;
                    }
                    c5 = 14;
                    AbstractC0078n.a(c0621f5, null, androidx.compose.foundation.layout.a.t(nVar, i25), j4, c0127p, ((i21 >> 9) & 14) | 48);
                } else {
                    c5 = 14;
                }
                c0127p.q(false);
                D0.J j1111111111 = bVar119.f5205l;
                if (z12) {
                    jM = p3.l.L(14.5d);
                } else {
                    jM = p3.l.M(13);
                }
                G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(j1111111111, 0L, jM, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209), c0127p, i21 & 14, 3072, 57338);
                c0127p.V(1739236812);
                if (c0621f6 != null) {
                    long jC119 = C0518u.c(0.8f, j4);
                    if (z12) {
                        i24 = 17;
                    } else {
                        i24 = 15;
                    }
                    AbstractC0078n.a(c0621f6, null, androidx.compose.foundation.layout.a.t(nVar, i24), jC119, c0127p, ((i21 >> 12) & 14) | 48);
                }
                c0127p.q(false);
                c0127p.q(true);
                c0127p.q(true);
                c0621f7 = c0621f5;
                c0621f8 = c0621f6;
                z14 = z9;
                z15 = z10;
                z16 = z11;
                z17 = z12;
                z18 = z13;
                qVar3 = qVar1112;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new D2.e() { // from class: V1.v0
                    @Override // D2.e
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iZ = C0103d.Z(i4 | 1);
                        boolean z19 = z18;
                        C0.j(str, aVar, qVar3, c0621f7, c0621f8, z14, z15, z16, z17, z19, (C0127p) obj, iZ, i5);
                        return p064q2.y.f10150a;
                    }
                };
            }
        }
        i6 |= 196608;
        z8 = z3;
        i13 = i5 & 64;
        if (i13 != 0) {
            i6 |= 1572864;
        } else if ((i4 & 1572864) == 0) {
            if (c0127p.h(z4)) {
                i14 = ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i14 = 524288;
            }
            i6 |= i14;
        }
        i15 = i5 & 128;
        if (i15 != 0) {
            i6 |= 12582912;
        } else if ((i4 & 12582912) == 0) {
            if (c0127p.h(z5)) {
                i16 = 8388608;
            } else {
                i16 = 4194304;
            }
            i6 |= i16;
        }
        i17 = i5 & 256;
        if (i17 != 0) {
            i6 |= 100663296;
        } else if ((i4 & 100663296) == 0) {
            if (c0127p.h(z6)) {
                i18 = androidx.media3.common.C.BUFFER_FLAG_NOT_DEPENDED_ON;
            } else {
                i18 = 33554432;
            }
            i6 |= i18;
        }
        i19 = i5 & 512;
        if (i19 != 0) {
            i6 |= 805306368;
        } else if ((i4 & 805306368) == 0) {
            if (c0127p.h(z7)) {
                i20 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
            } else {
                i20 = 268435456;
            }
            i6 |= i20;
        }
        i21 = i6;
        if ((i21 & 306783379) == 306783378) {
            nVar = V.n.f3688a;
            if (i26 != 0) {
                qVar2 = nVar;
            }
            if (i7 != 0) {
                c0621f5 = null;
            } else {
                c0621f5 = c0621f3;
            }
            if (i9 != 0) {
                c0621f6 = null;
            } else {
                c0621f6 = c0621f4;
            }
            if (i11 != 0) {
                z9 = false;
            } else {
                z9 = z8;
            }
            if (i13 != 0) {
                z10 = false;
            } else {
                z10 = z4;
            }
            if (i15 != 0) {
                z11 = true;
            } else {
                z11 = z5;
            }
            if (i17 != 0) {
                z12 = false;
            } else {
                z12 = z6;
            }
            if (i19 != 0) {
                z13 = false;
            } else {
                z13 = z7;
            }
            aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar1110 = (W1.b) c0127p.l(W1.c.f5209d);
            if (z12) {
                f4 = 20;
            } else {
                f4 = 16;
            }
            p086x.d dVarA1110 = p086x.e.a(f4);
            if (z9) {
                if (z10) {
                    listU = p067r2.m.u(new C0518u(aVar2.f5173b), new C0518u(aVar2.f5173b));
                } else {
                    listU = p067r2.m.u(new C0518u(aVar2.f5179h), new C0518u(aVar2.f5180i));
                }
                c4 = new p009c0.C(listU, null, 0L, 9187343241974906880L, 0);
                if (z10) {
                    jD = C0518u.f7295d;
                } else {
                    jD = C0518u.f7295d;
                }
            } else if (z10) {
                c4 = new p009c0.C(p067r2.m.u(new C0518u(aVar2.f5181j), new C0518u(aVar2.f5181j)), null, 0L, 9187343241974906880L, 0);
                jD = aVar2.f5179h;
            } else {
                if (aVar2.f5172a) {
                    long j1111111112 = C0518u.f7295d;
                    c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.14f, j1111111112)), new C0518u(C0518u.c(0.06f, j1111111112))), null, 0L, 9187343241974906880L, 0);
                } else {
                    long j1111111113 = C0518u.f7295d;
                    c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.88f, j1111111113)), new C0518u(C0518u.c(0.52f, j1111111113))), null, 0L, 9187343241974906880L, 0);
                }
                jD = aVar2.f5173b;
            }
            j4 = jD;
            if (z12) {
                f5 = 22;
            } else if (z13) {
                f5 = 12;
            } else {
                f5 = 16;
            }
            if (z12) {
                f6 = 14;
            } else if (z13) {
                f6 = 8;
            } else {
                f6 = 10;
            }
            if (z11) {
                f7 = 1.0f;
            } else {
                f7 = 0.45f;
            }
            V.q qVarA1110 = androidx.compose.foundation.a.a(G2.a.n(p000a.a.z0(p3.l.p(qVar2, f7), z9 ? 10 : 4, dVarA1110, 24), dVarA1110), c4);
            float f1117 = 1;
            c0127p.V(-1115930198);
            if (z9) {
                abstractC0514pE = new p009c0.S(C0518u.c(0.18f, C0518u.f7295d));
            } else {
                abstractC0514pE = W1.c.e(c0127p);
            }
            c0127p.q(false);
            V.q qVarO1110 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(p013d1.S.e(qVarA1110, f1117, abstractC0514pE, dVarA1110), z11, null, null, aVar, 6), f5, f6);
            p069s0.H hE1110 = AbstractC0790n.e(V.b.f3665h, false);
            i22 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N111119 = c0127p.n();
            V.q qVarD111119 = V.a.d(c0127p, qVarO1110);
            InterfaceC0812k.f11355c.getClass();
            c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0809h c0809h111111119 = C0811j.f11351f;
            C0103d.V(c0809h111111119, c0127p, hE1110);
            C0809h c0809h1111111110 = C0811j.f11350e;
            C0103d.V(c0809h1111111110, c0127p, interfaceC0124n0N111119);
            c0809h = C0811j.f11352g;
            if (c0127p.f2058O) {
                p046m0.a.h(i22, c0127p, i22, c0809h);
            } else {
                p046m0.a.h(i22, c0127p, i22, c0809h);
            }
            C0809h c0809h1111111111 = C0811j.f11349d;
            C0103d.V(c0809h1111111111, c0127p, qVarD111119);
            p072t.e0 e0VarB1110 = p072t.d0.b(AbstractC0785i.h(8), V.b.f3671n, c0127p, 54);
            i23 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N1111110 = c0127p.n();
            V.q qVarD1111110 = V.a.d(c0127p, nVar);
            c0127p.Z();
            V.q qVar1113 = qVar2;
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h111111119, c0127p, e0VarB1110);
            C0103d.V(c0809h1111111110, c0127p, interfaceC0124n0N1111110);
            if (c0127p.f2058O) {
                p046m0.a.h(i23, c0127p, i23, c0809h);
            } else {
                p046m0.a.h(i23, c0127p, i23, c0809h);
            }
            C0103d.V(c0809h1111111111, c0127p, qVarD1111110);
            c0127p.V(1739227575);
            if (c0621f5 != null) {
                if (z12) {
                    i25 = 18;
                } else {
                    i25 = 16;
                }
                c5 = 14;
                AbstractC0078n.a(c0621f5, null, androidx.compose.foundation.layout.a.t(nVar, i25), j4, c0127p, ((i21 >> 9) & 14) | 48);
            } else {
                c5 = 14;
            }
            c0127p.q(false);
            D0.J j1111111114 = bVar1110.f5205l;
            if (z12) {
                jM = p3.l.L(14.5d);
            } else {
                jM = p3.l.M(13);
            }
            G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(j1111111114, 0L, jM, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209), c0127p, i21 & 14, 3072, 57338);
            c0127p.V(1739236812);
            if (c0621f6 != null) {
                long jC1110 = C0518u.c(0.8f, j4);
                if (z12) {
                    i24 = 17;
                } else {
                    i24 = 15;
                }
                AbstractC0078n.a(c0621f6, null, androidx.compose.foundation.layout.a.t(nVar, i24), jC1110, c0127p, ((i21 >> 12) & 14) | 48);
            }
            c0127p.q(false);
            c0127p.q(true);
            c0127p.q(true);
            c0621f7 = c0621f5;
            c0621f8 = c0621f6;
            z14 = z9;
            z15 = z10;
            z16 = z11;
            z17 = z12;
            z18 = z13;
            qVar3 = qVar1113;
        } else {
            nVar = V.n.f3688a;
            if (i26 != 0) {
                qVar2 = nVar;
            }
            if (i7 != 0) {
                c0621f5 = null;
            } else {
                c0621f5 = c0621f3;
            }
            if (i9 != 0) {
                c0621f6 = null;
            } else {
                c0621f6 = c0621f4;
            }
            if (i11 != 0) {
                z9 = false;
            } else {
                z9 = z8;
            }
            if (i13 != 0) {
                z10 = false;
            } else {
                z10 = z4;
            }
            if (i15 != 0) {
                z11 = true;
            } else {
                z11 = z5;
            }
            if (i17 != 0) {
                z12 = false;
            } else {
                z12 = z6;
            }
            if (i19 != 0) {
                z13 = false;
            } else {
                z13 = z7;
            }
            aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar1111 = (W1.b) c0127p.l(W1.c.f5209d);
            if (z12) {
                f4 = 20;
            } else {
                f4 = 16;
            }
            p086x.d dVarA1111 = p086x.e.a(f4);
            if (z9) {
                if (z10) {
                    listU = p067r2.m.u(new C0518u(aVar2.f5173b), new C0518u(aVar2.f5173b));
                } else {
                    listU = p067r2.m.u(new C0518u(aVar2.f5179h), new C0518u(aVar2.f5180i));
                }
                c4 = new p009c0.C(listU, null, 0L, 9187343241974906880L, 0);
                if (z10) {
                    jD = C0518u.f7295d;
                } else {
                    jD = C0518u.f7295d;
                }
            } else if (z10) {
                c4 = new p009c0.C(p067r2.m.u(new C0518u(aVar2.f5181j), new C0518u(aVar2.f5181j)), null, 0L, 9187343241974906880L, 0);
                jD = aVar2.f5179h;
            } else {
                if (aVar2.f5172a) {
                    long j1111111115 = C0518u.f7295d;
                    c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.14f, j1111111115)), new C0518u(C0518u.c(0.06f, j1111111115))), null, 0L, 9187343241974906880L, 0);
                } else {
                    long j1111111116 = C0518u.f7295d;
                    c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.88f, j1111111116)), new C0518u(C0518u.c(0.52f, j1111111116))), null, 0L, 9187343241974906880L, 0);
                }
                jD = aVar2.f5173b;
            }
            j4 = jD;
            if (z12) {
                f5 = 22;
            } else if (z13) {
                f5 = 12;
            } else {
                f5 = 16;
            }
            if (z12) {
                f6 = 14;
            } else if (z13) {
                f6 = 8;
            } else {
                f6 = 10;
            }
            if (z11) {
                f7 = 1.0f;
            } else {
                f7 = 0.45f;
            }
            V.q qVarA1111 = androidx.compose.foundation.a.a(G2.a.n(p000a.a.z0(p3.l.p(qVar2, f7), z9 ? 10 : 4, dVarA1111, 24), dVarA1111), c4);
            float f1118 = 1;
            c0127p.V(-1115930198);
            if (z9) {
                abstractC0514pE = new p009c0.S(C0518u.c(0.18f, C0518u.f7295d));
            } else {
                abstractC0514pE = W1.c.e(c0127p);
            }
            c0127p.q(false);
            V.q qVarO1111 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(p013d1.S.e(qVarA1111, f1118, abstractC0514pE, dVarA1111), z11, null, null, aVar, 6), f5, f6);
            p069s0.H hE1111 = AbstractC0790n.e(V.b.f3665h, false);
            i22 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N1111111 = c0127p.n();
            V.q qVarD1111111 = V.a.d(c0127p, qVarO1111);
            InterfaceC0812k.f11355c.getClass();
            c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0809h c0809h1111111112 = C0811j.f11351f;
            C0103d.V(c0809h1111111112, c0127p, hE1111);
            C0809h c0809h1111111113 = C0811j.f11350e;
            C0103d.V(c0809h1111111113, c0127p, interfaceC0124n0N1111111);
            c0809h = C0811j.f11352g;
            if (c0127p.f2058O) {
                p046m0.a.h(i22, c0127p, i22, c0809h);
            } else {
                p046m0.a.h(i22, c0127p, i22, c0809h);
            }
            C0809h c0809h1111111114 = C0811j.f11349d;
            C0103d.V(c0809h1111111114, c0127p, qVarD1111111);
            p072t.e0 e0VarB1111 = p072t.d0.b(AbstractC0785i.h(8), V.b.f3671n, c0127p, 54);
            i23 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N1111112 = c0127p.n();
            V.q qVarD1111112 = V.a.d(c0127p, nVar);
            c0127p.Z();
            V.q qVar1114 = qVar2;
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h1111111112, c0127p, e0VarB1111);
            C0103d.V(c0809h1111111113, c0127p, interfaceC0124n0N1111112);
            if (c0127p.f2058O) {
                p046m0.a.h(i23, c0127p, i23, c0809h);
            } else {
                p046m0.a.h(i23, c0127p, i23, c0809h);
            }
            C0103d.V(c0809h1111111114, c0127p, qVarD1111112);
            c0127p.V(1739227575);
            if (c0621f5 != null) {
                if (z12) {
                    i25 = 18;
                } else {
                    i25 = 16;
                }
                c5 = 14;
                AbstractC0078n.a(c0621f5, null, androidx.compose.foundation.layout.a.t(nVar, i25), j4, c0127p, ((i21 >> 9) & 14) | 48);
            } else {
                c5 = 14;
            }
            c0127p.q(false);
            D0.J j1111111117 = bVar1111.f5205l;
            if (z12) {
                jM = p3.l.L(14.5d);
            } else {
                jM = p3.l.M(13);
            }
            G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(j1111111117, 0L, jM, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209), c0127p, i21 & 14, 3072, 57338);
            c0127p.V(1739236812);
            if (c0621f6 != null) {
                long jC1111 = C0518u.c(0.8f, j4);
                if (z12) {
                    i24 = 17;
                } else {
                    i24 = 15;
                }
                AbstractC0078n.a(c0621f6, null, androidx.compose.foundation.layout.a.t(nVar, i24), jC1111, c0127p, ((i21 >> 12) & 14) | 48);
            }
            c0127p.q(false);
            c0127p.q(true);
            c0127p.q(true);
            c0621f7 = c0621f5;
            c0621f8 = c0621f6;
            z14 = z9;
            z15 = z10;
            z16 = z11;
            z17 = z12;
            z18 = z13;
            qVar3 = qVar1114;
        }
        c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new D2.e() { // from class: V1.v0
                @Override // D2.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = C0103d.Z(i4 | 1);
                    boolean z19 = z18;
                    C0.j(str, aVar, qVar3, c0621f7, c0621f8, z14, z15, z16, z17, z19, (C0127p) obj, iZ, i5);
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011b  */
    /* JADX WARN: Code duplicated, block: B:102:0x0121  */
    /* JADX WARN: Code duplicated, block: B:104:0x0125  */
    /* JADX WARN: Code duplicated, block: B:105:0x0128  */
    /* JADX WARN: Code duplicated, block: B:108:0x0136  */
    /* JADX WARN: Code duplicated, block: B:110:0x013b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x013d  */
    /* JADX WARN: Code duplicated, block: B:112:0x0140  */
    /* JADX WARN: Code duplicated, block: B:115:0x014f  */
    /* JADX WARN: Code duplicated, block: B:117:0x015f  */
    /* JADX WARN: Code duplicated, block: B:118:0x018b  */
    /* JADX WARN: Code duplicated, block: B:121:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:124:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:125:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:128:0x020f  */
    /* JADX WARN: Code duplicated, block: B:129:0x0213  */
    /* JADX WARN: Code duplicated, block: B:132:0x0226  */
    /* JADX WARN: Code duplicated, block: B:134:0x0234  */
    /* JADX WARN: Code duplicated, block: B:138:0x026b  */
    /* JADX WARN: Code duplicated, block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x007b  */
    /* JADX WARN: Code duplicated, block: B:44:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086  */
    /* JADX WARN: Code duplicated, block: B:50:0x008c  */
    /* JADX WARN: Code duplicated, block: B:51:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0098  */
    /* JADX WARN: Code duplicated, block: B:57:0x009c  */
    /* JADX WARN: Code duplicated, block: B:59:0x009f  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:81:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:92:0x0109  */
    /* JADX WARN: Code duplicated, block: B:94:0x010d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0110  */
    /* JADX WARN: Code duplicated, block: B:97:0x0114  */
    /* JADX WARN: Code duplicated, block: B:98:0x0117  */
    public static final void k(final C0621f c0621f, final D2.a aVar, V.q qVar, final String str, boolean z3, boolean z4, final float f4, float f5, C0518u c0518u, boolean z5, C0127p c0127p, final int i4, final int i5) {
        int i6;
        int i7;
        int i8;
        int i9;
        final float f6;
        int i10;
        int i11;
        C0518u c0518u2;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z6;
        boolean z7;
        boolean z8;
        W1.a aVar2;
        p086x.d dVar;
        long j4;
        V.q qVarT;
        boolean z9;
        V.q qVarN;
        float f7;
        int i16;
        C0810i c0810i;
        C0809h c0809h;
        final C0518u c0518u3;
        final boolean z10;
        final boolean z11;
        final boolean z12;
        final V.q qVar2;
        p009c0.C cR;
        C0133s0 c0133s0U;
        int i17;
        E2.l.e("onClick", aVar);
        c0127p.X(-1874991864);
        if ((i4 & 6) == 0) {
            i6 = (c0127p.g(c0621f) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= c0127p.i(aVar) ? 32 : 16;
        }
        int i18 = i6 | RendererCapabilities.DECODER_SUPPORT_MASK;
        if ((i4 & 3072) == 0) {
            i18 |= c0127p.g(str) ? 2048 : 1024;
        }
        int i19 = i5 & 16;
        if (i19 == 0) {
            if ((i4 & 24576) == 0) {
                i18 |= c0127p.h(z3) ? 16384 : 8192;
            }
            i7 = i5 & 32;
            if (i7 != 0) {
                if ((196608 & i4) == 0) {
                    if (c0127p.h(z4)) {
                        i8 = 131072;
                    } else {
                        i8 = androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i18 |= i8;
                }
                if ((1572864 & i4) == 0) {
                    if (c0127p.d(f4)) {
                        i17 = ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i17 = 524288;
                    }
                    i18 |= i17;
                }
                i9 = i5 & 128;
                if (i9 != 0) {
                    if ((12582912 & i4) == 0) {
                        f6 = f5;
                        if (c0127p.d(f6)) {
                            i10 = 8388608;
                        } else {
                            i10 = 4194304;
                        }
                        i18 |= i10;
                    }
                    i11 = i5 & 256;
                    if (i11 != 0) {
                        if ((100663296 & i4) == 0) {
                            c0518u2 = c0518u;
                            if (c0127p.g(c0518u2)) {
                                i12 = androidx.media3.common.C.BUFFER_FLAG_NOT_DEPENDED_ON;
                            } else {
                                i12 = 33554432;
                            }
                            i18 |= i12;
                        }
                        i13 = i5 & 512;
                        if (i13 != 0) {
                            i18 |= 805306368;
                        } else if ((i4 & 805306368) == 0) {
                            if (c0127p.h(z5)) {
                                i14 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                            } else {
                                i14 = 268435456;
                            }
                            i18 |= i14;
                        }
                        i15 = i18;
                        if ((i15 & 306783379) == 306783378 || !c0127p.C()) {
                            V.n nVar = V.n.f3688a;
                            if (i19 != 0) {
                                z6 = false;
                            } else {
                                z6 = z3;
                            }
                            if (i7 != 0) {
                                z7 = true;
                            } else {
                                z7 = z4;
                            }
                            if (i9 != 0) {
                                f6 = 20;
                            }
                            if (i11 != 0) {
                                c0518u2 = null;
                            }
                            if (i13 != 0) {
                                z8 = true;
                            } else {
                                z8 = z5;
                            }
                            aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                            dVar = p086x.e.f12236a;
                            if (c0518u2 != null) {
                                j4 = c0518u2.f7301a;
                            } else if (z6) {
                                j4 = aVar2.f5179h;
                            } else {
                                j4 = aVar2.f5173b;
                            }
                            long j5 = j4;
                            qVarT = androidx.compose.foundation.layout.a.t(nVar, f4);
                            c0127p.V(605138313);
                            if (z8) {
                                V.q qVarN2 = G2.a.n(p000a.a.z0(qVarT, 3, dVar, 24), dVar);
                                if (aVar2.f5172a) {
                                    long j6 = C0518u.f7295d;
                                    cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.13f, j6)), new C0518u(C0518u.c(0.05f, j6))), 0.0f, 14);
                                } else {
                                    long j7 = C0518u.f7295d;
                                    cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.92f, j7)), new C0518u(C0518u.c(0.55f, j7))), 0.0f, 14);
                                }
                                V.q qVarA = androidx.compose.foundation.a.a(qVarN2, cR);
                                z9 = true;
                                qVarN = p013d1.S.e(qVarA, 1, W1.c.e(c0127p), dVar);
                            } else {
                                z9 = true;
                                qVarN = G2.a.n(qVarT, dVar);
                            }
                            c0127p.q(false);
                            if (z7) {
                                f7 = 1.0f;
                            } else {
                                f7 = 0.4f;
                            }
                            V.q qVarF = androidx.compose.foundation.a.f(p3.l.p(qVarN, f7), z7, null, null, aVar, 6);
                            p069s0.H hE = AbstractC0790n.e(V.b.f3665h, false);
                            i16 = c0127p.f2059P;
                            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
                            V.q qVarD = V.a.d(c0127p, qVarF);
                            InterfaceC0812k.f11355c.getClass();
                            c0810i = C0811j.f11347b;
                            c0127p.Z();
                            if (c0127p.f2058O) {
                                c0127p.m(c0810i);
                            } else {
                                c0127p.i0();
                            }
                            C0103d.V(C0811j.f11351f, c0127p, hE);
                            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
                            c0809h = C0811j.f11352g;
                            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i16))) {
                                p046m0.a.h(i16, c0127p, i16, c0809h);
                            }
                            C0103d.V(C0811j.f11349d, c0127p, qVarD);
                            AbstractC0078n.a(c0621f, str, androidx.compose.foundation.layout.a.t(nVar, f6), j5, c0127p, (i15 & 14) | ((i15 >> 6) & 112));
                            c0127p.q(true);
                            f6 = f6;
                            c0518u3 = c0518u2;
                            z10 = z6;
                            z11 = z7;
                            z12 = z8;
                            qVar2 = nVar;
                        } else {
                            c0127p.Q();
                            qVar2 = qVar;
                            z10 = z3;
                            z11 = z4;
                            c0518u3 = c0518u2;
                            z12 = z5;
                        }
                        c0133s0U = c0127p.u();
                        if (c0133s0U != null) {
                            c0133s0U.f2101d = new D2.e() { // from class: V1.w0
                                @Override // D2.e
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iZ = C0103d.Z(i4 | 1);
                                    C0621f c0621f2 = c0621f;
                                    boolean z13 = z12;
                                    C0.k(c0621f2, aVar, qVar2, str, z10, z11, f4, f6, c0518u3, z13, (C0127p) obj, iZ, i5);
                                    return p064q2.y.f10150a;
                                }
                            };
                        }
                    }
                    i18 |= 100663296;
                    c0518u2 = c0518u;
                    i13 = i5 & 512;
                    if (i13 != 0) {
                        i18 |= 805306368;
                    } else if ((i4 & 805306368) == 0) {
                        if (c0127p.h(z5)) {
                            i14 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                        } else {
                            i14 = 268435456;
                        }
                        i18 |= i14;
                    }
                    i15 = i18;
                    if ((i15 & 306783379) == 306783378) {
                        V.n nVar2 = V.n.f3688a;
                        if (i19 != 0) {
                            z6 = false;
                        } else {
                            z6 = z3;
                        }
                        if (i7 != 0) {
                            z7 = true;
                        } else {
                            z7 = z4;
                        }
                        if (i9 != 0) {
                            f6 = 20;
                        }
                        if (i11 != 0) {
                            c0518u2 = null;
                        }
                        if (i13 != 0) {
                            z8 = true;
                        } else {
                            z8 = z5;
                        }
                        aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                        dVar = p086x.e.f12236a;
                        if (c0518u2 != null) {
                            j4 = c0518u2.f7301a;
                        } else if (z6) {
                            j4 = aVar2.f5179h;
                        } else {
                            j4 = aVar2.f5173b;
                        }
                        long j8 = j4;
                        qVarT = androidx.compose.foundation.layout.a.t(nVar2, f4);
                        c0127p.V(605138313);
                        if (z8) {
                            V.q qVarN3 = G2.a.n(p000a.a.z0(qVarT, 3, dVar, 24), dVar);
                            if (aVar2.f5172a) {
                                long j9 = C0518u.f7295d;
                                cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.13f, j9)), new C0518u(C0518u.c(0.05f, j9))), 0.0f, 14);
                            } else {
                                long j10 = C0518u.f7295d;
                                cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.92f, j10)), new C0518u(C0518u.c(0.55f, j10))), 0.0f, 14);
                            }
                            V.q qVarA2 = androidx.compose.foundation.a.a(qVarN3, cR);
                            z9 = true;
                            qVarN = p013d1.S.e(qVarA2, 1, W1.c.e(c0127p), dVar);
                        } else {
                            z9 = true;
                            qVarN = G2.a.n(qVarT, dVar);
                        }
                        c0127p.q(false);
                        if (z7) {
                            f7 = 1.0f;
                        } else {
                            f7 = 0.4f;
                        }
                        V.q qVarF2 = androidx.compose.foundation.a.f(p3.l.p(qVarN, f7), z7, null, null, aVar, 6);
                        p069s0.H hE2 = AbstractC0790n.e(V.b.f3665h, false);
                        i16 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                        V.q qVarD2 = V.a.d(c0127p, qVarF2);
                        InterfaceC0812k.f11355c.getClass();
                        c0810i = C0811j.f11347b;
                        c0127p.Z();
                        if (c0127p.f2058O) {
                            c0127p.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(C0811j.f11351f, c0127p, hE2);
                        C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N2);
                        c0809h = C0811j.f11352g;
                        if (c0127p.f2058O) {
                            p046m0.a.h(i16, c0127p, i16, c0809h);
                        } else {
                            p046m0.a.h(i16, c0127p, i16, c0809h);
                        }
                        C0103d.V(C0811j.f11349d, c0127p, qVarD2);
                        AbstractC0078n.a(c0621f, str, androidx.compose.foundation.layout.a.t(nVar2, f6), j8, c0127p, (i15 & 14) | ((i15 >> 6) & 112));
                        c0127p.q(true);
                        f6 = f6;
                        c0518u3 = c0518u2;
                        z10 = z6;
                        z11 = z7;
                        z12 = z8;
                        qVar2 = nVar2;
                    } else {
                        V.n nVar3 = V.n.f3688a;
                        if (i19 != 0) {
                            z6 = false;
                        } else {
                            z6 = z3;
                        }
                        if (i7 != 0) {
                            z7 = true;
                        } else {
                            z7 = z4;
                        }
                        if (i9 != 0) {
                            f6 = 20;
                        }
                        if (i11 != 0) {
                            c0518u2 = null;
                        }
                        if (i13 != 0) {
                            z8 = true;
                        } else {
                            z8 = z5;
                        }
                        aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                        dVar = p086x.e.f12236a;
                        if (c0518u2 != null) {
                            j4 = c0518u2.f7301a;
                        } else if (z6) {
                            j4 = aVar2.f5179h;
                        } else {
                            j4 = aVar2.f5173b;
                        }
                        long j11 = j4;
                        qVarT = androidx.compose.foundation.layout.a.t(nVar3, f4);
                        c0127p.V(605138313);
                        if (z8) {
                            V.q qVarN4 = G2.a.n(p000a.a.z0(qVarT, 3, dVar, 24), dVar);
                            if (aVar2.f5172a) {
                                long j12 = C0518u.f7295d;
                                cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.13f, j12)), new C0518u(C0518u.c(0.05f, j12))), 0.0f, 14);
                            } else {
                                long j13 = C0518u.f7295d;
                                cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.92f, j13)), new C0518u(C0518u.c(0.55f, j13))), 0.0f, 14);
                            }
                            V.q qVarA3 = androidx.compose.foundation.a.a(qVarN4, cR);
                            z9 = true;
                            qVarN = p013d1.S.e(qVarA3, 1, W1.c.e(c0127p), dVar);
                        } else {
                            z9 = true;
                            qVarN = G2.a.n(qVarT, dVar);
                        }
                        c0127p.q(false);
                        if (z7) {
                            f7 = 1.0f;
                        } else {
                            f7 = 0.4f;
                        }
                        V.q qVarF3 = androidx.compose.foundation.a.f(p3.l.p(qVarN, f7), z7, null, null, aVar, 6);
                        p069s0.H hE3 = AbstractC0790n.e(V.b.f3665h, false);
                        i16 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
                        V.q qVarD3 = V.a.d(c0127p, qVarF3);
                        InterfaceC0812k.f11355c.getClass();
                        c0810i = C0811j.f11347b;
                        c0127p.Z();
                        if (c0127p.f2058O) {
                            c0127p.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(C0811j.f11351f, c0127p, hE3);
                        C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N3);
                        c0809h = C0811j.f11352g;
                        if (c0127p.f2058O) {
                            p046m0.a.h(i16, c0127p, i16, c0809h);
                        } else {
                            p046m0.a.h(i16, c0127p, i16, c0809h);
                        }
                        C0103d.V(C0811j.f11349d, c0127p, qVarD3);
                        AbstractC0078n.a(c0621f, str, androidx.compose.foundation.layout.a.t(nVar3, f6), j11, c0127p, (i15 & 14) | ((i15 >> 6) & 112));
                        c0127p.q(true);
                        f6 = f6;
                        c0518u3 = c0518u2;
                        z10 = z6;
                        z11 = z7;
                        z12 = z8;
                        qVar2 = nVar3;
                    }
                    c0133s0U = c0127p.u();
                    if (c0133s0U != null) {
                        c0133s0U.f2101d = new D2.e() { // from class: V1.w0
                            @Override // D2.e
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iZ = C0103d.Z(i4 | 1);
                                C0621f c0621f2 = c0621f;
                                boolean z13 = z12;
                                C0.k(c0621f2, aVar, qVar2, str, z10, z11, f4, f6, c0518u3, z13, (C0127p) obj, iZ, i5);
                                return p064q2.y.f10150a;
                            }
                        };
                    }
                }
                i18 |= 12582912;
                f6 = f5;
                i11 = i5 & 256;
                if (i11 != 0) {
                    if ((100663296 & i4) == 0) {
                        c0518u2 = c0518u;
                        if (c0127p.g(c0518u2)) {
                            i12 = androidx.media3.common.C.BUFFER_FLAG_NOT_DEPENDED_ON;
                        } else {
                            i12 = 33554432;
                        }
                        i18 |= i12;
                    }
                    i13 = i5 & 512;
                    if (i13 != 0) {
                        i18 |= 805306368;
                    } else if ((i4 & 805306368) == 0) {
                        if (c0127p.h(z5)) {
                            i14 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                        } else {
                            i14 = 268435456;
                        }
                        i18 |= i14;
                    }
                    i15 = i18;
                    if ((i15 & 306783379) == 306783378) {
                        V.n nVar4 = V.n.f3688a;
                        if (i19 != 0) {
                            z6 = false;
                        } else {
                            z6 = z3;
                        }
                        if (i7 != 0) {
                            z7 = true;
                        } else {
                            z7 = z4;
                        }
                        if (i9 != 0) {
                            f6 = 20;
                        }
                        if (i11 != 0) {
                            c0518u2 = null;
                        }
                        if (i13 != 0) {
                            z8 = true;
                        } else {
                            z8 = z5;
                        }
                        aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                        dVar = p086x.e.f12236a;
                        if (c0518u2 != null) {
                            j4 = c0518u2.f7301a;
                        } else if (z6) {
                            j4 = aVar2.f5179h;
                        } else {
                            j4 = aVar2.f5173b;
                        }
                        long j14 = j4;
                        qVarT = androidx.compose.foundation.layout.a.t(nVar4, f4);
                        c0127p.V(605138313);
                        if (z8) {
                            V.q qVarN5 = G2.a.n(p000a.a.z0(qVarT, 3, dVar, 24), dVar);
                            if (aVar2.f5172a) {
                                long j15 = C0518u.f7295d;
                                cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.13f, j15)), new C0518u(C0518u.c(0.05f, j15))), 0.0f, 14);
                            } else {
                                long j16 = C0518u.f7295d;
                                cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.92f, j16)), new C0518u(C0518u.c(0.55f, j16))), 0.0f, 14);
                            }
                            V.q qVarA4 = androidx.compose.foundation.a.a(qVarN5, cR);
                            z9 = true;
                            qVarN = p013d1.S.e(qVarA4, 1, W1.c.e(c0127p), dVar);
                        } else {
                            z9 = true;
                            qVarN = G2.a.n(qVarT, dVar);
                        }
                        c0127p.q(false);
                        if (z7) {
                            f7 = 1.0f;
                        } else {
                            f7 = 0.4f;
                        }
                        V.q qVarF4 = androidx.compose.foundation.a.f(p3.l.p(qVarN, f7), z7, null, null, aVar, 6);
                        p069s0.H hE4 = AbstractC0790n.e(V.b.f3665h, false);
                        i16 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N4 = c0127p.n();
                        V.q qVarD4 = V.a.d(c0127p, qVarF4);
                        InterfaceC0812k.f11355c.getClass();
                        c0810i = C0811j.f11347b;
                        c0127p.Z();
                        if (c0127p.f2058O) {
                            c0127p.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(C0811j.f11351f, c0127p, hE4);
                        C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N4);
                        c0809h = C0811j.f11352g;
                        if (c0127p.f2058O) {
                            p046m0.a.h(i16, c0127p, i16, c0809h);
                        } else {
                            p046m0.a.h(i16, c0127p, i16, c0809h);
                        }
                        C0103d.V(C0811j.f11349d, c0127p, qVarD4);
                        AbstractC0078n.a(c0621f, str, androidx.compose.foundation.layout.a.t(nVar4, f6), j14, c0127p, (i15 & 14) | ((i15 >> 6) & 112));
                        c0127p.q(true);
                        f6 = f6;
                        c0518u3 = c0518u2;
                        z10 = z6;
                        z11 = z7;
                        z12 = z8;
                        qVar2 = nVar4;
                    } else {
                        V.n nVar5 = V.n.f3688a;
                        if (i19 != 0) {
                            z6 = false;
                        } else {
                            z6 = z3;
                        }
                        if (i7 != 0) {
                            z7 = true;
                        } else {
                            z7 = z4;
                        }
                        if (i9 != 0) {
                            f6 = 20;
                        }
                        if (i11 != 0) {
                            c0518u2 = null;
                        }
                        if (i13 != 0) {
                            z8 = true;
                        } else {
                            z8 = z5;
                        }
                        aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                        dVar = p086x.e.f12236a;
                        if (c0518u2 != null) {
                            j4 = c0518u2.f7301a;
                        } else if (z6) {
                            j4 = aVar2.f5179h;
                        } else {
                            j4 = aVar2.f5173b;
                        }
                        long j17 = j4;
                        qVarT = androidx.compose.foundation.layout.a.t(nVar5, f4);
                        c0127p.V(605138313);
                        if (z8) {
                            V.q qVarN6 = G2.a.n(p000a.a.z0(qVarT, 3, dVar, 24), dVar);
                            if (aVar2.f5172a) {
                                long j18 = C0518u.f7295d;
                                cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.13f, j18)), new C0518u(C0518u.c(0.05f, j18))), 0.0f, 14);
                            } else {
                                long j19 = C0518u.f7295d;
                                cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.92f, j19)), new C0518u(C0518u.c(0.55f, j19))), 0.0f, 14);
                            }
                            V.q qVarA5 = androidx.compose.foundation.a.a(qVarN6, cR);
                            z9 = true;
                            qVarN = p013d1.S.e(qVarA5, 1, W1.c.e(c0127p), dVar);
                        } else {
                            z9 = true;
                            qVarN = G2.a.n(qVarT, dVar);
                        }
                        c0127p.q(false);
                        if (z7) {
                            f7 = 1.0f;
                        } else {
                            f7 = 0.4f;
                        }
                        V.q qVarF5 = androidx.compose.foundation.a.f(p3.l.p(qVarN, f7), z7, null, null, aVar, 6);
                        p069s0.H hE5 = AbstractC0790n.e(V.b.f3665h, false);
                        i16 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N5 = c0127p.n();
                        V.q qVarD5 = V.a.d(c0127p, qVarF5);
                        InterfaceC0812k.f11355c.getClass();
                        c0810i = C0811j.f11347b;
                        c0127p.Z();
                        if (c0127p.f2058O) {
                            c0127p.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(C0811j.f11351f, c0127p, hE5);
                        C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N5);
                        c0809h = C0811j.f11352g;
                        if (c0127p.f2058O) {
                            p046m0.a.h(i16, c0127p, i16, c0809h);
                        } else {
                            p046m0.a.h(i16, c0127p, i16, c0809h);
                        }
                        C0103d.V(C0811j.f11349d, c0127p, qVarD5);
                        AbstractC0078n.a(c0621f, str, androidx.compose.foundation.layout.a.t(nVar5, f6), j17, c0127p, (i15 & 14) | ((i15 >> 6) & 112));
                        c0127p.q(true);
                        f6 = f6;
                        c0518u3 = c0518u2;
                        z10 = z6;
                        z11 = z7;
                        z12 = z8;
                        qVar2 = nVar5;
                    }
                    c0133s0U = c0127p.u();
                    if (c0133s0U != null) {
                        c0133s0U.f2101d = new D2.e() { // from class: V1.w0
                            @Override // D2.e
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iZ = C0103d.Z(i4 | 1);
                                C0621f c0621f2 = c0621f;
                                boolean z13 = z12;
                                C0.k(c0621f2, aVar, qVar2, str, z10, z11, f4, f6, c0518u3, z13, (C0127p) obj, iZ, i5);
                                return p064q2.y.f10150a;
                            }
                        };
                    }
                }
                i18 |= 100663296;
                c0518u2 = c0518u;
                i13 = i5 & 512;
                if (i13 != 0) {
                    i18 |= 805306368;
                } else if ((i4 & 805306368) == 0) {
                    if (c0127p.h(z5)) {
                        i14 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                    } else {
                        i14 = 268435456;
                    }
                    i18 |= i14;
                }
                i15 = i18;
                if ((i15 & 306783379) == 306783378) {
                    V.n nVar6 = V.n.f3688a;
                    if (i19 != 0) {
                        z6 = false;
                    } else {
                        z6 = z3;
                    }
                    if (i7 != 0) {
                        z7 = true;
                    } else {
                        z7 = z4;
                    }
                    if (i9 != 0) {
                        f6 = 20;
                    }
                    if (i11 != 0) {
                        c0518u2 = null;
                    }
                    if (i13 != 0) {
                        z8 = true;
                    } else {
                        z8 = z5;
                    }
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    dVar = p086x.e.f12236a;
                    if (c0518u2 != null) {
                        j4 = c0518u2.f7301a;
                    } else if (z6) {
                        j4 = aVar2.f5179h;
                    } else {
                        j4 = aVar2.f5173b;
                    }
                    long j110 = j4;
                    qVarT = androidx.compose.foundation.layout.a.t(nVar6, f4);
                    c0127p.V(605138313);
                    if (z8) {
                        V.q qVarN7 = G2.a.n(p000a.a.z0(qVarT, 3, dVar, 24), dVar);
                        if (aVar2.f5172a) {
                            long j111 = C0518u.f7295d;
                            cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.13f, j111)), new C0518u(C0518u.c(0.05f, j111))), 0.0f, 14);
                        } else {
                            long j112 = C0518u.f7295d;
                            cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.92f, j112)), new C0518u(C0518u.c(0.55f, j112))), 0.0f, 14);
                        }
                        V.q qVarA6 = androidx.compose.foundation.a.a(qVarN7, cR);
                        z9 = true;
                        qVarN = p013d1.S.e(qVarA6, 1, W1.c.e(c0127p), dVar);
                    } else {
                        z9 = true;
                        qVarN = G2.a.n(qVarT, dVar);
                    }
                    c0127p.q(false);
                    if (z7) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.4f;
                    }
                    V.q qVarF6 = androidx.compose.foundation.a.f(p3.l.p(qVarN, f7), z7, null, null, aVar, 6);
                    p069s0.H hE6 = AbstractC0790n.e(V.b.f3665h, false);
                    i16 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N6 = c0127p.n();
                    V.q qVarD6 = V.a.d(c0127p, qVarF6);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, hE6);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N6);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i16, c0127p, i16, c0809h);
                    } else {
                        p046m0.a.h(i16, c0127p, i16, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD6);
                    AbstractC0078n.a(c0621f, str, androidx.compose.foundation.layout.a.t(nVar6, f6), j110, c0127p, (i15 & 14) | ((i15 >> 6) & 112));
                    c0127p.q(true);
                    f6 = f6;
                    c0518u3 = c0518u2;
                    z10 = z6;
                    z11 = z7;
                    z12 = z8;
                    qVar2 = nVar6;
                } else {
                    V.n nVar7 = V.n.f3688a;
                    if (i19 != 0) {
                        z6 = false;
                    } else {
                        z6 = z3;
                    }
                    if (i7 != 0) {
                        z7 = true;
                    } else {
                        z7 = z4;
                    }
                    if (i9 != 0) {
                        f6 = 20;
                    }
                    if (i11 != 0) {
                        c0518u2 = null;
                    }
                    if (i13 != 0) {
                        z8 = true;
                    } else {
                        z8 = z5;
                    }
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    dVar = p086x.e.f12236a;
                    if (c0518u2 != null) {
                        j4 = c0518u2.f7301a;
                    } else if (z6) {
                        j4 = aVar2.f5179h;
                    } else {
                        j4 = aVar2.f5173b;
                    }
                    long j113 = j4;
                    qVarT = androidx.compose.foundation.layout.a.t(nVar7, f4);
                    c0127p.V(605138313);
                    if (z8) {
                        V.q qVarN8 = G2.a.n(p000a.a.z0(qVarT, 3, dVar, 24), dVar);
                        if (aVar2.f5172a) {
                            long j114 = C0518u.f7295d;
                            cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.13f, j114)), new C0518u(C0518u.c(0.05f, j114))), 0.0f, 14);
                        } else {
                            long j115 = C0518u.f7295d;
                            cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.92f, j115)), new C0518u(C0518u.c(0.55f, j115))), 0.0f, 14);
                        }
                        V.q qVarA7 = androidx.compose.foundation.a.a(qVarN8, cR);
                        z9 = true;
                        qVarN = p013d1.S.e(qVarA7, 1, W1.c.e(c0127p), dVar);
                    } else {
                        z9 = true;
                        qVarN = G2.a.n(qVarT, dVar);
                    }
                    c0127p.q(false);
                    if (z7) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.4f;
                    }
                    V.q qVarF7 = androidx.compose.foundation.a.f(p3.l.p(qVarN, f7), z7, null, null, aVar, 6);
                    p069s0.H hE7 = AbstractC0790n.e(V.b.f3665h, false);
                    i16 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N7 = c0127p.n();
                    V.q qVarD7 = V.a.d(c0127p, qVarF7);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, hE7);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N7);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i16, c0127p, i16, c0809h);
                    } else {
                        p046m0.a.h(i16, c0127p, i16, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD7);
                    AbstractC0078n.a(c0621f, str, androidx.compose.foundation.layout.a.t(nVar7, f6), j113, c0127p, (i15 & 14) | ((i15 >> 6) & 112));
                    c0127p.q(true);
                    f6 = f6;
                    c0518u3 = c0518u2;
                    z10 = z6;
                    z11 = z7;
                    z12 = z8;
                    qVar2 = nVar7;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new D2.e() { // from class: V1.w0
                        @Override // D2.e
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iZ = C0103d.Z(i4 | 1);
                            C0621f c0621f2 = c0621f;
                            boolean z13 = z12;
                            C0.k(c0621f2, aVar, qVar2, str, z10, z11, f4, f6, c0518u3, z13, (C0127p) obj, iZ, i5);
                            return p064q2.y.f10150a;
                        }
                    };
                }
            }
            i18 |= 196608;
            if ((1572864 & i4) == 0) {
                if (c0127p.d(f4)) {
                    i17 = ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i17 = 524288;
                }
                i18 |= i17;
            }
            i9 = i5 & 128;
            if (i9 != 0) {
                if ((12582912 & i4) == 0) {
                    f6 = f5;
                    if (c0127p.d(f6)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i18 |= i10;
                }
                i11 = i5 & 256;
                if (i11 != 0) {
                    if ((100663296 & i4) == 0) {
                        c0518u2 = c0518u;
                        if (c0127p.g(c0518u2)) {
                            i12 = androidx.media3.common.C.BUFFER_FLAG_NOT_DEPENDED_ON;
                        } else {
                            i12 = 33554432;
                        }
                        i18 |= i12;
                    }
                    i13 = i5 & 512;
                    if (i13 != 0) {
                        i18 |= 805306368;
                    } else if ((i4 & 805306368) == 0) {
                        if (c0127p.h(z5)) {
                            i14 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                        } else {
                            i14 = 268435456;
                        }
                        i18 |= i14;
                    }
                    i15 = i18;
                    if ((i15 & 306783379) == 306783378) {
                        V.n nVar8 = V.n.f3688a;
                        if (i19 != 0) {
                            z6 = false;
                        } else {
                            z6 = z3;
                        }
                        if (i7 != 0) {
                            z7 = true;
                        } else {
                            z7 = z4;
                        }
                        if (i9 != 0) {
                            f6 = 20;
                        }
                        if (i11 != 0) {
                            c0518u2 = null;
                        }
                        if (i13 != 0) {
                            z8 = true;
                        } else {
                            z8 = z5;
                        }
                        aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                        dVar = p086x.e.f12236a;
                        if (c0518u2 != null) {
                            j4 = c0518u2.f7301a;
                        } else if (z6) {
                            j4 = aVar2.f5179h;
                        } else {
                            j4 = aVar2.f5173b;
                        }
                        long j116 = j4;
                        qVarT = androidx.compose.foundation.layout.a.t(nVar8, f4);
                        c0127p.V(605138313);
                        if (z8) {
                            V.q qVarN9 = G2.a.n(p000a.a.z0(qVarT, 3, dVar, 24), dVar);
                            if (aVar2.f5172a) {
                                long j117 = C0518u.f7295d;
                                cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.13f, j117)), new C0518u(C0518u.c(0.05f, j117))), 0.0f, 14);
                            } else {
                                long j118 = C0518u.f7295d;
                                cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.92f, j118)), new C0518u(C0518u.c(0.55f, j118))), 0.0f, 14);
                            }
                            V.q qVarA8 = androidx.compose.foundation.a.a(qVarN9, cR);
                            z9 = true;
                            qVarN = p013d1.S.e(qVarA8, 1, W1.c.e(c0127p), dVar);
                        } else {
                            z9 = true;
                            qVarN = G2.a.n(qVarT, dVar);
                        }
                        c0127p.q(false);
                        if (z7) {
                            f7 = 1.0f;
                        } else {
                            f7 = 0.4f;
                        }
                        V.q qVarF8 = androidx.compose.foundation.a.f(p3.l.p(qVarN, f7), z7, null, null, aVar, 6);
                        p069s0.H hE8 = AbstractC0790n.e(V.b.f3665h, false);
                        i16 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N8 = c0127p.n();
                        V.q qVarD8 = V.a.d(c0127p, qVarF8);
                        InterfaceC0812k.f11355c.getClass();
                        c0810i = C0811j.f11347b;
                        c0127p.Z();
                        if (c0127p.f2058O) {
                            c0127p.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(C0811j.f11351f, c0127p, hE8);
                        C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N8);
                        c0809h = C0811j.f11352g;
                        if (c0127p.f2058O) {
                            p046m0.a.h(i16, c0127p, i16, c0809h);
                        } else {
                            p046m0.a.h(i16, c0127p, i16, c0809h);
                        }
                        C0103d.V(C0811j.f11349d, c0127p, qVarD8);
                        AbstractC0078n.a(c0621f, str, androidx.compose.foundation.layout.a.t(nVar8, f6), j116, c0127p, (i15 & 14) | ((i15 >> 6) & 112));
                        c0127p.q(true);
                        f6 = f6;
                        c0518u3 = c0518u2;
                        z10 = z6;
                        z11 = z7;
                        z12 = z8;
                        qVar2 = nVar8;
                    } else {
                        V.n nVar9 = V.n.f3688a;
                        if (i19 != 0) {
                            z6 = false;
                        } else {
                            z6 = z3;
                        }
                        if (i7 != 0) {
                            z7 = true;
                        } else {
                            z7 = z4;
                        }
                        if (i9 != 0) {
                            f6 = 20;
                        }
                        if (i11 != 0) {
                            c0518u2 = null;
                        }
                        if (i13 != 0) {
                            z8 = true;
                        } else {
                            z8 = z5;
                        }
                        aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                        dVar = p086x.e.f12236a;
                        if (c0518u2 != null) {
                            j4 = c0518u2.f7301a;
                        } else if (z6) {
                            j4 = aVar2.f5179h;
                        } else {
                            j4 = aVar2.f5173b;
                        }
                        long j119 = j4;
                        qVarT = androidx.compose.foundation.layout.a.t(nVar9, f4);
                        c0127p.V(605138313);
                        if (z8) {
                            V.q qVarN10 = G2.a.n(p000a.a.z0(qVarT, 3, dVar, 24), dVar);
                            if (aVar2.f5172a) {
                                long j1110 = C0518u.f7295d;
                                cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.13f, j1110)), new C0518u(C0518u.c(0.05f, j1110))), 0.0f, 14);
                            } else {
                                long j1111 = C0518u.f7295d;
                                cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.92f, j1111)), new C0518u(C0518u.c(0.55f, j1111))), 0.0f, 14);
                            }
                            V.q qVarA9 = androidx.compose.foundation.a.a(qVarN10, cR);
                            z9 = true;
                            qVarN = p013d1.S.e(qVarA9, 1, W1.c.e(c0127p), dVar);
                        } else {
                            z9 = true;
                            qVarN = G2.a.n(qVarT, dVar);
                        }
                        c0127p.q(false);
                        if (z7) {
                            f7 = 1.0f;
                        } else {
                            f7 = 0.4f;
                        }
                        V.q qVarF9 = androidx.compose.foundation.a.f(p3.l.p(qVarN, f7), z7, null, null, aVar, 6);
                        p069s0.H hE9 = AbstractC0790n.e(V.b.f3665h, false);
                        i16 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N9 = c0127p.n();
                        V.q qVarD9 = V.a.d(c0127p, qVarF9);
                        InterfaceC0812k.f11355c.getClass();
                        c0810i = C0811j.f11347b;
                        c0127p.Z();
                        if (c0127p.f2058O) {
                            c0127p.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(C0811j.f11351f, c0127p, hE9);
                        C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N9);
                        c0809h = C0811j.f11352g;
                        if (c0127p.f2058O) {
                            p046m0.a.h(i16, c0127p, i16, c0809h);
                        } else {
                            p046m0.a.h(i16, c0127p, i16, c0809h);
                        }
                        C0103d.V(C0811j.f11349d, c0127p, qVarD9);
                        AbstractC0078n.a(c0621f, str, androidx.compose.foundation.layout.a.t(nVar9, f6), j119, c0127p, (i15 & 14) | ((i15 >> 6) & 112));
                        c0127p.q(true);
                        f6 = f6;
                        c0518u3 = c0518u2;
                        z10 = z6;
                        z11 = z7;
                        z12 = z8;
                        qVar2 = nVar9;
                    }
                    c0133s0U = c0127p.u();
                    if (c0133s0U != null) {
                        c0133s0U.f2101d = new D2.e() { // from class: V1.w0
                            @Override // D2.e
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iZ = C0103d.Z(i4 | 1);
                                C0621f c0621f2 = c0621f;
                                boolean z13 = z12;
                                C0.k(c0621f2, aVar, qVar2, str, z10, z11, f4, f6, c0518u3, z13, (C0127p) obj, iZ, i5);
                                return p064q2.y.f10150a;
                            }
                        };
                    }
                }
                i18 |= 100663296;
                c0518u2 = c0518u;
                i13 = i5 & 512;
                if (i13 != 0) {
                    i18 |= 805306368;
                } else if ((i4 & 805306368) == 0) {
                    if (c0127p.h(z5)) {
                        i14 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                    } else {
                        i14 = 268435456;
                    }
                    i18 |= i14;
                }
                i15 = i18;
                if ((i15 & 306783379) == 306783378) {
                    V.n nVar10 = V.n.f3688a;
                    if (i19 != 0) {
                        z6 = false;
                    } else {
                        z6 = z3;
                    }
                    if (i7 != 0) {
                        z7 = true;
                    } else {
                        z7 = z4;
                    }
                    if (i9 != 0) {
                        f6 = 20;
                    }
                    if (i11 != 0) {
                        c0518u2 = null;
                    }
                    if (i13 != 0) {
                        z8 = true;
                    } else {
                        z8 = z5;
                    }
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    dVar = p086x.e.f12236a;
                    if (c0518u2 != null) {
                        j4 = c0518u2.f7301a;
                    } else if (z6) {
                        j4 = aVar2.f5179h;
                    } else {
                        j4 = aVar2.f5173b;
                    }
                    long j1112 = j4;
                    qVarT = androidx.compose.foundation.layout.a.t(nVar10, f4);
                    c0127p.V(605138313);
                    if (z8) {
                        V.q qVarN11 = G2.a.n(p000a.a.z0(qVarT, 3, dVar, 24), dVar);
                        if (aVar2.f5172a) {
                            long j1113 = C0518u.f7295d;
                            cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.13f, j1113)), new C0518u(C0518u.c(0.05f, j1113))), 0.0f, 14);
                        } else {
                            long j1114 = C0518u.f7295d;
                            cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.92f, j1114)), new C0518u(C0518u.c(0.55f, j1114))), 0.0f, 14);
                        }
                        V.q qVarA10 = androidx.compose.foundation.a.a(qVarN11, cR);
                        z9 = true;
                        qVarN = p013d1.S.e(qVarA10, 1, W1.c.e(c0127p), dVar);
                    } else {
                        z9 = true;
                        qVarN = G2.a.n(qVarT, dVar);
                    }
                    c0127p.q(false);
                    if (z7) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.4f;
                    }
                    V.q qVarF10 = androidx.compose.foundation.a.f(p3.l.p(qVarN, f7), z7, null, null, aVar, 6);
                    p069s0.H hE10 = AbstractC0790n.e(V.b.f3665h, false);
                    i16 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N10 = c0127p.n();
                    V.q qVarD10 = V.a.d(c0127p, qVarF10);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, hE10);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N10);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i16, c0127p, i16, c0809h);
                    } else {
                        p046m0.a.h(i16, c0127p, i16, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD10);
                    AbstractC0078n.a(c0621f, str, androidx.compose.foundation.layout.a.t(nVar10, f6), j1112, c0127p, (i15 & 14) | ((i15 >> 6) & 112));
                    c0127p.q(true);
                    f6 = f6;
                    c0518u3 = c0518u2;
                    z10 = z6;
                    z11 = z7;
                    z12 = z8;
                    qVar2 = nVar10;
                } else {
                    V.n nVar11 = V.n.f3688a;
                    if (i19 != 0) {
                        z6 = false;
                    } else {
                        z6 = z3;
                    }
                    if (i7 != 0) {
                        z7 = true;
                    } else {
                        z7 = z4;
                    }
                    if (i9 != 0) {
                        f6 = 20;
                    }
                    if (i11 != 0) {
                        c0518u2 = null;
                    }
                    if (i13 != 0) {
                        z8 = true;
                    } else {
                        z8 = z5;
                    }
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    dVar = p086x.e.f12236a;
                    if (c0518u2 != null) {
                        j4 = c0518u2.f7301a;
                    } else if (z6) {
                        j4 = aVar2.f5179h;
                    } else {
                        j4 = aVar2.f5173b;
                    }
                    long j1115 = j4;
                    qVarT = androidx.compose.foundation.layout.a.t(nVar11, f4);
                    c0127p.V(605138313);
                    if (z8) {
                        V.q qVarN12 = G2.a.n(p000a.a.z0(qVarT, 3, dVar, 24), dVar);
                        if (aVar2.f5172a) {
                            long j1116 = C0518u.f7295d;
                            cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.13f, j1116)), new C0518u(C0518u.c(0.05f, j1116))), 0.0f, 14);
                        } else {
                            long j1117 = C0518u.f7295d;
                            cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.92f, j1117)), new C0518u(C0518u.c(0.55f, j1117))), 0.0f, 14);
                        }
                        V.q qVarA11 = androidx.compose.foundation.a.a(qVarN12, cR);
                        z9 = true;
                        qVarN = p013d1.S.e(qVarA11, 1, W1.c.e(c0127p), dVar);
                    } else {
                        z9 = true;
                        qVarN = G2.a.n(qVarT, dVar);
                    }
                    c0127p.q(false);
                    if (z7) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.4f;
                    }
                    V.q qVarF11 = androidx.compose.foundation.a.f(p3.l.p(qVarN, f7), z7, null, null, aVar, 6);
                    p069s0.H hE11 = AbstractC0790n.e(V.b.f3665h, false);
                    i16 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N11 = c0127p.n();
                    V.q qVarD11 = V.a.d(c0127p, qVarF11);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, hE11);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N11);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i16, c0127p, i16, c0809h);
                    } else {
                        p046m0.a.h(i16, c0127p, i16, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD11);
                    AbstractC0078n.a(c0621f, str, androidx.compose.foundation.layout.a.t(nVar11, f6), j1115, c0127p, (i15 & 14) | ((i15 >> 6) & 112));
                    c0127p.q(true);
                    f6 = f6;
                    c0518u3 = c0518u2;
                    z10 = z6;
                    z11 = z7;
                    z12 = z8;
                    qVar2 = nVar11;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new D2.e() { // from class: V1.w0
                        @Override // D2.e
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iZ = C0103d.Z(i4 | 1);
                            C0621f c0621f2 = c0621f;
                            boolean z13 = z12;
                            C0.k(c0621f2, aVar, qVar2, str, z10, z11, f4, f6, c0518u3, z13, (C0127p) obj, iZ, i5);
                            return p064q2.y.f10150a;
                        }
                    };
                }
            }
            i18 |= 12582912;
            f6 = f5;
            i11 = i5 & 256;
            if (i11 != 0) {
                if ((100663296 & i4) == 0) {
                    c0518u2 = c0518u;
                    if (c0127p.g(c0518u2)) {
                        i12 = androidx.media3.common.C.BUFFER_FLAG_NOT_DEPENDED_ON;
                    } else {
                        i12 = 33554432;
                    }
                    i18 |= i12;
                }
                i13 = i5 & 512;
                if (i13 != 0) {
                    i18 |= 805306368;
                } else if ((i4 & 805306368) == 0) {
                    if (c0127p.h(z5)) {
                        i14 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                    } else {
                        i14 = 268435456;
                    }
                    i18 |= i14;
                }
                i15 = i18;
                if ((i15 & 306783379) == 306783378) {
                    V.n nVar12 = V.n.f3688a;
                    if (i19 != 0) {
                        z6 = false;
                    } else {
                        z6 = z3;
                    }
                    if (i7 != 0) {
                        z7 = true;
                    } else {
                        z7 = z4;
                    }
                    if (i9 != 0) {
                        f6 = 20;
                    }
                    if (i11 != 0) {
                        c0518u2 = null;
                    }
                    if (i13 != 0) {
                        z8 = true;
                    } else {
                        z8 = z5;
                    }
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    dVar = p086x.e.f12236a;
                    if (c0518u2 != null) {
                        j4 = c0518u2.f7301a;
                    } else if (z6) {
                        j4 = aVar2.f5179h;
                    } else {
                        j4 = aVar2.f5173b;
                    }
                    long j1118 = j4;
                    qVarT = androidx.compose.foundation.layout.a.t(nVar12, f4);
                    c0127p.V(605138313);
                    if (z8) {
                        V.q qVarN13 = G2.a.n(p000a.a.z0(qVarT, 3, dVar, 24), dVar);
                        if (aVar2.f5172a) {
                            long j1119 = C0518u.f7295d;
                            cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.13f, j1119)), new C0518u(C0518u.c(0.05f, j1119))), 0.0f, 14);
                        } else {
                            long j11110 = C0518u.f7295d;
                            cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.92f, j11110)), new C0518u(C0518u.c(0.55f, j11110))), 0.0f, 14);
                        }
                        V.q qVarA12 = androidx.compose.foundation.a.a(qVarN13, cR);
                        z9 = true;
                        qVarN = p013d1.S.e(qVarA12, 1, W1.c.e(c0127p), dVar);
                    } else {
                        z9 = true;
                        qVarN = G2.a.n(qVarT, dVar);
                    }
                    c0127p.q(false);
                    if (z7) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.4f;
                    }
                    V.q qVarF12 = androidx.compose.foundation.a.f(p3.l.p(qVarN, f7), z7, null, null, aVar, 6);
                    p069s0.H hE12 = AbstractC0790n.e(V.b.f3665h, false);
                    i16 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N12 = c0127p.n();
                    V.q qVarD12 = V.a.d(c0127p, qVarF12);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, hE12);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N12);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i16, c0127p, i16, c0809h);
                    } else {
                        p046m0.a.h(i16, c0127p, i16, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD12);
                    AbstractC0078n.a(c0621f, str, androidx.compose.foundation.layout.a.t(nVar12, f6), j1118, c0127p, (i15 & 14) | ((i15 >> 6) & 112));
                    c0127p.q(true);
                    f6 = f6;
                    c0518u3 = c0518u2;
                    z10 = z6;
                    z11 = z7;
                    z12 = z8;
                    qVar2 = nVar12;
                } else {
                    V.n nVar13 = V.n.f3688a;
                    if (i19 != 0) {
                        z6 = false;
                    } else {
                        z6 = z3;
                    }
                    if (i7 != 0) {
                        z7 = true;
                    } else {
                        z7 = z4;
                    }
                    if (i9 != 0) {
                        f6 = 20;
                    }
                    if (i11 != 0) {
                        c0518u2 = null;
                    }
                    if (i13 != 0) {
                        z8 = true;
                    } else {
                        z8 = z5;
                    }
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    dVar = p086x.e.f12236a;
                    if (c0518u2 != null) {
                        j4 = c0518u2.f7301a;
                    } else if (z6) {
                        j4 = aVar2.f5179h;
                    } else {
                        j4 = aVar2.f5173b;
                    }
                    long j11111 = j4;
                    qVarT = androidx.compose.foundation.layout.a.t(nVar13, f4);
                    c0127p.V(605138313);
                    if (z8) {
                        V.q qVarN14 = G2.a.n(p000a.a.z0(qVarT, 3, dVar, 24), dVar);
                        if (aVar2.f5172a) {
                            long j11112 = C0518u.f7295d;
                            cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.13f, j11112)), new C0518u(C0518u.c(0.05f, j11112))), 0.0f, 14);
                        } else {
                            long j11113 = C0518u.f7295d;
                            cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.92f, j11113)), new C0518u(C0518u.c(0.55f, j11113))), 0.0f, 14);
                        }
                        V.q qVarA13 = androidx.compose.foundation.a.a(qVarN14, cR);
                        z9 = true;
                        qVarN = p013d1.S.e(qVarA13, 1, W1.c.e(c0127p), dVar);
                    } else {
                        z9 = true;
                        qVarN = G2.a.n(qVarT, dVar);
                    }
                    c0127p.q(false);
                    if (z7) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.4f;
                    }
                    V.q qVarF13 = androidx.compose.foundation.a.f(p3.l.p(qVarN, f7), z7, null, null, aVar, 6);
                    p069s0.H hE13 = AbstractC0790n.e(V.b.f3665h, false);
                    i16 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N13 = c0127p.n();
                    V.q qVarD13 = V.a.d(c0127p, qVarF13);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, hE13);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N13);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i16, c0127p, i16, c0809h);
                    } else {
                        p046m0.a.h(i16, c0127p, i16, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD13);
                    AbstractC0078n.a(c0621f, str, androidx.compose.foundation.layout.a.t(nVar13, f6), j11111, c0127p, (i15 & 14) | ((i15 >> 6) & 112));
                    c0127p.q(true);
                    f6 = f6;
                    c0518u3 = c0518u2;
                    z10 = z6;
                    z11 = z7;
                    z12 = z8;
                    qVar2 = nVar13;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new D2.e() { // from class: V1.w0
                        @Override // D2.e
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iZ = C0103d.Z(i4 | 1);
                            C0621f c0621f2 = c0621f;
                            boolean z13 = z12;
                            C0.k(c0621f2, aVar, qVar2, str, z10, z11, f4, f6, c0518u3, z13, (C0127p) obj, iZ, i5);
                            return p064q2.y.f10150a;
                        }
                    };
                }
            }
            i18 |= 100663296;
            c0518u2 = c0518u;
            i13 = i5 & 512;
            if (i13 != 0) {
                i18 |= 805306368;
            } else if ((i4 & 805306368) == 0) {
                if (c0127p.h(z5)) {
                    i14 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                } else {
                    i14 = 268435456;
                }
                i18 |= i14;
            }
            i15 = i18;
            if ((i15 & 306783379) == 306783378) {
                V.n nVar14 = V.n.f3688a;
                if (i19 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                if (i7 != 0) {
                    z7 = true;
                } else {
                    z7 = z4;
                }
                if (i9 != 0) {
                    f6 = 20;
                }
                if (i11 != 0) {
                    c0518u2 = null;
                }
                if (i13 != 0) {
                    z8 = true;
                } else {
                    z8 = z5;
                }
                aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                dVar = p086x.e.f12236a;
                if (c0518u2 != null) {
                    j4 = c0518u2.f7301a;
                } else if (z6) {
                    j4 = aVar2.f5179h;
                } else {
                    j4 = aVar2.f5173b;
                }
                long j11114 = j4;
                qVarT = androidx.compose.foundation.layout.a.t(nVar14, f4);
                c0127p.V(605138313);
                if (z8) {
                    V.q qVarN15 = G2.a.n(p000a.a.z0(qVarT, 3, dVar, 24), dVar);
                    if (aVar2.f5172a) {
                        long j11115 = C0518u.f7295d;
                        cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.13f, j11115)), new C0518u(C0518u.c(0.05f, j11115))), 0.0f, 14);
                    } else {
                        long j11116 = C0518u.f7295d;
                        cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.92f, j11116)), new C0518u(C0518u.c(0.55f, j11116))), 0.0f, 14);
                    }
                    V.q qVarA14 = androidx.compose.foundation.a.a(qVarN15, cR);
                    z9 = true;
                    qVarN = p013d1.S.e(qVarA14, 1, W1.c.e(c0127p), dVar);
                } else {
                    z9 = true;
                    qVarN = G2.a.n(qVarT, dVar);
                }
                c0127p.q(false);
                if (z7) {
                    f7 = 1.0f;
                } else {
                    f7 = 0.4f;
                }
                V.q qVarF14 = androidx.compose.foundation.a.f(p3.l.p(qVarN, f7), z7, null, null, aVar, 6);
                p069s0.H hE14 = AbstractC0790n.e(V.b.f3665h, false);
                i16 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N14 = c0127p.n();
                V.q qVarD14 = V.a.d(c0127p, qVarF14);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, hE14);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N14);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i16, c0127p, i16, c0809h);
                } else {
                    p046m0.a.h(i16, c0127p, i16, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD14);
                AbstractC0078n.a(c0621f, str, androidx.compose.foundation.layout.a.t(nVar14, f6), j11114, c0127p, (i15 & 14) | ((i15 >> 6) & 112));
                c0127p.q(true);
                f6 = f6;
                c0518u3 = c0518u2;
                z10 = z6;
                z11 = z7;
                z12 = z8;
                qVar2 = nVar14;
            } else {
                V.n nVar15 = V.n.f3688a;
                if (i19 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                if (i7 != 0) {
                    z7 = true;
                } else {
                    z7 = z4;
                }
                if (i9 != 0) {
                    f6 = 20;
                }
                if (i11 != 0) {
                    c0518u2 = null;
                }
                if (i13 != 0) {
                    z8 = true;
                } else {
                    z8 = z5;
                }
                aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                dVar = p086x.e.f12236a;
                if (c0518u2 != null) {
                    j4 = c0518u2.f7301a;
                } else if (z6) {
                    j4 = aVar2.f5179h;
                } else {
                    j4 = aVar2.f5173b;
                }
                long j11117 = j4;
                qVarT = androidx.compose.foundation.layout.a.t(nVar15, f4);
                c0127p.V(605138313);
                if (z8) {
                    V.q qVarN16 = G2.a.n(p000a.a.z0(qVarT, 3, dVar, 24), dVar);
                    if (aVar2.f5172a) {
                        long j11118 = C0518u.f7295d;
                        cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.13f, j11118)), new C0518u(C0518u.c(0.05f, j11118))), 0.0f, 14);
                    } else {
                        long j11119 = C0518u.f7295d;
                        cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.92f, j11119)), new C0518u(C0518u.c(0.55f, j11119))), 0.0f, 14);
                    }
                    V.q qVarA15 = androidx.compose.foundation.a.a(qVarN16, cR);
                    z9 = true;
                    qVarN = p013d1.S.e(qVarA15, 1, W1.c.e(c0127p), dVar);
                } else {
                    z9 = true;
                    qVarN = G2.a.n(qVarT, dVar);
                }
                c0127p.q(false);
                if (z7) {
                    f7 = 1.0f;
                } else {
                    f7 = 0.4f;
                }
                V.q qVarF15 = androidx.compose.foundation.a.f(p3.l.p(qVarN, f7), z7, null, null, aVar, 6);
                p069s0.H hE15 = AbstractC0790n.e(V.b.f3665h, false);
                i16 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N15 = c0127p.n();
                V.q qVarD15 = V.a.d(c0127p, qVarF15);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, hE15);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N15);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i16, c0127p, i16, c0809h);
                } else {
                    p046m0.a.h(i16, c0127p, i16, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD15);
                AbstractC0078n.a(c0621f, str, androidx.compose.foundation.layout.a.t(nVar15, f6), j11117, c0127p, (i15 & 14) | ((i15 >> 6) & 112));
                c0127p.q(true);
                f6 = f6;
                c0518u3 = c0518u2;
                z10 = z6;
                z11 = z7;
                z12 = z8;
                qVar2 = nVar15;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new D2.e() { // from class: V1.w0
                    @Override // D2.e
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iZ = C0103d.Z(i4 | 1);
                        C0621f c0621f2 = c0621f;
                        boolean z13 = z12;
                        C0.k(c0621f2, aVar, qVar2, str, z10, z11, f4, f6, c0518u3, z13, (C0127p) obj, iZ, i5);
                        return p064q2.y.f10150a;
                    }
                };
            }
        }
        i18 |= 24576;
        i7 = i5 & 32;
        if (i7 != 0) {
            if ((196608 & i4) == 0) {
                if (c0127p.h(z4)) {
                    i8 = 131072;
                } else {
                    i8 = androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i18 |= i8;
            }
            if ((1572864 & i4) == 0) {
                if (c0127p.d(f4)) {
                    i17 = ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i17 = 524288;
                }
                i18 |= i17;
            }
            i9 = i5 & 128;
            if (i9 != 0) {
                if ((12582912 & i4) == 0) {
                    f6 = f5;
                    if (c0127p.d(f6)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i18 |= i10;
                }
                i11 = i5 & 256;
                if (i11 != 0) {
                    if ((100663296 & i4) == 0) {
                        c0518u2 = c0518u;
                        if (c0127p.g(c0518u2)) {
                            i12 = androidx.media3.common.C.BUFFER_FLAG_NOT_DEPENDED_ON;
                        } else {
                            i12 = 33554432;
                        }
                        i18 |= i12;
                    }
                    i13 = i5 & 512;
                    if (i13 != 0) {
                        i18 |= 805306368;
                    } else if ((i4 & 805306368) == 0) {
                        if (c0127p.h(z5)) {
                            i14 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                        } else {
                            i14 = 268435456;
                        }
                        i18 |= i14;
                    }
                    i15 = i18;
                    if ((i15 & 306783379) == 306783378) {
                        V.n nVar16 = V.n.f3688a;
                        if (i19 != 0) {
                            z6 = false;
                        } else {
                            z6 = z3;
                        }
                        if (i7 != 0) {
                            z7 = true;
                        } else {
                            z7 = z4;
                        }
                        if (i9 != 0) {
                            f6 = 20;
                        }
                        if (i11 != 0) {
                            c0518u2 = null;
                        }
                        if (i13 != 0) {
                            z8 = true;
                        } else {
                            z8 = z5;
                        }
                        aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                        dVar = p086x.e.f12236a;
                        if (c0518u2 != null) {
                            j4 = c0518u2.f7301a;
                        } else if (z6) {
                            j4 = aVar2.f5179h;
                        } else {
                            j4 = aVar2.f5173b;
                        }
                        long j111110 = j4;
                        qVarT = androidx.compose.foundation.layout.a.t(nVar16, f4);
                        c0127p.V(605138313);
                        if (z8) {
                            V.q qVarN17 = G2.a.n(p000a.a.z0(qVarT, 3, dVar, 24), dVar);
                            if (aVar2.f5172a) {
                                long j111111 = C0518u.f7295d;
                                cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.13f, j111111)), new C0518u(C0518u.c(0.05f, j111111))), 0.0f, 14);
                            } else {
                                long j111112 = C0518u.f7295d;
                                cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.92f, j111112)), new C0518u(C0518u.c(0.55f, j111112))), 0.0f, 14);
                            }
                            V.q qVarA16 = androidx.compose.foundation.a.a(qVarN17, cR);
                            z9 = true;
                            qVarN = p013d1.S.e(qVarA16, 1, W1.c.e(c0127p), dVar);
                        } else {
                            z9 = true;
                            qVarN = G2.a.n(qVarT, dVar);
                        }
                        c0127p.q(false);
                        if (z7) {
                            f7 = 1.0f;
                        } else {
                            f7 = 0.4f;
                        }
                        V.q qVarF16 = androidx.compose.foundation.a.f(p3.l.p(qVarN, f7), z7, null, null, aVar, 6);
                        p069s0.H hE16 = AbstractC0790n.e(V.b.f3665h, false);
                        i16 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N16 = c0127p.n();
                        V.q qVarD16 = V.a.d(c0127p, qVarF16);
                        InterfaceC0812k.f11355c.getClass();
                        c0810i = C0811j.f11347b;
                        c0127p.Z();
                        if (c0127p.f2058O) {
                            c0127p.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(C0811j.f11351f, c0127p, hE16);
                        C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N16);
                        c0809h = C0811j.f11352g;
                        if (c0127p.f2058O) {
                            p046m0.a.h(i16, c0127p, i16, c0809h);
                        } else {
                            p046m0.a.h(i16, c0127p, i16, c0809h);
                        }
                        C0103d.V(C0811j.f11349d, c0127p, qVarD16);
                        AbstractC0078n.a(c0621f, str, androidx.compose.foundation.layout.a.t(nVar16, f6), j111110, c0127p, (i15 & 14) | ((i15 >> 6) & 112));
                        c0127p.q(true);
                        f6 = f6;
                        c0518u3 = c0518u2;
                        z10 = z6;
                        z11 = z7;
                        z12 = z8;
                        qVar2 = nVar16;
                    } else {
                        V.n nVar17 = V.n.f3688a;
                        if (i19 != 0) {
                            z6 = false;
                        } else {
                            z6 = z3;
                        }
                        if (i7 != 0) {
                            z7 = true;
                        } else {
                            z7 = z4;
                        }
                        if (i9 != 0) {
                            f6 = 20;
                        }
                        if (i11 != 0) {
                            c0518u2 = null;
                        }
                        if (i13 != 0) {
                            z8 = true;
                        } else {
                            z8 = z5;
                        }
                        aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                        dVar = p086x.e.f12236a;
                        if (c0518u2 != null) {
                            j4 = c0518u2.f7301a;
                        } else if (z6) {
                            j4 = aVar2.f5179h;
                        } else {
                            j4 = aVar2.f5173b;
                        }
                        long j111113 = j4;
                        qVarT = androidx.compose.foundation.layout.a.t(nVar17, f4);
                        c0127p.V(605138313);
                        if (z8) {
                            V.q qVarN18 = G2.a.n(p000a.a.z0(qVarT, 3, dVar, 24), dVar);
                            if (aVar2.f5172a) {
                                long j111114 = C0518u.f7295d;
                                cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.13f, j111114)), new C0518u(C0518u.c(0.05f, j111114))), 0.0f, 14);
                            } else {
                                long j111115 = C0518u.f7295d;
                                cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.92f, j111115)), new C0518u(C0518u.c(0.55f, j111115))), 0.0f, 14);
                            }
                            V.q qVarA17 = androidx.compose.foundation.a.a(qVarN18, cR);
                            z9 = true;
                            qVarN = p013d1.S.e(qVarA17, 1, W1.c.e(c0127p), dVar);
                        } else {
                            z9 = true;
                            qVarN = G2.a.n(qVarT, dVar);
                        }
                        c0127p.q(false);
                        if (z7) {
                            f7 = 1.0f;
                        } else {
                            f7 = 0.4f;
                        }
                        V.q qVarF17 = androidx.compose.foundation.a.f(p3.l.p(qVarN, f7), z7, null, null, aVar, 6);
                        p069s0.H hE17 = AbstractC0790n.e(V.b.f3665h, false);
                        i16 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N17 = c0127p.n();
                        V.q qVarD17 = V.a.d(c0127p, qVarF17);
                        InterfaceC0812k.f11355c.getClass();
                        c0810i = C0811j.f11347b;
                        c0127p.Z();
                        if (c0127p.f2058O) {
                            c0127p.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(C0811j.f11351f, c0127p, hE17);
                        C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N17);
                        c0809h = C0811j.f11352g;
                        if (c0127p.f2058O) {
                            p046m0.a.h(i16, c0127p, i16, c0809h);
                        } else {
                            p046m0.a.h(i16, c0127p, i16, c0809h);
                        }
                        C0103d.V(C0811j.f11349d, c0127p, qVarD17);
                        AbstractC0078n.a(c0621f, str, androidx.compose.foundation.layout.a.t(nVar17, f6), j111113, c0127p, (i15 & 14) | ((i15 >> 6) & 112));
                        c0127p.q(true);
                        f6 = f6;
                        c0518u3 = c0518u2;
                        z10 = z6;
                        z11 = z7;
                        z12 = z8;
                        qVar2 = nVar17;
                    }
                    c0133s0U = c0127p.u();
                    if (c0133s0U != null) {
                        c0133s0U.f2101d = new D2.e() { // from class: V1.w0
                            @Override // D2.e
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iZ = C0103d.Z(i4 | 1);
                                C0621f c0621f2 = c0621f;
                                boolean z13 = z12;
                                C0.k(c0621f2, aVar, qVar2, str, z10, z11, f4, f6, c0518u3, z13, (C0127p) obj, iZ, i5);
                                return p064q2.y.f10150a;
                            }
                        };
                    }
                }
                i18 |= 100663296;
                c0518u2 = c0518u;
                i13 = i5 & 512;
                if (i13 != 0) {
                    i18 |= 805306368;
                } else if ((i4 & 805306368) == 0) {
                    if (c0127p.h(z5)) {
                        i14 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                    } else {
                        i14 = 268435456;
                    }
                    i18 |= i14;
                }
                i15 = i18;
                if ((i15 & 306783379) == 306783378) {
                    V.n nVar18 = V.n.f3688a;
                    if (i19 != 0) {
                        z6 = false;
                    } else {
                        z6 = z3;
                    }
                    if (i7 != 0) {
                        z7 = true;
                    } else {
                        z7 = z4;
                    }
                    if (i9 != 0) {
                        f6 = 20;
                    }
                    if (i11 != 0) {
                        c0518u2 = null;
                    }
                    if (i13 != 0) {
                        z8 = true;
                    } else {
                        z8 = z5;
                    }
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    dVar = p086x.e.f12236a;
                    if (c0518u2 != null) {
                        j4 = c0518u2.f7301a;
                    } else if (z6) {
                        j4 = aVar2.f5179h;
                    } else {
                        j4 = aVar2.f5173b;
                    }
                    long j111116 = j4;
                    qVarT = androidx.compose.foundation.layout.a.t(nVar18, f4);
                    c0127p.V(605138313);
                    if (z8) {
                        V.q qVarN19 = G2.a.n(p000a.a.z0(qVarT, 3, dVar, 24), dVar);
                        if (aVar2.f5172a) {
                            long j111117 = C0518u.f7295d;
                            cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.13f, j111117)), new C0518u(C0518u.c(0.05f, j111117))), 0.0f, 14);
                        } else {
                            long j111118 = C0518u.f7295d;
                            cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.92f, j111118)), new C0518u(C0518u.c(0.55f, j111118))), 0.0f, 14);
                        }
                        V.q qVarA18 = androidx.compose.foundation.a.a(qVarN19, cR);
                        z9 = true;
                        qVarN = p013d1.S.e(qVarA18, 1, W1.c.e(c0127p), dVar);
                    } else {
                        z9 = true;
                        qVarN = G2.a.n(qVarT, dVar);
                    }
                    c0127p.q(false);
                    if (z7) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.4f;
                    }
                    V.q qVarF18 = androidx.compose.foundation.a.f(p3.l.p(qVarN, f7), z7, null, null, aVar, 6);
                    p069s0.H hE18 = AbstractC0790n.e(V.b.f3665h, false);
                    i16 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N18 = c0127p.n();
                    V.q qVarD18 = V.a.d(c0127p, qVarF18);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, hE18);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N18);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i16, c0127p, i16, c0809h);
                    } else {
                        p046m0.a.h(i16, c0127p, i16, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD18);
                    AbstractC0078n.a(c0621f, str, androidx.compose.foundation.layout.a.t(nVar18, f6), j111116, c0127p, (i15 & 14) | ((i15 >> 6) & 112));
                    c0127p.q(true);
                    f6 = f6;
                    c0518u3 = c0518u2;
                    z10 = z6;
                    z11 = z7;
                    z12 = z8;
                    qVar2 = nVar18;
                } else {
                    V.n nVar19 = V.n.f3688a;
                    if (i19 != 0) {
                        z6 = false;
                    } else {
                        z6 = z3;
                    }
                    if (i7 != 0) {
                        z7 = true;
                    } else {
                        z7 = z4;
                    }
                    if (i9 != 0) {
                        f6 = 20;
                    }
                    if (i11 != 0) {
                        c0518u2 = null;
                    }
                    if (i13 != 0) {
                        z8 = true;
                    } else {
                        z8 = z5;
                    }
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    dVar = p086x.e.f12236a;
                    if (c0518u2 != null) {
                        j4 = c0518u2.f7301a;
                    } else if (z6) {
                        j4 = aVar2.f5179h;
                    } else {
                        j4 = aVar2.f5173b;
                    }
                    long j111119 = j4;
                    qVarT = androidx.compose.foundation.layout.a.t(nVar19, f4);
                    c0127p.V(605138313);
                    if (z8) {
                        V.q qVarN110 = G2.a.n(p000a.a.z0(qVarT, 3, dVar, 24), dVar);
                        if (aVar2.f5172a) {
                            long j1111110 = C0518u.f7295d;
                            cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.13f, j1111110)), new C0518u(C0518u.c(0.05f, j1111110))), 0.0f, 14);
                        } else {
                            long j1111111 = C0518u.f7295d;
                            cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.92f, j1111111)), new C0518u(C0518u.c(0.55f, j1111111))), 0.0f, 14);
                        }
                        V.q qVarA19 = androidx.compose.foundation.a.a(qVarN110, cR);
                        z9 = true;
                        qVarN = p013d1.S.e(qVarA19, 1, W1.c.e(c0127p), dVar);
                    } else {
                        z9 = true;
                        qVarN = G2.a.n(qVarT, dVar);
                    }
                    c0127p.q(false);
                    if (z7) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.4f;
                    }
                    V.q qVarF19 = androidx.compose.foundation.a.f(p3.l.p(qVarN, f7), z7, null, null, aVar, 6);
                    p069s0.H hE19 = AbstractC0790n.e(V.b.f3665h, false);
                    i16 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N19 = c0127p.n();
                    V.q qVarD19 = V.a.d(c0127p, qVarF19);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, hE19);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N19);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i16, c0127p, i16, c0809h);
                    } else {
                        p046m0.a.h(i16, c0127p, i16, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD19);
                    AbstractC0078n.a(c0621f, str, androidx.compose.foundation.layout.a.t(nVar19, f6), j111119, c0127p, (i15 & 14) | ((i15 >> 6) & 112));
                    c0127p.q(true);
                    f6 = f6;
                    c0518u3 = c0518u2;
                    z10 = z6;
                    z11 = z7;
                    z12 = z8;
                    qVar2 = nVar19;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new D2.e() { // from class: V1.w0
                        @Override // D2.e
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iZ = C0103d.Z(i4 | 1);
                            C0621f c0621f2 = c0621f;
                            boolean z13 = z12;
                            C0.k(c0621f2, aVar, qVar2, str, z10, z11, f4, f6, c0518u3, z13, (C0127p) obj, iZ, i5);
                            return p064q2.y.f10150a;
                        }
                    };
                }
            }
            i18 |= 12582912;
            f6 = f5;
            i11 = i5 & 256;
            if (i11 != 0) {
                if ((100663296 & i4) == 0) {
                    c0518u2 = c0518u;
                    if (c0127p.g(c0518u2)) {
                        i12 = androidx.media3.common.C.BUFFER_FLAG_NOT_DEPENDED_ON;
                    } else {
                        i12 = 33554432;
                    }
                    i18 |= i12;
                }
                i13 = i5 & 512;
                if (i13 != 0) {
                    i18 |= 805306368;
                } else if ((i4 & 805306368) == 0) {
                    if (c0127p.h(z5)) {
                        i14 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                    } else {
                        i14 = 268435456;
                    }
                    i18 |= i14;
                }
                i15 = i18;
                if ((i15 & 306783379) == 306783378) {
                    V.n nVar110 = V.n.f3688a;
                    if (i19 != 0) {
                        z6 = false;
                    } else {
                        z6 = z3;
                    }
                    if (i7 != 0) {
                        z7 = true;
                    } else {
                        z7 = z4;
                    }
                    if (i9 != 0) {
                        f6 = 20;
                    }
                    if (i11 != 0) {
                        c0518u2 = null;
                    }
                    if (i13 != 0) {
                        z8 = true;
                    } else {
                        z8 = z5;
                    }
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    dVar = p086x.e.f12236a;
                    if (c0518u2 != null) {
                        j4 = c0518u2.f7301a;
                    } else if (z6) {
                        j4 = aVar2.f5179h;
                    } else {
                        j4 = aVar2.f5173b;
                    }
                    long j1111112 = j4;
                    qVarT = androidx.compose.foundation.layout.a.t(nVar110, f4);
                    c0127p.V(605138313);
                    if (z8) {
                        V.q qVarN111 = G2.a.n(p000a.a.z0(qVarT, 3, dVar, 24), dVar);
                        if (aVar2.f5172a) {
                            long j1111113 = C0518u.f7295d;
                            cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.13f, j1111113)), new C0518u(C0518u.c(0.05f, j1111113))), 0.0f, 14);
                        } else {
                            long j1111114 = C0518u.f7295d;
                            cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.92f, j1111114)), new C0518u(C0518u.c(0.55f, j1111114))), 0.0f, 14);
                        }
                        V.q qVarA110 = androidx.compose.foundation.a.a(qVarN111, cR);
                        z9 = true;
                        qVarN = p013d1.S.e(qVarA110, 1, W1.c.e(c0127p), dVar);
                    } else {
                        z9 = true;
                        qVarN = G2.a.n(qVarT, dVar);
                    }
                    c0127p.q(false);
                    if (z7) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.4f;
                    }
                    V.q qVarF110 = androidx.compose.foundation.a.f(p3.l.p(qVarN, f7), z7, null, null, aVar, 6);
                    p069s0.H hE110 = AbstractC0790n.e(V.b.f3665h, false);
                    i16 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N110 = c0127p.n();
                    V.q qVarD110 = V.a.d(c0127p, qVarF110);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, hE110);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N110);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i16, c0127p, i16, c0809h);
                    } else {
                        p046m0.a.h(i16, c0127p, i16, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD110);
                    AbstractC0078n.a(c0621f, str, androidx.compose.foundation.layout.a.t(nVar110, f6), j1111112, c0127p, (i15 & 14) | ((i15 >> 6) & 112));
                    c0127p.q(true);
                    f6 = f6;
                    c0518u3 = c0518u2;
                    z10 = z6;
                    z11 = z7;
                    z12 = z8;
                    qVar2 = nVar110;
                } else {
                    V.n nVar111 = V.n.f3688a;
                    if (i19 != 0) {
                        z6 = false;
                    } else {
                        z6 = z3;
                    }
                    if (i7 != 0) {
                        z7 = true;
                    } else {
                        z7 = z4;
                    }
                    if (i9 != 0) {
                        f6 = 20;
                    }
                    if (i11 != 0) {
                        c0518u2 = null;
                    }
                    if (i13 != 0) {
                        z8 = true;
                    } else {
                        z8 = z5;
                    }
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    dVar = p086x.e.f12236a;
                    if (c0518u2 != null) {
                        j4 = c0518u2.f7301a;
                    } else if (z6) {
                        j4 = aVar2.f5179h;
                    } else {
                        j4 = aVar2.f5173b;
                    }
                    long j1111115 = j4;
                    qVarT = androidx.compose.foundation.layout.a.t(nVar111, f4);
                    c0127p.V(605138313);
                    if (z8) {
                        V.q qVarN112 = G2.a.n(p000a.a.z0(qVarT, 3, dVar, 24), dVar);
                        if (aVar2.f5172a) {
                            long j1111116 = C0518u.f7295d;
                            cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.13f, j1111116)), new C0518u(C0518u.c(0.05f, j1111116))), 0.0f, 14);
                        } else {
                            long j1111117 = C0518u.f7295d;
                            cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.92f, j1111117)), new C0518u(C0518u.c(0.55f, j1111117))), 0.0f, 14);
                        }
                        V.q qVarA111 = androidx.compose.foundation.a.a(qVarN112, cR);
                        z9 = true;
                        qVarN = p013d1.S.e(qVarA111, 1, W1.c.e(c0127p), dVar);
                    } else {
                        z9 = true;
                        qVarN = G2.a.n(qVarT, dVar);
                    }
                    c0127p.q(false);
                    if (z7) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.4f;
                    }
                    V.q qVarF111 = androidx.compose.foundation.a.f(p3.l.p(qVarN, f7), z7, null, null, aVar, 6);
                    p069s0.H hE111 = AbstractC0790n.e(V.b.f3665h, false);
                    i16 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N111 = c0127p.n();
                    V.q qVarD111 = V.a.d(c0127p, qVarF111);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, hE111);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N111);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i16, c0127p, i16, c0809h);
                    } else {
                        p046m0.a.h(i16, c0127p, i16, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD111);
                    AbstractC0078n.a(c0621f, str, androidx.compose.foundation.layout.a.t(nVar111, f6), j1111115, c0127p, (i15 & 14) | ((i15 >> 6) & 112));
                    c0127p.q(true);
                    f6 = f6;
                    c0518u3 = c0518u2;
                    z10 = z6;
                    z11 = z7;
                    z12 = z8;
                    qVar2 = nVar111;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new D2.e() { // from class: V1.w0
                        @Override // D2.e
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iZ = C0103d.Z(i4 | 1);
                            C0621f c0621f2 = c0621f;
                            boolean z13 = z12;
                            C0.k(c0621f2, aVar, qVar2, str, z10, z11, f4, f6, c0518u3, z13, (C0127p) obj, iZ, i5);
                            return p064q2.y.f10150a;
                        }
                    };
                }
            }
            i18 |= 100663296;
            c0518u2 = c0518u;
            i13 = i5 & 512;
            if (i13 != 0) {
                i18 |= 805306368;
            } else if ((i4 & 805306368) == 0) {
                if (c0127p.h(z5)) {
                    i14 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                } else {
                    i14 = 268435456;
                }
                i18 |= i14;
            }
            i15 = i18;
            if ((i15 & 306783379) == 306783378) {
                V.n nVar112 = V.n.f3688a;
                if (i19 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                if (i7 != 0) {
                    z7 = true;
                } else {
                    z7 = z4;
                }
                if (i9 != 0) {
                    f6 = 20;
                }
                if (i11 != 0) {
                    c0518u2 = null;
                }
                if (i13 != 0) {
                    z8 = true;
                } else {
                    z8 = z5;
                }
                aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                dVar = p086x.e.f12236a;
                if (c0518u2 != null) {
                    j4 = c0518u2.f7301a;
                } else if (z6) {
                    j4 = aVar2.f5179h;
                } else {
                    j4 = aVar2.f5173b;
                }
                long j1111118 = j4;
                qVarT = androidx.compose.foundation.layout.a.t(nVar112, f4);
                c0127p.V(605138313);
                if (z8) {
                    V.q qVarN113 = G2.a.n(p000a.a.z0(qVarT, 3, dVar, 24), dVar);
                    if (aVar2.f5172a) {
                        long j1111119 = C0518u.f7295d;
                        cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.13f, j1111119)), new C0518u(C0518u.c(0.05f, j1111119))), 0.0f, 14);
                    } else {
                        long j11111110 = C0518u.f7295d;
                        cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.92f, j11111110)), new C0518u(C0518u.c(0.55f, j11111110))), 0.0f, 14);
                    }
                    V.q qVarA112 = androidx.compose.foundation.a.a(qVarN113, cR);
                    z9 = true;
                    qVarN = p013d1.S.e(qVarA112, 1, W1.c.e(c0127p), dVar);
                } else {
                    z9 = true;
                    qVarN = G2.a.n(qVarT, dVar);
                }
                c0127p.q(false);
                if (z7) {
                    f7 = 1.0f;
                } else {
                    f7 = 0.4f;
                }
                V.q qVarF112 = androidx.compose.foundation.a.f(p3.l.p(qVarN, f7), z7, null, null, aVar, 6);
                p069s0.H hE112 = AbstractC0790n.e(V.b.f3665h, false);
                i16 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N112 = c0127p.n();
                V.q qVarD112 = V.a.d(c0127p, qVarF112);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, hE112);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N112);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i16, c0127p, i16, c0809h);
                } else {
                    p046m0.a.h(i16, c0127p, i16, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD112);
                AbstractC0078n.a(c0621f, str, androidx.compose.foundation.layout.a.t(nVar112, f6), j1111118, c0127p, (i15 & 14) | ((i15 >> 6) & 112));
                c0127p.q(true);
                f6 = f6;
                c0518u3 = c0518u2;
                z10 = z6;
                z11 = z7;
                z12 = z8;
                qVar2 = nVar112;
            } else {
                V.n nVar113 = V.n.f3688a;
                if (i19 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                if (i7 != 0) {
                    z7 = true;
                } else {
                    z7 = z4;
                }
                if (i9 != 0) {
                    f6 = 20;
                }
                if (i11 != 0) {
                    c0518u2 = null;
                }
                if (i13 != 0) {
                    z8 = true;
                } else {
                    z8 = z5;
                }
                aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                dVar = p086x.e.f12236a;
                if (c0518u2 != null) {
                    j4 = c0518u2.f7301a;
                } else if (z6) {
                    j4 = aVar2.f5179h;
                } else {
                    j4 = aVar2.f5173b;
                }
                long j11111111 = j4;
                qVarT = androidx.compose.foundation.layout.a.t(nVar113, f4);
                c0127p.V(605138313);
                if (z8) {
                    V.q qVarN114 = G2.a.n(p000a.a.z0(qVarT, 3, dVar, 24), dVar);
                    if (aVar2.f5172a) {
                        long j11111112 = C0518u.f7295d;
                        cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.13f, j11111112)), new C0518u(C0518u.c(0.05f, j11111112))), 0.0f, 14);
                    } else {
                        long j11111113 = C0518u.f7295d;
                        cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.92f, j11111113)), new C0518u(C0518u.c(0.55f, j11111113))), 0.0f, 14);
                    }
                    V.q qVarA113 = androidx.compose.foundation.a.a(qVarN114, cR);
                    z9 = true;
                    qVarN = p013d1.S.e(qVarA113, 1, W1.c.e(c0127p), dVar);
                } else {
                    z9 = true;
                    qVarN = G2.a.n(qVarT, dVar);
                }
                c0127p.q(false);
                if (z7) {
                    f7 = 1.0f;
                } else {
                    f7 = 0.4f;
                }
                V.q qVarF113 = androidx.compose.foundation.a.f(p3.l.p(qVarN, f7), z7, null, null, aVar, 6);
                p069s0.H hE113 = AbstractC0790n.e(V.b.f3665h, false);
                i16 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N113 = c0127p.n();
                V.q qVarD113 = V.a.d(c0127p, qVarF113);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, hE113);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N113);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i16, c0127p, i16, c0809h);
                } else {
                    p046m0.a.h(i16, c0127p, i16, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD113);
                AbstractC0078n.a(c0621f, str, androidx.compose.foundation.layout.a.t(nVar113, f6), j11111111, c0127p, (i15 & 14) | ((i15 >> 6) & 112));
                c0127p.q(true);
                f6 = f6;
                c0518u3 = c0518u2;
                z10 = z6;
                z11 = z7;
                z12 = z8;
                qVar2 = nVar113;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new D2.e() { // from class: V1.w0
                    @Override // D2.e
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iZ = C0103d.Z(i4 | 1);
                        C0621f c0621f2 = c0621f;
                        boolean z13 = z12;
                        C0.k(c0621f2, aVar, qVar2, str, z10, z11, f4, f6, c0518u3, z13, (C0127p) obj, iZ, i5);
                        return p064q2.y.f10150a;
                    }
                };
            }
        }
        i18 |= 196608;
        if ((1572864 & i4) == 0) {
            if (c0127p.d(f4)) {
                i17 = ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i17 = 524288;
            }
            i18 |= i17;
        }
        i9 = i5 & 128;
        if (i9 != 0) {
            if ((12582912 & i4) == 0) {
                f6 = f5;
                if (c0127p.d(f6)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i18 |= i10;
            }
            i11 = i5 & 256;
            if (i11 != 0) {
                if ((100663296 & i4) == 0) {
                    c0518u2 = c0518u;
                    if (c0127p.g(c0518u2)) {
                        i12 = androidx.media3.common.C.BUFFER_FLAG_NOT_DEPENDED_ON;
                    } else {
                        i12 = 33554432;
                    }
                    i18 |= i12;
                }
                i13 = i5 & 512;
                if (i13 != 0) {
                    i18 |= 805306368;
                } else if ((i4 & 805306368) == 0) {
                    if (c0127p.h(z5)) {
                        i14 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                    } else {
                        i14 = 268435456;
                    }
                    i18 |= i14;
                }
                i15 = i18;
                if ((i15 & 306783379) == 306783378) {
                    V.n nVar114 = V.n.f3688a;
                    if (i19 != 0) {
                        z6 = false;
                    } else {
                        z6 = z3;
                    }
                    if (i7 != 0) {
                        z7 = true;
                    } else {
                        z7 = z4;
                    }
                    if (i9 != 0) {
                        f6 = 20;
                    }
                    if (i11 != 0) {
                        c0518u2 = null;
                    }
                    if (i13 != 0) {
                        z8 = true;
                    } else {
                        z8 = z5;
                    }
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    dVar = p086x.e.f12236a;
                    if (c0518u2 != null) {
                        j4 = c0518u2.f7301a;
                    } else if (z6) {
                        j4 = aVar2.f5179h;
                    } else {
                        j4 = aVar2.f5173b;
                    }
                    long j11111114 = j4;
                    qVarT = androidx.compose.foundation.layout.a.t(nVar114, f4);
                    c0127p.V(605138313);
                    if (z8) {
                        V.q qVarN115 = G2.a.n(p000a.a.z0(qVarT, 3, dVar, 24), dVar);
                        if (aVar2.f5172a) {
                            long j11111115 = C0518u.f7295d;
                            cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.13f, j11111115)), new C0518u(C0518u.c(0.05f, j11111115))), 0.0f, 14);
                        } else {
                            long j11111116 = C0518u.f7295d;
                            cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.92f, j11111116)), new C0518u(C0518u.c(0.55f, j11111116))), 0.0f, 14);
                        }
                        V.q qVarA114 = androidx.compose.foundation.a.a(qVarN115, cR);
                        z9 = true;
                        qVarN = p013d1.S.e(qVarA114, 1, W1.c.e(c0127p), dVar);
                    } else {
                        z9 = true;
                        qVarN = G2.a.n(qVarT, dVar);
                    }
                    c0127p.q(false);
                    if (z7) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.4f;
                    }
                    V.q qVarF114 = androidx.compose.foundation.a.f(p3.l.p(qVarN, f7), z7, null, null, aVar, 6);
                    p069s0.H hE114 = AbstractC0790n.e(V.b.f3665h, false);
                    i16 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N114 = c0127p.n();
                    V.q qVarD114 = V.a.d(c0127p, qVarF114);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, hE114);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N114);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i16, c0127p, i16, c0809h);
                    } else {
                        p046m0.a.h(i16, c0127p, i16, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD114);
                    AbstractC0078n.a(c0621f, str, androidx.compose.foundation.layout.a.t(nVar114, f6), j11111114, c0127p, (i15 & 14) | ((i15 >> 6) & 112));
                    c0127p.q(true);
                    f6 = f6;
                    c0518u3 = c0518u2;
                    z10 = z6;
                    z11 = z7;
                    z12 = z8;
                    qVar2 = nVar114;
                } else {
                    V.n nVar115 = V.n.f3688a;
                    if (i19 != 0) {
                        z6 = false;
                    } else {
                        z6 = z3;
                    }
                    if (i7 != 0) {
                        z7 = true;
                    } else {
                        z7 = z4;
                    }
                    if (i9 != 0) {
                        f6 = 20;
                    }
                    if (i11 != 0) {
                        c0518u2 = null;
                    }
                    if (i13 != 0) {
                        z8 = true;
                    } else {
                        z8 = z5;
                    }
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    dVar = p086x.e.f12236a;
                    if (c0518u2 != null) {
                        j4 = c0518u2.f7301a;
                    } else if (z6) {
                        j4 = aVar2.f5179h;
                    } else {
                        j4 = aVar2.f5173b;
                    }
                    long j11111117 = j4;
                    qVarT = androidx.compose.foundation.layout.a.t(nVar115, f4);
                    c0127p.V(605138313);
                    if (z8) {
                        V.q qVarN116 = G2.a.n(p000a.a.z0(qVarT, 3, dVar, 24), dVar);
                        if (aVar2.f5172a) {
                            long j11111118 = C0518u.f7295d;
                            cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.13f, j11111118)), new C0518u(C0518u.c(0.05f, j11111118))), 0.0f, 14);
                        } else {
                            long j11111119 = C0518u.f7295d;
                            cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.92f, j11111119)), new C0518u(C0518u.c(0.55f, j11111119))), 0.0f, 14);
                        }
                        V.q qVarA115 = androidx.compose.foundation.a.a(qVarN116, cR);
                        z9 = true;
                        qVarN = p013d1.S.e(qVarA115, 1, W1.c.e(c0127p), dVar);
                    } else {
                        z9 = true;
                        qVarN = G2.a.n(qVarT, dVar);
                    }
                    c0127p.q(false);
                    if (z7) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.4f;
                    }
                    V.q qVarF115 = androidx.compose.foundation.a.f(p3.l.p(qVarN, f7), z7, null, null, aVar, 6);
                    p069s0.H hE115 = AbstractC0790n.e(V.b.f3665h, false);
                    i16 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N115 = c0127p.n();
                    V.q qVarD115 = V.a.d(c0127p, qVarF115);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, hE115);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N115);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i16, c0127p, i16, c0809h);
                    } else {
                        p046m0.a.h(i16, c0127p, i16, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD115);
                    AbstractC0078n.a(c0621f, str, androidx.compose.foundation.layout.a.t(nVar115, f6), j11111117, c0127p, (i15 & 14) | ((i15 >> 6) & 112));
                    c0127p.q(true);
                    f6 = f6;
                    c0518u3 = c0518u2;
                    z10 = z6;
                    z11 = z7;
                    z12 = z8;
                    qVar2 = nVar115;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new D2.e() { // from class: V1.w0
                        @Override // D2.e
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iZ = C0103d.Z(i4 | 1);
                            C0621f c0621f2 = c0621f;
                            boolean z13 = z12;
                            C0.k(c0621f2, aVar, qVar2, str, z10, z11, f4, f6, c0518u3, z13, (C0127p) obj, iZ, i5);
                            return p064q2.y.f10150a;
                        }
                    };
                }
            }
            i18 |= 100663296;
            c0518u2 = c0518u;
            i13 = i5 & 512;
            if (i13 != 0) {
                i18 |= 805306368;
            } else if ((i4 & 805306368) == 0) {
                if (c0127p.h(z5)) {
                    i14 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                } else {
                    i14 = 268435456;
                }
                i18 |= i14;
            }
            i15 = i18;
            if ((i15 & 306783379) == 306783378) {
                V.n nVar116 = V.n.f3688a;
                if (i19 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                if (i7 != 0) {
                    z7 = true;
                } else {
                    z7 = z4;
                }
                if (i9 != 0) {
                    f6 = 20;
                }
                if (i11 != 0) {
                    c0518u2 = null;
                }
                if (i13 != 0) {
                    z8 = true;
                } else {
                    z8 = z5;
                }
                aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                dVar = p086x.e.f12236a;
                if (c0518u2 != null) {
                    j4 = c0518u2.f7301a;
                } else if (z6) {
                    j4 = aVar2.f5179h;
                } else {
                    j4 = aVar2.f5173b;
                }
                long j111111110 = j4;
                qVarT = androidx.compose.foundation.layout.a.t(nVar116, f4);
                c0127p.V(605138313);
                if (z8) {
                    V.q qVarN117 = G2.a.n(p000a.a.z0(qVarT, 3, dVar, 24), dVar);
                    if (aVar2.f5172a) {
                        long j111111111 = C0518u.f7295d;
                        cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.13f, j111111111)), new C0518u(C0518u.c(0.05f, j111111111))), 0.0f, 14);
                    } else {
                        long j111111112 = C0518u.f7295d;
                        cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.92f, j111111112)), new C0518u(C0518u.c(0.55f, j111111112))), 0.0f, 14);
                    }
                    V.q qVarA116 = androidx.compose.foundation.a.a(qVarN117, cR);
                    z9 = true;
                    qVarN = p013d1.S.e(qVarA116, 1, W1.c.e(c0127p), dVar);
                } else {
                    z9 = true;
                    qVarN = G2.a.n(qVarT, dVar);
                }
                c0127p.q(false);
                if (z7) {
                    f7 = 1.0f;
                } else {
                    f7 = 0.4f;
                }
                V.q qVarF116 = androidx.compose.foundation.a.f(p3.l.p(qVarN, f7), z7, null, null, aVar, 6);
                p069s0.H hE116 = AbstractC0790n.e(V.b.f3665h, false);
                i16 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N116 = c0127p.n();
                V.q qVarD116 = V.a.d(c0127p, qVarF116);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, hE116);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N116);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i16, c0127p, i16, c0809h);
                } else {
                    p046m0.a.h(i16, c0127p, i16, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD116);
                AbstractC0078n.a(c0621f, str, androidx.compose.foundation.layout.a.t(nVar116, f6), j111111110, c0127p, (i15 & 14) | ((i15 >> 6) & 112));
                c0127p.q(true);
                f6 = f6;
                c0518u3 = c0518u2;
                z10 = z6;
                z11 = z7;
                z12 = z8;
                qVar2 = nVar116;
            } else {
                V.n nVar117 = V.n.f3688a;
                if (i19 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                if (i7 != 0) {
                    z7 = true;
                } else {
                    z7 = z4;
                }
                if (i9 != 0) {
                    f6 = 20;
                }
                if (i11 != 0) {
                    c0518u2 = null;
                }
                if (i13 != 0) {
                    z8 = true;
                } else {
                    z8 = z5;
                }
                aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                dVar = p086x.e.f12236a;
                if (c0518u2 != null) {
                    j4 = c0518u2.f7301a;
                } else if (z6) {
                    j4 = aVar2.f5179h;
                } else {
                    j4 = aVar2.f5173b;
                }
                long j111111113 = j4;
                qVarT = androidx.compose.foundation.layout.a.t(nVar117, f4);
                c0127p.V(605138313);
                if (z8) {
                    V.q qVarN118 = G2.a.n(p000a.a.z0(qVarT, 3, dVar, 24), dVar);
                    if (aVar2.f5172a) {
                        long j111111114 = C0518u.f7295d;
                        cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.13f, j111111114)), new C0518u(C0518u.c(0.05f, j111111114))), 0.0f, 14);
                    } else {
                        long j111111115 = C0518u.f7295d;
                        cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.92f, j111111115)), new C0518u(C0518u.c(0.55f, j111111115))), 0.0f, 14);
                    }
                    V.q qVarA117 = androidx.compose.foundation.a.a(qVarN118, cR);
                    z9 = true;
                    qVarN = p013d1.S.e(qVarA117, 1, W1.c.e(c0127p), dVar);
                } else {
                    z9 = true;
                    qVarN = G2.a.n(qVarT, dVar);
                }
                c0127p.q(false);
                if (z7) {
                    f7 = 1.0f;
                } else {
                    f7 = 0.4f;
                }
                V.q qVarF117 = androidx.compose.foundation.a.f(p3.l.p(qVarN, f7), z7, null, null, aVar, 6);
                p069s0.H hE117 = AbstractC0790n.e(V.b.f3665h, false);
                i16 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N117 = c0127p.n();
                V.q qVarD117 = V.a.d(c0127p, qVarF117);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, hE117);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N117);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i16, c0127p, i16, c0809h);
                } else {
                    p046m0.a.h(i16, c0127p, i16, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD117);
                AbstractC0078n.a(c0621f, str, androidx.compose.foundation.layout.a.t(nVar117, f6), j111111113, c0127p, (i15 & 14) | ((i15 >> 6) & 112));
                c0127p.q(true);
                f6 = f6;
                c0518u3 = c0518u2;
                z10 = z6;
                z11 = z7;
                z12 = z8;
                qVar2 = nVar117;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new D2.e() { // from class: V1.w0
                    @Override // D2.e
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iZ = C0103d.Z(i4 | 1);
                        C0621f c0621f2 = c0621f;
                        boolean z13 = z12;
                        C0.k(c0621f2, aVar, qVar2, str, z10, z11, f4, f6, c0518u3, z13, (C0127p) obj, iZ, i5);
                        return p064q2.y.f10150a;
                    }
                };
            }
        }
        i18 |= 12582912;
        f6 = f5;
        i11 = i5 & 256;
        if (i11 != 0) {
            if ((100663296 & i4) == 0) {
                c0518u2 = c0518u;
                if (c0127p.g(c0518u2)) {
                    i12 = androidx.media3.common.C.BUFFER_FLAG_NOT_DEPENDED_ON;
                } else {
                    i12 = 33554432;
                }
                i18 |= i12;
            }
            i13 = i5 & 512;
            if (i13 != 0) {
                i18 |= 805306368;
            } else if ((i4 & 805306368) == 0) {
                if (c0127p.h(z5)) {
                    i14 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                } else {
                    i14 = 268435456;
                }
                i18 |= i14;
            }
            i15 = i18;
            if ((i15 & 306783379) == 306783378) {
                V.n nVar118 = V.n.f3688a;
                if (i19 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                if (i7 != 0) {
                    z7 = true;
                } else {
                    z7 = z4;
                }
                if (i9 != 0) {
                    f6 = 20;
                }
                if (i11 != 0) {
                    c0518u2 = null;
                }
                if (i13 != 0) {
                    z8 = true;
                } else {
                    z8 = z5;
                }
                aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                dVar = p086x.e.f12236a;
                if (c0518u2 != null) {
                    j4 = c0518u2.f7301a;
                } else if (z6) {
                    j4 = aVar2.f5179h;
                } else {
                    j4 = aVar2.f5173b;
                }
                long j111111116 = j4;
                qVarT = androidx.compose.foundation.layout.a.t(nVar118, f4);
                c0127p.V(605138313);
                if (z8) {
                    V.q qVarN119 = G2.a.n(p000a.a.z0(qVarT, 3, dVar, 24), dVar);
                    if (aVar2.f5172a) {
                        long j111111117 = C0518u.f7295d;
                        cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.13f, j111111117)), new C0518u(C0518u.c(0.05f, j111111117))), 0.0f, 14);
                    } else {
                        long j111111118 = C0518u.f7295d;
                        cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.92f, j111111118)), new C0518u(C0518u.c(0.55f, j111111118))), 0.0f, 14);
                    }
                    V.q qVarA118 = androidx.compose.foundation.a.a(qVarN119, cR);
                    z9 = true;
                    qVarN = p013d1.S.e(qVarA118, 1, W1.c.e(c0127p), dVar);
                } else {
                    z9 = true;
                    qVarN = G2.a.n(qVarT, dVar);
                }
                c0127p.q(false);
                if (z7) {
                    f7 = 1.0f;
                } else {
                    f7 = 0.4f;
                }
                V.q qVarF118 = androidx.compose.foundation.a.f(p3.l.p(qVarN, f7), z7, null, null, aVar, 6);
                p069s0.H hE118 = AbstractC0790n.e(V.b.f3665h, false);
                i16 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N118 = c0127p.n();
                V.q qVarD118 = V.a.d(c0127p, qVarF118);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, hE118);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N118);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i16, c0127p, i16, c0809h);
                } else {
                    p046m0.a.h(i16, c0127p, i16, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD118);
                AbstractC0078n.a(c0621f, str, androidx.compose.foundation.layout.a.t(nVar118, f6), j111111116, c0127p, (i15 & 14) | ((i15 >> 6) & 112));
                c0127p.q(true);
                f6 = f6;
                c0518u3 = c0518u2;
                z10 = z6;
                z11 = z7;
                z12 = z8;
                qVar2 = nVar118;
            } else {
                V.n nVar119 = V.n.f3688a;
                if (i19 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                if (i7 != 0) {
                    z7 = true;
                } else {
                    z7 = z4;
                }
                if (i9 != 0) {
                    f6 = 20;
                }
                if (i11 != 0) {
                    c0518u2 = null;
                }
                if (i13 != 0) {
                    z8 = true;
                } else {
                    z8 = z5;
                }
                aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                dVar = p086x.e.f12236a;
                if (c0518u2 != null) {
                    j4 = c0518u2.f7301a;
                } else if (z6) {
                    j4 = aVar2.f5179h;
                } else {
                    j4 = aVar2.f5173b;
                }
                long j111111119 = j4;
                qVarT = androidx.compose.foundation.layout.a.t(nVar119, f4);
                c0127p.V(605138313);
                if (z8) {
                    V.q qVarN1110 = G2.a.n(p000a.a.z0(qVarT, 3, dVar, 24), dVar);
                    if (aVar2.f5172a) {
                        long j1111111110 = C0518u.f7295d;
                        cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.13f, j1111111110)), new C0518u(C0518u.c(0.05f, j1111111110))), 0.0f, 14);
                    } else {
                        long j1111111111 = C0518u.f7295d;
                        cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.92f, j1111111111)), new C0518u(C0518u.c(0.55f, j1111111111))), 0.0f, 14);
                    }
                    V.q qVarA119 = androidx.compose.foundation.a.a(qVarN1110, cR);
                    z9 = true;
                    qVarN = p013d1.S.e(qVarA119, 1, W1.c.e(c0127p), dVar);
                } else {
                    z9 = true;
                    qVarN = G2.a.n(qVarT, dVar);
                }
                c0127p.q(false);
                if (z7) {
                    f7 = 1.0f;
                } else {
                    f7 = 0.4f;
                }
                V.q qVarF119 = androidx.compose.foundation.a.f(p3.l.p(qVarN, f7), z7, null, null, aVar, 6);
                p069s0.H hE119 = AbstractC0790n.e(V.b.f3665h, false);
                i16 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N119 = c0127p.n();
                V.q qVarD119 = V.a.d(c0127p, qVarF119);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, hE119);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N119);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i16, c0127p, i16, c0809h);
                } else {
                    p046m0.a.h(i16, c0127p, i16, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD119);
                AbstractC0078n.a(c0621f, str, androidx.compose.foundation.layout.a.t(nVar119, f6), j111111119, c0127p, (i15 & 14) | ((i15 >> 6) & 112));
                c0127p.q(true);
                f6 = f6;
                c0518u3 = c0518u2;
                z10 = z6;
                z11 = z7;
                z12 = z8;
                qVar2 = nVar119;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new D2.e() { // from class: V1.w0
                    @Override // D2.e
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iZ = C0103d.Z(i4 | 1);
                        C0621f c0621f2 = c0621f;
                        boolean z13 = z12;
                        C0.k(c0621f2, aVar, qVar2, str, z10, z11, f4, f6, c0518u3, z13, (C0127p) obj, iZ, i5);
                        return p064q2.y.f10150a;
                    }
                };
            }
        }
        i18 |= 100663296;
        c0518u2 = c0518u;
        i13 = i5 & 512;
        if (i13 != 0) {
            i18 |= 805306368;
        } else if ((i4 & 805306368) == 0) {
            if (c0127p.h(z5)) {
                i14 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
            } else {
                i14 = 268435456;
            }
            i18 |= i14;
        }
        i15 = i18;
        if ((i15 & 306783379) == 306783378) {
            V.n nVar1110 = V.n.f3688a;
            if (i19 != 0) {
                z6 = false;
            } else {
                z6 = z3;
            }
            if (i7 != 0) {
                z7 = true;
            } else {
                z7 = z4;
            }
            if (i9 != 0) {
                f6 = 20;
            }
            if (i11 != 0) {
                c0518u2 = null;
            }
            if (i13 != 0) {
                z8 = true;
            } else {
                z8 = z5;
            }
            aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
            dVar = p086x.e.f12236a;
            if (c0518u2 != null) {
                j4 = c0518u2.f7301a;
            } else if (z6) {
                j4 = aVar2.f5179h;
            } else {
                j4 = aVar2.f5173b;
            }
            long j1111111112 = j4;
            qVarT = androidx.compose.foundation.layout.a.t(nVar1110, f4);
            c0127p.V(605138313);
            if (z8) {
                V.q qVarN1111 = G2.a.n(p000a.a.z0(qVarT, 3, dVar, 24), dVar);
                if (aVar2.f5172a) {
                    long j1111111113 = C0518u.f7295d;
                    cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.13f, j1111111113)), new C0518u(C0518u.c(0.05f, j1111111113))), 0.0f, 14);
                } else {
                    long j1111111114 = C0518u.f7295d;
                    cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.92f, j1111111114)), new C0518u(C0518u.c(0.55f, j1111111114))), 0.0f, 14);
                }
                V.q qVarA1110 = androidx.compose.foundation.a.a(qVarN1111, cR);
                z9 = true;
                qVarN = p013d1.S.e(qVarA1110, 1, W1.c.e(c0127p), dVar);
            } else {
                z9 = true;
                qVarN = G2.a.n(qVarT, dVar);
            }
            c0127p.q(false);
            if (z7) {
                f7 = 1.0f;
            } else {
                f7 = 0.4f;
            }
            V.q qVarF1110 = androidx.compose.foundation.a.f(p3.l.p(qVarN, f7), z7, null, null, aVar, 6);
            p069s0.H hE1110 = AbstractC0790n.e(V.b.f3665h, false);
            i16 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N1110 = c0127p.n();
            V.q qVarD1110 = V.a.d(c0127p, qVarF1110);
            InterfaceC0812k.f11355c.getClass();
            c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, hE1110);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N1110);
            c0809h = C0811j.f11352g;
            if (c0127p.f2058O) {
                p046m0.a.h(i16, c0127p, i16, c0809h);
            } else {
                p046m0.a.h(i16, c0127p, i16, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD1110);
            AbstractC0078n.a(c0621f, str, androidx.compose.foundation.layout.a.t(nVar1110, f6), j1111111112, c0127p, (i15 & 14) | ((i15 >> 6) & 112));
            c0127p.q(true);
            f6 = f6;
            c0518u3 = c0518u2;
            z10 = z6;
            z11 = z7;
            z12 = z8;
            qVar2 = nVar1110;
        } else {
            V.n nVar1111 = V.n.f3688a;
            if (i19 != 0) {
                z6 = false;
            } else {
                z6 = z3;
            }
            if (i7 != 0) {
                z7 = true;
            } else {
                z7 = z4;
            }
            if (i9 != 0) {
                f6 = 20;
            }
            if (i11 != 0) {
                c0518u2 = null;
            }
            if (i13 != 0) {
                z8 = true;
            } else {
                z8 = z5;
            }
            aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
            dVar = p086x.e.f12236a;
            if (c0518u2 != null) {
                j4 = c0518u2.f7301a;
            } else if (z6) {
                j4 = aVar2.f5179h;
            } else {
                j4 = aVar2.f5173b;
            }
            long j1111111115 = j4;
            qVarT = androidx.compose.foundation.layout.a.t(nVar1111, f4);
            c0127p.V(605138313);
            if (z8) {
                V.q qVarN1112 = G2.a.n(p000a.a.z0(qVarT, 3, dVar, 24), dVar);
                if (aVar2.f5172a) {
                    long j1111111116 = C0518u.f7295d;
                    cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.13f, j1111111116)), new C0518u(C0518u.c(0.05f, j1111111116))), 0.0f, 14);
                } else {
                    long j1111111117 = C0518u.f7295d;
                    cR = I0.E.r(p067r2.m.u(new C0518u(C0518u.c(0.92f, j1111111117)), new C0518u(C0518u.c(0.55f, j1111111117))), 0.0f, 14);
                }
                V.q qVarA1111 = androidx.compose.foundation.a.a(qVarN1112, cR);
                z9 = true;
                qVarN = p013d1.S.e(qVarA1111, 1, W1.c.e(c0127p), dVar);
            } else {
                z9 = true;
                qVarN = G2.a.n(qVarT, dVar);
            }
            c0127p.q(false);
            if (z7) {
                f7 = 1.0f;
            } else {
                f7 = 0.4f;
            }
            V.q qVarF1111 = androidx.compose.foundation.a.f(p3.l.p(qVarN, f7), z7, null, null, aVar, 6);
            p069s0.H hE1111 = AbstractC0790n.e(V.b.f3665h, false);
            i16 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N1111 = c0127p.n();
            V.q qVarD1111 = V.a.d(c0127p, qVarF1111);
            InterfaceC0812k.f11355c.getClass();
            c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, hE1111);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N1111);
            c0809h = C0811j.f11352g;
            if (c0127p.f2058O) {
                p046m0.a.h(i16, c0127p, i16, c0809h);
            } else {
                p046m0.a.h(i16, c0127p, i16, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD1111);
            AbstractC0078n.a(c0621f, str, androidx.compose.foundation.layout.a.t(nVar1111, f6), j1111111115, c0127p, (i15 & 14) | ((i15 >> 6) & 112));
            c0127p.q(true);
            f6 = f6;
            c0518u3 = c0518u2;
            z10 = z6;
            z11 = z7;
            z12 = z8;
            qVar2 = nVar1111;
        }
        c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new D2.e() { // from class: V1.w0
                @Override // D2.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = C0103d.Z(i4 | 1);
                    C0621f c0621f2 = c0621f;
                    boolean z13 = z12;
                    C0.k(c0621f2, aVar, qVar2, str, z10, z11, f4, f6, c0518u3, z13, (C0127p) obj, iZ, i5);
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r27v0, resolved type: J.p */
    /* JADX WARN: Code duplicated, block: B:102:0x0225  */
    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0043  */
    /* JADX WARN: Code duplicated, block: B:27:0x0047  */
    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:34:0x0059  */
    /* JADX WARN: Code duplicated, block: B:36:0x005e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0062  */
    /* JADX WARN: Code duplicated, block: B:40:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:52:0x008a  */
    /* JADX WARN: Code duplicated, block: B:56:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x009d  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:70:0x00db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00df  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:82:0x010a  */
    /* JADX WARN: Code duplicated, block: B:83:0x010c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0120  */
    /* JADX WARN: Code duplicated, block: B:88:0x0131  */
    /* JADX WARN: Code duplicated, block: B:89:0x0171  */
    /* JADX WARN: Code duplicated, block: B:92:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:93:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:96:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:98:0x0202  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    public static final void l(final V.q qVar, float f4, p072t.Z z3, float f5, float f6, final R.a aVar, C0127p c0127p, final int i4, final int i5) {
        int i6;
        float f7;
        int i7;
        p072t.Z z4;
        int i8;
        int i9;
        float f8;
        int i10;
        float f9;
        p072t.Z z5;
        final float f10;
        p086x.d dVarA;
        W1.a aVar2;
        int iOrdinal;
        float f11;
        float f12;
        int iCompare;
        V.q shadowGraphicsLayerElement;
        ?? r4;
        p009c0.C c4;
        int i11;
        C0810i c0810i;
        C0809h c0809h;
        final float f13;
        final p072t.Z z6;
        final float f14;
        long jC;
        long jC2;
        float f15;
        C0133s0 c0133s0U;
        int i12;
        c0127p.X(-667436422);
        if ((i4 & 6) == 0) {
            i6 = (c0127p.g(qVar) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        int i13 = i5 & 2;
        if (i13 == 0) {
            if ((i4 & 48) == 0) {
                f7 = f4;
                i6 |= c0127p.d(f7) ? 32 : 16;
            }
            i7 = i5 & 4;
            if (i7 != 0) {
                if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                    z4 = z3;
                    if (c0127p.g(z4)) {
                        i8 = 256;
                    } else {
                        i8 = 128;
                    }
                    i6 |= i8;
                }
                i9 = i5 & 8;
                if (i9 != 0) {
                    if ((i4 & 3072) == 0) {
                        f8 = f5;
                        if (c0127p.d(f8)) {
                            i10 = 2048;
                        } else {
                            i10 = 1024;
                        }
                        i6 |= i10;
                    }
                    if ((196608 & i4) == 0) {
                        if (c0127p.i(aVar)) {
                            i12 = 131072;
                        } else {
                            i12 = androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i6 |= i12;
                    }
                    if ((66707 & i6) == 66706 || !c0127p.C()) {
                        if (i13 != 0) {
                            f9 = 28;
                        } else {
                            f9 = f7;
                        }
                        if (i7 != 0) {
                            float f16 = 20;
                            z5 = new p072t.Z(f16, f16, f16, f16);
                        } else {
                            z5 = z4;
                        }
                        if (i9 != 0) {
                            f8 = 10;
                        }
                        if ((i5 & 16) != 0) {
                            f10 = 1.0f;
                        } else {
                            f10 = f6;
                        }
                        dVarA = p086x.e.a(f9);
                        aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                        iOrdinal = ((U1.n) c0127p.l(U1.m.f3587a)).f3589b.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal == 1) {
                                f15 = 0.45f * f8;
                            } else {
                                if (iOrdinal != 2) {
                                    throw new B1.c();
                                }
                                f15 = 0;
                            }
                            f11 = f15;
                        } else {
                            f11 = f8;
                        }
                        f12 = 0;
                        iCompare = Float.compare(f11, f12);
                        shadowGraphicsLayerElement = V.n.f3688a;
                        if (iCompare > 0) {
                            long j4 = C0518u.f7293b;
                            jC = C0518u.c(0.35f, j4);
                            jC2 = C0518u.c(0.35f, j4);
                            if (Float.compare(f11, f12) <= 0) {
                                r4 = 1;
                            } else {
                                r4 = 1;
                                shadowGraphicsLayerElement = new ShadowGraphicsLayerElement(f11, dVarA, false, jC, jC2);
                            }
                        } else {
                            r4 = 1;
                        }
                        V.q qVarN = G2.a.n(qVar.c(shadowGraphicsLayerElement), dVarA);
                        if (aVar2.f5172a) {
                            c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.86f, AbstractC0514p.d(4281282613L))), new C0518u(C0518u.c(0.76f, AbstractC0514p.d(4279966495L)))), null, 0L, 9187343241974906880L, 0);
                        } else {
                            c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.86f, C0518u.f7295d)), new C0518u(C0518u.c(0.62f, AbstractC0514p.d(4294440690L)))), null, 0L, 9187343241974906880L, 0);
                        }
                        V.q qVarM = androidx.compose.foundation.layout.a.m(p013d1.S.e(androidx.compose.foundation.a.a(qVarN, c4), (float) r4, W1.c.e(c0127p), dVarA), z5);
                        int i14 = (i6 >> 6) & 7168;
                        p069s0.H hE = AbstractC0790n.e(V.b.f3661d, false);
                        i11 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
                        V.q qVarD = V.a.d(c0127p, qVarM);
                        InterfaceC0812k.f11355c.getClass();
                        c0810i = C0811j.f11347b;
                        c0127p.Z();
                        if (c0127p.f2058O) {
                            c0127p.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(C0811j.f11351f, c0127p, hE);
                        C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
                        c0809h = C0811j.f11352g;
                        if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i11))) {
                            p046m0.a.h(i11, c0127p, i11, c0809h);
                        }
                        C0103d.V(C0811j.f11349d, c0127p, qVarD);
                        aVar.b(androidx.compose.foundation.layout.b.f5765a, c0127p, Integer.valueOf(((i14 >> 6) & 112) | 6));
                        c0127p.q(r4);
                        f13 = f9;
                        z6 = z5;
                        f14 = f8;
                    } else {
                        c0127p.Q();
                        f13 = f7;
                        z6 = z4;
                        f14 = f8;
                        f10 = f6;
                    }
                    c0133s0U = c0127p.u();
                    if (c0133s0U != null) {
                        c0133s0U.f2101d = new D2.e() { // from class: V1.u0
                            @Override // D2.e
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iZ = C0103d.Z(i4 | 1);
                                R.a aVar3 = aVar;
                                C0.l(qVar, f13, z6, f14, f10, aVar3, (C0127p) obj, iZ, i5);
                                return p064q2.y.f10150a;
                            }
                        };
                    }
                }
                i6 |= 3072;
                f8 = f5;
                if ((196608 & i4) == 0) {
                    if (c0127p.i(aVar)) {
                        i12 = 131072;
                    } else {
                        i12 = androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i6 |= i12;
                }
                if ((66707 & i6) == 66706) {
                    if (i13 != 0) {
                        f9 = 28;
                    } else {
                        f9 = f7;
                    }
                    if (i7 != 0) {
                        float f17 = 20;
                        z5 = new p072t.Z(f17, f17, f17, f17);
                    } else {
                        z5 = z4;
                    }
                    if (i9 != 0) {
                        f8 = 10;
                    }
                    if ((i5 & 16) != 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = f6;
                    }
                    dVarA = p086x.e.a(f9);
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    iOrdinal = ((U1.n) c0127p.l(U1.m.f3587a)).f3589b.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal == 1) {
                            f15 = 0.45f * f8;
                        } else {
                            if (iOrdinal != 2) {
                                throw new B1.c();
                            }
                            f15 = 0;
                        }
                        f11 = f15;
                    } else {
                        f11 = f8;
                    }
                    f12 = 0;
                    iCompare = Float.compare(f11, f12);
                    shadowGraphicsLayerElement = V.n.f3688a;
                    if (iCompare > 0) {
                        long j5 = C0518u.f7293b;
                        jC = C0518u.c(0.35f, j5);
                        jC2 = C0518u.c(0.35f, j5);
                        if (Float.compare(f11, f12) <= 0) {
                            r4 = 1;
                        } else {
                            r4 = 1;
                            shadowGraphicsLayerElement = new ShadowGraphicsLayerElement(f11, dVarA, false, jC, jC2);
                        }
                    } else {
                        r4 = 1;
                    }
                    V.q qVarN2 = G2.a.n(qVar.c(shadowGraphicsLayerElement), dVarA);
                    if (aVar2.f5172a) {
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.86f, AbstractC0514p.d(4281282613L))), new C0518u(C0518u.c(0.76f, AbstractC0514p.d(4279966495L)))), null, 0L, 9187343241974906880L, 0);
                    } else {
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.86f, C0518u.f7295d)), new C0518u(C0518u.c(0.62f, AbstractC0514p.d(4294440690L)))), null, 0L, 9187343241974906880L, 0);
                    }
                    V.q qVarM2 = androidx.compose.foundation.layout.a.m(p013d1.S.e(androidx.compose.foundation.a.a(qVarN2, c4), (float) r4, W1.c.e(c0127p), dVarA), z5);
                    int i15 = (i6 >> 6) & 7168;
                    p069s0.H hE2 = AbstractC0790n.e(V.b.f3661d, false);
                    i11 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                    V.q qVarD2 = V.a.d(c0127p, qVarM2);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, hE2);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N2);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i11, c0127p, i11, c0809h);
                    } else {
                        p046m0.a.h(i11, c0127p, i11, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD2);
                    aVar.b(androidx.compose.foundation.layout.b.f5765a, c0127p, Integer.valueOf(((i15 >> 6) & 112) | 6));
                    c0127p.q(r4);
                    f13 = f9;
                    z6 = z5;
                    f14 = f8;
                } else {
                    if (i13 != 0) {
                        f9 = 28;
                    } else {
                        f9 = f7;
                    }
                    if (i7 != 0) {
                        float f18 = 20;
                        z5 = new p072t.Z(f18, f18, f18, f18);
                    } else {
                        z5 = z4;
                    }
                    if (i9 != 0) {
                        f8 = 10;
                    }
                    if ((i5 & 16) != 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = f6;
                    }
                    dVarA = p086x.e.a(f9);
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    iOrdinal = ((U1.n) c0127p.l(U1.m.f3587a)).f3589b.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal == 1) {
                            f15 = 0.45f * f8;
                        } else {
                            if (iOrdinal != 2) {
                                throw new B1.c();
                            }
                            f15 = 0;
                        }
                        f11 = f15;
                    } else {
                        f11 = f8;
                    }
                    f12 = 0;
                    iCompare = Float.compare(f11, f12);
                    shadowGraphicsLayerElement = V.n.f3688a;
                    if (iCompare > 0) {
                        long j6 = C0518u.f7293b;
                        jC = C0518u.c(0.35f, j6);
                        jC2 = C0518u.c(0.35f, j6);
                        if (Float.compare(f11, f12) <= 0) {
                            r4 = 1;
                        } else {
                            r4 = 1;
                            shadowGraphicsLayerElement = new ShadowGraphicsLayerElement(f11, dVarA, false, jC, jC2);
                        }
                    } else {
                        r4 = 1;
                    }
                    V.q qVarN3 = G2.a.n(qVar.c(shadowGraphicsLayerElement), dVarA);
                    if (aVar2.f5172a) {
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.86f, AbstractC0514p.d(4281282613L))), new C0518u(C0518u.c(0.76f, AbstractC0514p.d(4279966495L)))), null, 0L, 9187343241974906880L, 0);
                    } else {
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.86f, C0518u.f7295d)), new C0518u(C0518u.c(0.62f, AbstractC0514p.d(4294440690L)))), null, 0L, 9187343241974906880L, 0);
                    }
                    V.q qVarM3 = androidx.compose.foundation.layout.a.m(p013d1.S.e(androidx.compose.foundation.a.a(qVarN3, c4), (float) r4, W1.c.e(c0127p), dVarA), z5);
                    int i16 = (i6 >> 6) & 7168;
                    p069s0.H hE3 = AbstractC0790n.e(V.b.f3661d, false);
                    i11 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
                    V.q qVarD3 = V.a.d(c0127p, qVarM3);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, hE3);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N3);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i11, c0127p, i11, c0809h);
                    } else {
                        p046m0.a.h(i11, c0127p, i11, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD3);
                    aVar.b(androidx.compose.foundation.layout.b.f5765a, c0127p, Integer.valueOf(((i16 >> 6) & 112) | 6));
                    c0127p.q(r4);
                    f13 = f9;
                    z6 = z5;
                    f14 = f8;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new D2.e() { // from class: V1.u0
                        @Override // D2.e
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iZ = C0103d.Z(i4 | 1);
                            R.a aVar3 = aVar;
                            C0.l(qVar, f13, z6, f14, f10, aVar3, (C0127p) obj, iZ, i5);
                            return p064q2.y.f10150a;
                        }
                    };
                }
            }
            i6 |= RendererCapabilities.DECODER_SUPPORT_MASK;
            z4 = z3;
            i9 = i5 & 8;
            if (i9 != 0) {
                if ((i4 & 3072) == 0) {
                    f8 = f5;
                    if (c0127p.d(f8)) {
                        i10 = 2048;
                    } else {
                        i10 = 1024;
                    }
                    i6 |= i10;
                }
                if ((196608 & i4) == 0) {
                    if (c0127p.i(aVar)) {
                        i12 = 131072;
                    } else {
                        i12 = androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i6 |= i12;
                }
                if ((66707 & i6) == 66706) {
                    if (i13 != 0) {
                        f9 = 28;
                    } else {
                        f9 = f7;
                    }
                    if (i7 != 0) {
                        float f19 = 20;
                        z5 = new p072t.Z(f19, f19, f19, f19);
                    } else {
                        z5 = z4;
                    }
                    if (i9 != 0) {
                        f8 = 10;
                    }
                    if ((i5 & 16) != 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = f6;
                    }
                    dVarA = p086x.e.a(f9);
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    iOrdinal = ((U1.n) c0127p.l(U1.m.f3587a)).f3589b.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal == 1) {
                            f15 = 0.45f * f8;
                        } else {
                            if (iOrdinal != 2) {
                                throw new B1.c();
                            }
                            f15 = 0;
                        }
                        f11 = f15;
                    } else {
                        f11 = f8;
                    }
                    f12 = 0;
                    iCompare = Float.compare(f11, f12);
                    shadowGraphicsLayerElement = V.n.f3688a;
                    if (iCompare > 0) {
                        long j7 = C0518u.f7293b;
                        jC = C0518u.c(0.35f, j7);
                        jC2 = C0518u.c(0.35f, j7);
                        if (Float.compare(f11, f12) <= 0) {
                            r4 = 1;
                        } else {
                            r4 = 1;
                            shadowGraphicsLayerElement = new ShadowGraphicsLayerElement(f11, dVarA, false, jC, jC2);
                        }
                    } else {
                        r4 = 1;
                    }
                    V.q qVarN4 = G2.a.n(qVar.c(shadowGraphicsLayerElement), dVarA);
                    if (aVar2.f5172a) {
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.86f, AbstractC0514p.d(4281282613L))), new C0518u(C0518u.c(0.76f, AbstractC0514p.d(4279966495L)))), null, 0L, 9187343241974906880L, 0);
                    } else {
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.86f, C0518u.f7295d)), new C0518u(C0518u.c(0.62f, AbstractC0514p.d(4294440690L)))), null, 0L, 9187343241974906880L, 0);
                    }
                    V.q qVarM4 = androidx.compose.foundation.layout.a.m(p013d1.S.e(androidx.compose.foundation.a.a(qVarN4, c4), (float) r4, W1.c.e(c0127p), dVarA), z5);
                    int i17 = (i6 >> 6) & 7168;
                    p069s0.H hE4 = AbstractC0790n.e(V.b.f3661d, false);
                    i11 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N4 = c0127p.n();
                    V.q qVarD4 = V.a.d(c0127p, qVarM4);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, hE4);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N4);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i11, c0127p, i11, c0809h);
                    } else {
                        p046m0.a.h(i11, c0127p, i11, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD4);
                    aVar.b(androidx.compose.foundation.layout.b.f5765a, c0127p, Integer.valueOf(((i17 >> 6) & 112) | 6));
                    c0127p.q(r4);
                    f13 = f9;
                    z6 = z5;
                    f14 = f8;
                } else {
                    if (i13 != 0) {
                        f9 = 28;
                    } else {
                        f9 = f7;
                    }
                    if (i7 != 0) {
                        float f110 = 20;
                        z5 = new p072t.Z(f110, f110, f110, f110);
                    } else {
                        z5 = z4;
                    }
                    if (i9 != 0) {
                        f8 = 10;
                    }
                    if ((i5 & 16) != 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = f6;
                    }
                    dVarA = p086x.e.a(f9);
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    iOrdinal = ((U1.n) c0127p.l(U1.m.f3587a)).f3589b.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal == 1) {
                            f15 = 0.45f * f8;
                        } else {
                            if (iOrdinal != 2) {
                                throw new B1.c();
                            }
                            f15 = 0;
                        }
                        f11 = f15;
                    } else {
                        f11 = f8;
                    }
                    f12 = 0;
                    iCompare = Float.compare(f11, f12);
                    shadowGraphicsLayerElement = V.n.f3688a;
                    if (iCompare > 0) {
                        long j8 = C0518u.f7293b;
                        jC = C0518u.c(0.35f, j8);
                        jC2 = C0518u.c(0.35f, j8);
                        if (Float.compare(f11, f12) <= 0) {
                            r4 = 1;
                        } else {
                            r4 = 1;
                            shadowGraphicsLayerElement = new ShadowGraphicsLayerElement(f11, dVarA, false, jC, jC2);
                        }
                    } else {
                        r4 = 1;
                    }
                    V.q qVarN5 = G2.a.n(qVar.c(shadowGraphicsLayerElement), dVarA);
                    if (aVar2.f5172a) {
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.86f, AbstractC0514p.d(4281282613L))), new C0518u(C0518u.c(0.76f, AbstractC0514p.d(4279966495L)))), null, 0L, 9187343241974906880L, 0);
                    } else {
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.86f, C0518u.f7295d)), new C0518u(C0518u.c(0.62f, AbstractC0514p.d(4294440690L)))), null, 0L, 9187343241974906880L, 0);
                    }
                    V.q qVarM5 = androidx.compose.foundation.layout.a.m(p013d1.S.e(androidx.compose.foundation.a.a(qVarN5, c4), (float) r4, W1.c.e(c0127p), dVarA), z5);
                    int i18 = (i6 >> 6) & 7168;
                    p069s0.H hE5 = AbstractC0790n.e(V.b.f3661d, false);
                    i11 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N5 = c0127p.n();
                    V.q qVarD5 = V.a.d(c0127p, qVarM5);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, hE5);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N5);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i11, c0127p, i11, c0809h);
                    } else {
                        p046m0.a.h(i11, c0127p, i11, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD5);
                    aVar.b(androidx.compose.foundation.layout.b.f5765a, c0127p, Integer.valueOf(((i18 >> 6) & 112) | 6));
                    c0127p.q(r4);
                    f13 = f9;
                    z6 = z5;
                    f14 = f8;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new D2.e() { // from class: V1.u0
                        @Override // D2.e
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iZ = C0103d.Z(i4 | 1);
                            R.a aVar3 = aVar;
                            C0.l(qVar, f13, z6, f14, f10, aVar3, (C0127p) obj, iZ, i5);
                            return p064q2.y.f10150a;
                        }
                    };
                }
            }
            i6 |= 3072;
            f8 = f5;
            if ((196608 & i4) == 0) {
                if (c0127p.i(aVar)) {
                    i12 = 131072;
                } else {
                    i12 = androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i6 |= i12;
            }
            if ((66707 & i6) == 66706) {
                if (i13 != 0) {
                    f9 = 28;
                } else {
                    f9 = f7;
                }
                if (i7 != 0) {
                    float f111 = 20;
                    z5 = new p072t.Z(f111, f111, f111, f111);
                } else {
                    z5 = z4;
                }
                if (i9 != 0) {
                    f8 = 10;
                }
                if ((i5 & 16) != 0) {
                    f10 = 1.0f;
                } else {
                    f10 = f6;
                }
                dVarA = p086x.e.a(f9);
                aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                iOrdinal = ((U1.n) c0127p.l(U1.m.f3587a)).f3589b.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        f15 = 0.45f * f8;
                    } else {
                        if (iOrdinal != 2) {
                            throw new B1.c();
                        }
                        f15 = 0;
                    }
                    f11 = f15;
                } else {
                    f11 = f8;
                }
                f12 = 0;
                iCompare = Float.compare(f11, f12);
                shadowGraphicsLayerElement = V.n.f3688a;
                if (iCompare > 0) {
                    long j9 = C0518u.f7293b;
                    jC = C0518u.c(0.35f, j9);
                    jC2 = C0518u.c(0.35f, j9);
                    if (Float.compare(f11, f12) <= 0) {
                        r4 = 1;
                    } else {
                        r4 = 1;
                        shadowGraphicsLayerElement = new ShadowGraphicsLayerElement(f11, dVarA, false, jC, jC2);
                    }
                } else {
                    r4 = 1;
                }
                V.q qVarN6 = G2.a.n(qVar.c(shadowGraphicsLayerElement), dVarA);
                if (aVar2.f5172a) {
                    c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.86f, AbstractC0514p.d(4281282613L))), new C0518u(C0518u.c(0.76f, AbstractC0514p.d(4279966495L)))), null, 0L, 9187343241974906880L, 0);
                } else {
                    c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.86f, C0518u.f7295d)), new C0518u(C0518u.c(0.62f, AbstractC0514p.d(4294440690L)))), null, 0L, 9187343241974906880L, 0);
                }
                V.q qVarM6 = androidx.compose.foundation.layout.a.m(p013d1.S.e(androidx.compose.foundation.a.a(qVarN6, c4), (float) r4, W1.c.e(c0127p), dVarA), z5);
                int i19 = (i6 >> 6) & 7168;
                p069s0.H hE6 = AbstractC0790n.e(V.b.f3661d, false);
                i11 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N6 = c0127p.n();
                V.q qVarD6 = V.a.d(c0127p, qVarM6);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, hE6);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N6);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i11, c0127p, i11, c0809h);
                } else {
                    p046m0.a.h(i11, c0127p, i11, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD6);
                aVar.b(androidx.compose.foundation.layout.b.f5765a, c0127p, Integer.valueOf(((i19 >> 6) & 112) | 6));
                c0127p.q(r4);
                f13 = f9;
                z6 = z5;
                f14 = f8;
            } else {
                if (i13 != 0) {
                    f9 = 28;
                } else {
                    f9 = f7;
                }
                if (i7 != 0) {
                    float f112 = 20;
                    z5 = new p072t.Z(f112, f112, f112, f112);
                } else {
                    z5 = z4;
                }
                if (i9 != 0) {
                    f8 = 10;
                }
                if ((i5 & 16) != 0) {
                    f10 = 1.0f;
                } else {
                    f10 = f6;
                }
                dVarA = p086x.e.a(f9);
                aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                iOrdinal = ((U1.n) c0127p.l(U1.m.f3587a)).f3589b.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        f15 = 0.45f * f8;
                    } else {
                        if (iOrdinal != 2) {
                            throw new B1.c();
                        }
                        f15 = 0;
                    }
                    f11 = f15;
                } else {
                    f11 = f8;
                }
                f12 = 0;
                iCompare = Float.compare(f11, f12);
                shadowGraphicsLayerElement = V.n.f3688a;
                if (iCompare > 0) {
                    long j10 = C0518u.f7293b;
                    jC = C0518u.c(0.35f, j10);
                    jC2 = C0518u.c(0.35f, j10);
                    if (Float.compare(f11, f12) <= 0) {
                        r4 = 1;
                    } else {
                        r4 = 1;
                        shadowGraphicsLayerElement = new ShadowGraphicsLayerElement(f11, dVarA, false, jC, jC2);
                    }
                } else {
                    r4 = 1;
                }
                V.q qVarN7 = G2.a.n(qVar.c(shadowGraphicsLayerElement), dVarA);
                if (aVar2.f5172a) {
                    c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.86f, AbstractC0514p.d(4281282613L))), new C0518u(C0518u.c(0.76f, AbstractC0514p.d(4279966495L)))), null, 0L, 9187343241974906880L, 0);
                } else {
                    c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.86f, C0518u.f7295d)), new C0518u(C0518u.c(0.62f, AbstractC0514p.d(4294440690L)))), null, 0L, 9187343241974906880L, 0);
                }
                V.q qVarM7 = androidx.compose.foundation.layout.a.m(p013d1.S.e(androidx.compose.foundation.a.a(qVarN7, c4), (float) r4, W1.c.e(c0127p), dVarA), z5);
                int i110 = (i6 >> 6) & 7168;
                p069s0.H hE7 = AbstractC0790n.e(V.b.f3661d, false);
                i11 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N7 = c0127p.n();
                V.q qVarD7 = V.a.d(c0127p, qVarM7);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, hE7);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N7);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i11, c0127p, i11, c0809h);
                } else {
                    p046m0.a.h(i11, c0127p, i11, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD7);
                aVar.b(androidx.compose.foundation.layout.b.f5765a, c0127p, Integer.valueOf(((i110 >> 6) & 112) | 6));
                c0127p.q(r4);
                f13 = f9;
                z6 = z5;
                f14 = f8;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new D2.e() { // from class: V1.u0
                    @Override // D2.e
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iZ = C0103d.Z(i4 | 1);
                        R.a aVar3 = aVar;
                        C0.l(qVar, f13, z6, f14, f10, aVar3, (C0127p) obj, iZ, i5);
                        return p064q2.y.f10150a;
                    }
                };
            }
        }
        i6 |= 48;
        f7 = f4;
        i7 = i5 & 4;
        if (i7 != 0) {
            if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                z4 = z3;
                if (c0127p.g(z4)) {
                    i8 = 256;
                } else {
                    i8 = 128;
                }
                i6 |= i8;
            }
            i9 = i5 & 8;
            if (i9 != 0) {
                if ((i4 & 3072) == 0) {
                    f8 = f5;
                    if (c0127p.d(f8)) {
                        i10 = 2048;
                    } else {
                        i10 = 1024;
                    }
                    i6 |= i10;
                }
                if ((196608 & i4) == 0) {
                    if (c0127p.i(aVar)) {
                        i12 = 131072;
                    } else {
                        i12 = androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i6 |= i12;
                }
                if ((66707 & i6) == 66706) {
                    if (i13 != 0) {
                        f9 = 28;
                    } else {
                        f9 = f7;
                    }
                    if (i7 != 0) {
                        float f113 = 20;
                        z5 = new p072t.Z(f113, f113, f113, f113);
                    } else {
                        z5 = z4;
                    }
                    if (i9 != 0) {
                        f8 = 10;
                    }
                    if ((i5 & 16) != 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = f6;
                    }
                    dVarA = p086x.e.a(f9);
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    iOrdinal = ((U1.n) c0127p.l(U1.m.f3587a)).f3589b.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal == 1) {
                            f15 = 0.45f * f8;
                        } else {
                            if (iOrdinal != 2) {
                                throw new B1.c();
                            }
                            f15 = 0;
                        }
                        f11 = f15;
                    } else {
                        f11 = f8;
                    }
                    f12 = 0;
                    iCompare = Float.compare(f11, f12);
                    shadowGraphicsLayerElement = V.n.f3688a;
                    if (iCompare > 0) {
                        long j11 = C0518u.f7293b;
                        jC = C0518u.c(0.35f, j11);
                        jC2 = C0518u.c(0.35f, j11);
                        if (Float.compare(f11, f12) <= 0) {
                            r4 = 1;
                        } else {
                            r4 = 1;
                            shadowGraphicsLayerElement = new ShadowGraphicsLayerElement(f11, dVarA, false, jC, jC2);
                        }
                    } else {
                        r4 = 1;
                    }
                    V.q qVarN8 = G2.a.n(qVar.c(shadowGraphicsLayerElement), dVarA);
                    if (aVar2.f5172a) {
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.86f, AbstractC0514p.d(4281282613L))), new C0518u(C0518u.c(0.76f, AbstractC0514p.d(4279966495L)))), null, 0L, 9187343241974906880L, 0);
                    } else {
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.86f, C0518u.f7295d)), new C0518u(C0518u.c(0.62f, AbstractC0514p.d(4294440690L)))), null, 0L, 9187343241974906880L, 0);
                    }
                    V.q qVarM8 = androidx.compose.foundation.layout.a.m(p013d1.S.e(androidx.compose.foundation.a.a(qVarN8, c4), (float) r4, W1.c.e(c0127p), dVarA), z5);
                    int i111 = (i6 >> 6) & 7168;
                    p069s0.H hE8 = AbstractC0790n.e(V.b.f3661d, false);
                    i11 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N8 = c0127p.n();
                    V.q qVarD8 = V.a.d(c0127p, qVarM8);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, hE8);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N8);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i11, c0127p, i11, c0809h);
                    } else {
                        p046m0.a.h(i11, c0127p, i11, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD8);
                    aVar.b(androidx.compose.foundation.layout.b.f5765a, c0127p, Integer.valueOf(((i111 >> 6) & 112) | 6));
                    c0127p.q(r4);
                    f13 = f9;
                    z6 = z5;
                    f14 = f8;
                } else {
                    if (i13 != 0) {
                        f9 = 28;
                    } else {
                        f9 = f7;
                    }
                    if (i7 != 0) {
                        float f114 = 20;
                        z5 = new p072t.Z(f114, f114, f114, f114);
                    } else {
                        z5 = z4;
                    }
                    if (i9 != 0) {
                        f8 = 10;
                    }
                    if ((i5 & 16) != 0) {
                        f10 = 1.0f;
                    } else {
                        f10 = f6;
                    }
                    dVarA = p086x.e.a(f9);
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    iOrdinal = ((U1.n) c0127p.l(U1.m.f3587a)).f3589b.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal == 1) {
                            f15 = 0.45f * f8;
                        } else {
                            if (iOrdinal != 2) {
                                throw new B1.c();
                            }
                            f15 = 0;
                        }
                        f11 = f15;
                    } else {
                        f11 = f8;
                    }
                    f12 = 0;
                    iCompare = Float.compare(f11, f12);
                    shadowGraphicsLayerElement = V.n.f3688a;
                    if (iCompare > 0) {
                        long j12 = C0518u.f7293b;
                        jC = C0518u.c(0.35f, j12);
                        jC2 = C0518u.c(0.35f, j12);
                        if (Float.compare(f11, f12) <= 0) {
                            r4 = 1;
                        } else {
                            r4 = 1;
                            shadowGraphicsLayerElement = new ShadowGraphicsLayerElement(f11, dVarA, false, jC, jC2);
                        }
                    } else {
                        r4 = 1;
                    }
                    V.q qVarN9 = G2.a.n(qVar.c(shadowGraphicsLayerElement), dVarA);
                    if (aVar2.f5172a) {
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.86f, AbstractC0514p.d(4281282613L))), new C0518u(C0518u.c(0.76f, AbstractC0514p.d(4279966495L)))), null, 0L, 9187343241974906880L, 0);
                    } else {
                        c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.86f, C0518u.f7295d)), new C0518u(C0518u.c(0.62f, AbstractC0514p.d(4294440690L)))), null, 0L, 9187343241974906880L, 0);
                    }
                    V.q qVarM9 = androidx.compose.foundation.layout.a.m(p013d1.S.e(androidx.compose.foundation.a.a(qVarN9, c4), (float) r4, W1.c.e(c0127p), dVarA), z5);
                    int i112 = (i6 >> 6) & 7168;
                    p069s0.H hE9 = AbstractC0790n.e(V.b.f3661d, false);
                    i11 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N9 = c0127p.n();
                    V.q qVarD9 = V.a.d(c0127p, qVarM9);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, hE9);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N9);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i11, c0127p, i11, c0809h);
                    } else {
                        p046m0.a.h(i11, c0127p, i11, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD9);
                    aVar.b(androidx.compose.foundation.layout.b.f5765a, c0127p, Integer.valueOf(((i112 >> 6) & 112) | 6));
                    c0127p.q(r4);
                    f13 = f9;
                    z6 = z5;
                    f14 = f8;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new D2.e() { // from class: V1.u0
                        @Override // D2.e
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iZ = C0103d.Z(i4 | 1);
                            R.a aVar3 = aVar;
                            C0.l(qVar, f13, z6, f14, f10, aVar3, (C0127p) obj, iZ, i5);
                            return p064q2.y.f10150a;
                        }
                    };
                }
            }
            i6 |= 3072;
            f8 = f5;
            if ((196608 & i4) == 0) {
                if (c0127p.i(aVar)) {
                    i12 = 131072;
                } else {
                    i12 = androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i6 |= i12;
            }
            if ((66707 & i6) == 66706) {
                if (i13 != 0) {
                    f9 = 28;
                } else {
                    f9 = f7;
                }
                if (i7 != 0) {
                    float f115 = 20;
                    z5 = new p072t.Z(f115, f115, f115, f115);
                } else {
                    z5 = z4;
                }
                if (i9 != 0) {
                    f8 = 10;
                }
                if ((i5 & 16) != 0) {
                    f10 = 1.0f;
                } else {
                    f10 = f6;
                }
                dVarA = p086x.e.a(f9);
                aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                iOrdinal = ((U1.n) c0127p.l(U1.m.f3587a)).f3589b.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        f15 = 0.45f * f8;
                    } else {
                        if (iOrdinal != 2) {
                            throw new B1.c();
                        }
                        f15 = 0;
                    }
                    f11 = f15;
                } else {
                    f11 = f8;
                }
                f12 = 0;
                iCompare = Float.compare(f11, f12);
                shadowGraphicsLayerElement = V.n.f3688a;
                if (iCompare > 0) {
                    long j13 = C0518u.f7293b;
                    jC = C0518u.c(0.35f, j13);
                    jC2 = C0518u.c(0.35f, j13);
                    if (Float.compare(f11, f12) <= 0) {
                        r4 = 1;
                    } else {
                        r4 = 1;
                        shadowGraphicsLayerElement = new ShadowGraphicsLayerElement(f11, dVarA, false, jC, jC2);
                    }
                } else {
                    r4 = 1;
                }
                V.q qVarN10 = G2.a.n(qVar.c(shadowGraphicsLayerElement), dVarA);
                if (aVar2.f5172a) {
                    c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.86f, AbstractC0514p.d(4281282613L))), new C0518u(C0518u.c(0.76f, AbstractC0514p.d(4279966495L)))), null, 0L, 9187343241974906880L, 0);
                } else {
                    c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.86f, C0518u.f7295d)), new C0518u(C0518u.c(0.62f, AbstractC0514p.d(4294440690L)))), null, 0L, 9187343241974906880L, 0);
                }
                V.q qVarM10 = androidx.compose.foundation.layout.a.m(p013d1.S.e(androidx.compose.foundation.a.a(qVarN10, c4), (float) r4, W1.c.e(c0127p), dVarA), z5);
                int i113 = (i6 >> 6) & 7168;
                p069s0.H hE10 = AbstractC0790n.e(V.b.f3661d, false);
                i11 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N10 = c0127p.n();
                V.q qVarD10 = V.a.d(c0127p, qVarM10);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, hE10);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N10);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i11, c0127p, i11, c0809h);
                } else {
                    p046m0.a.h(i11, c0127p, i11, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD10);
                aVar.b(androidx.compose.foundation.layout.b.f5765a, c0127p, Integer.valueOf(((i113 >> 6) & 112) | 6));
                c0127p.q(r4);
                f13 = f9;
                z6 = z5;
                f14 = f8;
            } else {
                if (i13 != 0) {
                    f9 = 28;
                } else {
                    f9 = f7;
                }
                if (i7 != 0) {
                    float f116 = 20;
                    z5 = new p072t.Z(f116, f116, f116, f116);
                } else {
                    z5 = z4;
                }
                if (i9 != 0) {
                    f8 = 10;
                }
                if ((i5 & 16) != 0) {
                    f10 = 1.0f;
                } else {
                    f10 = f6;
                }
                dVarA = p086x.e.a(f9);
                aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                iOrdinal = ((U1.n) c0127p.l(U1.m.f3587a)).f3589b.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        f15 = 0.45f * f8;
                    } else {
                        if (iOrdinal != 2) {
                            throw new B1.c();
                        }
                        f15 = 0;
                    }
                    f11 = f15;
                } else {
                    f11 = f8;
                }
                f12 = 0;
                iCompare = Float.compare(f11, f12);
                shadowGraphicsLayerElement = V.n.f3688a;
                if (iCompare > 0) {
                    long j14 = C0518u.f7293b;
                    jC = C0518u.c(0.35f, j14);
                    jC2 = C0518u.c(0.35f, j14);
                    if (Float.compare(f11, f12) <= 0) {
                        r4 = 1;
                    } else {
                        r4 = 1;
                        shadowGraphicsLayerElement = new ShadowGraphicsLayerElement(f11, dVarA, false, jC, jC2);
                    }
                } else {
                    r4 = 1;
                }
                V.q qVarN11 = G2.a.n(qVar.c(shadowGraphicsLayerElement), dVarA);
                if (aVar2.f5172a) {
                    c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.86f, AbstractC0514p.d(4281282613L))), new C0518u(C0518u.c(0.76f, AbstractC0514p.d(4279966495L)))), null, 0L, 9187343241974906880L, 0);
                } else {
                    c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.86f, C0518u.f7295d)), new C0518u(C0518u.c(0.62f, AbstractC0514p.d(4294440690L)))), null, 0L, 9187343241974906880L, 0);
                }
                V.q qVarM11 = androidx.compose.foundation.layout.a.m(p013d1.S.e(androidx.compose.foundation.a.a(qVarN11, c4), (float) r4, W1.c.e(c0127p), dVarA), z5);
                int i114 = (i6 >> 6) & 7168;
                p069s0.H hE11 = AbstractC0790n.e(V.b.f3661d, false);
                i11 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N11 = c0127p.n();
                V.q qVarD11 = V.a.d(c0127p, qVarM11);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, hE11);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N11);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i11, c0127p, i11, c0809h);
                } else {
                    p046m0.a.h(i11, c0127p, i11, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD11);
                aVar.b(androidx.compose.foundation.layout.b.f5765a, c0127p, Integer.valueOf(((i114 >> 6) & 112) | 6));
                c0127p.q(r4);
                f13 = f9;
                z6 = z5;
                f14 = f8;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new D2.e() { // from class: V1.u0
                    @Override // D2.e
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iZ = C0103d.Z(i4 | 1);
                        R.a aVar3 = aVar;
                        C0.l(qVar, f13, z6, f14, f10, aVar3, (C0127p) obj, iZ, i5);
                        return p064q2.y.f10150a;
                    }
                };
            }
        }
        i6 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        z4 = z3;
        i9 = i5 & 8;
        if (i9 != 0) {
            if ((i4 & 3072) == 0) {
                f8 = f5;
                if (c0127p.d(f8)) {
                    i10 = 2048;
                } else {
                    i10 = 1024;
                }
                i6 |= i10;
            }
            if ((196608 & i4) == 0) {
                if (c0127p.i(aVar)) {
                    i12 = 131072;
                } else {
                    i12 = androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i6 |= i12;
            }
            if ((66707 & i6) == 66706) {
                if (i13 != 0) {
                    f9 = 28;
                } else {
                    f9 = f7;
                }
                if (i7 != 0) {
                    float f117 = 20;
                    z5 = new p072t.Z(f117, f117, f117, f117);
                } else {
                    z5 = z4;
                }
                if (i9 != 0) {
                    f8 = 10;
                }
                if ((i5 & 16) != 0) {
                    f10 = 1.0f;
                } else {
                    f10 = f6;
                }
                dVarA = p086x.e.a(f9);
                aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                iOrdinal = ((U1.n) c0127p.l(U1.m.f3587a)).f3589b.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        f15 = 0.45f * f8;
                    } else {
                        if (iOrdinal != 2) {
                            throw new B1.c();
                        }
                        f15 = 0;
                    }
                    f11 = f15;
                } else {
                    f11 = f8;
                }
                f12 = 0;
                iCompare = Float.compare(f11, f12);
                shadowGraphicsLayerElement = V.n.f3688a;
                if (iCompare > 0) {
                    long j15 = C0518u.f7293b;
                    jC = C0518u.c(0.35f, j15);
                    jC2 = C0518u.c(0.35f, j15);
                    if (Float.compare(f11, f12) <= 0) {
                        r4 = 1;
                    } else {
                        r4 = 1;
                        shadowGraphicsLayerElement = new ShadowGraphicsLayerElement(f11, dVarA, false, jC, jC2);
                    }
                } else {
                    r4 = 1;
                }
                V.q qVarN12 = G2.a.n(qVar.c(shadowGraphicsLayerElement), dVarA);
                if (aVar2.f5172a) {
                    c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.86f, AbstractC0514p.d(4281282613L))), new C0518u(C0518u.c(0.76f, AbstractC0514p.d(4279966495L)))), null, 0L, 9187343241974906880L, 0);
                } else {
                    c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.86f, C0518u.f7295d)), new C0518u(C0518u.c(0.62f, AbstractC0514p.d(4294440690L)))), null, 0L, 9187343241974906880L, 0);
                }
                V.q qVarM12 = androidx.compose.foundation.layout.a.m(p013d1.S.e(androidx.compose.foundation.a.a(qVarN12, c4), (float) r4, W1.c.e(c0127p), dVarA), z5);
                int i115 = (i6 >> 6) & 7168;
                p069s0.H hE12 = AbstractC0790n.e(V.b.f3661d, false);
                i11 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N12 = c0127p.n();
                V.q qVarD12 = V.a.d(c0127p, qVarM12);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, hE12);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N12);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i11, c0127p, i11, c0809h);
                } else {
                    p046m0.a.h(i11, c0127p, i11, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD12);
                aVar.b(androidx.compose.foundation.layout.b.f5765a, c0127p, Integer.valueOf(((i115 >> 6) & 112) | 6));
                c0127p.q(r4);
                f13 = f9;
                z6 = z5;
                f14 = f8;
            } else {
                if (i13 != 0) {
                    f9 = 28;
                } else {
                    f9 = f7;
                }
                if (i7 != 0) {
                    float f118 = 20;
                    z5 = new p072t.Z(f118, f118, f118, f118);
                } else {
                    z5 = z4;
                }
                if (i9 != 0) {
                    f8 = 10;
                }
                if ((i5 & 16) != 0) {
                    f10 = 1.0f;
                } else {
                    f10 = f6;
                }
                dVarA = p086x.e.a(f9);
                aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                iOrdinal = ((U1.n) c0127p.l(U1.m.f3587a)).f3589b.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        f15 = 0.45f * f8;
                    } else {
                        if (iOrdinal != 2) {
                            throw new B1.c();
                        }
                        f15 = 0;
                    }
                    f11 = f15;
                } else {
                    f11 = f8;
                }
                f12 = 0;
                iCompare = Float.compare(f11, f12);
                shadowGraphicsLayerElement = V.n.f3688a;
                if (iCompare > 0) {
                    long j16 = C0518u.f7293b;
                    jC = C0518u.c(0.35f, j16);
                    jC2 = C0518u.c(0.35f, j16);
                    if (Float.compare(f11, f12) <= 0) {
                        r4 = 1;
                    } else {
                        r4 = 1;
                        shadowGraphicsLayerElement = new ShadowGraphicsLayerElement(f11, dVarA, false, jC, jC2);
                    }
                } else {
                    r4 = 1;
                }
                V.q qVarN13 = G2.a.n(qVar.c(shadowGraphicsLayerElement), dVarA);
                if (aVar2.f5172a) {
                    c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.86f, AbstractC0514p.d(4281282613L))), new C0518u(C0518u.c(0.76f, AbstractC0514p.d(4279966495L)))), null, 0L, 9187343241974906880L, 0);
                } else {
                    c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.86f, C0518u.f7295d)), new C0518u(C0518u.c(0.62f, AbstractC0514p.d(4294440690L)))), null, 0L, 9187343241974906880L, 0);
                }
                V.q qVarM13 = androidx.compose.foundation.layout.a.m(p013d1.S.e(androidx.compose.foundation.a.a(qVarN13, c4), (float) r4, W1.c.e(c0127p), dVarA), z5);
                int i116 = (i6 >> 6) & 7168;
                p069s0.H hE13 = AbstractC0790n.e(V.b.f3661d, false);
                i11 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N13 = c0127p.n();
                V.q qVarD13 = V.a.d(c0127p, qVarM13);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, hE13);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N13);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i11, c0127p, i11, c0809h);
                } else {
                    p046m0.a.h(i11, c0127p, i11, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD13);
                aVar.b(androidx.compose.foundation.layout.b.f5765a, c0127p, Integer.valueOf(((i116 >> 6) & 112) | 6));
                c0127p.q(r4);
                f13 = f9;
                z6 = z5;
                f14 = f8;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new D2.e() { // from class: V1.u0
                    @Override // D2.e
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iZ = C0103d.Z(i4 | 1);
                        R.a aVar3 = aVar;
                        C0.l(qVar, f13, z6, f14, f10, aVar3, (C0127p) obj, iZ, i5);
                        return p064q2.y.f10150a;
                    }
                };
            }
        }
        i6 |= 3072;
        f8 = f5;
        if ((196608 & i4) == 0) {
            if (c0127p.i(aVar)) {
                i12 = 131072;
            } else {
                i12 = androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            i6 |= i12;
        }
        if ((66707 & i6) == 66706) {
            if (i13 != 0) {
                f9 = 28;
            } else {
                f9 = f7;
            }
            if (i7 != 0) {
                float f119 = 20;
                z5 = new p072t.Z(f119, f119, f119, f119);
            } else {
                z5 = z4;
            }
            if (i9 != 0) {
                f8 = 10;
            }
            if ((i5 & 16) != 0) {
                f10 = 1.0f;
            } else {
                f10 = f6;
            }
            dVarA = p086x.e.a(f9);
            aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
            iOrdinal = ((U1.n) c0127p.l(U1.m.f3587a)).f3589b.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    f15 = 0.45f * f8;
                } else {
                    if (iOrdinal != 2) {
                        throw new B1.c();
                    }
                    f15 = 0;
                }
                f11 = f15;
            } else {
                f11 = f8;
            }
            f12 = 0;
            iCompare = Float.compare(f11, f12);
            shadowGraphicsLayerElement = V.n.f3688a;
            if (iCompare > 0) {
                long j17 = C0518u.f7293b;
                jC = C0518u.c(0.35f, j17);
                jC2 = C0518u.c(0.35f, j17);
                if (Float.compare(f11, f12) <= 0) {
                    r4 = 1;
                } else {
                    r4 = 1;
                    shadowGraphicsLayerElement = new ShadowGraphicsLayerElement(f11, dVarA, false, jC, jC2);
                }
            } else {
                r4 = 1;
            }
            V.q qVarN14 = G2.a.n(qVar.c(shadowGraphicsLayerElement), dVarA);
            if (aVar2.f5172a) {
                c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.86f, AbstractC0514p.d(4281282613L))), new C0518u(C0518u.c(0.76f, AbstractC0514p.d(4279966495L)))), null, 0L, 9187343241974906880L, 0);
            } else {
                c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.86f, C0518u.f7295d)), new C0518u(C0518u.c(0.62f, AbstractC0514p.d(4294440690L)))), null, 0L, 9187343241974906880L, 0);
            }
            V.q qVarM14 = androidx.compose.foundation.layout.a.m(p013d1.S.e(androidx.compose.foundation.a.a(qVarN14, c4), (float) r4, W1.c.e(c0127p), dVarA), z5);
            int i117 = (i6 >> 6) & 7168;
            p069s0.H hE14 = AbstractC0790n.e(V.b.f3661d, false);
            i11 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N14 = c0127p.n();
            V.q qVarD14 = V.a.d(c0127p, qVarM14);
            InterfaceC0812k.f11355c.getClass();
            c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, hE14);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N14);
            c0809h = C0811j.f11352g;
            if (c0127p.f2058O) {
                p046m0.a.h(i11, c0127p, i11, c0809h);
            } else {
                p046m0.a.h(i11, c0127p, i11, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD14);
            aVar.b(androidx.compose.foundation.layout.b.f5765a, c0127p, Integer.valueOf(((i117 >> 6) & 112) | 6));
            c0127p.q(r4);
            f13 = f9;
            z6 = z5;
            f14 = f8;
        } else {
            if (i13 != 0) {
                f9 = 28;
            } else {
                f9 = f7;
            }
            if (i7 != 0) {
                float f1110 = 20;
                z5 = new p072t.Z(f1110, f1110, f1110, f1110);
            } else {
                z5 = z4;
            }
            if (i9 != 0) {
                f8 = 10;
            }
            if ((i5 & 16) != 0) {
                f10 = 1.0f;
            } else {
                f10 = f6;
            }
            dVarA = p086x.e.a(f9);
            aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
            iOrdinal = ((U1.n) c0127p.l(U1.m.f3587a)).f3589b.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    f15 = 0.45f * f8;
                } else {
                    if (iOrdinal != 2) {
                        throw new B1.c();
                    }
                    f15 = 0;
                }
                f11 = f15;
            } else {
                f11 = f8;
            }
            f12 = 0;
            iCompare = Float.compare(f11, f12);
            shadowGraphicsLayerElement = V.n.f3688a;
            if (iCompare > 0) {
                long j18 = C0518u.f7293b;
                jC = C0518u.c(0.35f, j18);
                jC2 = C0518u.c(0.35f, j18);
                if (Float.compare(f11, f12) <= 0) {
                    r4 = 1;
                } else {
                    r4 = 1;
                    shadowGraphicsLayerElement = new ShadowGraphicsLayerElement(f11, dVarA, false, jC, jC2);
                }
            } else {
                r4 = 1;
            }
            V.q qVarN15 = G2.a.n(qVar.c(shadowGraphicsLayerElement), dVarA);
            if (aVar2.f5172a) {
                c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.86f, AbstractC0514p.d(4281282613L))), new C0518u(C0518u.c(0.76f, AbstractC0514p.d(4279966495L)))), null, 0L, 9187343241974906880L, 0);
            } else {
                c4 = new p009c0.C(p067r2.m.u(new C0518u(C0518u.c(0.86f, C0518u.f7295d)), new C0518u(C0518u.c(0.62f, AbstractC0514p.d(4294440690L)))), null, 0L, 9187343241974906880L, 0);
            }
            V.q qVarM15 = androidx.compose.foundation.layout.a.m(p013d1.S.e(androidx.compose.foundation.a.a(qVarN15, c4), (float) r4, W1.c.e(c0127p), dVarA), z5);
            int i118 = (i6 >> 6) & 7168;
            p069s0.H hE15 = AbstractC0790n.e(V.b.f3661d, false);
            i11 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N15 = c0127p.n();
            V.q qVarD15 = V.a.d(c0127p, qVarM15);
            InterfaceC0812k.f11355c.getClass();
            c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, hE15);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N15);
            c0809h = C0811j.f11352g;
            if (c0127p.f2058O) {
                p046m0.a.h(i11, c0127p, i11, c0809h);
            } else {
                p046m0.a.h(i11, c0127p, i11, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD15);
            aVar.b(androidx.compose.foundation.layout.b.f5765a, c0127p, Integer.valueOf(((i118 >> 6) & 112) | 6));
            c0127p.q(r4);
            f13 = f9;
            z6 = z5;
            f14 = f8;
        }
        c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new D2.e() { // from class: V1.u0
                @Override // D2.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = C0103d.Z(i4 | 1);
                    R.a aVar3 = aVar;
                    C0.l(qVar, f13, z6, f14, f10, aVar3, (C0127p) obj, iZ, i5);
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r9v3 ??, still in use, count: 1, list:
          (r9v3 ?? I:java.lang.Object) from 0x0261: INVOKE (r37v0 ?? I:J.p), (r9v3 ?? I:java.lang.Object) VIRTUAL call: J.p.f0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public static final void m(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r9v3 ??, still in use, count: 1, list:
          (r9v3 ?? I:java.lang.Object) from 0x0261: INVOKE (r37v0 ?? I:J.p), (r9v3 ?? I:java.lang.Object) VIRTUAL call: J.p.f0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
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

    public static final void n(boolean z3, D2.c cVar, V.q qVar, C0127p c0127p, int i4) {
        int i5;
        V.q qVar2;
        long j4;
        float f4;
        long jC;
        E2.l.e("onCheckedChange", cVar);
        c0127p.X(-859352356);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.h(z3) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.i(cVar) ? 32 : 16;
        }
        int i6 = i5 | RendererCapabilities.DECODER_SUPPORT_MASK;
        if ((i6 & 147) == 146 && c0127p.C()) {
            c0127p.Q();
            qVar2 = qVar;
        } else {
            qVar2 = V.n.f3688a;
            W1.a aVar = (W1.a) c0127p.l(W1.c.f5208c);
            if (z3) {
                jC = aVar.f5179h;
            } else {
                if (aVar.f5172a) {
                    j4 = C0518u.f7295d;
                    f4 = 0.16f;
                } else {
                    j4 = C0518u.f7293b;
                    f4 = 0.12f;
                }
                jC = C0518u.c(f4, j4);
            }
            J.X0 x0A = p049n.B.a(jC, null, "toggle", c0127p, 10);
            V.q qVarJ = androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.a.x(qVar2, 48), 28);
            p086x.d dVar = p086x.e.f12236a;
            V.q qVarN = G2.a.n(qVarJ, dVar);
            long j5 = ((C0518u) x0A.getValue()).f7301a;
            I0.E e4 = AbstractC0514p.f7286a;
            V.q qVarB = androidx.compose.foundation.a.b(qVarN, j5, e4);
            float f5 = 1;
            c0127p.V(-1224366836);
            AbstractC0514p s3 = z3 ? new p009c0.S(C0518u.c(0.22f, C0518u.f7295d)) : W1.c.e(c0127p);
            c0127p.q(false);
            V.q qVarE = p013d1.S.e(qVarB, f5, s3, dVar);
            c0127p.V(-1224361917);
            Object objL = c0127p.L();
            J.W w3 = C0119l.f2024a;
            if (objL == w3) {
                objL = new p068s.i();
                c0127p.f0(objL);
            }
            p068s.i iVar = (p068s.i) objL;
            c0127p.q(false);
            c0127p.V(-1224359047);
            boolean z4 = ((i6 & 112) == 32) | ((i6 & 14) == 4);
            Object objL2 = c0127p.L();
            if (z4 || objL2 == w3) {
                objL2 = new C0248i0(cVar, z3, 0);
                c0127p.f0(objL2);
            }
            c0127p.q(false);
            V.q qVarN2 = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.a.e(qVarE, iVar, null, false, (D2.a) objL2, 28), 3);
            p069s0.H hE = AbstractC0790n.e(z3 ? V.b.f3666i : V.b.f3664g, false);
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
            C0103d.V(C0811j.f11351f, c0127p, hE);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
            C0809h c0809h = C0811j.f11352g;
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i7))) {
                p046m0.a.h(i7, c0127p, i7, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD);
            AbstractC0790n.a(androidx.compose.foundation.a.b(G2.a.n(p000a.a.z0(androidx.compose.foundation.layout.a.t(qVar2, 22), 2, dVar, 24), dVar), C0518u.f7295d, e4), c0127p, 0);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0253j0(z3, cVar, qVar2, i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0050  */
    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    /* JADX WARN: Code duplicated, block: B:35:0x0062 A[PHI: r2
      0x0062: PHI (r2v13 long) = (r2v2 long), (r14v0 long A[IMMUTABLE_TYPE, METHOD_ARGUMENT]) binds: [B:39:0x007c, B:34:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    /* JADX WARN: Code duplicated, block: B:40:0x007e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0099  */
    /* JADX WARN: Code duplicated, block: B:47:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:53:0x011b  */
    /* JADX WARN: Code duplicated, block: B:55:0x011f  */
    /* JADX WARN: Code duplicated, block: B:60:0x013f  */
    /* JADX WARN: Code duplicated, block: B:62:? A[RETURN, SYNTHETIC] */
    public static final void o(long j4, float f4, C0127p c0127p, final int i4, final int i5) {
        int i6;
        float f5;
        float f6;
        long j5;
        boolean z3;
        I0.E e4;
        V.n nVar;
        p053o.E eD;
        boolean zG;
        Object objL;
        final long j6;
        final float f7;
        C0133s0 c0133s0U;
        c0127p.X(1172693686);
        if ((i4 & 6) == 0) {
            i6 = i4 | (((i5 & 1) == 0 && c0127p.f(j4)) ? 4 : 2);
        } else {
            i6 = i4;
        }
        int i7 = i5 & 2;
        if (i7 == 0) {
            if ((i4 & 48) == 0) {
                f5 = f4;
                i6 |= c0127p.d(f5) ? 32 : 16;
            }
            if ((i6 & 19) == 18 || !c0127p.C()) {
                c0127p.S();
                if ((i4 & 1) != 0 || c0127p.A()) {
                    if ((i5 & 1) != 0) {
                        c0127p.V(1411715622);
                        W1.a aVar = (W1.a) c0127p.l(W1.c.f5208c);
                        c0127p.q(false);
                        j4 = aVar.f5182k;
                    }
                    if (i7 != 0) {
                        f6 = 7;
                        j5 = j4;
                    }
                    c0127p.r();
                    c0127p.V(1535767558);
                    if (((U1.n) c0127p.l(U1.m.f3587a)).f3589b != U1.o.BATTERY || ((Boolean) c0127p.l(f3756a)).booleanValue()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    c0127p.q(false);
                    e4 = AbstractC0514p.f7286a;
                    nVar = V.n.f3688a;
                    if (z3) {
                        c0127p.V(364248377);
                        AbstractC0790n.a(androidx.compose.foundation.a.b(G2.a.n(androidx.compose.foundation.layout.a.t(nVar, f6), p086x.e.f12236a), C0518u.c(0.85f, j5), e4), c0127p, 0);
                        c0127p.q(false);
                    } else {
                        c0127p.V(364363511);
                        eD = AbstractC0644e.d(AbstractC0644e.k("pulse", c0127p), 0.35f, 1.0f, AbstractC0644e.j(AbstractC0644e.m(1100, 0, null, 6), 2), TtmlNode.TEXT_EMPHASIS_MARK_DOT, c0127p, 29112);
                        V.q qVarB = androidx.compose.foundation.a.b(G2.a.n(androidx.compose.foundation.layout.a.t(nVar, f6), p086x.e.f12236a), j5, e4);
                        c0127p.V(1535789829);
                        zG = c0127p.g(eD);
                        objL = c0127p.L();
                        if (zG || objL == C0119l.f2024a) {
                            objL = new I1.b(2, eD);
                            c0127p.f0(objL);
                        }
                        c0127p.q(false);
                        AbstractC0790n.a(androidx.compose.ui.graphics.a.a(qVarB, (D2.c) objL), c0127p, 0);
                        c0127p.q(false);
                    }
                    j6 = j5;
                    f7 = f6;
                } else {
                    c0127p.Q();
                }
                j5 = j4;
                f6 = f5;
                c0127p.r();
                c0127p.V(1535767558);
                if (((U1.n) c0127p.l(U1.m.f3587a)).f3589b != U1.o.BATTERY) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                c0127p.q(false);
                e4 = AbstractC0514p.f7286a;
                nVar = V.n.f3688a;
                if (z3) {
                    c0127p.V(364248377);
                    AbstractC0790n.a(androidx.compose.foundation.a.b(G2.a.n(androidx.compose.foundation.layout.a.t(nVar, f6), p086x.e.f12236a), C0518u.c(0.85f, j5), e4), c0127p, 0);
                    c0127p.q(false);
                } else {
                    c0127p.V(364363511);
                    eD = AbstractC0644e.d(AbstractC0644e.k("pulse", c0127p), 0.35f, 1.0f, AbstractC0644e.j(AbstractC0644e.m(1100, 0, null, 6), 2), TtmlNode.TEXT_EMPHASIS_MARK_DOT, c0127p, 29112);
                    V.q qVarB2 = androidx.compose.foundation.a.b(G2.a.n(androidx.compose.foundation.layout.a.t(nVar, f6), p086x.e.f12236a), j5, e4);
                    c0127p.V(1535789829);
                    zG = c0127p.g(eD);
                    objL = c0127p.L();
                    if (zG) {
                        objL = new I1.b(2, eD);
                        c0127p.f0(objL);
                    } else {
                        objL = new I1.b(2, eD);
                        c0127p.f0(objL);
                    }
                    c0127p.q(false);
                    AbstractC0790n.a(androidx.compose.ui.graphics.a.a(qVarB2, (D2.c) objL), c0127p, 0);
                    c0127p.q(false);
                }
                j6 = j5;
                f7 = f6;
            } else {
                c0127p.Q();
                j6 = j4;
                f7 = f5;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new D2.e() { // from class: V1.t0
                    @Override // D2.e
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iZ = C0103d.Z(i4 | 1);
                        float f8 = f7;
                        C0.o(j6, f8, (C0127p) obj, iZ, i5);
                        return p064q2.y.f10150a;
                    }
                };
            }
        }
        i6 |= 48;
        f5 = f4;
        if ((i6 & 19) == 18) {
            c0127p.S();
            if ((i4 & 1) != 0) {
                if ((i5 & 1) != 0) {
                    c0127p.V(1411715622);
                    W1.a aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    c0127p.q(false);
                    j4 = aVar2.f5182k;
                }
                if (i7 != 0) {
                    f6 = 7;
                    j5 = j4;
                } else {
                    j5 = j4;
                    f6 = f5;
                }
            } else {
                if ((i5 & 1) != 0) {
                    c0127p.V(1411715622);
                    W1.a aVar3 = (W1.a) c0127p.l(W1.c.f5208c);
                    c0127p.q(false);
                    j4 = aVar3.f5182k;
                }
                if (i7 != 0) {
                    f6 = 7;
                    j5 = j4;
                } else {
                    j5 = j4;
                    f6 = f5;
                }
            }
            c0127p.r();
            c0127p.V(1535767558);
            if (((U1.n) c0127p.l(U1.m.f3587a)).f3589b != U1.o.BATTERY) {
                z3 = true;
            } else {
                z3 = true;
            }
            c0127p.q(false);
            e4 = AbstractC0514p.f7286a;
            nVar = V.n.f3688a;
            if (z3) {
                c0127p.V(364248377);
                AbstractC0790n.a(androidx.compose.foundation.a.b(G2.a.n(androidx.compose.foundation.layout.a.t(nVar, f6), p086x.e.f12236a), C0518u.c(0.85f, j5), e4), c0127p, 0);
                c0127p.q(false);
            } else {
                c0127p.V(364363511);
                eD = AbstractC0644e.d(AbstractC0644e.k("pulse", c0127p), 0.35f, 1.0f, AbstractC0644e.j(AbstractC0644e.m(1100, 0, null, 6), 2), TtmlNode.TEXT_EMPHASIS_MARK_DOT, c0127p, 29112);
                V.q qVarB3 = androidx.compose.foundation.a.b(G2.a.n(androidx.compose.foundation.layout.a.t(nVar, f6), p086x.e.f12236a), j5, e4);
                c0127p.V(1535789829);
                zG = c0127p.g(eD);
                objL = c0127p.L();
                if (zG) {
                    objL = new I1.b(2, eD);
                    c0127p.f0(objL);
                } else {
                    objL = new I1.b(2, eD);
                    c0127p.f0(objL);
                }
                c0127p.q(false);
                AbstractC0790n.a(androidx.compose.ui.graphics.a.a(qVarB3, (D2.c) objL), c0127p, 0);
                c0127p.q(false);
            }
            j6 = j5;
            f7 = f6;
        } else {
            c0127p.S();
            if ((i4 & 1) != 0) {
                if ((i5 & 1) != 0) {
                    c0127p.V(1411715622);
                    W1.a aVar4 = (W1.a) c0127p.l(W1.c.f5208c);
                    c0127p.q(false);
                    j4 = aVar4.f5182k;
                }
                if (i7 != 0) {
                    f6 = 7;
                    j5 = j4;
                } else {
                    j5 = j4;
                    f6 = f5;
                }
            } else {
                if ((i5 & 1) != 0) {
                    c0127p.V(1411715622);
                    W1.a aVar5 = (W1.a) c0127p.l(W1.c.f5208c);
                    c0127p.q(false);
                    j4 = aVar5.f5182k;
                }
                if (i7 != 0) {
                    f6 = 7;
                    j5 = j4;
                } else {
                    j5 = j4;
                    f6 = f5;
                }
            }
            c0127p.r();
            c0127p.V(1535767558);
            if (((U1.n) c0127p.l(U1.m.f3587a)).f3589b != U1.o.BATTERY) {
                z3 = true;
            } else {
                z3 = true;
            }
            c0127p.q(false);
            e4 = AbstractC0514p.f7286a;
            nVar = V.n.f3688a;
            if (z3) {
                c0127p.V(364248377);
                AbstractC0790n.a(androidx.compose.foundation.a.b(G2.a.n(androidx.compose.foundation.layout.a.t(nVar, f6), p086x.e.f12236a), C0518u.c(0.85f, j5), e4), c0127p, 0);
                c0127p.q(false);
            } else {
                c0127p.V(364363511);
                eD = AbstractC0644e.d(AbstractC0644e.k("pulse", c0127p), 0.35f, 1.0f, AbstractC0644e.j(AbstractC0644e.m(1100, 0, null, 6), 2), TtmlNode.TEXT_EMPHASIS_MARK_DOT, c0127p, 29112);
                V.q qVarB4 = androidx.compose.foundation.a.b(G2.a.n(androidx.compose.foundation.layout.a.t(nVar, f6), p086x.e.f12236a), j5, e4);
                c0127p.V(1535789829);
                zG = c0127p.g(eD);
                objL = c0127p.L();
                if (zG) {
                    objL = new I1.b(2, eD);
                    c0127p.f0(objL);
                } else {
                    objL = new I1.b(2, eD);
                    c0127p.f0(objL);
                }
                c0127p.q(false);
                AbstractC0790n.a(androidx.compose.ui.graphics.a.a(qVarB4, (D2.c) objL), c0127p, 0);
                c0127p.q(false);
            }
            j6 = j5;
            f7 = f6;
        }
        c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new D2.e() { // from class: V1.t0
                @Override // D2.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = C0103d.Z(i4 | 1);
                    float f8 = f7;
                    C0.o(j6, f8, (C0127p) obj, iZ, i5);
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    public static final void p(int i4, int i5, C0127p c0127p, V.q qVar) {
        int i6;
        V.q qVar2;
        int i7;
        int i8;
        V.q qVar3;
        int i9;
        c0127p.X(1913208272);
        if ((i5 & 6) == 0) {
            i6 = (c0127p.g("Play any song from Home or Search and AR MUSIC builds a random, artist-diverse radio queue in the same mood — then keeps adding more songs as the queue runs down. No demo tracks, only music you choose.") ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        int i10 = i6 | 48;
        if ((i5 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i10 = i6 | 176;
        }
        if ((i10 & 147) == 146 && c0127p.C()) {
            c0127p.Q();
            i9 = i4;
            qVar3 = qVar;
        } else {
            c0127p.S();
            if ((i5 & 1) == 0 || c0127p.A()) {
                qVar2 = V.n.f3688a;
                i7 = i10 & (-897);
                i8 = 5;
            } else {
                c0127p.Q();
                i7 = i10 & (-897);
                i8 = i4;
                qVar2 = qVar;
            }
            c0127p.r();
            G.M.b("Play any song from Home or Search and AR MUSIC builds a random, artist-diverse radio queue in the same mood — then keeps adding more songs as the queue runs down. No demo tracks, only music you choose.", qVar2, ((W1.a) c0127p.l(W1.c.f5208c)).f5174c, 0L, null, null, null, 0L, null, new O0.g(i8), 0L, 0, false, 0, 0, null, ((W1.b) c0127p.l(W1.c.f5209d)).f5203j, c0127p, i7 & 126, 0, 65016);
            qVar3 = qVar2;
            i9 = i8;
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0268m0(qVar3, i9, i5, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0279  */
    /* JADX WARN: Code duplicated, block: B:104:0x029b  */
    /* JADX WARN: Code duplicated, block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:40:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x006e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0076  */
    /* JADX WARN: Code duplicated, block: B:45:0x0079  */
    /* JADX WARN: Code duplicated, block: B:49:0x0083  */
    /* JADX WARN: Code duplicated, block: B:53:0x0092  */
    /* JADX WARN: Code duplicated, block: B:55:0x0096  */
    /* JADX WARN: Code duplicated, block: B:56:0x0098  */
    /* JADX WARN: Code duplicated, block: B:58:0x009b  */
    /* JADX WARN: Code duplicated, block: B:59:0x009e  */
    /* JADX WARN: Code duplicated, block: B:62:0x00db  */
    /* JADX WARN: Code duplicated, block: B:63:0x00df  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:68:0x0100  */
    /* JADX WARN: Code duplicated, block: B:71:0x012c  */
    /* JADX WARN: Code duplicated, block: B:72:0x0130  */
    /* JADX WARN: Code duplicated, block: B:75:0x013d  */
    /* JADX WARN: Code duplicated, block: B:77:0x014b  */
    /* JADX WARN: Code duplicated, block: B:80:0x017d  */
    /* JADX WARN: Code duplicated, block: B:85:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:86:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:90:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:92:0x0204  */
    /* JADX WARN: Code duplicated, block: B:95:0x020d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0216  */
    public static final void q(String str, String str2, String str3, V.q qVar, D2.e eVar, C0127p c0127p, int i4, int i5) {
        int i6;
        V.q qVar2;
        int i7;
        D2.e eVar2;
        int i8;
        int i9;
        V.n nVar;
        V.q qVar3;
        D2.e eVar3;
        W1.a aVar;
        int i10;
        C0810i c0810i;
        C0809h c0809h;
        int i11;
        D2.e eVar4;
        C0045d c0045d;
        StringBuilder sb;
        int i12;
        int i13;
        D2.e eVar5;
        V.q qVar4;
        ArrayList arrayList;
        C0133s0 c0133s0U;
        E2.l.e("eyebrow", str);
        c0127p.X(-241179665);
        if ((i4 & 6) == 0) {
            i6 = (c0127p.g(str) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= c0127p.g(str2) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i6 |= c0127p.g(str3) ? 256 : 128;
        }
        int i14 = i5 & 8;
        if (i14 == 0) {
            if ((i4 & 3072) == 0) {
                qVar2 = qVar;
                i6 |= c0127p.g(qVar2) ? 2048 : 1024;
            }
            i7 = i5 & 16;
            if (i7 != 0) {
                if ((i4 & 24576) == 0) {
                    eVar2 = eVar;
                    if (c0127p.i(eVar2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i6 |= i8;
                }
                i9 = i6;
                if ((i9 & 9363) == 9362 || !c0127p.C()) {
                    nVar = V.n.f3688a;
                    if (i14 != 0) {
                        qVar3 = nVar;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i7 != 0) {
                        eVar3 = null;
                    } else {
                        eVar3 = eVar2;
                    }
                    W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
                    aVar = (W1.a) c0127p.l(W1.c.f5208c);
                    V.q qVarH = androidx.compose.foundation.layout.a.h(qVar3, 1.0f);
                    p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.f10864f, V.b.f3672o, c0127p, 54);
                    i10 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
                    V.q qVarD = V.a.d(c0127p, qVarH);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0809h c0809h2 = C0811j.f11351f;
                    C0103d.V(c0809h2, c0127p, e0VarB);
                    C0809h c0809h3 = C0811j.f11350e;
                    C0103d.V(c0809h3, c0127p, interfaceC0124n0N);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i10))) {
                        p046m0.a.h(i10, c0127p, i10, c0809h);
                    }
                    C0809h c0809h4 = C0811j.f11349d;
                    C0103d.V(c0809h4, c0127p, qVarD);
                    V.q qVarG = p072t.g0.f10851b.g(1.0f, true);
                    V.q qVar5 = qVar3;
                    C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
                    i11 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                    V.q qVarD2 = V.a.d(c0127p, qVarG);
                    c0127p.Z();
                    eVar4 = eVar3;
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h2, c0127p, c0798wA);
                    C0103d.V(c0809h3, c0127p, interfaceC0124n0N2);
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i11))) {
                        p046m0.a.h(i11, c0127p, i11, c0809h);
                    }
                    C0103d.V(c0809h4, c0127p, qVarD2);
                    i(str, null, null, c0127p, i9 & 14, 6);
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 6));
                    c0127p.V(695102008);
                    c0045d = new C0045d();
                    sb = c0045d.f646a;
                    sb.append(str2);
                    if (str3 != null && !N2.o.G0(str3)) {
                        C0044c c0044c = new C0044c(sb.length(), 0, 12, new D0.B(aVar.f5179h, 0L, (I0.y) null, new I0.s(1), (I0.t) null, (AbstractC0095l) null, (String) null, 0L, (O0.a) null, (O0.m) null, (K0.b) null, 0L, (O0.h) null, (p009c0.O) null, 65526));
                        arrayList = c0045d.f650e;
                        arrayList.add(c0044c);
                        c0045d.f647b.add(c0044c);
                        arrayList.size();
                        sb.append(str3);
                        if (arrayList.isEmpty()) {
                            throw new IllegalStateException("Nothing to pop.");
                        }
                        ((C0044c) arrayList.remove(arrayList.size() - 1)).f644c = sb.length();
                    }
                    C0048g c0048gC = c0045d.c();
                    c0127p.q(false);
                    I0.o oVar = bVar.f5194a;
                    if (w(c0127p)) {
                        i12 = 36;
                    } else {
                        i12 = 46;
                    }
                    long jM = p3.l.M(i12);
                    if (w(c0127p)) {
                        i13 = 38;
                    } else {
                        i13 = 48;
                    }
                    G.M.c(c0048gC, null, aVar.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, new D0.J(0L, jM, null, null, oVar, p3.l.L(-0.6d), 0, p3.l.M(i13), 16645981), c0127p, 0, 0);
                    c0127p.q(true);
                    c0127p.V(2127060217);
                    if (eVar4 != null) {
                        AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 12));
                        eVar4.invoke(c0127p, Integer.valueOf((i9 >> 12) & 14));
                    }
                    c0127p.q(false);
                    c0127p.q(true);
                    eVar5 = eVar4;
                    qVar4 = qVar5;
                } else {
                    c0127p.Q();
                    eVar5 = eVar2;
                    qVar4 = qVar2;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new C0321x(str, str2, str3, qVar4, eVar5, i4, i5, 1);
                }
            }
            i6 |= 24576;
            eVar2 = eVar;
            i9 = i6;
            if ((i9 & 9363) == 9362) {
                nVar = V.n.f3688a;
                if (i14 != 0) {
                    qVar3 = nVar;
                } else {
                    qVar3 = qVar2;
                }
                if (i7 != 0) {
                    eVar3 = null;
                } else {
                    eVar3 = eVar2;
                }
                W1.b bVar2 = (W1.b) c0127p.l(W1.c.f5209d);
                aVar = (W1.a) c0127p.l(W1.c.f5208c);
                V.q qVarH2 = androidx.compose.foundation.layout.a.h(qVar3, 1.0f);
                p072t.e0 e0VarB2 = p072t.d0.b(AbstractC0785i.f10864f, V.b.f3672o, c0127p, 54);
                i10 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
                V.q qVarD3 = V.a.d(c0127p, qVarH2);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0809h c0809h5 = C0811j.f11351f;
                C0103d.V(c0809h5, c0127p, e0VarB2);
                C0809h c0809h6 = C0811j.f11350e;
                C0103d.V(c0809h6, c0127p, interfaceC0124n0N3);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i10, c0127p, i10, c0809h);
                } else {
                    p046m0.a.h(i10, c0127p, i10, c0809h);
                }
                C0809h c0809h7 = C0811j.f11349d;
                C0103d.V(c0809h7, c0127p, qVarD3);
                V.q qVarG2 = p072t.g0.f10851b.g(1.0f, true);
                V.q qVar6 = qVar3;
                C0798w c0798wA2 = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
                i11 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N4 = c0127p.n();
                V.q qVarD4 = V.a.d(c0127p, qVarG2);
                c0127p.Z();
                eVar4 = eVar3;
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h5, c0127p, c0798wA2);
                C0103d.V(c0809h6, c0127p, interfaceC0124n0N4);
                if (c0127p.f2058O) {
                    p046m0.a.h(i11, c0127p, i11, c0809h);
                } else {
                    p046m0.a.h(i11, c0127p, i11, c0809h);
                }
                C0103d.V(c0809h7, c0127p, qVarD4);
                i(str, null, null, c0127p, i9 & 14, 6);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 6));
                c0127p.V(695102008);
                c0045d = new C0045d();
                sb = c0045d.f646a;
                sb.append(str2);
                if (str3 != null) {
                    C0044c c0044c2 = new C0044c(sb.length(), 0, 12, new D0.B(aVar.f5179h, 0L, (I0.y) null, new I0.s(1), (I0.t) null, (AbstractC0095l) null, (String) null, 0L, (O0.a) null, (O0.m) null, (K0.b) null, 0L, (O0.h) null, (p009c0.O) null, 65526));
                    arrayList = c0045d.f650e;
                    arrayList.add(c0044c2);
                    c0045d.f647b.add(c0044c2);
                    arrayList.size();
                    sb.append(str3);
                    if (arrayList.isEmpty()) {
                        throw new IllegalStateException("Nothing to pop.");
                    }
                    ((C0044c) arrayList.remove(arrayList.size() - 1)).f644c = sb.length();
                }
                C0048g c0048gC2 = c0045d.c();
                c0127p.q(false);
                I0.o oVar2 = bVar2.f5194a;
                if (w(c0127p)) {
                    i12 = 36;
                } else {
                    i12 = 46;
                }
                long jM2 = p3.l.M(i12);
                if (w(c0127p)) {
                    i13 = 38;
                } else {
                    i13 = 48;
                }
                G.M.c(c0048gC2, null, aVar.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, new D0.J(0L, jM2, null, null, oVar2, p3.l.L(-0.6d), 0, p3.l.M(i13), 16645981), c0127p, 0, 0);
                c0127p.q(true);
                c0127p.V(2127060217);
                if (eVar4 != null) {
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 12));
                    eVar4.invoke(c0127p, Integer.valueOf((i9 >> 12) & 14));
                }
                c0127p.q(false);
                c0127p.q(true);
                eVar5 = eVar4;
                qVar4 = qVar6;
            } else {
                nVar = V.n.f3688a;
                if (i14 != 0) {
                    qVar3 = nVar;
                } else {
                    qVar3 = qVar2;
                }
                if (i7 != 0) {
                    eVar3 = null;
                } else {
                    eVar3 = eVar2;
                }
                W1.b bVar3 = (W1.b) c0127p.l(W1.c.f5209d);
                aVar = (W1.a) c0127p.l(W1.c.f5208c);
                V.q qVarH3 = androidx.compose.foundation.layout.a.h(qVar3, 1.0f);
                p072t.e0 e0VarB3 = p072t.d0.b(AbstractC0785i.f10864f, V.b.f3672o, c0127p, 54);
                i10 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N5 = c0127p.n();
                V.q qVarD5 = V.a.d(c0127p, qVarH3);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0809h c0809h8 = C0811j.f11351f;
                C0103d.V(c0809h8, c0127p, e0VarB3);
                C0809h c0809h9 = C0811j.f11350e;
                C0103d.V(c0809h9, c0127p, interfaceC0124n0N5);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i10, c0127p, i10, c0809h);
                } else {
                    p046m0.a.h(i10, c0127p, i10, c0809h);
                }
                C0809h c0809h10 = C0811j.f11349d;
                C0103d.V(c0809h10, c0127p, qVarD5);
                V.q qVarG3 = p072t.g0.f10851b.g(1.0f, true);
                V.q qVar7 = qVar3;
                C0798w c0798wA3 = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
                i11 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N6 = c0127p.n();
                V.q qVarD6 = V.a.d(c0127p, qVarG3);
                c0127p.Z();
                eVar4 = eVar3;
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h8, c0127p, c0798wA3);
                C0103d.V(c0809h9, c0127p, interfaceC0124n0N6);
                if (c0127p.f2058O) {
                    p046m0.a.h(i11, c0127p, i11, c0809h);
                } else {
                    p046m0.a.h(i11, c0127p, i11, c0809h);
                }
                C0103d.V(c0809h10, c0127p, qVarD6);
                i(str, null, null, c0127p, i9 & 14, 6);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 6));
                c0127p.V(695102008);
                c0045d = new C0045d();
                sb = c0045d.f646a;
                sb.append(str2);
                if (str3 != null) {
                    C0044c c0044c3 = new C0044c(sb.length(), 0, 12, new D0.B(aVar.f5179h, 0L, (I0.y) null, new I0.s(1), (I0.t) null, (AbstractC0095l) null, (String) null, 0L, (O0.a) null, (O0.m) null, (K0.b) null, 0L, (O0.h) null, (p009c0.O) null, 65526));
                    arrayList = c0045d.f650e;
                    arrayList.add(c0044c3);
                    c0045d.f647b.add(c0044c3);
                    arrayList.size();
                    sb.append(str3);
                    if (arrayList.isEmpty()) {
                        throw new IllegalStateException("Nothing to pop.");
                    }
                    ((C0044c) arrayList.remove(arrayList.size() - 1)).f644c = sb.length();
                }
                C0048g c0048gC3 = c0045d.c();
                c0127p.q(false);
                I0.o oVar3 = bVar3.f5194a;
                if (w(c0127p)) {
                    i12 = 36;
                } else {
                    i12 = 46;
                }
                long jM3 = p3.l.M(i12);
                if (w(c0127p)) {
                    i13 = 38;
                } else {
                    i13 = 48;
                }
                G.M.c(c0048gC3, null, aVar.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, new D0.J(0L, jM3, null, null, oVar3, p3.l.L(-0.6d), 0, p3.l.M(i13), 16645981), c0127p, 0, 0);
                c0127p.q(true);
                c0127p.V(2127060217);
                if (eVar4 != null) {
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 12));
                    eVar4.invoke(c0127p, Integer.valueOf((i9 >> 12) & 14));
                }
                c0127p.q(false);
                c0127p.q(true);
                eVar5 = eVar4;
                qVar4 = qVar7;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new C0321x(str, str2, str3, qVar4, eVar5, i4, i5, 1);
            }
        }
        i6 |= 3072;
        qVar2 = qVar;
        i7 = i5 & 16;
        if (i7 != 0) {
            if ((i4 & 24576) == 0) {
                eVar2 = eVar;
                if (c0127p.i(eVar2)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i6 |= i8;
            }
            i9 = i6;
            if ((i9 & 9363) == 9362) {
                nVar = V.n.f3688a;
                if (i14 != 0) {
                    qVar3 = nVar;
                } else {
                    qVar3 = qVar2;
                }
                if (i7 != 0) {
                    eVar3 = null;
                } else {
                    eVar3 = eVar2;
                }
                W1.b bVar4 = (W1.b) c0127p.l(W1.c.f5209d);
                aVar = (W1.a) c0127p.l(W1.c.f5208c);
                V.q qVarH4 = androidx.compose.foundation.layout.a.h(qVar3, 1.0f);
                p072t.e0 e0VarB4 = p072t.d0.b(AbstractC0785i.f10864f, V.b.f3672o, c0127p, 54);
                i10 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N7 = c0127p.n();
                V.q qVarD7 = V.a.d(c0127p, qVarH4);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0809h c0809h11 = C0811j.f11351f;
                C0103d.V(c0809h11, c0127p, e0VarB4);
                C0809h c0809h12 = C0811j.f11350e;
                C0103d.V(c0809h12, c0127p, interfaceC0124n0N7);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i10, c0127p, i10, c0809h);
                } else {
                    p046m0.a.h(i10, c0127p, i10, c0809h);
                }
                C0809h c0809h13 = C0811j.f11349d;
                C0103d.V(c0809h13, c0127p, qVarD7);
                V.q qVarG4 = p072t.g0.f10851b.g(1.0f, true);
                V.q qVar8 = qVar3;
                C0798w c0798wA4 = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
                i11 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N8 = c0127p.n();
                V.q qVarD8 = V.a.d(c0127p, qVarG4);
                c0127p.Z();
                eVar4 = eVar3;
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h11, c0127p, c0798wA4);
                C0103d.V(c0809h12, c0127p, interfaceC0124n0N8);
                if (c0127p.f2058O) {
                    p046m0.a.h(i11, c0127p, i11, c0809h);
                } else {
                    p046m0.a.h(i11, c0127p, i11, c0809h);
                }
                C0103d.V(c0809h13, c0127p, qVarD8);
                i(str, null, null, c0127p, i9 & 14, 6);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 6));
                c0127p.V(695102008);
                c0045d = new C0045d();
                sb = c0045d.f646a;
                sb.append(str2);
                if (str3 != null) {
                    C0044c c0044c4 = new C0044c(sb.length(), 0, 12, new D0.B(aVar.f5179h, 0L, (I0.y) null, new I0.s(1), (I0.t) null, (AbstractC0095l) null, (String) null, 0L, (O0.a) null, (O0.m) null, (K0.b) null, 0L, (O0.h) null, (p009c0.O) null, 65526));
                    arrayList = c0045d.f650e;
                    arrayList.add(c0044c4);
                    c0045d.f647b.add(c0044c4);
                    arrayList.size();
                    sb.append(str3);
                    if (arrayList.isEmpty()) {
                        throw new IllegalStateException("Nothing to pop.");
                    }
                    ((C0044c) arrayList.remove(arrayList.size() - 1)).f644c = sb.length();
                }
                C0048g c0048gC4 = c0045d.c();
                c0127p.q(false);
                I0.o oVar4 = bVar4.f5194a;
                if (w(c0127p)) {
                    i12 = 36;
                } else {
                    i12 = 46;
                }
                long jM4 = p3.l.M(i12);
                if (w(c0127p)) {
                    i13 = 38;
                } else {
                    i13 = 48;
                }
                G.M.c(c0048gC4, null, aVar.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, new D0.J(0L, jM4, null, null, oVar4, p3.l.L(-0.6d), 0, p3.l.M(i13), 16645981), c0127p, 0, 0);
                c0127p.q(true);
                c0127p.V(2127060217);
                if (eVar4 != null) {
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 12));
                    eVar4.invoke(c0127p, Integer.valueOf((i9 >> 12) & 14));
                }
                c0127p.q(false);
                c0127p.q(true);
                eVar5 = eVar4;
                qVar4 = qVar8;
            } else {
                nVar = V.n.f3688a;
                if (i14 != 0) {
                    qVar3 = nVar;
                } else {
                    qVar3 = qVar2;
                }
                if (i7 != 0) {
                    eVar3 = null;
                } else {
                    eVar3 = eVar2;
                }
                W1.b bVar5 = (W1.b) c0127p.l(W1.c.f5209d);
                aVar = (W1.a) c0127p.l(W1.c.f5208c);
                V.q qVarH5 = androidx.compose.foundation.layout.a.h(qVar3, 1.0f);
                p072t.e0 e0VarB5 = p072t.d0.b(AbstractC0785i.f10864f, V.b.f3672o, c0127p, 54);
                i10 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N9 = c0127p.n();
                V.q qVarD9 = V.a.d(c0127p, qVarH5);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0809h c0809h14 = C0811j.f11351f;
                C0103d.V(c0809h14, c0127p, e0VarB5);
                C0809h c0809h15 = C0811j.f11350e;
                C0103d.V(c0809h15, c0127p, interfaceC0124n0N9);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i10, c0127p, i10, c0809h);
                } else {
                    p046m0.a.h(i10, c0127p, i10, c0809h);
                }
                C0809h c0809h16 = C0811j.f11349d;
                C0103d.V(c0809h16, c0127p, qVarD9);
                V.q qVarG5 = p072t.g0.f10851b.g(1.0f, true);
                V.q qVar9 = qVar3;
                C0798w c0798wA5 = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
                i11 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N10 = c0127p.n();
                V.q qVarD10 = V.a.d(c0127p, qVarG5);
                c0127p.Z();
                eVar4 = eVar3;
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h14, c0127p, c0798wA5);
                C0103d.V(c0809h15, c0127p, interfaceC0124n0N10);
                if (c0127p.f2058O) {
                    p046m0.a.h(i11, c0127p, i11, c0809h);
                } else {
                    p046m0.a.h(i11, c0127p, i11, c0809h);
                }
                C0103d.V(c0809h16, c0127p, qVarD10);
                i(str, null, null, c0127p, i9 & 14, 6);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 6));
                c0127p.V(695102008);
                c0045d = new C0045d();
                sb = c0045d.f646a;
                sb.append(str2);
                if (str3 != null) {
                    C0044c c0044c5 = new C0044c(sb.length(), 0, 12, new D0.B(aVar.f5179h, 0L, (I0.y) null, new I0.s(1), (I0.t) null, (AbstractC0095l) null, (String) null, 0L, (O0.a) null, (O0.m) null, (K0.b) null, 0L, (O0.h) null, (p009c0.O) null, 65526));
                    arrayList = c0045d.f650e;
                    arrayList.add(c0044c5);
                    c0045d.f647b.add(c0044c5);
                    arrayList.size();
                    sb.append(str3);
                    if (arrayList.isEmpty()) {
                        throw new IllegalStateException("Nothing to pop.");
                    }
                    ((C0044c) arrayList.remove(arrayList.size() - 1)).f644c = sb.length();
                }
                C0048g c0048gC5 = c0045d.c();
                c0127p.q(false);
                I0.o oVar5 = bVar5.f5194a;
                if (w(c0127p)) {
                    i12 = 36;
                } else {
                    i12 = 46;
                }
                long jM5 = p3.l.M(i12);
                if (w(c0127p)) {
                    i13 = 38;
                } else {
                    i13 = 48;
                }
                G.M.c(c0048gC5, null, aVar.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, new D0.J(0L, jM5, null, null, oVar5, p3.l.L(-0.6d), 0, p3.l.M(i13), 16645981), c0127p, 0, 0);
                c0127p.q(true);
                c0127p.V(2127060217);
                if (eVar4 != null) {
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 12));
                    eVar4.invoke(c0127p, Integer.valueOf((i9 >> 12) & 14));
                }
                c0127p.q(false);
                c0127p.q(true);
                eVar5 = eVar4;
                qVar4 = qVar9;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new C0321x(str, str2, str3, qVar4, eVar5, i4, i5, 1);
            }
        }
        i6 |= 24576;
        eVar2 = eVar;
        i9 = i6;
        if ((i9 & 9363) == 9362) {
            nVar = V.n.f3688a;
            if (i14 != 0) {
                qVar3 = nVar;
            } else {
                qVar3 = qVar2;
            }
            if (i7 != 0) {
                eVar3 = null;
            } else {
                eVar3 = eVar2;
            }
            W1.b bVar6 = (W1.b) c0127p.l(W1.c.f5209d);
            aVar = (W1.a) c0127p.l(W1.c.f5208c);
            V.q qVarH6 = androidx.compose.foundation.layout.a.h(qVar3, 1.0f);
            p072t.e0 e0VarB6 = p072t.d0.b(AbstractC0785i.f10864f, V.b.f3672o, c0127p, 54);
            i10 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N11 = c0127p.n();
            V.q qVarD11 = V.a.d(c0127p, qVarH6);
            InterfaceC0812k.f11355c.getClass();
            c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0809h c0809h17 = C0811j.f11351f;
            C0103d.V(c0809h17, c0127p, e0VarB6);
            C0809h c0809h18 = C0811j.f11350e;
            C0103d.V(c0809h18, c0127p, interfaceC0124n0N11);
            c0809h = C0811j.f11352g;
            if (c0127p.f2058O) {
                p046m0.a.h(i10, c0127p, i10, c0809h);
            } else {
                p046m0.a.h(i10, c0127p, i10, c0809h);
            }
            C0809h c0809h19 = C0811j.f11349d;
            C0103d.V(c0809h19, c0127p, qVarD11);
            V.q qVarG6 = p072t.g0.f10851b.g(1.0f, true);
            V.q qVar10 = qVar3;
            C0798w c0798wA6 = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
            i11 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N12 = c0127p.n();
            V.q qVarD12 = V.a.d(c0127p, qVarG6);
            c0127p.Z();
            eVar4 = eVar3;
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h17, c0127p, c0798wA6);
            C0103d.V(c0809h18, c0127p, interfaceC0124n0N12);
            if (c0127p.f2058O) {
                p046m0.a.h(i11, c0127p, i11, c0809h);
            } else {
                p046m0.a.h(i11, c0127p, i11, c0809h);
            }
            C0103d.V(c0809h19, c0127p, qVarD12);
            i(str, null, null, c0127p, i9 & 14, 6);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 6));
            c0127p.V(695102008);
            c0045d = new C0045d();
            sb = c0045d.f646a;
            sb.append(str2);
            if (str3 != null) {
                C0044c c0044c6 = new C0044c(sb.length(), 0, 12, new D0.B(aVar.f5179h, 0L, (I0.y) null, new I0.s(1), (I0.t) null, (AbstractC0095l) null, (String) null, 0L, (O0.a) null, (O0.m) null, (K0.b) null, 0L, (O0.h) null, (p009c0.O) null, 65526));
                arrayList = c0045d.f650e;
                arrayList.add(c0044c6);
                c0045d.f647b.add(c0044c6);
                arrayList.size();
                sb.append(str3);
                if (arrayList.isEmpty()) {
                    throw new IllegalStateException("Nothing to pop.");
                }
                ((C0044c) arrayList.remove(arrayList.size() - 1)).f644c = sb.length();
            }
            C0048g c0048gC6 = c0045d.c();
            c0127p.q(false);
            I0.o oVar6 = bVar6.f5194a;
            if (w(c0127p)) {
                i12 = 36;
            } else {
                i12 = 46;
            }
            long jM6 = p3.l.M(i12);
            if (w(c0127p)) {
                i13 = 38;
            } else {
                i13 = 48;
            }
            G.M.c(c0048gC6, null, aVar.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, new D0.J(0L, jM6, null, null, oVar6, p3.l.L(-0.6d), 0, p3.l.M(i13), 16645981), c0127p, 0, 0);
            c0127p.q(true);
            c0127p.V(2127060217);
            if (eVar4 != null) {
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 12));
                eVar4.invoke(c0127p, Integer.valueOf((i9 >> 12) & 14));
            }
            c0127p.q(false);
            c0127p.q(true);
            eVar5 = eVar4;
            qVar4 = qVar10;
        } else {
            nVar = V.n.f3688a;
            if (i14 != 0) {
                qVar3 = nVar;
            } else {
                qVar3 = qVar2;
            }
            if (i7 != 0) {
                eVar3 = null;
            } else {
                eVar3 = eVar2;
            }
            W1.b bVar7 = (W1.b) c0127p.l(W1.c.f5209d);
            aVar = (W1.a) c0127p.l(W1.c.f5208c);
            V.q qVarH7 = androidx.compose.foundation.layout.a.h(qVar3, 1.0f);
            p072t.e0 e0VarB7 = p072t.d0.b(AbstractC0785i.f10864f, V.b.f3672o, c0127p, 54);
            i10 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N13 = c0127p.n();
            V.q qVarD13 = V.a.d(c0127p, qVarH7);
            InterfaceC0812k.f11355c.getClass();
            c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0809h c0809h110 = C0811j.f11351f;
            C0103d.V(c0809h110, c0127p, e0VarB7);
            C0809h c0809h111 = C0811j.f11350e;
            C0103d.V(c0809h111, c0127p, interfaceC0124n0N13);
            c0809h = C0811j.f11352g;
            if (c0127p.f2058O) {
                p046m0.a.h(i10, c0127p, i10, c0809h);
            } else {
                p046m0.a.h(i10, c0127p, i10, c0809h);
            }
            C0809h c0809h112 = C0811j.f11349d;
            C0103d.V(c0809h112, c0127p, qVarD13);
            V.q qVarG7 = p072t.g0.f10851b.g(1.0f, true);
            V.q qVar11 = qVar3;
            C0798w c0798wA7 = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
            i11 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N14 = c0127p.n();
            V.q qVarD14 = V.a.d(c0127p, qVarG7);
            c0127p.Z();
            eVar4 = eVar3;
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h110, c0127p, c0798wA7);
            C0103d.V(c0809h111, c0127p, interfaceC0124n0N14);
            if (c0127p.f2058O) {
                p046m0.a.h(i11, c0127p, i11, c0809h);
            } else {
                p046m0.a.h(i11, c0127p, i11, c0809h);
            }
            C0103d.V(c0809h112, c0127p, qVarD14);
            i(str, null, null, c0127p, i9 & 14, 6);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 6));
            c0127p.V(695102008);
            c0045d = new C0045d();
            sb = c0045d.f646a;
            sb.append(str2);
            if (str3 != null) {
                C0044c c0044c7 = new C0044c(sb.length(), 0, 12, new D0.B(aVar.f5179h, 0L, (I0.y) null, new I0.s(1), (I0.t) null, (AbstractC0095l) null, (String) null, 0L, (O0.a) null, (O0.m) null, (K0.b) null, 0L, (O0.h) null, (p009c0.O) null, 65526));
                arrayList = c0045d.f650e;
                arrayList.add(c0044c7);
                c0045d.f647b.add(c0044c7);
                arrayList.size();
                sb.append(str3);
                if (arrayList.isEmpty()) {
                    throw new IllegalStateException("Nothing to pop.");
                }
                ((C0044c) arrayList.remove(arrayList.size() - 1)).f644c = sb.length();
            }
            C0048g c0048gC7 = c0045d.c();
            c0127p.q(false);
            I0.o oVar7 = bVar7.f5194a;
            if (w(c0127p)) {
                i12 = 36;
            } else {
                i12 = 46;
            }
            long jM7 = p3.l.M(i12);
            if (w(c0127p)) {
                i13 = 38;
            } else {
                i13 = 48;
            }
            G.M.c(c0048gC7, null, aVar.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, new D0.J(0L, jM7, null, null, oVar7, p3.l.L(-0.6d), 0, p3.l.M(i13), 16645981), c0127p, 0, 0);
            c0127p.q(true);
            c0127p.V(2127060217);
            if (eVar4 != null) {
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 12));
                eVar4.invoke(c0127p, Integer.valueOf((i9 >> 12) & 14));
            }
            c0127p.q(false);
            c0127p.q(true);
            eVar5 = eVar4;
            qVar4 = qVar11;
        }
        c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0321x(str, str2, str3, qVar4, eVar5, i4, i5, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:33:0x005a  */
    /* JADX WARN: Code duplicated, block: B:35:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    /* JADX WARN: Code duplicated, block: B:42:0x0073  */
    /* JADX WARN: Code duplicated, block: B:46:0x0085  */
    /* JADX WARN: Code duplicated, block: B:48:0x008a  */
    /* JADX WARN: Code duplicated, block: B:49:0x008d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0091  */
    /* JADX WARN: Code duplicated, block: B:52:0x0094  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:61:0x0109  */
    /* JADX WARN: Code duplicated, block: B:64:0x0131  */
    /* JADX WARN: Code duplicated, block: B:65:0x0135  */
    /* JADX WARN: Code duplicated, block: B:68:0x0142  */
    /* JADX WARN: Code duplicated, block: B:70:0x0150  */
    /* JADX WARN: Code duplicated, block: B:73:0x01aa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:78:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    public static final void r(String str, String str2, V.q qVar, String str3, D2.a aVar, C0127p c0127p, int i4, int i5) {
        int i6;
        String str4;
        int i7;
        D2.a aVar2;
        int i8;
        int i9;
        String str5;
        D2.a aVar3;
        int i10;
        C0810i c0810i;
        C0809h c0809h;
        int i11;
        V.q qVar2;
        D2.a aVar4;
        C0133s0 c0133s0U;
        E2.l.e("eyebrow", str);
        c0127p.X(1088691958);
        if ((i4 & 6) == 0) {
            i6 = (c0127p.g(str) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= c0127p.g(str2) ? 32 : 16;
        }
        int i12 = i6 | RendererCapabilities.DECODER_SUPPORT_MASK;
        int i13 = i5 & 8;
        if (i13 == 0) {
            if ((i4 & 3072) == 0) {
                str4 = str3;
                i12 |= c0127p.g(str4) ? 2048 : 1024;
            }
            i7 = i5 & 16;
            if (i7 != 0) {
                if ((i4 & 24576) == 0) {
                    aVar2 = aVar;
                    if (c0127p.i(aVar2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i12 |= i8;
                }
                i9 = i12;
                if ((i9 & 9363) == 9362 || !c0127p.C()) {
                    V.n nVar = V.n.f3688a;
                    if (i13 != 0) {
                        str5 = null;
                    } else {
                        str5 = str4;
                    }
                    if (i7 != 0) {
                        aVar3 = null;
                    } else {
                        aVar3 = aVar2;
                    }
                    W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
                    W1.a aVar5 = (W1.a) c0127p.l(W1.c.f5208c);
                    V.q qVarR = androidx.compose.foundation.layout.a.r(androidx.compose.foundation.layout.a.h(nVar, 1.0f), 0.0f, 8, 0.0f, 12, 5);
                    p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.f10864f, V.b.f3672o, c0127p, 54);
                    i10 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
                    V.q qVarD = V.a.d(c0127p, qVarR);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0809h c0809h2 = C0811j.f11351f;
                    C0103d.V(c0809h2, c0127p, e0VarB);
                    C0809h c0809h3 = C0811j.f11350e;
                    C0103d.V(c0809h3, c0127p, interfaceC0124n0N);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i10))) {
                        p046m0.a.h(i10, c0127p, i10, c0809h);
                    }
                    C0809h c0809h4 = C0811j.f11349d;
                    C0103d.V(c0809h4, c0127p, qVarD);
                    V.q qVarG = p072t.g0.f10851b.g(1.0f, true);
                    C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
                    i11 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                    V.q qVarD2 = V.a.d(c0127p, qVarG);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h2, c0127p, c0798wA);
                    C0103d.V(c0809h3, c0127p, interfaceC0124n0N2);
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i11))) {
                        p046m0.a.h(i11, c0127p, i11, c0809h);
                    }
                    C0103d.V(c0809h4, c0127p, qVarD2);
                    i(str, null, null, c0127p, i9 & 14, 6);
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 5));
                    qVar2 = nVar;
                    G.M.b(str2, null, aVar5.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar.f5201h, c0127p, (i9 >> 3) & 14, 0, 65530);
                    c0127p.q(true);
                    c0127p.V(-540065951);
                    if (str5 != null && aVar3 != null) {
                        t(str5, aVar3, null, null, null, false, c0127p, (i9 >> 9) & 126, 60);
                    }
                    c0127p.q(false);
                    c0127p.q(true);
                    aVar4 = aVar3;
                } else {
                    c0127p.Q();
                    str5 = str4;
                    aVar4 = aVar2;
                    qVar2 = qVar;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new C0321x(str, str2, qVar2, str5, aVar4, i4, i5, 2);
                }
            }
            i12 |= 24576;
            aVar2 = aVar;
            i9 = i12;
            if ((i9 & 9363) == 9362) {
                V.n nVar2 = V.n.f3688a;
                if (i13 != 0) {
                    str5 = null;
                } else {
                    str5 = str4;
                }
                if (i7 != 0) {
                    aVar3 = null;
                } else {
                    aVar3 = aVar2;
                }
                W1.b bVar2 = (W1.b) c0127p.l(W1.c.f5209d);
                W1.a aVar6 = (W1.a) c0127p.l(W1.c.f5208c);
                V.q qVarR2 = androidx.compose.foundation.layout.a.r(androidx.compose.foundation.layout.a.h(nVar2, 1.0f), 0.0f, 8, 0.0f, 12, 5);
                p072t.e0 e0VarB2 = p072t.d0.b(AbstractC0785i.f10864f, V.b.f3672o, c0127p, 54);
                i10 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
                V.q qVarD3 = V.a.d(c0127p, qVarR2);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0809h c0809h5 = C0811j.f11351f;
                C0103d.V(c0809h5, c0127p, e0VarB2);
                C0809h c0809h6 = C0811j.f11350e;
                C0103d.V(c0809h6, c0127p, interfaceC0124n0N3);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i10, c0127p, i10, c0809h);
                } else {
                    p046m0.a.h(i10, c0127p, i10, c0809h);
                }
                C0809h c0809h7 = C0811j.f11349d;
                C0103d.V(c0809h7, c0127p, qVarD3);
                V.q qVarG2 = p072t.g0.f10851b.g(1.0f, true);
                C0798w c0798wA2 = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
                i11 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N4 = c0127p.n();
                V.q qVarD4 = V.a.d(c0127p, qVarG2);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h5, c0127p, c0798wA2);
                C0103d.V(c0809h6, c0127p, interfaceC0124n0N4);
                if (c0127p.f2058O) {
                    p046m0.a.h(i11, c0127p, i11, c0809h);
                } else {
                    p046m0.a.h(i11, c0127p, i11, c0809h);
                }
                C0103d.V(c0809h7, c0127p, qVarD4);
                i(str, null, null, c0127p, i9 & 14, 6);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar2, 5));
                qVar2 = nVar2;
                G.M.b(str2, null, aVar6.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar2.f5201h, c0127p, (i9 >> 3) & 14, 0, 65530);
                c0127p.q(true);
                c0127p.V(-540065951);
                if (str5 != null) {
                    t(str5, aVar3, null, null, null, false, c0127p, (i9 >> 9) & 126, 60);
                }
                c0127p.q(false);
                c0127p.q(true);
                aVar4 = aVar3;
            } else {
                V.n nVar3 = V.n.f3688a;
                if (i13 != 0) {
                    str5 = null;
                } else {
                    str5 = str4;
                }
                if (i7 != 0) {
                    aVar3 = null;
                } else {
                    aVar3 = aVar2;
                }
                W1.b bVar3 = (W1.b) c0127p.l(W1.c.f5209d);
                W1.a aVar7 = (W1.a) c0127p.l(W1.c.f5208c);
                V.q qVarR3 = androidx.compose.foundation.layout.a.r(androidx.compose.foundation.layout.a.h(nVar3, 1.0f), 0.0f, 8, 0.0f, 12, 5);
                p072t.e0 e0VarB3 = p072t.d0.b(AbstractC0785i.f10864f, V.b.f3672o, c0127p, 54);
                i10 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N5 = c0127p.n();
                V.q qVarD5 = V.a.d(c0127p, qVarR3);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0809h c0809h8 = C0811j.f11351f;
                C0103d.V(c0809h8, c0127p, e0VarB3);
                C0809h c0809h9 = C0811j.f11350e;
                C0103d.V(c0809h9, c0127p, interfaceC0124n0N5);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i10, c0127p, i10, c0809h);
                } else {
                    p046m0.a.h(i10, c0127p, i10, c0809h);
                }
                C0809h c0809h10 = C0811j.f11349d;
                C0103d.V(c0809h10, c0127p, qVarD5);
                V.q qVarG3 = p072t.g0.f10851b.g(1.0f, true);
                C0798w c0798wA3 = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
                i11 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N6 = c0127p.n();
                V.q qVarD6 = V.a.d(c0127p, qVarG3);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h8, c0127p, c0798wA3);
                C0103d.V(c0809h9, c0127p, interfaceC0124n0N6);
                if (c0127p.f2058O) {
                    p046m0.a.h(i11, c0127p, i11, c0809h);
                } else {
                    p046m0.a.h(i11, c0127p, i11, c0809h);
                }
                C0103d.V(c0809h10, c0127p, qVarD6);
                i(str, null, null, c0127p, i9 & 14, 6);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar3, 5));
                qVar2 = nVar3;
                G.M.b(str2, null, aVar7.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar3.f5201h, c0127p, (i9 >> 3) & 14, 0, 65530);
                c0127p.q(true);
                c0127p.V(-540065951);
                if (str5 != null) {
                    t(str5, aVar3, null, null, null, false, c0127p, (i9 >> 9) & 126, 60);
                }
                c0127p.q(false);
                c0127p.q(true);
                aVar4 = aVar3;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new C0321x(str, str2, qVar2, str5, aVar4, i4, i5, 2);
            }
        }
        i12 = i6 | 3456;
        str4 = str3;
        i7 = i5 & 16;
        if (i7 != 0) {
            if ((i4 & 24576) == 0) {
                aVar2 = aVar;
                if (c0127p.i(aVar2)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i12 |= i8;
            }
            i9 = i12;
            if ((i9 & 9363) == 9362) {
                V.n nVar4 = V.n.f3688a;
                if (i13 != 0) {
                    str5 = null;
                } else {
                    str5 = str4;
                }
                if (i7 != 0) {
                    aVar3 = null;
                } else {
                    aVar3 = aVar2;
                }
                W1.b bVar4 = (W1.b) c0127p.l(W1.c.f5209d);
                W1.a aVar8 = (W1.a) c0127p.l(W1.c.f5208c);
                V.q qVarR4 = androidx.compose.foundation.layout.a.r(androidx.compose.foundation.layout.a.h(nVar4, 1.0f), 0.0f, 8, 0.0f, 12, 5);
                p072t.e0 e0VarB4 = p072t.d0.b(AbstractC0785i.f10864f, V.b.f3672o, c0127p, 54);
                i10 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N7 = c0127p.n();
                V.q qVarD7 = V.a.d(c0127p, qVarR4);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0809h c0809h11 = C0811j.f11351f;
                C0103d.V(c0809h11, c0127p, e0VarB4);
                C0809h c0809h12 = C0811j.f11350e;
                C0103d.V(c0809h12, c0127p, interfaceC0124n0N7);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i10, c0127p, i10, c0809h);
                } else {
                    p046m0.a.h(i10, c0127p, i10, c0809h);
                }
                C0809h c0809h13 = C0811j.f11349d;
                C0103d.V(c0809h13, c0127p, qVarD7);
                V.q qVarG4 = p072t.g0.f10851b.g(1.0f, true);
                C0798w c0798wA4 = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
                i11 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N8 = c0127p.n();
                V.q qVarD8 = V.a.d(c0127p, qVarG4);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h11, c0127p, c0798wA4);
                C0103d.V(c0809h12, c0127p, interfaceC0124n0N8);
                if (c0127p.f2058O) {
                    p046m0.a.h(i11, c0127p, i11, c0809h);
                } else {
                    p046m0.a.h(i11, c0127p, i11, c0809h);
                }
                C0103d.V(c0809h13, c0127p, qVarD8);
                i(str, null, null, c0127p, i9 & 14, 6);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar4, 5));
                qVar2 = nVar4;
                G.M.b(str2, null, aVar8.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar4.f5201h, c0127p, (i9 >> 3) & 14, 0, 65530);
                c0127p.q(true);
                c0127p.V(-540065951);
                if (str5 != null) {
                    t(str5, aVar3, null, null, null, false, c0127p, (i9 >> 9) & 126, 60);
                }
                c0127p.q(false);
                c0127p.q(true);
                aVar4 = aVar3;
            } else {
                V.n nVar5 = V.n.f3688a;
                if (i13 != 0) {
                    str5 = null;
                } else {
                    str5 = str4;
                }
                if (i7 != 0) {
                    aVar3 = null;
                } else {
                    aVar3 = aVar2;
                }
                W1.b bVar5 = (W1.b) c0127p.l(W1.c.f5209d);
                W1.a aVar9 = (W1.a) c0127p.l(W1.c.f5208c);
                V.q qVarR5 = androidx.compose.foundation.layout.a.r(androidx.compose.foundation.layout.a.h(nVar5, 1.0f), 0.0f, 8, 0.0f, 12, 5);
                p072t.e0 e0VarB5 = p072t.d0.b(AbstractC0785i.f10864f, V.b.f3672o, c0127p, 54);
                i10 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N9 = c0127p.n();
                V.q qVarD9 = V.a.d(c0127p, qVarR5);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0809h c0809h14 = C0811j.f11351f;
                C0103d.V(c0809h14, c0127p, e0VarB5);
                C0809h c0809h15 = C0811j.f11350e;
                C0103d.V(c0809h15, c0127p, interfaceC0124n0N9);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i10, c0127p, i10, c0809h);
                } else {
                    p046m0.a.h(i10, c0127p, i10, c0809h);
                }
                C0809h c0809h16 = C0811j.f11349d;
                C0103d.V(c0809h16, c0127p, qVarD9);
                V.q qVarG5 = p072t.g0.f10851b.g(1.0f, true);
                C0798w c0798wA5 = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
                i11 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N10 = c0127p.n();
                V.q qVarD10 = V.a.d(c0127p, qVarG5);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h14, c0127p, c0798wA5);
                C0103d.V(c0809h15, c0127p, interfaceC0124n0N10);
                if (c0127p.f2058O) {
                    p046m0.a.h(i11, c0127p, i11, c0809h);
                } else {
                    p046m0.a.h(i11, c0127p, i11, c0809h);
                }
                C0103d.V(c0809h16, c0127p, qVarD10);
                i(str, null, null, c0127p, i9 & 14, 6);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar5, 5));
                qVar2 = nVar5;
                G.M.b(str2, null, aVar9.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar5.f5201h, c0127p, (i9 >> 3) & 14, 0, 65530);
                c0127p.q(true);
                c0127p.V(-540065951);
                if (str5 != null) {
                    t(str5, aVar3, null, null, null, false, c0127p, (i9 >> 9) & 126, 60);
                }
                c0127p.q(false);
                c0127p.q(true);
                aVar4 = aVar3;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new C0321x(str, str2, qVar2, str5, aVar4, i4, i5, 2);
            }
        }
        i12 |= 24576;
        aVar2 = aVar;
        i9 = i12;
        if ((i9 & 9363) == 9362) {
            V.n nVar6 = V.n.f3688a;
            if (i13 != 0) {
                str5 = null;
            } else {
                str5 = str4;
            }
            if (i7 != 0) {
                aVar3 = null;
            } else {
                aVar3 = aVar2;
            }
            W1.b bVar6 = (W1.b) c0127p.l(W1.c.f5209d);
            W1.a aVar10 = (W1.a) c0127p.l(W1.c.f5208c);
            V.q qVarR6 = androidx.compose.foundation.layout.a.r(androidx.compose.foundation.layout.a.h(nVar6, 1.0f), 0.0f, 8, 0.0f, 12, 5);
            p072t.e0 e0VarB6 = p072t.d0.b(AbstractC0785i.f10864f, V.b.f3672o, c0127p, 54);
            i10 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N11 = c0127p.n();
            V.q qVarD11 = V.a.d(c0127p, qVarR6);
            InterfaceC0812k.f11355c.getClass();
            c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0809h c0809h17 = C0811j.f11351f;
            C0103d.V(c0809h17, c0127p, e0VarB6);
            C0809h c0809h18 = C0811j.f11350e;
            C0103d.V(c0809h18, c0127p, interfaceC0124n0N11);
            c0809h = C0811j.f11352g;
            if (c0127p.f2058O) {
                p046m0.a.h(i10, c0127p, i10, c0809h);
            } else {
                p046m0.a.h(i10, c0127p, i10, c0809h);
            }
            C0809h c0809h19 = C0811j.f11349d;
            C0103d.V(c0809h19, c0127p, qVarD11);
            V.q qVarG6 = p072t.g0.f10851b.g(1.0f, true);
            C0798w c0798wA6 = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
            i11 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N12 = c0127p.n();
            V.q qVarD12 = V.a.d(c0127p, qVarG6);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h17, c0127p, c0798wA6);
            C0103d.V(c0809h18, c0127p, interfaceC0124n0N12);
            if (c0127p.f2058O) {
                p046m0.a.h(i11, c0127p, i11, c0809h);
            } else {
                p046m0.a.h(i11, c0127p, i11, c0809h);
            }
            C0103d.V(c0809h19, c0127p, qVarD12);
            i(str, null, null, c0127p, i9 & 14, 6);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar6, 5));
            qVar2 = nVar6;
            G.M.b(str2, null, aVar10.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar6.f5201h, c0127p, (i9 >> 3) & 14, 0, 65530);
            c0127p.q(true);
            c0127p.V(-540065951);
            if (str5 != null) {
                t(str5, aVar3, null, null, null, false, c0127p, (i9 >> 9) & 126, 60);
            }
            c0127p.q(false);
            c0127p.q(true);
            aVar4 = aVar3;
        } else {
            V.n nVar7 = V.n.f3688a;
            if (i13 != 0) {
                str5 = null;
            } else {
                str5 = str4;
            }
            if (i7 != 0) {
                aVar3 = null;
            } else {
                aVar3 = aVar2;
            }
            W1.b bVar7 = (W1.b) c0127p.l(W1.c.f5209d);
            W1.a aVar11 = (W1.a) c0127p.l(W1.c.f5208c);
            V.q qVarR7 = androidx.compose.foundation.layout.a.r(androidx.compose.foundation.layout.a.h(nVar7, 1.0f), 0.0f, 8, 0.0f, 12, 5);
            p072t.e0 e0VarB7 = p072t.d0.b(AbstractC0785i.f10864f, V.b.f3672o, c0127p, 54);
            i10 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N13 = c0127p.n();
            V.q qVarD13 = V.a.d(c0127p, qVarR7);
            InterfaceC0812k.f11355c.getClass();
            c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0809h c0809h110 = C0811j.f11351f;
            C0103d.V(c0809h110, c0127p, e0VarB7);
            C0809h c0809h111 = C0811j.f11350e;
            C0103d.V(c0809h111, c0127p, interfaceC0124n0N13);
            c0809h = C0811j.f11352g;
            if (c0127p.f2058O) {
                p046m0.a.h(i10, c0127p, i10, c0809h);
            } else {
                p046m0.a.h(i10, c0127p, i10, c0809h);
            }
            C0809h c0809h112 = C0811j.f11349d;
            C0103d.V(c0809h112, c0127p, qVarD13);
            V.q qVarG7 = p072t.g0.f10851b.g(1.0f, true);
            C0798w c0798wA7 = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
            i11 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N14 = c0127p.n();
            V.q qVarD14 = V.a.d(c0127p, qVarG7);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h110, c0127p, c0798wA7);
            C0103d.V(c0809h111, c0127p, interfaceC0124n0N14);
            if (c0127p.f2058O) {
                p046m0.a.h(i11, c0127p, i11, c0809h);
            } else {
                p046m0.a.h(i11, c0127p, i11, c0809h);
            }
            C0103d.V(c0809h112, c0127p, qVarD14);
            i(str, null, null, c0127p, i9 & 14, 6);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar7, 5));
            qVar2 = nVar7;
            G.M.b(str2, null, aVar11.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar7.f5201h, c0127p, (i9 >> 3) & 14, 0, 65530);
            c0127p.q(true);
            c0127p.V(-540065951);
            if (str5 != null) {
                t(str5, aVar3, null, null, null, false, c0127p, (i9 >> 9) & 126, 60);
            }
            c0127p.q(false);
            c0127p.q(true);
            aVar4 = aVar3;
        }
        c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0321x(str, str2, qVar2, str5, aVar4, i4, i5, 2);
        }
    }

    public static final void s(final boolean z3, final V.q qVar, final long j4, final int i4, final float f4, final float f5, C0127p c0127p, final int i5) {
        int i6;
        c0127p.X(1520195727);
        if ((i5 & 6) == 0) {
            i6 = (c0127p.h(z3) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0127p.g(qVar) ? 32 : 16;
        }
        if ((i5 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i6 |= c0127p.f(j4) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= c0127p.e(i4) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i6 |= c0127p.d(f4) ? 16384 : 8192;
        }
        if ((196608 & i5) == 0) {
            i6 |= c0127p.d(f5) ? 131072 : androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((74899 & i6) == 74898 && c0127p.C()) {
            c0127p.Q();
        } else {
            V.q qVarU = androidx.compose.foundation.layout.a.u(qVar, (0.9f * f4 * (i4 - 1)) + (i4 * f4), f5);
            c0127p.V(1853615885);
            boolean z4 = ((57344 & i6) == 16384) | ((i6 & 7168) == 2048) | ((i6 & 14) == 4) | ((i6 & 896) == 256);
            Object objL = c0127p.L();
            if (z4 || objL == C0119l.f2024a) {
                D2.c cVar = new D2.c() { // from class: V1.k0
                    @Override // D2.c
                    public final Object invoke(Object obj) {
                        p015e0.d dVar = (p015e0.d) obj;
                        E2.l.e("$this$Canvas", dVar);
                        float fE = dVar.E(f4);
                        float f6 = fE * 0.9f;
                        float fB = p005b0.f.b(dVar.b());
                        for (int i7 = 0; i7 < i4; i7++) {
                            float f7 = (z3 ? 0.62f - ((i7 % 2) * 0.16f) : 0.32f + ((i7 % 2) * 0.1f)) * fB;
                            float f8 = fE / 2.0f;
                            p015e0.d.Q(dVar, j4, p000a.a.P((fE + f6) * i7, fB - f7), p3.d.m(fE, f7), p3.l.f(f8, f8), null, PsExtractor.VIDEO_STREAM_MASK);
                        }
                        return p064q2.y.f10150a;
                    }
                };
                c0127p.f0(cVar);
                objL = cVar;
            }
            c0127p.q(false);
            p016e1.f.a(qVarU, (D2.c) objL, c0127p, 0);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new D2.e() { // from class: V1.l0
                @Override // D2.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    C0.s(z3, qVar, j4, i4, f4, f5, (C0127p) obj, C0103d.Z(i5 | 1));
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:36:0x006a  */
    /* JADX WARN: Code duplicated, block: B:37:0x006d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:46:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086  */
    /* JADX WARN: Code duplicated, block: B:49:0x0089  */
    /* JADX WARN: Code duplicated, block: B:53:0x0096  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:74:0x0113  */
    /* JADX WARN: Code duplicated, block: B:75:0x0117  */
    /* JADX WARN: Code duplicated, block: B:78:0x012a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0138  */
    /* JADX WARN: Code duplicated, block: B:83:0x014a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x014c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0150  */
    /* JADX WARN: Code duplicated, block: B:88:0x016c  */
    /* JADX WARN: Code duplicated, block: B:91:0x019d  */
    /* JADX WARN: Code duplicated, block: B:93:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:97:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    public static final void t(String str, D2.a aVar, V.q qVar, C0621f c0621f, C0518u c0518u, boolean z3, C0127p c0127p, int i4, int i5) {
        int i6;
        C0621f c0621f2;
        int i7;
        C0518u c0518u2;
        int i8;
        int i9;
        boolean z4;
        int i10;
        int i11;
        V.n nVar;
        C0621f c0621f3;
        C0518u c0518u3;
        boolean z5;
        W1.a aVar2;
        float f4;
        int i12;
        C0810i c0810i;
        C0809h c0809h;
        long j4;
        C0621f c0621f4;
        boolean z6;
        C0518u c0518u4;
        V.q qVar2;
        long j5;
        C0133s0 c0133s0U;
        E2.l.e("text", str);
        E2.l.e("onClick", aVar);
        c0127p.X(-1004274688);
        if ((i4 & 6) == 0) {
            i6 = (c0127p.g(str) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= c0127p.i(aVar) ? 32 : 16;
        }
        int i13 = i6 | RendererCapabilities.DECODER_SUPPORT_MASK;
        int i14 = i5 & 8;
        if (i14 == 0) {
            if ((i4 & 3072) == 0) {
                c0621f2 = c0621f;
                i13 |= c0127p.g(c0621f2) ? 2048 : 1024;
            }
            i7 = i5 & 16;
            if (i7 != 0) {
                if ((i4 & 24576) == 0) {
                    c0518u2 = c0518u;
                    if (c0127p.g(c0518u2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i13 |= i8;
                }
                i9 = i5 & 32;
                if (i9 != 0) {
                    if ((196608 & i4) == 0) {
                        z4 = z3;
                        if (c0127p.h(z4)) {
                            i10 = 131072;
                        } else {
                            i10 = androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i13 |= i10;
                    }
                    i11 = i13;
                    if ((74899 & i11) == 74898 || !c0127p.C()) {
                        nVar = V.n.f3688a;
                        if (i14 != 0) {
                            c0621f3 = null;
                        } else {
                            c0621f3 = c0621f2;
                        }
                        if (i7 != 0) {
                            c0518u3 = null;
                        } else {
                            c0518u3 = c0518u2;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                        if (z5) {
                            f4 = 1.0f;
                        } else {
                            f4 = 0.4f;
                        }
                        float f5 = 6;
                        V.q qVarO = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(G2.a.n(p3.l.p(nVar, f4), p086x.e.a(10)), z5, null, null, aVar, 6), f5, f5);
                        p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.h(f5), V.b.f3671n, c0127p, 54);
                        i12 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
                        V.q qVarD = V.a.d(c0127p, qVarO);
                        InterfaceC0812k.f11355c.getClass();
                        c0810i = C0811j.f11347b;
                        c0127p.Z();
                        if (c0127p.f2058O) {
                            c0127p.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(C0811j.f11351f, c0127p, e0VarB);
                        C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
                        c0809h = C0811j.f11352g;
                        if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i12))) {
                            p046m0.a.h(i12, c0127p, i12, c0809h);
                        }
                        C0103d.V(C0811j.f11349d, c0127p, qVarD);
                        c0127p.V(-1662139619);
                        if (c0621f3 != null) {
                            if (c0518u3 != null) {
                                j5 = c0518u3.f7301a;
                            } else {
                                j5 = aVar2.f5179h;
                            }
                            AbstractC0078n.a(c0621f3, null, androidx.compose.foundation.layout.a.t(nVar, 14), j5, c0127p, ((i11 >> 9) & 14) | 432);
                        }
                        c0127p.q(false);
                        D0.J jB = D0.J.b(((W1.b) c0127p.l(W1.c.f5209d)).f5205l, 0L, p3.l.L(12.5d), I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209);
                        if (c0518u3 != null) {
                            j4 = c0518u3.f7301a;
                        } else {
                            j4 = aVar2.f5179h;
                        }
                        G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, jB, c0127p, i11 & 14, 3072, 57338);
                        c0127p.q(true);
                        c0621f4 = c0621f3;
                        z6 = z5;
                        c0518u4 = c0518u3;
                        qVar2 = nVar;
                    } else {
                        c0127p.Q();
                        qVar2 = qVar;
                        c0621f4 = c0621f2;
                        c0518u4 = c0518u2;
                        z6 = z4;
                    }
                    c0133s0U = c0127p.u();
                    if (c0133s0U != null) {
                        c0133s0U.f2101d = new C0218c0(str, aVar, qVar2, c0621f4, c0518u4, z6, i4, i5);
                    }
                }
                i13 |= 196608;
                z4 = z3;
                i11 = i13;
                if ((74899 & i11) == 74898) {
                    nVar = V.n.f3688a;
                    if (i14 != 0) {
                        c0621f3 = null;
                    } else {
                        c0621f3 = c0621f2;
                    }
                    if (i7 != 0) {
                        c0518u3 = null;
                    } else {
                        c0518u3 = c0518u2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    if (z5) {
                        f4 = 1.0f;
                    } else {
                        f4 = 0.4f;
                    }
                    float f6 = 6;
                    V.q qVarO2 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(G2.a.n(p3.l.p(nVar, f4), p086x.e.a(10)), z5, null, null, aVar, 6), f6, f6);
                    p072t.e0 e0VarB2 = p072t.d0.b(AbstractC0785i.h(f6), V.b.f3671n, c0127p, 54);
                    i12 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                    V.q qVarD2 = V.a.d(c0127p, qVarO2);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, e0VarB2);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N2);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i12, c0127p, i12, c0809h);
                    } else {
                        p046m0.a.h(i12, c0127p, i12, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD2);
                    c0127p.V(-1662139619);
                    if (c0621f3 != null) {
                        if (c0518u3 != null) {
                            j5 = c0518u3.f7301a;
                        } else {
                            j5 = aVar2.f5179h;
                        }
                        AbstractC0078n.a(c0621f3, null, androidx.compose.foundation.layout.a.t(nVar, 14), j5, c0127p, ((i11 >> 9) & 14) | 432);
                    }
                    c0127p.q(false);
                    D0.J jB2 = D0.J.b(((W1.b) c0127p.l(W1.c.f5209d)).f5205l, 0L, p3.l.L(12.5d), I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209);
                    if (c0518u3 != null) {
                        j4 = c0518u3.f7301a;
                    } else {
                        j4 = aVar2.f5179h;
                    }
                    G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, jB2, c0127p, i11 & 14, 3072, 57338);
                    c0127p.q(true);
                    c0621f4 = c0621f3;
                    z6 = z5;
                    c0518u4 = c0518u3;
                    qVar2 = nVar;
                } else {
                    nVar = V.n.f3688a;
                    if (i14 != 0) {
                        c0621f3 = null;
                    } else {
                        c0621f3 = c0621f2;
                    }
                    if (i7 != 0) {
                        c0518u3 = null;
                    } else {
                        c0518u3 = c0518u2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    if (z5) {
                        f4 = 1.0f;
                    } else {
                        f4 = 0.4f;
                    }
                    float f7 = 6;
                    V.q qVarO3 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(G2.a.n(p3.l.p(nVar, f4), p086x.e.a(10)), z5, null, null, aVar, 6), f7, f7);
                    p072t.e0 e0VarB3 = p072t.d0.b(AbstractC0785i.h(f7), V.b.f3671n, c0127p, 54);
                    i12 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
                    V.q qVarD3 = V.a.d(c0127p, qVarO3);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, e0VarB3);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N3);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i12, c0127p, i12, c0809h);
                    } else {
                        p046m0.a.h(i12, c0127p, i12, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD3);
                    c0127p.V(-1662139619);
                    if (c0621f3 != null) {
                        if (c0518u3 != null) {
                            j5 = c0518u3.f7301a;
                        } else {
                            j5 = aVar2.f5179h;
                        }
                        AbstractC0078n.a(c0621f3, null, androidx.compose.foundation.layout.a.t(nVar, 14), j5, c0127p, ((i11 >> 9) & 14) | 432);
                    }
                    c0127p.q(false);
                    D0.J jB3 = D0.J.b(((W1.b) c0127p.l(W1.c.f5209d)).f5205l, 0L, p3.l.L(12.5d), I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209);
                    if (c0518u3 != null) {
                        j4 = c0518u3.f7301a;
                    } else {
                        j4 = aVar2.f5179h;
                    }
                    G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, jB3, c0127p, i11 & 14, 3072, 57338);
                    c0127p.q(true);
                    c0621f4 = c0621f3;
                    z6 = z5;
                    c0518u4 = c0518u3;
                    qVar2 = nVar;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new C0218c0(str, aVar, qVar2, c0621f4, c0518u4, z6, i4, i5);
                }
            }
            i13 |= 24576;
            c0518u2 = c0518u;
            i9 = i5 & 32;
            if (i9 != 0) {
                if ((196608 & i4) == 0) {
                    z4 = z3;
                    if (c0127p.h(z4)) {
                        i10 = 131072;
                    } else {
                        i10 = androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i13 |= i10;
                }
                i11 = i13;
                if ((74899 & i11) == 74898) {
                    nVar = V.n.f3688a;
                    if (i14 != 0) {
                        c0621f3 = null;
                    } else {
                        c0621f3 = c0621f2;
                    }
                    if (i7 != 0) {
                        c0518u3 = null;
                    } else {
                        c0518u3 = c0518u2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    if (z5) {
                        f4 = 1.0f;
                    } else {
                        f4 = 0.4f;
                    }
                    float f8 = 6;
                    V.q qVarO4 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(G2.a.n(p3.l.p(nVar, f4), p086x.e.a(10)), z5, null, null, aVar, 6), f8, f8);
                    p072t.e0 e0VarB4 = p072t.d0.b(AbstractC0785i.h(f8), V.b.f3671n, c0127p, 54);
                    i12 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N4 = c0127p.n();
                    V.q qVarD4 = V.a.d(c0127p, qVarO4);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, e0VarB4);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N4);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i12, c0127p, i12, c0809h);
                    } else {
                        p046m0.a.h(i12, c0127p, i12, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD4);
                    c0127p.V(-1662139619);
                    if (c0621f3 != null) {
                        if (c0518u3 != null) {
                            j5 = c0518u3.f7301a;
                        } else {
                            j5 = aVar2.f5179h;
                        }
                        AbstractC0078n.a(c0621f3, null, androidx.compose.foundation.layout.a.t(nVar, 14), j5, c0127p, ((i11 >> 9) & 14) | 432);
                    }
                    c0127p.q(false);
                    D0.J jB4 = D0.J.b(((W1.b) c0127p.l(W1.c.f5209d)).f5205l, 0L, p3.l.L(12.5d), I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209);
                    if (c0518u3 != null) {
                        j4 = c0518u3.f7301a;
                    } else {
                        j4 = aVar2.f5179h;
                    }
                    G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, jB4, c0127p, i11 & 14, 3072, 57338);
                    c0127p.q(true);
                    c0621f4 = c0621f3;
                    z6 = z5;
                    c0518u4 = c0518u3;
                    qVar2 = nVar;
                } else {
                    nVar = V.n.f3688a;
                    if (i14 != 0) {
                        c0621f3 = null;
                    } else {
                        c0621f3 = c0621f2;
                    }
                    if (i7 != 0) {
                        c0518u3 = null;
                    } else {
                        c0518u3 = c0518u2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    if (z5) {
                        f4 = 1.0f;
                    } else {
                        f4 = 0.4f;
                    }
                    float f9 = 6;
                    V.q qVarO5 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(G2.a.n(p3.l.p(nVar, f4), p086x.e.a(10)), z5, null, null, aVar, 6), f9, f9);
                    p072t.e0 e0VarB5 = p072t.d0.b(AbstractC0785i.h(f9), V.b.f3671n, c0127p, 54);
                    i12 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N5 = c0127p.n();
                    V.q qVarD5 = V.a.d(c0127p, qVarO5);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, e0VarB5);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N5);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i12, c0127p, i12, c0809h);
                    } else {
                        p046m0.a.h(i12, c0127p, i12, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD5);
                    c0127p.V(-1662139619);
                    if (c0621f3 != null) {
                        if (c0518u3 != null) {
                            j5 = c0518u3.f7301a;
                        } else {
                            j5 = aVar2.f5179h;
                        }
                        AbstractC0078n.a(c0621f3, null, androidx.compose.foundation.layout.a.t(nVar, 14), j5, c0127p, ((i11 >> 9) & 14) | 432);
                    }
                    c0127p.q(false);
                    D0.J jB5 = D0.J.b(((W1.b) c0127p.l(W1.c.f5209d)).f5205l, 0L, p3.l.L(12.5d), I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209);
                    if (c0518u3 != null) {
                        j4 = c0518u3.f7301a;
                    } else {
                        j4 = aVar2.f5179h;
                    }
                    G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, jB5, c0127p, i11 & 14, 3072, 57338);
                    c0127p.q(true);
                    c0621f4 = c0621f3;
                    z6 = z5;
                    c0518u4 = c0518u3;
                    qVar2 = nVar;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new C0218c0(str, aVar, qVar2, c0621f4, c0518u4, z6, i4, i5);
                }
            }
            i13 |= 196608;
            z4 = z3;
            i11 = i13;
            if ((74899 & i11) == 74898) {
                nVar = V.n.f3688a;
                if (i14 != 0) {
                    c0621f3 = null;
                } else {
                    c0621f3 = c0621f2;
                }
                if (i7 != 0) {
                    c0518u3 = null;
                } else {
                    c0518u3 = c0518u2;
                }
                if (i9 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                if (z5) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.4f;
                }
                float f10 = 6;
                V.q qVarO6 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(G2.a.n(p3.l.p(nVar, f4), p086x.e.a(10)), z5, null, null, aVar, 6), f10, f10);
                p072t.e0 e0VarB6 = p072t.d0.b(AbstractC0785i.h(f10), V.b.f3671n, c0127p, 54);
                i12 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N6 = c0127p.n();
                V.q qVarD6 = V.a.d(c0127p, qVarO6);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, e0VarB6);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N6);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i12, c0127p, i12, c0809h);
                } else {
                    p046m0.a.h(i12, c0127p, i12, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD6);
                c0127p.V(-1662139619);
                if (c0621f3 != null) {
                    if (c0518u3 != null) {
                        j5 = c0518u3.f7301a;
                    } else {
                        j5 = aVar2.f5179h;
                    }
                    AbstractC0078n.a(c0621f3, null, androidx.compose.foundation.layout.a.t(nVar, 14), j5, c0127p, ((i11 >> 9) & 14) | 432);
                }
                c0127p.q(false);
                D0.J jB6 = D0.J.b(((W1.b) c0127p.l(W1.c.f5209d)).f5205l, 0L, p3.l.L(12.5d), I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209);
                if (c0518u3 != null) {
                    j4 = c0518u3.f7301a;
                } else {
                    j4 = aVar2.f5179h;
                }
                G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, jB6, c0127p, i11 & 14, 3072, 57338);
                c0127p.q(true);
                c0621f4 = c0621f3;
                z6 = z5;
                c0518u4 = c0518u3;
                qVar2 = nVar;
            } else {
                nVar = V.n.f3688a;
                if (i14 != 0) {
                    c0621f3 = null;
                } else {
                    c0621f3 = c0621f2;
                }
                if (i7 != 0) {
                    c0518u3 = null;
                } else {
                    c0518u3 = c0518u2;
                }
                if (i9 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                if (z5) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.4f;
                }
                float f11 = 6;
                V.q qVarO7 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(G2.a.n(p3.l.p(nVar, f4), p086x.e.a(10)), z5, null, null, aVar, 6), f11, f11);
                p072t.e0 e0VarB7 = p072t.d0.b(AbstractC0785i.h(f11), V.b.f3671n, c0127p, 54);
                i12 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N7 = c0127p.n();
                V.q qVarD7 = V.a.d(c0127p, qVarO7);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, e0VarB7);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N7);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i12, c0127p, i12, c0809h);
                } else {
                    p046m0.a.h(i12, c0127p, i12, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD7);
                c0127p.V(-1662139619);
                if (c0621f3 != null) {
                    if (c0518u3 != null) {
                        j5 = c0518u3.f7301a;
                    } else {
                        j5 = aVar2.f5179h;
                    }
                    AbstractC0078n.a(c0621f3, null, androidx.compose.foundation.layout.a.t(nVar, 14), j5, c0127p, ((i11 >> 9) & 14) | 432);
                }
                c0127p.q(false);
                D0.J jB7 = D0.J.b(((W1.b) c0127p.l(W1.c.f5209d)).f5205l, 0L, p3.l.L(12.5d), I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209);
                if (c0518u3 != null) {
                    j4 = c0518u3.f7301a;
                } else {
                    j4 = aVar2.f5179h;
                }
                G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, jB7, c0127p, i11 & 14, 3072, 57338);
                c0127p.q(true);
                c0621f4 = c0621f3;
                z6 = z5;
                c0518u4 = c0518u3;
                qVar2 = nVar;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new C0218c0(str, aVar, qVar2, c0621f4, c0518u4, z6, i4, i5);
            }
        }
        i13 = i6 | 3456;
        c0621f2 = c0621f;
        i7 = i5 & 16;
        if (i7 != 0) {
            if ((i4 & 24576) == 0) {
                c0518u2 = c0518u;
                if (c0127p.g(c0518u2)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i13 |= i8;
            }
            i9 = i5 & 32;
            if (i9 != 0) {
                if ((196608 & i4) == 0) {
                    z4 = z3;
                    if (c0127p.h(z4)) {
                        i10 = 131072;
                    } else {
                        i10 = androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i13 |= i10;
                }
                i11 = i13;
                if ((74899 & i11) == 74898) {
                    nVar = V.n.f3688a;
                    if (i14 != 0) {
                        c0621f3 = null;
                    } else {
                        c0621f3 = c0621f2;
                    }
                    if (i7 != 0) {
                        c0518u3 = null;
                    } else {
                        c0518u3 = c0518u2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    if (z5) {
                        f4 = 1.0f;
                    } else {
                        f4 = 0.4f;
                    }
                    float f12 = 6;
                    V.q qVarO8 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(G2.a.n(p3.l.p(nVar, f4), p086x.e.a(10)), z5, null, null, aVar, 6), f12, f12);
                    p072t.e0 e0VarB8 = p072t.d0.b(AbstractC0785i.h(f12), V.b.f3671n, c0127p, 54);
                    i12 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N8 = c0127p.n();
                    V.q qVarD8 = V.a.d(c0127p, qVarO8);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, e0VarB8);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N8);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i12, c0127p, i12, c0809h);
                    } else {
                        p046m0.a.h(i12, c0127p, i12, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD8);
                    c0127p.V(-1662139619);
                    if (c0621f3 != null) {
                        if (c0518u3 != null) {
                            j5 = c0518u3.f7301a;
                        } else {
                            j5 = aVar2.f5179h;
                        }
                        AbstractC0078n.a(c0621f3, null, androidx.compose.foundation.layout.a.t(nVar, 14), j5, c0127p, ((i11 >> 9) & 14) | 432);
                    }
                    c0127p.q(false);
                    D0.J jB8 = D0.J.b(((W1.b) c0127p.l(W1.c.f5209d)).f5205l, 0L, p3.l.L(12.5d), I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209);
                    if (c0518u3 != null) {
                        j4 = c0518u3.f7301a;
                    } else {
                        j4 = aVar2.f5179h;
                    }
                    G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, jB8, c0127p, i11 & 14, 3072, 57338);
                    c0127p.q(true);
                    c0621f4 = c0621f3;
                    z6 = z5;
                    c0518u4 = c0518u3;
                    qVar2 = nVar;
                } else {
                    nVar = V.n.f3688a;
                    if (i14 != 0) {
                        c0621f3 = null;
                    } else {
                        c0621f3 = c0621f2;
                    }
                    if (i7 != 0) {
                        c0518u3 = null;
                    } else {
                        c0518u3 = c0518u2;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    if (z5) {
                        f4 = 1.0f;
                    } else {
                        f4 = 0.4f;
                    }
                    float f13 = 6;
                    V.q qVarO9 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(G2.a.n(p3.l.p(nVar, f4), p086x.e.a(10)), z5, null, null, aVar, 6), f13, f13);
                    p072t.e0 e0VarB9 = p072t.d0.b(AbstractC0785i.h(f13), V.b.f3671n, c0127p, 54);
                    i12 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N9 = c0127p.n();
                    V.q qVarD9 = V.a.d(c0127p, qVarO9);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, e0VarB9);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N9);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i12, c0127p, i12, c0809h);
                    } else {
                        p046m0.a.h(i12, c0127p, i12, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD9);
                    c0127p.V(-1662139619);
                    if (c0621f3 != null) {
                        if (c0518u3 != null) {
                            j5 = c0518u3.f7301a;
                        } else {
                            j5 = aVar2.f5179h;
                        }
                        AbstractC0078n.a(c0621f3, null, androidx.compose.foundation.layout.a.t(nVar, 14), j5, c0127p, ((i11 >> 9) & 14) | 432);
                    }
                    c0127p.q(false);
                    D0.J jB9 = D0.J.b(((W1.b) c0127p.l(W1.c.f5209d)).f5205l, 0L, p3.l.L(12.5d), I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209);
                    if (c0518u3 != null) {
                        j4 = c0518u3.f7301a;
                    } else {
                        j4 = aVar2.f5179h;
                    }
                    G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, jB9, c0127p, i11 & 14, 3072, 57338);
                    c0127p.q(true);
                    c0621f4 = c0621f3;
                    z6 = z5;
                    c0518u4 = c0518u3;
                    qVar2 = nVar;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new C0218c0(str, aVar, qVar2, c0621f4, c0518u4, z6, i4, i5);
                }
            }
            i13 |= 196608;
            z4 = z3;
            i11 = i13;
            if ((74899 & i11) == 74898) {
                nVar = V.n.f3688a;
                if (i14 != 0) {
                    c0621f3 = null;
                } else {
                    c0621f3 = c0621f2;
                }
                if (i7 != 0) {
                    c0518u3 = null;
                } else {
                    c0518u3 = c0518u2;
                }
                if (i9 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                if (z5) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.4f;
                }
                float f14 = 6;
                V.q qVarO10 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(G2.a.n(p3.l.p(nVar, f4), p086x.e.a(10)), z5, null, null, aVar, 6), f14, f14);
                p072t.e0 e0VarB10 = p072t.d0.b(AbstractC0785i.h(f14), V.b.f3671n, c0127p, 54);
                i12 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N10 = c0127p.n();
                V.q qVarD10 = V.a.d(c0127p, qVarO10);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, e0VarB10);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N10);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i12, c0127p, i12, c0809h);
                } else {
                    p046m0.a.h(i12, c0127p, i12, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD10);
                c0127p.V(-1662139619);
                if (c0621f3 != null) {
                    if (c0518u3 != null) {
                        j5 = c0518u3.f7301a;
                    } else {
                        j5 = aVar2.f5179h;
                    }
                    AbstractC0078n.a(c0621f3, null, androidx.compose.foundation.layout.a.t(nVar, 14), j5, c0127p, ((i11 >> 9) & 14) | 432);
                }
                c0127p.q(false);
                D0.J jB10 = D0.J.b(((W1.b) c0127p.l(W1.c.f5209d)).f5205l, 0L, p3.l.L(12.5d), I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209);
                if (c0518u3 != null) {
                    j4 = c0518u3.f7301a;
                } else {
                    j4 = aVar2.f5179h;
                }
                G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, jB10, c0127p, i11 & 14, 3072, 57338);
                c0127p.q(true);
                c0621f4 = c0621f3;
                z6 = z5;
                c0518u4 = c0518u3;
                qVar2 = nVar;
            } else {
                nVar = V.n.f3688a;
                if (i14 != 0) {
                    c0621f3 = null;
                } else {
                    c0621f3 = c0621f2;
                }
                if (i7 != 0) {
                    c0518u3 = null;
                } else {
                    c0518u3 = c0518u2;
                }
                if (i9 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                if (z5) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.4f;
                }
                float f15 = 6;
                V.q qVarO11 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(G2.a.n(p3.l.p(nVar, f4), p086x.e.a(10)), z5, null, null, aVar, 6), f15, f15);
                p072t.e0 e0VarB11 = p072t.d0.b(AbstractC0785i.h(f15), V.b.f3671n, c0127p, 54);
                i12 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N11 = c0127p.n();
                V.q qVarD11 = V.a.d(c0127p, qVarO11);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, e0VarB11);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N11);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i12, c0127p, i12, c0809h);
                } else {
                    p046m0.a.h(i12, c0127p, i12, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD11);
                c0127p.V(-1662139619);
                if (c0621f3 != null) {
                    if (c0518u3 != null) {
                        j5 = c0518u3.f7301a;
                    } else {
                        j5 = aVar2.f5179h;
                    }
                    AbstractC0078n.a(c0621f3, null, androidx.compose.foundation.layout.a.t(nVar, 14), j5, c0127p, ((i11 >> 9) & 14) | 432);
                }
                c0127p.q(false);
                D0.J jB11 = D0.J.b(((W1.b) c0127p.l(W1.c.f5209d)).f5205l, 0L, p3.l.L(12.5d), I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209);
                if (c0518u3 != null) {
                    j4 = c0518u3.f7301a;
                } else {
                    j4 = aVar2.f5179h;
                }
                G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, jB11, c0127p, i11 & 14, 3072, 57338);
                c0127p.q(true);
                c0621f4 = c0621f3;
                z6 = z5;
                c0518u4 = c0518u3;
                qVar2 = nVar;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new C0218c0(str, aVar, qVar2, c0621f4, c0518u4, z6, i4, i5);
            }
        }
        i13 |= 24576;
        c0518u2 = c0518u;
        i9 = i5 & 32;
        if (i9 != 0) {
            if ((196608 & i4) == 0) {
                z4 = z3;
                if (c0127p.h(z4)) {
                    i10 = 131072;
                } else {
                    i10 = androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i13 |= i10;
            }
            i11 = i13;
            if ((74899 & i11) == 74898) {
                nVar = V.n.f3688a;
                if (i14 != 0) {
                    c0621f3 = null;
                } else {
                    c0621f3 = c0621f2;
                }
                if (i7 != 0) {
                    c0518u3 = null;
                } else {
                    c0518u3 = c0518u2;
                }
                if (i9 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                if (z5) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.4f;
                }
                float f16 = 6;
                V.q qVarO12 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(G2.a.n(p3.l.p(nVar, f4), p086x.e.a(10)), z5, null, null, aVar, 6), f16, f16);
                p072t.e0 e0VarB12 = p072t.d0.b(AbstractC0785i.h(f16), V.b.f3671n, c0127p, 54);
                i12 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N12 = c0127p.n();
                V.q qVarD12 = V.a.d(c0127p, qVarO12);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, e0VarB12);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N12);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i12, c0127p, i12, c0809h);
                } else {
                    p046m0.a.h(i12, c0127p, i12, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD12);
                c0127p.V(-1662139619);
                if (c0621f3 != null) {
                    if (c0518u3 != null) {
                        j5 = c0518u3.f7301a;
                    } else {
                        j5 = aVar2.f5179h;
                    }
                    AbstractC0078n.a(c0621f3, null, androidx.compose.foundation.layout.a.t(nVar, 14), j5, c0127p, ((i11 >> 9) & 14) | 432);
                }
                c0127p.q(false);
                D0.J jB12 = D0.J.b(((W1.b) c0127p.l(W1.c.f5209d)).f5205l, 0L, p3.l.L(12.5d), I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209);
                if (c0518u3 != null) {
                    j4 = c0518u3.f7301a;
                } else {
                    j4 = aVar2.f5179h;
                }
                G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, jB12, c0127p, i11 & 14, 3072, 57338);
                c0127p.q(true);
                c0621f4 = c0621f3;
                z6 = z5;
                c0518u4 = c0518u3;
                qVar2 = nVar;
            } else {
                nVar = V.n.f3688a;
                if (i14 != 0) {
                    c0621f3 = null;
                } else {
                    c0621f3 = c0621f2;
                }
                if (i7 != 0) {
                    c0518u3 = null;
                } else {
                    c0518u3 = c0518u2;
                }
                if (i9 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                if (z5) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.4f;
                }
                float f17 = 6;
                V.q qVarO13 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(G2.a.n(p3.l.p(nVar, f4), p086x.e.a(10)), z5, null, null, aVar, 6), f17, f17);
                p072t.e0 e0VarB13 = p072t.d0.b(AbstractC0785i.h(f17), V.b.f3671n, c0127p, 54);
                i12 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N13 = c0127p.n();
                V.q qVarD13 = V.a.d(c0127p, qVarO13);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, e0VarB13);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N13);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i12, c0127p, i12, c0809h);
                } else {
                    p046m0.a.h(i12, c0127p, i12, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD13);
                c0127p.V(-1662139619);
                if (c0621f3 != null) {
                    if (c0518u3 != null) {
                        j5 = c0518u3.f7301a;
                    } else {
                        j5 = aVar2.f5179h;
                    }
                    AbstractC0078n.a(c0621f3, null, androidx.compose.foundation.layout.a.t(nVar, 14), j5, c0127p, ((i11 >> 9) & 14) | 432);
                }
                c0127p.q(false);
                D0.J jB13 = D0.J.b(((W1.b) c0127p.l(W1.c.f5209d)).f5205l, 0L, p3.l.L(12.5d), I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209);
                if (c0518u3 != null) {
                    j4 = c0518u3.f7301a;
                } else {
                    j4 = aVar2.f5179h;
                }
                G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, jB13, c0127p, i11 & 14, 3072, 57338);
                c0127p.q(true);
                c0621f4 = c0621f3;
                z6 = z5;
                c0518u4 = c0518u3;
                qVar2 = nVar;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new C0218c0(str, aVar, qVar2, c0621f4, c0518u4, z6, i4, i5);
            }
        }
        i13 |= 196608;
        z4 = z3;
        i11 = i13;
        if ((74899 & i11) == 74898) {
            nVar = V.n.f3688a;
            if (i14 != 0) {
                c0621f3 = null;
            } else {
                c0621f3 = c0621f2;
            }
            if (i7 != 0) {
                c0518u3 = null;
            } else {
                c0518u3 = c0518u2;
            }
            if (i9 != 0) {
                z5 = true;
            } else {
                z5 = z4;
            }
            aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
            if (z5) {
                f4 = 1.0f;
            } else {
                f4 = 0.4f;
            }
            float f18 = 6;
            V.q qVarO14 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(G2.a.n(p3.l.p(nVar, f4), p086x.e.a(10)), z5, null, null, aVar, 6), f18, f18);
            p072t.e0 e0VarB14 = p072t.d0.b(AbstractC0785i.h(f18), V.b.f3671n, c0127p, 54);
            i12 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N14 = c0127p.n();
            V.q qVarD14 = V.a.d(c0127p, qVarO14);
            InterfaceC0812k.f11355c.getClass();
            c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, e0VarB14);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N14);
            c0809h = C0811j.f11352g;
            if (c0127p.f2058O) {
                p046m0.a.h(i12, c0127p, i12, c0809h);
            } else {
                p046m0.a.h(i12, c0127p, i12, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD14);
            c0127p.V(-1662139619);
            if (c0621f3 != null) {
                if (c0518u3 != null) {
                    j5 = c0518u3.f7301a;
                } else {
                    j5 = aVar2.f5179h;
                }
                AbstractC0078n.a(c0621f3, null, androidx.compose.foundation.layout.a.t(nVar, 14), j5, c0127p, ((i11 >> 9) & 14) | 432);
            }
            c0127p.q(false);
            D0.J jB14 = D0.J.b(((W1.b) c0127p.l(W1.c.f5209d)).f5205l, 0L, p3.l.L(12.5d), I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209);
            if (c0518u3 != null) {
                j4 = c0518u3.f7301a;
            } else {
                j4 = aVar2.f5179h;
            }
            G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, jB14, c0127p, i11 & 14, 3072, 57338);
            c0127p.q(true);
            c0621f4 = c0621f3;
            z6 = z5;
            c0518u4 = c0518u3;
            qVar2 = nVar;
        } else {
            nVar = V.n.f3688a;
            if (i14 != 0) {
                c0621f3 = null;
            } else {
                c0621f3 = c0621f2;
            }
            if (i7 != 0) {
                c0518u3 = null;
            } else {
                c0518u3 = c0518u2;
            }
            if (i9 != 0) {
                z5 = true;
            } else {
                z5 = z4;
            }
            aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
            if (z5) {
                f4 = 1.0f;
            } else {
                f4 = 0.4f;
            }
            float f19 = 6;
            V.q qVarO15 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(G2.a.n(p3.l.p(nVar, f4), p086x.e.a(10)), z5, null, null, aVar, 6), f19, f19);
            p072t.e0 e0VarB15 = p072t.d0.b(AbstractC0785i.h(f19), V.b.f3671n, c0127p, 54);
            i12 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N15 = c0127p.n();
            V.q qVarD15 = V.a.d(c0127p, qVarO15);
            InterfaceC0812k.f11355c.getClass();
            c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, e0VarB15);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N15);
            c0809h = C0811j.f11352g;
            if (c0127p.f2058O) {
                p046m0.a.h(i12, c0127p, i12, c0809h);
            } else {
                p046m0.a.h(i12, c0127p, i12, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD15);
            c0127p.V(-1662139619);
            if (c0621f3 != null) {
                if (c0518u3 != null) {
                    j5 = c0518u3.f7301a;
                } else {
                    j5 = aVar2.f5179h;
                }
                AbstractC0078n.a(c0621f3, null, androidx.compose.foundation.layout.a.t(nVar, 14), j5, c0127p, ((i11 >> 9) & 14) | 432);
            }
            c0127p.q(false);
            D0.J jB15 = D0.J.b(((W1.b) c0127p.l(W1.c.f5209d)).f5205l, 0L, p3.l.L(12.5d), I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209);
            if (c0518u3 != null) {
                j4 = c0518u3.f7301a;
            } else {
                j4 = aVar2.f5179h;
            }
            G.M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, jB15, c0127p, i11 & 14, 3072, 57338);
            c0127p.q(true);
            c0621f4 = c0621f3;
            z6 = z5;
            c0518u4 = c0518u3;
            qVar2 = nVar;
        }
        c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0218c0(str, aVar, qVar2, c0621f4, c0518u4, z6, i4, i5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:242:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:248:0x06e5  */
    /* JADX WARN: Code duplicated, block: B:252:0x06f1  */
    /* JADX WARN: Code duplicated, block: B:255:0x06f6  */
    /* JADX WARN: Code duplicated, block: B:259:0x0747  */
    /* JADX WARN: Code duplicated, block: B:266:0x0755  */
    /* JADX WARN: Code duplicated, block: B:268:0x0759  */
    /* JADX WARN: Code duplicated, block: B:274:0x0766  */
    /* JADX WARN: Code duplicated, block: B:277:0x076f  */
    /* JADX WARN: Code duplicated, block: B:278:0x0771  */
    /* JADX WARN: Code duplicated, block: B:281:0x077a  */
    /* JADX WARN: Code duplicated, block: B:282:0x077c  */
    /* JADX WARN: Code duplicated, block: B:285:0x0784 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:288:0x078d  */
    /* JADX WARN: Code duplicated, block: B:291:0x07d9  */
    public static final void u(final Track track, final int i4, final j4 j4Var, final S2 s3, final List list, V.q qVar, final boolean z3, final boolean z4, Integer num, final String str, D2.a aVar, C0127p c0127p, final int i5, final int i6, final int i7) {
        int i8;
        D2.a aVar2;
        int i9;
        Integer num2;
        boolean z5;
        int i10;
        int i11;
        long jC;
        C0127p c0127p2;
        W1.a aVar3;
        W1.b bVar;
        final V.q qVar2;
        boolean z6;
        S2 s4;
        int i12;
        boolean z7;
        char c4;
        long j4;
        Track track2;
        boolean z8;
        Object objL;
        J.W w3;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        Object objL2;
        boolean z14;
        long j5;
        final D2.a aVar4;
        E2.l.e("track", track);
        E2.l.e("state", j4Var);
        E2.l.e("vm", s3);
        E2.l.e("queue", list);
        c0127p.X(-443677558);
        if ((i5 & 6) == 0) {
            i8 = ((i5 & 8) == 0 ? c0127p.g(track) : c0127p.i(track) ? 4 : 2) | i5;
        } else {
            i8 = i5;
        }
        if ((i5 & 48) == 0) {
            i8 |= c0127p.e(i4) ? 32 : 16;
        }
        if ((i5 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i8 |= (i5 & 512) == 0 ? c0127p.g(j4Var) : c0127p.i(j4Var) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i8 |= (i5 & 4096) == 0 ? c0127p.g(s3) : c0127p.i(s3) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i8 |= c0127p.i(list) ? 16384 : 8192;
        }
        int i13 = i8 | 196608;
        if ((1572864 & i5) == 0) {
            i13 |= c0127p.h(z3) ? ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((i5 & 12582912) == 0) {
            i13 |= c0127p.h(z4) ? 8388608 : 4194304;
        }
        int i14 = i13 | 100663296;
        if ((i5 & 805306368) == 0) {
            i14 |= c0127p.g(str) ? androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE : 268435456;
        }
        int i15 = i7 & 1024;
        if (i15 != 0) {
            aVar2 = aVar;
            i9 = i6 | 6;
        } else {
            aVar2 = aVar;
            if ((i6 & 6) == 0) {
                i9 = i6 | (c0127p.i(aVar2) ? 4 : 2);
            } else {
                i9 = i6;
            }
        }
        if ((i14 & 306783379) == 306783378 && (i9 & 3) == 2 && c0127p.C()) {
            c0127p.Q();
            qVar2 = qVar;
            num2 = num;
            aVar4 = aVar2;
        } else {
            V.n nVar = V.n.f3688a;
            num2 = null;
            D2.a aVar5 = i15 != 0 ? null : aVar2;
            W1.a aVar6 = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar2 = (W1.b) c0127p.l(W1.c.f5209d);
            boolean zContains = j4Var.f4699d.getLikedTrackIds().contains(track.getId());
            final boolean zA = E2.l.a(j4Var.E, track.getId());
            boolean z15 = zA && j4Var.f4679F;
            List list2 = j4Var.f4702g;
            if (list2 != null && list2.isEmpty()) {
                z5 = false;
                break;
            }
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z5 = false;
                    break;
                } else if (E2.l.a(((DownloadRecord) it.next()).getTrackId(), track.getId())) {
                    z5 = true;
                    break;
                }
            }
            j4Var.f4705j.contains(track.getId());
            c0127p.V(1051881563);
            int i16 = i14 & 7168;
            int i17 = i14 & 14;
            boolean zH = ((3670016 & i14) == 1048576) | (i16 == 2048 || ((i14 & 4096) != 0 && c0127p.i(s3))) | (i17 == 4 || ((i14 & 8) != 0 && c0127p.i(track))) | c0127p.h(zA) | c0127p.i(list);
            Object objL3 = c0127p.L();
            J.W w4 = C0119l.f2024a;
            if (zH || objL3 == w4) {
                i10 = i14;
                i11 = 16;
                objL3 = new D2.a() { // from class: V1.n0
                    @Override // D2.a
                    public final Object a() {
                        boolean z16 = z3;
                        S2 s5 = s3;
                        Track track3 = track;
                        if (z16) {
                            S2.g0(s5, track3.getId());
                        } else if (zA) {
                            s5.f0();
                        } else {
                            s5.K(track3.getId(), list);
                        }
                        return p064q2.y.f10150a;
                    }
                };
                c0127p.f0(objL3);
            } else {
                i10 = i14;
                i11 = 16;
            }
            D2.a aVar7 = (D2.a) objL3;
            c0127p.q(false);
            float f4 = i11;
            V.q qVarN = G2.a.n(androidx.compose.foundation.layout.a.h(nVar, 1.0f), p086x.e.a(f4));
            if (zA) {
                jC = C0518u.c(aVar6.f5172a ? 0.35f : 0.6f, aVar6.f5181j);
            } else {
                jC = C0518u.f7298g;
            }
            V.q qVarF = androidx.compose.foundation.a.f(androidx.compose.foundation.a.b(qVarN, jC, AbstractC0514p.f7286a), false, null, null, aVar7, 7);
            float f5 = 8;
            V.q qVarO = androidx.compose.foundation.layout.a.o(qVarF, f5, 7);
            V.h hVar = V.b.f3671n;
            p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.f10859a, hVar, c0127p, 48);
            int i18 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            V.q qVarD = V.a.d(c0127p, qVarO);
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
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i18))) {
                p046m0.a.h(i18, c0127p, i18, c0809h3);
            }
            C0809h c0809h4 = C0811j.f11349d;
            C0103d.V(c0809h4, c0127p, qVarD);
            p072t.g0 g0Var = p072t.g0.f10851b;
            V.q qVarX = androidx.compose.foundation.layout.a.x(nVar, 26);
            p069s0.H hE = AbstractC0790n.e(V.b.f3665h, false);
            int i19 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
            V.q qVarD2 = V.a.d(c0127p, qVarX);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h, c0127p, hE);
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N2);
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i19))) {
                p046m0.a.h(i19, c0127p, i19, c0809h3);
            }
            C0103d.V(c0809h4, c0127p, qVarD2);
            if (zA) {
                c0127p.V(1723407766);
                c0127p2 = c0127p;
                aVar3 = aVar6;
                g(z15, null, 0L, 3, 2, 12, c0127p, 224256, 6);
                c0127p2.q(false);
                bVar = bVar2;
            } else {
                c0127p2 = c0127p;
                aVar3 = aVar6;
                c0127p2.V(1723523923);
                bVar = bVar2;
                G.M.b(N2.o.L0(2, String.valueOf(i4 + 1)), null, aVar3.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar2.f5198e, 0L, p3.l.L(10.5d), null, null, null, p3.l.L(0.5d), 0L, null, null, 16777085), c0127p, 0, 0, 65530);
                c0127p2.q(false);
            }
            c0127p2.q(true);
            float f6 = 6;
            AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.x(nVar, f6));
            float f7 = 12;
            p046m0.d.r(track, androidx.compose.foundation.layout.a.t(nVar, 46), f7, c0127p2, Track.$stable | 432 | i17);
            AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.x(nVar, f7));
            V.q qVarG = p072t.g0.f10851b.g(1.0f, true);
            C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p2, 0);
            int i20 = c0127p2.f2059P;
            InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
            V.q qVarD3 = V.a.d(c0127p2, qVarG);
            c0127p.Z();
            if (c0127p2.f2058O) {
                c0127p2.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h, c0127p2, c0798wA);
            C0103d.V(c0809h2, c0127p2, interfaceC0124n0N3);
            if (c0127p2.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i20))) {
                p046m0.a.h(i20, c0127p2, i20, c0809h3);
            }
            C0103d.V(c0809h4, c0127p2, qVarD3);
            p072t.e0 e0VarB2 = p072t.d0.b(AbstractC0785i.h(f6), hVar, c0127p2, 54);
            int i21 = c0127p2.f2059P;
            InterfaceC0124n0 interfaceC0124n0N4 = c0127p.n();
            V.q qVarD4 = V.a.d(c0127p2, nVar);
            c0127p.Z();
            if (c0127p2.f2058O) {
                c0127p2.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h, c0127p2, e0VarB2);
            C0103d.V(c0809h2, c0127p2, interfaceC0124n0N4);
            if (c0127p2.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i21))) {
                p046m0.a.h(i21, c0127p2, i21, c0809h3);
            }
            C0103d.V(c0809h4, c0127p2, qVarD4);
            qVar2 = nVar;
            G.M.b(track.getTitle(), g0Var.g(1.0f, false), zA ? aVar3.f5179h : aVar3.f5173b, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, D0.J.b(bVar.f5203j, 0L, p3.l.M(14), I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209), c0127p, 0, 3120, 55288);
            c0127p2.V(1735806019);
            if (track.getExplicit()) {
                z6 = false;
                h(c0127p2, 0);
            } else {
                z6 = false;
            }
            c0127p2.q(z6);
            c0127p2.V(1735807750);
            if (z5) {
                AbstractC0078n.a(E1.b.J(), null, androidx.compose.foundation.layout.a.t(qVar2, 13), aVar3.f5182k, c0127p, 432);
            }
            c0127p2.q(false);
            c0127p2.q(true);
            p072t.e0 e0VarB3 = p072t.d0.b(AbstractC0785i.h(5), hVar, c0127p2, 54);
            int i22 = c0127p2.f2059P;
            InterfaceC0124n0 interfaceC0124n0N5 = c0127p.n();
            V.q qVarD5 = V.a.d(c0127p2, qVar2);
            c0127p.Z();
            if (c0127p2.f2058O) {
                c0127p2.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h, c0127p2, e0VarB3);
            C0103d.V(c0809h2, c0127p2, interfaceC0124n0N5);
            if (c0127p2.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i22))) {
                p046m0.a.h(i22, c0127p2, i22, c0809h3);
            }
            C0103d.V(c0809h4, c0127p2, qVarD5);
            G.M.b(track.getArtistLineDisplay(), g0Var.g(1.0f, false), aVar3.f5174c, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, bVar.f5204k, c0127p, 0, 3120, 55288);
            c0127p2.V(1735826197);
            if (z4 && !N2.o.G0(track.getAlbumTitle()) && !E2.l.a(track.getAlbumTitle(), "Single")) {
                G.M.b("·", null, aVar3.f5176e, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar.f5204k, c0127p, 6, 0, 65530);
                G.M.b(track.getAlbumTitle(), g0Var.g(1.0f, false), aVar3.f5175d, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, bVar.f5204k, c0127p, 0, 3120, 55288);
            }
            c0127p2.q(false);
            c0127p2.q(true);
            c0127p2.q(true);
            c0127p2.V(1864336665);
            if (!w(c0127p)) {
                AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.x(qVar2, f5));
                G.M.b(ModelsKt.formatDuration(Integer.valueOf(track.getDurationSec())), null, aVar3.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar.f5198e, 0L, p3.l.L(10.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 0, 0, 65530);
            }
            c0127p2.q(false);
            AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.x(qVar2, 2));
            C0621f c0621fE = zContains ? p3.l.E() : p3.d.B();
            float f8 = 34;
            float f9 = 17;
            long j6 = aVar3.f5175d;
            long j7 = zContains ? aVar3.f5179h : j6;
            String str2 = zContains ? "Remove from Liked Songs" : "Add to Liked Songs";
            c0127p2.V(1864347901);
            if (i16 != 2048) {
                i12 = i10;
                s4 = s3;
                if ((i12 & 4096) == 0 || !c0127p2.i(s4)) {
                    c4 = 4;
                    z7 = false;
                }
                if (r43 != c4) {
                    j4 = j6;
                    track2 = track;
                    boolean z16 = (i12 & 8) == 0 && c0127p2.i(track2);
                    z8 = z16 | z7;
                    objL = c0127p.L();
                    if (z8) {
                        w3 = w4;
                    } else {
                        w3 = w4;
                        if (objL == w3) {
                        }
                        c0127p2.q(false);
                        Object obj = s4;
                        k(c0621fE, (D2.a) objL, null, str2, zContains, false, f8, f9, new C0518u(j7), false, c0127p, 819462144, 36);
                        C0621f c0621fN = E1.b.N();
                        float f10 = 18;
                        String str3 = "More options for " + track.getTitle();
                        c0127p2.V(1864360722);
                        if (i16 != 2048 || ((i12 & 4096) != 0 && c0127p2.i(obj))) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (i17 != 4 || ((i12 & 8) != 0 && c0127p2.i(track2))) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        boolean z17 = z9 | z10;
                        if ((234881024 & i12) == 67108864) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        boolean z18 = z17 | z11;
                        if ((1879048192 & i12) == 536870912) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        z13 = z18 | z12;
                        objL2 = c0127p.L();
                        if (!z13 || objL2 == w3) {
                            z14 = false;
                            C0278o0 c0278o0 = new C0278o0(s3, track, num2, str, 0);
                            c0127p2.f0(c0278o0);
                            objL2 = c0278o0;
                        } else {
                            z14 = false;
                        }
                        c0127p2.q(z14);
                        j5 = j4;
                        boolean z19 = z14;
                        k(c0621fN, (D2.a) objL2, null, str3, false, false, f8, f10, new C0518u(j4), false, c0127p, 819462144, 52);
                        c0127p2.V(1864370164);
                        if (aVar5 != null) {
                            k(p046m0.d.M(), aVar5, null, "Remove", false, false, 32, f4, new C0518u(j5), false, c0127p, ((i9 << 3) & 112) | 819465216, 52);
                        }
                        c0127p2.q(z19);
                        c0127p2.q(true);
                        aVar4 = aVar5;
                    }
                    objL = new P(s4, track2, 1);
                    c0127p2.f0(objL);
                    c0127p2.q(false);
                    Object obj2 = s4;
                    k(c0621fE, (D2.a) objL, null, str2, zContains, false, f8, f9, new C0518u(j7), false, c0127p, 819462144, 36);
                    C0621f c0621fN2 = E1.b.N();
                    float f11 = 18;
                    String str4 = "More options for " + track.getTitle();
                    c0127p2.V(1864360722);
                    if (i16 != 2048) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (i17 != 4) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    boolean z110 = z9 | z10;
                    if ((234881024 & i12) == 67108864) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    boolean z111 = z110 | z11;
                    if ((1879048192 & i12) == 536870912) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = z111 | z12;
                    objL2 = c0127p.L();
                    if (z13) {
                        z14 = false;
                        C0278o0 c0278o1 = new C0278o0(s3, track, num2, str, 0);
                        c0127p2.f0(c0278o1);
                        objL2 = c0278o1;
                    } else {
                        z14 = false;
                        C0278o0 c0278o2 = new C0278o0(s3, track, num2, str, 0);
                        c0127p2.f0(c0278o2);
                        objL2 = c0278o2;
                    }
                    c0127p2.q(z14);
                    j5 = j4;
                    boolean z112 = z14;
                    k(c0621fN2, (D2.a) objL2, null, str4, false, false, f8, f11, new C0518u(j4), false, c0127p, 819462144, 52);
                    c0127p2.V(1864370164);
                    if (aVar5 != null) {
                        k(p046m0.d.M(), aVar5, null, "Remove", false, false, 32, f4, new C0518u(j5), false, c0127p, ((i9 << 3) & 112) | 819465216, 52);
                    }
                    c0127p2.q(z112);
                    c0127p2.q(true);
                    aVar4 = aVar5;
                } else {
                    j4 = j6;
                    track2 = track;
                }
                z8 = z16 | z7;
                objL = c0127p.L();
                if (z8) {
                    w3 = w4;
                    if (objL == w3) {
                    }
                    c0127p2.q(false);
                    Object obj3 = s4;
                    k(c0621fE, (D2.a) objL, null, str2, zContains, false, f8, f9, new C0518u(j7), false, c0127p, 819462144, 36);
                    C0621f c0621fN3 = E1.b.N();
                    float f12 = 18;
                    String str5 = "More options for " + track.getTitle();
                    c0127p2.V(1864360722);
                    if (i16 != 2048) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (i17 != 4) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    boolean z113 = z9 | z10;
                    if ((234881024 & i12) == 67108864) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    boolean z114 = z113 | z11;
                    if ((1879048192 & i12) == 536870912) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = z114 | z12;
                    objL2 = c0127p.L();
                    if (z13) {
                        z14 = false;
                        C0278o0 c0278o3 = new C0278o0(s3, track, num2, str, 0);
                        c0127p2.f0(c0278o3);
                        objL2 = c0278o3;
                    } else {
                        z14 = false;
                        C0278o0 c0278o4 = new C0278o0(s3, track, num2, str, 0);
                        c0127p2.f0(c0278o4);
                        objL2 = c0278o4;
                    }
                    c0127p2.q(z14);
                    j5 = j4;
                    boolean z115 = z14;
                    k(c0621fN3, (D2.a) objL2, null, str5, false, false, f8, f12, new C0518u(j4), false, c0127p, 819462144, 52);
                    c0127p2.V(1864370164);
                    if (aVar5 != null) {
                        k(p046m0.d.M(), aVar5, null, "Remove", false, false, 32, f4, new C0518u(j5), false, c0127p, ((i9 << 3) & 112) | 819465216, 52);
                    }
                    c0127p2.q(z115);
                    c0127p2.q(true);
                    aVar4 = aVar5;
                } else {
                    w3 = w4;
                }
                objL = new P(s4, track2, 1);
                c0127p2.f0(objL);
                c0127p2.q(false);
                Object obj4 = s4;
                k(c0621fE, (D2.a) objL, null, str2, zContains, false, f8, f9, new C0518u(j7), false, c0127p, 819462144, 36);
                C0621f c0621fN4 = E1.b.N();
                float f13 = 18;
                String str6 = "More options for " + track.getTitle();
                c0127p2.V(1864360722);
                if (i16 != 2048) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (i17 != 4) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                boolean z116 = z9 | z10;
                if ((234881024 & i12) == 67108864) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z117 = z116 | z11;
                if ((1879048192 & i12) == 536870912) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z117 | z12;
                objL2 = c0127p.L();
                if (z13) {
                    z14 = false;
                    C0278o0 c0278o5 = new C0278o0(s3, track, num2, str, 0);
                    c0127p2.f0(c0278o5);
                    objL2 = c0278o5;
                } else {
                    z14 = false;
                    C0278o0 c0278o6 = new C0278o0(s3, track, num2, str, 0);
                    c0127p2.f0(c0278o6);
                    objL2 = c0278o6;
                }
                c0127p2.q(z14);
                j5 = j4;
                boolean z118 = z14;
                k(c0621fN4, (D2.a) objL2, null, str6, false, false, f8, f13, new C0518u(j4), false, c0127p, 819462144, 52);
                c0127p2.V(1864370164);
                if (aVar5 != null) {
                    k(p046m0.d.M(), aVar5, null, "Remove", false, false, 32, f4, new C0518u(j5), false, c0127p, ((i9 << 3) & 112) | 819465216, 52);
                }
                c0127p2.q(z118);
                c0127p2.q(true);
                aVar4 = aVar5;
            } else {
                s4 = s3;
                i12 = i10;
            }
            z7 = true;
            c4 = 4;
            if (r43 != c4) {
                j4 = j6;
                track2 = track;
                if ((i12 & 8) == 0) {
                }
                z8 = z16 | z7;
                objL = c0127p.L();
                if (z8) {
                    w3 = w4;
                    if (objL == w3) {
                    }
                    c0127p2.q(false);
                    Object obj5 = s4;
                    k(c0621fE, (D2.a) objL, null, str2, zContains, false, f8, f9, new C0518u(j7), false, c0127p, 819462144, 36);
                    C0621f c0621fN5 = E1.b.N();
                    float f14 = 18;
                    String str7 = "More options for " + track.getTitle();
                    c0127p2.V(1864360722);
                    if (i16 != 2048) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (i17 != 4) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    boolean z119 = z9 | z10;
                    if ((234881024 & i12) == 67108864) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    boolean z1110 = z119 | z11;
                    if ((1879048192 & i12) == 536870912) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = z1110 | z12;
                    objL2 = c0127p.L();
                    if (z13) {
                        z14 = false;
                        C0278o0 c0278o7 = new C0278o0(s3, track, num2, str, 0);
                        c0127p2.f0(c0278o7);
                        objL2 = c0278o7;
                    } else {
                        z14 = false;
                        C0278o0 c0278o8 = new C0278o0(s3, track, num2, str, 0);
                        c0127p2.f0(c0278o8);
                        objL2 = c0278o8;
                    }
                    c0127p2.q(z14);
                    j5 = j4;
                    boolean z1111 = z14;
                    k(c0621fN5, (D2.a) objL2, null, str7, false, false, f8, f14, new C0518u(j4), false, c0127p, 819462144, 52);
                    c0127p2.V(1864370164);
                    if (aVar5 != null) {
                        k(p046m0.d.M(), aVar5, null, "Remove", false, false, 32, f4, new C0518u(j5), false, c0127p, ((i9 << 3) & 112) | 819465216, 52);
                    }
                    c0127p2.q(z1111);
                    c0127p2.q(true);
                    aVar4 = aVar5;
                } else {
                    w3 = w4;
                }
                objL = new P(s4, track2, 1);
                c0127p2.f0(objL);
                c0127p2.q(false);
                Object obj6 = s4;
                k(c0621fE, (D2.a) objL, null, str2, zContains, false, f8, f9, new C0518u(j7), false, c0127p, 819462144, 36);
                C0621f c0621fN6 = E1.b.N();
                float f15 = 18;
                String str8 = "More options for " + track.getTitle();
                c0127p2.V(1864360722);
                if (i16 != 2048) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (i17 != 4) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                boolean z1112 = z9 | z10;
                if ((234881024 & i12) == 67108864) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z1113 = z1112 | z11;
                if ((1879048192 & i12) == 536870912) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z1113 | z12;
                objL2 = c0127p.L();
                if (z13) {
                    z14 = false;
                    C0278o0 c0278o9 = new C0278o0(s3, track, num2, str, 0);
                    c0127p2.f0(c0278o9);
                    objL2 = c0278o9;
                } else {
                    z14 = false;
                    C0278o0 c0278o10 = new C0278o0(s3, track, num2, str, 0);
                    c0127p2.f0(c0278o10);
                    objL2 = c0278o10;
                }
                c0127p2.q(z14);
                j5 = j4;
                boolean z1114 = z14;
                k(c0621fN6, (D2.a) objL2, null, str8, false, false, f8, f15, new C0518u(j4), false, c0127p, 819462144, 52);
                c0127p2.V(1864370164);
                if (aVar5 != null) {
                    k(p046m0.d.M(), aVar5, null, "Remove", false, false, 32, f4, new C0518u(j5), false, c0127p, ((i9 << 3) & 112) | 819465216, 52);
                }
                c0127p2.q(z1114);
                c0127p2.q(true);
                aVar4 = aVar5;
            } else {
                j4 = j6;
                track2 = track;
            }
            z8 = z16 | z7;
            objL = c0127p.L();
            if (z8) {
                w3 = w4;
                if (objL == w3) {
                }
                c0127p2.q(false);
                Object obj7 = s4;
                k(c0621fE, (D2.a) objL, null, str2, zContains, false, f8, f9, new C0518u(j7), false, c0127p, 819462144, 36);
                C0621f c0621fN7 = E1.b.N();
                float f16 = 18;
                String str9 = "More options for " + track.getTitle();
                c0127p2.V(1864360722);
                if (i16 != 2048) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (i17 != 4) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                boolean z1115 = z9 | z10;
                if ((234881024 & i12) == 67108864) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z1116 = z1115 | z11;
                if ((1879048192 & i12) == 536870912) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z1116 | z12;
                objL2 = c0127p.L();
                if (z13) {
                    z14 = false;
                    C0278o0 c0278o11 = new C0278o0(s3, track, num2, str, 0);
                    c0127p2.f0(c0278o11);
                    objL2 = c0278o11;
                } else {
                    z14 = false;
                    C0278o0 c0278o12 = new C0278o0(s3, track, num2, str, 0);
                    c0127p2.f0(c0278o12);
                    objL2 = c0278o12;
                }
                c0127p2.q(z14);
                j5 = j4;
                boolean z1117 = z14;
                k(c0621fN7, (D2.a) objL2, null, str9, false, false, f8, f16, new C0518u(j4), false, c0127p, 819462144, 52);
                c0127p2.V(1864370164);
                if (aVar5 != null) {
                    k(p046m0.d.M(), aVar5, null, "Remove", false, false, 32, f4, new C0518u(j5), false, c0127p, ((i9 << 3) & 112) | 819465216, 52);
                }
                c0127p2.q(z1117);
                c0127p2.q(true);
                aVar4 = aVar5;
            } else {
                w3 = w4;
            }
            objL = new P(s4, track2, 1);
            c0127p2.f0(objL);
            c0127p2.q(false);
            Object obj8 = s4;
            k(c0621fE, (D2.a) objL, null, str2, zContains, false, f8, f9, new C0518u(j7), false, c0127p, 819462144, 36);
            C0621f c0621fN8 = E1.b.N();
            float f17 = 18;
            String str10 = "More options for " + track.getTitle();
            c0127p2.V(1864360722);
            if (i16 != 2048) {
                z9 = true;
            } else {
                z9 = true;
            }
            if (i17 != 4) {
                z10 = true;
            } else {
                z10 = true;
            }
            boolean z1118 = z9 | z10;
            if ((234881024 & i12) == 67108864) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean z1119 = z1118 | z11;
            if ((1879048192 & i12) == 536870912) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = z1119 | z12;
            objL2 = c0127p.L();
            if (z13) {
                z14 = false;
                C0278o0 c0278o13 = new C0278o0(s3, track, num2, str, 0);
                c0127p2.f0(c0278o13);
                objL2 = c0278o13;
            } else {
                z14 = false;
                C0278o0 c0278o14 = new C0278o0(s3, track, num2, str, 0);
                c0127p2.f0(c0278o14);
                objL2 = c0278o14;
            }
            c0127p2.q(z14);
            j5 = j4;
            boolean z11110 = z14;
            k(c0621fN8, (D2.a) objL2, null, str10, false, false, f8, f17, new C0518u(j4), false, c0127p, 819462144, 52);
            c0127p2.V(1864370164);
            if (aVar5 != null) {
                k(p046m0.d.M(), aVar5, null, "Remove", false, false, 32, f4, new C0518u(j5), false, c0127p, ((i9 << 3) & 112) | 819465216, 52);
            }
            c0127p2.q(z11110);
            c0127p2.q(true);
            aVar4 = aVar5;
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            final Integer num3 = num2;
            c0133s0U.f2101d = new D2.e() { // from class: V1.p0
                @Override // D2.e
                public final Object invoke(Object obj9, Object obj10) {
                    ((Integer) obj10).getClass();
                    int iZ = C0103d.Z(i5 | 1);
                    int iZ2 = C0103d.Z(i6);
                    D2.a aVar8 = aVar4;
                    int i23 = i7;
                    C0.u(track, i4, j4Var, s3, list, qVar2, z3, z4, num3, str, aVar8, (C0127p) obj9, iZ, iZ2, i23);
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    public static final void v(boolean z3, float f4, D2.c cVar, K2.a aVar, InterfaceC0102c0 interfaceC0102c0, float f5) {
        if (z3) {
            float fB = E1.b.B((f5 - (f4 / 2.0f)) / E1.b.y(((Number) interfaceC0102c0.getValue()).intValue() - f4, 1.0f), 0.0f, 1.0f);
            float f6 = aVar.f2461b;
            float f7 = aVar.f2460a;
            cVar.invoke(Float.valueOf(((f6 - f7) * fB) + f7));
        }
    }

    public static final boolean w(C0127p c0127p) {
        c0127p.V(-1140490050);
        boolean z3 = ((Configuration) c0127p.l(AndroidCompositionLocals_androidKt.f5870a)).screenWidthDp < 520;
        c0127p.q(false);
        return z3;
    }
}
