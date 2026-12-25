package d3;

import java.util.Arrays;

/* JADX INFO: renamed from: d3.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0580o extends P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double[] f7650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7651b;

    @Override // d3.P
    public final Object a() {
        double[] dArrCopyOf = Arrays.copyOf(this.f7650a, this.f7651b);
        E2.l.d("copyOf(...)", dArrCopyOf);
        return dArrCopyOf;
    }

    @Override // d3.P
    public final void b(int i4) {
        double[] dArr = this.f7650a;
        if (dArr.length < i4) {
            int length = dArr.length * 2;
            if (i4 < length) {
                i4 = length;
            }
            double[] dArrCopyOf = Arrays.copyOf(dArr, i4);
            E2.l.d("copyOf(...)", dArrCopyOf);
            this.f7650a = dArrCopyOf;
        }
    }

    @Override // d3.P
    public final int d() {
        return this.f7651b;
    }
}
