package Z1;

/* JADX INFO: renamed from: Z1.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0349g0 extends T {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Z f5480e;

    public C0349g0(Z z3) {
        this.f5480e = z3;
    }

    @Override // Z1.T, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f5480e.d(obj);
    }

    @Override // Z1.T
    public final int g(Object[] objArr, int i4) {
        O0 it = this.f5480e.f5445h.values().iterator();
        while (it.hasNext()) {
            i4 = ((T) it.next()).g(objArr, i4);
        }
        return i4;
    }

    @Override // Z1.T
    /* JADX INFO: renamed from: l */
    public final O0 iterator() {
        Z z3 = this.f5480e;
        z3.getClass();
        return new C0345e0(z3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        this.f5480e.getClass();
        return 0;
    }
}
