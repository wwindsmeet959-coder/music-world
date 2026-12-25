package p072t;

import V.p;
import p077u0.i0;

/* JADX INFO: loaded from: classes.dex */
public final class W extends p implements i0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f10818q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f10819r;

    @Override // p077u0.i0
    public final Object m0(Object obj) {
        c0 c0Var = obj instanceof c0 ? (c0) obj : null;
        if (c0Var == null) {
            c0Var = new c0();
        }
        c0Var.f10840a = this.f10818q;
        c0Var.f10841b = this.f10819r;
        return c0Var;
    }
}
