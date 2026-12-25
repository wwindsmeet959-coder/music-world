package V1;

import J.C0110g0;
import J.InterfaceC0102c0;

/* JADX INFO: renamed from: V1.l3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0266l3 implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4760d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f4761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f4762f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C0266l3(InterfaceC0102c0 interfaceC0102c0, InterfaceC0102c0 interfaceC0102c1) {
        this.f4761e = interfaceC0102c0;
        this.f4762f = interfaceC0102c1;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        p054o0.s sVar = (p054o0.s) obj;
        switch (this.f4760d) {
            case 0:
                p005b0.c cVar = (p005b0.c) obj2;
                sVar.a();
                InterfaceC0102c0 interfaceC0102c0 = this.f4761e;
                interfaceC0102c0.setValue(Float.valueOf(p005b0.c.d(cVar.f7060a) + p046m0.d.c(interfaceC0102c0)));
                InterfaceC0102c0 interfaceC0102c1 = this.f4762f;
                interfaceC0102c1.setValue(Float.valueOf(p005b0.c.e(cVar.f7060a) + p046m0.d.d(interfaceC0102c1)));
                break;
            default:
                ((Float) obj2).getClass();
                sVar.a();
                this.f4761e.setValue(Float.valueOf(E1.b.B(p005b0.c.d(sVar.f9490c) / ((C0110g0) this.f4762f).f(), 0.0f, 1.0f)));
                break;
        }
        return p064q2.y.f10150a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ C0266l3(C0110g0 c0110g0, InterfaceC0102c0 interfaceC0102c0) {
        this.f4762f = c0110g0;
        this.f4761e = interfaceC0102c0;
    }
}
