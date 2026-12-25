package J0;

import C.C0031o;
import D0.C0048g;
import D0.I;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F0.f f2240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2244e;

    public j(C0048g c0048g, long j4) {
        String str = c0048g.f655a;
        F0.f fVar = new F0.f();
        fVar.f1004d = str;
        fVar.f1002b = -1;
        fVar.f1003c = -1;
        this.f2240a = fVar;
        this.f2241b = I.e(j4);
        this.f2242c = I.d(j4);
        this.f2243d = -1;
        this.f2244e = -1;
        int iE = I.e(j4);
        int iD = I.d(j4);
        String str2 = c0048g.f655a;
        if (iE < 0 || iE > str2.length()) {
            StringBuilder sbP = B.j.p("start (", ") offset is outside of text region ", iE);
            sbP.append(str2.length());
            throw new IndexOutOfBoundsException(sbP.toString());
        }
        if (iD < 0 || iD > str2.length()) {
            StringBuilder sbP2 = B.j.p("end (", ") offset is outside of text region ", iD);
            sbP2.append(str2.length());
            throw new IndexOutOfBoundsException(sbP2.toString());
        }
        if (iE > iD) {
            throw new IllegalArgumentException(p046m0.a.d(iE, iD, "Do not set reversed range: ", " > "));
        }
    }

    public final void a(int i4, int i5) {
        long jP = p046m0.d.p(i4, i5);
        this.f2240a.g(i4, i5, "");
        long jB0 = p3.l.b0(p046m0.d.p(this.f2241b, this.f2242c), jP);
        h(I.e(jB0));
        g(I.d(jB0));
        int i6 = this.f2243d;
        if (i6 != -1) {
            long jB1 = p3.l.b0(p046m0.d.p(i6, this.f2244e), jP);
            if (I.b(jB1)) {
                this.f2243d = -1;
                this.f2244e = -1;
            } else {
                this.f2243d = I.e(jB1);
                this.f2244e = I.d(jB1);
            }
        }
    }

    public final char b(int i4) {
        F0.f fVar = this.f2240a;
        C0031o c0031o = (C0031o) fVar.f1005e;
        if (c0031o != null && i4 >= fVar.f1002b) {
            int iB = c0031o.f514b - c0031o.b();
            int i5 = fVar.f1002b;
            if (i4 >= iB + i5) {
                return ((String) fVar.f1004d).charAt(i4 - ((iB - fVar.f1003c) + i5));
            }
            int i6 = i4 - i5;
            int i7 = c0031o.f515c;
            return i6 < i7 ? ((char[]) c0031o.f517e)[i6] : ((char[]) c0031o.f517e)[(i6 - i7) + c0031o.f516d];
        }
        return ((String) fVar.f1004d).charAt(i4);
    }

    public final I c() {
        int i4 = this.f2243d;
        if (i4 != -1) {
            return new I(p046m0.d.p(i4, this.f2244e));
        }
        return null;
    }

    public final void d(int i4, int i5, String str) {
        F0.f fVar = this.f2240a;
        if (i4 < 0 || i4 > fVar.b()) {
            StringBuilder sbP = B.j.p("start (", ") offset is outside of text region ", i4);
            sbP.append(fVar.b());
            throw new IndexOutOfBoundsException(sbP.toString());
        }
        if (i5 < 0 || i5 > fVar.b()) {
            StringBuilder sbP2 = B.j.p("end (", ") offset is outside of text region ", i5);
            sbP2.append(fVar.b());
            throw new IndexOutOfBoundsException(sbP2.toString());
        }
        if (i4 > i5) {
            throw new IllegalArgumentException(p046m0.a.d(i4, i5, "Do not set reversed range: ", " > "));
        }
        fVar.g(i4, i5, str);
        h(str.length() + i4);
        g(str.length() + i4);
        this.f2243d = -1;
        this.f2244e = -1;
    }

    public final void e(int i4, int i5) {
        F0.f fVar = this.f2240a;
        if (i4 < 0 || i4 > fVar.b()) {
            StringBuilder sbP = B.j.p("start (", ") offset is outside of text region ", i4);
            sbP.append(fVar.b());
            throw new IndexOutOfBoundsException(sbP.toString());
        }
        if (i5 < 0 || i5 > fVar.b()) {
            StringBuilder sbP2 = B.j.p("end (", ") offset is outside of text region ", i5);
            sbP2.append(fVar.b());
            throw new IndexOutOfBoundsException(sbP2.toString());
        }
        if (i4 >= i5) {
            throw new IllegalArgumentException(p046m0.a.d(i4, i5, "Do not set reversed or empty range: ", " > "));
        }
        this.f2243d = i4;
        this.f2244e = i5;
    }

    public final void f(int i4, int i5) {
        F0.f fVar = this.f2240a;
        if (i4 < 0 || i4 > fVar.b()) {
            StringBuilder sbP = B.j.p("start (", ") offset is outside of text region ", i4);
            sbP.append(fVar.b());
            throw new IndexOutOfBoundsException(sbP.toString());
        }
        if (i5 < 0 || i5 > fVar.b()) {
            StringBuilder sbP2 = B.j.p("end (", ") offset is outside of text region ", i5);
            sbP2.append(fVar.b());
            throw new IndexOutOfBoundsException(sbP2.toString());
        }
        if (i4 > i5) {
            throw new IllegalArgumentException(p046m0.a.d(i4, i5, "Do not set reversed range: ", " > "));
        }
        h(i4);
        g(i5);
    }

    public final void g(int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException(B.j.g(i4, "Cannot set selectionEnd to a negative value: ").toString());
        }
        this.f2242c = i4;
    }

    public final void h(int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException(B.j.g(i4, "Cannot set selectionStart to a negative value: ").toString());
        }
        this.f2241b = i4;
    }

    public final String toString() {
        return this.f2240a.toString();
    }
}
