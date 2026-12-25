package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0385d implements Iterator {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6057d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0388g f6059f;

    public C0385d(C0388g c0388g) {
        this.f6059f = c0388g;
        this.f6058e = c0388g.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6057d < this.f6058e;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i4 = this.f6057d;
        if (i4 >= this.f6058e) {
            throw new NoSuchElementException();
        }
        this.f6057d = i4 + 1;
        return Byte.valueOf(this.f6059f.k(i4));
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
