package O;

import java.util.Iterator;
import java.util.Map;
import p031i0.F;
import p031i0.H;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Iterator, F2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2665d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Iterator f2666e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public g(R.c cVar) {
        n[] nVarArr = new n[8];
        for (int i4 = 0; i4 < 8; i4++) {
            nVarArr[i4] = new p(this);
        }
        this.f2666e = new e(cVar, nVarArr);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f2665d) {
            case 0:
                return ((e) this.f2666e).f2658f;
            default:
                return this.f2666e.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f2665d) {
            case 0:
                return (Map.Entry) ((e) this.f2666e).next();
            default:
                return (H) this.f2666e.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f2665d) {
            case 0:
                ((e) this.f2666e).remove();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public g(F f4) {
        this.f2666e = f4.f8410m.iterator();
    }
}
