package androidx.compose.foundation;

import E2.l;
import V.p;
import p057p.C0677d0;
import p057p.InterfaceC0679e0;
import p068s.i;
import p077u0.InterfaceC0814m;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
final class IndicationModifierElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f5700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0679e0 f5701b;

    public IndicationModifierElement(i iVar, InterfaceC0679e0 interfaceC0679e0) {
        this.f5700a = iVar;
        this.f5701b = interfaceC0679e0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IndicationModifierElement)) {
            return false;
        }
        IndicationModifierElement indicationModifierElement = (IndicationModifierElement) obj;
        return l.a(this.f5700a, indicationModifierElement.f5700a) && l.a(this.f5701b, indicationModifierElement.f5701b);
    }

    @Override // p077u0.S
    public final p f() {
        InterfaceC0814m interfaceC0814mB = this.f5701b.b(this.f5700a);
        C0677d0 c0677d0 = new C0677d0();
        c0677d0.f9843s = interfaceC0814mB;
        c0677d0.I0(interfaceC0814mB);
        return c0677d0;
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        C0677d0 c0677d0 = (C0677d0) pVar;
        InterfaceC0814m interfaceC0814mB = this.f5701b.b(this.f5700a);
        c0677d0.J0(c0677d0.f9843s);
        c0677d0.f9843s = interfaceC0814mB;
        c0677d0.I0(interfaceC0814mB);
    }

    public final int hashCode() {
        return this.f5701b.hashCode() + (this.f5700a.hashCode() * 31);
    }
}
