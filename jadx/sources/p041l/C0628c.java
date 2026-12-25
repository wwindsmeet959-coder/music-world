package p041l;

import E2.l;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: l.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0628c implements Iterator, Map.Entry {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8734e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8735f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0630e f8736g;

    public C0628c(C0630e c0630e) {
        this.f8736g = c0630e;
        this.f8733d = c0630e.f8740f - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.f8735f) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        int i4 = this.f8734e;
        C0630e c0630e = this.f8736g;
        return l.a(key, c0630e.g(i4)) && l.a(entry.getValue(), c0630e.k(this.f8734e));
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.f8735f) {
            return this.f8736g.g(this.f8734e);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f8735f) {
            return this.f8736g.k(this.f8734e);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f8734e < this.f8733d;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.f8735f) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        int i4 = this.f8734e;
        C0630e c0630e = this.f8736g;
        Object objG = c0630e.g(i4);
        Object objK = c0630e.k(this.f8734e);
        return (objG == null ? 0 : objG.hashCode()) ^ (objK != null ? objK.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f8734e++;
        this.f8735f = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f8735f) {
            throw new IllegalStateException();
        }
        this.f8736g.i(this.f8734e);
        this.f8734e--;
        this.f8733d--;
        this.f8735f = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.f8735f) {
            return this.f8736g.j(this.f8734e, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
