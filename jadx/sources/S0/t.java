package S0;

import A.z;
import J.C0103d;
import J.C0116j0;
import J.C0123n;
import J.C0127p;
import J.C0133s0;
import J.G;
import J.W;
import android.graphics.Rect;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import androidx.lifecycle.N;
import androidx.lifecycle.Y;
import androidx.lifecycle.Z;
import com.ar.music.app.R;
import java.util.UUID;
import p081v0.AbstractC0860a;

/* JADX INFO: loaded from: classes.dex */
public final class t extends AbstractC0860a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public Object f3130A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final C0116j0 f3131B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f3132C;
    public final int[] D;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public D2.a f3133l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public x f3134m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f3135n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final View f3136o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final v f3137p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final WindowManager f3138q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final WindowManager.LayoutParams f3139r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public w f3140s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public P0.k f3141t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final C0116j0 f3142u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final C0116j0 f3143v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public P0.i f3144w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final G f3145x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Rect f3146y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final T.w f3147z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(D2.a aVar, x xVar, String str, View view, P0.b bVar, w wVar, UUID uuid) {
        super(view.getContext(), null, 0);
        v uVar = Build.VERSION.SDK_INT >= 29 ? new u() : new v();
        this.f3133l = aVar;
        this.f3134m = xVar;
        this.f3135n = str;
        this.f3136o = view;
        this.f3137p = uVar;
        Object systemService = view.getContext().getSystemService("window");
        E2.l.c("null cannot be cast to non-null type android.view.WindowManager", systemService);
        this.f3138q = (WindowManager) systemService;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        x xVar2 = this.f3134m;
        boolean zB = k.b(view);
        boolean z3 = xVar2.f3149b;
        int i4 = xVar2.f3148a;
        if (z3 && zB) {
            i4 |= 8192;
        } else if (z3 && !zB) {
            i4 &= -8193;
        }
        layoutParams.flags = i4;
        layoutParams.type = 1002;
        layoutParams.token = view.getApplicationWindowToken();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(view.getContext().getResources().getString(R.string.default_popup_window_title));
        this.f3139r = layoutParams;
        this.f3140s = wVar;
        this.f3141t = P0.k.f2771d;
        W w3 = W.f1975i;
        this.f3142u = C0103d.N(null, w3);
        this.f3143v = C0103d.N(null, w3);
        this.f3145x = C0103d.F(new z(15, this));
        this.f3146y = new Rect();
        this.f3147z = new T.w(new g(this, 2));
        setId(android.R.id.content);
        setTag(R.id.view_tree_lifecycle_owner, N.e(view));
        setTag(R.id.view_tree_view_model_store_owner, (Y) M2.l.e0(M2.l.g0(M2.l.f0(view, Z.f6232h), Z.f6233i)));
        setTag(R.id.view_tree_saved_state_registry_owner, p016e1.f.j(view));
        setTag(R.id.compose_view_saveable_id_tag, "Popup:" + uuid);
        setClipChildren(false);
        setElevation(bVar.E((float) 8));
        setOutlineProvider(new p(0));
        this.f3131B = C0103d.N(o.f3118a, w3);
        this.D = new int[2];
    }

    private final D2.e getContent() {
        return (D2.e) this.f3131B.getValue();
    }

    private final int getDisplayHeight() {
        return Math.round(getContext().getResources().getConfiguration().screenHeightDp * getContext().getResources().getDisplayMetrics().density);
    }

    private final int getDisplayWidth() {
        return Math.round(getContext().getResources().getConfiguration().screenWidthDp * getContext().getResources().getDisplayMetrics().density);
    }

    public static /* synthetic */ void getParams$ui_release$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p069s0.r getParentLayoutCoordinates() {
        return (p069s0.r) this.f3143v.getValue();
    }

    private final void setContent(D2.e eVar) {
        this.f3131B.setValue(eVar);
    }

    private final void setParentLayoutCoordinates(p069s0.r rVar) {
        this.f3143v.setValue(rVar);
    }

    @Override // p081v0.AbstractC0860a
    public final void a(C0127p c0127p, int i4) {
        int i5;
        c0127p.X(-857613600);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(this) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i5 & 3) == 2 && c0127p.C()) {
            c0127p.Q();
        } else {
            getContent().invoke(c0127p, 0);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new q(this, i4, 0);
        }
    }

    @Override // p081v0.AbstractC0860a
    public final void d(boolean z3, int i4, int i5, int i6, int i7) {
        super.d(z3, i4, i5, i6, i7);
        this.f3134m.getClass();
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        WindowManager.LayoutParams layoutParams = this.f3139r;
        layoutParams.width = childAt.getMeasuredWidth();
        layoutParams.height = childAt.getMeasuredHeight();
        this.f3137p.getClass();
        this.f3138q.updateViewLayout(this, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        KeyEvent.DispatcherState keyDispatcherState;
        if (keyEvent.getKeyCode() == 4 && this.f3134m.f3150c) {
            if (getKeyDispatcherState() == null) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                if (keyDispatcherState2 != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                }
                return true;
            }
            if (keyEvent.getAction() == 1 && (keyDispatcherState = getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
                D2.a aVar = this.f3133l;
                if (aVar != null) {
                    aVar.a();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // p081v0.AbstractC0860a
    public final void e(int i4, int i5) {
        this.f3134m.getClass();
        super.e(View.MeasureSpec.makeMeasureSpec(getDisplayWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getDisplayHeight(), Integer.MIN_VALUE));
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean) this.f3145x.getValue()).booleanValue();
    }

    public final WindowManager.LayoutParams getParams$ui_release() {
        return this.f3139r;
    }

    public final P0.k getParentLayoutDirection() {
        return this.f3141t;
    }

    /* JADX INFO: renamed from: getPopupContentSize-bOM6tXw, reason: not valid java name */
    public final P0.j m0getPopupContentSizebOM6tXw() {
        return (P0.j) this.f3142u.getValue();
    }

    public final w getPositionProvider() {
        return this.f3140s;
    }

    @Override // p081v0.AbstractC0860a
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f3132C;
    }

    public AbstractC0860a getSubCompositionView() {
        return this;
    }

    public final String getTestTag() {
        return this.f3135n;
    }

    public /* bridge */ /* synthetic */ View getViewRoot() {
        return null;
    }

    public final void h(C0123n c0123n, R.a aVar) {
        setParentCompositionContext(c0123n);
        setContent(aVar);
        this.f3132C = true;
    }

    public final void i(D2.a aVar, x xVar, String str, P0.k kVar) {
        int i4;
        this.f3133l = aVar;
        this.f3135n = str;
        if (!E2.l.a(this.f3134m, xVar)) {
            xVar.getClass();
            WindowManager.LayoutParams layoutParams = this.f3139r;
            this.f3134m = xVar;
            boolean zB = k.b(this.f3136o);
            boolean z3 = xVar.f3149b;
            int i5 = xVar.f3148a;
            if (z3 && zB) {
                i5 |= 8192;
            } else if (z3 && !zB) {
                i5 &= -8193;
            }
            layoutParams.flags = i5;
            this.f3137p.getClass();
            this.f3138q.updateViewLayout(this, layoutParams);
        }
        int iOrdinal = kVar.ordinal();
        if (iOrdinal != 0) {
            i4 = 1;
            if (iOrdinal != 1) {
                throw new B1.c();
            }
        } else {
            i4 = 0;
        }
        super.setLayoutDirection(i4);
    }

    public final void j() {
        p069s0.r parentLayoutCoordinates = getParentLayoutCoordinates();
        if (parentLayoutCoordinates != null) {
            if (!parentLayoutCoordinates.U()) {
                parentLayoutCoordinates = null;
            }
            if (parentLayoutCoordinates == null) {
                return;
            }
            long jY = parentLayoutCoordinates.Y();
            long jI = parentLayoutCoordinates.i(0L);
            long jD = android.support.v4.media.session.b.d(Math.round(p005b0.c.d(jI)), Math.round(p005b0.c.e(jI)));
            int i4 = (int) (jD >> 32);
            int i5 = (int) (jD & 4294967295L);
            P0.i iVar = new P0.i(i4, i5, ((int) (jY >> 32)) + i4, ((int) (jY & 4294967295L)) + i5);
            if (iVar.equals(this.f3144w)) {
                return;
            }
            this.f3144w = iVar;
            l();
        }
    }

    public final void k(p069s0.r rVar) {
        setParentLayoutCoordinates(rVar);
        j();
    }

    public final void l() {
        P0.j jVarM0getPopupContentSizebOM6tXw;
        P0.i iVar = this.f3144w;
        if (iVar == null || (jVarM0getPopupContentSizebOM6tXw = m0getPopupContentSizebOM6tXw()) == null) {
            return;
        }
        v vVar = this.f3137p;
        vVar.getClass();
        View view = this.f3136o;
        Rect rect = this.f3146y;
        view.getWindowVisibleDisplayFrame(rect);
        long jF = p3.d.f(rect.right - rect.left, rect.bottom - rect.top);
        E2.v vVar2 = new E2.v();
        vVar2.f880d = 0L;
        this.f3147z.c(this, e.f3097j, new s(vVar2, this, iVar, jF, jVarM0getPopupContentSizebOM6tXw.f2770a));
        WindowManager.LayoutParams layoutParams = this.f3139r;
        long j4 = vVar2.f880d;
        layoutParams.x = (int) (j4 >> 32);
        layoutParams.y = (int) (j4 & 4294967295L);
        if (this.f3134m.f3152e) {
            vVar.a(this, (int) (jF >> 32), (int) (jF & 4294967295L));
        }
        this.f3138q.updateViewLayout(this, layoutParams);
    }

    @Override // p081v0.AbstractC0860a, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3147z.d();
        if (!this.f3134m.f3150c || Build.VERSION.SDK_INT < 33) {
            return;
        }
        if (this.f3130A == null) {
            this.f3130A = m.a(this.f3133l);
        }
        m.b(this, this.f3130A);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        T.w wVar = this.f3147z;
        T.h hVar = wVar.f3336g;
        if (hVar != null) {
            hVar.a();
        }
        wVar.b();
        if (Build.VERSION.SDK_INT >= 33) {
            m.c(this, this.f3130A);
        }
        this.f3130A = null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f3134m.f3151d) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && (motionEvent.getX() < 0.0f || motionEvent.getX() >= getWidth() || motionEvent.getY() < 0.0f || motionEvent.getY() >= getHeight())) {
            D2.a aVar = this.f3133l;
            if (aVar != null) {
                aVar.a();
            }
            return true;
        }
        if (motionEvent == null || motionEvent.getAction() != 4) {
            return super.onTouchEvent(motionEvent);
        }
        D2.a aVar2 = this.f3133l;
        if (aVar2 != null) {
            aVar2.a();
        }
        return true;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i4) {
    }

    public final void setParentLayoutDirection(P0.k kVar) {
        this.f3141t = kVar;
    }

    /* JADX INFO: renamed from: setPopupContentSize-fhxjrPA, reason: not valid java name */
    public final void m1setPopupContentSizefhxjrPA(P0.j jVar) {
        this.f3142u.setValue(jVar);
    }

    public final void setPositionProvider(w wVar) {
        this.f3140s = wVar;
    }

    public final void setTestTag(String str) {
        this.f3135n = str;
    }
}
