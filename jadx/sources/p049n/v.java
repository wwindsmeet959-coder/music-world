package p049n;

import E2.l;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final v f9101b = new v(new E(null, null, null, false, null, 63));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f9102a;

    public v(E e4) {
        this.f9102a = e4;
    }

    public final v a(v vVar) {
        E e4 = vVar.f9102a;
        E e5 = this.f9102a;
        x xVar = e4.f9025a;
        if (xVar == null) {
            xVar = e5.f9025a;
        }
        C c4 = e4.f9026b;
        if (c4 == null) {
            c4 = e5.f9026b;
        }
        Map map = e5.f9028d;
        l.e("<this>", map);
        Map map2 = e4.f9028d;
        l.e("map", map2);
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return new v(new E(xVar, c4, null, false, linkedHashMap, 16));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof v) && l.a(((v) obj).f9102a, this.f9102a);
    }

    public final int hashCode() {
        return this.f9102a.hashCode();
    }

    public final String toString() {
        if (equals(f9101b)) {
            return "EnterTransition.None";
        }
        StringBuilder sb = new StringBuilder("EnterTransition: \nFade - ");
        E e4 = this.f9102a;
        x xVar = e4.f9025a;
        sb.append(xVar != null ? xVar.toString() : null);
        sb.append(",\nSlide - ");
        C c4 = e4.f9026b;
        sb.append(c4 != null ? c4.toString() : null);
        sb.append(",\nShrink - ");
        sb.append((String) null);
        sb.append(",\nScale - ");
        sb.append((String) null);
        return sb.toString();
    }
}
