package k3;

import E2.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f8671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f8672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f8673d;

    public a(String str, boolean z3) {
        l.e("name", str);
        this.f8670a = str;
        this.f8671b = z3;
        this.f8673d = -1L;
    }

    public abstract long a();

    public final String toString() {
        return this.f8670a;
    }
}
