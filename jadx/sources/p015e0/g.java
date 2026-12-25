package p015e0;

import E2.l;
import p009c0.AbstractC0514p;
import p046m0.a;
import p053o.AbstractC0649j;

/* JADX INFO: loaded from: classes.dex */
public final class g extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f7685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7688e;

    public g(int i4, int i5, float f4, float f5, int i6) {
        f5 = (i6 & 2) != 0 ? 4.0f : f5;
        i4 = (i6 & 4) != 0 ? 0 : i4;
        i5 = (i6 & 8) != 0 ? 0 : i5;
        this.f7685b = f4;
        this.f7686c = f5;
        this.f7687d = i4;
        this.f7688e = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f7685b == gVar.f7685b && this.f7686c == gVar.f7686c && AbstractC0514p.r(this.f7687d, gVar.f7687d) && AbstractC0514p.s(this.f7688e, gVar.f7688e) && l.a(null, null);
    }

    public final int hashCode() {
        return AbstractC0649j.a(this.f7688e, AbstractC0649j.a(this.f7687d, a.a(this.f7686c, Float.hashCode(this.f7685b) * 31, 31), 31), 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Stroke(width=");
        sb.append(this.f7685b);
        sb.append(", miter=");
        sb.append(this.f7686c);
        sb.append(", cap=");
        int i4 = this.f7687d;
        String str2 = "Unknown";
        if (AbstractC0514p.r(i4, 0)) {
            str = "Butt";
        } else if (AbstractC0514p.r(i4, 1)) {
            str = "Round";
        } else {
            str = AbstractC0514p.r(i4, 2) ? "Square" : "Unknown";
        }
        sb.append((Object) str);
        sb.append(", join=");
        int i5 = this.f7688e;
        if (AbstractC0514p.s(i5, 0)) {
            str2 = "Miter";
        } else if (AbstractC0514p.s(i5, 1)) {
            str2 = "Round";
        } else if (AbstractC0514p.s(i5, 2)) {
            str2 = "Bevel";
        }
        sb.append((Object) str2);
        sb.append(", pathEffect=null)");
        return sb.toString();
    }
}
