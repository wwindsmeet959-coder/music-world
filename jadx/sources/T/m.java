package T;

/* JADX INFO: loaded from: classes.dex */
public final class m extends w2.h implements D2.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f3285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3286f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3287g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3288h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f3289i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ n f3290j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar, p079u2.d dVar) {
        super(2, dVar);
        this.f3290j = nVar;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        m mVar = new m(this.f3290j, dVar);
        mVar.f3289i = obj;
        return mVar;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((m) create((M2.k) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0078  */
    /* JADX WARN: Code duplicated, block: B:24:0x0082  */
    /* JADX WARN: Code duplicated, block: B:26:0x0097  */
    /* JADX WARN: Code duplicated, block: B:28:0x009c  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c8  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0097 -> B:27:0x0098). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00c8 -> B:38:0x00c9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // w2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            r18 = this;
            r0 = r18
            v2.a r1 = p083v2.a.f12117d
            int r2 = r0.f3288h
            r3 = 64
            r4 = 0
            r5 = 1
            r7 = 3
            r8 = 2
            r10 = 0
            T.n r12 = r0.f3290j
            r13 = 1
            if (r2 == 0) goto L49
            if (r2 == r13) goto L3a
            if (r2 == r8) goto L2f
            if (r2 != r7) goto L27
            int r2 = r0.f3286f
            java.lang.Object r8 = r0.f3289i
            M2.k r8 = (M2.k) r8
            p064q2.a.e(r19)
            r9 = r2
            r2 = r7
            goto Lc9
        L27:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L2f:
            int r2 = r0.f3286f
            java.lang.Object r14 = r0.f3289i
            M2.k r14 = (M2.k) r14
            p064q2.a.e(r19)
            r7 = r8
            goto L98
        L3a:
            int r2 = r0.f3287g
            int r14 = r0.f3286f
            int[] r15 = r0.f3285e
            java.lang.Object r9 = r0.f3289i
            M2.k r9 = (M2.k) r9
            p064q2.a.e(r19)
            int r14 = r14 + r13
            goto L57
        L49:
            p064q2.a.e(r19)
            java.lang.Object r2 = r0.f3289i
            r9 = r2
            M2.k r9 = (M2.k) r9
            int[] r15 = r12.f3295g
            if (r15 == 0) goto L6e
            int r2 = r15.length
            r14 = 0
        L57:
            if (r14 >= r2) goto L6e
            r3 = r15[r14]
            java.lang.Integer r4 = new java.lang.Integer
            r4.<init>(r3)
            r0.f3289i = r9
            r0.f3285e = r15
            r0.f3286f = r14
            r0.f3287g = r2
            r0.f3288h = r13
            r9.b(r4, r0)
            return r1
        L6e:
            long r14 = r12.f3293e
            int r2 = (r14 > r10 ? 1 : (r14 == r10 ? 0 : -1))
            if (r2 == 0) goto L9d
            r14 = r9
            r2 = 0
        L76:
            if (r2 >= r3) goto L9c
            long r7 = r12.f3293e
            long r16 = r5 << r2
            long r7 = r7 & r16
            int r7 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r7 == 0) goto L97
            int r3 = r12.f3294f
            int r3 = r3 + r2
            java.lang.Integer r5 = new java.lang.Integer
            r5.<init>(r3)
            r0.f3289i = r14
            r0.f3285e = r4
            r0.f3286f = r2
            r7 = 2
            r0.f3288h = r7
            r14.b(r5, r0)
            return r1
        L97:
            r7 = 2
        L98:
            int r2 = r2 + r13
            r8 = r7
            r7 = 3
            goto L76
        L9c:
            r9 = r14
        L9d:
            long r7 = r12.f3292d
            int r2 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r2 == 0) goto Lcb
            r8 = r9
            r9 = 0
        La5:
            if (r9 >= r3) goto Lcb
            long r14 = r12.f3292d
            long r16 = r5 << r9
            long r14 = r14 & r16
            int r2 = (r14 > r10 ? 1 : (r14 == r10 ? 0 : -1))
            if (r2 == 0) goto Lc8
            int r2 = r9 + 64
            int r3 = r12.f3294f
            int r2 = r2 + r3
            java.lang.Integer r3 = new java.lang.Integer
            r3.<init>(r2)
            r0.f3289i = r8
            r0.f3285e = r4
            r0.f3286f = r9
            r2 = 3
            r0.f3288h = r2
            r8.b(r3, r0)
            return r1
        Lc8:
            r2 = 3
        Lc9:
            int r9 = r9 + r13
            goto La5
        Lcb:
            q2.y r1 = p064q2.y.f10150a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: T.m.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
