package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class A extends AbstractC0383b implements B, RandomAccess {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f5986e;

    static {
        new A(10).f6054d = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public A(int i4) {
        this(new ArrayList(i4));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        a();
        this.f5986e.add(i4, (String) obj);
        ((AbstractList) this).modCount++;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.datastore.preferences.protobuf.AbstractC0383b, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.f5986e.size(), collection);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0402v
    public final InterfaceC0402v b(int i4) {
        ArrayList arrayList = this.f5986e;
        if (i4 < arrayList.size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList2 = new ArrayList(i4);
        arrayList2.addAll(arrayList);
        return new A(arrayList2);
    }

    @Override // androidx.datastore.preferences.protobuf.B
    public final void c(C0388g c0388g) {
        a();
        this.f5986e.add(c0388g);
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0383b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        a();
        this.f5986e.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.B
    public final B d() {
        return this.f6054d ? new m0(this) : this;
    }

    @Override // androidx.datastore.preferences.protobuf.B
    public final Object e(int i4) {
        return this.f5986e.get(i4);
    }

    @Override // androidx.datastore.preferences.protobuf.B
    public final List f() {
        return Collections.unmodifiableList(this.f5986e);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        String str;
        ArrayList arrayList = this.f5986e;
        Object obj = arrayList.get(i4);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof C0388g) {
            C0388g c0388g = (C0388g) obj;
            c0388g.getClass();
            Charset charset = AbstractC0403w.f6139a;
            if (c0388g.size() == 0) {
                str = "";
            } else {
                str = new String(c0388g.f6075e, c0388g.j(), c0388g.size(), charset);
            }
            int iJ = c0388g.j();
            if (u0.f6138a.e(c0388g.f6075e, iJ, c0388g.size() + iJ) == 0) {
                arrayList.set(i4, str);
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, AbstractC0403w.f6139a);
            d0 d0Var = u0.f6138a;
            if (u0.f6138a.e(bArr, 0, bArr.length) == 0) {
                arrayList.set(i4, str);
            }
        }
        return str;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0383b, java.util.AbstractList, java.util.List
    public final Object remove(int i4) {
        a();
        Object objRemove = this.f5986e.remove(i4);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        if (!(objRemove instanceof C0388g)) {
            return new String((byte[]) objRemove, AbstractC0403w.f6139a);
        }
        C0388g c0388g = (C0388g) objRemove;
        c0388g.getClass();
        Charset charset = AbstractC0403w.f6139a;
        if (c0388g.size() == 0) {
            return "";
        }
        return new String(c0388g.f6075e, c0388g.j(), c0388g.size(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        a();
        Object obj2 = this.f5986e.set(i4, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof C0388g)) {
            return new String((byte[]) obj2, AbstractC0403w.f6139a);
        }
        C0388g c0388g = (C0388g) obj2;
        c0388g.getClass();
        Charset charset = AbstractC0403w.f6139a;
        if (c0388g.size() == 0) {
            return "";
        }
        return new String(c0388g.f6075e, c0388g.j(), c0388g.size(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f5986e.size();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public A(ArrayList arrayList) {
        this.f5986e = arrayList;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0383b, java.util.AbstractList, java.util.List
    public final boolean addAll(int i4, Collection collection) {
        a();
        if (collection instanceof B) {
            collection = ((B) collection).f();
        }
        boolean zAddAll = this.f5986e.addAll(i4, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }
}
