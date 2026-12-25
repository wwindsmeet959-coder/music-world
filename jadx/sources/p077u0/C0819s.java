package p077u0;

import A.A;
import E2.l;
import L.d;
import p069s0.C0765n;
import p069s0.H;
import p069s0.Q;

/* JADX INFO: renamed from: u0.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0819s extends O {
    @Override // p077u0.O
    public final void K0() {
        I i4 = this.f11239o.f11290o.f11149z.f11224s;
        l.b(i4);
        i4.B0();
    }

    @Override // p069s0.G
    public final Q c(long j4) {
        w0(j4);
        Z z3 = this.f11239o;
        d dVarV = z3.f11290o.v();
        int i4 = dVarV.f2478f;
        if (i4 > 0) {
            Object[] objArr = dVarV.f2476d;
            int i5 = 0;
            do {
                I i6 = ((D) objArr[i5]).f11149z.f11224s;
                l.b(i6);
                i6.f11167l = 3;
                i5++;
            } while (i5 < i4);
        }
        D d4 = z3.f11290o;
        O.J0(this, d4.f11141r.e(this, d4.l(), j4));
        return this;
    }

    @Override // p069s0.G
    public final int d(int i4) {
        A aR = this.f11239o.f11290o.r();
        H hY = aR.y();
        D d4 = (D) aR.f1e;
        return hY.j((Z) d4.f11148y.f2108d, d4.l(), i4);
    }

    @Override // p069s0.G
    public final int f0(int i4) {
        A aR = this.f11239o.f11290o.r();
        H hY = aR.y();
        D d4 = (D) aR.f1e;
        return hY.b((Z) d4.f11148y.f2108d, d4.l(), i4);
    }

    @Override // p069s0.G
    public final int i0(int i4) {
        A aR = this.f11239o.f11290o.r();
        H hY = aR.y();
        D d4 = (D) aR.f1e;
        return hY.f((Z) d4.f11148y.f2108d, d4.l(), i4);
    }

    @Override // p069s0.G
    public final int j0(int i4) {
        A aR = this.f11239o.f11290o.r();
        H hY = aR.y();
        D d4 = (D) aR.f1e;
        return hY.a((Z) d4.f11148y.f2108d, d4.l(), i4);
    }

    @Override // p077u0.N
    public final int x0(C0765n c0765n) {
        I i4 = this.f11239o.f11290o.f11149z.f11224s;
        l.b(i4);
        K k4 = i4.f11181z;
        int i5 = k4.f11208c;
        E e4 = i4.f11174s;
        if (i5 == 2) {
            e4.f11153d = true;
            if (e4.f11151b) {
                k4.f11213h = true;
                k4.f11214i = true;
            }
        } else {
            e4.f11154e = true;
        }
        C0819s c0819s = i4.v().f11373N;
        if (c0819s != null) {
            c0819s.f11235k = true;
        }
        i4.H();
        C0819s c0819s2 = i4.v().f11373N;
        if (c0819s2 != null) {
            c0819s2.f11235k = false;
        }
        Integer num = (Integer) e4.f11156g.get(c0765n);
        int iIntValue = num != null ? num.intValue() : Integer.MIN_VALUE;
        this.f11244t.put(c0765n, Integer.valueOf(iIntValue));
        return iIntValue;
    }
}
