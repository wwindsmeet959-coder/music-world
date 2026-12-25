package F0;

import B.j;
import C.C0031o;
import E2.l;
import h3.q;
import java.text.BreakIterator;
import java.util.Locale;
import p067r2.k;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1001a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f1004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f1005e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ f() {
    }

    public void a(int i4) {
        int i5 = this.f1002b;
        int i6 = this.f1003c;
        if (i4 > i6 || i5 > i4) {
            StringBuilder sb = new StringBuilder("Invalid offset: ");
            sb.append(i4);
            sb.append(". Valid range is [");
            sb.append(i5);
            sb.append(" , ");
            throw new IllegalArgumentException(j.l(sb, i6, ']').toString());
        }
    }

    public int b() {
        C0031o c0031o = (C0031o) this.f1005e;
        if (c0031o == null) {
            return ((String) this.f1004d).length();
        }
        return (c0031o.f514b - c0031o.b()) + (((String) this.f1004d).length() - (this.f1003c - this.f1002b));
    }

    public boolean c(int i4) {
        return i4 <= this.f1003c && this.f1002b + 1 <= i4 && Character.isLetterOrDigit(Character.codePointBefore((CharSequence) this.f1004d, i4));
    }

    public boolean d(int i4) {
        int i5 = this.f1002b + 1;
        if (i4 > this.f1003c || i5 > i4) {
            return false;
        }
        return android.support.v4.media.session.b.T(Character.codePointBefore((CharSequence) this.f1004d, i4));
    }

    public boolean e(int i4) {
        return i4 < this.f1003c && this.f1002b <= i4 && Character.isLetterOrDigit(Character.codePointAt((CharSequence) this.f1004d, i4));
    }

    public boolean f(int i4) {
        if (i4 >= this.f1003c || this.f1002b > i4) {
            return false;
        }
        return android.support.v4.media.session.b.T(Character.codePointAt((CharSequence) this.f1004d, i4));
    }

    public void g(int i4, int i5, String str) {
        if (i4 > i5) {
            throw new IllegalArgumentException(p046m0.a.d(i4, i5, "start index must be less than or equal to end index: ", " > ").toString());
        }
        if (i4 < 0) {
            throw new IllegalArgumentException(j.g(i4, "start must be non-negative, but was ").toString());
        }
        C0031o c0031o = (C0031o) this.f1005e;
        if (c0031o == null) {
            int iMax = Math.max(255, str.length() + 128);
            char[] cArr = new char[iMax];
            int iMin = Math.min(i4, 64);
            int iMin2 = Math.min(((String) this.f1004d).length() - i5, 64);
            String str2 = (String) this.f1004d;
            int i6 = i4 - iMin;
            l.c("null cannot be cast to non-null type java.lang.String", str2);
            str2.getChars(i6, i4, cArr, 0);
            String str3 = (String) this.f1004d;
            int i7 = iMax - iMin2;
            int i8 = iMin2 + i5;
            l.c("null cannot be cast to non-null type java.lang.String", str3);
            str3.getChars(i5, i8, cArr, i7);
            str.getChars(0, str.length(), cArr, iMin);
            int length = str.length() + iMin;
            C0031o c0031o2 = new C0031o();
            c0031o2.f514b = iMax;
            c0031o2.f517e = cArr;
            c0031o2.f515c = length;
            c0031o2.f516d = i7;
            this.f1005e = c0031o2;
            this.f1002b = i6;
            this.f1003c = i8;
            return;
        }
        int i9 = this.f1002b;
        int i10 = i4 - i9;
        int i11 = i5 - i9;
        if (i10 < 0 || i11 > c0031o.f514b - c0031o.b()) {
            this.f1004d = toString();
            this.f1005e = null;
            this.f1002b = -1;
            this.f1003c = -1;
            g(i4, i5, str);
            return;
        }
        int length2 = str.length() - (i11 - i10);
        if (length2 > c0031o.b()) {
            int iB = length2 - c0031o.b();
            int i12 = c0031o.f514b;
            do {
                i12 *= 2;
            } while (i12 - c0031o.f514b < iB);
            char[] cArr2 = new char[i12];
            k.A((char[]) c0031o.f517e, cArr2, 0, 0, c0031o.f515c);
            int i13 = c0031o.f514b;
            int i14 = c0031o.f516d;
            int i15 = i13 - i14;
            int i16 = i12 - i15;
            k.A((char[]) c0031o.f517e, cArr2, i16, i14, i15 + i14);
            c0031o.f517e = cArr2;
            c0031o.f514b = i12;
            c0031o.f516d = i16;
        }
        int i17 = c0031o.f515c;
        if (i10 < i17 && i11 <= i17) {
            int i18 = i17 - i11;
            char[] cArr3 = (char[]) c0031o.f517e;
            k.A(cArr3, cArr3, c0031o.f516d - i18, i11, i17);
            c0031o.f515c = i10;
            c0031o.f516d -= i18;
        } else if (i10 >= i17 || i11 < i17) {
            int iB2 = c0031o.b() + i10;
            int iB3 = c0031o.b() + i11;
            int i19 = c0031o.f516d;
            char[] cArr4 = (char[]) c0031o.f517e;
            k.A(cArr4, cArr4, c0031o.f515c, i19, iB2);
            c0031o.f515c += iB2 - i19;
            c0031o.f516d = iB3;
        } else {
            c0031o.f516d = c0031o.b() + i11;
            c0031o.f515c = i10;
        }
        str.getChars(0, str.length(), (char[]) c0031o.f517e, c0031o.f515c);
        c0031o.f515c = str.length() + c0031o.f515c;
    }

    public String toString() {
        switch (this.f1001a) {
            case 1:
                C0031o c0031o = (C0031o) this.f1005e;
                if (c0031o == null) {
                    return (String) this.f1004d;
                }
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) this.f1004d, 0, this.f1002b);
                sb.append((char[]) c0031o.f517e, 0, c0031o.f515c);
                char[] cArr = (char[]) c0031o.f517e;
                int i4 = c0031o.f516d;
                sb.append(cArr, i4, c0031o.f514b - i4);
                String str = (String) this.f1004d;
                sb.append((CharSequence) str, this.f1003c, str.length());
                return sb.toString();
            default:
                return super.toString();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public f(q qVar, int i4, byte[] bArr, int i5) {
        this.f1004d = qVar;
        this.f1002b = i4;
        this.f1005e = bArr;
        this.f1003c = i5;
    }

    public f(CharSequence charSequence, int i4, Locale locale) {
        this.f1004d = charSequence;
        if (charSequence.length() >= 0) {
            if (i4 >= 0 && i4 <= charSequence.length()) {
                BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
                this.f1005e = wordInstance;
                this.f1002b = Math.max(0, -50);
                this.f1003c = Math.min(charSequence.length(), i4 + 50);
                wordInstance.setText(new E0.k(charSequence, i4));
                return;
            }
            throw new IllegalArgumentException("input end index is outside the CharSequence");
        }
        throw new IllegalArgumentException("input start index is outside the CharSequence");
    }
}
