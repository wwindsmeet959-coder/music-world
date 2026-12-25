package p080v;

import D2.e;
import E2.m;
import S.c;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class L extends m implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final L f11562e = new L(2);

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        N n4 = (N) obj2;
        c cVar = (c) n4.f11567b.getValue();
        if (cVar != null) {
            Iterator it = n4.f11568c.iterator();
            while (it.hasNext()) {
                cVar.c(it.next());
            }
        }
        Map mapC = n4.f11566a.c();
        if (mapC.isEmpty()) {
            return null;
        }
        return mapC;
    }
}
