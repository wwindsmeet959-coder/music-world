package androidx.compose.foundation.layout;

import V.p;
import p072t.W;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
public final class LayoutWeightElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f5746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5747b;

    public LayoutWeightElement(float f4, boolean z3) {
        this.f5746a = f4;
        this.f5747b = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        LayoutWeightElement layoutWeightElement = obj instanceof LayoutWeightElement ? (LayoutWeightElement) obj : null;
        if (layoutWeightElement == null) {
            return false;
        }
        return this.f5746a == layoutWeightElement.f5746a && this.f5747b == layoutWeightElement.f5747b;
    }

    @Override // p077u0.S
    public final p f() {
        W w3 = new W();
        w3.f10818q = this.f5746a;
        w3.f10819r = this.f5747b;
        return w3;
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        W w3 = (W) pVar;
        w3.f10818q = this.f5746a;
        w3.f10819r = this.f5747b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f5747b) + (Float.hashCode(this.f5746a) * 31);
    }
}
