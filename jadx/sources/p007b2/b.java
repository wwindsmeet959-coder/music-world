package p007b2;

import java.math.RoundingMode;
import p3.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f7079a = 0;

    static {
        Math.log(2.0d);
    }

    public static boolean a(double d4) {
        return l.S(d4) && (d4 == 0.0d || 52 - Long.numberOfTrailingZeros(l.J(d4)) <= Math.getExponent(d4));
    }

    public static boolean b(double d4) {
        if (d4 <= 0.0d || !l.S(d4)) {
            return false;
        }
        long J3 = l.J(d4);
        return (J3 & (J3 - 1)) == 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:28:0x006e  */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    public static int c(double d4, RoundingMode roundingMode) {
        boolean zB;
        boolean z3 = false;
        android.support.v4.media.session.b.v("x must be positive and finite", d4 > 0.0d && l.S(d4));
        int exponent = Math.getExponent(d4);
        if (Math.getExponent(d4) < -1022) {
            return c(d4 * 4.503599627370496E15d, roundingMode) - 52;
        }
        switch (a.f7078a[roundingMode.ordinal()]) {
            case 1:
                if (!b(d4)) {
                    throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                }
                if (z3) {
                    return exponent + 1;
                }
                return exponent;
            case 2:
                if (z3) {
                    return exponent + 1;
                }
                return exponent;
            case 3:
                z3 = !b(d4);
                if (z3) {
                    return exponent + 1;
                }
                return exponent;
            case 4:
                z3 = exponent < 0;
                zB = b(d4);
                z3 &= !zB;
                if (z3) {
                    return exponent + 1;
                }
                return exponent;
            case 5:
                z3 = exponent >= 0;
                zB = b(d4);
                z3 &= !zB;
                if (z3) {
                    return exponent + 1;
                }
                return exponent;
            case 6:
            case 7:
            case 8:
                double dLongBitsToDouble = Double.longBitsToDouble((Double.doubleToRawLongBits(d4) & 4503599627370495L) | 4607182418800017408L);
                if (dLongBitsToDouble * dLongBitsToDouble > 2.0d) {
                    z3 = true;
                }
                if (z3) {
                    return exponent + 1;
                }
                return exponent;
            default:
                throw new AssertionError();
        }
    }
}
