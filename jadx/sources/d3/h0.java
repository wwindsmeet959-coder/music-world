package d3;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f7630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7631b;

    @Override // d3.P
    public final Object a() {
        long[] jArrCopyOf = Arrays.copyOf(this.f7630a, this.f7631b);
        E2.l.d("copyOf(...)", jArrCopyOf);
        return new p064q2.u(jArrCopyOf);
    }

    @Override // d3.P
    public final void b(int i4) {
        long[] jArr = this.f7630a;
        if (jArr.length < i4) {
            int length = jArr.length * 2;
            if (i4 < length) {
                i4 = length;
            }
            long[] jArrCopyOf = Arrays.copyOf(jArr, i4);
            E2.l.d("copyOf(...)", jArrCopyOf);
            this.f7630a = jArrCopyOf;
        }
    }

    @Override // d3.P
    public final int d() {
        return this.f7631b;
    }
}
