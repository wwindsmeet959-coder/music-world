package S2;

import Q2.AbstractC0180y;
import Q2.C0164h;
import Q2.u0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p013d1.S;

/* JADX INFO: loaded from: classes.dex */
public final class c implements u0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f3190d = g.f3220p;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0164h f3191e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f3192f;

    public c(e eVar) {
        this.f3192f = eVar;
    }

    @Override // Q2.u0
    public final void a(V2.s sVar, int i4) {
        C0164h c0164h = this.f3191e;
        if (c0164h != null) {
            c0164h.a(sVar, i4);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v10, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r0v11, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object b(w2.c cVar) throws Throwable {
        m mVar;
        Object obj;
        m mVar2;
        boolean z3 = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object obj2 = this.f3190d;
        if (obj2 != g.f3220p && obj2 != g.f3216l) {
            z3 = true;
            break;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e.f3198k;
        e eVar = this.f3192f;
        m mVar3 = (m) atomicReferenceFieldUpdater.get(eVar);
        while (true) {
            eVar.getClass();
            if (eVar.v(e.f3193f.get(eVar), true)) {
                this.f3190d = g.f3216l;
                Throwable thQ = eVar.q();
                if (thQ == null) {
                    break;
                }
                int i4 = V2.t.f5132a;
                throw thQ;
            }
            long andIncrement = e.f3194g.getAndIncrement(eVar);
            long j4 = g.f3206b;
            long j5 = andIncrement / j4;
            int i5 = (int) (andIncrement % j4);
            if (mVar3.f5131c != j5) {
                m mVarP = eVar.p(j5, mVar3);
                if (mVarP == null) {
                    continue;
                } else {
                    mVar = mVarP;
                }
            } else {
                mVar = mVar3;
            }
            Object objD = eVar.D(mVar, i5, andIncrement, null);
            V2.u uVar = g.f3217m;
            if (objD == uVar) {
                throw new IllegalStateException("unreachable");
            }
            V2.u uVar2 = g.f3219o;
            if (objD != uVar2) {
                if (objD != g.f3218n) {
                    mVar.a();
                    this.f3190d = objD;
                    z3 = true;
                    break;
                }
                e eVar2 = this.f3192f;
                C0164h c0164hK = AbstractC0180y.k(S.m(cVar));
                try {
                    this.f3191e = c0164hK;
                    V2.s sVar = mVar;
                    Object objD2 = eVar2.D(mVar, i5, andIncrement, this);
                    if (objD2 != uVar) {
                        D2.f bVar = null;
                        D2.c cVar2 = eVar2.f3203e;
                        if (objD2 == uVar2) {
                            if (andIncrement < eVar2.t()) {
                                sVar.a();
                            }
                            m mVar4 = (m) e.f3198k.get(eVar2);
                            while (true) {
                                if (eVar2.v(e.f3193f.get(eVar2), true)) {
                                    C0164h c0164h = this.f3191e;
                                    E2.l.b(c0164h);
                                    this.f3191e = null;
                                    this.f3190d = g.f3216l;
                                    Throwable thQ2 = eVar.q();
                                    if (thQ2 != null) {
                                        c0164h.resumeWith(p064q2.a.b(thQ2));
                                        break;
                                    }
                                    c0164h.resumeWith(Boolean.FALSE);
                                    break;
                                }
                                long andIncrement2 = e.f3194g.getAndIncrement(eVar2);
                                long j6 = g.f3206b;
                                long j7 = andIncrement2 / j6;
                                int i6 = (int) (andIncrement2 % j6);
                                if (mVar4.f5131c != j7) {
                                    m mVarP2 = eVar2.p(j7, mVar4);
                                    if (mVarP2 != null) {
                                        mVar2 = mVarP2;
                                    }
                                } else {
                                    mVar2 = mVar4;
                                }
                                Object objD3 = eVar2.D(mVar2, i6, andIncrement2, this);
                                if (objD3 == g.f3217m) {
                                    a(mVar2, i6);
                                    break;
                                }
                                if (objD3 == g.f3219o) {
                                    if (andIncrement2 < eVar2.t()) {
                                        mVar2.a();
                                    }
                                    mVar4 = mVar2;
                                } else {
                                    if (objD3 == g.f3218n) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    mVar2.a();
                                    this.f3190d = objD3;
                                    this.f3191e = null;
                                    obj = Boolean.TRUE;
                                    if (cVar2 != null) {
                                        bVar = new b(cVar2, objD3, objArr2 == true ? 1 : 0);
                                    }
                                }
                            }
                        } else {
                            sVar.a();
                            this.f3190d = objD2;
                            this.f3191e = null;
                            obj = Boolean.TRUE;
                            if (cVar2 != null) {
                                bVar = new b(cVar2, objD2, objArr == true ? 1 : 0);
                            }
                        }
                        c0164hK.e(obj, bVar);
                        break;
                    }
                    a(sVar, i5);
                    return c0164hK.q();
                } catch (Throwable th) {
                    c0164hK.z();
                    throw th;
                }
            }
            if (andIncrement < eVar.t()) {
                mVar.a();
            }
            mVar3 = mVar;
        }
        return Boolean.valueOf(z3);
    }

    public final Object c() throws Throwable {
        Object obj = this.f3190d;
        V2.u uVar = g.f3220p;
        if (obj == uVar) {
            throw new IllegalStateException("`hasNext()` has not been invoked");
        }
        this.f3190d = uVar;
        if (obj != g.f3216l) {
            return obj;
        }
        Throwable thR = this.f3192f.r();
        int i4 = V2.t.f5132a;
        throw thR;
    }
}
