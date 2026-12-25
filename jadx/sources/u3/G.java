package u3;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p013d1.AbstractC0551d;

/* JADX INFO: loaded from: classes.dex */
public final class G extends C0837k {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient byte[][] f11460h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final transient int[] f11461i;

    public G(byte[][] bArr, int[] iArr) {
        super(C0837k.f11490g.f11491d);
        this.f11460h = bArr;
        this.f11461i = iArr;
    }

    @Override // u3.C0837k
    public final C0837k b(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        byte[][] bArr = this.f11460h;
        int length = bArr.length;
        int i4 = 0;
        int i5 = 0;
        while (i4 < length) {
            int[] iArr = this.f11461i;
            int i6 = iArr[length + i4];
            int i7 = iArr[i4];
            messageDigest.update(bArr[i4], i6, i7 - i5);
            i4++;
            i5 = i7;
        }
        byte[] bArrDigest = messageDigest.digest();
        E2.l.b(bArrDigest);
        return new C0837k(bArrDigest);
    }

    @Override // u3.C0837k
    public final int c() {
        return this.f11461i[this.f11460h.length - 1];
    }

    @Override // u3.C0837k
    public final String d() {
        return s().d();
    }

    @Override // u3.C0837k
    public final int e(int i4, byte[] bArr) {
        E2.l.e("other", bArr);
        return s().e(i4, bArr);
    }

