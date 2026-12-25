package p081v0;

import I0.C0091h;
import J.C0136u;
import J.r;
import Q2.AbstractC0180y;
import R.a;
import S2.e;
import S2.l;
import T.p;
import android.view.View;
import android.view.ViewGroup;
import com.ar.music.app.R;
import java.util.List;
import p069s0.A;
import p079u2.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ViewGroup.LayoutParams f11952a = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Code duplicated, block: B:20:0x0059  */
    /* JADX WARN: Code duplicated, block: B:23:0x008c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0091  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ae  */
    public static final j1 a(AbstractC0860a abstractC0860a, r rVar, a aVar) {
        C0897t c0897t;
        C0136u c0136u;
        j1 j1Var;
        if (AbstractC0887n0.f11963a.compareAndSet(false, true)) {
            e eVarA = l.a(1, 6, null);
            AbstractC0180y.q(AbstractC0180y.a((i) V.f11829p.getValue()), null, null, new C0885m0(eVarA, null), 3);
            A a3 = new A(6, eVarA);
            synchronized (p.f3300b) {
                p.f3306h = p067r2.l.R((List) p.f3306h, a3);
            }
            p.a();
        }
        if (abstractC0860a.getChildCount() > 0) {
            View childAt = abstractC0860a.getChildAt(0);
            if (childAt instanceof C0897t) {
                c0897t = (C0897t) childAt;
            }
            if (c0897t == null) {
                c0897t = new C0897t(abstractC0860a.getContext(), rVar.h());
                abstractC0860a.addView(c0897t.getView(), f11952a);
            }
            c0136u = new C0136u(rVar, new C0091h(c0897t.getRoot()));
            Object tag = c0897t.getView().getTag(R.id.wrapped_composition_tag);
            j1Var = tag instanceof j1 ? (j1) tag : null;
            if (j1Var == null) {
                j1Var = new j1(c0897t, c0136u);
                c0897t.getView().setTag(R.id.wrapped_composition_tag, j1Var);
            }
            j1Var.d(aVar);
            if (!E2.l.a(c0897t.getCoroutineContext(), rVar.h())) {
                c0897t.setCoroutineContext(rVar.h());
            }
            return j1Var;
        }
        abstractC0860a.removeAllViews();
        c0897t = null;
        if (c0897t == null) {
            c0897t = new C0897t(abstractC0860a.getContext(), rVar.h());
            abstractC0860a.addView(c0897t.getView(), f11952a);
        }
        c0136u = new C0136u(rVar, new C0091h(c0897t.getRoot()));
        Object tag2 = c0897t.getView().getTag(R.id.wrapped_composition_tag);
        if (tag2 instanceof j1) {
        }
        if (j1Var == null) {
            j1Var = new j1(c0897t, c0136u);
            c0897t.getView().setTag(R.id.wrapped_composition_tag, j1Var);
        }
        j1Var.d(aVar);
        if (!E2.l.a(c0897t.getCoroutineContext(), rVar.h())) {
            c0897t.setCoroutineContext(rVar.h());
        }
        return j1Var;
    }
}
