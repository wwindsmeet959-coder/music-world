package J;

/* JADX INFO: loaded from: classes.dex */
public final class U0 extends E2.m implements D2.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1960e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p041l.D f1961f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ U0(p041l.D d4, int i4) {
        super(1);
        this.f1960e = i4;
        this.f1961f = d4;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f1960e) {
            case 0:
                if (obj instanceof T.z) {
                    ((T.z) obj).e(4);
                }
                this.f1961f.a(obj);
                return p064q2.y.f10150a;
            default:
                return obj == this.f1961f ? "(this)" : String.valueOf(obj);
        }
    }
}
