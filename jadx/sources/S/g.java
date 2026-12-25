package S;

import J.I;
import J.InterfaceC0102c0;
import V1.S2;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class g implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3065c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f3066d;

    public /* synthetic */ g(Object obj, Object obj2, Object obj3, int i4) {
        this.f3063a = i4;
        this.f3064b = obj;
        this.f3065c = obj2;
        this.f3066d = obj3;
    }

    @Override // J.I
    public final void a() {
        String str;
        switch (this.f3063a) {
            case 0:
                i iVar = (i) this.f3065c;
                Map map = iVar.f3072a;
                f fVar = (f) this.f3064b;
                if (fVar.f3061b) {
                    Map mapC = fVar.f3062c.c();
                    boolean zIsEmpty = mapC.isEmpty();
                    Object obj = fVar.f3060a;
                    if (zIsEmpty) {
                        map.remove(obj);
                    } else {
                        map.put(obj, mapC);
                    }
                }
                iVar.f3073b.remove(this.f3066d);
                break;
            default:
                if (!((Boolean) ((InterfaceC0102c0) this.f3064b).getValue()).booleanValue() && (str = (String) ((InterfaceC0102c0) this.f3065c).getValue()) != null) {
                    ((S2) this.f3066d).f4225k.discardStaged(str);
                    break;
                }
                break;
        }
    }
}
