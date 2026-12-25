package Z1;

import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class C extends AbstractCollection {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f5381d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AbstractMap f5382e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C(D d4) {
        this.f5382e = d4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.f5381d) {
            case 0:
                ((D) this.f5382e).clear();
                break;
            default:
                ((C0346f) this.f5382e).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        switch (this.f5381d) {
            case 1:
                return ((C0346f) this.f5382e).containsValue(obj);
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.f5381d) {
            case 1:
                return ((C0346f) this.f5382e).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f5381d) {
            case 0:
                D d4 = (D) this.f5382e;
                Map mapB = d4.b();
                return mapB != null ? mapB.values().iterator() : new C0375z(d4, 2);
            default:
                return new r0(((C0346f) this.f5382e).entrySet().iterator(), 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.f5381d) {
            case 1:
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused) {
                    C0346f c0346f = (C0346f) this.f5382e;
                    for (Map.Entry entry : c0346f.entrySet()) {
                        if (p000a.a.f0(obj, entry.getValue())) {
                            c0346f.remove(entry.getKey());
                            return true;
                        }
                    }
                    return false;
                }
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.f5381d) {
            case 1:
                try {
                    collection.getClass();
                    return super.removeAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    C0346f c0346f = (C0346f) this.f5382e;
                    for (Map.Entry entry : c0346f.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return c0346f.keySet().removeAll(hashSet);
                }
            default:
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.f5381d) {
            case 1:
                try {
                    collection.getClass();
                    return super.retainAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    C0346f c0346f = (C0346f) this.f5382e;
                    for (Map.Entry entry : c0346f.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return c0346f.keySet().retainAll(hashSet);
                }
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        switch (this.f5381d) {
            case 0:
                return ((D) this.f5382e).size();
            default:
                return ((C0346f) this.f5382e).f5475f.size();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public C(C0346f c0346f) {
        this.f5382e = c0346f;
    }
}
