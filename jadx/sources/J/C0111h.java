package J;

/* JADX INFO: renamed from: J.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0111h extends E2.m implements D2.e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0111h f2010f = new C0111h(2, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0111h f2011g = new C0111h(2, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2012e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0111h(int i4, int i5) {
        super(i4);
        this.f2012e = i5;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2012e) {
            case 0:
                C0127p c0127p = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p.C()) {
                    c0127p.Q();
                }
                break;
            default:
                C0127p c0127p2 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p2.C()) {
                    c0127p2.Q();
                }
                break;
        }
        return p064q2.y.f10150a;
    }
}
