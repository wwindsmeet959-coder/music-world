package I0;

/* JADX INFO: loaded from: classes.dex */
public final class v implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1765a;

    public v(float f4) {
        this.f1765a = f4;
    }

    @Override // I0.u
    public final float a() {
        return this.f1765a;
    }

    @Override // I0.u
    public final String b() {
        return "ital";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        vVar.getClass();
        return this.f1765a == vVar.f1765a;
    }

    public final int hashCode() {
        return Float.hashCode(this.f1765a) + 100522026;
    }

    public final String toString() {
        return p046m0.a.f(new StringBuilder("FontVariation.Setting(axisName='ital', value="), this.f1765a, ')');
    }
}
