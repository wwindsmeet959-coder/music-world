package m3;

import E2.l;
import E2.z;
import F.F;
import H1.n;
import androidx.media3.common.util.Log;
import h3.m;
import h3.o;
import h3.p;
import h3.q;
import h3.u;
import h3.v;
import h3.w;
import h3.x;
import h3.y;
import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import l3.h;
import l3.j;
import l3.k;
import o3.C0668a;
import p013d1.r;
import p067r2.t;
import u3.s;

/* JADX INFO: loaded from: classes.dex */
public final class a implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9006a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f9007b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public a(h3.b bVar) {
        l.e("cookieJar", bVar);
        this.f9007b = bVar;
    }

    public static int d(w wVar, int i4) {
        String strB = w.b(wVar, "Retry-After");
        if (strB == null) {
            return i4;
        }
        Pattern patternCompile = Pattern.compile("\\d+");
        l.d("compile(...)", patternCompile);
        if (!patternCompile.matcher(strB).matches()) {
            return Log.LOG_LEVEL_OFF;
        }
        Integer numValueOf = Integer.valueOf(strB);
        l.d("valueOf(header)", numValueOf);
        return numValueOf.intValue();
    }

    @Override // h3.p
    public final w a(f fVar) {
        n nVar;
        w wVarB;
        SSLSocketFactory sSLSocketFactory;
        t3.c cVar;
        h3.f fVar2;
        switch (this.f9006a) {
            case 0:
                u uVar = fVar.f9015e;
                D0.p pVarB = uVar.b();
                long j4 = -1;
                F0.f fVar3 = uVar.f8333d;
                if (fVar3 != null) {
                    q qVar = (q) fVar3.f1004d;
                    if (qVar != null) {
                        pVarB.n("Content-Type", qVar.f8273a);
                    }
                    long j5 = fVar3.f1002b;
                    if (j5 != -1) {
                        pVarB.n("Content-Length", String.valueOf(j5));
                        ((z) pVarB.f690g).p("Transfer-Encoding");
                    } else {
                        pVarB.n("Transfer-Encoding", "chunked");
                        ((z) pVarB.f690g).p("Content-Length");
                    }
                }
                m mVar = uVar.f8332c;
                String strA = mVar.a("Host");
                boolean z3 = false;
                o oVar = uVar.f8330a;
                if (strA == null) {
                    pVarB.n("Host", i3.b.w(oVar, false));
                }
                if (mVar.a("Connection") == null) {
                    pVarB.n("Connection", "Keep-Alive");
                }
                if (mVar.a("Accept-Encoding") == null && mVar.a("Range") == null) {
                    pVarB.n("Accept-Encoding", "gzip");
                    z3 = true;
                }
                h3.b bVar = (h3.b) this.f9007b;
                bVar.getClass();
                l.e("url", oVar);
                if (mVar.a("User-Agent") == null) {
                    pVarB.n("User-Agent", "okhttp/4.12.0");
                }
                w wVarB2 = fVar.b(pVarB.h());
                m mVar2 = wVarB2.f8354i;
                e.b(bVar, oVar, mVar2);
                v vVarF = wVarB2.f();
                vVarF.f8336a = uVar;
                if (z3 && "gzip".equalsIgnoreCase(w.b(wVarB2, "Content-Encoding")) && e.a(wVarB2) && (nVar = wVarB2.f8355j) != null) {
                    s sVar = new s(nVar.i());
                    z zVarH = mVar2.h();
                    zVarH.p("Content-Encoding");
                    zVarH.p("Content-Length");
                    vVarF.f8341f = zVarH.e().h();
                    vVarF.f8342g = new x(w.b(wVarB2, "Content-Type"), j4, r.d(sVar), 1);
                }
                return vVarF.a();
            default:
                u uVar2 = fVar.f9015e;
                h hVar = fVar.f9011a;
                List listR = t.f10570d;
                w wVar = null;
                int i4 = 0;
                u uVarB = uVar2;
                while (true) {
                    boolean z4 = true;
                    while (true) {
                        hVar.getClass();
                        l.e("request", uVarB);
                        if (hVar.f8889l != null) {
                            throw new IllegalStateException("Check failed.");
                        }
                        synchronized (hVar) {
                            try {
                                if (hVar.f8891n) {
                                    throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
                                }
                                if (hVar.f8890m) {
                                    throw new IllegalStateException("Check failed.");
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (z4) {
                            k kVar = hVar.f8883f;
                            o oVar2 = uVarB.f8330a;
                            boolean z5 = oVar2.f8270i;
                            h3.s sVar2 = hVar.f8881d;
                            if (z5) {
                                SSLSocketFactory sSLSocketFactory2 = sVar2.f8313r;
                                if (sSLSocketFactory2 == null) {
                                    throw new IllegalStateException("CLEARTEXT-only client");
                                }
                                t3.c cVar2 = sVar2.f8317v;
                                fVar2 = sVar2.f8318w;
                                sSLSocketFactory = sSLSocketFactory2;
                                cVar = cVar2;
                            } else {
                                sSLSocketFactory = null;
                                cVar = null;
                                fVar2 = null;
                            }
                            hVar.f8887j = new l3.d(kVar, new h3.a(oVar2.f8265d, oVar2.f8266e, sVar2.f8309n, sVar2.f8312q, sSLSocketFactory, cVar, fVar2, sVar2.f8311p, sVar2.f8316u, sVar2.f8315t, sVar2.f8310o), hVar);
                        }
                        try {
                            if (hVar.f8893p) {
                                throw new IOException("Canceled");
                            }
                            try {
                                wVarB = fVar.b(uVarB);
                            } catch (IOException e4) {
                                if (!c(e4, hVar, uVarB, !(e4 instanceof C0668a))) {
                                    Iterator it = listR.iterator();
                                    while (it.hasNext()) {
                                        p064q2.a.a(e4, (Exception) it.next());
                                    }
                                    throw e4;
                                }
                                listR = p067r2.l.R(listR, e4);
                                hVar.f(true);
                                z4 = false;
                            } catch (l3.l e5) {
                                List list = listR;
                                if (!c(e5.f8918e, hVar, uVarB, false)) {
                                    IOException iOException = e5.f8917d;
                                    l.e("<this>", iOException);
                                    Iterator it2 = list.iterator();
                                    while (it2.hasNext()) {
                                        p064q2.a.a(iOException, (Exception) it2.next());
                                    }
                                    throw iOException;
                                }
                                listR = p067r2.l.R(list, e5.f8917d);
                                hVar.f(true);
                                z4 = false;
                            }
                        } catch (Throwable th2) {
                            hVar.f(true);
                            throw th2;
                        }
                        break;
                    }
                    if (wVar != null) {
                        v vVarF2 = wVarB.f();
                        v vVarF3 = wVar.f();
                        vVarF3.f8342g = null;
                        w wVarA = vVarF3.a();
                        if (wVarA.f8355j != null) {
                            throw new IllegalArgumentException("priorResponse.body != null");
                        }
                        vVarF2.f8345j = wVarA;
                        wVarB = vVarF2.a();
                    }
                    wVar = wVarB;
                    uVarB = b(wVar, hVar.f8889l);
                    if (uVarB == null) {
                        hVar.f(false);
                        return wVar;
                    }
                    n nVar2 = wVar.f8355j;
                    if (nVar2 != null) {
                        i3.b.d(nVar2);
                    }
                    i4++;
                    if (i4 > 20) {
                        throw new ProtocolException("Too many follow-up requests: " + i4);
                    }
                    hVar.f(true);
                    listR = listR;
                }
                break;
        }
    }

    public u b(w wVar, F f4) throws ProtocolException, EOFException {
        String strB;
        h3.n nVar;
        j jVar;
        y yVar = (f4 == null || (jVar = (j) f4.f900e) == null) ? null : jVar.f8897b;
        int i4 = wVar.f8352g;
        String str = wVar.f8349d.f8331b;
        if (i4 != 307 && i4 != 308) {
            if (i4 == 401) {
                ((h3.s) this.f9007b).f8305j.getClass();
                return null;
            }
            if (i4 == 421) {
                if (f4 == null || l.a(((l3.d) f4.f898c).f8868b.f8177h.f8265d, ((j) f4.f900e).f8897b.f8367a.f8177h.f8265d)) {
                    return null;
                }
                j jVar2 = (j) f4.f900e;
                synchronized (jVar2) {
                    jVar2.f8906k = true;
                }
                return wVar.f8349d;
            }
            if (i4 == 503) {
                w wVar2 = wVar.f8358m;
                if ((wVar2 == null || wVar2.f8352g != 503) && d(wVar, Log.LOG_LEVEL_OFF) == 0) {
                    return wVar.f8349d;
                }
                return null;
            }
            if (i4 == 407) {
                l.b(yVar);
                if (yVar.f8368b.type() != Proxy.Type.HTTP) {
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                ((h3.s) this.f9007b).f8311p.getClass();
                return null;
            }
            if (i4 == 408) {
                if (!((h3.s) this.f9007b).f8304i) {
                    return null;
                }
                w wVar3 = wVar.f8358m;
                if ((wVar3 == null || wVar3.f8352g != 408) && d(wVar, 0) <= 0) {
                    return wVar.f8349d;
                }
                return null;
            }
            switch (i4) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    return null;
            }
        }
        h3.s sVar = (h3.s) this.f9007b;
        if (!sVar.f8306k || (strB = w.b(wVar, "Location")) == null) {
            return null;
        }
        u uVar = wVar.f8349d;
        o oVar = uVar.f8330a;
        oVar.getClass();
        try {
            nVar = new h3.n();
            nVar.c(oVar, strB);
        } catch (IllegalArgumentException unused) {
            nVar = null;
        }
        o oVarA = nVar != null ? nVar.a() : null;
        if (oVarA == null) {
            return null;
        }
        if (!l.a(oVarA.f8262a, uVar.f8330a.f8262a) && !sVar.f8307l) {
            return null;
        }
        D0.p pVarB = uVar.b();
        if (p067r2.x.p(str)) {
            boolean zEquals = str.equals("PROPFIND");
            int i5 = wVar.f8352g;
            boolean z3 = zEquals || i5 == 308 || i5 == 307;
            if (str.equals("PROPFIND") || i5 == 308 || i5 == 307) {
                pVarB.p(str, z3 ? uVar.f8333d : null);
            } else {
                pVarB.p("GET", null);
            }
            if (!z3) {
                ((z) pVarB.f690g).p("Transfer-Encoding");
                ((z) pVarB.f690g).p("Content-Length");
                ((z) pVarB.f690g).p("Content-Type");
            }
        }
        if (!i3.b.a(uVar.f8330a, oVarA)) {
            ((z) pVarB.f690g).p("Authorization");
        }
        pVarB.f688e = oVarA;
        return pVarB.h();
    }

    public boolean c(IOException iOException, h hVar, u uVar, boolean z3) {
        l3.m mVar;
        boolean zI;
        j jVar;
        if (!((h3.s) this.f9007b).f8304i) {
            return false;
        }
        if ((z3 && (iOException instanceof FileNotFoundException)) || (iOException instanceof ProtocolException) || (!(iOException instanceof InterruptedIOException) ? !(((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) : (iOException instanceof SocketTimeoutException) && !z3)) {
            return false;
        }
        l3.d dVar = hVar.f8887j;
        l.b(dVar);
        int i4 = dVar.f8872f;
        if (i4 == 0 && dVar.f8873g == 0 && dVar.f8874h == 0) {
            zI = false;
        } else if (dVar.f8875i != null) {
            zI = true;
        } else {
            y yVar = null;
            if (i4 <= 1 && dVar.f8873g <= 1 && dVar.f8874h <= 0 && (jVar = dVar.f8869c.f8888k) != null) {
                synchronized (jVar) {
                    if (jVar.f8907l == 0 && i3.b.a(jVar.f8897b.f8367a.f8177h, dVar.f8868b.f8177h)) {
                        yVar = jVar.f8897b;
                    }
                }
            }
            if (yVar != null) {
                dVar.f8875i = yVar;
            } else {
                N1.h hVar2 = dVar.f8870d;
                if ((hVar2 == null || !hVar2.i()) && (mVar = dVar.f8871e) != null) {
                    zI = mVar.i();
                }
            }
            zI = true;
        }
        return zI;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public a(h3.s sVar) {
        l.e("client", sVar);
        this.f9007b = sVar;
    }
}
