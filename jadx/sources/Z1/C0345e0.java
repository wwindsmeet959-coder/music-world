package Z1;

/* JADX INFO: renamed from: Z1.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0345e0 extends O0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final O0 f5471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public O0 f5472e = C0357k0.f5492g;

    public C0345e0(Z z3) {
        this.f5471d = z3.f5445h.values().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5472e.hasNext() || this.f5471d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f5472e.hasNext()) {
            this.f5472e = ((T) this.f5471d.next()).iterator();
        }
        return this.f5472e.next();
    }
}
