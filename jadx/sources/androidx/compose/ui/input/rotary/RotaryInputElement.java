package androidx.compose.ui.input.rotary;

import E2.l;
import V.p;
import p077u0.S;
import p081v0.C0884m;

/* JADX INFO: loaded from: classes.dex */
final class RotaryInputElement extends S {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RotaryInputElement)) {
            return false;
        }
        ((RotaryInputElement) obj).getClass();
        Object obj2 = C0884m.f11955h;
        return obj2.equals(obj2) && l.a(null, null);
    }

    @Override // p077u0.S
    public final p f() {
        p062q0.a aVar = new p062q0.a();
        aVar.f10103q = C0884m.f11955h;
        return aVar;
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        ((p062q0.a) pVar).f10103q = C0884m.f11955h;
    }

    public final int hashCode() {
        return C0884m.f11955h.hashCode() * 31;
    }

    public final String toString() {
        return "RotaryInputElement(onRotaryScrollEvent=" + C0884m.f11955h + ", onPreRotaryScrollEvent=null)";
    }
}
