package p072t;

import D2.e;
import E2.l;
import G.C0079o;
import I0.C0091h;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.C0133s0;
import J.InterfaceC0124n0;
import P0.k;
import R.a;
import V.b;
import V.d;
import V.q;
import X0.c;
import androidx.media3.common.util.Log;
import java.util.List;
import p069s0.G;
import p069s0.H;
import p069s0.I;
import p069s0.J;
import p069s0.Q;
import p069s0.W;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: renamed from: t.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0778b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g0 f10837a = new g0(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g0 f10838b = new g0(2);

    public static final void a(q qVar, d dVar, boolean z3, a aVar, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(1781813501);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.g(qVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        int i6 = i5 | 432;
        if ((i4 & 3072) == 0) {
            i6 |= c0127p.i(aVar) ? 2048 : 1024;
        }
        if ((i6 & 1171) == 1170 && c0127p.C()) {
            c0127p.Q();
        } else {
            dVar = b.f3661d;
            z3 = false;
            H hE = AbstractC0790n.e(dVar, false);
            boolean zG = ((i6 & 7168) == 2048) | c0127p.g(hE);
            Object objL = c0127p.L();
            if (zG || objL == C0119l.f2024a) {
                objL = new C0079o(hE, aVar, 5);
                c0127p.f0(objL);
            }
            W.b(qVar, (e) objL, c0127p, i6 & 14);
        }
        d dVar2 = dVar;
        boolean z4 = z3;
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0794s(qVar, dVar2, z4, aVar, i4);
        }
    }

    public static final void b(C0127p c0127p, q qVar) {
        C0789m c0789m = C0789m.f10881c;
        int i4 = c0127p.f2059P;
        q qVarD = V.a.d(c0127p, qVar);
        InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
        InterfaceC0812k.f11355c.getClass();
        C0810i c0810i = C0811j.f11347b;
        C0091h c0091h = c0127p.f2060a;
        c0127p.Z();
        if (c0127p.f2058O) {
            c0127p.m(c0810i);
        } else {
            c0127p.i0();
        }
        C0103d.V(C0811j.f11351f, c0127p, c0789m);
        C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
        C0103d.V(C0811j.f11349d, c0127p, qVarD);
        C0809h c0809h = C0811j.f11352g;
        if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i4))) {
            p046m0.a.h(i4, c0127p, i4, c0809h);
        }
        c0127p.q(true);
    }

    public static long d(int i4, long j4) {
        return p3.l.d(i4 == 1 ? P0.a.j(j4) : P0.a.i(j4), i4 == 1 ? P0.a.h(j4) : P0.a.g(j4), i4 == 1 ? P0.a.i(j4) : P0.a.j(j4), i4 == 1 ? P0.a.g(j4) : P0.a.h(j4));
    }

    public static long e(int i4, long j4) {
        return p3.l.d(0, P0.a.h(j4), (i4 & 4) != 0 ? P0.a.i(j4) : 0, P0.a.g(j4));
    }

    public static final c0 f(G g4) {
        Object objJ = g4.j();
        if (objJ instanceof c0) {
            return (c0) objJ;
        }
        return null;
    }

    public static final float g(c0 c0Var) {
        if (c0Var != null) {
            return c0Var.f10840a;
        }
        return 0.0f;
    }

    public static final q h(q qVar) {
        return V.a.b(qVar, new M(3, 3));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r42v0, resolved type: t.b0 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r1v47, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v48 */
    public static final I i(b0 b0Var, int i4, int i5, int i6, int i7, int i8, J j4, List list, Q[] qArr, int i9, int i10, int[] iArr, int i11) throws Throwable {
        int[] iArr2;
        String str;
        float f4;
        String str2;
        long j5;
        String str3;
        int i12;
        b0 b0Var2;
        int i13;
        int iC;
        int i14;
        int i15;
        String str4;
        long j6;
        String str5;
        long j7;
        boolean z3;
        int i16;
        ?? r4;
        int i17 = i10;
        long j8 = i8;
        int i18 = i17 - i9;
        int[] iArr3 = new int[i18];
        int i19 = i9;
        float f5 = 0.0f;
        int i20 = 0;
        int i21 = 0;
        int iMin = 0;
        int i22 = 0;
        while (i19 < i17) {
            G g4 = (G) list.get(i19);
            float fG = g(f(g4));
            if (fG > 0.0f) {
                f5 += fG;
                i20++;
                j8 = j8;
                i18 = i18;
            } else {
                int i23 = i6 - i21;
                Q qC = qArr[i19];
                if (qC == null) {
                    if (i6 == Integer.MAX_VALUE) {
                        r4 = 0;
                        i16 = Log.LOG_LEVEL_OFF;
                    } else {
                        i16 = i23 < 0 ? 0 : i23;
                        r4 = 0;
                    }
                    qC = g4.c(b0Var.c(r4, r4, i16, i7));
                } else {
                    j8 = j8;
                }
                Q q4 = qC;
                int i24 = b0Var.i(q4);
                int iD = b0Var.d(q4);
                iArr3[i19 - i9] = i24;
                int i25 = i23 - i24;
                if (i25 < 0) {
                    i25 = 0;
                }
                iMin = Math.min(i8, i25);
                i21 += i24 + iMin;
                int iMax = Math.max(i22, iD);
                qArr[i19] = q4;
                i22 = iMax;
            }
            i19++;
            i18 = i18;
            j8 = j8;
        }
        long j9 = j8;
        int i26 = i18;
        int i27 = i22;
        if (i20 == 0) {
            i14 = i21 - iMin;
            i12 = i4;
            iArr2 = iArr3;
            iC = 0;
            i13 = 0;
            b0Var2 = b0Var;
        } else {
            int i28 = i6 != Integer.MAX_VALUE ? i6 : i4;
            long j10 = ((long) (i20 - 1)) * j9;
            long j11 = ((long) (i28 - i21)) - j10;
            if (j11 < 0) {
                j11 = 0;
            }
            float f6 = j11 / f5;
            int i29 = i9;
            long jRound = j11;
            while (true) {
                iArr2 = iArr3;
                str = "weightedSize ";
                f4 = f5;
                str2 = "weightChildrenCount ";
                j5 = j11;
                str3 = "remainingToTarget ";
                if (i29 >= i17) {
                    break;
                }
                float fG2 = g(f((G) list.get(i29)));
                long j12 = j10;
                float f7 = f6 * fG2;
                try {
                    jRound -= (long) Math.round(f7);
                    i29++;
                    i17 = i10;
                    iArr3 = iArr2;
                    f5 = f4;
                    j11 = j5;
                    j10 = j12;
                } catch (IllegalArgumentException e4) {
                    throw new IllegalArgumentException("This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/297974033 mainAxisMax " + i6 + "mainAxisMin " + i4 + "targetSpace " + i28 + "arrangementSpacingPx " + j9 + "weightChildrenCount " + i20 + "fixedSpace " + i21 + "arrangementSpacingTotal " + j12 + str3 + j5 + "totalWeight " + f4 + "weightUnitSpace " + f6 + "itemWeight " + fG2 + str + f7).initCause(e4);
                }
            }
            long j13 = j10;
            long j14 = j5;
            i12 = i4;
            String str6 = "arrangementSpacingTotal ";
            long j15 = j9;
            String str7 = "totalWeight ";
            String str8 = "weightUnitSpace ";
            int i30 = i27;
            String str9 = "fixedSpace ";
            int i31 = i21;
            int i32 = 0;
            int i33 = i9;
            while (i33 < i10) {
                if (qArr[i33] == null) {
                    G g5 = (G) list.get(i33);
                    c0 c0VarF = f(g5);
                    int i34 = i20;
                    float fG3 = g(c0VarF);
                    if (fG3 <= 0.0f) {
                        throw new IllegalStateException("All weights <= 0 should have placeables");
                    }
                    String str10 = str2;
                    int iSignum = Long.signum(jRound);
                    long j16 = j15;
                    jRound -= (long) iSignum;
                    float f8 = f6 * fG3;
                    int iMax2 = Math.max(0, Math.round(f8) + iSignum);
                    if (c0VarF != null) {
                        try {
                            z3 = c0VarF.f10841b;
                        } catch (IllegalArgumentException e5) {
                            e = e5;
                            f6 = f6;
                            fG3 = fG3;
                            str7 = str7;
                            throw new IllegalArgumentException("This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/300280216 mainAxisMax " + i6 + "mainAxisMin " + i12 + "targetSpace " + i28 + "arrangementSpacingPx " + j16 + str10 + i34 + str9 + i31 + str6 + j13 + str3 + j14 + str7 + f4 + str8 + f6 + "weight " + fG3 + str + f8 + "crossAxisDesiredSize nullremainderUnit " + iSignum + "childMainAxisSize " + iMax2).initCause(e);
                        }
                    } else {
                        z3 = true;
                    }
                    try {
                        Q qC2 = g5.c(b0Var.c(true, (!z3 || iMax2 == Integer.MAX_VALUE) ? 0 : iMax2, iMax2, i7));
                        int i35 = b0Var.i(qC2);
                        int iD2 = b0Var.d(qC2);
                        iArr2[i33 - i9] = i35;
                        i32 += i35;
                        int iMax3 = Math.max(i30, iD2);
                        qArr[i33] = qC2;
                        i30 = iMax3;
                        i15 = i34;
                        str5 = str10;
                        j7 = j13;
                        j6 = j16;
                        str4 = str3;
                    } catch (IllegalArgumentException e6) {
                        e = e6;
                        throw new IllegalArgumentException("This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/300280216 mainAxisMax " + i6 + "mainAxisMin " + i12 + "targetSpace " + i28 + "arrangementSpacingPx " + j16 + str10 + i34 + str9 + i31 + str6 + j13 + str3 + j14 + str7 + f4 + str8 + f6 + "weight " + fG3 + str + f8 + "crossAxisDesiredSize nullremainderUnit " + iSignum + "childMainAxisSize " + iMax2).initCause(e);
                    }
                } else {
                    i15 = i20;
                    str4 = str3;
                    j6 = j15;
                    str5 = str2;
                    j7 = j13;
                }
                i33++;
                i20 = i15;
                j14 = j14;
                str9 = str9;
                long j17 = j7;
                i31 = i31;
                f4 = f4;
                str2 = str5;
                f6 = f6;
                str = str;
                j15 = j6;
                str8 = str8;
                str7 = str7;
                str3 = str4;
                str6 = str6;
                j13 = j17;
            }
            b0Var2 = b0Var;
            int i36 = i31;
            i13 = 0;
            iC = E1.b.C((int) (((long) i32) + j13), 0, i6 - i36);
            i14 = i36;
            i27 = i30;
        }
        int i37 = iC + i14;
        if (i37 < 0) {
            i37 = i13;
        }
        int iMax4 = Math.max(i37, i12);
        int iMax5 = Math.max(i27, Math.max(i5, i13));
        int[] iArr4 = new int[i26];
        for (int i38 = i13; i38 < i26; i38++) {
            iArr4[i38] = i13;
        }
        b0Var2.g(iMax4, j4, iArr2, iArr4);
        return b0Var.h(qArr, j4, iArr4, iMax4, iMax5, iArr, i11, i9, i10);
    }

    public static final long j(long j4) {
        return p3.l.d(P0.a.j(j4), P0.a.h(j4), P0.a.i(j4), P0.a.g(j4));
    }

    public static final U k(c cVar) {
        return new U(cVar.f5235a, cVar.f5236b, cVar.f5237c, cVar.f5238d);
    }

    public abstract int c(int i4, k kVar);
}
