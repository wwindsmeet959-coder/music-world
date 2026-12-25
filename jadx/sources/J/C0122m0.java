package J;

import java.util.ArrayList;

/* JADX INFO: renamed from: J.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0122m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f2029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f2032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p041l.s f2033e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p064q2.n f2034f;

    public C0122m0(int i4, ArrayList arrayList) {
        this.f2029a = arrayList;
        this.f2030b = i4;
        if (!(i4 >= 0)) {
            C0103d.X("Invalid start index");
            throw null;
        }
        this.f2032d = new ArrayList();
        p041l.s sVar = new p041l.s();
        int size = arrayList.size();
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            S s3 = (S) this.f2029a.get(i6);
            int i7 = s3.f1947c;
            int i8 = s3.f1948d;
            sVar.i(i7, new L(i6, i5, i8));
            i5 += i8;
        }
        this.f2033e = sVar;
        this.f2034f = p064q2.a.d(new A.z(8, this));
    }

    public final boolean a(int i4, int i5) {
        int i6;
        p041l.s sVar = this.f2033e;
        L l4 = (L) sVar.f(i4);
        if (l4 == null) {
            return false;
        }
        int i7 = l4.f1913b;
        int i8 = i5 - l4.f1914c;
        l4.f1914c = i5;
        if (i8 == 0) {
            return true;
        }
        Object[] objArr = sVar.f8780c;
        long[] jArr = sVar.f8778a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i9 = 0;
        while (true) {
            long j4 = jArr[i9];
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i10 = 8 - ((~(i9 - length)) >>> 31);
                for (int i11 = 0; i11 < i10; i11++) {
                    if ((255 & j4) < 128) {
                        L l5 = (L) objArr[(i9 << 3) + i11];
                        if (l5.f1913b >= i7 && !l5.equals(l4) && (i6 = l5.f1913b + i8) >= 0) {
                            l5.f1913b = i6;
                        }
                    }
                    j4 >>= 8;
                }
                if (i10 != 8) {
                    return true;
                }
            }
            if (i9 == length) {
                return true;
            }
            i9++;
        }
    }
}
