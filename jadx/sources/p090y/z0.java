package p090y;

import D2.c;
import D2.f;
import E2.m;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.InterfaceC0102c0;
import J.W;
import P0.k;
import V.n;
import V.q;
import androidx.compose.foundation.gestures.a;
import p065r.C0731p0;
import p065r.C0732q;
import p065r.InterfaceC0729o0;
import p065r.T;
import p068s.i;
import p069s0.A;
import p081v0.AbstractC0871f0;

/* JADX INFO: loaded from: classes.dex */
public final class z0 extends m implements f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ B0 f12697e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f12698f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i f12699g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(B0 b4, boolean z3, i iVar) {
        super(3);
        this.f12697e = b4;
        this.f12698f = z3;
        this.f12699g = iVar;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        C0127p c0127p = (C0127p) obj2;
        ((Number) obj3).intValue();
        c0127p.V(805428266);
        boolean z3 = c0127p.l(AbstractC0871f0.f11912l) == k.f2772e;
        B0 b4 = this.f12697e;
        boolean z4 = ((T) b4.f12265e.getValue()) == T.f10318d || !z3;
        boolean zG = c0127p.g(b4);
        Object objL = c0127p.L();
        W w3 = C0119l.f2024a;
        if (zG || objL == w3) {
            objL = new A(12, b4);
            c0127p.f0(objL);
        }
        InterfaceC0102c0 interfaceC0102c0R = C0103d.R((c) objL, c0127p);
        Object objL2 = c0127p.L();
        if (objL2 == w3) {
            C0732q c0732q = new C0732q(new C0731p0(interfaceC0102c0R, 0));
            c0127p.f0(c0732q);
            objL2 = c0732q;
        }
        InterfaceC0729o0 interfaceC0729o0 = (InterfaceC0729o0) objL2;
        boolean zG2 = c0127p.g(interfaceC0729o0) | c0127p.g(b4);
        Object objL3 = c0127p.L();
        if (zG2 || objL3 == w3) {
            objL3 = new y0(interfaceC0729o0, b4);
            c0127p.f0(objL3);
        }
        q qVarB = a.b(n.f3688a, (y0) objL3, (T) b4.f12265e.getValue(), null, this.f12698f && b4.f12262b.f() != 0.0f, z4, null, this.f12699g, null);
        c0127p.q(false);
        return qVarB;
    }
}
