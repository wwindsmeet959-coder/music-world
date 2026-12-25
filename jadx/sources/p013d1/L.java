package p013d1;

import A.A;
import B.j;
import G.C0079o;
import J.AbstractC0128p0;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.C0133s0;
import N2.v;
import R.a;
import R.f;
import S.k;
import S.m;
import S.o;
import S0.q;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.inputmethod.EditorInfo;
import java.net.IDN;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p028h1.C0603m;
import p054o0.d;
import p054o0.s;
import p058p0.b;
import p058p0.c;
import p067r2.t;
import p080v.K;
import p080v.N;
import p3.l;
import u3.C0834h;
import u3.C0837k;

/* JADX INFO: loaded from: classes.dex */
public abstract class L {
    public static final void a(a aVar, C0127p c0127p, int i4) {
        int i5;
        int i6 = 4;
        c0127p.X(674185128);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(aVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i5 & 3) == 2 && c0127p.C()) {
            c0127p.Q();
        } else {
            AbstractC0128p0 abstractC0128p0 = m.f3081a;
            k kVar = (k) c0127p.l(abstractC0128p0);
            Object[] objArr = {kVar};
            p080v.L l4 = p080v.L.f11562e;
            K k4 = new K(kVar, 1);
            A a3 = o.f3082a;
            A a4 = new A(l4, k4, 7);
            boolean zI = c0127p.i(kVar);
            Object objL = c0127p.L();
            if (zI || objL == C0119l.f2024a) {
                objL = new p057p.K(9, kVar);
                c0127p.f0(objL);
            }
            Object obj = (N) l.Z(objArr, a4, (D2.a) objL, c0127p, 0, 4);
            C0103d.a(abstractC0128p0.a(obj), f.b(1863926504, new C0079o(obj, aVar, 8), c0127p), c0127p, 56);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new q(aVar, i4, i6);
        }
    }

    public static final void b(c cVar, s sVar) {
        boolean zA = p054o0.q.a(sVar);
        b bVar = cVar.f10001b;
        b bVar2 = cVar.f10000a;
        if (zA) {
            p058p0.a[] aVarArr = bVar2.f9995d;
            p067r2.k.F(aVarArr, 0, aVarArr.length);
            bVar2.f9996e = 0;
            p058p0.a[] aVarArr2 = bVar.f9995d;
            p067r2.k.F(aVarArr2, 0, aVarArr2.length);
            bVar.f9996e = 0;
            cVar.f10002c = 0L;
        }
        boolean zC = p054o0.q.c(sVar);
        long j4 = sVar.f9489b;
        if (!zC) {
            List list = sVar.f9498k;
            if (list == null) {
                list = t.f10570d;
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                d dVar = (d) list.get(i4);
                long j5 = dVar.f9451a;
                long j6 = dVar.f9453c;
                bVar2.a(p005b0.c.d(j6), j5);
                bVar.a(p005b0.c.e(j6), j5);
            }
            long j7 = sVar.f9499l;
            bVar2.a(p005b0.c.d(j7), j4);
            bVar.a(p005b0.c.e(j7), j4);
        }
        if (p054o0.q.c(sVar) && j4 - cVar.f10002c > 40) {
            p058p0.a[] aVarArr3 = bVar2.f9995d;
            p067r2.k.F(aVarArr3, 0, aVarArr3.length);
            bVar2.f9996e = 0;
            p058p0.a[] aVarArr4 = bVar.f9995d;
            p067r2.k.F(aVarArr4, 0, aVarArr4.length);
            bVar.f9996e = 0;
            cVar.f10002c = 0L;
        }
        cVar.f10002c = j4;
    }

    public static void c(long j4, C0834h c0834h, int i4, ArrayList arrayList, int i5, int i6, ArrayList arrayList2) {
        int i7;
        int i8;
        int i9;
        int i10 = i4;
        if (i5 >= i6) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        for (int i11 = i5; i11 < i6; i11++) {
            if (((C0837k) arrayList.get(i11)).c() < i10) {
                throw new IllegalArgumentException("Failed requirement.");
            }
        }
        C0837k c0837k = (C0837k) arrayList.get(i5);
        C0837k c0837k2 = (C0837k) arrayList.get(i6 - 1);
        int i12 = -1;
        if (i10 == c0837k.c()) {
            int iIntValue = ((Number) arrayList2.get(i5)).intValue();
            int i13 = i5 + 1;
            C0837k c0837k3 = (C0837k) arrayList.get(i13);
            i7 = i13;
            i8 = iIntValue;
            c0837k = c0837k3;
        } else {
            i7 = i5;
            i8 = -1;
        }
        if (c0837k.h(i10) == c0837k2.h(i10)) {
            int iMin = Math.min(c0837k.c(), c0837k2.c());
            int i14 = 0;
            for (int i15 = i10; i15 < iMin && c0837k.h(i15) == c0837k2.h(i15); i15++) {
                i14++;
            }
            long j5 = 4;
            long j6 = (c0834h.f11489e / j5) + j4 + ((long) 2) + ((long) i14) + 1;
            c0834h.a0(-i14);
            c0834h.a0(i8);
            int i16 = i14 + i10;
            while (i10 < i16) {
                c0834h.a0(c0837k.h(i10) & 255);
                i10++;
            }
            if (i7 + 1 == i6) {
                if (i16 != ((C0837k) arrayList.get(i7)).c()) {
                    throw new IllegalStateException("Check failed.");
                }
                c0834h.a0(((Number) arrayList2.get(i7)).intValue());
                return;
            } else {
                C0834h c0834h2 = new C0834h();
                c0834h.a0(((int) ((c0834h2.f11489e / j5) + j6)) * (-1));
                c(j6, c0834h2, i16, arrayList, i7, i6, arrayList2);
                c0834h.X(c0834h2);
                return;
            }
        }
        int i17 = 1;
        for (int i18 = i7 + 1; i18 < i6; i18++) {
            if (((C0837k) arrayList.get(i18 - 1)).h(i10) != ((C0837k) arrayList.get(i18)).h(i10)) {
                i17++;
            }
        }
        long j7 = 4;
        long j8 = (c0834h.f11489e / j7) + j4 + ((long) 2) + ((long) (i17 * 2));
        c0834h.a0(i17);
        c0834h.a0(i8);
        for (int i19 = i7; i19 < i6; i19++) {
            int iH = ((C0837k) arrayList.get(i19)).h(i10);
            if (i19 == i7 || iH != ((C0837k) arrayList.get(i19 - 1)).h(i10)) {
                c0834h.a0(iH & 255);
            }
        }
        C0834h c0834h3 = new C0834h();
        int i20 = i7;
        while (i20 < i6) {
            byte bH = ((C0837k) arrayList.get(i20)).h(i10);
            int i21 = i20 + 1;
            int i22 = i21;
            while (true) {
                if (i22 >= i6) {
                    i9 = i6;
                    break;
                } else {
                    if (bH != ((C0837k) arrayList.get(i22)).h(i10)) {
                        i9 = i22;
                        break;
                    }
                    i22++;
                }
            }
            if (i21 == i9 && i10 + 1 == ((C0837k) arrayList.get(i20)).c()) {
                c0834h.a0(((Number) arrayList2.get(i20)).intValue());
            } else {
                c0834h.a0(((int) ((c0834h3.f11489e / j7) + j8)) * i12);
                c(j8, c0834h3, i10 + 1, arrayList, i20, i9, arrayList2);
            }
            c0834h3 = c0834h3;
            i20 = i9;
            i12 = -1;
        }
        c0834h.X(c0834h3);
    }

    public static void d(int i4, int i5, int i6) {
        if (i4 >= 0 && i5 <= i6) {
            if (i4 > i5) {
                throw new IllegalArgumentException(p046m0.a.d(i4, i5, "startIndex: ", " > endIndex: "));
            }
            return;
        }
        throw new IndexOutOfBoundsException("startIndex: " + i4 + ", endIndex: " + i5 + ", size: " + i6);
    }

    public static void e(Object obj, Class cls) {
        if (obj != null) {
            return;
        }
        throw new IllegalStateException(cls.getCanonicalName() + " must be set");
    }

    public static void f(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
        }
    }

    public static void g(int i4, int i5, int i6) {
        if (i4 >= 0 && i5 <= i6) {
            if (i4 > i5) {
                throw new IllegalArgumentException(p046m0.a.d(i4, i5, "fromIndex: ", " > toIndex: "));
            }
            return;
        }
        throw new IndexOutOfBoundsException("fromIndex: " + i4 + ", toIndex: " + i5 + ", size: " + i6);
    }

    public static int h(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static int i(String str, int i4, int i5, boolean z3) {
        while (i4 < i5) {
            char cCharAt = str.charAt(i4);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || ('0' <= cCharAt && cCharAt < ':') || (('a' <= cCharAt && cCharAt < '{') || (('A' <= cCharAt && cCharAt < '[') || cCharAt == ':'))) == (!z3)) {
                return i4;
            }
            i4++;
        }
        return i5;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0062  */
    /* JADX WARN: Code duplicated, block: B:50:0x008e A[LOOP:2: B:25:0x004c->B:50:0x008e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b1 A[LOOP:1: B:56:0x00a5->B:59:0x00b1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x00b7 A[EDGE_INSN: B:82:0x00b7->B:60:0x00b7 BREAK  A[LOOP:1: B:56:0x00a5->B:59:0x00b1], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [int] */
    /* JADX WARN: Type inference failed for: r14v5 */
    public static final InetAddress j(int i4, int i5, String str) {
        int i6;
        ?? r14;
        int i7;
        char cCharAt;
        int i8;
        int i9;
        int i10;
        int iR;
        int i11 = 16;
        byte[] bArr = new byte[16];
        boolean z3 = false;
        int i12 = i4;
        int i13 = 0;
        int i14 = -1;
        int i15 = -1;
        while (true) {
            if (i12 >= i5) {
                i6 = i11;
                break;
            }
            if (i13 == i11) {
                return null;
            }
            int i16 = i12 + 2;
            if (i16 <= i5 && v.r0(str, "::", i12, z3)) {
                if (i14 != -1) {
                    return null;
                }
                i13 += 2;
                if (i16 == i5) {
                    i6 = i11;
                    i14 = i13;
                    break;
                }
                i14 = i13;
                i15 = i16;
                i12 = i15;
                i9 = 0;
                while (i12 < i5) {
                    iR = i3.b.r(str.charAt(i12));
                    if (iR != -1) {
                        break;
                        break;
                    }
                    i9 = (i9 << 4) + iR;
                    i12++;
                }
                i10 = i12 - i15;
                if (i10 != 0) {
                }
                return null;
            }
            if (i13 != 0) {
                if (!v.r0(str, ":", i12, z3)) {
                    if (v.r0(str, ".", i12, z3)) {
                        int i17 = i13 - 2;
                        int i18 = i17;
                        while (i15 < i5) {
                            if (i18 != i11) {
                                if (i18 == i17) {
                                    r14 = z3;
                                    i7 = i15;
                                    while (i7 < i5) {
                                        cCharAt = str.charAt(i7);
                                        if (E2.l.f(cCharAt, 48) < 0 || E2.l.f(cCharAt, 57) > 0) {
                                            break;
                                        }
                                        if ((r14 != 0 || i15 == i7) && (i8 = ((r14 * 10) + cCharAt) - 48) <= 255) {
                                            i7++;
                                            r14 = i8;
                                        }
                                    }
                                    if (i7 - i15 == 0) {
                                        bArr[i18] = (byte) r14;
                                        i18++;
                                        i15 = i7;
                                        i11 = 16;
                                        z3 = false;
                                    }
                                } else if (str.charAt(i15) == '.') {
                                    i15++;
                                    r14 = z3;
                                    i7 = i15;
                                    while (i7 < i5) {
                                        cCharAt = str.charAt(i7);
                                        if (E2.l.f(cCharAt, 48) < 0) {
                                            break;
                                        }
                                        break;
                                        break;
                                    }
                                    if (i7 - i15 == 0) {
                                        bArr[i18] = (byte) r14;
                                        i18++;
                                        i15 = i7;
                                        i11 = 16;
                                        z3 = false;
                                    }
                                }
                            }
                        }
                        if (i18 == i13 + 2) {
                            i13 += 2;
                            i6 = 16;
                            break;
                        }
                    }
                    return null;
                }
                i12++;
            }
            i15 = i12;
            i12 = i15;
            i9 = 0;
            while (i12 < i5) {
                iR = i3.b.r(str.charAt(i12));
                if (iR != -1) {
                    break;
                }
                i9 = (i9 << 4) + iR;
                i12++;
            }
            i10 = i12 - i15;
            if (i10 != 0 || i10 > 4) {
                return null;
            }
            int i19 = i13 + 1;
            bArr[i13] = (byte) ((i9 >>> 8) & 255);
            i13 += 2;
            bArr[i19] = (byte) (i9 & 255);
            i11 = 16;
            z3 = false;
        }
        if (i13 != i6) {
            if (i14 == -1) {
                return null;
            }
            int i20 = i13 - i14;
            System.arraycopy(bArr, i14, bArr, 16 - i20, i20);
            Arrays.fill(bArr, i14, (16 - i13) + i14, (byte) 0);
        }
        return InetAddress.getByAddress(bArr);
    }

    public static boolean k(String str, String str2) {
        E2.l.e("current", str);
        if (str.equals(str2)) {
            return true;
        }
        if (str.length() != 0) {
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (i4 < str.length()) {
                char cCharAt = str.charAt(i4);
                int i7 = i6 + 1;
                if (i6 != 0 || cCharAt == '(') {
                    if (cCharAt == '(') {
                        i5++;
                    } else if (cCharAt != ')' || (i5 = i5 - 1) != 0 || i6 == str.length() - 1) {
                    }
                    i4++;
                    i6 = i7;
                }
            }
            if (i5 == 0) {
                String strSubstring = str.substring(1, str.length() - 1);
                E2.l.d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
                return E2.l.a(N2.o.b1(strSubstring).toString(), str2);
            }
        }
        return false;
    }

    public static final float l(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f4 = 0.0f;
        for (int i4 = 0; i4 < length; i4++) {
            f4 += fArr[i4] * fArr2[i4];
        }
        return f4;
    }

    public static int m(int i4) {
        if (i4 == 1) {
            return 0;
        }
        if (i4 == 2) {
            return 1;
        }
        if (i4 == 4) {
            return 2;
        }
        if (i4 == 8) {
            return 3;
        }
        if (i4 == 16) {
            return 4;
        }
        if (i4 == 32) {
            return 5;
        }
        if (i4 == 64) {
            return 6;
        }
        if (i4 == 128) {
            return 7;
        }
        if (i4 == 256) {
            return 8;
        }
        throw new IllegalArgumentException(j.g(i4, "type needs to be >= FIRST and <= LAST, type="));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00a6  */
    public static long p(int i4, String str) {
        int i5 = i(str, 0, i4, false);
        Matcher matcher = h3.k.f8238m.matcher(str);
        int i6 = -1;
        int i7 = -1;
        int i8 = -1;
        int iE0 = -1;
        int i9 = -1;
        int i10 = -1;
        while (i5 < i4) {
            int i11 = i(str, i5 + 1, i4, true);
            matcher.region(i5, i11);
            if (i7 == -1 && matcher.usePattern(h3.k.f8238m).matches()) {
                String strGroup = matcher.group(1);
                E2.l.d("matcher.group(1)", strGroup);
                i7 = Integer.parseInt(strGroup);
                String strGroup2 = matcher.group(2);
                E2.l.d("matcher.group(2)", strGroup2);
                i9 = Integer.parseInt(strGroup2);
                String strGroup3 = matcher.group(3);
                E2.l.d("matcher.group(3)", strGroup3);
                i10 = Integer.parseInt(strGroup3);
            } else if (i8 == -1 && matcher.usePattern(h3.k.f8237l).matches()) {
                String strGroup4 = matcher.group(1);
                E2.l.d("matcher.group(1)", strGroup4);
                i8 = Integer.parseInt(strGroup4);
            } else if (iE0 == -1) {
                Pattern pattern = h3.k.f8236k;
                if (matcher.usePattern(pattern).matches()) {
                    String strGroup5 = matcher.group(1);
                    E2.l.d("matcher.group(1)", strGroup5);
                    Locale locale = Locale.US;
                    E2.l.d("US", locale);
                    String lowerCase = strGroup5.toLowerCase(locale);
                    E2.l.d("this as java.lang.String).toLowerCase(locale)", lowerCase);
                    String strPattern = pattern.pattern();
                    E2.l.d("MONTH_PATTERN.pattern()", strPattern);
                    iE0 = N2.o.E0(strPattern, lowerCase, 0, false, 6) / 4;
                } else if (i6 != -1 && matcher.usePattern(h3.k.f8235j).matches()) {
                    String strGroup6 = matcher.group(1);
                    E2.l.d("matcher.group(1)", strGroup6);
                    i6 = Integer.parseInt(strGroup6);
                }
            } else if (i6 != -1) {
            }
            i5 = i(str, i11 + 1, i4, false);
        }
        if (70 <= i6 && i6 < 100) {
            i6 += 1900;
        }
        if (i6 >= 0 && i6 < 70) {
            i6 += 2000;
        }
        if (i6 < 1601) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (iE0 == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (1 > i8 || i8 >= 32) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i7 < 0 || i7 >= 24) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i9 < 0 || i9 >= 60) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i10 < 0 || i10 >= 60) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(i3.b.f8578e);
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i6);
        gregorianCalendar.set(2, iE0 - 1);
        gregorianCalendar.set(5, i8);
        gregorianCalendar.set(11, i7);
        gregorianCalendar.set(12, i9);
        gregorianCalendar.set(13, i10);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTimeInMillis();
    }

    public static final void q(float[] fArr, float[] fArr2, int i4, float[] fArr3) {
        if (i4 == 0) {
            r.q("At least one point must be provided");
            throw null;
        }
        int i5 = 2 >= i4 ? i4 - 1 : 2;
        int i6 = i5 + 1;
        float[][] fArr4 = new float[i6][];
        for (int i7 = 0; i7 < i6; i7++) {
            fArr4[i7] = new float[i4];
        }
        for (int i8 = 0; i8 < i4; i8++) {
            fArr4[0][i8] = 1.0f;
            for (int i9 = 1; i9 < i6; i9++) {
                fArr4[i9][i8] = fArr4[i9 - 1][i8] * fArr[i8];
            }
        }
        float[][] fArr5 = new float[i6][];
        for (int i10 = 0; i10 < i6; i10++) {
            fArr5[i10] = new float[i4];
        }
        float[][] fArr6 = new float[i6][];
        for (int i11 = 0; i11 < i6; i11++) {
            fArr6[i11] = new float[i6];
        }
        int i12 = 0;
        while (i12 < i6) {
            float[] fArr7 = fArr5[i12];
            float[] fArr8 = fArr4[i12];
            E2.l.e("<this>", fArr8);
            E2.l.e("destination", fArr7);
            System.arraycopy(fArr8, 0, fArr7, 0, i4);
            for (int i13 = 0; i13 < i12; i13++) {
                float[] fArr9 = fArr5[i13];
                float fL = l(fArr7, fArr9);
                for (int i14 = 0; i14 < i4; i14++) {
                    fArr7[i14] = fArr7[i14] - (fArr9[i14] * fL);
                }
            }
            float fSqrt = (float) Math.sqrt(l(fArr7, fArr7));
            if (fSqrt < 1.0E-6f) {
                fSqrt = 1.0E-6f;
            }
            float f4 = 1.0f / fSqrt;
            for (int i15 = 0; i15 < i4; i15++) {
                fArr7[i15] = fArr7[i15] * f4;
            }
            float[] fArr10 = fArr6[i12];
            int i16 = 0;
            while (i16 < i6) {
                fArr10[i16] = i16 < i12 ? 0.0f : l(fArr7, fArr4[i16]);
                i16++;
            }
            i12++;
        }
        for (int i17 = i5; -1 < i17; i17--) {
            float fL2 = l(fArr5[i17], fArr2);
            float[] fArr11 = fArr6[i17];
            int i18 = i17 + 1;
            if (i18 <= i5) {
                int i19 = i5;
                while (true) {
                    fL2 -= fArr11[i19] * fArr3[i19];
                    if (i19 != i18) {
                        i19--;
                    }
                }
            }
            fArr3[i17] = fL2 / fArr11[i17];
        }
    }

    public static void r(EditorInfo editorInfo, CharSequence charSequence) {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 30) {
            Y0.a.g(editorInfo, charSequence);
            return;
        }
        charSequence.getClass();
        if (i4 >= 30) {
            Y0.a.g(editorInfo, charSequence);
            return;
        }
        int i5 = editorInfo.initialSelStart;
        int i6 = editorInfo.initialSelEnd;
        int i7 = i5 > i6 ? i6 : i5;
        if (i5 <= i6) {
            i5 = i6;
        }
        int length = charSequence.length();
        if (i7 < 0 || i5 > length) {
            t(editorInfo, null, 0, 0);
            return;
        }
        int i8 = editorInfo.inputType & 4095;
        if (i8 == 129 || i8 == 225 || i8 == 18) {
            t(editorInfo, null, 0, 0);
            return;
        }
        if (length <= 2048) {
            t(editorInfo, charSequence, i7, i5);
            return;
        }
        int i9 = i5 - i7;
        int i10 = i9 > 1024 ? 0 : i9;
        int i11 = 2048 - i10;
        int iMin = Math.min(charSequence.length() - i5, i11 - Math.min(i7, (int) (((double) i11) * 0.8d)));
        int iMin2 = Math.min(i7, i11 - iMin);
        int i12 = i7 - iMin2;
        if (Character.isLowSurrogate(charSequence.charAt(i12))) {
            i12++;
            iMin2--;
        }
        if (Character.isHighSurrogate(charSequence.charAt((i5 + iMin) - 1))) {
            iMin--;
        }
        int i13 = iMin2 + i10;
        t(editorInfo, i10 != i9 ? TextUtils.concat(charSequence.subSequence(i12, i12 + iMin2), charSequence.subSequence(i5, iMin + i5)) : charSequence.subSequence(i12, i13 + iMin + i12), iMin2, i13);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0036  */
    public static void s(EditorInfo editorInfo, boolean z3) {
        int i4 = Z0.a.f5368a;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 35) {
            p020f1.a.a(editorInfo, z3);
        } else if (i5 >= 34) {
            String str = Build.VERSION.CODENAME;
            E2.l.d("CODENAME", str);
            if (!"REL".equals(str)) {
                Locale locale = Locale.ROOT;
                String upperCase = str.toUpperCase(locale);
                E2.l.d("this as java.lang.String).toUpperCase(Locale.ROOT)", upperCase);
                String upperCase2 = "VanillaIceCream".toUpperCase(locale);
                E2.l.d("this as java.lang.String).toUpperCase(Locale.ROOT)", upperCase2);
                if (upperCase.compareTo(upperCase2) >= 0) {
                    p020f1.a.a(editorInfo, z3);
                }
            }
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", z3);
    }

    public static void t(EditorInfo editorInfo, CharSequence charSequence, int i4, int i5) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i4);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i5);
    }

    public static final String u(String str) {
        E2.l.e("<this>", str);
        int i4 = 0;
        int i5 = -1;
        if (!N2.o.v0(str, ":", false)) {
            try {
                String ascii = IDN.toASCII(str);
                E2.l.d("toASCII(host)", ascii);
                Locale locale = Locale.US;
                E2.l.d("US", locale);
                String lowerCase = ascii.toLowerCase(locale);
                E2.l.d("this as java.lang.String).toLowerCase(locale)", lowerCase);
                if (lowerCase.length() == 0) {
                    return null;
                }
                int length = lowerCase.length();
                for (int i6 = 0; i6 < length; i6++) {
                    char cCharAt = lowerCase.charAt(i6);
                    if (E2.l.f(cCharAt, 31) <= 0 || E2.l.f(cCharAt, 127) >= 0 || N2.o.D0(" #%/:?@[\\]", cCharAt, 0, false, 6) != -1) {
                        return null;
                    }
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress inetAddressJ = (v.s0(str, false, "[") && v.l0(str, false, "]")) ? j(1, str.length() - 1, str) : j(0, str.length(), str);
        if (inetAddressJ == null) {
            return null;
        }
        byte[] address = inetAddressJ.getAddress();
        if (address.length != 16) {
            if (address.length == 4) {
                return inetAddressJ.getHostAddress();
            }
            throw new AssertionError("Invalid IPv6 address: '" + str + '\'');
        }
        int i7 = 0;
        int i8 = 0;
        while (i7 < address.length) {
            int i9 = i7;
            while (i9 < 16 && address[i9] == 0 && address[i9 + 1] == 0) {
                i9 += 2;
            }
            int i10 = i9 - i7;
            if (i10 > i8 && i10 >= 4) {
                i5 = i7;
                i8 = i10;
            }
            i7 = i9 + 2;
        }
        C0834h c0834h = new C0834h();
        while (i4 < address.length) {
            if (i4 == i5) {
                c0834h.Y(58);
                i4 += i8;
                if (i4 == 16) {
                    c0834h.Y(58);
                }
            } else {
                if (i4 > 0) {
                    c0834h.Y(58);
                }
                byte b4 = address[i4];
                byte[] bArr = i3.b.f8574a;
                c0834h.Z(((b4 & 255) << 8) | (address[i4 + 1] & 255));
                i4 += 2;
            }
        }
        return c0834h.R(c0834h.f11489e, N2.a.f2613a);
    }

    public abstract void n(Throwable th);

    public abstract void o(C0603m c0603m);
}
