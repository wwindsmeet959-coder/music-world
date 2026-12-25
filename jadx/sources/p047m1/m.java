package p047m1;

/* JADX INFO: loaded from: classes.dex */
public final class m implements l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8977d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8978e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8979f = -1;

    public m(int i4) {
        this.f8977d = i4;
    }

    @Override // p047m1.l
    public final Object d() {
        return this;
    }

    @Override // p047m1.l
    public final boolean k(CharSequence charSequence, int i4, int i5, q qVar) {
        int i6 = this.f8977d;
        if (i4 > i6 || i6 >= i5) {
            return i5 <= i6;
        }
        this.f8978e = i4;
        this.f8979f = i5;
        return false;
    }
}
