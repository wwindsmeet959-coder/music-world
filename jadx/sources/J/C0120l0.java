package J;

import Q2.C0164h;
import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: renamed from: J.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0120l0 implements X {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f2026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f2027f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0120l0(Choreographer choreographer, p081v0.V v4) {
        this.f2025d = 1;
        this.f2026e = choreographer;
        this.f2027f = v4;
    }

    @Override // p079u2.i
    public final Object A(Object obj, D2.e eVar) {
        switch (this.f2025d) {
            case 0:
                break;
        }
        return eVar.invoke(obj, this);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008a  */
    @Override // J.X
    public final Object c(D2.c cVar, p079u2.d dVar) {
        C0118k0 c0118k0;
        boolean z3;
        Object objQ;
        C0120l0 c0120l0;
        switch (this.f2025d) {
            case 0:
                if (dVar instanceof C0118k0) {
                    c0118k0 = (C0118k0) dVar;
                    int i4 = c0118k0.f2023h;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        c0118k0.f2023h = i4 - Integer.MIN_VALUE;
                    } else {
                        c0118k0 = new C0118k0(this, dVar);
                    }
                } else {
                    c0118k0 = new C0118k0(this, dVar);
                }
                Object objC = c0118k0.f2021f;
                p083v2.a aVar = p083v2.a.f12117d;
                int i5 = c0118k0.f2023h;
                if (i5 != 0) {
                    if (i5 == 1) {
                        cVar = c0118k0.f2020e;
                        c0120l0 = c0118k0.f2019d;
                        p064q2.a.e(objC);
                    } else {
                        if (i5 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p064q2.a.e(objC);
                    }
                    return objC;
                }
                p064q2.a.e(objC);
                I1.c cVar2 = (I1.c) this.f2027f;
                c0118k0.f2019d = this;
                c0118k0.f2020e = cVar;
                c0118k0.f2023h = 1;
                synchronized (cVar2.f1788b) {
                    z3 = cVar2.f1787a;
                }
                if (z3) {
                    objQ = p064q2.y.f10150a;
                } else {
                    C0164h c0164h = new C0164h(1, p013d1.S.m(c0118k0));
                    c0164h.r();
                    synchronized (cVar2.f1788b) {
                        ((ArrayList) cVar2.f1789c).add(c0164h);
                    }
                    c0164h.t(new A.w(cVar2, c0164h, 6));
                    objQ = c0164h.q();
                    if (objQ != aVar) {
                        objQ = p064q2.y.f10150a;
                    }
                }
                if (objQ == aVar) {
                    return aVar;
                }
                c0120l0 = this;
                X x3 = (X) c0120l0.f2026e;
                c0118k0.f2019d = null;
                c0118k0.f2020e = null;
                c0118k0.f2023h = 2;
                objC = x3.c(cVar, c0118k0);
                if (objC == aVar) {
                    return aVar;
                }
                return objC;
            default:
                p081v0.V v4 = (p081v0.V) this.f2027f;
                if (v4 == null) {
                    p079u2.g gVarF = dVar.getContext().f(p079u2.e.f11433d);
                    v4 = gVarF instanceof p081v0.V ? (p081v0.V) gVarF : null;
                }
                C0164h c0164h2 = new C0164h(1, p013d1.S.m(dVar));
                c0164h2.r();
                C c4 = new C(c0164h2, this, cVar);
                if (v4 == null || !E2.l.a(v4.f11831f, (Choreographer) this.f2026e)) {
                    ((Choreographer) this.f2026e).postFrameCallback(c4);
                    c0164h2.t(new p080v.M(this, c4, 6));
                } else {
                    synchronized (v4.f11833h) {
                        v4.f11835j.add(c4);
                        if (!v4.f11838m) {
                            v4.f11838m = true;
                            v4.f11831f.postFrameCallback(v4.f11839n);
                        }
                        break;
                    }
                    c0164h2.t(new p080v.M(v4, c4, 5));
                }
                return c0164h2.q();
        }
    }

    @Override // p079u2.i
    public final p079u2.g f(p079u2.h hVar) {
        switch (this.f2025d) {
            case 0:
                break;
        }
        return p018f.b.i(this, hVar);
    }

    @Override // p079u2.i
    public final p079u2.i k(p079u2.h hVar) {
        switch (this.f2025d) {
            case 0:
                break;
        }
        return p018f.b.k(this, hVar);
    }

    @Override // p079u2.i
    public final p079u2.i z(p079u2.i iVar) {
        switch (this.f2025d) {
            case 0:
                break;
        }
        return p018f.b.n(this, iVar);
    }

    public C0120l0(X x3) {
        this.f2025d = 0;
        this.f2026e = x3;
        this.f2027f = new I1.c();
    }
}
