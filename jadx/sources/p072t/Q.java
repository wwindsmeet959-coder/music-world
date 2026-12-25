package p072t;

import V.g;
import V.p;
import p077u0.i0;

/* JADX INFO: loaded from: classes.dex */
public final class Q extends p implements i0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public g f10802q;

    @Override // p077u0.i0
    public final Object m0(Object obj) {
        c0 c0Var = obj instanceof c0 ? (c0) obj : null;
        if (c0Var == null) {
            c0Var = new c0();
        }
        c0Var.f10842c = new C0800y(this.f10802q);
        return c0Var;
    }
}
