package p081v0;

import D2.a;
import D2.c;
import E2.l;
import E2.m;
import Q2.InterfaceC0178w;
import S0.r;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import p001a0.b;
import p001a0.h;
import p009c0.AbstractC0514p;
import p046m0.d;
import p064q2.y;

/* JADX INFO: renamed from: v0.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0890p extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f11987e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0897t f11988f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0890p(C0897t c0897t, int i4) {
        super(1);
        this.f11987e = i4;
        this.f11988f = c0897t;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        b bVar;
        switch (this.f11987e) {
            case 0:
                KeyEvent keyEvent = ((p046m0.c) obj).f8943a;
                C0897t c0897t = this.f11988f;
                c0897t.getClass();
                long jP = d.P(keyEvent);
                if (p046m0.b.a(jP, p046m0.b.f8935h)) {
                    bVar = new b(keyEvent.isShiftPressed() ? 2 : 1);
                } else if (p046m0.b.a(jP, p046m0.b.f8933f)) {
                    bVar = new b(4);
                } else if (p046m0.b.a(jP, p046m0.b.f8932e)) {
                    bVar = new b(3);
                } else {
                    if (p046m0.b.a(jP, p046m0.b.f8930c) ? true : p046m0.b.a(jP, p046m0.b.f8938k)) {
                        bVar = new b(5);
                    } else {
                        if (p046m0.b.a(jP, p046m0.b.f8931d) ? true : p046m0.b.a(jP, p046m0.b.f8939l)) {
                            bVar = new b(6);
                        } else {
                            if (p046m0.b.a(jP, p046m0.b.f8934g) ? true : p046m0.b.a(jP, p046m0.b.f8936i) ? true : p046m0.b.a(jP, p046m0.b.f8940m)) {
                                bVar = new b(7);
                            } else {
                                bVar = p046m0.b.a(jP, p046m0.b.f8929b) ? true : p046m0.b.a(jP, p046m0.b.f8937j) ? new b(8) : null;
                            }
                        }
                    }
                }
                if (bVar == null || !p018f.b.f(d.X(keyEvent), 2)) {
                    return Boolean.FALSE;
                }
                p005b0.d dVarX = c0897t.x();
                h focusOwner = c0897t.getFocusOwner();
                C0888o c0888o = new C0888o(bVar, 1);
                int i4 = bVar.f5554a;
                Boolean boolC = ((androidx.compose.ui.focus.b) focusOwner).c(i4, dVarX, c0888o);
                if (boolC != null ? boolC.booleanValue() : true) {
                    return Boolean.TRUE;
                }
                if (!(b.a(i4, 1) ? true : b.a(i4, 2))) {
                    return Boolean.FALSE;
                }
                Integer numJ = p001a0.d.J(i4);
                if (numJ == null) {
                    throw new IllegalStateException("Invalid focus direction");
                }
                int iIntValue = numJ.intValue();
                Rect rectC = dVarX != null ? AbstractC0514p.C(dVarX) : null;
                if (rectC == null) {
                    throw new IllegalStateException("Invalid rect");
                }
                View viewFindNextFocus = c0897t;
                while (true) {
                    if (viewFindNextFocus != null) {
                        FocusFinder focusFinder = FocusFinder.getInstance();
                        View rootView = c0897t.getRootView();
                        l.c("null cannot be cast to non-null type android.view.ViewGroup", rootView);
                        viewFindNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, viewFindNextFocus, iIntValue);
                        if (viewFindNextFocus != null) {
                            if (!viewFindNextFocus.equals(c0897t)) {
                                ViewParent parent = viewFindNextFocus.getParent();
                                while (true) {
                                    if (parent != null) {
                                        if (parent != c0897t) {
                                            parent = parent.getParent();
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        viewFindNextFocus = null;
                    }
                }
                if (l.a(viewFindNextFocus, c0897t)) {
                    viewFindNextFocus = null;
                }
                if ((viewFindNextFocus == null || !p001a0.d.E(viewFindNextFocus, Integer.valueOf(iIntValue), rectC)) && ((androidx.compose.ui.focus.b) c0897t.getFocusOwner()).a(false, i4, false)) {
                    Boolean boolC2 = ((androidx.compose.ui.focus.b) c0897t.getFocusOwner()).c(i4, null, new C0888o(bVar, 0));
                    return Boolean.valueOf(boolC2 != null ? boolC2.booleanValue() : true);
                }
                return Boolean.TRUE;
            case 1:
                a aVar = (a) obj;
                C0897t c0897t2 = this.f11988f;
                Handler handler = c0897t2.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    aVar.a();
                } else {
                    Handler handler2 = c0897t2.getHandler();
                    if (handler2 != null) {
                        handler2.post(new r(aVar, 1));
                    }
                }
                return y.f10150a;
            default:
                C0897t c0897t3 = this.f11988f;
                return new Q(c0897t3, c0897t3.getTextInputService(), (InterfaceC0178w) obj);
        }
    }
}
