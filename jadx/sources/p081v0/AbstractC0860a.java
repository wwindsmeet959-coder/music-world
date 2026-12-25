package p081v0;

import D0.C0042a;
import E2.w;
import I1.c;
import J.C0120l0;
import J.C0127p;
import J.C0147z0;
import J.EnumC0135t0;
import J.W;
import J.X;
import J.r;
import Q2.AbstractC0180y;
import Q2.P;
import R2.d;
import V.b;
import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.InterfaceC0425t;
import androidx.lifecycle.N;
import androidx.media3.extractor.metadata.id3.a;
import com.ar.music.app.R;
import h3.e;
import java.lang.ref.WeakReference;
import p064q2.n;
import p067r2.x;
import p077u0.f0;
import p079u2.i;
import p079u2.j;

/* JADX INFO: renamed from: v0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0860a extends ViewGroup {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public WeakReference f11853d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public IBinder f11854e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public j1 f11855f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public r f11856g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e f11857h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f11858i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f11859j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f11860k;

    public AbstractC0860a(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        setClipChildren(false);
        setClipToPadding(false);
        ViewOnAttachStateChangeListenerC0903w viewOnAttachStateChangeListenerC0903w = new ViewOnAttachStateChangeListenerC0903w(1, this);
        addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC0903w);
        a aVar = new a(10);
        x.j(this).f7969a.add(aVar);
        this.f11857h = new e(this, viewOnAttachStateChangeListenerC0903w, aVar, 7);
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    private final void setParentContext(r rVar) {
        if (this.f11856g != rVar) {
            this.f11856g = rVar;
            if (rVar != null) {
                this.f11853d = null;
            }
            j1 j1Var = this.f11855f;
            if (j1Var != null) {
                j1Var.a();
                this.f11855f = null;
                if (isAttachedToWindow()) {
                    c();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.f11854e != iBinder) {
            this.f11854e = iBinder;
            this.f11853d = null;
        }
    }

    public abstract void a(C0127p c0127p, int i4);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final void addView(View view) {
        b();
        super.addView(view);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i4, ViewGroup.LayoutParams layoutParams) {
        b();
        return super.addViewInLayout(view, i4, layoutParams);
    }

    public final void b() {
        if (this.f11859j) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    public final void c() {
        if (this.f11855f == null) {
            try {
                this.f11859j = true;
                this.f11855f = l1.a(this, f(), new R.a(-656146368, true, new C0042a(12, this)));
            } finally {
                this.f11859j = false;
            }
        }
    }

    public void d(boolean z3, int i4, int i5, int i6, int i7) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i6 - i4) - getPaddingRight(), (i7 - i5) - getPaddingBottom());
        }
    }

    public void e(int i4, int i5) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i4, i5);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i4) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i4)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i5) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i5)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:103:0x0022 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:21:0x0040 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:24:0x004b */
    /* JADX WARN: Code duplicated, block: B:34:0x0071  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [J.r] */
    /* JADX WARN: Type inference failed for: r1v1, types: [J.r] */
    /* JADX WARN: Type inference failed for: r1v17, types: [J.z0] */
    /* JADX WARN: Type inference failed for: r1v2, types: [J.r] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r1v47 */
    /* JADX WARN: Type inference failed for: r1v48 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v36 */
    public final r f() {
        i iVar;
        C0120l0 c0120l0;
        r rVar;
        int i4 = 2;
        ?? B3 = this.f11856g;
        if (B3 == 0) {
            B3 = f1.b(this);
            if (B3 == 0) {
                ViewParent parent = getParent();
                B3 = B3;
                while (B3 == 0 && (parent instanceof View)) {
                    r rVarB = f1.b((View) parent);
                    parent = parent.getParent();
                    B3 = rVarB;
                }
            }
            if (B3 != 0) {
                ?? r4 = (!(B3 instanceof C0147z0) || ((EnumC0135t0) ((C0147z0) B3).f2196r.getValue()).compareTo(EnumC0135t0.f2115e) > 0) ? B3 : 0;
                if (r4 != 0) {
                    this.f11853d = new WeakReference(r4);
                }
            } else {
                B3 = 0;
            }
            if (B3 == 0) {
                WeakReference weakReference = this.f11853d;
                if (weakReference == null || (rVar = (r) weakReference.get()) == null) {
                    B3 = 0;
                } else {
                    boolean z3 = rVar instanceof C0147z0;
                    B3 = rVar;
                    if (z3) {
                        int iCompareTo = ((EnumC0135t0) ((C0147z0) rVar).f2196r.getValue()).compareTo(EnumC0135t0.f2115e);
                        B3 = rVar;
                        if (iCompareTo <= 0) {
                            B3 = 0;
                        }
                    }
                }
                if (B3 == 0) {
                    if (!isAttachedToWindow()) {
                        p013d1.r.r("Cannot locate windowRecomposer; View " + this + " is not attached to a window");
                        throw null;
                    }
                    Object parent2 = getParent();
                    View view = this;
                    while (parent2 instanceof View) {
                        View view2 = (View) parent2;
                        if (view2.getId() == 16908290) {
                            break;
                        }
                        view = view2;
                        parent2 = view2.getParent();
                    }
                    r rVarB2 = f1.b(view);
                    if (rVarB2 == null) {
                        ((V0) X0.f11846a.get()).getClass();
                        i iVar2 = j.f11434d;
                        n nVar = V.f11829p;
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            iVar = (i) V.f11829p.getValue();
                        } else {
                            iVar = (i) V.f11830q.get();
                            if (iVar == null) {
                                throw new IllegalStateException("no AndroidUiDispatcher for this thread");
                            }
                        }
                        i iVarZ = iVar.z(iVar2);
                        X x3 = (X) iVarZ.f(W.f1971e);
                        if (x3 != null) {
                            c0120l0 = new C0120l0(x3);
                            c cVar = (c) c0120l0.f2027f;
                            synchronized (cVar.f1788b) {
                                cVar.f1787a = false;
                            }
                        } else {
                            c0120l0 = null;
                        }
                        w wVar = new w();
                        i c0898t0 = (V.r) iVarZ.f(b.f3676s);
                        if (c0898t0 == null) {
                            c0898t0 = new C0898t0();
                            wVar.f881d = c0898t0;
                        }
                        if (c0120l0 != null) {
                            iVar2 = c0120l0;
                        }
                        i iVarZ2 = iVarZ.z(iVar2).z(c0898t0);
                        C0147z0 c0147z0 = new C0147z0(iVarZ2);
                        synchronized (c0147z0.f2180b) {
                            c0147z0.f2195q = true;
                        }
                        V2.c cVarA = AbstractC0180y.a(iVarZ2);
                        InterfaceC0425t interfaceC0425tE = N.e(view);
                        N nA = interfaceC0425tE != null ? interfaceC0425tE.a() : null;
                        if (nA == null) {
                            p013d1.r.s("ViewTreeLifecycleOwner not found from " + view);
                            throw null;
                        }
                        view.addOnAttachStateChangeListener(new Y0(view, c0147z0));
                        nA.a(new c1(cVarA, c0120l0, c0147z0, wVar, view));
                        view.setTag(R.id.androidx_compose_ui_view_composition_context, c0147z0);
                        P p4 = P.f2929d;
                        Handler handler = view.getHandler();
                        int i5 = R2.e.f3040a;
                        view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0903w(i4, AbstractC0180y.q(p4, new d(handler, "windowRecomposer cleanup", false).f3039i, null, new W0(c0147z0, view, null), 2)));
                        B3 = c0147z0;
                    } else {
                        if (!(rVarB2 instanceof C0147z0)) {
                            throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer");
                        }
                        B3 = (C0147z0) rVarB2;
                    }
                    ?? r5 = ((EnumC0135t0) B3.f2196r.getValue()).compareTo(EnumC0135t0.f2115e) > 0 ? B3 : 0;
                    if (r5 != 0) {
                        this.f11853d = new WeakReference(r5);
                    }
                }
            }
        }
        return B3;
    }

    public final boolean getHasComposition() {
        return this.f11855f != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.f11858i;
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.f11860k || super.isTransitionGroup();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setPreviousAttachedWindowToken(getWindowToken());
        if (getShouldCreateCompositionOnAttachedToWindow()) {
            c();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
        d(z3, i4, i5, i6, i7);
    }

    @Override // android.view.View
    public final void onMeasure(int i4, int i5) {
        c();
        e(i4, i5);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i4) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        childAt.setLayoutDirection(i4);
    }

    public final void setParentCompositionContext(r rVar) {
        setParentContext(rVar);
    }

    public final void setShowLayoutBounds(boolean z3) {
        this.f11858i = z3;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((C0897t) ((f0) childAt)).setShowLayoutBounds(z3);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z3) {
        super.setTransitionGroup(z3);
        this.f11860k = true;
    }

    public final void setViewCompositionStrategy(M0 m4) {
        e eVar = this.f11857h;
        if (eVar != null) {
            eVar.a();
        }
        ((K) m4).getClass();
        ViewOnAttachStateChangeListenerC0903w viewOnAttachStateChangeListenerC0903w = new ViewOnAttachStateChangeListenerC0903w(1, this);
        addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC0903w);
        a aVar = new a(10);
        x.j(this).f7969a.add(aVar);
        this.f11857h = new e(this, viewOnAttachStateChangeListenerC0903w, aVar, 7);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i4) {
        b();
        super.addView(view, i4);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i4, ViewGroup.LayoutParams layoutParams, boolean z3) {
        b();
        return super.addViewInLayout(view, i4, layoutParams, z3);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i4, int i5) {
        b();
        super.addView(view, i4, i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        b();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i4, ViewGroup.LayoutParams layoutParams) {
        b();
        super.addView(view, i4, layoutParams);
    }
}
