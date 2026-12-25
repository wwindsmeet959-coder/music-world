package androidx.compose.foundation.layout;

import V.i;
import V.p;
import p072t.C0787k;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
final class BoxChildDataElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f5743a;

    public BoxChildDataElement(i iVar) {
        this.f5743a = iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        BoxChildDataElement boxChildDataElement = obj instanceof BoxChildDataElement ? (BoxChildDataElement) obj : null;
        if (boxChildDataElement == null) {
            return false;
        }
        return this.f5743a.equals(boxChildDataElement.f5743a);
    }

    @Override // p077u0.S
    public final p f() {
        C0787k c0787k = new C0787k();
        c0787k.f10871q = this.f5743a;
        return c0787k;
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        ((C0787k) pVar).f10871q = this.f5743a;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (this.f5743a.hashCode() * 31);
    }
}
