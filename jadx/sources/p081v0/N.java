package p081v0;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import p095z0.d;

/* JADX INFO: loaded from: classes.dex */
public final class N implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f11789d;

    public N(d dVar) {
        this.f11789d = dVar;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        d dVar = this.f11789d;
        synchronized (dVar) {
            dVar.f12720a.a();
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        d dVar = this.f11789d;
        synchronized (dVar) {
            dVar.f12720a.a();
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i4) {
        d dVar = this.f11789d;
        synchronized (dVar) {
            dVar.f12720a.a();
        }
    }
}
