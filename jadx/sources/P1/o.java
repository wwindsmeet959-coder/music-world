package P1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import p067r2.u;

/* JADX INFO: loaded from: classes.dex */
public final class o implements Iterable, F2.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final o f2875e = new o(u.f10571d);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f2876d;

    public o(Map map) {
        this.f2876d = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o) {
            if (E2.l.a(this.f2876d, ((o) obj).f2876d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f2876d.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Map map = this.f2876d;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (entry.getValue() != null) {
                throw new ClassCastException();
            }
            arrayList.add(new p064q2.i(str, null));
        }
        return arrayList.iterator();
    }

    public final String toString() {
        return "Parameters(entries=" + this.f2876d + ')';
    }
}
