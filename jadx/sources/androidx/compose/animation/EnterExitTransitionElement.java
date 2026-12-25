package androidx.compose.animation;

import E2.l;
import V.p;
import p049n.m;
import p049n.u;
import p049n.v;
import p049n.w;
import p053o.b0;
import p053o.h0;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
final class EnterExitTransitionElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h0 f5669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b0 f5670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b0 f5671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b0 f5672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v f5673e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final w f5674f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final D2.a f5675g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final m f5676h;

    public EnterExitTransitionElement(h0 h0Var, b0 b0Var, b0 b0Var2, b0 b0Var3, v vVar, w wVar, D2.a aVar, m mVar) {
        this.f5669a = h0Var;
        this.f5670b = b0Var;
        this.f5671c = b0Var2;
        this.f5672d = b0Var3;
        this.f5673e = vVar;
        this.f5674f = wVar;
        this.f5675g = aVar;
        this.f5676h = mVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterExitTransitionElement)) {
            return false;
        }
        EnterExitTransitionElement enterExitTransitionElement = (EnterExitTransitionElement) obj;
        return l.a(this.f5669a, enterExitTransitionElement.f5669a) && l.a(this.f5670b, enterExitTransitionElement.f5670b) && l.a(this.f5671c, enterExitTransitionElement.f5671c) && l.a(this.f5672d, enterExitTransitionElement.f5672d) && l.a(this.f5673e, enterExitTransitionElement.f5673e) && l.a(this.f5674f, enterExitTransitionElement.f5674f) && l.a(this.f5675g, enterExitTransitionElement.f5675g) && l.a(this.f5676h, enterExitTransitionElement.f5676h);
    }

    @Override // p077u0.S
    public final p f() {
        return new u(this.f5669a, this.f5670b, this.f5671c, this.f5672d, this.f5673e, this.f5674f, this.f5675g, this.f5676h);
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        u uVar = (u) pVar;
        uVar.f9091q = this.f5669a;
        uVar.f9092r = this.f5670b;
        uVar.f9093s = this.f5671c;
        uVar.f9094t = this.f5672d;
        uVar.f9095u = this.f5673e;
        uVar.f9096v = this.f5674f;
        uVar.f9097w = this.f5675g;
        uVar.f9098x = this.f5676h;
    }

    public final int hashCode() {
        int iHashCode = this.f5669a.hashCode() * 31;
        b0 b0Var = this.f5670b;
        int iHashCode2 = (iHashCode + (b0Var == null ? 0 : b0Var.hashCode())) * 31;
        b0 b0Var2 = this.f5671c;
        int iHashCode3 = (iHashCode2 + (b0Var2 == null ? 0 : b0Var2.hashCode())) * 31;
        b0 b0Var3 = this.f5672d;
        return this.f5676h.hashCode() + ((this.f5675g.hashCode() + ((this.f5674f.f9105a.hashCode() + ((this.f5673e.f9102a.hashCode() + ((iHashCode3 + (b0Var3 != null ? b0Var3.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "EnterExitTransitionElement(transition=" + this.f5669a + ", sizeAnimation=" + this.f5670b + ", offsetAnimation=" + this.f5671c + ", slideAnimation=" + this.f5672d + ", enter=" + this.f5673e + ", exit=" + this.f5674f + ", isEnabled=" + this.f5675g + ", graphicsLayerBlock=" + this.f5676h + ')';
    }
}
