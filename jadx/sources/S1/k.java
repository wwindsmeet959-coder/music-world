package S1;

import I0.C0091h;
import I0.E;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class k implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WeakReference f3176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Context f3177e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public O1.e f3178f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3179g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3180h = true;

    public k(F1.l lVar) {
        this.f3176d = new WeakReference(lVar);
    }

    public final synchronized void a() {
        O1.e e4;
        try {
            F1.l lVar = (F1.l) this.f3176d.get();
            if (lVar == null) {
                b();
            } else if (this.f3178f == null) {
                if (lVar.f1041d.f3170b) {
                    Context context = lVar.f1038a;
                    ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
                    if (connectivityManager == null || p000a.a.a0(context, "android.permission.ACCESS_NETWORK_STATE") != 0) {
                        e4 = new E(4);
                    } else {
                        try {
                            e4 = new C0091h(connectivityManager, this);
                        } catch (Exception unused) {
                            e4 = new E(4);
                        }
                    }
                } else {
                    e4 = new E(4);
                }
                this.f3178f = e4;
                this.f3180h = e4.e();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b() {
        try {
            if (this.f3179g) {
                return;
            }
            this.f3179g = true;
            Context context = this.f3177e;
            if (context != null) {
                context.unregisterComponentCallbacks(this);
            }
            O1.e eVar = this.f3178f;
            if (eVar != null) {
                eVar.shutdown();
            }
            this.f3176d.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ComponentCallbacks
    public final synchronized void onConfigurationChanged(Configuration configuration) {
        if (((F1.l) this.f3176d.get()) == null) {
            b();
        }
    }

    @Override // android.content.ComponentCallbacks
    public final synchronized void onLowMemory() {
        onTrimMemory(80);
    }

    @Override // android.content.ComponentCallbacks2
    public final synchronized void onTrimMemory(int i4) {
        F1.l lVar = (F1.l) this.f3176d.get();
        if (lVar != null) {
            N1.d dVar = (N1.d) lVar.f1040c.getValue();
            if (dVar != null) {
                dVar.f2600a.b(i4);
                dVar.f2601b.b(i4);
            }
        } else {
            b();
        }
    }
}
