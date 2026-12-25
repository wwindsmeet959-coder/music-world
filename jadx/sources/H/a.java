package H;

import B.j;
import P0.i;
import P0.k;

/* JADX INFO: loaded from: classes.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V.g f1417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V.g f1418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1419c;

    public a(V.g gVar, V.g gVar2, int i4) {
        this.f1417a = gVar;
        this.f1418b = gVar2;
        this.f1419c = i4;
    }

    @Override // H.e
    public final int a(i iVar, long j4, int i4, k kVar) {
        int i5 = iVar.f2768c;
        int i6 = iVar.f2766a;
        int iA = this.f1418b.a(0, i5 - i6, kVar);
        int i7 = -this.f1417a.a(0, i4, kVar);
        k kVar2 = k.f2771d;
        int i8 = this.f1419c;
        if (kVar != kVar2) {
            i8 = -i8;
        }
        return i6 + iA + i7 + i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f1417a.equals(aVar.f1417a) && this.f1418b.equals(aVar.f1418b) && this.f1419c == aVar.f1419c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1419c) + p046m0.a.a(this.f1418b.f3679a, Float.hashCode(this.f1417a.f3679a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Horizontal(menuAlignment=");
        sb.append(this.f1417a);
        sb.append(", anchorAlignment=");
        sb.append(this.f1418b);
        sb.append(", offset=");
        return j.l(sb, this.f1419c, ')');
    }
}
