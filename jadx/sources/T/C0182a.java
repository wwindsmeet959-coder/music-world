package T;

/* JADX INFO: renamed from: T.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0182a extends E2.m implements D2.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3252e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ D2.c f3253f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ D2.c f3254g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0182a(D2.c cVar, D2.c cVar2, int i4) {
        super(1);
        this.f3252e = i4;
        this.f3253f = cVar;
        this.f3254g = cVar2;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        int i4;
        switch (this.f3252e) {
            case 0:
                n nVar = (n) obj;
                synchronized (p.f3300b) {
                    i4 = p.f3302d;
                    p.f3302d = i4 + 1;
                }
                return new C0185d(i4, nVar, this.f3253f, this.f3254g);
            case 1:
                this.f3253f.invoke(obj);
                this.f3254g.invoke(obj);
                return p064q2.y.f10150a;
            default:
                this.f3253f.invoke(obj);
                this.f3254g.invoke(obj);
                return p064q2.y.f10150a;
        }
    }
}
