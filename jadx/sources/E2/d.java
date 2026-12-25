package E2;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class d implements L2.a, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient L2.a f861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f862e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Class f863f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f864g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f865h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f866i;

    public d(Object obj, Class cls, String str, String str2, boolean z3) {
        this.f862e = obj;
        this.f863f = cls;
        this.f864g = str;
        this.f865h = str2;
        this.f866i = z3;
    }

    public abstract L2.a d();

    public final e e() {
        Class cls = this.f863f;
        if (!this.f866i) {
            return x.a(cls);
        }
        x.f882a.getClass();
        return new p(cls);
    }
}
