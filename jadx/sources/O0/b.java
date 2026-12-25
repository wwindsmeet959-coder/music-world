package O0;

import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p009c0.N;

/* JADX INFO: loaded from: classes.dex */
public final class b implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N f2683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f2684b;

    public b(N n4, float f4) {
        this.f2683a = n4;
        this.f2684b = f4;
    }

    @Override // O0.l
    public final float a() {
        return this.f2684b;
    }

    @Override // O0.l
    public final long b() {
        int i4 = C0518u.f7300i;
        return C0518u.f7299h;
    }

    @Override // O0.l
    public final AbstractC0514p c() {
        return this.f2683a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return E2.l.a(this.f2683a, bVar.f2683a) && Float.compare(this.f2684b, bVar.f2684b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2684b) + (this.f2683a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BrushStyle(value=");
        sb.append(this.f2683a);
        sb.append(", alpha=");
        return p046m0.a.f(sb, this.f2684b, ')');
    }
}
