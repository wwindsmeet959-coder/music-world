package d3;

import java.util.Arrays;

/* JADX INFO: renamed from: d3.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0590z extends P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f7671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7672b;

    @Override // d3.P
    public final Object a() {
        int[] iArrCopyOf = Arrays.copyOf(this.f7671a, this.f7672b);
        E2.l.d("copyOf(...)", iArrCopyOf);
        return iArrCopyOf;
    }

    @Override // d3.P
    public final void b(int i4) {
        int[] iArr = this.f7671a;
        if (iArr.length < i4) {
            int length = iArr.length * 2;
            if (i4 < length) {
                i4 = length;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i4);
            E2.l.d("copyOf(...)", iArrCopyOf);
            this.f7671a = iArrCopyOf;
        }
    }

    @Override // d3.P
    public final int d() {
        return this.f7672b;
    }
}
