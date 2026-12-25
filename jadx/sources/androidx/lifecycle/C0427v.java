package androidx.lifecycle;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.lifecycle.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0427v extends N {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f6256e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p037k.a f6257f = new p037k.a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public EnumC0421o f6258g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final WeakReference f6259h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6260i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f6261j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f6262k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f6263l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final T2.Q f6264m;

    public C0427v(InterfaceC0425t interfaceC0425t) {
        EnumC0421o enumC0421o = EnumC0421o.f6248e;
        this.f6258g = enumC0421o;
        this.f6263l = new ArrayList();
        this.f6259h = new WeakReference(interfaceC0425t);
        this.f6264m = T2.F.b(enumC0421o);
    }

    @Override // androidx.lifecycle.N
    public final void a(InterfaceC0424s interfaceC0424s) {
        r c0413g;
        InterfaceC0425t interfaceC0425t;
        ArrayList arrayList = this.f6263l;
        Object obj = null;
        int i4 = 1;
        E2.l.e("observer", interfaceC0424s);
        k("addObserver");
        EnumC0421o enumC0421o = this.f6258g;
        EnumC0421o enumC0421o2 = EnumC0421o.f6247d;
        if (enumC0421o != enumC0421o2) {
            enumC0421o2 = EnumC0421o.f6248e;
        }
        C0426u c0426u = new C0426u();
        HashMap map = AbstractC0428w.f6265a;
        boolean z3 = interfaceC0424s instanceof r;
        boolean z4 = interfaceC0424s instanceof InterfaceC0411e;
        if (z3 && z4) {
            c0413g = new C0413g((InterfaceC0411e) interfaceC0424s, (r) interfaceC0424s);
        } else if (z4) {
            c0413g = new C0413g((InterfaceC0411e) interfaceC0424s, (r) null);
        } else if (z3) {
            c0413g = (r) interfaceC0424s;
        } else {
            Class<?> cls = interfaceC0424s.getClass();
            if (AbstractC0428w.b(cls) == 2) {
                Object obj2 = AbstractC0428w.f6266b.get(cls);
                E2.l.b(obj2);
                List list = (List) obj2;
                if (list.size() == 1) {
                    AbstractC0428w.a((Constructor) list.get(0), interfaceC0424s);
                    throw null;
                }
                int size = list.size();
                InterfaceC0415i[] interfaceC0415iArr = new InterfaceC0415i[size];
                if (size > 0) {
                    AbstractC0428w.a((Constructor) list.get(0), interfaceC0424s);
                    throw null;
                }
                c0413g = new p088x1.b(i4, interfaceC0415iArr);
            } else {
                c0413g = new C0413g(interfaceC0424s);
            }
        }
        c0426u.f6255b = c0413g;
        c0426u.f6254a = enumC0421o2;
        p037k.a aVar = this.f6257f;
        p037k.c cVarA = aVar.a(interfaceC0424s);
        if (cVarA != null) {
            obj = cVarA.f8642e;
        } else {
            HashMap map2 = aVar.f8637h;
            p037k.c cVar = new p037k.c(interfaceC0424s, c0426u);
            aVar.f8651g++;
            p037k.c cVar2 = aVar.f8649e;
            if (cVar2 == null) {
                aVar.f8648d = cVar;
                aVar.f8649e = cVar;
            } else {
                cVar2.f8643f = cVar;
                cVar.f8644g = cVar2;
                aVar.f8649e = cVar;
            }
            map2.put(interfaceC0424s, cVar);
        }
        if (((C0426u) obj) == null && (interfaceC0425t = (InterfaceC0425t) this.f6259h.get()) != null) {
            boolean z5 = this.f6260i != 0 || this.f6261j;
            EnumC0421o enumC0421oJ = j(interfaceC0424s);
            this.f6260i++;
            while (c0426u.f6254a.compareTo(enumC0421oJ) < 0 && this.f6257f.f8637h.containsKey(interfaceC0424s)) {
                arrayList.add(c0426u.f6254a);
                C0418l c0418l = EnumC0420n.Companion;
                EnumC0421o enumC0421o3 = c0426u.f6254a;
                c0418l.getClass();
                EnumC0420n enumC0420nB = C0418l.b(enumC0421o3);
                if (enumC0420nB == null) {
                    throw new IllegalStateException("no event up from " + c0426u.f6254a);
                }
                c0426u.a(interfaceC0425t, enumC0420nB);
                arrayList.remove(arrayList.size() - 1);
                enumC0421oJ = j(interfaceC0424s);
            }
            if (!z5) {
                n();
            }
            this.f6260i--;
        }
    }

    @Override // androidx.lifecycle.N
    public final EnumC0421o f() {
        return this.f6258g;
    }

    @Override // androidx.lifecycle.N
    public final void i(InterfaceC0424s interfaceC0424s) {
        E2.l.e("observer", interfaceC0424s);
        k("removeObserver");
        this.f6257f.g(interfaceC0424s);
    }

    public final EnumC0421o j(InterfaceC0424s interfaceC0424s) {
        C0426u c0426u;
        HashMap map = this.f6257f.f8637h;
        p037k.c cVar = map.containsKey(interfaceC0424s) ? ((p037k.c) map.get(interfaceC0424s)).f8644g : null;
        EnumC0421o enumC0421o = (cVar == null || (c0426u = (C0426u) cVar.f8642e) == null) ? null : c0426u.f6254a;
        ArrayList arrayList = this.f6263l;
        EnumC0421o enumC0421o2 = arrayList.isEmpty() ? null : (EnumC0421o) arrayList.get(arrayList.size() - 1);
        EnumC0421o enumC0421o3 = this.f6258g;
        E2.l.e("state1", enumC0421o3);
        if (enumC0421o == null || enumC0421o.compareTo(enumC0421o3) >= 0) {
            enumC0421o = enumC0421o3;
        }
        return (enumC0421o2 == null || enumC0421o2.compareTo(enumC0421o) >= 0) ? enumC0421o : enumC0421o2;
    }

    public final void k(String str) {
        if (this.f6256e) {
            p033j.b.u().f8583a.getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(B.j.k("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    public final void l(EnumC0420n enumC0420n) {
        E2.l.e("event", enumC0420n);
        k("handleLifecycleEvent");
        m(enumC0420n.a());
    }

    public final void m(EnumC0421o enumC0421o) {
        EnumC0421o enumC0421o2 = this.f6258g;
        if (enumC0421o2 == enumC0421o) {
            return;
        }
        EnumC0421o enumC0421o3 = EnumC0421o.f6248e;
        EnumC0421o enumC0421o4 = EnumC0421o.f6247d;
        if (enumC0421o2 == enumC0421o3 && enumC0421o == enumC0421o4) {
            throw new IllegalStateException(("State must be at least CREATED to move to " + enumC0421o + ", but was " + this.f6258g + " in component " + this.f6259h.get()).toString());
        }
        this.f6258g = enumC0421o;
        if (this.f6261j || this.f6260i != 0) {
            this.f6262k = true;
            return;
        }
        this.f6261j = true;
        n();
        this.f6261j = false;
        if (this.f6258g == enumC0421o4) {
            this.f6257f = new p037k.a();
        }
    }

    public final void n() {
        InterfaceC0425t interfaceC0425t = (InterfaceC0425t) this.f6259h.get();
        if (interfaceC0425t == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            p037k.a aVar = this.f6257f;
            if (aVar.f8651g != 0) {
                p037k.c cVar = aVar.f8648d;
                E2.l.b(cVar);
                EnumC0421o enumC0421o = ((C0426u) cVar.f8642e).f6254a;
                p037k.c cVar2 = this.f6257f.f8649e;
                E2.l.b(cVar2);
                EnumC0421o enumC0421o2 = ((C0426u) cVar2.f8642e).f6254a;
                if (enumC0421o == enumC0421o2 && this.f6258g == enumC0421o2) {
                    break;
                }
                this.f6262k = false;
                EnumC0421o enumC0421o3 = this.f6258g;
                p037k.c cVar3 = this.f6257f.f8648d;
                E2.l.b(cVar3);
                if (enumC0421o3.compareTo(((C0426u) cVar3.f8642e).f6254a) < 0) {
                    p037k.a aVar2 = this.f6257f;
                    p037k.b bVar = new p037k.b(aVar2.f8649e, aVar2.f8648d, 1);
                    aVar2.f8650f.put(bVar, Boolean.FALSE);
                    while (bVar.hasNext() && !this.f6262k) {
                        Map.Entry entry = (Map.Entry) bVar.next();
                        E2.l.d("next()", entry);
                        InterfaceC0424s interfaceC0424s = (InterfaceC0424s) entry.getKey();
                        C0426u c0426u = (C0426u) entry.getValue();
                        while (c0426u.f6254a.compareTo(this.f6258g) > 0 && !this.f6262k && this.f6257f.f8637h.containsKey(interfaceC0424s)) {
                            C0418l c0418l = EnumC0420n.Companion;
                            EnumC0421o enumC0421o4 = c0426u.f6254a;
                            c0418l.getClass();
                            EnumC0420n enumC0420nA = C0418l.a(enumC0421o4);
                            if (enumC0420nA == null) {
                                throw new IllegalStateException("no event down from " + c0426u.f6254a);
                            }
                            this.f6263l.add(enumC0420nA.a());
                            c0426u.a(interfaceC0425t, enumC0420nA);
                            ArrayList arrayList = this.f6263l;
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
                p037k.c cVar4 = this.f6257f.f8649e;
                if (!this.f6262k && cVar4 != null && this.f6258g.compareTo(((C0426u) cVar4.f8642e).f6254a) > 0) {
                    p037k.a aVar3 = this.f6257f;
                    aVar3.getClass();
                    p037k.d dVar = new p037k.d(aVar3);
                    aVar3.f8650f.put(dVar, Boolean.FALSE);
                    while (dVar.hasNext() && !this.f6262k) {
                        Map.Entry entry2 = (Map.Entry) dVar.next();
                        InterfaceC0424s interfaceC0424s2 = (InterfaceC0424s) entry2.getKey();
                        C0426u c0426u2 = (C0426u) entry2.getValue();
                        while (c0426u2.f6254a.compareTo(this.f6258g) < 0 && !this.f6262k && this.f6257f.f8637h.containsKey(interfaceC0424s2)) {
                            this.f6263l.add(c0426u2.f6254a);
                            C0418l c0418l2 = EnumC0420n.Companion;
                            EnumC0421o enumC0421o5 = c0426u2.f6254a;
                            c0418l2.getClass();
                            EnumC0420n enumC0420nB = C0418l.b(enumC0421o5);
                            if (enumC0420nB == null) {
                                throw new IllegalStateException("no event up from " + c0426u2.f6254a);
                            }
                            c0426u2.a(interfaceC0425t, enumC0420nB);
                            ArrayList arrayList2 = this.f6263l;
                            arrayList2.remove(arrayList2.size() - 1);
                        }
                    }
                }
            } else {
                break;
            }
        }
        this.f6262k = false;
        Object obj = this.f6258g;
        T2.Q q4 = this.f6264m;
        q4.getClass();
        if (obj == null) {
            obj = U2.c.f3607b;
        }
        q4.i(null, obj);
    }
}
