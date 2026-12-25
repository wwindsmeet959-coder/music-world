package p088x1;

import E2.l;
import android.os.Bundle;
import androidx.lifecycle.C0417k;
import java.util.Iterator;
import java.util.Map;
import p037k.b;
import p037k.c;
import p037k.f;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f12242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f12243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f12244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f12245e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f12241a = new f();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12246f = true;

    public final Bundle a(String str) {
        l.e("key", str);
        if (!this.f12244d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = this.f12243c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(str);
        Bundle bundle3 = this.f12243c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.f12243c;
        if (bundle4 == null || bundle4.isEmpty()) {
            this.f12243c = null;
        }
        return bundle2;
    }

    public final d b() {
        String str;
        d dVar;
        Iterator it = this.f12241a.iterator();
        do {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) bVar.next();
            l.d("components", entry);
            str = (String) entry.getKey();
            dVar = (d) entry.getValue();
        } while (!l.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return dVar;
    }

    public final void c(String str, d dVar) {
        Object obj;
        l.e("provider", dVar);
        f fVar = this.f12241a;
        c cVarA = fVar.a(str);
        if (cVarA != null) {
            obj = cVarA.f8642e;
        } else {
            c cVar = new c(str, dVar);
            fVar.f8651g++;
            c cVar2 = fVar.f8649e;
            if (cVar2 == null) {
                fVar.f8648d = cVar;
                fVar.f8649e = cVar;
            } else {
                cVar2.f8643f = cVar;
                cVar.f8644g = cVar2;
                fVar.f8649e = cVar;
            }
            obj = null;
        }
        if (((d) obj) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    public final void d() {
        if (!this.f12246f) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        a aVar = this.f12245e;
        if (aVar == null) {
            aVar = new a(this);
        }
        this.f12245e = aVar;
        try {
            C0417k.class.getDeclaredConstructor(null);
            a aVar2 = this.f12245e;
            if (aVar2 != null) {
                aVar2.f12238a.add(C0417k.class.getName());
            }
        } catch (NoSuchMethodException e4) {
            throw new IllegalArgumentException("Class " + C0417k.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e4);
        }
    }
}
