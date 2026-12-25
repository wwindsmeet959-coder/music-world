package d3;

import java.util.Arrays;

/* JADX INFO: renamed from: d3.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0576k extends P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public char[] f7637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7638b;

    @Override // d3.P
    public final Object a() {
        char[] cArrCopyOf = Arrays.copyOf(this.f7637a, this.f7638b);
        E2.l.d("copyOf(...)", cArrCopyOf);
        return cArrCopyOf;
    }

    @Override // d3.P
    public final void b(int i4) {
        char[] cArr = this.f7637a;
        if (cArr.length < i4) {
            int length = cArr.length * 2;
            if (i4 < length) {
                i4 = length;
            }
            char[] cArrCopyOf = Arrays.copyOf(cArr, i4);
            E2.l.d("copyOf(...)", cArrCopyOf);
            this.f7637a = cArrCopyOf;
        }
    }

    @Override // d3.P
    public final int d() {
        return this.f7638b;
    }
}
