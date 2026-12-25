package V1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class P1 implements D2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4115d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S2 f4116e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f4117f;

    public /* synthetic */ P1(S2 s3, String str, int i4) {
        this.f4115d = i4;
        this.f4116e = s3;
        this.f4117f = str;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f4115d) {
            case 0:
                this.f4116e.m0("lyricStyle", this.f4117f);
                break;
            case 1:
                this.f4116e.z("artist", this.f4117f);
                break;
            case 2:
                this.f4116e.m0("quality", this.f4117f);
                break;
            case 3:
                this.f4116e.m0("lyricStyle", this.f4117f);
                break;
            default:
                this.f4116e.m0("artworkTransition", this.f4117f);
                break;
        }
        return p064q2.y.f10150a;
    }
}
