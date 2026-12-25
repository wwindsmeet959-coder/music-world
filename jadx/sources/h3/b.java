package h3;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import u3.C0834h;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f8180a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f8181b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f8182c = new b();

    public static final h a(b bVar, String str) {
        h hVar = new h(str);
        h.f8207d.put(str, hVar);
        return hVar;
    }

    public static String b(String str, int i4, int i5, String str2, boolean z3, boolean z4, boolean z5, boolean z6, int i6) throws EOFException {
        int i7 = (i6 & 1) != 0 ? 0 : i4;
        int length = (i6 & 2) != 0 ? str.length() : i5;
        boolean z7 = (i6 & 8) != 0 ? false : z3;
        boolean z8 = (i6 & 16) != 0 ? false : z4;
        boolean z9 = (i6 & 32) != 0 ? false : z5;
        boolean z10 = (i6 & 64) == 0 ? z6 : false;
        E2.l.e("<this>", str);
        int iCharCount = i7;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            int i8 = 32;
            int i9 = 128;
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z10) || N2.o.w0(str2, (char) iCodePointAt) || ((iCodePointAt == 37 && (!z7 || (z8 && !d(iCharCount, length, str)))) || (iCodePointAt == 43 && z9)))) {
                C0834h c0834h = new C0834h();
                c0834h.b0(i7, iCharCount, str);
                C0834h c0834h2 = null;
                while (iCharCount < length) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (!z7 || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 == 43 && z9) {
                            c0834h.c0(z7 ? "+" : "%2B");
                        } else if (iCodePointAt2 < i8 || iCodePointAt2 == 127 || ((iCodePointAt2 >= i9 && !z10) || N2.o.w0(str2, (char) iCodePointAt2) || (iCodePointAt2 == 37 && (!z7 || (z8 && !d(iCharCount, length, str)))))) {
                            if (c0834h2 == null) {
                                c0834h2 = new C0834h();
                            }
                            c0834h2.d0(iCodePointAt2);
                            while (!c0834h2.f()) {
                                byte bU = c0834h2.u();
                                c0834h.Y(37);
                                char[] cArr = o.f8261j;
                                c0834h.Y(cArr[((bU & 255) >> 4) & 15]);
                                c0834h.Y(cArr[bU & 15]);
                            }
                        } else {
                            c0834h.d0(iCodePointAt2);
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                    i8 = 32;
                    i9 = 128;
                }
                return c0834h.R(c0834h.f11489e, N2.a.f2613a);
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        String strSubstring = str.substring(i7, length);
        E2.l.d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
        return strSubstring;
    }

    public static boolean d(int i4, int i5, String str) {
        int i6 = i4 + 2;
        return i6 < i5 && str.charAt(i4) == '%' && i3.b.r(str.charAt(i4 + 1)) != -1 && i3.b.r(str.charAt(i6)) != -1;
    }

    public static String e(String str, int i4, int i5, boolean z3, int i6) {
        int i7;
        if ((i6 & 1) != 0) {
            i4 = 0;
        }
        if ((i6 & 2) != 0) {
            i5 = str.length();
        }
        if ((i6 & 4) != 0) {
            z3 = false;
        }
        E2.l.e("<this>", str);
        int iCharCount = i4;
        while (iCharCount < i5) {
            char cCharAt = str.charAt(iCharCount);
            if (cCharAt == '%' || (cCharAt == '+' && z3)) {
                C0834h c0834h = new C0834h();
                c0834h.b0(i4, iCharCount, str);
                while (iCharCount < i5) {
                    int iCodePointAt = str.codePointAt(iCharCount);
                    if (iCodePointAt == 37 && (i7 = iCharCount + 2) < i5) {
                        int iR = i3.b.r(str.charAt(iCharCount + 1));
                        int iR2 = i3.b.r(str.charAt(i7));
                        if (iR == -1 || iR2 == -1) {
                            c0834h.d0(iCodePointAt);
                            iCharCount += Character.charCount(iCodePointAt);
                        } else {
                            c0834h.Y((iR << 4) + iR2);
                            iCharCount = Character.charCount(iCodePointAt) + i7;
                        }
                    } else if (iCodePointAt == 43 && z3) {
                        c0834h.Y(32);
                        iCharCount++;
                    } else {
                        c0834h.d0(iCodePointAt);
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                }
                return c0834h.R(c0834h.f11489e, N2.a.f2613a);
            }
            iCharCount++;
        }
        String strSubstring = str.substring(i4, i5);
        E2.l.d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
        return strSubstring;
    }

    public static ArrayList f(String str) {
        ArrayList arrayList = new ArrayList();
        int i4 = 0;
        while (i4 <= str.length()) {
            int iD0 = N2.o.D0(str, '&', i4, false, 4);
            if (iD0 == -1) {
                iD0 = str.length();
            }
            int iD1 = N2.o.D0(str, '=', i4, false, 4);
            if (iD1 == -1 || iD1 > iD0) {
                String strSubstring = str.substring(i4, iD0);
                E2.l.d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
                arrayList.add(strSubstring);
                arrayList.add(null);
            } else {
                String strSubstring2 = str.substring(i4, iD1);
                E2.l.d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring2);
                arrayList.add(strSubstring2);
                String strSubstring3 = str.substring(iD1 + 1, iD0);
                E2.l.d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring3);
                arrayList.add(strSubstring3);
            }
            i4 = iD0 + 1;
        }
        return arrayList;
    }

    public static void g(ArrayList arrayList, StringBuilder sb) {
        E2.l.e("<this>", arrayList);
        K2.b bVarA0 = E1.b.a0(E1.b.h0(0, arrayList.size()), 2);
        int i4 = bVarA0.f2462d;
        int i5 = bVarA0.f2463e;
        int i6 = bVarA0.f2464f;
        if ((i6 <= 0 || i4 > i5) && (i6 >= 0 || i5 > i4)) {
            return;
        }
        while (true) {
            String str = (String) arrayList.get(i4);
            String str2 = (String) arrayList.get(i4 + 1);
            if (i4 > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
            if (i4 == i5) {
                return;
            } else {
                i4 += i6;
            }
        }
    }

    public synchronized h c(String str) {
        h hVar;
        String strConcat;
        try {
            E2.l.e("javaName", str);
            LinkedHashMap linkedHashMap = h.f8207d;
            hVar = (h) linkedHashMap.get(str);
            if (hVar == null) {
                if (N2.v.s0(str, false, "TLS_")) {
                    String strSubstring = str.substring(4);
                    E2.l.d("this as java.lang.String).substring(startIndex)", strSubstring);
                    strConcat = "SSL_".concat(strSubstring);
                } else if (N2.v.s0(str, false, "SSL_")) {
                    String strSubstring2 = str.substring(4);
                    E2.l.d("this as java.lang.String).substring(startIndex)", strSubstring2);
                    strConcat = "TLS_".concat(strSubstring2);
                } else {
                    strConcat = str;
                }
                hVar = (h) linkedHashMap.get(strConcat);
                if (hVar == null) {
                    hVar = new h(str);
                }
                linkedHashMap.put(str, hVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return hVar;
    }
}
