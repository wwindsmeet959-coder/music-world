package p096z1;

import C.C0028l;
import E2.l;
import android.content.Context;
import p057p.K;
import p064q2.a;
import p064q2.n;
import p064q2.v;
import p092y1.b;

/* JADX INFO: loaded from: classes.dex */
public final class g implements b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f12737d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f12738e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0028l f12739f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final n f12740g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f12741h;

    public g(Context context, String str, C0028l c0028l) {
        l.e("context", context);
        l.e("callback", c0028l);
        this.f12737d = context;
        this.f12738e = str;
        this.f12739f = c0028l;
        this.f12740g = a.d(new K(18, this));
    }

    public final p092y1.a b() {
        return ((f) this.f12740g.getValue()).b(true);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f12740g.f10136e != v.f10147a) {
            ((f) this.f12740g.getValue()).close();
        }
    }
}
