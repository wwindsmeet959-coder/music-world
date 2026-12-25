package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final i0 f6093f = new i0(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f6095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f6096c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6097d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6098e;

    public i0(int i4, int[] iArr, Object[] objArr, boolean z3) {
        this.f6094a = i4;
        this.f6095b = iArr;
        this.f6096c = objArr;
        this.f6098e = z3;
    }

    public final void a(int i4) {
        int[] iArr = this.f6095b;
        if (i4 > iArr.length) {
            int i5 = this.f6094a;
            int i6 = (i5 / 2) + i5;
            if (i6 >= i4) {
                i4 = i6;
            }
            if (i4 < 8) {
                i4 = 8;
            }
            this.f6095b = Arrays.copyOf(iArr, i4);
            this.f6096c = Arrays.copyOf(this.f6096c, i4);
        }
    }

    public final int b() {
        int iG;
        int i4 = this.f6097d;
        if (i4 != -1) {
            return i4;
        }
        int iB = 0;
        for (int i5 = 0; i5 < this.f6094a; i5++) {
            int i6 = this.f6095b[i5];
            int i7 = i6 >>> 3;
            int i8 = i6 & 7;
            if (i8 == 0) {
                iG = C0392k.G(i7, ((Long) this.f6096c[i5]).longValue());
            } else if (i8 == 1) {
                ((Long) this.f6096c[i5]).getClass();
                iG = C0392k.r(i7);
            } else if (i8 != 2) {
                if (i8 == 3) {
                    iB = ((i0) this.f6096c[i5]).b() + (C0392k.D(i7) * 2) + iB;
                } else {
                    if (i8 != 5) {
                        throw new IllegalStateException(C0405y.b());
                    }
                    ((Integer) this.f6096c[i5]).getClass();
                    iG = C0392k.q(i7);
                }
            } else {
                iG = C0392k.m(i7, (C0388g) this.f6096c[i5]);
            }
            iB = iG + iB;
        }
        this.f6097d = iB;
        return iB;
    }

    public final void c(int i4, Object obj) {
        if (!this.f6098e) {
            throw new UnsupportedOperationException();
        }
        a(this.f6094a + 1);
        int[] iArr = this.f6095b;
        int i5 = this.f6094a;
        iArr[i5] = i4;
        this.f6096c[i5] = obj;
        this.f6094a = i5 + 1;
    }

    public final void d(G g4) throws IOException {
        if (this.f6094a == 0) {
            return;
        }
        g4.getClass();
        for (int i4 = 0; i4 < this.f6094a; i4++) {
            int i5 = this.f6095b[i4];
            Object obj = this.f6096c[i4];
            int i6 = i5 >>> 3;
            int i7 = i5 & 7;
            if (i7 == 0) {
                g4.j(i6, ((Long) obj).longValue());
            } else if (i7 == 1) {
                g4.f(i6, ((Long) obj).longValue());
            } else if (i7 == 2) {
                g4.b(i6, (C0388g) obj);
            } else if (i7 == 3) {
                C0392k c0392k = (C0392k) g4.f6002a;
                c0392k.X(i6, 3);
                ((i0) obj).d(g4);
                c0392k.X(i6, 4);
            } else {
                if (i7 != 5) {
                    throw new RuntimeException(C0405y.b());
                }
                g4.e(i6, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        int i4 = this.f6094a;
        if (i4 == i0Var.f6094a) {
            int[] iArr = this.f6095b;
            int[] iArr2 = i0Var.f6095b;
            for (int i5 = 0; i5 < i4; i5++) {
                if (iArr[i5] == iArr2[i5]) {
                }
            }
            Object[] objArr = this.f6096c;
            Object[] objArr2 = i0Var.f6096c;
            int i6 = this.f6094a;
            for (int i7 = 0; i7 < i6; i7++) {
                if (objArr[i7].equals(objArr2[i7])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i4 = this.f6094a;
        int i5 = (527 + i4) * 31;
        int[] iArr = this.f6095b;
        int iHashCode = 17;
        int i6 = 17;
        for (int i7 = 0; i7 < i4; i7++) {
            i6 = (i6 * 31) + iArr[i7];
        }
        int i8 = (i5 + i6) * 31;
        Object[] objArr = this.f6096c;
        int i9 = this.f6094a;
        for (int i10 = 0; i10 < i9; i10++) {
            iHashCode = (iHashCode * 31) + objArr[i10].hashCode();
        }
        return i8 + iHashCode;
    }
}
