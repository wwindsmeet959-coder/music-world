package l3;

import C.C0028l;
import h3.o;
import h3.s;
import h3.u;
import h3.v;
import h3.w;
import java.io.EOFException;
import java.io.IOException;
import java.net.Proxy;
import java.net.Socket;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import p067r2.t;
import u3.C;
import u3.D;
import u3.H;
import u3.J;

/* JADX INFO: loaded from: classes.dex */
public final class m implements m3.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f8921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f8922d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f8923e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f8924f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Iterable f8925g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public m(h3.a aVar, k3.d dVar, h hVar) {
        List listL;
        E2.l.e("routeDatabase", dVar);
        E2.l.e("call", hVar);
        this.f8920b = aVar;
        this.f8921c = dVar;
        this.f8922d = hVar;
        t tVar = t.f10570d;
        this.f8923e = tVar;
        this.f8924f = tVar;
        this.f8925g = new ArrayList();
        o oVar = aVar.f8177h;
        E2.l.e("url", oVar);
        URI uriH = oVar.h();
        if (uriH.getHost() == null) {
            listL = i3.b.l(Proxy.NO_PROXY);
        } else {
            List<Proxy> listSelect = aVar.f8176g.select(uriH);
            listL = (listSelect == null || listSelect.isEmpty()) ? i3.b.l(Proxy.NO_PROXY) : i3.b.x(listSelect);
        }
        this.f8923e = listL;
        this.f8919a = 0;
    }

    @Override // m3.d
    public long a(w wVar) {
        if (!m3.e.a(wVar)) {
            return 0L;
        }
        if ("chunked".equalsIgnoreCase(w.b(wVar, "Transfer-Encoding"))) {
            return -1L;
        }
        return i3.b.k(wVar);
    }

    @Override // m3.d
    public void b() {
        ((C) this.f8923e).flush();
    }

    @Override // m3.d
    public void c() {
        ((C) this.f8923e).flush();
    }

    @Override // m3.d
    public void cancel() {
        Socket socket = ((j) this.f8921c).f8898c;
        if (socket != null) {
            i3.b.e(socket);
        }
    }

    @Override // m3.d
    public J d(w wVar) {
        if (!m3.e.a(wVar)) {
            return j(0L);
        }
        if ("chunked".equalsIgnoreCase(w.b(wVar, "Transfer-Encoding"))) {
            o oVar = wVar.f8349d.f8330a;
            if (this.f8919a == 4) {
                this.f8919a = 5;
                return new n3.d(this, oVar);
            }
            throw new IllegalStateException(("state: " + this.f8919a).toString());
        }
        long jK = i3.b.k(wVar);
        if (jK != -1) {
            return j(jK);
        }
        if (this.f8919a == 4) {
            this.f8919a = 5;
            ((j) this.f8921c).k();
            return new n3.g(this);
        }
        throw new IllegalStateException(("state: " + this.f8919a).toString());
    }

    @Override // m3.d
    public void e(u uVar) {
        E2.l.e("request", uVar);
        Proxy.Type type = ((j) this.f8921c).f8897b.f8368b.type();
        E2.l.d("connection.route().proxy.type()", type);
        StringBuilder sb = new StringBuilder();
        sb.append(uVar.f8331b);
        sb.append(' ');
        o oVar = uVar.f8330a;
        if (oVar.f8270i || type != Proxy.Type.HTTP) {
            String strB = oVar.b();
            String strD = oVar.d();
            if (strD != null) {
                strB = strB + '?' + strD;
            }
            sb.append(strB);
        } else {
            sb.append(oVar);
        }
        sb.append(" HTTP/1.1");
        String string = sb.toString();
        E2.l.d("StringBuilder().apply(builderAction).toString()", string);
        k(uVar.f8332c, string);
    }

    @Override // m3.d
    public H f(u uVar, long j4) {
        E2.l.e("request", uVar);
        if ("chunked".equalsIgnoreCase(uVar.f8332c.a("Transfer-Encoding"))) {
            if (this.f8919a == 1) {
                this.f8919a = 2;
                return new n3.c(this);
            }
            throw new IllegalStateException(("state: " + this.f8919a).toString());
        }
        if (j4 == -1) {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
        if (this.f8919a == 1) {
            this.f8919a = 2;
            return new n3.f(this);
        }
        throw new IllegalStateException(("state: " + this.f8919a).toString());
    }

    @Override // m3.d
    public v g(boolean z3) {
        n3.a aVar = (n3.a) this.f8924f;
        int i4 = this.f8919a;
        if (i4 != 1 && i4 != 2 && i4 != 3) {
            throw new IllegalStateException(("state: " + this.f8919a).toString());
        }
        try {
            String strB = ((D) aVar.f9138b).B(aVar.f9137a);
            aVar.f9137a -= (long) strB.length();
            C0028l c0028lM = p018f.b.m(strB);
            int i5 = c0028lM.f507e;
            v vVar = new v();
            vVar.f8337b = (h3.t) c0028lM.f508f;
            vVar.f8338c = i5;
            vVar.f8339d = (String) c0028lM.f509g;
            vVar.f8341f = aVar.b().h();
            if (z3 && i5 == 100) {
                return null;
            }
            if (i5 == 100) {
                this.f8919a = 3;
                return vVar;
            }
            if (102 > i5 || i5 >= 200) {
                this.f8919a = 4;
                return vVar;
            }
            this.f8919a = 3;
            return vVar;
        } catch (EOFException e4) {
            throw new IOException("unexpected end of stream on ".concat(((j) this.f8921c).f8897b.f8367a.f8177h.g()), e4);
        }
    }

    @Override // m3.d
    public j h() {
        return (j) this.f8921c;
    }

    public boolean i() {
        return this.f8919a < ((List) this.f8923e).size() || !((ArrayList) this.f8925g).isEmpty();
    }

    public n3.e j(long j4) {
        if (this.f8919a == 4) {
            this.f8919a = 5;
            return new n3.e(this, j4);
        }
        throw new IllegalStateException(("state: " + this.f8919a).toString());
    }

    public void k(h3.m mVar, String str) {
        E2.l.e("requestLine", str);
        if (this.f8919a != 0) {
            throw new IllegalStateException(("state: " + this.f8919a).toString());
        }
        C c4 = (C) this.f8923e;
        c4.K(str);
        c4.K("\r\n");
        int size = mVar.size();
        for (int i4 = 0; i4 < size; i4++) {
            c4.K(mVar.g(i4));
            c4.K(": ");
            c4.K(mVar.i(i4));
            c4.K("\r\n");
        }
        c4.K("\r\n");
        this.f8919a = 1;
    }

    public m(s sVar, j jVar, D d4, C c4) {
        E2.l.e("connection", jVar);
        E2.l.e("source", d4);
        E2.l.e("sink", c4);
        this.f8920b = sVar;
        this.f8921c = jVar;
        this.f8922d = d4;
        this.f8923e = c4;
        this.f8924f = new n3.a(d4);
    }
}
