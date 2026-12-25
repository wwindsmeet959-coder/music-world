package p081v0;

import A.A;
import A.C0010g;
import A0.m;
import B0.o;
import C.S;
import C.c0;
import D0.I;
import D2.c;
import E2.l;
import F.t;
import I0.C0091h;
import I0.InterfaceC0093j;
import I0.InterfaceC0094k;
import J.C0103d;
import J.C0116j0;
import J.C0134t;
import J.G;
import J.W;
import J0.n;
import J0.w;
import J0.x;
import J0.z;
import L.d;
import P0.k;
import Q2.AbstractC0180y;
import Q2.a0;
import S0.p;
import T.C0184c;
import V.s;
import W.a;
import W.f;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.ui.focus.b;
import androidx.compose.ui.semantics.EmptySemanticsElement;
import androidx.lifecycle.InterfaceC0411e;
import androidx.lifecycle.InterfaceC0425t;
import androidx.lifecycle.N;
import androidx.media3.common.util.Log;
import androidx.media3.extractor.ts.TsExtractor;
import androidx.room.q;
import f3.j;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import p001a0.g;
import p009c0.AbstractC0514p;
import p009c0.C0501c;
import p009c0.C0504f;
import p009c0.C0516s;
import p009c0.M;
import p013d1.AbstractC0563p;
import p013d1.L;
import p053o.AbstractC0649j;
import p054o0.C;
import p054o0.e;
import p054o0.u;
import p054o0.v;
import p064q2.h;
import p064q2.y;
import p069s0.E;
import p069s0.P;
import p069s0.T;
import p069s0.U;
import p077u0.AbstractC0807f;
import p077u0.AbstractC0815n;
import p077u0.C0820t;
import p077u0.D;
import p077u0.F;
import p077u0.K;
import p077u0.Q;
import p077u0.Z;
import p077u0.e0;
import p077u0.f0;
import p077u0.h0;
import p077u0.k0;
import p077u0.l0;
import p077u0.n0;
import p077u0.r;
import p079u2.i;

