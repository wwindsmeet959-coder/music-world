package Z1;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: Z1.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0361m0 extends O0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f5502d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5503e;

    public C0361m0(Object obj) {
        this.f5502d = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f5503e;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f5503e) {
            throw new NoSuchElementException();
        }
        this.f5503e = true;
        return this.f5502d;
    }
}
