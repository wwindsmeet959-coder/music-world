package F;

import J.InterfaceC0102c0;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class v extends E2.m implements D2.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f981f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v(InterfaceC0102c0 interfaceC0102c0, int i4) {
        super(0);
        this.f980e = i4;
        this.f981f = interfaceC0102c0;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f980e) {
            case 0:
                return (C0064h) this.f981f.getValue();
            case 1:
                return new p076u.g((D2.c) this.f981f.getValue());
            case 2:
                return (p076u.i) ((D2.a) this.f981f.getValue()).a();
            case 3:
                InterfaceC0102c0 interfaceC0102c0 = this.f981f;
                if (interfaceC0102c0 != null) {
                    return (List) interfaceC0102c0.getValue();
                }
                return null;
            default:
                Boolean bool = (Boolean) this.f981f.getValue();
                bool.booleanValue();
                return bool;
        }
    }
}
