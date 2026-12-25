package androidx.compose.foundation;

import B0.f;
import E2.l;
import V.p;
import p057p.C0696w;
import p057p.InterfaceC0679e0;
import p068s.i;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
final class ClickableElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f5684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0679e0 f5685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f5688e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final D2.a f5689f;

    public ClickableElement(i iVar, InterfaceC0679e0 interfaceC0679e0, boolean z3, String str, f fVar, D2.a aVar) {
        this.f5684a = iVar;
        this.f5685b = interfaceC0679e0;
        this.f5686c = z3;
        this.f5687d = str;
        this.f5688e = fVar;
        this.f5689f = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ClickableElement.class != obj.getClass()) {
            return false;
        }
        ClickableElement clickableElement = (ClickableElement) obj;
        return l.a(this.f5684a, clickableElement.f5684a) && l.a(this.f5685b, clickableElement.f5685b) && this.f5686c == clickableElement.f5686c && l.a(this.f5687d, clickableElement.f5687d) && l.a(this.f5688e, clickableElement.f5688e) && this.f5689f == clickableElement.f5689f;
    }

    @Override // p077u0.S
    public final p f() {
        return new C0696w(this.f5684a, this.f5685b, this.f5686c, this.f5687d, this.f5688e, this.f5689f);
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        ((C0696w) pVar).P0(this.f5684a, this.f5685b, this.f5686c, this.f5687d, this.f5688e, this.f5689f);
    }

    public final int hashCode() {
        i iVar = this.f5684a;
        int iHashCode = (iVar != null ? iVar.hashCode() : 0) * 31;
        InterfaceC0679e0 interfaceC0679e0 = this.f5685b;
        int iB = p046m0.a.b((iHashCode + (interfaceC0679e0 != null ? interfaceC0679e0.hashCode() : 0)) * 31, 31, this.f5686c);
        String str = this.f5687d;
        int iHashCode2 = (iB + (str != null ? str.hashCode() : 0)) * 31;
        f fVar = this.f5688e;
        return this.f5689f.hashCode() + ((iHashCode2 + (fVar != null ? Integer.hashCode(fVar.f253a) : 0)) * 31);
    }
}
