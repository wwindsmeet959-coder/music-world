package X0;

import B.j;
import android.graphics.Insets;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f5234e = new c(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5238d;

    public c(int i4, int i5, int i6, int i7) {
        this.f5235a = i4;
        this.f5236b = i5;
        this.f5237c = i6;
        this.f5238d = i7;
    }

    public static c a(c cVar, c cVar2) {
        return b(Math.max(cVar.f5235a, cVar2.f5235a), Math.max(cVar.f5236b, cVar2.f5236b), Math.max(cVar.f5237c, cVar2.f5237c), Math.max(cVar.f5238d, cVar2.f5238d));
    }

    public static c b(int i4, int i5, int i6, int i7) {
        return (i4 == 0 && i5 == 0 && i6 == 0 && i7 == 0) ? f5234e : new c(i4, i5, i6, i7);
    }

    public static c c(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets d() {
        return b.a(this.f5235a, this.f5236b, this.f5237c, this.f5238d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return this.f5238d == cVar.f5238d && this.f5235a == cVar.f5235a && this.f5237c == cVar.f5237c && this.f5236b == cVar.f5236b;
    }

    public final int hashCode() {
        return (((((this.f5235a * 31) + this.f5236b) * 31) + this.f5237c) * 31) + this.f5238d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Insets{left=");
        sb.append(this.f5235a);
        sb.append(", top=");
        sb.append(this.f5236b);
        sb.append(", right=");
        sb.append(this.f5237c);
        sb.append(", bottom=");
        return j.l(sb, this.f5238d, '}');
    }
}
