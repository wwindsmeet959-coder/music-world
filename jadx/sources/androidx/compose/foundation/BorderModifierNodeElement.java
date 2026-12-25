package androidx.compose.foundation;

import E2.l;
import V.p;
import p009c0.AbstractC0514p;
import p057p.C0693t;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
public final class BorderModifierNodeElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f5681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC0514p f5682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p086x.d f5683c;

    public BorderModifierNodeElement(float f4, AbstractC0514p abstractC0514p, p086x.d dVar) {
        this.f5681a = f4;
        this.f5682b = abstractC0514p;
        this.f5683c = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BorderModifierNodeElement)) {
            return false;
        }
        BorderModifierNodeElement borderModifierNodeElement = (BorderModifierNodeElement) obj;
        return P0.e.a(this.f5681a, borderModifierNodeElement.f5681a) && this.f5682b.equals(borderModifierNodeElement.f5682b) && l.a(this.f5683c, borderModifierNodeElement.f5683c);
    }

    @Override // p077u0.S
    public final p f() {
        return new C0693t(this.f5681a, this.f5682b, this.f5683c);
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        C0693t c0693t = (C0693t) pVar;
        float f4 = c0693t.f9961t;
        float f5 = this.f5681a;
        boolean zA = P0.e.a(f4, f5);
        Z.c cVar = c0693t.f9964w;
        if (!zA) {
            c0693t.f9961t = f5;
            cVar.I0();
        }
        AbstractC0514p abstractC0514p = c0693t.f9962u;
        AbstractC0514p abstractC0514p2 = this.f5682b;
        if (!l.a(abstractC0514p, abstractC0514p2)) {
            c0693t.f9962u = abstractC0514p2;
            cVar.I0();
        }
        p086x.d dVar = c0693t.f9963v;
        p086x.d dVar2 = this.f5683c;
        if (l.a(dVar, dVar2)) {
            return;
        }
        c0693t.f9963v = dVar2;
        cVar.I0();
    }

    public final int hashCode() {
        return this.f5683c.hashCode() + ((this.f5682b.hashCode() + (Float.hashCode(this.f5681a) * 31)) * 31);
    }

    public final String toString() {
        return "BorderModifierNodeElement(width=" + ((Object) P0.e.b(this.f5681a)) + ", brush=" + this.f5682b + ", shape=" + this.f5683c + ')';
    }
}
