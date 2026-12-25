package O;

/* JADX INFO: loaded from: classes.dex */
public final class o extends n {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f2680g;

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f2680g) {
            case 0:
                int i4 = this.f2679f;
                this.f2679f = i4 + 2;
                Object[] objArr = this.f2677d;
                return new a(objArr[i4], objArr[i4 + 1]);
            case 1:
                int i5 = this.f2679f;
                this.f2679f = i5 + 2;
                return this.f2677d[i5];
            default:
                int i6 = this.f2679f;
                this.f2679f = i6 + 2;
                return this.f2677d[i6 + 1];
        }
    }
}
