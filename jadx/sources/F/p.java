package F;

import J.C0103d;
import J.C0116j0;
import J.W;
import Q2.AbstractC0180y;
import Q2.C0170n;
import p053o.AbstractC0644e;
import p053o.C0643d;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p005b0.c f954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Float f957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p005b0.c f958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0643d f959f = AbstractC0644e.a(0.0f);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0643d f960g = AbstractC0644e.a(0.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0643d f961h = AbstractC0644e.a(0.0f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0170n f962i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0116j0 f963j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0116j0 f964k;

    public p(p005b0.c cVar, float f4, boolean z3) {
        this.f954a = cVar;
        this.f955b = f4;
        this.f956c = z3;
        C0170n c0170n = new C0170n(true);
        c0170n.N(null);
        this.f962i = c0170n;
        Boolean bool = Boolean.FALSE;
        W w3 = W.f1975i;
        this.f963j = C0103d.N(bool, w3);
        this.f964k = C0103d.N(bool, w3);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0083  */
    /* JADX WARN: Code duplicated, block: B:33:0x0086 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(w2.c cVar) {
        i iVar;
        p pVar;
        Object objE;
        if (cVar instanceof i) {
            iVar = (i) cVar;
            int i4 = iVar.f941g;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                iVar.f941g = i4 - Integer.MIN_VALUE;
            } else {
                iVar = new i(this, cVar);
            }
        } else {
            iVar = new i(this, cVar);
        }
        Object obj = iVar.f939e;
        p083v2.a aVar = p083v2.a.f12117d;
        int i5 = iVar.f941g;
        p064q2.y yVar = p064q2.y.f10150a;
        if (i5 != 0) {
            if (i5 == 1) {
                pVar = iVar.f938d;
                p064q2.a.e(obj);
            } else if (i5 == 2) {
                pVar = iVar.f938d;
                p064q2.a.e(obj);
                iVar.f938d = null;
                iVar.f941g = 3;
                pVar.getClass();
                objE = AbstractC0180y.e(new o(pVar, null), iVar);
                if (objE != aVar) {
                    objE = yVar;
                }
                if (objE == aVar) {
                    return aVar;
                }
            } else {
                if (i5 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p064q2.a.e(obj);
            }
            return yVar;
        }
        p064q2.a.e(obj);
        iVar.f938d = this;
        iVar.f941g = 1;
        Object objE2 = AbstractC0180y.e(new m(this, null), iVar);
        if (objE2 != aVar) {
            objE2 = yVar;
        }
        if (objE2 == aVar) {
            return aVar;
        }
        pVar = this;
        pVar.f963j.setValue(Boolean.TRUE);
        iVar.f938d = pVar;
        iVar.f941g = 2;
        if (pVar.f962i.q(iVar) == aVar) {
            return aVar;
        }
        iVar.f938d = null;
        iVar.f941g = 3;
        pVar.getClass();
        objE = AbstractC0180y.e(new o(pVar, null), iVar);
        if (objE != aVar) {
            objE = yVar;
        }
        if (objE == aVar) {
            return aVar;
        }
        return yVar;
    }
}
