package V1;

/* JADX INFO: loaded from: classes.dex */
public final class h4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4639c;

    public h4(long j4, String str, String str2) {
        E2.l.e("message", str);
        E2.l.e("tone", str2);
        this.f4637a = j4;
        this.f4638b = str;
        this.f4639c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h4)) {
            return false;
        }
        h4 h4Var = (h4) obj;
        return this.f4637a == h4Var.f4637a && E2.l.a(this.f4638b, h4Var.f4638b) && E2.l.a(this.f4639c, h4Var.f4639c);
    }

    public final int hashCode() {
        return this.f4639c.hashCode() + B.j.b(Long.hashCode(this.f4637a) * 31, 31, this.f4638b);
    }

    public final String toString() {
        return "ToastMsg(id=" + this.f4637a + ", message=" + this.f4638b + ", tone=" + this.f4639c + ")";
    }
}
