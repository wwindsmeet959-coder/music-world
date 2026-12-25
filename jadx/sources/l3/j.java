package l3;

import E2.z;
import androidx.media3.common.util.Log;
import f3.p;
import h3.s;
import h3.t;
import h3.u;
import h3.v;
import h3.y;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import o3.A;
import o3.o;
import o3.w;
import o3.x;
import p013d1.S;
import p013d1.r;
import p3.n;
import u3.C;
import u3.C0834h;
import u3.C0837k;
import u3.D;
import u3.E;
import u3.L;

/* JADX INFO: loaded from: classes.dex */
public final class j extends o3.i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y f8897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Socket f8898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Socket f8899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h3.l f8900e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public t f8901f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public o f8902g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public D f8903h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C f8904i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f8905j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f8906k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f8907l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f8908m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f8909n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f8910o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ArrayList f8911p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f8912q;

    public j(k kVar, y yVar) {
        E2.l.e("connectionPool", kVar);
        E2.l.e("route", yVar);
        this.f8897b = yVar;
        this.f8910o = 1;
        this.f8911p = new ArrayList();
        this.f8912q = Long.MAX_VALUE;
    }

    public static void d(s sVar, y yVar, IOException iOException) {
        E2.l.e("client", sVar);
        E2.l.e("failedRoute", yVar);
        E2.l.e("failure", iOException);
        if (yVar.f8368b.type() != Proxy.Type.DIRECT) {
            h3.a aVar = yVar.f8367a;
            aVar.f8176g.connectFailed(aVar.f8177h.h(), yVar.f8368b.address(), iOException);
        }
        k3.d dVar = sVar.f8298C;
        synchronized (dVar) {
            ((LinkedHashSet) dVar.f8683e).add(yVar);
        }
    }

    @Override // o3.i
    public final synchronized void a(o oVar, A a3) {
        E2.l.e("connection", oVar);
        E2.l.e("settings", a3);
        this.f8910o = (a3.f9586a & 16) != 0 ? a3.f9587b[4] : Log.LOG_LEVEL_OFF;
    }

    @Override // o3.i
    public final void b(w wVar) {
        wVar.c(null, 8);
    }

    public final void c(int i4, int i5, int i6, boolean z3, h hVar) throws Throwable {
        E2.l.e("call", hVar);
        if (this.f8901f != null) {
            throw new IllegalStateException("already connected");
        }
        List list = this.f8897b.f8367a.f8179j;
        p pVar = new p(list);
        h3.a aVar = this.f8897b.f8367a;
        if (aVar.f8172c == null) {
            if (!list.contains(h3.j.f8230f)) {
                throw new l(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String str = this.f8897b.f8367a.f8177h.f8265d;
            n nVar = n.f10053a;
            if (!n.f10053a.h(str)) {
                throw new l(new UnknownServiceException(B.j.k("CLEARTEXT communication to ", str, " not permitted by network security policy")));
            }
        } else if (aVar.f8178i.contains(t.H2_PRIOR_KNOWLEDGE)) {
            throw new l(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        l lVar = null;
        while (true) {
            try {
                y yVar = this.f8897b;
                if (yVar.f8367a.f8172c != null && yVar.f8368b.type() == Proxy.Type.HTTP) {
                    f(i4, i5, i6, hVar);
                    if (this.f8898c != null) {
                        break;
                    } else {
                        break;
                    }
                }
                e(i4, i5, hVar);
                g(pVar, hVar);
                E2.l.e("inetSocketAddress", this.f8897b.f8369c);
                break;
            } catch (IOException e4) {
                Socket socket = this.f8899d;
                if (socket != null) {
                    i3.b.e(socket);
                }
                Socket socket2 = this.f8898c;
                if (socket2 != null) {
                    i3.b.e(socket2);
                }
                this.f8899d = null;
                this.f8898c = null;
                this.f8903h = null;
                this.f8904i = null;
                this.f8900e = null;
                this.f8901f = null;
                this.f8902g = null;
                this.f8910o = 1;
                E2.l.e("inetSocketAddress", this.f8897b.f8369c);
                if (lVar == null) {
                    lVar = new l(e4);
                } else {
                    p064q2.a.a(lVar.f8917d, e4);
                    lVar.f8918e = e4;
                }
                if (!z3) {
                    throw lVar;
                }
                pVar.f7933c = true;
                if (!pVar.f7932b) {
                    throw lVar;
                }
                if (e4 instanceof ProtocolException) {
                    throw lVar;
                }
                if (e4 instanceof InterruptedIOException) {
                    throw lVar;
                }
                if ((e4 instanceof SSLHandshakeException) && (e4.getCause() instanceof CertificateException)) {
                    throw lVar;
                }
                if (e4 instanceof SSLPeerUnverifiedException) {
                    throw lVar;
                }
                if (!(e4 instanceof SSLException)) {
                    throw lVar;
                }
            }
        }
        y yVar2 = this.f8897b;
        if (yVar2.f8367a.f8172c != null && yVar2.f8368b.type() == Proxy.Type.HTTP && this.f8898c == null) {
            throw new l(new ProtocolException("Too many tunnel connections attempted: 21"));
        }
        this.f8912q = System.nanoTime();
    }

    public final void e(int i4, int i5, h hVar) throws IOException {
        Socket socketCreateSocket;
        y yVar = this.f8897b;
        Proxy proxy = yVar.f8368b;
        h3.a aVar = yVar.f8367a;
        Proxy.Type type = proxy.type();
        int i6 = type == null ? -1 : i.f8896a[type.ordinal()];
        if (i6 == 1 || i6 == 2) {
            socketCreateSocket = aVar.f8171b.createSocket();
            E2.l.b(socketCreateSocket);
        } else {
            socketCreateSocket = new Socket(proxy);
        }
        this.f8898c = socketCreateSocket;
        InetSocketAddress inetSocketAddress = this.f8897b.f8369c;
        E2.l.e("call", hVar);
        E2.l.e("inetSocketAddress", inetSocketAddress);
        socketCreateSocket.setSoTimeout(i5);
        try {
            n nVar = n.f10053a;
            n.f10053a.e(socketCreateSocket, this.f8897b.f8369c, i4);
            try {
                this.f8903h = r.d(r.p(socketCreateSocket));
                this.f8904i = r.c(r.n(socketCreateSocket));
            } catch (NullPointerException e4) {
                if (E2.l.a(e4.getMessage(), "throw with null exception")) {
                    throw new IOException(e4);
                }
            }
        } catch (ConnectException e5) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f8897b.f8369c);
            connectException.initCause(e5);
            throw connectException;
        }
    }

    public final void f(int i4, int i5, int i6, h hVar) throws IOException {
        D0.p pVar = new D0.p();
        y yVar = this.f8897b;
        h3.o oVar = yVar.f8367a.f8177h;
        E2.l.e("url", oVar);
        pVar.f688e = oVar;
        pVar.p("CONNECT", null);
        h3.a aVar = yVar.f8367a;
        pVar.n("Host", i3.b.w(aVar.f8177h, true));
        pVar.n("Proxy-Connection", "Keep-Alive");
        pVar.n("User-Agent", "okhttp/4.12.0");
        u uVarH = pVar.h();
        z zVar = new z(2, false);
        p016e1.f.g("Proxy-Authenticate");
        p016e1.f.h("OkHttp-Preemptive", "Proxy-Authenticate");
        zVar.p("Proxy-Authenticate");
        zVar.a("Proxy-Authenticate", "OkHttp-Preemptive");
        zVar.e();
        aVar.f8175f.getClass();
        e(i4, i5, hVar);
        String str = "CONNECT " + i3.b.w(uVarH.f8330a, true) + " HTTP/1.1";
        D d4 = this.f8903h;
        E2.l.b(d4);
        C c4 = this.f8904i;
        E2.l.b(c4);
        m mVar = new m(null, this, d4, c4);
        L lA = d4.f11447d.a();
        long j4 = i5;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        lA.g(j4, timeUnit);
        c4.f11444d.a().g(i6, timeUnit);
        mVar.k(uVarH.f8332c, str);
        mVar.b();
        v vVarG = mVar.g(false);
        E2.l.b(vVarG);
        vVarG.f8336a = uVarH;
        h3.w wVarA = vVarG.a();
        long jK = i3.b.k(wVarA);
        if (jK != -1) {
            n3.e eVarJ = mVar.j(jK);
            i3.b.u(eVarJ, Log.LOG_LEVEL_OFF, timeUnit);
            eVarJ.close();
        }
        int i7 = wVarA.f8352g;
        if (i7 != 200) {
            if (i7 != 407) {
                throw new IOException(B.j.g(i7, "Unexpected response code for CONNECT: "));
            }
            aVar.f8175f.getClass();
            throw new IOException("Failed to authenticate with proxy");
        }
        if (!d4.f11448e.f() || !c4.f11445e.f()) {
            throw new IOException("TLS tunnel buffered too many bytes!");
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void g(p pVar, h hVar) throws Throwable {
        int i4 = 1;
        h3.a aVar = this.f8897b.f8367a;
        SSLSocketFactory sSLSocketFactory = aVar.f8172c;
        t tVarH = t.HTTP_1_1;
        if (sSLSocketFactory == null) {
            List list = aVar.f8178i;
            t tVar = t.H2_PRIOR_KNOWLEDGE;
            if (!list.contains(tVar)) {
                this.f8899d = this.f8898c;
                this.f8901f = tVarH;
                return;
            } else {
                this.f8899d = this.f8898c;
                this.f8901f = tVar;
                l();
                return;
            }
        }
        E2.l.e("call", hVar);
        h3.a aVar2 = this.f8897b.f8367a;
        SSLSocketFactory sSLSocketFactory2 = aVar2.f8172c;
        SSLSocket sSLSocket = null;
        String strF = null;
        try {
            E2.l.b(sSLSocketFactory2);
            Socket socket = this.f8898c;
            h3.o oVar = aVar2.f8177h;
            Socket socketCreateSocket = sSLSocketFactory2.createSocket(socket, oVar.f8265d, oVar.f8266e, true);
            E2.l.c("null cannot be cast to non-null type javax.net.ssl.SSLSocket", socketCreateSocket);
            SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket;
            try {
                h3.j jVarB = pVar.b(sSLSocket2);
                if (jVarB.f8232b) {
                    n nVar = n.f10053a;
                    n.f10053a.d(sSLSocket2, aVar2.f8177h.f8265d, aVar2.f8178i);
                }
                sSLSocket2.startHandshake();
                SSLSession session = sSLSocket2.getSession();
                E2.l.d("sslSocketSession", session);
                h3.l lVarJ = S.j(session);
                HostnameVerifier hostnameVerifier = aVar2.f8173d;
                E2.l.b(hostnameVerifier);
                if (hostnameVerifier.verify(aVar2.f8177h.f8265d, session)) {
                    h3.f fVar = aVar2.f8174e;
                    E2.l.b(fVar);
                    this.f8900e = new h3.l(lVarJ.f8248a, lVarJ.f8249b, lVarJ.f8250c, new h3.e(fVar, lVarJ, aVar2, i4));
                    fVar.a(aVar2.f8177h.f8265d, new A.z(24, this));
                    if (jVarB.f8232b) {
                        n nVar2 = n.f10053a;
                        strF = n.f10053a.f(sSLSocket2);
                    }
                    this.f8899d = sSLSocket2;
                    this.f8903h = r.d(r.p(sSLSocket2));
                    this.f8904i = r.c(r.n(sSLSocket2));
                    if (strF != null) {
                        tVarH = p018f.b.h(strF);
                    }
                    this.f8901f = tVarH;
                    n nVar3 = n.f10053a;
                    n.f10053a.a(sSLSocket2);
                    if (this.f8901f == t.HTTP_2) {
                        l();
                        return;
                    }
                    return;
                }
                List listA = lVarJ.a();
                if (listA.isEmpty()) {
                    throw new SSLPeerUnverifiedException("Hostname " + aVar2.f8177h.f8265d + " not verified (no certificates)");
                }
                Object obj = listA.get(0);
                E2.l.c("null cannot be cast to non-null type java.security.cert.X509Certificate", obj);
                X509Certificate x509Certificate = (X509Certificate) obj;
                StringBuilder sb = new StringBuilder("\n              |Hostname ");
                sb.append(aVar2.f8177h.f8265d);
                sb.append(" not verified:\n              |    certificate: ");
                h3.f fVar2 = h3.f.f8202c;
                sb.append(r.k(x509Certificate));
                sb.append("\n              |    DN: ");
                sb.append(x509Certificate.getSubjectDN().getName());
                sb.append("\n              |    subjectAltNames: ");
                sb.append(p067r2.l.Q(t3.c.a(x509Certificate, 7), t3.c.a(x509Certificate, 2)));
                sb.append("\n              ");
                throw new SSLPeerUnverifiedException(N2.p.j0(sb.toString()));
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    n nVar4 = n.f10053a;
                    n.f10053a.a(sSLSocket);
                }
                if (sSLSocket != null) {
                    i3.b.e(sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final boolean h(h3.a aVar, ArrayList arrayList) {
        h3.l lVar;
        int i4 = 0;
        byte[] bArr = i3.b.f8574a;
        if (this.f8911p.size() < this.f8910o && !this.f8905j) {
            y yVar = this.f8897b;
            if (!yVar.f8367a.a(aVar)) {
                return false;
            }
            h3.o oVar = aVar.f8177h;
            String str = oVar.f8265d;
            h3.a aVar2 = yVar.f8367a;
            if (E2.l.a(str, aVar2.f8177h.f8265d)) {
                return true;
            }
            if (this.f8902g != null && arrayList != null && !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    y yVar2 = (y) it.next();
                    Proxy.Type type = yVar2.f8368b.type();
                    Proxy.Type type2 = Proxy.Type.DIRECT;
                    if (type == type2 && yVar.f8368b.type() == type2) {
                        if (E2.l.a(yVar.f8369c, yVar2.f8369c)) {
                            if (aVar.f8173d == t3.c.f10955a) {
                                byte[] bArr2 = i3.b.f8574a;
                                h3.o oVar2 = aVar2.f8177h;
                                if (oVar.f8266e != oVar2.f8266e) {
                                    break;
                                }
                                String str2 = oVar2.f8265d;
                                String str3 = oVar.f8265d;
                                if (!E2.l.a(str3, str2)) {
                                    if (!this.f8906k && (lVar = this.f8900e) != null) {
                                        List listA = lVar.a();
                                        if (!listA.isEmpty()) {
                                            Object obj = listA.get(0);
                                            E2.l.c("null cannot be cast to non-null type java.security.cert.X509Certificate", obj);
                                            if (!t3.c.c(str3, (X509Certificate) obj)) {
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                    } else {
                                        break;
                                        break;
                                    }
                                }
                                try {
                                    h3.f fVar = aVar.f8174e;
                                    E2.l.b(fVar);
                                    h3.l lVar2 = this.f8900e;
                                    E2.l.b(lVar2);
                                    List listA2 = lVar2.a();
                                    E2.l.e("hostname", str3);
                                    E2.l.e("peerCertificates", listA2);
                                    fVar.a(str3, new h3.e(fVar, listA2, str3, i4));
                                    return true;
                                } catch (SSLPeerUnverifiedException unused) {
                                    break;
                                }
                            }
                            return false;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean i(boolean z3) {
        long j4;
        byte[] bArr = i3.b.f8574a;
        long jNanoTime = System.nanoTime();
        Socket socket = this.f8898c;
        E2.l.b(socket);
        Socket socket2 = this.f8899d;
        E2.l.b(socket2);
        D d4 = this.f8903h;
        E2.l.b(d4);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        o oVar = this.f8902g;
        if (oVar != null) {
            synchronized (oVar) {
                if (oVar.f9652i) {
                    return false;
                }
                return oVar.f9660q >= oVar.f9659p || jNanoTime < oVar.f9661r;
            }
        }
        synchronized (this) {
            j4 = jNanoTime - this.f8912q;
        }
        if (j4 < 10000000000L || !z3) {
            return true;
        }
        try {
            int soTimeout = socket2.getSoTimeout();
            try {
                socket2.setSoTimeout(1);
                return !d4.b();
            } finally {
                socket2.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public final m3.d j(s sVar, m3.f fVar) {
        E2.l.e("client", sVar);
        Socket socket = this.f8899d;
        E2.l.b(socket);
        D d4 = this.f8903h;
        E2.l.b(d4);
        C c4 = this.f8904i;
        E2.l.b(c4);
        o oVar = this.f8902g;
        if (oVar != null) {
            return new o3.p(sVar, this, fVar, oVar);
        }
        int i4 = fVar.f9017g;
        socket.setSoTimeout(i4);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        d4.f11447d.a().g(i4, timeUnit);
        c4.f11444d.a().g(fVar.f9018h, timeUnit);
        return new m(sVar, this, d4, c4);
    }

    public final synchronized void k() {
        this.f8905j = true;
    }

    public final void l() throws SocketException {
        int i4;
        Socket socket = this.f8899d;
        E2.l.b(socket);
        D d4 = this.f8903h;
        E2.l.b(d4);
        C c4 = this.f8904i;
        E2.l.b(c4);
        socket.setSoTimeout(0);
        k3.e eVar = k3.e.f8684h;
        o3.g gVar = new o3.g(eVar);
        String str = this.f8897b.f8367a.f8177h.f8265d;
        E2.l.e("peerName", str);
        gVar.f9621b = socket;
        String str2 = i3.b.f8580g + ' ' + str;
        E2.l.e("<set-?>", str2);
        gVar.f9622c = str2;
        gVar.f9623d = d4;
        gVar.f9624e = c4;
        gVar.f9625f = this;
        o oVar = new o(gVar);
        this.f8902g = oVar;
        A a3 = o.f9644C;
        int i5 = 4;
        this.f8910o = (a3.f9586a & 16) != 0 ? a3.f9587b[4] : Log.LOG_LEVEL_OFF;
        x xVar = oVar.f9669z;
        synchronized (xVar) {
            try {
                if (xVar.f9717g) {
                    throw new IOException("closed");
                }
                Logger logger = x.f9713i;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(i3.b.i(">> CONNECTION " + o3.f.f9616a.d(), new Object[0]));
                }
                C c5 = xVar.f9714d;
                C0837k c0837k = o3.f.f9616a;
                c5.getClass();
                E2.l.e("byteString", c0837k);
                if (c5.f11446f) {
                    throw new IllegalStateException("closed");
                }
                c5.f11445e.V(c0837k);
                c5.b();
                xVar.f9714d.flush();
            } catch (Throwable th) {
                throw th;
            }
        }
        x xVar2 = oVar.f9669z;
        A a4 = oVar.f9662s;
        synchronized (xVar2) {
            try {
                E2.l.e("settings", a4);
                if (xVar2.f9717g) {
                    throw new IOException("closed");
                }
                xVar2.f(0, Integer.bitCount(a4.f9586a) * 6, 4, 0);
                int i6 = 0;
                while (i6 < 10) {
                    boolean z3 = true;
                    if (((1 << i6) & a4.f9586a) == 0) {
                        z3 = false;
                    }
                    if (z3) {
                        if (i6 != i5) {
                            i4 = i6 != 7 ? i6 : i5;
                        } else {
                            i4 = 3;
                        }
                        C c6 = xVar2.f9714d;
                        if (c6.f11446f) {
                            throw new IllegalStateException("closed");
                        }
                        C0834h c0834h = c6.f11445e;
                        E eU = c0834h.U(2);
                        int i7 = eU.f11452c;
                        byte[] bArr = eU.f11450a;
                        bArr[i7] = (byte) ((i4 >>> 8) & 255);
                        bArr[i7 + 1] = (byte) (i4 & 255);
                        eU.f11452c = i7 + 2;
                        c0834h.f11489e += 2;
                        c6.b();
                        xVar2.f9714d.f(a4.f9587b[i6]);
                    }
                    i6++;
                    i5 = 4;
                }
                xVar2.f9714d.flush();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        int iA = oVar.f9662s.a();
        if (iA != 65535) {
            oVar.f9669z.u(0, iA - 65535);
        }
        eVar.e().c(new k3.b(oVar.f9649f, oVar.f9645A, 0), 0L);
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("Connection{");
        y yVar = this.f8897b;
        sb.append(yVar.f8367a.f8177h.f8265d);
        sb.append(':');
        sb.append(yVar.f8367a.f8177h.f8266e);
        sb.append(", proxy=");
        sb.append(yVar.f8368b);
        sb.append(" hostAddress=");
        sb.append(yVar.f8369c);
        sb.append(" cipherSuite=");
        h3.l lVar = this.f8900e;
        if (lVar == null || (obj = lVar.f8249b) == null) {
            obj = "none";
        }
        sb.append(obj);
        sb.append(" protocol=");
        sb.append(this.f8901f);
        sb.append('}');
        return sb.toString();
    }
}
