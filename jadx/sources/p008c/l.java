package p008c;

import A.G;
import C.S;
import E2.A;
import E2.l;
import I0.E;
import P1.n;
import T1.q;
import android.app.ActionBar;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.lifecycle.C0427v;
import androidx.lifecycle.EnumC0421o;
import androidx.lifecycle.I;
import androidx.lifecycle.InterfaceC0416j;
import androidx.lifecycle.InterfaceC0425t;
import androidx.lifecycle.J;
import androidx.lifecycle.N;
import androidx.lifecycle.O;
import androidx.lifecycle.U;
import androidx.lifecycle.Y;
import androidx.media3.common.MimeTypes;
import com.ar.music.app.MainActivity;
import com.ar.music.app.R;
import e.a;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import p013d1.AbstractC0551d;
import p013d1.AbstractC0563p;
import p013d1.C0562o;
import p066r1.d;
import p088x1.b;
import p088x1.e;
import p088x1.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class l extends Activity implements Y, InterfaceC0416j, f, A, p018f.f, InterfaceC0425t {
    private static final h Companion = new h();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f7145v = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0427v f7146d = new C0427v(this);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f7147e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final G f7148f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final S f7149g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public n f7150h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final j f7151i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p064q2.n f7152j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final k f7153k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final CopyOnWriteArrayList f7154l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final CopyOnWriteArrayList f7155m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final CopyOnWriteArrayList f7156n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final CopyOnWriteArrayList f7157o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final CopyOnWriteArrayList f7158p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final CopyOnWriteArrayList f7159q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f7160r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f7161s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final p064q2.n f7162t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final p064q2.n f7163u;

    public l() {
        a aVar = new a();
        this.f7147e = aVar;
        final MainActivity mainActivity = (MainActivity) this;
        this.f7148f = new G(22);
        S s3 = new S(this);
        this.f7149g = s3;
        this.f7151i = new j(mainActivity);
        this.f7152j = p064q2.a.d(new q(mainActivity, 5));
        new AtomicInteger();
        this.f7153k = new k(mainActivity);
        this.f7154l = new CopyOnWriteArrayList();
        this.f7155m = new CopyOnWriteArrayList();
        this.f7156n = new CopyOnWriteArrayList();
        this.f7157o = new CopyOnWriteArrayList();
        this.f7158p = new CopyOnWriteArrayList();
        this.f7159q = new CopyOnWriteArrayList();
        C0427v c0427v = this.f7146d;
        if (c0427v == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        c0427v.a(new d(0, mainActivity));
        this.f7146d.a(new d(1, mainActivity));
        this.f7146d.a(new b(3, mainActivity));
        s3.d();
        C0427v c0427v2 = this.f7146d;
        EnumC0421o enumC0421o = c0427v2.f6258g;
        if (enumC0421o != EnumC0421o.f6248e && enumC0421o != EnumC0421o.f6249f) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        e eVar = (e) s3.f405d;
        if (eVar.b() == null) {
            O o4 = new O(eVar, this);
            eVar.c("androidx.lifecycle.internal.SavedStateHandlesProvider", o4);
            c0427v2.a(new b(2, o4));
        }
        eVar.c("android:support:activity-result", new J(1, mainActivity));
        e.b bVar = new e.b() { // from class: c.e
            @Override // e.b
            public final void a(l lVar) {
                MainActivity mainActivity2 = mainActivity;
                l.e("it", lVar);
                Bundle bundleA = ((p088x1.e) mainActivity2.f7149g.f405d).a("android:support:activity-result");
                if (bundleA != null) {
                    k kVar = mainActivity2.f7153k;
                    kVar.getClass();
                    ArrayList<Integer> integerArrayList = bundleA.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = bundleA.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList == null || integerArrayList == null) {
                        return;
                    }
                    ArrayList<String> stringArrayList2 = bundleA.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                    if (stringArrayList2 != null) {
                        kVar.f7140d.addAll(stringArrayList2);
                    }
                    Bundle bundle = bundleA.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
                    Bundle bundle2 = kVar.f7143g;
                    if (bundle != null) {
                        bundle2.putAll(bundle);
                    }
                    int size = stringArrayList.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        String str = stringArrayList.get(i4);
                        LinkedHashMap linkedHashMap = kVar.f7138b;
                        boolean zContainsKey = linkedHashMap.containsKey(str);
                        LinkedHashMap linkedHashMap2 = kVar.f7137a;
                        if (zContainsKey) {
                            Integer num = (Integer) linkedHashMap.remove(str);
                            if (!bundle2.containsKey(str)) {
                                A.c(linkedHashMap2).remove(num);
                            }
                        }
                        Integer num2 = integerArrayList.get(i4);
                        l.d("rcs[i]", num2);
                        int iIntValue = num2.intValue();
                        String str2 = stringArrayList.get(i4);
                        l.d("keys[i]", str2);
                        String str3 = str2;
                        linkedHashMap2.put(Integer.valueOf(iIntValue), str3);
                        linkedHashMap.put(str3, Integer.valueOf(iIntValue));
                    }
                }
            }
        };
        l lVar = aVar.f7674b;
        if (lVar != null) {
            bVar.a(lVar);
        }
        aVar.f7673a.add(bVar);
        this.f7162t = p064q2.a.d(new q(mainActivity, 3));
        this.f7163u = p064q2.a.d(new q(mainActivity, 6));
    }

    @Override // androidx.lifecycle.InterfaceC0425t
    public final N a() {
        return this.f7146d;
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        e();
        View decorView = getWindow().getDecorView();
        E2.l.d("window.decorView", decorView);
        this.f7151i.a(decorView);
        super.addContentView(view, layoutParams);
    }

    public final d c() {
        d dVar = new d(p066r1.a.f10549b);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = dVar.f10550a;
        if (application != null) {
            E e4 = U.f6226d;
            Application application2 = getApplication();
            E2.l.d(MimeTypes.BASE_TYPE_APPLICATION, application2);
            linkedHashMap.put(e4, application2);
        }
        linkedHashMap.put(N.f6208a, this);
        linkedHashMap.put(N.f6209b, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            linkedHashMap.put(N.f6210c, extras);
        }
        return dVar;
    }

    public final n d() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        if (this.f7150h == null) {
            i iVar = (i) getLastNonConfigurationInstance();
            if (iVar != null) {
                this.f7150h = iVar.f7132a;
            }
            if (this.f7150h == null) {
                this.f7150h = new n(1);
            }
        }
        n nVar = this.f7150h;
        E2.l.b(nVar);
        return nVar;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006c  */
    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean zBooleanValue;
        E2.l.e("event", keyEvent);
        View decorView = getWindow().getDecorView();
        E2.l.d("window.decorView", decorView);
        if (AbstractC0551d.h(decorView, keyEvent)) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            return super.dispatchKeyEvent(keyEvent);
        }
        onUserInteraction();
        Window window = getWindow();
        boolean z3 = false;
        if (window.hasFeature(8)) {
            ActionBar actionBar = getActionBar();
            if (keyEvent.getKeyCode() == 82 && actionBar != null) {
                if (!AbstractC0551d.f7525a) {
                    try {
                        AbstractC0551d.f7526b = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
                    } catch (NoSuchMethodException unused) {
                    }
                    AbstractC0551d.f7525a = true;
                }
                Method method = AbstractC0551d.f7526b;
                if (method != null) {
                    try {
                        Object objInvoke = method.invoke(actionBar, keyEvent);
                        if (objInvoke == null) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = ((Boolean) objInvoke).booleanValue();
                        }
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                    }
                } else {
                    zBooleanValue = false;
                }
                if (zBooleanValue) {
                    return true;
                }
            }
        }
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView2 = window.getDecorView();
        int i4 = AbstractC0563p.f7539a;
        if (Build.VERSION.SDK_INT < 28) {
            ArrayList arrayList = C0562o.f7535d;
            C0562o c0562o = (C0562o) decorView2.getTag(R.id.tag_unhandled_key_event_manager);
            if (c0562o == null) {
                c0562o = new C0562o();
                c0562o.f7536a = null;
                c0562o.f7537b = null;
                c0562o.f7538c = null;
                decorView2.setTag(R.id.tag_unhandled_key_event_manager, c0562o);
            }
            if (keyEvent.getAction() == 0) {
                WeakHashMap weakHashMap = c0562o.f7536a;
                if (weakHashMap != null) {
                    weakHashMap.clear();
                }
                ArrayList arrayList2 = C0562o.f7535d;
                if (!arrayList2.isEmpty()) {
                    synchronized (arrayList2) {
                        try {
                            if (c0562o.f7536a == null) {
                                c0562o.f7536a = new WeakHashMap();
                            }
                            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                                ArrayList arrayList3 = C0562o.f7535d;
                                View view = (View) ((WeakReference) arrayList3.get(size)).get();
                                if (view == null) {
                                    arrayList3.remove(size);
                                } else {
                                    c0562o.f7536a.put(view, Boolean.TRUE);
                                    for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                                        c0562o.f7536a.put((View) parent, Boolean.TRUE);
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
            View viewA = c0562o.a(decorView2);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (viewA != null && !KeyEvent.isModifierKey(keyCode)) {
                    if (c0562o.f7537b == null) {
                        c0562o.f7537b = new SparseArray();
                    }
                    c0562o.f7537b.put(keyCode, new WeakReference(viewA));
                }
            }
            if (viewA != null) {
                z3 = true;
            }
        }
        if (z3) {
            return true;
        }
        return keyEvent.dispatch(this, decorView2 != null ? decorView2.getKeyDispatcherState() : null, this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        E2.l.e("event", keyEvent);
        View decorView = getWindow().getDecorView();
        E2.l.d("window.decorView", decorView);
        if (AbstractC0551d.h(decorView, keyEvent)) {
            return true;
        }
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    public final void e() {
        View decorView = getWindow().getDecorView();
        E2.l.d("window.decorView", decorView);
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        E2.l.d("window.decorView", decorView2);
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        E2.l.d("window.decorView", decorView3);
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        E2.l.d("window.decorView", decorView4);
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        E2.l.d("window.decorView", decorView5);
        decorView5.setTag(R.id.report_drawn, this);
    }

    public final void f(Bundle bundle) {
        super.onCreate(bundle);
        int i4 = I.f6195e;
        androidx.lifecycle.G.b(this);
    }

    public final void g(Bundle bundle) {
        E2.l.e("outState", bundle);
        EnumC0421o enumC0421o = EnumC0421o.f6249f;
        C0427v c0427v = this.f7146d;
        c0427v.k("setCurrentState");
        c0427v.m(enumC0421o);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i4, int i5, Intent intent) {
        if (this.f7153k.a(i4, i5, intent)) {
            return;
        }
        super.onActivityResult(i4, i5, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        ((z) this.f7163u.getValue()).b();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        E2.l.e("newConfig", configuration);
        super.onConfigurationChanged(configuration);
        Iterator it = this.f7154l.iterator();
        while (it.hasNext()) {
            ((p010c1.a) it.next()).accept(configuration);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        S s3 = this.f7149g;
        if (!s3.f403b) {
            s3.d();
        }
        C0427v c0427v = ((l) s3.f404c).f7146d;
        if (c0427v.f6258g.compareTo(EnumC0421o.f6250g) >= 0) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + c0427v.f6258g).toString());
        }
        e eVar = (e) s3.f405d;
        if (!eVar.f12242b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
        }
        if (eVar.f12244d) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        eVar.f12243c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        eVar.f12244d = true;
        a aVar = this.f7147e;
        aVar.getClass();
        aVar.f7674b = this;
        Iterator it = aVar.f7673a.iterator();
        while (it.hasNext()) {
            ((e.b) it.next()).a(this);
        }
        f(bundle);
        int i4 = I.f6195e;
        androidx.lifecycle.G.b(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i4, Menu menu) {
        E2.l.e("menu", menu);
        if (i4 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i4, menu);
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.f7148f.f30e).iterator();
        if (!it.hasNext()) {
            return true;
        }
        it.next().getClass();
        throw new ClassCastException();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i4, MenuItem menuItem) {
        E2.l.e("item", menuItem);
        if (super.onMenuItemSelected(i4, menuItem)) {
            return true;
        }
        if (i4 != 0) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) this.f7148f.f30e).iterator();
        if (!it.hasNext()) {
            return false;
        }
        it.next().getClass();
        throw new ClassCastException();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z3) {
        if (this.f7160r) {
            return;
        }
        Iterator it = this.f7157o.iterator();
        while (it.hasNext()) {
            ((p010c1.a) it.next()).accept(new E(6));
        }
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        E2.l.e("intent", intent);
        super.onNewIntent(intent);
        Iterator it = this.f7156n.iterator();
        while (it.hasNext()) {
            ((p010c1.a) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i4, Menu menu) {
        E2.l.e("menu", menu);
        Iterator it = ((CopyOnWriteArrayList) this.f7148f.f30e).iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        super.onPanelClosed(i4, menu);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z3) {
        if (this.f7161s) {
            return;
        }
        Iterator it = this.f7158p.iterator();
        while (it.hasNext()) {
            ((p010c1.a) it.next()).accept(new E(7));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i4, View view, Menu menu) {
        E2.l.e("menu", menu);
        if (i4 != 0) {
            return true;
        }
        super.onPreparePanel(i4, view, menu);
        Iterator it = ((CopyOnWriteArrayList) this.f7148f.f30e).iterator();
        if (!it.hasNext()) {
            return true;
        }
        it.next().getClass();
        throw new ClassCastException();
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i4, String[] strArr, int[] iArr) {
        E2.l.e("permissions", strArr);
        E2.l.e("grantResults", iArr);
        if (this.f7153k.a(i4, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i4, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        i iVar;
        n nVar = this.f7150h;
        if (nVar == null && (iVar = (i) getLastNonConfigurationInstance()) != null) {
            nVar = iVar.f7132a;
        }
        if (nVar == null) {
            return null;
        }
        i iVar2 = new i();
        iVar2.f7132a = nVar;
        return iVar2;
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        E2.l.e("outState", bundle);
        C0427v c0427v = this.f7146d;
        if (c0427v != null) {
            EnumC0421o enumC0421o = EnumC0421o.f6249f;
            c0427v.k("setCurrentState");
            c0427v.m(enumC0421o);
        }
        g(bundle);
        S s3 = this.f7149g;
        s3.getClass();
        e eVar = (e) s3.f405d;
        eVar.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = eVar.f12243c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        p037k.f fVar = eVar.f12241a;
        fVar.getClass();
        p037k.d dVar = new p037k.d(fVar);
        fVar.f8650f.put(dVar, Boolean.FALSE);
        while (dVar.hasNext()) {
            Map.Entry entry = (Map.Entry) dVar.next();
            bundle2.putBundle((String) entry.getKey(), ((p088x1.d) entry.getValue()).a());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i4) {
        super.onTrimMemory(i4);
        Iterator it = this.f7155m.iterator();
        while (it.hasNext()) {
            ((p010c1.a) it.next()).accept(Integer.valueOf(i4));
        }
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.f7159q.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (p3.l.R()) {
                p3.l.q("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            r rVar = (r) this.f7152j.getValue();
            synchronized (rVar.f7167b) {
                try {
                    rVar.f7168c = true;
                    Iterator it = rVar.f7169d.iterator();
                    while (it.hasNext()) {
                        ((D2.a) it.next()).a();
                    }
                    rVar.f7169d.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public final void setContentView(int i4) {
        e();
        View decorView = getWindow().getDecorView();
        E2.l.d("window.decorView", decorView);
        this.f7151i.a(decorView);
        super.setContentView(i4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i4) {
        E2.l.e("intent", intent);
        super.startActivityForResult(intent, i4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i4, Intent intent, int i5, int i6, int i7) throws IntentSender.SendIntentException {
        E2.l.e("intent", intentSender);
        super.startIntentSenderForResult(intentSender, i4, intent, i5, i6, i7);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i4, Bundle bundle) {
        E2.l.e("intent", intent);
        super.startActivityForResult(intent, i4, bundle);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i4, Intent intent, int i5, int i6, int i7, Bundle bundle) {
        E2.l.e("intent", intentSender);
        super.startIntentSenderForResult(intentSender, i4, intent, i5, i6, i7, bundle);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        e();
        View decorView = getWindow().getDecorView();
        E2.l.d("window.decorView", decorView);
        this.f7151i.a(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z3, Configuration configuration) {
        E2.l.e("newConfig", configuration);
        this.f7160r = true;
        try {
            super.onMultiWindowModeChanged(z3, configuration);
            this.f7160r = false;
            Iterator it = this.f7157o.iterator();
            while (it.hasNext()) {
                ((p010c1.a) it.next()).accept(new E(6));
            }
        } catch (Throwable th) {
            this.f7160r = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z3, Configuration configuration) {
        E2.l.e("newConfig", configuration);
        this.f7161s = true;
        try {
            super.onPictureInPictureModeChanged(z3, configuration);
            this.f7161s = false;
            Iterator it = this.f7158p.iterator();
            while (it.hasNext()) {
                ((p010c1.a) it.next()).accept(new E(7));
            }
        } catch (Throwable th) {
            this.f7161s = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        e();
        View decorView = getWindow().getDecorView();
        E2.l.d("window.decorView", decorView);
        this.f7151i.a(decorView);
        super.setContentView(view, layoutParams);
    }
}
