package T;

import A.G;
import A.J;
import J.C0103d;
import J.C0125o;
import java.util.HashMap;
import p077u0.C0806e;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D2.c f3318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f3319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p041l.x f3320c;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3327j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3321d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final G f3322e = new G(10);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p041l.A f3323f = new p041l.A();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p041l.D f3324g = new p041l.D();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final L.d f3325h = new L.d(new J.G[16]);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0125o f3326i = new C0125o(1, this);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final G f3328k = new G(10);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap f3329l = new HashMap();

    public v(D2.c cVar) {
        this.f3318a = cVar;
    }

    public final void a(Object obj, J j4, D2.a aVar) {
        long[] jArr;
        int i4;
        Object obj2 = this.f3319b;
        p041l.x xVar = this.f3320c;
        int i5 = this.f3321d;
        this.f3319b = obj;
        this.f3320c = (p041l.x) this.f3323f.e(obj);
        if (this.f3321d == -1) {
            this.f3321d = p.k().d();
        }
        C0125o c0125o = this.f3326i;
        L.d dVarE = C0103d.E();
        try {
            dVarE.c(c0125o);
            u.e(aVar, j4);
            dVarE.o(dVarE.f2478f - 1);
            Object obj3 = this.f3319b;
            E2.l.b(obj3);
            int i6 = this.f3321d;
            p041l.x xVar2 = this.f3320c;
            if (xVar2 != null) {
                long[] jArr2 = xVar2.f8806a;
                int length = jArr2.length - 2;
                if (length >= 0) {
                    int i7 = 0;
                    while (true) {
                        long j5 = jArr2[i7];
                        if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i8 = 8;
                            int i9 = 8 - ((~(i7 - length)) >>> 31);
                            int i10 = 0;
                            while (i10 < i9) {
                                if ((j5 & 255) < 128) {
                                    int i11 = (i7 << 3) + i10;
                                    Object obj4 = xVar2.f8807b[i11];
                                    boolean z3 = xVar2.f8808c[i11] != i6;
                                    if (z3) {
                                        d(obj3, obj4);
                                    }
                                    if (z3) {
                                        xVar2.e(i11);
                                    }
                                    i4 = 8;
                                } else {
                                    i4 = i8;
                                }
                                j5 >>= i4;
                                i10++;
                                i8 = i4;
                                jArr2 = jArr2;
                            }
                            jArr = jArr2;
                            if (i9 != i8) {
                                break;
                            }
                        } else {
                            jArr = jArr2;
                        }
                        if (i7 == length) {
                            break;
                        }
                        i7++;
                        jArr2 = jArr;
                    }
                }
            }
            this.f3319b = obj2;
            this.f3320c = xVar;
            this.f3321d = i5;
        } catch (Throwable th) {
            dVarE.o(dVarE.f2478f - 1);
            throw th;
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 18561. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final boolean b(java.util.Set r46) {
        /*
            r45 = this;
            r0 = r45
            r1 = r46
            java.util.HashMap r2 = r0.f3329l
            boolean r3 = r1 instanceof L.f
            J.W r4 = J.W.f1975i
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>"
            L.d r6 = r0.f3325h
            r11 = 7
            r12 = 2
            r15 = 8
            r16 = 1
            r17 = 0
            A.G r7 = r0.f3328k
            A.G r8 = r0.f3322e
            l.D r9 = r0.f3324g
            if (r3 == 0) goto L388
            L.f r1 = (L.f) r1
            l.D r1 = r1.f2489d
            java.lang.Object[] r3 = r1.f8716b
            long[] r1 = r1.f8715a
            int r10 = r1.length
            int r10 = r10 - r12
            if (r10 < 0) goto L382
            r12 = r17
            r23 = r12
        L2e:
            r13 = r1[r12]
            r46 = r1
            long r0 = ~r13
            long r0 = r0 << r11
            long r0 = r0 & r13
            r24 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r24
            int r0 = (r0 > r24 ? 1 : (r0 == r24 ? 0 : -1))
            if (r0 == 0) goto L360
            int r0 = r12 - r10
            int r0 = ~r0
            int r0 = r0 >>> 31
            int r0 = 8 - r0
            r1 = r17
        L49:
            if (r1 >= r0) goto L349
            r20 = 255(0xff, double:1.26E-321)
            long r26 = r13 & r20
            r18 = 128(0x80, double:6.3E-322)
            int r26 = (r26 > r18 ? 1 : (r26 == r18 ? 0 : -1))
            if (r26 >= 0) goto L31b
            int r26 = r12 << 3
            int r26 = r26 + r1
            r15 = r3[r26]
            boolean r11 = r15 instanceof T.z
            if (r11 == 0) goto L7f
            r11 = r15
            T.z r11 = (T.z) r11
            r28 = r3
            r3 = 2
            boolean r11 = r11.d(r3)
            if (r11 != 0) goto L81
            r31 = r0
            r32 = r1
            r0 = r2
            r29 = r4
            r38 = r5
            r30 = r7
            r2 = r8
            r43 = r10
            r33 = r12
            r34 = r13
            goto L318
        L7f:
            r28 = r3
        L81:
            java.lang.Object r3 = r7.f30e
            l.A r3 = (p041l.A) r3
            boolean r3 = r3.b(r15)
            if (r3 == 0) goto L2a6
            java.lang.Object r3 = r7.f30e
            l.A r3 = (p041l.A) r3
            java.lang.Object r3 = r3.e(r15)
            if (r3 == 0) goto L2a6
            boolean r11 = r3 instanceof p041l.D
            if (r11 == 0) goto L20f
            l.D r3 = (p041l.D) r3
            java.lang.Object[] r11 = r3.f8716b
            long[] r3 = r3.f8715a
            r29 = r4
            int r4 = r3.length
            r22 = 2
            int r4 = r4 + (-2)
            r31 = r0
            r32 = r1
            if (r4 < 0) goto L1fb
            r30 = r7
            r7 = r17
        Lb0:
            r0 = r3[r7]
            r33 = r12
            r34 = r13
            long r12 = ~r0
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r0
            r24 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r24
            int r12 = (r12 > r24 ? 1 : (r12 == r24 ? 0 : -1))
            if (r12 == 0) goto L1d8
            int r12 = r7 - r4
            int r12 = ~r12
            int r12 = r12 >>> 31
            r13 = 8
            int r12 = 8 - r12
            r13 = r17
        Ld0:
            if (r13 >= r12) goto L1c3
            r20 = 255(0xff, double:1.26E-321)
            long r36 = r0 & r20
            r18 = 128(0x80, double:6.3E-322)
            int r14 = (r36 > r18 ? 1 : (r36 == r18 ? 0 : -1))
            if (r14 >= 0) goto L1a1
            int r14 = r7 << 3
            int r14 = r14 + r13
            r14 = r11[r14]
            J.G r14 = (J.G) r14
            E2.l.c(r5, r14)
            r36 = r3
            java.lang.Object r3 = r2.get(r14)
            r37 = r11
            J.W r11 = r14.f1877f
            r38 = r5
            if (r11 != 0) goto Lf6
            r11 = r29
        Lf6:
            J.E r5 = r14.i()
            java.lang.Object r5 = r5.f1845f
            boolean r3 = r11.a(r5, r3)
            if (r3 != 0) goto L193
            java.lang.Object r3 = r8.f30e
            l.A r3 = (p041l.A) r3
            java.lang.Object r3 = r3.e(r14)
            if (r3 == 0) goto L17c
            boolean r5 = r3 instanceof p041l.D
            if (r5 == 0) goto L185
            l.D r3 = (p041l.D) r3
            java.lang.Object[] r5 = r3.f8716b
            long[] r3 = r3.f8715a
            int r11 = r3.length
            r14 = 2
            int r11 = r11 - r14
            if (r11 < 0) goto L17c
            r40 = r7
            r39 = r8
            r14 = r17
        L121:
            r7 = r3[r14]
            r41 = r2
            r42 = r3
            long r2 = ~r7
            r26 = 7
            long r2 = r2 << r26
            long r2 = r2 & r7
            r24 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r2 = r2 & r24
            int r2 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r2 == 0) goto L16f
            int r2 = r14 - r11
            int r2 = ~r2
            int r2 = r2 >>> 31
            r3 = 8
            int r2 = 8 - r2
            r3 = r17
        L143:
            if (r3 >= r2) goto L168
            r20 = 255(0xff, double:1.26E-321)
            long r43 = r7 & r20
            r18 = 128(0x80, double:6.3E-322)
            int r43 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r43 >= 0) goto L15f
            int r23 = r14 << 3
            int r23 = r23 + r3
            r43 = r10
            r10 = r5[r23]
            r9.a(r10)
            r23 = r16
        L15c:
            r10 = 8
            goto L162
        L15f:
            r43 = r10
            goto L15c
        L162:
            long r7 = r7 >> r10
            int r3 = r3 + 1
            r10 = r43
            goto L143
        L168:
            r43 = r10
            r10 = 8
            if (r2 != r10) goto L19e
            goto L171
        L16f:
            r43 = r10
        L171:
            if (r14 == r11) goto L19e
            int r14 = r14 + 1
            r2 = r41
            r3 = r42
            r10 = r43
            goto L121
        L17c:
            r41 = r2
            r40 = r7
            r39 = r8
            r43 = r10
            goto L19e
        L185:
            r41 = r2
            r40 = r7
            r39 = r8
            r43 = r10
            r9.a(r3)
            r23 = r16
            goto L19e
        L193:
            r41 = r2
            r40 = r7
            r39 = r8
            r43 = r10
            r6.c(r14)
        L19e:
            r2 = 8
            goto L1b0
        L1a1:
            r41 = r2
            r36 = r3
            r38 = r5
            r40 = r7
            r39 = r8
            r43 = r10
            r37 = r11
            goto L19e
        L1b0:
            long r0 = r0 >> r2
            int r13 = r13 + 1
            r3 = r36
            r11 = r37
            r5 = r38
            r8 = r39
            r7 = r40
            r2 = r41
            r10 = r43
            goto Ld0
        L1c3:
            r41 = r2
            r36 = r3
            r38 = r5
            r40 = r7
            r39 = r8
            r43 = r10
            r37 = r11
            r2 = 8
            if (r12 != r2) goto L209
            r0 = r40
            goto L1e5
        L1d8:
            r41 = r2
            r36 = r3
            r38 = r5
            r39 = r8
            r43 = r10
            r37 = r11
            r0 = r7
        L1e5:
            if (r0 == r4) goto L209
            int r7 = r0 + 1
            r12 = r33
            r13 = r34
            r3 = r36
            r11 = r37
            r5 = r38
            r8 = r39
            r2 = r41
            r10 = r43
            goto Lb0
        L1fb:
            r41 = r2
            r38 = r5
            r30 = r7
            r39 = r8
            r43 = r10
            r33 = r12
            r34 = r13
        L209:
            r2 = r39
            r0 = r41
            goto L2b8
        L20f:
            r31 = r0
            r32 = r1
            r41 = r2
            r29 = r4
            r38 = r5
            r30 = r7
            r39 = r8
            r43 = r10
            r33 = r12
            r34 = r13
            J.G r3 = (J.G) r3
            r0 = r41
            java.lang.Object r1 = r0.get(r3)
            J.W r2 = r3.f1877f
            if (r2 != 0) goto L231
            r2 = r29
        L231:
            J.E r4 = r3.i()
            java.lang.Object r4 = r4.f1845f
            boolean r1 = r2.a(r4, r1)
            if (r1 != 0) goto L2a0
            r2 = r39
            java.lang.Object r1 = r2.f30e
            l.A r1 = (p041l.A) r1
            java.lang.Object r1 = r1.e(r3)
            if (r1 == 0) goto L2b8
            boolean r3 = r1 instanceof p041l.D
            if (r3 == 0) goto L29a
            l.D r1 = (p041l.D) r1
            java.lang.Object[] r3 = r1.f8716b
            long[] r1 = r1.f8715a
            int r4 = r1.length
            r5 = 2
            int r4 = r4 - r5
            if (r4 < 0) goto L2b8
            r5 = r17
        L25a:
            r7 = r1[r5]
            long r10 = ~r7
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r7
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L295
            int r10 = r5 - r4
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r11 = r17
        L275:
            if (r11 >= r10) goto L291
            r12 = 255(0xff, double:1.26E-321)
            long r36 = r7 & r12
            r12 = 128(0x80, double:6.3E-322)
            int r14 = (r36 > r12 ? 1 : (r36 == r12 ? 0 : -1))
            if (r14 >= 0) goto L28b
            int r12 = r5 << 3
            int r12 = r12 + r11
            r12 = r3[r12]
            r9.a(r12)
            r23 = r16
        L28b:
            r12 = 8
            long r7 = r7 >> r12
            int r11 = r11 + 1
            goto L275
        L291:
            r12 = 8
            if (r10 != r12) goto L2b8
        L295:
            if (r5 == r4) goto L2b8
            int r5 = r5 + 1
            goto L25a
        L29a:
            r9.a(r1)
            r23 = r16
            goto L2b8
        L2a0:
            r2 = r39
            r6.c(r3)
            goto L2b8
        L2a6:
            r31 = r0
            r32 = r1
            r0 = r2
            r29 = r4
            r38 = r5
            r30 = r7
            r2 = r8
            r43 = r10
            r33 = r12
            r34 = r13
        L2b8:
            java.lang.Object r1 = r2.f30e
            l.A r1 = (p041l.A) r1
            java.lang.Object r1 = r1.e(r15)
            if (r1 == 0) goto L318
            boolean r3 = r1 instanceof p041l.D
            if (r3 == 0) goto L313
            l.D r1 = (p041l.D) r1
            java.lang.Object[] r3 = r1.f8716b
            long[] r1 = r1.f8715a
            int r4 = r1.length
            r5 = 2
            int r4 = r4 - r5
            if (r4 < 0) goto L318
            r5 = r17
        L2d3:
            r7 = r1[r5]
            long r10 = ~r7
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r7
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L30e
            int r10 = r5 - r4
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r15 = 8 - r10
            r10 = r17
        L2ee:
            if (r10 >= r15) goto L30a
            r11 = 255(0xff, double:1.26E-321)
            long r13 = r7 & r11
            r11 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r13 >= 0) goto L304
            int r11 = r5 << 3
            int r11 = r11 + r10
            r11 = r3[r11]
            r9.a(r11)
            r23 = r16
        L304:
            r11 = 8
            long r7 = r7 >> r11
            int r10 = r10 + 1
            goto L2ee
        L30a:
            r11 = 8
            if (r15 != r11) goto L318
        L30e:
            if (r5 == r4) goto L318
            int r5 = r5 + 1
            goto L2d3
        L313:
            r9.a(r1)
            r23 = r16
        L318:
            r1 = 8
            goto L330
        L31b:
            r31 = r0
            r32 = r1
            r0 = r2
            r28 = r3
            r29 = r4
            r38 = r5
            r30 = r7
            r2 = r8
            r43 = r10
            r33 = r12
            r34 = r13
            r1 = r15
        L330:
            long r13 = r34 >> r1
            int r3 = r32 + 1
            r15 = r1
            r8 = r2
            r1 = r3
            r3 = r28
            r4 = r29
            r7 = r30
            r12 = r33
            r5 = r38
            r10 = r43
            r11 = 7
            r2 = r0
            r0 = r31
            goto L49
        L349:
            r28 = r3
            r29 = r4
            r38 = r5
            r30 = r7
            r43 = r10
            r33 = r12
            r1 = r15
            r15 = r0
            r0 = r2
            r2 = r8
            if (r15 != r1) goto L385
            r1 = r33
            r10 = r43
            goto L36b
        L360:
            r0 = r2
            r28 = r3
            r29 = r4
            r38 = r5
            r30 = r7
            r2 = r8
            r1 = r12
        L36b:
            if (r1 == r10) goto L385
            int r12 = r1 + 1
            r1 = r46
            r8 = r2
            r3 = r28
            r4 = r29
            r7 = r30
            r5 = r38
            r11 = 7
            r15 = 8
            r2 = r0
            r0 = r45
            goto L2e
        L382:
            r2 = r8
            r23 = r17
        L385:
            r1 = r2
            goto L629
        L388:
            r0 = r2
            r29 = r4
            r38 = r5
            r30 = r7
            r2 = r8
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
            r23 = r17
        L398:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L385
            java.lang.Object r3 = r1.next()
            boolean r4 = r3 instanceof T.z
            if (r4 == 0) goto L3b5
            r4 = r3
            T.z r4 = (T.z) r4
            r5 = 2
            boolean r4 = r4.d(r5)
            if (r4 != 0) goto L3b5
            r46 = r1
            r1 = r2
            goto L624
        L3b5:
            r4 = r30
            java.lang.Object r5 = r4.f30e
            l.A r5 = (p041l.A) r5
            boolean r5 = r5.b(r3)
            if (r5 == 0) goto L5bb
            java.lang.Object r5 = r4.f30e
            l.A r5 = (p041l.A) r5
            java.lang.Object r5 = r5.e(r3)
            if (r5 == 0) goto L5bb
            boolean r7 = r5 instanceof p041l.D
            if (r7 == 0) goto L530
            l.D r5 = (p041l.D) r5
            java.lang.Object[] r7 = r5.f8716b
            long[] r5 = r5.f8715a
            int r8 = r5.length
            r10 = 2
            int r8 = r8 - r10
            if (r8 < 0) goto L520
            r10 = r17
        L3dc:
            r11 = r5[r10]
            long r13 = ~r11
            r15 = 7
            long r13 = r13 << r15
            long r13 = r13 & r11
            r24 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r24
            int r13 = (r13 > r24 ? 1 : (r13 == r24 ? 0 : -1))
            if (r13 == 0) goto L4fe
            int r13 = r10 - r8
            int r13 = ~r13
            int r13 = r13 >>> 31
            r14 = 8
            int r15 = 8 - r13
            r13 = r17
        L3f8:
            if (r13 >= r15) goto L4eb
            r20 = 255(0xff, double:1.26E-321)
            long r30 = r11 & r20
            r18 = 128(0x80, double:6.3E-322)
            int r14 = (r30 > r18 ? 1 : (r30 == r18 ? 0 : -1))
            if (r14 >= 0) goto L4c9
            int r14 = r10 << 3
            int r14 = r14 + r13
            r14 = r7[r14]
            J.G r14 = (J.G) r14
            r46 = r1
            r1 = r38
            E2.l.c(r1, r14)
            java.lang.Object r1 = r0.get(r14)
            r30 = r4
            J.W r4 = r14.f1877f
            r28 = r5
            if (r4 != 0) goto L420
            r4 = r29
        L420:
            J.E r5 = r14.i()
            java.lang.Object r5 = r5.f1845f
            boolean r1 = r4.a(r5, r1)
            if (r1 != 0) goto L4bb
            java.lang.Object r1 = r2.f30e
            l.A r1 = (p041l.A) r1
            java.lang.Object r1 = r1.e(r14)
            if (r1 == 0) goto L4a6
            boolean r4 = r1 instanceof p041l.D
            if (r4 == 0) goto L4ad
            l.D r1 = (p041l.D) r1
            java.lang.Object[] r4 = r1.f8716b
            long[] r1 = r1.f8715a
            int r5 = r1.length
            r14 = 2
            int r5 = r5 - r14
            if (r5 < 0) goto L4a6
            r39 = r2
            r31 = r3
            r14 = r17
        L44b:
            r2 = r1[r14]
            r41 = r0
            r32 = r1
            long r0 = ~r2
            r26 = 7
            long r0 = r0 << r26
            long r0 = r0 & r2
            r24 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r24
            int r0 = (r0 > r24 ? 1 : (r0 == r24 ? 0 : -1))
            if (r0 == 0) goto L499
            int r0 = r14 - r5
            int r0 = ~r0
            int r0 = r0 >>> 31
            r1 = 8
            int r0 = 8 - r0
            r1 = r17
        L46d:
            if (r1 >= r0) goto L492
            r20 = 255(0xff, double:1.26E-321)
            long r33 = r2 & r20
            r18 = 128(0x80, double:6.3E-322)
            int r33 = (r33 > r18 ? 1 : (r33 == r18 ? 0 : -1))
            if (r33 >= 0) goto L489
            int r23 = r14 << 3
            int r23 = r23 + r1
            r33 = r7
            r7 = r4[r23]
            r9.a(r7)
            r23 = r16
        L486:
            r7 = 8
            goto L48c
        L489:
            r33 = r7
            goto L486
        L48c:
            long r2 = r2 >> r7
            int r1 = r1 + 1
            r7 = r33
            goto L46d
        L492:
            r33 = r7
            r7 = 8
            if (r0 != r7) goto L4c6
            goto L49b
        L499:
            r33 = r7
        L49b:
            if (r14 == r5) goto L4c6
            int r14 = r14 + 1
            r1 = r32
            r7 = r33
            r0 = r41
            goto L44b
        L4a6:
            r41 = r0
            r39 = r2
            r31 = r3
            goto L4d5
        L4ad:
            r41 = r0
            r39 = r2
            r31 = r3
            r33 = r7
            r9.a(r1)
            r23 = r16
            goto L4c6
        L4bb:
            r41 = r0
            r39 = r2
            r31 = r3
            r33 = r7
            r6.c(r14)
        L4c6:
            r0 = 8
            goto L4d8
        L4c9:
            r41 = r0
            r46 = r1
            r39 = r2
            r31 = r3
            r30 = r4
            r28 = r5
        L4d5:
            r33 = r7
            goto L4c6
        L4d8:
            long r11 = r11 >> r0
            int r13 = r13 + 1
            r1 = r46
            r5 = r28
            r4 = r30
            r3 = r31
            r7 = r33
            r2 = r39
            r0 = r41
            goto L3f8
        L4eb:
            r41 = r0
            r46 = r1
            r39 = r2
            r31 = r3
            r30 = r4
            r28 = r5
            r33 = r7
            r0 = 8
            if (r15 != r0) goto L52a
            goto L50c
        L4fe:
            r41 = r0
            r46 = r1
            r39 = r2
            r31 = r3
            r30 = r4
            r28 = r5
            r33 = r7
        L50c:
            if (r10 == r8) goto L52a
            int r10 = r10 + 1
            r1 = r46
            r5 = r28
            r4 = r30
            r3 = r31
            r7 = r33
            r2 = r39
            r0 = r41
            goto L3dc
        L520:
            r41 = r0
            r46 = r1
            r39 = r2
            r31 = r3
            r30 = r4
        L52a:
            r1 = r39
            r0 = r41
            goto L5c2
        L530:
            r41 = r0
            r46 = r1
            r39 = r2
            r31 = r3
            r30 = r4
            J.G r5 = (J.G) r5
            java.lang.Object r1 = r0.get(r5)
            J.W r2 = r5.f1877f
            if (r2 != 0) goto L546
            r2 = r29
        L546:
            J.E r3 = r5.i()
            java.lang.Object r3 = r3.f1845f
            boolean r1 = r2.a(r3, r1)
            if (r1 != 0) goto L5b5
            r1 = r39
            java.lang.Object r2 = r1.f30e
            l.A r2 = (p041l.A) r2
            java.lang.Object r2 = r2.e(r5)
            if (r2 == 0) goto L5c2
            boolean r3 = r2 instanceof p041l.D
            if (r3 == 0) goto L5af
            l.D r2 = (p041l.D) r2
            java.lang.Object[] r3 = r2.f8716b
            long[] r2 = r2.f8715a
            int r4 = r2.length
            r5 = 2
            int r4 = r4 - r5
            if (r4 < 0) goto L5c2
            r5 = r17
        L56f:
            r7 = r2[r5]
            long r10 = ~r7
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r7
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L5aa
            int r10 = r5 - r4
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r15 = 8 - r10
            r10 = r17
        L58a:
            if (r10 >= r15) goto L5a6
            r11 = 255(0xff, double:1.26E-321)
            long r13 = r7 & r11
            r11 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r13 >= 0) goto L5a0
            int r11 = r5 << 3
            int r11 = r11 + r10
            r11 = r3[r11]
            r9.a(r11)
            r23 = r16
        L5a0:
            r11 = 8
            long r7 = r7 >> r11
            int r10 = r10 + 1
            goto L58a
        L5a6:
            r11 = 8
            if (r15 != r11) goto L5c2
        L5aa:
            if (r5 == r4) goto L5c2
            int r5 = r5 + 1
            goto L56f
        L5af:
            r9.a(r2)
            r23 = r16
            goto L5c2
        L5b5:
            r1 = r39
            r6.c(r5)
            goto L5c2
        L5bb:
            r46 = r1
            r1 = r2
            r31 = r3
            r30 = r4
        L5c2:
            java.lang.Object r2 = r1.f30e
            l.A r2 = (p041l.A) r2
            r3 = r31
            java.lang.Object r2 = r2.e(r3)
            if (r2 == 0) goto L624
            boolean r3 = r2 instanceof p041l.D
            if (r3 == 0) goto L61f
            l.D r2 = (p041l.D) r2
            java.lang.Object[] r3 = r2.f8716b
            long[] r2 = r2.f8715a
            int r4 = r2.length
            r5 = 2
            int r4 = r4 - r5
            if (r4 < 0) goto L624
            r5 = r17
        L5df:
            r7 = r2[r5]
            long r10 = ~r7
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r7
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L61a
            int r10 = r5 - r4
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r15 = 8 - r10
            r10 = r17
        L5fa:
            if (r10 >= r15) goto L616
            r11 = 255(0xff, double:1.26E-321)
            long r13 = r7 & r11
            r11 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r13 >= 0) goto L610
            int r11 = r5 << 3
            int r11 = r11 + r10
            r11 = r3[r11]
            r9.a(r11)
            r23 = r16
        L610:
            r11 = 8
            long r7 = r7 >> r11
            int r10 = r10 + 1
            goto L5fa
        L616:
            r11 = 8
            if (r15 != r11) goto L624
        L61a:
            if (r5 == r4) goto L624
            int r5 = r5 + 1
            goto L5df
        L61f:
            r9.a(r2)
            r23 = r16
        L624:
            r2 = r1
            r1 = r46
            goto L398
        L629:
            boolean r0 = r6.m()
            if (r0 == 0) goto L73d
            int r0 = r6.f2478f
            if (r0 <= 0) goto L737
            java.lang.Object[] r2 = r6.f2476d
            r3 = r17
        L637:
            r4 = r2[r3]
            J.G r4 = (J.G) r4
            T.i r5 = T.p.k()
            int r5 = r5.d()
            java.lang.Object r7 = r1.f30e
            l.A r7 = (p041l.A) r7
            java.lang.Object r7 = r7.e(r4)
            if (r7 == 0) goto L719
            boolean r8 = r7 instanceof p041l.D
            r9 = r45
            l.A r10 = r9.f3323f
            if (r8 == 0) goto L6f4
            l.D r7 = (p041l.D) r7
            java.lang.Object[] r8 = r7.f8716b
            long[] r7 = r7.f8715a
            int r11 = r7.length
            r12 = 2
            int r11 = r11 - r12
            if (r11 < 0) goto L6e2
            r13 = r17
        L662:
            r14 = r7[r13]
            r46 = r13
            long r12 = ~r14
            r16 = 7
            long r12 = r12 << r16
            long r12 = r12 & r14
            r24 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r24
            int r12 = (r12 > r24 ? 1 : (r12 == r24 ? 0 : -1))
            if (r12 == 0) goto L6cd
            int r13 = r46 - r11
            int r12 = ~r13
            int r12 = r12 >>> 31
            r13 = 8
            int r12 = 8 - r12
            r13 = r17
        L682:
            if (r13 >= r12) goto L6be
            r20 = 255(0xff, double:1.26E-321)
            long r28 = r14 & r20
            r18 = 128(0x80, double:6.3E-322)
            int r26 = (r28 > r18 ? 1 : (r28 == r18 ? 0 : -1))
            if (r26 >= 0) goto L6b1
            int r26 = r46 << 3
            int r26 = r26 + r13
            r39 = r1
            r1 = r8[r26]
            java.lang.Object r26 = r10.e(r1)
            l.x r26 = (p041l.x) r26
            r28 = r2
            if (r26 != 0) goto L6a9
            l.x r2 = new l.x
            r2.<init>()
            r10.i(r1, r2)
            goto L6ab
        L6a9:
            r2 = r26
        L6ab:
            r9.c(r4, r5, r1, r2)
        L6ae:
            r1 = 8
            goto L6b6
        L6b1:
            r39 = r1
            r28 = r2
            goto L6ae
        L6b6:
            long r14 = r14 >> r1
            int r13 = r13 + 1
            r2 = r28
            r1 = r39
            goto L682
        L6be:
            r39 = r1
            r28 = r2
            r1 = 8
            r18 = 128(0x80, double:6.3E-322)
            r20 = 255(0xff, double:1.26E-321)
            if (r12 != r1) goto L72c
        L6ca:
            r2 = r46
            goto L6d8
        L6cd:
            r39 = r1
            r28 = r2
            r1 = 8
            r18 = 128(0x80, double:6.3E-322)
            r20 = 255(0xff, double:1.26E-321)
            goto L6ca
        L6d8:
            if (r2 == r11) goto L72c
            int r13 = r2 + 1
            r2 = r28
            r1 = r39
            r12 = 2
            goto L662
        L6e2:
            r39 = r1
            r28 = r2
            r1 = 8
            r16 = 7
            r18 = 128(0x80, double:6.3E-322)
            r20 = 255(0xff, double:1.26E-321)
            r24 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            goto L72c
        L6f4:
            r39 = r1
            r28 = r2
            r1 = 8
            r16 = 7
            r18 = 128(0x80, double:6.3E-322)
            r20 = 255(0xff, double:1.26E-321)
            r24 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            java.lang.Object r2 = r10.e(r7)
            l.x r2 = (p041l.x) r2
            if (r2 != 0) goto L715
            l.x r2 = new l.x
            r2.<init>()
            r10.i(r7, r2)
        L715:
            r9.c(r4, r5, r7, r2)
            goto L72c
        L719:
            r39 = r1
            r28 = r2
            r1 = 8
            r16 = 7
            r18 = 128(0x80, double:6.3E-322)
            r20 = 255(0xff, double:1.26E-321)
            r24 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r9 = r45
        L72c:
            int r3 = r3 + 1
            if (r3 < r0) goto L731
            goto L739
        L731:
            r2 = r28
            r1 = r39
            goto L637
        L737:
            r9 = r45
        L739:
            r6.h()
            goto L73f
        L73d:
            r9 = r45
        L73f:
            return r23
        */
        throw new UnsupportedOperationException("Method not decompiled: T.v.b(java.util.Set):boolean");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x008c A[LOOP:0: B:15:0x0047->B:28:0x008c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x008f A[EDGE_INSN: B:37:0x008f->B:29:0x008f BREAK  A[LOOP:0: B:15:0x0047->B:28:0x008c], SYNTHETIC] */
    public final void c(Object obj, int i4, Object obj2, p041l.x xVar) {
        int i5;
        if (this.f3327j > 0) {
            return;
        }
        int iB = xVar.b(obj);
        if (iB < 0) {
            iB = ~iB;
            i5 = -1;
        } else {
            i5 = xVar.f8808c[iB];
        }
        xVar.f8807b[iB] = obj;
        xVar.f8808c[iB] = i4;
        if ((obj instanceof J.G) && i5 != i4) {
            J.E eI = ((J.G) obj).i();
            this.f3329l.put(obj, eI.f1845f);
            p041l.x xVar2 = eI.f1844e;
            G g4 = this.f3328k;
            g4.v(obj);
            Object[] objArr = xVar2.f8807b;
            long[] jArr = xVar2.f8806a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i6 = 0;
                while (true) {
                    long j4 = jArr[i6];
                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i6 != length) {
                            break;
                            break;
                        }
                        i6++;
                    } else {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        for (int i8 = 0; i8 < i7; i8++) {
                            if ((j4 & 255) < 128) {
                                y yVar = (y) objArr[(i6 << 3) + i8];
                                if (yVar instanceof z) {
                                    ((z) yVar).e(2);
                                }
                                g4.d(yVar, obj);
                            }
                            j4 >>= 8;
                        }
                        if (i7 != 8) {
                            break;
                        } else if (i6 != length) {
                            break;
                        } else {
                            i6++;
                        }
                    }
                }
            }
        }
        if (i5 == -1) {
            if (obj instanceof z) {
                ((z) obj).e(2);
            }
            this.f3322e.d(obj, obj2);
        }
    }

    public final void d(Object obj, Object obj2) {
        G g4 = this.f3322e;
        g4.u(obj2, obj);
        if (!(obj2 instanceof J.G) || ((p041l.A) g4.f30e).b(obj2)) {
            return;
        }
        this.f3328k.v(obj2);
        this.f3329l.remove(obj2);
    }

    public final void e() {
        C0806e c0806e;
        long[] jArr;
        int i4;
        C0806e c0806e2;
        long[] jArr2;
        int i5;
        int i6;
        int i7;
        char c4;
        long j4;
        int i8;
        C0806e c0806e3 = C0806e.f11317k;
        p041l.A a3 = this.f3323f;
        long[] jArr3 = a3.f8695a;
        int length = jArr3.length - 2;
        if (length < 0) {
            return;
        }
        int i9 = 0;
        while (true) {
            long j5 = jArr3[i9];
            char c5 = 7;
            long j6 = -9187201950435737472L;
            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i10 = 8;
                int i11 = 8 - ((~(i9 - length)) >>> 31);
                int i12 = 0;
                while (i12 < i11) {
                    if ((j5 & 255) < 128) {
                        int i13 = (i9 << 3) + i12;
                        Object obj = a3.f8696b[i13];
                        p041l.x xVar = (p041l.x) a3.f8697c[i13];
                        Boolean bool = (Boolean) c0806e3.invoke(obj);
                        if (bool.booleanValue()) {
                            Object[] objArr = xVar.f8807b;
                            int[] iArr = xVar.f8808c;
                            long[] jArr4 = xVar.f8806a;
                            int length2 = jArr4.length - 2;
                            c0806e2 = c0806e3;
                            jArr2 = jArr3;
                            i5 = length;
                            if (length2 >= 0) {
                                int i14 = 0;
                                while (true) {
                                    long j7 = jArr4[i14];
                                    i7 = i11;
                                    long[] jArr5 = jArr4;
                                    c4 = 7;
                                    j4 = -9187201950435737472L;
                                    if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i15 = 8 - ((~(i14 - length2)) >>> 31);
                                        int i16 = 0;
                                        while (i16 < i15) {
                                            if ((j7 & 255) < 128) {
                                                int i17 = (i14 << 3) + i16;
                                                Object obj2 = objArr[i17];
                                                int i18 = iArr[i17];
                                                d(obj, obj2);
                                            }
                                            j7 >>= 8;
                                            i16++;
                                            i9 = i9;
                                        }
                                        i6 = i9;
                                        if (i15 != 8) {
                                            break;
                                        }
                                    } else {
                                        i6 = i9;
                                    }
                                    if (i14 == length2) {
                                        break;
                                    }
                                    i14++;
                                    i11 = i7;
                                    jArr4 = jArr5;
                                    i9 = i6;
                                }
                            } else {
                                i6 = i9;
                                i7 = i11;
                                j4 = -9187201950435737472L;
                                c4 = 7;
                            }
                        } else {
                            c0806e2 = c0806e3;
                            jArr2 = jArr3;
                            i5 = length;
                            i6 = i9;
                            i7 = i11;
                            c4 = c5;
                            j4 = j6;
                        }
                        if (bool.booleanValue()) {
                            a3.h(i13);
                        }
                        i8 = 8;
                    } else {
                        c0806e2 = c0806e3;
                        jArr2 = jArr3;
                        i5 = length;
                        i6 = i9;
                        i7 = i11;
                        c4 = c5;
                        j4 = j6;
                        i8 = i10;
                    }
                    j5 >>= i8;
                    i12++;
                    i10 = i8;
                    j6 = j4;
                    c5 = c4;
                    c0806e3 = c0806e2;
                    jArr3 = jArr2;
                    length = i5;
                    i11 = i7;
                    i9 = i6;
                }
                c0806e = c0806e3;
                jArr = jArr3;
                int i19 = length;
                int i20 = i9;
                if (i11 != i10) {
                    return;
                }
                length = i19;
                i4 = i20;
            } else {
                c0806e = c0806e3;
                jArr = jArr3;
                i4 = i9;
            }
            if (i4 == length) {
                return;
            }
            i9 = i4 + 1;
            c0806e3 = c0806e;
            jArr3 = jArr;
        }
    }
}
