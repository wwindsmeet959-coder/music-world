package V1;

import J.InterfaceC0102c0;

/* JADX INFO: renamed from: V1.k3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0261k3 implements D2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S2 f4742e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f4743f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f4744g;

    public /* synthetic */ C0261k3(S2 s3, InterfaceC0102c0 interfaceC0102c0, InterfaceC0102c0 interfaceC0102c1, int i4) {
        this.f4741d = i4;
        this.f4742e = s3;
        this.f4743f = interfaceC0102c0;
        this.f4744g = interfaceC0102c1;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f4741d) {
            case 0:
                InterfaceC0102c0 interfaceC0102c0 = this.f4743f;
                float fAbs = Math.abs(p046m0.d.d(interfaceC0102c0));
                S2 s3 = this.f4742e;
                InterfaceC0102c0 interfaceC0102c1 = this.f4744g;
                if (fAbs > 120.0f && Math.abs(p046m0.d.d(interfaceC0102c0)) > Math.abs(p046m0.d.c(interfaceC0102c1))) {
                    s3.m();
                } else if (p046m0.d.c(interfaceC0102c1) < -130.0f && Math.abs(p046m0.d.c(interfaceC0102c1)) > Math.abs(p046m0.d.d(interfaceC0102c0))) {
                    s3.x();
                } else if (p046m0.d.c(interfaceC0102c1) > 130.0f && Math.abs(p046m0.d.c(interfaceC0102c1)) > Math.abs(p046m0.d.d(interfaceC0102c0))) {
                    s3.L();
                }
                break;
            case 1:
                boolean zBooleanValue = ((Boolean) this.f4743f.getValue()).booleanValue();
                S2 s4 = this.f4742e;
                if (!zBooleanValue) {
                    s4.f4225k.discardStaged((String) this.f4744g.getValue());
                }
                s4.n();
                break;
            default:
                InterfaceC0102c0 interfaceC0102c2 = this.f4743f;
                this.f4742e.f4225k.discardStaged((String) interfaceC0102c2.getValue());
                interfaceC0102c2.setValue(null);
                this.f4744g.setValue(Boolean.TRUE);
                break;
        }
        return p064q2.y.f10150a;
    }
}
