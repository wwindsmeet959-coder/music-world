package J;

import I0.C0091h;
import K.C0153a;
import K.C0154b;
import K.C0155c;
import android.os.Trace;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: renamed from: J.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0127p {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f2046A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f2047B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final C0125o f2048C;
    public final E2.z D;
    public boolean E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public E0 f2049F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public F0 f2050G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public H0 f2051H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f2052I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public InterfaceC0124n0 f2053J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public C0153a f2054K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final C0154b f2055L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public C0101c f2056M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public C0155c f2057N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public boolean f2058O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public int f2059P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0091h f2060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f2061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F0 f2062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p041l.C f2063d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0153a f2064e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0153a f2065f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0136u f2066g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C0122m0 f2068i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2069j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2070k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2071l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int[] f2073n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public p041l.q f2074o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f2075p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2076q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public A.G f2080u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f2081v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f2083x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f2085z;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final E2.z f2067h = new E2.z(1, false);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final O f2072m = new O();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ArrayList f2077r = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final O f2078s = new O();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public InterfaceC0124n0 f2079t = R.d.f3025g;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final O f2082w = new O();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f2084y = -1;

    public C0127p(C0091h c0091h, r rVar, F0 f4, p041l.C c4, C0153a c0153a, C0153a c0153a2, C0136u c0136u) {
        this.f2060a = c0091h;
        this.f2061b = rVar;
        this.f2062c = f4;
        this.f2063d = c4;
        this.f2064e = c0153a;
        this.f2065f = c0153a2;
        this.f2066g = c0136u;
        this.f2047B = rVar.e() || rVar.c();
        this.f2048C = new C0125o(0, this);
        this.D = new E2.z(1, false);
        E0 e0H = f4.h();
        e0H.c();
        this.f2049F = e0H;
        F0 f5 = new F0();
        if (rVar.e()) {
            f5.g();
        }
        if (rVar.c()) {
            f5.f1875m = new p041l.s();
        }
        this.f2050G = f5;
        H0 h0I = f5.i();
        h0I.e(true);
        this.f2051H = h0I;
        this.f2055L = new C0154b(this, c0153a);
        E0 e0H2 = this.f2050G.h();
        try {
            C0101c c0101cA = e0H2.a(0);
            e0H2.c();
            this.f2056M = c0101cA;
            this.f2057N = new C0155c();
        } catch (Throwable th) {
            e0H2.c();
            throw th;
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x00a3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int N(int r11, int r12, J.C0127p r13, boolean r14) {
        /*
            J.E0 r0 = r13.f2049F
            int[] r1 = r0.f1848b
            int r2 = r11 * 5
            int r3 = r2 + 1
            r3 = r1[r3]
            r4 = 134217728(0x8000000, float:3.85186E-34)
            r3 = r3 & r4
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L13
            r3 = r5
            goto L14
        L13:
            r3 = r4
        L14:
            if (r3 == 0) goto Lc4
            r12 = r1[r2]
            java.lang.Object r14 = r0.j(r1, r11)
            r2 = 206(0xce, float:2.89E-43)
            if (r12 != r2) goto Lb6
            J.d0 r12 = J.C0103d.f1994e
            boolean r12 = E2.l.a(r14, r12)
            if (r12 == 0) goto Lb6
            java.lang.Object r12 = r0.g(r11, r4)
            boolean r14 = r12 instanceof J.C0121m
            if (r14 == 0) goto L33
            J.m r12 = (J.C0121m) r12
            goto L34
        L33:
            r12 = 0
        L34:
            if (r12 == 0) goto Lb0
            J.n r12 = r12.f2028d
            java.util.LinkedHashSet r12 = r12.f2039e
            java.util.Iterator r12 = r12.iterator()
        L3e:
            boolean r14 = r12.hasNext()
            if (r14 == 0) goto Lb0
            java.lang.Object r14 = r12.next()
            J.p r14 = (J.C0127p) r14
            K.b r0 = r14.f2055L
            J.F0 r2 = r14.f2062c
            int r3 = r2.f1867e
            if (r3 <= 0) goto La8
            int[] r3 = r2.f1866d
            boolean r3 = J.C0103d.k(r3, r4)
            if (r3 == 0) goto La8
            K.a r3 = new K.a
            r3.<init>()
            r14.f2054K = r3
            J.E0 r2 = r2.h()
            r14.f2049F = r2     // Catch: java.lang.Throwable -> La3
            K.a r5 = r0.f2342b     // Catch: java.lang.Throwable -> La3
            r0.f2342b = r3     // Catch: java.lang.Throwable -> L9f
            r14.M(r4)     // Catch: java.lang.Throwable -> L9f
            r0.b()     // Catch: java.lang.Throwable -> L9f
            boolean r3 = r0.f2343c     // Catch: java.lang.Throwable -> L9f
            if (r3 == 0) goto L99
            K.a r3 = r0.f2342b     // Catch: java.lang.Throwable -> L9f
            r3.getClass()     // Catch: java.lang.Throwable -> L9f
            K.w r6 = K.w.f2378c     // Catch: java.lang.Throwable -> L9f
            K.D r3 = r3.f2340p     // Catch: java.lang.Throwable -> L9f
            r3.i0(r6)     // Catch: java.lang.Throwable -> L9f
            boolean r3 = r0.f2343c     // Catch: java.lang.Throwable -> L9f
            if (r3 == 0) goto L99
            r0.d(r4)     // Catch: java.lang.Throwable -> L9f
            r0.d(r4)     // Catch: java.lang.Throwable -> L9f
            K.a r3 = r0.f2342b     // Catch: java.lang.Throwable -> L9f
            r3.getClass()     // Catch: java.lang.Throwable -> L9f
            K.i r6 = K.i.f2360c     // Catch: java.lang.Throwable -> L9f
            K.D r3 = r3.f2340p     // Catch: java.lang.Throwable -> L9f
            r3.i0(r6)     // Catch: java.lang.Throwable -> L9f
            r0.f2343c = r4     // Catch: java.lang.Throwable -> L9f
        L99:
            r0.f2342b = r5     // Catch: java.lang.Throwable -> La3
            r2.c()
            goto La8
        L9f:
            r11 = move-exception
            r0.f2342b = r5     // Catch: java.lang.Throwable -> La3
            throw r11     // Catch: java.lang.Throwable -> La3
        La3:
            r11 = move-exception
            r2.c()
            throw r11
        La8:
            J.u r14 = r14.f2066g
            J.r r0 = r13.f2061b
            r0.l(r14)
            goto L3e
        Lb0:
            int r5 = J.C0103d.r(r1, r11)
            goto L124
        Lb6:
            boolean r12 = J.C0103d.p(r1, r11)
            if (r12 == 0) goto Lbe
            goto L124
        Lbe:
            int r5 = J.C0103d.r(r1, r11)
            goto L124
        Lc4:
            boolean r3 = J.C0103d.k(r1, r11)
            if (r3 == 0) goto L119
            int r2 = r2 + 3
            r2 = r1[r2]
            int r2 = r2 + r11
            int r3 = r11 + 1
            r6 = r4
        Ld2:
            if (r3 >= r2) goto L110
            boolean r7 = J.C0103d.p(r1, r3)
            K.b r8 = r13.f2055L
            if (r7 == 0) goto Led
            r8.c()
            java.lang.Object r9 = r0.i(r3)
            r8.c()
            E2.z r10 = r8.f2348h
            java.util.ArrayList r10 = r10.f883d
            r10.add(r9)
        Led:
            if (r7 != 0) goto Lf4
            if (r14 == 0) goto Lf2
            goto Lf4
        Lf2:
            r9 = r4
            goto Lf5
        Lf4:
            r9 = r5
        Lf5:
            if (r7 == 0) goto Lf9
            r10 = r4
            goto Lfb
        Lf9:
            int r10 = r12 + r6
        Lfb:
            int r9 = N(r3, r10, r13, r9)
            int r6 = r6 + r9
            if (r7 == 0) goto L108
            r8.c()
            r8.a()
        L108:
            int r7 = r3 * 5
            int r7 = r7 + 3
            r7 = r1[r7]
            int r3 = r3 + r7
            goto Ld2
        L110:
            boolean r11 = J.C0103d.p(r1, r11)
            if (r11 == 0) goto L117
            goto L124
        L117:
            r5 = r6
            goto L124
        L119:
            boolean r12 = J.C0103d.p(r1, r11)
            if (r12 == 0) goto L120
            goto L124
        L120:
            int r5 = J.C0103d.r(r1, r11)
        L124:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: J.C0127p.N(int, int, J.p, boolean):int");
    }

    public final boolean A() {
        C0133s0 c0133s0Z;
        return (C() && !this.f2081v && ((c0133s0Z = z()) == null || (c0133s0Z.f2098a & 4) == 0)) ? false : true;
    }

    public final boolean B() {
        return this.f2058O;
    }

    public final boolean C() {
        C0133s0 c0133s0Z;
        return (this.f2058O || this.f2083x || this.f2081v || (c0133s0Z = z()) == null || (c0133s0Z.f2098a & 8) != 0) ? false : true;
    }

    public final void D(ArrayList arrayList) {
        C0153a c0153a = this.f2065f;
        C0154b c0154b = this.f2055L;
        C0153a c0153a2 = c0154b.f2342b;
        try {
            c0154b.f2342b = c0153a;
            c0153a.f2340p.i0(K.u.f2376c);
            if (arrayList.size() > 0) {
                p064q2.i iVar = (p064q2.i) arrayList.get(0);
                AbstractC0098a0 abstractC0098a0 = (AbstractC0098a0) iVar.f10128d;
                abstractC0098a0.getClass();
                throw null;
            }
            C0153a c0153a3 = c0154b.f2342b;
            c0153a3.getClass();
            c0153a3.f2340p.i0(K.j.f2361c);
            c0154b.f2346f = 0;
            c0154b.f2342b = c0153a2;
        } catch (Throwable th) {
            c0154b.f2342b = c0153a2;
            throw th;
        }
    }

    public final Object E() {
        boolean z3 = this.f2058O;
        W w3 = C0119l.f2024a;
        if (!z3) {
            Object objH = this.f2049F.h();
            return (!this.f2083x || (objH instanceof C0121m)) ? objH : w3;
        }
        if (!this.f2076q) {
            return w3;
        }
        C0103d.y("A call to createNode(), emitNode() or useNode() expected");
        throw null;
    }

    public final int F(int i4) {
        int iS = C0103d.s(this.f2049F.f1848b, i4) + 1;
        int i5 = 0;
        while (iS < i4) {
            if (!C0103d.o(this.f2049F.f1848b, iS)) {
                i5++;
            }
            iS += C0103d.m(this.f2049F.f1848b, iS);
        }
        return i5;
    }

    public final boolean G(A.G g4) {
        K.D d4 = this.f2064e.f2340p;
        if (!d4.f0()) {
            C0103d.y("Expected applyChanges() to have been called");
            throw null;
        }
        if (((p041l.A) g4.f30e).f8699e <= 0 && this.f2077r.isEmpty()) {
            return false;
        }
        o(g4, null);
        return d4.g0();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003a  */
    /* JADX WARN: Code duplicated, block: B:59:0x012c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0163  */
    /* JADX WARN: Code duplicated, block: B:67:0x0165  */
    /* JADX WARN: Code duplicated, block: B:70:0x016a  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:71:0x0178
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final void H() {
        /*
            r33 = this;
            r1 = r33
            boolean r0 = r1.E
            r2 = 1
            r1.E = r2
            J.E0 r3 = r1.f2049F
            int r4 = r3.f1855i
            int[] r5 = r3.f1848b
            int r6 = r4 * 5
            int r6 = r6 + 3
            r5 = r5[r6]
            int r5 = r5 + r4
            int r7 = r1.f2069j
            int r8 = r1.f2059P
            int r9 = r1.f2070k
            int r10 = r1.f2071l
            java.util.ArrayList r11 = r1.f2077r
            int r3 = r3.f1853g
            int r3 = J.C0103d.G(r3, r11)
            if (r3 >= 0) goto L29
            int r3 = r3 + 1
            int r3 = -r3
        L29:
            int r12 = r11.size()
            if (r3 >= r12) goto L3a
            java.lang.Object r3 = r11.get(r3)
            J.P r3 = (J.P) r3
            int r12 = r3.f1931b
            if (r12 >= r5) goto L3a
            goto L3b
        L3a:
            r3 = 0
        L3b:
            r15 = r4
            r14 = 0
        L3d:
            if (r3 == 0) goto L2d7
            int r12 = r3.f1931b
            int r2 = J.C0103d.G(r12, r11)
            if (r2 < 0) goto L4d
            java.lang.Object r2 = r11.remove(r2)
            J.P r2 = (J.P) r2
        L4d:
            java.lang.Object r2 = r3.f1932c
            r16 = 128(0x80, double:6.3E-322)
            r18 = 255(0xff, double:1.26E-321)
            r21 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r23 = 7
            J.s0 r3 = r3.f1930a
            if (r2 != 0) goto L72
            r3.getClass()
        L61:
            r24 = r0
        L63:
            r29 = r3
            r28 = r5
            r27 = r6
            r32 = r7
            r26 = r9
            r25 = r10
        L6f:
            r0 = 1
            goto L12a
        L72:
            l.A r13 = r3.f2104g
            if (r13 != 0) goto L77
            goto L61
        L77:
            r24 = r0
            boolean r0 = r2 instanceof J.G
            if (r0 == 0) goto L91
            J.G r2 = (J.G) r2
            boolean r0 = J.C0133s0.a(r2, r13)
            r29 = r3
            r28 = r5
            r27 = r6
            r32 = r7
            r26 = r9
            r25 = r10
            goto L12a
        L91:
            boolean r0 = r2 instanceof p041l.D
            if (r0 == 0) goto L63
            l.D r2 = (p041l.D) r2
            boolean r0 = r2.h()
            if (r0 == 0) goto L11d
            java.lang.Object[] r0 = r2.f8716b
            long[] r2 = r2.f8715a
            r25 = r10
            int r10 = r2.length
            int r10 = r10 + (-2)
            if (r10 < 0) goto L112
            r28 = r5
            r27 = r6
            r26 = r9
            r9 = 0
        Laf:
            r5 = r2[r9]
            r30 = r2
            r29 = r3
            long r2 = ~r5
            long r2 = r2 << r23
            long r2 = r2 & r5
            long r2 = r2 & r21
            int r2 = (r2 > r21 ? 1 : (r2 == r21 ? 0 : -1))
            if (r2 == 0) goto L101
            int r2 = r9 - r10
            int r2 = ~r2
            int r2 = r2 >>> 31
            r3 = 8
            int r2 = 8 - r2
            r3 = 0
        Lc9:
            if (r3 >= r2) goto Lf8
            long r31 = r5 & r18
            int r31 = (r31 > r16 ? 1 : (r31 == r16 ? 0 : -1))
            if (r31 >= 0) goto Leb
            int r31 = r9 << 3
            int r31 = r31 + r3
            r32 = r7
            r7 = r0[r31]
            r31 = r0
            boolean r0 = r7 instanceof J.G
            if (r0 == 0) goto L6f
            J.G r7 = (J.G) r7
            boolean r0 = J.C0133s0.a(r7, r13)
            if (r0 == 0) goto Le8
            goto L6f
        Le8:
            r0 = 8
            goto Lf0
        Leb:
            r31 = r0
            r32 = r7
            goto Le8
        Lf0:
            long r5 = r5 >> r0
            int r3 = r3 + 1
            r0 = r31
            r7 = r32
            goto Lc9
        Lf8:
            r31 = r0
            r32 = r7
            r0 = 8
            if (r2 != r0) goto L129
            goto L105
        L101:
            r31 = r0
            r32 = r7
        L105:
            if (r9 == r10) goto L129
            int r9 = r9 + 1
            r3 = r29
            r2 = r30
            r0 = r31
            r7 = r32
            goto Laf
        L112:
            r29 = r3
            r28 = r5
            r27 = r6
            r32 = r7
            r26 = r9
            goto L129
        L11d:
            r29 = r3
            r28 = r5
            r27 = r6
            r32 = r7
            r26 = r9
            r25 = r10
        L129:
            r0 = 0
        L12a:
            if (r0 == 0) goto L213
            J.E0 r0 = r1.f2049F
            r0.k(r12)
            J.E0 r0 = r1.f2049F
            int r0 = r0.f1853g
            r1.K(r15, r0, r4)
            J.E0 r2 = r1.f2049F
            int[] r2 = r2.f1848b
            int r3 = r0 * 5
            int r3 = r3 + 2
            r2 = r2[r3]
        L142:
            if (r2 == r4) goto L159
            J.E0 r5 = r1.f2049F
            int[] r5 = r5.f1848b
            boolean r5 = J.C0103d.p(r5, r2)
            if (r5 != 0) goto L159
            J.E0 r5 = r1.f2049F
            int[] r5 = r5.f1848b
            int r2 = r2 * 5
            int r2 = r2 + 2
            r2 = r5[r2]
            goto L142
        L159:
            J.E0 r5 = r1.f2049F
            int[] r5 = r5.f1848b
            boolean r5 = J.C0103d.p(r5, r2)
            if (r5 == 0) goto L165
            r5 = 0
            goto L167
        L165:
            r5 = r32
        L167:
            if (r2 != r0) goto L16a
            goto L19c
        L16a:
            int r6 = r1.h0(r2)
            J.E0 r7 = r1.f2049F
            int[] r7 = r7.f1848b
            int r7 = J.C0103d.r(r7, r0)
            int r6 = r6 - r7
            int r6 = r6 + r5
        L178:
            if (r5 >= r6) goto L19c
            if (r2 == r12) goto L19c
            int r2 = r2 + 1
        L17e:
            if (r2 >= r12) goto L19c
            J.E0 r7 = r1.f2049F
            int[] r7 = r7.f1848b
            int r9 = r2 * 5
            int r9 = r9 + 3
            r9 = r7[r9]
            int r9 = r9 + r2
            if (r12 < r9) goto L178
            boolean r7 = J.C0103d.p(r7, r2)
            if (r7 == 0) goto L195
            r2 = 1
            goto L199
        L195:
            int r2 = r1.h0(r2)
        L199:
            int r5 = r5 + r2
            r2 = r9
            goto L17e
        L19c:
            r1.f2069j = r5
            int r2 = r1.F(r0)
            r1.f2071l = r2
            J.E0 r2 = r1.f2049F
            int[] r2 = r2.f1848b
            r2 = r2[r3]
            int r3 = r1.F(r2)
            int r2 = r1.k(r2, r3, r4, r8)
            r1.f2059P = r2
            r2 = 0
            r1.f2053J = r2
            r3 = r29
            D2.e r3 = r3.f2101d
            if (r3 == 0) goto L1c8
            r5 = 1
            java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
            r3.invoke(r1, r6)
            q2.y r20 = p064q2.y.f10150a
            goto L1ca
        L1c8:
            r20 = r2
        L1ca:
            if (r20 == 0) goto L20b
            r1.f2053J = r2
            J.E0 r2 = r1.f2049F
            int[] r3 = r2.f1848b
            r3 = r3[r27]
            int r3 = r3 + r4
            int r5 = r2.f1853g
            if (r5 < r4) goto L1dd
            if (r5 > r3) goto L1dd
            r6 = 1
            goto L1de
        L1dd:
            r6 = 0
        L1de:
            if (r6 == 0) goto L1f0
            r2.f1855i = r4
            r2.f1854h = r3
            r3 = 0
            r2.f1858l = r3
            r2.f1859m = r3
            r15 = r0
            r2 = r1
            r1 = 0
            r3 = 1
            r14 = 1
            goto L2a4
        L1f0:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Index "
            r0.<init>(r2)
            r0.append(r4)
            java.lang.String r2 = " is not a parent of "
            r0.append(r2)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            J.C0103d.y(r0)
            r0 = 0
            throw r0
        L20b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "Invalid restart scope"
            r0.<init>(r2)
            throw r0
        L213:
            r3 = r29
            r0 = 0
            E2.z r2 = r1.D
            java.util.ArrayList r5 = r2.f883d
            r5.add(r3)
            J.u r5 = r3.f2099b
            if (r5 == 0) goto L292
            l.x r6 = r3.f2103f
            if (r6 == 0) goto L292
            r7 = 1
            r3.e(r7)
            java.lang.Object[] r7 = r6.f8807b     // Catch: java.lang.Throwable -> L265
            int[] r9 = r6.f8808c     // Catch: java.lang.Throwable -> L265
            long[] r6 = r6.f8806a     // Catch: java.lang.Throwable -> L265
            int r10 = r6.length     // Catch: java.lang.Throwable -> L265
            int r10 = r10 + (-2)
            if (r10 < 0) goto L287
            r12 = 0
        L235:
            r0 = r6[r12]     // Catch: java.lang.Throwable -> L265
            r29 = r14
            long r13 = ~r0     // Catch: java.lang.Throwable -> L265
            long r13 = r13 << r23
            long r13 = r13 & r0
            long r13 = r13 & r21
            int r13 = (r13 > r21 ? 1 : (r13 == r21 ? 0 : -1))
            if (r13 == 0) goto L27a
            int r13 = r12 - r10
            int r13 = ~r13     // Catch: java.lang.Throwable -> L265
            int r13 = r13 >>> 31
            r14 = 8
            int r13 = 8 - r13
            r14 = 0
        L24d:
            if (r14 >= r13) goto L271
            long r30 = r0 & r18
            int r30 = (r30 > r16 ? 1 : (r30 == r16 ? 0 : -1))
            if (r30 >= 0) goto L268
            int r30 = r12 << 3
            int r30 = r30 + r14
            r31 = r6
            r6 = r7[r30]     // Catch: java.lang.Throwable -> L265
            r30 = r9[r30]     // Catch: java.lang.Throwable -> L265
            r5.w(r6)     // Catch: java.lang.Throwable -> L265
        L262:
            r6 = 8
            goto L26b
        L265:
            r0 = move-exception
            r1 = 0
            goto L28e
        L268:
            r31 = r6
            goto L262
        L26b:
            long r0 = r0 >> r6
            int r14 = r14 + 1
            r6 = r31
            goto L24d
        L271:
            r31 = r6
            r6 = 8
            if (r13 != r6) goto L278
            goto L27e
        L278:
            r1 = 0
            goto L28a
        L27a:
            r31 = r6
            r6 = 8
        L27e:
            if (r12 == r10) goto L278
            int r12 = r12 + 1
            r14 = r29
            r6 = r31
            goto L235
        L287:
            r29 = r14
            goto L278
        L28a:
            r3.e(r1)
            goto L295
        L28e:
            r3.e(r1)
            throw r0
        L292:
            r29 = r14
            r1 = 0
        L295:
            java.util.ArrayList r0 = r2.f883d
            int r2 = r0.size()
            r3 = 1
            int r2 = r2 - r3
            r0.remove(r2)
            r2 = r33
            r14 = r29
        L2a4:
            J.E0 r0 = r2.f2049F
            int r0 = r0.f1853g
            int r0 = J.C0103d.G(r0, r11)
            if (r0 >= 0) goto L2b1
            int r0 = r0 + 1
            int r0 = -r0
        L2b1:
            int r5 = r11.size()
            if (r0 >= r5) goto L2c4
            java.lang.Object r0 = r11.get(r0)
            J.P r0 = (J.P) r0
            int r5 = r0.f1931b
            r6 = r28
            if (r5 >= r6) goto L2c6
            goto L2c7
        L2c4:
            r6 = r28
        L2c6:
            r0 = 0
        L2c7:
            r1 = r2
            r2 = r3
            r5 = r6
            r10 = r25
            r9 = r26
            r6 = r27
            r7 = r32
            r3 = r0
            r0 = r24
            goto L3d
        L2d7:
            r24 = r0
            r2 = r1
            r32 = r7
            r26 = r9
            r25 = r10
            r29 = r14
            if (r29 == 0) goto L2fd
            r2.K(r15, r4, r4)
            J.E0 r0 = r2.f2049F
            r0.m()
            int r0 = r2.h0(r4)
            int r7 = r32 + r0
            r2.f2069j = r7
            int r9 = r26 + r0
            r2.f2070k = r9
            r0 = r25
            r2.f2071l = r0
            goto L300
        L2fd:
            r33.P()
        L300:
            r2.f2059P = r8
            r0 = r24
            r2.E = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: J.C0127p.H():void");
    }

    public final void I() {
        M(this.f2049F.f1853g);
        C0154b c0154b = this.f2055L;
        c0154b.d(false);
        C0127p c0127p = c0154b.f2341a;
        E0 e4 = c0127p.f2049F;
        if (e4.f1849c > 0) {
            int i4 = e4.f1855i;
            O o4 = c0154b.f2344d;
            int i5 = o4.f1925b;
            if ((i5 > 0 ? o4.f1924a[i5 - 1] : -2) != i4) {
                if (!c0154b.f2343c && c0154b.f2345e) {
                    c0154b.d(false);
                    C0153a c0153a = c0154b.f2342b;
                    c0153a.getClass();
                    c0153a.f2340p.i0(K.l.f2363c);
                    c0154b.f2343c = true;
                }
                if (i4 > 0) {
                    C0101c c0101cA = e4.a(i4);
                    o4.b(i4);
                    c0154b.d(false);
                    C0153a c0153a2 = c0154b.f2342b;
                    c0153a2.getClass();
                    K.k kVar = K.k.f2362c;
                    K.D d4 = c0153a2.f2340p;
                    d4.j0(kVar);
                    p3.d.Q(d4, 0, c0101cA);
                    int i6 = d4.f2338v;
                    int i7 = kVar.f2330a;
                    int iC0 = K.D.c0(d4, i7);
                    int i8 = kVar.f2331b;
                    if (i6 != iC0 || d4.f2339w != K.D.c0(d4, i8)) {
                        StringBuilder sb = new StringBuilder();
                        int i9 = 0;
                        for (int i10 = 0; i10 < i7; i10++) {
                            if (((1 << i10) & d4.f2338v) != 0) {
                                if (i9 > 0) {
                                    sb.append(", ");
                                }
                                sb.append(kVar.b(i10));
                                i9++;
                            }
                        }
                        String string = sb.toString();
                        StringBuilder sbO = B.j.o(string, "StringBuilder().apply(builderAction).toString()");
                        int i11 = 0;
                        for (int i12 = 0; i12 < i8; i12++) {
                            if (((1 << i12) & d4.f2339w) != 0) {
                                if (i9 > 0) {
                                    sbO.append(", ");
                                }
                                sbO.append(kVar.c(i12));
                                i11++;
                            }
                        }
                        String string2 = sbO.toString();
                        E2.l.d("StringBuilder().apply(builderAction).toString()", string2);
                        StringBuilder sb2 = new StringBuilder("Error while pushing ");
                        sb2.append(kVar);
                        sb2.append(". Not all arguments were provided. Missing ");
                        B.j.x(sb2, i9, " int arguments (", string, ") and ");
                        B.j.z(sb2, i11, " object arguments (", string2, ").");
                        throw null;
                    }
                    c0154b.f2343c = true;
                }
            }
        }
        C0153a c0153a3 = c0154b.f2342b;
        c0153a3.getClass();
        c0153a3.f2340p.i0(K.s.f2374c);
        int i13 = c0154b.f2346f;
        E0 e5 = c0127p.f2049F;
        c0154b.f2346f = e5.f1848b[(e5.f1853g * 5) + 3] + i13;
    }

    public final void J(InterfaceC0124n0 interfaceC0124n0) {
        A.G g4 = this.f2080u;
        if (g4 == null) {
            g4 = new A.G(9);
            this.f2080u = g4;
        }
        ((SparseArray) g4.f30e).put(this.f2049F.f1853g, interfaceC0124n0);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0004  */
    public final void K(int i4, int i5, int i6) {
        int[] iArr;
        E0 e4 = this.f2049F;
        if (i4 == i5) {
            i6 = i4;
        } else if (i4 != i6 && i5 != i6) {
            int[] iArr2 = e4.f1848b;
            int i7 = iArr2[(i4 * 5) + 2];
            if (i7 == i5) {
                i6 = i5;
            } else {
                int i8 = iArr2[(i5 * 5) + 2];
                if (i8 == i4) {
                    i6 = i4;
                } else if (i7 == i8) {
                    i6 = i7;
                } else {
                    int iS = i4;
                    int i9 = 0;
                    while (true) {
                        iArr = e4.f1848b;
                        if (iS <= 0 || iS == i6) {
                            break;
                        }
                        iS = C0103d.s(iArr, iS);
                        i9++;
                    }
                    int iS2 = i5;
                    int i10 = 0;
                    while (iS2 > 0 && iS2 != i6) {
                        iS2 = C0103d.s(iArr, iS2);
                        i10++;
                    }
                    int i11 = i9 - i10;
                    int i12 = i4;
                    for (int i13 = 0; i13 < i11; i13++) {
                        i12 = iArr2[(i12 * 5) + 2];
                    }
                    int i14 = i10 - i9;
                    int i15 = i5;
                    for (int i16 = 0; i16 < i14; i16++) {
                        i15 = iArr2[(i15 * 5) + 2];
                    }
                    i6 = i12;
                    for (int i17 = i15; i6 != i17; i17 = iArr2[(i17 * 5) + 2]) {
                        i6 = iArr2[(i6 * 5) + 2];
                    }
                }
            }
        }
        while (i4 > 0 && i4 != i6) {
            if (C0103d.p(e4.f1848b, i4)) {
                this.f2055L.a();
            }
            i4 = e4.f1848b[(i4 * 5) + 2];
        }
        p(i5, i6);
    }

    public final Object L() {
        boolean z3 = this.f2058O;
        W w3 = C0119l.f2024a;
        if (z3) {
            if (!this.f2076q) {
                return w3;
            }
            C0103d.y("A call to createNode(), emitNode() or useNode() expected");
            throw null;
        }
        Object objH = this.f2049F.h();
        if (!this.f2083x || (objH instanceof C0121m)) {
            return objH instanceof B0 ? ((B0) objH).f1831a : objH;
        }
        return w3;
    }

    public final void M(int i4) {
        N(i4, 0, this, false);
        this.f2055L.c();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0090  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00da  */
    public final void O() {
        int iRotateLeft;
        int iHashCode;
        int iHashCode2;
        if (this.f2077r.isEmpty()) {
            this.f2070k = this.f2049F.l() + this.f2070k;
            return;
        }
        E0 e4 = this.f2049F;
        int iF = e4.f();
        int i4 = e4.f1853g;
        int i5 = e4.f1854h;
        int[] iArr = e4.f1848b;
        Object objJ = i4 < i5 ? e4.j(iArr, i4) : null;
        Object objE = e4.e();
        int i6 = this.f2071l;
        W w3 = C0119l.f2024a;
        if (objJ == null) {
            if (objE == null || iF != 207 || objE.equals(w3)) {
                iRotateLeft = Integer.rotateLeft(Integer.rotateLeft(this.f2059P, 3) ^ iF, 3) ^ i6;
            } else {
                this.f2059P = Integer.rotateLeft(objE.hashCode() ^ Integer.rotateLeft(this.f2059P, 3), 3) ^ i6;
            }
            U(null, C0103d.p(iArr, e4.f1853g));
            H();
            e4.d();
            if (objJ != null) {
                if (objJ instanceof Enum) {
                    iHashCode = ((Enum) objJ).ordinal();
                } else {
                    iHashCode = objJ.hashCode();
                }
                iHashCode2 = Integer.hashCode(iHashCode) ^ Integer.rotateRight(this.f2059P, 3);
            } else {
                if (objE == null && iF == 207 && !objE.equals(w3)) {
                    this.f2059P = Integer.rotateRight(Integer.hashCode(objE.hashCode()) ^ Integer.rotateRight(this.f2059P ^ i6, 3), 3);
                    return;
                }
                iHashCode2 = Integer.rotateRight(this.f2059P ^ i6, 3) ^ Integer.hashCode(iF);
            }
            this.f2059P = Integer.rotateRight(iHashCode2, 3);
        }
        iRotateLeft = Integer.rotateLeft((objJ instanceof Enum ? ((Enum) objJ).ordinal() : objJ.hashCode()) ^ Integer.rotateLeft(this.f2059P, 3), 3);
        this.f2059P = iRotateLeft;
        U(null, C0103d.p(iArr, e4.f1853g));
        H();
        e4.d();
        if (objJ != null) {
            if (objE == null) {
            }
            iHashCode2 = Integer.rotateRight(this.f2059P ^ i6, 3) ^ Integer.hashCode(iF);
        } else {
            if (objJ instanceof Enum) {
                iHashCode = ((Enum) objJ).ordinal();
            } else {
                iHashCode = objJ.hashCode();
            }
            iHashCode2 = Integer.hashCode(iHashCode) ^ Integer.rotateRight(this.f2059P, 3);
        }
        this.f2059P = Integer.rotateRight(iHashCode2, 3);
    }

    public final void P() {
        E0 e4 = this.f2049F;
        int i4 = e4.f1855i;
        this.f2070k = i4 >= 0 ? C0103d.r(e4.f1848b, i4) : 0;
        this.f2049F.m();
    }

    public final void Q() {
        if (this.f2070k != 0) {
            C0103d.y("No nodes can be emitted before calling skipAndEndGroup");
            throw null;
        }
        C0133s0 c0133s0Z = z();
        if (c0133s0Z != null) {
            c0133s0Z.f2098a |= 16;
        }
        if (this.f2077r.isEmpty()) {
            P();
        } else {
            H();
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0204 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x0206 A[LOOP:1: B:108:0x01c1->B:123:0x0206, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:216:0x0422  */
    /* JADX WARN: Code duplicated, block: B:219:0x043e  */
    /* JADX WARN: Code duplicated, block: B:21:0x0063  */
    /* JADX WARN: Code duplicated, block: B:220:0x0443 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:221:0x0445 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:222:0x0447  */
    /* JADX WARN: Code duplicated, block: B:224:0x044d  */
    /* JADX WARN: Code duplicated, block: B:226:0x0450  */
    /* JADX WARN: Code duplicated, block: B:230:0x0481  */
    /* JADX WARN: Code duplicated, block: B:231:0x0483  */
    /* JADX WARN: Code duplicated, block: B:233:0x0489 A[PHI: r0
      0x0489: PHI (r0v1 J.p) = (r0v0 J.p), (r0v3 J.p) binds: [B:74:0x0136, B:213:0x0409] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:242:0x027a A[EDGE_INSN: B:242:0x027a->B:152:0x027a BREAK  A[LOOP:1: B:108:0x01c1->B:123:0x0206], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Code duplicated, block: B:25:0x006d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0074  */
    /* JADX WARN: Code duplicated, block: B:30:0x0081  */
    /* JADX WARN: Code duplicated, block: B:31:0x0085 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0087 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0089  */
    /* JADX WARN: Code duplicated, block: B:35:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0090  */
    /* JADX WARN: Code duplicated, block: B:40:0x0098  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:67:0x0103  */
    /* JADX WARN: Code duplicated, block: B:69:0x0115  */
    /* JADX WARN: Code duplicated, block: B:70:0x0117  */
    /* JADX WARN: Code duplicated, block: B:75:0x0138 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x013a  */
    /* JADX WARN: Code duplicated, block: B:77:0x0144  */
    /* JADX WARN: Code duplicated, block: B:80:0x0158  */
    /* JADX WARN: Code duplicated, block: B:89:0x0177  */
    /* JADX WARN: Code duplicated, block: B:91:0x0181  */
    public final void R(int i4, int i5, Object obj, Object obj2) {
        int iRotateLeft;
        boolean z3;
        boolean z4;
        C0122m0 c0122m0;
        C0122m0 c0122m1;
        Object objValueOf;
        p041l.A a3;
        Object objE;
        Object objRemove;
        ArrayList arrayList;
        p041l.s sVar;
        int i6;
        H0 h4;
        int i7;
        int i8;
        int i9;
        int i10;
        E0 e4;
        ArrayList arrayList2;
        int i11;
        int[] iArr;
        int iR;
        H0 h5;
        int i12;
        C0122m0 c0122m2;
        C0127p c0127p = this;
        Object obj3 = obj;
        if (c0127p.f2076q) {
            C0103d.y("A call to createNode(), emitNode() or useNode() expected");
            throw null;
        }
        int i13 = c0127p.f2071l;
        W w3 = C0119l.f2024a;
        if (obj3 == null) {
            if (obj2 == null || i4 != 207 || obj2.equals(w3)) {
                iRotateLeft = i13 ^ Integer.rotateLeft(Integer.rotateLeft(c0127p.f2059P, 3) ^ i4, 3);
            } else {
                c0127p.f2059P = i13 ^ Integer.rotateLeft(obj2.hashCode() ^ Integer.rotateLeft(c0127p.f2059P, 3), 3);
            }
            if (obj3 == null) {
                c0127p.f2071l++;
            }
            if (i5 != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (c0127p.f2058O) {
                c0127p.f2049F.f1857k++;
                h5 = c0127p.f2051H;
                i12 = h5.f1903t;
                if (z3) {
                    h5.I(i4, w3, w3, true);
                } else if (obj2 != null) {
                    if (obj3 == null) {
                        obj3 = w3;
                    }
                    h5.I(i4, obj3, obj2, false);
                } else {
                    if (obj3 == null) {
                        obj3 = w3;
                    }
                    h5.I(i4, obj3, w3, false);
                }
                c0122m2 = c0127p.f2068i;
                if (c0122m2 != null) {
                    int i14 = (-2) - i12;
                    S s3 = new S(i4, i14, -1, -1);
                    c0122m2.f2033e.i(i14, new L(-1, c0127p.f2069j - c0122m2.f2030b, 0));
                    c0122m2.f2032d.add(s3);
                }
                c0127p.w(z3, null);
                return;
            }
            if (i5 != 1 && c0127p.f2083x) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (c0127p.f2068i == null) {
                int iF = c0127p.f2049F.f();
                if (z4 && iF == i4) {
                    E0 e5 = c0127p.f2049F;
                    int i15 = e5.f1853g;
                    if (E2.l.a(obj3, i15 < e5.f1854h ? e5.j(e5.f1848b, i15) : null)) {
                        c0127p.U(obj2, z3);
                    } else {
                        e4 = c0127p.f2049F;
                        e4.getClass();
                        arrayList2 = new ArrayList();
                        if (e4.f1857k <= 0) {
                            i11 = e4.f1853g;
                            while (i11 < e4.f1854h) {
                                int i16 = i11 * 5;
                                iArr = e4.f1848b;
                                int i17 = iArr[i16];
                                Object objJ = e4.j(iArr, i11);
                                if (C0103d.p(iArr, i11)) {
                                    iR = 1;
                                } else {
                                    iR = C0103d.r(iArr, i11);
                                }
                                arrayList2.add(new S(i17, i11, iR, objJ));
                                i11 += iArr[i16 + 3];
                            }
                        }
                        c0127p.f2068i = new C0122m0(c0127p.f2069j, arrayList2);
                    }
                } else {
                    e4 = c0127p.f2049F;
                    e4.getClass();
                    arrayList2 = new ArrayList();
                    if (e4.f1857k <= 0) {
                        i11 = e4.f1853g;
                        while (i11 < e4.f1854h) {
                            int i18 = i11 * 5;
                            iArr = e4.f1848b;
                            int i19 = iArr[i18];
                            Object objJ2 = e4.j(iArr, i11);
                            if (C0103d.p(iArr, i11)) {
                                iR = 1;
                            } else {
                                iR = C0103d.r(iArr, i11);
                            }
                            arrayList2.add(new S(i19, i11, iR, objJ2));
                            i11 += iArr[i18 + 3];
                        }
                    }
                    c0127p.f2068i = new C0122m0(c0127p.f2069j, arrayList2);
                }
            }
            c0122m0 = c0127p.f2068i;
            if (c0122m0 == null) {
                c0122m1 = null;
            } else {
                if (obj3 != null) {
                    objValueOf = new Q(Integer.valueOf(i4), obj3);
                } else {
                    objValueOf = Integer.valueOf(i4);
                }
                a3 = ((C0100b0) c0122m0.f2034f.getValue()).f1988a;
                objE = a3.e(objValueOf);
                if (objE != null) {
                    if ((objE instanceof List) || ((objE instanceof F2.a) && !(objE instanceof F2.c))) {
                        a3.g(objValueOf);
                        objRemove = objE;
                    } else {
                        List listB = E2.A.b(objE);
                        objRemove = listB.remove(0);
                        if (listB.isEmpty()) {
                            a3.g(objValueOf);
                        }
                    }
                    E2.l.c("null cannot be cast to non-null type V of androidx.compose.runtime.MutableScatterMultiMap.pop_impl$lambda$1", objRemove);
                } else {
                    objRemove = null;
                }
                S s4 = (S) objRemove;
                arrayList = c0122m0.f2032d;
                sVar = c0122m0.f2033e;
                i6 = c0122m0.f2030b;
                if (!z4 || s4 == null) {
                    c0127p.f2049F.f1857k++;
                    c0127p.f2058O = true;
                    c0127p.f2053J = null;
                    if (c0127p.f2051H.f1906w) {
                        H0 h0I = c0127p.f2050G.i();
                        c0127p.f2051H = h0I;
                        h0I.D();
                        c0127p.f2052I = false;
                        c0127p.f2053J = null;
                    }
                    c0127p.f2051H.d();
                    h4 = c0127p.f2051H;
                    int i20 = h4.f1903t;
                    if (z3) {
                        h4.I(i4, w3, w3, true);
                    } else if (obj2 != null) {
                        if (obj3 == null) {
                            obj3 = w3;
                        }
                        h4.I(i4, obj3, obj2, false);
                    } else {
                        if (obj3 == null) {
                            obj3 = w3;
                        }
                        h4.I(i4, obj3, w3, false);
                    }
                    c0127p.f2056M = c0127p.f2051H.b(i20);
                    int i21 = (-2) - i20;
                    S s5 = new S(i4, i21, -1, -1);
                    sVar.i(i21, new L(-1, c0127p.f2069j - i6, 0));
                    arrayList.add(s5);
                    ArrayList arrayList3 = new ArrayList();
                    if (z3) {
                        i7 = 0;
                    } else {
                        i7 = c0127p.f2069j;
                    }
                    c0122m1 = new C0122m0(i7, arrayList3);
                } else {
                    arrayList.add(s4);
                    int i22 = s4.f1947c;
                    L l4 = (L) sVar.f(i22);
                    c0127p.f2069j = (l4 != null ? l4.f1913b : -1) + i6;
                    L l5 = (L) sVar.f(i22);
                    int i23 = l5 != null ? l5.f1912a : -1;
                    int i24 = c0122m0.f2031c;
                    int i25 = i23 - i24;
                    char c4 = 7;
                    int i26 = 8;
                    if (i23 <= i24) {
                        i8 = i25;
                        if (i24 > i23) {
                            Object[] objArr = sVar.f8780c;
                            long[] jArr = sVar.f8778a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i27 = 0;
                                while (true) {
                                    long j4 = jArr[i27];
                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i28 = 8 - ((~(i27 - length)) >>> 31);
                                        int i29 = 0;
                                        while (i29 < i28) {
                                            if ((j4 & 255) < 128) {
                                                L l6 = (L) objArr[(i27 << 3) + i29];
                                                int i30 = l6.f1912a;
                                                if (i30 == i23) {
                                                    l6.f1912a = i24;
                                                } else if (i23 + 1 <= i30 && i30 < i24) {
                                                    l6.f1912a = i30 - 1;
                                                }
                                                i10 = 8;
                                            } else {
                                                i10 = i26;
                                            }
                                            j4 >>= i10;
                                            i29++;
                                            i26 = i10;
                                        }
                                        i9 = i26;
                                        if (i28 != i9) {
                                            break;
                                        }
                                    } else {
                                        i9 = i26;
                                    }
                                    if (i27 == length) {
                                        break;
                                    }
                                    i27++;
                                    i26 = i9;
                                }
                            }
                        }
                    } else {
                        Object[] objArr2 = sVar.f8780c;
                        long[] jArr2 = sVar.f8778a;
                        int length2 = jArr2.length - 2;
                        if (length2 >= 0) {
                            int i31 = 0;
                            while (true) {
                                long j5 = jArr2[i31];
                                i8 = i25;
                                if ((((~j5) << c4) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i32 = 8 - ((~(i31 - length2)) >>> 31);
                                    for (int i33 = 0; i33 < i32; i33++) {
                                        if ((j5 & 255) < 128) {
                                            L l7 = (L) objArr2[(i31 << 3) + i33];
                                            int i34 = l7.f1912a;
                                            if (i34 == i23) {
                                                l7.f1912a = i24;
                                            } else if (i24 <= i34 && i34 < i23) {
                                                l7.f1912a = i34 + 1;
                                            }
                                        }
                                        j5 >>= 8;
                                    }
                                    if (i32 != 8) {
                                        break;
                                    }
                                    if (i31 != length2) {
                                        break;
                                    }
                                    i31++;
                                    i25 = i8;
                                    c4 = 7;
                                } else if (i31 != length2) {
                                    break;
                                    break;
                                } else {
                                    i31++;
                                    i25 = i8;
                                    c4 = 7;
                                }
                            }
                        } else {
                            i8 = i25;
                        }
                    }
                    C0154b c0154b = c0127p.f2055L;
                    int i35 = c0154b.f2346f;
                    C0127p c0127p2 = c0154b.f2341a;
                    c0154b.f2346f = (i22 - c0127p2.f2049F.f1853g) + i35;
                    c0127p.f2049F.k(i22);
                    if (i8 > 0) {
                        c0154b.d(false);
                        E0 e6 = c0127p2.f2049F;
                        if (e6.f1849c > 0) {
                            int i36 = e6.f1855i;
                            O o4 = c0154b.f2344d;
                            int i37 = o4.f1925b;
                            if ((i37 > 0 ? o4.f1924a[i37 - 1] : -2) != i36) {
                                if (!c0154b.f2343c && c0154b.f2345e) {
                                    c0154b.d(false);
                                    C0153a c0153a = c0154b.f2342b;
                                    c0153a.getClass();
                                    c0153a.f2340p.i0(K.l.f2363c);
                                    c0154b.f2343c = true;
                                }
                                if (i36 > 0) {
                                    C0101c c0101cA = e6.a(i36);
                                    o4.b(i36);
                                    c0154b.d(false);
                                    C0153a c0153a2 = c0154b.f2342b;
                                    c0153a2.getClass();
                                    K.k kVar = K.k.f2362c;
                                    K.D d4 = c0153a2.f2340p;
                                    d4.j0(kVar);
                                    p3.d.Q(d4, 0, c0101cA);
                                    int i38 = d4.f2338v;
                                    int i39 = kVar.f2330a;
                                    int iC0 = K.D.c0(d4, i39);
                                    int i40 = kVar.f2331b;
                                    if (i38 != iC0 || d4.f2339w != K.D.c0(d4, i40)) {
                                        int i41 = 1;
                                        StringBuilder sb = new StringBuilder();
                                        int i42 = 0;
                                        int i43 = 0;
                                        while (i42 < i39) {
                                            if (((i41 << i42) & d4.f2338v) != 0) {
                                                if (i43 > 0) {
                                                    sb.append(", ");
                                                }
                                                sb.append(kVar.b(i42));
                                                i43++;
                                            }
                                            i42++;
                                            i41 = 1;
                                        }
                                        String string = sb.toString();
                                        StringBuilder sbO = B.j.o(string, "StringBuilder().apply(builderAction).toString()");
                                        int i44 = 0;
                                        int i45 = 0;
                                        while (i44 < i40) {
                                            int i46 = i40;
                                            if (((1 << i44) & d4.f2339w) != 0) {
                                                if (i43 > 0) {
                                                    sbO.append(", ");
                                                }
                                                sbO.append(kVar.c(i44));
                                                i45++;
                                            }
                                            i44++;
                                            i40 = i46;
                                        }
                                        String string2 = sbO.toString();
                                        E2.l.d("StringBuilder().apply(builderAction).toString()", string2);
                                        StringBuilder sb2 = new StringBuilder("Error while pushing ");
                                        sb2.append(kVar);
                                        sb2.append(". Not all arguments were provided. Missing ");
                                        B.j.x(sb2, i43, " int arguments (", string, ") and ");
                                        B.j.z(sb2, i45, " object arguments (", string2, ").");
                                        throw null;
                                    }
                                    c0154b.f2343c = true;
                                }
                            }
                        }
                        C0153a c0153a3 = c0154b.f2342b;
                        c0153a3.getClass();
                        K.p pVar = K.p.f2371c;
                        K.D d5 = c0153a3.f2340p;
                        d5.j0(pVar);
                        p3.d.P(d5, 0, i8);
                        int i47 = d5.f2338v;
                        int i48 = pVar.f2330a;
                        int iC1 = K.D.c0(d5, i48);
                        int i49 = pVar.f2331b;
                        if (i47 != iC1 || d5.f2339w != K.D.c0(d5, i49)) {
                            StringBuilder sb3 = new StringBuilder();
                            int i50 = 0;
                            for (int i51 = 0; i51 < i48; i51++) {
                                if (((1 << i51) & d5.f2338v) != 0) {
                                    if (i50 > 0) {
                                        sb3.append(", ");
                                    }
                                    sb3.append(pVar.b(i51));
                                    i50++;
                                }
                            }
                            String string3 = sb3.toString();
                            StringBuilder sbO2 = B.j.o(string3, "StringBuilder().apply(builderAction).toString()");
                            int i52 = 0;
                            int i53 = 0;
                            while (i52 < i49) {
                                int i54 = i49;
                                if (((1 << i52) & d5.f2339w) != 0) {
                                    if (i50 > 0) {
                                        sbO2.append(", ");
                                    }
                                    sbO2.append(pVar.c(i52));
                                    i53++;
                                }
                                i52++;
                                i49 = i54;
                            }
                            String string4 = sbO2.toString();
                            E2.l.d("StringBuilder().apply(builderAction).toString()", string4);
                            StringBuilder sb4 = new StringBuilder("Error while pushing ");
                            sb4.append(pVar);
                            sb4.append(". Not all arguments were provided. Missing ");
                            B.j.x(sb4, i50, " int arguments (", string3, ") and ");
                            B.j.z(sb4, i53, " object arguments (", string4, ").");
                            throw null;
                        }
                    }
                    c0127p = this;
                    c0127p.U(obj2, z3);
                    c0122m1 = null;
                }
            }
            c0127p.w(z3, c0122m1);
        }
        iRotateLeft = Integer.rotateLeft((obj3 instanceof Enum ? ((Enum) obj3).ordinal() : obj.hashCode()) ^ Integer.rotateLeft(c0127p.f2059P, 3), 3);
        c0127p.f2059P = iRotateLeft;
        if (obj3 == null) {
            c0127p.f2071l++;
        }
        if (i5 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (c0127p.f2058O) {
            c0127p.f2049F.f1857k++;
            h5 = c0127p.f2051H;
            i12 = h5.f1903t;
            if (z3) {
                h5.I(i4, w3, w3, true);
            } else if (obj2 != null) {
                if (obj3 == null) {
                    obj3 = w3;
                }
                h5.I(i4, obj3, obj2, false);
            } else {
                if (obj3 == null) {
                    obj3 = w3;
                }
                h5.I(i4, obj3, w3, false);
            }
            c0122m2 = c0127p.f2068i;
            if (c0122m2 != null) {
                int i110 = (-2) - i12;
                S s6 = new S(i4, i110, -1, -1);
                c0122m2.f2033e.i(i110, new L(-1, c0127p.f2069j - c0122m2.f2030b, 0));
                c0122m2.f2032d.add(s6);
            }
            c0127p.w(z3, null);
            return;
        }
        if (i5 != 1) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (c0127p.f2068i == null) {
            int iF2 = c0127p.f2049F.f();
            if (z4) {
                e4 = c0127p.f2049F;
                e4.getClass();
                arrayList2 = new ArrayList();
                if (e4.f1857k <= 0) {
                    i11 = e4.f1853g;
                    while (i11 < e4.f1854h) {
                        int i111 = i11 * 5;
                        iArr = e4.f1848b;
                        int i112 = iArr[i111];
                        Object objJ3 = e4.j(iArr, i11);
                        if (C0103d.p(iArr, i11)) {
                            iR = 1;
                        } else {
                            iR = C0103d.r(iArr, i11);
                        }
                        arrayList2.add(new S(i112, i11, iR, objJ3));
                        i11 += iArr[i111 + 3];
                    }
                }
                c0127p.f2068i = new C0122m0(c0127p.f2069j, arrayList2);
            } else {
                e4 = c0127p.f2049F;
                e4.getClass();
                arrayList2 = new ArrayList();
                if (e4.f1857k <= 0) {
                    i11 = e4.f1853g;
                    while (i11 < e4.f1854h) {
                        int i113 = i11 * 5;
                        iArr = e4.f1848b;
                        int i114 = iArr[i113];
                        Object objJ4 = e4.j(iArr, i11);
                        if (C0103d.p(iArr, i11)) {
                            iR = 1;
                        } else {
                            iR = C0103d.r(iArr, i11);
                        }
                        arrayList2.add(new S(i114, i11, iR, objJ4));
                        i11 += iArr[i113 + 3];
                    }
                }
                c0127p.f2068i = new C0122m0(c0127p.f2069j, arrayList2);
            }
        }
        c0122m0 = c0127p.f2068i;
        if (c0122m0 == null) {
            c0122m1 = null;
        } else {
            if (obj3 != null) {
                objValueOf = new Q(Integer.valueOf(i4), obj3);
            } else {
                objValueOf = Integer.valueOf(i4);
            }
            a3 = ((C0100b0) c0122m0.f2034f.getValue()).f1988a;
            objE = a3.e(objValueOf);
            if (objE != null) {
                if (objE instanceof List) {
                    a3.g(objValueOf);
                    objRemove = objE;
                } else {
                    a3.g(objValueOf);
                    objRemove = objE;
                }
                E2.l.c("null cannot be cast to non-null type V of androidx.compose.runtime.MutableScatterMultiMap.pop_impl$lambda$1", objRemove);
            } else {
                objRemove = null;
            }
            S s7 = (S) objRemove;
            arrayList = c0122m0.f2032d;
            sVar = c0122m0.f2033e;
            i6 = c0122m0.f2030b;
            if (z4) {
            }
            c0127p.f2049F.f1857k++;
            c0127p.f2058O = true;
            c0127p.f2053J = null;
            if (c0127p.f2051H.f1906w) {
                H0 h0I2 = c0127p.f2050G.i();
                c0127p.f2051H = h0I2;
                h0I2.D();
                c0127p.f2052I = false;
                c0127p.f2053J = null;
            }
            c0127p.f2051H.d();
            h4 = c0127p.f2051H;
            int i210 = h4.f1903t;
            if (z3) {
                h4.I(i4, w3, w3, true);
            } else if (obj2 != null) {
                if (obj3 == null) {
                    obj3 = w3;
                }
                h4.I(i4, obj3, obj2, false);
            } else {
                if (obj3 == null) {
                    obj3 = w3;
                }
                h4.I(i4, obj3, w3, false);
            }
            c0127p.f2056M = c0127p.f2051H.b(i210);
            int i211 = (-2) - i210;
            S s8 = new S(i4, i211, -1, -1);
            sVar.i(i211, new L(-1, c0127p.f2069j - i6, 0));
            arrayList.add(s8);
            ArrayList arrayList4 = new ArrayList();
            if (z3) {
                i7 = 0;
            } else {
                i7 = c0127p.f2069j;
            }
            c0122m1 = new C0122m0(i7, arrayList4);
        }
        c0127p.w(z3, c0122m1);
    }

    public final void S() {
        R(-127, 0, null, null);
    }

    public final void T(int i4, C0104d0 c0104d0) {
        R(i4, 0, c0104d0, null);
    }

    public final void U(Object obj, boolean z3) {
        if (z3) {
            E0 e4 = this.f2049F;
            if (e4.f1857k <= 0) {
                if (C0103d.p(e4.f1848b, e4.f1853g)) {
                    e4.n();
                    return;
                } else {
                    C0103d.X("Expected a node group");
                    throw null;
                }
            }
            return;
        }
        if (obj != null && this.f2049F.e() != obj) {
            C0154b c0154b = this.f2055L;
            c0154b.getClass();
            c0154b.d(false);
            C0153a c0153a = c0154b.f2342b;
            c0153a.getClass();
            K.y yVar = K.y.f2380c;
            K.D d4 = c0153a.f2340p;
            d4.j0(yVar);
            p3.d.Q(d4, 0, obj);
            int i4 = d4.f2338v;
            int i5 = yVar.f2330a;
            int iC0 = K.D.c0(d4, i5);
            int i6 = yVar.f2331b;
            if (i4 != iC0 || d4.f2339w != K.D.c0(d4, i6)) {
                StringBuilder sb = new StringBuilder();
                int i7 = 0;
                for (int i8 = 0; i8 < i5; i8++) {
                    if (((1 << i8) & d4.f2338v) != 0) {
                        if (i7 > 0) {
                            sb.append(", ");
                        }
                        sb.append(yVar.b(i8));
                        i7++;
                    }
                }
                String string = sb.toString();
                StringBuilder sbO = B.j.o(string, "StringBuilder().apply(builderAction).toString()");
                int i9 = 0;
                for (int i10 = 0; i10 < i6; i10++) {
                    if (((1 << i10) & d4.f2339w) != 0) {
                        if (i7 > 0) {
                            sbO.append(", ");
                        }
                        sbO.append(yVar.c(i10));
                        i9++;
                    }
                }
                String string2 = sbO.toString();
                E2.l.d("StringBuilder().apply(builderAction).toString()", string2);
                StringBuilder sb2 = new StringBuilder("Error while pushing ");
                sb2.append(yVar);
                sb2.append(". Not all arguments were provided. Missing ");
                B.j.x(sb2, i7, " int arguments (", string, ") and ");
                B.j.z(sb2, i9, " object arguments (", string2, ").");
                throw null;
            }
        }
        this.f2049F.n();
    }

    public final void V(int i4) {
        int i5;
        int i6;
        if (this.f2068i != null) {
            R(i4, 0, null, null);
            return;
        }
        if (this.f2076q) {
            C0103d.y("A call to createNode(), emitNode() or useNode() expected");
            throw null;
        }
        this.f2059P = this.f2071l ^ Integer.rotateLeft(Integer.rotateLeft(this.f2059P, 3) ^ i4, 3);
        this.f2071l++;
        E0 e4 = this.f2049F;
        boolean z3 = this.f2058O;
        W w3 = C0119l.f2024a;
        if (z3) {
            e4.f1857k++;
            this.f2051H.I(i4, w3, w3, false);
            w(false, null);
            return;
        }
        if (e4.f() == i4 && ((i6 = e4.f1853g) >= e4.f1854h || !C0103d.o(e4.f1848b, i6))) {
            e4.n();
            w(false, null);
            return;
        }
        if (e4.f1857k <= 0 && (i5 = e4.f1853g) != e4.f1854h) {
            int i7 = this.f2069j;
            I();
            this.f2055L.e(i7, e4.l());
            C0103d.t(this.f2077r, i5, e4.f1853g);
        }
        e4.f1857k++;
        this.f2058O = true;
        this.f2053J = null;
        if (this.f2051H.f1906w) {
            H0 h0I = this.f2050G.i();
            this.f2051H = h0I;
            h0I.D();
            this.f2052I = false;
            this.f2053J = null;
        }
        H0 h4 = this.f2051H;
        h4.d();
        int i8 = h4.f1903t;
        h4.I(i4, w3, w3, false);
        this.f2056M = h4.b(i8);
        w(false, null);
    }

    public final void W(int i4) {
        R(i4, 0, null, null);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0070  */
    public final C0127p X(int i4) {
        C0133s0 c0133s0;
        V(i4);
        boolean z3 = this.f2058O;
        C0136u c0136u = this.f2066g;
        E2.z zVar = this.D;
        if (z3) {
            C0133s0 c0133s1 = new C0133s0(c0136u);
            zVar.f883d.add(c0133s1);
            g0(c0133s1);
            c0133s1.f2102e = this.f2046A;
            c0133s1.f2098a &= -17;
        } else {
            ArrayList arrayList = this.f2077r;
            int iG = C0103d.G(this.f2049F.f1855i, arrayList);
            P p4 = iG >= 0 ? (P) arrayList.remove(iG) : null;
            Object objH = this.f2049F.h();
            if (E2.l.a(objH, C0119l.f2024a)) {
                c0133s0 = new C0133s0(c0136u);
                g0(c0133s0);
            } else {
                E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl", objH);
                c0133s0 = (C0133s0) objH;
            }
            if (p4 == null) {
                int i5 = c0133s0.f2098a;
                boolean z4 = (i5 & 64) != 0;
                if (z4) {
                    c0133s0.f2098a = i5 & (-65);
                }
                if (z4) {
                    c0133s0.f2098a |= 8;
                } else {
                    c0133s0.f2098a &= -9;
                }
            } else {
                c0133s0.f2098a |= 8;
            }
            zVar.f883d.add(c0133s0);
            c0133s0.f2102e = this.f2046A;
            c0133s0.f2098a &= -17;
        }
        return this;
    }

    public final void Y(Object obj) {
        if (!this.f2058O && this.f2049F.f() == 207 && !E2.l.a(this.f2049F.e(), obj) && this.f2084y < 0) {
            this.f2084y = this.f2049F.f1853g;
            this.f2083x = true;
        }
        R(207, 0, null, obj);
    }

    public final void Z() {
        R(125, 2, null, null);
        this.f2076q = true;
    }

    public final void a() {
        j();
        this.f2067h.f883d.clear();
        this.f2072m.f1925b = 0;
        this.f2078s.f1925b = 0;
        this.f2082w.f1925b = 0;
        this.f2080u = null;
        C0155c c0155c = this.f2057N;
        c0155c.f2354q.d0();
        c0155c.f2353p.d0();
        this.f2059P = 0;
        this.f2085z = 0;
        this.f2076q = false;
        this.f2058O = false;
        this.f2083x = false;
        this.E = false;
        this.f2084y = -1;
        E0 e4 = this.f2049F;
        if (!e4.f1852f) {
            e4.c();
        }
        if (this.f2051H.f1906w) {
            return;
        }
        x();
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
    public final void a0() {
        this.f2071l = 0;
        F0 f4 = this.f2062c;
        this.f2049F = f4.h();
        R(100, 0, null, null);
        r rVar = this.f2061b;
        rVar.m();
        this.f2079t = rVar.f();
        this.f2082w.b(this.f2081v ? 1 : 0);
        this.f2081v = g(this.f2079t);
        this.f2053J = null;
        if (!this.f2075p) {
            this.f2075p = rVar.d();
        }
        if (!this.f2047B) {
            this.f2047B = rVar.e();
        }
        Set set = (Set) C0103d.P(this.f2079t, U.b.f3536a);
        if (set != null) {
            set.add(f4);
            rVar.j(set);
        }
        R(rVar.g(), 0, null, null);
    }

    public final void b(Object obj, D2.e eVar) {
        int i4 = 0;
        if (this.f2058O) {
            C0155c c0155c = this.f2057N;
            c0155c.getClass();
            K.z zVar = K.z.f2381c;
            K.D d4 = c0155c.f2353p;
            d4.j0(zVar);
            p3.d.Q(d4, 0, obj);
            E2.l.c("null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>", eVar);
            E2.A.d(2, eVar);
            p3.d.Q(d4, 1, eVar);
            int i5 = d4.f2338v;
            int i6 = zVar.f2330a;
            int iC0 = K.D.c0(d4, i6);
            int i7 = zVar.f2331b;
            if (i5 == iC0 && d4.f2339w == K.D.c0(d4, i7)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i8 = 0;
            while (i8 < i6) {
                int i9 = i6;
                if (((1 << i8) & d4.f2338v) != 0) {
                    if (i4 > 0) {
                        sb.append(", ");
                    }
                    sb.append(zVar.b(i8));
                    i4++;
                }
                i8++;
                i6 = i9;
            }
            String string = sb.toString();
            StringBuilder sbO = B.j.o(string, "StringBuilder().apply(builderAction).toString()");
            int i10 = 0;
            int i11 = 0;
            while (i11 < i7) {
                int i12 = i7;
                if (((1 << i11) & d4.f2339w) != 0) {
                    if (i4 > 0) {
                        sbO.append(", ");
                    }
                    sbO.append(zVar.c(i11));
                    i10++;
                }
                i11++;
                i7 = i12;
            }
            String string2 = sbO.toString();
            E2.l.d("StringBuilder().apply(builderAction).toString()", string2);
            StringBuilder sb2 = new StringBuilder("Error while pushing ");
            sb2.append(zVar);
            sb2.append(". Not all arguments were provided. Missing ");
            B.j.x(sb2, i4, " int arguments (", string, ") and ");
            B.j.z(sb2, i10, " object arguments (", string2, ").");
            throw null;
        }
        C0154b c0154b = this.f2055L;
        c0154b.b();
        C0153a c0153a = c0154b.f2342b;
        c0153a.getClass();
        K.z zVar2 = K.z.f2381c;
        K.D d5 = c0153a.f2340p;
        d5.j0(zVar2);
        int i13 = 0;
        p3.d.Q(d5, 0, obj);
        E2.l.c("null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>", eVar);
        E2.A.d(2, eVar);
        p3.d.Q(d5, 1, eVar);
        int i14 = d5.f2338v;
        int i15 = zVar2.f2330a;
        int iC1 = K.D.c0(d5, i15);
        int i16 = zVar2.f2331b;
        if (i14 == iC1 && d5.f2339w == K.D.c0(d5, i16)) {
            return;
        }
        StringBuilder sb3 = new StringBuilder();
        for (int i17 = 0; i17 < i15; i17++) {
            if (((1 << i17) & d5.f2338v) != 0) {
                if (i13 > 0) {
                    sb3.append(", ");
                }
                sb3.append(zVar2.b(i17));
                i13++;
            }
        }
        String string3 = sb3.toString();
        StringBuilder sbO2 = B.j.o(string3, "StringBuilder().apply(builderAction).toString()");
        int i18 = 0;
        int i19 = 0;
        while (i18 < i16) {
            int i20 = i16;
            if (((1 << i18) & d5.f2339w) != 0) {
                if (i13 > 0) {
                    sbO2.append(", ");
                }
                sbO2.append(zVar2.c(i18));
                i19++;
            }
            i18++;
            i16 = i20;
        }
        String string4 = sbO2.toString();
        E2.l.d("StringBuilder().apply(builderAction).toString()", string4);
        StringBuilder sb4 = new StringBuilder("Error while pushing ");
        sb4.append(zVar2);
        sb4.append(". Not all arguments were provided. Missing ");
        B.j.x(sb4, i13, " int arguments (", string3, ") and ");
        B.j.z(sb4, i19, " object arguments (", string4, ").");
        throw null;
    }

    public final boolean b0(C0133s0 c0133s0, Object obj) {
        C0101c c0101c = c0133s0.f2100c;
        if (c0101c == null) {
            return false;
        }
        int iA = this.f2049F.f1847a.a(c0101c);
        if (!this.E || iA < this.f2049F.f1853g) {
            return false;
        }
        ArrayList arrayList = this.f2077r;
        int iG = C0103d.G(iA, arrayList);
        if (iG < 0) {
            int i4 = -(iG + 1);
            if (!(obj instanceof G)) {
                obj = null;
            }
            arrayList.add(i4, new P(c0133s0, iA, obj));
        } else {
            P p4 = (P) arrayList.get(iG);
            if (obj instanceof G) {
                Object obj2 = p4.f1932c;
                if (obj2 == null) {
                    p4.f1932c = obj;
                } else if (obj2 instanceof p041l.D) {
                    ((p041l.D) obj2).a(obj);
                } else {
                    int i5 = p041l.H.f8723a;
                    p041l.D d4 = new p041l.D(2);
                    d4.f8716b[d4.d(obj2)] = obj2;
                    d4.f8716b[d4.d(obj)] = obj;
                    p4.f1932c = d4;
                }
            } else {
                p4.f1932c = null;
            }
        }
        return true;
    }

    public final boolean c(double d4) {
        Object objE = E();
        if ((objE instanceof Double) && d4 == ((Number) objE).doubleValue()) {
            return false;
        }
        g0(Double.valueOf(d4));
        return true;
    }

    public final void c0(int i4, int i5) {
        if (h0(i4) != i5) {
            if (i4 < 0) {
                p041l.q qVar = this.f2074o;
                if (qVar == null) {
                    qVar = new p041l.q();
                    this.f2074o = qVar;
                }
                qVar.f(i4, i5);
                return;
            }
            int[] iArr = this.f2073n;
            if (iArr == null) {
                int i6 = this.f2049F.f1849c;
                int[] iArr2 = new int[i6];
                Arrays.fill(iArr2, 0, i6, -1);
                this.f2073n = iArr2;
                iArr = iArr2;
            }
            iArr[i4] = i5;
        }
    }

    public final boolean d(float f4) {
        Object objE = E();
        if ((objE instanceof Float) && f4 == ((Number) objE).floatValue()) {
            return false;
        }
        g0(Float.valueOf(f4));
        return true;
    }

    public final void d0(int i4, int i5) {
        int iH0 = h0(i4);
        if (iH0 != i5) {
            int i6 = i5 - iH0;
            E2.z zVar = this.f2067h;
            int size = zVar.f883d.size() - 1;
            while (i4 != -1) {
                int iH1 = h0(i4) + i6;
                c0(i4, iH1);
                for (int i7 = size; -1 < i7; i7--) {
                    C0122m0 c0122m0 = (C0122m0) zVar.f883d.get(i7);
                    if (c0122m0 != null && c0122m0.a(i4, iH1)) {
                        size = i7 - 1;
                        break;
                    }
                }
                if (i4 < 0) {
                    i4 = this.f2049F.f1855i;
                } else if (C0103d.p(this.f2049F.f1848b, i4)) {
                    return;
                } else {
                    i4 = C0103d.s(this.f2049F.f1848b, i4);
                }
            }
        }
    }

    public final boolean e(int i4) {
        Object objE = E();
        if ((objE instanceof Integer) && i4 == ((Number) objE).intValue()) {
            return false;
        }
        g0(Integer.valueOf(i4));
        return true;
    }

    public final R.d e0(InterfaceC0124n0 interfaceC0124n0, R.d dVar) {
        R.d dVar2 = (R.d) interfaceC0124n0;
        dVar2.getClass();
        R.c cVar = new R.c(dVar2);
        cVar.putAll(dVar);
        R.d dVarA = cVar.a();
        T(204, C0103d.f1993d);
        E();
        g0(dVarA);
        E();
        g0(dVar);
        q(false);
        return dVarA;
    }

    public final boolean f(long j4) {
        Object objE = E();
        if ((objE instanceof Long) && j4 == ((Number) objE).longValue()) {
            return false;
        }
        g0(Long.valueOf(j4));
        return true;
    }

    public final void f0(Object obj) {
        int i4;
        E0 e4;
        int i5;
        H0 h4;
        if (obj instanceof A0) {
            C0101c c0101cA = null;
            if (this.f2058O) {
                C0153a c0153a = this.f2055L.f2342b;
                c0153a.getClass();
                K.r rVar = K.r.f2373c;
                K.D d4 = c0153a.f2340p;
                d4.j0(rVar);
                p3.d.Q(d4, 0, (A0) obj);
                int i6 = d4.f2338v;
                int i7 = rVar.f2330a;
                int iC0 = K.D.c0(d4, i7);
                int i8 = rVar.f2331b;
                if (i6 != iC0 || d4.f2339w != K.D.c0(d4, i8)) {
                    StringBuilder sb = new StringBuilder();
                    int i9 = 0;
                    for (int i10 = 0; i10 < i7; i10++) {
                        if (((1 << i10) & d4.f2338v) != 0) {
                            if (i9 > 0) {
                                sb.append(", ");
                            }
                            sb.append(rVar.b(i10));
                            i9++;
                        }
                    }
                    String string = sb.toString();
                    StringBuilder sbO = B.j.o(string, "StringBuilder().apply(builderAction).toString()");
                    int i11 = 0;
                    for (int i12 = 0; i12 < i8; i12++) {
                        if (((1 << i12) & d4.f2339w) != 0) {
                            if (i9 > 0) {
                                sbO.append(", ");
                            }
                            sbO.append(rVar.c(i12));
                            i11++;
                        }
                    }
                    String string2 = sbO.toString();
                    E2.l.d("StringBuilder().apply(builderAction).toString()", string2);
                    StringBuilder sb2 = new StringBuilder("Error while pushing ");
                    sb2.append(rVar);
                    sb2.append(". Not all arguments were provided. Missing ");
                    B.j.x(sb2, i9, " int arguments (", string, ") and ");
                    B.j.z(sb2, i11, " object arguments (", string2, ").");
                    throw null;
                }
            }
            this.f2063d.add(obj);
            A0 a3 = (A0) obj;
            if (this.f2058O) {
                H0 h5 = this.f2051H;
                int i13 = h5.f1903t;
                if (i13 > h5.f1905v + 1) {
                    int i14 = i13 - 1;
                    int iX = h5.x(h5.f1885b, i14);
                    while (true) {
                        i5 = i14;
                        i14 = iX;
                        h4 = this.f2051H;
                        if (i14 == h4.f1905v || i14 < 0) {
                            break;
                        } else {
                            iX = h4.x(h4.f1885b, i14);
                        }
                    }
                    c0101cA = h4.b(i5);
                }
            } else {
                E0 e5 = this.f2049F;
                int i15 = e5.f1853g;
                if (i15 > e5.f1855i + 1) {
                    int i16 = i15 - 1;
                    int i17 = e5.f1848b[(i16 * 5) + 2];
                    while (true) {
                        i4 = i16;
                        i16 = i17;
                        e4 = this.f2049F;
                        if (i16 == e4.f1855i || i16 < 0) {
                            break;
                        } else {
                            i17 = e4.f1848b[(i16 * 5) + 2];
                        }
                    }
                    c0101cA = e4.a(i4);
                }
            }
            B0 b4 = new B0();
            b4.f1831a = a3;
            b4.f1832b = c0101cA;
            obj = b4;
        }
        g0(obj);
    }

    public final boolean g(Object obj) {
        if (E2.l.a(E(), obj)) {
            return false;
        }
        g0(obj);
        return true;
    }

    public final void g0(Object obj) {
        int i4;
        int i5;
        if (this.f2058O) {
            H0 h4 = this.f2051H;
            if (h4.f1897n <= 0 || h4.f1892i == h4.f1894k) {
                h4.y(obj);
                return;
            }
            p041l.s sVar = h4.f1902s;
            if (sVar == null) {
                sVar = new p041l.s();
            }
            h4.f1902s = sVar;
            int i6 = h4.f1905v;
            Object objF = sVar.f(i6);
            if (objF == null) {
                objF = new p041l.y();
                sVar.i(i6, objF);
            }
            ((p041l.y) objF).a(obj);
            return;
        }
        E0 e4 = this.f2049F;
        boolean z3 = e4.f1860n;
        int i7 = 1;
        C0154b c0154b = this.f2055L;
        if (!z3) {
            C0101c c0101cA = e4.a(e4.f1855i);
            C0153a c0153a = c0154b.f2342b;
            c0153a.getClass();
            K.e eVar = K.e.f2356c;
            K.D d4 = c0153a.f2340p;
            d4.j0(eVar);
            int i8 = 0;
            p3.d.Q(d4, 0, c0101cA);
            p3.d.Q(d4, 1, obj);
            int i9 = d4.f2338v;
            int i10 = eVar.f2330a;
            int iC0 = K.D.c0(d4, i10);
            int i11 = eVar.f2331b;
            if (i9 == iC0 && d4.f2339w == K.D.c0(d4, i11)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i12 = 0;
            while (i12 < i10) {
                if (((i7 << i12) & d4.f2338v) != 0) {
                    if (i8 > 0) {
                        sb.append(", ");
                    }
                    sb.append(eVar.b(i12));
                    i8++;
                }
                i12++;
                i7 = 1;
            }
            String string = sb.toString();
            StringBuilder sbO = B.j.o(string, "StringBuilder().apply(builderAction).toString()");
            int i13 = 0;
            int i14 = 0;
            while (i13 < i11) {
                int i15 = i11;
                if (((1 << i13) & d4.f2339w) != 0) {
                    if (i8 > 0) {
                        sbO.append(", ");
                    }
                    sbO.append(eVar.c(i13));
                    i14++;
                }
                i13++;
                i11 = i15;
            }
            String string2 = sbO.toString();
            E2.l.d("StringBuilder().apply(builderAction).toString()", string2);
            StringBuilder sb2 = new StringBuilder("Error while pushing ");
            sb2.append(eVar);
            sb2.append(". Not all arguments were provided. Missing ");
            B.j.x(sb2, i8, " int arguments (", string, ") and ");
            B.j.z(sb2, i14, " object arguments (", string2, ").");
            throw null;
        }
        int iU = (e4.f1858l - C0103d.u(e4.f1848b, e4.f1855i)) - 1;
        if (c0154b.f2341a.f2049F.f1855i - c0154b.f2346f >= 0) {
            c0154b.d(true);
            C0153a c0153a2 = c0154b.f2342b;
            K.m mVar = K.m.f2367g;
            K.D d5 = c0153a2.f2340p;
            d5.j0(mVar);
            p3.d.Q(d5, 0, obj);
            p3.d.P(d5, 0, iU);
            if (d5.f2338v == K.D.c0(d5, 1) && d5.f2339w == K.D.c0(d5, 1)) {
                return;
            }
            StringBuilder sb3 = new StringBuilder();
            if ((d5.f2338v & 1) != 0) {
                sb3.append(mVar.b(0));
                i4 = 1;
            } else {
                i4 = 0;
            }
            String string3 = sb3.toString();
            StringBuilder sbO2 = B.j.o(string3, "StringBuilder().apply(builderAction).toString()");
            if ((d5.f2339w & 1) != 0) {
                if (i4 > 0) {
                    sbO2.append(", ");
                }
                sbO2.append(mVar.c(0));
            } else {
                i7 = 0;
            }
            String string4 = sbO2.toString();
            E2.l.d("StringBuilder().apply(builderAction).toString()", string4);
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(mVar);
            sb4.append(". Not all arguments were provided. Missing ");
            B.j.x(sb4, i4, " int arguments (", string3, ") and ");
            B.j.z(sb4, i7, " object arguments (", string4, ").");
            throw null;
        }
        E0 e5 = this.f2049F;
        C0101c c0101cA2 = e5.a(e5.f1855i);
        C0153a c0153a3 = c0154b.f2342b;
        K.m mVar2 = K.m.f2366f;
        K.D d6 = c0153a3.f2340p;
        d6.j0(mVar2);
        p3.d.Q(d6, 0, obj);
        p3.d.Q(d6, 1, c0101cA2);
        p3.d.P(d6, 0, iU);
        if (d6.f2338v == K.D.c0(d6, 1) && d6.f2339w == K.D.c0(d6, 2)) {
            return;
        }
        StringBuilder sb5 = new StringBuilder();
        if ((d6.f2338v & 1) != 0) {
            sb5.append(mVar2.b(0));
            i5 = 1;
        } else {
            i5 = 0;
        }
        String string5 = sb5.toString();
        StringBuilder sbO3 = B.j.o(string5, "StringBuilder().apply(builderAction).toString()");
        int i16 = 0;
        int i17 = 0;
        for (int i18 = 2; i16 < i18; i18 = 2) {
            if (((1 << i16) & d6.f2339w) != 0) {
                if (i5 > 0) {
                    sbO3.append(", ");
                }
                sbO3.append(mVar2.c(i16));
                i17++;
            }
            i16++;
        }
        String string6 = sbO3.toString();
        E2.l.d("StringBuilder().apply(builderAction).toString()", string6);
        StringBuilder sb6 = new StringBuilder("Error while pushing ");
        sb6.append(mVar2);
        sb6.append(". Not all arguments were provided. Missing ");
        B.j.x(sb6, i5, " int arguments (", string5, ") and ");
        B.j.z(sb6, i17, " object arguments (", string6, ").");
        throw null;
    }

    public final boolean h(boolean z3) {
        Object objE = E();
        if ((objE instanceof Boolean) && z3 == ((Boolean) objE).booleanValue()) {
            return false;
        }
        g0(Boolean.valueOf(z3));
        return true;
    }

    public final int h0(int i4) {
        int i5;
        if (i4 >= 0) {
            int[] iArr = this.f2073n;
            return (iArr == null || (i5 = iArr[i4]) < 0) ? C0103d.r(this.f2049F.f1848b, i4) : i5;
        }
        p041l.q qVar = this.f2074o;
        if (qVar == null || qVar.c(i4) < 0) {
            return 0;
        }
        return qVar.d(i4);
    }

    public final boolean i(Object obj) {
        if (E() == obj) {
            return false;
        }
        g0(obj);
        return true;
    }

    public final void i0() {
        if (!this.f2076q) {
            C0103d.y("A call to createNode(), emitNode() or useNode() expected was not expected");
            throw null;
        }
        this.f2076q = false;
        if (this.f2058O) {
            C0103d.y("useNode() called while inserting");
            throw null;
        }
        E0 e4 = this.f2049F;
        Object objI = e4.i(e4.f1855i);
        C0154b c0154b = this.f2055L;
        c0154b.c();
        c0154b.f2348h.f883d.add(objI);
        if (this.f2083x && (objI instanceof InterfaceC0115j)) {
            c0154b.b();
            C0153a c0153a = c0154b.f2342b;
            c0153a.getClass();
            if (objI instanceof InterfaceC0115j) {
                c0153a.f2340p.i0(K.B.f2329c);
            }
        }
    }

    public final void j() {
        this.f2068i = null;
        this.f2069j = 0;
        this.f2070k = 0;
        this.f2059P = 0;
        this.f2076q = false;
        C0154b c0154b = this.f2055L;
        c0154b.f2343c = false;
        c0154b.f2344d.f1925b = 0;
        c0154b.f2346f = 0;
        this.D.f883d.clear();
        this.f2073n = null;
        this.f2074o = null;
    }

    public final int k(int i4, int i5, int i6, int i7) {
        int iOrdinal;
        Object objB;
        if (i4 == i6) {
            return i7;
        }
        E0 e4 = this.f2049F;
        boolean zO = C0103d.o(e4.f1848b, i4);
        int[] iArr = e4.f1848b;
        if (zO) {
            Object objJ = e4.j(iArr, i4);
            if (objJ != null) {
                iOrdinal = objJ instanceof Enum ? ((Enum) objJ).ordinal() : objJ.hashCode();
            } else {
                iOrdinal = 0;
            }
        } else {
            int iHashCode = iArr[i4 * 5];
            if (iHashCode == 207 && (objB = e4.b(iArr, i4)) != null && !objB.equals(C0119l.f2024a)) {
                iHashCode = objB.hashCode();
            }
            iOrdinal = iHashCode;
        }
        if (iOrdinal == 126665345) {
            return iOrdinal;
        }
        int i8 = this.f2049F.f1848b[(i4 * 5) + 2];
        if (i8 != i6) {
            i7 = k(i8, F(i8), i6, i7);
        }
        if (C0103d.o(this.f2049F.f1848b, i4)) {
            i5 = 0;
        }
        return Integer.rotateLeft(Integer.rotateLeft(i7, 3) ^ iOrdinal, 3) ^ i5;
    }

    public final Object l(AbstractC0128p0 abstractC0128p0) {
        return C0103d.P(n(), abstractC0128p0);
    }

    public final void m(D2.a aVar) {
        int i4;
        int i5;
        int i6;
        if (!this.f2076q) {
            C0103d.y("A call to createNode(), emitNode() or useNode() expected was not expected");
            throw null;
        }
        this.f2076q = false;
        if (!this.f2058O) {
            C0103d.y("createNode() can only be called when inserting");
            throw null;
        }
        O o4 = this.f2072m;
        int i7 = o4.f1924a[o4.f1925b - 1];
        H0 h4 = this.f2051H;
        C0101c c0101cB = h4.b(h4.f1905v);
        this.f2070k++;
        C0155c c0155c = this.f2057N;
        K.m mVar = K.m.f2364d;
        K.D d4 = c0155c.f2353p;
        d4.j0(mVar);
        p3.d.Q(d4, 0, aVar);
        p3.d.P(d4, 0, i7);
        p3.d.Q(d4, 1, c0101cB);
        if (!(d4.f2338v == K.D.c0(d4, 1) && d4.f2339w == K.D.c0(d4, 2))) {
            StringBuilder sb = new StringBuilder();
            if ((d4.f2338v & 1) != 0) {
                sb.append(mVar.b(0));
                i6 = 1;
            } else {
                i6 = 0;
            }
            String string = sb.toString();
            StringBuilder sbO = B.j.o(string, "StringBuilder().apply(builderAction).toString()");
            int i8 = 0;
            for (int i9 = 0; i9 < 2; i9++) {
                if (((1 << i9) & d4.f2339w) != 0) {
                    if (i6 > 0) {
                        sbO.append(", ");
                    }
                    sbO.append(mVar.c(i9));
                    i8++;
                }
            }
            String string2 = sbO.toString();
            E2.l.d("StringBuilder().apply(builderAction).toString()", string2);
            StringBuilder sb2 = new StringBuilder("Error while pushing ");
            sb2.append(mVar);
            sb2.append(". Not all arguments were provided. Missing ");
            B.j.x(sb2, i6, " int arguments (", string, ") and ");
            B.j.z(sb2, i8, " object arguments (", string2, ").");
            throw null;
        }
        K.m mVar2 = K.m.f2365e;
        K.D d5 = c0155c.f2354q;
        d5.j0(mVar2);
        p3.d.P(d5, 0, i7);
        p3.d.Q(d5, 0, c0101cB);
        if (d5.f2338v == K.D.c0(d5, 1) && d5.f2339w == K.D.c0(d5, 1)) {
            return;
        }
        StringBuilder sb3 = new StringBuilder();
        if ((d5.f2338v & 1) != 0) {
            sb3.append(mVar2.b(0));
            i4 = 1;
        } else {
            i4 = 0;
        }
        String string3 = sb3.toString();
        StringBuilder sbO2 = B.j.o(string3, "StringBuilder().apply(builderAction).toString()");
        if ((d5.f2339w & 1) != 0) {
            if (i4 > 0) {
                sbO2.append(", ");
            }
            sbO2.append(mVar2.c(0));
            i5 = 1;
        } else {
            i5 = 0;
        }
        String string4 = sbO2.toString();
        E2.l.d("StringBuilder().apply(builderAction).toString()", string4);
        StringBuilder sb4 = new StringBuilder("Error while pushing ");
        sb4.append(mVar2);
        sb4.append(". Not all arguments were provided. Missing ");
        B.j.x(sb4, i4, " int arguments (", string3, ") and ");
        B.j.z(sb4, i5, " object arguments (", string4, ").");
        throw null;
    }

    public final InterfaceC0124n0 n() {
        InterfaceC0124n0 interfaceC0124n0;
        InterfaceC0124n0 interfaceC0124n1;
        Object obj;
        Object obj2;
        InterfaceC0124n0 interfaceC0124n2 = this.f2053J;
        if (interfaceC0124n2 != null) {
            return interfaceC0124n2;
        }
        int i4 = this.f2049F.f1855i;
        boolean z3 = this.f2058O;
        C0104d0 c0104d0 = C0103d.f1992c;
        if (z3 && this.f2052I) {
            int iX = this.f2051H.f1905v;
            while (iX > 0) {
                H0 h4 = this.f2051H;
                if (h4.f1885b[h4.p(iX) * 5] == 202) {
                    H0 h5 = this.f2051H;
                    int iP = h5.p(iX);
                    if (C0103d.o(h5.f1885b, iP)) {
                        Object[] objArr = h5.f1886c;
                        int[] iArr = h5.f1885b;
                        int i5 = iP * 5;
                        obj = objArr[C0103d.A(iArr[i5 + 1] >> 30) + iArr[i5 + 4]];
                    } else {
                        obj = null;
                    }
                    if (E2.l.a(obj, c0104d0)) {
                        H0 h6 = this.f2051H;
                        int iP2 = h6.p(iX);
                        if (C0103d.n(h6.f1885b, iP2)) {
                            Object[] objArr2 = h6.f1886c;
                            int[] iArr2 = h6.f1885b;
                            obj2 = objArr2[C0103d.A(iArr2[(iP2 * 5) + 1] >> 29) + h6.f(iArr2, iP2)];
                        } else {
                            obj2 = C0119l.f2024a;
                        }
                        E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap", obj2);
                        InterfaceC0124n0 interfaceC0124n3 = (InterfaceC0124n0) obj2;
                        this.f2053J = interfaceC0124n3;
                        return interfaceC0124n3;
                    }
                }
                H0 h7 = this.f2051H;
                iX = h7.x(h7.f1885b, iX);
            }
        }
        if (this.f2049F.f1849c > 0) {
            while (i4 > 0) {
                E0 e4 = this.f2049F;
                int i6 = i4 * 5;
                int[] iArr3 = e4.f1848b;
                if (iArr3[i6] == 202 && E2.l.a(e4.j(iArr3, i4), c0104d0)) {
                    A.G g4 = this.f2080u;
                    if (g4 == null || (interfaceC0124n1 = (InterfaceC0124n0) ((SparseArray) g4.f30e).get(i4)) == null) {
                        E0 e5 = this.f2049F;
                        Object objB = e5.b(e5.f1848b, i4);
                        E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap", objB);
                        interfaceC0124n0 = (InterfaceC0124n0) objB;
                    } else {
                        interfaceC0124n0 = interfaceC0124n1;
                    }
                    this.f2053J = interfaceC0124n0;
                    return interfaceC0124n0;
                }
                i4 = this.f2049F.f1848b[i6 + 2];
            }
        }
        InterfaceC0124n0 interfaceC0124n4 = this.f2079t;
        this.f2053J = interfaceC0124n4;
        return interfaceC0124n4;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0090 A[Catch: all -> 0x007d, LOOP:0: B:9:0x002e->B:29:0x0090, LOOP_END, TryCatch #1 {all -> 0x007d, blocks: (B:5:0x000e, B:9:0x002e, B:11:0x003e, B:13:0x004a, B:15:0x0054, B:17:0x006b, B:20:0x0074, B:25:0x0084, B:29:0x0090, B:30:0x0095, B:53:0x00fa, B:58:0x0114, B:59:0x0126, B:31:0x00a0, B:34:0x00ab, B:37:0x00b2, B:51:0x00f0, B:56:0x010d, B:57:0x0113), top: B:65:0x000e, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0095 A[EDGE_INSN: B:68:0x0095->B:30:0x0095 BREAK  A[LOOP:0: B:9:0x002e->B:29:0x0090], SYNTHETIC] */
    public final void o(A.G g4, R.a aVar) {
        int i4;
        if (this.E) {
            C0103d.y("Reentrant composition is not supported");
            throw null;
        }
        Trace.beginSection("Compose:recompose");
        try {
            this.f2046A = T.p.k().d();
            this.f2080u = null;
            p041l.A a3 = (p041l.A) g4.f30e;
            Object[] objArr = a3.f8696b;
            Object[] objArr2 = a3.f8697c;
            long[] jArr = a3.f8695a;
            int length = jArr.length - 2;
            ArrayList arrayList = this.f2077r;
            if (length >= 0) {
                int i5 = 0;
                while (true) {
                    long j4 = jArr[i5];
                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i5 != length) {
                            break;
                            break;
                        }
                        i5++;
                    } else {
                        int i6 = 8;
                        int i7 = 8 - ((~(i5 - length)) >>> 31);
                        int i8 = 0;
                        while (i8 < i7) {
                            if ((j4 & 255) < 128) {
                                int i9 = (i5 << 3) + i8;
                                Object obj = objArr[i9];
                                Object obj2 = objArr2[i9];
                                E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl", obj);
                                C0101c c0101c = ((C0133s0) obj).f2100c;
                                if (c0101c != null) {
                                    int i10 = c0101c.f1989a;
                                    C0133s0 c0133s0 = (C0133s0) obj;
                                    if (obj2 == W.f1974h) {
                                        obj2 = null;
                                    }
                                    arrayList.add(new P(c0133s0, i10, obj2));
                                }
                                i4 = 8;
                            } else {
                                i4 = i6;
                            }
                            j4 >>= i4;
                            i8++;
                            i6 = i4;
                        }
                        if (i7 != i6) {
                            break;
                        } else if (i5 != length) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                }
            }
            p067r2.q.A(arrayList, C0103d.f1995f);
            this.f2069j = 0;
            this.E = true;
            try {
                a0();
                Object objE = E();
                if (objE != aVar && aVar != null) {
                    g0(aVar);
                }
                C0125o c0125o = this.f2048C;
                L.d dVarE = C0103d.E();
                try {
                    dVarE.c(c0125o);
                    C0104d0 c0104d0 = C0103d.f1990a;
                    if (aVar != null) {
                        T(200, c0104d0);
                        C0103d.J(this, aVar);
                        q(false);
                    } else if (!this.f2081v || objE == null || objE.equals(C0119l.f2024a)) {
                        O();
                    } else {
                        T(200, c0104d0);
                        E2.A.d(2, objE);
                        C0103d.J(this, (D2.e) objE);
                        q(false);
                    }
                    dVarE.o(dVarE.f2478f - 1);
                    v();
                    this.E = false;
                    arrayList.clear();
                    C0103d.T(this.f2051H.f1906w);
                    x();
                    Trace.endSection();
                } catch (Throwable th) {
                    dVarE.o(dVarE.f2478f - 1);
                    throw th;
                }
            } catch (Throwable th2) {
                this.E = false;
                arrayList.clear();
                a();
                C0103d.T(this.f2051H.f1906w);
                x();
                throw th2;
            }
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }

    public final void p(int i4, int i5) {
        if (i4 <= 0 || i4 == i5) {
            return;
        }
        p(this.f2049F.f1848b[(i4 * 5) + 2], i5);
        if (C0103d.p(this.f2049F.f1848b, i4)) {
            Object objI = this.f2049F.i(i4);
            C0154b c0154b = this.f2055L;
            c0154b.c();
            c0154b.f2348h.f883d.add(objI);
        }
    }

    /* JADX WARN: Code duplicated, block: B:159:0x0408  */
    /* JADX WARN: Code duplicated, block: B:241:0x0624  */
    /* JADX WARN: Code duplicated, block: B:243:0x0630 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:244:0x0632  */
    /* JADX WARN: Code duplicated, block: B:249:0x064f  */
    /* JADX WARN: Code duplicated, block: B:251:0x065b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:252:0x065d  */
    /* JADX WARN: Code duplicated, block: B:293:0x0774  */
    /* JADX WARN: Code duplicated, block: B:437:0x063e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:440:0x0669 A[SYNTHETIC] */
    public final void q(boolean z3) {
        int iHashCode;
        O o4;
        int i4;
        ArrayList arrayList;
        C0154b c0154b;
        C0127p c0127p;
        int i5;
        String str;
        int i6;
        int i7;
        C0155c c0155c;
        C0127p c0127p2;
        K.n nVar;
        K.D d4;
        int i8;
        int i9;
        int iC0;
        int i10;
        StringBuilder sb;
        int i11;
        int i12;
        StringBuilder sbO;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        char c4;
        O o5;
        int i19;
        ArrayList arrayList2;
        int i20;
        p041l.s sVar;
        C0154b c0154b2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i21;
        C0122m0 c0122m0;
        int i22;
        p041l.s sVar2;
        Object[] objArr;
        long[] jArr;
        int i23;
        Object[] objArr2;
        long[] jArr2;
        Object[] objArr3;
        long[] jArr3;
        Object[] objArr4;
        long[] jArr4;
        Object obj;
        Object obj2;
        int iHashCode2;
        C0127p c0127p3 = this;
        O o6 = c0127p3.f2072m;
        int i24 = o6.f1924a[o6.f1925b - 2] - 1;
        boolean z4 = c0127p3.f2058O;
        W w3 = C0119l.f2024a;
        if (z4) {
            H0 h4 = c0127p3.f2051H;
            int i25 = h4.f1905v;
            int i26 = h4.f1885b[h4.p(i25) * 5];
            H0 h5 = c0127p3.f2051H;
            int iP = h5.p(i25);
            if (C0103d.o(h5.f1885b, iP)) {
                Object[] objArr5 = h5.f1886c;
                int[] iArr = h5.f1885b;
                int i27 = iP * 5;
                obj = objArr5[C0103d.A(iArr[i27 + 1] >> 30) + iArr[i27 + 4]];
            } else {
                obj = null;
            }
            H0 h6 = c0127p3.f2051H;
            int iP2 = h6.p(i25);
            if (C0103d.n(h6.f1885b, iP2)) {
                Object[] objArr6 = h6.f1886c;
                int[] iArr2 = h6.f1885b;
                obj2 = objArr6[C0103d.A(iArr2[(iP2 * 5) + 1] >> 29) + h6.f(iArr2, iP2)];
            } else {
                obj2 = w3;
            }
            if (obj != null) {
                iHashCode2 = Integer.hashCode(obj instanceof Enum ? ((Enum) obj).ordinal() : obj.hashCode()) ^ Integer.rotateRight(c0127p3.f2059P, 3);
            } else if (obj2 == null || i26 != 207 || obj2.equals(w3)) {
                iHashCode2 = Integer.rotateRight(i24 ^ c0127p3.f2059P, 3) ^ Integer.hashCode(i26);
            } else {
                c0127p3.f2059P = Integer.rotateRight(Integer.rotateRight(i24 ^ c0127p3.f2059P, 3) ^ Integer.hashCode(obj2.hashCode()), 3);
            }
            c0127p3.f2059P = Integer.rotateRight(iHashCode2, 3);
        } else {
            E0 e4 = c0127p3.f2049F;
            int i28 = e4.f1855i;
            int[] iArr3 = e4.f1848b;
            int i29 = iArr3[i28 * 5];
            Object objJ = e4.j(iArr3, i28);
            E0 e5 = c0127p3.f2049F;
            Object objB = e5.b(e5.f1848b, i28);
            if (objJ != null) {
                iHashCode = Integer.hashCode(objJ instanceof Enum ? ((Enum) objJ).ordinal() : objJ.hashCode()) ^ Integer.rotateRight(c0127p3.f2059P, 3);
            } else if (objB == null || i29 != 207 || objB.equals(w3)) {
                iHashCode = Integer.rotateRight(i24 ^ c0127p3.f2059P, 3) ^ Integer.hashCode(i29);
            } else {
                c0127p3.f2059P = Integer.rotateRight(Integer.rotateRight(i24 ^ c0127p3.f2059P, 3) ^ Integer.hashCode(objB.hashCode()), 3);
            }
            c0127p3.f2059P = Integer.rotateRight(iHashCode, 3);
        }
        int i30 = c0127p3.f2070k;
        C0122m0 c0122m1 = c0127p3.f2068i;
        ArrayList arrayList5 = c0127p3.f2077r;
        C0154b c0154b3 = c0127p3.f2055L;
        if (c0122m1 != null) {
            ArrayList arrayList6 = c0122m1.f2029a;
            if (arrayList6.size() > 0) {
                ArrayList arrayList7 = c0122m1.f2032d;
                HashSet hashSet = new HashSet(arrayList7.size());
                int size = arrayList7.size();
                for (int i31 = 0; i31 < size; i31++) {
                    hashSet.add(arrayList7.get(i31));
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int size2 = arrayList7.size();
                int size3 = arrayList6.size();
                int i32 = 0;
                int i33 = 0;
                int i34 = 0;
                while (i33 < size3) {
                    S s3 = (S) arrayList6.get(i33);
                    boolean zContains = hashSet.contains(s3);
                    p041l.s sVar3 = c0122m1.f2033e;
                    hashSet = hashSet;
                    int i35 = c0122m1.f2030b;
                    if (zContains) {
                        i18 = size3;
                        c4 = 3;
                        if (!linkedHashSet.contains(s3)) {
                            if (i32 < size2) {
                                S s4 = (S) arrayList7.get(i32);
                                if (s4 != s3) {
                                    L l4 = (L) sVar3.f(s4.f1947c);
                                    int i36 = l4 != null ? l4.f1913b : -1;
                                    linkedHashSet.add(s4);
                                    i21 = i34;
                                    if (i36 != i21) {
                                        c0122m0 = c0122m1;
                                        L l5 = (L) sVar3.f(s4.f1947c);
                                        int i37 = l5 != null ? l5.f1914c : s4.f1948d;
                                        i20 = size2;
                                        int i38 = i36 + i35;
                                        int i39 = i35 + i21;
                                        if (i37 > 0) {
                                            arrayList4 = arrayList7;
                                            int i40 = c0154b3.f2352l;
                                            if (i40 > 0) {
                                                arrayList2 = arrayList5;
                                                o5 = o6;
                                                if (c0154b3.f2350j == i38 - i40 && c0154b3.f2351k == i39 - i40) {
                                                    c0154b3.f2352l = i40 + i37;
                                                }
                                            } else {
                                                o5 = o6;
                                                arrayList2 = arrayList5;
                                            }
                                            c0154b3.c();
                                            c0154b3.f2350j = i38;
                                            c0154b3.f2351k = i39;
                                            c0154b3.f2352l = i37;
                                        } else {
                                            o5 = o6;
                                            arrayList2 = arrayList5;
                                            arrayList4 = arrayList7;
                                            c0154b3.getClass();
                                        }
                                        char c5 = 7;
                                        if (i36 > i21) {
                                            Object[] objArr7 = sVar3.f8780c;
                                            long[] jArr5 = sVar3.f8778a;
                                            int length = jArr5.length - 2;
                                            if (length >= 0) {
                                                c0154b2 = c0154b3;
                                                arrayList3 = arrayList6;
                                                int i41 = 0;
                                                while (true) {
                                                    long j4 = jArr5[i41];
                                                    i22 = i33;
                                                    sVar2 = sVar3;
                                                    if ((((~j4) << c5) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i42 = 8 - ((~(i41 - length)) >>> 31);
                                                        int i43 = 0;
                                                        while (i43 < i42) {
                                                            if ((j4 & 255) < 128) {
                                                                L l6 = (L) objArr7[(i41 << 3) + i43];
                                                                objArr4 = objArr7;
                                                                int i44 = l6.f1913b;
                                                                jArr4 = jArr5;
                                                                if (i36 <= i44 && i44 < i36 + i37) {
                                                                    l6.f1913b = (i44 - i36) + i21;
                                                                } else if (i21 <= i44 && i44 < i36) {
                                                                    l6.f1913b = i44 + i37;
                                                                }
                                                            } else {
                                                                objArr4 = objArr7;
                                                                jArr4 = jArr5;
                                                            }
                                                            j4 >>= 8;
                                                            i43++;
                                                            objArr7 = objArr4;
                                                            jArr5 = jArr4;
                                                        }
                                                        objArr3 = objArr7;
                                                        jArr3 = jArr5;
                                                        if (i42 != 8) {
                                                            break;
                                                        }
                                                    } else {
                                                        objArr3 = objArr7;
                                                        jArr3 = jArr5;
                                                    }
                                                    if (i41 == length) {
                                                        break;
                                                    }
                                                    i41++;
                                                    sVar3 = sVar2;
                                                    i33 = i22;
                                                    objArr7 = objArr3;
                                                    jArr5 = jArr3;
                                                    c5 = 7;
                                                }
                                            } else {
                                                i22 = i33;
                                                sVar2 = sVar3;
                                                c0154b2 = c0154b3;
                                                arrayList3 = arrayList6;
                                            }
                                        } else {
                                            i22 = i33;
                                            sVar2 = sVar3;
                                            c0154b2 = c0154b3;
                                            arrayList3 = arrayList6;
                                            if (i21 > i36) {
                                                sVar = sVar2;
                                                Object[] objArr8 = sVar.f8780c;
                                                long[] jArr6 = sVar.f8778a;
                                                int length2 = jArr6.length - 2;
                                                if (length2 >= 0) {
                                                    int i45 = 0;
                                                    while (true) {
                                                        long j5 = jArr6[i45];
                                                        if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i46 = 8 - ((~(i45 - length2)) >>> 31);
                                                            int i47 = 0;
                                                            while (i47 < i46) {
                                                                if ((j5 & 255) < 128) {
                                                                    objArr2 = objArr8;
                                                                    L l7 = (L) objArr8[(i45 << 3) + i47];
                                                                    jArr2 = jArr6;
                                                                    int i48 = l7.f1913b;
                                                                    i23 = i30;
                                                                    if (i36 <= i48 && i48 < i36 + i37) {
                                                                        l7.f1913b = (i48 - i36) + i21;
                                                                    } else if (i36 + 1 <= i48 && i48 < i21) {
                                                                        l7.f1913b = i48 - i37;
                                                                    }
                                                                } else {
                                                                    i23 = i30;
                                                                    objArr2 = objArr8;
                                                                    jArr2 = jArr6;
                                                                }
                                                                j5 >>= 8;
                                                                i47++;
                                                                jArr6 = jArr2;
                                                                objArr8 = objArr2;
                                                                i30 = i23;
                                                            }
                                                            i19 = i30;
                                                            objArr = objArr8;
                                                            jArr = jArr6;
                                                            if (i46 != 8) {
                                                                break;
                                                            }
                                                        } else {
                                                            i19 = i30;
                                                            objArr = objArr8;
                                                            jArr = jArr6;
                                                        }
                                                        if (i45 == length2) {
                                                            break;
                                                        }
                                                        i45++;
                                                        jArr6 = jArr;
                                                        objArr8 = objArr;
                                                        i30 = i19;
                                                    }
                                                } else {
                                                    i19 = i30;
                                                }
                                            }
                                        }
                                        i19 = i30;
                                        sVar = sVar2;
                                    } else {
                                        o5 = o6;
                                        i19 = i30;
                                        c0122m0 = c0122m1;
                                        arrayList2 = arrayList5;
                                        i20 = size2;
                                        i22 = i33;
                                        sVar = sVar3;
                                        c0154b2 = c0154b3;
                                        arrayList3 = arrayList6;
                                        arrayList4 = arrayList7;
                                    }
                                    i33 = i22;
                                } else {
                                    o5 = o6;
                                    i19 = i30;
                                    arrayList2 = arrayList5;
                                    i20 = size2;
                                    sVar = sVar3;
                                    c0154b2 = c0154b3;
                                    arrayList3 = arrayList6;
                                    arrayList4 = arrayList7;
                                    i21 = i34;
                                    c0122m0 = c0122m1;
                                    i33++;
                                }
                                i32++;
                                L l8 = (L) sVar.f(s4.f1947c);
                                int i49 = (l8 != null ? l8.f1914c : s4.f1948d) + i21;
                                c0122m1 = c0122m0;
                                size3 = i18;
                                linkedHashSet = linkedHashSet;
                                size2 = i20;
                                arrayList7 = arrayList4;
                                arrayList5 = arrayList2;
                                c0154b3 = c0154b2;
                                arrayList6 = arrayList3;
                                i30 = i19;
                                i34 = i49;
                                o6 = o5;
                            } else {
                                size3 = i18;
                                linkedHashSet = linkedHashSet;
                            }
                        }
                    } else {
                        i18 = size3;
                        L l9 = (L) sVar3.f(s3.f1947c);
                        c0154b3.e((l9 != null ? l9.f1913b : -1) + i35, s3.f1948d);
                        int i50 = s3.f1947c;
                        c0122m1.a(i50, 0);
                        c0154b3.f2346f = (i50 - c0154b3.f2341a.f2049F.f1853g) + c0154b3.f2346f;
                        c0127p3.f2049F.k(i50);
                        I();
                        c0127p3.f2049F.l();
                        c4 = 3;
                        C0103d.t(arrayList5, i50, c0127p3.f2049F.f1848b[(i50 * 5) + 3] + i50);
                    }
                    i33++;
                    size3 = i18;
                }
                o4 = o6;
                i4 = i30;
                arrayList = arrayList5;
                C0154b c0154b4 = c0154b3;
                c0154b4.c();
                if (arrayList6.size() > 0) {
                    E0 e6 = c0127p3.f2049F;
                    c0154b = c0154b4;
                    c0154b.f2346f = (e6.f1854h - c0154b.f2341a.f2049F.f1853g) + c0154b.f2346f;
                    e6.m();
                } else {
                    c0154b = c0154b4;
                }
            } else {
                o4 = o6;
                i4 = i30;
                arrayList = arrayList5;
                c0154b = c0154b3;
            }
        } else {
            o4 = o6;
            i4 = i30;
            arrayList = arrayList5;
            c0154b = c0154b3;
        }
        int i51 = c0127p3.f2069j;
        while (true) {
            E0 e7 = c0127p3.f2049F;
            if (e7.f1857k > 0 || (i17 = e7.f1853g) == e7.f1854h) {
                break;
            }
            C0127p c0127p4 = c0127p3;
            I();
            c0154b.e(i51, c0127p4.f2049F.l());
            ArrayList arrayList8 = arrayList;
            C0103d.t(arrayList8, i17, c0127p4.f2049F.f1853g);
            c0127p3 = c0127p4;
            i4 = i4;
            arrayList = arrayList8;
        }
        boolean z5 = c0127p3.f2058O;
        String str2 = " object arguments (";
        if (z5) {
            if (z3) {
                C0155c c0155c2 = c0127p3.f2057N;
                K.D d5 = c0155c2.f2354q;
                if (!d5.g0()) {
                    C0103d.y("Cannot end node insertion, there are no pending operations that can be realized.");
                    throw null;
                }
                if (d5.f0()) {
                    throw new NoSuchElementException("Cannot pop(), because the stack is empty.");
                }
                K.C[] cArr = d5.f2332p;
                int i52 = d5.f2333q - 1;
                d5.f2333q = i52;
                K.C c6 = cArr[i52];
                E2.l.b(c6);
                d5.f2332p[d5.f2333q] = null;
                K.D d6 = c0155c2.f2353p;
                d6.j0(c6);
                int i53 = d5.f2337u;
                int i54 = d6.f2337u;
                int i55 = 0;
                while (true) {
                    i15 = c6.f2331b;
                    if (i55 >= i15) {
                        break;
                    }
                    i54--;
                    i53--;
                    Object[] objArr9 = d6.f2336t;
                    String str3 = str2;
                    Object[] objArr10 = d5.f2336t;
                    objArr9[i54] = objArr10[i53];
                    objArr10[i53] = null;
                    i55++;
                    str2 = str3;
                }
                str = str2;
                int i56 = d5.f2335s;
                int i57 = d6.f2335s;
                int i58 = 0;
                while (true) {
                    i16 = c6.f2330a;
                    if (i58 >= i16) {
                        break;
                    }
                    i57--;
                    i56--;
                    int[] iArr4 = d6.f2334r;
                    K.D d7 = d6;
                    int[] iArr5 = d5.f2334r;
                    iArr4[i57] = iArr5[i56];
                    iArr5[i56] = 0;
                    i58++;
                    d6 = d7;
                }
                d5.f2337u -= i15;
                d5.f2335s -= i16;
                i6 = 1;
            } else {
                str = " object arguments (";
                i6 = i4;
            }
            E0 e8 = c0127p3.f2049F;
            int i59 = e8.f1857k;
            if (i59 <= 0) {
                C0103d.X("Unbalanced begin/end empty");
                throw null;
            }
            e8.f1857k = i59 - 1;
            H0 h7 = c0127p3.f2051H;
            int i60 = h7.f1905v;
            h7.i();
            if (c0127p3.f2049F.f1857k > 0) {
                c0127p2 = c0127p3;
                i5 = i6;
            } else {
                int i61 = (-2) - i60;
                c0127p3.f2051H.j();
                c0127p3.f2051H.e(true);
                C0101c c0101c = c0127p3.f2056M;
                if (c0127p3.f2057N.f2353p.f0()) {
                    F0 f4 = c0127p3.f2050G;
                    c0154b.b();
                    c0154b.d(false);
                    E0 e9 = c0154b.f2341a.f2049F;
                    if (e9.f1849c > 0) {
                        int i62 = e9.f1855i;
                        O o7 = c0154b.f2344d;
                        int i63 = o7.f1925b;
                        i7 = i6;
                        if ((i63 > 0 ? o7.f1924a[i63 - 1] : -2) != i62) {
                            if (!c0154b.f2343c && c0154b.f2345e) {
                                c0154b.d(false);
                                C0153a c0153a = c0154b.f2342b;
                                c0153a.getClass();
                                c0153a.f2340p.i0(K.l.f2363c);
                                c0154b.f2343c = true;
                            }
                            if (i62 > 0) {
                                C0101c c0101cA = e9.a(i62);
                                o7.b(i62);
                                c0154b.d(false);
                                C0153a c0153a2 = c0154b.f2342b;
                                c0153a2.getClass();
                                K.k kVar = K.k.f2362c;
                                K.D d8 = c0153a2.f2340p;
                                d8.j0(kVar);
                                p3.d.Q(d8, 0, c0101cA);
                                int i64 = d8.f2338v;
                                int i65 = kVar.f2330a;
                                int iC1 = K.D.c0(d8, i65);
                                int i66 = kVar.f2331b;
                                if (i64 != iC1 || d8.f2339w != K.D.c0(d8, i66)) {
                                    int i67 = 1;
                                    StringBuilder sb2 = new StringBuilder();
                                    int i68 = 0;
                                    int i69 = 0;
                                    while (i68 < i65) {
                                        if ((d8.f2338v & (i67 << i68)) != 0) {
                                            if (i69 > 0) {
                                                sb2.append(", ");
                                            }
                                            sb2.append(kVar.b(i68));
                                            i69++;
                                        }
                                        i68++;
                                        i67 = 1;
                                    }
                                    String string = sb2.toString();
                                    StringBuilder sbO2 = B.j.o(string, "StringBuilder().apply(builderAction).toString()");
                                    int i70 = 0;
                                    for (int i71 = 0; i71 < i66; i71++) {
                                        if (((1 << i71) & d8.f2339w) != 0) {
                                            if (i69 > 0) {
                                                sbO2.append(", ");
                                            }
                                            sbO2.append(kVar.c(i71));
                                            i70++;
                                        }
                                    }
                                    String string2 = sbO2.toString();
                                    E2.l.d("StringBuilder().apply(builderAction).toString()", string2);
                                    StringBuilder sb3 = new StringBuilder("Error while pushing ");
                                    sb3.append(kVar);
                                    sb3.append(". Not all arguments were provided. Missing ");
                                    B.j.x(sb3, i69, " int arguments (", string, ") and ");
                                    B.j.z(sb3, i70, str, string2, ").");
                                    throw null;
                                }
                                c0154b.f2343c = true;
                            }
                        }
                        String str4 = str;
                        c0154b.c();
                        C0153a c0153a3 = c0154b.f2342b;
                        c0153a3.getClass();
                        nVar = K.n.f2369c;
                        d4 = c0153a3.f2340p;
                        d4.j0(nVar);
                        p3.d.Q(d4, 0, c0101c);
                        p3.d.Q(d4, 1, f4);
                        i8 = d4.f2338v;
                        i9 = nVar.f2330a;
                        iC0 = K.D.c0(d4, i9);
                        i10 = nVar.f2331b;
                        if (i8 == iC0 || d4.f2339w != K.D.c0(d4, i10)) {
                            sb = new StringBuilder();
                            i11 = 0;
                            i12 = 0;
                            while (i11 < i9) {
                                int i72 = i9;
                                if (((1 << i11) & d4.f2338v) == 0) {
                                    if (i12 > 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(nVar.b(i11));
                                    i12++;
                                }
                                i11++;
                                i9 = i72;
                            }
                            String string3 = sb.toString();
                            sbO = B.j.o(string3, "StringBuilder().apply(builderAction).toString()");
                            i13 = 0;
                            i14 = 0;
                            while (i14 < i10) {
                                int i73 = i10;
                                if (((1 << i14) & d4.f2339w) == 0) {
                                    if (i12 > 0) {
                                        sbO.append(", ");
                                    }
                                    sbO.append(nVar.c(i14));
                                    i13++;
                                }
                                i14++;
                                i10 = i73;
                            }
                            String string4 = sbO.toString();
                            E2.l.d("StringBuilder().apply(builderAction).toString()", string4);
                            StringBuilder sb4 = new StringBuilder("Error while pushing ");
                            sb4.append(nVar);
                            sb4.append(". Not all arguments were provided. Missing ");
                            B.j.x(sb4, i12, " int arguments (", string3, ") and ");
                            B.j.z(sb4, i13, str4, string4, ").");
                            throw null;
                        }
                        c0127p2 = c0127p3;
                    } else {
                        i7 = i6;
                    }
                    String str5 = str;
                    c0154b.c();
                    C0153a c0153a4 = c0154b.f2342b;
                    c0153a4.getClass();
                    nVar = K.n.f2369c;
                    d4 = c0153a4.f2340p;
                    d4.j0(nVar);
                    p3.d.Q(d4, 0, c0101c);
                    p3.d.Q(d4, 1, f4);
                    i8 = d4.f2338v;
                    i9 = nVar.f2330a;
                    iC0 = K.D.c0(d4, i9);
                    i10 = nVar.f2331b;
                    if (i8 == iC0) {
                    }
                    sb = new StringBuilder();
                    i11 = 0;
                    i12 = 0;
                    while (i11 < i9) {
                        int i74 = i9;
                        if (((1 << i11) & d4.f2338v) == 0) {
                            if (i12 > 0) {
                                sb.append(", ");
                            }
                            sb.append(nVar.b(i11));
                            i12++;
                        }
                        i11++;
                        i9 = i74;
                    }
                    String string5 = sb.toString();
                    sbO = B.j.o(string5, "StringBuilder().apply(builderAction).toString()");
                    i13 = 0;
                    i14 = 0;
                    while (i14 < i10) {
                        int i75 = i10;
                        if (((1 << i14) & d4.f2339w) == 0) {
                            if (i12 > 0) {
                                sbO.append(", ");
                            }
                            sbO.append(nVar.c(i14));
                            i13++;
                        }
                        i14++;
                        i10 = i75;
                    }
                    String string6 = sbO.toString();
                    E2.l.d("StringBuilder().apply(builderAction).toString()", string6);
                    StringBuilder sb5 = new StringBuilder("Error while pushing ");
                    sb5.append(nVar);
                    sb5.append(". Not all arguments were provided. Missing ");
                    B.j.x(sb5, i12, " int arguments (", string5, ") and ");
                    B.j.z(sb5, i13, str5, string6, ").");
                    throw null;
                }
                i7 = i6;
                i61 = i61;
                String str6 = str;
                F0 f5 = c0127p3.f2050G;
                C0155c c0155c3 = c0127p3.f2057N;
                c0154b.b();
                c0154b.d(false);
                E0 e10 = c0154b.f2341a.f2049F;
                if (e10.f1849c > 0) {
                    int i76 = e10.f1855i;
                    O o8 = c0154b.f2344d;
                    int i77 = o8.f1925b;
                    c0155c = c0155c3;
                    if ((i77 > 0 ? o8.f1924a[i77 - 1] : -2) != i76) {
                        if (!c0154b.f2343c && c0154b.f2345e) {
                            c0154b.d(false);
                            C0153a c0153a5 = c0154b.f2342b;
                            c0153a5.getClass();
                            c0153a5.f2340p.i0(K.l.f2363c);
                            c0154b.f2343c = true;
                        }
                        if (i76 > 0) {
                            C0101c c0101cA2 = e10.a(i76);
                            o8.b(i76);
                            c0154b.d(false);
                            C0153a c0153a6 = c0154b.f2342b;
                            c0153a6.getClass();
                            K.k kVar2 = K.k.f2362c;
                            K.D d9 = c0153a6.f2340p;
                            d9.j0(kVar2);
                            p3.d.Q(d9, 0, c0101cA2);
                            int i78 = d9.f2338v;
                            int i79 = kVar2.f2330a;
                            int iC2 = K.D.c0(d9, i79);
                            int i80 = kVar2.f2331b;
                            if (i78 != iC2 || d9.f2339w != K.D.c0(d9, i80)) {
                                int i81 = 1;
                                StringBuilder sb6 = new StringBuilder();
                                int i82 = 0;
                                int i83 = 0;
                                while (i82 < i79) {
                                    if (((i81 << i82) & d9.f2338v) != 0) {
                                        if (i83 > 0) {
                                            sb6.append(", ");
                                        }
                                        sb6.append(kVar2.b(i82));
                                        i83++;
                                    }
                                    i82++;
                                    i81 = 1;
                                }
                                String string7 = sb6.toString();
                                StringBuilder sbO3 = B.j.o(string7, "StringBuilder().apply(builderAction).toString()");
                                int i84 = 0;
                                int i85 = 0;
                                while (i84 < i80) {
                                    int i86 = i80;
                                    if (((1 << i84) & d9.f2339w) != 0) {
                                        if (i83 > 0) {
                                            sbO3.append(", ");
                                        }
                                        sbO3.append(kVar2.c(i84));
                                        i85++;
                                    }
                                    i84++;
                                    i80 = i86;
                                }
                                String string8 = sbO3.toString();
                                E2.l.d("StringBuilder().apply(builderAction).toString()", string8);
                                StringBuilder sb7 = new StringBuilder("Error while pushing ");
                                sb7.append(kVar2);
                                sb7.append(". Not all arguments were provided. Missing ");
                                B.j.x(sb7, i83, " int arguments (", string7, ") and ");
                                B.j.z(sb7, i85, str6, string8, ").");
                                throw null;
                            }
                            c0154b.f2343c = true;
                        }
                    }
                } else {
                    c0155c = c0155c3;
                }
                c0154b.c();
                C0153a c0153a7 = c0154b.f2342b;
                c0153a7.getClass();
                K.o oVar = K.o.f2370c;
                K.D d10 = c0153a7.f2340p;
                d10.j0(oVar);
                p3.d.Q(d10, 0, c0101c);
                p3.d.Q(d10, 1, f5);
                p3.d.Q(d10, 2, c0155c);
                int i87 = d10.f2338v;
                int i88 = oVar.f2330a;
                int iC3 = K.D.c0(d10, i88);
                int i89 = oVar.f2331b;
                if (i87 != iC3 || d10.f2339w != K.D.c0(d10, i89)) {
                    StringBuilder sb8 = new StringBuilder();
                    int i90 = 0;
                    int i91 = 0;
                    while (i90 < i88) {
                        int i92 = i88;
                        if (((1 << i90) & d10.f2338v) != 0) {
                            if (i91 > 0) {
                                sb8.append(", ");
                            }
                            sb8.append(oVar.b(i90));
                            i91++;
                        }
                        i90++;
                        i88 = i92;
                    }
                    String string9 = sb8.toString();
                    StringBuilder sbO4 = B.j.o(string9, "StringBuilder().apply(builderAction).toString()");
                    int i93 = 0;
                    int i94 = 0;
                    while (i94 < i89) {
                        int i95 = i89;
                        if (((1 << i94) & d10.f2339w) != 0) {
                            if (i91 > 0) {
                                sbO4.append(", ");
                            }
                            sbO4.append(oVar.c(i94));
                            i93++;
                        }
                        i94++;
                        i89 = i95;
                    }
                    String string10 = sbO4.toString();
                    E2.l.d("StringBuilder().apply(builderAction).toString()", string10);
                    StringBuilder sb9 = new StringBuilder("Error while pushing ");
                    sb9.append(oVar);
                    sb9.append(". Not all arguments were provided. Missing ");
                    B.j.x(sb9, i91, " int arguments (", string9, ") and ");
                    B.j.z(sb9, i93, str6, string10, ").");
                    throw null;
                }
                c0127p2 = this;
                c0127p2.f2057N = new C0155c();
                c0127p2.f2058O = false;
                if (c0127p2.f2062c.f1867e == 0) {
                    i5 = i7;
                } else {
                    int i96 = i61;
                    c0127p2.c0(i96, 0);
                    i5 = i7;
                    c0127p2.d0(i96, i5);
                }
            }
            c0127p = c0127p2;
        } else {
            z5 = z5;
            if (z3) {
                c0154b.a();
            }
            E0 e11 = this.f2049F;
            int i97 = e11.f1859m - e11.f1858l;
            if (i97 > 0) {
                if (i97 > 0) {
                    c0154b.d(false);
                    E0 e12 = c0154b.f2341a.f2049F;
                    if (e12.f1849c > 0) {
                        int i98 = e12.f1855i;
                        O o9 = c0154b.f2344d;
                        int i99 = o9.f1925b;
                        if ((i99 > 0 ? o9.f1924a[i99 - 1] : -2) != i98) {
                            if (!c0154b.f2343c && c0154b.f2345e) {
                                c0154b.d(false);
                                C0153a c0153a8 = c0154b.f2342b;
                                c0153a8.getClass();
                                c0153a8.f2340p.i0(K.l.f2363c);
                                c0154b.f2343c = true;
                            }
                            if (i98 > 0) {
                                C0101c c0101cA3 = e12.a(i98);
                                o9.b(i98);
                                c0154b.d(false);
                                C0153a c0153a9 = c0154b.f2342b;
                                c0153a9.getClass();
                                K.k kVar3 = K.k.f2362c;
                                K.D d11 = c0153a9.f2340p;
                                d11.j0(kVar3);
                                p3.d.Q(d11, 0, c0101cA3);
                                int i100 = d11.f2338v;
                                int i101 = kVar3.f2330a;
                                int iC4 = K.D.c0(d11, i101);
                                int i102 = kVar3.f2331b;
                                if (i100 != iC4 || d11.f2339w != K.D.c0(d11, i102)) {
                                    int i103 = 1;
                                    StringBuilder sb10 = new StringBuilder();
                                    int i104 = 0;
                                    int i105 = 0;
                                    while (i104 < i101) {
                                        if (((i103 << i104) & d11.f2338v) != 0) {
                                            if (i105 > 0) {
                                                sb10.append(", ");
                                            }
                                            sb10.append(kVar3.b(i104));
                                            i105++;
                                        }
                                        i104++;
                                        i103 = 1;
                                    }
                                    String string11 = sb10.toString();
                                    StringBuilder sbO5 = B.j.o(string11, "StringBuilder().apply(builderAction).toString()");
                                    int i106 = 0;
                                    int i107 = 0;
                                    while (i106 < i102) {
                                        int i108 = i102;
                                        if (((1 << i106) & d11.f2339w) != 0) {
                                            if (i105 > 0) {
                                                sbO5.append(", ");
                                            }
                                            sbO5.append(kVar3.c(i106));
                                            i107++;
                                        }
                                        i106++;
                                        i102 = i108;
                                    }
                                    String string12 = sbO5.toString();
                                    E2.l.d("StringBuilder().apply(builderAction).toString()", string12);
                                    StringBuilder sb11 = new StringBuilder("Error while pushing ");
                                    sb11.append(kVar3);
                                    sb11.append(". Not all arguments were provided. Missing ");
                                    B.j.x(sb11, i105, " int arguments (", string11, ") and ");
                                    B.j.z(sb11, i107, " object arguments (", string12, ").");
                                    throw null;
                                }
                                c0154b.f2343c = true;
                            }
                        }
                    }
                    C0153a c0153a10 = c0154b.f2342b;
                    c0153a10.getClass();
                    K.x xVar = K.x.f2379c;
                    K.D d12 = c0153a10.f2340p;
                    d12.j0(xVar);
                    p3.d.P(d12, 0, i97);
                    int i109 = d12.f2338v;
                    int i110 = xVar.f2330a;
                    int iC5 = K.D.c0(d12, i110);
                    int i111 = xVar.f2331b;
                    if (i109 != iC5 || d12.f2339w != K.D.c0(d12, i111)) {
                        StringBuilder sb12 = new StringBuilder();
                        int i112 = 0;
                        for (int i113 = 0; i113 < i110; i113++) {
                            if (((1 << i113) & d12.f2338v) != 0) {
                                if (i112 > 0) {
                                    sb12.append(", ");
                                }
                                sb12.append(xVar.b(i113));
                                i112++;
                            }
                        }
                        String string13 = sb12.toString();
                        StringBuilder sbO6 = B.j.o(string13, "StringBuilder().apply(builderAction).toString()");
                        int i114 = 0;
                        int i115 = 0;
                        while (i114 < i111) {
                            int i116 = i111;
                            if (((1 << i114) & d12.f2339w) != 0) {
                                if (i112 > 0) {
                                    sbO6.append(", ");
                                }
                                sbO6.append(xVar.c(i114));
                                i115++;
                            }
                            i114++;
                            i111 = i116;
                        }
                        String string14 = sbO6.toString();
                        E2.l.d("StringBuilder().apply(builderAction).toString()", string14);
                        StringBuilder sb13 = new StringBuilder("Error while pushing ");
                        sb13.append(xVar);
                        sb13.append(". Not all arguments were provided. Missing ");
                        B.j.x(sb13, i112, " int arguments (", string13, ") and ");
                        B.j.z(sb13, i115, " object arguments (", string14, ").");
                        throw null;
                    }
                } else {
                    c0154b.getClass();
                }
            }
            int i117 = c0154b.f2341a.f2049F.f1855i;
            O o10 = c0154b.f2344d;
            int i118 = o10.f1925b;
            if ((i118 > 0 ? o10.f1924a[i118 - 1] : -1) > i117) {
                C0103d.y("Missed recording an endGroup");
                throw null;
            }
            if ((i118 > 0 ? o10.f1924a[i118 - 1] : -1) == i117) {
                c0154b.d(false);
                o10.a();
                C0153a c0153a11 = c0154b.f2342b;
                c0153a11.getClass();
                c0153a11.f2340p.i0(K.i.f2360c);
            }
            c0127p = this;
            int i119 = c0127p.f2049F.f1855i;
            int i120 = i4;
            if (i120 != c0127p.h0(i119)) {
                c0127p.d0(i119, i120);
            }
            if (z3) {
                i120 = 1;
            }
            c0127p.f2049F.d();
            c0154b.c();
            i5 = i120;
        }
        ArrayList arrayList9 = c0127p.f2067h.f883d;
        C0122m0 c0122m2 = (C0122m0) arrayList9.remove(arrayList9.size() - 1);
        if (c0122m2 != null && !z5) {
            c0122m2.f2031c++;
        }
        c0127p.f2068i = c0122m2;
        c0127p.f2069j = o4.a() + i5;
        c0127p.f2071l = o4.a();
        c0127p.f2070k = o4.a() + i5;
    }

    public final void r() {
        q(false);
        C0133s0 c0133s0Z = z();
        if (c0133s0Z != null) {
            int i4 = c0133s0Z.f2098a;
            if ((i4 & 1) != 0) {
                c0133s0Z.f2098a = i4 | 2;
            }
        }
    }

    public final void s() {
        q(true);
    }

    public final void t() {
        q(false);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0082 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0084 A[LOOP:0: B:19:0x0041->B:31:0x0084, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x0088 A[EDGE_INSN: B:32:0x0088->B:33:0x0089 BREAK  A[LOOP:0: B:19:0x0041->B:31:0x0084]] */
    /* JADX WARN: Code duplicated, block: B:79:0x0088 A[SYNTHETIC] */
    public final C0133s0 u() {
        C0133s0 c0133s0;
        C0101c c0101cA;
        C0131r0 c0131r0;
        E2.z zVar = this.D;
        if (zVar.f883d.isEmpty()) {
            c0133s0 = null;
        } else {
            ArrayList arrayList = zVar.f883d;
            c0133s0 = (C0133s0) arrayList.remove(arrayList.size() - 1);
        }
        if (c0133s0 != null) {
            c0133s0.f2098a &= -9;
        }
        if (c0133s0 != null) {
            int i4 = this.f2046A;
            p041l.x xVar = c0133s0.f2103f;
            if (xVar == null || (c0133s0.f2098a & 16) != 0) {
                c0131r0 = null;
                break;
            }
            Object[] objArr = xVar.f8807b;
            int[] iArr = xVar.f8808c;
            long[] jArr = xVar.f8806a;
            int length = jArr.length - 2;
            if (length < 0) {
                c0131r0 = null;
                break;
            }
            int i5 = 0;
            loop0: while (true) {
                long j4 = jArr[i5];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i6 = 8 - ((~(i5 - length)) >>> 31);
                    for (int i7 = 0; i7 < i6; i7++) {
                        if ((j4 & 255) < 128) {
                            int i8 = (i5 << 3) + i7;
                            Object obj = objArr[i8];
                            if (iArr[i8] != i4) {
                                c0131r0 = new C0131r0(i4, 0, c0133s0, xVar);
                                break loop0;
                            }
                        }
                        j4 >>= 8;
                    }
                    if (i6 == 8) {
                        if (i5 == length) {
                            i5++;
                        }
                    }
                    c0131r0 = null;
                    break;
                }
                if (i5 == length) {
                    c0131r0 = null;
                    break;
                }
                i5++;
            }
            if (c0131r0 != null) {
                C0153a c0153a = this.f2055L.f2342b;
                c0153a.getClass();
                K.h hVar = K.h.f2359c;
                K.D d4 = c0153a.f2340p;
                d4.j0(hVar);
                p3.d.Q(d4, 0, c0131r0);
                p3.d.Q(d4, 1, this.f2066g);
                int i9 = d4.f2338v;
                int i10 = hVar.f2330a;
                int iC0 = K.D.c0(d4, i10);
                int i11 = hVar.f2331b;
                if (i9 != iC0 || d4.f2339w != K.D.c0(d4, i11)) {
                    StringBuilder sb = new StringBuilder();
                    int i12 = 0;
                    for (int i13 = 0; i13 < i10; i13++) {
                        if ((d4.f2338v & (1 << i13)) != 0) {
                            if (i12 > 0) {
                                sb.append(", ");
                            }
                            sb.append(hVar.b(i13));
                            i12++;
                        }
                    }
                    String string = sb.toString();
                    StringBuilder sbO = B.j.o(string, "StringBuilder().apply(builderAction).toString()");
                    int i14 = 0;
                    for (int i15 = 0; i15 < i11; i15++) {
                        if ((d4.f2339w & (1 << i15)) != 0) {
                            if (i12 > 0) {
                                sbO.append(", ");
                            }
                            sbO.append(hVar.c(i15));
                            i14++;
                        }
                    }
                    String string2 = sbO.toString();
                    E2.l.d("StringBuilder().apply(builderAction).toString()", string2);
                    StringBuilder sb2 = new StringBuilder("Error while pushing ");
                    sb2.append(hVar);
                    sb2.append(". Not all arguments were provided. Missing ");
                    B.j.x(sb2, i12, " int arguments (", string, ") and ");
                    B.j.z(sb2, i14, " object arguments (", string2, ").");
                    throw null;
                }
            }
        }
        C0133s0 c0133s1 = null;
        if (c0133s0 != null) {
            int i16 = c0133s0.f2098a;
            if ((i16 & 16) == 0 && ((i16 & 1) != 0 || this.f2075p)) {
                if (c0133s0.f2100c == null) {
                    if (this.f2058O) {
                        H0 h4 = this.f2051H;
                        c0101cA = h4.b(h4.f1905v);
                    } else {
                        E0 e4 = this.f2049F;
                        c0101cA = e4.a(e4.f1855i);
                    }
                    c0133s0.f2100c = c0101cA;
                }
                c0133s0.f2098a &= -5;
                c0133s1 = c0133s0;
            }
        }
        q(false);
        return c0133s1;
    }

    public final void v() {
        q(false);
        this.f2061b.b();
        q(false);
        C0154b c0154b = this.f2055L;
        if (c0154b.f2343c) {
            c0154b.d(false);
            c0154b.d(false);
            C0153a c0153a = c0154b.f2342b;
            c0153a.getClass();
            c0153a.f2340p.i0(K.i.f2360c);
            c0154b.f2343c = false;
        }
        c0154b.b();
        if (!(c0154b.f2344d.f1925b == 0)) {
            C0103d.y("Missed recording an endGroup()");
            throw null;
        }
        if (!this.f2067h.f883d.isEmpty()) {
            C0103d.y("Start/end imbalance");
            throw null;
        }
        j();
        this.f2049F.c();
        this.f2081v = this.f2082w.a() != 0;
    }

    public final void w(boolean z3, C0122m0 c0122m0) {
        this.f2067h.f883d.add(this.f2068i);
        this.f2068i = c0122m0;
        int i4 = this.f2070k;
        O o4 = this.f2072m;
        o4.b(i4);
        o4.b(this.f2071l);
        o4.b(this.f2069j);
        if (z3) {
            this.f2069j = 0;
        }
        this.f2070k = 0;
        this.f2071l = 0;
    }

    public final void x() {
        F0 f4 = new F0();
        if (this.f2047B) {
            f4.g();
        }
        if (this.f2061b.c()) {
            f4.f1875m = new p041l.s();
        }
        this.f2050G = f4;
        H0 h0I = f4.i();
        h0I.e(true);
        this.f2051H = h0I;
    }

    public final InterfaceC0124n0 y() {
        return n();
    }

    public final C0133s0 z() {
        if (this.f2085z == 0) {
            E2.z zVar = this.D;
            if (!zVar.f883d.isEmpty()) {
                ArrayList arrayList = zVar.f883d;
                return (C0133s0) arrayList.get(arrayList.size() - 1);
            }
        }
        return null;
    }
}
