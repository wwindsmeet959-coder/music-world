package p057p;

import D0.C0048g;
import D2.a;
import E2.l;
import E2.m;
import L.d;
import N2.v;
import P0.h;
import Q2.AbstractC0180y;
import S.k;
import V.p;
import androidx.media3.common.util.Log;
import androidx.media3.session.legacy.PlaybackStateCompat;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import p001a0.t;
import p009c0.M;
import p013d1.r;
import p061q.n;
import p064q2.i;
import p064q2.y;
import p065r.T;
import p067r2.u;
import p069s0.C0771u;
import p069s0.D;
import p069s0.Z;
import p073t0.c;
import p073t0.g;
import p077u0.AbstractC0807f;
import p077u0.AbstractC0815n;
import p077u0.C0804c;
import p077u0.E;
import p077u0.I;
import p077u0.J;
import p080v.N;
import p081v0.Q;
import p081v0.S;
import p090y.B0;
import p090y.C0914b0;
import u3.o;
import u3.z;
import v3.b;
import v3.f;

/* JADX INFO: loaded from: classes.dex */
public final class K extends m implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9780e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f9781f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ K(int i4, Object obj) {
        super(0);
        this.f9780e = i4;
        this.f9781f = obj;
    }

    /* JADX WARN: Code duplicated, block: B:133:0x02c9 A[Catch: all -> 0x0264, TRY_LEAVE, TryCatch #3 {all -> 0x0264, blocks: (B:35:0x0119, B:37:0x0127, B:38:0x0130, B:48:0x018e, B:50:0x019b, B:100:0x0263, B:96:0x025b, B:103:0x0268, B:133:0x02c9, B:139:0x02e9, B:130:0x02c3, B:145:0x02f4, B:148:0x0306, B:149:0x030d, B:150:0x030e, B:151:0x0311, B:152:0x0312, B:153:0x0327, B:126:0x02bd, B:51:0x01a3, B:53:0x01ac, B:56:0x01bd, B:83:0x0243, B:79:0x023c, B:86:0x0248, B:87:0x024d, B:57:0x01c5, B:59:0x01ce, B:63:0x01eb, B:68:0x0205, B:69:0x020a, B:71:0x020d, B:72:0x0233, B:75:0x0236, B:39:0x0138, B:41:0x0141, B:47:0x0168, B:142:0x02ec, B:143:0x02f1, B:92:0x0255), top: B:330:0x0119, inners: #0, #2, #4, #10 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x02de  */
    /* JADX WARN: Code duplicated, block: B:251:0x051b A[PHI: r2
      0x051b: PHI (r2v24 a0.t) = (r2v12 a0.t), (r2v25 a0.t) binds: [B:294:0x05ac, B:250:0x0519] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:253:0x0522 A[PHI: r2
      0x0522: PHI (r2v21 a0.t) = (r2v12 a0.t), (r2v25 a0.t) binds: [B:294:0x05ac, B:250:0x0519] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:333:0x032a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:369:0x02e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:372:0x02e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:423:? A[SYNTHETIC] */
    @Override // D2.a
    public final Object a() {
        boolean z3;
        t tVar;
        boolean zI;
        int iJ0;
        Iterator it;
        Throwable th;
        i iVar;
        Throwable th2;
        Throwable th3;
        i iVar2;
        boolean z4 = false;
        i iVar3 = null;
        y yVar = y.f10150a;
        Object obj = this.f9781f;
        switch (this.f9780e) {
            case 0:
                M m4 = (M) obj;
                p pVarF = m4.f3689d;
                d dVar = null;
                while (true) {
                    p001a0.i iVar4 = p001a0.i.f5570j;
                    if (pVarF == null) {
                        p pVar = m4.f3689d;
                        if (!pVar.f3701p) {
                            throw new IllegalStateException("visitChildren called on an unattached node");
                        }
                        d dVar2 = new d(new p[16]);
                        p pVar2 = pVar.f3694i;
                        if (pVar2 == null) {
                            AbstractC0807f.b(dVar2, pVar);
                        } else {
                            dVar2.c(pVar2);
                        }
                        while (true) {
                            if (dVar2.m()) {
                                p pVarF2 = (p) dVar2.o(dVar2.f2478f - 1);
                                if ((pVarF2.f3692g & 1024) == 0) {
                                    AbstractC0807f.b(dVar2, pVarF2);
                                } else {
                                    while (true) {
                                        if (pVarF2 == null) {
                                            continue;
                                        } else if ((pVarF2.f3691f & 1024) != 0) {
                                            d dVar3 = null;
                                            while (true) {
                                                if (pVarF2 == null) {
                                                    continue;
                                                } else if (pVarF2 instanceof t) {
                                                    tVar = (t) pVarF2;
                                                    if (tVar.I0().f5574a) {
                                                        zI = p001a0.d.B(tVar);
                                                    } else {
                                                        zI = p001a0.d.i(tVar, 7, iVar4);
                                                    }
                                                    z3 = zI;
                                                } else if ((pVarF2.f3691f & 1024) == 0 || !(pVarF2 instanceof AbstractC0815n)) {
                                                    pVarF2 = AbstractC0807f.f(dVar3);
                                                } else {
                                                    int i4 = 0;
                                                    for (p pVar3 = ((AbstractC0815n) pVarF2).f11357r; pVar3 != null; pVar3 = pVar3.f3694i) {
                                                        if ((pVar3.f3691f & 1024) != 0) {
                                                            i4++;
                                                            if (i4 == 1) {
                                                                pVarF2 = pVar3;
                                                            } else {
                                                                if (dVar3 == null) {
                                                                    dVar3 = new d(new p[16]);
                                                                }
                                                                if (pVarF2 != null) {
                                                                    dVar3.c(pVarF2);
                                                                    pVarF2 = null;
                                                                }
                                                                dVar3.c(pVar3);
                                                            }
                                                        }
                                                    }
                                                    if (i4 != 1) {
                                                        pVarF2 = AbstractC0807f.f(dVar3);
                                                    }
                                                }
                                            }
                                        } else {
                                            pVarF2 = pVarF2.f3694i;
                                        }
                                    }
                                }
                            } else {
                                z3 = false;
                            }
                        }
                    } else if (pVarF instanceof t) {
                        tVar = (t) pVarF;
                        if (tVar.I0().f5574a) {
                            zI = p001a0.d.B(tVar);
                        } else {
                            zI = p001a0.d.i(tVar, 7, iVar4);
                        }
                        z3 = zI;
                    } else {
                        if ((pVarF.f3691f & 1024) != 0 && (pVarF instanceof AbstractC0815n)) {
                            int i5 = 0;
                            for (p pVar4 = ((AbstractC0815n) pVarF).f11357r; pVar4 != null; pVar4 = pVar4.f3694i) {
                                if ((pVar4.f3691f & 1024) != 0) {
                                    i5++;
                                    if (i5 == 1) {
                                        pVarF = pVar4;
                                    } else {
                                        if (dVar == null) {
                                            dVar = new d(new p[16]);
                                        }
                                        if (pVarF != null) {
                                            dVar.c(pVarF);
                                            pVarF = null;
                                        }
                                        dVar.c(pVar4);
                                    }
                                }
                            }
                            if (i5 == 1) {
                            }
                        }
                        pVarF = AbstractC0807f.f(dVar);
                    }
                    return Boolean.valueOf(z3);
                }
            case 1:
                return l.g((Object[]) obj);
            case 2:
                D dA = ((Z) obj).a();
                p077u0.D d4 = dA.f10597d;
                if (dA.f10610q != ((L.a) d4.p()).f2470d.f2478f) {
                    Iterator it2 = dA.f10602i.entrySet().iterator();
                    while (it2.hasNext()) {
                        ((C0771u) ((Map.Entry) it2.next()).getValue()).f10675d = true;
                    }
                    if (!d4.f11149z.f11209d) {
                        p077u0.D.R(d4, false, 7);
                    }
                }
                return yVar;
            case 3:
                c cVar = (c) obj;
                cVar.f10947f = false;
                HashSet hashSet = new HashSet();
                d dVar4 = cVar.f10945d;
                int i6 = dVar4.f2478f;
                d dVar5 = cVar.f10946e;
                if (i6 > 0) {
                    Object[] objArr = dVar4.f2476d;
                    int i7 = 0;
                    while (true) {
                        p077u0.D d5 = (p077u0.D) objArr[i7];
                        g gVar = (g) dVar5.f2476d[i7];
                        p pVar5 = (p) d5.f11148y.f2110f;
                        if (pVar5.f3701p) {
                            c.b(pVar5, gVar, hashSet);
                        }
                        int i8 = i7 + 1;
                        if (i8 < i6) {
                            i7 = i8;
                        }
                    }
                }
                dVar4.h();
                dVar5.h();
                d dVar6 = cVar.f10943b;
                int i9 = dVar6.f2478f;
                d dVar7 = cVar.f10944c;
                if (i9 > 0) {
                    Object[] objArr2 = dVar6.f2476d;
                    int i10 = 0;
                    do {
                        C0804c c0804c = (C0804c) objArr2[i10];
                        g gVar2 = (g) dVar7.f2476d[i10];
                        if (c0804c.f3701p) {
                            c.b(c0804c, gVar2, hashSet);
                        }
                        i10++;
                    } while (i10 < i9);
                }
                dVar6.h();
                dVar7.h();
                Iterator it3 = hashSet.iterator();
                while (it3.hasNext()) {
                    ((C0804c) it3.next()).K0();
                }
                return yVar;
            case 4:
                p077u0.K k4 = ((p077u0.D) obj).f11149z;
                k4.f11223r.f11203x = true;
                I i11 = k4.f11224s;
                if (i11 != null) {
                    i11.f11176u = true;
                }
                return yVar;
            case 5:
                J j4 = (J) obj;
                p077u0.K k5 = j4.f11187H;
                k5.f11216k = 0;
                d dVarV = k5.f11206a.v();
                int i12 = dVarV.f2478f;
                if (i12 > 0) {
                    Object[] objArr3 = dVarV.f2476d;
                    int i13 = 0;
                    do {
                        J j5 = ((p077u0.D) objArr3[i13]).f11149z.f11223r;
                        j5.f11189j = j5.f11190k;
                        j5.f11190k = Log.LOG_LEVEL_OFF;
                        j5.f11200u = false;
                        if (j5.f11193n == 2) {
                            j5.f11193n = 3;
                        }
                        i13++;
                    } while (i13 < i12);
                }
                p077u0.K k6 = j4.f11187H;
                d dVarV2 = k6.f11206a.v();
                int i14 = dVarV2.f2478f;
                if (i14 > 0) {
                    Object[] objArr4 = dVarV2.f2476d;
                    int i15 = 0;
                    do {
                        ((p077u0.D) objArr4[i15]).f11149z.f11223r.f11201v.getClass();
                        i15++;
                    } while (i15 < i14);
                }
                j4.v().E0().m();
                p077u0.D d6 = k6.f11206a;
                d dVarV3 = d6.v();
                int i16 = dVarV3.f2478f;
                if (i16 > 0) {
                    Object[] objArr5 = dVarV3.f2476d;
                    int i17 = 0;
                    do {
                        p077u0.D d7 = (p077u0.D) objArr5[i17];
                        if (d7.f11149z.f11223r.f11189j != d7.t()) {
                            d6.K();
                            d6.y();
                            if (d7.t() == Integer.MAX_VALUE) {
                                d7.f11149z.f11223r.z0();
                            }
                        }
                        i17++;
                    } while (i17 < i16);
                }
                d dVarV4 = d6.v();
                int i18 = dVarV4.f2478f;
                if (i18 > 0) {
                    Object[] objArr6 = dVarV4.f2476d;
                    int i19 = 0;
                    do {
                        E e4 = ((p077u0.D) objArr6[i19]).f11149z.f11223r.f11201v;
                        e4.getClass();
                        e4.f11152c = false;
                        i19++;
                    } while (i19 < i18);
                }
                return yVar;
            case 6:
                p077u0.K k7 = (p077u0.K) obj;
                k7.a().c(k7.f11225t);
                return yVar;
            case 7:
                p077u0.Z z5 = ((p077u0.Z) obj).f11292q;
                if (z5 != null) {
                    z5.b1();
                }
                return yVar;
            case 8:
                M m5 = p077u0.Z.f11280H;
                ((D2.c) obj).invoke(m5);
                m5.f7232y = m5.f7225r.c(m5.f7228u, m5.f7230w, m5.f7229v);
                return yVar;
            case 9:
                return new N((k) obj, u.f10571d);
            case 10:
                AbstractC0180y.c(((Q) obj).f11818f, null);
                return yVar;
            case 11:
                ((S) obj).f11822b = null;
                return yVar;
            case 12:
                f fVar = (f) obj;
                ClassLoader classLoader = fVar.f12140b;
                Enumeration<URL> resources = classLoader.getResources("");
                l.d("getResources(...)", resources);
                ArrayList list = Collections.list(resources);
                l.d("list(...)", list);
                ArrayList arrayList = new ArrayList();
                Iterator it4 = list.iterator();
                while (true) {
                    boolean zHasNext = it4.hasNext();
                    o oVar = fVar.f12141c;
                    if (!zHasNext) {
                        Enumeration<URL> resources2 = classLoader.getResources("META-INF/MANIFEST.MF");
                        l.d("getResources(...)", resources2);
                        ArrayList list2 = Collections.list(resources2);
                        l.d("list(...)", list2);
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it5 = list2.iterator();
                        while (it5.hasNext()) {
                            URL url = (URL) it5.next();
                            l.b(url);
                            String string = url.toString();
                            l.d("toString(...)", string);
                            if (v.s0(string, z4, "jar:file:") && (iJ0 = N2.o.J0(string, "!", 6)) != -1) {
                                String str = z.f11529e;
                                String strSubstring = string.substring(4, iJ0);
                                l.d("substring(...)", strSubstring);
                                z zVarI = p078u1.c.i(new File(URI.create(strSubstring)));
                                u3.u uVarI = oVar.i(zVarI);
                                try {
                                    long jC = uVarI.c() - ((long) 22);
                                    if (jC < 0) {
                                        throw new IOException("not a zip: size=" + uVarI.c());
                                    }
                                    long jMax = Math.max(jC - PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH, 0L);
                                    while (true) {
                                        u3.D d8 = r.d(uVarI.f(jC));
                                        try {
                                            if (d8.k() == 101010256) {
                                                int iZ = d8.z() & 65535;
                                                int iZ2 = d8.z() & 65535;
                                                long jZ = d8.z() & 65535;
                                                if (jZ != (d8.z() & 65535) || iZ != 0 || iZ2 != 0) {
                                                    throw new IOException("unsupported zip: spanned");
                                                }
                                                d8.G(4L);
                                                long jK = ((long) d8.k()) & 4294967295L;
                                                int iZ3 = d8.z() & 65535;
                                                v3.d dVar8 = new v3.d(jZ, jK, iZ3);
                                                d8.A(iZ3);
                                                d8.close();
                                                long j6 = jC - ((long) 20);
                                                if (j6 > 0) {
                                                    u3.D d9 = r.d(uVarI.f(j6));
                                                    try {
                                                        if (d9.k() == 117853008) {
                                                            int iK = d9.k();
                                                            long jN = d9.n();
                                                            if (d9.k() != 1 || iK != 0) {
                                                                throw new IOException("unsupported zip: spanned");
                                                            }
                                                            u3.D d10 = r.d(uVarI.f(jN));
                                                            try {
                                                                int iK2 = d10.k();
                                                                if (iK2 != 101075792) {
                                                                    throw new IOException("bad zip: expected " + b.c(101075792) + " but was " + b.c(iK2));
                                                                }
                                                                d10.G(12L);
                                                                int iK3 = d10.k();
                                                                int iK4 = d10.k();
                                                                long jN2 = d10.n();
                                                                if (jN2 != d10.n() || iK3 != 0 || iK4 != 0) {
                                                                    throw new IOException("unsupported zip: spanned");
                                                                }
                                                                d10.G(8L);
                                                                v3.d dVar9 = new v3.d(jN2, d10.n(), iZ3);
                                                                try {
                                                                    d10.close();
                                                                    th3 = null;
                                                                } catch (Throwable th4) {
                                                                    th3 = th4;
                                                                }
                                                                dVar8 = dVar9;
                                                                if (th3 != null) {
                                                                    throw th3;
                                                                }
                                                            } catch (Throwable th5) {
                                                                try {
                                                                    d10.close();
                                                                } catch (Throwable th6) {
                                                                    p064q2.a.a(th5, th6);
                                                                }
                                                                th3 = th5;
                                                            }
                                                        }
                                                        try {
                                                            d9.close();
                                                            th2 = null;
                                                        } catch (Throwable th7) {
                                                            th2 = th7;
                                                        }
                                                    } catch (Throwable th8) {
                                                        try {
                                                            d9.close();
                                                        } catch (Throwable th9) {
                                                            p064q2.a.a(th8, th9);
                                                        }
                                                        th2 = th8;
                                                        dVar8 = dVar8;
                                                    }
                                                    if (th2 != null) {
                                                        throw th2;
                                                    }
                                                }
                                                ArrayList arrayList3 = new ArrayList();
                                                u3.D d11 = r.d(uVarI.f(dVar8.f12135b));
                                                try {
                                                    long j7 = dVar8.f12134a;
                                                    long j8 = 0;
                                                    while (j8 < j7) {
                                                        v3.g gVarD = b.d(d11);
                                                        it = it5;
                                                        try {
                                                            long j9 = j7;
                                                            if (gVarD.f12150h >= dVar8.f12135b) {
                                                                throw new IOException("bad zip: local file header offset >= central directory offset");
                                                            }
                                                            z zVar = f.f12139e;
                                                            if (p078u1.c.c(gVarD.f12143a)) {
                                                                arrayList3.add(gVarD);
                                                            }
                                                            j8++;
                                                            it5 = it;
                                                            j7 = j9;
                                                        } catch (Throwable th10) {
                                                            th = th10;
                                                            Throwable th11 = th;
                                                            try {
                                                                d11.close();
                                                            } catch (Throwable th12) {
                                                                p064q2.a.a(th11, th12);
                                                            }
                                                            th = th11;
                                                            if (th == null) {
                                                                throw th;
                                                            }
                                                            u3.M m6 = new u3.M(zVarI, oVar, b.b(arrayList3));
                                                            try {
                                                                uVarI.close();
                                                                break;
                                                            } catch (Throwable unused) {
                                                            }
                                                            iVar = new i(m6, f.f12139e);
                                                            if (iVar != null) {
                                                                arrayList2.add(iVar);
                                                            }
                                                            it5 = it;
                                                            z4 = false;
                                                            iVar3 = null;
                                                        }
                                                        break;
                                                    }
                                                    it = it5;
                                                    try {
                                                        d11.close();
                                                        th = null;
                                                    } catch (Throwable th13) {
                                                        th = th13;
                                                    }
                                                } catch (Throwable th14) {
                                                    th = th14;
                                                    it = it5;
                                                }
                                                if (th == null) {
                                                    throw th;
                                                }
                                                u3.M m7 = new u3.M(zVarI, oVar, b.b(arrayList3));
                                                uVarI.close();
                                                iVar = new i(m7, f.f12139e);
                                                break;
                                                if (uVarI != null) {
                                                    throw th;
                                                }
                                                try {
                                                    uVarI.close();
                                                    throw th;
                                                } catch (Throwable th15) {
                                                    p064q2.a.a(th, th15);
                                                    throw th;
                                                }
                                            }
                                            Iterator it6 = it5;
                                            d8.close();
                                            jC--;
                                            if (jC < jMax) {
                                                throw new IOException("not a zip: end of central directory signature not found");
                                            }
                                            it5 = it6;
                                        } catch (Throwable th16) {
                                            d8.close();
                                            throw th16;
                                        }
                                    }
                                } catch (Throwable th17) {
                                    if (uVarI != null) {
                                        throw th17;
                                    }
                                    uVarI.close();
                                    throw th17;
                                }
                            } else {
                                iVar = iVar3;
                                it = it5;
                            }
                            if (iVar != null) {
                                arrayList2.add(iVar);
                            }
                            it5 = it;
                            z4 = false;
                            iVar3 = null;
                        }
                        return p067r2.l.Q(arrayList, arrayList2);
                    }
                    URL url2 = (URL) it4.next();
                    l.b(url2);
                    if (l.a(url2.getProtocol(), "file")) {
                        String str2 = z.f11529e;
                        iVar2 = new i(oVar, p078u1.c.i(new File(url2.toURI())));
                    } else {
                        iVar2 = null;
                    }
                    if (iVar2 != null) {
                        arrayList.add(iVar2);
                    }
                }
                break;
            case 13:
                return (C0048g) obj;
            case 14:
                ((n) obj).f10100a.setValue(p061q.k.f10098a);
                return yVar;
            case 15:
                return ((C0914b0) obj).d();
            case 16:
                return new B0((T) obj, 0.0f);
            case 17:
                P0.i iVar5 = (P0.i) obj;
                return new h(android.support.v4.media.session.b.d(iVar5.f2766a, iVar5.f2767b));
            default:
                p096z1.g gVar3 = (p096z1.g) obj;
                String str3 = gVar3.f12738e;
                p096z1.c cVar2 = new p096z1.c();
                cVar2.f12725a = null;
                p096z1.f fVar2 = new p096z1.f(gVar3.f12737d, gVar3.f12738e, cVar2, gVar3.f12739f);
                fVar2.setWriteAheadLoggingEnabled(gVar3.f12741h);
                return fVar2;
        }
    }
}
