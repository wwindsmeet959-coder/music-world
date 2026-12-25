package P1;

import E2.z;
import Q2.AbstractC0174s;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import androidx.lifecycle.InterfaceC0425t;
import androidx.lifecycle.N;
import java.util.LinkedHashMap;
import p067r2.t;
import p067r2.x;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f2812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f2813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public G1.n f2814d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public N1.b f2815e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f2816f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Q1.d f2817g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final t f2818h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public R1.b f2819i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final z f2820j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinkedHashMap f2821k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f2822l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f2823m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final n f2824n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Q1.h f2825o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Q1.f f2826p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public N f2827q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Q1.h f2828r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Q1.f f2829s;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public h(Context context) {
        this.f2811a = context;
        this.f2812b = S1.d.f3159a;
        this.f2813c = null;
        this.f2814d = null;
        this.f2815e = null;
        this.f2816f = null;
        this.f2817g = null;
        this.f2818h = t.f10570d;
        this.f2819i = null;
        this.f2820j = null;
        this.f2821k = null;
        this.f2822l = true;
        this.f2823m = true;
        this.f2824n = null;
        this.f2825o = null;
        this.f2826p = null;
        this.f2827q = null;
        this.f2828r = null;
        this.f2829s = null;
    }

    public final i a() {
        b bVar;
        Q1.h hVar;
        o oVar;
        Q1.f fVar;
        Object obj = this.f2813c;
        if (obj == null) {
            obj = k.f2858a;
        }
        Object obj2 = obj;
        G1.n nVar = this.f2814d;
        N1.b bVar2 = this.f2815e;
        String str = this.f2816f;
        c cVar = this.f2812b;
        Bitmap.Config config = cVar.f2793g;
        Q1.d dVar = this.f2817g;
        if (dVar == null) {
            dVar = cVar.f2792f;
        }
        Q1.d dVar2 = dVar;
        R1.b bVar3 = this.f2819i;
        R1.b bVar4 = bVar3 == null ? cVar.f2791e : bVar3;
        z zVar = this.f2820j;
        h3.m mVarE = zVar != null ? zVar.e() : null;
        if (mVarE == null) {
            mVarE = S1.e.f3161b;
        } else {
            Bitmap.Config config2 = S1.e.f3160a;
        }
        h3.m mVar = mVarE;
        LinkedHashMap linkedHashMap = this.f2821k;
        q qVar = linkedHashMap != null ? new q(G2.a.N(linkedHashMap)) : null;
        q qVar2 = qVar == null ? q.f2884b : qVar;
        c cVar2 = this.f2812b;
        boolean z3 = cVar2.f2794h;
        boolean z4 = cVar2.f2795i;
        b bVar5 = cVar2.f2799m;
        b bVar6 = cVar2.f2800n;
        b bVar7 = cVar2.f2801o;
        AbstractC0174s abstractC0174s = cVar2.f2787a;
        AbstractC0174s abstractC0174s2 = cVar2.f2788b;
        AbstractC0174s abstractC0174s3 = cVar2.f2789c;
        AbstractC0174s abstractC0174s4 = cVar2.f2790d;
        N nA = this.f2827q;
        Context context = this.f2811a;
        if (nA == null) {
            Object baseContext = context;
            bVar = bVar6;
            while (true) {
                if (baseContext instanceof InterfaceC0425t) {
                    nA = ((InterfaceC0425t) baseContext).a();
                    break;
                }
                if (!(baseContext instanceof ContextWrapper)) {
                    nA = null;
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            if (nA == null) {
                nA = g.f2809e;
            }
        } else {
            bVar = bVar6;
        }
        N n4 = nA;
        Q1.h hVar2 = this.f2825o;
        if (hVar2 == null) {
            Q1.h cVar3 = this.f2828r;
            if (cVar3 == null) {
                cVar3 = new Q1.c(context);
            }
            hVar = cVar3;
        } else {
            hVar = hVar2;
        }
        Q1.f fVar2 = this.f2826p;
        if (fVar2 == null && (fVar2 = this.f2829s) == null) {
            if ((hVar2 instanceof Q1.i ? (Q1.i) hVar2 : null) != null) {
                throw null;
            }
            fVar = Q1.f.f2905e;
            oVar = null;
        } else {
            oVar = null;
            fVar = fVar2;
        }
        n nVar2 = this.f2824n;
        if (nVar2 != null) {
            oVar = new o(G2.a.N(nVar2.f2874a));
        }
        if (oVar == null) {
            oVar = o.f2875e;
        }
        return new i(this.f2811a, obj2, nVar, bVar2, str, config, dVar2, this.f2818h, bVar4, mVar, qVar2, this.f2822l, z3, z4, this.f2823m, bVar5, bVar, bVar7, abstractC0174s, abstractC0174s2, abstractC0174s3, abstractC0174s4, n4, hVar, fVar, oVar, new d(this.f2825o, this.f2826p, this.f2819i, this.f2817g), this.f2812b);
    }

    public final void b(int i4) {
        this.f2825o = new Q1.e(new Q1.g(new Q1.a(i4), new Q1.a(i4)));
        this.f2827q = null;
        this.f2828r = null;
        this.f2829s = null;
    }

    public h(i iVar, Context context) {
        this.f2811a = context;
        this.f2812b = iVar.f2831B;
        this.f2813c = iVar.f2833b;
        this.f2814d = iVar.f2834c;
        this.f2815e = iVar.f2835d;
        this.f2816f = iVar.f2836e;
        d dVar = iVar.f2830A;
        this.f2817g = dVar.f2805d;
        this.f2818h = iVar.f2839h;
        this.f2819i = dVar.f2804c;
        this.f2820j = iVar.f2841j.h();
        this.f2821k = x.t(iVar.f2842k.f2885a);
        this.f2822l = iVar.f2843l;
        this.f2823m = iVar.f2846o;
        this.f2824n = new n(iVar.f2857z);
        this.f2825o = dVar.f2802a;
        this.f2826p = dVar.f2803b;
        if (iVar.f2832a == context) {
            this.f2827q = iVar.f2854w;
            this.f2828r = iVar.f2855x;
            this.f2829s = iVar.f2856y;
        } else {
            this.f2827q = null;
            this.f2828r = null;
            this.f2829s = null;
        }
    }
}
