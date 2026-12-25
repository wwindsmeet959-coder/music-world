package androidx.compose.ui.input.key;

import D2.c;
import E2.l;
import E2.m;
import V.p;
import p046m0.f;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
final class KeyInputElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f5859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f5860b;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: D2.c */
    /* JADX WARN: Multi-variable type inference failed */
    public KeyInputElement(c cVar, c cVar2) {
        this.f5859a = cVar;
        this.f5860b = (m) cVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyInputElement)) {
            return false;
        }
        KeyInputElement keyInputElement = (KeyInputElement) obj;
        return l.a(this.f5859a, keyInputElement.f5859a) && l.a(this.f5860b, keyInputElement.f5860b);
    }

    @Override // p077u0.S
    public final p f() {
        f fVar = new f();
        fVar.f8952q = this.f5859a;
        fVar.f8953r = this.f5860b;
        return fVar;
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        f fVar = (f) pVar;
        fVar.f8952q = this.f5859a;
        fVar.f8953r = this.f5860b;
    }

    public final int hashCode() {
        c cVar = this.f5859a;
        int iHashCode = (cVar == null ? 0 : cVar.hashCode()) * 31;
        m mVar = this.f5860b;
        return iHashCode + (mVar != null ? mVar.hashCode() : 0);
    }

    public final String toString() {
        return "KeyInputElement(onKeyEvent=" + this.f5859a + ", onPreKeyEvent=" + this.f5860b + ')';
    }
}
