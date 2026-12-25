package p067r2;

import F2.a;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class y implements Iterator, a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10575d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f10576e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10577f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10578g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ z f10579h;

    public y(z zVar) {
        this.f10579h = zVar;
        this.f10577f = zVar.a();
        this.f10578g = zVar.f10582f;
    }

    public final boolean a() {
        this.f10575d = 3;
        int i4 = this.f10577f;
        if (i4 == 0) {
            this.f10575d = 2;
        } else {
            z zVar = this.f10579h;
            Object[] objArr = zVar.f10580d;
            int i5 = this.f10578g;
            this.f10576e = objArr[i5];
            this.f10575d = 1;
            this.f10578g = (i5 + 1) % zVar.f10581e;
            this.f10577f = i4 - 1;
        }
        return this.f10575d == 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i4 = this.f10575d;
        if (i4 == 0) {
            return a();
        }
        if (i4 == 1) {
            return true;
        }
        if (i4 == 2) {
            return false;
        }
        throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i4 = this.f10575d;
        if (i4 == 1) {
            this.f10575d = 0;
            return this.f10576e;
        }
        if (i4 == 2 || !a()) {
            throw new NoSuchElementException();
        }
        this.f10575d = 0;
        return this.f10576e;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
