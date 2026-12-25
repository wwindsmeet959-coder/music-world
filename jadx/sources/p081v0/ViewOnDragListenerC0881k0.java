package p081v0;

import A.G;
import E2.s;
import V.p;
import Y.a;
import Y.c;
import Y.d;
import Y.e;
import android.view.DragEvent;
import android.view.View;
import androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1;
import p041l.C0626a;
import p041l.C0631f;
import p077u0.AbstractC0807f;
import p077u0.S;
import p077u0.o0;

/* JADX INFO: renamed from: v0.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnDragListenerC0881k0 implements View.OnDragListener, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f11945a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0631f f11946b = new C0631f(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DragAndDropModifierOnDragListener$modifier$1 f11947c = new S() { // from class: androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1
        public final boolean equals(Object obj) {
            return obj == this;
        }

        @Override // p077u0.S
        public final p f() {
            return this.f5876a.f11945a;
        }

        @Override // p077u0.S
        public final /* bridge */ /* synthetic */ void g(p pVar) {
        }

        public final int hashCode() {
            return this.f5876a.f11945a.hashCode();
        }
    };

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        G g4 = new G(17, dragEvent);
        int action = dragEvent.getAction();
        e eVar = this.f11945a;
        o0 o0Var = o0.f11359d;
        switch (action) {
            case 1:
                s sVar = new s();
                c cVar = new c(g4, eVar, sVar);
                if (cVar.invoke(eVar) == o0Var) {
                    AbstractC0807f.z(eVar, cVar);
                }
                boolean z3 = sVar.f877d;
                C0631f c0631f = this.f11946b;
                c0631f.getClass();
                C0626a c0626a = new C0626a(c0631f);
                while (c0626a.hasNext()) {
                    ((e) c0626a.next()).M0(g4);
                }
                return z3;
            case 2:
                eVar.L0(g4);
                return false;
            case 3:
                return eVar.I0(g4);
            case 4:
                d dVar = new d(1);
                if (dVar.invoke(eVar) != o0Var) {
                    return false;
                }
                AbstractC0807f.z(eVar, dVar);
                return false;
            case 5:
                eVar.J0(g4);
                return false;
            case 6:
                eVar.K0(g4);
                return false;
            default:
                return false;
        }
    }
}
