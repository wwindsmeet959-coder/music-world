package f3;

import C.C0028l;

/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0028l f7953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f7954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final StringBuilder f7955d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f7956e;

    public t(String str) {
        E2.l.e("source", str);
        C0028l c0028l = new C0028l(3, (byte) 0);
        c0028l.f508f = new Object[8];
        int[] iArr = new int[8];
        for (int i4 = 0; i4 < 8; i4++) {
            iArr[i4] = -1;
        }
        c0028l.f509g = iArr;
        c0028l.f507e = -1;
        this.f7953b = c0028l;
        this.f7955d = new StringBuilder();
        this.f7956e = str;
    }

    public static /* synthetic */ void n(t tVar, String str, int i4, String str2, int i5) {
        if ((i5 & 2) != 0) {
            i4 = tVar.f7952a;
        }
        if ((i5 & 4) != 0) {
            str2 = "";
        }
        tVar.m(str, str2, i4);
        throw null;
    }

    public final int a(CharSequence charSequence, int i4) {
        int i5 = i4 + 4;
        if (i5 < charSequence.length()) {
            this.f7955d.append((char) (p(charSequence, i4 + 3) + (p(charSequence, i4) << 12) + (p(charSequence, i4 + 1) << 8) + (p(charSequence, i4 + 2) << 4)));
            return i5;
        }
        this.f7952a = i4;
        if (i5 < charSequence.length()) {
            return a(charSequence, this.f7952a);
        }
        n(this, "Unexpected EOF during unicode escape", 0, null, 6);
        throw null;
    }

    public boolean b() {
        int i4 = this.f7952a;
        if (i4 == -1) {
            return false;
        }
        while (true) {
            String str = this.f7956e;
            if (i4 >= str.length()) {
                this.f7952a = i4;
                return false;
            }
            char cCharAt = str.charAt(i4);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f7952a = i4;
                return (cCharAt == ',' || cCharAt == ':' || cCharAt == ']' || cCharAt == '}') ? false : true;
            }
            i4++;
        }
    }

    public final void c(int i4, String str) {
        String str2 = this.f7956e;
        if (str2.length() - i4 < str.length()) {
            n(this, "Unexpected end of boolean literal", 0, null, 6);
            throw null;
        }
        int length = str.length();
        for (int i5 = 0; i5 < length; i5++) {
            if (str.charAt(i5) != (str2.charAt(i4 + i5) | ' ')) {
                n(this, "Expected valid boolean literal prefix, but had '" + j() + '\'', 0, null, 6);
                throw null;
            }
        }
        this.f7952a = str.length() + i4;
    }

    public final String d() {
        g('\"');
        int i4 = this.f7952a;
        String str = this.f7956e;
        int iD0 = N2.o.D0(str, '\"', i4, false, 4);
        if (iD0 == -1) {
            j();
            o((byte) 1, false);
            throw null;
        }
        int i5 = i4;
        while (i5 < iD0) {
            if (str.charAt(i5) == '\\') {
                int iT = this.f7952a;
                char cCharAt = str.charAt(i5);
                boolean z3 = false;
                while (cCharAt != '\"') {
                    if (cCharAt == '\\') {
                        this.f7955d.append((CharSequence) str, iT, i5);
                        int iT2 = t(i5 + 1);
                        if (iT2 == -1) {
                            n(this, "Expected escape sequence to continue, got EOF", 0, null, 6);
                            throw null;
                        }
                        int iA = iT2 + 1;
                        char cCharAt2 = str.charAt(iT2);
                        if (cCharAt2 == 'u') {
                            iA = a(str, iA);
                        } else {
                            char c4 = cCharAt2 < 'u' ? c.f7906a[cCharAt2] : (char) 0;
                            if (c4 == 0) {
                                n(this, "Invalid escaped char '" + cCharAt2 + '\'', 0, null, 6);
                                throw null;
                            }
                            this.f7955d.append(c4);
                        }
                        iT = t(iA);
                        if (iT == -1) {
                            n(this, "Unexpected EOF", iT, null, 4);
                            throw null;
                        }
                    } else {
                        i5++;
                        if (i5 >= str.length()) {
                            this.f7955d.append((CharSequence) str, iT, i5);
                            iT = t(i5);
                            if (iT == -1) {
                                n(this, "Unexpected EOF", iT, null, 4);
                                throw null;
                            }
                        } else {
                            continue;
                        }
                        cCharAt = str.charAt(i5);
                    }
                    i5 = iT;
                    z3 = true;
                    cCharAt = str.charAt(i5);
                }
                String string = !z3 ? str.subSequence(iT, i5).toString() : l(iT, i5);
                this.f7952a = i5 + 1;
                return string;
            }
            i5++;
        }
        this.f7952a = iD0 + 1;
        String strSubstring = str.substring(i4, iD0);
        E2.l.d("substring(...)", strSubstring);
        return strSubstring;
    }

    public byte e() {
        String str;
        int i4 = this.f7952a;
        while (true) {
            str = this.f7956e;
            if (i4 == -1 || i4 >= str.length()) {
                break;
            }
            int i5 = i4 + 1;
            char cCharAt = str.charAt(i4);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f7952a = i5;
                return l.e(cCharAt);
            }
            i4 = i5;
        }
        this.f7952a = str.length();
        return (byte) 10;
    }

    public final byte f(byte b4) {
        byte bE = e();
        if (bE == b4) {
            return bE;
        }
        o(b4, true);
        throw null;
    }

    public void g(char c4) {
        int i4 = this.f7952a;
        if (i4 == -1) {
            x(c4);
            throw null;
        }
        while (true) {
            String str = this.f7956e;
            if (i4 >= str.length()) {
                this.f7952a = -1;
                x(c4);
                throw null;
            }
            int i5 = i4 + 1;
            char cCharAt = str.charAt(i4);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f7952a = i5;
                if (cCharAt == c4) {
                    return;
                }
                x(c4);
                throw null;
            }
            i4 = i5;
        }
    }

    public final long h() {
        boolean z3;
        String str;
        String str2;
        boolean z4;
        double dPow;
        int iT = t(u());
        String str3 = this.f7956e;
        String str4 = "EOF";
        if (iT >= str3.length() || iT == -1) {
            n(this, "EOF", 0, null, 6);
            throw null;
        }
        if (str3.charAt(iT) == '\"') {
            iT++;
            if (iT == str3.length()) {
                n(this, "EOF", 0, null, 6);
                throw null;
            }
            z3 = true;
        } else {
            z3 = false;
        }
        int i4 = iT;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        long j4 = 0;
        long j5 = 0;
        while (true) {
            if (i4 == str3.length()) {
                str = str3;
                str2 = str4;
                z4 = z7;
                break;
            }
            char cCharAt = str3.charAt(i4);
            if ((cCharAt != 'e' && cCharAt != 'E') || z5) {
                str2 = str4;
                z4 = z7;
                if (cCharAt == '-' && z5) {
                    if (i4 == iT) {
                        n(this, "Unexpected symbol '-' in numeric literal", 0, null, 6);
                        throw null;
                    }
                    i4++;
                    str4 = str2;
                    z7 = false;
                } else if (cCharAt != '+' || !z5) {
                    str = str3;
                    if (cCharAt != '-') {
                        if (l.e(cCharAt) != 0) {
                            break;
                        }
                        i4++;
                        int i5 = cCharAt - '0';
                        if (i5 < 0 || i5 >= 10) {
                            n(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", 0, null, 6);
                            throw null;
                        }
                        if (z5) {
                            j5 = (j5 * ((long) 10)) + ((long) i5);
                        } else {
                            j4 = (j4 * ((long) 10)) - ((long) i5);
                            if (j4 > 0) {
                                n(this, "Numeric value overflow", 0, null, 6);
                                throw null;
                            }
                        }
                        z7 = z4;
                        str4 = str2;
                        str3 = str;
                    } else {
                        if (i4 != iT) {
                            n(this, "Unexpected symbol '-' in numeric literal", 0, null, 6);
                            throw null;
                        }
                        i4++;
                        z7 = z4;
                        str4 = str2;
                        str3 = str;
                        z6 = true;
                    }
                } else {
                    if (i4 == iT) {
                        n(this, "Unexpected symbol '+' in numeric literal", 0, null, 6);
                        throw null;
                    }
                    i4++;
                    str4 = str2;
                }
            } else {
                if (i4 == iT) {
                    n(this, "Unexpected symbol " + cCharAt + " in numeric literal", 0, null, 6);
                    throw null;
                }
                i4++;
                z5 = true;
            }
            z7 = true;
        }
        boolean z8 = i4 != iT;
        if (iT == i4 || (z6 && iT == i4 - 1)) {
            n(this, "Expected numeric literal", 0, null, 6);
            throw null;
        }
        if (z3) {
            if (!z8) {
                n(this, str2, 0, null, 6);
                throw null;
            }
            if (str.charAt(i4) != '\"') {
                n(this, "Expected closing quotation mark", 0, null, 6);
                throw null;
            }
            i4++;
        }
        this.f7952a = i4;
        if (z5) {
            double d4 = j4;
            if (!z4) {
                dPow = Math.pow(10.0d, -j5);
            } else {
                if (!z4) {
                    throw new B1.c();
                }
                dPow = Math.pow(10.0d, j5);
            }
            double d5 = d4 * dPow;
            if (d5 > 9.223372036854776E18d || d5 < -9.223372036854776E18d) {
                n(this, "Numeric value overflow", 0, null, 6);
                throw null;
            }
            if (Math.floor(d5) != d5) {
                n(this, "Can't convert " + d5 + " to Long", 0, null, 6);
                throw null;
            }
            j4 = (long) d5;
        }
        if (z6) {
            return j4;
        }
        if (j4 != Long.MIN_VALUE) {
            return -j4;
        }
        n(this, "Numeric value overflow", 0, null, 6);
        throw null;
    }

    public final String i() {
        String str = this.f7954c;
        if (str == null) {
            return d();
        }
        E2.l.b(str);
        this.f7954c = null;
        return str;
    }

    public final String j() {
        String str = this.f7954c;
        if (str != null) {
            E2.l.b(str);
            this.f7954c = null;
            return str;
        }
        int iU = u();
        String str2 = this.f7956e;
        if (iU >= str2.length() || iU == -1) {
            n(this, "EOF", iU, null, 4);
            throw null;
        }
        byte bE = l.e(str2.charAt(iU));
        if (bE == 1) {
            return i();
        }
        if (bE != 0) {
            n(this, "Expected beginning of the string, but got " + str2.charAt(iU), 0, null, 6);
            throw null;
        }
        boolean z3 = false;
        while (l.e(str2.charAt(iU)) == 0) {
            iU++;
            if (iU >= str2.length()) {
                this.f7955d.append((CharSequence) str2, this.f7952a, iU);
                int iT = t(iU);
                if (iT == -1) {
                    this.f7952a = iU;
                    return l(0, 0);
                }
                iU = iT;
                z3 = true;
            }
        }
        String string = !z3 ? str2.subSequence(this.f7952a, iU).toString() : l(this.f7952a, iU);
        this.f7952a = iU;
        return string;
    }

    public final String k() {
        String strJ = j();
        if (E2.l.a(strJ, "null")) {
            if (this.f7956e.charAt(this.f7952a - 1) != '\"') {
                n(this, "Unexpected 'null' value instead of string literal", 0, null, 6);
                throw null;
            }
        }
        return strJ;
    }

    public final String l(int i4, int i5) {
        this.f7955d.append((CharSequence) this.f7956e, i4, i5);
        StringBuilder sb = this.f7955d;
        String string = sb.toString();
        E2.l.d("toString(...)", string);
        sb.setLength(0);
        return string;
    }

    public final void m(String str, String str2, int i4) {
        E2.l.e("message", str);
        E2.l.e("hint", str2);
        throw l.b(str + " at path: " + this.f7953b.e() + (str2.length() == 0 ? "" : "\n".concat(str2)), this.f7956e, i4);
    }

    public final void o(byte b4, boolean z3) {
        String strN = l.n(b4);
        int i4 = z3 ? this.f7952a - 1 : this.f7952a;
        int i5 = this.f7952a;
        String str = this.f7956e;
        n(this, "Expected " + strN + ", but had '" + ((i5 == str.length() || i4 < 0) ? "EOF" : String.valueOf(str.charAt(i4))) + "' instead", i4, null, 4);
        throw null;
    }

    public final int p(CharSequence charSequence, int i4) {
        char cCharAt = charSequence.charAt(i4);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        n(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, null, 6);
        throw null;
    }

    public final String q(String str, boolean z3) {
        E2.l.e("keyToMatch", str);
        int i4 = this.f7952a;
        try {
            if (e() != 6) {
                return null;
            }
            if (!E2.l.a(s(z3), str)) {
                return null;
            }
            this.f7954c = null;
            if (e() != 5) {
                return null;
            }
            return s(z3);
        } finally {
            this.f7952a = i4;
            this.f7954c = null;
        }
    }

    public byte r() {
        int i4 = this.f7952a;
        while (true) {
            int iT = t(i4);
            if (iT == -1) {
                this.f7952a = iT;
                return (byte) 10;
            }
            char cCharAt = this.f7956e.charAt(iT);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != ' ') {
                this.f7952a = iT;
                return l.e(cCharAt);
            }
            i4 = iT + 1;
        }
    }

    public final String s(boolean z3) {
        String strI;
        byte bR = r();
        if (z3) {
            if (bR != 1 && bR != 0) {
                return null;
            }
            strI = j();
        } else {
            if (bR != 1) {
                return null;
            }
            strI = i();
        }
        this.f7954c = strI;
        return strI;
    }

    public final int t(int i4) {
        if (i4 < this.f7956e.length()) {
            return i4;
        }
        return -1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JsonReader(source='");
        sb.append((Object) this.f7956e);
        sb.append("', currentPosition=");
        return B.j.l(sb, this.f7952a, ')');
    }

    public int u() {
        char cCharAt;
        int i4 = this.f7952a;
        if (i4 == -1) {
            return i4;
        }
        while (true) {
            String str = this.f7956e;
            if (i4 >= str.length() || !((cCharAt = str.charAt(i4)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
                break;
            }
            i4++;
        }
        this.f7952a = i4;
        return i4;
    }

    public final boolean v() {
        int iU = u();
        String str = this.f7956e;
        if (iU >= str.length() || iU == -1 || str.charAt(iU) != ',') {
            return false;
        }
        this.f7952a++;
        return true;
    }

    public final boolean w(boolean z3) {
        int iT = t(u());
        String str = this.f7956e;
        int length = str.length() - iT;
        if (length < 4 || iT == -1) {
            return false;
        }
        for (int i4 = 0; i4 < 4; i4++) {
            if ("null".charAt(i4) != str.charAt(iT + i4)) {
                return false;
            }
        }
        if (length > 4 && l.e(str.charAt(iT + 4)) == 0) {
            return false;
        }
        if (!z3) {
            return true;
        }
        this.f7952a = iT + 4;
        return true;
    }

    public final void x(char c4) {
        int i4 = this.f7952a;
        if (i4 > 0 && c4 == '\"') {
            try {
                this.f7952a = i4 - 1;
                String strJ = j();
                this.f7952a = i4;
                if (E2.l.a(strJ, "null")) {
                    m("Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.", this.f7952a - 1);
                    throw null;
                }
            } catch (Throwable th) {
                this.f7952a = i4;
                throw th;
            }
        }
        o(l.e(c4), true);
        throw null;
    }
}
