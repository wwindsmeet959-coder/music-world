package C;

import J.C0119l;
import J.C0127p;

/* JADX INFO: renamed from: C.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0026j extends E2.m implements D2.f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ D2.a f504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f505f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0026j(D2.a aVar, boolean z3) {
        super(3);
        this.f504e = aVar;
        this.f505f = z3;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        V.q qVar = (V.q) obj;
        C0127p c0127p = (C0127p) obj2;
        ((Number) obj3).intValue();
        c0127p.V(-196777734);
        long j4 = ((h0) c0127p.l(i0.f502a)).f497a;
        boolean zF = c0127p.f(j4);
        D2.a aVar = this.f504e;
        boolean zG = zF | c0127p.g(aVar);
        boolean z3 = this.f505f;
        boolean zH = zG | c0127p.h(z3);
        Object objL = c0127p.L();
        if (zH || objL == C0119l.f2024a) {
            objL = new C0025i(j4, aVar, z3);
            c0127p.f0(objL);
        }
        V.q qVarB = androidx.compose.ui.draw.a.b(qVar, (D2.c) objL);
        c0127p.q(false);
        return qVarB;
    }
}
