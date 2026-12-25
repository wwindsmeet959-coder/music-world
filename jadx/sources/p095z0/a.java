package p095z0;

import B.j;
import E2.l;
import p031i0.C0621f;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0621f f12716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12717b;

    public a(C0621f c0621f, int i4) {
        this.f12716a = c0621f;
        this.f12717b = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.a(this.f12716a, aVar.f12716a) && this.f12717b == aVar.f12717b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f12717b) + (this.f12716a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageVectorEntry(imageVector=");
        sb.append(this.f12716a);
        sb.append(", configFlags=");
        return j.l(sb, this.f12717b, ')');
    }
}
