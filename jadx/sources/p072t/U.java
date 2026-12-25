package p072t;

import B.j;

/* JADX INFO: loaded from: classes.dex */
public final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10815d;

    public U(int i4, int i5, int i6, int i7) {
        this.f10812a = i4;
        this.f10813b = i5;
        this.f10814c = i6;
        this.f10815d = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U)) {
            return false;
        }
        U u4 = (U) obj;
        return this.f10812a == u4.f10812a && this.f10813b == u4.f10813b && this.f10814c == u4.f10814c && this.f10815d == u4.f10815d;
    }

    public final int hashCode() {
        return (((((this.f10812a * 31) + this.f10813b) * 31) + this.f10814c) * 31) + this.f10815d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InsetsValues(left=");
        sb.append(this.f10812a);
        sb.append(", top=");
        sb.append(this.f10813b);
        sb.append(", right=");
        sb.append(this.f10814c);
        sb.append(", bottom=");
        return j.l(sb, this.f10815d, ')');
    }
}
