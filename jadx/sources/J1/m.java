package J1;

import H1.n;

/* JADX INFO: loaded from: classes.dex */
public final class m extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f2325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final H1.f f2327c;

    public m(n nVar, String str, H1.f fVar) {
        this.f2325a = nVar;
        this.f2326b = str;
        this.f2327c = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (E2.l.a(this.f2325a, mVar.f2325a) && E2.l.a(this.f2326b, mVar.f2326b) && this.f2327c == mVar.f2327c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f2325a.hashCode() * 31;
        String str = this.f2326b;
        return this.f2327c.hashCode() + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31);
    }
}
