package J;

import T.C0184c;
import android.os.Trace;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: J.x0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0143x0 extends E2.m implements D2.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0147z0 f2154e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p041l.D f2155f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p041l.D f2156g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f2157h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ List f2158i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p041l.D f2159j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ List f2160k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ p041l.D f2161l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Set f2162m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0143x0(C0147z0 c0147z0, p041l.D d4, p041l.D d5, List list, List list2, p041l.D d6, List list3, p041l.D d7, Set set) {
        super(1);
        this.f2154e = c0147z0;
        this.f2155f = d4;
        this.f2156g = d5;
        this.f2157h = list;
        this.f2158i = list2;
        this.f2159j = d6;
        this.f2160k = list3;
        this.f2161l = d7;
        this.f2162m = set;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:294:0x02c9 */
    /* JADX WARN: Code duplicated, block: B:108:0x0186  */
    /* JADX WARN: Code duplicated, block: B:113:0x019a  */
    /* JADX WARN: Code duplicated, block: B:117:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:119:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:121:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:134:0x01de  */
    /* JADX WARN: Code duplicated, block: B:136:0x01e4 A[LOOP:2: B:114:0x019b->B:136:0x01e4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:139:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:146:0x020e A[Catch: all -> 0x00de, PHI: r5
      0x020e: PHI (r5v19 J.z0) = (r5v8 J.z0), (r5v11 J.z0) binds: [B:110:0x018f, B:141:0x01f3] A[DONT_GENERATE, DONT_INLINE], TryCatch #20 {all -> 0x00de, blocks: (B:29:0x0067, B:30:0x006c, B:41:0x008e, B:42:0x008f, B:43:0x0095, B:45:0x009c, B:48:0x00a9, B:62:0x00da, B:71:0x00f7, B:105:0x017d, B:100:0x0164, B:109:0x018b, B:143:0x0205, B:140:0x01f0, B:146:0x020e, B:147:0x0210, B:149:0x0214, B:150:0x0215, B:153:0x0229, B:154:0x022a, B:144:0x020a, B:145:0x020d, B:106:0x0182, B:107:0x0185, B:69:0x00f3, B:70:0x00f6, B:67:0x00eb, B:221:0x032a, B:175:0x0264, B:177:0x026d, B:203:0x02d7, B:205:0x02dd, B:206:0x02e0, B:208:0x02e6, B:209:0x02f1, B:211:0x02f7, B:212:0x0304, B:217:0x0310, B:179:0x0275, B:180:0x0277, B:202:0x02d6, B:218:0x031d, B:219:0x031e, B:225:0x0332, B:226:0x0335, B:227:0x0336, B:228:0x0337, B:51:0x00b0, B:53:0x00b7, B:58:0x00c7, B:60:0x00ce, B:66:0x00e1, B:155:0x022b, B:157:0x0232, B:159:0x023a, B:161:0x0240, B:168:0x0250, B:220:0x031f, B:31:0x006d, B:33:0x0073, B:34:0x0076, B:40:0x0089, B:148:0x0211, B:74:0x0107, B:78:0x0115, B:86:0x013a, B:104:0x016e, B:111:0x0191, B:114:0x019b, B:122:0x01c0, B:142:0x01f6, B:181:0x0278, B:183:0x0283, B:185:0x028f, B:187:0x0295, B:190:0x029c, B:191:0x029f, B:193:0x02a7, B:195:0x02b3, B:197:0x02b9, B:200:0x02c9, B:199:0x02c1, B:201:0x02cd), top: B:270:0x0067, inners: #0, #1, #4, #6, #8, #11, #15, #16 }] */
    /* JADX WARN: Code duplicated, block: B:238:0x0191 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:0x0107 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:0x0211 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:275:0x01f0 A[EDGE_INSN: B:275:0x01f0->B:140:0x01f0 BREAK  A[LOOP:2: B:114:0x019b->B:136:0x01e4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x01f0 A[EDGE_INSN: B:276:0x01f0->B:140:0x01f0 BREAK  A[LOOP:2: B:114:0x019b->B:136:0x01e4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:278:0x0164 A[EDGE_INSN: B:278:0x0164->B:100:0x0164 BREAK  A[LOOP:4: B:258:0x0115->B:96:0x0153], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:279:0x0164 A[EDGE_INSN: B:279:0x0164->B:100:0x0164 BREAK  A[LOOP:4: B:258:0x0115->B:96:0x0153], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:281:0x014b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0114  */
    /* JADX WARN: Code duplicated, block: B:81:0x0124  */
    /* JADX WARN: Code duplicated, block: B:83:0x012e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0136  */
    /* JADX WARN: Code duplicated, block: B:95:0x0151 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0153 A[LOOP:4: B:258:0x0115->B:96:0x0153, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:99:0x0160  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v3, types: [int] */
    /* JADX WARN: Type inference failed for: r10v5, types: [int] */
    /* JADX WARN: Type inference failed for: r10v6, types: [int] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v2, types: [int] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [int] */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [int] */
    /* JADX WARN: Type inference failed for: r9v10, types: [int] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12, types: [int] */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v9 */
    @Override // D2.c
    public final Object invoke(Object obj) {
        boolean zU;
        p041l.D d4;
        p041l.D d5;
        C0147z0 c0147z0;
        p041l.D d6;
        p041l.D d7;
        Object[] objArr;
        long[] jArr;
        int length;
        C0147z0 c0147z1;
        int i4;
        long j4;
        int i5;
        int i6;
        Object[] objArr2;
        long[] jArr2;
        int length2;
        C0147z0 c0147z2;
        int i7;
        long j5;
        char c4;
        int i8;
        int i9;
        boolean z3;
        long jLongValue = ((Number) obj).longValue();
        C0147z0 c0147z3 = this.f2154e;
        synchronized (c0147z3.f2180b) {
            zU = c0147z3.u();
        }
        boolean z4 = false;
        if (zU) {
            C0147z0 c0147z4 = this.f2154e;
            Trace.beginSection("Recomposer:animation");
            try {
                c0147z4.f2179a.a(jLongValue);
                synchronized (T.p.f3300b) {
                    p041l.D d8 = ((C0184c) T.p.f3307i.get()).f3261h;
                    z3 = d8 != null && d8.h();
                }
                if (z3) {
                    T.p.a();
                }
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        C0147z0 c0147z5 = this.f2154e;
        p041l.D d9 = this.f2155f;
        p041l.D d10 = this.f2156g;
        ?? r4 = this.f2157h;
        List list = this.f2158i;
        p041l.D d11 = this.f2159j;
        ?? r14 = this.f2160k;
        p041l.D d12 = this.f2161l;
        Set set = this.f2162m;
        Trace.beginSection("Recomposer:recompose");
        try {
            C0147z0.q(c0147z5);
            synchronized (c0147z5.f2180b) {
                try {
                    L.d dVar = c0147z5.f2186h;
                    int i10 = dVar.f2478f;
                    if (i10 > 0) {
                        Object[] objArr3 = dVar.f2476d;
                        int i11 = 0;
                        do {
                            r4.add((C0136u) objArr3[i11]);
                            i11++;
                        } while (i11 < i10);
                    }
                    c0147z5.f2186h.h();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            d9.b();
            d10.b();
            try {
                while (true) {
                    if (r4.isEmpty() && list.isEmpty()) {
                        break;
                    }
                    C0147z0 c0147z6 = c0147z5;
                    p041l.D d13 = d9;
                    p041l.D d14 = d10;
                    try {
                        try {
                            int size = r4.size();
                            for (?? r6 = z4; r6 < size; r6++) {
                                C0136u c0136u = (C0136u) r4.get(r6);
                                d4 = d13;
                                try {
                                    C0136u c0136uP = C0147z0.p(c0147z6, c0136u, d4);
                                    if (c0136uP != null) {
                                        r14.add(c0136uP);
                                    }
                                    d5 = d14;
                                    try {
                                        d5.a(c0136u);
                                        d13 = d4;
                                        d14 = d5;
                                    } catch (Exception e4) {
                                        e = e4;
                                        C0147z0.A(c0147z6, e, true, 2);
                                        C0145y0.i(c0147z6, r4, list, r14, d11, d12, d4, d5);
                                        r4.clear();
                                        Trace.endSection();
                                        return p064q2.y.f10150a;
                                    }
                                } catch (Exception e5) {
                                    e = e5;
                                    d5 = d14;
                                    C0147z0.A(c0147z6, e, true, 2);
                                    C0145y0.i(c0147z6, r4, list, r14, d11, d12, d4, d5);
                                    r4.clear();
                                    Trace.endSection();
                                    return p064q2.y.f10150a;
                                }
                            }
                            d9 = d13;
                            d10 = d14;
                            r4.clear();
                            if (d9.h() || c0147z6.f2186h.m()) {
                                synchronized (c0147z6.f2180b) {
                                    try {
                                        ?? W2 = c0147z6.w();
                                        int size2 = W2.size();
                                        for (?? r10 = z4; r10 < size2; r10++) {
                                            C0136u c0136u2 = (C0136u) W2.get(r10);
                                            if (!d10.c(c0136u2) && c0136u2.t(set)) {
                                                r4.add(c0136u2);
                                            }
                                        }
                                        L.d dVar2 = c0147z6.f2186h;
                                        int i12 = dVar2.f2478f;
                                        boolean z5 = z4;
                                        ?? r11 = z5;
                                        ?? r12 = z5;
                                        while (r12 < i12) {
                                            C0136u c0136u3 = (C0136u) dVar2.f2476d[r12];
                                            if (!d10.c(c0136u3) && !r4.contains(c0136u3)) {
                                                r4.add(c0136u3);
                                                r11++;
                                            } else if (r11 > 0) {
                                                Object[] objArr4 = dVar2.f2476d;
                                                objArr4[r12 - r11] = objArr4[r12];
                                            }
                                            r12++;
                                            r11 = r11;
                                        }
                                        ?? r13 = i12 - r11;
                                        p067r2.k.F(dVar2.f2476d, r13, i12);
                                        dVar2.f2478f = r13;
                                    } catch (Throwable th3) {
                                        throw th3;
                                    }
                                }
                            }
                            if (r4.isEmpty()) {
                                try {
                                    C0145y0.k(list, c0147z6);
                                    while (!list.isEmpty()) {
                                        List listY = c0147z6.y(list, d9);
                                        d11.getClass();
                                        for (Object obj2 : listY) {
                                            d11.f8716b[d11.d(obj2)] = obj2;
                                        }
                                        C0145y0.k(list, c0147z6);
                                    }
                                } catch (Exception e6) {
                                    C0147z0.A(c0147z6, e6, true, 2);
                                    C0145y0.i(c0147z6, r4, list, r14, d11, d12, d9, d10);
                                }
                            }
                            c0147z5 = c0147z6;
                            z4 = false;
                        } catch (Throwable th4) {
                            r4.clear();
                            throw th4;
                        }
                    } catch (Exception e7) {
                        e = e7;
                        d4 = d13;
                    }
                    Trace.endSection();
                    return p064q2.y.f10150a;
                }
                if (r14.isEmpty()) {
                    if (d11.h()) {
                        d12.i(d11);
                        objArr = d11.f8716b;
                        jArr = d11.f8715a;
                        length = jArr.length - 2;
                        c0147z0 = c0147z5;
                        if (length >= 0) {
                            i4 = 0;
                            while (true) {
                                j4 = jArr[i4];
                                d6 = d9;
                                d7 = d10;
                                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    if (i4 != length) {
                                        break;
                                        break;
                                    }
                                    i4++;
                                    d9 = d6;
                                    d10 = d7;
                                } else {
                                    i5 = 8 - ((~(i4 - length)) >>> 31);
                                    for (i6 = 0; i6 < i5; i6++) {
                                        if ((j4 & 255) < 128) {
                                            ((C0136u) objArr[(i4 << 3) + i6]).f();
                                        }
                                        j4 >>= 8;
                                    }
                                    if (i5 == 8) {
                                        break;
                                        break;
                                    }
                                    if (i4 != length) {
                                        break;
                                        break;
                                    }
                                    i4++;
                                    d9 = d6;
                                    d10 = d7;
                                }
                            }
                        } else {
                            d6 = d9;
                            d7 = d10;
                        }
                        d11.b();
                        c0147z1 = c0147z0;
                    } else {
                        c0147z1 = c0147z5;
                        d6 = d9;
                        d7 = d10;
                    }
                    if (d12.h()) {
                        objArr2 = d12.f8716b;
                        jArr2 = d12.f8715a;
                        length2 = jArr2.length - 2;
                        if (length2 >= 0) {
                            i7 = 0;
                            while (true) {
                                j5 = jArr2[i7];
                                c0147z2 = c0147z1;
                                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    i8 = 8 - ((~(i7 - length2)) >>> 31);
                                    for (i9 = 0; i9 < i8; i9++) {
                                        if ((j5 & 255) < 128) {
                                            ((C0136u) objArr2[(i7 << 3) + i9]).g();
                                        }
                                        j5 >>= 8;
                                    }
                                    c4 = '\b';
                                    if (i8 == 8) {
                                        break;
                                        break;
                                    }
                                } else {
                                    c4 = '\b';
                                }
                                if (i7 != length2) {
                                    break;
                                    break;
                                }
                                i7++;
                                c0147z1 = c0147z2;
                            }
                        } else {
                            c0147z2 = c0147z1;
                        }
                        d12.b();
                        c0147z1 = c0147z2;
                        synchronized (c0147z1.f2180b) {
                            c0147z1.t();
                            T.p.k().m();
                            d7.b();
                            d6.b();
                            c0147z1.f2192n = null;
                        }
                    } else {
                        synchronized (c0147z1.f2180b) {
                            c0147z1.t();
                            T.p.k().m();
                            d7.b();
                            d6.b();
                            c0147z1.f2192n = null;
                        }
                    }
                } else {
                    try {
                        int size3 = r14.size();
                        for (?? r9 = z4; r9 < size3; r9++) {
                            d12.a((C0136u) r14.get(r9));
                        }
                        int size4 = r14.size();
                        for (?? r15 = z4; r15 < size4; r15++) {
                            ((C0136u) r14.get(r15)).d();
                        }
                        r14.clear();
                        if (d11.h()) {
                            try {
                                try {
                                    d12.i(d11);
                                    objArr = d11.f8716b;
                                    jArr = d11.f8715a;
                                    length = jArr.length - 2;
                                    c0147z0 = c0147z5;
                                    if (length >= 0) {
                                        i4 = 0;
                                        while (true) {
                                            try {
                                                j4 = jArr[i4];
                                                d6 = d9;
                                                d7 = d10;
                                                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    if (i4 != length) {
                                                        break;
                                                        break;
                                                    }
                                                    i4++;
                                                    d9 = d6;
                                                    d10 = d7;
                                                } else {
                                                    i5 = 8 - ((~(i4 - length)) >>> 31);
                                                    while (i6 < i5) {
                                                        if ((j4 & 255) < 128) {
                                                            try {
                                                                ((C0136u) objArr[(i4 << 3) + i6]).f();
                                                            } catch (Exception e8) {
                                                                e = e8;
                                                                C0147z0 c0147z7 = c0147z0;
                                                                C0147z0.A(c0147z7, e, false, 6);
                                                                C0145y0.i(c0147z7, r4, list, r14, d11, d12, d6, d7);
                                                                d11.b();
                                                                Trace.endSection();
                                                                return p064q2.y.f10150a;
                                                            }
                                                        }
                                                        j4 >>= 8;
                                                    }
                                                    if (i5 == 8) {
                                                        break;
                                                    }
                                                    if (i4 != length) {
                                                        break;
                                                    }
                                                    i4++;
                                                    d9 = d6;
                                                    d10 = d7;
                                                }
                                            } catch (Exception e9) {
                                                e = e9;
                                                d6 = d9;
                                                d7 = d10;
                                                C0147z0 c0147z8 = c0147z0;
                                                C0147z0.A(c0147z8, e, false, 6);
                                                C0145y0.i(c0147z8, r4, list, r14, d11, d12, d6, d7);
                                                d11.b();
                                                Trace.endSection();
                                                return p064q2.y.f10150a;
                                            }
                                        }
                                    } else {
                                        d6 = d9;
                                        d7 = d10;
                                    }
                                    d11.b();
                                    c0147z1 = c0147z0;
                                } catch (Exception e10) {
                                    e = e10;
                                    c0147z0 = c0147z5;
                                }
                            } catch (Throwable th5) {
                                d11.b();
                                throw th5;
                            }
                        } else {
                            c0147z1 = c0147z5;
                            d6 = d9;
                            d7 = d10;
                        }
                        if (d12.h()) {
                            try {
                                try {
                                    objArr2 = d12.f8716b;
                                    jArr2 = d12.f8715a;
                                    length2 = jArr2.length - 2;
                                    if (length2 >= 0) {
                                        i7 = 0;
                                        while (true) {
                                            j5 = jArr2[i7];
                                            c0147z2 = c0147z1;
                                            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                i8 = 8 - ((~(i7 - length2)) >>> 31);
                                                while (i9 < i8) {
                                                    if ((j5 & 255) < 128) {
                                                        try {
                                                            ((C0136u) objArr2[(i7 << 3) + i9]).g();
                                                        } catch (Exception e11) {
                                                            e = e11;
                                                            c0147z1 = c0147z2;
                                                            C0147z0.A(c0147z1, e, false, 6);
                                                            C0145y0.i(c0147z1, r4, list, r14, d11, d12, d6, d7);
                                                            d12.b();
                                                            Trace.endSection();
                                                            return p064q2.y.f10150a;
                                                        }
                                                    }
                                                    j5 >>= 8;
                                                }
                                                c4 = '\b';
                                                if (i8 == 8) {
                                                    break;
                                                }
                                            } else {
                                                c4 = '\b';
                                            }
                                            if (i7 != length2) {
                                                break;
                                            }
                                            i7++;
                                            c0147z1 = c0147z2;
                                        }
                                    } else {
                                        c0147z2 = c0147z1;
                                    }
                                    d12.b();
                                    c0147z1 = c0147z2;
                                    synchronized (c0147z1.f2180b) {
                                        c0147z1.t();
                                    }
                                    T.p.k().m();
                                    d7.b();
                                    d6.b();
                                    c0147z1.f2192n = null;
                                } catch (Exception e12) {
                                    e = e12;
                                }
                            } catch (Throwable th6) {
                                d12.b();
                                throw th6;
                            }
                        } else {
                            synchronized (c0147z1.f2180b) {
                                c0147z1.t();
                                T.p.k().m();
                                d7.b();
                                d6.b();
                                c0147z1.f2192n = null;
                            }
                        }
                    } catch (Exception e13) {
                        C0147z0.A(c0147z5, e13, z4, 6);
                        C0145y0.i(c0147z5, r4, list, r14, d11, d12, d9, d10);
                        r14.clear();
                    }
                }
                Trace.endSection();
                return p064q2.y.f10150a;
            } catch (Throwable th7) {
                r14.clear();
                throw th7;
            }
        } catch (Throwable th8) {
            Trace.endSection();
            throw th8;
        }
    }
}
