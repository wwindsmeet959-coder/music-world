package p053o;

import D2.c;
import E2.m;
import J.C0103d;
import J.C0116j0;
import J.W;

/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n0 f9289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0116j0 f9290b = C0103d.N(null, W.f1975i);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h0 f9291c;

    public b0(h0 h0Var, n0 n0Var, String str) {
        this.f9291c = h0Var;
        this.f9289a = n0Var;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r10v0, resolved type: D2.c */
    /* JADX DEBUG: Multi-variable search result rejected for r9v0, resolved type: D2.c */
    /* JADX WARN: Multi-variable type inference failed */
    public final a0 a(c cVar, c cVar2) {
        C0116j0 c0116j0 = this.f9290b;
        a0 a0Var = (a0) c0116j0.getValue();
        h0 h0Var = this.f9291c;
        if (a0Var == null) {
            Object objInvoke = cVar2.invoke(h0Var.c());
            Object objInvoke2 = cVar2.invoke(h0Var.c());
            n0 n0Var = this.f9289a;
            r rVar = (r) n0Var.f9383a.invoke(objInvoke2);
            rVar.d();
            d0 d0Var = new d0(h0Var, objInvoke, rVar, n0Var);
            a0Var = new a0(this, d0Var, cVar, cVar2);
            c0116j0.setValue(a0Var);
            h0Var.f9354i.add(d0Var);
        }
        a0Var.f9279f = (m) cVar2;
        a0Var.f9278e = (m) cVar;
        a0Var.a(h0Var.f());
        return a0Var;
    }
}
