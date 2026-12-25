package O;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class i extends AbstractCollection implements Collection, F2.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2667d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f2668e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public i(R.c cVar) {
        this.f2668e = cVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f2667d) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection collection) {
        switch (this.f2667d) {
            case 1:
                E2.l.e("elements", collection);
                throw new UnsupportedOperationException();
            default:
                return super.addAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.f2667d) {
            case 0:
                ((R.c) this.f2668e).clear();
                break;
            default:
                ((p071s2.e) this.f2668e).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.f2667d) {
            case 0:
                return ((R.c) this.f2668e).containsValue(obj);
            default:
                return ((p071s2.e) this.f2668e).containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.f2667d) {
            case 1:
                return ((p071s2.e) this.f2668e).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f2667d) {
            case 0:
                n[] nVarArr = new n[8];
                for (int i4 = 0; i4 < 8; i4++) {
                    nVarArr[i4] = new o(2);
                }
                return new h((R.c) this.f2668e, nVarArr);
            default:
                p071s2.e eVar = (p071s2.e) this.f2668e;
                eVar.getClass();
                return new p071s2.c(eVar, 2);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.f2667d) {
            case 1:
                p071s2.e eVar = (p071s2.e) this.f2668e;
                eVar.c();
                int i4 = eVar.i(obj);
                if (i4 < 0) {
                    return false;
                }
                eVar.l(i4);
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.f2667d) {
            case 1:
                E2.l.e("elements", collection);
                ((p071s2.e) this.f2668e).c();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.f2667d) {
            case 1:
                E2.l.e("elements", collection);
                ((p071s2.e) this.f2668e).c();
                break;
        }
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        switch (this.f2667d) {
            case 0:
                R.c cVar = (R.c) this.f2668e;
                cVar.getClass();
                return cVar.f3023h;
            default:
                return ((p071s2.e) this.f2668e).f10724l;
        }
    }

    public i(p071s2.e eVar) {
        E2.l.e("backing", eVar);
        this.f2668e = eVar;
    }
}
