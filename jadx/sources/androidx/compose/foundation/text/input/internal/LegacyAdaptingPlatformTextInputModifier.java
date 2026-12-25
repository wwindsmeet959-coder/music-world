package androidx.compose.foundation.text.input.internal;

import A.C;
import A.C0011h;
import C.X;
import E2.l;
import V.p;
import p077u0.S;
import p090y.C0914b0;

/* JADX INFO: loaded from: classes.dex */
final class LegacyAdaptingPlatformTextInputModifier extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0011h f5790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0914b0 f5791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final X f5792c;

    public LegacyAdaptingPlatformTextInputModifier(C0011h c0011h, C0914b0 c0914b0, X x3) {
        this.f5790a = c0011h;
        this.f5791b = c0914b0;
        this.f5792c = x3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LegacyAdaptingPlatformTextInputModifier)) {
            return false;
        }
        LegacyAdaptingPlatformTextInputModifier legacyAdaptingPlatformTextInputModifier = (LegacyAdaptingPlatformTextInputModifier) obj;
        return l.a(this.f5790a, legacyAdaptingPlatformTextInputModifier.f5790a) && l.a(this.f5791b, legacyAdaptingPlatformTextInputModifier.f5791b) && l.a(this.f5792c, legacyAdaptingPlatformTextInputModifier.f5792c);
    }

    @Override // p077u0.S
    public final p f() {
        X x3 = this.f5792c;
        return new C(this.f5790a, this.f5791b, x3);
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        C c4 = (C) pVar;
        if (c4.f3701p) {
            c4.f6q.h();
            c4.f6q.k(c4);
        }
        C0011h c0011h = this.f5790a;
        c4.f6q = c0011h;
        if (c4.f3701p) {
            if (c0011h.f85a != null) {
                throw new IllegalStateException("Expected textInputModifierNode to be null");
            }
            c0011h.f85a = c4;
        }
        c4.f7r = this.f5791b;
        c4.f8s = this.f5792c;
    }

    public final int hashCode() {
        return this.f5792c.hashCode() + ((this.f5791b.hashCode() + (this.f5790a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "LegacyAdaptingPlatformTextInputModifier(serviceAdapter=" + this.f5790a + ", legacyTextFieldState=" + this.f5791b + ", textFieldSelectionManager=" + this.f5792c + ')';
    }
}
