package S2;

import E2.x;
import Q2.u0;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class p extends e {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final a f3231o;

    public p(int i4, a aVar, D2.c cVar) {
        super(i4, cVar);
        this.f3231o = aVar;
        if (aVar != a.f3183d) {
            if (i4 < 1) {
                throw new IllegalArgumentException(B.j.j("Buffered channel capacity must be at least 1, but ", " was specified", i4).toString());
            }
        } else {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + x.a(e.class).b() + " instead").toString());
        }
    }

    public final Object G(Object obj, boolean z3) {
        m mVar;
        D2.c cVar;
        B1.c cVarB;
        a aVar = a.f3185f;
        y yVar = y.f10150a;
        if (this.f3231o == aVar) {
            Object objL = super.l(obj);
            if (!(objL instanceof k) || (objL instanceof j)) {
                return objL;
            }
            if (!z3 || (cVar = this.f3203e) == null || (cVarB = V2.a.b(cVar, obj, null)) == null) {
                return yVar;
            }
            throw cVarB;
        }
        p047m1.l lVar = g.f3208d;
        m mVar2 = (m) e.f3197j.get(this);
        while (true) {
            long andIncrement = e.f3193f.getAndIncrement(this);
            long j4 = andIncrement & 1152921504606846975L;
            boolean zV = v(andIncrement, false);
            int i4 = g.f3206b;
            long j5 = i4;
            long j6 = j4 / j5;
            int i5 = (int) (j4 % j5);
            if (mVar2.f5131c != j6) {
                m mVarC = e.c(this, j6, mVar2);
                if (mVarC != null) {
                    mVar = mVarC;
                } else if (zV) {
                    return new j(s());
                }
            } else {
                mVar = mVar2;
            }
            int iE = e.e(this, mVar, i5, obj, j4, lVar, zV);
            if (iE == 0) {
                mVar.a();
                return yVar;
            }
            if (iE == 1) {
                return yVar;
            }
            if (iE == 2) {
                if (zV) {
                    mVar.h();
                    return new j(s());
                }
                u0 u0Var = lVar instanceof u0 ? (u0) lVar : null;
                if (u0Var != null) {
                    u0Var.a(mVar, i5 + i4);
                }
                n((mVar.f5131c * j5) + ((long) i5));
                return yVar;
            }
            if (iE == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iE == 4) {
                if (j4 < e.f3194g.get(this)) {
                    mVar.a();
                }
                return new j(s());
            }
            if (iE == 5) {
                mVar.a();
            }
            mVar2 = mVar;
        }
    }

    @Override // S2.e, S2.t
    public final Object l(Object obj) {
        return G(obj, false);
    }

    @Override // S2.e, S2.t
    public final Object m(Object obj, p079u2.d dVar) throws Throwable {
        B1.c cVarB;
        if (!(G(obj, true) instanceof j)) {
            return y.f10150a;
        }
        D2.c cVar = this.f3203e;
        if (cVar == null || (cVarB = V2.a.b(cVar, obj, null)) == null) {
            throw s();
        }
        p064q2.a.a(cVarB, s());
        throw cVarB;
    }

    @Override // S2.e
    public final boolean w() {
        return this.f3231o == a.f3184e;
    }
}
