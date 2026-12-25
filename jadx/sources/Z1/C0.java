package Z1;

/* JADX INFO: loaded from: classes.dex */
public final class C0 extends AbstractC0353i0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient AbstractC0341c0 f5383g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient D0 f5384h;

    public C0(AbstractC0341c0 abstractC0341c0, D0 d4) {
        this.f5383g = abstractC0341c0;
        this.f5384h = d4;
    }

    @Override // Z1.AbstractC0353i0, Z1.T
    public final Y a() {
        return this.f5384h;
    }

    @Override // Z1.T, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f5383g.get(obj) != null;
    }

    @Override // Z1.T
    public final int g(Object[] objArr, int i4) {
        return this.f5384h.g(objArr, i4);
    }

    @Override // Z1.T
    public final boolean k() {
        return true;
    }

    @Override // Z1.T
    /* JADX INFO: renamed from: l */
    public final O0 iterator() {
        return this.f5384h.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f5383g.size();
    }
}
