package M2;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Iterator, F2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Iterator f2536d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2537e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f2538f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g f2539g;

    public f(g gVar) {
        this.f2539g = gVar;
        this.f2536d = new p((i) gVar.f2541b);
    }

    public final void a() {
        Object next;
        do {
            Iterator it = this.f2536d;
            if (!it.hasNext()) {
                this.f2537e = 0;
                return;
            } else {
                next = it.next();
                this.f2539g.getClass();
            }
        } while (((Boolean) o.f2554f.invoke(next)).booleanValue());
        this.f2538f = next;
        this.f2537e = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f2537e == -1) {
            a();
        }
        return this.f2537e == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f2537e == -1) {
            a();
        }
        if (this.f2537e == 0) {
            throw new NoSuchElementException();
        }
        Object obj = this.f2538f;
        this.f2538f = null;
        this.f2537e = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
