package P0;

import androidx.media3.common.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2755a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [v0.t.onMeasure(int, int):void] */
    public /* synthetic */ a(long j4) {
        this.f2755a = j4;
    }

    public static long a(long j4, int i4, int i5, int i6, int i7, int i8) {
        if ((i8 & 1) != 0) {
            i4 = j(j4);
        }
        if ((i8 & 2) != 0) {
            i5 = h(j4);
        }
        if ((i8 & 4) != 0) {
            i6 = i(j4);
        }
        if ((i8 & 8) != 0) {
            i7 = g(j4);
        }
        if (!(i6 >= 0 && i4 >= 0)) {
            p000a.a.B0("minHeight(" + i6 + ") and minWidth(" + i4 + ") must be >= 0");
            throw null;
        }
        if (!(i5 >= i4)) {
            p000a.a.B0("maxWidth(" + i5 + ") must be >= minWidth(" + i4 + ')');
            throw null;
        }
        if (i7 >= i6) {
            return p3.l.B(i4, i5, i6, i7);
        }
        p000a.a.B0("maxHeight(" + i7 + ") must be >= minHeight(" + i6 + ')');
        throw null;
    }

    public static final boolean b(long j4, long j5) {
        return j4 == j5;
    }

    public static final boolean c(long j4) {
        int i4 = (int) (3 & j4);
        int i5 = (((i4 & 2) >> 1) * 3) + ((i4 & 1) << 1);
        return (((int) (j4 >> (i5 + 46))) & ((1 << (18 - i5)) - 1)) != 0;
    }

    public static final boolean d(long j4) {
        int i4 = (int) (3 & j4);
        return (((int) (j4 >> 33)) & ((1 << (((((i4 & 2) >> 1) * 3) + ((i4 & 1) << 1)) + 13)) - 1)) != 0;
    }

    public static final boolean e(long j4) {
        int i4 = (int) (3 & j4);
        int i5 = (((i4 & 2) >> 1) * 3) + ((i4 & 1) << 1);
        int i6 = (1 << (18 - i5)) - 1;
        int i7 = ((int) (j4 >> (i5 + 15))) & i6;
        int i8 = ((int) (j4 >> (i5 + 46))) & i6;
        return i7 == (i8 == 0 ? Log.LOG_LEVEL_OFF : i8 - 1);
    }

    public static final boolean f(long j4) {
        int i4 = (int) (3 & j4);
        int i5 = (1 << (((((i4 & 2) >> 1) * 3) + ((i4 & 1) << 1)) + 13)) - 1;
        int i6 = ((int) (j4 >> 2)) & i5;
        int i7 = ((int) (j4 >> 33)) & i5;
        return i6 == (i7 == 0 ? Log.LOG_LEVEL_OFF : i7 - 1);
    }

    public static final int g(long j4) {
        int i4 = (int) (3 & j4);
        int i5 = (((i4 & 2) >> 1) * 3) + ((i4 & 1) << 1);
        int i6 = ((int) (j4 >> (i5 + 46))) & ((1 << (18 - i5)) - 1);
        return i6 == 0 ? Log.LOG_LEVEL_OFF : i6 - 1;
    }

    public static final int h(long j4) {
        int i4 = (int) (3 & j4);
        int i5 = ((int) (j4 >> 33)) & ((1 << (((((i4 & 2) >> 1) * 3) + ((i4 & 1) << 1)) + 13)) - 1);
        return i5 == 0 ? Log.LOG_LEVEL_OFF : i5 - 1;
    }

    public static final int i(long j4) {
        int i4 = (int) (3 & j4);
        int i5 = (((i4 & 2) >> 1) * 3) + ((i4 & 1) << 1);
        return ((int) (j4 >> (i5 + 15))) & ((1 << (18 - i5)) - 1);
    }

    public static final int j(long j4) {
        int i4 = (int) (3 & j4);
        return ((int) (j4 >> 2)) & ((1 << (((((i4 & 2) >> 1) * 3) + ((i4 & 1) << 1)) + 13)) - 1);
    }

    public static final boolean k(long j4) {
        int i4 = (int) (3 & j4);
        int i5 = (((i4 & 2) >> 1) * 3) + ((i4 & 1) << 1);
        return (((int) (j4 >> 33)) & ((1 << (i5 + 13)) - 1)) - 1 == 0 || (((int) (j4 >> (i5 + 46))) & ((1 << (18 - i5)) - 1)) - 1 == 0;
    }

    public static String l(long j4) {
        int iH = h(j4);
        String strValueOf = iH == Integer.MAX_VALUE ? "Infinity" : String.valueOf(iH);
        int iG = g(j4);
        String strValueOf2 = iG != Integer.MAX_VALUE ? String.valueOf(iG) : "Infinity";
        StringBuilder sb = new StringBuilder("Constraints(minWidth = ");
        sb.append(j(j4));
        sb.append(", maxWidth = ");
        sb.append(strValueOf);
        sb.append(", minHeight = ");
        sb.append(i(j4));
        sb.append(", maxHeight = ");
        return B.j.m(sb, strValueOf2, ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f2755a == ((a) obj).f2755a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f2755a);
    }

    public final String toString() {
        return l(this.f2755a);
    }
}
