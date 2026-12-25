package p067r2;

import E2.l;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f10574b;

    public w(int i4, Object obj) {
        this.f10573a = i4;
        this.f10574b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.f10573a == wVar.f10573a && l.a(this.f10574b, wVar.f10574b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f10573a) * 31;
        Object obj = this.f10574b;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return "IndexedValue(index=" + this.f10573a + ", value=" + this.f10574b + ')';
    }
}
