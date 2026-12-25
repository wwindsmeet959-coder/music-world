package androidx.compose.foundation.layout;

import P0.e;
import V.p;
import p072t.Y;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
final class PaddingElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f5750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f5751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f5752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f5753d;

    public PaddingElement(float f4, float f5, float f6, float f7) {
        this.f5750a = f4;
        this.f5751b = f5;
        this.f5752c = f6;
        this.f5753d = f7;
        if ((f4 < 0.0f && !e.a(f4, Float.NaN)) || ((f5 < 0.0f && !e.a(f5, Float.NaN)) || ((f6 < 0.0f && !e.a(f6, Float.NaN)) || (f7 < 0.0f && !e.a(f7, Float.NaN))))) {
            throw new IllegalArgumentException("Padding must be non-negative");
        }
    }

    public final boolean equals(Object obj) {
        PaddingElement paddingElement = obj instanceof PaddingElement ? (PaddingElement) obj : null;
        return paddingElement != null && e.a(this.f5750a, paddingElement.f5750a) && e.a(this.f5751b, paddingElement.f5751b) && e.a(this.f5752c, paddingElement.f5752c) && e.a(this.f5753d, paddingElement.f5753d);
    }

    @Override // p077u0.S
    public final p f() {
        Y y3 = new Y();
        y3.f10823q = this.f5750a;
        y3.f10824r = this.f5751b;
        y3.f10825s = this.f5752c;
        y3.f10826t = this.f5753d;
        y3.f10827u = true;
        return y3;
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        Y y3 = (Y) pVar;
        y3.f10823q = this.f5750a;
        y3.f10824r = this.f5751b;
        y3.f10825s = this.f5752c;
        y3.f10826t = this.f5753d;
        y3.f10827u = true;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + p046m0.a.a(this.f5753d, p046m0.a.a(this.f5752c, p046m0.a.a(this.f5751b, Float.hashCode(this.f5750a) * 31, 31), 31), 31);
    }
}
