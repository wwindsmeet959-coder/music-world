package D0;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f713a;

    public w(v vVar) {
        this.f713a = vVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        if (!E2.l.a(this.f713a, wVar.f713a)) {
            return false;
        }
        wVar.getClass();
        return E2.l.a(null, null);
    }

    public final int hashCode() {
        v vVar = this.f713a;
        if (vVar != null) {
            return vVar.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return "PlatformTextStyle(spanStyle=null, paragraphSyle=" + this.f713a + ')';
    }
}
