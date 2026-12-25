package d3;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f7611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7612b;

    @Override // d3.P
    public final Object a() {
        byte[] bArrCopyOf = Arrays.copyOf(this.f7611a, this.f7612b);
        E2.l.d("copyOf(...)", bArrCopyOf);
        return new p064q2.q(bArrCopyOf);
    }

    @Override // d3.P
    public final void b(int i4) {
        byte[] bArr = this.f7611a;
        if (bArr.length < i4) {
            int length = bArr.length * 2;
            if (i4 < length) {
                i4 = length;
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i4);
            E2.l.d("copyOf(...)", bArrCopyOf);
            this.f7611a = bArrCopyOf;
        }
    }

    @Override // d3.P
    public final int d() {
        return this.f7612b;
    }
}
