package N2;

import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class o extends v {
    public static int A0(CharSequence charSequence) {
        E2.l.e("<this>", charSequence);
        return charSequence.length() - 1;
    }

    public static final int B0(int i4, CharSequence charSequence, String str, boolean z3) {
        E2.l.e("<this>", charSequence);
        E2.l.e("string", str);
        return (z3 || !(charSequence instanceof String)) ? C0(charSequence, str, i4, charSequence.length(), z3, false) : ((String) charSequence).indexOf(str, i4);
    }

    public static final int C0(CharSequence charSequence, CharSequence charSequence2, int i4, int i5, boolean z3, boolean z4) {
        K2.b bVar;
        if (z4) {
            int iA0 = A0(charSequence);
            if (i4 > iA0) {
                i4 = iA0;
            }
            if (i5 < 0) {
                i5 = 0;
            }
            bVar = new K2.b(i4, i5, -1);
        } else {
            if (i4 < 0) {
                i4 = 0;
            }
            int length = charSequence.length();
            if (i5 > length) {
                i5 = length;
            }
            bVar = new K2.d(i4, i5, 1);
        }
        boolean z5 = charSequence instanceof String;
        int i6 = bVar.f2464f;
        int i7 = bVar.f2463e;
        int i8 = bVar.f2462d;
        if (z5 && (charSequence2 instanceof String)) {
            if ((i6 > 0 && i8 <= i7) || (i6 < 0 && i7 <= i8)) {
                while (!v.o0((String) charSequence2, 0, (String) charSequence, i8, ((String) charSequence2).length(), z3)) {
                    if (i8 != i7) {
                        i8 += i6;
                    }
                }
                return i8;
            }
        } else if ((i6 > 0 && i8 <= i7) || (i6 < 0 && i7 <= i8)) {
            while (!N0(charSequence2, 0, charSequence, i8, charSequence2.length(), z3)) {
                if (i8 != i7) {
                    i8 += i6;
                }
            }
            return i8;
        }
        return -1;
    }

    public static int D0(CharSequence charSequence, char c4, int i4, boolean z3, int i5) {
        if ((i5 & 2) != 0) {
            i4 = 0;
        }
        if ((i5 & 4) != 0) {
            z3 = false;
        }
        E2.l.e("<this>", charSequence);
        return (z3 || !(charSequence instanceof String)) ? F0(charSequence, new char[]{c4}, i4, z3) : ((String) charSequence).indexOf(c4, i4);
    }

    public static /* synthetic */ int E0(CharSequence charSequence, String str, int i4, boolean z3, int i5) {
        if ((i5 & 2) != 0) {
            i4 = 0;
        }
        if ((i5 & 4) != 0) {
            z3 = false;
        }
        return B0(i4, charSequence, str, z3);
    }

    public static final int F0(CharSequence charSequence, char[] cArr, int i4, boolean z3) {
        E2.l.e("<this>", charSequence);
        if (!z3 && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(p067r2.k.J(cArr), i4);
        }
        if (i4 < 0) {
            i4 = 0;
        }
        int iA0 = A0(charSequence);
        if (i4 > iA0) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i4);
            for (char c4 : cArr) {
                if (p3.d.v(c4, cCharAt, z3)) {
                    return i4;
                }
            }
            if (i4 == iA0) {
                return -1;
            }
            i4++;
        }
    }

    public static boolean G0(CharSequence charSequence) {
        E2.l.e("<this>", charSequence);
        for (int i4 = 0; i4 < charSequence.length(); i4++) {
            if (!p3.d.K(charSequence.charAt(i4))) {
                return false;
            }
        }
        return true;
    }

    public static char H0(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            return charSequence.charAt(A0(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static int I0(CharSequence charSequence, char c4, int i4, int i5) {
        if ((i5 & 2) != 0) {
            i4 = A0(charSequence);
        }
        E2.l.e("<this>", charSequence);
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(c4, i4);
        }
        char[] cArr = {c4};
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(p067r2.k.J(cArr), i4);
        }
        int iA0 = A0(charSequence);
        if (i4 > iA0) {
            i4 = iA0;
        }
        while (-1 < i4) {
            if (p3.d.v(cArr[0], charSequence.charAt(i4), false)) {
                return i4;
            }
            i4--;
        }
        return -1;
    }

    public static int J0(String str, String str2, int i4) {
        int iA0 = (i4 & 2) != 0 ? A0(str) : 0;
        E2.l.e("<this>", str);
        E2.l.e("string", str2);
        return str.lastIndexOf(str2, iA0);
    }

    public static final List K0(String str) {
        E2.l.e("<this>", str);
        return M2.l.h0(new M2.i(M0(str, new String[]{"\r\n", "\n", "\r"}, false, 0), new B0.k(str, 2)));
    }

    public static String L0(int i4, String str) {
        CharSequence charSequenceSubSequence;
        E2.l.e("<this>", str);
        if (i4 < 0) {
            throw new IllegalArgumentException(B.j.j("Desired length ", " is less than zero.", i4));
        }
        if (i4 <= str.length()) {
            charSequenceSubSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(i4);
            int length = i4 - str.length();
            int i5 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append('0');
                    if (i5 == length) {
                        break;
                    }
                    i5++;
                }
            }
            sb.append((CharSequence) str);
            charSequenceSubSequence = sb;
        }
        return charSequenceSubSequence.toString();
    }

    public static c M0(CharSequence charSequence, String[] strArr, boolean z3, int i4) {
        Q0(i4);
        return new c(charSequence, 0, i4, new w(1, p067r2.k.u(strArr), z3));
    }

    public static final boolean N0(CharSequence charSequence, int i4, CharSequence charSequence2, int i5, int i6, boolean z3) {
        E2.l.e("<this>", charSequence);
        E2.l.e("other", charSequence2);
        if (i5 < 0 || i4 < 0 || i4 > charSequence.length() - i6 || i5 > charSequence2.length() - i6) {
            return false;
        }
        for (int i7 = 0; i7 < i6; i7++) {
            if (!p3.d.v(charSequence.charAt(i4 + i7), charSequence2.charAt(i5 + i7), z3)) {
                return false;
            }
        }
        return true;
    }

    public static String O0(String str, String str2) {
        E2.l.e("<this>", str);
        if (!v.s0(str, false, str2)) {
            return str;
        }
        String strSubstring = str.substring(str2.length());
        E2.l.d("substring(...)", strSubstring);
        return strSubstring;
    }

    public static String P0(String str, String str2) {
        if (!z0(str2, str)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - str2.length());
        E2.l.d("substring(...)", strSubstring);
        return strSubstring;
    }

    public static final void Q0(int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException(B.j.g(i4, "Limit must be non-negative, but was ").toString());
        }
    }

    public static final List R0(int i4, CharSequence charSequence, String str, boolean z3) {
        Q0(i4);
        int length = 0;
        int iB0 = B0(0, charSequence, str, z3);
        if (iB0 == -1 || i4 == 1) {
            return p016e1.f.l(charSequence.toString());
        }
        boolean z4 = i4 > 0;
        int i5 = 10;
        if (z4 && i4 <= 10) {
            i5 = i4;
        }
        ArrayList arrayList = new ArrayList(i5);
        do {
            arrayList.add(charSequence.subSequence(length, iB0).toString());
            length = str.length() + iB0;
            if (z4 && arrayList.size() == i4 - 1) {
                break;
            }
            iB0 = B0(length, charSequence, str, z3);
        } while (iB0 != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static List S0(String str, char[] cArr) {
        E2.l.e("<this>", str);
        boolean z3 = false;
        if (cArr.length == 1) {
            return R0(0, str, String.valueOf(cArr[0]), false);
        }
        Q0(0);
        M2.n nVar = new M2.n(0, new c(str, 0, 0, new w(0, cArr, z3)));
        ArrayList arrayList = new ArrayList(p067r2.n.y(nVar, 10));
        Iterator it = nVar.iterator();
        while (true) {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                return arrayList;
            }
            arrayList.add(U0(str, (K2.d) bVar.next()));
        }
    }

    public static boolean T0(String str, char c4) {
        return str.length() > 0 && p3.d.v(str.charAt(0), c4, false);
    }

    public static final String U0(CharSequence charSequence, K2.d dVar) {
        E2.l.e("<this>", charSequence);
        E2.l.e("range", dVar);
        return charSequence.subSequence(dVar.f2462d, dVar.f2463e + 1).toString();
    }

    public static String V0(String str, char c4, String str2) {
        E2.l.e("<this>", str);
        E2.l.e("missingDelimiterValue", str2);
        int iD0 = D0(str, c4, 0, false, 6);
        if (iD0 == -1) {
            return str2;
        }
        String strSubstring = str.substring(iD0 + 1, str.length());
        E2.l.d("substring(...)", strSubstring);
        return strSubstring;
    }

    public static String W0(String str, String str2) {
        E2.l.e(TtmlNode.RUBY_DELIMITER, str2);
        int iE0 = E0(str, str2, 0, false, 6);
        if (iE0 == -1) {
            return str;
        }
        String strSubstring = str.substring(str2.length() + iE0, str.length());
        E2.l.d("substring(...)", strSubstring);
        return strSubstring;
    }

    public static String X0(String str, char c4, String str2) {
        E2.l.e("<this>", str);
        E2.l.e("missingDelimiterValue", str2);
        int iI0 = I0(str, c4, 0, 6);
        if (iI0 == -1) {
            return str2;
        }
        String strSubstring = str.substring(iI0 + 1, str.length());
        E2.l.d("substring(...)", strSubstring);
        return strSubstring;
    }

    public static String Y0(String str, char c4) {
        E2.l.e("<this>", str);
        E2.l.e("missingDelimiterValue", str);
        int iD0 = D0(str, c4, 0, false, 6);
        if (iD0 == -1) {
            return str;
        }
        String strSubstring = str.substring(0, iD0);
        E2.l.d("substring(...)", strSubstring);
        return strSubstring;
    }

    public static String Z0(String str, char c4) {
        E2.l.e("<this>", str);
        E2.l.e("missingDelimiterValue", str);
        int iI0 = I0(str, c4, 0, 6);
        if (iI0 == -1) {
            return str;
        }
        String strSubstring = str.substring(0, iI0);
        E2.l.d("substring(...)", strSubstring);
        return strSubstring;
    }

    public static String a1(int i4, String str) {
        E2.l.e("<this>", str);
        if (i4 < 0) {
            throw new IllegalArgumentException(B.j.j("Requested character count ", " is less than zero.", i4).toString());
        }
        int length = str.length();
        if (i4 > length) {
            i4 = length;
        }
        String strSubstring = str.substring(0, i4);
        E2.l.d("substring(...)", strSubstring);
        return strSubstring;
    }

    public static CharSequence b1(CharSequence charSequence) {
        E2.l.e("<this>", charSequence);
        int length = charSequence.length() - 1;
        int i4 = 0;
        boolean z3 = false;
        while (i4 <= length) {
            boolean zK = p3.d.K(charSequence.charAt(!z3 ? i4 : length));
            if (z3) {
                if (!zK) {
                    break;
                }
                length--;
            } else if (zK) {
                i4++;
            } else {
                z3 = true;
            }
        }
        return charSequence.subSequence(i4, length + 1);
    }

    public static CharSequence c1(String str) {
        int length = str.length();
        for (int i4 = 0; i4 < length; i4++) {
            if (!p3.d.K(str.charAt(i4))) {
                return str.subSequence(i4, str.length());
            }
        }
        return "";
    }

    public static boolean v0(CharSequence charSequence, CharSequence charSequence2, boolean z3) {
        E2.l.e("<this>", charSequence);
        E2.l.e("other", charSequence2);
        if (charSequence2 instanceof String) {
            if (E0(charSequence, (String) charSequence2, 0, z3, 2) < 0) {
                return false;
            }
        } else if (C0(charSequence, charSequence2, 0, charSequence.length(), z3, false) < 0) {
            return false;
        }
        return true;
    }

    public static boolean w0(CharSequence charSequence, char c4) {
        E2.l.e("<this>", charSequence);
        return D0(charSequence, c4, 0, false, 2) >= 0;
    }

    public static String x0(int i4, String str) {
        E2.l.e("<this>", str);
        if (i4 < 0) {
            throw new IllegalArgumentException(B.j.j("Requested character count ", " is less than zero.", i4).toString());
        }
        int length = str.length();
        if (i4 > length) {
            i4 = length;
        }
        String strSubstring = str.substring(i4);
        E2.l.d("substring(...)", strSubstring);
        return strSubstring;
    }

    public static boolean y0(String str, char c4) {
        return str.length() > 0 && p3.d.v(str.charAt(A0(str)), c4, false);
    }

    public static boolean z0(String str, CharSequence charSequence) {
        return charSequence instanceof String ? v.l0((String) charSequence, false, str) : N0(charSequence, charSequence.length() - str.length(), str, 0, str.length(), false);
    }
}
