package p065r;

import p053o.C0653n;
import p053o.InterfaceC0651l;
import p053o.o0;
import p053o.p0;

/* JADX INFO: loaded from: classes.dex */
public final class Y0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0653n f10358f = new C0653n(0.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p0 f10359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f10360b = Long.MIN_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0653n f10361c = f10358f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10362d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f10363e;

    public Y0(InterfaceC0651l interfaceC0651l) {
        this.f10359a = interfaceC0651l.a(o0.f9387a);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:15:0x003b */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:59:0x002a */
    /* JADX WARN: Code duplicated, block: B:31:0x0085 A[Catch: all -> 0x00f5, PHI: r0 r2 r4 r12 r13
      0x0085: PHI (r0v18 D2.c) = (r0v11 D2.c), (r0v19 D2.c) binds: [B:30:0x007c, B:39:0x00bb] A[DONT_GENERATE, DONT_INLINE]
      0x0085: PHI (r2v9 D2.a) = (r2v6 D2.a), (r2v10 D2.a) binds: [B:30:0x007c, B:39:0x00bb] A[DONT_GENERATE, DONT_INLINE]
      0x0085: PHI (r4v5 r.Y0) = (r4v2 r.Y0), (r4v6 r.Y0) binds: [B:30:0x007c, B:39:0x00bb] A[DONT_GENERATE, DONT_INLINE]
      0x0085: PHI (r12v2 ??) = (r12v0 ??), (r12v7 ??) binds: [B:30:0x007c, B:39:0x00bb] A[DONT_GENERATE, DONT_INLINE]
      0x0085: PHI (r13v1 float) = (r13v0 float), (r13v2 float) binds: [B:30:0x007c, B:39:0x00bb] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {all -> 0x00f5, blocks: (B:37:0x00b6, B:31:0x0085, B:34:0x0098), top: B:57:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0098 A[Catch: all -> 0x00f5, TryCatch #0 {all -> 0x00f5, blocks: (B:37:0x00b6, B:31:0x0085, B:34:0x0098), top: B:57:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [J.X] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [r.W0, u2.d] */
    /* JADX WARN: Type inference failed for: r12v2, types: [r.W0, u2.d] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r15v2, types: [J.X] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [r.Y0] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v2, types: [r.W0, u2.d] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [r.Y0] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00b3 -> B:57:0x00b6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(S.h r18, h3.e r19, w2.c r20) {
        /*
            r17 = this;
            r1 = r17
            r0 = r20
            boolean r2 = r0 instanceof p065r.W0
            if (r2 == 0) goto L17
            r2 = r0
            r.W0 r2 = (p065r.W0) r2
            int r3 = r2.f10351j
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f10351j = r3
            goto L1c
        L17:
            r.W0 r2 = new r.W0
            r2.<init>(r1, r0)
        L1c:
            java.lang.Object r0 = r2.f10349h
            v2.a r3 = p083v2.a.f12117d
            int r4 = r2.f10351j
            o.n r5 = p065r.Y0.f10358f
            r6 = -9223372036854775808
            r8 = 0
            r9 = 2
            r10 = 0
            r11 = 1
            if (r4 == 0) goto L60
            if (r4 == r11) goto L46
            if (r4 != r9) goto L3e
            q2.e r3 = r2.f10346e
            D2.a r3 = (D2.a) r3
            r.Y0 r2 = r2.f10345d
            p064q2.a.e(r0)     // Catch: java.lang.Throwable -> L3b
            goto Le9
        L3b:
            r0 = move-exception
            goto Lf7
        L3e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L46:
            float r4 = r2.f10348g
            D2.a r12 = r2.f10347f
            q2.e r13 = r2.f10346e
            D2.c r13 = (D2.c) r13
            r.Y0 r14 = r2.f10345d
            p064q2.a.e(r0)     // Catch: java.lang.Throwable -> L5c
            r0 = r13
            r13 = r4
            r4 = r14
            r16 = r12
            r12 = r2
            r2 = r16
            goto Lb6
        L5c:
            r0 = move-exception
            r2 = r14
            goto Lf7
        L60:
            p064q2.a.e(r0)
            boolean r0 = r1.f10362d
            if (r0 != 0) goto Lfe
            u2.i r0 = r2.getContext()
            V.b r4 = V.b.f3676s
            u2.g r0 = r0.f(r4)
            V.r r0 = (V.r) r0
            if (r0 == 0) goto L7a
            float r0 = r0.I()
            goto L7c
        L7a:
            r0 = 1065353216(0x3f800000, float:1.0)
        L7c:
            r1.f10362d = r11
            r13 = r0
            r4 = r1
            r12 = r2
            r0 = r18
            r2 = r19
        L85:
            float r14 = r4.f10363e     // Catch: java.lang.Throwable -> Lf5
            float r14 = java.lang.Math.abs(r14)     // Catch: java.lang.Throwable -> Lf5
            r15 = 1008981770(0x3c23d70a, float:0.01)
            int r14 = (r14 > r15 ? 1 : (r14 == r15 ? 0 : -1))
            if (r14 >= 0) goto L98
        L92:
            r16 = r4
            r4 = r2
            r2 = r16
            goto Lbe
        L98:
            r.X0 r14 = new r.X0     // Catch: java.lang.Throwable -> Lf5
            r14.<init>(r4, r13, r0)     // Catch: java.lang.Throwable -> Lf5
            r12.f10345d = r4     // Catch: java.lang.Throwable -> Lf5
            r12.f10346e = r0     // Catch: java.lang.Throwable -> Lf5
            r12.f10347f = r2     // Catch: java.lang.Throwable -> Lf5
            r12.f10348g = r13     // Catch: java.lang.Throwable -> Lf5
            r12.f10351j = r11     // Catch: java.lang.Throwable -> Lf5
            u2.i r15 = r12.getContext()     // Catch: java.lang.Throwable -> Lf5
            J.X r15 = J.C0103d.I(r15)     // Catch: java.lang.Throwable -> Lf5
            java.lang.Object r14 = r15.c(r14, r12)     // Catch: java.lang.Throwable -> Lf5
            if (r14 != r3) goto Lb6
            return r3
        Lb6:
            r2.a()     // Catch: java.lang.Throwable -> Lf5
            int r14 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            if (r14 != 0) goto L85
            goto L92
        Lbe:
            float r11 = r2.f10363e     // Catch: java.lang.Throwable -> L3b
            float r11 = java.lang.Math.abs(r11)     // Catch: java.lang.Throwable -> L3b
            int r8 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
            if (r8 != 0) goto Lc9
            goto Lec
        Lc9:
            A.w r8 = new A.w     // Catch: java.lang.Throwable -> L3b
            r11 = 28
            r8.<init>(r2, r0, r11)     // Catch: java.lang.Throwable -> L3b
            r12.f10345d = r2     // Catch: java.lang.Throwable -> L3b
            r12.f10346e = r4     // Catch: java.lang.Throwable -> L3b
            r0 = 0
            r12.f10347f = r0     // Catch: java.lang.Throwable -> L3b
            r12.f10351j = r9     // Catch: java.lang.Throwable -> L3b
            u2.i r0 = r12.getContext()     // Catch: java.lang.Throwable -> L3b
            J.X r0 = J.C0103d.I(r0)     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r0 = r0.c(r8, r12)     // Catch: java.lang.Throwable -> L3b
            if (r0 != r3) goto Le8
            return r3
        Le8:
            r3 = r4
        Le9:
            r3.a()     // Catch: java.lang.Throwable -> L3b
        Lec:
            r2.f10360b = r6
            r2.f10361c = r5
            r2.f10362d = r10
            q2.y r0 = p064q2.y.f10150a
            return r0
        Lf5:
            r0 = move-exception
            r2 = r4
        Lf7:
            r2.f10360b = r6
            r2.f10361c = r5
            r2.f10362d = r10
            throw r0
        Lfe:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "animateToZero called while previous animation is running"
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p065r.Y0.a(S.h, h3.e, w2.c):java.lang.Object");
    }
}
