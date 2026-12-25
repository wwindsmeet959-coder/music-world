package androidx.compose.foundation;

import E2.l;
import V.p;
import p057p.W;
import p068s.i;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
final class HoverableElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f5699a;

    public HoverableElement(i iVar) {
        this.f5699a = iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HoverableElement) && l.a(((HoverableElement) obj).f5699a, this.f5699a);
    }

    @Override // p077u0.S
    public final p f() {
        W w3 = new W();
        w3.f9810q = this.f5699a;
        return w3;
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        W w3 = (W) pVar;
        i iVar = w3.f9810q;
        i iVar2 = this.f5699a;
        if (l.a(iVar, iVar2)) {
            return;
        }
        w3.K0();
        w3.f9810q = iVar2;
    }

    public final int hashCode() {
        return this.f5699a.hashCode() * 31;
    }
}
