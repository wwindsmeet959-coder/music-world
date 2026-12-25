package V1;

/* JADX INFO: loaded from: classes.dex */
public final class i4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f4656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4657c;

    public i4(String str, Integer num, String str2) {
        E2.l.e("trackId", str);
        this.f4655a = str;
        this.f4656b = num;
        this.f4657c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i4)) {
            return false;
        }
        i4 i4Var = (i4) obj;
        return E2.l.a(this.f4655a, i4Var.f4655a) && E2.l.a(this.f4656b, i4Var.f4656b) && E2.l.a(this.f4657c, i4Var.f4657c);
    }

    public final int hashCode() {
        int iHashCode = this.f4655a.hashCode() * 31;
        Integer num = this.f4656b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f4657c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrackMenuState(trackId=");
        sb.append(this.f4655a);
        sb.append(", queueIndex=");
        sb.append(this.f4656b);
        sb.append(", playlistId=");
        return B.j.n(sb, this.f4657c, ")");
    }
}
