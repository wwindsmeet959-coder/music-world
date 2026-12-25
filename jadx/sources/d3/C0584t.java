package d3;

import java.util.Arrays;

/* JADX INFO: renamed from: d3.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0584t extends P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float[] f7664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7665b;

    @Override // d3.P
    public final Object a() {
        float[] fArrCopyOf = Arrays.copyOf(this.f7664a, this.f7665b);
        E2.l.d("copyOf(...)", fArrCopyOf);
        return fArrCopyOf;
    }

    @Override // d3.P
    public final void b(int i4) {
        float[] fArr = this.f7664a;
        if (fArr.length < i4) {
            int length = fArr.length * 2;
            if (i4 < length) {
                i4 = length;
            }
            float[] fArrCopyOf = Arrays.copyOf(fArr, i4);
            E2.l.d("copyOf(...)", fArrCopyOf);
            this.f7664a = fArrCopyOf;
        }
    }

    @Override // d3.P
    public final int d() {
        return this.f7665b;
    }
}
