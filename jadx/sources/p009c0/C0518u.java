package p009c0;

import p012d0.c;
import p012d0.d;
import p012d0.g;
import p012d0.h;
import p012d0.j;
import p041l.s;
import p064q2.a;

/* JADX INFO: renamed from: c0.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0518u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f7293b = AbstractC0514p.d(4278190080L);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f7294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f7295d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f7296e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f7297f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long f7298g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f7299h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f7300i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7301a;

    static {
        AbstractC0514p.d(4282664004L);
        f7294c = AbstractC0514p.d(4287137928L);
        AbstractC0514p.d(4291611852L);
        f7295d = AbstractC0514p.d(4294967295L);
        f7296e = AbstractC0514p.d(4294901760L);
        AbstractC0514p.d(4278255360L);
        f7297f = AbstractC0514p.d(4278190335L);
        AbstractC0514p.d(4294967040L);
        AbstractC0514p.d(4278255615L);
        AbstractC0514p.d(4294902015L);
        f7298g = AbstractC0514p.c(0);
        f7299h = AbstractC0514p.b(0.0f, 0.0f, 0.0f, 0.0f, d.f7436s);
    }

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [E1.b.e(com.ar.music.app.data.Track, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, V1.j4, V1.S2, V.q, J.p, int):void, E1.b.g(com.ar.music.app.data.Track, java.lang.String, V.q, D2.a, J.p, int):void, E1.b.t(java.lang.String):long, F.u.e(long, long, float):void, I0.E.p(q2.i[], long, long, int):c0.C, S.h.invoke(java.lang.Object):java.lang.Object, a.a.I(V1.j4, V1.S2, J.p, int):void, a.a.p0(float):c0.C, android.support.v4.media.session.b.h(V1.j4, V1.S2, J.p, int):void, android.support.v4.media.session.b.l(V1.j4, V1.S2, J.p, int):void, c0.u.a(long):c0.u, m0.d.B(e0.d, V1.I, V1.N, V1.N, V1.M, float, float):void, m0.d.D(e0.d, V1.I, V1.N, V1.N, V1.M, float, float):void, m0.d.H(e0.d, V1.I, V1.N, V1.N, V1.M, float, float):void, m0.d.b(com.ar.music.app.data.Track, V1.j4, V1.S2, V.q, J.p, int):void, m0.d.e0(e0.d, float, float, float, long, float):void, m0.d.g(com.ar.music.app.data.Track, java.lang.String, boolean, V.q, float, J.p, int):void, m0.d.i(com.ar.music.app.data.Track, V1.j4, V1.S2, J.p, int):void, m0.d.j(V1.j4, V1.S2, J.p, int):void, m0.d.m(V1.j4, V1.S2, V.q, boolean, int, J.p, int, int):void, m0.d.s(V1.j4, V1.S2, V.q, boolean, J.p, int):void, m0.d.y(e0.d, V1.I, V1.N, V1.N, V1.M, float, float):void, p3.d.j(com.ar.music.app.data.UserProfile, V1.S2, float, V.q, boolean, long, J.p, int, int):void, p3.l.i(V1.j4, V1.S2, t.Z, J.p, int):void] */
    public /* synthetic */ C0518u(long j4) {
        this.f7301a = j4;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0002: CONSTRUCTOR (r1v0 long) A[MD:(long):void (m)] call: c0.u.<init>(long):void type: CONSTRUCTOR */
    public static final /* synthetic */ C0518u a(long j4) {
        return new C0518u(j4);
    }

    public static final long b(long j4, c cVar) {
        g gVarE;
        c cVarG = g(j4);
        int i4 = cVarG.f7417c;
        int i5 = cVar.f7417c;
        if ((i4 | i5) < 0) {
            gVarE = j.e(cVarG, cVar, 0);
        } else {
            s sVar = h.f7446a;
            int i6 = i4 | (i5 << 6);
            Object objF = sVar.f(i6);
            if (objF == null) {
                objF = j.e(cVarG, cVar, 0);
                sVar.i(i6, objF);
            }
            gVarE = (g) objF;
        }
        return gVarE.a(j4);
    }

    public static long c(float f4, long j4) {
        return AbstractC0514p.b(i(j4), h(j4), f(j4), f4, g(j4));
    }

    public static final boolean d(long j4, long j5) {
        return j4 == j5;
    }

    public static final float e(long j4) {
        float fG;
        float f4;
        if ((63 & j4) == 0) {
            fG = (float) a.g((j4 >>> 56) & 255);
            f4 = 255.0f;
        } else {
            fG = (float) a.g((j4 >>> 6) & 1023);
            f4 = 1023.0f;
        }
        return fG / f4;
    }

    public static final float f(long j4) {
        int i4;
        int i5;
        int i6;
        if ((63 & j4) == 0) {
            return ((float) a.g((j4 >>> 32) & 255)) / 255.0f;
        }
        short s3 = (short) ((j4 >>> 16) & 65535);
        int i7 = Short.MIN_VALUE & s3;
        int i8 = ((65535 & s3) >>> 10) & 31;
        int i9 = s3 & 1023;
        if (i8 != 0) {
            int i10 = i9 << 13;
            if (i8 == 31) {
                i4 = 255;
                if (i10 != 0) {
                    i10 |= 4194304;
                }
            } else {
                i4 = i8 + 112;
            }
            int i11 = i4;
            i5 = i10;
            i6 = i11;
        } else {
            if (i9 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i9 + 1056964608) - y.f7306a;
                return i7 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i6 = 0;
            i5 = 0;
        }
        return Float.intBitsToFloat((i6 << 23) | (i7 << 16) | i5);
    }

    public static final c g(long j4) {
        float[] fArr = d.f7418a;
        return d.f7438u[(int) (j4 & 63)];
    }

    public static final float h(long j4) {
        int i4;
        int i5;
        int i6;
        if ((63 & j4) == 0) {
            return ((float) a.g((j4 >>> 40) & 255)) / 255.0f;
        }
        short s3 = (short) ((j4 >>> 32) & 65535);
        int i7 = Short.MIN_VALUE & s3;
        int i8 = ((65535 & s3) >>> 10) & 31;
        int i9 = s3 & 1023;
        if (i8 != 0) {
            int i10 = i9 << 13;
            if (i8 == 31) {
                i4 = 255;
                if (i10 != 0) {
                    i10 |= 4194304;
                }
            } else {
                i4 = i8 + 112;
            }
            int i11 = i4;
            i5 = i10;
            i6 = i11;
        } else {
            if (i9 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i9 + 1056964608) - y.f7306a;
                return i7 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i6 = 0;
            i5 = 0;
        }
        return Float.intBitsToFloat((i6 << 23) | (i7 << 16) | i5);
    }

    public static final float i(long j4) {
        int i4;
        int i5;
        int i6;
        if ((63 & j4) == 0) {
            return ((float) a.g((j4 >>> 48) & 255)) / 255.0f;
        }
        short s3 = (short) ((j4 >>> 48) & 65535);
        int i7 = Short.MIN_VALUE & s3;
        int i8 = ((65535 & s3) >>> 10) & 31;
        int i9 = s3 & 1023;
        if (i8 != 0) {
            int i10 = i9 << 13;
            if (i8 == 31) {
                i4 = 255;
                if (i10 != 0) {
                    i10 |= 4194304;
                }
            } else {
                i4 = i8 + 112;
            }
            int i11 = i4;
            i5 = i10;
            i6 = i11;
        } else {
            if (i9 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i9 + 1056964608) - y.f7306a;
                return i7 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i6 = 0;
            i5 = 0;
        }
        return Float.intBitsToFloat((i6 << 23) | (i7 << 16) | i5);
    }

    public static String j(long j4) {
        StringBuilder sb = new StringBuilder("Color(");
        sb.append(i(j4));
        sb.append(", ");
        sb.append(h(j4));
        sb.append(", ");
        sb.append(f(j4));
        sb.append(", ");
        sb.append(e(j4));
        sb.append(", ");
        return B.j.m(sb, g(j4).f7415a, ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0518u) {
            return this.f7301a == ((C0518u) obj).f7301a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f7301a);
    }

    public final String toString() {
        return j(this.f7301a);
    }
}
