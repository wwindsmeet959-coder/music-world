package h3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import p013d1.S;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f8202c = new f(p067r2.l.b0(new ArrayList()), null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f8203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S f8204b;

    public f(Set set, S s3) {
        this.f8203a = set;
        this.f8204b = s3;
    }

    public final void a(String str, D2.a aVar) {
        E2.l.e("hostname", str);
        Iterator it = this.f8203a.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (E2.l.a(fVar.f8203a, this.f8203a) && E2.l.a(fVar.f8204b, this.f8204b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f8203a.hashCode() + 1517) * 41;
        S s3 = this.f8204b;
        return iHashCode + (s3 != null ? s3.hashCode() : 0);
    }
}
