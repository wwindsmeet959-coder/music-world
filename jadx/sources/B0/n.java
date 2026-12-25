package B0;

import A.J;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p069s0.W;
import p077u0.AbstractC0807f;
import p077u0.D;
import p077u0.InterfaceC0814m;
import p077u0.Z;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V.p f292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D f294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f295d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f296e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public n f297f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f298g;

    public n(V.p pVar, boolean z3, D d4, i iVar) {
        this.f292a = pVar;
        this.f293b = z3;
        this.f294c = d4;
        this.f295d = iVar;
        this.f298g = d4.f11128e;
    }

    public static /* synthetic */ List h(n nVar, boolean z3, int i4) {
        boolean z4 = (i4 & 1) != 0 ? !nVar.f293b : false;
        if ((i4 & 2) != 0) {
            z3 = false;
        }
        return nVar.g(z4, z3, false);
    }

    public final n a(f fVar, D2.c cVar) {
        i iVar = new i();
        iVar.f285e = false;
        iVar.f286f = false;
        cVar.invoke(iVar);
        n nVar = new n(new l(cVar), false, new D(true, this.f298g + (fVar != null ? 1000000000 : 2000000000)), iVar);
        nVar.f296e = true;
        nVar.f297f = this;
        return nVar;
    }

    public final void b(D d4, ArrayList arrayList, boolean z3) {
        L.d dVarU = d4.u();
        int i4 = dVarU.f2478f;
        if (i4 > 0) {
            Object[] objArr = dVarU.f2476d;
            int i5 = 0;
            do {
                D d5 = (D) objArr[i5];
                if (d5.D() && (z3 || !d5.f11124G)) {
                    if (d5.f11148y.f(8)) {
                        arrayList.add(G2.a.e(d5, this.f293b));
                    } else {
                        b(d5, arrayList, z3);
                    }
                }
                i5++;
            } while (i5 < i4);
        }
    }

    public final Z c() {
        if (this.f296e) {
            n nVarJ = j();
            if (nVarJ != null) {
                return nVarJ.c();
            }
            return null;
        }
        InterfaceC0814m interfaceC0814mA = G2.a.A(this.f294c);
        if (interfaceC0814mA == null) {
            interfaceC0814mA = this.f292a;
        }
        return AbstractC0807f.t(interfaceC0814mA, 8);
    }

    public final void d(List list) {
        List listO = o(false, false);
        int size = listO.size();
        for (int i4 = 0; i4 < size; i4++) {
            n nVar = (n) listO.get(i4);
            if (nVar.l()) {
                list.add(nVar);
            } else if (!nVar.f295d.f286f) {
                nVar.d(list);
            }
        }
    }

    public final p005b0.d e() {
        Z zC = c();
        if (zC != null) {
            if (!zC.V0().f3701p) {
                zC = null;
            }
            if (zC != null) {
                return W.g(zC).u(zC, true);
            }
        }
        return p005b0.d.f7061e;
    }

    public final p005b0.d f() {
        Z zC = c();
        if (zC != null) {
            if (!zC.V0().f3701p) {
                zC = null;
            }
            if (zC != null) {
                return W.e(zC);
            }
        }
        return p005b0.d.f7061e;
    }

    public final List g(boolean z3, boolean z4, boolean z5) {
        if (!z3 && this.f295d.f286f) {
            return p067r2.t.f10570d;
        }
        if (!l()) {
            return o(z4, z5);
        }
        ArrayList arrayList = new ArrayList();
        d(arrayList);
        return arrayList;
    }

    public final i i() {
        boolean zL = l();
        i iVar = this.f295d;
        if (!zL) {
            return iVar;
        }
        i iVar2 = new i();
        iVar2.f285e = iVar.f285e;
        iVar2.f286f = iVar.f286f;
        iVar2.f284d.putAll(iVar.f284d);
        n(iVar2);
        return iVar2;
    }

    public final n j() {
        D dS;
        n nVar = this.f297f;
        if (nVar != null) {
            return nVar;
        }
        D d4 = this.f294c;
        boolean z3 = this.f293b;
        if (!z3) {
            dS = null;
            break;
        }
        m mVar = m.f291e;
        dS = d4.s();
        while (true) {
            if (dS == null) {
                dS = null;
                break;
            }
            if (((Boolean) mVar.invoke(dS)).booleanValue()) {
                break;
            }
            dS = dS.s();
        }
        if (dS == null) {
            for (D dS2 = d4.s(); dS2 != null; dS2 = dS2.s()) {
                if (dS2.f11148y.f(8)) {
                    dS = dS2;
                }
            }
            dS = null;
        }
        if (dS == null) {
            return null;
        }
        return G2.a.e(dS, z3);
    }

    public final i k() {
        return this.f295d;
    }

    public final boolean l() {
        return this.f293b && this.f295d.f285e;
    }

    /* JADX WARN: Code duplicated, block: B:23:? A[RETURN, SYNTHETIC] */
    public final boolean m() {
        if (!this.f296e && h(this, true, 4).isEmpty()) {
            D dS = this.f294c.s();
            while (dS != null) {
                i iVarO = dS.o();
                if (iVarO == null || !iVarO.f285e) {
                    dS = dS.s();
                } else if (dS == null) {
                    return true;
                }
            }
            dS = null;
            if (dS == null) {
                return true;
            }
        }
        return false;
    }

    public final void n(i iVar) {
        if (this.f295d.f286f) {
            return;
        }
        List listO = o(false, false);
        int size = listO.size();
        for (int i4 = 0; i4 < size; i4++) {
            n nVar = (n) listO.get(i4);
            if (!nVar.l()) {
                for (Map.Entry entry : nVar.f295d.f284d.entrySet()) {
                    t tVar = (t) entry.getKey();
                    Object value = entry.getValue();
                    LinkedHashMap linkedHashMap = iVar.f284d;
                    Object obj = linkedHashMap.get(tVar);
                    E2.l.c("null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Any?>", tVar);
                    Object objInvoke = tVar.f346b.invoke(obj, value);
                    if (objInvoke != null) {
                        linkedHashMap.put(tVar, objInvoke);
                    }
                }
                nVar.n(iVar);
            }
        }
    }

    public final List o(boolean z3, boolean z4) {
        if (this.f296e) {
            return p067r2.t.f10570d;
        }
        ArrayList arrayList = new ArrayList();
        b(this.f294c, arrayList, z4);
        if (z3) {
            t tVar = q.f334r;
            i iVar = this.f295d;
            LinkedHashMap linkedHashMap = iVar.f284d;
            Object obj = linkedHashMap.get(tVar);
            if (obj == null) {
                obj = null;
            }
            f fVar = (f) obj;
            if (fVar != null && iVar.f285e && !arrayList.isEmpty()) {
                arrayList.add(a(fVar, new J(2, fVar)));
            }
            t tVar2 = q.f317a;
            if (linkedHashMap.containsKey(tVar2) && !arrayList.isEmpty() && iVar.f285e) {
                Object obj2 = linkedHashMap.get(tVar2);
                if (obj2 == null) {
                    obj2 = null;
                }
                List list = (List) obj2;
                String str = list != null ? (String) p067r2.l.I(list) : null;
                if (str != null) {
                    arrayList.add(0, a(null, new k(str, 0)));
                }
            }
        }
        return arrayList;
    }
}
