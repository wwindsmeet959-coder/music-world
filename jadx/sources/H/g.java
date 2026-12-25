package H;

import P0.i;
import P0.k;

/* JADX INFO: loaded from: classes.dex */
public final class g implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V.e f1437a;

    public g(V.e eVar) {
        this.f1437a = eVar;
    }

    @Override // H.e
    public final int a(i iVar, long j4, int i4, k kVar) {
        int i5 = (int) (j4 >> 32);
        if (i4 >= i5) {
            return Math.round((1 + (kVar != k.f2771d ? 0.0f * (-1) : 0.0f)) * ((i5 - i4) / 2.0f));
        }
        return E1.b.C(this.f1437a.a(i4, i5, kVar), 0, i5 - i4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            return this.f1437a.equals(((g) obj).f1437a);
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(0) + (Float.hashCode(this.f1437a.f3677a) * 31);
    }

    public final String toString() {
        return "Horizontal(alignment=" + this.f1437a + ", margin=0)";
    }
}
