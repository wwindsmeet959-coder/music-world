package p071s2;

import E2.l;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import p067r2.g;

/* JADX INFO: loaded from: classes.dex */
public final class f extends g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f10729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f10730e;

    public f(e eVar, int i4) {
        this.f10729d = i4;
        switch (i4) {
            case 1:
                l.e("backing", eVar);
                this.f10730e = eVar;
                break;
            default:
                l.e("backing", eVar);
                this.f10730e = eVar;
                break;
        }
    }

    @Override // p067r2.g
    public final int a() {
        switch (this.f10729d) {
            case 0:
                break;
        }
        return this.f10730e.f10724l;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f10729d) {
            case 0:
                l.e("element", (Map.Entry) obj);
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        switch (this.f10729d) {
            case 0:
                l.e("elements", collection);
                throw new UnsupportedOperationException();
            default:
                l.e("elements", collection);
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f10729d) {
            case 0:
                this.f10730e.clear();
                break;
            default:
                this.f10730e.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f10729d) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                l.e("element", entry);
                return this.f10730e.f(entry);
            default:
                return this.f10730e.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.f10729d) {
            case 0:
                l.e("elements", collection);
                return this.f10730e.e(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.f10729d) {
            case 0:
                break;
        }
        return this.f10730e.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f10729d) {
            case 0:
                e eVar = this.f10730e;
                eVar.getClass();
                return new c(eVar, 0);
            default:
                e eVar2 = this.f10730e;
                eVar2.getClass();
                return new c(eVar2, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f10729d) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                l.e("element", entry);
                e eVar = this.f10730e;
                eVar.getClass();
                eVar.c();
                int iH = eVar.h(entry.getKey());
                if (iH < 0) {
                    return false;
                }
                Object[] objArr = eVar.f10717e;
                l.b(objArr);
                if (!l.a(objArr[iH], entry.getValue())) {
                    return false;
                }
                eVar.l(iH);
                return true;
            default:
                e eVar2 = this.f10730e;
                eVar2.c();
                int iH2 = eVar2.h(obj);
                if (iH2 < 0) {
                    return false;
                }
                eVar2.l(iH2);
                return true;
        }
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        switch (this.f10729d) {
            case 0:
                l.e("elements", collection);
                this.f10730e.c();
                break;
            default:
                l.e("elements", collection);
                this.f10730e.c();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        switch (this.f10729d) {
            case 0:
                l.e("elements", collection);
                this.f10730e.c();
                break;
            default:
                l.e("elements", collection);
                this.f10730e.c();
                break;
        }
        return super.retainAll(collection);
    }
}
