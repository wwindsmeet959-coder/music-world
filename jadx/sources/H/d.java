package H;

import E2.l;
import G.C0067c;
import G.y;
import P0.i;
import P0.k;
import S0.w;
import java.util.List;
import p053o.AbstractC0649j;
import p067r2.m;

/* JADX INFO: loaded from: classes.dex */
public final class d implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P0.b f1425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final D2.e f1427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f1428e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f1429f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g f1430g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final g f1431h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f1432i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f1433j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f1434k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final h f1435l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final h f1436m;

    public d(long j4, P0.b bVar, C0067c c0067c) {
        int iS = bVar.S(y.f1276a);
        this.f1424a = j4;
        this.f1425b = bVar;
        this.f1426c = iS;
        this.f1427d = c0067c;
        int iS2 = bVar.S(Float.intBitsToFloat((int) (j4 >> 32)));
        V.g gVar = V.b.f3673p;
        this.f1428e = new a(gVar, gVar, iS2);
        V.g gVar2 = V.b.f3675r;
        this.f1429f = new a(gVar2, gVar2, iS2);
        this.f1430g = new g(V.a.f3658c);
        this.f1431h = new g(V.a.f3659d);
        int iS3 = bVar.S(Float.intBitsToFloat((int) (j4 & 4294967295L)));
        V.h hVar = V.b.f3670m;
        V.h hVar2 = V.b.f3672o;
        this.f1432i = new b(hVar, hVar2, iS3);
        this.f1433j = new b(hVar2, hVar, iS3);
        this.f1434k = new b(V.b.f3671n, hVar, iS3);
        this.f1435l = new h(hVar, iS);
        this.f1436m = new h(hVar2, iS);
    }

    @Override // S0.w
    public final long a(i iVar, long j4, k kVar, long j5) {
        int iA;
        int i4;
        int i5 = iVar.f2768c;
        int i6 = iVar.f2766a;
        int iA2 = iVar.a() / 2;
        int i7 = iVar.f2767b;
        int i8 = (int) (j4 >> 32);
        List listU = m.u(this.f1428e, this.f1429f, ((int) (android.support.v4.media.session.b.d(((i5 - i6) / 2) + i6, iA2 + i7) >> 32)) < i8 / 2 ? this.f1430g : this.f1431h);
        int size = listU.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size) {
                iA = 0;
                break;
            }
            int i10 = (int) (j5 >> 32);
            int i11 = size;
            int i12 = i9;
            List list = listU;
            int i13 = i8;
            iA = ((e) listU.get(i9)).a(iVar, j4, i10, kVar);
            if (i12 == m.t(list) || (iA >= 0 && i10 + iA <= i13)) {
                break;
            }
            i9 = i12 + 1;
            size = i11;
            i8 = i13;
            listU = list;
        }
        int i14 = (int) (j4 & 4294967295L);
        int i15 = 0;
        List listU2 = m.u(this.f1432i, this.f1433j, this.f1434k, ((int) (android.support.v4.media.session.b.d(((iVar.f2768c - i6) / 2) + i6, (iVar.a() / 2) + i7) & 4294967295L)) < i14 / 2 ? this.f1435l : this.f1436m);
        int size2 = listU2.size();
        for (int i16 = 0; i16 < size2; i16++) {
            int i17 = (int) (j5 & 4294967295L);
            int iA3 = ((f) listU2.get(i16)).a(iVar, j4, i17);
            if (i16 == m.t(listU2) || (iA3 >= (i4 = this.f1426c) && i17 + iA3 <= i14 - i4)) {
                i15 = iA3;
                break;
            }
        }
        long jD = android.support.v4.media.session.b.d(iA, i15);
        int i18 = (int) (jD >> 32);
        int i19 = (int) (jD & 4294967295L);
        this.f1427d.invoke(iVar, new i(i18, i19, ((int) (j5 >> 32)) + i18, ((int) (j5 & 4294967295L)) + i19));
        return jD;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f1424a == dVar.f1424a && l.a(this.f1425b, dVar.f1425b) && this.f1426c == dVar.f1426c && l.a(this.f1427d, dVar.f1427d);
    }

    public final int hashCode() {
        return this.f1427d.hashCode() + AbstractC0649j.a(this.f1426c, (this.f1425b.hashCode() + (Long.hashCode(this.f1424a) * 31)) * 31, 31);
    }

    public final String toString() {
        return "DropdownMenuPositionProvider(contentOffset=" + ((Object) P0.f.a(this.f1424a)) + ", density=" + this.f1425b + ", verticalMargin=" + this.f1426c + ", onPositionCalculated=" + this.f1427d + ')';
    }
}
