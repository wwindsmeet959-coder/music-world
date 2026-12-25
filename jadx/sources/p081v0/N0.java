package p081v0;

import G2.a;

/* JADX INFO: loaded from: classes.dex */
public interface N0 {
    default float a() {
        return Float.MAX_VALUE;
    }

    long b();

    long c();

    float d();

    default float e() {
        return 2.0f;
    }

    default float f() {
        return 16.0f;
    }

    default long g() {
        float f4 = 48;
        return a.a(f4, f4);
    }
}
