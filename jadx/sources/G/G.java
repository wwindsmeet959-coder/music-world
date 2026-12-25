package G;

/* JADX INFO: loaded from: classes.dex */
public final class G extends E2.m implements D2.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final G f1065f = new G(1, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final G f1066g = new G(1, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1067e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ G(int i4, int i5) {
        super(i4);
        this.f1067e = i5;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        p064q2.y yVar = p064q2.y.f10150a;
        switch (this.f1067e) {
            case 0:
                L2.e[] eVarArr = B0.s.f344a;
                B0.t tVar = B0.q.f328l;
                L2.e eVar = B0.s.f344a[5];
                tVar.a((B0.i) obj, Boolean.TRUE);
                break;
            default:
                break;
        }
        return yVar;
    }
}
