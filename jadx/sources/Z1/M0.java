package Z1;

/* JADX INFO: loaded from: classes.dex */
public final class M0 extends AbstractC0353i0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient Object f5431g;

    public M0(Object obj) {
        obj.getClass();
        this.f5431g = obj;
    }

    @Override // Z1.AbstractC0353i0, Z1.T
    public final Y a() {
        return Y.t(this.f5431g);
    }

    @Override // Z1.T, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f5431g.equals(obj);
    }

    @Override // Z1.T
    public final int g(Object[] objArr, int i4) {
        objArr[i4] = this.f5431g;
        return i4 + 1;
    }

    @Override // Z1.AbstractC0353i0, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f5431g.hashCode();
    }

    @Override // Z1.T
    public final boolean k() {
        return false;
    }

    @Override // Z1.T
    /* JADX INFO: renamed from: l */
    public final O0 iterator() {
        return new C0361m0(this.f5431g);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.f5431g.toString() + ']';
    }
}
