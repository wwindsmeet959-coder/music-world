package C;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends E2.m implements D2.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p061q.n f456f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ X f457g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b0(p061q.n nVar, X x3, int i4) {
        super(0);
        this.f455e = i4;
        this.f456f = nVar;
        this.f457g = x3;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f455e) {
            case 0:
                this.f457g.d();
                this.f456f.f10100a.setValue(p061q.k.f10098a);
                break;
            case 1:
                this.f457g.b(false);
                this.f456f.f10100a.setValue(p061q.k.f10098a);
                break;
            case 2:
                this.f457g.l();
                this.f456f.f10100a.setValue(p061q.k.f10098a);
                break;
            default:
                this.f457g.m();
                this.f456f.f10100a.setValue(p061q.k.f10098a);
                break;
        }
        return p064q2.y.f10150a;
    }
}
