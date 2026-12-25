package p041l;

import p067r2.k;

/* JADX INFO: renamed from: l.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0633h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[] f8751a;

    static {
        long[] jArr = G.f8722a;
        int iF = G.f(0);
        int iMax = iF > 0 ? Math.max(7, G.e(iF)) : 0;
        if (iMax != 0) {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            k.G(jArr);
        }
        int i4 = iMax >> 3;
        long j4 = 255 << ((iMax & 7) << 3);
        jArr[i4] = (jArr[i4] & (~j4)) | j4;
        float[] fArr = new float[iMax];
        f8751a = new float[0];
    }
}
