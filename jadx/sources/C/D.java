package C;

import p053o.AbstractC0649j;

/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p090y.O f361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f364d;

    public D(p090y.O o4, long j4, int i4, boolean z3) {
        this.f361a = o4;
        this.f362b = j4;
        this.f363c = i4;
        this.f364d = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D)) {
            return false;
        }
        D d4 = (D) obj;
        return this.f361a == d4.f361a && p005b0.c.b(this.f362b, d4.f362b) && this.f363c == d4.f363c && this.f364d == d4.f364d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f364d) + ((AbstractC0649j.b(this.f363c) + p046m0.a.c(this.f361a.hashCode() * 31, this.f362b, 31)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("SelectionHandleInfo(handle=");
        sb.append(this.f361a);
        sb.append(", position=");
        sb.append((Object) p005b0.c.j(this.f362b));
        sb.append(", anchor=");
        int i4 = this.f363c;
        if (i4 == 1) {
            str = "Left";
        } else if (i4 != 2) {
            str = i4 != 3 ? "null" : "Right";
        } else {
            str = "Middle";
        }
        sb.append(str);
        sb.append(", visible=");
        sb.append(this.f364d);
        sb.append(')');
        return sb.toString();
    }
}
