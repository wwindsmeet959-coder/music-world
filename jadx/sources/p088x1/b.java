package p088x1;

import B.j;
import C.S;
import P1.n;
import android.os.Bundle;
import androidx.lifecycle.EnumC0420n;
import androidx.lifecycle.InterfaceC0415i;
import androidx.lifecycle.InterfaceC0425t;
import androidx.lifecycle.N;
import androidx.lifecycle.O;
import androidx.lifecycle.T;
import androidx.lifecycle.r;
import com.ar.music.app.MainActivity;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import p008c.i;
import p008c.l;

/* JADX INFO: loaded from: classes.dex */
public final class b implements r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f12239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f12240e;

    public /* synthetic */ b(int i4, Object obj) {
        this.f12239d = i4;
        this.f12240e = obj;
    }

    @Override // androidx.lifecycle.r
    public final void f(InterfaceC0425t interfaceC0425t, EnumC0420n enumC0420n) {
        switch (this.f12239d) {
            case 0:
                if (enumC0420n != EnumC0420n.ON_CREATE) {
                    throw new AssertionError("Next event must be ON_CREATE");
                }
                interfaceC0425t.a().i(this);
                l lVar = (l) this.f12240e;
                S s3 = lVar.f7149g;
                Bundle bundleA = ((e) s3.f405d).a("androidx.savedstate.Restarter");
                if (bundleA == null) {
                    return;
                }
                ArrayList<String> stringArrayList = bundleA.getStringArrayList("classes_to_restore");
                if (stringArrayList == null) {
                    throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                }
                for (String str : stringArrayList) {
                    try {
                        Class<? extends U> clsAsSubclass = Class.forName(str, false, b.class.getClassLoader()).asSubclass(c.class);
                        E2.l.d("{\n                Class.…class.java)\n            }", clsAsSubclass);
                        try {
                            Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            try {
                                Object objNewInstance = declaredConstructor.newInstance(null);
                                E2.l.d("{\n                constr…wInstance()\n            }", objNewInstance);
                                n nVarD = lVar.d();
                                e eVar = (e) s3.f405d;
                                LinkedHashMap linkedHashMap = nVarD.f2874a;
                                for (String str2 : new HashSet(linkedHashMap.keySet())) {
                                    E2.l.e("key", str2);
                                    T t4 = (T) linkedHashMap.get(str2);
                                    E2.l.b(t4);
                                    N.b(t4, eVar, lVar.f7146d);
                                }
                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                    eVar.d();
                                }
                            } catch (Exception e4) {
                                throw new RuntimeException(j.y("Failed to instantiate ", str), e4);
                            }
                        } catch (NoSuchMethodException e5) {
                            throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e5);
                        }
                    } catch (ClassNotFoundException e6) {
                        throw new RuntimeException(j.k("Class ", str, " wasn't found"), e6);
                    }
                }
                return;
            case 1:
                new HashMap();
                InterfaceC0415i[] interfaceC0415iArr = (InterfaceC0415i[]) this.f12240e;
                if (interfaceC0415iArr.length > 0) {
                    InterfaceC0415i interfaceC0415i = interfaceC0415iArr[0];
                    throw null;
                }
                if (interfaceC0415iArr.length <= 0) {
                    return;
                }
                InterfaceC0415i interfaceC0415i2 = interfaceC0415iArr[0];
                throw null;
            case 2:
                if (enumC0420n != EnumC0420n.ON_CREATE) {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + enumC0420n).toString());
                }
                interfaceC0425t.a().i(this);
                ((O) this.f12240e).b();
                return;
            default:
                MainActivity mainActivity = (MainActivity) this.f12240e;
                if (mainActivity.f7150h == null) {
                    i iVar = (i) mainActivity.getLastNonConfigurationInstance();
                    if (iVar != null) {
                        mainActivity.f7150h = iVar.f7132a;
                    }
                    if (mainActivity.f7150h == null) {
                        mainActivity.f7150h = new n(1);
                    }
                }
                mainActivity.f7146d.i(this);
                return;
        }
    }
}
