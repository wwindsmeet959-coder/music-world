package p086x;

import P0.b;
import P0.k;
import p005b0.e;
import p005b0.f;
import p009c0.F;
import p009c0.G;
import p009c0.H;
import p009c0.P;
import p3.l;

/* JADX INFO: loaded from: classes.dex */
public final class d implements P {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f12232d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f12233e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f12234f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f12235g;

    public d(a aVar, a aVar2, a aVar3, a aVar4) {
        this.f12232d = aVar;
        this.f12233e = aVar2;
        this.f12234f = aVar3;
        this.f12235g = aVar4;
    }

    public static d a(d dVar, b bVar, b bVar2, b bVar3, int i4) {
        a aVar = bVar;
        if ((i4 & 1) != 0) {
            aVar = dVar.f12232d;
        }
        a aVar2 = dVar.f12233e;
        a aVar3 = bVar2;
        if ((i4 & 4) != 0) {
            aVar3 = dVar.f12234f;
        }
        dVar.getClass();
        return new d(aVar, aVar2, aVar3, bVar3);
    }

    @Override // p009c0.P
    public final H c(long j4, k kVar, b bVar) {
        float fA = this.f12232d.a(j4, bVar);
        float fA2 = this.f12233e.a(j4, bVar);
        float fA3 = this.f12234f.a(j4, bVar);
        float fA4 = this.f12235g.a(j4, bVar);
        float fD = f.d(j4);
        float f4 = fA + fA4;
        if (f4 > fD) {
            float f5 = fD / f4;
            fA *= f5;
            fA4 *= f5;
        }
        float f6 = fA2 + fA3;
        if (f6 > fD) {
            float f7 = fD / f6;
            fA2 *= f7;
            fA3 *= f7;
        }
        if (fA < 0.0f || fA2 < 0.0f || fA3 < 0.0f || fA4 < 0.0f) {
            throw new IllegalArgumentException(("Corner size in Px can't be negative(topStart = " + fA + ", topEnd = " + fA2 + ", bottomEnd = " + fA3 + ", bottomStart = " + fA4 + ")!").toString());
        }
        if (fA + fA2 + fA3 + fA4 == 0.0f) {
            return new F(android.support.v4.media.session.b.k(0L, j4));
        }
        p005b0.d dVarK = android.support.v4.media.session.b.k(0L, j4);
        k kVar2 = k.f2771d;
        float f8 = kVar == kVar2 ? fA : fA2;
        long jF = l.f(f8, f8);
        if (kVar == kVar2) {
            fA = fA2;
        }
        long jF2 = l.f(fA, fA);
        float f9 = kVar == kVar2 ? fA3 : fA4;
        long jF3 = l.f(f9, f9);
        if (kVar != kVar2) {
            fA4 = fA3;
        }
        return new G(new e(dVarK.f7062a, dVarK.f7063b, dVarK.f7064c, dVarK.f7065d, jF, jF2, jF3, l.f(fA4, fA4)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (!E2.l.a(this.f12232d, dVar.f12232d)) {
            return false;
        }
        if (!E2.l.a(this.f12233e, dVar.f12233e)) {
            return false;
        }
        if (E2.l.a(this.f12234f, dVar.f12234f)) {
            return E2.l.a(this.f12235g, dVar.f12235g);
        }
        return false;
    }

    public final int hashCode() {
        return this.f12235g.hashCode() + ((this.f12234f.hashCode() + ((this.f12233e.hashCode() + (this.f12232d.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.f12232d + ", topEnd = " + this.f12233e + ", bottomEnd = " + this.f12234f + ", bottomStart = " + this.f12235g + ')';
    }
}
