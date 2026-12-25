package p069s0;

import C.C0017a;
import C.Q;
import D2.e;
import E2.l;
import J.C0103d;
import J.C0119l;
import J.C0123n;
import J.C0127p;
import J.C0133s0;
import J.InterfaceC0124n0;
import V.a;
import V.q;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import p005b0.c;
import p005b0.d;
import p005b0.f;
import p013d1.r;
import p057p.K;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.D;
import p077u0.InterfaceC0812k;
import p077u0.O;
import p077u0.Z;

/* JADX INFO: loaded from: classes.dex */
public abstract class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final L f10637a = new L(4);

    public static final long a(float f4, float f5) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f5)) & 4294967295L) | (Float.floatToRawIntBits(f4) << 32);
        int i4 = V.f10636b;
        return jFloatToRawIntBits;
    }

    public static final void b(q qVar, e eVar, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(-1298353104);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.g(qVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.i(eVar) ? 32 : 16;
        }
        if ((i5 & 19) == 18 && c0127p.C()) {
            c0127p.Q();
        } else {
            Object objL = c0127p.L();
            if (objL == C0119l.f2024a) {
                objL = new Z(L.f10617e);
                c0127p.f0(objL);
            }
            c((Z) objL, qVar, eVar, c0127p, (i5 << 3) & AnalyticsListener.EVENT_AUDIO_DECODER_INITIALIZED);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new Q(i4, 8, qVar, eVar);
        }
    }

    public static final void c(Z z3, q qVar, e eVar, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(-511989831);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(z3) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.g(qVar) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.i(eVar) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && c0127p.C()) {
            c0127p.Q();
        } else {
            int i6 = c0127p.f2059P;
            C0123n c0123nQ = C0103d.Q(c0127p);
            q qVarD = a.d(c0127p, qVar);
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            C0810i c0810i = C0810i.f11344h;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(z3.f10642c, c0127p, z3);
            C0103d.V(z3.f10643d, c0127p, c0123nQ);
            C0103d.V(z3.f10644e, c0127p, eVar);
            InterfaceC0812k.f11355c.getClass();
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
            C0103d.V(C0811j.f11349d, c0127p, qVarD);
            C0809h c0809h = C0811j.f11352g;
            if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i6))) {
                p046m0.a.h(i6, c0127p, i6, c0809h);
            }
            c0127p.q(true);
            if (c0127p.C()) {
                c0127p.V(-26502501);
                c0127p.q(false);
            } else {
                c0127p.V(-26580342);
                boolean zI = c0127p.i(z3);
                Object objL = c0127p.L();
                if (zI || objL == C0119l.f2024a) {
                    objL = new K(2, z3);
                    c0127p.f0(objL);
                }
                C0103d.j((D2.a) objL, c0127p);
                c0127p.q(false);
            }
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0017a(z3, qVar, eVar, i4, 4);
        }
    }

    public static final d d(r rVar) {
        r rVarK = rVar.k();
        return rVarK != null ? rVarK.u(rVar, true) : new d(0.0f, 0.0f, (int) (rVar.Y() >> 32), (int) (rVar.Y() & 4294967295L));
    }

    public static final d e(r rVar) {
        r rVarG = g(rVar);
        float fY = (int) (rVarG.Y() >> 32);
        float fY2 = (int) (rVarG.Y() & 4294967295L);
        d dVarU = g(rVar).u(rVar, true);
        float f4 = dVarU.f7062a;
        if (f4 < 0.0f) {
            f4 = 0.0f;
        }
        if (f4 > fY) {
            f4 = fY;
        }
        float f5 = dVarU.f7063b;
        if (f5 < 0.0f) {
            f5 = 0.0f;
        }
        if (f5 > fY2) {
            f5 = fY2;
        }
        float f6 = dVarU.f7064c;
        if (f6 < 0.0f) {
            f6 = 0.0f;
        }
        if (f6 <= fY) {
            fY = f6;
        }
        float f7 = dVarU.f7065d;
        float f8 = f7 >= 0.0f ? f7 : 0.0f;
        if (f8 <= fY2) {
            fY2 = f8;
        }
        if (f4 == fY || f5 == fY2) {
            return d.f7061e;
        }
        long jI = rVarG.i(p000a.a.P(f4, f5));
        long jI2 = rVarG.i(p000a.a.P(fY, f5));
        long jI3 = rVarG.i(p000a.a.P(fY, fY2));
        long jI4 = rVarG.i(p000a.a.P(f4, fY2));
        float fD = c.d(jI);
        float fD2 = c.d(jI2);
        float fD3 = c.d(jI4);
        float fD4 = c.d(jI3);
        float fMin = Math.min(fD, Math.min(fD2, Math.min(fD3, fD4)));
        float fMax = Math.max(fD, Math.max(fD2, Math.max(fD3, fD4)));
        float fE = c.e(jI);
        float fE2 = c.e(jI2);
        float fE3 = c.e(jI4);
        float fE4 = c.e(jI3);
        return new d(fMin, Math.min(fE, Math.min(fE2, Math.min(fE3, fE4))), fMax, Math.max(fE, Math.max(fE2, Math.max(fE3, fE4))));
    }

    public static final boolean f(int i4, int i5) {
        return i4 == i5;
    }

    public static final r g(r rVar) {
        r rVar2;
        r rVarK = rVar.k();
        while (true) {
            r rVar3 = rVarK;
            rVar2 = rVar;
            rVar = rVar3;
            if (rVar == null) {
                break;
            }
            rVarK = rVar.k();
        }
        Z z3 = rVar2 instanceof Z ? (Z) rVar2 : null;
        if (z3 == null) {
            return rVar2;
        }
        Z z4 = z3.f11292q;
        while (true) {
            Z z5 = z4;
            Z z6 = z3;
            z3 = z5;
            if (z3 == null) {
                return z6;
            }
            z4 = z3.f11292q;
        }
    }

    public static final O h(O o4) {
        D d4 = o4.f11239o.f11290o;
        while (true) {
            D dS = d4.s();
            D d5 = null;
            if ((dS != null ? dS.f11129f : null) == null) {
                O oT0 = ((Z) d4.f11148y.f2108d).T0();
                l.b(oT0);
                return oT0;
            }
            D dS2 = d4.s();
            if (dS2 != null) {
                d5 = dS2.f11129f;
            }
            l.b(d5);
            D dS3 = d4.s();
            l.b(dS3);
            d4 = dS3.f11129f;
            l.b(d4);
        }
    }

    public static final long i(long j4, long j5) {
        float fE = f.e(j4);
        long j6 = V.f10635a;
        if (j5 == j6) {
            r.r("ScaleFactor is unspecified");
            throw null;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j5 >> 32)) * fE;
        float fB = f.b(j4);
        if (j5 != j6) {
            return p3.d.m(fIntBitsToFloat, Float.intBitsToFloat((int) (j5 & 4294967295L)) * fB);
        }
        r.r("ScaleFactor is unspecified");
        throw null;
    }
}
