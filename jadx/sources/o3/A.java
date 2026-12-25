package o3;

/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f9587b = new int[10];

    public final int a() {
        if ((this.f9586a & 128) != 0) {
            return this.f9587b[7];
        }
        return 65535;
    }

    public final void b(A a3) {
        E2.l.e("other", a3);
        for (int i4 = 0; i4 < 10; i4++) {
            if (((1 << i4) & a3.f9586a) != 0) {
                c(i4, a3.f9587b[i4]);
            }
        }
    }

    public final void c(int i4, int i5) {
        if (i4 >= 0) {
            int[] iArr = this.f9587b;
            if (i4 >= iArr.length) {
                return;
            }
            this.f9586a = (1 << i4) | this.f9586a;
            iArr[i4] = i5;
        }
    }
}
