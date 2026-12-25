package p053o;

import D2.c;

/* JADX INFO: loaded from: classes.dex */
public final class Z implements InterfaceC0648i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p0 f9263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n0 f9264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f9265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f9266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r f9267e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r f9268f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r f9269g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f9270h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public r f9271i;

    public Z(InterfaceC0651l interfaceC0651l, n0 n0Var, Object obj, Object obj2, r rVar) {
        this.f9263a = interfaceC0651l.a(n0Var);
        this.f9264b = n0Var;
        this.f9265c = obj2;
        this.f9266d = obj;
        this.f9267e = (r) n0Var.f9383a.invoke(obj);
        c cVar = n0Var.f9383a;
        this.f9268f = (r) cVar.invoke(obj2);
        this.f9269g = rVar != null ? AbstractC0644e.f(rVar) : ((r) cVar.invoke(obj)).c();
        this.f9270h = -1L;
    }

    @Override // p053o.InterfaceC0648i
    public final boolean a() {
        return this.f9263a.a();
    }

    @Override // p053o.InterfaceC0648i
    public final Object b(long j4) {
        if (g(j4)) {
            return this.f9265c;
        }
        r rVarF = this.f9263a.f(j4, this.f9267e, this.f9268f, this.f9269g);
        int iB = rVarF.b();
        for (int i4 = 0; i4 < iB; i4++) {
            if (Float.isNaN(rVarF.a(i4))) {
                throw new IllegalStateException("AnimationVector cannot contain a NaN. " + rVarF + ". Animation: " + this + ", playTimeNanos: " + j4);
            }
        }
        return this.f9264b.f9384b.invoke(rVarF);
    }

    @Override // p053o.InterfaceC0648i
    public final long c() {
        if (this.f9270h < 0) {
            this.f9270h = this.f9263a.g(this.f9267e, this.f9268f, this.f9269g);
        }
        return this.f9270h;
    }

    @Override // p053o.InterfaceC0648i
    public final n0 d() {
        return this.f9264b;
    }

    @Override // p053o.InterfaceC0648i
    public final Object e() {
        return this.f9265c;
    }

    @Override // p053o.InterfaceC0648i
    public final r f(long j4) {
        if (!g(j4)) {
            return this.f9263a.e(j4, this.f9267e, this.f9268f, this.f9269g);
        }
        r rVar = this.f9271i;
        if (rVar != null) {
            return rVar;
        }
        r rVarH = this.f9263a.h(this.f9267e, this.f9268f, this.f9269g);
        this.f9271i = rVarH;
        return rVarH;
    }

    public final String toString() {
        return "TargetBasedAnimation: " + this.f9266d + " -> " + this.f9265c + ",initial velocity: " + this.f9269g + ", duration: " + (c() / 1000000) + " ms,animationSpec: " + this.f9263a;
    }
}
