package p053o;

import D2.c;
import E2.m;
import J.X0;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements X0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d0 f9277d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m f9278e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public m f9279f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b0 f9280g;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: D2.c */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: D2.c */
    /* JADX WARN: Multi-variable type inference failed */
    public a0(b0 b0Var, d0 d0Var, c cVar, c cVar2) {
        this.f9280g = b0Var;
        this.f9277d = d0Var;
        this.f9278e = (m) cVar;
        this.f9279f = (m) cVar2;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [D2.c, E2.m] */
    /* JADX WARN: Type inference failed for: r1v4, types: [D2.c, E2.m] */
    /* JADX WARN: Type inference failed for: r1v5, types: [D2.c, E2.m] */
    /* JADX WARN: Type inference failed for: r3v1, types: [D2.c, E2.m] */
    public final void a(c0 c0Var) {
        Object objInvoke = this.f9279f.invoke(c0Var.f9295b);
        boolean zG = this.f9280g.f9291c.g();
        d0 d0Var = this.f9277d;
        if (zG) {
            d0Var.g(this.f9279f.invoke(c0Var.f9294a), objInvoke, (InterfaceC0664z) this.f9278e.invoke(c0Var));
        } else {
            d0Var.h(objInvoke, (InterfaceC0664z) this.f9278e.invoke(c0Var));
        }
    }

    @Override // J.X0
    public final Object getValue() {
        a(this.f9280g.f9291c.f());
        return this.f9277d.f9313k.getValue();
    }
}
