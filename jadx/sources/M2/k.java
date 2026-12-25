package M2;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Iterator, p079u2.d, F2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f2550e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p079u2.d f2551f;

    public final RuntimeException a() {
        int i4 = this.f2549d;
        if (i4 == 4) {
            return new NoSuchElementException();
        }
        if (i4 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f2549d);
    }

    public final void b(Object obj, w2.h hVar) {
        this.f2550e = obj;
        this.f2549d = 3;
        this.f2551f = hVar;
    }

    @Override // p079u2.d
    public final p079u2.i getContext() {
        return p079u2.j.f11434d;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i4;
        while (true) {
            i4 = this.f2549d;
            if (i4 != 0) {
                break;
            }
            this.f2549d = 5;
            p079u2.d dVar = this.f2551f;
            E2.l.b(dVar);
            this.f2551f = null;
            dVar.resumeWith(y.f10150a);
        }
        if (i4 == 1) {
            E2.l.b(null);
            throw null;
        }
        if (i4 == 2 || i4 == 3) {
            return true;
        }
        if (i4 == 4) {
            return false;
        }
        throw a();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i4 = this.f2549d;
        if (i4 == 0 || i4 == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i4 == 2) {
            this.f2549d = 1;
            E2.l.b(null);
            throw null;
        }
        if (i4 != 3) {
            throw a();
        }
        this.f2549d = 0;
        Object obj = this.f2550e;
        this.f2550e = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // p079u2.d
    public final void resumeWith(Object obj) {
        p064q2.a.e(obj);
        this.f2549d = 4;
    }
}
