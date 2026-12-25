package h3;

import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import p013d1.L;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f8170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SocketFactory f8171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SSLSocketFactory f8172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HostnameVerifier f8173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f8174e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f8175f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ProxySelector f8176g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o f8177h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f8178i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f8179j;

    public a(String str, int i4, b bVar, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, f fVar, b bVar2, List list, List list2, ProxySelector proxySelector) {
        E2.l.e("uriHost", str);
        E2.l.e("dns", bVar);
        E2.l.e("socketFactory", socketFactory);
        E2.l.e("proxyAuthenticator", bVar2);
        E2.l.e("protocols", list);
        E2.l.e("connectionSpecs", list2);
        E2.l.e("proxySelector", proxySelector);
        this.f8170a = bVar;
        this.f8171b = socketFactory;
        this.f8172c = sSLSocketFactory;
        this.f8173d = hostnameVerifier;
        this.f8174e = fVar;
        this.f8175f = bVar2;
        this.f8176g = proxySelector;
        n nVar = new n();
        String str2 = sSLSocketFactory != null ? "https" : "http";
        if (str2.equalsIgnoreCase("http")) {
            nVar.f8253a = "http";
        } else {
            if (!str2.equalsIgnoreCase("https")) {
                throw new IllegalArgumentException("unexpected scheme: ".concat(str2));
            }
            nVar.f8253a = "https";
        }
        String strU = L.u(b.e(str, 0, 0, false, 7));
        if (strU == null) {
            throw new IllegalArgumentException("unexpected host: ".concat(str));
        }
        nVar.f8256d = strU;
        if (1 > i4 || i4 >= 65536) {
            throw new IllegalArgumentException(B.j.g(i4, "unexpected port: ").toString());
        }
        nVar.f8257e = i4;
        this.f8177h = nVar.a();
        this.f8178i = i3.b.x(list);
        this.f8179j = i3.b.x(list2);
    }

    public final boolean a(a aVar) {
        E2.l.e("that", aVar);
        return E2.l.a(this.f8170a, aVar.f8170a) && E2.l.a(this.f8175f, aVar.f8175f) && E2.l.a(this.f8178i, aVar.f8178i) && E2.l.a(this.f8179j, aVar.f8179j) && E2.l.a(this.f8176g, aVar.f8176g) && E2.l.a(null, null) && E2.l.a(this.f8172c, aVar.f8172c) && E2.l.a(this.f8173d, aVar.f8173d) && E2.l.a(this.f8174e, aVar.f8174e) && this.f8177h.f8266e == aVar.f8177h.f8266e;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (E2.l.a(this.f8177h, aVar.f8177h) && a(aVar)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f8174e) + ((Objects.hashCode(this.f8173d) + ((Objects.hashCode(this.f8172c) + ((this.f8176g.hashCode() + B.j.c(this.f8179j, B.j.c(this.f8178i, (this.f8175f.hashCode() + ((this.f8170a.hashCode() + B.j.b(527, 31, this.f8177h.f8269h)) * 31)) * 31, 31), 31)) * 961)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Address{");
        o oVar = this.f8177h;
        sb.append(oVar.f8265d);
        sb.append(':');
        sb.append(oVar.f8266e);
        sb.append(", ");
        sb.append("proxySelector=" + this.f8176g);
        sb.append('}');
        return sb.toString();
    }
}
