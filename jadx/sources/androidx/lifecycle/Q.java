package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import com.ar.music.app.MainActivity;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes.dex */
public final class Q implements V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f6217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U f6218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f6219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0427v f6220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p088x1.e f6221e;

    public Q(Application application, MainActivity mainActivity, Bundle bundle) {
        U u4;
        this.f6221e = (p088x1.e) mainActivity.f7149g.f405d;
        this.f6220d = mainActivity.f7146d;
        this.f6219c = bundle;
        this.f6217a = application;
        if (application != null) {
            if (U.f6225c == null) {
                U.f6225c = new U(application);
            }
            u4 = U.f6225c;
            E2.l.b(u4);
        } else {
            u4 = new U(null);
        }
        this.f6218b = u4;
    }

    @Override // androidx.lifecycle.V
    public final T a(Class cls) {
        E2.l.e("modelClass", cls);
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return d(cls, canonicalName);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.V
    public final T c(Class cls, p066r1.c cVar) {
        E2.l.e("modelClass", cls);
        E2.l.e("extras", cVar);
        String str = (String) cVar.a(p070s1.c.f10702d);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (cVar.a(N.f6208a) == null || cVar.a(N.f6209b) == null) {
            if (this.f6220d != null) {
                return d(cls, str);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) cVar.a(U.f6226d);
        boolean zIsAssignableFrom = AbstractC0407a.class.isAssignableFrom(cls);
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? S.a(cls, S.f6223b) : S.a(cls, S.f6222a);
        if (constructorA == null) {
            return this.f6218b.c(cls, cVar);
        }
        return (!zIsAssignableFrom || application == null) ? S.b(cls, constructorA, N.d(cVar)) : S.b(cls, constructorA, application, N.d(cVar));
    }

    public final T d(Class cls, String str) {
        E2.l.e("modelClass", cls);
        C0427v c0427v = this.f6220d;
        if (c0427v == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = AbstractC0407a.class.isAssignableFrom(cls);
        Application application = this.f6217a;
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? S.a(cls, S.f6223b) : S.a(cls, S.f6222a);
        if (constructorA == null) {
            if (application != null) {
                return this.f6218b.a(cls);
            }
            if (W.f6228a == null) {
                W.f6228a = new W();
            }
            W w3 = W.f6228a;
            E2.l.b(w3);
            return w3.a(cls);
        }
        p088x1.e eVar = this.f6221e;
        E2.l.b(eVar);
        Bundle bundleA = eVar.a(str);
        Class[] clsArr = K.f6199f;
        K kC = N.c(bundleA, this.f6219c);
        L l4 = new L(str, kC);
        l4.k(c0427v, eVar);
        EnumC0421o enumC0421o = c0427v.f6258g;
        if (enumC0421o == EnumC0421o.f6248e || enumC0421o.compareTo(EnumC0421o.f6250g) >= 0) {
            eVar.d();
        } else {
            c0427v.a(new C0413g(c0427v, eVar));
        }
        T tB = (!zIsAssignableFrom || application == null) ? S.b(cls, constructorA, kC) : S.b(cls, constructorA, application, kC);
        tB.b("androidx.lifecycle.savedstate.vm.tag", l4);
        return tB;
    }
}
