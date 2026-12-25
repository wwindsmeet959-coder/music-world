package Q2;

/* JADX INFO: renamed from: Q2.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0163g implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2961e;

    public /* synthetic */ C0163g(int i4, Object obj) {
        this.f2960d = i4;
        this.f2961e = obj;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        Throwable th = (Throwable) obj;
        switch (this.f2960d) {
            case 0:
                ((R2.c) this.f2961e).invoke(th);
                break;
            default:
                ((Y2.h) this.f2961e).b();
                break;
        }
        return p064q2.y.f10150a;
    }
}
