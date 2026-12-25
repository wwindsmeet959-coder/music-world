package O;

/* JADX INFO: loaded from: classes.dex */
public final class p extends n {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g f2681g;

    public p(g gVar) {
        this.f2681g = gVar;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i4 = this.f2679f;
        this.f2679f = i4 + 2;
        Object[] objArr = this.f2677d;
        return new b(this.f2681g, objArr[i4], objArr[i4 + 1]);
    }
}
