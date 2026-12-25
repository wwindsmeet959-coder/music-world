package J1;

import H1.p;
import N2.o;
import N2.v;
import Q2.C0164h;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Looper;
import android.os.NetworkOnMainThreadException;
import android.webkit.MimeTypeMap;
import h3.q;
import h3.s;
import h3.u;
import h3.w;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p013d1.S;
import p013d1.r;
import p028h1.C0603m;
import p064q2.n;
import u3.C0837k;
import u3.D;
import u3.InterfaceC0836j;
import u3.z;

/* JADX INFO: loaded from: classes.dex */
public final class l implements g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final h3.c f2318f = new h3.c(true, true, -1, -1, false, false, false, -1, -1, false, false, false, null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final h3.c f2319g = new h3.c(true, false, -1, -1, false, false, false, -1, -1, true, false, false, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P1.m f2321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f2322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f2323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2324e;

    public l(String str, P1.m mVar, n nVar, n nVar2, boolean z3) {
        this.f2320a = str;
        this.f2321b = mVar;
        this.f2322c = nVar;
        this.f2323d = nVar2;
        this.f2324e = z3;
    }

    public static String d(String str, q qVar) {
        String strB;
        String str2 = qVar != null ? qVar.f8273a : null;
        if ((str2 == null || v.s0(str2, false, "text/plain")) && (strB = S1.e.b(MimeTypeMap.getSingleton(), str)) != null) {
            return strB;
        }
        if (str2 != null) {
            return o.Y0(str2, ';');
        }
        return null;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:22:0x005d */
    /* JADX WARN: Code duplicated, block: B:103:0x0205 A[Catch: Exception -> 0x0202, TryCatch #4 {Exception -> 0x0202, blocks: (B:93:0x01d6, B:95:0x01dc, B:99:0x01fe, B:103:0x0205, B:104:0x020a), top: B:118:0x01d6 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x009a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:95:0x01dc A[Catch: Exception -> 0x0202, TryCatch #4 {Exception -> 0x0202, blocks: (B:93:0x01d6, B:95:0x01dc, B:99:0x01fe, B:103:0x0205, B:104:0x020a), top: B:118:0x01d6 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:98:0x01fd  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v11, types: [I1.j] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [J1.l] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r17v0, types: [J1.l] */
    /* JADX WARN: Type inference failed for: r2v10, types: [J1.l, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.lang.Object, q2.f] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object, q2.f] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object, q2.f] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v10, types: [I1.j] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v16 */
    @Override // J1.g
    public final Object a(p079u2.d dVar) throws Exception {
        k kVar;
        ?? r10;
        I1.j jVar;
        O1.d dVarA;
        ?? r11;
        O1.d dVar2;
        O1.b bVar;
        I1.k kVar2;
        ?? r4;
        w wVar;
        ?? r5;
        w wVar2;
        H1.n nVar;
        if (dVar instanceof k) {
            kVar = (k) dVar;
            int i4 = kVar.f2317i;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                kVar.f2317i = i4 - Integer.MIN_VALUE;
            } else {
                kVar = new k(this, (w2.c) dVar);
            }
        } else {
            kVar = new k(this, (w2.c) dVar);
        }
        Object objB = kVar.f2315g;
        p083v2.a aVar = p083v2.a.f12117d;
        ?? r6 = kVar.f2317i;
        H1.f fVar = H1.f.f1467g;
        H1.f fVar2 = H1.f.f1466f;
        try {
            if (r6 == 0) {
                p064q2.a.e(objB);
                P1.m mVar = this.f2321b;
                boolean z3 = mVar.f2872n.f2785d;
                String str = this.f2320a;
                if (!z3 || (kVar2 = (I1.k) this.f2323d.getValue()) == null) {
                    jVar = null;
                } else {
                    String str2 = mVar.f2867i;
                    if (str2 == null) {
                        str2 = str;
                    }
                    C0837k c0837k = C0837k.f11490g;
                    I1.e eVarF = kVar2.f1826b.f(p078u1.c.g(str2).b("SHA-256").d());
                    if (eVarF != null) {
                        jVar = new I1.j(eVarF);
                    } else {
                        jVar = null;
                    }
                }
                if (jVar != null) {
                    u3.o oVarC = c();
                    I1.e eVar = jVar.f1824d;
                    if (eVar.f1801e) {
                        throw new IllegalStateException("snapshot is closed");
                    }
                    Long l4 = oVarC.g((z) eVar.f1800d.f1793c.get(0)).f11503d;
                    if (l4 != null && l4.longValue() == 0) {
                        return new m(g(jVar), d(str, null), fVar2);
                    }
                    if (!this.f2324e) {
                        H1.m mVarG = g(jVar);
                        O1.b bVarF = f(jVar);
                        return new m(mVarG, d(str, bVarF != null ? (q) bVarF.f2717b.getValue() : null), fVar2);
                    }
                    dVarA = new O1.c(e(), f(jVar)).a();
                    if (dVarA.f2733a == null && (bVar = dVarA.f2734b) != null) {
                        return new m(g(jVar), d(str, (q) bVar.f2717b.getValue()), fVar2);
                    }
                } else {
                    dVarA = new O1.c(e(), null).a();
                }
                u uVar = dVarA.f2733a;
                E2.l.b(uVar);
                kVar.f2312d = this;
                kVar.f2313e = jVar;
                kVar.f2314f = dVarA;
                kVar.f2317i = 1;
                Object objB2 = b(uVar, kVar);
                if (objB2 == aVar) {
                    return aVar;
                }
                r11 = this;
                dVar2 = dVarA;
                objB = objB2;
                r4 = jVar;
            } else {
                if (r6 != 1) {
                    if (r6 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    wVar = (w) kVar.f2314f;
                    I1.j jVar2 = kVar.f2313e;
                    l lVar = kVar.f2312d;
                    try {
                        p064q2.a.e(objB);
                        r5 = lVar;
                        wVar2 = (w) objB;
                        try {
                            Bitmap.Config config = S1.e.f3160a;
                            nVar = wVar2.f8355j;
                            if (nVar != null) {
                                throw new IllegalStateException("response body == null");
                            }
                            r5.getClass();
                            InterfaceC0836j interfaceC0836jI = nVar.i();
                            Context context = r5.f2321b.f2859a;
                            p pVar = new p(interfaceC0836jI, null);
                            String strD = d(r5.f2320a, nVar.c());
                            if (wVar2.f8356k != null) {
                                fVar = fVar2;
                            }
                            return new m(pVar, strD, fVar);
                        } catch (Exception e4) {
                            e = e4;
                            wVar = wVar2;
                            S1.e.a(wVar);
                            throw e;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        S1.e.a(wVar);
                        throw e;
                    }
                }
                O1.d dVar3 = (O1.d) kVar.f2314f;
                r10 = kVar.f2313e;
                l lVar2 = kVar.f2312d;
                try {
                    p064q2.a.e(objB);
                    dVar2 = dVar3;
                    r4 = r10;
                    r11 = lVar2;
                } catch (Exception e6) {
                    e = e6;
                    if (r10 != 0) {
                        S1.e.a(r10);
                    }
                    throw e;
                }
            }
            w wVar3 = (w) objB;
            Bitmap.Config config2 = S1.e.f3160a;
            H1.n nVar2 = wVar3.f8355j;
            if (nVar2 == null) {
                throw new IllegalStateException("response body == null");
            }
            try {
                I1.j jVarH = r11.h(r4, dVar2.f2733a, wVar3, dVar2.f2734b);
                String str3 = r11.f2320a;
                if (jVarH != null) {
                    H1.m mVarG2 = r11.g(jVarH);
                    O1.b bVarF2 = r11.f(jVarH);
                    return new m(mVarG2, d(str3, bVarF2 != null ? (q) bVarF2.f2717b.getValue() : null), fVar);
                }
                if (nVar2.i().l(1L)) {
                    InterfaceC0836j interfaceC0836jI2 = nVar2.i();
                    Context context2 = r11.f2321b.f2859a;
                    p pVar2 = new p(interfaceC0836jI2, null);
                    String strD2 = d(str3, nVar2.c());
                    if (wVar3.f8356k == null) {
                        fVar = fVar2;
                    }
                    return new m(pVar2, strD2, fVar);
                }
                S1.e.a(wVar3);
                u uVarE = r11.e();
                kVar.f2312d = r11;
                kVar.f2313e = jVarH;
                kVar.f2314f = wVar3;
                kVar.f2317i = 2;
                objB = r11.b(uVarE, kVar);
                if (objB == aVar) {
                    return aVar;
                }
                r5 = r11;
                wVar = wVar3;
                wVar2 = (w) objB;
                Bitmap.Config config3 = S1.e.f3160a;
                nVar = wVar2.f8355j;
                if (nVar != null) {
                    throw new IllegalStateException("response body == null");
                }
                r5.getClass();
                InterfaceC0836j interfaceC0836jI3 = nVar.i();
                Context context3 = r5.f2321b.f2859a;
                p pVar3 = new p(interfaceC0836jI3, null);
                String strD3 = d(r5.f2320a, nVar.c());
                if (wVar2.f8356k != null) {
                    fVar = fVar2;
                }
                return new m(pVar3, strD3, fVar);
            } catch (Exception e7) {
                e = e7;
                wVar = wVar3;
                S1.e.a(wVar);
                throw e;
            }
        } catch (Exception e8) {
            e = e8;
            r10 = r6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(u uVar, w2.c cVar) {
        j jVar;
        l3.e eVar;
        w wVarE;
        if (cVar instanceof j) {
            jVar = (j) cVar;
            int i4 = jVar.f2311f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                jVar.f2311f = i4 - Integer.MIN_VALUE;
            } else {
                jVar = new j(this, cVar);
            }
        } else {
            jVar = new j(this, cVar);
        }
        Object objQ = jVar.f2309d;
        p083v2.a aVar = p083v2.a.f12117d;
        int i5 = jVar.f2311f;
        if (i5 == 0) {
            p064q2.a.e(objQ);
            Bitmap.Config config = S1.e.f3160a;
            if (!E2.l.a(Looper.myLooper(), Looper.getMainLooper())) {
                l3.h hVarA = ((s) ((h3.d) this.f2322c.getValue())).a(uVar);
                jVar.f2311f = 1;
                C0164h c0164h = new C0164h(1, S.m(jVar));
                c0164h.r();
                S1.f fVar = new S1.f(hVarA, c0164h);
                if (!hVarA.f8885h.compareAndSet(false, true)) {
                    throw new IllegalStateException("Already Executed");
                }
                p3.n nVar = p3.n.f10053a;
                hVarA.f8886i = p3.n.f10053a.g();
                C0603m c0603m = hVarA.f8881d.f8299d;
                l3.e eVar2 = new l3.e(hVarA, fVar);
                c0603m.getClass();
                synchronized (c0603m) {
                    ((ArrayDeque) c0603m.f8134e).add(eVar2);
                    String str = hVarA.f8882e.f8330a.f8265d;
                    Iterator it = ((ArrayDeque) c0603m.f8135f).iterator();
                    do {
                        if (!it.hasNext()) {
                            Iterator it2 = ((ArrayDeque) c0603m.f8134e).iterator();
                            do {
                                if (!it2.hasNext()) {
                                    eVar = null;
                                    break;
                                }
                                eVar = (l3.e) it2.next();
                            } while (!E2.l.a(eVar.f8878f.f8882e.f8330a.f8265d, str));
                        } else {
                            eVar = (l3.e) it.next();
                        }
                    } while (!E2.l.a(eVar.f8878f.f8882e.f8330a.f8265d, str));
                    if (eVar != null) {
                        eVar2.f8877e = eVar.f8877e;
                    }
                }
                c0603m.j();
                c0164h.t(fVar);
                objQ = c0164h.q();
                if (objQ == aVar) {
                    return aVar;
                }
            } else {
                if (this.f2321b.f2873o.f2785d) {
                    throw new NetworkOnMainThreadException();
                }
                wVarE = ((s) ((h3.d) this.f2322c.getValue())).a(uVar).e();
            }
            if (!wVarE.c() || wVarE.f8352g == 304) {
                return wVarE;
            }
            H1.n nVar2 = wVarE.f8355j;
            if (nVar2 != null) {
                S1.e.a(nVar2);
            }
            throw new B1.c("HTTP " + wVarE.f8352g + ": " + wVarE.f8351f);
        }
        if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p064q2.a.e(objQ);
        wVarE = (w) objQ;
        if (wVarE.c()) {
        }
        return wVarE;
    }

    public final u3.o c() {
        Object value = this.f2323d.getValue();
        E2.l.b(value);
        return ((I1.k) value).f1825a;
    }

    public final u e() {
        D0.p pVar = new D0.p();
        pVar.q(this.f2320a);
        P1.m mVar = this.f2321b;
        h3.m mVar2 = mVar.f2868j;
        E2.l.e("headers", mVar2);
        pVar.f690g = mVar2.h();
        for (Map.Entry entry : mVar.f2869k.f2885a.entrySet()) {
            Object key = entry.getKey();
            E2.l.c("null cannot be cast to non-null type java.lang.Class<kotlin.Any>", key);
            Class cls = (Class) key;
            Object value = entry.getValue();
            if (value == null) {
                ((LinkedHashMap) pVar.f687d).remove(cls);
            } else {
                if (((LinkedHashMap) pVar.f687d).isEmpty()) {
                    pVar.f687d = new LinkedHashMap();
                }
                LinkedHashMap linkedHashMap = (LinkedHashMap) pVar.f687d;
                Object objCast = cls.cast(value);
                E2.l.b(objCast);
                linkedHashMap.put(cls, objCast);
            }
        }
        P1.b bVar = mVar.f2872n;
        boolean z3 = bVar.f2785d;
        boolean z4 = mVar.f2873o.f2785d;
        if (!z4 && z3) {
            pVar.i(h3.c.f8184o);
        } else if (!z4 || z3) {
            if (!z4 && !z3) {
                pVar.i(f2319g);
            }
        } else if (bVar.f2786e) {
            pVar.i(h3.c.f8183n);
        } else {
            pVar.i(f2318f);
        }
        return pVar.h();
    }

    public final O1.b f(I1.j jVar) throws Throwable {
        Throwable th;
        O1.b bVar;
        try {
            u3.o oVarC = c();
            I1.e eVar = jVar.f1824d;
            if (eVar.f1801e) {
                throw new IllegalStateException("snapshot is closed");
            }
            D d4 = r.d(oVarC.k((z) eVar.f1800d.f1793c.get(0)));
            try {
                bVar = new O1.b(d4);
                try {
                    d4.close();
                    th = null;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                try {
                    d4.close();
                } catch (Throwable th4) {
                    p064q2.a.a(th3, th4);
                }
                th = th3;
                bVar = null;
            }
            if (th == null) {
                return bVar;
            }
            throw th;
        } catch (IOException unused) {
            return null;
        }
    }

    public final H1.m g(I1.j jVar) {
        I1.e eVar = jVar.f1824d;
        if (eVar.f1801e) {
            throw new IllegalStateException("snapshot is closed");
        }
        z zVar = (z) eVar.f1800d.f1793c.get(1);
        u3.o oVarC = c();
        String str = this.f2321b.f2867i;
        if (str == null) {
            str = this.f2320a;
        }
        return new H1.m(zVar, oVarC, str, jVar);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0086  */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        if (E2.l.a(r6.f8354i.a("Vary"), "*") == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final I1.j h(I1.j r4, h3.u r5, h3.w r6, O1.b r7) {
        /*
            r3 = this;
            r0 = 5
            P1.m r1 = r3.f2321b
            P1.b r1 = r1.f2872n
            boolean r1 = r1.f2786e
            r2 = 0
            if (r1 == 0) goto L15e
            boolean r1 = r3.f2324e
            if (r1 == 0) goto L38
            h3.c r5 = r5.a()
            boolean r5 = r5.f8186b
            if (r5 != 0) goto L15e
            h3.c r5 = r6.f8362q
            if (r5 != 0) goto L24
            h3.c r5 = h3.c.f8183n
            h3.m r5 = r6.f8354i
            h3.c r5 = p013d1.AbstractC0551d.m(r5)
            r6.f8362q = r5
        L24:
            boolean r5 = r5.f8186b
            if (r5 != 0) goto L15e
            java.lang.String r5 = "Vary"
            h3.m r1 = r6.f8354i
            java.lang.String r5 = r1.a(r5)
            java.lang.String r1 = "*"
            boolean r5 = E2.l.a(r5, r1)
            if (r5 != 0) goto L15e
        L38:
            if (r4 == 0) goto L56
            I1.e r4 = r4.f1824d
            I1.h r5 = r4.f1802f
            monitor-enter(r5)
            r4.close()     // Catch: java.lang.Throwable -> L53
            I1.d r4 = r4.f1800d     // Catch: java.lang.Throwable -> L53
            java.lang.String r4 = r4.f1791a     // Catch: java.lang.Throwable -> L53
            I1.c r4 = r5.c(r4)     // Catch: java.lang.Throwable -> L53
            monitor-exit(r5)
            if (r4 == 0) goto L86
            A.G r5 = new A.G
            r5.<init>(r0, r4)
            goto L87
        L53:
            r4 = move-exception
            monitor-exit(r5)
            throw r4
        L56:
            q2.n r4 = r3.f2323d
            java.lang.Object r4 = r4.getValue()
            I1.k r4 = (I1.k) r4
            if (r4 == 0) goto L86
            P1.m r5 = r3.f2321b
            java.lang.String r5 = r5.f2867i
            if (r5 != 0) goto L68
            java.lang.String r5 = r3.f2320a
        L68:
            I1.h r4 = r4.f1826b
            u3.k r1 = u3.C0837k.f11490g
            u3.k r5 = p078u1.c.g(r5)
            java.lang.String r1 = "SHA-256"
            u3.k r5 = r5.b(r1)
            java.lang.String r5 = r5.d()
            I1.c r4 = r4.c(r5)
            if (r4 == 0) goto L86
            A.G r5 = new A.G
            r5.<init>(r0, r4)
            goto L87
        L86:
            r5 = r2
        L87:
            if (r5 != 0) goto L8a
            return r2
        L8a:
            r4 = 0
            int r0 = r6.f8352g     // Catch: java.lang.Throwable -> Ldc java.lang.Exception -> Ldf
            r1 = 304(0x130, float:4.26E-43)
            if (r0 != r1) goto Le2
            if (r7 == 0) goto Le2
            h3.v r0 = r6.f()     // Catch: java.lang.Throwable -> Ldc java.lang.Exception -> Ldf
            h3.m r7 = r7.f2721f     // Catch: java.lang.Throwable -> Ldc java.lang.Exception -> Ldf
            h3.m r1 = r6.f8354i     // Catch: java.lang.Throwable -> Ldc java.lang.Exception -> Ldf
            h3.m r7 = p000a.a.b0(r7, r1)     // Catch: java.lang.Throwable -> Ldc java.lang.Exception -> Ldf
            E2.z r7 = r7.h()     // Catch: java.lang.Throwable -> Ldc java.lang.Exception -> Ldf
            r0.f8341f = r7     // Catch: java.lang.Throwable -> Ldc java.lang.Exception -> Ldf
            h3.w r7 = r0.a()     // Catch: java.lang.Throwable -> Ldc java.lang.Exception -> Ldf
            u3.o r0 = r3.c()     // Catch: java.lang.Throwable -> Ldc java.lang.Exception -> Ldf
            java.lang.Object r1 = r5.f30e     // Catch: java.lang.Throwable -> Ldc java.lang.Exception -> Ldf
            I1.c r1 = (I1.c) r1     // Catch: java.lang.Throwable -> Ldc java.lang.Exception -> Ldf
            u3.z r1 = r1.b(r4)     // Catch: java.lang.Throwable -> Ldc java.lang.Exception -> Ldf
            u3.H r0 = r0.j(r1)     // Catch: java.lang.Throwable -> Ldc java.lang.Exception -> Ldf
            u3.C r0 = p013d1.r.c(r0)     // Catch: java.lang.Throwable -> Ldc java.lang.Exception -> Ldf
            O1.b r1 = new O1.b     // Catch: java.lang.Throwable -> Lcd
            r1.<init>(r7)     // Catch: java.lang.Throwable -> Lcd
            r1.a(r0)     // Catch: java.lang.Throwable -> Lcd
            r0.close()     // Catch: java.lang.Throwable -> Lc9
            goto Ld7
        Lc9:
            r2 = move-exception
            goto Ld7
        Lcb:
            r2 = r7
            goto Lcf
        Lcd:
            r7 = move-exception
            goto Lcb
        Lcf:
            r0.close()     // Catch: java.lang.Throwable -> Ld3
            goto Ld7
        Ld3:
            r7 = move-exception
            p064q2.a.a(r2, r7)     // Catch: java.lang.Throwable -> Ldc java.lang.Exception -> Ldf
        Ld7:
            if (r2 != 0) goto Ldb
            goto L146
        Ldb:
            throw r2     // Catch: java.lang.Throwable -> Ldc java.lang.Exception -> Ldf
        Ldc:
            r4 = move-exception
            goto L15a
        Ldf:
            r7 = move-exception
            goto L150
        Le2:
            u3.o r7 = r3.c()     // Catch: java.lang.Throwable -> Ldc java.lang.Exception -> Ldf
            java.lang.Object r0 = r5.f30e     // Catch: java.lang.Throwable -> Ldc java.lang.Exception -> Ldf
            I1.c r0 = (I1.c) r0     // Catch: java.lang.Throwable -> Ldc java.lang.Exception -> Ldf
            u3.z r0 = r0.b(r4)     // Catch: java.lang.Throwable -> Ldc java.lang.Exception -> Ldf
            u3.H r7 = r7.j(r0)     // Catch: java.lang.Throwable -> Ldc java.lang.Exception -> Ldf
            u3.C r7 = p013d1.r.c(r7)     // Catch: java.lang.Throwable -> Ldc java.lang.Exception -> Ldf
            O1.b r0 = new O1.b     // Catch: java.lang.Throwable -> L105
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L105
            r0.a(r7)     // Catch: java.lang.Throwable -> L105
            r7.close()     // Catch: java.lang.Throwable -> L103
            r7 = r2
            goto L10f
        L103:
            r7 = move-exception
            goto L10f
        L105:
            r0 = move-exception
            r7.close()     // Catch: java.lang.Throwable -> L10a
            goto L10e
        L10a:
            r7 = move-exception
            p064q2.a.a(r0, r7)     // Catch: java.lang.Throwable -> Ldc java.lang.Exception -> Ldf
        L10e:
            r7 = r0
        L10f:
            if (r7 != 0) goto L14f
            u3.o r7 = r3.c()     // Catch: java.lang.Throwable -> Ldc java.lang.Exception -> Ldf
            java.lang.Object r0 = r5.f30e     // Catch: java.lang.Throwable -> Ldc java.lang.Exception -> Ldf
            I1.c r0 = (I1.c) r0     // Catch: java.lang.Throwable -> Ldc java.lang.Exception -> Ldf
            r1 = 1
            u3.z r0 = r0.b(r1)     // Catch: java.lang.Throwable -> Ldc java.lang.Exception -> Ldf
            u3.H r7 = r7.j(r0)     // Catch: java.lang.Throwable -> Ldc java.lang.Exception -> Ldf
            u3.C r7 = p013d1.r.c(r7)     // Catch: java.lang.Throwable -> Ldc java.lang.Exception -> Ldf
            H1.n r0 = r6.f8355j     // Catch: java.lang.Throwable -> L13a
            E2.l.b(r0)     // Catch: java.lang.Throwable -> L13a
            u3.j r0 = r0.i()     // Catch: java.lang.Throwable -> L13a
            r0.x(r7)     // Catch: java.lang.Throwable -> L13a
            r7.close()     // Catch: java.lang.Throwable -> L136
            goto L144
        L136:
            r2 = move-exception
            goto L144
        L138:
            r2 = r0
            goto L13c
        L13a:
            r0 = move-exception
            goto L138
        L13c:
            r7.close()     // Catch: java.lang.Throwable -> L140
            goto L144
        L140:
            r7 = move-exception
            p064q2.a.a(r2, r7)     // Catch: java.lang.Throwable -> Ldc java.lang.Exception -> Ldf
        L144:
            if (r2 != 0) goto L14e
        L146:
            I1.j r4 = r5.f()     // Catch: java.lang.Throwable -> Ldc java.lang.Exception -> Ldf
            S1.e.a(r6)
            return r4
        L14e:
            throw r2     // Catch: java.lang.Throwable -> Ldc java.lang.Exception -> Ldf
        L14f:
            throw r7     // Catch: java.lang.Throwable -> Ldc java.lang.Exception -> Ldf
        L150:
            android.graphics.Bitmap$Config r0 = S1.e.f3160a     // Catch: java.lang.Throwable -> Ldc
            java.lang.Object r5 = r5.f30e     // Catch: java.lang.Throwable -> Ldc java.lang.Exception -> L159
            I1.c r5 = (I1.c) r5     // Catch: java.lang.Throwable -> Ldc java.lang.Exception -> L159
            r5.a(r4)     // Catch: java.lang.Throwable -> Ldc java.lang.Exception -> L159
        L159:
            throw r7     // Catch: java.lang.Throwable -> Ldc
        L15a:
            S1.e.a(r6)
            throw r4
        L15e:
            if (r4 == 0) goto L163
            S1.e.a(r4)
        L163:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: J1.l.h(I1.j, h3.u, h3.w, O1.b):I1.j");
    }
}
