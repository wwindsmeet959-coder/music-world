package B0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p064q2.e f245b;

    public a(String str, p064q2.e eVar) {
        this.f244a = str;
        this.f245b = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return E2.l.a(this.f244a, aVar.f244a) && E2.l.a(this.f245b, aVar.f245b);
    }

    public final int hashCode() {
        String str = this.f244a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        p064q2.e eVar = this.f245b;
        return iHashCode + (eVar != null ? eVar.hashCode() : 0);
    }

    public final String toString() {
        return "AccessibilityAction(label=" + this.f244a + ", action=" + this.f245b + ')';
    }
}
