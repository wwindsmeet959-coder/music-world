package androidx.compose.foundation.gestures;

import E2.l;
import V.p;
import p054o0.C;
import p057p.q0;
import p065r.C0708e;
import p065r.C0720k;
import p065r.C0724m;
import p065r.C0727n0;
import p065r.C0744w0;
import p065r.InterfaceC0706d;
import p065r.InterfaceC0729o0;
import p065r.T;
import p068s.i;
import p077u0.AbstractC0807f;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
final class ScrollableElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0729o0 f5731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f5732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q0 f5733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5735e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0724m f5736f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f5737g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final InterfaceC0706d f5738h;

    public ScrollableElement(q0 q0Var, InterfaceC0706d interfaceC0706d, C0724m c0724m, T t4, InterfaceC0729o0 interfaceC0729o0, i iVar, boolean z3, boolean z4) {
        this.f5731a = interfaceC0729o0;
        this.f5732b = t4;
        this.f5733c = q0Var;
        this.f5734d = z3;
        this.f5735e = z4;
        this.f5736f = c0724m;
        this.f5737g = iVar;
        this.f5738h = interfaceC0706d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrollableElement)) {
            return false;
        }
        ScrollableElement scrollableElement = (ScrollableElement) obj;
        return l.a(this.f5731a, scrollableElement.f5731a) && this.f5732b == scrollableElement.f5732b && l.a(this.f5733c, scrollableElement.f5733c) && this.f5734d == scrollableElement.f5734d && this.f5735e == scrollableElement.f5735e && l.a(this.f5736f, scrollableElement.f5736f) && l.a(this.f5737g, scrollableElement.f5737g) && l.a(this.f5738h, scrollableElement.f5738h);
    }

    @Override // p077u0.S
    public final p f() {
        i iVar = this.f5737g;
        return new C0727n0(this.f5733c, this.f5738h, this.f5736f, this.f5732b, this.f5731a, iVar, this.f5734d, this.f5735e);
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        boolean z3;
        C c4;
        C0727n0 c0727n0 = (C0727n0) pVar;
        boolean z4 = c0727n0.f10459u;
        boolean z5 = this.f5734d;
        boolean z6 = true;
        boolean z7 = false;
        if (z4 != z5) {
            c0727n0.f10452G.f7908a = z5;
            c0727n0.D.f10357q = z5;
            z3 = true;
        } else {
            z3 = false;
        }
        C0724m c0724m = this.f5736f;
        C0724m c0724m2 = c0724m == null ? c0727n0.E : c0724m;
        C0744w0 c0744w0 = c0727n0.f10451F;
        InterfaceC0729o0 interfaceC0729o0 = c0744w0.f10509a;
        InterfaceC0729o0 interfaceC0729o1 = this.f5731a;
        if (!l.a(interfaceC0729o0, interfaceC0729o1)) {
            c0744w0.f10509a = interfaceC0729o1;
            z7 = true;
        }
        q0 q0Var = this.f5733c;
        c0744w0.f10510b = q0Var;
        T t4 = c0744w0.f10512d;
        T t5 = this.f5732b;
        if (t4 != t5) {
            c0744w0.f10512d = t5;
            z7 = true;
        }
        boolean z8 = c0744w0.f10513e;
        boolean z9 = this.f5735e;
        if (z8 != z9) {
            c0744w0.f10513e = z9;
            z7 = true;
        }
        c0744w0.f10511c = c0724m2;
        c0744w0.f10514f = c0727n0.f10450C;
        C0720k c0720k = c0727n0.f10453H;
        c0720k.f10416q = t5;
        c0720k.f10418s = z9;
        c0720k.f10419t = this.f5738h;
        c0727n0.f10448A = q0Var;
        c0727n0.f10449B = c0724m;
        C0708e c0708e = C0708e.f10380h;
        T t6 = c0744w0.f10512d;
        T t7 = T.f10318d;
        if (t6 != t7) {
            t7 = T.f10319e;
        }
        c0727n0.f10458t = c0708e;
        if (c0727n0.f10459u != z5) {
            c0727n0.f10459u = z5;
            if (!z5) {
                c0727n0.O0();
                C c5 = c0727n0.f10464z;
                if (c5 != null) {
                    c0727n0.J0(c5);
                }
                c0727n0.f10464z = null;
            }
            z7 = true;
        }
        i iVar = c0727n0.f10460v;
        i iVar2 = this.f5737g;
        if (!l.a(iVar, iVar2)) {
            c0727n0.O0();
            c0727n0.f10460v = iVar2;
        }
        if (c0727n0.f10457s != t7) {
            c0727n0.f10457s = t7;
        } else {
            z6 = z7;
        }
        if (z6 && (c4 = c0727n0.f10464z) != null) {
            c4.K0();
        }
        if (z3) {
            c0727n0.f10455J = null;
            c0727n0.f10456K = null;
            AbstractC0807f.p(c0727n0);
        }
    }

    public final int hashCode() {
        int iHashCode = (this.f5732b.hashCode() + (this.f5731a.hashCode() * 31)) * 31;
        q0 q0Var = this.f5733c;
        int iB = p046m0.a.b(p046m0.a.b((iHashCode + (q0Var != null ? q0Var.hashCode() : 0)) * 31, 31, this.f5734d), 31, this.f5735e);
        C0724m c0724m = this.f5736f;
        int iHashCode2 = (iB + (c0724m != null ? c0724m.hashCode() : 0)) * 31;
        i iVar = this.f5737g;
        int iHashCode3 = (iHashCode2 + (iVar != null ? iVar.hashCode() : 0)) * 31;
        InterfaceC0706d interfaceC0706d = this.f5738h;
        return iHashCode3 + (interfaceC0706d != null ? interfaceC0706d.hashCode() : 0);
    }
}
