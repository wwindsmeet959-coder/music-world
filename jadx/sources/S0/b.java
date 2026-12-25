package S0;

import C.X;
import J.I;
import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.ar.music.app.R;
import java.util.Iterator;
import java.util.LinkedHashMap;
import p008c.InterfaceC0498c;
import p064q2.y;
import p080v.A;
import p080v.C0859u;
import p080v.E;
import p081v0.C0877i0;
import p081v0.j1;

/* JADX INFO: loaded from: classes.dex */
public final class b implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3087b;

    public /* synthetic */ b(int i4, Object obj) {
        this.f3086a = i4;
        this.f3087b = obj;
    }

    @Override // J.I
    public final void a() {
        Integer num;
        switch (this.f3086a) {
            case 0:
                t tVar = (t) this.f3087b;
                j1 j1Var = tVar.f11855f;
                if (j1Var != null) {
                    j1Var.a();
                }
                tVar.f11855f = null;
                tVar.requestLayout();
                tVar.setTag(R.id.view_tree_lifecycle_owner, null);
                tVar.f3138q.removeViewImmediate(tVar);
                return;
            case 1:
                U1.g gVar = (U1.g) this.f3087b;
                Activity activity = gVar.f3561a;
                if (gVar.f3571k) {
                    gVar.f3571k = false;
                    try {
                        activity.getWindow().removeOnFrameMetricsAvailableListener(gVar.f3576p);
                        break;
                    } catch (Throwable th) {
                        p064q2.a.b(th);
                    }
                    U1.e eVar = gVar.f3574n;
                    if (eVar != null) {
                        try {
                            activity.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(eVar);
                        } catch (Throwable th2) {
                            p064q2.a.b(th2);
                        }
                        break;
                    }
                    gVar.f3574n = null;
                    gVar.f3562b.removeCallbacksAndMessages(null);
                    return;
                }
                return;
            case 2:
                p018f.e eVar2 = ((d.a) this.f3087b).f7388a;
                Object objA = null;
                if (eVar2 != null) {
                    p008c.k kVar = eVar2.f7774a;
                    kVar.getClass();
                    String str = eVar2.f7775b;
                    E2.l.e("key", str);
                    if (!kVar.f7140d.contains(str) && (num = (Integer) kVar.f7138b.remove(str)) != null) {
                        kVar.f7137a.remove(num);
                    }
                    kVar.f7141e.remove(str);
                    LinkedHashMap linkedHashMap = kVar.f7142f;
                    if (linkedHashMap.containsKey(str)) {
                        Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + linkedHashMap.get(str));
                        linkedHashMap.remove(str);
                    }
                    Bundle bundle = kVar.f7143g;
                    if (bundle.containsKey(str)) {
                        if (Build.VERSION.SDK_INT >= 34) {
                            objA = Z0.b.a(str, bundle);
                        } else {
                            Object parcelable = bundle.getParcelable(str);
                            if (p018f.a.class.isInstance(parcelable)) {
                                objA = parcelable;
                            }
                        }
                        Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + ((p018f.a) objA));
                        bundle.remove(str);
                    }
                    if (kVar.f7139c.get(str) != null) {
                        throw new ClassCastException();
                    }
                    objA = y.f10150a;
                }
                if (objA == null) {
                    throw new IllegalStateException("Launcher has not been initialized");
                }
                return;
            case 3:
                Iterator it = ((d.e) this.f3087b).f7401b.iterator();
                while (it.hasNext()) {
                    ((InterfaceC0498c) it.next()).cancel();
                }
                return;
            case 4:
                ((C0859u) this.f3087b).f11657d = null;
                return;
            case 5:
                ((E) this.f3087b).f11542c = null;
                return;
            case 6:
                A a3 = (A) this.f3087b;
                int iF = a3.f11534d.f();
                for (int i4 = 0; i4 < iF; i4++) {
                    a3.b();
                }
                return;
            case 7:
                ((C0877i0) this.f3087b).f11929a.a();
                return;
            default:
                ((X) this.f3087b).k();
                return;
        }
    }
}
