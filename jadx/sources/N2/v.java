package N2;

import androidx.media3.common.C;

/* JADX INFO: loaded from: classes.dex */
public abstract class v extends u {
    public static boolean l0(String str, boolean z3, String str2) {
        E2.l.e("<this>", str);
        E2.l.e("suffix", str2);
        return !z3 ? str.endsWith(str2) : o0(str, str.length() - str2.length(), str2, 0, str2.length(), true);
    }

    public static boolean m0(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equalsIgnoreCase(str2);
    }

    public static final void n0(String str) {
        throw new NumberFormatException("Invalid number format: '" + str + '\'');
    }

    public static boolean o0(String str, int i4, String str2, int i5, int i6, boolean z3) {
        E2.l.e("<this>", str);
        E2.l.e("other", str2);
        return !z3 ? str.regionMatches(i4, str2, i5, i6) : str.regionMatches(z3, i4, str2, i5, i6);
    }

    public static String p0(int i4, String str) {
        if (i4 < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i4 + '.').toString());
        }
        if (i4 == 0) {
            return "";
        }
        int i5 = 1;
        if (i4 == 1) {
            return str.toString();
        }
        int length = str.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = str.charAt(0);
            char[] cArr = new char[i4];
            for (int i6 = 0; i6 < i4; i6++) {
                cArr[i6] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb = new StringBuilder(str.length() * i4);
        if (1 <= i4) {
            while (true) {
                sb.append((CharSequence) str);
                if (i5 == i4) {
                    break;
                }
                i5++;
            }
        }
        String string = sb.toString();
        E2.l.b(string);
        return string;
    }

    public static String q0(String str, String str2, String str3) {
        E2.l.e("<this>", str);
        int iB0 = o.B0(0, str, str2, false);
        if (iB0 < 0) {
            return str;
        }
        int length = str2.length();
        int i4 = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        int i5 = 0;
        do {
            sb.append((CharSequence) str, i5, iB0);
            sb.append(str3);
            i5 = iB0 + length;
            if (iB0 >= str.length()) {
                break;
            }
            iB0 = o.B0(iB0 + i4, str, str2, false);
        } while (iB0 > 0);
        sb.append((CharSequence) str, i5, str.length());
        String string = sb.toString();
        E2.l.d("toString(...)", string);
        return string;
    }

    public static boolean r0(String str, String str2, int i4, boolean z3) {
        E2.l.e("<this>", str);
        return !z3 ? str.startsWith(str2, i4) : o0(str, i4, str2, 0, str2.length(), z3);
    }

    public static boolean s0(String str, boolean z3, String str2) {
        E2.l.e("<this>", str);
        E2.l.e("prefix", str2);
        return !z3 ? str.startsWith(str2) : o0(str, 0, str2, 0, str2.length(), z3);
    }

    public static Integer t0(String str) {
        boolean z3;
        int i4;
        int i5;
        E2.l.e("<this>", str);
        p3.d.q(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i6 = 0;
        char cCharAt = str.charAt(0);
        int iF = E2.l.f(cCharAt, 48);
        int i7 = C.RATE_UNSET_INT;
        if (iF < 0) {
            i4 = 1;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z3 = false;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                i7 = Integer.MIN_VALUE;
                z3 = true;
            }
        } else {
            z3 = false;
            i4 = 0;
        }
        int i8 = -59652323;
        while (i4 < length) {
            int iDigit = Character.digit((int) str.charAt(i4), 10);
            if (iDigit < 0) {
                return null;
            }
            if ((i6 < i8 && (i8 != -59652323 || i6 < (i8 = i7 / 10))) || (i5 = i6 * 10) < i7 + iDigit) {
                return null;
            }
            i6 = i5 - iDigit;
            i4++;
        }
        return z3 ? Integer.valueOf(i6) : Integer.valueOf(-i6);
    }

    public static Long u0(String str) {
        boolean z3;
        E2.l.e("<this>", str);
        p3.d.q(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i4 = 0;
        char cCharAt = str.charAt(0);
        int iF = E2.l.f(cCharAt, 48);
        long j4 = C.TIME_UNSET;
        if (iF < 0) {
            z3 = true;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z3 = false;
                i4 = 1;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                j4 = Long.MIN_VALUE;
                i4 = 1;
            }
        } else {
            z3 = false;
        }
        long j5 = -256204778801521550L;
        long j6 = 0;
        long j7 = -256204778801521550L;
        while (i4 < length) {
            int iDigit = Character.digit((int) str.charAt(i4), 10);
            if (iDigit < 0) {
                return null;
            }
            if (j6 < j7) {
                if (j7 != j5) {
                    return null;
                }
                j7 = j4 / ((long) 10);
                if (j6 < j7) {
                    return null;
                }
            }
            long j8 = j6 * ((long) 10);
            long j9 = iDigit;
            if (j8 < j4 + j9) {
                return null;
            }
            j6 = j8 - j9;
            i4++;
            j5 = -256204778801521550L;
        }
        return z3 ? Long.valueOf(j6) : Long.valueOf(-j6);
    }
}
