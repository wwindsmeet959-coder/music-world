package V1;

import J.InterfaceC0102c0;
import androidx.media3.extractor.text.ttml.TtmlNode;

/* JADX INFO: renamed from: V1.a3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0211a3 implements D2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f4458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f4459f;

    public /* synthetic */ C0211a3(InterfaceC0102c0 interfaceC0102c0, InterfaceC0102c0 interfaceC0102c1, int i4) {
        this.f4457d = i4;
        this.f4458e = interfaceC0102c0;
        this.f4459f = interfaceC0102c1;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f4457d) {
            case 0:
                p009c0.M m4 = (p009c0.M) obj;
                E2.l.e("$this$graphicsLayer", m4);
                InterfaceC0102c0 interfaceC0102c0 = this.f4458e;
                m4.B(p046m0.d.c(interfaceC0102c0));
                m4.F(p046m0.d.d(this.f4459f));
                m4.i(E1.b.B(((Number) interfaceC0102c0.getValue()).floatValue() / 40.0f, -8.0f, 8.0f));
                break;
            case 1:
                this.f4458e.setValue(Float.valueOf(0.0f));
                this.f4459f.setValue(Float.valueOf(0.0f));
                break;
            default:
                String str = (String) obj;
                E2.l.e("it", str);
                this.f4458e.setValue(N2.o.a1(80, str));
                if (N2.o.b1(str).toString().length() < 2) {
                    this.f4459f.setValue(TtmlNode.COMBINE_ALL);
                }
                break;
        }
        return p064q2.y.f10150a;
    }
}
