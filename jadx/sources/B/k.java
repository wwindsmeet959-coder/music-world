package B;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f228c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e f229d = null;

    public k(String str, String str2) {
        this.f226a = str;
        this.f227b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return E2.l.a(this.f226a, kVar.f226a) && E2.l.a(this.f227b, kVar.f227b) && this.f228c == kVar.f228c && E2.l.a(this.f229d, kVar.f229d);
    }

    public final int hashCode() {
        int iB = p046m0.a.b(j.b(this.f226a.hashCode() * 31, 31, this.f227b), 31, this.f228c);
        e eVar = this.f229d;
        return iB + (eVar == null ? 0 : eVar.hashCode());
    }

    public final String toString() {
        return "TextSubstitution(layoutCache=" + this.f229d + ", isShowingSubstitution=" + this.f228c + ')';
    }
}
