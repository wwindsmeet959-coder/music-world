package p041l;

import F2.a;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: l.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0626a implements Iterator, a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8728e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8729f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f8730g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f8731h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0626a(int i4) {
        this.f8727d = i4;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f8728e < this.f8727d;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object objG;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f8728e;
        switch (this.f8730g) {
            case 0:
                objG = ((C0630e) this.f8731h).g(i4);
                break;
            case 1:
                objG = ((C0630e) this.f8731h).k(i4);
                break;
            default:
                objG = ((C0631f) this.f8731h).f8745e[i4];
                break;
        }
        this.f8728e++;
        this.f8729f = true;
        return objG;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f8729f) {
            throw new IllegalStateException("Call next() before removing an element.");
        }
        int i4 = this.f8728e - 1;
        this.f8728e = i4;
        switch (this.f8730g) {
            case 0:
                ((C0630e) this.f8731h).i(i4);
                break;
            case 1:
                ((C0630e) this.f8731h).i(i4);
                break;
            default:
                ((C0631f) this.f8731h).a(i4);
                break;
        }
        this.f8727d--;
        this.f8729f = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0626a(C0631f c0631f) {
        this(c0631f.f8746f);
        this.f8730g = 2;
        this.f8731h = c0631f;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0626a(C0630e c0630e, int i4) {
        this(c0630e.f8740f);
        this.f8730g = i4;
        switch (i4) {
            case 1:
                this.f8731h = c0630e;
                this(c0630e.f8740f);
                break;
            default:
                this.f8731h = c0630e;
                break;
        }
    }
}
