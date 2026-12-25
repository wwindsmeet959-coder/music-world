package p081v0;

import C.C0017a;
import J.C0103d;
import J.C0127p;
import J.C0130q0;
import J.C0133s0;
import J.C0146z;
import J.W;
import J.Y0;
import R.a;
import androidx.media3.exoplayer.RendererCapabilities;
import p077u0.f0;

/* JADX INFO: renamed from: v0.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0871f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Y0 f11901a = new Y0(L.f11771m);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Y0 f11902b = new Y0(L.f11772n);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Y0 f11903c = new Y0(L.f11773o);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Y0 f11904d = new Y0(L.f11774p);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Y0 f11905e = new Y0(L.f11779u);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Y0 f11906f = new Y0(L.f11775q);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Y0 f11907g = new Y0(L.f11776r);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Y0 f11908h = new Y0(L.f11778t);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Y0 f11909i = new Y0(L.f11777s);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Y0 f11910j = new Y0(L.f11780v);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Y0 f11911k = new Y0(L.f11781w);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Y0 f11912l = new Y0(L.f11782x);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Y0 f11913m = new Y0(L.f11759B);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Y0 f11914n = new Y0(L.f11758A);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Y0 f11915o = new Y0(L.f11760C);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Y0 f11916p = new Y0(L.D);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Y0 f11917q = new Y0(L.E);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Y0 f11918r = new Y0(L.f11761F);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Y0 f11919s = new Y0(L.f11783y);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final C0146z f11920t = new C0146z(W.f1975i, L.f11784z);

    public static final void a(f0 f0Var, W w3, a aVar, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(874662829);
        if ((i4 & 6) == 0) {
            i5 = ((i4 & 8) == 0 ? c0127p.g(f0Var) : c0127p.i(f0Var) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= (i4 & 64) == 0 ? c0127p.g(w3) : c0127p.i(w3) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.i(aVar) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && c0127p.C()) {
            c0127p.Q();
        } else {
            C0897t c0897t = (C0897t) f0Var;
            C0130q0 c0130q0A = f11901a.a(c0897t.getAccessibilityManager());
            C0130q0 c0130q0A2 = f11902b.a(c0897t.getAutofill());
            C0130q0 c0130q0A3 = f11903c.a(c0897t.getAutofillTree());
            C0130q0 c0130q0A4 = f11904d.a(c0897t.getClipboardManager());
            C0130q0 c0130q0A5 = f11906f.a(c0897t.getDensity());
            C0130q0 c0130q0A6 = f11907g.a(c0897t.getFocusOwner());
            C0130q0 c0130q0A7 = f11908h.a(c0897t.getFontLoader());
            c0130q0A7.f2092f = false;
            C0130q0 c0130q0A8 = f11909i.a(c0897t.getFontFamilyResolver());
            c0130q0A8.f2092f = false;
            C0103d.b(new C0130q0[]{c0130q0A, c0130q0A2, c0130q0A3, c0130q0A4, c0130q0A5, c0130q0A6, c0130q0A7, c0130q0A8, f11910j.a(c0897t.getHapticFeedBack()), f11911k.a(c0897t.getInputModeManager()), f11912l.a(c0897t.getLayoutDirection()), f11913m.a(c0897t.getTextInputService()), f11914n.a(c0897t.getSoftwareKeyboardController()), f11915o.a(c0897t.getTextToolbar()), f11916p.a(w3), f11917q.a(c0897t.getViewConfiguration()), f11918r.a(c0897t.getWindowInfo()), f11919s.a(c0897t.getPointerIconService()), f11905e.a(c0897t.getGraphicsContext())}, aVar, c0127p, ((i5 >> 3) & 112) | 8);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0017a(f0Var, w3, aVar, i4, 6);
        }
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }

    public static final Y0 c() {
        return f11907g;
    }
}
