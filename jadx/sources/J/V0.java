package J;

import T2.InterfaceC0193g;

/* JADX INFO: loaded from: classes.dex */
public final class V0 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p041l.D f1963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public D2.c f1964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public S2.i f1965f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public T.h f1966g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f1967h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1968i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f1969j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ D2.a f1970k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V0(D2.a aVar, p079u2.d dVar) {
        super(2, dVar);
        this.f1970k = aVar;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        V0 v4 = new V0(this.f1970k, dVar);
        v4.f1969j = obj;
        return v4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((V0) create((InterfaceC0193g) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
        return p083v2.a.f12117d;
    }

    /* JADX DEBUG: Duplicate block (B:89:0x01ad) to fix multi-entry loop: BACK_EDGE: B:89:0x01ad -> B:86:0x01a2 */
    /* JADX WARN: Code duplicated, block: B:132:0x0144 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x0144 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x012b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x0122 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00fd A[Catch: all -> 0x01ab, TryCatch #6 {all -> 0x01ab, blocks: (B:43:0x00e8, B:45:0x00fd, B:47:0x0109, B:49:0x0113, B:66:0x0155, B:70:0x015f, B:73:0x0166, B:77:0x017e, B:79:0x0187, B:52:0x0122, B:58:0x0136), top: B:123:0x00e8 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0109 A[Catch: all -> 0x01ab, TryCatch #6 {all -> 0x01ab, blocks: (B:43:0x00e8, B:45:0x00fd, B:47:0x0109, B:49:0x0113, B:66:0x0155, B:70:0x015f, B:73:0x0166, B:77:0x017e, B:79:0x0187, B:52:0x0122, B:58:0x0136), top: B:123:0x00e8 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0113 A[Catch: all -> 0x01ab, TryCatch #6 {all -> 0x01ab, blocks: (B:43:0x00e8, B:45:0x00fd, B:47:0x0109, B:49:0x0113, B:66:0x0155, B:70:0x015f, B:73:0x0166, B:77:0x017e, B:79:0x0187, B:52:0x0122, B:58:0x0136), top: B:123:0x00e8 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0131  */
    /* JADX WARN: Code duplicated, block: B:56:0x0132  */
    /* JADX WARN: Code duplicated, block: B:58:0x0136 A[Catch: all -> 0x01ab, LOOP:1: B:123:0x00e8->B:58:0x0136, LOOP_END, TryCatch #6 {all -> 0x01ab, blocks: (B:43:0x00e8, B:45:0x00fd, B:47:0x0109, B:49:0x0113, B:66:0x0155, B:70:0x015f, B:73:0x0166, B:77:0x017e, B:79:0x0187, B:52:0x0122, B:58:0x0136), top: B:123:0x00e8 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x01a1 -> B:86:0x01a2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:134:0x012b
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // w2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r24) throws java.lang.Throwable {
        /*
            r23 = this;
            r1 = r23
            r0 = 0
            r2 = 2
            r3 = 3
            r4 = 1
            v2.a r5 = p083v2.a.f12117d
            int r6 = r1.f1968i
            r7 = 0
            if (r6 == 0) goto L5c
            if (r6 == r4) goto L4a
            if (r6 == r2) goto L35
            if (r6 != r3) goto L2d
            java.lang.Object r6 = r1.f1967h
            T.h r8 = r1.f1966g
            S2.i r9 = r1.f1965f
            D2.c r10 = r1.f1964e
            l.D r11 = r1.f1963d
            java.lang.Object r12 = r1.f1969j
            T2.g r12 = (T2.InterfaceC0193g) r12
            p064q2.a.e(r24)     // Catch: java.lang.Throwable -> L2a
            r2 = r3
            r16 = r4
            r4 = r5
            goto L1a2
        L2a:
            r0 = move-exception
            goto L1db
        L2d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L35:
            java.lang.Object r6 = r1.f1967h
            T.h r8 = r1.f1966g
            S2.i r9 = r1.f1965f
            D2.c r10 = r1.f1964e
            l.D r11 = r1.f1963d
            java.lang.Object r12 = r1.f1969j
            T2.g r12 = (T2.InterfaceC0193g) r12
            p064q2.a.e(r24)     // Catch: java.lang.Throwable -> L2a
            r13 = r24
            goto Ld8
        L4a:
            java.lang.Object r6 = r1.f1967h
            T.h r8 = r1.f1966g
            S2.i r9 = r1.f1965f
            D2.c r10 = r1.f1964e
            l.D r11 = r1.f1963d
            java.lang.Object r12 = r1.f1969j
            T2.g r12 = (T2.InterfaceC0193g) r12
            p064q2.a.e(r24)     // Catch: java.lang.Throwable -> L2a
            goto Lc3
        L5c:
            p064q2.a.e(r24)
            java.lang.Object r6 = r1.f1969j
            r12 = r6
            T2.g r12 = (T2.InterfaceC0193g) r12
            l.D r11 = new l.D
            r11.<init>()
            J.U0 r10 = new J.U0
            r10.<init>(r11, r0)
            r6 = 2147483647(0x7fffffff, float:NaN)
            r8 = 6
            S2.e r9 = S2.l.a(r6, r8, r7)
            D0.a r6 = new D0.a
            r6.<init>(r2, r9)
            I0.h r8 = T.p.f3299a
            T.o r8 = T.o.f3297g
            T.p.f(r8)
            java.lang.Object r8 = T.p.f3300b
            monitor-enter(r8)
            java.lang.Object r13 = T.p.f3305g     // Catch: java.lang.Throwable -> L1df
            java.util.List r13 = (java.util.List) r13     // Catch: java.lang.Throwable -> L1df
            java.util.ArrayList r13 = p067r2.l.R(r13, r6)     // Catch: java.lang.Throwable -> L1df
            T.p.f3305g = r13     // Catch: java.lang.Throwable -> L1df
            monitor-exit(r8)
            T.h r8 = new T.h
            r8.<init>(r6)
            T.i r6 = T.p.k()     // Catch: java.lang.Throwable -> L2a
            T.i r6 = r6.t(r10)     // Catch: java.lang.Throwable -> L2a
            D2.a r13 = r1.f1970k     // Catch: java.lang.Throwable -> L2a
            T.i r14 = r6.j()     // Catch: java.lang.Throwable -> L1d6
            java.lang.Object r13 = r13.a()     // Catch: java.lang.Throwable -> L1d0
            T.i.p(r14)     // Catch: java.lang.Throwable -> L1d6
            r6.c()     // Catch: java.lang.Throwable -> L2a
            r1.f1969j = r12     // Catch: java.lang.Throwable -> L2a
            r1.f1963d = r11     // Catch: java.lang.Throwable -> L2a
            r1.f1964e = r10     // Catch: java.lang.Throwable -> L2a
            r1.f1965f = r9     // Catch: java.lang.Throwable -> L2a
            r1.f1966g = r8     // Catch: java.lang.Throwable -> L2a
            r1.f1967h = r13     // Catch: java.lang.Throwable -> L2a
            r1.f1968i = r4     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r6 = r12.emit(r13, r1)     // Catch: java.lang.Throwable -> L2a
            if (r6 != r5) goto Lc2
            return r5
        Lc2:
            r6 = r13
        Lc3:
            r1.f1969j = r12     // Catch: java.lang.Throwable -> L2a
            r1.f1963d = r11     // Catch: java.lang.Throwable -> L2a
            r1.f1964e = r10     // Catch: java.lang.Throwable -> L2a
            r1.f1965f = r9     // Catch: java.lang.Throwable -> L2a
            r1.f1966g = r8     // Catch: java.lang.Throwable -> L2a
            r1.f1967h = r6     // Catch: java.lang.Throwable -> L2a
            r1.f1968i = r2     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r13 = r9.a(r1)     // Catch: java.lang.Throwable -> L2a
            if (r13 != r5) goto Ld8
            return r5
        Ld8:
            java.util.Set r13 = (java.util.Set) r13     // Catch: java.lang.Throwable -> L2a
            r14 = r0
        Ldb:
            if (r14 != 0) goto L14d
            java.lang.Object[] r14 = r11.f8716b     // Catch: java.lang.Throwable -> L146
            long[] r15 = r11.f8715a     // Catch: java.lang.Throwable -> L146
            int r0 = r15.length     // Catch: java.lang.Throwable -> L146
            int r0 = r0 - r2
            if (r0 < 0) goto L13e
            r24 = r8
            r2 = 0
        Le8:
            r7 = r15[r2]     // Catch: java.lang.Throwable -> L1ab
            r17 = r5
            long r4 = ~r7     // Catch: java.lang.Throwable -> L1ab
            r18 = 7
            long r4 = r4 << r18
            long r4 = r4 & r7
            r18 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r4 = r4 & r18
            int r4 = (r4 > r18 ? 1 : (r4 == r18 ? 0 : -1))
            if (r4 == 0) goto L132
            int r4 = r2 - r0
            int r4 = ~r4     // Catch: java.lang.Throwable -> L1ab
            int r4 = r4 >>> 31
            r5 = 8
            int r4 = 8 - r4
            r5 = 0
        L107:
            if (r5 >= r4) goto L12b
            r19 = 255(0xff, double:1.26E-321)
            long r19 = r7 & r19
            r21 = 128(0x80, double:6.3E-322)
            int r19 = (r19 > r21 ? 1 : (r19 == r21 ? 0 : -1))
            if (r19 >= 0) goto L122
            int r19 = r2 << 3
            int r19 = r19 + r5
            r3 = r14[r19]     // Catch: java.lang.Throwable -> L1ab
            boolean r3 = r13.contains(r3)     // Catch: java.lang.Throwable -> L1ab
            if (r3 == 0) goto L122
            r16 = 1
            goto L153
        L122:
            r3 = 8
            long r7 = r7 >> r3
            r16 = 1
            int r5 = r5 + 1
            r3 = 3
            goto L107
        L12b:
            r3 = 8
            r16 = 1
            if (r4 != r3) goto L144
            goto L134
        L132:
            r16 = 1
        L134:
            if (r2 == r0) goto L144
            int r2 = r2 + 1
            r4 = r16
            r5 = r17
            r3 = 3
            goto Le8
        L13e:
            r16 = r4
            r17 = r5
            r24 = r8
        L144:
            r14 = 0
            goto L155
        L146:
            r0 = move-exception
            r24 = r8
        L149:
            r8 = r24
            goto L1db
        L14d:
            r16 = r4
            r17 = r5
            r24 = r8
        L153:
            r14 = r16
        L155:
            java.lang.Object r0 = r9.g()     // Catch: java.lang.Throwable -> L1ab
            boolean r2 = r0 instanceof S2.k     // Catch: java.lang.Throwable -> L1ab
            if (r2 != 0) goto L15e
            goto L15f
        L15e:
            r0 = 0
        L15f:
            r13 = r0
            java.util.Set r13 = (java.util.Set) r13     // Catch: java.lang.Throwable -> L1ab
            if (r13 != 0) goto L1c4
            if (r14 == 0) goto L1ad
            r11.b()     // Catch: java.lang.Throwable -> L1ab
            T.i r0 = T.p.k()     // Catch: java.lang.Throwable -> L1ab
            T.i r2 = r0.t(r10)     // Catch: java.lang.Throwable -> L1ab
            D2.a r0 = r1.f1970k     // Catch: java.lang.Throwable -> L1ab
            T.i r3 = r2.j()     // Catch: java.lang.Throwable -> L1bd
            java.lang.Object r0 = r0.a()     // Catch: java.lang.Throwable -> L1b3
            T.i.p(r3)     // Catch: java.lang.Throwable -> L1bd
            r2.c()     // Catch: java.lang.Throwable -> L1ab
            boolean r2 = E2.l.a(r0, r6)     // Catch: java.lang.Throwable -> L1ab
            if (r2 != 0) goto L1ad
            r1.f1969j = r12     // Catch: java.lang.Throwable -> L1ab
            r1.f1963d = r11     // Catch: java.lang.Throwable -> L1ab
            r1.f1964e = r10     // Catch: java.lang.Throwable -> L1ab
            r1.f1965f = r9     // Catch: java.lang.Throwable -> L1ab
            r8 = r24
            r1.f1966g = r8     // Catch: java.lang.Throwable -> L2a
            r1.f1967h = r0     // Catch: java.lang.Throwable -> L2a
            r2 = 3
            r1.f1968i = r2     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r3 = r12.emit(r0, r1)     // Catch: java.lang.Throwable -> L2a
            r4 = r17
            if (r3 != r4) goto L1a1
            return r4
        L1a1:
            r6 = r0
        L1a2:
            r3 = r2
            r5 = r4
            r4 = r16
            r0 = 0
            r2 = 2
            r7 = 0
            goto Lc3
        L1ab:
            r0 = move-exception
            goto L149
        L1ad:
            r8 = r24
            r4 = r17
            r2 = 3
            goto L1a2
        L1b3:
            r0 = move-exception
            r8 = r24
            r4 = r0
            T.i.p(r3)     // Catch: java.lang.Throwable -> L1bb
            throw r4     // Catch: java.lang.Throwable -> L1bb
        L1bb:
            r0 = move-exception
            goto L1c0
        L1bd:
            r0 = move-exception
            r8 = r24
        L1c0:
            r2.c()     // Catch: java.lang.Throwable -> L2a
            throw r0     // Catch: java.lang.Throwable -> L2a
        L1c4:
            r8 = r24
            r4 = r16
            r5 = r17
            r0 = 0
            r2 = 2
            r3 = 3
            r7 = 0
            goto Ldb
        L1d0:
            r0 = move-exception
            r2 = r0
            T.i.p(r14)     // Catch: java.lang.Throwable -> L1d6
            throw r2     // Catch: java.lang.Throwable -> L1d6
        L1d6:
            r0 = move-exception
            r6.c()     // Catch: java.lang.Throwable -> L2a
            throw r0     // Catch: java.lang.Throwable -> L2a
        L1db:
            r8.a()
            throw r0
        L1df:
            r0 = move-exception
            monitor-exit(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: J.V0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
