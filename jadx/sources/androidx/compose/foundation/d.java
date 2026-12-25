package androidx.compose.foundation;

import C.H;
import J.Y0;
import V.n;
import V.q;
import p057p.C0673b0;
import p057p.InterfaceC0679e0;
import p057p.Z;
import p068s.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Y0 f5725a = new Y0(C0673b0.f9827f);

    public static final q a(i iVar, Z z3) {
        n nVar = n.f3688a;
        if (z3 == null) {
            return nVar;
        }
        return z3 instanceof InterfaceC0679e0 ? new IndicationModifierElement(iVar, (InterfaceC0679e0) z3) : V.a.b(nVar, new H(z3, iVar, 2));
    }
}
