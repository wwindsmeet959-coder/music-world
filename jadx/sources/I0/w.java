package I0;

/* JADX INFO: loaded from: classes.dex */
public final class w implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1766a;

    public w(int i4) {
        this.f1766a = i4;
    }

    @Override // I0.u
    public final float a() {
        return this.f1766a;
    }

    @Override // I0.u
    public final String b() {
        return "wght";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        wVar.getClass();
        return this.f1766a == wVar.f1766a;
    }

    public final int hashCode() {
        return 113071012 + this.f1766a;
    }

    public final String toString() {
        return B.j.l(new StringBuilder("FontVariation.Setting(axisName='wght', value="), this.f1766a, ')');
    }
}
