package h3;

import A.G;
import java.net.ProxySelector;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import p013d1.S;
import p028h1.C0603m;

/* JADX INFO: loaded from: classes.dex */
public final class s implements Cloneable, d {
    public static final List D = i3.b.l(t.HTTP_2, t.HTTP_1_1);
    public static final List E = i3.b.l(j.f8229e, j.f8230f);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final int f8296A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final int f8297B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final k3.d f8298C;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0603m f8299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final G f8300e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f8301f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f8302g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.media3.extractor.metadata.id3.a f8303h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f8304i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f8305j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f8306k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f8307l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b f8308m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final b f8309n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ProxySelector f8310o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final b f8311p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final SocketFactory f8312q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final SSLSocketFactory f8313r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final X509TrustManager f8314s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final List f8315t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final List f8316u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final t3.c f8317v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final f f8318w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final S f8319x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f8320y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f8321z;

    public s(r rVar) throws NoSuchAlgorithmException, KeyStoreException {
        this.f8299d = rVar.f8275a;
        this.f8300e = rVar.f8276b;
        this.f8301f = i3.b.x(rVar.f8277c);
        this.f8302g = i3.b.x(rVar.f8278d);
        this.f8303h = rVar.f8279e;
        this.f8304i = rVar.f8280f;
        this.f8305j = rVar.f8281g;
        this.f8306k = rVar.f8282h;
        this.f8307l = rVar.f8283i;
        this.f8308m = rVar.f8284j;
        this.f8309n = rVar.f8285k;
        ProxySelector proxySelector = ProxySelector.getDefault();
        this.f8310o = proxySelector == null ? r3.a.f10584a : proxySelector;
        this.f8311p = rVar.f8286l;
        this.f8312q = rVar.f8287m;
        List list = rVar.f8288n;
        this.f8315t = list;
        this.f8316u = rVar.f8289o;
        this.f8317v = rVar.f8290p;
        this.f8320y = rVar.f8292r;
        this.f8321z = rVar.f8293s;
        this.f8296A = rVar.f8294t;
        this.f8297B = rVar.f8295u;
        this.f8298C = new k3.d(1);
        if (list != null && list.isEmpty()) {
            this.f8313r = null;
            this.f8319x = null;
            this.f8314s = null;
            this.f8318w = f.f8202c;
            break;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                this.f8313r = null;
                this.f8319x = null;
                this.f8314s = null;
                this.f8318w = f.f8202c;
                break;
            }
            if (((j) it.next()).f8231a) {
                p3.n nVar = p3.n.f10053a;
                X509TrustManager x509TrustManagerM = p3.n.f10053a.m();
                this.f8314s = x509TrustManagerM;
                this.f8313r = p3.n.f10053a.l(x509TrustManagerM);
                S sB = p3.n.f10053a.b(x509TrustManagerM);
                this.f8319x = sB;
                f fVar = rVar.f8291q;
                this.f8318w = E2.l.a(fVar.f8204b, sB) ? fVar : new f(fVar.f8203a, sB);
                break;
            }
        }
        List list2 = this.f8301f;
        E2.l.c("null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>", list2);
        if (list2.contains(null)) {
            throw new IllegalStateException(("Null interceptor: " + list2).toString());
        }
        List list3 = this.f8302g;
        E2.l.c("null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>", list3);
        if (list3.contains(null)) {
            throw new IllegalStateException(("Null network interceptor: " + list3).toString());
        }
        X509TrustManager x509TrustManager = this.f8314s;
        S s3 = this.f8319x;
        SSLSocketFactory sSLSocketFactory = this.f8313r;
        List list4 = this.f8315t;
        if (list4 == null || !list4.isEmpty()) {
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                if (((j) it2.next()).f8231a) {
                    if (sSLSocketFactory == null) {
                        throw new IllegalStateException("sslSocketFactory == null");
                    }
                    if (s3 == null) {
                        throw new IllegalStateException("certificateChainCleaner == null");
                    }
                    if (x509TrustManager == null) {
                        throw new IllegalStateException("x509TrustManager == null");
                    }
                    return;
                }
            }
        }
        if (sSLSocketFactory != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (s3 != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (x509TrustManager != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (!E2.l.a(this.f8318w, f.f8202c)) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final l3.h a(u uVar) {
        E2.l.e("request", uVar);
        return new l3.h(this, uVar);
    }

    public final Object clone() {
        return super.clone();
    }
}
