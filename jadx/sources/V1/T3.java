package V1;

import J.InterfaceC0102c0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class T3 implements D2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f4279e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S2 f4280f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p001a0.h f4281g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f4282h;

    public /* synthetic */ T3(String str, S2 s3, p001a0.h hVar, InterfaceC0102c0 interfaceC0102c0, int i4) {
        this.f4278d = i4;
        this.f4279e = str;
        this.f4280f = s3;
        this.f4281g = hVar;
        this.f4282h = interfaceC0102c0;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f4278d) {
            case 0:
                V3.c(this.f4280f, this.f4281g, this.f4282h, this.f4279e);
                break;
            case 1:
                V3.c(this.f4280f, this.f4281g, this.f4282h, this.f4279e);
                break;
            default:
                V3.c(this.f4280f, this.f4281g, this.f4282h, this.f4279e);
                break;
        }
        return p064q2.y.f10150a;
    }
}
