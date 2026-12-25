package D0;

/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B f623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final B f624d;

    public H(B b4, B b5, B b6, B b7) {
        this.f621a = b4;
        this.f622b = b5;
        this.f623c = b6;
        this.f624d = b7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof H)) {
            return false;
        }
        H h4 = (H) obj;
        return E2.l.a(this.f621a, h4.f621a) && E2.l.a(this.f622b, h4.f622b) && E2.l.a(this.f623c, h4.f623c) && E2.l.a(this.f624d, h4.f624d);
    }

    public final int hashCode() {
        B b4 = this.f621a;
        int iHashCode = (b4 != null ? b4.hashCode() : 0) * 31;
        B b5 = this.f622b;
        int iHashCode2 = (iHashCode + (b5 != null ? b5.hashCode() : 0)) * 31;
        B b6 = this.f623c;
        int iHashCode3 = (iHashCode2 + (b6 != null ? b6.hashCode() : 0)) * 31;
        B b7 = this.f624d;
        return iHashCode3 + (b7 != null ? b7.hashCode() : 0);
    }
}
