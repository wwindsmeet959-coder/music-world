package Z1;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: renamed from: Z1.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0373x extends x0 implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Y1.d f5526d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x0 f5527e;

    public C0373x(Y1.d dVar, x0 x0Var) {
        this.f5526d = dVar;
        x0Var.getClass();
        this.f5527e = x0Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Y1.d dVar = this.f5526d;
        return this.f5527e.compare(dVar.apply(obj), dVar.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0373x)) {
            return false;
        }
        C0373x c0373x = (C0373x) obj;
        return this.f5526d.equals(c0373x.f5526d) && this.f5527e.equals(c0373x.f5527e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5526d, this.f5527e});
    }

    public final String toString() {
        return this.f5527e + ".onResultOf(" + this.f5526d + ")";
    }
}
