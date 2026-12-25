package C;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends E2.m implements D2.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f470e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ D2.a f471f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d0(D2.a aVar, int i4) {
        super(1);
        this.f470e = i4;
        this.f471f = aVar;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f470e) {
            case 0:
                return new p005b0.c(((p005b0.c) this.f471f.a()).f7060a);
            default:
                this.f471f.a();
                return p064q2.y.f10150a;
        }
    }
}
