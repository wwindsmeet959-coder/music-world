package h3;

import F.F;
import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public final class w implements Closeable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u f8349d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t f8350e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f8351f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f8352g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final l f8353h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m f8354i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final H1.n f8355j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final w f8356k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final w f8357l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final w f8358m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f8359n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f8360o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final F f8361p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public c f8362q;

    public w(u uVar, t tVar, String str, int i4, l lVar, m mVar, H1.n nVar, w wVar, w wVar2, w wVar3, long j4, long j5, F f4) {
        E2.l.e("request", uVar);
        E2.l.e("protocol", tVar);
        E2.l.e("message", str);
        this.f8349d = uVar;
        this.f8350e = tVar;
        this.f8351f = str;
        this.f8352g = i4;
        this.f8353h = lVar;
        this.f8354i = mVar;
        this.f8355j = nVar;
        this.f8356k = wVar;
        this.f8357l = wVar2;
        this.f8358m = wVar3;
        this.f8359n = j4;
        this.f8360o = j5;
        this.f8361p = f4;
    }

    public static String b(w wVar, String str) {
        wVar.getClass();
        String strA = wVar.f8354i.a(str);
        if (strA == null) {
            return null;
        }
        return strA;
    }

    public final boolean c() {
        int i4 = this.f8352g;
        return 200 <= i4 && i4 < 300;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        H1.n nVar = this.f8355j;
        if (nVar == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        nVar.close();
    }

    public final v f() {
        v vVar = new v();
        vVar.f8336a = this.f8349d;
        vVar.f8337b = this.f8350e;
        vVar.f8338c = this.f8352g;
        vVar.f8339d = this.f8351f;
        vVar.f8340e = this.f8353h;
        vVar.f8341f = this.f8354i.h();
        vVar.f8342g = this.f8355j;
        vVar.f8343h = this.f8356k;
        vVar.f8344i = this.f8357l;
        vVar.f8345j = this.f8358m;
        vVar.f8346k = this.f8359n;
        vVar.f8347l = this.f8360o;
        vVar.f8348m = this.f8361p;
        return vVar;
    }

    public final String toString() {
        return "Response{protocol=" + this.f8350e + ", code=" + this.f8352g + ", message=" + this.f8351f + ", url=" + this.f8349d.f8330a + '}';
    }
}
