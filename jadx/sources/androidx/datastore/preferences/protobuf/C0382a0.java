package androidx.datastore.preferences.protobuf;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0382a0 extends AbstractMap {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f6047j = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6048d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6051g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile g0 f6052h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f6049e = Collections.emptyList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map f6050f = Collections.emptyMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map f6053i = Collections.emptyMap();

    public C0382a0(int i4) {
        this.f6048d = i4;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    /* JADX WARN: Code duplicated, block: B:21:0x003c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0038 A[SYNTHETIC] */
    public final int a(Comparable comparable) {
        int i4;
        int i5;
        int i6;
        int iCompareTo;
        int size = this.f6049e.size();
        int i7 = size - 1;
        if (i7 < 0) {
            i4 = 0;
            while (i4 <= i7) {
                i6 = (i4 + i7) / 2;
                iCompareTo = comparable.compareTo(((e0) this.f6049e.get(i6)).f6063d);
                if (iCompareTo < 0) {
                    i7 = i6 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i6;
                    }
                    i4 = i6 + 1;
                }
            }
            i5 = i4 + 1;
        } else {
            int iCompareTo2 = comparable.compareTo(((e0) this.f6049e.get(i7)).f6063d);
            if (iCompareTo2 > 0) {
                i5 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i7;
                }
                i4 = 0;
                while (i4 <= i7) {
                    i6 = (i4 + i7) / 2;
                    iCompareTo = comparable.compareTo(((e0) this.f6049e.get(i6)).f6063d);
                    if (iCompareTo < 0) {
                        i7 = i6 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i6;
                        }
                        i4 = i6 + 1;
                    }
                }
                i5 = i4 + 1;
            }
        }
        return -i5;
    }

    public final void b() {
        if (this.f6051g) {
            throw new UnsupportedOperationException();
        }
    }

    public final Map.Entry c(int i4) {
        return (Map.Entry) this.f6049e.get(i4);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        b();
        if (!this.f6049e.isEmpty()) {
            this.f6049e.clear();
        }
        if (this.f6050f.isEmpty()) {
            return;
        }
        this.f6050f.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.f6050f.containsKey(comparable);
    }

    public final Iterable d() {
        return this.f6050f.isEmpty() ? d0.f6061b : this.f6050f.entrySet();
    }

    public final SortedMap e() {
        b();
        if (this.f6050f.isEmpty() && !(this.f6050f instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f6050f = treeMap;
            this.f6053i = treeMap.descendingMap();
        }
        return (SortedMap) this.f6050f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f6052h == null) {
            this.f6052h = new g0(this, 0);
        }
        return this.f6052h;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0382a0)) {
            return super.equals(obj);
        }
        C0382a0 c0382a0 = (C0382a0) obj;
        int size = size();
        if (size != c0382a0.size()) {
            return false;
        }
        int size2 = this.f6049e.size();
        if (size2 != c0382a0.f6049e.size()) {
            return ((AbstractSet) entrySet()).equals(c0382a0.entrySet());
        }
        for (int i4 = 0; i4 < size2; i4++) {
            if (!c(i4).equals(c0382a0.c(i4))) {
                return false;
            }
        }
        if (size2 != size) {
            return this.f6050f.equals(c0382a0.f6050f);
        }
        return true;
    }

    /* JADX DEBUG: Method merged with bridge method: put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        b();
        int iA = a(comparable);
        if (iA >= 0) {
            return ((e0) this.f6049e.get(iA)).setValue(obj);
        }
        b();
        boolean zIsEmpty = this.f6049e.isEmpty();
        int i4 = this.f6048d;
        if (zIsEmpty && !(this.f6049e instanceof ArrayList)) {
            this.f6049e = new ArrayList(i4);
        }
        int i5 = -(iA + 1);
        if (i5 >= i4) {
            return e().put(comparable, obj);
        }
        if (this.f6049e.size() == i4) {
            e0 e0Var = (e0) this.f6049e.remove(i4 - 1);
            e().put(e0Var.f6063d, e0Var.f6064e);
        }
        this.f6049e.add(i5, new e0(this, comparable, obj));
        return null;
    }

    public final Object g(int i4) {
        b();
        Object obj = ((e0) this.f6049e.remove(i4)).f6064e;
        if (!this.f6050f.isEmpty()) {
            Iterator it = e().entrySet().iterator();
            List list = this.f6049e;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new e0(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        return iA >= 0 ? ((e0) this.f6049e.get(iA)).f6064e : this.f6050f.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.f6049e.size();
        int iHashCode = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iHashCode += ((e0) this.f6049e.get(i4)).hashCode();
        }
        return this.f6050f.size() > 0 ? iHashCode + this.f6050f.hashCode() : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        b();
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        if (iA >= 0) {
            return g(iA);
        }
        if (this.f6050f.isEmpty()) {
            return null;
        }
        return this.f6050f.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f6050f.size() + this.f6049e.size();
    }
}
