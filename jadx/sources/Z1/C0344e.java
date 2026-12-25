package Z1;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: renamed from: Z1.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0344e implements Iterator {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f5467d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Iterator f5468e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f5469f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f5470g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0344e(AbstractC0360m abstractC0360m) {
        this.f5470g = abstractC0360m;
        Collection collection = abstractC0360m.f5498e;
        this.f5469f = collection;
        this.f5468e = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    public void a() {
        AbstractC0360m abstractC0360m = (AbstractC0360m) this.f5470g;
        abstractC0360m.g();
        if (abstractC0360m.f5498e != ((Collection) this.f5469f)) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f5467d) {
            case 0:
                break;
            case 1:
                break;
            default:
                a();
                break;
        }
        return this.f5468e.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f5467d) {
            case 0:
                Map.Entry entry = (Map.Entry) this.f5468e.next();
                this.f5469f = (Collection) entry.getValue();
                return ((C0346f) this.f5470g).a(entry);
            case 1:
                Map.Entry entry2 = (Map.Entry) this.f5468e.next();
                this.f5469f = entry2;
                return entry2.getKey();
            default:
                a();
                return this.f5468e.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f5467d) {
            case 0:
                android.support.v4.media.session.b.B("no calls to next() since the last call to remove()", ((Collection) this.f5469f) != null);
                this.f5468e.remove();
                ((C0346f) this.f5470g).f5476g.f5512i -= ((Collection) this.f5469f).size();
                ((Collection) this.f5469f).clear();
                this.f5469f = null;
                break;
            case 1:
                android.support.v4.media.session.b.B("no calls to next() since the last call to remove()", ((Map.Entry) this.f5469f) != null);
                Collection collection = (Collection) ((Map.Entry) this.f5469f).getValue();
                this.f5468e.remove();
                ((C0348g) this.f5470g).f5479e.f5512i -= collection.size();
                collection.clear();
                this.f5469f = null;
                break;
            default:
                this.f5468e.remove();
                AbstractC0360m abstractC0360m = (AbstractC0360m) this.f5470g;
                abstractC0360m.f5501h.f5512i--;
                abstractC0360m.h();
                break;
        }
    }

    public C0344e(C0364o c0364o, ListIterator listIterator) {
        this.f5470g = c0364o;
        this.f5469f = c0364o.f5498e;
        this.f5468e = listIterator;
    }

    public C0344e(C0348g c0348g, Iterator it) {
        this.f5468e = it;
        this.f5470g = c0348g;
    }

    public C0344e(C0346f c0346f) {
        this.f5470g = c0346f;
        this.f5468e = c0346f.f5475f.entrySet().iterator();
    }
}
