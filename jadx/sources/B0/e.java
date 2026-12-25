package B0;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f250c = new e(new K2.a(0.0f, 0.0f));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K2.a f251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f252b = 0;

    public e(K2.a aVar) {
        this.f251a = aVar;
        if (Float.isNaN(0.0f)) {
            throw new IllegalArgumentException("current must not be NaN");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        eVar.getClass();
        return this.f251a.equals(eVar.f251a) && this.f252b == eVar.f252b;
    }

    public final int hashCode() {
        return ((this.f251a.hashCode() + (Float.hashCode(0.0f) * 31)) * 31) + this.f252b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProgressBarRangeInfo(current=0.0, range=");
        sb.append(this.f251a);
        sb.append(", steps=");
        return B.j.l(sb, this.f252b, ')');
    }
}
