package Z1;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class A extends AbstractSet {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f5371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ D f5372e;

    public /* synthetic */ A(D d4, int i4) {
        this.f5371d = i4;
        this.f5372e = d4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f5371d) {
            case 0:
                this.f5372e.clear();
                break;
            default:
                this.f5372e.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f5371d) {
            case 0:
                D d4 = this.f5372e;
                Map mapB = d4.b();
                if (mapB != null) {
                    return mapB.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int iD = d4.d(entry.getKey());
                    if (iD != -1 && p000a.a.f0(d4.j()[iD], entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return this.f5372e.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f5371d) {
            case 0:
                D d4 = this.f5372e;
                Map mapB = d4.b();
                return mapB != null ? mapB.entrySet().iterator() : new C0375z(d4, 1);
            default:
                D d5 = this.f5372e;
                Map mapB2 = d5.b();
                return mapB2 != null ? mapB2.keySet().iterator() : new C0375z(d5, 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f5371d) {
            case 0:
                D d4 = this.f5372e;
                Map mapB = d4.b();
                if (mapB != null) {
                    return mapB.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!d4.f()) {
                        int iC = d4.c();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = d4.f5386d;
                        Objects.requireNonNull(obj2);
                        int iM = AbstractC0374y.m(key, value, iC, obj2, d4.h(), d4.i(), d4.j());
                        if (iM != -1) {
                            d4.e(iM, iC);
                            d4.f5391i--;
                            d4.f5390h += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                D d5 = this.f5372e;
                Map mapB2 = d5.b();
                if (mapB2 != null) {
                    return mapB2.keySet().remove(obj);
                }
                return d5.g(obj) != D.f5385m;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f5371d) {
            case 0:
                break;
        }
        return this.f5372e.size();
    }
}
