package J;

import Q2.C0164h;
import Q2.C0175t;
import Q2.InterfaceC0162f;
import T.C0185d;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: J.z0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0147z0 extends r {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final T2.Q f2177v = T2.F.b(P.b.f2751g);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final AtomicReference f2178w = new AtomicReference(Boolean.FALSE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0109g f2179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Q2.X f2181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Throwable f2182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f2183e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f2184f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p041l.D f2185g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final L.d f2186h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f2187i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f2188j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinkedHashMap f2189k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinkedHashMap f2190l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f2191m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public LinkedHashSet f2192n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public C0164h f2193o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public A.G f2194p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2195q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final T2.Q f2196r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Q2.Z f2197s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final p079u2.i f2198t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final W f2199u;

    public C0147z0(p079u2.i iVar) {
        C0109g c0109g = new C0109g(new A.z(9, this));
        this.f2179a = c0109g;
        this.f2180b = new Object();
        this.f2183e = new ArrayList();
        this.f2185g = new p041l.D();
        this.f2186h = new L.d(new C0136u[16]);
        this.f2187i = new ArrayList();
        this.f2188j = new ArrayList();
        this.f2189k = new LinkedHashMap();
        this.f2190l = new LinkedHashMap();
        this.f2196r = T2.F.b(EnumC0135t0.f2116f);
        Q2.Z z3 = new Q2.Z((Q2.X) iVar.f(C0175t.f2992e));
        z3.i(new A.J(6, this));
        this.f2197s = z3;
        this.f2198t = iVar.z(c0109g).z(z3);
        this.f2199u = new W(7);
    }

    public static /* synthetic */ void A(C0147z0 c0147z0, Exception exc, boolean z3, int i4) throws Exception {
        if ((i4 & 4) != 0) {
            z3 = false;
        }
        c0147z0.z(exc, null, z3);
    }

    public static final C0136u p(C0147z0 c0147z0, C0136u c0136u, p041l.D d4) {
        C0185d c0185dB;
        if (c0136u.f2137t.E || c0136u.f2138u) {
            return null;
        }
        LinkedHashSet linkedHashSet = c0147z0.f2192n;
        if (linkedHashSet != null && linkedHashSet.contains(c0136u)) {
            return null;
        }
        A.J j4 = new A.J(7, c0136u);
        A.w wVar = new A.w(c0136u, d4, 8);
        T.i iVarK = T.p.k();
        C0185d c0185d = iVarK instanceof C0185d ? (C0185d) iVarK : null;
        if (c0185d == null || (c0185dB = c0185d.B(j4, wVar)) == null) {
            throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
        }
        try {
            T.i iVarJ = c0185dB.j();
            if (d4 != null) {
                try {
                    if (d4.h()) {
                        C.c0 c0Var = new C.c0(d4, c0136u, 1);
                        C0127p c0127p = c0136u.f2137t;
                        if (c0127p.E) {
                            C0103d.y("Preparing a composition while composing is not supported");
                            throw null;
                        }
                        c0127p.E = true;
                        try {
                            c0Var.a();
                            c0127p.E = false;
                        } catch (Throwable th) {
                            c0127p.E = false;
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    T.i.p(iVarJ);
                    throw th2;
                }
            }
            boolean zU = c0136u.u();
            T.i.p(iVarJ);
            r(c0185dB);
            if (!zU) {
                c0136u = null;
            }
            return c0136u;
        } catch (Throwable th3) {
            r(c0185dB);
            throw th3;
        }
    }

    public static final boolean q(C0147z0 c0147z0) {
        boolean z3;
        List listW;
        synchronized (c0147z0.f2180b) {
            z3 = true;
            if (!c0147z0.f2185g.g()) {
                L.f fVar = new L.f(c0147z0.f2185g);
                c0147z0.f2185g = new p041l.D();
                synchronized (c0147z0.f2180b) {
                    listW = c0147z0.w();
                }
                try {
                    int size = listW.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        ((C0136u) listW.get(i4)).v(fVar);
                        if (((EnumC0135t0) c0147z0.f2196r.getValue()).compareTo(EnumC0135t0.f2115e) <= 0) {
                            break;
                        }
                    }
                    synchronized (c0147z0.f2180b) {
                        c0147z0.f2185g = new p041l.D();
                    }
                    synchronized (c0147z0.f2180b) {
                        if (c0147z0.t() != null) {
                            throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                        }
                        if (!c0147z0.f2186h.m() && !c0147z0.u()) {
                            z3 = false;
                        }
                    }
                } catch (Throwable th) {
                    synchronized (c0147z0.f2180b) {
                        p041l.D d4 = c0147z0.f2185g;
                        d4.getClass();
                        for (Object obj : fVar) {
                            d4.f8716b[d4.d(obj)] = obj;
                        }
                        throw th;
                    }
                }
            } else if (!c0147z0.f2186h.m() && !c0147z0.u()) {
                z3 = false;
            }
        }
        return z3;
    }

    public static void r(C0185d c0185d) {
        try {
            if (c0185d.v() instanceof T.j) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
            c0185d.c();
        } catch (Throwable th) {
            c0185d.c();
            throw th;
        }
    }

    public static final void x(ArrayList arrayList, C0147z0 c0147z0, C0136u c0136u) {
        arrayList.clear();
        synchronized (c0147z0.f2180b) {
            Iterator it = c0147z0.f2188j.iterator();
            if (it.hasNext()) {
                ((AbstractC0098a0) it.next()).getClass();
                throw null;
            }
        }
    }

    public final void B(C0136u c0136u) {
        ArrayList arrayList = this.f2191m;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f2191m = arrayList;
        }
        if (!arrayList.contains(c0136u)) {
            arrayList.add(c0136u);
        }
        this.f2183e.remove(c0136u);
        this.f2184f = null;
    }

    @Override // J.r
    public final void a(C0136u c0136u, R.a aVar) throws Exception {
        C0185d c0185dB;
        boolean z3 = c0136u.f2137t.E;
        try {
            A.J j4 = new A.J(7, c0136u);
            A.w wVar = new A.w(c0136u, null, 8);
            T.i iVarK = T.p.k();
            C0185d c0185d = iVarK instanceof C0185d ? (C0185d) iVarK : null;
            if (c0185d == null || (c0185dB = c0185d.B(j4, wVar)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                T.i iVarJ = c0185dB.j();
                try {
                    c0136u.i(aVar);
                    T.i.p(iVarJ);
                    r(c0185dB);
                    if (!z3) {
                        T.p.k().m();
                    }
                    synchronized (this.f2180b) {
                        if (((EnumC0135t0) this.f2196r.getValue()).compareTo(EnumC0135t0.f2115e) > 0 && !w().contains(c0136u)) {
                            this.f2183e.add(c0136u);
                            this.f2184f = null;
                        }
                    }
                    try {
                        synchronized (this.f2180b) {
                            ArrayList arrayList = this.f2188j;
                            if (arrayList.size() > 0) {
                                ((AbstractC0098a0) arrayList.get(0)).getClass();
                                throw null;
                            }
                        }
                        try {
                            c0136u.d();
                            c0136u.f();
                            if (z3) {
                                return;
                            }
                            T.p.k().m();
                        } catch (Exception e4) {
                            A(this, e4, false, 6);
                        }
                    } catch (Exception e5) {
                        z(e5, c0136u, true);
                    }
                } catch (Throwable th) {
                    T.i.p(iVarJ);
                    throw th;
                }
            } catch (Throwable th2) {
                r(c0185dB);
                throw th2;
            }
        } catch (Exception e6) {
            z(e6, c0136u, true);
        }
    }

    @Override // J.r
    public final boolean c() {
        return ((Boolean) f2178w.get()).booleanValue();
    }

    @Override // J.r
    public final boolean d() {
        return false;
    }

    @Override // J.r
    public final boolean e() {
        return false;
    }

    @Override // J.r
    public final int g() {
        return 1000;
    }

    @Override // J.r
    public final p079u2.i h() {
        return this.f2198t;
    }

    @Override // J.r
    public final void i(C0136u c0136u) {
        InterfaceC0162f interfaceC0162fT;
        synchronized (this.f2180b) {
            if (this.f2186h.i(c0136u)) {
                interfaceC0162fT = null;
            } else {
                this.f2186h.c(c0136u);
                interfaceC0162fT = t();
            }
        }
        if (interfaceC0162fT != null) {
            ((C0164h) interfaceC0162fT).resumeWith(p064q2.y.f10150a);
        }
    }

    @Override // J.r
    public final void j(Set set) {
    }

    @Override // J.r
    public final void l(C0136u c0136u) {
        synchronized (this.f2180b) {
            try {
                LinkedHashSet linkedHashSet = this.f2192n;
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    this.f2192n = linkedHashSet;
                }
                linkedHashSet.add(c0136u);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // J.r
    public final void o(C0136u c0136u) {
        synchronized (this.f2180b) {
            this.f2183e.remove(c0136u);
            this.f2184f = null;
            this.f2186h.n(c0136u);
            this.f2187i.remove(c0136u);
        }
    }

    public final void s() {
        synchronized (this.f2180b) {
            if (((EnumC0135t0) this.f2196r.getValue()).compareTo(EnumC0135t0.f2118h) >= 0) {
                T2.Q q4 = this.f2196r;
                EnumC0135t0 enumC0135t0 = EnumC0135t0.f2115e;
                q4.getClass();
                q4.i(null, enumC0135t0);
            }
        }
        this.f2197s.b(null);
    }

    public final InterfaceC0162f t() {
        T2.Q q4 = this.f2196r;
        int iCompareTo = ((EnumC0135t0) q4.getValue()).compareTo(EnumC0135t0.f2115e);
        ArrayList arrayList = this.f2188j;
        ArrayList arrayList2 = this.f2187i;
        L.d dVar = this.f2186h;
        if (iCompareTo <= 0) {
            this.f2183e.clear();
            this.f2184f = p067r2.t.f10570d;
            this.f2185g = new p041l.D();
            dVar.h();
            arrayList2.clear();
            arrayList.clear();
            this.f2191m = null;
            C0164h c0164h = this.f2193o;
            if (c0164h != null) {
                c0164h.h(null);
            }
            this.f2193o = null;
            this.f2194p = null;
            return null;
        }
        A.G g4 = this.f2194p;
        EnumC0135t0 enumC0135t0 = EnumC0135t0.f2119i;
        EnumC0135t0 enumC0135t1 = EnumC0135t0.f2116f;
        if (g4 == null) {
            if (this.f2181c == null) {
                this.f2185g = new p041l.D();
                dVar.h();
                if (u()) {
                    enumC0135t1 = EnumC0135t0.f2117g;
                }
            } else {
                enumC0135t1 = (dVar.m() || this.f2185g.h() || !arrayList2.isEmpty() || !arrayList.isEmpty() || u()) ? enumC0135t0 : EnumC0135t0.f2118h;
            }
        }
        q4.getClass();
        q4.i(null, enumC0135t1);
        if (enumC0135t1 != enumC0135t0) {
            return null;
        }
        C0164h c0164h2 = this.f2193o;
        this.f2193o = null;
        return c0164h2;
    }

    public final boolean u() {
        return (this.f2195q || this.f2179a.f2008i.get() == 0) ? false : true;
    }

    public final boolean v() {
        boolean z3;
        synchronized (this.f2180b) {
            z3 = this.f2185g.h() || this.f2186h.m() || u();
        }
        return z3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public final List w() {
        Object obj = this.f2184f;
        ?? r0 = obj;
        if (obj == null) {
            ArrayList arrayList = this.f2183e;
            Object arrayList2 = arrayList.isEmpty() ? p067r2.t.f10570d : new ArrayList(arrayList);
            this.f2184f = arrayList2;
            r0 = arrayList2;
        }
        return r0;
    }

    public final List y(List list, p041l.D d4) {
        C0185d c0185dB;
        ArrayList arrayList;
        Object obj;
        HashMap map = new HashMap(list.size());
        int size = list.size();
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            Object obj2 = list.get(i5);
            ((AbstractC0098a0) obj2).getClass();
            Object arrayList2 = map.get(null);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map.put(null, arrayList2);
            }
            ((ArrayList) arrayList2).add(obj2);
        }
        for (Map.Entry entry : map.entrySet()) {
            C0136u c0136u = (C0136u) entry.getKey();
            List list2 = (List) entry.getValue();
            C0103d.T(!c0136u.f2137t.E);
            A.J j4 = new A.J(7, c0136u);
            A.w wVar = new A.w(c0136u, d4, 8);
            T.i iVarK = T.p.k();
            Object obj3 = null;
            C0185d c0185d = iVarK instanceof C0185d ? (C0185d) iVarK : null;
            if (c0185d == null || (c0185dB = c0185d.B(j4, wVar)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                T.i iVarJ = c0185dB.j();
                try {
                    synchronized (this.f2180b) {
                        arrayList = new ArrayList(list2.size());
                        int size2 = list2.size();
                        int i6 = i4;
                        while (i6 < size2) {
                            AbstractC0098a0 abstractC0098a0 = (AbstractC0098a0) list2.get(i6);
                            LinkedHashMap linkedHashMap = this.f2189k;
                            abstractC0098a0.getClass();
                            List list3 = (List) linkedHashMap.get(obj3);
                            if (list3 == null) {
                                obj3 = null;
                                obj = null;
                            } else {
                                if (list3.isEmpty()) {
                                    throw new NoSuchElementException("List is empty.");
                                }
                                Object objRemove = list3.remove(i4);
                                if (list3.isEmpty()) {
                                    obj3 = null;
                                    linkedHashMap.remove(null);
                                } else {
                                    obj3 = null;
                                }
                                obj = objRemove;
                            }
                            arrayList.add(new p064q2.i(abstractC0098a0, obj));
                            i6++;
                            i4 = 0;
                        }
                    }
                    int size3 = arrayList.size();
                    for (int i7 = 0; i7 < size3; i7++) {
                        if (((p064q2.i) arrayList.get(i7)).f10129e != null) {
                            int size4 = arrayList.size();
                            for (int i8 = 0; i8 < size4; i8++) {
                                if (((p064q2.i) arrayList.get(i8)).f10129e == null) {
                                    ArrayList arrayList3 = new ArrayList(arrayList.size());
                                    int size5 = arrayList.size();
                                    for (int i9 = 0; i9 < size5; i9++) {
                                        p064q2.i iVar = (p064q2.i) arrayList.get(i9);
                                        if (iVar.f10129e == null) {
                                        }
                                    }
                                    synchronized (this.f2180b) {
                                        p067r2.r.B(arrayList3, this.f2188j);
                                    }
                                    ArrayList arrayList4 = new ArrayList(arrayList.size());
                                    int size6 = arrayList.size();
                                    for (int i10 = 0; i10 < size6; i10++) {
                                        Object obj4 = arrayList.get(i10);
                                        if (((p064q2.i) obj4).f10129e != null) {
                                            arrayList4.add(obj4);
                                        }
                                    }
                                    arrayList = arrayList4;
                                    break;
                                }
                            }
                            break;
                        }
                    }
                    c0136u.o(arrayList);
                    T.i.p(iVarJ);
                    r(c0185dB);
                    i4 = 0;
                } catch (Throwable th) {
                    T.i.p(iVarJ);
                    throw th;
                }
            } catch (Throwable th2) {
                r(c0185dB);
                throw th2;
            }
        }
        return p067r2.l.Y(map.keySet());
    }

    public final void z(Exception exc, C0136u c0136u, boolean z3) throws Exception {
        int i4 = 7;
        if (!((Boolean) f2178w.get()).booleanValue() || (exc instanceof C0117k)) {
            synchronized (this.f2180b) {
                A.G g4 = this.f2194p;
                if (g4 != null) {
                    throw ((Exception) g4.f30e);
                }
                this.f2194p = new A.G(i4, exc);
            }
            throw exc;
        }
        synchronized (this.f2180b) {
            try {
                int i5 = AbstractC0099b.f1987b;
                Log.e("ComposeInternal", "Error was captured in composition while live edit was enabled.", exc);
                this.f2187i.clear();
                this.f2186h.h();
                this.f2185g = new p041l.D();
                this.f2188j.clear();
                this.f2189k.clear();
                this.f2190l.clear();
                this.f2194p = new A.G(i4, exc);
                if (c0136u != null) {
                    B(c0136u);
                }
                t();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
