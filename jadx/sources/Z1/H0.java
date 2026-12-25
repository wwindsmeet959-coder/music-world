package Z1;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class H0 extends x0 implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x0 f5420d;

    public H0(x0 x0Var) {
        this.f5420d = x0Var;
    }

    @Override // Z1.x0
    public final x0 a() {
        return this.f5420d;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f5420d.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof H0) {
            return this.f5420d.equals(((H0) obj).f5420d);
        }
        return false;
    }

    public final int hashCode() {
        return -this.f5420d.hashCode();
    }

    public final String toString() {
        return this.f5420d + ".reverse()";
    }
}
