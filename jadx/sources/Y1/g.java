package Y1;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g implements f, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f5308d;

    public g(List list) {
        this.f5308d = list;
    }

    @Override // Y1.f
    public final boolean apply(Object obj) {
        int i4 = 0;
        while (true) {
            List list = this.f5308d;
            if (i4 >= list.size()) {
                return true;
            }
            if (!((f) list.get(i4)).apply(obj)) {
                return false;
            }
            i4++;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f5308d.equals(((g) obj).f5308d);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5308d.hashCode() + 306654252;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Predicates.and(");
        boolean z3 = true;
        for (Object obj : this.f5308d) {
            if (!z3) {
                sb.append(',');
            }
            sb.append(obj);
            z3 = false;
        }
        sb.append(')');
        return sb.toString();
    }
}
