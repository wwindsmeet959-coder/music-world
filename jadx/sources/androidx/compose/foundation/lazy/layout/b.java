package androidx.compose.foundation.lazy.layout;

import A.A;
import D2.e;
import D2.f;
import E2.m;
import G.C0079o;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.InterfaceC0102c0;
import J.W;
import V.q;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import p053o.C0640a;
import p064q2.y;
import p069s0.Z;
import p080v.C0846g;
import p080v.E;
import p080v.F;
import p080v.RunnableC0841b;
import p080v.T;
import p080v.v;

/* JADX INFO: loaded from: classes.dex */
public final class b extends m implements f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ E f5782e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f5783f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e f5784g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f5785h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(E e4, q qVar, e eVar, InterfaceC0102c0 interfaceC0102c0) {
        super(3);
        this.f5782e = e4;
        this.f5783f = qVar;
        this.f5784g = eVar;
        this.f5785h = interfaceC0102c0;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        q qVarC;
        Object obj4;
        S.c cVar = (S.c) obj;
        C0127p c0127p = (C0127p) obj2;
        ((Number) obj3).intValue();
        Object objL = c0127p.L();
        W w3 = C0119l.f2024a;
        if (objL == w3) {
            objL = new v(cVar, new F.v(this.f5785h, 2));
            c0127p.f0(objL);
        }
        v vVar = (v) objL;
        Object objL2 = c0127p.L();
        if (objL2 == w3) {
            objL2 = new Z(new A(vVar));
            c0127p.f0(objL2);
        }
        Z z3 = (Z) objL2;
        E e4 = this.f5782e;
        if (e4 != null) {
            c0127p.V(205264983);
            c0127p.V(6622915);
            C0846g c0846g = T.f11587a;
            if (c0846g != null) {
                c0127p.V(1213893039);
                c0127p.q(false);
                obj4 = c0846g;
            } else {
                c0127p.V(1213931944);
                View view = (View) c0127p.l(AndroidCompositionLocals_androidKt.f5875f);
                boolean zG = c0127p.g(view);
                Object objL3 = c0127p.L();
                if (zG || objL3 == w3) {
                    objL3 = new RunnableC0841b(view);
                    c0127p.f0(objL3);
                }
                c0127p.q(false);
                obj4 = (RunnableC0841b) objL3;
            }
            c0127p.q(false);
            Object[] objArr = {e4, vVar, z3, obj4};
            boolean zG2 = c0127p.g(e4) | c0127p.i(vVar) | c0127p.i(z3) | c0127p.i(obj4);
            Object objL4 = c0127p.L();
            if (zG2 || objL4 == w3) {
                C0640a c0640a = new C0640a(e4, vVar, z3, obj4, 3);
                c0127p.f0(c0640a);
                objL4 = c0640a;
            }
            C0103d.f(objArr, (D2.c) objL4, c0127p);
            c0127p.q(false);
        } else {
            c0127p.V(205858881);
            c0127p.q(false);
        }
        int i4 = F.f11544b;
        q qVar = this.f5783f;
        if (e4 != null && (qVarC = qVar.c(new TraversablePrefetchStateModifierElement(e4))) != null) {
            qVar = qVarC;
        }
        boolean zG3 = c0127p.g(vVar);
        e eVar = this.f5784g;
        boolean zG4 = zG3 | c0127p.g(eVar);
        Object objL5 = c0127p.L();
        if (zG4 || objL5 == w3) {
            objL5 = new C0079o(vVar, eVar, 7);
            c0127p.f0(objL5);
        }
        p069s0.W.c(z3, qVar, (e) objL5, c0127p, 8);
        return y.f10150a;
    }
}
