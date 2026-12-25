package K;

import C.C0031o;
import I0.C0091h;
import J.C0101c;
import J.C0103d;
import J.C0134t;
import J.H0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class p extends C {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f2371c = new p(1, 0, 2);

    @Override // K.C
    public final void a(C0031o c0031o, C0091h c0091h, H0 h4, C0134t c0134t) {
        C0101c c0101c;
        int iC;
        int iD = c0031o.d(0);
        if (!(h4.f1897n == 0)) {
            C0103d.y("Cannot move a group while inserting");
            throw null;
        }
        if (!(iD >= 0)) {
            C0103d.y("Parameter offset is out of bounds");
            throw null;
        }
        if (iD == 0) {
            return;
        }
        int i4 = h4.f1903t;
        int i5 = h4.f1905v;
        int i6 = h4.f1904u;
        int i7 = i4;
        while (iD > 0) {
            i7 += h4.f1885b[(h4.p(i7) * 5) + 3];
            if (i7 > i6) {
                C0103d.y("Parameter offset is out of bounds");
                throw null;
            }
            iD--;
        }
        int i8 = h4.f1885b[(h4.p(i7) * 5) + 3];
        int iF = h4.f(h4.f1885b, h4.p(h4.f1903t));
        int iF2 = h4.f(h4.f1885b, h4.p(i7));
        int i9 = i7 + i8;
        int iF3 = h4.f(h4.f1885b, h4.p(i9));
        int i10 = iF3 - iF2;
        h4.s(i10, Math.max(h4.f1903t - 1, 0));
        h4.r(i8);
        int[] iArr = h4.f1885b;
        int iP = h4.p(i9) * 5;
        p067r2.k.x(h4.p(i4) * 5, iP, (i8 * 5) + iP, iArr, iArr);
        if (i10 > 0) {
            Object[] objArr = h4.f1886c;
            p067r2.k.y(iF, h4.g(iF2 + i10), h4.g(iF3 + i10), objArr, objArr);
        }
        int i11 = iF2 + i10;
        int i12 = i11 - iF;
        int i13 = h4.f1894k;
        int i14 = h4.f1895l;
        int length = h4.f1886c.length;
        int i15 = h4.f1896m;
        int i16 = i4 + i8;
        int i17 = i4;
        while (i17 < i16) {
            int iP2 = h4.p(i17);
            int i18 = i16;
            int i19 = i12;
            iArr[(iP2 * 5) + 4] = H0.h(H0.h(h4.f(iArr, iP2) - i12, i15 < iP2 ? 0 : i13, i14, length), h4.f1894k, h4.f1895l, h4.f1886c.length);
            i17++;
            i12 = i19;
            i16 = i18;
            i13 = i13;
            i14 = i14;
        }
        int i20 = i9 + i8;
        int iN = h4.n();
        int iQ = C0103d.q(h4.f1887d, i9, iN);
        ArrayList arrayList = new ArrayList();
        if (iQ >= 0) {
            while (iQ < h4.f1887d.size() && (iC = h4.c((c0101c = (C0101c) h4.f1887d.get(iQ)))) >= i9 && iC < i20) {
                arrayList.add(c0101c);
                h4.f1887d.remove(iQ);
            }
        }
        int i21 = i4 - i9;
        int size = arrayList.size();
        for (int i22 = 0; i22 < size; i22++) {
            C0101c c0101c2 = (C0101c) arrayList.get(i22);
            int iC2 = h4.c(c0101c2) + i21;
            if (iC2 >= h4.f1890g) {
                c0101c2.f1989a = -(iN - iC2);
            } else {
                c0101c2.f1989a = iC2;
            }
            h4.f1887d.add(C0103d.q(h4.f1887d, iC2, iN), c0101c2);
        }
        if (h4.B(i9, i8)) {
            C0103d.y("Unexpectedly removed anchors");
            throw null;
        }
        h4.l(i5, h4.f1904u, i4);
        if (i10 > 0) {
            h4.C(i11, i10, i9 - 1);
        }
    }

    @Override // K.C
    public final String b(int i4) {
        return p000a.a.g0(i4, 0) ? "offset" : super.b(i4);
    }
}
