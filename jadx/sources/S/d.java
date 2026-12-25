package S;

import java.util.LinkedHashMap;
import java.util.Map;
import p067r2.x;

/* JADX INFO: loaded from: classes.dex */
public final class d extends E2.m implements D2.e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f3054f = new d(2, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final d f3055g = new d(2, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3056e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(int i4, int i5) {
        super(i4);
        this.f3056e = i5;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f3056e) {
            case 0:
                i iVar = (i) obj2;
                LinkedHashMap linkedHashMapT = x.t(iVar.f3072a);
                for (f fVar : iVar.f3073b.values()) {
                    if (fVar.f3061b) {
                        Map mapC = fVar.f3062c.c();
                        boolean zIsEmpty = mapC.isEmpty();
                        Object obj3 = fVar.f3060a;
                        if (zIsEmpty) {
                            linkedHashMapT.remove(obj3);
                        } else {
                            linkedHashMapT.put(obj3, mapC);
                        }
                    }
                }
                if (linkedHashMapT.isEmpty()) {
                    return null;
                }
                return linkedHashMapT;
            default:
                return obj2;
        }
    }
}
