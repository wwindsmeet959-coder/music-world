package P0;

import androidx.media3.common.util.Log;

/* JADX INFO: loaded from: classes.dex */
public interface b {
    default long A(float f4) {
        float[] fArr = Q0.b.f2891a;
        if (!(p() >= 1.03f)) {
            return p3.l.W(f4 / p(), 4294967296L);
        }
        Q0.a aVarA = Q0.b.a(p());
        return p3.l.W(aVarA != null ? aVarA.a(f4) : f4 / p(), 4294967296L);
    }

    default long D(long j4) {
        if (j4 != 9205357640488583168L) {
            return G2.a.a(s0(p005b0.f.e(j4)), s0(p005b0.f.b(j4)));
        }
        return 9205357640488583168L;
    }

    default float E(float f4) {
        return a() * f4;
    }

    default float L(long j4) {
        if (!n.a(m.b(j4), 4294967296L)) {
            throw new IllegalStateException("Only Sp can convert to Px");
        }
        float[] fArr = Q0.b.f2891a;
        if (p() < 1.03f) {
            return p() * m.c(j4);
        }
        Q0.a aVarA = Q0.b.a(p());
        float fC = m.c(j4);
        return aVarA == null ? p() * fC : aVarA.b(fC);
    }

    default int S(float f4) {
        float fE = E(f4);
        return Float.isInfinite(fE) ? Log.LOG_LEVEL_OFF : Math.round(fE);
    }

    default long Z(long j4) {
        if (j4 != 9205357640488583168L) {
            return p3.d.m(E(Float.intBitsToFloat((int) (j4 >> 32))), E(Float.intBitsToFloat((int) (j4 & 4294967295L))));
        }
        return 9205357640488583168L;
    }

    float a();

    default float c0(long j4) {
        if (n.a(m.b(j4), 4294967296L)) {
            return E(L(j4));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    default long l0(float f4) {
        return A(s0(f4));
    }

    float p();

    default float r0(int i4) {
        return i4 / a();
    }

    default float s0(float f4) {
        return f4 / a();
    }
}
