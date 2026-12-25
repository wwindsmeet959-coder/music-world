package J;

import I0.C0091h;
import K.C0153a;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: J.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0136u implements InterfaceC0129q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f2121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0091h f2122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicReference f2123f = new AtomicReference(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f2124g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p041l.C f2125h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final F0 f2126i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final A.G f2127j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p041l.D f2128k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p041l.D f2129l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final A.G f2130m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C0153a f2131n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0153a f2132o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final A.G f2133p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public A.G f2134q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f2135r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final C0142x f2136s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C0127p f2137t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f2138u;

    public C0136u(r rVar, C0091h c0091h) {
        this.f2121d = rVar;
        this.f2122e = c0091h;
        p041l.C c4 = new p041l.C(new p041l.D());
        this.f2125h = c4;
        F0 f4 = new F0();
        if (rVar.c()) {
            f4.f1875m = new p041l.s();
        }
        if (rVar.e()) {
            f4.g();
        }
        this.f2126i = f4;
        this.f2127j = new A.G(10);
        this.f2128k = new p041l.D();
        this.f2129l = new p041l.D();
        this.f2130m = new A.G(10);
        C0153a c0153a = new C0153a();
        this.f2131n = c0153a;
        C0153a c0153a2 = new C0153a();
        this.f2132o = c0153a2;
        this.f2133p = new A.G(10);
        this.f2134q = new A.G(10);
        C0142x c0142x = new C0142x();
        c0142x.f2153a = false;
        this.f2136s = c0142x;
        C0127p c0127p = new C0127p(c0091h, rVar, f4, c4, c0153a, c0153a2, this);
        rVar.k(c0127p);
        this.f2137t = c0127p;
        boolean z3 = rVar instanceof C0147z0;
        R.a aVar = AbstractC0113i.f2014a;
    }

    public final void a() {
        this.f2123f.set(null);
        this.f2131n.f2340p.d0();
        this.f2132o.f2340p.d0();
        p041l.C c4 = this.f2125h;
        if (c4.f8713d.g()) {
            return;
        }
        new ArrayList();
        new ArrayList();
        new ArrayList();
        new ArrayList();
        if (c4.f8713d.g()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator it = c4.iterator();
            while (((M2.k) ((M2.h) it).f2543e).hasNext()) {
                A0 a3 = (A0) ((M2.k) ((M2.h) it).f2543e).next();
                ((M2.h) it).remove();
                a3.c();
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final void b(Object obj, boolean z3) {
        int i4;
        Object objE = ((p041l.A) this.f2127j.f30e).e(obj);
        if (objE == null) {
            return;
        }
        boolean z4 = objE instanceof p041l.D;
        p041l.D d4 = this.f2128k;
        p041l.D d5 = this.f2129l;
        A.G g4 = this.f2133p;
        if (!z4) {
            C0133s0 c0133s0 = (C0133s0) objE;
            if (g4.u(obj, c0133s0) || c0133s0.c(obj) == 1) {
                return;
            }
            if (c0133s0.f2104g == null || z3) {
                d4.a(c0133s0);
                return;
            } else {
                d5.a(c0133s0);
                return;
            }
        }
        p041l.D d6 = (p041l.D) objE;
        Object[] objArr = d6.f8716b;
        long[] jArr = d6.f8715a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i5 = 0;
        while (true) {
            long j4 = jArr[i5];
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i6 = 8;
                int i7 = 8 - ((~(i5 - length)) >>> 31);
                int i8 = 0;
                while (i8 < i7) {
                    if ((j4 & 255) < 128) {
                        C0133s0 c0133s1 = (C0133s0) objArr[(i5 << 3) + i8];
                        if (!g4.u(obj, c0133s1) && c0133s1.c(obj) != 1) {
                            if (c0133s1.f2104g == null || z3) {
                                d4.a(c0133s1);
                            } else {
                                d5.a(c0133s1);
                            }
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
                    return;
                }
            }
            if (i5 == length) {
                return;
            } else {
                i5++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:194:0x00d4 A[EDGE_INSN: B:194:0x00d4->B:37:0x00d4 BREAK  A[LOOP:2: B:24:0x007b->B:35:0x00bf], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x0194 A[EDGE_INSN: B:216:0x0194->B:72:0x0194 BREAK  A[LOOP:13: B:59:0x0150->B:70:0x018c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00bf A[LOOP:2: B:24:0x007b->B:35:0x00bf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:69:0x018a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x018c A[LOOP:13: B:59:0x0150->B:70:0x018c, LOOP_END] */
    public final void c(Set set, boolean z3) {
        A.G g4;
        long[] jArr;
        String str;
        int i4;
        String str2;
        boolean zC;
        Object[] objArr;
        String str3;
        Object[] objArr2;
        String str4;
        long[] jArr2;
        int i5;
        String str5;
        long[] jArr3;
        int i6;
        int i7;
        long j4;
        boolean zG;
        long[] jArr4;
        Object[] objArr3;
        long[] jArr5;
        Object[] objArr4;
        Object[] objArr5;
        A.G g5;
        Object[] objArr6;
        A.G g6;
        int i8;
        int i9;
        int i10;
        boolean z4 = set instanceof L.f;
        A.G g7 = this.f2130m;
        char c4 = 7;
        long j5 = -9187201950435737472L;
        int i11 = 8;
        if (z4) {
            p041l.D d4 = ((L.f) set).f2489d;
            Object[] objArr7 = d4.f8716b;
            long[] jArr6 = d4.f8715a;
            int length = jArr6.length - 2;
            if (length >= 0) {
                int i12 = 0;
                while (true) {
                    long j6 = jArr6[i12];
                    if ((((~j6) << c4) & j6 & j5) != j5) {
                        int i13 = 8 - ((~(i12 - length)) >>> 31);
                        int i14 = 0;
                        while (i14 < i13) {
                            if ((j6 & 255) < 128) {
                                Object obj = objArr7[(i12 << 3) + i14];
                                if (obj instanceof C0133s0) {
                                    ((C0133s0) obj).c(null);
                                } else {
                                    b(obj, z3);
                                    Object objE = ((p041l.A) g7.f30e).e(obj);
                                    if (objE != null) {
                                        if (objE instanceof p041l.D) {
                                            p041l.D d5 = (p041l.D) objE;
                                            Object[] objArr8 = d5.f8716b;
                                            long[] jArr7 = d5.f8715a;
                                            int length2 = jArr7.length - 2;
                                            if (length2 >= 0) {
                                                objArr6 = objArr7;
                                                g6 = g7;
                                                int i15 = 0;
                                                while (true) {
                                                    long j7 = jArr7[i15];
                                                    i8 = i13;
                                                    i9 = i14;
                                                    if ((((~j7) << c4) & j7 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                        if (i15 != length2) {
                                                            break;
                                                            break;
                                                        }
                                                        i15++;
                                                        i13 = i8;
                                                        i14 = i9;
                                                        c4 = 7;
                                                    } else {
                                                        int i16 = 8 - ((~(i15 - length2)) >>> 31);
                                                        for (int i17 = 0; i17 < i16; i17++) {
                                                            if ((j7 & 255) < 128) {
                                                                b((G) objArr8[(i15 << 3) + i17], z3);
                                                            }
                                                            j7 >>= 8;
                                                        }
                                                        if (i16 != 8) {
                                                            break;
                                                        }
                                                        if (i15 != length2) {
                                                            break;
                                                        }
                                                        i15++;
                                                        i13 = i8;
                                                        i14 = i9;
                                                        c4 = 7;
                                                    }
                                                }
                                            }
                                        } else {
                                            objArr6 = objArr7;
                                            g6 = g7;
                                            i8 = i13;
                                            i9 = i14;
                                            b((G) objE, z3);
                                        }
                                    }
                                    i10 = 8;
                                }
                                objArr6 = objArr7;
                                g6 = g7;
                                i8 = i13;
                                i9 = i14;
                                i10 = 8;
                            } else {
                                objArr6 = objArr7;
                                g6 = g7;
                                i8 = i13;
                                i9 = i14;
                                i10 = i11;
                            }
                            j6 >>= i10;
                            i14 = i9 + 1;
                            i11 = i10;
                            g7 = g6;
                            i13 = i8;
                            c4 = 7;
                            objArr7 = objArr6;
                        }
                        objArr5 = objArr7;
                        g5 = g7;
                        if (i13 != i11) {
                            break;
                        }
                    } else {
                        objArr5 = objArr7;
                        g5 = g7;
                    }
                    if (i12 == length) {
                        break;
                    }
                    i12++;
                    objArr7 = objArr5;
                    g7 = g5;
                    c4 = 7;
                    j5 = -9187201950435737472L;
                    i11 = 8;
                }
            }
        } else {
            A.G g8 = g7;
            for (Object obj2 : set) {
                if (obj2 instanceof C0133s0) {
                    ((C0133s0) obj2).c(null);
                    g4 = g8;
                } else {
                    b(obj2, z3);
                    g4 = g8;
                    Object objE2 = ((p041l.A) g4.f30e).e(obj2);
                    if (objE2 != null) {
                        if (objE2 instanceof p041l.D) {
                            p041l.D d6 = (p041l.D) objE2;
                            Object[] objArr9 = d6.f8716b;
                            long[] jArr8 = d6.f8715a;
                            int length3 = jArr8.length - 2;
                            if (length3 >= 0) {
                                int i18 = 0;
                                while (true) {
                                    long j8 = jArr8[i18];
                                    if ((((~j8) << 7) & j8 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i18 != length3) {
                                            break;
                                            break;
                                        }
                                        i18++;
                                    } else {
                                        int i19 = 8 - ((~(i18 - length3)) >>> 31);
                                        for (int i20 = 0; i20 < i19; i20++) {
                                            if ((j8 & 255) < 128) {
                                                b((G) objArr9[(i18 << 3) + i20], z3);
                                            }
                                            j8 >>= 8;
                                        }
                                        if (i19 != 8) {
                                            break;
                                        } else if (i18 != length3) {
                                            break;
                                        } else {
                                            i18++;
                                        }
                                    }
                                }
                            }
                        } else {
                            b((G) objE2, z3);
                        }
                    }
                }
                g8 = g4;
            }
        }
        String str6 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>";
        A.G g9 = this.f2127j;
        p041l.D d7 = this.f2128k;
        if (z3) {
            p041l.D d8 = this.f2129l;
            if (d8.h()) {
                p041l.A a3 = (p041l.A) g9.f30e;
                long[] jArr9 = a3.f8695a;
                int length4 = jArr9.length - 2;
                if (length4 >= 0) {
                    int i21 = 0;
                    while (true) {
                        long j9 = jArr9[i21];
                        if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i22 = 8 - ((~(i21 - length4)) >>> 31);
                            int i23 = 0;
                            while (i23 < i22) {
                                if ((j9 & 255) < 128) {
                                    int i24 = (i21 << 3) + i23;
                                    Object obj3 = a3.f8696b[i24];
                                    Object obj4 = a3.f8697c[i24];
                                    if (obj4 instanceof p041l.D) {
                                        E2.l.c(str6, obj4);
                                        p041l.D d9 = (p041l.D) obj4;
                                        Object[] objArr10 = d9.f8716b;
                                        long[] jArr10 = d9.f8715a;
                                        jArr3 = jArr9;
                                        int length5 = jArr10.length - 2;
                                        str5 = str6;
                                        i6 = length4;
                                        i7 = i21;
                                        if (length5 >= 0) {
                                            int i25 = 0;
                                            while (true) {
                                                long j10 = jArr10[i25];
                                                j4 = j9;
                                                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i26 = 8 - ((~(i25 - length5)) >>> 31);
                                                    int i27 = 0;
                                                    while (i27 < i26) {
                                                        if ((j10 & 255) < 128) {
                                                            jArr5 = jArr10;
                                                            int i28 = (i25 << 3) + i27;
                                                            objArr4 = objArr10;
                                                            C0133s0 c0133s0 = (C0133s0) objArr10[i28];
                                                            if (d8.c(c0133s0) || d7.c(c0133s0)) {
                                                                d9.k(i28);
                                                            }
                                                        } else {
                                                            jArr5 = jArr10;
                                                            objArr4 = objArr10;
                                                        }
                                                        j10 >>= 8;
                                                        i27++;
                                                        jArr10 = jArr5;
                                                        objArr10 = objArr4;
                                                    }
                                                    jArr4 = jArr10;
                                                    objArr3 = objArr10;
                                                    if (i26 != 8) {
                                                        break;
                                                    }
                                                } else {
                                                    jArr4 = jArr10;
                                                    objArr3 = objArr10;
                                                }
                                                if (i25 == length5) {
                                                    break;
                                                }
                                                i25++;
                                                j9 = j4;
                                                jArr10 = jArr4;
                                                objArr10 = objArr3;
                                            }
                                        } else {
                                            j4 = j9;
                                        }
                                        zG = d9.g();
                                    } else {
                                        str5 = str6;
                                        jArr3 = jArr9;
                                        i6 = length4;
                                        i7 = i21;
                                        j4 = j9;
                                        E2.l.c("null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2", obj4);
                                        C0133s0 c0133s1 = (C0133s0) obj4;
                                        zG = d8.c(c0133s1) || d7.c(c0133s1);
                                    }
                                    if (zG) {
                                        a3.h(i24);
                                    }
                                } else {
                                    str5 = str6;
                                    jArr3 = jArr9;
                                    i6 = length4;
                                    i7 = i21;
                                    j4 = j9;
                                }
                                j9 = j4 >> 8;
                                i23++;
                                length4 = i6;
                                jArr9 = jArr3;
                                str6 = str5;
                                i21 = i7;
                            }
                            str4 = str6;
                            jArr2 = jArr9;
                            int i29 = length4;
                            int i30 = i21;
                            if (i22 != 8) {
                                break;
                            }
                            length4 = i29;
                            i5 = i30;
                        } else {
                            str4 = str6;
                            jArr2 = jArr9;
                            i5 = i21;
                        }
                        if (i5 == length4) {
                            break;
                        }
                        i21 = i5 + 1;
                        jArr9 = jArr2;
                        str6 = str4;
                    }
                }
                d8.b();
                h();
                return;
            }
        }
        String str7 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>";
        if (d7.h()) {
            p041l.A a4 = (p041l.A) g9.f30e;
            long[] jArr11 = a4.f8695a;
            int length6 = jArr11.length - 2;
            if (length6 >= 0) {
                int i31 = 0;
                while (true) {
                    long j11 = jArr11[i31];
                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i32 = 8 - ((~(i31 - length6)) >>> 31);
                        int i33 = 0;
                        while (i33 < i32) {
                            if ((j11 & 255) < 128) {
                                int i34 = (i31 << 3) + i33;
                                Object obj5 = a4.f8696b[i34];
                                Object obj6 = a4.f8697c[i34];
                                if (obj6 instanceof p041l.D) {
                                    String str8 = str7;
                                    E2.l.c(str8, obj6);
                                    p041l.D d10 = (p041l.D) obj6;
                                    Object[] objArr11 = d10.f8716b;
                                    long[] jArr12 = d10.f8715a;
                                    int length7 = jArr12.length - 2;
                                    if (length7 >= 0) {
                                        int i35 = 0;
                                        while (true) {
                                            long j12 = jArr12[i35];
                                            long[] jArr13 = jArr12;
                                            i4 = i32;
                                            if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                int i36 = 8 - ((~(i35 - length7)) >>> 31);
                                                int i37 = 0;
                                                while (i37 < i36) {
                                                    if ((j12 & 255) < 128) {
                                                        str3 = str8;
                                                        int i38 = (i35 << 3) + i37;
                                                        objArr2 = objArr11;
                                                        if (d7.c((C0133s0) objArr11[i38])) {
                                                            d10.k(i38);
                                                        }
                                                    } else {
                                                        str3 = str8;
                                                        objArr2 = objArr11;
                                                    }
                                                    j12 >>= 8;
                                                    i37++;
                                                    str8 = str3;
                                                    objArr11 = objArr2;
                                                }
                                                str2 = str8;
                                                objArr = objArr11;
                                                if (i36 != 8) {
                                                    break;
                                                }
                                            } else {
                                                str2 = str8;
                                                objArr = objArr11;
                                            }
                                            if (i35 == length7) {
                                                break;
                                            }
                                            i35++;
                                            i32 = i4;
                                            jArr12 = jArr13;
                                            str8 = str2;
                                            objArr11 = objArr;
                                        }
                                    } else {
                                        str2 = str8;
                                        i4 = i32;
                                    }
                                    zC = d10.g();
                                } else {
                                    i4 = i32;
                                    str2 = str7;
                                    E2.l.c("null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2", obj6);
                                    zC = d7.c((C0133s0) obj6);
                                }
                                if (zC) {
                                    a4.h(i34);
                                }
                            } else {
                                jArr11 = jArr11;
                                i31 = i31;
                                i4 = i32;
                                str2 = str7;
                                i33 = i33;
                            }
                            j11 >>= 8;
                            i33++;
                            i31 = i31;
                            jArr11 = jArr11;
                            i32 = i4;
                            str7 = str2;
                        }
                        jArr = jArr11;
                        int i39 = i31;
                        str = str7;
                        if (i32 != 8) {
                            break;
                        } else {
                            i31 = i39;
                        }
                    } else {
                        jArr = jArr11;
                        str = str7;
                    }
                    if (i31 == length6) {
                        break;
                    }
                    i31++;
                    jArr11 = jArr;
                    str7 = str;
                }
            }
            h();
            d7.b();
        }
    }

    public final void d() {
        synchronized (this.f2124g) {
            try {
                e(this.f2131n);
                n();
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.f2125h.f8713d.g()) {
                            p041l.C c4 = this.f2125h;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!c4.f8713d.g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = c4.iterator();
                                    while (((M2.k) ((M2.h) it).f2543e).hasNext()) {
                                        A0 a3 = (A0) ((M2.k) ((M2.h) it).f2543e).next();
                                        ((M2.h) it).remove();
                                        a3.c();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e4) {
                        a();
                        throw e4;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01f1  */
    public final void e(C0153a c0153a) throws Throwable {
        C0134t c0134t;
        long[] jArr;
        int i4;
        C0134t c0134t2;
        long[] jArr2;
        int i5;
        int i6;
        char c4;
        long j4;
        int i7;
        boolean zG;
        long[] jArr3;
        long[] jArr4;
        C0091h c0091h = this.f2122e;
        C0153a c0153a2 = this.f2132o;
        C0134t c0134t3 = new C0134t(this.f2125h);
        try {
            if (c0153a.f2340p.f0()) {
                if (c0153a2.f2340p.f0()) {
                    c0134t3.d();
                    return;
                }
                return;
            }
            try {
                Trace.beginSection("Compose:applyChanges");
                try {
                    H0 h0I = this.f2126i.i();
                    int i8 = 0;
                    try {
                        c0153a.f2340p.e0(c0091h, h0I, c0134t3);
                        h0I.e(true);
                        c0091h.s();
                        Trace.endSection();
                        c0134t3.e();
                        ArrayList arrayList = (ArrayList) c0134t3.f2109e;
                        if (!arrayList.isEmpty()) {
                            Trace.beginSection("Compose:sideeffects");
                            try {
                                int size = arrayList.size();
                                for (int i9 = 0; i9 < size; i9++) {
                                    ((D2.a) arrayList.get(i9)).a();
                                }
                                arrayList.clear();
                                Trace.endSection();
                            } catch (Throwable th) {
                                Trace.endSection();
                                throw th;
                            }
                        }
                        if (this.f2135r) {
                            Trace.beginSection("Compose:unobserve");
                            try {
                                this.f2135r = false;
                                p041l.A a3 = (p041l.A) this.f2127j.f30e;
                                long[] jArr5 = a3.f8695a;
                                int length = jArr5.length - 2;
                                if (length >= 0) {
                                    int i10 = 0;
                                    while (true) {
                                        long j5 = jArr5[i10];
                                        char c5 = 7;
                                        long j6 = -9187201950435737472L;
                                        if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i11 = 8;
                                            int i12 = 8 - ((~(i10 - length)) >>> 31);
                                            int i13 = i8;
                                            while (i13 < i12) {
                                                if ((j5 & 255) < 128) {
                                                    int i14 = (i10 << 3) + i13;
                                                    Object obj = a3.f8696b[i14];
                                                    Object obj2 = a3.f8697c[i14];
                                                    if (obj2 instanceof p041l.D) {
                                                        E2.l.c("null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>", obj2);
                                                        p041l.D d4 = (p041l.D) obj2;
                                                        Object[] objArr = d4.f8716b;
                                                        long[] jArr6 = d4.f8715a;
                                                        int length2 = jArr6.length - 2;
                                                        c0134t2 = c0134t3;
                                                        jArr2 = jArr5;
                                                        if (length2 >= 0) {
                                                            int i15 = 0;
                                                            while (true) {
                                                                try {
                                                                    long j7 = jArr6[i15];
                                                                    i5 = length;
                                                                    i6 = i10;
                                                                    c4 = 7;
                                                                    j4 = -9187201950435737472L;
                                                                    if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                        int i16 = 8 - ((~(i15 - length2)) >>> 31);
                                                                        int i17 = 0;
                                                                        while (i17 < i16) {
                                                                            if ((j7 & 255) < 128) {
                                                                                jArr4 = jArr6;
                                                                                int i18 = (i15 << 3) + i17;
                                                                                if (!((C0133s0) objArr[i18]).b()) {
                                                                                    d4.k(i18);
                                                                                }
                                                                            } else {
                                                                                jArr4 = jArr6;
                                                                            }
                                                                            j7 >>= 8;
                                                                            i17++;
                                                                            jArr6 = jArr4;
                                                                        }
                                                                        jArr3 = jArr6;
                                                                        if (i16 != 8) {
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        jArr3 = jArr6;
                                                                    }
                                                                    if (i15 == length2) {
                                                                        break;
                                                                    }
                                                                    i15++;
                                                                    length = i5;
                                                                    i10 = i6;
                                                                    jArr6 = jArr3;
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    Trace.endSection();
                                                                    throw th;
                                                                }
                                                            }
                                                        } else {
                                                            i5 = length;
                                                            i6 = i10;
                                                            j4 = -9187201950435737472L;
                                                            c4 = 7;
                                                        }
                                                        zG = d4.g();
                                                    } else {
                                                        c0134t2 = c0134t3;
                                                        jArr2 = jArr5;
                                                        i5 = length;
                                                        i6 = i10;
                                                        c4 = c5;
                                                        j4 = -9187201950435737472L;
                                                        E2.l.c("null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2", obj2);
                                                        zG = !((C0133s0) obj2).b();
                                                    }
                                                    if (zG) {
                                                        a3.h(i14);
                                                    }
                                                    i7 = 8;
                                                } else {
                                                    c0134t2 = c0134t3;
                                                    jArr2 = jArr5;
                                                    i5 = length;
                                                    i6 = i10;
                                                    c4 = c5;
                                                    j4 = j6;
                                                    i7 = i11;
                                                }
                                                j5 >>= i7;
                                                i13++;
                                                i11 = i7;
                                                j6 = j4;
                                                c5 = c4;
                                                c0134t3 = c0134t2;
                                                jArr5 = jArr2;
                                                length = i5;
                                                i10 = i6;
                                            }
                                            c0134t = c0134t3;
                                            jArr = jArr5;
                                            int i19 = length;
                                            int i20 = i10;
                                            if (i12 != i11) {
                                                break;
                                            }
                                            length = i19;
                                            i4 = i20;
                                        } else {
                                            c0134t = c0134t3;
                                            jArr = jArr5;
                                            i4 = i10;
                                        }
                                        if (i4 == length) {
                                            break;
                                        }
                                        i10 = i4 + 1;
                                        c0134t3 = c0134t;
                                        jArr5 = jArr;
                                        i8 = 0;
                                    }
                                } else {
                                    c0134t = c0134t3;
                                }
                                h();
                                Trace.endSection();
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            c0134t = c0134t3;
                        }
                        if (c0153a2.f2340p.f0()) {
                            c0134t.d();
                        }
                    } catch (Throwable th4) {
                        try {
                            h0I.e(false);
                            throw th4;
                        } catch (Throwable th5) {
                            th = th5;
                            Trace.endSection();
                            throw th;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                th = th7;
                if (c0153a2.f2340p.f0()) {
                    c0134t3.d();
                }
                throw th;
            }
        } catch (Throwable th8) {
            th = th8;
            if (c0153a2.f2340p.f0()) {
                c0134t3.d();
            }
            throw th;
        }
    }

    public final void f() {
        synchronized (this.f2124g) {
            try {
                if (this.f2132o.f2340p.g0()) {
                    e(this.f2132o);
                }
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.f2125h.f8713d.g()) {
                            p041l.C c4 = this.f2125h;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!c4.f8713d.g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = c4.iterator();
                                    while (((M2.k) ((M2.h) it).f2543e).hasNext()) {
                                        A0 a3 = (A0) ((M2.k) ((M2.h) it).f2543e).next();
                                        ((M2.h) it).remove();
                                        a3.c();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e4) {
                        a();
                        throw e4;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    public final void g() {
        synchronized (this.f2124g) {
            try {
                this.f2137t.f2080u = null;
                if (!this.f2125h.f8713d.g()) {
                    p041l.C c4 = this.f2125h;
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!c4.f8713d.g()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = c4.iterator();
                            while (((M2.k) ((M2.h) it).f2543e).hasNext()) {
                                A0 a3 = (A0) ((M2.k) ((M2.h) it).f2543e).next();
                                ((M2.h) it).remove();
                                a3.c();
                            }
                            Trace.endSection();
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                try {
                    try {
                        if (!this.f2125h.f8713d.g()) {
                            p041l.C c5 = this.f2125h;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!c5.f8713d.g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it2 = c5.iterator();
                                    while (((M2.k) ((M2.h) it2).f2543e).hasNext()) {
                                        A0 a4 = (A0) ((M2.k) ((M2.h) it2).f2543e).next();
                                        ((M2.h) it2).remove();
                                        a4.c();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th3) {
                                    Trace.endSection();
                                    throw th3;
                                }
                            }
                        }
                        throw th2;
                    } catch (Exception e4) {
                        a();
                        throw e4;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    public final void h() {
        long[] jArr;
        long[] jArr2;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean zG;
        Object[] objArr;
        long[] jArr3;
        Object[] objArr2;
        long[] jArr4;
        C0136u c0136u = this;
        p041l.A a3 = (p041l.A) c0136u.f2130m.f30e;
        long[] jArr5 = a3.f8695a;
        int length = jArr5.length - 2;
        long j4 = 255;
        char c4 = 7;
        long j5 = -9187201950435737472L;
        int i8 = 8;
        if (length >= 0) {
            int i9 = 0;
            while (true) {
                long j6 = jArr5[i9];
                if ((((~j6) << c4) & j6 & j5) != j5) {
                    int i10 = 8 - ((~(i9 - length)) >>> 31);
                    int i11 = 0;
                    while (i11 < i10) {
                        if ((j6 & j4) < 128) {
                            int i12 = (i9 << 3) + i11;
                            Object obj = a3.f8696b[i12];
                            Object obj2 = a3.f8697c[i12];
                            boolean z3 = obj2 instanceof p041l.D;
                            A.G g4 = c0136u.f2127j;
                            if (z3) {
                                E2.l.c("null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>", obj2);
                                p041l.D d4 = (p041l.D) obj2;
                                Object[] objArr3 = d4.f8716b;
                                long[] jArr6 = d4.f8715a;
                                int length2 = jArr6.length - 2;
                                jArr2 = jArr5;
                                i4 = length;
                                if (length2 >= 0) {
                                    int i13 = 0;
                                    while (true) {
                                        long j7 = jArr6[i13];
                                        i5 = i10;
                                        i6 = i11;
                                        if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i14 = 8 - ((~(i13 - length2)) >>> 31);
                                            int i15 = 0;
                                            while (i15 < i14) {
                                                if ((j7 & 255) < 128) {
                                                    jArr4 = jArr6;
                                                    int i16 = (i13 << 3) + i15;
                                                    objArr2 = objArr3;
                                                    if (!((p041l.A) g4.f30e).b((G) objArr3[i16])) {
                                                        d4.k(i16);
                                                    }
                                                } else {
                                                    objArr2 = objArr3;
                                                    jArr4 = jArr6;
                                                }
                                                j7 >>= 8;
                                                i15++;
                                                jArr6 = jArr4;
                                                objArr3 = objArr2;
                                            }
                                            objArr = objArr3;
                                            jArr3 = jArr6;
                                            if (i14 != 8) {
                                                break;
                                            }
                                        } else {
                                            objArr = objArr3;
                                            jArr3 = jArr6;
                                        }
                                        if (i13 == length2) {
                                            break;
                                        }
                                        i13++;
                                        i10 = i5;
                                        i11 = i6;
                                        jArr6 = jArr3;
                                        objArr3 = objArr;
                                    }
                                } else {
                                    i5 = i10;
                                    i6 = i11;
                                }
                                zG = d4.g();
                            } else {
                                jArr2 = jArr5;
                                i4 = length;
                                i5 = i10;
                                i6 = i11;
                                E2.l.c("null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2", obj2);
                                zG = !((p041l.A) g4.f30e).b((G) obj2);
                            }
                            if (zG) {
                                a3.h(i12);
                            }
                            i7 = 8;
                        } else {
                            jArr2 = jArr5;
                            i4 = length;
                            i5 = i10;
                            i6 = i11;
                            i7 = i8;
                        }
                        j6 >>= i7;
                        i11 = i6 + 1;
                        i8 = i7;
                        jArr5 = jArr2;
                        length = i4;
                        i10 = i5;
                        j4 = 255;
                        c0136u = this;
                    }
                    jArr = jArr5;
                    int i17 = length;
                    if (i10 != i8) {
                        break;
                    } else {
                        length = i17;
                    }
                } else {
                    jArr = jArr5;
                }
                if (i9 == length) {
                    break;
                }
                i9++;
                c0136u = this;
                jArr5 = jArr;
                j4 = 255;
                c4 = 7;
                j5 = -9187201950435737472L;
                i8 = 8;
            }
        }
        p041l.D d5 = this.f2129l;
        if (!d5.h()) {
            return;
        }
        Object[] objArr4 = d5.f8716b;
        long[] jArr7 = d5.f8715a;
        int length3 = jArr7.length - 2;
        if (length3 < 0) {
            return;
        }
        int i18 = 0;
        while (true) {
            long j8 = jArr7[i18];
            if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i19 = 8 - ((~(i18 - length3)) >>> 31);
                for (int i20 = 0; i20 < i19; i20++) {
                    if ((j8 & 255) < 128) {
                        int i21 = (i18 << 3) + i20;
                        if (!(((C0133s0) objArr4[i21]).f2104g != null)) {
                            d5.k(i21);
                        }
                    }
                    j8 >>= 8;
                }
                if (i19 != 8) {
                    return;
                }
            }
            if (i18 == length3) {
                return;
            } else {
                i18++;
            }
        }
    }

    public final void i(R.a aVar) throws Exception {
        try {
            synchronized (this.f2124g) {
                m();
                A.G g4 = this.f2134q;
                this.f2134q = new A.G(10);
                try {
                    s();
                    C0127p c0127p = this.f2137t;
                    if (!c0127p.f2064e.f2340p.f0()) {
                        C0103d.y("Expected applyChanges() to have been called");
                        throw null;
                    }
                    c0127p.o(g4, aVar);
                } catch (Exception e4) {
                    this.f2134q = g4;
                    throw e4;
                }
            }
        } catch (Throwable th) {
            try {
                if (!this.f2125h.f8713d.g()) {
                    p041l.C c4 = this.f2125h;
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!c4.f8713d.g()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = c4.iterator();
                            while (((M2.k) ((M2.h) it).f2543e).hasNext()) {
                                A0 a3 = (A0) ((M2.k) ((M2.h) it).f2543e).next();
                                ((M2.h) it).remove();
                                a3.c();
                            }
                            Trace.endSection();
                        } catch (Throwable th2) {
                            Trace.endSection();
                            throw th2;
                        }
                    }
                }
                throw th;
            } catch (Exception e5) {
                a();
                throw e5;
            }
        }
    }

    public final void j(R.a aVar) {
        if (this.f2138u) {
            C0103d.Y("The composition is disposed");
            throw null;
        }
        this.f2121d.a(this, aVar);
    }

    public final void k() {
        synchronized (this.f2124g) {
            try {
                boolean z3 = this.f2126i.f1867e > 0;
                if (z3 || !this.f2125h.f8713d.g()) {
                    Trace.beginSection("Compose:deactivate");
                    try {
                        C0134t c0134t = new C0134t(this.f2125h);
                        if (z3) {
                            H0 h0I = this.f2126i.i();
                            try {
                                C0103d.D(h0I, c0134t);
                                h0I.e(true);
                                this.f2122e.s();
                                c0134t.e();
                            } catch (Throwable th) {
                                h0I.e(false);
                                throw th;
                            }
                        }
                        c0134t.d();
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                ((p041l.A) this.f2127j.f30e).a();
                ((p041l.A) this.f2130m.f30e).a();
                ((p041l.A) this.f2134q.f30e).a();
                this.f2131n.f2340p.d0();
                this.f2132o.f2340p.d0();
                C0127p c0127p = this.f2137t;
                c0127p.D.f883d.clear();
                c0127p.f2077r.clear();
                c0127p.f2064e.f2340p.d0();
                c0127p.f2080u = null;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void l() {
        synchronized (this.f2124g) {
            try {
                C0127p c0127p = this.f2137t;
                if (c0127p.E) {
                    C0103d.Y("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                    throw null;
                }
                if (!this.f2138u) {
                    this.f2138u = true;
                    R.a aVar = AbstractC0113i.f2015b;
                    C0153a c0153a = c0127p.f2054K;
                    if (c0153a != null) {
                        e(c0153a);
                    }
                    boolean z3 = this.f2126i.f1867e > 0;
                    if (z3 || !this.f2125h.f8713d.g()) {
                        C0134t c0134t = new C0134t(this.f2125h);
                        if (z3) {
                            H0 h0I = this.f2126i.i();
                            try {
                                C0103d.S(h0I, c0134t);
                                h0I.e(true);
                                this.f2122e.c();
                                this.f2122e.s();
                                c0134t.e();
                            } catch (Throwable th) {
                                h0I.e(false);
                                throw th;
                            }
                        }
                        c0134t.d();
                    }
                    C0127p c0127p2 = this.f2137t;
                    c0127p2.getClass();
                    Trace.beginSection("Compose:Composer.dispose");
                    try {
                        c0127p2.f2061b.n(c0127p2);
                        c0127p2.D.f883d.clear();
                        c0127p2.f2077r.clear();
                        c0127p2.f2064e.f2340p.d0();
                        c0127p2.f2080u = null;
                        c0127p2.f2060a.c();
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        this.f2121d.o(this);
    }

    public final void m() {
        AtomicReference atomicReference = this.f2123f;
        Object obj = C0103d.f1996g;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (andSet.equals(obj)) {
                C0103d.z("pending composition has not been applied");
                throw null;
            }
            if (andSet instanceof Set) {
                c((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                C0103d.z("corrupt pendingModifications drain: " + atomicReference);
                throw null;
            }
            for (Set set : (Set[]) andSet) {
                c(set, true);
            }
        }
    }

    public final void n() {
        AtomicReference atomicReference = this.f2123f;
        Object andSet = atomicReference.getAndSet(null);
        if (E2.l.a(andSet, C0103d.f1996g)) {
            return;
        }
        if (andSet instanceof Set) {
            c((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                c(set, false);
            }
            return;
        }
        if (andSet == null) {
            C0103d.z("calling recordModificationsOf and applyChanges concurrently is not supported");
            throw null;
        }
        C0103d.z("corrupt pendingModifications drain: " + atomicReference);
        throw null;
    }

    public final void o(ArrayList arrayList) throws Exception {
        if (arrayList.size() > 0) {
            ((AbstractC0098a0) ((p064q2.i) arrayList.get(0)).f10128d).getClass();
            throw null;
        }
        C0103d.T(true);
        try {
            C0127p c0127p = this.f2137t;
            c0127p.getClass();
            try {
                c0127p.D(arrayList);
                c0127p.j();
            } catch (Throwable th) {
                c0127p.a();
                throw th;
            }
        } catch (Throwable th2) {
            p041l.C c4 = this.f2125h;
            try {
                if (!c4.f8713d.g()) {
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!c4.f8713d.g()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = c4.iterator();
                            while (((M2.k) ((M2.h) it).f2543e).hasNext()) {
                                A0 a3 = (A0) ((M2.k) ((M2.h) it).f2543e).next();
                                ((M2.h) it).remove();
                                a3.c();
                            }
                            Trace.endSection();
                        } catch (Throwable th3) {
                            Trace.endSection();
                            throw th3;
                        }
                    }
                }
                throw th2;
            } catch (Exception e4) {
                a();
                throw e4;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00e2 A[Catch: all -> 0x007a, LOOP:0: B:52:0x00a8->B:64:0x00e2, LOOP_END, TryCatch #0 {all -> 0x007a, blocks: (B:28:0x0052, B:30:0x0059, B:37:0x0068, B:39:0x006d, B:42:0x007d, B:44:0x0081, B:45:0x008d, B:47:0x0099, B:49:0x009d, B:52:0x00a8, B:54:0x00b8, B:56:0x00c4, B:58:0x00ce, B:61:0x00d9, B:64:0x00e2, B:65:0x00e6, B:68:0x00eb), top: B:79:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x00eb A[Catch: all -> 0x007a, EDGE_INSN: B:68:0x00eb->B:69:0x00f0 BREAK  A[LOOP:0: B:52:0x00a8->B:64:0x00e2], TRY_LEAVE, TryCatch #0 {all -> 0x007a, blocks: (B:28:0x0052, B:30:0x0059, B:37:0x0068, B:39:0x006d, B:42:0x007d, B:44:0x0081, B:45:0x008d, B:47:0x0099, B:49:0x009d, B:52:0x00a8, B:54:0x00b8, B:56:0x00c4, B:58:0x00ce, B:61:0x00d9, B:64:0x00e2, B:65:0x00e6, B:68:0x00eb), top: B:79:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x00eb A[SYNTHETIC] */
    public final int p(C0133s0 c0133s0, Object obj) {
        int iU;
        int i4 = c0133s0.f2098a;
        if ((i4 & 2) != 0) {
            c0133s0.f2098a = i4 | 4;
        }
        C0101c c0101c = c0133s0.f2100c;
        if (c0101c != null && c0101c.a()) {
            F0 f4 = this.f2126i;
            f4.getClass();
            if (!(c0101c.a() && (iU = C0103d.U(f4.f1873k, c0101c.f1989a, f4.f1867e)) >= 0 && E2.l.a(f4.f1873k.get(iU), c0101c))) {
                synchronized (this.f2124g) {
                }
                return 1;
            }
            if (c0133s0.f2101d != null) {
                synchronized (this.f2124g) {
                    try {
                        C0127p c0127p = this.f2137t;
                        if (c0127p.E && c0127p.b0(c0133s0, obj)) {
                            return 4;
                        }
                        s();
                        if (obj == null) {
                            ((p041l.A) this.f2134q.f30e).i(c0133s0, W.f1974h);
                        } else if (obj instanceof G) {
                            Object objE = ((p041l.A) this.f2134q.f30e).e(c0133s0);
                            if (objE == null) {
                                this.f2134q.d(c0133s0, obj);
                                break;
                            }
                            if (objE instanceof p041l.D) {
                                p041l.D d4 = (p041l.D) objE;
                                Object[] objArr = d4.f8716b;
                                long[] jArr = d4.f8715a;
                                int length = jArr.length - 2;
                                if (length < 0) {
                                    this.f2134q.d(c0133s0, obj);
                                    break;
                                }
                                int i5 = 0;
                                loop0: while (true) {
                                    long j4 = jArr[i5];
                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i6 = 8 - ((~(i5 - length)) >>> 31);
                                        for (int i7 = 0; i7 < i6; i7++) {
                                            if ((j4 & 255) < 128 && objArr[(i5 << 3) + i7] == W.f1974h) {
                                                break loop0;
                                            }
                                            j4 >>= 8;
                                        }
                                        if (i6 == 8) {
                                            if (i5 == length) {
                                                i5++;
                                            }
                                        }
                                        this.f2134q.d(c0133s0, obj);
                                        break;
                                    }
                                    if (i5 == length) {
                                        this.f2134q.d(c0133s0, obj);
                                        break;
                                    }
                                    i5++;
                                }
                            } else {
                                if (objE != W.f1974h) {
                                    this.f2134q.d(c0133s0, obj);
                                    break;
                                }
                            }
                        } else {
                            ((p041l.A) this.f2134q.f30e).i(c0133s0, W.f1974h);
                        }
                        this.f2121d.i(this);
                        return this.f2137t.E ? 3 : 2;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        return 1;
    }

    public final void q() {
        C0136u c0136u;
        synchronized (this.f2124g) {
            try {
                for (Object obj : this.f2126i.f1868f) {
                    C0133s0 c0133s0 = obj instanceof C0133s0 ? (C0133s0) obj : null;
                    if (c0133s0 != null && (c0136u = c0133s0.f2099b) != null) {
                        c0136u.p(c0133s0, null);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void r(Object obj) {
        Object objE = ((p041l.A) this.f2127j.f30e).e(obj);
        if (objE == null) {
            return;
        }
        boolean z3 = objE instanceof p041l.D;
        A.G g4 = this.f2133p;
        if (!z3) {
            C0133s0 c0133s0 = (C0133s0) objE;
            if (c0133s0.c(obj) == 4) {
                g4.d(obj, c0133s0);
                return;
            }
            return;
        }
        p041l.D d4 = (p041l.D) objE;
        Object[] objArr = d4.f8716b;
        long[] jArr = d4.f8715a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i4 = 0;
        while (true) {
            long j4 = jArr[i4];
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i5 = 8 - ((~(i4 - length)) >>> 31);
                for (int i6 = 0; i6 < i5; i6++) {
                    if ((255 & j4) < 128) {
                        C0133s0 c0133s1 = (C0133s0) objArr[(i4 << 3) + i6];
                        if (c0133s1.c(obj) == 4) {
                            g4.d(obj, c0133s1);
                        }
                    }
                    j4 >>= 8;
                }
                if (i5 != 8) {
                    return;
                }
            }
            if (i4 == length) {
                return;
            } else {
                i4++;
            }
        }
    }

    public final void s() {
        if (this.f2136s.f2153a) {
            return;
        }
        this.f2121d.getClass();
        E2.l.a(null, null);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0063 A[LOOP:0: B:7:0x001c->B:21:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x008b A[SYNTHETIC] */
    public final boolean t(Set set) {
        boolean z3 = set instanceof L.f;
        A.G g4 = this.f2130m;
        A.G g5 = this.f2127j;
        if (z3) {
            p041l.D d4 = ((L.f) set).f2489d;
            Object[] objArr = d4.f8716b;
            long[] jArr = d4.f8715a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i4 = 0;
                loop0: while (true) {
                    long j4 = jArr[i4];
                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                        for (int i6 = 0; i6 < i5; i6++) {
                            if ((255 & j4) < 128) {
                                Object obj = objArr[(i4 << 3) + i6];
                                if (((p041l.A) g5.f30e).b(obj) || ((p041l.A) g4.f30e).b(obj)) {
                                    break loop0;
                                }
                            }
                            j4 >>= 8;
                        }
                        if (i5 == 8) {
                            if (i4 != length) {
                                i4++;
                            }
                        }
                    } else if (i4 != length) {
                        i4++;
                    }
                }
                return true;
            }
        } else {
            for (Object obj2 : set) {
                if (((p041l.A) g5.f30e).b(obj2) || ((p041l.A) g4.f30e).b(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean u() {
        boolean zG;
        synchronized (this.f2124g) {
            try {
                m();
                try {
                    A.G g4 = this.f2134q;
                    this.f2134q = new A.G(10);
                    try {
                        s();
                        zG = this.f2137t.G(g4);
                        if (!zG) {
                            n();
                        }
                    } catch (Exception e4) {
                        this.f2134q = g4;
                        throw e4;
                    }
                } catch (Throwable th) {
                    try {
                        if (!this.f2125h.f8713d.g()) {
                            p041l.C c4 = this.f2125h;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!c4.f8713d.g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = c4.iterator();
                                    while (((M2.k) ((M2.h) it).f2543e).hasNext()) {
                                        A0 a3 = (A0) ((M2.k) ((M2.h) it).f2543e).next();
                                        ((M2.h) it).remove();
                                        a3.c();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e5) {
                        a();
                        throw e5;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return zG;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v8, resolved type: java.util.Set[] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void v(L.f fVar) {
        Object obj;
        while (true) {
            Object obj2 = this.f2123f.get();
            if (obj2 == null ? true : obj2.equals(C0103d.f1996g)) {
                obj = fVar;
            } else if (obj2 instanceof Set) {
                obj = new Set[]{obj2, fVar};
            } else {
                if (!(obj2 instanceof Object[])) {
                    throw new IllegalStateException(("corrupt pendingModifications: " + this.f2123f).toString());
                }
                E2.l.c("null cannot be cast to non-null type kotlin.Array<kotlin.collections.Set<kotlin.Any>>", obj2);
                Set[] setArr = (Set[]) obj2;
                E2.l.e("<this>", setArr);
                int length = setArr.length;
                Object[] objArrCopyOf = Arrays.copyOf(setArr, length + 1);
                objArrCopyOf[length] = fVar;
                obj = objArrCopyOf;
            }
            AtomicReference atomicReference = this.f2123f;
            do {
                if (atomicReference.compareAndSet(obj2, obj)) {
                    if (obj2 == null) {
                        synchronized (this.f2124g) {
                            n();
                        }
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == obj2);
        }
    }

    public final void w(Object obj) {
        C0133s0 c0133s0Z;
        boolean z3;
        boolean z4;
        int i4;
        int i5;
        C0127p c0127p = this.f2137t;
        if (c0127p.f2085z <= 0 && (c0133s0Z = c0127p.z()) != null) {
            boolean z5 = true;
            int i6 = c0133s0Z.f2098a | 1;
            c0133s0Z.f2098a = i6;
            if ((i6 & 32) == 0) {
                p041l.x xVar = c0133s0Z.f2103f;
                if (xVar == null) {
                    xVar = new p041l.x();
                    c0133s0Z.f2103f = xVar;
                }
                int i7 = c0133s0Z.f2102e;
                int iB = xVar.b(obj);
                if (iB < 0) {
                    iB = ~iB;
                    i5 = -1;
                } else {
                    i5 = xVar.f8808c[iB];
                }
                xVar.f8807b[iB] = obj;
                xVar.f8808c[iB] = i7;
                if (i5 == c0133s0Z.f2102e) {
                    return;
                }
            }
            if (obj instanceof T.z) {
                ((T.z) obj).e(1);
            }
            this.f2127j.d(obj, c0133s0Z);
            if (obj instanceof G) {
                G g4 = (G) obj;
                E eI = g4.i();
                A.G g5 = this.f2130m;
                g5.v(obj);
                p041l.x xVar2 = eI.f1844e;
                Object[] objArr = xVar2.f8807b;
                long[] jArr = xVar2.f8806a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i8 = 0;
                    while (true) {
                        long j4 = jArr[i8];
                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i9 = 8;
                            int i10 = 8 - ((~(i8 - length)) >>> 31);
                            int i11 = 0;
                            while (i11 < i10) {
                                if ((j4 & 255) < 128) {
                                    T.y yVar = (T.y) objArr[(i8 << 3) + i11];
                                    if (yVar instanceof T.z) {
                                        z4 = true;
                                        ((T.z) yVar).e(1);
                                    } else {
                                        z4 = true;
                                    }
                                    g5.d(yVar, obj);
                                    i4 = 8;
                                } else {
                                    z4 = z5;
                                    i4 = i9;
                                }
                                j4 >>= i4;
                                i11++;
                                i9 = i4;
                                z5 = z4;
                            }
                            z3 = z5;
                            if (i10 != i9) {
                                break;
                            }
                        } else {
                            z3 = z5;
                        }
                        if (i8 == length) {
                            break;
                        }
                        i8++;
                        z5 = z3;
                    }
                }
                Object obj2 = eI.f1845f;
                p041l.A a3 = c0133s0Z.f2104g;
                if (a3 == null) {
                    a3 = new p041l.A();
                    c0133s0Z.f2104g = a3;
                }
                a3.i(g4, obj2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x005d A[Catch: all -> 0x0053, LOOP:0: B:11:0x0023->B:23:0x005d, LOOP_END, TryCatch #0 {all -> 0x0053, blocks: (B:4:0x0003, B:6:0x0012, B:8:0x0016, B:11:0x0023, B:13:0x0033, B:15:0x003f, B:17:0x0048, B:20:0x0055, B:23:0x005d, B:24:0x0060), top: B:29:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0065 A[EDGE_INSN: B:31:0x0065->B:25:0x0065 BREAK  A[LOOP:0: B:11:0x0023->B:23:0x005d], SYNTHETIC] */
    public final void x(Object obj) {
        synchronized (this.f2124g) {
            try {
                r(obj);
                Object objE = ((p041l.A) this.f2130m.f30e).e(obj);
                if (objE != null) {
                    if (objE instanceof p041l.D) {
                        p041l.D d4 = (p041l.D) objE;
                        Object[] objArr = d4.f8716b;
                        long[] jArr = d4.f8715a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i4 = 0;
                            while (true) {
                                long j4 = jArr[i4];
                                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                                    if (i4 != length) {
                                        break;
                                        break;
                                    }
                                    i4++;
                                } else {
                                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                                    for (int i6 = 0; i6 < i5; i6++) {
                                        if ((255 & j4) < 128) {
                                            r((G) objArr[(i4 << 3) + i6]);
                                        }
                                        j4 >>= 8;
                                    }
                                    if (i5 != 8) {
                                        break;
                                    } else if (i4 != length) {
                                        break;
                                    } else {
                                        i4++;
                                    }
                                }
                            }
                        }
                    } else {
                        r((G) objE);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
