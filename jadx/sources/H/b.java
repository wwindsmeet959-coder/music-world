package H;

import B.j;
import P0.i;

/* JADX INFO: loaded from: classes.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V.h f1420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V.h f1421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1422c;

    public b(V.h hVar, V.h hVar2, int i4) {
        this.f1420a = hVar;
        this.f1421b = hVar2;
        this.f1422c = i4;
    }

    @Override // H.f
    public final int a(i iVar, long j4, int i4) {
        int iA = this.f1421b.a(0, iVar.a());
        return iVar.f2767b + iA + (-this.f1420a.a(0, i4)) + this.f1422c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f1420a.equals(bVar.f1420a) && this.f1421b.equals(bVar.f1421b) && this.f1422c == bVar.f1422c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1422c) + p046m0.a.a(this.f1421b.f3680a, Float.hashCode(this.f1420a.f3680a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Vertical(menuAlignment=");
        sb.append(this.f1420a);
        sb.append(", anchorAlignment=");
        sb.append(this.f1421b);
        sb.append(", offset=");
        return j.l(sb, this.f1422c, ')');
    }
}
