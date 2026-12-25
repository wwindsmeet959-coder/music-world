package V1;

import J.InterfaceC0102c0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D3 implements D2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3792d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f3793e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S2 f3794f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f3795g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ D3(InterfaceC0102c0 interfaceC0102c0, InterfaceC0102c0 interfaceC0102c1, S2 s3) {
        this.f3793e = interfaceC0102c0;
        this.f3795g = interfaceC0102c1;
        this.f3794f = s3;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f3792d) {
            case 0:
                E2.l.e("$this$DisposableEffect", (J.J) obj);
                return new S.g(this.f3793e, (InterfaceC0102c0) this.f3795g, this.f3794f, 1);
            default:
                E2.l.e("$this$KeyboardActions", (p090y.Y) obj);
                InterfaceC0102c0 interfaceC0102c0 = this.f3793e;
                V3.c(this.f3794f, (p001a0.h) this.f3795g, interfaceC0102c0, (String) interfaceC0102c0.getValue());
                return p064q2.y.f10150a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ D3(InterfaceC0102c0 interfaceC0102c0, S2 s3, p001a0.h hVar) {
        this.f3793e = interfaceC0102c0;
        this.f3794f = s3;
        this.f3795g = hVar;
    }
}
