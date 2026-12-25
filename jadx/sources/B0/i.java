package B0;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p081v0.K;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Iterable, F2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f284d = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f286f;

    public final Object a(t tVar) {
        Object obj = this.f284d.get(tVar);
        if (obj != null) {
            return obj;
        }
        throw new IllegalStateException("Key not present: " + tVar + " - consider getOrElse or getOrNull");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return E2.l.a(this.f284d, iVar.f284d) && this.f285e == iVar.f285e && this.f286f == iVar.f286f;
    }

    public final void g(t tVar, Object obj) {
        boolean z3 = obj instanceof a;
        LinkedHashMap linkedHashMap = this.f284d;
        if (!z3 || !linkedHashMap.containsKey(tVar)) {
            linkedHashMap.put(tVar, obj);
            return;
        }
        Object obj2 = linkedHashMap.get(tVar);
        E2.l.c("null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>", obj2);
        a aVar = (a) obj2;
        a aVar2 = (a) obj;
        String str = aVar2.f244a;
        if (str == null) {
            str = aVar.f244a;
        }
        p064q2.e eVar = aVar2.f245b;
        if (eVar == null) {
            eVar = aVar.f245b;
        }
        linkedHashMap.put(tVar, new a(str, eVar));
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f286f) + p046m0.a.b(this.f284d.hashCode() * 31, 31, this.f285e);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f284d.entrySet().iterator();
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.f285e) {
            sb.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = "";
        }
        if (this.f286f) {
            sb.append(str);
            sb.append("isClearingSemantics=true");
            str = ", ";
        }
        for (Map.Entry entry : this.f284d.entrySet()) {
            t tVar = (t) entry.getKey();
            Object value = entry.getValue();
            sb.append(str);
            sb.append(tVar.f345a);
            sb.append(" : ");
            sb.append(value);
            str = ", ";
        }
        return K.u(this) + "{ " + ((Object) sb) + " }";
    }
}
