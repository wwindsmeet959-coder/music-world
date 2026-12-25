package androidx.compose.foundation;

import V.n;
import V.p;
import V.q;
import p057p.H;
import p068s.i;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    static {
        new S() { // from class: androidx.compose.foundation.FocusableKt$FocusableInNonTouchModeElement$1
            public final boolean equals(Object obj) {
                return this == obj;
            }

            @Override // p077u0.S
            public final p f() {
                return new H();
            }

            @Override // p077u0.S
            public final /* bridge */ /* synthetic */ void g(p pVar) {
            }

            public final int hashCode() {
                return System.identityHashCode(this);
            }
        };
    }

    public static final q a(q qVar, boolean z3, i iVar) {
        return qVar.c(z3 ? new FocusableElement(iVar) : n.f3688a);
    }
}
