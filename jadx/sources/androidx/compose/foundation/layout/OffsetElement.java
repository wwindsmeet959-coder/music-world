package androidx.compose.foundation.layout;

import P0.e;
import V.p;
import p072t.X;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
final class OffsetElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f5748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f5749b;

    public OffsetElement(float f4, float f5) {
        this.f5748a = f4;
        this.f5749b = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        OffsetElement offsetElement = obj instanceof OffsetElement ? (OffsetElement) obj : null;
        if (offsetElement == null) {
            return false;
        }
        return e.a(this.f5748a, offsetElement.f5748a) && e.a(this.f5749b, offsetElement.f5749b);
    }

    @Override // p077u0.S
    public final p f() {
        X x3 = new X();
        x3.f10820q = this.f5748a;
        x3.f10821r = this.f5749b;
        x3.f10822s = true;
        return x3;
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        X x3 = (X) pVar;
        x3.f10820q = this.f5748a;
        x3.f10821r = this.f5749b;
        x3.f10822s = true;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + p046m0.a.a(this.f5749b, Float.hashCode(this.f5748a) * 31, 31);
    }

    public final String toString() {
        return "OffsetModifierElement(x=" + ((Object) e.b(this.f5748a)) + ", y=" + ((Object) e.b(this.f5749b)) + ", rtlAware=true)";
    }
}
