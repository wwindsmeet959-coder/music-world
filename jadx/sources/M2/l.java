package M2;

import A.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p067r2.t;

/* JADX INFO: loaded from: classes.dex */
public abstract class l extends m {
    public static Object e0(g gVar) {
        f fVar = new f(gVar);
        if (fVar.hasNext()) {
            return fVar.next();
        }
        return null;
    }

    public static j f0(Object obj, D2.c cVar) {
        return obj == null ? e.f2535a : new i(new z(12, obj), cVar);
    }

    public static g g0(j jVar, D2.c cVar) {
        return new g(0, new i(jVar, cVar));
    }

    public static List h0(j jVar) {
        Iterator it = jVar.iterator();
        if (!it.hasNext()) {
            return t.f10570d;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return p016e1.f.l(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
