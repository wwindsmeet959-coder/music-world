package p081v0;

import I2.b;
import J.C0120l0;
import Q2.AbstractC0174s;
import android.os.Handler;
import android.view.Choreographer;
import java.util.ArrayList;
import p064q2.a;
import p064q2.n;
import p067r2.j;
import p079u2.i;

/* JADX INFO: loaded from: classes.dex */
public final class V extends AbstractC0174s {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final n f11829p = a.d(L.f11770l);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final b f11830q = new b(2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Choreographer f11831f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Handler f11832g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f11837l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f11838m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0120l0 f11840o;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f11833h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final j f11834i = new j();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList f11835j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList f11836k = new ArrayList();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final U f11839n = new U(this);

    public V(Choreographer choreographer, Handler handler) {
        this.f11831f = choreographer;
        this.f11832g = handler;
        this.f11840o = new C0120l0(choreographer, this);
    }

    public static final void V(V v4) {
        Runnable runnable;
        boolean z3;
        do {
            synchronized (v4.f11833h) {
                j jVar = v4.f11834i;
                runnable = (Runnable) (jVar.isEmpty() ? null : jVar.removeFirst());
            }
            while (runnable != null) {
                runnable.run();
                synchronized (v4.f11833h) {
                    j jVar2 = v4.f11834i;
                    runnable = (Runnable) (jVar2.isEmpty() ? null : jVar2.removeFirst());
                }
            }
            synchronized (v4.f11833h) {
                if (v4.f11834i.isEmpty()) {
                    z3 = false;
                    v4.f11837l = false;
                } else {
                    z3 = true;
                }
            }
        } while (z3);
    }

    @Override // Q2.AbstractC0174s
    public final void R(i iVar, Runnable runnable) {
        synchronized (this.f11833h) {
            this.f11834i.addLast(runnable);
            if (!this.f11837l) {
                this.f11837l = true;
                this.f11832g.post(this.f11839n);
                if (!this.f11838m) {
                    this.f11838m = true;
                    this.f11831f.postFrameCallback(this.f11839n);
                }
            }
        }
    }
}
