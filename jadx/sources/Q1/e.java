package Q1;

import E2.l;

/* JADX INFO: loaded from: classes.dex */
public final class e implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f2903a;

    public e(g gVar) {
        this.f2903a = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            if (l.a(this.f2903a, ((e) obj).f2903a)) {
                return true;
            }
        }
        return false;
    }

    @Override // Q1.h
    public final Object f(F1.i iVar) {
        return this.f2903a;
    }

    public final int hashCode() {
        return this.f2903a.hashCode();
    }
}
