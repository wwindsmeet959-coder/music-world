package n3;

import E2.l;
import E2.z;
import N2.o;
import androidx.media3.session.legacy.PlaybackStateCompat;
import h3.m;
import java.io.EOFException;
import p054o0.s;
import p065r.T;
import u3.D;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f9137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f9138b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public a(D d4) {
        l.e("source", d4);
        this.f9138b = d4;
        this.f9137a = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
    }

    public p005b0.c a(s sVar, float f4) {
        float fAbs;
        long jP;
        long jH = p005b0.c.h(this.f9137a, p005b0.c.g(sVar.f9490c, sVar.f9494g));
        this.f9137a = jH;
        T t4 = T.f10319e;
        T t5 = (T) this.f9138b;
        if (t5 == null) {
            fAbs = p005b0.c.c(jH);
        } else {
            fAbs = Math.abs(t5 == t4 ? p005b0.c.d(jH) : p005b0.c.e(jH));
        }
        if (fAbs < f4) {
            return null;
        }
        if (t5 == null) {
            long j4 = this.f9137a;
            float fC = p005b0.c.c(j4);
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j4 >> 32)) / fC;
            jP = p005b0.c.g(this.f9137a, p005b0.c.i(f4, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j4 & 4294967295L)) / fC)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32)));
        } else {
            long j5 = this.f9137a;
            float fD = t5 == t4 ? p005b0.c.d(j5) : p005b0.c.e(j5);
            long j6 = this.f9137a;
            float fSignum = fD - (Math.signum(t5 == t4 ? p005b0.c.d(j6) : p005b0.c.e(j6)) * f4);
            long j7 = this.f9137a;
            float fE = t5 == t4 ? p005b0.c.e(j7) : p005b0.c.d(j7);
            jP = t5 == t4 ? p000a.a.P(fSignum, fE) : p000a.a.P(fE, fSignum);
        }
        return new p005b0.c(jP);
    }

    public m b() throws EOFException {
        z zVar = new z(2, false);
        while (true) {
            String strB = ((D) this.f9138b).B(this.f9137a);
            this.f9137a -= (long) strB.length();
            if (strB.length() == 0) {
                return zVar.e();
            }
            int iD0 = o.D0(strB, ':', 1, false, 4);
            if (iD0 != -1) {
                String strSubstring = strB.substring(0, iD0);
                l.d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
                String strSubstring2 = strB.substring(iD0 + 1);
                l.d("this as java.lang.String).substring(startIndex)", strSubstring2);
                zVar.a(strSubstring, strSubstring2);
            } else if (strB.charAt(0) == ':') {
                String strSubstring3 = strB.substring(1);
                l.d("this as java.lang.String).substring(startIndex)", strSubstring3);
                zVar.a("", strSubstring3);
            } else {
                zVar.a("", strB);
            }
        }
    }

    public a(T t4) {
        this.f9138b = t4;
        this.f9137a = 0L;
    }
}
