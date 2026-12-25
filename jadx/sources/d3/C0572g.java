package d3;

import java.util.Arrays;

/* JADX INFO: renamed from: d3.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0572g extends P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f7625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7626b;

    @Override // d3.P
    public final Object a() {
        byte[] bArrCopyOf = Arrays.copyOf(this.f7625a, this.f7626b);
        E2.l.d("copyOf(...)", bArrCopyOf);
        return bArrCopyOf;
    }

    @Override // d3.P
    public final void b(int i4) {
        byte[] bArr = this.f7625a;
        if (bArr.length < i4) {
            int length = bArr.length * 2;
            if (i4 < length) {
                i4 = length;
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i4);
            E2.l.d("copyOf(...)", bArrCopyOf);
            this.f7625a = bArrCopyOf;
        }
    }

    @Override // d3.P
    public final int d() {
        return this.f7626b;
    }
}
