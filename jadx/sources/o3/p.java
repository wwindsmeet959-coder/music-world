package o3;

import C.C0028l;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import u3.C0837k;
import u3.H;
import u3.J;

/* JADX INFO: loaded from: classes.dex */
public final class p implements m3.d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final List f9670g = i3.b.l("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final List f9671h = i3.b.l("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l3.j f9672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m3.f f9673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f9674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile w f9675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h3.t f9676e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f9677f;

    public p(h3.s sVar, l3.j jVar, m3.f fVar, o oVar) {
        E2.l.e("client", sVar);
        E2.l.e("connection", jVar);
        E2.l.e("http2Connection", oVar);
        this.f9672a = jVar;
        this.f9673b = fVar;
        this.f9674c = oVar;
        h3.t tVar = h3.t.H2_PRIOR_KNOWLEDGE;
        this.f9676e = sVar.f8316u.contains(tVar) ? tVar : h3.t.HTTP_2;
    }

    @Override // m3.d
    public final long a(h3.w wVar) {
        if (m3.e.a(wVar)) {
            return i3.b.k(wVar);
        }
        return 0L;
    }

    @Override // m3.d
    public final void b() {
        w wVar = this.f9675d;
        E2.l.b(wVar);
        wVar.f().close();
    }

    @Override // m3.d
    public final void c() {
        this.f9674c.flush();
    }

    @Override // m3.d
    public final void cancel() {
        this.f9677f = true;
        w wVar = this.f9675d;
        if (wVar != null) {
            wVar.e(9);
        }
    }

    @Override // m3.d
    public final J d(h3.w wVar) {
        w wVar2 = this.f9675d;
        E2.l.b(wVar2);
        return wVar2.f9707i;
    }

    @Override // m3.d
    public final void e(h3.u uVar) throws IOException {
        int i4;
        w wVar;
        E2.l.e("request", uVar);
        if (this.f9675d != null) {
            return;
        }
        boolean z3 = true;
        boolean z4 = uVar.f8333d != null;
        h3.m mVar = uVar.f8332c;
        ArrayList arrayList = new ArrayList(mVar.size() + 4);
        arrayList.add(new C0669b(C0669b.f9591f, uVar.f8331b));
        C0837k c0837k = C0669b.f9592g;
        h3.o oVar = uVar.f8330a;
        E2.l.e("url", oVar);
        String strB = oVar.b();
        String strD = oVar.d();
        if (strD != null) {
            strB = strB + '?' + strD;
        }
        arrayList.add(new C0669b(c0837k, strB));
        String strA = uVar.f8332c.a("Host");
        if (strA != null) {
            arrayList.add(new C0669b(C0669b.f9594i, strA));
        }
        arrayList.add(new C0669b(C0669b.f9593h, oVar.f8262a));
        int size = mVar.size();
        for (int i5 = 0; i5 < size; i5++) {
            String strG = mVar.g(i5);
            Locale locale = Locale.US;
            E2.l.d("US", locale);
            String lowerCase = strG.toLowerCase(locale);
            E2.l.d("this as java.lang.String).toLowerCase(locale)", lowerCase);
            if (!f9670g.contains(lowerCase) || (lowerCase.equals("te") && E2.l.a(mVar.i(i5), "trailers"))) {
                arrayList.add(new C0669b(lowerCase, mVar.i(i5)));
            }
        }
        o oVar2 = this.f9674c;
        oVar2.getClass();
        boolean z5 = !z4;
        synchronized (oVar2.f9669z) {
            synchronized (oVar2) {
                try {
                    if (oVar2.f9651h > 1073741823) {
                        oVar2.i(8);
                    }
                    if (oVar2.f9652i) {
                        throw new C0668a();
                    }
                    i4 = oVar2.f9651h;
                    oVar2.f9651h = i4 + 2;
                    wVar = new w(i4, oVar2, z5, false, null);
                    if (z4 && oVar2.f9666w < oVar2.f9667x && wVar.f9703e < wVar.f9704f) {
                        z3 = false;
                    }
                    if (wVar.h()) {
                        oVar2.f9648e.put(Integer.valueOf(i4), wVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            oVar2.f9669z.j(z5, i4, arrayList);
        }
        if (z3) {
            oVar2.f9669z.flush();
        }
        this.f9675d = wVar;
        if (this.f9677f) {
            w wVar2 = this.f9675d;
            E2.l.b(wVar2);
            wVar2.e(9);
            throw new IOException("Canceled");
        }
        w wVar3 = this.f9675d;
        E2.l.b(wVar3);
        v vVar = wVar3.f9709k;
        long j4 = this.f9673b.f9017g;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        vVar.g(j4, timeUnit);
        w wVar4 = this.f9675d;
        E2.l.b(wVar4);
        wVar4.f9710l.g(this.f9673b.f9018h, timeUnit);
    }

    @Override // m3.d
    public final H f(h3.u uVar, long j4) {
        E2.l.e("request", uVar);
        w wVar = this.f9675d;
        E2.l.b(wVar);
        return wVar.f();
    }

    @Override // m3.d
    public final h3.v g(boolean z3) throws IOException {
        h3.m mVar;
        w wVar = this.f9675d;
        if (wVar == null) {
            throw new IOException("stream wasn't created");
        }
        synchronized (wVar) {
            wVar.f9709k.h();
            while (wVar.f9705g.isEmpty() && wVar.f9711m == 0) {
                try {
                    wVar.k();
                } catch (Throwable th) {
                    wVar.f9709k.k();
                    throw th;
                }
            }
            wVar.f9709k.k();
            if (wVar.f9705g.isEmpty()) {
                IOException iOException = wVar.f9712n;
                if (iOException != null) {
                    throw iOException;
                }
                int i4 = wVar.f9711m;
                B.j.r(i4);
                throw new B(i4);
            }
            Object objRemoveFirst = wVar.f9705g.removeFirst();
            E2.l.d("headersQueue.removeFirst()", objRemoveFirst);
            mVar = (h3.m) objRemoveFirst;
        }
        h3.t tVar = this.f9676e;
        E2.l.e("protocol", tVar);
        ArrayList arrayList = new ArrayList(20);
        int size = mVar.size();
        C0028l c0028lM = null;
        for (int i5 = 0; i5 < size; i5++) {
            String strG = mVar.g(i5);
            String strI = mVar.i(i5);
            if (E2.l.a(strG, ":status")) {
                c0028lM = p018f.b.m("HTTP/1.1 " + strI);
            } else if (!f9671h.contains(strG)) {
                E2.l.e("name", strG);
                E2.l.e("value", strI);
                arrayList.add(strG);
                arrayList.add(N2.o.b1(strI).toString());
            }
        }
        if (c0028lM == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        h3.v vVar = new h3.v();
        vVar.f8337b = tVar;
        vVar.f8338c = c0028lM.f507e;
        vVar.f8339d = (String) c0028lM.f509g;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        E2.z zVar = new E2.z(2, false);
        ArrayList arrayList2 = zVar.f883d;
        E2.l.e("<this>", arrayList2);
        E2.l.e("elements", strArr);
        arrayList2.addAll(p067r2.k.u(strArr));
        vVar.f8341f = zVar;
        if (z3 && vVar.f8338c == 100) {
            return null;
        }
        return vVar;
    }

    @Override // m3.d
    public final l3.j h() {
        return this.f9672a;
    }
}
