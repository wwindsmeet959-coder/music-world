package Z1;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: Z1.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0346f extends AbstractMap {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient C0342d f5473d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient C f5474e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient Map f5475f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AbstractC0367q f5476g;

    public C0346f(AbstractC0367q abstractC0367q, Map map) {
        this.f5476g = abstractC0367q;
        this.f5475f = map;
    }

    public final U a(Map.Entry entry) {
        Object key = entry.getKey();
        return new U(key, this.f5476g.j(key, (Collection) entry.getValue()));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        AbstractC0367q abstractC0367q = this.f5476g;
        if (this.f5475f == abstractC0367q.f5511h) {
            abstractC0367q.f();
            return;
        }
        C0344e c0344e = new C0344e(this);
        while (c0344e.hasNext()) {
            c0344e.next();
            c0344e.remove();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map map = this.f5475f;
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        C0342d c0342d = this.f5473d;
        if (c0342d != null) {
            return c0342d;
        }
        C0342d c0342d2 = new C0342d(this);
        this.f5473d = c0342d2;
        return c0342d2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.f5475f.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Map map = this.f5475f;
        map.getClass();
        try {
            obj2 = map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection == null) {
            return null;
        }
        return this.f5476g.j(obj, collection);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.f5475f.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        AbstractC0367q abstractC0367q = this.f5476g;
        Set set = abstractC0367q.f5520e;
        if (set != null) {
            return set;
        }
        Set setI = abstractC0367q.i();
        abstractC0367q.f5520e = setI;
        return setI;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Collection collection = (Collection) this.f5475f.remove(obj);
        if (collection == null) {
            return null;
        }
        AbstractC0367q abstractC0367q = this.f5476g;
        Collection collectionH = abstractC0367q.h();
        collectionH.addAll(collection);
        abstractC0367q.f5512i -= collection.size();
        collection.clear();
        return collectionH;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f5475f.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.f5475f.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        C c4 = this.f5474e;
        if (c4 != null) {
            return c4;
        }
        C c5 = new C(this);
        this.f5474e = c5;
        return c5;
    }
}
