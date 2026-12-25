package P0;

import p053o.AbstractC0649j;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f2765e = new i(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2769d;

    public i(int i4, int i5, int i6, int i7) {
        this.f2766a = i4;
        this.f2767b = i5;
        this.f2768c = i6;
        this.f2769d = i7;
    }

    public final int a() {
        return this.f2769d - this.f2767b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f2766a == iVar.f2766a && this.f2767b == iVar.f2767b && this.f2768c == iVar.f2768c && this.f2769d == iVar.f2769d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2769d) + AbstractC0649j.a(this.f2768c, AbstractC0649j.a(this.f2767b, Integer.hashCode(this.f2766a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IntRect.fromLTRB(");
        sb.append(this.f2766a);
        sb.append(", ");
        sb.append(this.f2767b);
        sb.append(", ");
        sb.append(this.f2768c);
        sb.append(", ");
        return B.j.l(sb, this.f2769d, ')');
    }
}
