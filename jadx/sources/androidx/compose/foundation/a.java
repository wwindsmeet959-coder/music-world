package androidx.compose.foundation;

import B0.f;
import V.n;
import V.q;
import p009c0.AbstractC0514p;
import p009c0.N;
import p009c0.P;
import p057p.C0694u;
import p057p.InterfaceC0679e0;
import p057p.Z;
import p068s.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static q a(q qVar, N n4) {
        return qVar.c(new BackgroundElement(0L, n4, 1.0f, AbstractC0514p.f7286a, 1));
    }

    public static final q b(q qVar, long j4, P p4) {
        return qVar.c(new BackgroundElement(j4, null, 1.0f, p4, 2));
    }

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [V1.V3.b(V1.j4, V1.S2, t.Z, J.p, int):void] */
    public static /* synthetic */ q c(long j4, q qVar) {
        return b(qVar, j4, AbstractC0514p.f7286a);
    }

    public static final q d(q qVar, i iVar, Z z3, boolean z4, String str, f fVar, D2.a aVar) {
        q qVarC;
        if (z3 instanceof InterfaceC0679e0) {
            qVarC = new ClickableElement(iVar, (InterfaceC0679e0) z3, z4, str, fVar, aVar);
        } else if (z3 == null) {
            qVarC = new ClickableElement(iVar, null, z4, str, fVar, aVar);
        } else {
            qVarC = iVar != null ? d.a(iVar, z3).c(new ClickableElement(iVar, null, z4, str, fVar, aVar)) : V.a.b(n.f3688a, new b(z3, z4, str, fVar, aVar));
        }
        return qVar.c(qVarC);
    }

    public static /* synthetic */ q e(q qVar, i iVar, Z z3, boolean z4, D2.a aVar, int i4) {
        if ((i4 & 4) != 0) {
            z4 = true;
        }
        return d(qVar, iVar, z3, z4, null, null, aVar);
    }

    public static q f(q qVar, boolean z3, String str, f fVar, D2.a aVar, int i4) {
        if ((i4 & 1) != 0) {
            z3 = true;
        }
        if ((i4 & 2) != 0) {
            str = null;
        }
        if ((i4 & 4) != 0) {
            fVar = null;
        }
        return V.a.b(qVar, new C0694u(z3, str, fVar, aVar));
    }

    public static q g(q qVar, i iVar, D2.a aVar) {
        return qVar.c(new CombinedClickableElement(iVar, true, null, null, aVar, null, null, null));
    }

    public static q h(q qVar, i iVar) {
        return qVar.c(new HoverableElement(iVar));
    }
}
