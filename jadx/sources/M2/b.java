package M2;

import java.util.Iterator;
import p067r2.w;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Iterator, F2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2530d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Iterator f2531e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2532f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public b(Iterator it) {
        E2.l.e("iterator", it);
        this.f2531e = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Iterator it;
        switch (this.f2530d) {
            case 0:
                break;
            default:
                return this.f2531e.hasNext();
        }
        while (true) {
            int i4 = this.f2532f;
            it = this.f2531e;
            if (i4 > 0 && it.hasNext()) {
                it.next();
                this.f2532f--;
            }
        }
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Iterator it;
        switch (this.f2530d) {
            case 0:
                break;
            default:
                int i4 = this.f2532f;
                this.f2532f = i4 + 1;
                if (i4 >= 0) {
                    return new w(i4, this.f2531e.next());
                }
                p067r2.m.x();
                throw null;
        }
        while (true) {
            int i5 = this.f2532f;
            it = this.f2531e;
            if (i5 > 0 && it.hasNext()) {
                it.next();
                this.f2532f--;
            }
        }
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f2530d) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public b(c cVar) {
        this.f2531e = cVar.f2533a.iterator();
        this.f2532f = cVar.f2534b;
    }
}
