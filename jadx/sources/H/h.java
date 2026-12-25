package H;

import B.j;
import P0.i;

/* JADX INFO: loaded from: classes.dex */
public final class h implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V.h f1438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1439b;

    public h(V.h hVar, int i4) {
        this.f1438a = hVar;
        this.f1439b = i4;
    }

    @Override // H.f
    public final int a(i iVar, long j4, int i4) {
        int i5 = (int) (j4 & 4294967295L);
        int i6 = this.f1439b;
        if (i4 < i5 - (i6 * 2)) {
            return E1.b.C(this.f1438a.a(i4, i5), i6, (i5 - i6) - i4);
        }
        return Math.round((1 + 0.0f) * ((i5 - i4) / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f1438a.equals(hVar.f1438a) && this.f1439b == hVar.f1439b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1439b) + (Float.hashCode(this.f1438a.f3680a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Vertical(alignment=");
        sb.append(this.f1438a);
        sb.append(", margin=");
        return j.l(sb, this.f1439b, ')');
    }
}
