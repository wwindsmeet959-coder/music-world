package d3;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f7620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7621b;

    @Override // d3.P
    public final Object a() {
        int[] iArrCopyOf = Arrays.copyOf(this.f7620a, this.f7621b);
        E2.l.d("copyOf(...)", iArrCopyOf);
        return new p064q2.s(iArrCopyOf);
    }

    @Override // d3.P
    public final void b(int i4) {
        int[] iArr = this.f7620a;
        if (iArr.length < i4) {
            int length = iArr.length * 2;
            if (i4 < length) {
                i4 = length;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i4);
            E2.l.d("copyOf(...)", iArrCopyOf);
            this.f7620a = iArrCopyOf;
        }
    }

    @Override // d3.P
    public final int d() {
        return this.f7621b;
    }
}
