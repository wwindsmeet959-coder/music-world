package G2;

import A.G;
import C.C0028l;
import C.C0034s;
import C.C0038w;
import C.C0041z;
import C.X;
import D0.C0048g;
import D0.I;
import D2.c;
import D2.e;
import E1.b;
import E2.z;
import G1.C0082c;
import G1.j;
import I0.E;
import J.C0103d;
import J.C0108f0;
import J.C0119l;
import J.C0127p;
import J.C0133s0;
import J.InterfaceC0124n0;
import J.W;
import J0.w;
import L.d;
import O0.g;
import U1.m;
import U1.n;
import U1.o;
import V.p;
import V1.C0212b;
import V1.C0254j1;
import V1.C0274n1;
import V1.C0284p1;
import V1.Y0;
import V1.j4;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.PowerManager;
import android.view.Display;
import android.view.Window;
import android.view.WindowManager;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.media3.common.util.Log;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.ar.music.app.data.UserProfile;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p009c0.P;
import p013d1.S;
import p016e1.f;
import p031i0.C0620e;
import p031i0.C0621f;
import p054o0.A;
import p054o0.i;
import p054o0.q;
import p054o0.s;
import p064q2.r;
import p064q2.y;
import p065r.F;
import p067r2.l;
import p067r2.t;
import p067r2.u;
import p069s0.C0760i;
import p069s0.H;
import p069s0.L;
import p072t.AbstractC0778b;
import p072t.AbstractC0785i;
import p072t.AbstractC0790n;
import p072t.AbstractC0796u;
import p072t.C0798w;
import p072t.M;
import p077u0.AbstractC0807f;
import p077u0.AbstractC0815n;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.D;
import p077u0.InterfaceC0812k;
import p077u0.m0;
import p081v0.N0;
import p090y.C0914b0;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static C0621f f1406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static C0621f f1407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static C0621f f1408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static C0621f f1409d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static C0621f f1410e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static C0621f f1411f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static C0621f f1412g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static C0621f f1413h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static C0621f f1414i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static C0621f f1415j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f1416k = 0;

    /* JADX WARN: Code duplicated, block: B:37:0x006c A[LOOP:0: B:4:0x000d->B:37:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x006f A[EDGE_INSN: B:42:0x006f->B:38:0x006f BREAK  A[LOOP:0: B:4:0x000d->B:37:0x006c], SYNTHETIC] */
    public static final m0 A(D d4) {
        p pVar = (p) d4.f11148y.f2110f;
        Object obj = null;
        if ((pVar.f3692g & 8) != 0) {
            loop0: while (pVar != null) {
                if ((pVar.f3691f & 8) == 0) {
                    if ((pVar.f3692g & 8) != 0) {
                        break;
                        break;
                    }
                    pVar = pVar.f3694i;
                } else {
                    p pVarF = pVar;
                    d dVar = null;
                    while (pVarF != null) {
                        if (pVarF instanceof m0) {
                            if (((m0) pVarF).j0()) {
                                obj = pVarF;
                                break loop0;
                            }
                        } else if ((pVarF.f3691f & 8) != 0 && (pVarF instanceof AbstractC0815n)) {
                            int i4 = 0;
                            for (p pVar2 = ((AbstractC0815n) pVarF).f11357r; pVar2 != null; pVar2 = pVar2.f3694i) {
                                if ((pVar2.f3691f & 8) != 0) {
                                    i4++;
                                    if (i4 == 1) {
                                        pVarF = pVar2;
                                    } else {
                                        if (dVar == null) {
                                            dVar = new d(new p[16]);
                                        }
                                        if (pVarF != null) {
                                            dVar.c(pVarF);
                                            pVarF = null;
                                        }
                                        dVar.c(pVar2);
                                    }
                                }
                            }
                            if (i4 == 1) {
                            }
                        }
                        pVarF = AbstractC0807f.f(dVar);
                    }
                    if ((pVar.f3692g & 8) != 0) {
                        break;
                    }
                    pVar = pVar.f3694i;
                }
            }
        }
        return (m0) obj;
    }

    public static final C0048g B(w wVar) {
        C0048g c0048g = wVar.f2271a;
        c0048g.getClass();
        long j4 = wVar.f2272b;
        return c0048g.subSequence(I.e(j4), I.d(j4));
    }

    public static final C0048g C(w wVar, int i4) {
        C0048g c0048g = wVar.f2271a;
        long j4 = wVar.f2272b;
        return c0048g.subSequence(I.d(j4), Math.min(I.d(j4) + i4, wVar.f2271a.f655a.length()));
    }

    public static final C0048g D(w wVar, int i4) {
        C0048g c0048g = wVar.f2271a;
        long j4 = wVar.f2272b;
        return c0048g.subSequence(Math.max(0, I.e(j4) - i4), I.e(j4));
    }

    public static int E(long j4) {
        return (int) (j4 ^ (j4 >>> 32));
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, java.util.List] */
    public static final boolean F(i iVar) {
        ?? r5 = iVar.f9470a;
        int size = r5.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (!q.e(((s) r5.get(i4)).f9496i, 2)) {
                return false;
            }
        }
        return true;
    }

    public static int G(double d4) {
        if (Double.isNaN(d4)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        if (d4 > 2.147483647E9d) {
            return Log.LOG_LEVEL_OFF;
        }
        if (d4 < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d4);
    }

    public static int H(float f4) {
        if (Float.isNaN(f4)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(f4);
    }

    public static long I(double d4) {
        if (Double.isNaN(d4)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(d4);
    }

    public static long J(long j4, long j5) {
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(~j5) + Long.numberOfLeadingZeros(j5) + Long.numberOfLeadingZeros(~j4) + Long.numberOfLeadingZeros(j4);
        if (iNumberOfLeadingZeros > 65) {
            return j4 * j5;
        }
        long j6 = ((j4 ^ j5) >>> 63) + Long.MAX_VALUE;
        if ((iNumberOfLeadingZeros < 64) || ((j5 == Long.MIN_VALUE) & (j4 < 0))) {
            return j6;
        }
        long j7 = j4 * j5;
        return (j4 == 0 || j7 / j4 == j5) ? j7 : j6;
    }

    public static final float K(float f4) {
        float fB = b.B(f4, 0.0f, 1.0f);
        return (3.0f - (fB * 2.0f)) * fB * fB;
    }

    public static final void L() {
        throw new IllegalStateException("Size is unspecified");
    }

    public static final List M(ArrayList arrayList) {
        int size = arrayList.size();
        if (size != 0) {
            return size != 1 ? Collections.unmodifiableList(new ArrayList(arrayList)) : Collections.singletonList(l.H(arrayList));
        }
        return t.f10570d;
    }

    public static final Map N(Map map) {
        int size = map.size();
        if (size == 0) {
            return u.f10571d;
        }
        if (size != 1) {
            return Collections.unmodifiableMap(new LinkedHashMap(map));
        }
        Map.Entry entry = (Map.Entry) l.G(map.entrySet());
        return Collections.singletonMap(entry.getKey(), entry.getValue());
    }

    public static final r O(String str) {
        int i4;
        p3.d.q(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i5 = 0;
        char cCharAt = str.charAt(0);
        if (E2.l.f(cCharAt, 48) < 0) {
            i4 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i4 = 0;
        }
        int iDivideUnsigned = 119304647;
        while (i4 < length) {
            int iDigit = Character.digit((int) str.charAt(i4), 10);
            if (iDigit < 0) {
                return null;
            }
            if (Integer.compareUnsigned(i5, iDivideUnsigned) > 0) {
                if (iDivideUnsigned == 119304647) {
                    iDivideUnsigned = Integer.divideUnsigned(-1, 10);
                    if (Integer.compareUnsigned(i5, iDivideUnsigned) > 0) {
                    }
                }
                return null;
            }
            int i6 = i5 * 10;
            int i7 = iDigit + i6;
            if (Integer.compareUnsigned(i7, i6) < 0) {
                return null;
            }
            i4++;
            i5 = i7;
        }
        return new r(i5);
    }

    public static final p064q2.t P(String str) {
        E2.l.e("<this>", str);
        p3.d.q(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i4 = 0;
        char cCharAt = str.charAt(0);
        if (E2.l.f(cCharAt, 48) < 0) {
            i4 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        }
        long j4 = 10;
        long j5 = 0;
        long jDivideUnsigned = 512409557603043100L;
        while (i4 < length) {
            int iDigit = Character.digit((int) str.charAt(i4), 10);
            if (iDigit < 0) {
                return null;
            }
            if (Long.compareUnsigned(j5, jDivideUnsigned) > 0) {
                if (jDivideUnsigned != 512409557603043100L) {
                    return null;
                }
                jDivideUnsigned = Long.divideUnsigned(-1L, j4);
                if (Long.compareUnsigned(j5, jDivideUnsigned) > 0) {
                    return null;
                }
            }
            long j6 = j5 * j4;
            long j7 = (((long) iDigit) & 4294967295L) + j6;
            if (Long.compareUnsigned(j7, j6) < 0) {
                return null;
            }
            i4++;
            j5 = j7;
        }
        return new p064q2.t(j5);
    }

    public static final long a(float f4, float f5) {
        return (((long) Float.floatToRawIntBits(f5)) & 4294967295L) | (Float.floatToRawIntBits(f4) << 32);
    }

    /* JADX WARN: Code duplicated, block: B:109:0x024f  */
    /* JADX WARN: Code duplicated, block: B:110:0x025c  */
    /* JADX WARN: Code duplicated, block: B:113:0x0273  */
    /* JADX WARN: Code duplicated, block: B:114:0x0275  */
    /* JADX WARN: Code duplicated, block: B:118:0x0283  */
    /* JADX WARN: Code duplicated, block: B:121:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:122:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:127:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:130:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:133:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:135:0x0305  */
    /* JADX WARN: Code duplicated, block: B:138:0x0324  */
    /* JADX WARN: Code duplicated, block: B:139:0x0328  */
    /* JADX WARN: Code duplicated, block: B:144:0x0343  */
    /* JADX WARN: Code duplicated, block: B:147:0x035e  */
    /* JADX WARN: Code duplicated, block: B:148:0x0360  */
    /* JADX WARN: Code duplicated, block: B:152:0x036a  */
    /* JADX WARN: Code duplicated, block: B:155:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:158:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:160:0x03de  */
    /* JADX WARN: Code duplicated, block: B:163:0x0411  */
    /* JADX WARN: Code duplicated, block: B:164:0x0413  */
    /* JADX WARN: Code duplicated, block: B:168:0x0421  */
    /* JADX WARN: Code duplicated, block: B:171:0x044f  */
    /* JADX WARN: Code duplicated, block: B:173:0x0457  */
    /* JADX WARN: Code duplicated, block: B:178:0x0477  */
    /* JADX WARN: Code duplicated, block: B:183:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:184:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:189:0x05c7  */
    public static final void b(final boolean z3, final boolean z4, final float f4, final int i4, final D2.a aVar, C0127p c0127p, final int i5) {
        int i6;
        D2.a aVar2;
        Object objL;
        boolean z5;
        boolean zG;
        Object objL2;
        int i7;
        boolean z6;
        int i8;
        boolean z7;
        boolean z8;
        Object objL3;
        boolean z9;
        boolean z10;
        boolean zG2;
        Object objL4;
        int i9;
        C0810i c0810i;
        C0809h c0809h;
        int i10;
        boolean zG3;
        Object objL5;
        boolean zG4;
        Object objL6;
        E2.l.e("onDone", aVar);
        c0127p.X(-291540185);
        if ((i5 & 6) == 0) {
            i6 = (c0127p.h(z3) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0127p.h(z4) ? 32 : 16;
        }
        if ((i5 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i6 |= c0127p.d(f4) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= c0127p.e(i4) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i6 |= c0127p.i(aVar) ? 16384 : 8192;
        }
        if ((i6 & 9363) == 9362 && c0127p.C()) {
            c0127p.Q();
        } else {
            Context context = (Context) c0127p.l(AndroidCompositionLocals_androidKt.f5871b);
            c0127p.V(1260882812);
            int i11 = i6 & 7168;
            boolean z11 = i11 == 2048;
            Object objL7 = c0127p.L();
            W w3 = C0119l.f2024a;
            if (z11 || objL7 == w3) {
                objL7 = C0103d.L(0.0f);
                c0127p.f0(objL7);
            }
            C0108f0 c0108f0 = (C0108f0) objL7;
            c0127p.q(false);
            c0127p.V(1260884826);
            boolean z12 = i11 == 2048;
            Object objL8 = c0127p.L();
            Object obj = objL8;
            if (z12 || objL8 == w3) {
                boolean[] zArr = {false};
                c0127p.f0(zArr);
                obj = zArr;
            }
            boolean[] zArr2 = (boolean[]) obj;
            c0127p.q(false);
            float fB = b.B(f4, 1.5f, 4.0f);
            float f5 = 6.6f / fB;
            c0127p.V(1260893137);
            boolean zI = ((i6 & 57344) == 16384) | c0127p.i(zArr2);
            Object objL9 = c0127p.L();
            if (zI || objL9 == w3) {
                objL9 = new Y0(zArr2, aVar, 1);
                c0127p.f0(objL9);
            }
            D2.a aVar3 = (D2.a) objL9;
            c0127p.q(false);
            n nVar = (n) c0127p.l(m.f3587a);
            d(nVar.f3590c, 0, c0127p, (z3 || nVar.f3589b == o.BATTERY) ? false : true);
            Integer numValueOf = Integer.valueOf(i4);
            c0127p.V(1260904353);
            Object objL10 = c0127p.L();
            if (objL10 == w3) {
                objL10 = new C0082c(6);
                c0127p.f0(objL10);
            }
            c0127p.q(false);
            C0103d.c(numValueOf, (c) objL10, c0127p);
            Integer numValueOf2 = Integer.valueOf(i4);
            Boolean boolValueOf = Boolean.valueOf(z3);
            Float fValueOf = Float.valueOf(fB);
            c0127p.V(1260908275);
            int i12 = i6 & 14;
            boolean zG5 = ((i6 & 112) == 32) | (i12 == 4) | c0127p.g(c0108f0) | c0127p.i(zArr2) | c0127p.d(f5) | c0127p.i(context) | c0127p.g(aVar3);
            Object objL11 = c0127p.L();
            if (zG5 || objL11 == w3) {
                C0274n1 c0274n1 = new C0274n1(c0108f0, zArr2, z3, f5, z4, context, aVar3, null);
                c0127p.f0(c0274n1);
                objL11 = c0274n1;
            }
            c0127p.q(false);
            C0103d.i(numValueOf2, boolValueOf, fValueOf, (e) objL11, c0127p);
            float f6 = Float.compare((float) ((Configuration) c0127p.l(AndroidCompositionLocals_androidKt.f5870a)).screenWidthDp, (float) 500) < 0 ? 270 : 320;
            V.n nVar2 = V.n.f3688a;
            long j4 = C0518u.f7293b;
            E e4 = AbstractC0514p.f7286a;
            FillElement fillElement = androidx.compose.foundation.layout.a.f5764c;
            V.q qVarB = androidx.compose.foundation.a.b(fillElement, j4, e4);
            H hE = AbstractC0790n.e(V.b.f3661d, false);
            int i13 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            V.q qVarD = V.a.d(c0127p, qVarB);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i2 = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i2);
            } else {
                c0127p.i0();
            }
            C0809h c0809h2 = C0811j.f11351f;
            C0103d.V(c0809h2, c0127p, hE);
            C0809h c0809h3 = C0811j.f11350e;
            C0103d.V(c0809h3, c0127p, interfaceC0124n0N);
            C0809h c0809h4 = C0811j.f11352g;
            if (c0127p.f2058O) {
                aVar2 = aVar3;
            } else {
                aVar2 = aVar3;
                if (!E2.l.a(c0127p.L(), Integer.valueOf(i13))) {
                }
                C0809h c0809h5 = C0811j.f11349d;
                C0103d.V(c0809h5, c0127p, qVarD);
                androidx.compose.foundation.layout.b bVar = androidx.compose.foundation.layout.b.f5765a;
                y yVar = y.f10150a;
                c0127p.V(-253129954);
                objL = c0127p.L();
                if (objL == w3) {
                    objL = new C0284p1(2, null);
                    c0127p.f0(objL);
                }
                c0127p.q(false);
                V.q qVarA = p054o0.w.a(fillElement, yVar, (e) objL);
                c0127p.V(-253119302);
                if (i12 == 4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zG = z5 | c0127p.g(c0108f0);
                objL2 = c0127p.L();
                if (zG || objL2 == w3) {
                    objL2 = new C0254j1(z3, c0108f0, 0);
                    c0127p.f0(objL2);
                }
                c0127p.q(false);
                V.q qVarA2 = androidx.compose.ui.graphics.a.a(qVarA, (c) objL2);
                V.i iVar = V.b.f3665h;
                H hE2 = AbstractC0790n.e(iVar, false);
                i7 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                V.q qVarD2 = V.a.d(c0127p, qVarA2);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i2);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h2, c0127p, hE2);
                C0103d.V(c0809h3, c0127p, interfaceC0124n0N2);
                if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i7))) {
                    p046m0.a.h(i7, c0127p, i7, c0809h4);
                }
                C0103d.V(c0809h5, c0127p, qVarD2);
                c0127p.V(1345001649);
                if (z3) {
                    z6 = false;
                } else {
                    c0127p.V(1345003525);
                    zG4 = c0127p.g(c0108f0);
                    objL6 = c0127p.L();
                    if (zG4 || objL6 == w3) {
                        objL6 = new j(2, c0108f0);
                        c0127p.f0(objL6);
                    }
                    z6 = false;
                    c0127p.q(false);
                    c((D2.a) objL6, c0127p, 0);
                }
                c0127p.q(z6);
                V.q qVarT = androidx.compose.foundation.layout.a.t(nVar2, f6);
                H hE3 = AbstractC0790n.e(iVar, z6);
                i8 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
                V.q qVarD3 = V.a.d(c0127p, qVarT);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i2);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h2, c0127p, hE3);
                C0103d.V(c0809h3, c0127p, interfaceC0124n0N3);
                if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i8))) {
                    p046m0.a.h(i8, c0127p, i8, c0809h4);
                }
                C0103d.V(c0809h5, c0127p, qVarD3);
                p027h0.b bVarL = p018f.b.l(c0127p);
                L l4 = C0760i.f10657b;
                c0127p.V(-1763537902);
                boolean zG6 = c0127p.g(c0108f0);
                if (i12 == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = zG6 | z7;
                objL3 = c0127p.L();
                if (z8 || objL3 == w3) {
                    objL3 = new C0254j1(c0108f0, z3);
                    c0127p.f0(objL3);
                }
                c0127p.q(false);
                p018f.b.a(bVarL, null, androidx.compose.ui.graphics.a.a(fillElement, (c) objL3), null, l4, 0.0f, null, c0127p, 24624);
                c0127p.V(-1763526590);
                if (z3) {
                    z9 = false;
                } else {
                    c0127p.V(-1763524345);
                    zG3 = c0127p.g(c0108f0);
                    objL5 = c0127p.L();
                    if (zG3 || objL5 == w3) {
                        objL5 = new I1.b(5, c0108f0);
                        c0127p.f0(objL5);
                    }
                    z9 = false;
                    c0127p.q(false);
                    f.a(fillElement, (c) objL5, c0127p, 6);
                }
                c0127p.q(z9);
                c0127p.q(true);
                V.q qVarR = androidx.compose.foundation.layout.a.r(V.a.b(bVar.a(nVar2, V.b.f3668k), new M(3, 4)), 0.0f, 0.0f, 0.0f, 96, 7);
                c0127p.V(1345072244);
                if (i12 == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zG2 = c0127p.g(c0108f0) | z10;
                objL4 = c0127p.L();
                if (zG2 || objL4 == w3) {
                    objL4 = new C0254j1(z3, c0108f0, 2);
                    c0127p.f0(objL4);
                }
                c0127p.q(false);
                V.q qVarA3 = androidx.compose.ui.graphics.a.a(qVarR, (c) objL4);
                C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3674q, c0127p, 48);
                i9 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N4 = c0127p.n();
                V.q qVarD4 = V.a.d(c0127p, qVarA3);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0810i = c0810i2;
                    c0127p.m(c0810i);
                } else {
                    c0810i = c0810i2;
                    c0127p.i0();
                }
                C0103d.V(c0809h2, c0127p, c0798wA);
                C0103d.V(c0809h3, c0127p, interfaceC0124n0N4);
                if (c0127p.f2058O && E2.l.a(c0127p.L(), Integer.valueOf(i9))) {
                    c0809h = c0809h4;
                } else {
                    c0809h = c0809h4;
                    p046m0.a.h(i9, c0127p, i9, c0809h);
                }
                C0103d.V(r16, c0127p, qVarD4);
                G.M.b("AR MUSIC", null, AbstractC0514p.d(4293454060L), p3.l.M(24), null, I0.y.f1774j, null, p3.l.M(9), null, new g(3), 0L, 0, false, 0, 0, null, null, c0127p, 12782982, 0, 130386);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar2, 6));
                long jD = AbstractC0514p.d(4287335830L);
                long jM = p3.l.M(9);
                I0.y yVar2 = I0.y.f1773i;
                G.M.b("AMOLED · LIQUID GLASS", null, jD, jM, null, yVar2, null, p3.l.L(1.6d), null, new g(3), 0L, 0, false, 0, 0, null, null, c0127p, 12782982, 0, 130386);
                c0127p.q(true);
                c0127p.q(true);
                float f7 = 14;
                V.q qVarR2 = androidx.compose.foundation.layout.a.r(V.a.b(bVar.a(nVar2, V.b.f3663f), new M(3, 5)), 0.0f, f7, f7, 0.0f, 9);
                p086x.d dVar = p086x.e.f12236a;
                V.q qVarN = n(qVarR2, dVar);
                long j5 = C0518u.f7295d;
                V.q qVarO = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(S.d(androidx.compose.foundation.a.b(qVarN, C0518u.c(0.1f, j5), e4), 1, C0518u.c(0.24f, j5), dVar), false, null, new B0.f(0), aVar2, 3), 18, 10);
                H hE4 = AbstractC0790n.e(iVar, false);
                i10 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N5 = c0127p.n();
                V.q qVarD5 = V.a.d(c0127p, qVarO);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h2, c0127p, hE4);
                C0103d.V(c0809h3, c0127p, interfaceC0124n0N5);
                if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i10))) {
                    p046m0.a.h(i10, c0127p, i10, c0809h);
                }
                C0103d.V(c0809h5, c0127p, qVarD5);
                G.M.b("Skip", null, AbstractC0514p.d(4293454060L), p3.l.M(13), null, yVar2, null, p3.l.L(0.5d), null, null, 0L, 0, false, 0, 0, null, null, c0127p, 12782982, 0, 130898);
                c0127p.q(true);
                c0127p.q(true);
            }
            p046m0.a.h(i13, c0127p, i13, c0809h4);
            C0809h c0809h6 = C0811j.f11349d;
            C0103d.V(c0809h6, c0127p, qVarD);
            androidx.compose.foundation.layout.b bVar2 = androidx.compose.foundation.layout.b.f5765a;
            y yVar3 = y.f10150a;
            c0127p.V(-253129954);
            objL = c0127p.L();
            if (objL == w3) {
                objL = new C0284p1(2, null);
                c0127p.f0(objL);
            }
            c0127p.q(false);
            V.q qVarA4 = p054o0.w.a(fillElement, yVar3, (e) objL);
            c0127p.V(-253119302);
            if (i12 == 4) {
                z5 = true;
            } else {
                z5 = false;
            }
            zG = z5 | c0127p.g(c0108f0);
            objL2 = c0127p.L();
            if (zG) {
                objL2 = new C0254j1(z3, c0108f0, 0);
                c0127p.f0(objL2);
            } else {
                objL2 = new C0254j1(z3, c0108f0, 0);
                c0127p.f0(objL2);
            }
            c0127p.q(false);
            V.q qVarA5 = androidx.compose.ui.graphics.a.a(qVarA4, (c) objL2);
            V.i iVar2 = V.b.f3665h;
            H hE5 = AbstractC0790n.e(iVar2, false);
            i7 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N6 = c0127p.n();
            V.q qVarD6 = V.a.d(c0127p, qVarA5);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i2);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h2, c0127p, hE5);
            C0103d.V(c0809h3, c0127p, interfaceC0124n0N6);
            if (c0127p.f2058O) {
                p046m0.a.h(i7, c0127p, i7, c0809h4);
            } else {
                p046m0.a.h(i7, c0127p, i7, c0809h4);
            }
            C0103d.V(c0809h6, c0127p, qVarD6);
            c0127p.V(1345001649);
            if (z3) {
                c0127p.V(1345003525);
                zG4 = c0127p.g(c0108f0);
                objL6 = c0127p.L();
                if (zG4) {
                    objL6 = new j(2, c0108f0);
                    c0127p.f0(objL6);
                } else {
                    objL6 = new j(2, c0108f0);
                    c0127p.f0(objL6);
                }
                z6 = false;
                c0127p.q(false);
                c((D2.a) objL6, c0127p, 0);
            } else {
                z6 = false;
            }
            c0127p.q(z6);
            V.q qVarT2 = androidx.compose.foundation.layout.a.t(nVar2, f6);
            H hE6 = AbstractC0790n.e(iVar2, z6);
            i8 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N7 = c0127p.n();
            V.q qVarD7 = V.a.d(c0127p, qVarT2);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i2);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h2, c0127p, hE6);
            C0103d.V(c0809h3, c0127p, interfaceC0124n0N7);
            if (c0127p.f2058O) {
                p046m0.a.h(i8, c0127p, i8, c0809h4);
            } else {
                p046m0.a.h(i8, c0127p, i8, c0809h4);
            }
            C0103d.V(c0809h6, c0127p, qVarD7);
            p027h0.b bVarL2 = p018f.b.l(c0127p);
            L l5 = C0760i.f10657b;
            c0127p.V(-1763537902);
            boolean zG7 = c0127p.g(c0108f0);
            if (i12 == 4) {
                z7 = true;
            } else {
                z7 = false;
            }
            z8 = zG7 | z7;
            objL3 = c0127p.L();
            if (z8) {
                objL3 = new C0254j1(c0108f0, z3);
                c0127p.f0(objL3);
            } else {
                objL3 = new C0254j1(c0108f0, z3);
                c0127p.f0(objL3);
            }
            c0127p.q(false);
            p018f.b.a(bVarL2, null, androidx.compose.ui.graphics.a.a(fillElement, (c) objL3), null, l5, 0.0f, null, c0127p, 24624);
            c0127p.V(-1763526590);
            if (z3) {
                c0127p.V(-1763524345);
                zG3 = c0127p.g(c0108f0);
                objL5 = c0127p.L();
                if (zG3) {
                    objL5 = new I1.b(5, c0108f0);
                    c0127p.f0(objL5);
                } else {
                    objL5 = new I1.b(5, c0108f0);
                    c0127p.f0(objL5);
                }
                z9 = false;
                c0127p.q(false);
                f.a(fillElement, (c) objL5, c0127p, 6);
            } else {
                z9 = false;
            }
            c0127p.q(z9);
            c0127p.q(true);
            V.q qVarR3 = androidx.compose.foundation.layout.a.r(V.a.b(bVar2.a(nVar2, V.b.f3668k), new M(3, 4)), 0.0f, 0.0f, 0.0f, 96, 7);
            c0127p.V(1345072244);
            if (i12 == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            zG2 = c0127p.g(c0108f0) | z10;
            objL4 = c0127p.L();
            if (zG2) {
                objL4 = new C0254j1(z3, c0108f0, 2);
                c0127p.f0(objL4);
            } else {
                objL4 = new C0254j1(z3, c0108f0, 2);
                c0127p.f0(objL4);
            }
            c0127p.q(false);
            V.q qVarA6 = androidx.compose.ui.graphics.a.a(qVarR3, (c) objL4);
            C0798w c0798wA2 = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3674q, c0127p, 48);
            i9 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N8 = c0127p.n();
            V.q qVarD8 = V.a.d(c0127p, qVarA6);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0810i = c0810i2;
                c0127p.m(c0810i);
            } else {
                c0810i = c0810i2;
                c0127p.i0();
            }
            C0103d.V(c0809h2, c0127p, c0798wA2);
            C0103d.V(c0809h3, c0127p, interfaceC0124n0N8);
            if (c0127p.f2058O) {
                c0809h = c0809h4;
                p046m0.a.h(i9, c0127p, i9, c0809h);
            } else {
                c0809h = c0809h4;
                p046m0.a.h(i9, c0127p, i9, c0809h);
            }
            C0103d.V(r16, c0127p, qVarD8);
            G.M.b("AR MUSIC", null, AbstractC0514p.d(4293454060L), p3.l.M(24), null, I0.y.f1774j, null, p3.l.M(9), null, new g(3), 0L, 0, false, 0, 0, null, null, c0127p, 12782982, 0, 130386);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar2, 6));
            long jD2 = AbstractC0514p.d(4287335830L);
            long jM2 = p3.l.M(9);
            I0.y yVar4 = I0.y.f1773i;
            G.M.b("AMOLED · LIQUID GLASS", null, jD2, jM2, null, yVar4, null, p3.l.L(1.6d), null, new g(3), 0L, 0, false, 0, 0, null, null, c0127p, 12782982, 0, 130386);
            c0127p.q(true);
            c0127p.q(true);
            float f8 = 14;
            V.q qVarR4 = androidx.compose.foundation.layout.a.r(V.a.b(bVar2.a(nVar2, V.b.f3663f), new M(3, 5)), 0.0f, f8, f8, 0.0f, 9);
            p086x.d dVar2 = p086x.e.f12236a;
            V.q qVarN2 = n(qVarR4, dVar2);
            long j6 = C0518u.f7295d;
            V.q qVarO2 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(S.d(androidx.compose.foundation.a.b(qVarN2, C0518u.c(0.1f, j6), e4), 1, C0518u.c(0.24f, j6), dVar2), false, null, new B0.f(0), aVar2, 3), 18, 10);
            H hE7 = AbstractC0790n.e(iVar2, false);
            i10 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N9 = c0127p.n();
            V.q qVarD9 = V.a.d(c0127p, qVarO2);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h2, c0127p, hE7);
            C0103d.V(c0809h3, c0127p, interfaceC0124n0N9);
            if (c0127p.f2058O) {
                p046m0.a.h(i10, c0127p, i10, c0809h);
            } else {
                p046m0.a.h(i10, c0127p, i10, c0809h);
            }
            C0103d.V(c0809h6, c0127p, qVarD9);
            G.M.b("Skip", null, AbstractC0514p.d(4293454060L), p3.l.M(13), null, yVar4, null, p3.l.L(0.5d), null, null, 0L, 0, false, 0, 0, null, null, c0127p, 12782982, 0, 130898);
            c0127p.q(true);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new e() { // from class: V1.k1
                @Override // D2.e
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iZ = C0103d.Z(i5 | 1);
                    int i14 = i4;
                    D2.a aVar4 = aVar;
                    G2.a.b(z3, z4, f4, i14, aVar4, (C0127p) obj2, iZ);
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    public static final void c(D2.a aVar, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(-732971913);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(aVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i5 & 3) == 2 && c0127p.C()) {
            c0127p.Q();
        } else {
            c0127p.V(789898339);
            boolean z3 = (i5 & 14) == 4;
            Object objL = c0127p.L();
            if (z3 || objL == C0119l.f2024a) {
                objL = new I1.b(4, aVar);
                c0127p.f0(objL);
            }
            c0127p.q(false);
            f.a(androidx.compose.foundation.layout.a.f5764c, (c) objL, c0127p, 6);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0212b(i4, 2, aVar);
        }
    }

    public static final void d(final int i4, final int i5, C0127p c0127p, final boolean z3) {
        int i6;
        c0127p.X(-1465098113);
        if ((i5 & 6) == 0) {
            i6 = (c0127p.h(z3) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0127p.e(i4) ? 32 : 16;
        }
        if ((i6 & 19) == 18 && c0127p.C()) {
            c0127p.Q();
        } else {
            final Context context = (Context) c0127p.l(AndroidCompositionLocals_androidKt.f5871b);
            final Activity activityB = W1.c.b(context, c0127p);
            Boolean boolValueOf = Boolean.valueOf(z3);
            Integer numValueOf = Integer.valueOf(i4);
            c0127p.V(-1455723810);
            boolean zI = ((i6 & 14) == 4) | c0127p.i(activityB) | c0127p.i(context) | ((i6 & 112) == 32);
            Object objL = c0127p.L();
            if (zI || objL == C0119l.f2024a) {
                objL = new c() { // from class: V1.l1
                    @Override // D2.c
                    public final Object invoke(Object obj) {
                        Activity activity;
                        Object objB;
                        E2.l.e("$this$DisposableEffect", (J.J) obj);
                        if (!z3 || (activity = activityB) == null) {
                            return new G(2);
                        }
                        Window window = activity.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        int i7 = attributes.preferredDisplayModeId;
                        Context context2 = context;
                        WindowManager windowManager = (WindowManager) context2.getSystemService(WindowManager.class);
                        Object next = null;
                        Display display = Build.VERSION.SDK_INT >= 30 ? context2.getDisplay() : windowManager != null ? windowManager.getDefaultDisplay() : null;
                        Display.Mode mode = display != null ? display.getMode() : null;
                        Display.Mode[] supportedModes = display != null ? display.getSupportedModes() : null;
                        boolean z4 = false;
                        if (supportedModes == null) {
                            supportedModes = new Display.Mode[0];
                        }
                        ArrayList arrayList = new ArrayList();
                        for (Display.Mode mode2 : supportedModes) {
                            if (mode != null && mode2.getPhysicalWidth() == mode.getPhysicalWidth() && mode2.getPhysicalHeight() == mode.getPhysicalHeight()) {
                                arrayList.add(mode2);
                            }
                        }
                        try {
                            PowerManager powerManager = (PowerManager) context2.getSystemService(PowerManager.class);
                            if (powerManager != null && powerManager.isPowerSaveMode()) {
                                z4 = true;
                            }
                            objB = Boolean.valueOf(z4);
                        } catch (Throwable th) {
                            objB = p064q2.a.b(th);
                        }
                        Object obj2 = Boolean.FALSE;
                        if (objB instanceof p064q2.k) {
                            objB = obj2;
                        }
                        boolean zBooleanValue = ((Boolean) objB).booleanValue();
                        boolean zIsEmpty = arrayList.isEmpty();
                        List listK = arrayList;
                        if (zIsEmpty) {
                            listK = p067r2.k.K(supportedModes);
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj3 : listK) {
                            if (((Display.Mode) obj3).getRefreshRate() <= E1.b.C(i4, 60, 120) + 0.99f) {
                                arrayList2.add(obj3);
                            }
                        }
                        Iterator it = arrayList2.iterator();
                        if (it.hasNext()) {
                            next = it.next();
                            if (it.hasNext()) {
                                float refreshRate = ((Display.Mode) next).getRefreshRate();
                                do {
                                    Object next2 = it.next();
                                    float refreshRate2 = ((Display.Mode) next2).getRefreshRate();
                                    if (Float.compare(refreshRate, refreshRate2) < 0) {
                                        next = next2;
                                        refreshRate = refreshRate2;
                                    }
                                } while (it.hasNext());
                            }
                        }
                        Display.Mode mode3 = (Display.Mode) next;
                        if (!zBooleanValue && mode3 != null && (mode == null || mode3.getRefreshRate() > mode.getRefreshRate() + 0.5f)) {
                            attributes.preferredDisplayModeId = mode3.getModeId();
                            window.setAttributes(attributes);
                        }
                        return new C0289q1(window, i7);
                    }
                };
                c0127p.f0(objL);
            }
            c0127p.q(false);
            C0103d.e(boolValueOf, activityB, numValueOf, (c) objL, c0127p);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new e() { // from class: V1.m1
                @Override // D2.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = C0103d.Z(i5 | 1);
                    boolean z4 = z3;
                    G2.a.d(i4, iZ, (C0127p) obj, z4);
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0063 A[LOOP:0: B:4:0x000d->B:35:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x0066 A[EDGE_INSN: B:40:0x0066->B:36:0x0066 BREAK  A[LOOP:0: B:4:0x000d->B:35:0x0063], SYNTHETIC] */
    public static final B0.n e(D d4, boolean z3) {
        p pVar = (p) d4.f11148y.f2110f;
        Object obj = null;
        if ((pVar.f3692g & 8) != 0) {
            loop0: while (pVar != null) {
                if ((pVar.f3691f & 8) == 0) {
                    if ((pVar.f3692g & 8) != 0) {
                        break;
                        break;
                    }
                    pVar = pVar.f3694i;
                } else {
                    p pVarF = pVar;
                    d dVar = null;
                    while (pVarF != null) {
                        if (pVarF instanceof m0) {
                            obj = pVarF;
                            break loop0;
                        }
                        if ((pVarF.f3691f & 8) != 0 && (pVarF instanceof AbstractC0815n)) {
                            int i4 = 0;
                            for (p pVar2 = ((AbstractC0815n) pVarF).f11357r; pVar2 != null; pVar2 = pVar2.f3694i) {
                                if ((pVar2.f3691f & 8) != 0) {
                                    i4++;
                                    if (i4 == 1) {
                                        pVarF = pVar2;
                                    } else {
                                        if (dVar == null) {
                                            dVar = new d(new p[16]);
                                        }
                                        if (pVarF != null) {
                                            dVar.c(pVarF);
                                            pVarF = null;
                                        }
                                        dVar.c(pVar2);
                                    }
                                }
                            }
                            if (i4 == 1) {
                            }
                        }
                        pVarF = AbstractC0807f.f(dVar);
                    }
                    if ((pVar.f3692g & 8) != 0) {
                        break;
                    }
                    pVar = pVar.f3694i;
                }
            }
        }
        E2.l.b(obj);
        p pVar3 = ((p) ((m0) obj)).f3689d;
        B0.i iVarO = d4.o();
        E2.l.b(iVarO);
        return new B0.n(pVar3, z3, d4, iVarO);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[LOOP:0: B:19:0x004a->B:23:0x0059, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x0034 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003e -> B:18:0x0041). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object f(p054o0.A r7, w2.a r8) {
        /*
            boolean r0 = r8 instanceof C.C0037v
            if (r0 == 0) goto L13
            r0 = r8
            C.v r0 = (C.C0037v) r0
            int r1 = r0.f541f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f541f = r1
            goto L18
        L13:
            C.v r0 = new C.v
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f540e
            v2.a r1 = p083v2.a.f12117d
            int r2 = r0.f541f
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            o0.A r7 = r0.f539d
            p064q2.a.e(r8)
            goto L41
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            p064q2.a.e(r8)
        L34:
            o0.j r8 = p054o0.j.f9474e
            r0.f539d = r7
            r0.f541f = r3
            java.lang.Object r8 = r7.c(r8, r0)
            if (r8 != r1) goto L41
            goto L5d
        L41:
            o0.i r8 = (p054o0.i) r8
            java.lang.Object r2 = r8.f9470a
            int r4 = r2.size()
            r5 = 0
        L4a:
            if (r5 >= r4) goto L5c
            java.lang.Object r6 = r2.get(r5)
            o0.s r6 = (p054o0.s) r6
            boolean r6 = p054o0.q.a(r6)
            if (r6 != 0) goto L59
            goto L34
        L59:
            int r5 = r5 + 1
            goto L4a
        L5c:
            r1 = r8
        L5d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: G2.a.f(o0.A, w2.a):java.lang.Object");
    }

    public static final void g(int i4, String str) {
        if (str.charAt(i4) == '-') {
            return;
        }
        throw new IllegalArgumentException(("Expected '-' (hyphen) at index 8, but was " + str.charAt(i4)).toString());
    }

    public static final void h(int i4, List list) {
        int size = list.size();
        if (i4 < 0 || i4 >= size) {
            throw new IndexOutOfBoundsException("Index " + i4 + " is out of bounds. The list has " + size + " elements.");
        }
    }

    public static final void i(List list, int i4, int i5) {
        int size = list.size();
        if (i4 > i5) {
            throw new IllegalArgumentException("Indices are out of order. fromIndex (" + i4 + ") is greater than toIndex (" + i5 + ").");
        }
        if (i4 < 0) {
            throw new IndexOutOfBoundsException(B.j.j("fromIndex (", ") is less than 0.", i4));
        }
        if (i5 <= size) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i5 + ") is more than than the list size (" + size + ')');
    }

    public static final void j(long j4, byte[] bArr, int i4, int i5) {
        int i6 = (i5 * 2) + i4;
        for (int i7 = 0; i7 < i5; i7++) {
            int i8 = N2.d.f2626a[(int) (255 & j4)];
            bArr[i6 - 1] = (byte) i8;
            i6 -= 2;
            bArr[i6] = (byte) (i8 >> 8);
            j4 >>= 8;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:60:0x0137  */
    /* JADX WARN: Code duplicated, block: B:62:0x0143  */
    /* JADX WARN: Code duplicated, block: B:64:0x014f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0152 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object, java.util.List] */
    public static final Object k(A a3, G g4, C0028l c0028l, i iVar, w2.a aVar) {
        C0038w c0038w;
        C.r rVar;
        C0914b0 c0914b0;
        ?? r0;
        int size;
        s sVar;
        A a4 = a3;
        G g5 = g4;
        if (aVar instanceof C0038w) {
            c0038w = (C0038w) aVar;
            int i4 = c0038w.f545g;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0038w.f545g = i4 - Integer.MIN_VALUE;
            } else {
                c0038w = new C0038w(aVar);
            }
        } else {
            c0038w = new C0038w(aVar);
        }
        C0038w c0038w2 = c0038w;
        Object objD = c0038w2.f544f;
        p083v2.a aVar2 = p083v2.a.f12117d;
        int i5 = c0038w2.f545g;
        int i6 = 0;
        if (i5 == 0) {
            p064q2.a.e(objD);
            s sVar2 = (s) c0028l.f509g;
            s sVar3 = (s) iVar.f9470a.get(0);
            if (sVar2 != null) {
                long j4 = sVar3.f9489b - sVar2.f9489b;
                N0 n4 = (N0) c0028l.f508f;
                if (j4 >= n4.b()) {
                    c0028l.f507e = 1;
                } else if (p005b0.c.c(p005b0.c.g(sVar2.f9490c, sVar3.f9490c)) < F.g(n4, sVar2.f9496i)) {
                    c0028l.f507e++;
                } else {
                    c0028l.f507e = 1;
                }
            } else {
                c0028l.f507e = 1;
            }
            c0028l.f509g = sVar3;
            s sVar4 = (s) iVar.f9470a.get(0);
            int i7 = c0028l.f507e;
            if (i7 != 1) {
                rVar = i7 != 2 ? C0034s.f529f : C0034s.f528e;
            } else {
                rVar = C0034s.f527d;
            }
            C.r rVar2 = rVar;
            long j5 = sVar4.f9490c;
            X x3 = (X) g5.f30e;
            boolean z3 = false;
            if (x3.h() && x3.j().f2271a.f655a.length() != 0 && (c0914b0 = x3.f424d) != null && c0914b0.d() != null) {
                p001a0.p pVar = x3.f429i;
                if (pVar != null) {
                    pVar.b();
                }
                x3.f432l = j5;
                x3.f437q = -1;
                x3.f(true);
                g4.C(x3.j(), x3.f432l, true, rVar2);
                z3 = true;
            }
            if (z3) {
                A.w wVar = new A.w(g5, rVar2, 1);
                c0038w2.f542d = a4;
                c0038w2.f543e = g5;
                c0038w2.f545g = 2;
                objD = F.d(a4, sVar4.f9488a, wVar, c0038w2);
                if (objD == aVar2) {
                    return aVar2;
                }
                if (((Boolean) objD).booleanValue()) {
                    r0 = a4.f9434h.f9442v.f9470a;
                    size = r0.size();
                    while (i6 < size) {
                        sVar = (s) r0.get(i6);
                        if (q.b(sVar)) {
                            sVar.a();
                        }
                        i6++;
                    }
                }
                g5.getClass();
            }
        } else if (i5 == 1) {
            G g6 = c0038w2.f543e;
            A a5 = c0038w2.f542d;
            p064q2.a.e(objD);
            if (((Boolean) objD).booleanValue()) {
                ?? r4 = a5.f9434h.f9442v.f9470a;
                int size2 = r4.size();
                while (i6 < size2) {
                    s sVar5 = (s) r4.get(i6);
                    if (q.b(sVar5)) {
                        sVar5.a();
                    }
                    i6++;
                }
            }
            g6.getClass();
        } else {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            G g7 = c0038w2.f543e;
            A a6 = c0038w2.f542d;
            p064q2.a.e(objD);
            g5 = g7;
            a4 = a6;
            if (((Boolean) objD).booleanValue()) {
                r0 = a4.f9434h.f9442v.f9470a;
                size = r0.size();
                while (i6 < size) {
                    sVar = (s) r0.get(i6);
                    if (q.b(sVar)) {
                        sVar.a();
                    }
                    i6++;
                }
            }
            g5.getClass();
        }
        return y.f10150a;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00aa A[Catch: CancellationException -> 0x0030, TryCatch #0 {CancellationException -> 0x0030, blocks: (B:13:0x002b, B:36:0x00a2, B:38:0x00aa, B:40:0x00b6, B:42:0x00c2, B:43:0x00c5, B:44:0x00c8, B:45:0x00cc, B:20:0x0041, B:26:0x0065, B:28:0x0069, B:33:0x0087, B:23:0x004b), top: B:50:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b6 A[Catch: CancellationException -> 0x0030, TryCatch #0 {CancellationException -> 0x0030, blocks: (B:13:0x002b, B:36:0x00a2, B:38:0x00aa, B:40:0x00b6, B:42:0x00c2, B:43:0x00c5, B:44:0x00c8, B:45:0x00cc, B:20:0x0041, B:26:0x0065, B:28:0x0069, B:33:0x0087, B:23:0x004b), top: B:50:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c2 A[Catch: CancellationException -> 0x0030, TryCatch #0 {CancellationException -> 0x0030, blocks: (B:13:0x002b, B:36:0x00a2, B:38:0x00aa, B:40:0x00b6, B:42:0x00c2, B:43:0x00c5, B:44:0x00c8, B:45:0x00cc, B:20:0x0041, B:26:0x0065, B:28:0x0069, B:33:0x0087, B:23:0x004b), top: B:50:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00cc A[Catch: CancellationException -> 0x0030, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x0030, blocks: (B:13:0x002b, B:36:0x00a2, B:38:0x00aa, B:40:0x00b6, B:42:0x00c2, B:43:0x00c5, B:44:0x00c8, B:45:0x00cc, B:20:0x0041, B:26:0x0065, B:28:0x0069, B:33:0x0087, B:23:0x004b), top: B:50:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object, java.util.List] */
    public static final Object l(A a3, p090y.m0 m0Var, i iVar, w2.a aVar) {
        C0041z c0041z;
        s sVar;
        ?? r11;
        int size;
        s sVar2;
        if (aVar instanceof C0041z) {
            c0041z = (C0041z) aVar;
            int i4 = c0041z.f559h;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0041z.f559h = i4 - Integer.MIN_VALUE;
            } else {
                c0041z = new C0041z(aVar);
            }
        } else {
            c0041z = new C0041z(aVar);
        }
        Object objC = c0041z.f558g;
        p083v2.a aVar2 = p083v2.a.f12117d;
        int i5 = c0041z.f559h;
        boolean z3 = true;
        try {
            if (i5 != 0) {
                if (i5 == 1) {
                    s sVar3 = c0041z.f557f;
                    m0Var = c0041z.f556e;
                    A a4 = c0041z.f555d;
                    p064q2.a.e(objC);
                    sVar = sVar3;
                    a3 = a4;
                } else {
                    if (i5 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    m0Var = c0041z.f556e;
                    a3 = c0041z.f555d;
                    p064q2.a.e(objC);
                }
                if (((Boolean) objC).booleanValue()) {
                    r11 = a3.f9434h.f9442v.f9470a;
                    size = r11.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        sVar2 = (s) r11.get(i6);
                        if (q.b(sVar2)) {
                            sVar2.a();
                        }
                    }
                    m0Var.a();
                } else {
                    m0Var.onCancel();
                }
                return y.f10150a;
            }
            p064q2.a.e(objC);
            sVar = (s) l.H(iVar.f9470a);
            long j4 = sVar.f9488a;
            c0041z.f555d = a3;
            c0041z.f556e = m0Var;
            c0041z.f557f = sVar;
            c0041z.f559h = 1;
            objC = F.c(a3, j4, c0041z);
            if (objC == aVar2) {
                return aVar2;
            }
            s sVar4 = (s) objC;
            if (sVar4 != null) {
                long j5 = sVar4.f9490c;
                if (p005b0.c.c(p005b0.c.g(sVar.f9490c, j5)) >= F.g(a3.j(), sVar.f9496i)) {
                    z3 = false;
                }
                if (z3) {
                    m0Var.c(j5);
                    long j6 = sVar4.f9488a;
                    C.A a5 = new C.A(m0Var, 0);
                    c0041z.f555d = a3;
                    c0041z.f556e = m0Var;
                    c0041z.f557f = null;
                    c0041z.f559h = 2;
                    objC = F.d(a3, j6, a5, c0041z);
                    if (objC == aVar2) {
                        return aVar2;
                    }
                    if (((Boolean) objC).booleanValue()) {
                        r11 = a3.f9434h.f9442v.f9470a;
                        size = r11.size();
                        while (i6 < size) {
                            sVar2 = (s) r11.get(i6);
                            if (q.b(sVar2)) {
                                sVar2.a();
                            }
                        }
                        m0Var.a();
                    } else {
                        m0Var.onCancel();
                    }
                }
            }
            return y.f10150a;
        } catch (CancellationException e4) {
            m0Var.onCancel();
            throw e4;
        }
    }

    public static long m(long j4, long j5) {
        long j6 = j4 + j5;
        if (((j4 ^ j5) < 0) || ((j4 ^ j6) >= 0)) {
            return j6;
        }
        StringBuilder sb = new StringBuilder("overflow: checkedAdd(");
        sb.append(j4);
        sb.append(", ");
        throw new ArithmeticException(B.j.h(j5, ")", sb));
    }

    public static final V.q n(V.q qVar, P p4) {
        return androidx.compose.ui.graphics.a.b(qVar, 0.0f, 0.0f, p4, true, 124927);
    }

    public static final V.q o(V.q qVar) {
        return androidx.compose.ui.graphics.a.b(qVar, 0.0f, 0.0f, null, true, 126975);
    }

    public static final boolean p(p005b0.d dVar, float f4, float f5) {
        return f4 <= dVar.f7064c && dVar.f7062a <= f4 && f5 <= dVar.f7065d && dVar.f7063b <= f5;
    }

    public static long q(long j4, long j5, RoundingMode roundingMode) {
        roundingMode.getClass();
        long j6 = j4 / j5;
        long j7 = j4 - (j5 * j6);
        if (j7 == 0) {
            return j6;
        }
        int i4 = ((int) ((j4 ^ j5) >> 63)) | 1;
        switch (p007b2.d.f7081a[roundingMode.ordinal()]) {
            case 1:
                if (j7 == 0) {
                    return j6;
                }
                throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
            case 2:
                return j6;
            case 3:
                if (i4 >= 0) {
                    return j6;
                }
                break;
            case 4:
                break;
            case 5:
                if (i4 <= 0) {
                    return j6;
                }
                break;
            case 6:
            case 7:
            case 8:
                long jAbs = Math.abs(j7);
                long jAbs2 = jAbs - (Math.abs(j5) - jAbs);
                if (jAbs2 == 0) {
                    if (roundingMode != RoundingMode.HALF_UP && (roundingMode != RoundingMode.HALF_EVEN || (1 & j6) == 0)) {
                        return j6;
                    }
                } else if (jAbs2 <= 0) {
                    return j6;
                }
            default:
                throw new AssertionError();
        }
        return j6 + ((long) i4);
    }

    public static final boolean r(int i4, int i5) {
        return i4 == i5;
    }

    public static Object s(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        if (obj2 != null) {
            return obj2;
        }
        throw new NullPointerException("Both parameters are null");
    }

    public static long t(long j4, long j5) {
        p000a.a.X(CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, j4);
        p000a.a.X("b", j5);
        if (j4 == 0) {
            return j5;
        }
        if (j5 == 0) {
            return j4;
        }
        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j4);
        long jNumberOfTrailingZeros = j4 >> iNumberOfTrailingZeros;
        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(j5);
        long j6 = j5 >> iNumberOfTrailingZeros2;
        while (jNumberOfTrailingZeros != j6) {
            long j7 = jNumberOfTrailingZeros - j6;
            long j8 = (j7 >> 63) & j7;
            long j9 = (j7 - j8) - j8;
            j6 += j8;
            jNumberOfTrailingZeros = j9 >> Long.numberOfTrailingZeros(j9);
        }
        return jNumberOfTrailingZeros << Math.min(iNumberOfTrailingZeros, iNumberOfTrailingZeros2);
    }

    public static final UserProfile u(j4 j4Var) {
        Object next;
        E2.l.e("<this>", j4Var);
        List list = j4Var.f4703h;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!E2.l.a(((UserProfile) next).getId(), j4Var.f4704i));
        UserProfile userProfile = (UserProfile) next;
        return userProfile == null ? (UserProfile) l.I(list) : userProfile;
    }

    public static final int v(I0.y yVar, int i4) {
        boolean z3 = yVar.compareTo(I0.y.f1771g) >= 0;
        boolean zA = I0.s.a(i4, 1);
        if (zA && z3) {
            return 3;
        }
        if (z3) {
            return 1;
        }
        return zA ? 2 : 0;
    }

    public static final C0621f w() {
        C0621f c0621f = f1406a;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("AutoMirrored.Rounded.ArrowBack", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i4 = p031i0.G.f8411a;
        p009c0.S s3 = new p009c0.S(C0518u.f7293b);
        z zVar = new z(3, false);
        zVar.m(19.0f, 11.0f);
        zVar.i(7.83f);
        zVar.l(4.88f, -4.88f);
        zVar.h(0.39f, -0.39f, 0.39f, -1.03f, 0.0f, -1.42f);
        zVar.h(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        zVar.l(-6.59f, 6.59f);
        zVar.h(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        zVar.l(6.59f, 6.59f);
        zVar.h(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        zVar.h(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        zVar.k(7.83f, 13.0f);
        zVar.i(19.0f);
        zVar.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        zVar.o(-0.45f, -1.0f, -1.0f, -1.0f);
        zVar.f();
        C0620e.a(c0620e, zVar.f883d, s3);
        C0621f c0621fB = c0620e.b();
        f1406a = c0621fB;
        return c0621fB;
    }

    public static final C0621f x() {
        C0621f c0621f = f1407b;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.AutoAwesome", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = p031i0.G.f8411a;
        p009c0.S s3 = new p009c0.S(C0518u.f7293b);
        z zVar = new z(3, false);
        zVar.m(19.46f, 8.0f);
        zVar.l(0.79f, -1.75f);
        zVar.k(22.0f, 5.46f);
        zVar.h(0.39f, -0.18f, 0.39f, -0.73f, 0.0f, -0.91f);
        zVar.l(-1.75f, -0.79f);
        zVar.k(19.46f, 2.0f);
        zVar.h(-0.18f, -0.39f, -0.73f, -0.39f, -0.91f, 0.0f);
        zVar.l(-0.79f, 1.75f);
        zVar.k(16.0f, 4.54f);
        zVar.h(-0.39f, 0.18f, -0.39f, 0.73f, 0.0f, 0.91f);
        zVar.l(1.75f, 0.79f);
        zVar.k(18.54f, 8.0f);
        zVar.g(18.72f, 8.39f, 19.28f, 8.39f, 19.46f, 8.0f);
        zVar.f();
        zVar.m(11.5f, 9.5f);
        zVar.k(9.91f, 6.0f);
        zVar.g(9.56f, 5.22f, 8.44f, 5.22f, 8.09f, 6.0f);
        zVar.k(6.5f, 9.5f);
        zVar.k(3.0f, 11.09f);
        zVar.h(-0.78f, 0.36f, -0.78f, 1.47f, 0.0f, 1.82f);
        zVar.l(3.5f, 1.59f);
        zVar.k(8.09f, 18.0f);
        zVar.h(0.36f, 0.78f, 1.47f, 0.78f, 1.82f, 0.0f);
        zVar.l(1.59f, -3.5f);
        zVar.l(3.5f, -1.59f);
        zVar.h(0.78f, -0.36f, 0.78f, -1.47f, 0.0f, -1.82f);
        zVar.k(11.5f, 9.5f);
        zVar.f();
        zVar.m(18.54f, 16.0f);
        zVar.l(-0.79f, 1.75f);
        zVar.k(16.0f, 18.54f);
        zVar.h(-0.39f, 0.18f, -0.39f, 0.73f, 0.0f, 0.91f);
        zVar.l(1.75f, 0.79f);
        zVar.k(18.54f, 22.0f);
        zVar.h(0.18f, 0.39f, 0.73f, 0.39f, 0.91f, 0.0f);
        zVar.l(0.79f, -1.75f);
        zVar.k(22.0f, 19.46f);
        zVar.h(0.39f, -0.18f, 0.39f, -0.73f, 0.0f, -0.91f);
        zVar.l(-1.75f, -0.79f);
        zVar.k(19.46f, 16.0f);
        zVar.g(19.28f, 15.61f, 18.72f, 15.61f, 18.54f, 16.0f);
        zVar.f();
        C0620e.a(c0620e, zVar.f883d, s3);
        C0621f c0621fB = c0620e.b();
        f1407b = c0621fB;
        return c0621fB;
    }

    public static final C0621f y() {
        C0621f c0621f = f1408c;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.Download", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = p031i0.G.f8411a;
        p009c0.S s3 = new p009c0.S(C0518u.f7293b);
        z zVar = new z(3, false);
        zVar.m(16.59f, 9.0f);
        zVar.i(15.0f);
        zVar.q(4.0f);
        zVar.h(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        zVar.j(-4.0f);
        zVar.h(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        zVar.r(5.0f);
        zVar.i(7.41f);
        zVar.h(-0.89f, 0.0f, -1.34f, 1.08f, -0.71f, 1.71f);
        zVar.l(4.59f, 4.59f);
        zVar.h(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        zVar.l(4.59f, -4.59f);
        zVar.h(0.63f, -0.63f, 0.19f, -1.71f, -0.7f, -1.71f);
        zVar.f();
        zVar.m(5.0f, 19.0f);
        zVar.h(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        zVar.j(12.0f);
        zVar.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        zVar.o(-0.45f, -1.0f, -1.0f, -1.0f);
        zVar.i(6.0f);
        zVar.h(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        zVar.f();
        C0620e.a(c0620e, zVar.f883d, s3);
        C0621f c0621fB = c0620e.b();
        f1408c = c0621fB;
        return c0621fB;
    }

    public static final C0621f z() {
        C0621f c0621f = f1410e;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.LibraryMusic", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = p031i0.G.f8411a;
        p009c0.S s3 = new p009c0.S(C0518u.f7293b);
        z zVar = new z(3, false);
        zVar.m(20.0f, 2.0f);
        zVar.k(8.0f, 2.0f);
        zVar.h(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        zVar.r(12.0f);
        zVar.h(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        zVar.j(12.0f);
        zVar.h(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        zVar.k(22.0f, 4.0f);
        zVar.h(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        zVar.f();
        zVar.m(17.0f, 7.0f);
        zVar.j(-2.0f);
        zVar.r(5.37f);
        zVar.h(0.0f, 1.27f, -0.9f, 2.44f, -2.16f, 2.6f);
        zVar.h(-1.69f, 0.23f, -3.11f, -1.25f, -2.8f, -2.95f);
        zVar.h(0.2f, -1.1f, 1.18f, -1.95f, 2.3f, -2.02f);
        zVar.h(0.63f, -0.04f, 1.2f, 0.16f, 1.66f, 0.51f);
        zVar.k(14.0f, 6.0f);
        zVar.h(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        zVar.j(2.0f);
        zVar.h(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        zVar.o(-0.45f, 1.0f, -1.0f, 1.0f);
        zVar.f();
        zVar.m(3.0f, 6.0f);
        zVar.h(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        zVar.r(13.0f);
        zVar.h(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        zVar.j(13.0f);
        zVar.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        zVar.o(-0.45f, -1.0f, -1.0f, -1.0f);
        zVar.k(5.0f, 20.0f);
        zVar.h(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        zVar.k(4.0f, 7.0f);
        zVar.h(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        zVar.f();
        C0620e.a(c0620e, zVar.f883d, s3);
        C0621f c0621fB = c0620e.b();
        f1410e = c0621fB;
        return c0621fB;
    }
}
