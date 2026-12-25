package M2;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import p041l.B;
import p041l.D;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Iterator, F2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2542d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f2543e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2544f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f2545g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public h(Object obj, Map map) {
        this.f2542d = 1;
        this.f2543e = obj;
        this.f2545g = map;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [D2.a, E2.m] */
    public void a() {
        Object objInvoke;
        int i4 = this.f2544f;
        i iVar = (i) this.f2545g;
        if (i4 == -2) {
            objInvoke = ((E2.m) iVar.f2548c).a();
        } else {
            D2.c cVar = iVar.f2547b;
            Object obj = this.f2543e;
            E2.l.b(obj);
            objInvoke = cVar.invoke(obj);
        }
        this.f2543e = objInvoke;
        this.f2544f = objInvoke == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f2542d) {
            case 0:
                if (this.f2544f < 0) {
                    a();
                }
                return this.f2544f == 1;
            case 1:
                return this.f2544f < ((Map) this.f2545g).size();
            default:
                return ((k) this.f2543e).hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f2542d) {
            case 0:
                if (this.f2544f < 0) {
                    a();
                }
                if (this.f2544f == 0) {
                    throw new NoSuchElementException();
                }
                Object obj = this.f2543e;
                E2.l.c("null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence", obj);
                this.f2544f = -1;
                return obj;
            case 1:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Object obj2 = this.f2543e;
                this.f2544f++;
                Object obj3 = ((Map) this.f2545g).get(obj2);
                if (obj3 != null) {
                    this.f2543e = ((P.a) obj3).f2750b;
                    return obj2;
                }
                throw new ConcurrentModificationException("Hash code of an element (" + obj2 + ") has changed after it was added to the persistent set.");
            default:
                return ((k) this.f2543e).next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f2542d) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                int i4 = this.f2544f;
                if (i4 != -1) {
                    ((D) this.f2545g).k(i4);
                    this.f2544f = -1;
                    return;
                }
                return;
        }
    }

    public h(i iVar) {
        this.f2542d = 0;
        this.f2545g = iVar;
        this.f2544f = -2;
    }

    public h(D d4) {
        this.f2542d = 2;
        this.f2545g = d4;
        this.f2544f = -1;
        this.f2543e = android.support.v4.media.session.b.U(new B(d4, this, null));
    }
}
