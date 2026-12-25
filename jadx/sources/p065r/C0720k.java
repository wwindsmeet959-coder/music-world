package p065r;

import B1.c;
import E2.l;
import P0.j;
import Q2.AbstractC0180y;
import Q2.EnumC0179x;
import V.p;
import p000a.a;
import p005b0.d;
import p005b0.f;
import p054o0.h;
import p069s0.r;
import p077u0.AbstractC0807f;
import p077u0.InterfaceC0813l;
import p077u0.InterfaceC0822v;
import p077u0.Z;

/* JADX INFO: renamed from: r.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0720k extends p implements InterfaceC0822v, InterfaceC0813l {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public T f10416q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C0744w0 f10417r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f10418s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public InterfaceC0706d f10419t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public r f10421v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public d f10422w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f10423x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f10425z;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final h f10420u = new h(1);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f10424y = 0;

    public C0720k(T t4, C0744w0 c0744w0, boolean z3, InterfaceC0706d interfaceC0706d) {
        this.f10416q = t4;
        this.f10417r = c0744w0;
        this.f10418s = z3;
        this.f10419t = interfaceC0706d;
    }

    public static final float I0(C0720k c0720k, InterfaceC0706d interfaceC0706d) {
        d dVar;
        float fA;
        int iCompare;
        if (j.a(c0720k.f10424y, 0L)) {
            return 0.0f;
        }
        L.d dVar2 = c0720k.f10420u.f9469a;
        int i4 = dVar2.f2478f;
        if (i4 > 0) {
            int i5 = i4 - 1;
            Object[] objArr = dVar2.f2476d;
            dVar = null;
            do {
                d dVar3 = (d) ((C0714h) objArr[i5]).f10396a.a();
                if (dVar3 != null) {
                    long jM = p3.d.m(dVar3.c(), dVar3.b());
                    long jR = p3.d.R(c0720k.f10424y);
                    int iOrdinal = c0720k.f10416q.ordinal();
                    if (iOrdinal == 0) {
                        iCompare = Float.compare(f.b(jM), f.b(jR));
                    } else {
                        if (iOrdinal != 1) {
                            throw new c();
                        }
                        iCompare = Float.compare(f.e(jM), f.e(jR));
                    }
                    if (iCompare > 0) {
                        if (dVar != null) {
                            break;
                        }
                        dVar = dVar3;
                        break;
                    }
                    dVar = dVar3;
                    i5--;
                } else {
                    i5--;
                }
            } while (i5 >= 0);
        } else {
            dVar = null;
        }
        if (dVar == null) {
            d dVarJ0 = c0720k.f10423x ? c0720k.J0() : null;
            if (dVarJ0 == null) {
                return 0.0f;
            }
            dVar = dVarJ0;
        }
        long jR2 = p3.d.R(c0720k.f10424y);
        int iOrdinal2 = c0720k.f10416q.ordinal();
        if (iOrdinal2 == 0) {
            float f4 = dVar.f7065d;
            float f5 = dVar.f7063b;
            fA = interfaceC0706d.a(f5, f4 - f5, f.b(jR2));
        } else {
            if (iOrdinal2 != 1) {
                throw new c();
            }
            float f6 = dVar.f7064c;
            float f7 = dVar.f7062a;
            fA = interfaceC0706d.a(f7, f6 - f7, f.e(jR2));
        }
        return fA;
    }

    public final d J0() {
        if (!this.f3701p) {
            return null;
        }
        Z zU = AbstractC0807f.u(this);
        r rVar = this.f10421v;
        if (rVar != null) {
            if (!rVar.U()) {
                rVar = null;
            }
            if (rVar != null) {
                return zU.u(rVar, false);
            }
        }
        return null;
    }

    public final boolean K0(d dVar, long j4) {
        long jM0 = M0(dVar, j4);
        return Math.abs(p005b0.c.d(jM0)) <= 0.5f && Math.abs(p005b0.c.e(jM0)) <= 0.5f;
    }

    public final void L0() {
        InterfaceC0706d interfaceC0706d = this.f10419t;
        if (interfaceC0706d == null) {
            interfaceC0706d = (InterfaceC0706d) AbstractC0807f.i(this, AbstractC0712g.f10391a);
        }
        if (this.f10425z) {
            throw new IllegalStateException("launchAnimation called when previous animation was running");
        }
        AbstractC0180y.q(w0(), null, EnumC0179x.f2999g, new C0718j(this, new Y0(interfaceC0706d.b()), interfaceC0706d, null), 1);
    }

    public final long M0(d dVar, long j4) {
        long jR = p3.d.R(j4);
        int iOrdinal = this.f10416q.ordinal();
        if (iOrdinal == 0) {
            InterfaceC0706d interfaceC0706d = this.f10419t;
            if (interfaceC0706d == null) {
                interfaceC0706d = (InterfaceC0706d) AbstractC0807f.i(this, AbstractC0712g.f10391a);
            }
            float f4 = dVar.f7065d;
            float f5 = dVar.f7063b;
            return a.P(0.0f, interfaceC0706d.a(f5, f4 - f5, f.b(jR)));
        }
        if (iOrdinal != 1) {
            throw new c();
        }
        InterfaceC0706d interfaceC0706d2 = this.f10419t;
        if (interfaceC0706d2 == null) {
            interfaceC0706d2 = (InterfaceC0706d) AbstractC0807f.i(this, AbstractC0712g.f10391a);
        }
        float f6 = dVar.f7064c;
        float f7 = dVar.f7062a;
        return a.P(interfaceC0706d2.a(f7, f6 - f7, f.e(jR)), 0.0f);
    }

    @Override // p077u0.InterfaceC0822v
    public final void v(long j4) {
        int iF;
        d dVarJ0;
        long j5 = this.f10424y;
        this.f10424y = j4;
        int iOrdinal = this.f10416q.ordinal();
        if (iOrdinal == 0) {
            iF = l.f((int) (j4 & 4294967295L), (int) (4294967295L & j5));
        } else {
            if (iOrdinal != 1) {
                throw new c();
            }
            iF = l.f((int) (j4 >> 32), (int) (j5 >> 32));
        }
        if (iF < 0 && (dVarJ0 = J0()) != null) {
            d dVar = this.f10422w;
            if (dVar == null) {
                dVar = dVarJ0;
            }
            if (!this.f10425z && !this.f10423x && K0(dVar, j5) && !K0(dVarJ0, j4)) {
                this.f10423x = true;
                L0();
            }
            this.f10422w = dVarJ0;
        }
    }

    @Override // V.p
    public final boolean x0() {
        return false;
    }
}
