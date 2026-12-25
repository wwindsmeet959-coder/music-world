package androidx.lifecycle;

import android.os.Bundle;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class O implements p088x1.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p088x1.e f6212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f6214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p064q2.n f6215d;

    public O(p088x1.e eVar, p008c.l lVar) {
        E2.l.e("savedStateRegistry", eVar);
        this.f6212a = eVar;
        this.f6215d = p064q2.a.d(new A.z(18, lVar));
    }

    @Override // p088x1.d
    public final Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f6214c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((P) this.f6215d.getValue()).f6216b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleA = ((K) entry.getValue()).f6204e.a();
            if (!E2.l.a(bundleA, Bundle.EMPTY)) {
                bundle.putBundle(str, bundleA);
            }
        }
        this.f6213b = false;
        return bundle;
    }

    public final void b() {
        if (this.f6213b) {
            return;
        }
        Bundle bundleA = this.f6212a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f6214c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        if (bundleA != null) {
            bundle.putAll(bundleA);
        }
        this.f6214c = bundle;
        this.f6213b = true;
    }
}
