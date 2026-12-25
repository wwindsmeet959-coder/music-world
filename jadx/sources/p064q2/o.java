package p064q2;

import E2.l;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class o implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f10138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f10139e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f10140f;

    public o(Object obj, Object obj2, Object obj3) {
        this.f10138d = obj;
        this.f10139e = obj2;
        this.f10140f = obj3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return l.a(this.f10138d, oVar.f10138d) && l.a(this.f10139e, oVar.f10139e) && l.a(this.f10140f, oVar.f10140f);
    }

    public final int hashCode() {
        Object obj = this.f10138d;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f10139e;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.f10140f;
        return iHashCode2 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f10138d + ", " + this.f10139e + ", " + this.f10140f + ')';
    }
}
