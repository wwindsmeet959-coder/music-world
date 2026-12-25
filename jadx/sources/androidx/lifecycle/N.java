package androidx.lifecycle;

import I0.C0091h;
import Q2.AbstractC0180y;
import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final I0.E f6208a = new I0.E(9);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I0.E f6209b = new I0.E(10);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I0.E f6210c = new I0.E(8);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p070s1.c f6211d = new p070s1.c();

    public N() {
        new AtomicReference(null);
    }

    public static final void b(T t4, p088x1.e eVar, C0427v c0427v) {
        E2.l.e("registry", eVar);
        E2.l.e("lifecycle", c0427v);
        L l4 = (L) t4.d("androidx.lifecycle.savedstate.vm.tag");
        if (l4 == null || l4.f6207f) {
            return;
        }
        l4.k(c0427v, eVar);
        EnumC0421o enumC0421o = c0427v.f6258g;
        if (enumC0421o == EnumC0421o.f6248e || enumC0421o.compareTo(EnumC0421o.f6250g) >= 0) {
            eVar.d();
        } else {
            c0427v.a(new C0413g(c0427v, eVar));
        }
    }

    public static K c(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            if (bundle2 == null) {
                return new K();
            }
            HashMap map = new HashMap();
            for (String str : bundle2.keySet()) {
                E2.l.d("key", str);
                map.put(str, bundle2.get(str));
            }
            return new K(map);
        }
        ClassLoader classLoader = K.class.getClassLoader();
        E2.l.b(classLoader);
        bundle.setClassLoader(classLoader);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
        if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
            throw new IllegalStateException("Invalid bundle passed as restored state");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = parcelableArrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            Object obj = parcelableArrayList.get(i4);
            E2.l.c("null cannot be cast to non-null type kotlin.String", obj);
            linkedHashMap.put((String) obj, parcelableArrayList2.get(i4));
        }
        return new K(linkedHashMap);
    }

    public static final K d(p066r1.c cVar) {
        E2.l.e("<this>", cVar);
        p088x1.f fVar = (p088x1.f) cVar.a(f6208a);
        if (fVar == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        Y y3 = (Y) cVar.a(f6209b);
        if (y3 == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) cVar.a(f6210c);
        String str = (String) cVar.a(p070s1.c.f10702d);
        if (str == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        }
        p088x1.d dVarB = ((p088x1.e) ((p008c.l) fVar).f7149g.f405d).b();
        O o4 = dVarB instanceof O ? (O) dVarB : null;
        if (o4 == null) {
            throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
        }
        LinkedHashMap linkedHashMap = g(y3).f6216b;
        K k4 = (K) linkedHashMap.get(str);
        if (k4 != null) {
            return k4;
        }
        Class[] clsArr = K.f6199f;
        o4.b();
        Bundle bundle2 = o4.f6214c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = o4.f6214c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = o4.f6214c;
        if (bundle5 != null && bundle5.isEmpty()) {
            o4.f6214c = null;
        }
        K kC = c(bundle3, bundle);
        linkedHashMap.put(str, kC);
        return kC;
    }

    public static final InterfaceC0425t e(View view) {
        E2.l.e("<this>", view);
        return (InterfaceC0425t) M2.l.e0(M2.l.g0(M2.l.f0(view, Z.f6230f), Z.f6231g));
    }

    public static final P g(Y y3) {
        M m4 = new M();
        P1.n nVarD = ((p008c.l) y3).d();
        p066r1.c cVarC = y3 instanceof InterfaceC0416j ? ((p008c.l) ((InterfaceC0416j) y3)).c() : p066r1.a.f10549b;
        E2.l.e("defaultCreationExtras", cVarC);
        return (P) new C0091h(nVarD, m4, cVarC).p(E2.x.a(P.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    public static final p070s1.a h(T t4) {
        p070s1.a aVar;
        E2.l.e("<this>", t4);
        synchronized (f6211d) {
            aVar = (p070s1.a) t4.d("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
            if (aVar == null) {
                p079u2.i iVar = p079u2.j.f11434d;
                try {
                    X2.e eVar = Q2.F.f2914a;
                    iVar = V2.n.f5124a.f3039i;
                } catch (IllegalStateException | p064q2.h unused) {
                }
                p070s1.a aVar2 = new p070s1.a(iVar.z(AbstractC0180y.b()));
                t4.b("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", aVar2);
                aVar = aVar2;
            }
        }
        return aVar;
    }

    public abstract void a(InterfaceC0424s interfaceC0424s);

    public abstract EnumC0421o f();

    public abstract void i(InterfaceC0424s interfaceC0424s);
}
