package V1;

import J.InterfaceC0102c0;
import java.util.List;

/* JADX INFO: renamed from: V1.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0267m implements D2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f4764e;

    public /* synthetic */ C0267m(InterfaceC0102c0 interfaceC0102c0, int i4) {
        this.f4763d = i4;
        this.f4764e = interfaceC0102c0;
    }

    @Override // D2.a
    public final Object a() {
        p064q2.y yVar = p064q2.y.f10150a;
        InterfaceC0102c0 interfaceC0102c0 = this.f4764e;
        switch (this.f4763d) {
            case 0:
                List list = AbstractC0287q.f4856a;
                interfaceC0102c0.setValue("");
                break;
            case 1:
                interfaceC0102c0.setValue(Boolean.TRUE);
                break;
            case 2:
                interfaceC0102c0.setValue(Boolean.FALSE);
                break;
            case 3:
                interfaceC0102c0.setValue(Boolean.valueOf(!((Boolean) interfaceC0102c0.getValue()).booleanValue()));
                break;
            case 4:
                interfaceC0102c0.setValue("");
                break;
            case 5:
                interfaceC0102c0.setValue("");
                break;
            case 6:
                interfaceC0102c0.setValue(Boolean.TRUE);
                break;
            case 7:
                interfaceC0102c0.setValue(Boolean.FALSE);
                break;
            case 8:
                interfaceC0102c0.setValue(Boolean.valueOf(!p000a.a.J(interfaceC0102c0)));
                break;
            case 9:
                interfaceC0102c0.setValue(Boolean.FALSE);
                break;
            case 10:
                interfaceC0102c0.setValue("playlists");
                break;
            case 11:
                interfaceC0102c0.setValue("root");
                break;
            case 12:
                interfaceC0102c0.setValue(null);
                break;
            case 13:
                interfaceC0102c0.setValue(Boolean.FALSE);
                break;
            case 14:
                interfaceC0102c0.setValue(Boolean.TRUE);
                break;
            case 15:
                interfaceC0102c0.setValue(null);
                break;
            case 16:
                interfaceC0102c0.setValue("delete");
                break;
            default:
                interfaceC0102c0.setValue("reset");
                break;
        }
        return yVar;
    }
}
