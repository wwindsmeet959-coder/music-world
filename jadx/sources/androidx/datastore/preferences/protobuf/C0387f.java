package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0387f extends C0388g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f6066h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f6067i;

    public C0387f(byte[] bArr, int i4, int i5) {
        super(bArr);
        C0388g.g(i4, i4 + i5, bArr.length);
        this.f6066h = i4;
        this.f6067i = i5;
    }

    @Override // androidx.datastore.preferences.protobuf.C0388g
    public final byte a(int i4) {
        int i5 = this.f6067i;
        if (((i5 - (i4 + 1)) | i4) >= 0) {
            return this.f6075e[this.f6066h + i4];
        }
        if (i4 < 0) {
            throw new ArrayIndexOutOfBoundsException(B.j.g(i4, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(p046m0.a.d(i4, i5, "Index > length: ", ", "));
    }

    @Override // androidx.datastore.preferences.protobuf.C0388g
    public final void i(int i4, byte[] bArr) {
        System.arraycopy(this.f6075e, this.f6066h, bArr, 0, i4);
    }

    @Override // androidx.datastore.preferences.protobuf.C0388g
    public final int j() {
        return this.f6066h;
    }

    @Override // androidx.datastore.preferences.protobuf.C0388g
    public final byte k(int i4) {
        return this.f6075e[this.f6066h + i4];
    }

    @Override // androidx.datastore.preferences.protobuf.C0388g
    public final int size() {
        return this.f6067i;
    }
}
