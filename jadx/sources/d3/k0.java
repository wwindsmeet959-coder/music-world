package d3;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class k0 extends P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public short[] f7639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7640b;

    @Override // d3.P
    public final Object a() {
        short[] sArrCopyOf = Arrays.copyOf(this.f7639a, this.f7640b);
        E2.l.d("copyOf(...)", sArrCopyOf);
        return new p064q2.x(sArrCopyOf);
    }

    @Override // d3.P
    public final void b(int i4) {
        short[] sArr = this.f7639a;
        if (sArr.length < i4) {
            int length = sArr.length * 2;
            if (i4 < length) {
                i4 = length;
            }
            short[] sArrCopyOf = Arrays.copyOf(sArr, i4);
            E2.l.d("copyOf(...)", sArrCopyOf);
            this.f7639a = sArrCopyOf;
        }
    }

    @Override // d3.P
    public final int d() {
        return this.f7640b;
    }
}
