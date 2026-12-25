package V1;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class R0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f4154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f4155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f4157e;

    public R0(String str, List list, List list2, String str2, String str3) {
        E2.l.e("status", str);
        E2.l.e("latestIds", list);
        E2.l.e("trendingIds", list2);
        E2.l.e("trendingLabel", str2);
        this.f4153a = str;
        this.f4154b = list;
        this.f4155c = list2;
        this.f4156d = str2;
        this.f4157e = str3;
    }

    public final String a() {
        return this.f4156d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof R0)) {
            return false;
        }
        R0 r0 = (R0) obj;
        return E2.l.a(this.f4153a, r0.f4153a) && E2.l.a(this.f4154b, r0.f4154b) && E2.l.a(this.f4155c, r0.f4155c) && E2.l.a(this.f4156d, r0.f4156d) && E2.l.a(this.f4157e, r0.f4157e);
    }

    public final int hashCode() {
        int iB = B.j.b(B.j.c(this.f4155c, B.j.c(this.f4154b, this.f4153a.hashCode() * 31, 31), 31), 31, this.f4156d);
        String str = this.f4157e;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HomeFeedState(status=");
        sb.append(this.f4153a);
        sb.append(", latestIds=");
        sb.append(this.f4154b);
        sb.append(", trendingIds=");
        sb.append(this.f4155c);
        sb.append(", trendingLabel=");
        sb.append(this.f4156d);
        sb.append(", error=");
        return B.j.n(sb, this.f4157e, ")");
    }
}
