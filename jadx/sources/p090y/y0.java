package p090y;

import D2.e;
import J.C0103d;
import J.G;
import p057p.j0;
import p065r.InterfaceC0729o0;
import w2.c;

/* JADX INFO: loaded from: classes.dex */
public final class y0 implements InterfaceC0729o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0729o0 f12676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final G f12677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G f12678c;

    public y0(InterfaceC0729o0 interfaceC0729o0, B0 b4) {
        this.f12676a = interfaceC0729o0;
        this.f12677b = C0103d.F(new x0(b4, 1));
        this.f12678c = C0103d.F(new x0(b4, 0));
    }

    @Override // p065r.InterfaceC0729o0
    public final boolean a() {
        return ((Boolean) this.f12678c.getValue()).booleanValue();
    }

    @Override // p065r.InterfaceC0729o0
    public final Object b(j0 j0Var, e eVar, c cVar) {
        return this.f12676a.b(j0Var, eVar, cVar);
    }

    @Override // p065r.InterfaceC0729o0
    public final boolean c() {
        return this.f12676a.c();
    }

    @Override // p065r.InterfaceC0729o0
    public final boolean d() {
        return ((Boolean) this.f12677b.getValue()).booleanValue();
    }

    @Override // p065r.InterfaceC0729o0
    public final float e(float f4) {
        return this.f12676a.e(f4);
    }
}
