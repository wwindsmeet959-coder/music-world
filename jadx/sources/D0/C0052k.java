package D0;

/* JADX INFO: renamed from: D0.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0052k extends AbstractC0053l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H f671b;

    public C0052k(String str, H h4) {
        this.f670a = str;
        this.f671b = h4;
    }

    @Override // D0.AbstractC0053l
    public final H a() {
        return this.f671b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0052k)) {
            return false;
        }
        C0052k c0052k = (C0052k) obj;
        if (!E2.l.a(this.f670a, c0052k.f670a)) {
            return false;
        }
        if (!E2.l.a(this.f671b, c0052k.f671b)) {
            return false;
        }
        c0052k.getClass();
        return E2.l.a(null, null);
    }

    public final int hashCode() {
        int iHashCode = this.f670a.hashCode() * 31;
        H h4 = this.f671b;
        return (iHashCode + (h4 != null ? h4.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return B.j.m(new StringBuilder("LinkAnnotation.Url(url="), this.f670a, ')');
    }
}
