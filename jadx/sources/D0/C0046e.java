package D0;

import p053o.AbstractC0649j;

/* JADX INFO: renamed from: D0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0046e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f653c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f654d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0046e(Object obj, int i4, int i5, String str) {
        this.f651a = obj;
        this.f652b = i4;
        this.f653c = i5;
        this.f654d = str;
        if (i4 > i5) {
            throw new IllegalArgumentException("Reversed range is not supported");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0046e)) {
            return false;
        }
        C0046e c0046e = (C0046e) obj;
        return E2.l.a(this.f651a, c0046e.f651a) && this.f652b == c0046e.f652b && this.f653c == c0046e.f653c && E2.l.a(this.f654d, c0046e.f654d);
    }

    public final int hashCode() {
        Object obj = this.f651a;
        return this.f654d.hashCode() + AbstractC0649j.a(this.f653c, AbstractC0649j.a(this.f652b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Range(item=");
        sb.append(this.f651a);
        sb.append(", start=");
        sb.append(this.f652b);
        sb.append(", end=");
        sb.append(this.f653c);
        sb.append(", tag=");
        return B.j.m(sb, this.f654d, ')');
    }

    public C0046e(Object obj, int i4, int i5) {
        this(obj, i4, i5, "");
    }
}
