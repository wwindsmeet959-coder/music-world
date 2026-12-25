package androidx.compose.foundation.layout;

import V.p;
import p053o.AbstractC0649j;
import p072t.B;
import p077u0.S;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public final class FillElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f5745b;

    public FillElement(int i4, float f4) {
        this.f5744a = i4;
        this.f5745b = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FillElement)) {
            return false;
        }
        FillElement fillElement = (FillElement) obj;
        return this.f5744a == fillElement.f5744a && this.f5745b == fillElement.f5745b;
    }

    @Override // p077u0.S
    public final p f() {
        B b4 = new B();
        b4.f10735q = this.f5744a;
        b4.f10736r = this.f5745b;
        return b4;
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        B b4 = (B) pVar;
        b4.f10735q = this.f5744a;
        b4.f10736r = this.f5745b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5745b) + (AbstractC0649j.b(this.f5744a) * 31);
    }
}
