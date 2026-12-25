package p081v0;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import p095z0.a;
import p095z0.c;

/* JADX INFO: loaded from: classes.dex */
public final class M implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Configuration f11787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f11788e;

    public M(Configuration configuration, c cVar) {
        this.f11787d = configuration;
        this.f11788e = cVar;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Configuration configuration2 = this.f11787d;
        int iUpdateFrom = configuration2.updateFrom(configuration);
        Iterator it = this.f11788e.f12719a.entrySet().iterator();
        while (it.hasNext()) {
            a aVar = (a) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
            if (aVar == null || Configuration.needNewResources(iUpdateFrom, aVar.f12717b)) {
                it.remove();
            }
        }
        configuration2.setTo(configuration);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.f11788e.f12719a.clear();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i4) {
        this.f11788e.f12719a.clear();
    }
}
