package C;

/* JADX INFO: loaded from: classes.dex */
public final class W extends E2.m implements D2.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ X f420f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ W(X x3, int i4) {
        super(0);
        this.f419e = i4;
        this.f420f = x3;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f419e) {
            case 0:
                X x3 = this.f420f;
                x3.b(true);
                x3.k();
                return p064q2.y.f10150a;
            case 1:
                X x4 = this.f420f;
                x4.d();
                x4.k();
                return p064q2.y.f10150a;
            case 2:
                X x5 = this.f420f;
                x5.l();
                x5.k();
                return p064q2.y.f10150a;
            case 3:
                this.f420f.m();
                return p064q2.y.f10150a;
            case 4:
                this.f420f.l();
                return Boolean.TRUE;
            case 5:
                this.f420f.f(true);
                return Boolean.TRUE;
            case 6:
                this.f420f.b(true);
                return Boolean.TRUE;
            default:
                this.f420f.d();
                return Boolean.TRUE;
        }
    }
}
