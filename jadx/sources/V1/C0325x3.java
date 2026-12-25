package V1;

import J.InterfaceC0102c0;
import java.util.List;

/* JADX INFO: renamed from: V1.x3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0325x3 implements D2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f5036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f5037e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f5038f;

    public /* synthetic */ C0325x3(String str, InterfaceC0102c0 interfaceC0102c0, int i4) {
        this.f5036d = i4;
        this.f5037e = str;
        this.f5038f = interfaceC0102c0;
    }

    @Override // D2.a
    public final Object a() {
        p064q2.y yVar = p064q2.y.f10150a;
        String str = this.f5037e;
        InterfaceC0102c0 interfaceC0102c0 = this.f5038f;
        switch (this.f5036d) {
            case 0:
                interfaceC0102c0.setValue(str);
                break;
            case 1:
                interfaceC0102c0.setValue(p067r2.l.P((List) interfaceC0102c0.getValue(), str));
                break;
            default:
                List list = V3.f4327a;
                interfaceC0102c0.setValue(str);
                break;
        }
        return yVar;
    }
}
