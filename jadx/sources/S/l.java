package S;

import A.z;
import I0.C0091h;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p067r2.x;

/* JADX INFO: loaded from: classes.dex */
public final class l implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E2.m f3078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f3079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f3080c;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: D2.c */
    /* JADX WARN: Multi-variable type inference failed */
    public l(Map map, D2.c cVar) {
        this.f3078a = (E2.m) cVar;
        this.f3079b = map != null ? x.t(map) : new LinkedHashMap();
        this.f3080c = new LinkedHashMap();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [D2.c, E2.m] */
    @Override // S.k
    public final boolean a(Object obj) {
        return ((Boolean) this.f3078a.invoke(obj)).booleanValue();
    }

    @Override // S.k
    public final Object b(String str) {
        LinkedHashMap linkedHashMap = this.f3079b;
        List list = (List) linkedHashMap.remove(str);
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (list.size() > 1) {
            linkedHashMap.put(str, list.subList(1, list.size()));
        }
        return list.get(0);
    }

    public final Map c() {
        LinkedHashMap linkedHashMapT = x.t(this.f3079b);
        for (Map.Entry entry : this.f3080c.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.size() == 1) {
                Object objA = ((D2.a) list.get(0)).a();
                if (objA == null) {
                    continue;
                } else {
                    if (!a(objA)) {
                        throw new IllegalStateException(p3.l.C(objA).toString());
                    }
                    linkedHashMapT.put(str, p067r2.m.r(objA));
                }
            } else {
                int size = list.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i4 = 0; i4 < size; i4++) {
                    Object objA2 = ((D2.a) list.get(i4)).a();
                    if (objA2 != null && !a(objA2)) {
                        throw new IllegalStateException(p3.l.C(objA2).toString());
                    }
                    arrayList.add(objA2);
                }
                linkedHashMapT.put(str, arrayList);
            }
        }
        return linkedHashMapT;
    }

    @Override // S.k
    public final C0091h d(String str, z zVar) {
        int length = str.length();
        for (int i4 = 0; i4 < length; i4++) {
            if (!p3.d.K(str.charAt(i4))) {
                LinkedHashMap linkedHashMap = this.f3080c;
                Object arrayList = linkedHashMap.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(str, arrayList);
                }
                ((List) arrayList).add(zVar);
                return new C0091h(this, str, zVar, 7);
            }
        }
        throw new IllegalArgumentException("Registered key is empty or blank");
    }
}
