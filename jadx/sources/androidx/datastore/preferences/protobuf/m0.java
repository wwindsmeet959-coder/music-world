package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class m0 extends AbstractList implements B, RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final A f6113d;

    public m0(A a3) {
        this.f6113d = a3;
    }

    @Override // androidx.datastore.preferences.protobuf.B
    public final void c(C0388g c0388g) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.datastore.preferences.protobuf.B
    public final B d() {
        return this;
    }

    @Override // androidx.datastore.preferences.protobuf.B
    public final Object e(int i4) {
        return this.f6113d.f5986e.get(i4);
    }

    @Override // androidx.datastore.preferences.protobuf.B
    public final List f() {
        return Collections.unmodifiableList(this.f6113d.f5986e);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        return (String) this.f6113d.get(i4);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        l0 l0Var = new l0();
        l0Var.f6110d = this.f6113d.iterator();
        return l0Var;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i4) {
        k0 k0Var = new k0();
        k0Var.f6108d = this.f6113d.listIterator(i4);
        return k0Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6113d.size();
    }
}
