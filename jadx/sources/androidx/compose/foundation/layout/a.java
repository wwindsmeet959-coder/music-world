package androidx.compose.foundation.layout;

import V.q;
import p072t.Z;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final FillElement f5762a = new FillElement(2, 1.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final FillElement f5763b = new FillElement(1, 1.0f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final FillElement f5764c = new FillElement(3, 1.0f);

    public static final Z a(float f4) {
        return new Z(f4, f4, f4, f4);
    }

    public static final Z b(float f4, float f5) {
        return new Z(f4, f5, f4, f5);
    }

    public static Z c(float f4, float f5, float f6, int i4) {
        float f7 = 0;
        if ((i4 & 2) != 0) {
            f4 = 0;
        }
        if ((i4 & 4) != 0) {
            f5 = 0;
        }
        if ((i4 & 8) != 0) {
            f6 = 0;
        }
        return new Z(f7, f4, f5, f6);
    }

    public static q d(q qVar) {
        return qVar.c(new AspectRatioElement(false));
    }

    public static q e(float f4) {
        return new UnspecifiedConstraintsElement(f4, Float.NaN);
    }

    public static final q f(q qVar, float f4) {
        return qVar.c(f4 == 1.0f ? f5763b : new FillElement(1, f4));
    }

    public static q g(q qVar) {
        return qVar.c(f5764c);
    }

    public static final q h(q qVar, float f4) {
        return qVar.c(f4 == 1.0f ? f5762a : new FillElement(2, f4));
    }

    public static final q j(q qVar, float f4) {
        return qVar.c(new SizeElement(0.0f, f4, 0.0f, f4, 5));
    }

    public static final q k(float f4, float f5) {
        return new SizeElement(0.0f, f4, 0.0f, f5, 5);
    }

    public static final q l(q qVar, float f4, float f5) {
        return qVar.c(new OffsetElement(f4, f5));
    }

    public static final q m(q qVar, Z z3) {
        return qVar.c(new PaddingValuesElement(z3));
    }

    public static final q n(q qVar, float f4) {
        return qVar.c(new PaddingElement(f4, f4, f4, f4));
    }

    public static final q o(q qVar, float f4, float f5) {
        return qVar.c(new PaddingElement(f4, f5, f4, f5));
    }

    public static q p(q qVar, float f4, float f5, int i4) {
        if ((i4 & 1) != 0) {
            f4 = 0;
        }
        if ((i4 & 2) != 0) {
            f5 = 0;
        }
        return o(qVar, f4, f5);
    }

    public static final q q(q qVar, float f4, float f5, float f6, float f7) {
        return qVar.c(new PaddingElement(f4, f5, f6, f7));
    }

    public static q r(q qVar, float f4, float f5, float f6, float f7, int i4) {
        if ((i4 & 1) != 0) {
            f4 = 0;
        }
        if ((i4 & 2) != 0) {
            f5 = 0;
        }
        if ((i4 & 4) != 0) {
            f6 = 0;
        }
        if ((i4 & 8) != 0) {
            f7 = 0;
        }
        return q(qVar, f4, f5, f6, f7);
    }

    public static q s(q qVar, float f4, float f5, float f6, float f7, int i4) {
        return qVar.c(new SizeElement(f4, (i4 & 2) != 0 ? Float.NaN : f5, (i4 & 4) != 0 ? Float.NaN : f6, (i4 & 8) != 0 ? Float.NaN : f7, false));
    }

    public static final q t(q qVar, float f4) {
        return qVar.c(new SizeElement(f4, f4, f4, f4, true));
    }

    public static final q u(q qVar, float f4, float f5) {
        return qVar.c(new SizeElement(f4, f5, f4, f5, true));
    }

    public static final q v(q qVar, float f4, float f5, float f6, float f7) {
        return qVar.c(new SizeElement(f4, f5, f6, f7, true));
    }

    public static final q w(q qVar) {
        return qVar.c(new IntrinsicWidthElement());
    }

    public static final q x(q qVar, float f4) {
        return qVar.c(new SizeElement(f4, 0.0f, f4, 0.0f, 10));
    }

    public static q y(q qVar, float f4) {
        return qVar.c(new SizeElement(Float.NaN, 0.0f, f4, 0.0f, 10));
    }
}
