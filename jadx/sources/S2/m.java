package S2;

import Q2.u0;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes.dex */
public final class m extends V2.s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f3229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f3230f;

    public m(long j4, m mVar, e eVar, int i4) {
        super(j4, mVar, i4);
        this.f3229e = eVar;
        this.f3230f = new AtomicReferenceArray(g.f3206b * 2);
    }

    @Override // V2.s
    public final int f() {
        return g.f3206b;
    }

    @Override // V2.s
    public final void g(int i4, p079u2.i iVar) {
        e eVar;
        int i5 = g.f3206b;
        boolean z3 = i4 >= i5;
        if (z3) {
            i4 -= i5;
        }
        Object obj = this.f3230f.get(i4 * 2);
        while (true) {
            Object objK = k(i4);
            boolean z4 = objK instanceof u0;
            eVar = this.f3229e;
            if (z4 || (objK instanceof u)) {
                if (j(objK, i4, z3 ? g.f3214j : g.f3215k)) {
                    m(i4, null);
                    l(i4, !z3);
                    if (z3) {
                        E2.l.b(eVar);
                        D2.c cVar = eVar.f3203e;
                        if (cVar != null) {
                            V2.a.a(cVar, obj, iVar);
                            return;
                        }
                        return;
                    }
                    return;
                }
            } else {
                if (objK == g.f3214j || objK == g.f3215k) {
                    break;
                }
                if (objK != g.f3211g && objK != g.f3210f) {
                    if (objK == g.f3213i || objK == g.f3208d || objK == g.f3216l) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objK).toString());
                }
            }
        }
        m(i4, null);
        if (z3) {
            E2.l.b(eVar);
            D2.c cVar2 = eVar.f3203e;
            if (cVar2 != null) {
                V2.a.a(cVar2, obj, iVar);
            }
        }
    }

    public final boolean j(Object obj, int i4, Object obj2) {
        AtomicReferenceArray atomicReferenceArray = this.f3230f;
        int i5 = (i4 * 2) + 1;
        while (!atomicReferenceArray.compareAndSet(i5, obj, obj2)) {
            if (atomicReferenceArray.get(i5) != obj) {
                return false;
            }
        }
        return true;
    }

    public final Object k(int i4) {
        return this.f3230f.get((i4 * 2) + 1);
    }

    public final void l(int i4, boolean z3) {
        if (z3) {
            e eVar = this.f3229e;
            E2.l.b(eVar);
            eVar.F((this.f5131c * ((long) g.f3206b)) + ((long) i4));
        }
        h();
    }

    public final void m(int i4, Object obj) {
        this.f3230f.set(i4 * 2, obj);
    }

    public final void n(int i4, V2.u uVar) {
        this.f3230f.set((i4 * 2) + 1, uVar);
    }
}
