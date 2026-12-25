package Y;

import A.G;
import E2.l;
import E2.w;
import S.h;
import V.p;
import android.view.DragEvent;
import p077u0.AbstractC0807f;
import p077u0.InterfaceC0814m;
import p077u0.p0;

/* JADX INFO: loaded from: classes.dex */
public final class e extends p implements p0, InterfaceC0814m {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public e f5304q;

    @Override // V.p
    public final void B0() {
        this.f5304q = null;
    }

    public final boolean I0(G g4) {
        e eVar = this.f5304q;
        if (eVar == null) {
            return false;
        }
        return eVar.I0(g4);
    }

    public final void J0(G g4) {
        e eVar = this.f5304q;
        if (eVar != null) {
            eVar.J0(g4);
        }
    }

    public final void K0(G g4) {
        e eVar = this.f5304q;
        if (eVar != null) {
            eVar.K0(g4);
        }
        this.f5304q = null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0023  */
    public final void L0(G g4) {
        p0 p0Var;
        e eVar;
        e eVar2 = this.f5304q;
        if (eVar2 != null) {
            DragEvent dragEvent = (DragEvent) g4.f30e;
            if (p3.d.p(eVar2, p000a.a.P(dragEvent.getX(), dragEvent.getY()))) {
                eVar = eVar2;
            } else {
                if (this.f3689d.f3701p) {
                    w wVar = new w();
                    AbstractC0807f.z(this, new h(wVar, this, g4, 1));
                    p0Var = (p0) wVar.f881d;
                } else {
                    p0Var = null;
                }
                eVar = (e) p0Var;
            }
        } else {
            if (this.f3689d.f3701p) {
                p0Var = null;
            } else {
                w wVar2 = new w();
                AbstractC0807f.z(this, new h(wVar2, this, g4, 1));
                p0Var = (p0) wVar2.f881d;
            }
            eVar = (e) p0Var;
        }
        if (eVar != null && eVar2 == null) {
            eVar.J0(g4);
            eVar.L0(g4);
        } else if (eVar == null && eVar2 != null) {
            eVar2.K0(g4);
        } else if (!l.a(eVar, eVar2)) {
            if (eVar != null) {
                eVar.J0(g4);
                eVar.L0(g4);
            }
            if (eVar2 != null) {
                eVar2.K0(g4);
            }
        } else if (eVar != null) {
            eVar.L0(g4);
        }
        this.f5304q = eVar;
    }

    public final void M0(G g4) {
        e eVar = this.f5304q;
        if (eVar != null) {
            eVar.M0(g4);
        }
    }

    @Override // p077u0.p0
    public final Object l() {
        return b.f5301a;
    }
}
