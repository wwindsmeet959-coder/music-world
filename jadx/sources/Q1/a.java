package Q1;

/* JADX INFO: loaded from: classes.dex */
public final class a extends android.support.v4.media.session.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2896i;

    public a(int i4) {
        this.f2896i = i4;
        if (i4 <= 0) {
            throw new IllegalArgumentException("px must be > 0.");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            if (this.f2896i == ((a) obj).f2896i) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f2896i;
    }

    public final String toString() {
        return String.valueOf(this.f2896i);
    }
}
