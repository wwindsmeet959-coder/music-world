package J0;

import D0.G;
import D0.I;
import I0.C0091h;
import android.graphics.Rect;
import android.view.Choreographer;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import p081v0.C0897t;
import p090y.J0;

/* JADX INFO: loaded from: classes.dex */
public final class z implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f2281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0091h f2282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f2283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public E2.m f2285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public E2.m f2286f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public w f2287g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public m f2288h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f2289i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f2290j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Rect f2291k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0152e f2292l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final L.d f2293m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public F.t f2294n;

    public z(View view, C0897t c0897t) {
        C0091h c0091h = new C0091h(view);
        A a3 = new A(0, Choreographer.getInstance());
        this.f2281a = view;
        this.f2282b = c0091h;
        this.f2283c = a3;
        this.f2285e = C0151d.f2213h;
        this.f2286f = C0151d.f2214i;
        this.f2287g = new w("", 4, I.f625b);
        this.f2288h = m.f2246g;
        this.f2289i = new ArrayList();
        this.f2290j = p064q2.a.c(p064q2.g.f10126e, new A.z(11, this));
        this.f2292l = new C0152e(c0897t, c0091h);
        this.f2293m = new L.d(new y[16]);
    }

    @Override // J0.r
    public final void a() {
        i(y.f2276d);
    }

    /* JADX WARN: Type inference failed for: r12v14, types: [java.lang.Object, q2.f] */
    /* JADX WARN: Type inference failed for: r12v22, types: [java.lang.Object, q2.f] */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.lang.Object, q2.f] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object, q2.f] */
    @Override // J0.r
    public final void b(w wVar, w wVar2) {
        boolean z3 = (I.a(this.f2287g.f2272b, wVar2.f2272b) && E2.l.a(this.f2287g.f2273c, wVar2.f2273c)) ? false : true;
        this.f2287g = wVar2;
        int size = this.f2289i.size();
        for (int i4 = 0; i4 < size; i4++) {
            s sVar = (s) ((WeakReference) this.f2289i.get(i4)).get();
            if (sVar != null) {
                sVar.f2260d = wVar2;
            }
        }
        C0152e c0152e = this.f2292l;
        synchronized (c0152e.f2220c) {
            c0152e.f2227j = null;
            c0152e.f2229l = null;
            c0152e.f2228k = null;
            c0152e.f2230m = C0151d.f2211f;
            c0152e.f2231n = null;
            c0152e.f2232o = null;
        }
        if (E2.l.a(wVar, wVar2)) {
            if (z3) {
                C0091h c0091h = this.f2282b;
                int iE = I.e(wVar2.f2272b);
                int iD = I.d(wVar2.f2272b);
                I i5 = this.f2287g.f2273c;
                int iE2 = i5 != null ? I.e(i5.f627a) : -1;
                I i6 = this.f2287g.f2273c;
                ((InputMethodManager) c0091h.f1745f.getValue()).updateSelection((View) c0091h.f1744e, iE, iD, iE2, i6 != null ? I.d(i6.f627a) : -1);
                return;
            }
            return;
        }
        if (wVar != null && (!E2.l.a(wVar.f2271a.f655a, wVar2.f2271a.f655a) || (I.a(wVar.f2272b, wVar2.f2272b) && !E2.l.a(wVar.f2273c, wVar2.f2273c)))) {
            C0091h c0091h2 = this.f2282b;
            ((InputMethodManager) c0091h2.f1745f.getValue()).restartInput((View) c0091h2.f1744e);
            return;
        }
        int size2 = this.f2289i.size();
        for (int i7 = 0; i7 < size2; i7++) {
            s sVar2 = (s) ((WeakReference) this.f2289i.get(i7)).get();
            if (sVar2 != null) {
                w wVar3 = this.f2287g;
                C0091h c0091h3 = this.f2282b;
                if (sVar2.f2264h) {
                    sVar2.f2260d = wVar3;
                    if (sVar2.f2262f) {
                        ((InputMethodManager) c0091h3.f1745f.getValue()).updateExtractedText((View) c0091h3.f1744e, sVar2.f2261e, E1.b.c0(wVar3));
                    }
                    I i8 = wVar3.f2273c;
                    int iE3 = i8 != null ? I.e(i8.f627a) : -1;
                    I i9 = wVar3.f2273c;
                    int iD2 = i9 != null ? I.d(i9.f627a) : -1;
                    long j4 = wVar3.f2272b;
                    ((InputMethodManager) c0091h3.f1745f.getValue()).updateSelection((View) c0091h3.f1744e, I.e(j4), I.d(j4), iE3, iD2);
                }
            }
        }
    }

    @Override // J0.r
    public final void c(p005b0.d dVar) {
        Rect rect;
        this.f2291k = new Rect(G2.a.H(dVar.f7062a), G2.a.H(dVar.f7063b), G2.a.H(dVar.f7064c), G2.a.H(dVar.f7065d));
        if (!this.f2289i.isEmpty() || (rect = this.f2291k) == null) {
            return;
        }
        this.f2281a.requestRectangleOnScreen(new Rect(rect));
    }

    @Override // J0.r
    public final void d() {
        i(y.f2278f);
    }

    @Override // J0.r
    public final void e(w wVar, J0 j4, G g4, p069s0.A a3, p005b0.d dVar, p005b0.d dVar2) {
        C0152e c0152e = this.f2292l;
        synchronized (c0152e.f2220c) {
            try {
                c0152e.f2227j = wVar;
                c0152e.f2229l = j4;
                c0152e.f2228k = g4;
                c0152e.f2230m = a3;
                c0152e.f2231n = dVar;
                c0152e.f2232o = dVar2;
                if (c0152e.f2222e || c0152e.f2221d) {
                    c0152e.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // J0.r
    public final void f() {
        i(y.f2279g);
    }

    @Override // J0.r
    public final void g(w wVar, m mVar, S.h hVar, p090y.A a3) {
        this.f2284d = true;
        this.f2287g = wVar;
        this.f2288h = mVar;
        this.f2285e = hVar;
        this.f2286f = a3;
        i(y.f2276d);
    }

    @Override // J0.r
    public final void h() {
        this.f2284d = false;
        this.f2285e = C0151d.f2215j;
        this.f2286f = C0151d.f2216k;
        this.f2291k = null;
        i(y.f2277e);
    }

    public final void i(y yVar) {
        this.f2293m.c(yVar);
        if (this.f2294n == null) {
            F.t tVar = new F.t(1, this);
            this.f2283c.execute(tVar);
            this.f2294n = tVar;
        }
    }
}