/* JADX INFO: renamed from: v0.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0897t extends ViewGroup implements f0, l0, InterfaceC0411e {

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public static Class f12011B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public static Method f12012C0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final a f12013A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public final C0892q f12014A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f12015B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final C0874h f12016C;
    public final h0 D;
    public boolean E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public Z f12017F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public C0883l0 f12018G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public P0.a f12019H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f12020I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final Q f12021J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final X f12022K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public long f12023L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final int[] f12024M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final float[] f12025N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final float[] f12026O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final float[] f12027P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public long f12028Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public boolean f12029R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public long f12030S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f12031T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final C0116j0 f12032U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final G f12033V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public c f12034W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final ViewTreeObserverOnGlobalLayoutListenerC0876i f12035a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final ViewTreeObserverOnScrollChangedListenerC0878j f12036b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final ViewTreeObserverOnTouchModeChangeListenerC0880k f12037c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f12038d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final z f12039d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f12040e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final x f12041e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final F f12042f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final AtomicReference f12043f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0116j0 f12044g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final C0873g0 f12045g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f12046h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final C0891p0 f12047h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public i f12048i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final C0116j0 f12049i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ViewOnDragListenerC0881k0 f12050j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f12051j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final U0 f12052k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final C0116j0 f12053k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0516s f12054l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final p038k0.b f12055l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final D f12056m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final p042l0.c f12057m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C0897t f12058n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final p073t0.c f12059n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final o f12060o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final S f12061o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final D f12062p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public MotionEvent f12063p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public X.c f12064q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public long f12065q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C0872g f12066r;
    public final A r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final C0504f f12067s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final d f12068s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final f f12069t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public final q f12070t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ArrayList f12071u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final t f12072u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ArrayList f12073v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f12074v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f12075w;
    public final r w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final e f12076x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final InterfaceC0861a0 f12077x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final F.F f12078y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public boolean f12079y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public c f12080z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final m f12081z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v14, types: [v0.i] */
    /* JADX WARN: Type inference failed for: r3v15, types: [v0.j] */
    /* JADX WARN: Type inference failed for: r3v16, types: [v0.k] */
    public C0897t(Context context, i iVar) {
        k kVar;
        super(context);
        int i4 = 0;
        this.f12038d = 9205357640488583168L;
        int i5 = 1;
        this.f12040e = true;
        this.f12042f = new F();
        P0.d dVarD = p3.d.d(context);
        W w3 = W.f1973g;
        this.f12044g = C0103d.N(dVarD, w3);
        B0.d dVar = new B0.d();
        EmptySemanticsElement emptySemanticsElement = new EmptySemanticsElement(dVar);
        this.f12046h = new b(new a0(1, this, C0897t.class, "registerOnEndApplyChangesListener", "registerOnEndApplyChangesListener(Lkotlin/jvm/functions/Function0;)V", 0, 1), new j(2, this, C0897t.class, "onRequestFocusForOwner", "onRequestFocusForOwner-7o62pno(Landroidx/compose/ui/focus/FocusDirection;Landroidx/compose/ui/geometry/Rect;)Z", 0, 1), new a0(1, this, C0897t.class, "onMoveFocusInChildren", "onMoveFocusInChildren-3ESFkO8(I)Z", 0, 2), new p001a0.e(0, this, C0897t.class, "onClearFocusForOwner", "onClearFocusForOwner()V", 0, 5), new p001a0.e(0, this, C0897t.class, "onFetchFocusRect", "onFetchFocusRect()Landroidx/compose/ui/geometry/Rect;", 0, 6), new C0886n(this, C0897t.class, "layoutDirection", "getLayoutDirection()Landroidx/compose/ui/unit/LayoutDirection;", 0));
        ViewOnDragListenerC0881k0 viewOnDragListenerC0881k0 = new ViewOnDragListenerC0881k0();
        this.f12048i = iVar;
        this.f12050j = viewOnDragListenerC0881k0;
        this.f12052k = new U0();
        V.q qVarA = androidx.compose.ui.input.key.a.a(new C0890p(this, i4));
        V.q qVarA2 = androidx.compose.ui.input.rotary.a.a();
        this.f12054l = new C0516s();
        D d4 = new D(false, 3, 0);
        d4.W(U.f10634b);
        d4.U(getDensity());
        d4.X(emptySemanticsElement.c(qVarA2).c(qVarA).c(((b) getFocusOwner()).f5839i).c(viewOnDragListenerC0881k0.f11947c));
        this.f12056m = d4;
        this.f12058n = this;
        this.f12060o = new o(getRoot(), dVar);
        D d5 = new D(this);
        this.f12062p = d5;
        this.f12064q = new X.c(this, new p001a0.e(0, this, K.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;", 1, 4));
        C0872g c0872g = new C0872g();
        Object systemService = context.getSystemService("accessibility");
        l.c("null cannot be cast to non-null type android.view.accessibility.AccessibilityManager", systemService);
        this.f12066r = c0872g;
        this.f12067s = new C0504f(this);
        this.f12069t = new f();
        this.f12071u = new ArrayList();
        this.f12076x = new e();
        D root = getRoot();
        F.F f4 = new F.F();
        f4.f897b = root;
        f4.f898c = new C0091h((C0820t) root.f11148y.f2107c);
        f4.f899d = new k3.d(6);
        f4.f900e = new r();
        this.f12078y = f4;
        this.f12080z = C0884m.f11953f;
        this.f12013A = new a(this, getAutofillTree());
        this.f12016C = new C0874h(context);
        this.D = new h0(new C0890p(this, i5));
        this.f12021J = new Q(getRoot());
        this.f12022K = new X(ViewConfiguration.get(context));
        this.f12023L = android.support.v4.media.session.b.d(Log.LOG_LEVEL_OFF, Log.LOG_LEVEL_OFF);
        this.f12024M = new int[]{0, 0};
        float[] fArrA = p009c0.D.a();
        this.f12025N = fArrA;
        this.f12026O = p009c0.D.a();
        this.f12027P = p009c0.D.a();
        this.f12028Q = -1L;
        this.f12030S = 9187343241974906880L;
        this.f12031T = true;
        W w4 = W.f1975i;
        this.f12032U = C0103d.N(null, w4);
        this.f12033V = C0103d.F(new r(this, i5));
        this.f12035a0 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: v0.i
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.f11928a.J();
            }
        };
        this.f12036b0 = new ViewTreeObserver.OnScrollChangedListener() { // from class: v0.j
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                this.f11934a.J();
            }
        };
        this.f12037c0 = new ViewTreeObserver.OnTouchModeChangeListener() { // from class: v0.k
            @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
            public final void onTouchModeChanged(boolean z3) {
                p042l0.c cVar = this.f11944a.f12057m0;
                int i6 = z3 ? 1 : 2;
                cVar.getClass();
                cVar.f8821a.setValue(new p042l0.a(i6));
            }
        };
        z zVar = new z(getView(), this);
        this.f12039d0 = zVar;
        this.f12041e0 = new x(zVar);
        this.f12043f0 = new AtomicReference(null);
        this.f12045g0 = new C0873g0(getTextInputService());
        this.f12047h0 = new C0891p0();
        this.f12049i0 = C0103d.N(p000a.a.d0(context), w3);
        Configuration configuration = context.getResources().getConfiguration();
        int i6 = Build.VERSION.SDK_INT;
        this.f12051j0 = i6 >= 31 ? configuration.fontWeightAdjustment : 0;
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        k kVar2 = k.f2771d;
        if (layoutDirection != 0) {
            kVar = layoutDirection != 1 ? null : k.f2772e;
        } else {
            kVar = kVar2;
        }
        this.f12053k0 = C0103d.N(kVar != null ? kVar : kVar2, w4);
        this.f12055l0 = new p038k0.b(this);
        this.f12057m0 = new p042l0.c(isInTouchMode() ? 1 : 2);
        this.f12059n0 = new p073t0.c(this);
        this.f12061o0 = new S(this);
        this.r0 = new A(27);
        this.f12068s0 = new d(new D2.a[16]);
        this.f12070t0 = new q(2, this);
        this.f12072u0 = new t(11, this);
        this.w0 = new r(this, i4);
        this.f12077x0 = i6 < 29 ? new W0.d(fArrA) : new C0863b0();
        addOnAttachStateChangeListener(this.f12064q);
        setWillNotDraw(false);
        setFocusable(true);
        J.f11754a.a(this, 1, false);
        setFocusableInTouchMode(true);
        setClipChildren(false);
        int i7 = AbstractC0563p.f7539a;
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        setAccessibilityDelegate(d5.f7523b);
        setOnDragListener(viewOnDragListenerC0881k0);
        getRoot().e(this);
        if (i6 >= 29) {
            F.f11740a.a(this);
        }
        this.f12081z0 = i6 >= 31 ? new m() : null;
        this.f12014A0 = new C0892q(this);
    }

    public static final boolean e(C0897t c0897t, p001a0.b bVar, p005b0.d dVar) {
        Integer numJ;
        if (c0897t.isFocused() || c0897t.hasFocus()) {
            return true;
        }
        return super.requestFocus((bVar == null || (numJ = p001a0.d.J(bVar.f5554a)) == null) ? TsExtractor.TS_STREAM_TYPE_HDMV_DTS : numJ.intValue(), dVar != null ? AbstractC0514p.C(dVar) : null);
    }

    public static void g(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = viewGroup.getChildAt(i4);
            if (childAt instanceof C0897t) {
                ((C0897t) childAt).w();
            } else if (childAt instanceof ViewGroup) {
                g((ViewGroup) childAt);
            }
        }
    }

    @p064q2.c
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C0882l get_viewTreeOwners() {
        return (C0882l) this.f12032U.getValue();
    }

    public static long h(int i4) {
        long j4;
        long j5;
        int mode = View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i4);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                j4 = ((long) 0) << 32;
                size = Log.LOG_LEVEL_OFF;
            } else {
                if (mode != 1073741824) {
                    throw new IllegalStateException();
                }
                j5 = size;
                j4 = j5 << 32;
            }
            return j4 | j5;
        }
        j4 = ((long) 0) << 32;
        j5 = size;
        return j4 | j5;
    }

    public static View k(View view, int i4) throws NoSuchMethodException {
        if (Build.VERSION.SDK_INT < 29) {
            Method declaredMethod = View.class.getDeclaredMethod("getAccessibilityViewId", null);
            declaredMethod.setAccessible(true);
            if (l.a(declaredMethod.invoke(view, null), Integer.valueOf(i4))) {
                return view;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i5 = 0; i5 < childCount; i5++) {
                    View viewK = k(viewGroup.getChildAt(i5), i4);
                    if (viewK != null) {
                        return viewK;
                    }
                }
            }
        }
        return null;
    }

    public static void n(D d4) {
        d4.z();
        d dVarV = d4.v();
        int i4 = dVarV.f2478f;
        if (i4 > 0) {
            Object[] objArr = dVarV.f2476d;
            int i5 = 0;
            do {
                n((D) objArr[i5]);
                i5++;
            } while (i5 < i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    /* JADX WARN: Code duplicated, block: B:37:0x007f  */
    public static boolean p(MotionEvent motionEvent) {
        boolean z3;
        float x3 = motionEvent.getX();
        if (Float.isInfinite(x3) || Float.isNaN(x3)) {
            z3 = true;
        } else {
            float y3 = motionEvent.getY();
            if (Float.isInfinite(y3) || Float.isNaN(y3)) {
                z3 = true;
            } else {
                float rawX = motionEvent.getRawX();
                if (Float.isInfinite(rawX) || Float.isNaN(rawX)) {
                    z3 = true;
                } else {
                    float rawY = motionEvent.getRawY();
                    if (Float.isInfinite(rawY) || Float.isNaN(rawY)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                }
            }
        }
        if (!z3) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i4 = 1; i4 < pointerCount; i4++) {
                float x4 = motionEvent.getX(i4);
                if (Float.isInfinite(x4) || Float.isNaN(x4)) {
                    z3 = true;
                } else {
                    float y4 = motionEvent.getY(i4);
                    if (Float.isInfinite(y4) || Float.isNaN(y4) || (Build.VERSION.SDK_INT >= 29 && !C0900u0.f12084a.a(motionEvent, i4))) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                }
                if (z3) {
                    break;
                }
            }
        }
        return z3;
    }

    private void setDensity(P0.b bVar) {
        this.f12044g.setValue(bVar);
    }

    private void setFontFamilyResolver(InterfaceC0094k interfaceC0094k) {
        this.f12049i0.setValue(interfaceC0094k);
    }

    private void setLayoutDirection(k kVar) {
        this.f12053k0.setValue(kVar);
    }

    private final void set_viewTreeOwners(C0882l c0882l) {
        this.f12032U.setValue(c0882l);
    }

    public final void A(D d4, boolean z3, boolean z4) {
        Q q4 = this.f12021J;
        if (!z3) {
            q4.getClass();
            int iB = AbstractC0649j.b(d4.f11149z.f11208c);
            if (iB == 0 || iB == 1 || iB == 2 || iB == 3) {
                return;
            }
            if (iB != 4) {
                throw new B1.c();
            }
            K k4 = d4.f11149z;
            if (!z4 && d4.E() == k4.f11223r.f11200u && (k4.f11209d || k4.f11210e)) {
                return;
            }
            k4.f11210e = true;
            k4.f11211f = true;
            if (!d4.f11124G && k4.f11223r.f11200u) {
                D dS = d4.s();
                if ((dS == null || !dS.f11149z.f11210e) && (dS == null || !dS.f11149z.f11209d)) {
                    q4.f11249b.r(d4, false);
                }
                if (q4.f11251d) {
                    return;
                }
                E(null);
                return;
            }
            return;
        }
        q4.getClass();
        int iB2 = AbstractC0649j.b(d4.f11149z.f11208c);
        if (iB2 != 0) {
            if (iB2 == 1) {
                return;
            }
            if (iB2 != 2) {
                if (iB2 == 3) {
                    return;
                }
                if (iB2 != 4) {
                    throw new B1.c();
                }
            }
        }
        K k5 = d4.f11149z;
        if ((k5.f11212g || k5.f11213h) && !z4) {
            return;
        }
        k5.f11213h = true;
        k5.f11214i = true;
        k5.f11210e = true;
        k5.f11211f = true;
        if (d4.f11124G) {
            return;
        }
        D dS2 = d4.s();
        boolean zA = l.a(d4.G(), Boolean.TRUE);
        A a3 = q4.f11249b;
        if (zA && ((dS2 == null || !dS2.f11149z.f11212g) && (dS2 == null || !dS2.f11149z.f11213h))) {
            a3.r(d4, true);
        } else if (d4.E() && ((dS2 == null || !dS2.f11149z.f11210e) && (dS2 == null || !dS2.f11149z.f11209d))) {
            a3.r(d4, false);
        }
        if (q4.f11251d) {
            return;
        }
        E(null);
    }

    public final void B() {
        D d4 = this.f12062p;
        d4.f11735y = true;
        if (d4.q() && !d4.f11710J) {
            d4.f11710J = true;
            d4.f11722l.post(d4.f11711K);
        }
        X.c cVar = this.f12064q;
        cVar.f5224k = true;
        if (!cVar.e() || cVar.f5232s) {
            return;
        }
        cVar.f5232s = true;
        cVar.f5227n.post(cVar.f5233t);
    }

    public final void C() {
        if (this.f12029R) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.f12028Q) {
            this.f12028Q = jCurrentAnimationTimeMillis;
            InterfaceC0861a0 interfaceC0861a0 = this.f12077x0;
            float[] fArr = this.f12026O;
            interfaceC0861a0.a(this, fArr);
            K.m(fArr, this.f12027P);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            int[] iArr = this.f12024M;
            view.getLocationOnScreen(iArr);
            float f4 = iArr[0];
            float f5 = iArr[1];
            view.getLocationInWindow(iArr);
            this.f12030S = p000a.a.P(f4 - iArr[0], f5 - iArr[1]);
        }
    }

    public final void D(e0 e0Var) {
        A a3;
        Reference referencePoll;
        d dVar;
        if (this.f12018G != null) {
            p pVar = P0.f11796s;
        }
        do {
            a3 = this.r0;
            referencePoll = ((ReferenceQueue) a3.f2f).poll();
            dVar = (d) a3.f1e;
            if (referencePoll != null) {
                dVar.n(referencePoll);
            }
        } while (referencePoll != null);
        dVar.c(new WeakReference(e0Var, (ReferenceQueue) a3.f2f));
    }

    public final void E(D d4) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (d4 != null) {
            while (d4 != null && d4.f11149z.f11223r.f11193n == 1) {
                if (!this.f12020I) {
                    D dS = d4.s();
                    if (dS == null) {
                        break;
                    }
                    long j4 = ((C0820t) dS.f11148y.f2107c).f10627g;
                    if (P0.a.f(j4) && P0.a.e(j4)) {
                        break;
                    }
                }
                d4 = d4.s();
            }
            if (d4 == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    public final long F(long j4) {
        C();
        float fD = p005b0.c.d(j4) - p005b0.c.d(this.f12030S);
        float fE = p005b0.c.e(j4) - p005b0.c.e(this.f12030S);
        return p009c0.D.b(p000a.a.P(fD, fE), this.f12027P);
    }

    public final int G(MotionEvent motionEvent) {
        Object obj;
        int iE = 0;
        if (this.f12079y0) {
            this.f12079y0 = false;
            int metaState = motionEvent.getMetaState();
            this.f12052k.getClass();
            U0.f11827b.setValue(new v(metaState));
        }
        e eVar = this.f12076x;
        A a3 = eVar.a(motionEvent, this);
        F.F f4 = this.f12078y;
        if (a3 != null) {
            ArrayList arrayList = (ArrayList) a3.f1e;
            int size = arrayList.size() - 1;
            if (size < 0) {
                obj = null;
                break;
            }
            while (true) {
                int i4 = size - 1;
                obj = arrayList.get(size);
                if (((u) obj).f9508e) {
                    break;
                }
                if (i4 < 0) {
                    obj = null;
                    break;
                }
                size = i4;
            }
            u uVar = (u) obj;
            if (uVar != null) {
                this.f12038d = uVar.f9507d;
            }
            iE = f4.e(a3, this, q(motionEvent));
            int actionMasked = motionEvent.getActionMasked();
            if ((actionMasked == 0 || actionMasked == 5) && (iE & 1) == 0) {
                int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                eVar.f9456c.delete(pointerId);
                eVar.f9455b.delete(pointerId);
            }
        } else {
            f4.f();
        }
        return iE;
    }

    public final void H(MotionEvent motionEvent, int i4, long j4, boolean z3) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (i4 != 9 && i4 != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i5 = 0; i5 < pointerCount; i5++) {
            pointerPropertiesArr[i5] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i6 = 0; i6 < pointerCount; i6++) {
            pointerCoordsArr[i6] = new MotionEvent.PointerCoords();
        }
        int i7 = 0;
        while (i7 < pointerCount) {
            int i8 = ((actionIndex < 0 || i7 < actionIndex) ? 0 : 1) + i7;
            motionEvent.getPointerProperties(i8, pointerPropertiesArr[i7]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i7];
            motionEvent.getPointerCoords(i8, pointerCoords);
            long jS = s(p000a.a.P(pointerCoords.x, pointerCoords.y));
            pointerCoords.x = p005b0.c.d(jS);
            pointerCoords.y = p005b0.c.e(jS);
            i7++;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j4 : motionEvent.getDownTime(), j4, i4, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z3 ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        A a3 = this.f12076x.a(motionEventObtain, this);
        l.b(a3);
        this.f12078y.e(a3, this, true);
        motionEventObtain.recycle();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void I(C0010g c0010g, w2.c cVar) {
        C0895s c0895s;
        if (cVar instanceof C0895s) {
            c0895s = (C0895s) cVar;
            int i4 = c0895s.f12002f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0895s.f12002f = i4 - Integer.MIN_VALUE;
            } else {
                c0895s = new C0895s(this, cVar);
            }
        } else {
            c0895s = new C0895s(this, cVar);
        }
        Object obj = c0895s.f12000d;
        p083v2.a aVar = p083v2.a.f12117d;
        int i5 = c0895s.f12002f;
        if (i5 == 0) {
            p064q2.a.e(obj);
            AtomicReference atomicReference = this.f12043f0;
            C0890p c0890p = new C0890p(this, 2);
            c0895s.f12002f = 1;
            if (AbstractC0180y.e(new V.t(c0890p, atomicReference, c0010g, null), c0895s) == aVar) {
                return;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        throw new B1.c();
    }

    public final void J() {
        int[] iArr = this.f12024M;
        getLocationOnScreen(iArr);
        long j4 = this.f12023L;
        int i4 = (int) (j4 >> 32);
        int i5 = (int) (j4 & 4294967295L);
        boolean z3 = false;
        int i6 = iArr[0];
        if (i4 != i6 || i5 != iArr[1]) {
            this.f12023L = android.support.v4.media.session.b.d(i6, iArr[1]);
            if (i4 != Integer.MAX_VALUE && i5 != Integer.MAX_VALUE) {
                getRoot().f11149z.f11223r.A0();
                z3 = true;
            }
        }
        this.f12021J.a(z3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        a aVar = this.f12013A;
        if (aVar != null) {
            int size = sparseArray.size();
            for (int i4 = 0; i4 < size; i4++) {
                int iKeyAt = sparseArray.keyAt(i4);
                AutofillValue autofillValue = (AutofillValue) sparseArray.get(iKeyAt);
                W.d dVar = W.d.f5144a;
                if (dVar.d(autofillValue)) {
                    dVar.i(autofillValue).toString();
                    if (aVar.f5141b.f5146a.get(Integer.valueOf(iKeyAt)) != null) {
                        throw new ClassCastException();
                    }
                } else {
                    if (dVar.b(autofillValue)) {
                        throw new h("An operation is not implemented: b/138604541: Add onFill() callback for date");
                    }
                    if (dVar.c(autofillValue)) {
                        throw new h("An operation is not implemented: b/138604541: Add onFill() callback for list");
                    }
                    if (dVar.e(autofillValue)) {
                        throw new h("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                    }
                }
            }
        }
    }

    @Override // androidx.lifecycle.InterfaceC0411e
    public final void b(InterfaceC0425t interfaceC0425t) {
        setShowLayoutBounds(C0891p0.a());
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i4) {
        return this.f12062p.e(i4, false, this.f12038d);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i4) {
        return this.f12062p.e(i4, true, this.f12038d);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z3;
        if (!isAttachedToWindow()) {
            n(getRoot());
        }
        t(true);
        synchronized (T.p.f3300b) {
            p041l.D d4 = ((C0184c) T.p.f3307i.get()).f3261h;
            z3 = d4 != null && d4.h();
        }
        if (z3) {
            T.p.a();
        }
        this.f12075w = true;
        C0516s c0516s = this.f12054l;
        C0501c c0501c = c0516s.f7291a;
        Canvas canvas2 = c0501c.f7262a;
        c0501c.f7262a = canvas;
        getRoot().j(c0501c, null);
        c0516s.f7291a.f7262a = canvas2;
        if (!this.f12071u.isEmpty()) {
            int size = this.f12071u.size();
            for (int i4 = 0; i4 < size; i4++) {
                ((e0) this.f12071u.get(i4)).i();
            }
        }
        if (P0.f11800w) {
            int iSave = canvas.save();
            canvas.clipRect(0.0f, 0.0f, 0.0f, 0.0f);
            super.dispatchDraw(canvas);
            canvas.restoreToCount(iSave);
        }
        this.f12071u.clear();
        this.f12075w = false;
        ArrayList arrayList = this.f12073v;
        if (arrayList != null) {
            this.f12071u.addAll(arrayList);
            arrayList.clear();
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        p062q0.a aVar;
        int size;
        C0134t c0134t;
        V.p pVarF;
        C0134t c0134t2;
        if (this.f12074v0) {
            t tVar = this.f12072u0;
            removeCallbacks(tVar);
            if (motionEvent.getActionMasked() == 8) {
                this.f12074v0 = false;
            } else {
                tVar.run();
            }
        }
        if (motionEvent.getActionMasked() != 8) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (p(motionEvent) || !isAttachedToWindow()) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (!motionEvent.isFromSource(4194304)) {
            return (m(motionEvent) & 1) != 0;
        }
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        motionEvent.getAxisValue(26);
        getContext();
        viewConfiguration.getScaledVerticalScrollFactor();
        getContext();
        viewConfiguration.getScaledHorizontalScrollFactor();
        motionEvent.getEventTime();
        motionEvent.getDeviceId();
        b bVar = (b) getFocusOwner();
        if (bVar.f5837g.a()) {
            throw new IllegalStateException("Dispatching rotary event while focus system is invalidated.");
        }
        p001a0.t tVarG = p001a0.d.g(bVar.f5836f);
        if (tVarG != null) {
            V.p pVar = tVarG.f3689d;
            if (!pVar.f3701p) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            D dV = AbstractC0807f.v(tVarG);
            loop0: while (true) {
                if (dV == null) {
                    pVarF = null;
                    break;
                }
                if ((((V.p) dV.f11148y.f2110f).f3692g & 16384) != 0) {
                    while (pVar != null) {
                        if ((pVar.f3691f & 16384) != 0) {
                            d dVar = null;
                            pVarF = pVar;
                            while (pVarF != null) {
                                if (pVarF instanceof p062q0.a) {
                                    break loop0;
                                }
                                if ((pVarF.f3691f & 16384) != 0 && (pVarF instanceof AbstractC0815n)) {
                                    int i4 = 0;
                                    for (V.p pVar2 = ((AbstractC0815n) pVarF).f11357r; pVar2 != null; pVar2 = pVar2.f3694i) {
                                        if ((pVar2.f3691f & 16384) != 0) {
                                            i4++;
                                            if (i4 == 1) {
                                                pVarF = pVar2;
                                            } else {
                                                if (dVar == null) {
                                                    dVar = new d(new V.p[16]);
                                                }
                                                if (pVarF != null) {
                                                    dVar.c(pVarF);
                                                    pVarF = null;
                                                }
                                                dVar.c(pVar2);
                                            }
                                        }
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                pVarF = AbstractC0807f.f(dVar);
                            }
                        }
                        pVar = pVar.f3693h;
                    }
                }
                dV = dV.s();
                pVar = (dV == null || (c0134t2 = dV.f11148y) == null) ? null : (n0) c0134t2.f2109e;
            }
            aVar = (p062q0.a) pVarF;
        } else {
            aVar = null;
        }
        if (aVar == null) {
            return false;
        }
        p062q0.a aVar2 = aVar;
        V.p pVar3 = aVar2.f3689d;
        if (!pVar3.f3701p) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        V.p pVar4 = pVar3.f3693h;
        D dV2 = AbstractC0807f.v(aVar);
        ArrayList arrayList = null;
        while (dV2 != null) {
            if ((((V.p) dV2.f11148y.f2110f).f3692g & 16384) != 0) {
                while (pVar4 != null) {
                    if ((pVar4.f3691f & 16384) != 0) {
                        V.p pVarF2 = pVar4;
                        d dVar2 = null;
                        while (pVarF2 != null) {
                            if (pVarF2 instanceof p062q0.a) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                arrayList.add(pVarF2);
                            } else if ((pVarF2.f3691f & 16384) != 0 && (pVarF2 instanceof AbstractC0815n)) {
                                int i5 = 0;
                                for (V.p pVar5 = ((AbstractC0815n) pVarF2).f11357r; pVar5 != null; pVar5 = pVar5.f3694i) {
                                    if ((pVar5.f3691f & 16384) != 0) {
                                        i5++;
                                        if (i5 == 1) {
                                            pVarF2 = pVar5;
                                        } else {
                                            if (dVar2 == null) {
                                                dVar2 = new d(new V.p[16]);
                                            }
                                            if (pVarF2 != null) {
                                                dVar2.c(pVarF2);
                                                pVarF2 = null;
                                            }
                                            dVar2.c(pVar5);
                                        }
                                    }
                                }
                                if (i5 == 1) {
                                }
                            }
                            pVarF2 = AbstractC0807f.f(dVar2);
                        }
                    }
                    pVar4 = pVar4.f3693h;
                }
            }
            dV2 = dV2.s();
            pVar4 = (dV2 == null || (c0134t = dV2.f11148y) == null) ? null : (n0) c0134t.f2109e;
        }
        if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
            while (true) {
                int i6 = size - 1;
                ((p062q0.a) arrayList.get(size)).getClass();
                if (i6 < 0) {
                    break;
                }
                size = i6;
            }
        }
        V.p pVarF3 = aVar2.f3689d;
        d dVar3 = null;
        while (pVarF3 != null) {
            if (pVarF3 instanceof p062q0.a) {
            } else if ((pVarF3.f3691f & 16384) != 0 && (pVarF3 instanceof AbstractC0815n)) {
                int i7 = 0;
                for (V.p pVar6 = ((AbstractC0815n) pVarF3).f11357r; pVar6 != null; pVar6 = pVar6.f3694i) {
                    if ((pVar6.f3691f & 16384) != 0) {
                        i7++;
                        if (i7 == 1) {
                            pVarF3 = pVar6;
                        } else {
                            if (dVar3 == null) {
                                dVar3 = new d(new V.p[16]);
                            }
                            if (pVarF3 != null) {
                                dVar3.c(pVarF3);
                                pVarF3 = null;
                            }
                            dVar3.c(pVar6);
                        }
                    }
                }
                if (i7 == 1) {
                }
            }
            pVarF3 = AbstractC0807f.f(dVar3);
        }
        V.p pVarF4 = aVar2.f3689d;
        d dVar4 = null;
        while (pVarF4 != null) {
            if (pVarF4 instanceof p062q0.a) {
            } else if ((pVarF4.f3691f & 16384) != 0 && (pVarF4 instanceof AbstractC0815n)) {
                int i8 = 0;
                for (V.p pVar7 = ((AbstractC0815n) pVarF4).f11357r; pVar7 != null; pVar7 = pVar7.f3694i) {
                    if ((pVar7.f3691f & 16384) != 0) {
                        i8++;
                        if (i8 == 1) {
                            pVarF4 = pVar7;
                        } else {
                            if (dVar4 == null) {
                                dVar4 = new d(new V.p[16]);
                            }
                            if (pVarF4 != null) {
                                dVar4.c(pVarF4);
                                pVarF4 = null;
                            }
                            dVar4.c(pVar7);
                        }
                    }
                }
                if (i8 == 1) {
                }
            }
            pVarF4 = AbstractC0807f.f(dVar4);
        }
        if (arrayList == null) {
            return false;
        }
        int size2 = arrayList.size();
        for (int i9 = 0; i9 < size2; i9++) {
            C0884m c0884m = ((p062q0.a) arrayList.get(i9)).f10103q;
        }
        return false;
    }

    /* JADX DEBUG: Class process forced to load method for inline: v0.D.A(v0.D, int, int, java.lang.Integer, int):void */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int i4;
        boolean z3 = this.f12074v0;
        t tVar = this.f12072u0;
        if (z3) {
            removeCallbacks(tVar);
            tVar.run();
        }
        if (p(motionEvent) || !isAttachedToWindow()) {
            return false;
        }
        D d4 = this.f12062p;
        AccessibilityManager accessibilityManager = d4.f11717g;
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            C0897t c0897t = d4.f11714d;
            if (action == 7 || action == 9) {
                float x3 = motionEvent.getX();
                float y3 = motionEvent.getY();
                c0897t.t(true);
                r rVar = new r();
                D root = c0897t.getRoot();
                long jP = p000a.a.P(x3, y3);
                C0134t c0134t = root.f11148y;
                Z z4 = (Z) c0134t.f2108d;
                M m4 = Z.f11280H;
                ((Z) c0134t.f2108d).Z0(Z.f11284L, z4.S0(jP, true), rVar, true, true);
                int iT = p067r2.m.t(rVar);
                while (true) {
                    if (-1 >= iT) {
                        i4 = Integer.MIN_VALUE;
                        break;
                    }
                    Object obj = rVar.f11366d[iT];
                    l.c("null cannot be cast to non-null type androidx.compose.ui.Modifier.Node", obj);
                    D dV = AbstractC0807f.v((V.p) obj);
                    if (c0897t.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(dV) != null) {
                        throw new ClassCastException();
                    }
                    if (dV.f11148y.f(8)) {
                        int iW = d4.w(dV.f11128e);
                        if (K.n(G2.a.e(dV, false))) {
                            i4 = iW;
                            break;
                        }
                    }
                    iT--;
                }
                c0897t.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
                int i5 = d4.f11715e;
                if (i5 != i4) {
                    d4.f11715e = i4;
                    D.A(d4, i4, 128, null, 12);
                    D.A(d4, i5, 256, null, 12);
                }
            } else if (action == 10) {
                int i6 = d4.f11715e;
                if (i6 == Integer.MIN_VALUE) {
                    c0897t.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
                } else if (i6 != Integer.MIN_VALUE) {
                    d4.f11715e = Integer.MIN_VALUE;
                    D.A(d4, Integer.MIN_VALUE, 128, null, 12);
                    D.A(d4, i6, 256, null, 12);
                }
            }
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 10 && q(motionEvent)) {
                if (motionEvent.getToolType(0) == 3 && motionEvent.getButtonState() != 0) {
                    return false;
                }
                MotionEvent motionEvent2 = this.f12063p0;
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                this.f12063p0 = MotionEvent.obtainNoHistory(motionEvent);
                this.f12074v0 = true;
                postDelayed(tVar, 8L);
                return false;
            }
        } else if (!r(motionEvent)) {
            return false;
        }
        return (m(motionEvent) & 1) != 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!isFocused()) {
            return ((b) getFocusOwner()).b(keyEvent, new c0(this, keyEvent, 10));
        }
        int metaState = keyEvent.getMetaState();
        this.f12052k.getClass();
        U0.f11827b.setValue(new v(metaState));
        return ((b) getFocusOwner()).b(keyEvent, g.f5563f) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        C0134t c0134t;
        if (isFocused()) {
            b bVar = (b) getFocusOwner();
            if (bVar.f5837g.a()) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated.");
            } else {
                p001a0.t tVarG = p001a0.d.g(bVar.f5836f);
                if (tVarG != null) {
                    V.p pVar = tVarG.f3689d;
                    if (!pVar.f3701p) {
                        throw new IllegalStateException("visitAncestors called on an unattached node");
                    }
                    D dV = AbstractC0807f.v(tVarG);
                    while (dV != null) {
                        if ((((V.p) dV.f11148y.f2110f).f3692g & 131072) != 0) {
                            while (pVar != null) {
                                if ((pVar.f3691f & 131072) != 0) {
                                    V.p pVarF = pVar;
                                    d dVar = null;
                                    while (pVarF != null) {
                                        if ((pVarF.f3691f & 131072) != 0 && (pVarF instanceof AbstractC0815n)) {
                                            int i4 = 0;
                                            for (V.p pVar2 = ((AbstractC0815n) pVarF).f11357r; pVar2 != null; pVar2 = pVar2.f3694i) {
                                                if ((pVar2.f3691f & 131072) != 0) {
                                                    i4++;
                                                    if (i4 == 1) {
                                                        pVarF = pVar2;
                                                    } else {
                                                        if (dVar == null) {
                                                            dVar = new d(new V.p[16]);
                                                        }
                                                        if (pVarF != null) {
                                                            dVar.c(pVarF);
                                                            pVarF = null;
                                                        }
                                                        dVar.c(pVar2);
                                                    }
                                                }
                                            }
                                            if (i4 == 1) {
                                            }
                                        }
                                        pVarF = AbstractC0807f.f(dVar);
                                    }
                                }
                                pVar = pVar.f3693h;
                            }
                        }
                        dV = dV.s();
                        pVar = (dV == null || (c0134t = dV.f11148y) == null) ? null : (n0) c0134t.f2109e;
                    }
                }
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideStructure(ViewStructure viewStructure) {
        if (Build.VERSION.SDK_INT < 28) {
            E.f11738a.a(viewStructure, getView());
        } else {
            super.dispatchProvideStructure(viewStructure);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f12074v0) {
            t tVar = this.f12072u0;
            removeCallbacks(tVar);
            MotionEvent motionEvent2 = this.f12063p0;
            l.b(motionEvent2);
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.f12074v0 = false;
            } else {
                tVar.run();
            }
        }
        if (p(motionEvent) || !isAttachedToWindow()) {
            return false;
        }
        if (motionEvent.getActionMasked() == 2 && !r(motionEvent)) {
            return false;
        }
        int iM = m(motionEvent);
        if ((iM & 2) != 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return (iM & 1) != 0;
    }

    public final View findViewByAccessibilityIdTraversal(int i4) throws IllegalAccessException, InvocationTargetException {
        View viewK = null;
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
                declaredMethod.setAccessible(true);
                Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(i4));
                if (objInvoke instanceof View) {
                    viewK = (View) objInvoke;
                }
            } else {
                viewK = k(this, i4);
            }
        } catch (NoSuchMethodException unused) {
        }
        return viewK;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i4) {
        if (view != null) {
            p005b0.d dVarD = p001a0.d.d(view);
            p001a0.b bVarK = p001a0.d.K(i4);
            if (l.a(((b) getFocusOwner()).c(bVarK != null ? bVarK.f5554a : 6, dVarD, C0884m.f11954g), Boolean.TRUE)) {
                return this;
            }
        }
        return super.focusSearch(view, i4);
    }

    public final Z getAndroidViewsHandler$ui_release() {
        if (this.f12017F == null) {
            Z z3 = new Z(getContext());
            this.f12017F = z3;
            addView(z3, -1);
            requestLayout();
        }
        Z z4 = this.f12017F;
        l.b(z4);
        return z4;
    }

    public W.b getAutofill() {
        return this.f12013A;
    }

    public f getAutofillTree() {
        return this.f12069t;
    }

    public final c getConfigurationChangeObserver() {
        return this.f12080z;
    }

    public final X.c getContentCaptureManager$ui_release() {
        return this.f12064q;
    }

    public i getCoroutineContext() {
        return this.f12048i;
    }

    public P0.b getDensity() {
        return (P0.b) this.f12044g.getValue();
    }

    public Y.a getDragAndDropManager() {
        return this.f12050j;
    }

    public p001a0.h getFocusOwner() {
        return this.f12046h;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        y yVar;
        p005b0.d dVarX = x();
        if (dVarX != null) {
            rect.left = Math.round(dVarX.f7062a);
            rect.top = Math.round(dVarX.f7063b);
            rect.right = Math.round(dVarX.f7064c);
            rect.bottom = Math.round(dVarX.f7065d);
            yVar = y.f10150a;
        } else {
            yVar = null;
        }
        if (yVar == null) {
            super.getFocusedRect(rect);
        }
    }

    public InterfaceC0094k getFontFamilyResolver() {
        return (InterfaceC0094k) this.f12049i0.getValue();
    }

    public InterfaceC0093j getFontLoader() {
        return this.f12047h0;
    }

    public p009c0.z getGraphicsContext() {
        return this.f12067s;
    }

    public p038k0.a getHapticFeedBack() {
        return this.f12055l0;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return this.f12021J.f11249b.z();
    }

    public p042l0.b getInputModeManager() {
        return this.f12057m0;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui_release() {
        return this.f12028Q;
    }

    @Override // android.view.View, android.view.ViewParent
    public k getLayoutDirection() {
        return (k) this.f12053k0.getValue();
    }

    public long getMeasureIteration() {
        Q q4 = this.f12021J;
        if (q4.f11250c) {
            return q4.f11254g;
        }
        p013d1.r.q("measureIteration should be only used during the measure/layout pass");
        throw null;
    }

    public p073t0.c getModifierLocalManager() {
        return this.f12059n0;
    }

    public P getPlacementScope() {
        int i4 = T.f10633b;
        return new E(1, this);
    }

    public p054o0.p getPointerIconService() {
        return this.f12014A0;
    }

    public D getRoot() {
        return this.f12056m;
    }

    public l0 getRootForTest() {
        return this.f12058n;
    }

    public final boolean getScrollCaptureInProgress$ui_release() {
        m mVar;
        if (Build.VERSION.SDK_INT < 31 || (mVar = this.f12081z0) == null) {
            return false;
        }
        return ((Boolean) mVar.f148a.getValue()).booleanValue();
    }

    public o getSemanticsOwner() {
        return this.f12060o;
    }

    public F getSharedDrawScope() {
        return this.f12042f;
    }

    public boolean getShowLayoutBounds() {
        return this.E;
    }

    public h0 getSnapshotObserver() {
        return this.D;
    }

    public I0 getSoftwareKeyboardController() {
        return this.f12045g0;
    }

    public x getTextInputService() {
        return this.f12041e0;
    }

    public K0 getTextToolbar() {
        return this.f12061o0;
    }

    public View getView() {
        return this;
    }

    public N0 getViewConfiguration() {
        return this.f12022K;
    }

    public final C0882l getViewTreeOwners() {
        return (C0882l) this.f12033V.getValue();
    }

    public T0 getWindowInfo() {
        return this.f12052k;
    }

    public final void l(D d4, boolean z3) {
        this.f12021J.f(d4, z3);
    }

    public final int m(MotionEvent motionEvent) {
        int actionMasked;
        float[] fArr = this.f12026O;
        removeCallbacks(this.f12070t0);
        try {
            this.f12028Q = AnimationUtils.currentAnimationTimeMillis();
            this.f12077x0.a(this, fArr);
            K.m(fArr, this.f12027P);
            long jB = p009c0.D.b(p000a.a.P(motionEvent.getX(), motionEvent.getY()), fArr);
            this.f12030S = p000a.a.P(motionEvent.getRawX() - p005b0.c.d(jB), motionEvent.getRawY() - p005b0.c.e(jB));
            boolean z3 = true;
            this.f12029R = true;
            t(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int actionMasked2 = motionEvent.getActionMasked();
                MotionEvent motionEvent2 = this.f12063p0;
                boolean z4 = motionEvent2 != null && motionEvent2.getToolType(0) == 3;
                F.F f4 = this.f12078y;
                if (motionEvent2 != null) {
                    if ((motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) ? false : true) {
                        if (motionEvent2.getButtonState() != 0 || (actionMasked = motionEvent2.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6) {
                            f4.f();
                        } else if (motionEvent2.getActionMasked() != 10 && z4) {
                            H(motionEvent2, 10, motionEvent2.getEventTime(), true);
                        }
                    }
                }
                boolean z5 = motionEvent.getToolType(0) == 3;
                if (!z4 && z5 && actionMasked2 != 3 && actionMasked2 != 9 && q(motionEvent)) {
                    H(motionEvent, 9, motionEvent.getEventTime(), true);
                }
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                MotionEvent motionEvent3 = this.f12063p0;
                if (motionEvent3 != null && motionEvent3.getAction() == 10) {
                    MotionEvent motionEvent4 = this.f12063p0;
                    int pointerId = motionEvent4 != null ? motionEvent4.getPointerId(0) : -1;
                    int action = motionEvent.getAction();
                    e eVar = this.f12076x;
                    if (action == 9 && motionEvent.getHistorySize() == 0) {
                        if (pointerId >= 0) {
                            eVar.f9456c.delete(pointerId);
                            eVar.f9455b.delete(pointerId);
                        }
                    } else if (motionEvent.getAction() == 0 && motionEvent.getHistorySize() == 0) {
                        MotionEvent motionEvent5 = this.f12063p0;
                        float x3 = motionEvent5 != null ? motionEvent5.getX() : Float.NaN;
                        MotionEvent motionEvent6 = this.f12063p0;
                        boolean z6 = (x3 == motionEvent.getX() && (motionEvent6 != null ? motionEvent6.getY() : Float.NaN) == motionEvent.getY()) ? false : true;
                        MotionEvent motionEvent7 = this.f12063p0;
                        if ((motionEvent7 != null ? motionEvent7.getEventTime() : -1L) == motionEvent.getEventTime()) {
                            z3 = false;
                        }
                        if (z6 || z3) {
                            if (pointerId >= 0) {
                                eVar.f9456c.delete(pointerId);
                                eVar.f9455b.delete(pointerId);
                            }
                            ((p054o0.h) ((C0091h) f4.f898c).f1745f).f9469a.h();
                        }
                    }
                }
                this.f12063p0 = MotionEvent.obtainNoHistory(motionEvent);
                int iG = G(motionEvent);
                Trace.endSection();
                this.f12029R = false;
                return iG;
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            this.f12029R = false;
            throw th2;
        }
    }

    public final void o(D d4) {
        int i4 = 0;
        this.f12021J.p(d4, false);
        d dVarV = d4.v();
        int i5 = dVarV.f2478f;
        if (i5 > 0) {
            Object[] objArr = dVarV.f2476d;
            do {
                o((D) objArr[i4]);
                i4++;
            } while (i4 < i5);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        N nA;
        InterfaceC0425t interfaceC0425t;
        super.onAttachedToWindow();
        this.f12052k.f11828a.setValue(Boolean.valueOf(hasWindowFocus()));
        o(getRoot());
        n(getRoot());
        getSnapshotObserver().f11334a.d();
        a aVar = this.f12013A;
        if (aVar != null) {
            W.e.f5145a.a(aVar);
        }
        InterfaceC0425t interfaceC0425tE = N.e(this);
        p088x1.f fVarJ = p016e1.f.j(this);
        C0882l viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners == null || (interfaceC0425tE != null && fVarJ != null && (interfaceC0425tE != (interfaceC0425t = viewTreeOwners.f11949a) || fVarJ != interfaceC0425t))) {
            if (interfaceC0425tE == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
            }
            if (fVarJ == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
            }
            if (viewTreeOwners != null && (nA = viewTreeOwners.f11949a.a()) != null) {
                nA.i(this);
            }
            interfaceC0425tE.a().a(this);
            C0882l c0882l = new C0882l(interfaceC0425tE, fVarJ);
            set_viewTreeOwners(c0882l);
            c cVar = this.f12034W;
            if (cVar != null) {
                cVar.invoke(c0882l);
            }
            this.f12034W = null;
        }
        int i4 = isInTouchMode() ? 1 : 2;
        p042l0.c cVar2 = this.f12057m0;
        cVar2.getClass();
        cVar2.f8821a.setValue(new p042l0.a(i4));
        C0882l viewTreeOwners2 = getViewTreeOwners();
        N nA2 = viewTreeOwners2 != null ? viewTreeOwners2.f11949a.a() : null;
        if (nA2 == null) {
            p013d1.r.s("No lifecycle owner exists");
            throw null;
        }
        nA2.a(this);
        nA2.a(this.f12064q);
        getViewTreeObserver().addOnGlobalLayoutListener(this.f12035a0);
        getViewTreeObserver().addOnScrollChangedListener(this.f12036b0);
        getViewTreeObserver().addOnTouchModeChangeListener(this.f12037c0);
        if (Build.VERSION.SDK_INT >= 31) {
            H.f11750a.b(this);
        }
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        s sVar = (s) this.f12043f0.get();
        Q q4 = (Q) (sVar != null ? sVar.f3703b : null);
        if (q4 == null) {
            return this.f12039d0.f2284d;
        }
        s sVar2 = (s) q4.f11819g.get();
        C0893q0 c0893q0 = (C0893q0) (sVar2 != null ? sVar2.f3703b : null);
        return c0893q0 != null && (c0893q0.f11996e ^ true);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setDensity(p3.d.d(getContext()));
        int i4 = Build.VERSION.SDK_INT;
        if ((i4 >= 31 ? configuration.fontWeightAdjustment : 0) != this.f12051j0) {
            this.f12051j0 = i4 >= 31 ? configuration.fontWeightAdjustment : 0;
            setFontFamilyResolver(p000a.a.d0(getContext()));
        }
        this.f12080z.invoke(configuration);
    }

    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        s sVar = (s) this.f12043f0.get();
        InputConnection qVar = null;
        Q q4 = (Q) (sVar != null ? sVar.f3703b : null);
        if (q4 != null) {
            s sVar2 = (s) q4.f11819g.get();
            C0893q0 c0893q0 = (C0893q0) (sVar2 != null ? sVar2.f3703b : null);
            if (c0893q0 != null) {
                synchronized (c0893q0.f11994c) {
                    if (!c0893q0.f11996e) {
                        A.K kA = c0893q0.f11992a.a(editorInfo);
                        p069s0.A a3 = new p069s0.A(8, c0893q0);
                        qVar = Build.VERSION.SDK_INT >= 34 ? new J0.q(kA, a3) : new J0.p(kA, a3);
                        c0893q0.f11995d.c(new WeakReference(qVar));
                    }
                }
            }
            return qVar;
        }
        z zVar = this.f12039d0;
        if (!zVar.f2284d) {
            return null;
        }
        J0.m mVar = zVar.f2288h;
        w wVar = zVar.f2287g;
        int i4 = mVar.f2251e;
        boolean zA = J0.l.a(i4, 1);
        boolean z3 = mVar.f2247a;
        int i5 = 0;
        if (zA) {
            if (z3) {
                i5 = 6;
            }
        } else if (J0.l.a(i4, 0)) {
            i5 = 1;
        } else if (J0.l.a(i4, 2)) {
            i5 = 2;
        } else if (J0.l.a(i4, 6)) {
            i5 = 5;
        } else if (J0.l.a(i4, 5)) {
            i5 = 7;
        } else if (J0.l.a(i4, 3)) {
            i5 = 3;
        } else if (J0.l.a(i4, 4)) {
            i5 = 4;
        } else {
            if (!J0.l.a(i4, 7)) {
                throw new IllegalStateException("invalid ImeAction");
            }
            i5 = 6;
        }
        editorInfo.imeOptions = i5;
        int i6 = mVar.f2250d;
        if (J0.o.a(i6, 1)) {
            editorInfo.inputType = 1;
        } else if (J0.o.a(i6, 2)) {
            editorInfo.inputType = 1;
            editorInfo.imeOptions |= Integer.MIN_VALUE;
        } else if (J0.o.a(i6, 3)) {
            editorInfo.inputType = 2;
        } else if (J0.o.a(i6, 4)) {
            editorInfo.inputType = 3;
        } else if (J0.o.a(i6, 5)) {
            editorInfo.inputType = 17;
        } else if (J0.o.a(i6, 6)) {
            editorInfo.inputType = 33;
        } else if (J0.o.a(i6, 7)) {
            editorInfo.inputType = TsExtractor.TS_STREAM_TYPE_AC3;
        } else if (J0.o.a(i6, 8)) {
            editorInfo.inputType = 18;
        } else {
            if (!J0.o.a(i6, 9)) {
                throw new IllegalStateException("Invalid Keyboard Type");
            }
            editorInfo.inputType = 8194;
        }
        if (!z3) {
            int i7 = editorInfo.inputType;
            if ((i7 & 1) == 1) {
                editorInfo.inputType = i7 | 131072;
                if (J0.l.a(mVar.f2251e, 1)) {
                    editorInfo.imeOptions |= 1073741824;
                }
            }
        }
        if ((editorInfo.inputType & 1) == 1) {
            int i8 = mVar.f2248b;
            if (n.a(i8, 1)) {
                editorInfo.inputType |= 4096;
            } else if (n.a(i8, 2)) {
                editorInfo.inputType |= 8192;
            } else if (n.a(i8, 3)) {
                editorInfo.inputType |= 16384;
            }
            if (mVar.f2249c) {
                editorInfo.inputType |= 32768;
            }
        }
        long j4 = wVar.f2272b;
        int i9 = I.f626c;
        editorInfo.initialSelStart = (int) (j4 >> 32);
        editorInfo.initialSelEnd = (int) (j4 & 4294967295L);
        L.r(editorInfo, wVar.f2271a.f655a);
        editorInfo.imeOptions |= 33554432;
        if (p047m1.h.c()) {
            p047m1.h.a().f(editorInfo);
        }
        J0.s sVar3 = new J0.s(zVar.f2287g, new A.G(8, zVar), zVar.f2288h.f2249c);
        zVar.f2289i.add(new WeakReference(sVar3));
        return sVar3;
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        X.c cVar = this.f12064q;
        cVar.getClass();
        X.a.f5211a.b(cVar, jArr, iArr, consumer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        T.w wVar = getSnapshotObserver().f11334a;
        T.h hVar = wVar.f3336g;
        if (hVar != null) {
            hVar.a();
        }
        wVar.b();
        C0882l viewTreeOwners = getViewTreeOwners();
        N nA = viewTreeOwners != null ? viewTreeOwners.f11949a.a() : null;
        if (nA == null) {
            p013d1.r.s("No lifecycle owner exists");
            throw null;
        }
        nA.i(this.f12064q);
        nA.i(this);
        a aVar = this.f12013A;
        if (aVar != null) {
            W.e.f5145a.b(aVar);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f12035a0);
        getViewTreeObserver().removeOnScrollChangedListener(this.f12036b0);
        getViewTreeObserver().removeOnTouchModeChangeListener(this.f12037c0);
        if (Build.VERSION.SDK_INT >= 31) {
            H.f11750a.a(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z3, int i4, Rect rect) {
        super.onFocusChanged(z3, i4, rect);
        if (z3 || hasFocus()) {
            return;
        }
        b bVar = (b) getFocusOwner();
        S s3 = bVar.f5838h;
        boolean z4 = s3.f403b;
        p001a0.t tVar = bVar.f5836f;
        if (z4) {
            p001a0.d.e(tVar, true, true);
            return;
        }
        try {
            s3.f403b = true;
            p001a0.d.e(tVar, true, true);
        } finally {
            S.b(s3);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
        this.f12021J.j(this.w0);
        this.f12019H = null;
        J();
        if (this.f12017F != null) {
            getAndroidViewsHandler$ui_release().layout(0, 0, i6 - i4, i7 - i5);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i4, int i5) {
        Q q4 = this.f12021J;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                o(getRoot());
            }
            long jH = h(i4);
            int i6 = (int) (jH >>> 32);
            int i7 = (int) (jH & 4294967295L);
            long jH2 = h(i5);
            int i8 = (int) (4294967295L & jH2);
            int iMin = Math.min((int) (jH2 >>> 32), 262142);
            int iMin2 = Log.LOG_LEVEL_OFF;
            int iMin3 = i8 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i8, 262142);
            int iO = p3.l.o(iMin3 == Integer.MAX_VALUE ? iMin : iMin3);
            if (i7 != Integer.MAX_VALUE) {
                iMin2 = Math.min(iO, i7);
            }
            long jD = p3.l.d(Math.min(iO, i6), iMin2, iMin, iMin3);
            P0.a aVar = this.f12019H;
            if (aVar == null) {
                this.f12019H = new P0.a(jD);
                this.f12020I = false;
            } else if (!P0.a.b(aVar.f2755a, jD)) {
                this.f12020I = true;
            }
            q4.q(jD);
            q4.l();
            setMeasuredDimension(getRoot().f11149z.f11223r.f10624d, getRoot().f11149z.f11223r.f10625e);
            if (this.f12017F != null) {
                getAndroidViewsHandler$ui_release().measure(View.MeasureSpec.makeMeasureSpec(getRoot().f11149z.f11223r.f10624d, 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().f11149z.f11223r.f10625e, 1073741824));
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i4) {
        a aVar;
        if (viewStructure == null || (aVar = this.f12013A) == null) {
            return;
        }
        W.c cVar = W.c.f5143a;
        f fVar = aVar.f5141b;
        int iA = cVar.a(viewStructure, fVar.f5146a.size());
        for (Map.Entry entry : fVar.f5146a.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            if (entry.getValue() != null) {
                throw new ClassCastException();
            }
            ViewStructure viewStructureB = cVar.b(viewStructure, iA);
            if (viewStructureB != null) {
                W.d dVar = W.d.f5144a;
                AutofillId autofillIdA = dVar.a(viewStructure);
                l.b(autofillIdA);
                dVar.g(viewStructureB, autofillIdA, iIntValue);
                cVar.d(viewStructureB, iIntValue, aVar.f5140a.getContext().getPackageName(), null, null);
                dVar.h(viewStructureB, 1);
                throw null;
            }
            iA++;
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i4) {
        k kVar;
        if (this.f12040e) {
            k kVar2 = k.f2771d;
            if (i4 != 0) {
                kVar = i4 != 1 ? null : k.f2772e;
            } else {
                kVar = kVar2;
            }
            if (kVar != null) {
                kVar2 = kVar;
            }
            setLayoutDirection(kVar2);
        }
    }

    @Override // android.view.View
    public final void onScrollCaptureSearch(Rect rect, Point point, Consumer consumer) {
        m mVar;
        if (Build.VERSION.SDK_INT < 31 || (mVar = this.f12081z0) == null) {
            return;
        }
        mVar.a(this, getSemanticsOwner(), getCoroutineContext(), consumer);
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        X.c cVar = this.f12064q;
        cVar.getClass();
        X.a.f5211a.c(cVar, longSparseArray);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z3) {
        boolean zA;
        this.f12052k.f11828a.setValue(Boolean.valueOf(z3));
        this.f12079y0 = true;
        super.onWindowFocusChanged(z3);
        if (!z3 || getShowLayoutBounds() == (zA = C0891p0.a())) {
            return;
        }
        setShowLayoutBounds(zA);
        n(getRoot());
    }

    public final boolean q(MotionEvent motionEvent) {
        float x3 = motionEvent.getX();
        float y3 = motionEvent.getY();
        return 0.0f <= x3 && x3 <= ((float) getWidth()) && 0.0f <= y3 && y3 <= ((float) getHeight());
    }

    public final boolean r(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.f12063p0) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i4, Rect rect) {
        if (isFocused()) {
            return true;
        }
        int iOrdinal = ((b) getFocusOwner()).f5836f.J0().ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            return super.requestFocus(i4, rect);
        }
        if (iOrdinal != 3) {
            throw new B1.c();
        }
        p001a0.b bVarK = p001a0.d.K(i4);
        int i5 = bVarK != null ? bVarK.f5554a : 7;
        Boolean boolC = ((b) getFocusOwner()).c(i5, rect != null ? new p005b0.d(rect.left, rect.top, rect.right, rect.bottom) : null, new p001a0.j(i5, 1));
        if (boolC != null) {
            return boolC.booleanValue();
        }
        return false;
    }

    public final long s(long j4) {
        C();
        long jB = p009c0.D.b(j4, this.f12026O);
        return p000a.a.P(p005b0.c.d(this.f12030S) + p005b0.c.d(jB), p005b0.c.e(this.f12030S) + p005b0.c.e(jB));
    }

    public void setAccessibilityEventBatchIntervalMillis(long j4) {
        this.f12062p.f11718h = j4;
    }

    public final void setConfigurationChangeObserver(c cVar) {
        this.f12080z = cVar;
    }

    public final void setContentCaptureManager$ui_release(X.c cVar) {
        this.f12064q = cVar;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:36:0x007b */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:77:0x008a */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:79:0x0044 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:81:0x0044 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:84:0x0084 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [V.p] */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [V.p] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [L.d] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public void setCoroutineContext(i iVar) {
        int i4;
        int i5;
        this.f12048i = iVar;
        V.p pVar = (V.p) getRoot().f11148y.f2110f;
        if (pVar instanceof C) {
            ((C) pVar).K0();
        }
        V.p pVar2 = pVar.f3689d;
        if (!pVar2.f3701p) {
            p013d1.r.r("visitSubtree called on an unattached node");
            throw null;
        }
        V.p pVar3 = pVar2.f3694i;
        D dV = AbstractC0807f.v(pVar);
        int[] iArrCopyOf = new int[16];
        d[] dVarArr = new d[16];
        int i6 = 0;
        while (dV != null) {
            if (pVar3 == null) {
                pVar3 = (V.p) dV.f11148y.f2110f;
            }
            if ((pVar3.f3692g & 16) != 0) {
                while (pVar3 != null) {
                    if ((pVar3.f3691f & 16) != 0) {
                        ?? F3 = pVar3;
                        ?? dVar = 0;
                        while (F3 != 0) {
                            if (F3 instanceof k0) {
                                k0 k0Var = (k0) F3;
                                if (k0Var instanceof C) {
                                    ((C) k0Var).K0();
                                }
                            } else if ((F3.f3691f & 16) != 0 && (F3 instanceof AbstractC0815n)) {
                                V.p pVar4 = ((AbstractC0815n) F3).f11357r;
                                int i7 = 0;
                                F3 = F3;
                                dVar = dVar;
                                while (pVar4 != null) {
                                    if ((pVar4.f3691f & 16) != 0) {
                                        i7++;
                                        dVar = dVar;
                                        if (i7 == 1) {
                                            F3 = pVar4;
                                        } else {
                                            if (dVar == 0) {
                                                dVar = new d(new V.p[16]);
                                            }
                                            if (F3 != 0) {
                                                dVar.c(F3);
                                                F3 = 0;
                                            }
                                            dVar.c(pVar4);
                                        }
                                    }
                                    pVar4 = pVar4.f3694i;
                                    F3 = F3;
                                    dVar = dVar;
                                }
                                if (i7 == 1) {
                                }
                            }
                            F3 = AbstractC0807f.f(dVar);
                        }
                    }
                    pVar3 = pVar3.f3694i;
                }
            }
            d dVarV = dV.v();
            if (!dVarV.l()) {
                if (i6 >= iArrCopyOf.length) {
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length * 2);
                    l.d("copyOf(this, newSize)", iArrCopyOf);
                    Object[] objArrCopyOf = Arrays.copyOf(dVarArr, dVarArr.length * 2);
                    l.d("copyOf(this, newSize)", objArrCopyOf);
                    dVarArr = (d[]) objArrCopyOf;
                }
                iArrCopyOf[i6] = dVarV.f2478f - 1;
                dVarArr[i6] = dVarV;
                i6++;
            }
            if (i6 <= 0 || (i5 = iArrCopyOf[(i4 = i6 - 1)]) < 0) {
                dV = null;
            } else {
                if (i6 <= 0) {
                    throw new IllegalStateException("Cannot call pop() on an empty stack. Guard with a call to isNotEmpty()");
                }
                d dVar2 = dVarArr[i4];
                l.b(dVar2);
                if (i5 > 0) {
                    iArrCopyOf[i4] = iArrCopyOf[i4] - 1;
                } else if (i5 == 0) {
                    dVarArr[i4] = null;
                    i6--;
                }
                dV = (D) dVar2.f2476d[i5];
            }
            pVar3 = null;
        }
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long j4) {
        this.f12028Q = j4;
    }

    public final void setOnViewTreeOwnersAvailable(c cVar) {
        C0882l viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            cVar.invoke(viewTreeOwners);
        }
        if (isAttachedToWindow()) {
            return;
        }
        this.f12034W = cVar;
    }

    public void setShowLayoutBounds(boolean z3) {
        this.E = z3;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final void t(boolean z3) {
        r rVar;
        Q q4 = this.f12021J;
        if (q4.f11249b.z() || ((d) q4.f11252e.f1e).m()) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (z3) {
                try {
                    rVar = this.w0;
                } finally {
                    Trace.endSection();
                }
            } else {
                rVar = null;
            }
            if (q4.j(rVar)) {
                requestLayout();
            }
            q4.a(false);
        }
    }

    public final void u(D d4, long j4) {
        Q q4 = this.f12021J;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            q4.k(d4, j4);
            if (!q4.f11249b.z()) {
                q4.a(false);
            }
        } finally {
            Trace.endSection();
        }
    }

    public final void v(e0 e0Var, boolean z3) {
        ArrayList arrayList = this.f12071u;
        if (!z3) {
            if (this.f12075w) {
                return;
            }
            arrayList.remove(e0Var);
            ArrayList arrayList2 = this.f12073v;
            if (arrayList2 != null) {
                arrayList2.remove(e0Var);
                return;
            }
            return;
        }
        if (!this.f12075w) {
            arrayList.add(e0Var);
            return;
        }
        ArrayList arrayList3 = this.f12073v;
        if (arrayList3 == null) {
            arrayList3 = new ArrayList();
            this.f12073v = arrayList3;
        }
        arrayList3.add(e0Var);
    }

    public final void w() {
        if (this.f12015B) {
            T.w wVar = getSnapshotObserver().f11334a;
            synchronized (wVar.f3335f) {
                try {
                    d dVar = wVar.f3335f;
                    int i4 = dVar.f2478f;
                    int i5 = 0;
                    for (int i6 = 0; i6 < i4; i6++) {
                        T.v vVar = (T.v) dVar.f2476d[i6];
                        vVar.e();
                        if (!(vVar.f3323f.f8699e != 0)) {
                            i5++;
                        } else if (i5 > 0) {
                            Object[] objArr = dVar.f2476d;
                            objArr[i6 - i5] = objArr[i6];
                        }
                    }
                    int i7 = i4 - i5;
                    p067r2.k.F(dVar.f2476d, i7, i4);
                    dVar.f2478f = i7;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f12015B = false;
        }
        Z z3 = this.f12017F;
        if (z3 != null) {
            g(z3);
        }
        while (this.f12068s0.m()) {
            int i8 = this.f12068s0.f2478f;
            for (int i9 = 0; i9 < i8; i9++) {
                Object[] objArr2 = this.f12068s0.f2476d;
                D2.a aVar = (D2.a) objArr2[i9];
                objArr2[i9] = null;
                if (aVar != null) {
                    aVar.a();
                }
            }
            this.f12068s0.p(0, i8);
        }
    }

    public final p005b0.d x() {
        if (isFocused()) {
            p001a0.t tVarG = p001a0.d.g(((b) getFocusOwner()).f5836f);
            if (tVarG != null) {
                return p001a0.d.j(tVarG);
            }
            return null;
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus != null) {
            return p001a0.d.d(viewFindFocus);
        }
        return null;
    }

    public final void y(D d4) {
        D d5 = this.f12062p;
        d5.f11735y = true;
        if (d5.q()) {
            d5.s(d4);
        }
        X.c cVar = this.f12064q;
        cVar.f5224k = true;
        if (cVar.e() && cVar.f5225l.add(d4)) {
            cVar.f5226m.l(y.f10150a);
        }
    }

    public final void z(D d4, boolean z3, boolean z4, boolean z5) {
        D dS;
        D dS2;
        p077u0.I i4;
        p077u0.E e4;
        Q q4 = this.f12021J;
        if (!z3) {
            if (q4.p(d4, z4) && z5) {
                E(d4);
                return;
            }
            return;
        }
        q4.getClass();
        if (d4.f11129f == null) {
            p013d1.r.r("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
            throw null;
        }
        K k4 = d4.f11149z;
        int iB = AbstractC0649j.b(k4.f11208c);
        if (iB != 0) {
            if (iB == 1) {
                return;
            }
            if (iB != 2 && iB != 3) {
                if (iB != 4) {
                    throw new B1.c();
                }
                if (!k4.f11212g || z4) {
                    k4.f11212g = true;
                    k4.f11209d = true;
                    if (d4.f11124G) {
                        return;
                    }
                    boolean zA = l.a(d4.G(), Boolean.TRUE);
                    A a3 = q4.f11249b;
                    if ((zA || (k4.f11212g && (d4.q() == 1 || !((i4 = k4.f11224s) == null || (e4 = i4.f11174s) == null || !e4.e())))) && ((dS = d4.s()) == null || !dS.f11149z.f11212g)) {
                        a3.r(d4, true);
                    } else if ((d4.E() || Q.h(d4)) && ((dS2 = d4.s()) == null || !dS2.f11149z.f11209d)) {
                        a3.r(d4, false);
                    }
                    if (q4.f11251d || !z5) {
                        return;
                    }
                    E(d4);
                    return;
                }
                return;
            }
        }
        q4.f11255h.c(new p077u0.P(d4, true, z4));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.view.ViewGroup
    public final void addView(View view, int i4) {
        l.b(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addViewInLayout(view, i4, layoutParams, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getAccessibilityManager()Lv0/f; */
    public C0872g getAccessibilityManager() {
        return this.f12066r;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getClipboardManager()Lv0/c0; */
    public C0874h getClipboardManager() {
        return this.f12016C;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i4, int i5) {
        ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.width = i4;
        layoutParamsGenerateDefaultLayoutParams.height = i5;
        addViewInLayout(view, -1, layoutParamsGenerateDefaultLayoutParams, true);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i4, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i4, layoutParams, true);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, -1, layoutParams, true);
    }
}
