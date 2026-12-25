package p050n0;

import A.z;
import I0.C0091h;
import P0.o;
import Q2.InterfaceC0178w;
import V.p;
import f3.d;
import p065r.C0744w0;
import p077u0.AbstractC0807f;
import p077u0.p0;
import p083v2.a;
import w2.c;

/* JADX INFO: loaded from: classes.dex */
public final class e extends p implements p0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final d f9130q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C0091h f9131r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f9132s = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";

    public e(d dVar, C0091h c0091h) {
        this.f9130q = dVar;
        this.f9131r = c0091h;
    }

    @Override // V.p
    public final void A0() {
        C0091h c0091h = this.f9131r;
        c0091h.f1744e = this;
        c0091h.f1745f = new z(26, this);
        c0091h.f1746g = w0();
    }

    @Override // V.p
    public final void B0() {
        C0091h c0091h = this.f9131r;
        if (((e) c0091h.f1744e) == this) {
            c0091h.f1744e = null;
        }
    }

    public final InterfaceC0178w I0() {
        e eVar = this.f3701p ? (e) AbstractC0807f.k(this) : null;
        if (eVar != null) {
            return eVar.I0();
        }
        InterfaceC0178w interfaceC0178w = (InterfaceC0178w) this.f9131r.f1746g;
        if (interfaceC0178w != null) {
            return interfaceC0178w;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public final Object J0(long j4, long j5, c cVar) {
        c cVar2;
        long j6;
        long j7;
        e eVar;
        long j8;
        long j9;
        long j10;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i4 = cVar2.f9124i;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                cVar2.f9124i = i4 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(this, cVar);
            }
        } else {
            cVar2 = new c(this, cVar);
        }
        Object objD = cVar2.f9122g;
        a aVar = a.f12117d;
        int i5 = cVar2.f9124i;
        if (i5 != 0) {
            if (i5 == 1) {
                long j11 = cVar2.f9121f;
                long j12 = cVar2.f9120e;
                eVar = cVar2.f9119d;
                p064q2.a.e(objD);
                j7 = j11;
                j6 = j12;
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j10 = cVar2.f9120e;
                p064q2.a.e(objD);
            }
            j9 = ((o) objD).f2779a;
            j8 = j10;
            return new o(o.e(j8, j9));
        }
        p064q2.a.e(objD);
        cVar2.f9119d = this;
        j6 = j4;
        cVar2.f9120e = j6;
        j7 = j5;
        cVar2.f9121f = j7;
        cVar2.f9124i = 1;
        objD = this.f9130q.d(j4, j5, cVar2);
        if (objD == aVar) {
            return aVar;
        }
        eVar = this;
        long j13 = ((o) objD).f2779a;
        boolean z3 = eVar.f3701p;
        e eVar2 = (z3 && z3) ? (e) AbstractC0807f.k(eVar) : null;
        if (eVar2 != null) {
            long jE = o.e(j6, j13);
            long jD = o.d(j7, j13);
            cVar2.f9119d = null;
            cVar2.f9120e = j13;
            cVar2.f9124i = 2;
            objD = eVar2.J0(jE, jD, cVar2);
            if (objD == aVar) {
                return aVar;
            }
            j10 = j13;
            j9 = ((o) objD).f2779a;
            j8 = j10;
        } else {
            j8 = j13;
            j9 = 0;
        }
        return new o(o.e(j8, j9));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002f  */
    public final long K0(long j4, long j5, int i4) {
        long jG;
        d dVar = this.f9130q;
        if (dVar.f7908a) {
            C0744w0 c0744w0 = (C0744w0) dVar.f7909b;
            if (c0744w0.f10509a.c()) {
                jG = 0;
            } else {
                jG = c0744w0.g(c0744w0.c(c0744w0.f10509a.e(c0744w0.c(c0744w0.f(j5)))));
            }
        } else {
            jG = 0;
        }
        boolean z3 = this.f3701p;
        e eVar = null;
        if (z3 && z3) {
            eVar = (e) AbstractC0807f.k(this);
        }
        e eVar2 = eVar;
        return p005b0.c.h(jG, eVar2 != null ? eVar2.K0(p005b0.c.h(j4, jG), p005b0.c.g(j5, jG), i4) : 0L);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object L0(long j4, p079u2.d dVar) {
        d dVar2;
        e eVar;
        long j5;
        long j6;
        if (dVar instanceof d) {
            dVar2 = (d) dVar;
            int i4 = dVar2.f9129h;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                dVar2.f9129h = i4 - Integer.MIN_VALUE;
            } else {
                dVar2 = new d(this, (c) dVar);
            }
        } else {
            dVar2 = new d(this, (c) dVar);
        }
        Object objL0 = dVar2.f9127f;
        a aVar = a.f12117d;
        int i5 = dVar2.f9129h;
        if (i5 != 0) {
            if (i5 == 1) {
                j4 = dVar2.f9126e;
                eVar = dVar2.f9125d;
                p064q2.a.e(objL0);
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j6 = dVar2.f9126e;
                p064q2.a.e(objL0);
            }
            return new o(o.e(j6, ((o) objL0).f2779a));
        }
        p064q2.a.e(objL0);
        boolean z3 = this.f3701p;
        e eVar2 = (z3 && z3) ? (e) AbstractC0807f.k(this) : null;
        if (eVar2 != null) {
            dVar2.f9125d = this;
            dVar2.f9126e = j4;
            dVar2.f9129h = 1;
            objL0 = eVar2.L0(j4, dVar2);
            if (objL0 == aVar) {
                return aVar;
            }
            eVar = this;
        } else {
            eVar = this;
            j5 = j4;
            j6 = 0;
        }
        d dVar3 = eVar.f9130q;
        o.d(j5, j6);
        dVar2.f9125d = null;
        dVar2.f9126e = j6;
        dVar2.f9129h = 2;
        objL0 = new o(0L);
        if (objL0 == aVar) {
            return aVar;
        }
        return new o(o.e(j6, ((o) objL0).f2779a));
        long j7 = j4;
        j6 = ((o) objL0).f2779a;
        j5 = j7;
        d dVar4 = eVar.f9130q;
        o.d(j5, j6);
        dVar2.f9125d = null;
        dVar2.f9126e = j6;
        dVar2.f9129h = 2;
        objL0 = new o(0L);
        if (objL0 == aVar) {
            return aVar;
        }
        return new o(o.e(j6, ((o) objL0).f2779a));
    }

    public final long M0(int i4, long j4) {
        boolean z3 = this.f3701p;
        e eVar = null;
        if (z3 && z3) {
            eVar = (e) AbstractC0807f.k(this);
        }
        long jM0 = eVar != null ? eVar.M0(i4, j4) : 0L;
        p005b0.c.g(j4, jM0);
        return p005b0.c.h(jM0, 0L);
    }

    @Override // p077u0.p0
    public final Object l() {
        return this.f9132s;
    }
}
