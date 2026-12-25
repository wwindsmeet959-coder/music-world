package p053o;

import E2.l;

/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f9294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f9295b;

    public c0(Object obj, Object obj2) {
        this.f9294a = obj;
        this.f9295b = obj2;
    }

    public final boolean a(Object obj, Object obj2) {
        return obj.equals(this.f9294a) && obj2.equals(this.f9295b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c0) {
            c0 c0Var = (c0) obj;
            if (l.a(this.f9294a, c0Var.f9294a)) {
                if (l.a(this.f9295b, c0Var.f9295b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f9294a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f9295b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }
}
