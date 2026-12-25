package androidx.compose.ui.input.pointer;

import E2.w;
import V.p;
import p054o0.C0665a;
import p054o0.l;
import p054o0.m;
import p077u0.AbstractC0807f;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
public final class PointerHoverIconModifierElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0665a f5861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5862b;

    public PointerHoverIconModifierElement(C0665a c0665a, boolean z3) {
        this.f5861a = c0665a;
        this.f5862b = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PointerHoverIconModifierElement)) {
            return false;
        }
        PointerHoverIconModifierElement pointerHoverIconModifierElement = (PointerHoverIconModifierElement) obj;
        return this.f5861a.equals(pointerHoverIconModifierElement.f5861a) && this.f5862b == pointerHoverIconModifierElement.f5862b;
    }

    @Override // p077u0.S
    public final p f() {
        C0665a c0665a = this.f5861a;
        m mVar = new m();
        mVar.f9479q = c0665a;
        mVar.f9480r = this.f5862b;
        return mVar;
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        m mVar = (m) pVar;
        C0665a c0665a = mVar.f9479q;
        C0665a c0665a2 = this.f5861a;
        if (!c0665a.equals(c0665a2)) {
            mVar.f9479q = c0665a2;
            if (mVar.f9481s) {
                mVar.J0();
            }
        }
        boolean z3 = mVar.f9480r;
        boolean z4 = this.f5862b;
        if (z3 != z4) {
            mVar.f9480r = z4;
            if (z4) {
                if (mVar.f9481s) {
                    mVar.I0();
                    return;
                }
                return;
            }
            boolean z5 = mVar.f9481s;
            if (z5 && z5) {
                if (!z4) {
                    w wVar = new w();
                    AbstractC0807f.z(mVar, new l(wVar, 1));
                    m mVar2 = (m) wVar.f881d;
                    if (mVar2 != null) {
                        mVar = mVar2;
                    }
                }
                mVar.I0();
            }
        }
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f5862b) + (this.f5861a.f9447b * 31);
    }

    public final String toString() {
        return "PointerHoverIconModifierElement(icon=" + this.f5861a + ", overrideDescendants=" + this.f5862b + ')';
    }
}
