package P1;

import java.util.Map;
import p067r2.u;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q f2884b = new q(u.f10571d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f2885a;

    public q(Map map) {
        this.f2885a = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q) {
            if (E2.l.a(this.f2885a, ((q) obj).f2885a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f2885a.hashCode();
    }

    public final String toString() {
        return "Tags(tags=" + this.f2885a + ')';
    }
}
