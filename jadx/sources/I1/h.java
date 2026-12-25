package I1;

import N2.l;
import N2.o;
import Q2.AbstractC0180y;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.Flushable;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Logger;
import p013d1.r;
import u3.C;
import u3.C0829c;
import u3.D;
import u3.L;
import u3.v;
import u3.x;
import u3.z;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Closeable, Flushable {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final l f1805t = new l("[a-z0-9_-]{1,120}");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z f1806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f1807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z f1808f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final z f1809g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final z f1810h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinkedHashMap f1811i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final V2.c f1812j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f1813k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1814l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C f1815m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1816n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f1817o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1818p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1819q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1820r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final f f1821s;

    public h(long j4, X2.d dVar, v vVar, z zVar) {
        this.f1806d = zVar;
        this.f1807e = j4;
        if (j4 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f1808f = zVar.e("journal");
        this.f1809g = zVar.e("journal.tmp");
        this.f1810h = zVar.e("journal.bkp");
        this.f1811i = new LinkedHashMap(0, 0.75f, true);
        this.f1812j = AbstractC0180y.a(p018f.b.n(AbstractC0180y.b(), dVar.U(1, null)));
        this.f1821s = new f(vVar);
    }

    public static void C(String str) {
        if (f1805t.d(str)) {
            return;
        }
        throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + str + '\"').toString());
    }

    /* JADX WARN: Code duplicated, block: B:58:0x011a A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0011, B:11:0x0018, B:13:0x0020, B:15:0x0030, B:23:0x003f, B:25:0x0057, B:29:0x0074, B:31:0x0082, B:33:0x0089, B:26:0x005d, B:28:0x006d, B:37:0x00a9, B:39:0x00b0, B:42:0x00b5, B:44:0x00c6, B:47:0x00cb, B:52:0x0106, B:54:0x0111, B:58:0x011a, B:48:0x00e3, B:50:0x00f8, B:51:0x0103, B:36:0x0099, B:61:0x011f, B:62:0x0126), top: B:65:0x0001 }] */
    public static final void b(h hVar, c cVar, boolean z3) {
        synchronized (hVar) {
            d dVar = (d) cVar.f1788b;
            if (!E2.l.a(dVar.f1797g, cVar)) {
                throw new IllegalStateException("Check failed.");
            }
            if (!z3 || dVar.f1796f) {
                for (int i4 = 0; i4 < 2; i4++) {
                    hVar.f1821s.d((z) dVar.f1794d.get(i4));
                }
            } else {
                for (int i5 = 0; i5 < 2; i5++) {
                    if (((boolean[]) cVar.f1789c)[i5] && !hVar.f1821s.e((z) dVar.f1794d.get(i5))) {
                        cVar.a(false);
                        return;
                    }
                }
                for (int i6 = 0; i6 < 2; i6++) {
                    z zVar = (z) dVar.f1794d.get(i6);
                    z zVar2 = (z) dVar.f1793c.get(i6);
                    if (hVar.f1821s.e(zVar)) {
                        hVar.f1821s.l(zVar, zVar2);
                    } else {
                        f fVar = hVar.f1821s;
                        z zVar3 = (z) dVar.f1793c.get(i6);
                        if (!fVar.e(zVar3)) {
                            S1.e.a(fVar.j(zVar3));
                        }
                    }
                    long j4 = dVar.f1792b[i6];
                    Long l4 = hVar.f1821s.g(zVar2).f11503d;
                    long jLongValue = l4 != null ? l4.longValue() : 0L;
                    dVar.f1792b[i6] = jLongValue;
                    hVar.f1813k = (hVar.f1813k - j4) + jLongValue;
                }
            }
            dVar.f1797g = null;
            if (dVar.f1796f) {
                hVar.A(dVar);
                return;
            }
            hVar.f1814l++;
            C c4 = hVar.f1815m;
            E2.l.b(c4);
            if (z3 || dVar.f1795e) {
                dVar.f1795e = true;
                c4.K("CLEAN");
                c4.w(32);
                c4.K(dVar.f1791a);
                for (long j5 : dVar.f1792b) {
                    c4.w(32);
                    c4.c(j5);
                }
                c4.w(10);
            } else {
                hVar.f1811i.remove(dVar.f1791a);
                c4.K("REMOVE");
                c4.w(32);
                c4.K(dVar.f1791a);
                c4.w(10);
            }
            c4.flush();
            if (hVar.f1813k > hVar.f1807e) {
                hVar.j();
            } else if (hVar.f1814l >= 2000) {
                hVar.j();
            }
        }
    }

    public final void A(d dVar) {
        C c4;
        int i4 = dVar.f1798h;
        String str = dVar.f1791a;
        if (i4 > 0 && (c4 = this.f1815m) != null) {
            c4.K("DIRTY");
            c4.w(32);
            c4.K(str);
            c4.w(10);
            c4.flush();
        }
        if (dVar.f1798h > 0 || dVar.f1797g != null) {
            dVar.f1796f = true;
            return;
        }
        for (int i5 = 0; i5 < 2; i5++) {
            this.f1821s.d((z) dVar.f1793c.get(i5));
            long j4 = this.f1813k;
            long[] jArr = dVar.f1792b;
            this.f1813k = j4 - jArr[i5];
            jArr[i5] = 0;
        }
        this.f1814l++;
        C c5 = this.f1815m;
        if (c5 != null) {
            c5.K("REMOVE");
            c5.w(32);
            c5.K(str);
            c5.w(10);
        }
        this.f1811i.remove(str);
        if (this.f1814l >= 2000) {
            j();
        }
    }

    public final void B() {
        while (this.f1813k > this.f1807e) {
            for (d dVar : this.f1811i.values()) {
                if (!dVar.f1796f) {
                    A(dVar);
                }
            }
            return;
        }
        this.f1819q = false;
    }

    public final synchronized void G() {
        Throwable th;
        try {
            C c4 = this.f1815m;
            if (c4 != null) {
                c4.close();
            }
            C c5 = r.c(this.f1821s.j(this.f1809g));
            try {
                c5.K("libcore.io.DiskLruCache");
                c5.w(10);
                c5.K(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
                c5.w(10);
                c5.c(1);
                c5.w(10);
                c5.c(2);
                c5.w(10);
                c5.w(10);
                for (d dVar : this.f1811i.values()) {
                    if (dVar.f1797g != null) {
                        c5.K("DIRTY");
                        c5.w(32);
                        c5.K(dVar.f1791a);
                        c5.w(10);
                    } else {
                        c5.K("CLEAN");
                        c5.w(32);
                        c5.K(dVar.f1791a);
                        for (long j4 : dVar.f1792b) {
                            c5.w(32);
                            c5.c(j4);
                        }
                        c5.w(10);
                    }
                }
                try {
                    c5.close();
                    th = null;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                try {
                    c5.close();
                } catch (Throwable th4) {
                    p064q2.a.a(th3, th4);
                }
                th = th3;
            }
            if (th != null) {
                throw th;
            }
            if (this.f1821s.e(this.f1808f)) {
                this.f1821s.l(this.f1808f, this.f1810h);
                this.f1821s.l(this.f1809g, this.f1808f);
                this.f1821s.d(this.f1810h);
            } else {
                this.f1821s.l(this.f1809g, this.f1808f);
            }
            this.f1815m = k();
            this.f1814l = 0;
            this.f1816n = false;
            this.f1820r = false;
        } catch (Throwable th5) {
            throw th5;
        }
    }

    public final synchronized c c(String str) {
        try {
            if (this.f1818p) {
                throw new IllegalStateException("cache is closed");
            }
            C(str);
            i();
            d dVar = (d) this.f1811i.get(str);
            if ((dVar != null ? dVar.f1797g : null) != null) {
                return null;
            }
            if (dVar != null && dVar.f1798h != 0) {
                return null;
            }
            if (!this.f1819q && !this.f1820r) {
                C c4 = this.f1815m;
                E2.l.b(c4);
                c4.K("DIRTY");
                c4.w(32);
                c4.K(str);
                c4.w(10);
                c4.flush();
                if (this.f1816n) {
                    return null;
                }
                if (dVar == null) {
                    dVar = new d(this, str);
                    this.f1811i.put(str, dVar);
                }
                c cVar = new c(this, dVar);
                dVar.f1797g = cVar;
                return cVar;
            }
            j();
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.f1817o && !this.f1818p) {
                for (d dVar : (d[]) this.f1811i.values().toArray(new d[0])) {
                    c cVar = dVar.f1797g;
                    if (cVar != null) {
                        d dVar2 = (d) cVar.f1788b;
                        if (E2.l.a(dVar2.f1797g, cVar)) {
                            dVar2.f1796f = true;
                        }
                    }
                }
                B();
                AbstractC0180y.c(this.f1812j, null);
                C c4 = this.f1815m;
                E2.l.b(c4);
                c4.close();
                this.f1815m = null;
                this.f1818p = true;
                return;
            }
            this.f1818p = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized e f(String str) {
        e eVarA;
        if (this.f1818p) {
            throw new IllegalStateException("cache is closed");
        }
        C(str);
        i();
        d dVar = (d) this.f1811i.get(str);
        if (dVar != null && (eVarA = dVar.a()) != null) {
            boolean z3 = true;
            this.f1814l++;
            C c4 = this.f1815m;
            E2.l.b(c4);
            c4.K("READ");
            c4.w(32);
            c4.K(str);
            c4.w(10);
            if (this.f1814l < 2000) {
                z3 = false;
            }
            if (z3) {
                j();
            }
            return eVarA;
        }
        return null;
    }

    @Override // java.io.Flushable
    public final synchronized void flush() {
        if (this.f1817o) {
            if (this.f1818p) {
                throw new IllegalStateException("cache is closed");
            }
            B();
            C c4 = this.f1815m;
            E2.l.b(c4);
            c4.flush();
        }
    }

    public final synchronized void i() {
        try {
            if (this.f1817o) {
                return;
            }
            this.f1821s.d(this.f1809g);
            if (this.f1821s.e(this.f1810h)) {
                if (this.f1821s.e(this.f1808f)) {
                    this.f1821s.d(this.f1810h);
                } else {
                    this.f1821s.l(this.f1810h, this.f1808f);
                }
            }
            if (this.f1821s.e(this.f1808f)) {
                try {
                    u();
                    n();
                    this.f1817o = true;
                    return;
                } catch (IOException unused) {
                    try {
                        close();
                        android.support.v4.media.session.b.F(this.f1821s, this.f1806d);
                        this.f1818p = false;
                        G();
                        this.f1817o = true;
                    } catch (Throwable th) {
                        this.f1818p = false;
                        throw th;
                    }
                }
            }
            G();
            this.f1817o = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void j() {
        AbstractC0180y.q(this.f1812j, null, null, new g(this, null), 3);
    }

    public final C k() {
        f fVar = this.f1821s;
        fVar.getClass();
        z zVar = this.f1808f;
        E2.l.e("file", zVar);
        fVar.getClass();
        E2.l.e("file", zVar);
        fVar.f1803b.getClass();
        File fileF = zVar.f();
        Logger logger = x.f11526a;
        return r.c(new i(new C0829c(new FileOutputStream(fileF, true), new L(), 1), new b(0, this)));
    }

    public final void n() {
        Iterator it = this.f1811i.values().iterator();
        long j4 = 0;
        while (it.hasNext()) {
            d dVar = (d) it.next();
            int i4 = 0;
            if (dVar.f1797g == null) {
                while (i4 < 2) {
                    j4 += dVar.f1792b[i4];
                    i4++;
                }
            } else {
                dVar.f1797g = null;
                while (i4 < 2) {
                    z zVar = (z) dVar.f1793c.get(i4);
                    f fVar = this.f1821s;
                    fVar.d(zVar);
                    fVar.d((z) dVar.f1794d.get(i4));
                    i4++;
                }
                it.remove();
            }
        }
        this.f1813k = j4;
    }

    public final void u() throws Throwable {
        D d4 = r.d(this.f1821s.k(this.f1808f));
        try {
            String strB = d4.B(Long.MAX_VALUE);
            String strB2 = d4.B(Long.MAX_VALUE);
            String strB3 = d4.B(Long.MAX_VALUE);
            String strB4 = d4.B(Long.MAX_VALUE);
            String strB5 = d4.B(Long.MAX_VALUE);
            if (!"libcore.io.DiskLruCache".equals(strB) || !IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(strB2) || !E2.l.a(String.valueOf(1), strB3) || !E2.l.a(String.valueOf(2), strB4) || strB5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strB + ", " + strB2 + ", " + strB3 + ", " + strB4 + ", " + strB5 + ']');
            }
            int i4 = 0;
            while (true) {
                try {
                    z(d4.B(Long.MAX_VALUE));
                    i4++;
                } catch (EOFException unused) {
                    this.f1814l = i4 - this.f1811i.size();
                    if (d4.b()) {
                        this.f1815m = k();
                    } else {
                        G();
                    }
                    try {
                        d4.close();
                        th = null;
                    } catch (Throwable th) {
                        th = th;
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                d4.close();
            } catch (Throwable th3) {
                p064q2.a.a(th, th3);
            }
        }
        if (th != null) {
            throw th;
        }
    }

    public final void z(String str) throws IOException {
        String strSubstring;
        int iD0 = o.D0(str, ' ', 0, false, 6);
        if (iD0 == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i4 = iD0 + 1;
        int iD1 = o.D0(str, ' ', i4, false, 4);
        LinkedHashMap linkedHashMap = this.f1811i;
        if (iD1 == -1) {
            strSubstring = str.substring(i4);
            E2.l.d("substring(...)", strSubstring);
            if (iD0 == 6 && N2.v.s0(str, false, "REMOVE")) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i4, iD1);
            E2.l.d("substring(...)", strSubstring);
        }
        Object dVar = linkedHashMap.get(strSubstring);
        if (dVar == null) {
            dVar = new d(this, strSubstring);
            linkedHashMap.put(strSubstring, dVar);
        }
        d dVar2 = (d) dVar;
        if (iD1 == -1 || iD0 != 5 || !N2.v.s0(str, false, "CLEAN")) {
            if (iD1 == -1 && iD0 == 5 && N2.v.s0(str, false, "DIRTY")) {
                dVar2.f1797g = new c(this, dVar2);
                return;
            } else {
                if (iD1 != -1 || iD0 != 4 || !N2.v.s0(str, false, "READ")) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        String strSubstring2 = str.substring(iD1 + 1);
        E2.l.d("substring(...)", strSubstring2);
        List listS0 = o.S0(strSubstring2, new char[]{' '});
        dVar2.f1795e = true;
        dVar2.f1797g = null;
        int size = listS0.size();
        dVar2.f1799i.getClass();
        if (size != 2) {
            throw new IOException("unexpected journal line: " + listS0);
        }
        try {
            int size2 = listS0.size();
            for (int i5 = 0; i5 < size2; i5++) {
                dVar2.f1792b[i5] = Long.parseLong((String) listS0.get(i5));
            }
        } catch (NumberFormatException unused) {
            throw new IOException("unexpected journal line: " + listS0);
        }
    }
}
