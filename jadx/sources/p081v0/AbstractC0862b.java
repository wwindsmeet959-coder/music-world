package p081v0;

import E2.l;

/* JADX INFO: renamed from: v0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0862b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f11864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f11865b = new int[2];

    public abstract int[] a(int i4);

    public final int[] b(int i4, int i5) {
        if (i4 < 0 || i5 < 0 || i4 == i5) {
            return null;
        }
        int[] iArr = this.f11865b;
        iArr[0] = i4;
        iArr[1] = i5;
        return iArr;
    }

    public final String c() {
        String str = this.f11864a;
        if (str != null) {
            return str;
        }
        l.i("text");
        throw null;
    }

    public abstract int[] d(int i4);
}
