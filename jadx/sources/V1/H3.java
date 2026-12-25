package V1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H3 implements D2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d.i f3906e;

    public /* synthetic */ H3(d.i iVar, int i4) {
        this.f3905d = i4;
        this.f3906e = iVar;
    }

    @Override // D2.a
    public final Object a() throws Exception {
        switch (this.f3905d) {
            case 0:
                p022g.c cVar = p022g.c.f7968a;
                p018f.h hVar = new p018f.h();
                hVar.f7781a = cVar;
                this.f3906e.o(hVar);
                break;
            case 1:
                this.f3906e.o("ar-music-library.json");
                break;
            default:
                this.f3906e.o(new String[]{"application/json", "text/plain", "*/*"});
                break;
        }
        return p064q2.y.f10150a;
    }
}
