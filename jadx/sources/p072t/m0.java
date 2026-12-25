package p072t;

import T.C0184c;
import T.p;
import X0.c;
import Y0.a;
import android.os.Build;
import android.view.View;
import com.ar.music.app.R;
import java.util.WeakHashMap;
import p013d1.C0550c;
import p013d1.N;
import p041l.D;

/* JADX INFO: loaded from: classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final WeakHashMap f10883u = new WeakHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0777a f10884a = g0.d(4, "captionBar");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0777a f10885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0777a f10886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0777a f10887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0777a f10888e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0777a f10889f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0777a f10890g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0777a f10891h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0777a f10892i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final k0 f10893j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final k0 f10894k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final k0 f10895l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final k0 f10896m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final k0 f10897n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final k0 f10898o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final k0 f10899p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final k0 f10900q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f10901r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f10902s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final S f10903t;

    public m0(View view) {
        C0777a c0777aD = g0.d(128, "displayCutout");
        this.f10885b = c0777aD;
        C0777a c0777aD2 = g0.d(8, "ime");
        this.f10886c = c0777aD2;
        C0777a c0777aD3 = g0.d(32, "mandatorySystemGestures");
        this.f10887d = c0777aD3;
        this.f10888e = g0.d(2, "navigationBars");
        this.f10889f = g0.d(1, "statusBars");
        C0777a c0777aD4 = g0.d(7, "systemBars");
        this.f10890g = c0777aD4;
        C0777a c0777aD5 = g0.d(16, "systemGestures");
        this.f10891h = c0777aD5;
        C0777a c0777aD6 = g0.d(64, "tappableElement");
        this.f10892i = c0777aD6;
        k0 k0Var = new k0(AbstractC0778b.k(c.f5234e), "waterfall");
        this.f10893j = k0Var;
        new i0(new i0(c0777aD4, c0777aD2), c0777aD);
        new i0(new i0(new i0(c0777aD6, c0777aD3), c0777aD5), k0Var);
        this.f10894k = g0.e(4, "captionBarIgnoringVisibility");
        this.f10895l = g0.e(2, "navigationBarsIgnoringVisibility");
        this.f10896m = g0.e(1, "statusBarsIgnoringVisibility");
        this.f10897n = g0.e(7, "systemBarsIgnoringVisibility");
        this.f10898o = g0.e(64, "tappableElementIgnoringVisibility");
        this.f10899p = g0.e(8, "imeAnimationTarget");
        this.f10900q = g0.e(8, "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(R.id.consume_window_insets_tag) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.f10901r = bool != null ? bool.booleanValue() : true;
        this.f10903t = new S(this);
    }

    public static void a(m0 m0Var, N n4) {
        boolean z3 = false;
        m0Var.f10884a.f(n4, 0);
        m0Var.f10886c.f(n4, 0);
        m0Var.f10885b.f(n4, 0);
        m0Var.f10888e.f(n4, 0);
        m0Var.f10889f.f(n4, 0);
        m0Var.f10890g.f(n4, 0);
        m0Var.f10891h.f(n4, 0);
        m0Var.f10892i.f(n4, 0);
        m0Var.f10887d.f(n4, 0);
        m0Var.f10894k.f(AbstractC0778b.k(n4.f7516a.g(4)));
        m0Var.f10895l.f(AbstractC0778b.k(n4.f7516a.g(2)));
        m0Var.f10896m.f(AbstractC0778b.k(n4.f7516a.g(1)));
        m0Var.f10897n.f(AbstractC0778b.k(n4.f7516a.g(7)));
        m0Var.f10898o.f(AbstractC0778b.k(n4.f7516a.g(64)));
        C0550c c0550cE = n4.f7516a.e();
        if (c0550cE != null) {
            m0Var.f10893j.f(AbstractC0778b.k(Build.VERSION.SDK_INT >= 30 ? c.c(a.d(c0550cE.f7524a)) : c.f5234e));
        }
        synchronized (p.f3300b) {
            D d4 = ((C0184c) p.f3307i.get()).f3261h;
            if (d4 != null && d4.h()) {
                z3 = true;
            }
        }
        if (z3) {
            p.a();
        }
    }
}
