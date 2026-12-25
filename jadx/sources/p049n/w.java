package p049n;

import E2.l;
import java.util.LinkedHashMap;
import java.util.Map;
import p046m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w f9103b = new w(new E(null, null, null, false, null, 63));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w f9104c = new w(new E(null, null, null, true, null, 47));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f9105a;

    public w(E e4) {
        this.f9105a = e4;
    }

    public final w a(w wVar) {
        E e4 = wVar.f9105a;
        E e5 = this.f9105a;
        x xVar = e4.f9025a;
        if (xVar == null) {
            xVar = e5.f9025a;
        }
        C c4 = e4.f9026b;
        if (c4 == null) {
            c4 = e5.f9026b;
        }
        boolean z3 = e4.f9027c || e5.f9027c;
        Map map = e5.f9028d;
        l.e("<this>", map);
        Map map2 = e4.f9028d;
        l.e("map", map2);
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return new w(new E(xVar, c4, null, z3, linkedHashMap));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof w) && l.a(((w) obj).f9105a, this.f9105a);
    }

    public final int hashCode() {
        return this.f9105a.hashCode();
    }

    public final String toString() {
        if (equals(f9103b)) {
            return "ExitTransition.None";
        }
        if (equals(f9104c)) {
            return "ExitTransition.KeepUntilTransitionsFinished";
        }
        StringBuilder sb = new StringBuilder("ExitTransition: \nFade - ");
        E e4 = this.f9105a;
        x xVar = e4.f9025a;
        sb.append(xVar != null ? xVar.toString() : null);
        sb.append(",\nSlide - ");
        C c4 = e4.f9026b;
        sb.append(c4 != null ? c4.toString() : null);
        sb.append(",\nShrink - ");
        a.l(sb, null, ",\nScale - ", null, ",\nKeepUntilTransitionsFinished - ");
        sb.append(e4.f9027c);
        return sb.toString();
    }
}
