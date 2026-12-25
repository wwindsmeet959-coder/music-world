package p053o;

import p028h1.C0603m;

/* JADX INFO: loaded from: classes.dex */
public interface A extends InterfaceC0651l {
    @Override // p053o.InterfaceC0651l
    default p0 a(n0 n0Var) {
        return new C0603m(this);
    }

    float b(long j4, float f4, float f5, float f6);

    float c(long j4, float f4, float f5, float f6);

    long d(float f4, float f5, float f6);

    default float e(float f4, float f5, float f6) {
        return c(d(f4, f5, f6), f4, f5, f6);
    }
}
