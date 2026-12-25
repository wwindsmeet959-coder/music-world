package N;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class d extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f2562f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f2563g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public d(Object[] objArr, int i4, int i5) {
        super(i4, i5);
        this.f2563g = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f2562f) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i4 = this.f2558d;
                this.f2558d = i4 + 1;
                return ((Object[]) this.f2563g)[i4];
            default:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.f2558d++;
                return this.f2563g;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f2562f) {
            case 0:
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                int i4 = this.f2558d - 1;
                this.f2558d = i4;
                return ((Object[]) this.f2563g)[i4];
            default:
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                this.f2558d--;
                return this.f2563g;
        }
    }

    public d(int i4, Object obj) {
        super(i4, 1);
        this.f2563g = obj;
    }
}
