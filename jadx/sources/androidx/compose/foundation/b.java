package androidx.compose.foundation;

import D2.f;
import E2.m;
import J.C0119l;
import J.C0127p;
import V.q;
import p057p.Z;
import p068s.i;

/* JADX INFO: loaded from: classes.dex */
public final class b extends m implements f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Z f5720e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f5721f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f5722g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ B0.f f5723h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ D2.a f5724i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Z z3, boolean z4, String str, B0.f fVar, D2.a aVar) {
        super(3);
        this.f5720e = z3;
        this.f5721f = z4;
        this.f5722g = str;
        this.f5723h = fVar;
        this.f5724i = aVar;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        C0127p c0127p = (C0127p) obj2;
        ((Number) obj3).intValue();
        c0127p.V(-1525724089);
        Object objL = c0127p.L();
        if (objL == C0119l.f2024a) {
            objL = new i();
            c0127p.f0(objL);
        }
        i iVar = (i) objL;
        q qVarC = d.a(iVar, this.f5720e).c(new ClickableElement(iVar, null, this.f5721f, this.f5722g, this.f5723h, this.f5724i));
        c0127p.q(false);
        return qVarC;
    }
}
