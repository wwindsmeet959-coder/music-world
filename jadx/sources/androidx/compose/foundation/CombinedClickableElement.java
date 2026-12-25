package androidx.compose.foundation;

import B0.f;
import E2.l;
import V.p;
import p054o0.C;
import p057p.A;
import p068s.i;
import p077u0.AbstractC0807f;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
final class CombinedClickableElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f5690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f5693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final D2.a f5694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f5695f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final D2.a f5696g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final D2.a f5697h;

    public CombinedClickableElement(i iVar, boolean z3, String str, f fVar, D2.a aVar, String str2, D2.a aVar2, D2.a aVar3) {
        this.f5690a = iVar;
        this.f5691b = z3;
        this.f5692c = str;
        this.f5693d = fVar;
        this.f5694e = aVar;
        this.f5695f = str2;
        this.f5696g = aVar2;
        this.f5697h = aVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || CombinedClickableElement.class != obj.getClass()) {
            return false;
        }
        CombinedClickableElement combinedClickableElement = (CombinedClickableElement) obj;
        return l.a(this.f5690a, combinedClickableElement.f5690a) && l.a(null, null) && this.f5691b == combinedClickableElement.f5691b && l.a(this.f5692c, combinedClickableElement.f5692c) && l.a(this.f5693d, combinedClickableElement.f5693d) && this.f5694e == combinedClickableElement.f5694e && l.a(this.f5695f, combinedClickableElement.f5695f) && this.f5696g == combinedClickableElement.f5696g && this.f5697h == combinedClickableElement.f5697h;
    }

    @Override // p077u0.S
    public final p f() {
        A a3 = new A(this.f5690a, null, this.f5691b, this.f5692c, this.f5693d, this.f5694e);
        a3.f9730K = this.f5695f;
        a3.f9731L = this.f5696g;
        a3.f9732M = this.f5697h;
        return a3;
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        boolean z3;
        C c4;
        A a3 = (A) pVar;
        String str = a3.f9730K;
        String str2 = this.f5695f;
        if (!l.a(str, str2)) {
            a3.f9730K = str2;
            AbstractC0807f.p(a3);
        }
        boolean z4 = a3.f9731L == null;
        D2.a aVar = this.f5696g;
        if (z4 != (aVar == null)) {
            a3.N0();
            AbstractC0807f.p(a3);
            z3 = true;
        } else {
            z3 = false;
        }
        a3.f9731L = aVar;
        boolean z5 = a3.f9732M == null;
        D2.a aVar2 = this.f5697h;
        if (z5 != (aVar2 == null)) {
            z3 = true;
        }
        a3.f9732M = aVar2;
        boolean z6 = a3.f9888w;
        boolean z7 = this.f5691b;
        boolean z8 = z6 != z7 ? true : z3;
        a3.P0(this.f5690a, null, z7, this.f5692c, this.f5693d, this.f5694e);
        if (!z8 || (c4 = a3.f9877A) == null) {
            return;
        }
        c4.K0();
    }

    public final int hashCode() {
        i iVar = this.f5690a;
        int iB = p046m0.a.b((iVar != null ? iVar.hashCode() : 0) * 961, 31, this.f5691b);
        String str = this.f5692c;
        int iHashCode = (iB + (str != null ? str.hashCode() : 0)) * 31;
        f fVar = this.f5693d;
        int iHashCode2 = (this.f5694e.hashCode() + ((iHashCode + (fVar != null ? Integer.hashCode(fVar.f253a) : 0)) * 31)) * 31;
        String str2 = this.f5695f;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        D2.a aVar = this.f5696g;
        int iHashCode4 = (iHashCode3 + (aVar != null ? aVar.hashCode() : 0)) * 31;
        D2.a aVar2 = this.f5697h;
        return iHashCode4 + (aVar2 != null ? aVar2.hashCode() : 0);
    }
}
