package Z1;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: Z1.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0375z implements Iterator {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5534d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5535e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5536f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ D f5537g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f5538h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ D f5539i;

    public C0375z(D d4, int i4) {
        this.f5538h = i4;
        this.f5539i = d4;
        this.f5537g = d4;
        this.f5534d = d4.f5390h;
        this.f5535e = d4.isEmpty() ? -1 : 0;
        this.f5536f = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5535e >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object b4;
        D d4 = this.f5537g;
        if (d4.f5390h != this.f5534d) {
            throw new ConcurrentModificationException();
        }
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f5535e;
        this.f5536f = i4;
        switch (this.f5538h) {
            case 0:
                b4 = this.f5539i.i()[i4];
                break;
            case 1:
                b4 = new B(this.f5539i, i4);
                break;
            default:
                b4 = this.f5539i.j()[i4];
                break;
        }
        int i5 = this.f5535e + 1;
        if (i5 >= d4.f5391i) {
            i5 = -1;
        }
        this.f5535e = i5;
        return b4;
    }

    @Override // java.util.Iterator
    public final void remove() {
        D d4 = this.f5537g;
        if (d4.f5390h != this.f5534d) {
            throw new ConcurrentModificationException();
        }
        android.support.v4.media.session.b.B("no calls to next() since the last call to remove()", this.f5536f >= 0);
        this.f5534d += 32;
        d4.remove(d4.i()[this.f5536f]);
        this.f5535e--;
        this.f5536f = -1;
    }
}
