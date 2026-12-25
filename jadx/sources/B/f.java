package B;

import D0.C0048g;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0048g f204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0048g f205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f206c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f207d = null;

    public f(C0048g c0048g, C0048g c0048g2) {
        this.f204a = c0048g;
        this.f205b = c0048g2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return E2.l.a(this.f204a, fVar.f204a) && E2.l.a(this.f205b, fVar.f205b) && this.f206c == fVar.f206c && E2.l.a(this.f207d, fVar.f207d);
    }

    public final int hashCode() {
        int iB = p046m0.a.b((this.f205b.hashCode() + (this.f204a.hashCode() * 31)) * 31, 31, this.f206c);
        d dVar = this.f207d;
        return iB + (dVar == null ? 0 : dVar.hashCode());
    }

    public final String toString() {
        return "TextSubstitutionValue(original=" + ((Object) this.f204a) + ", substitution=" + ((Object) this.f205b) + ", isShowingSubstitution=" + this.f206c + ", layoutCache=" + this.f207d + ')';
    }
}
