package p080v;

import D2.e;
import E2.s;
import E2.u;
import E2.w;
import J.C0110g0;
import P0.b;
import p064q2.y;
import p065r.X;
import p079u2.d;
import w2.i;

/* JADX INFO: renamed from: v.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0850k extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public s f11622d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public w f11623e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public u f11624f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f11625g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f11626h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f11627i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11628j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f11629k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f11630l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f11631m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ b f11632n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ p076u.e f11633o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f11634p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0850k(int i4, b bVar, p076u.e eVar, int i5, d dVar) {
        super(2, dVar);
        this.f11631m = i4;
        this.f11632n = bVar;
        this.f11633o = eVar;
        this.f11634p = i5;
    }

    public static final boolean i(boolean z3, p076u.e eVar, int i4, int i5) {
        if (z3) {
            if (eVar.b() <= i4 && (eVar.b() != i4 || ((C0110g0) eVar.f10975a.f11091d.f898c).f() <= i5)) {
                return false;
            }
        } else if (eVar.b() >= i4 && (eVar.b() != i4 || ((C0110g0) eVar.f10975a.f11091d.f898c).f() >= i5)) {
            return false;
        }
        return true;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        C0850k c0850k = new C0850k(this.f11631m, this.f11632n, this.f11633o, this.f11634p, dVar);
        c0850k.f11630l = obj;
        return c0850k;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0850k) create((X) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:124:0x00d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x00c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x00ca A[Catch: i -> 0x01e5, TRY_LEAVE, TryCatch #1 {i -> 0x01e5, blocks: (B:27:0x00c0, B:29:0x00ca), top: B:126:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:51:0x0124  */
    /* JADX WARN: Code duplicated, block: B:52:0x0126  */
    /* JADX WARN: Code duplicated, block: B:59:0x0135  */
    /* JADX WARN: Code duplicated, block: B:60:0x0138  */
    /* JADX WARN: Code duplicated, block: B:70:0x0182 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x0183  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x0183 -> B:151:0x018a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // w2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r37) {
        /*
            r36 = this;
            r8 = r36
            P0.b r0 = r8.f11632n
            v2.a r9 = p083v2.a.f12117d
            int r1 = r8.f11629k
            r10 = 0
            r11 = 2
            int r12 = r8.f11634p
            u.e r14 = r8.f11633o
            int r15 = r8.f11631m
            r7 = 1
            if (r1 == 0) goto L65
            if (r1 == r7) goto L2c
            if (r1 != r11) goto L24
            java.lang.Object r0 = r8.f11630l
            r.X r0 = (p065r.X) r0
            p064q2.a.e(r37)
            r29 = r12
            r9 = r14
            r10 = r15
            goto L26e
        L24:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L2c:
            int r0 = r8.f11628j
            float r1 = r8.f11627i
            float r2 = r8.f11626h
            float r3 = r8.f11625g
            E2.u r4 = r8.f11624f
            E2.w r5 = r8.f11623e
            E2.s r6 = r8.f11622d
            java.lang.Object r13 = r8.f11630l
            r.X r13 = (p065r.X) r13
            p064q2.a.e(r37)     // Catch: p080v.C0848i -> L5b
            r18 = r7
            r29 = r12
            r30 = r14
            r31 = r15
            r12 = r9
            r33 = r13
            r13 = r1
            r1 = r33
            r34 = r6
            r6 = r2
            r2 = r34
            r35 = r5
            r5 = r3
            r3 = r35
            goto L18a
        L5b:
            r0 = move-exception
            r18 = r7
            r29 = r12
            r10 = r15
        L61:
            r12 = r9
            r9 = r14
            goto L21e
        L65:
            p064q2.a.e(r37)
            java.lang.Object r1 = r8.f11630l
            r13 = r1
            r.X r13 = (p065r.X) r13
            float r1 = (float) r15
            int r1 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r1 < 0) goto L278
            float r1 = p080v.AbstractC0851l.f11635a     // Catch: p080v.C0848i -> L5b
            float r1 = r0.E(r1)     // Catch: p080v.C0848i -> L5b
            float r2 = p080v.AbstractC0851l.f11636b     // Catch: p080v.C0848i -> L5b
            float r2 = r0.E(r2)     // Catch: p080v.C0848i -> L5b
            float r3 = p080v.AbstractC0851l.f11637c     // Catch: p080v.C0848i -> L5b
            float r0 = r0.E(r3)     // Catch: p080v.C0848i -> L5b
            E2.s r3 = new E2.s     // Catch: p080v.C0848i -> L5b
            r3.<init>()     // Catch: p080v.C0848i -> L5b
            r3.f877d = r7     // Catch: p080v.C0848i -> L5b
            E2.w r4 = new E2.w     // Catch: p080v.C0848i -> L5b
            r4.<init>()     // Catch: p080v.C0848i -> L5b
            r5 = 30
            o.m r5 = p053o.AbstractC0644e.b(r10, r5)     // Catch: p080v.C0848i -> L5b
            r4.f881d = r5     // Catch: p080v.C0848i -> L5b
            boolean r5 = p080v.AbstractC0851l.a(r14, r15)     // Catch: p080v.C0848i -> L5b
            if (r5 != 0) goto L204
            int r5 = r14.b()     // Catch: p080v.C0848i -> L1f9
            if (r15 <= r5) goto La6
            r5 = r7
            goto La7
        La6:
            r5 = 0
        La7:
            E2.u r6 = new E2.u     // Catch: p080v.C0848i -> L1f9
            r6.<init>()     // Catch: p080v.C0848i -> L1f9
            r6.f879d = r7     // Catch: p080v.C0848i -> L1f9
            r33 = r13
            r13 = r0
            r0 = r5
            r5 = r1
            r1 = r33
            r34 = r6
            r6 = r2
            r2 = r3
            r3 = r4
            r4 = r34
        Lbc:
            boolean r11 = r2.f877d     // Catch: p080v.C0848i -> L1ef
            if (r11 == 0) goto L275
            u.w r11 = r14.f10975a     // Catch: p080v.C0848i -> L1e5
            u.o r11 = r11.g()     // Catch: p080v.C0848i -> L1e5
            int r11 = r11.f11049m     // Catch: p080v.C0848i -> L1e5
            if (r11 <= 0) goto L275
            float r11 = r14.a(r15)     // Catch: p080v.C0848i -> L1e5
            float r7 = (float) r12
            float r11 = r11 + r7
            float r7 = java.lang.Math.abs(r11)     // Catch: p080v.C0848i -> L1d9
            int r7 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r7 >= 0) goto Lee
            float r7 = java.lang.Math.abs(r11)     // Catch: p080v.C0848i -> Le5
            float r7 = java.lang.Math.max(r7, r13)     // Catch: p080v.C0848i -> Le5
            if (r0 == 0) goto Le3
            goto Lf3
        Le3:
            float r7 = -r7
            goto Lf3
        Le5:
            r0 = move-exception
            r13 = r1
            r29 = r12
            r10 = r15
            r18 = 1
            goto L61
        Lee:
            if (r0 == 0) goto Lf2
            r7 = r5
            goto Lf3
        Lf2:
            float r7 = -r5
        Lf3:
            java.lang.Object r11 = r3.f881d     // Catch: p080v.C0848i -> L1d9
            o.m r11 = (p053o.C0652m) r11     // Catch: p080v.C0848i -> L1d9
            o.m r11 = p053o.AbstractC0644e.g(r11, r10)     // Catch: p080v.C0848i -> L1d9
            r3.f881d = r11     // Catch: p080v.C0848i -> L1d9
            E2.t r21 = new E2.t     // Catch: p080v.C0848i -> L1d9
            r21.<init>()     // Catch: p080v.C0848i -> L1cf
            java.lang.Float r10 = new java.lang.Float     // Catch: p080v.C0848i -> L1cf
            r10.<init>(r7)     // Catch: p080v.C0848i -> L1cf
            r29 = r12
            java.lang.Object r12 = r3.f881d     // Catch: p080v.C0848i -> L1ca
            o.m r12 = (p053o.C0652m) r12     // Catch: p080v.C0848i -> L1ca
            r30 = r14
            o.n0 r14 = r12.f9373d     // Catch: p080v.C0848i -> L1c7
            D2.c r14 = r14.f9384b     // Catch: p080v.C0848i -> L1c7
            o.r r12 = r12.f9375f     // Catch: p080v.C0848i -> L1c7
            java.lang.Object r12 = r14.invoke(r12)     // Catch: p080v.C0848i -> L1c7
            java.lang.Number r12 = (java.lang.Number) r12     // Catch: p080v.C0848i -> L1bf
            float r12 = r12.floatValue()     // Catch: p080v.C0848i -> L1bf
            r14 = 0
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 != 0) goto L126
            r12 = 0
            goto L127
        L126:
            r12 = 1
        L127:
            v.j r14 = new v.j     // Catch: p080v.C0848i -> L1bf
            r31 = r15
            u.e r15 = r8.f11633o     // Catch: p080v.C0848i -> L1bb
            r32 = r9
            int r9 = r8.f11631m     // Catch: p080v.C0848i -> L1af
            r37 = r12
            if (r0 == 0) goto L138
            r24 = 1
            goto L13a
        L138:
            r24 = 0
        L13a:
            int r12 = r8.f11634p     // Catch: p080v.C0848i -> L1af
            r17 = r14
            r18 = r15
            r19 = r9
            r20 = r7
            r22 = r1
            r23 = r2
            r25 = r6
            r26 = r4
            r27 = r12
            r28 = r3
            r17.<init>(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)     // Catch: p080v.C0848i -> L1af
            r8.f11630l = r1     // Catch: p080v.C0848i -> L1af
            r8.f11622d = r2     // Catch: p080v.C0848i -> L1b6
            r8.f11623e = r3     // Catch: p080v.C0848i -> L1b6
            r8.f11624f = r4     // Catch: p080v.C0848i -> L1b6
            r8.f11625g = r5     // Catch: p080v.C0848i -> L1af
            r8.f11626h = r6     // Catch: p080v.C0848i -> L1af
            r8.f11627i = r13     // Catch: p080v.C0848i -> L1af
            r8.f11628j = r0     // Catch: p080v.C0848i -> L1af
            r7 = 1
            r8.f11629k = r7     // Catch: p080v.C0848i -> L1a8
            r9 = 0
            r12 = 2
            r15 = r1
            r1 = r11
            r11 = r2
            r2 = r10
            r10 = r3
            r3 = r9
            r9 = r4
            r4 = r37
            r17 = r5
            r5 = r14
            r14 = r6
            r6 = r36
            r18 = r7
            r7 = r12
            java.lang.Object r1 = p053o.AbstractC0644e.e(r1, r2, r3, r4, r5, r6, r7)     // Catch: p080v.C0848i -> L1a4
            r12 = r32
            if (r1 != r12) goto L183
            return r12
        L183:
            r4 = r9
            r3 = r10
            r2 = r11
            r6 = r14
            r1 = r15
            r5 = r17
        L18a:
            int r7 = r4.f879d     // Catch: p080v.C0848i -> L19c
            int r7 = r7 + 1
            r4.f879d = r7     // Catch: p080v.C0848i -> L19c
            r9 = r12
            r7 = r18
            r12 = r29
            r14 = r30
            r15 = r31
            r10 = 0
            goto Lbc
        L19c:
            r0 = move-exception
            r13 = r1
        L19e:
            r9 = r30
            r10 = r31
            goto L21e
        L1a4:
            r0 = move-exception
            goto L1ac
        L1a6:
            r13 = r15
            goto L19e
        L1a8:
            r0 = move-exception
            r15 = r1
            r18 = r7
        L1ac:
            r12 = r32
            goto L1a6
        L1af:
            r0 = move-exception
            r15 = r1
            r12 = r32
        L1b3:
            r18 = 1
            goto L1a6
        L1b6:
            r0 = move-exception
            r15 = r1
            r12 = r32
            goto L1b3
        L1bb:
            r0 = move-exception
            r15 = r1
            r12 = r9
            goto L1b3
        L1bf:
            r0 = move-exception
            r12 = r9
        L1c1:
            r31 = r15
            r18 = 1
            r15 = r1
            goto L1a6
        L1c7:
            r0 = move-exception
            r12 = r9
            goto L1c1
        L1ca:
            r0 = move-exception
            r12 = r9
            r30 = r14
            goto L1c1
        L1cf:
            r0 = move-exception
            r29 = r12
            r30 = r14
            r31 = r15
            r18 = 1
            goto L1e2
        L1d9:
            r0 = move-exception
            r29 = r12
            r30 = r14
            r31 = r15
            r18 = 1
        L1e2:
            r15 = r1
            r12 = r9
            goto L1a6
        L1e5:
            r0 = move-exception
            r18 = r7
            r29 = r12
            r30 = r14
            r31 = r15
            goto L1e2
        L1ef:
            r0 = move-exception
            r18 = r7
            r29 = r12
            r30 = r14
            r31 = r15
            goto L1e2
        L1f9:
            r0 = move-exception
            r18 = r7
            r29 = r12
            r30 = r14
            r31 = r15
            r12 = r9
            goto L19e
        L204:
            r18 = r7
            r29 = r12
            r10 = r15
            r12 = r9
            r9 = r14
            float r0 = r9.a(r10)     // Catch: p080v.C0848i -> L21d
            int r0 = G2.a.H(r0)     // Catch: p080v.C0848i -> L21d
            v.i r1 = new v.i     // Catch: p080v.C0848i -> L21d
            java.lang.Object r2 = r4.f881d     // Catch: p080v.C0848i -> L21d
            o.m r2 = (p053o.C0652m) r2     // Catch: p080v.C0848i -> L21d
            r1.<init>(r0, r2)     // Catch: p080v.C0848i -> L21d
            throw r1     // Catch: p080v.C0848i -> L21d
        L21d:
            r0 = move-exception
        L21e:
            o.m r1 = r0.f11610e
            r2 = 0
            o.m r1 = p053o.AbstractC0644e.g(r1, r2)
            int r0 = r0.f11609d
            int r0 = r0 + r29
            float r0 = (float) r0
            E2.t r2 = new E2.t
            r2.<init>()
            java.lang.Float r3 = new java.lang.Float
            r3.<init>(r0)
            o.n0 r4 = r1.f9373d
            D2.c r4 = r4.f9384b
            o.r r5 = r1.f9375f
            java.lang.Object r4 = r4.invoke(r5)
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L24c
            r16 = r18
            goto L24e
        L24c:
            r16 = 0
        L24e:
            r4 = r16 ^ 1
            r.X0 r5 = new r.X0
            r6 = 1
            r5.<init>(r0, r2, r13, r6)
            r8.f11630l = r13
            r0 = 0
            r8.f11622d = r0
            r8.f11623e = r0
            r8.f11624f = r0
            r2 = 2
            r8.f11629k = r2
            r7 = 2
            r2 = r3
            r3 = r0
            r6 = r36
            java.lang.Object r0 = p053o.AbstractC0644e.e(r1, r2, r3, r4, r5, r6, r7)
            if (r0 != r12) goto L26e
            return r12
        L26e:
            u.w r0 = r9.f10975a
            r1 = r29
            r0.i(r10, r1)
        L275:
            q2.y r0 = p064q2.y.f10150a
            return r0
        L278:
            r10 = r15
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Index should be non-negative ("
            r0.<init>(r1)
            r0.append(r10)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p080v.C0850k.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
