package J1;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class d extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f2302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final H1.f f2304c;

    public d(Drawable drawable, boolean z3, H1.f fVar) {
        this.f2302a = drawable;
        this.f2303b = z3;
        this.f2304c = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (E2.l.a(this.f2302a, dVar.f2302a) && this.f2303b == dVar.f2303b && this.f2304c == dVar.f2304c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f2304c.hashCode() + p046m0.a.b(this.f2302a.hashCode() * 31, 31, this.f2303b);
    }
}
