package h3;

import F.F;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u f8336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public t f8337b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f8339d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l f8340e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public H1.n f8342g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public w f8343h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public w f8344i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public w f8345j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f8346k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f8347l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public F f8348m;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8338c = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public E2.z f8341f = new E2.z(2, false);

    public static void b(w wVar, String str) {
        if (wVar != null) {
            if (wVar.f8355j != null) {
                throw new IllegalArgumentException(str.concat(".body != null").toString());
            }
            if (wVar.f8356k != null) {
                throw new IllegalArgumentException(str.concat(".networkResponse != null").toString());
            }
            if (wVar.f8357l != null) {
                throw new IllegalArgumentException(str.concat(".cacheResponse != null").toString());
            }
            if (wVar.f8358m != null) {
                throw new IllegalArgumentException(str.concat(".priorResponse != null").toString());
            }
        }
    }

    public final w a() {
        int i4 = this.f8338c;
        if (i4 < 0) {
            throw new IllegalStateException(("code < 0: " + this.f8338c).toString());
        }
        u uVar = this.f8336a;
        if (uVar == null) {
            throw new IllegalStateException("request == null");
        }
        t tVar = this.f8337b;
        if (tVar == null) {
            throw new IllegalStateException("protocol == null");
        }
        String str = this.f8339d;
        if (str != null) {
            return new w(uVar, tVar, str, i4, this.f8340e, this.f8341f.e(), this.f8342g, this.f8343h, this.f8344i, this.f8345j, this.f8346k, this.f8347l, this.f8348m);
        }
        throw new IllegalStateException("message == null");
    }
}
