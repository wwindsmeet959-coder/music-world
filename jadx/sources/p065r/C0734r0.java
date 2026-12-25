package p065r;

import p057p.q0;

/* JADX INFO: renamed from: r.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0734r0 implements X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0744w0 f10483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0738t0 f10484b;

    public C0734r0(C0744w0 c0744w0, C0738t0 c0738t0) {
        this.f10483a = c0744w0;
        this.f10484b = c0738t0;
    }

    @Override // p065r.X
    public final float a(float f4) {
        C0744w0 c0744w0 = this.f10483a;
        long jD = c0744w0.d(c0744w0.g(f4));
        C0744w0 c0744w1 = this.f10484b.f10495a;
        c0744w1.f10515g = 2;
        q0 q0Var = c0744w1.f10510b;
        return c0744w0.c(c0744w0.f((q0Var == null || !(c0744w1.f10509a.d() || c0744w1.f10509a.a())) ? C0744w0.a(c0744w1, c0744w1.f10516h, jD, 2) : q0Var.e(jD, c0744w1.f10515g, c0744w1.f10518j)));
    }
}
