package p005b0;

import E1.b;
import G2.a;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7074a;

    public static final boolean a(long j4, long j5) {
        return j4 == j5;
    }

    public static final float b(long j4) {
        if (j4 != 9205357640488583168L) {
            return Float.intBitsToFloat((int) (j4 & 4294967295L));
        }
        a.L();
        throw null;
    }

    public static final float c(long j4) {
        if (j4 != 9205357640488583168L) {
            return Math.max(Float.intBitsToFloat((int) ((j4 >> 32) & 2147483647L)), Float.intBitsToFloat((int) (j4 & 2147483647L)));
        }
        a.L();
        throw null;
    }

    public static final float d(long j4) {
        if (j4 != 9205357640488583168L) {
            return Math.min(Float.intBitsToFloat((int) ((j4 >> 32) & 2147483647L)), Float.intBitsToFloat((int) (j4 & 2147483647L)));
        }
        a.L();
        throw null;
    }

    public static final float e(long j4) {
        if (j4 != 9205357640488583168L) {
            return Float.intBitsToFloat((int) (j4 >> 32));
        }
        a.L();
        throw null;
    }

    public static final boolean f(long j4) {
        if (j4 != 9205357640488583168L) {
            long j5 = j4 & (~((((-9223372034707292160L) & j4) >>> 31) * ((long) (-1))));
            return ((j5 & 4294967295L) & (j5 >>> 32)) == 0;
        }
        a.L();
        throw null;
    }

    public static String g(long j4) {
        if (j4 == 9205357640488583168L) {
            return "Size.Unspecified";
        }
        return "Size(" + b.e0(e(j4)) + ", " + b.e0(b(j4)) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f7074a == ((f) obj).f7074a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f7074a);
    }

    public final String toString() {
        return g(this.f7074a);
    }
}
