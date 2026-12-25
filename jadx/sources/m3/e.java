package m3;

import E2.l;
import N2.v;
import h3.k;
import h3.m;
import h3.o;
import h3.w;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import p013d1.L;
import p067r2.t;
import u3.C0837k;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    static {
        C0837k c0837k = C0837k.f11490g;
        p078u1.c.g("\"\\");
        p078u1.c.g("\t ,=");
    }

    public static final boolean a(w wVar) {
        if (l.a(wVar.f8349d.f8331b, "HEAD")) {
            return false;
        }
        int i4 = wVar.f8352g;
        return (((i4 >= 100 && i4 < 200) || i4 == 204 || i4 == 304) && i3.b.k(wVar) == -1 && !"chunked".equalsIgnoreCase(w.b(wVar, "Transfer-Encoding"))) ? false : true;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:148:0x0182 */
    /* JADX DEBUG: Multi-variable search result rejected for r25v0, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r25v1, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r25v2, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r25v4, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r25v5, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r26v0, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r26v1, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r26v3, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r26v4, resolved type: boolean */
    /* JADX WARN: Code duplicated, block: B:27:0x0094 A[EDGE_INSN: B:27:0x0094->B:125:0x022e BREAK  A[LOOP:2: B:32:0x00bd->B:80:0x0182]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r26v2 */
    public static final void b(h3.b bVar, o oVar, m mVar) {
        List list;
        k kVar;
        String str;
        int i4 = 1;
        l.e("<this>", bVar);
        l.e("url", oVar);
        l.e("headers", mVar);
        if (bVar == h3.b.f8181b) {
            return;
        }
        Pattern pattern = k.f8235j;
        int size = mVar.size();
        int i5 = 0;
        ArrayList arrayList = null;
        for (int i6 = 0; i6 < size; i6++) {
            if ("Set-Cookie".equalsIgnoreCase(mVar.g(i6))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(mVar.i(i6));
            }
        }
        List listUnmodifiableList = t.f10570d;
        if (arrayList != null) {
            List listUnmodifiableList2 = Collections.unmodifiableList(arrayList);
            l.d("{\n      Collections.unmodifiableList(result)\n    }", listUnmodifiableList2);
            list = listUnmodifiableList2;
        } else {
            list = listUnmodifiableList;
        }
        int size2 = list.size();
        ArrayList arrayList2 = null;
        for (int i7 = 0; i7 < size2; i7++) {
            String str2 = (String) list.get(i7);
            l.e("setCookie", str2);
            long jCurrentTimeMillis = System.currentTimeMillis();
            byte[] bArr = i3.b.f8574a;
            char c4 = ';';
            int iG = i3.b.g(str2, ';', i5, str2.length());
            char c5 = '=';
            int iG2 = i3.b.g(str2, '=', i5, iG);
            if (iG2 == iG) {
                kVar = null;
                break;
            }
            String strZ = i3.b.z(i5, iG2, str2);
            if (strZ.length() == 0 || i3.b.m(strZ) != -1) {
                kVar = null;
                i5 = 0;
                break;
            }
            String strZ2 = i3.b.z(iG2 + i4, iG, str2);
            if (i3.b.m(strZ2) != -1) {
                kVar = null;
                i5 = 0;
                break;
            }
            int i8 = iG + i4;
            int length = str2.length();
            long j4 = 253402300799999L;
            boolean z3 = i4;
            long jP = 253402300799999L;
            String str3 = null;
            long j5 = -1;
            boolean z4 = false;
            boolean z5 = false;
            boolean z6 = 0;
            String str4 = null;
            while (true) {
                if (i8 >= length) {
                    if (j5 == Long.MIN_VALUE) {
                        j4 = Long.MIN_VALUE;
                    } else if (j5 != -1) {
                        long j6 = jCurrentTimeMillis + (j5 <= 9223372036854775L ? j5 * ((long) 1000) : Long.MAX_VALUE);
                        if (j6 >= jCurrentTimeMillis && j6 <= 253402300799999L) {
                            j4 = j6;
                        }
                    } else {
                        j4 = jP;
                    }
                    String str5 = oVar.f8265d;
                    if (str3 == null) {
                        str3 = str5;
                    } else if (!l.a(str5, str3) && (!v.l0(str5, false, str3) || str5.charAt((str5.length() - str3.length()) - 1) != '.' || i3.b.f8579f.d(str5))) {
                        i5 = 0;
                        kVar = null;
                        break;
                    }
                    if (str5.length() != str3.length() && PublicSuffixDatabase.f9725g.a(str3) == null) {
                        kVar = null;
                        i5 = 0;
                        break;
                    }
                    String strSubstring = "/";
                    String str6 = str4;
                    i5 = 0;
                    if (str6 == null || !v.s0(str6, false, "/")) {
                        String strB = oVar.b();
                        int iI0 = N2.o.I0(strB, '/', 0, 6);
                        if (iI0 != 0) {
                            strSubstring = strB.substring(0, iI0);
                            l.d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
                        }
                        str = strSubstring;
                    } else {
                        str = str6;
                    }
                    kVar = new k(strZ, strZ2, j4, str3, str, z4, z5, z6, z3);
                    break;
                }
                int iG3 = i3.b.g(str2, c4, i8, length);
                int iG4 = i3.b.g(str2, c5, i8, iG3);
                String strZ3 = i3.b.z(i8, iG4, str2);
                String strZ4 = iG4 < iG3 ? i3.b.z(iG4 + i4, iG3, str2) : "";
                if (strZ3.equalsIgnoreCase("expires")) {
                    try {
                        jP = L.p(strZ4.length(), strZ4);
                        z6 = i4;
                    } catch (NumberFormatException | IllegalArgumentException unused) {
                        i4 = 1;
                    }
                } else if (strZ3.equalsIgnoreCase("max-age")) {
                    try {
                        long j7 = Long.parseLong(strZ4);
                        j5 = j7 > 0 ? j7 : Long.MIN_VALUE;
                    } catch (NumberFormatException e4) {
                        Pattern patternCompile = Pattern.compile("-?\\d+");
                        l.d("compile(...)", patternCompile);
                        if (!patternCompile.matcher(strZ4).matches()) {
                            throw e4;
                        }
                        j5 = v.s0(strZ4, false, "-") ? Long.MIN_VALUE : Long.MAX_VALUE;
                    }
                    i4 = 1;
                    z6 = 1;
                } else if (!strZ3.equalsIgnoreCase("domain")) {
                    if (strZ3.equalsIgnoreCase("path")) {
                        str4 = strZ4;
                    } else if (strZ3.equalsIgnoreCase("secure")) {
                        i4 = 1;
                        z4 = true;
                    } else if (strZ3.equalsIgnoreCase("httponly")) {
                        i4 = 1;
                        z5 = true;
                    }
                    i4 = 1;
                } else {
                    if (v.l0(strZ4, false, ".")) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    String strU = L.u(N2.o.O0(strZ4, "."));
                    if (strU == null) {
                        throw new IllegalArgumentException();
                    }
                    str3 = strU;
                    i4 = 1;
                    z3 = 0;
                }
                i8 = iG3 + 1;
                c4 = ';';
                c5 = '=';
                z6 = z6;
                z3 = z3;
            }
            if (kVar != null) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(kVar);
            }
            i4 = 1;
        }
        if (arrayList2 != null) {
            listUnmodifiableList = Collections.unmodifiableList(arrayList2);
            l.d("{\n        Collections.un…ableList(cookies)\n      }", listUnmodifiableList);
        }
        listUnmodifiableList.isEmpty();
    }
}