    @Override // u3.C0837k
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0837k) {
            C0837k c0837k = (C0837k) obj;
            if (c0837k.c() == c() && k(0, c0837k, c())) {
                return true;
            }
        }
        return false;
    }

    @Override // u3.C0837k
    public final byte[] g() {
        return r();
    }

    @Override // u3.C0837k
    public final byte h(int i4) {
        byte[][] bArr = this.f11460h;
        int length = bArr.length - 1;
        int[] iArr = this.f11461i;
        AbstractC0551d.f(iArr[length], i4, 1L);
        int iG = v3.b.g(this, i4);
        return bArr[iG][(i4 - (iG == 0 ? 0 : iArr[iG - 1])) + iArr[bArr.length + iG]];
    }

    @Override // u3.C0837k
    public final int hashCode() {
        int i4 = this.f11492e;
        if (i4 != 0) {
            return i4;
        }
        byte[][] bArr = this.f11460h;
        int length = bArr.length;
        int i5 = 0;
        int i6 = 1;
        int i7 = 0;
        while (i5 < length) {
            int[] iArr = this.f11461i;
            int i8 = iArr[length + i5];
            int i9 = iArr[i5];
            byte[] bArr2 = bArr[i5];
            int i10 = (i9 - i7) + i8;
            while (i8 < i10) {
                i6 = (i6 * 31) + bArr2[i8];
                i8++;
            }
            i5++;
            i7 = i9;
        }
        this.f11492e = i6;
        return i6;
    }

    @Override // u3.C0837k
    public final int i(int i4, byte[] bArr) {
        E2.l.e("other", bArr);
        return s().i(i4, bArr);
    }

    @Override // u3.C0837k
    public final boolean k(int i4, C0837k c0837k, int i5) {
        E2.l.e("other", c0837k);
        if (i4 < 0 || i4 > c() - i5) {
            return false;
        }
        int i6 = i5 + i4;
        int iG = v3.b.g(this, i4);
        int i7 = 0;
        while (i4 < i6) {
            int[] iArr = this.f11461i;
            int i8 = iG == 0 ? 0 : iArr[iG - 1];
            int i9 = iArr[iG] - i8;
            byte[][] bArr = this.f11460h;
            int i10 = iArr[bArr.length + iG];
            int iMin = Math.min(i6, i9 + i8) - i4;
            if (!c0837k.l(i7, bArr[iG], (i4 - i8) + i10, iMin)) {
                return false;
            }
            i7 += iMin;
            i4 += iMin;
            iG++;
        }
        return true;
    }

    @Override // u3.C0837k
    public final boolean l(int i4, byte[] bArr, int i5, int i6) {
        E2.l.e("other", bArr);
        if (i4 < 0 || i4 > c() - i6 || i5 < 0 || i5 > bArr.length - i6) {
            return false;
        }
        int i7 = i6 + i4;
        int iG = v3.b.g(this, i4);
        while (i4 < i7) {
            int[] iArr = this.f11461i;
            int i8 = iG == 0 ? 0 : iArr[iG - 1];
            int i9 = iArr[iG] - i8;
            byte[][] bArr2 = this.f11460h;
            int i10 = iArr[bArr2.length + iG];
            int iMin = Math.min(i7, i9 + i8) - i4;
            if (!AbstractC0551d.e(bArr2[iG], (i4 - i8) + i10, i5, bArr, iMin)) {
                return false;
            }
            i5 += iMin;
            i4 += iMin;
            iG++;
        }
        return true;
    }

    @Override // u3.C0837k
    public final C0837k m(int i4, int i5) {
        if (i5 == -1234567890) {
            i5 = c();
        }
        if (i4 < 0) {
            throw new IllegalArgumentException(B.j.j("beginIndex=", " < 0", i4).toString());
        }
        if (i5 > c()) {
            StringBuilder sbP = B.j.p("endIndex=", " > length(", i5);
            sbP.append(c());
            sbP.append(')');
            throw new IllegalArgumentException(sbP.toString().toString());
        }
        int i6 = i5 - i4;
        if (i6 < 0) {
            throw new IllegalArgumentException(p046m0.a.d(i5, i4, "endIndex=", " < beginIndex=").toString());
        }
        if (i4 == 0 && i5 == c()) {
            return this;
        }
        if (i4 == i5) {
            return C0837k.f11490g;
        }
        int iG = v3.b.g(this, i4);
        int iG2 = v3.b.g(this, i5 - 1);
        byte[][] bArr = this.f11460h;
        byte[][] bArr2 = (byte[][]) p067r2.k.E(bArr, iG, iG2 + 1);
        int[] iArr = new int[bArr2.length * 2];
        int[] iArr2 = this.f11461i;
        if (iG <= iG2) {
            int i7 = iG;
            int i8 = 0;
            while (true) {
                iArr[i8] = Math.min(iArr2[i7] - i4, i6);
                int i9 = i8 + 1;
                iArr[i8 + bArr2.length] = iArr2[bArr.length + i7];
                if (i7 == iG2) {
                    break;
                }
                i7++;
                i8 = i9;
            }
        }
        int i10 = iG != 0 ? iArr2[iG - 1] : 0;
        int length = bArr2.length;
        iArr[length] = (i4 - i10) + iArr[length];
        return new G(bArr2, iArr);
    }

    @Override // u3.C0837k
    public final C0837k o() {
        return s().o();
    }

    @Override // u3.C0837k
    public final void q(C0834h c0834h, int i4) {
        E2.l.e("buffer", c0834h);
        int iG = v3.b.g(this, 0);
        int i5 = 0;
        while (i5 < i4) {
            int[] iArr = this.f11461i;
            int i6 = iG == 0 ? 0 : iArr[iG - 1];
            int i7 = iArr[iG] - i6;
            byte[][] bArr = this.f11460h;
            int i8 = iArr[bArr.length + iG];
            int iMin = Math.min(i4, i7 + i6) - i5;
            int i9 = (i5 - i6) + i8;
            E e4 = new E(bArr[iG], i9, i9 + iMin, true);
            E e5 = c0834h.f11488d;
            if (e5 == null) {
                e4.f11456g = e4;
                e4.f11455f = e4;
                c0834h.f11488d = e4;
            } else {
                E e6 = e5.f11456g;
                E2.l.b(e6);
                e6.b(e4);
            }
            i5 += iMin;
            iG++;
        }
        c0834h.f11489e += (long) i4;
    }

    public final byte[] r() {
        byte[] bArr = new byte[c()];
        byte[][] bArr2 = this.f11460h;
        int length = bArr2.length;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i4 < length) {
            int[] iArr = this.f11461i;
            int i7 = iArr[length + i4];
            int i8 = iArr[i4];
            int i9 = i8 - i5;
            p067r2.k.z(bArr2[i4], i6, i7, bArr, i7 + i9);
            i6 += i9;
            i4++;
            i5 = i8;
        }
        return bArr;
    }

    public final C0837k s() {
        return new C0837k(r());
    }

    @Override // u3.C0837k
    public final String toString() {
        return s().toString();
    }
}
