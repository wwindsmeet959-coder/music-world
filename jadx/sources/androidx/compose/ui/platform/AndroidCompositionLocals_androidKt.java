package androidx.compose.ui.platform;

import C.Q;
import D2.c;
import E2.l;
import G.u;
import J.AbstractC0128p0;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.C0130q0;
import J.C0133s0;
import J.C0146z;
import J.InterfaceC0102c0;
import J.W;
import J.Y0;
import S.k;
import S.m;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.J;
import com.ar.music.app.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import p064q2.y;
import p065r.C0731p0;
import p069s0.A;
import p081v0.AbstractC0871f0;
import p081v0.C0877i0;
import p081v0.C0879j0;
import p081v0.C0882l;
import p081v0.C0884m;
import p081v0.C0897t;
import p081v0.L;
import p081v0.M;
import p081v0.N;
import p088x1.e;
import p088x1.f;
import p095z0.d;

/* JADX INFO: loaded from: classes.dex */
public final class AndroidCompositionLocals_androidKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0146z f5870a = new C0146z(W.f1975i, L.f11764f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Y0 f5871b = new Y0(L.f11765g);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Y0 f5872c = new Y0(L.f11766h);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Y0 f5873d = new Y0(L.f11767i);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Y0 f5874e = new Y0(L.f11768j);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Y0 f5875f = new Y0(L.f11769k);

    public static final void a(C0897t c0897t, R.a aVar, C0127p c0127p, int i4) {
        LinkedHashMap linkedHashMap;
        boolean z3;
        int i5 = 1;
        c0127p.X(1396852028);
        int i6 = (i4 & 6) == 0 ? (c0127p.i(c0897t) ? 4 : 2) | i4 : i4;
        if ((i4 & 48) == 0) {
            i6 |= c0127p.i(aVar) ? 32 : 16;
        }
        if ((i6 & 19) == 18 && c0127p.C()) {
            c0127p.Q();
        } else {
            Context context = c0897t.getContext();
            Object objL = c0127p.L();
            Object obj = C0119l.f2024a;
            if (objL == obj) {
                objL = C0103d.N(new Configuration(context.getResources().getConfiguration()), W.f1975i);
                c0127p.f0(objL);
            }
            InterfaceC0102c0 interfaceC0102c0 = (InterfaceC0102c0) objL;
            Object objL2 = c0127p.L();
            if (objL2 == obj) {
                objL2 = new C0731p0(interfaceC0102c0, i5);
                c0127p.f0(objL2);
            }
            c0897t.setConfigurationChangeObserver((c) objL2);
            Object objL3 = c0127p.L();
            if (objL3 == obj) {
                objL3 = new p081v0.W(context);
                c0127p.f0(objL3);
            }
            p081v0.W w3 = (p081v0.W) objL3;
            C0882l viewTreeOwners = c0897t.getViewTreeOwners();
            if (viewTreeOwners == null) {
                throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
            }
            Object objL4 = c0127p.L();
            f fVar = viewTreeOwners.f11950b;
            if (objL4 == obj) {
                Object parent = c0897t.getParent();
                l.c("null cannot be cast to non-null type android.view.View", parent);
                View view = (View) parent;
                Object tag = view.getTag(R.id.compose_view_saveable_id_tag);
                String strValueOf = tag instanceof String ? (String) tag : null;
                if (strValueOf == null) {
                    strValueOf = String.valueOf(view.getId());
                }
                String str = k.class.getSimpleName() + ':' + strValueOf;
                e eVar = (e) ((p008c.l) fVar).f7149g.f405d;
                Bundle bundleA = eVar.a(str);
                if (bundleA != null) {
                    linkedHashMap = new LinkedHashMap();
                    for (String str2 : bundleA.keySet()) {
                        ArrayList parcelableArrayList = bundleA.getParcelableArrayList(str2);
                        l.c("null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Any?> }", parcelableArrayList);
                        linkedHashMap.put(str2, parcelableArrayList);
                        bundleA = bundleA;
                    }
                } else {
                    linkedHashMap = null;
                }
                C0884m c0884m = C0884m.f11957j;
                Y0 y3 = m.f3081a;
                S.l lVar = new S.l(linkedHashMap, c0884m);
                try {
                    eVar.c(str, new J(2, lVar));
                    z3 = true;
                } catch (IllegalArgumentException unused) {
                    z3 = false;
                }
                Object c0877i0 = new C0877i0(lVar, new C0879j0(z3, eVar, str));
                c0127p.f0(c0877i0);
                objL4 = c0877i0;
            }
            Object obj2 = (C0877i0) objL4;
            y yVar = y.f10150a;
            boolean zI = c0127p.i(obj2);
            Object objL5 = c0127p.L();
            if (zI || objL5 == obj) {
                objL5 = new A(5, obj2);
                c0127p.f0(objL5);
            }
            C0103d.c(yVar, (c) objL5, c0127p);
            Configuration configuration = (Configuration) interfaceC0102c0.getValue();
            Object objL6 = c0127p.L();
            if (objL6 == obj) {
                objL6 = new p095z0.c();
                c0127p.f0(objL6);
            }
            p095z0.c cVar = (p095z0.c) objL6;
            Object objL7 = c0127p.L();
            Object obj3 = objL7;
            if (objL7 == obj) {
                Configuration configuration2 = new Configuration();
                if (configuration != null) {
                    configuration2.setTo(configuration);
                }
                c0127p.f0(configuration2);
                obj3 = configuration2;
            }
            Configuration configuration3 = (Configuration) obj3;
            Object objL8 = c0127p.L();
            if (objL8 == obj) {
                objL8 = new M(configuration3, cVar);
                c0127p.f0(objL8);
            }
            M m4 = (M) objL8;
            boolean zI2 = c0127p.i(context);
            Object objL9 = c0127p.L();
            if (zI2 || objL9 == obj) {
                objL9 = new p080v.M(context, m4, 1);
                c0127p.f0(objL9);
            }
            C0103d.c(cVar, (c) objL9, c0127p);
            Object objL10 = c0127p.L();
            if (objL10 == obj) {
                objL10 = new d();
                c0127p.f0(objL10);
            }
            d dVar = (d) objL10;
            Object objL11 = c0127p.L();
            if (objL11 == obj) {
                objL11 = new N(dVar);
                c0127p.f0(objL11);
            }
            N n4 = (N) objL11;
            boolean zI3 = c0127p.i(context);
            Object objL12 = c0127p.L();
            if (zI3 || objL12 == obj) {
                objL12 = new p080v.M(context, n4, 2);
                c0127p.f0(objL12);
            }
            C0103d.c(dVar, (c) objL12, c0127p);
            AbstractC0128p0 abstractC0128p0 = AbstractC0871f0.f11920t;
            C0103d.b(new C0130q0[]{f5870a.a((Configuration) interfaceC0102c0.getValue()), f5871b.a(context), p063q1.e.f10118a.a(viewTreeOwners.f11949a), f5874e.a(fVar), m.f3081a.a(obj2), f5875f.a(c0897t.getView()), f5872c.a(cVar), f5873d.a(dVar), abstractC0128p0.a(Boolean.valueOf(((Boolean) c0127p.l(abstractC0128p0)).booleanValue() | c0897t.getScrollCaptureInProgress$ui_release()))}, R.f.b(1471621628, new u(c0897t, w3, aVar, 4), c0127p), c0127p, 56);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new Q(i4, 10, c0897t, aVar);
        }
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }

    public static final AbstractC0128p0 getLocalLifecycleOwner() {
        return p063q1.e.f10118a;
    }
}
