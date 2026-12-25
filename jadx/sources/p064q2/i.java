package p064q2;

import E2.l;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f10128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f10129e;

    public i(Object obj, Object obj2) {
        this.f10128d = obj;
        this.f10129e = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return l.a(this.f10128d, iVar.f10128d) && l.a(this.f10129e, iVar.f10129e);
    }

    public final int hashCode() {
        Object obj = this.f10128d;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f10129e;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f10128d + ", " + this.f10129e + ')';
    }
}
