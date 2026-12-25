package p069s0;

import B.j;
import D2.c;
import D2.e;
import E2.l;
import G.C0079o;
import I0.C0091h;
import J.C0103d;
import J.C0127p;
import J.C0136u;
import J.InterfaceC0115j;
import J.W;
import J.r;
import L.d;
import R.a;
import T.C0184c;
import T.i;
import T.p;
import T.u;
import android.view.ViewGroup;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import p041l.A;
import p077u0.I;
import p077u0.K;
import p081v0.l1;

/* JADX INFO: loaded from: classes.dex */
public final class D implements InterfaceC0115j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p077u0.D f10597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public r f10598e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c0 f10599f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10600g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10601h;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f10610q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f10611r;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f10602i = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashMap f10603j = new HashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0774x f10604k = new C0774x(this);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0772v f10605l = new C0772v(this);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final HashMap f10606m = new HashMap();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final b0 f10607n = new b0();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final LinkedHashMap f10608o = new LinkedHashMap();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final d f10609p = new d(new Object[16]);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f10612s = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";

    public D(p077u0.D d4, c0 c0Var) {
        this.f10597d = d4;
        this.f10599f = c0Var;
    }

    public static C0136u i(C0136u c0136u, p077u0.D d4, boolean z3, r rVar, a aVar) {
        if (c0136u == null || c0136u.f2138u) {
            ViewGroup.LayoutParams layoutParams = l1.f11952a;
            c0136u = new C0136u(rVar, new C0091h(d4));
        }
        if (z3) {
            C0127p c0127p = c0136u.f2137t;
            c0127p.f2084y = 100;
            c0127p.f2083x = true;
            c0136u.j(aVar);
            if (c0127p.E || c0127p.f2084y != 100) {
                C0103d.X("Cannot disable reuse from root if it was caused by other groups");
                throw null;
            }
            c0127p.f2084y = -1;
            c0127p.f2083x = false;
        } else {
            c0136u.j(aVar);
        }
        return c0136u;
    }

    @Override // J.InterfaceC0115j
    public final void a() {
        f(false);
    }

    @Override // J.InterfaceC0115j
    public final void b() {
        p077u0.D d4 = this.f10597d;
        d4.f11137n = true;
        HashMap map = this.f10602i;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            C0136u c0136u = ((C0771u) it.next()).f10674c;
            if (c0136u != null) {
                c0136u.l();
            }
        }
        d4.L();
        d4.f11137n = false;
        map.clear();
        this.f10603j.clear();
        this.f10611r = 0;
        this.f10610q = 0;
        this.f10606m.clear();
        e();
    }

    @Override // J.InterfaceC0115j
    public final void c() {
        f(true);
    }

    public final void d(int i4) {
        boolean z3;
        boolean z4 = false;
        this.f10610q = 0;
        int i5 = (((L.a) this.f10597d.p()).f2470d.f2478f - this.f10611r) - 1;
        if (i4 <= i5) {
            this.f10607n.clear();
            if (i4 <= i5) {
                int i6 = i4;
                while (true) {
                    Object obj = this.f10602i.get((p077u0.D) ((L.a) this.f10597d.p()).get(i6));
                    l.b(obj);
                    this.f10607n.f10647d.add(((C0771u) obj).f10672a);
                    if (i6 == i5) {
                        break;
                    } else {
                        i6++;
                    }
                }
            }
            this.f10599f.l(this.f10607n);
            i iVarC = u.c();
            c cVarF = iVarC != null ? iVarC.f() : null;
            i iVarD = u.d(iVarC);
            z3 = false;
            while (i5 >= i4) {
                try {
                    p077u0.D d4 = (p077u0.D) ((L.a) this.f10597d.p()).get(i5);
                    Object obj2 = this.f10602i.get(d4);
                    l.b(obj2);
                    C0771u c0771u = (C0771u) obj2;
                    Object obj3 = c0771u.f10672a;
                    if (this.f10607n.f10647d.contains(obj3)) {
                        this.f10610q++;
                        if (((Boolean) c0771u.f10677f.getValue()).booleanValue()) {
                            K k4 = d4.f11149z;
                            k4.f11223r.f11193n = 3;
                            I i7 = k4.f11224s;
                            if (i7 != null) {
                                i7.f11167l = 3;
                            }
                            c0771u.f10677f.setValue(Boolean.FALSE);
                            z3 = true;
                        }
                    } else {
                        p077u0.D d5 = this.f10597d;
                        d5.f11137n = true;
                        this.f10602i.remove(d4);
                        C0136u c0136u = c0771u.f10674c;
                        if (c0136u != null) {
                            c0136u.l();
                        }
                        this.f10597d.M(i5, 1);
                        d5.f11137n = false;
                    }
                    this.f10603j.remove(obj3);
                    i5--;
                } catch (Throwable th) {
                    u.f(iVarC, iVarD, cVarF);
                    throw th;
                }
            }
            u.f(iVarC, iVarD, cVarF);
        } else {
            z3 = false;
        }
        if (z3) {
            synchronized (p.f3300b) {
                p041l.D d6 = ((C0184c) p.f3307i.get()).f3261h;
                if (d6 != null && d6.h()) {
                    z4 = true;
                }
            }
            if (z4) {
                p.a();
            }
        }
        e();
    }

    public final void e() {
        int i4 = ((L.a) this.f10597d.p()).f2470d.f2478f;
        HashMap map = this.f10602i;
        if (map.size() != i4) {
            throw new IllegalArgumentException(("Inconsistency between the count of nodes tracked by the state (" + map.size() + ") and the children count on the SubcomposeLayout (" + i4 + "). Are you trying to use the state of the disposed SubcomposeLayout?").toString());
        }
        if ((i4 - this.f10610q) - this.f10611r < 0) {
            StringBuilder sbP = j.p("Incorrect state. Total children ", ". Reusable children ", i4);
            sbP.append(this.f10610q);
            sbP.append(". Precomposed children ");
            sbP.append(this.f10611r);
            throw new IllegalArgumentException(sbP.toString().toString());
        }
        HashMap map2 = this.f10606m;
        if (map2.size() == this.f10611r) {
            return;
        }
        throw new IllegalArgumentException(("Incorrect state. Precomposed children " + this.f10611r + ". Map size " + map2.size()).toString());
    }

    public final void f(boolean z3) {
        this.f10611r = 0;
        this.f10606m.clear();
        p077u0.D d4 = this.f10597d;
        int i4 = ((L.a) d4.p()).f2470d.f2478f;
        if (this.f10610q != i4) {
            this.f10610q = i4;
            i iVarC = u.c();
            c cVarF = iVarC != null ? iVarC.f() : null;
            i iVarD = u.d(iVarC);
            for (int i5 = 0; i5 < i4; i5++) {
                try {
                    p077u0.D d5 = (p077u0.D) ((L.a) d4.p()).get(i5);
                    C0771u c0771u = (C0771u) this.f10602i.get(d5);
                    if (c0771u != null && ((Boolean) c0771u.f10677f.getValue()).booleanValue()) {
                        K k4 = d5.f11149z;
                        k4.f11223r.f11193n = 3;
                        I i6 = k4.f11224s;
                        if (i6 != null) {
                            i6.f11167l = 3;
                        }
                        if (z3) {
                            C0136u c0136u = c0771u.f10674c;
                            if (c0136u != null) {
                                c0136u.k();
                            }
                            c0771u.f10677f = C0103d.N(Boolean.FALSE, W.f1975i);
                        } else {
                            c0771u.f10677f.setValue(Boolean.FALSE);
                        }
                        c0771u.f10672a = W.f10637a;
                    }
                } catch (Throwable th) {
                    u.f(iVarC, iVarD, cVarF);
                    throw th;
                }
            }
            u.f(iVarC, iVarD, cVarF);
            this.f10603j.clear();
        }
        e();
    }

    public final X g(Object obj, e eVar) {
        p077u0.D d4 = this.f10597d;
        if (!d4.D()) {
            return new B();
        }
        e();
        if (!this.f10603j.containsKey(obj)) {
            this.f10608o.remove(obj);
            HashMap map = this.f10606m;
            Object objJ = map.get(obj);
            if (objJ == null) {
                objJ = j(obj);
                if (objJ != null) {
                    int iK = ((L.a) d4.p()).f2470d.k(objJ);
                    int i4 = ((L.a) d4.p()).f2470d.f2478f;
                    d4.f11137n = true;
                    d4.I(iK, i4, 1);
                    d4.f11137n = false;
                    this.f10611r++;
                } else {
                    int i5 = ((L.a) d4.p()).f2470d.f2478f;
                    p077u0.D d5 = new p077u0.D(true, 2, 0);
                    d4.f11137n = true;
                    d4.x(i5, d5);
                    d4.f11137n = false;
                    this.f10611r++;
                    objJ = d5;
                }
                map.put(obj, objJ);
            }
            h((p077u0.D) objJ, obj, eVar);
        }
        return new C(this, obj);
    }

    public final void h(p077u0.D d4, Object obj, e eVar) {
        boolean z3;
        HashMap map = this.f10602i;
        Object obj2 = map.get(d4);
        Object obj3 = obj2;
        if (obj2 == null) {
            a aVar = AbstractC0759h.f10655a;
            C0771u c0771u = new C0771u();
            c0771u.f10672a = obj;
            c0771u.f10673b = aVar;
            c0771u.f10674c = null;
            c0771u.f10677f = C0103d.N(Boolean.TRUE, W.f1975i);
            map.put(d4, c0771u);
            obj3 = c0771u;
        }
        C0771u c0771u2 = (C0771u) obj3;
        C0136u c0136u = c0771u2.f10674c;
        if (c0136u != null) {
            synchronized (c0136u.f2124g) {
                z3 = ((A) c0136u.f2134q.f30e).f8699e > 0;
            }
        } else {
            z3 = true;
        }
        if (c0771u2.f10673b != eVar || z3 || c0771u2.f10675d) {
            c0771u2.f10673b = eVar;
            i iVarC = u.c();
            c cVarF = iVarC != null ? iVarC.f() : null;
            i iVarD = u.d(iVarC);
            try {
                p077u0.D d5 = this.f10597d;
                d5.f11137n = true;
                e eVar2 = c0771u2.f10673b;
                C0136u c0136u2 = c0771u2.f10674c;
                r rVar = this.f10598e;
                if (rVar == null) {
                    throw new IllegalStateException("parent composition reference not set");
                }
                c0771u2.f10674c = i(c0136u2, d4, c0771u2.f10676e, rVar, new a(-1750409193, true, new C0079o(c0771u2, eVar2, 3)));
                c0771u2.f10676e = false;
                d5.f11137n = false;
                u.f(iVarC, iVarD, cVarF);
                c0771u2.f10675d = false;
            } catch (Throwable th) {
                u.f(iVarC, iVarD, cVarF);
                throw th;
            }
        }
    }

    public final p077u0.D j(Object obj) {
        HashMap map;
        int i4;
        if (this.f10610q == 0) {
            return null;
        }
        p077u0.D d4 = this.f10597d;
        int i5 = ((L.a) d4.p()).f2470d.f2478f - this.f10611r;
        int i6 = i5 - this.f10610q;
        int i7 = i5 - 1;
        int i8 = i7;
        while (true) {
            map = this.f10602i;
            if (i8 < i6) {
                i4 = -1;
                break;
            }
            Object obj2 = map.get((p077u0.D) ((L.a) d4.p()).get(i8));
            l.b(obj2);
            if (((C0771u) obj2).f10672a.equals(obj)) {
                i4 = i8;
                break;
            }
            i8--;
        }
        if (i4 == -1) {
            while (true) {
                if (i7 < i6) {
                    i8 = i7;
                    break;
                }
                Object obj3 = map.get((p077u0.D) ((L.a) d4.p()).get(i7));
                l.b(obj3);
                C0771u c0771u = (C0771u) obj3;
                Object obj4 = c0771u.f10672a;
                if (obj4 == W.f10637a || this.f10599f.m(obj, obj4)) {
                    c0771u.f10672a = obj;
                    i8 = i7;
                    i4 = i8;
                    break;
                }
                i7--;
            }
        }
        if (i4 == -1) {
            return null;
        }
        if (i8 != i6) {
            d4.f11137n = true;
            d4.I(i8, i6, 1);
            d4.f11137n = false;
        }
        this.f10610q--;
        p077u0.D d5 = (p077u0.D) ((L.a) d4.p()).get(i6);
        Object obj5 = map.get(d5);
        l.b(obj5);
        C0771u c0771u2 = (C0771u) obj5;
        c0771u2.f10677f = C0103d.N(Boolean.TRUE, W.f1975i);
        c0771u2.f10676e = true;
        c0771u2.f10675d = true;
        return d5;
    }
}
