package d3;

import java.util.Arrays;

/* JADX INFO: renamed from: d3.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0569d extends P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean[] f7615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7616b;

    @Override // d3.P
    public final Object a() {
        boolean[] zArrCopyOf = Arrays.copyOf(this.f7615a, this.f7616b);
        E2.l.d("copyOf(...)", zArrCopyOf);
        return zArrCopyOf;
    }

    @Override // d3.P
    public final void b(int i4) {
        boolean[] zArr = this.f7615a;
        if (zArr.length < i4) {
            int length = zArr.length * 2;
            if (i4 < length) {
                i4 = length;
            }
            boolean[] zArrCopyOf = Arrays.copyOf(zArr, i4);
            E2.l.d("copyOf(...)", zArrCopyOf);
            this.f7615a = zArrCopyOf;
        }
    }

    @Override // d3.P
    public final int d() {
        return this.f7616b;
    }
}
