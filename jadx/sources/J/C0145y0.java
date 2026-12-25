package J;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: J.y0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0145y0 extends w2.i implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f2164d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f2165e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f2166f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p041l.D f2167g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p041l.D f2168h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p041l.D f2169i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Set f2170j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p041l.D f2171k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2172l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ X f2173m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C0147z0 f2174n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0145y0(C0147z0 c0147z0, p079u2.d dVar) {
        super(3, dVar);
        this.f2174n = c0147z0;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0083 A[Catch: all -> 0x0029, LOOP:1: B:12:0x0041->B:23:0x0083, LOOP_END, TryCatch #0 {all -> 0x0029, blocks: (B:4:0x000b, B:6:0x0018, B:9:0x002c, B:12:0x0041, B:14:0x004c, B:16:0x0058, B:18:0x0062, B:19:0x0072, B:23:0x0083, B:24:0x008c, B:27:0x0099, B:29:0x00a8, B:31:0x00b4, B:33:0x00be, B:34:0x00c8, B:38:0x00d4, B:39:0x00d7, B:42:0x00e7, B:44:0x00f6, B:46:0x0102, B:48:0x010c, B:49:0x011c, B:55:0x0138, B:56:0x013b), top: B:61:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00d4 A[Catch: all -> 0x0029, LOOP:3: B:27:0x0099->B:38:0x00d4, LOOP_END, TryCatch #0 {all -> 0x0029, blocks: (B:4:0x000b, B:6:0x0018, B:9:0x002c, B:12:0x0041, B:14:0x004c, B:16:0x0058, B:18:0x0062, B:19:0x0072, B:23:0x0083, B:24:0x008c, B:27:0x0099, B:29:0x00a8, B:31:0x00b4, B:33:0x00be, B:34:0x00c8, B:38:0x00d4, B:39:0x00d7, B:42:0x00e7, B:44:0x00f6, B:46:0x0102, B:48:0x010c, B:49:0x011c, B:55:0x0138, B:56:0x013b), top: B:61:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:65:0x008c A[EDGE_INSN: B:65:0x008c->B:24:0x008c BREAK  A[LOOP:1: B:12:0x0041->B:23:0x0083], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00d7 A[EDGE_INSN: B:70:0x00d7->B:39:0x00d7 BREAK  A[LOOP:3: B:27:0x0099->B:38:0x00d4], SYNTHETIC] */
    public static final void i(C0147z0 c0147z0, List list, List list2, List list3, p041l.D d4, p041l.D d5, p041l.D d6, p041l.D d7) {
        synchronized (c0147z0.f2180b) {
            try {
                list.clear();
                list2.clear();
                int size = list3.size();
                for (int i4 = 0; i4 < size; i4++) {
                    C0136u c0136u = (C0136u) list3.get(i4);
                    c0136u.a();
                    c0147z0.B(c0136u);
                }
                list3.clear();
                Object[] objArr = d4.f8716b;
                long[] jArr = d4.f8715a;
                int length = jArr.length - 2;
                long j4 = -9187201950435737472L;
                if (length >= 0) {
                    int i5 = 0;
                    while (true) {
                        long j5 = jArr[i5];
                        long[] jArr2 = jArr;
                        if ((((~j5) << 7) & j5 & j4) != j4) {
                            int i6 = 8 - ((~(i5 - length)) >>> 31);
                            for (int i7 = 0; i7 < i6; i7++) {
                                if ((j5 & 255) < 128) {
                                    C0136u c0136u2 = (C0136u) objArr[(i5 << 3) + i7];
                                    c0136u2.a();
                                    c0147z0.B(c0136u2);
                                }
                                j5 >>= 8;
                            }
                            if (i6 != 8) {
                                break;
                            }
                            if (i5 != length) {
                                break;
                            }
                            i5++;
                            jArr = jArr2;
                            j4 = -9187201950435737472L;
                        } else if (i5 != length) {
                            break;
                            break;
                        } else {
                            i5++;
                            jArr = jArr2;
                            j4 = -9187201950435737472L;
                        }
                    }
                }
                d4.b();
                Object[] objArr2 = d5.f8716b;
                long[] jArr3 = d5.f8715a;
                int length2 = jArr3.length - 2;
                if (length2 >= 0) {
                    int i8 = 0;
                    while (true) {
                        long j6 = jArr3[i8];
                        if ((((~j6) << 7) & j6 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i8 != length2) {
                                break;
                                break;
                            }
                            i8++;
                        } else {
                            int i9 = 8 - ((~(i8 - length2)) >>> 31);
                            for (int i10 = 0; i10 < i9; i10++) {
                                if ((j6 & 255) < 128) {
                                    ((C0136u) objArr2[(i8 << 3) + i10]).g();
                                }
                                j6 >>= 8;
                            }
                            if (i9 != 8) {
                                break;
                            } else if (i8 != length2) {
                                break;
                            } else {
                                i8++;
                            }
                        }
                    }
                }
                d5.b();
                d6.b();
                Object[] objArr3 = d7.f8716b;
                long[] jArr4 = d7.f8715a;
                int length3 = jArr4.length - 2;
                if (length3 >= 0) {
                    int i11 = 0;
                    while (true) {
                        long j7 = jArr4[i11];
                        if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i12 = 8 - ((~(i11 - length3)) >>> 31);
                            for (int i13 = 0; i13 < i12; i13++) {
                                if ((j7 & 255) < 128) {
                                    C0136u c0136u3 = (C0136u) objArr3[(i11 << 3) + i13];
                                    c0136u3.a();
                                    c0147z0.B(c0136u3);
                                }
                                j7 >>= 8;
                            }
                            if (i12 != 8) {
                                break;
                            }
                        }
                        if (i11 == length3) {
                            break;
                        } else {
                            i11++;
                        }
                    }
                }
                d7.b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void k(List list, C0147z0 c0147z0) {
        list.clear();
        synchronized (c0147z0.f2180b) {
            try {
                ArrayList arrayList = c0147z0.f2188j;
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    list.add((AbstractC0098a0) arrayList.get(i4));
                }
                c0147z0.f2188j.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        C0145y0 c0145y0 = new C0145y0(this.f2174n, (p079u2.d) obj3);
        c0145y0.f2173m = (X) obj2;
        c0145y0.invokeSuspend(p064q2.y.f10150a);
        return p083v2.a.f12117d;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0099 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:17:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:21:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:22:0x00d0 A[Catch: all -> 0x00e7, TRY_LEAVE, TryCatch #1 {, blocks: (B:19:0x00c8, B:22:0x00d0), top: B:69:0x00c8 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ee A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:40:0x0100  */
    /* JADX WARN: Code duplicated, block: B:42:0x014b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x014c  */
    /* JADX WARN: Code duplicated, block: B:66:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x014c -> B:44:0x0153). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x01fa -> B:12:0x0094). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // w2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            r25 = this;
            r1 = r25
            r2 = 1
            v2.a r3 = p083v2.a.f12117d
            int r4 = r1.f2172l
            r5 = 2
            if (r4 == 0) goto L65
            if (r4 == r2) goto L42
            if (r4 != r5) goto L3a
            l.D r4 = r1.f2171k
            java.util.Set r6 = r1.f2170j
            java.util.Set r6 = (java.util.Set) r6
            l.D r7 = r1.f2169i
            l.D r8 = r1.f2168h
            l.D r9 = r1.f2167g
            java.util.List r10 = r1.f2166f
            java.util.List r11 = r1.f2165e
            java.util.List r12 = r1.f2164d
            J.X r13 = r1.f2173m
            p064q2.a.e(r26)
            r2 = r12
            r12 = r6
            r6 = r5
            r22 = r10
            r10 = r3
            r3 = r8
            r8 = r22
            r23 = r13
            r13 = r4
            r4 = r23
            r24 = r11
            r11 = r7
            r7 = r24
            goto L153
        L3a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L42:
            l.D r4 = r1.f2171k
            java.util.Set r6 = r1.f2170j
            java.util.Set r6 = (java.util.Set) r6
            l.D r7 = r1.f2169i
            l.D r8 = r1.f2168h
            l.D r9 = r1.f2167g
            java.util.List r10 = r1.f2166f
            java.util.List r11 = r1.f2165e
            java.util.List r12 = r1.f2164d
            J.X r13 = r1.f2173m
            p064q2.a.e(r26)
            r16 = r6
            r14 = r10
            r15 = r11
            r2 = r12
            r10 = r4
            r11 = r7
            r12 = r8
            r4 = r13
        L62:
            r13 = r9
            goto Lf8
        L65:
            p064q2.a.e(r26)
            J.X r4 = r1.f2173m
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            int r9 = p041l.H.f8723a
            l.D r9 = new l.D
            r9.<init>()
            l.D r10 = new l.D
            r10.<init>()
            l.D r11 = new l.D
            r11.<init>()
            L.f r12 = new L.f
            r12.<init>(r11)
            l.D r13 = new l.D
            r13.<init>()
        L94:
            J.z0 r14 = r1.f2174n
            java.lang.Object r14 = r14.f2180b
            monitor-enter(r14)
            monitor-exit(r14)
            J.z0 r14 = r1.f2174n
            r1.f2173m = r4
            r1.f2164d = r6
            r1.f2165e = r7
            r1.f2166f = r8
            r1.f2167g = r9
            r1.f2168h = r10
            r1.f2169i = r11
            r15 = r12
            java.util.Set r15 = (java.util.Set) r15
            r1.f2170j = r15
            r1.f2171k = r13
            r1.f2172l = r2
            boolean r15 = r14.v()
            if (r15 != 0) goto Lea
            Q2.h r15 = new Q2.h
            u2.d r0 = p013d1.S.m(r25)
            r15.<init>(r2, r0)
            r15.r()
            java.lang.Object r2 = r14.f2180b
            monitor-enter(r2)
            boolean r16 = r14.v()     // Catch: java.lang.Throwable -> Le7
            if (r16 == 0) goto Ld0
            r14 = r15
            goto Ld3
        Ld0:
            r14.f2193o = r15     // Catch: java.lang.Throwable -> Le7
            r14 = 0
        Ld3:
            monitor-exit(r2)
            if (r14 == 0) goto Ldb
            q2.y r2 = p064q2.y.f10150a
            r14.resumeWith(r2)
        Ldb:
            java.lang.Object r2 = r15.q()
            v2.a r14 = p083v2.a.f12117d
            if (r2 != r14) goto Le4
            goto Lec
        Le4:
            q2.y r2 = p064q2.y.f10150a
            goto Lec
        Le7:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        Lea:
            q2.y r2 = p064q2.y.f10150a
        Lec:
            if (r2 != r3) goto Lef
            return r3
        Lef:
            r2 = r6
            r15 = r7
            r14 = r8
            r16 = r12
            r12 = r10
            r10 = r13
            goto L62
        Lf8:
            J.z0 r6 = r1.f2174n
            boolean r6 = J.C0147z0.q(r6)
            if (r6 == 0) goto L1fa
            J.x0 r9 = new J.x0
            J.z0 r7 = r1.f2174n
            r6 = r9
            r8 = r11
            r0 = r9
            r9 = r10
            r5 = r10
            r10 = r2
            r17 = r3
            r3 = r11
            r11 = r15
            r18 = r12
            r12 = r13
            r19 = r0
            r0 = r13
            r13 = r14
            r20 = r5
            r5 = r14
            r14 = r18
            r21 = r3
            r3 = r15
            r15 = r16
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r1.f2173m = r4
            r1.f2164d = r2
            r1.f2165e = r3
            r1.f2166f = r5
            r1.f2167g = r0
            r8 = r18
            r1.f2168h = r8
            r7 = r21
            r1.f2169i = r7
            r6 = r16
            java.util.Set r6 = (java.util.Set) r6
            r1.f2170j = r6
            r13 = r20
            r1.f2171k = r13
            r6 = 2
            r1.f2172l = r6
            r9 = r19
            java.lang.Object r9 = r4.c(r9, r1)
            r10 = r17
            if (r9 != r10) goto L14c
            return r10
        L14c:
            r9 = r0
            r11 = r7
            r12 = r16
            r7 = r3
            r3 = r8
            r8 = r5
        L153:
            J.z0 r5 = r1.f2174n
            java.lang.Object r14 = r5.f2180b
            monitor-enter(r14)
            java.util.LinkedHashMap r0 = r5.f2189k     // Catch: java.lang.Throwable -> L1c2
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L1c2
            if (r0 != 0) goto L1ce
            java.util.LinkedHashMap r0 = r5.f2189k     // Catch: java.lang.Throwable -> L1c2
            java.util.Collection r0 = r0.values()     // Catch: java.lang.Throwable -> L1c2
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch: java.lang.Throwable -> L1c2
            java.lang.String r6 = "<this>"
            E2.l.e(r6, r0)     // Catch: java.lang.Throwable -> L1c2
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L1c2
            r6.<init>()     // Catch: java.lang.Throwable -> L1c2
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L1c2
        L176:
            boolean r16 = r0.hasNext()     // Catch: java.lang.Throwable -> L1c2
            if (r16 == 0) goto L188
            java.lang.Object r16 = r0.next()     // Catch: java.lang.Throwable -> L1c2
            r15 = r16
            java.lang.Iterable r15 = (java.lang.Iterable) r15     // Catch: java.lang.Throwable -> L1c2
            p067r2.r.B(r15, r6)     // Catch: java.lang.Throwable -> L1c2
            goto L176
        L188:
            java.util.LinkedHashMap r0 = r5.f2189k     // Catch: java.lang.Throwable -> L1c2
            r0.clear()     // Catch: java.lang.Throwable -> L1c2
            java.util.ArrayList r15 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L1c2
            int r0 = r6.size()     // Catch: java.lang.Throwable -> L1c2
            r15.<init>(r0)     // Catch: java.lang.Throwable -> L1c2
            int r0 = r6.size()     // Catch: java.lang.Throwable -> L1c2
            r1 = 0
        L19b:
            if (r1 >= r0) goto L1c4
            java.lang.Object r16 = r6.get(r1)     // Catch: java.lang.Throwable -> L1c2
            r18 = r0
            r0 = r16
            J.a0 r0 = (J.AbstractC0098a0) r0     // Catch: java.lang.Throwable -> L1c2
            r16 = r2
            java.util.LinkedHashMap r2 = r5.f2190l     // Catch: java.lang.Throwable -> L1c2
            java.lang.Object r2 = r2.get(r0)     // Catch: java.lang.Throwable -> L1c2
            r19 = r3
            q2.i r3 = new q2.i     // Catch: java.lang.Throwable -> L1c2
            r3.<init>(r0, r2)     // Catch: java.lang.Throwable -> L1c2
            r15.add(r3)     // Catch: java.lang.Throwable -> L1c2
            r0 = 1
            int r1 = r1 + r0
            r2 = r16
            r0 = r18
            r3 = r19
            goto L19b
        L1c2:
            r0 = move-exception
            goto L1f8
        L1c4:
            r16 = r2
            r19 = r3
            java.util.LinkedHashMap r1 = r5.f2190l     // Catch: java.lang.Throwable -> L1c2
            r1.clear()     // Catch: java.lang.Throwable -> L1c2
            goto L1d4
        L1ce:
            r16 = r2
            r19 = r3
            r2.t r15 = p067r2.t.f10570d     // Catch: java.lang.Throwable -> L1c2
        L1d4:
            monitor-exit(r14)
            int r1 = r15.size()
            r2 = 0
        L1da:
            if (r2 >= r1) goto L1ed
            java.lang.Object r3 = r15.get(r2)
            q2.i r3 = (p064q2.i) r3
            java.lang.Object r5 = r3.f10128d
            J.a0 r5 = (J.AbstractC0098a0) r5
            java.lang.Object r3 = r3.f10129e
            J.Z r3 = (J.Z) r3
            r6 = 1
            int r2 = r2 + r6
            goto L1da
        L1ed:
            r1 = r25
            r3 = r10
            r6 = r16
            r10 = r19
            r2 = 1
            r5 = 2
            goto L94
        L1f8:
            monitor-exit(r14)
            throw r0
        L1fa:
            r7 = r11
            r8 = r12
            r0 = r13
            r5 = r14
            r6 = 1
            r13 = r10
            r10 = r3
            r3 = r15
            r1 = r25
            r9 = r0
            r12 = r16
            r7 = r3
            r3 = r10
            r10 = r8
            r8 = r5
            r5 = 2
            r22 = r6
            r6 = r2
            r2 = r22
            goto L94
        */
        throw new UnsupportedOperationException("Method not decompiled: J.C0145y0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
