package com.ar.music.app.data.prefs;

import A.z;
import C.c0;
import D2.c;
import E2.l;
import E2.q;
import E2.x;
import H2.a;
import I0.E;
import L2.e;
import Q2.AbstractC0180y;
import Q2.F;
import Q2.InterfaceC0178w;
import Q2.m0;
import X2.d;
import android.content.Context;
import java.util.List;
import p028h1.C0594d;
import p028h1.InterfaceC0598h;
import p028h1.P;
import p035j1.f;
import p039k1.b;
import u3.o;

/* JADX INFO: loaded from: classes.dex */
public final class UserPrefsStoreKt {
    static final /* synthetic */ e[] $$delegatedProperties;
    private static final a arDataStore$delegate;

    static {
        q qVar = new q(UserPrefsStoreKt.class, "arDataStore", "getArDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;");
        x.f882a.getClass();
        $$delegatedProperties = new e[]{qVar};
        p039k1.a aVar = p039k1.a.f8653e;
        X2.e eVar = F.f2914a;
        d dVar = d.f5281f;
        m0 m0VarB = AbstractC0180y.b();
        dVar.getClass();
        arDataStore$delegate = new b(aVar, AbstractC0180y.a(p018f.b.n(dVar, m0VarB)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC0598h getArDataStore(Context context) {
        p043l1.d dVar;
        a aVar = arDataStore$delegate;
        e eVar = $$delegatedProperties[0];
        b bVar = (b) aVar;
        bVar.getClass();
        l.e("thisRef", context);
        l.e("property", eVar);
        p043l1.d dVar2 = bVar.f8657d;
        if (dVar2 != null) {
            return dVar2;
        }
        synchronized (bVar.f8656c) {
            try {
                if (bVar.f8657d == null) {
                    Context applicationContext = context.getApplicationContext();
                    c cVar = bVar.f8654a;
                    l.d("applicationContext", applicationContext);
                    List list = (List) cVar.invoke(applicationContext);
                    InterfaceC0178w interfaceC0178w = bVar.f8655b;
                    c0 c0Var = new c0(applicationContext, bVar, 4);
                    l.e("migrations", list);
                    bVar.f8657d = new p043l1.d(new p043l1.d(new P(new f(o.f11508a, new z(23, c0Var)), p016e1.f.l(new C0594d(list, null)), new E(19), interfaceC0178w)));
                }
                dVar = bVar.f8657d;
                l.b(dVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return dVar;
    }
}
