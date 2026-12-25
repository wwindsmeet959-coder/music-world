package p001a0;

import D2.c;
import L.d;
import p077u0.AbstractC0807f;
import p077u0.AbstractC0815n;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p f5586b = new p();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f5587c = new p();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f5588a = new d(new q[16]);

    public final boolean a(c cVar) {
        if (this == f5586b) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
        }
        if (this == f5587c) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
        }
        d dVar = this.f5588a;
        if (!dVar.m()) {
            throw new IllegalStateException("\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
        }
        int i4 = dVar.f2478f;
        if (i4 <= 0) {
            return false;
        }
        Object[] objArr = dVar.f2476d;
        int i5 = 0;
        boolean z3 = false;
        do {
            V.p pVar = ((V.p) ((q) objArr[i5])).f3689d;
            if (!pVar.f3701p) {
                throw new IllegalStateException("visitChildren called on an unattached node");
            }
            d dVar2 = new d(new V.p[16]);
            V.p pVar2 = pVar.f3694i;
            if (pVar2 == null) {
                AbstractC0807f.b(dVar2, pVar);
            } else {
                dVar2.c(pVar2);
            }
            while (dVar2.m()) {
                V.p pVarF = (V.p) dVar2.o(dVar2.f2478f - 1);
                if ((pVarF.f3692g & 1024) == 0) {
                    AbstractC0807f.b(dVar2, pVarF);
                } else {
                    while (pVarF != null) {
                        if ((pVarF.f3691f & 1024) != 0) {
                            d dVar3 = null;
                            while (pVarF != null) {
                                if (pVarF instanceof t) {
                                    t tVar = (t) pVarF;
                                    if (tVar.I0().f5574a ? ((Boolean) cVar.invoke(tVar)).booleanValue() : d.i(tVar, 7, cVar)) {
                                        z3 = true;
                                        break;
                                    }
                                } else if (((pVarF.f3691f & 1024) != 0) && (pVarF instanceof AbstractC0815n)) {
                                    int i6 = 0;
                                    for (V.p pVar3 = ((AbstractC0815n) pVarF).f11357r; pVar3 != null; pVar3 = pVar3.f3694i) {
                                        if ((pVar3.f3691f & 1024) != 0) {
                                            i6++;
                                            if (i6 == 1) {
                                                pVarF = pVar3;
                                            } else {
                                                if (dVar3 == null) {
                                                    dVar3 = new d(new V.p[16]);
                                                }
                                                if (pVarF != null) {
                                                    dVar3.c(pVarF);
                                                    pVarF = null;
                                                }
                                                dVar3.c(pVar3);
                                            }
                                        }
                                    }
                                    if (i6 == 1) {
                                    }
                                }
                                pVarF = AbstractC0807f.f(dVar3);
                            }
                            break;
                        }
                        pVarF = pVarF.f3694i;
                    }
                }
            }
            i5++;
        } while (i5 < i4);
        return z3;
    }

    public final void b() {
        a(i.f5569i);
    }
}
