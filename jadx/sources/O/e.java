package O;

import E2.A;
import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public class e extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final R.c f2659g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f2660h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2661i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2662j;

    public e(R.c cVar, n[] nVarArr) {
        super(cVar.f3020e, nVarArr);
        this.f2659g = cVar;
        this.f2662j = cVar.f3022g;
    }

    public final void c(int i4, m mVar, Object obj, int i5) {
        int i6 = i5 * 5;
        n[] nVarArr = this.f2656d;
        if (i6 <= 30) {
            int iQ0 = 1 << p000a.a.q0(i4, i6);
            if (mVar.h(iQ0)) {
                nVarArr[i5].a(mVar.f2676d, Integer.bitCount(mVar.f2673a) * 2, mVar.f(iQ0));
                this.f2657e = i5;
                return;
            } else {
                int iT = mVar.t(iQ0);
                m mVarS = mVar.s(iT);
                nVarArr[i5].a(mVar.f2676d, Integer.bitCount(mVar.f2673a) * 2, iT);
                c(i4, mVarS, obj, i5 + 1);
                return;
            }
        }
        n nVar = nVarArr[i5];
        Object[] objArr = mVar.f2676d;
        nVar.a(objArr, objArr.length, 0);
        while (true) {
            n nVar2 = nVarArr[i5];
            if (E2.l.a(nVar2.f2677d[nVar2.f2679f], obj)) {
                this.f2657e = i5;
                return;
            } else {
                nVarArr[i5].f2679f += 2;
            }
        }
    }

    @Override // O.d, java.util.Iterator
    public final Object next() {
        if (this.f2659g.f3022g != this.f2662j) {
            throw new ConcurrentModificationException();
        }
        if (!this.f2658f) {
            throw new NoSuchElementException();
        }
        n nVar = this.f2656d[this.f2657e];
        this.f2660h = nVar.f2677d[nVar.f2679f];
        this.f2661i = true;
        return super.next();
    }

    @Override // O.d, java.util.Iterator
    public final void remove() {
        if (!this.f2661i) {
            throw new IllegalStateException();
        }
        boolean z3 = this.f2658f;
        R.c cVar = this.f2659g;
        if (!z3) {
            A.c(cVar).remove(this.f2660h);
        } else {
            if (!z3) {
                throw new NoSuchElementException();
            }
            n nVar = this.f2656d[this.f2657e];
            Object obj = nVar.f2677d[nVar.f2679f];
            A.c(cVar).remove(this.f2660h);
            c(obj != null ? obj.hashCode() : 0, cVar.f3020e, obj, 0);
        }
        this.f2660h = null;
        this.f2661i = false;
        this.f2662j = cVar.f3022g;
    }
}
