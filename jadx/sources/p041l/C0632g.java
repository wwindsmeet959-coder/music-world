package p041l;

import p067r2.k;

/* JADX INFO: renamed from: l.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0632g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f8747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8750d;

    public C0632g() {
        int iHighestOneBit = Integer.bitCount(8) != 1 ? Integer.highestOneBit(7) << 1 : 8;
        this.f8750d = iHighestOneBit - 1;
        this.f8747a = new int[iHighestOneBit];
    }

    public final void a(int i4) {
        int[] iArr = this.f8747a;
        int i5 = this.f8749c;
        iArr[i5] = i4;
        int i6 = this.f8750d & (i5 + 1);
        this.f8749c = i6;
        int i7 = this.f8748b;
        if (i6 == i7) {
            int length = iArr.length;
            int i8 = length - i7;
            int i9 = length << 1;
            if (i9 < 0) {
                throw new RuntimeException("Max array capacity exceeded");
            }
            int[] iArr2 = new int[i9];
            k.x(0, i7, length, iArr, iArr2);
            k.x(i8, 0, this.f8748b, this.f8747a, iArr2);
            this.f8747a = iArr2;
            this.f8748b = 0;
            this.f8749c = length;
            this.f8750d = i9 - 1;
        }
    }
}
