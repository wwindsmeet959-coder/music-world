package D0;

/* JADX INFO: renamed from: D0.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0051j extends AbstractC0053l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H f669b;

    public C0051j(String str, H h4) {
        this.f668a = str;
        this.f669b = h4;
    }

    @Override // D0.AbstractC0053l
    public final H a() {
        return this.f669b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0051j)) {
            return false;
        }
        C0051j c0051j = (C0051j) obj;
        if (!E2.l.a(this.f668a, c0051j.f668a)) {
            return false;
        }
        if (!E2.l.a(this.f669b, c0051j.f669b)) {
            return false;
        }
        c0051j.getClass();
        return E2.l.a(null, null);
    }

    public final int hashCode() {
        int iHashCode = this.f668a.hashCode() * 31;
        H h4 = this.f669b;
        return (iHashCode + (h4 != null ? h4.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return B.j.m(new StringBuilder("LinkAnnotation.Clickable(tag="), this.f668a, ')');
    }
}
