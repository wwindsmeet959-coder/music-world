package p057p;

import D2.a;
import D2.f;
import E2.m;
import J.C0119l;
import J.C0127p;
import V.n;
import V.q;
import androidx.compose.foundation.d;
import p068s.i;

/* JADX INFO: renamed from: p.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0694u extends m implements f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f9966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f9967f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ B0.f f9968g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a f9969h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0694u(boolean z3, String str, B0.f fVar, a aVar) {
        super(3);
        this.f9966e = z3;
        this.f9967f = str;
        this.f9968g = fVar;
        this.f9969h = aVar;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        i iVar;
        C0127p c0127p = (C0127p) obj2;
        ((Number) obj3).intValue();
        c0127p.V(-756081143);
        Z z3 = (Z) c0127p.l(d.f5725a);
        if (z3 instanceof InterfaceC0679e0) {
            c0127p.V(617140216);
            c0127p.q(false);
            iVar = null;
        } else {
            c0127p.V(617248189);
            Object objL = c0127p.L();
            if (objL == C0119l.f2024a) {
                objL = new i();
                c0127p.f0(objL);
            }
            iVar = (i) objL;
            c0127p.q(false);
        }
        i iVar2 = iVar;
        q qVarD = androidx.compose.foundation.a.d(n.f3688a, iVar2, z3, this.f9966e, this.f9967f, this.f9968g, this.f9969h);
        c0127p.q(false);
        return qVarD;
    }
}
