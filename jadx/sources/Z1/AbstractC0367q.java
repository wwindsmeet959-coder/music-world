package Z1;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: Z1.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0367q extends AbstractC0370u implements Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient Map f5511h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public transient int f5512i;

    public AbstractC0367q(Map map) {
        if (!map.isEmpty()) {
            throw new IllegalArgumentException();
        }
        this.f5511h = map;
    }

    @Override // Z1.s0
    public Collection a() {
        Collection c0369t = this.f5519d;
        if (c0369t == null) {
            c0369t = this instanceof O ? new C0369t(this, 0) : new C0368s(this, 0);
            this.f5519d = c0369t;
        }
        return c0369t;
    }

    public final void f() {
        Map map = this.f5511h;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        map.clear();
        this.f5512i = 0;
    }

    public Map g() {
        return new C0346f(this, this.f5511h);
    }

    @Override // Z1.s0
    public Collection get(Object obj) {
        Collection collectionH = (Collection) this.f5511h.get(obj);
        if (collectionH == null) {
            collectionH = h();
        }
        return j(obj, collectionH);
    }

    public abstract Collection h();

    public Set i() {
        return new C0348g(this, this.f5511h);
    }

    public abstract Collection j(Object obj, Collection collection);

    @Override // Z1.s0
    public boolean put(Object obj, Object obj2) {
        Map map = this.f5511h;
        Collection collection = (Collection) map.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.f5512i++;
            return true;
        }
        Collection collectionH = h();
        if (!collectionH.add(obj2)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.f5512i++;
        map.put(obj, collectionH);
        return true;
    }

    @Override // Z1.s0
    public final int size() {
        return this.f5512i;
    }

    @Override // Z1.s0
    public final Collection values() {
        Collection collection = this.f5521f;
        if (collection != null) {
            return collection;
        }
        C0368s c0368s = new C0368s(this, 1);
        this.f5521f = c0368s;
        return c0368s;
    }
}
