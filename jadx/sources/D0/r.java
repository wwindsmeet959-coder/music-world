package D0;

import p053o.AbstractC0649j;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L0.d f699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f701c;

    public r(L0.d dVar, int i4, int i5) {
        this.f699a = dVar;
        this.f700b = i4;
        this.f701c = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f699a.equals(rVar.f699a) && this.f700b == rVar.f700b && this.f701c == rVar.f701c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f701c) + AbstractC0649j.a(this.f700b, this.f699a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphIntrinsicInfo(intrinsics=");
        sb.append(this.f699a);
        sb.append(", startIndex=");
        sb.append(this.f700b);
        sb.append(", endIndex=");
        return B.j.l(sb, this.f701c, ')');
    }
}
