package p053o;

import D2.a;
import E2.m;
import J.C0103d;
import J.C0116j0;
import J.W;

/* JADX INFO: renamed from: o.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0650k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n0 f9361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f9362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f9363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m f9364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0116j0 f9365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public r f9366f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f9367g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f9368h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0116j0 f9369i;

    /* JADX DEBUG: Multi-variable search result rejected for r9v0, resolved type: D2.a */
    /* JADX WARN: Multi-variable type inference failed */
    public C0650k(Object obj, n0 n0Var, r rVar, long j4, Object obj2, long j5, a aVar) {
        this.f9361a = n0Var;
        this.f9362b = obj2;
        this.f9363c = j5;
        this.f9364d = (m) aVar;
        W w3 = W.f1975i;
        this.f9365e = C0103d.N(obj, w3);
        this.f9366f = AbstractC0644e.f(rVar);
        this.f9367g = j4;
        this.f9368h = Long.MIN_VALUE;
        this.f9369i = C0103d.N(Boolean.TRUE, w3);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [D2.a, E2.m] */
    public final void a() {
        this.f9369i.setValue(Boolean.FALSE);
        this.f9364d.a();
    }
}
