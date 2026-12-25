package p065r;

import D2.c;
import D2.e;
import D2.f;
import E2.m;
import E2.v;
import n3.a;
import p054o0.A;
import p054o0.s;
import p064q2.y;
import p079u2.d;
import w2.h;

/* JADX INFO: loaded from: classes.dex */
public final class B extends h implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f10177e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f10178f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f10179g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public v f10180h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f10181i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public s f10182j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f10183k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f10184l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f10185m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f10186n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ m f10187o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ v f10188p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ T f10189q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ m f10190r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ e f10191s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ D2.a f10192t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ m f10193u;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: D2.a */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: D2.f */
    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: D2.c */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public B(D2.a aVar, v vVar, T t4, f fVar, e eVar, D2.a aVar2, c cVar, d dVar) {
        super(2, dVar);
        this.f10187o = (m) aVar;
        this.f10188p = vVar;
        this.f10189q = t4;
        this.f10190r = (m) fVar;
        this.f10191s = eVar;
        this.f10192t = aVar2;
        this.f10193u = (m) cVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [D2.a, E2.m] */
    /* JADX WARN: Type inference failed for: r4v0, types: [D2.f, E2.m] */
    /* JADX WARN: Type inference failed for: r7v0, types: [D2.c, E2.m] */
    @Override // w2.a
    public final d create(Object obj, d dVar) {
        D2.a aVar = this.f10192t;
        ?? r7 = this.f10193u;
        B b4 = new B(this.f10187o, this.f10188p, this.f10189q, this.f10190r, this.f10191s, aVar, r7, dVar);
        b4.f10186n = obj;
        return b4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((B) create((A) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:132:0x0306  */
    /* JADX WARN: Code duplicated, block: B:133:0x030c  */
    /* JADX WARN: Code duplicated, block: B:142:0x016a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x014f  */
    /* JADX WARN: Code duplicated, block: B:40:0x016d A[LOOP:2: B:36:0x014d->B:40:0x016d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:83:0x0226  */
    /* JADX WARN: Code duplicated, block: B:85:0x024a  */
    /* JADX WARN: Code duplicated, block: B:86:0x024d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0275 A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r1v2, types: [D2.c, E2.m] */
    /* JADX WARN: Type inference failed for: r23v1 */
    /* JADX WARN: Type inference failed for: r2v7, types: [D2.f, E2.m] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v0, types: [D2.a, E2.m] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0105 -> B:76:0x020d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0110 -> B:32:0x0129). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x01b6 -> B:68:0x01d8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x01d4 -> B:68:0x01d8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x01ff -> B:73:0x0204). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:89:0x0273 -> B:91:0x0276). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // w2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            r22 = this;
            r0 = r22
            v2.a r1 = p083v2.a.f12117d
            int r2 = r0.f10185m
            E2.v r3 = r0.f10188p
            o0.j r4 = p054o0.j.f9474e
            r5 = 2
            r6 = 1
            r.T r7 = r0.f10189q
            r10 = 5
            r11 = 4
            r12 = 3
            r13 = 0
            if (r2 == 0) goto Lb6
            if (r2 == r6) goto Lac
            if (r2 == r5) goto L9a
            if (r2 == r12) goto L71
            if (r2 == r11) goto L43
            if (r2 != r10) goto L3b
            E2.v r2 = r0.f10180h
            java.lang.Object r3 = r0.f10179g
            o0.A r3 = (p054o0.A) r3
            java.lang.Object r5 = r0.f10178f
            r.T r5 = (p065r.T) r5
            java.lang.Object r7 = r0.f10177e
            D2.e r7 = (D2.e) r7
            java.lang.Object r8 = r0.f10186n
            o0.A r8 = (p054o0.A) r8
            p064q2.a.e(r23)
            r9 = r23
            r6 = r4
            r4 = r5
            r5 = r10
            r14 = 0
            goto L276
        L3b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L43:
            float r2 = r0.f10184l
            o0.s r5 = r0.f10182j
            n3.a r15 = r0.f10181i
            E2.v r10 = r0.f10180h
            java.lang.Object r11 = r0.f10179g
            E2.v r11 = (E2.v) r11
            java.lang.Object r12 = r0.f10178f
            o0.A r12 = (p054o0.A) r12
            java.lang.Object r14 = r0.f10177e
            o0.s r14 = (p054o0.s) r14
            java.lang.Object r8 = r0.f10186n
            o0.A r8 = (p054o0.A) r8
            p064q2.a.e(r23)
            r19 = r4
            r17 = r7
            r9 = r12
            r6 = 4
            r7 = r3
            r12 = r11
            r3 = r14
            r11 = r15
            r13 = 0
            r20 = r10
            r10 = r8
            r8 = r20
            goto L204
        L71:
            float r2 = r0.f10184l
            n3.a r5 = r0.f10181i
            E2.v r8 = r0.f10180h
            java.lang.Object r9 = r0.f10179g
            E2.v r9 = (E2.v) r9
            java.lang.Object r10 = r0.f10178f
            o0.A r10 = (p054o0.A) r10
            java.lang.Object r11 = r0.f10177e
            o0.s r11 = (p054o0.s) r11
            java.lang.Object r12 = r0.f10186n
            o0.A r12 = (p054o0.A) r12
            p064q2.a.e(r23)
            r15 = r23
            r14 = 3
            r20 = r11
            r11 = r5
            r5 = r20
            r21 = r12
            r12 = r9
            r9 = r10
            r10 = r21
            goto L144
        L9a:
            boolean r2 = r0.f10183k
            java.lang.Object r5 = r0.f10177e
            o0.s r5 = (p054o0.s) r5
            java.lang.Object r8 = r0.f10186n
            o0.A r8 = (p054o0.A) r8
            p064q2.a.e(r23)
            r9 = r8
            r8 = r5
            r5 = r23
            goto Lf1
        Lac:
            java.lang.Object r2 = r0.f10186n
            o0.A r2 = (p054o0.A) r2
            p064q2.a.e(r23)
            r8 = r23
            goto Lca
        Lb6:
            p064q2.a.e(r23)
            java.lang.Object r2 = r0.f10186n
            o0.A r2 = (p054o0.A) r2
            o0.j r8 = p054o0.j.f9473d
            r0.f10186n = r2
            r0.f10185m = r6
            java.lang.Object r8 = p065r.V0.b(r2, r13, r8, r0)
            if (r8 != r1) goto Lca
            return r1
        Lca:
            o0.s r8 = (p054o0.s) r8
            E2.m r9 = r0.f10187o
            java.lang.Object r9 = r9.a()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 != 0) goto Ldd
            r8.a()
        Ldd:
            r0.f10186n = r2
            r0.f10177e = r8
            r0.f10183k = r9
            r0.f10185m = r5
            java.lang.Object r5 = p065r.V0.c(r2, r0, r5)
            if (r5 != r1) goto Lec
            return r1
        Lec:
            r20 = r9
            r9 = r2
            r2 = r20
        Lf1:
            o0.s r5 = (p054o0.s) r5
            r10 = 0
            r3.f880d = r10
            if (r2 == 0) goto L21f
        Lf9:
            long r10 = r5.f9488a
            o0.C r2 = r9.f9434h
            o0.i r2 = r2.f9442v
            boolean r2 = p065r.F.f(r2, r10)
            if (r2 == 0) goto L110
            r19 = r4
            r17 = r7
            r6 = 4
            r8 = 0
            r13 = 0
            r7 = r3
            goto L20d
        L110:
            v0.N0 r2 = r9.j()
            int r8 = r5.f9496i
            float r2 = p065r.F.g(r2, r8)
            E2.v r8 = new E2.v
            r8.<init>()
            r8.f880d = r10
            n3.a r10 = new n3.a
            r10.<init>(r7)
            r12 = r3
            r11 = r10
            r10 = r9
        L129:
            r0.f10186n = r10
            r0.f10177e = r5
            r0.f10178f = r9
            r0.f10179g = r12
            r0.f10180h = r8
            r0.f10181i = r11
            r14 = 0
            r0.f10182j = r14
            r0.f10184l = r2
            r14 = 3
            r0.f10185m = r14
            java.lang.Object r15 = r9.c(r4, r0)
            if (r15 != r1) goto L144
            return r1
        L144:
            o0.i r15 = (p054o0.i) r15
            java.lang.Object r14 = r15.f9470a
            int r13 = r14.size()
            r6 = 0
        L14d:
            if (r6 >= r13) goto L179
            java.lang.Object r16 = r14.get(r6)
            r17 = r7
            r7 = r16
            o0.s r7 = (p054o0.s) r7
            r18 = r13
            r23 = r14
            long r13 = r7.f9488a
            r7 = r3
            r19 = r4
            long r3 = r8.f880d
            boolean r3 = p054o0.r.a(r13, r3)
            if (r3 == 0) goto L16d
            r14 = r16
            goto L17f
        L16d:
            int r6 = r6 + 1
            r14 = r23
            r3 = r7
            r7 = r17
            r13 = r18
            r4 = r19
            goto L14d
        L179:
            r19 = r4
            r17 = r7
            r7 = r3
            r14 = 0
        L17f:
            r3 = r14
            o0.s r3 = (p054o0.s) r3
            if (r3 != 0) goto L18b
        L184:
            r9 = r10
            r6 = 4
            r8 = 0
        L187:
            r13 = 0
            goto L20d
        L18b:
            boolean r4 = r3.b()
            if (r4 == 0) goto L192
            goto L184
        L192:
            boolean r4 = p054o0.q.c(r3)
            if (r4 == 0) goto L1bd
            java.lang.Object r3 = r15.f9470a
            int r4 = r3.size()
            r6 = 0
        L19f:
            if (r6 >= r4) goto L1b0
            java.lang.Object r14 = r3.get(r6)
            r13 = r14
            o0.s r13 = (p054o0.s) r13
            boolean r13 = r13.f9491d
            if (r13 == 0) goto L1ad
            goto L1b1
        L1ad:
            int r6 = r6 + 1
            goto L19f
        L1b0:
            r14 = 0
        L1b1:
            o0.s r14 = (p054o0.s) r14
            if (r14 != 0) goto L1b6
            goto L184
        L1b6:
            long r3 = r14.f9488a
            r8.f880d = r3
            r13 = 0
            goto L1d8
        L1bd:
            b0.c r4 = r11.a(r3, r2)
            if (r4 == 0) goto L1e1
            r3.a()
            long r13 = r4.f7060a
            r12.f880d = r13
            boolean r4 = r3.b()
            if (r4 == 0) goto L1d4
            r8 = r3
            r9 = r10
            r6 = 4
            goto L187
        L1d4:
            r13 = 0
            r11.f9137a = r13
        L1d8:
            r3 = r7
            r7 = r17
            r4 = r19
            r6 = 1
            r13 = 0
            goto L129
        L1e1:
            r13 = 0
            o0.j r4 = p054o0.j.f9475f
            r0.f10186n = r10
            r0.f10177e = r5
            r0.f10178f = r9
            r0.f10179g = r12
            r0.f10180h = r8
            r0.f10181i = r11
            r0.f10182j = r3
            r0.f10184l = r2
            r6 = 4
            r0.f10185m = r6
            java.lang.Object r4 = r9.c(r4, r0)
            if (r4 != r1) goto L1ff
            return r1
        L1ff:
            r20 = r5
            r5 = r3
            r3 = r20
        L204:
            boolean r4 = r5.b()
            r5 = r3
            if (r4 == 0) goto L1d8
            r9 = r10
            r8 = 0
        L20d:
            if (r8 == 0) goto L224
            boolean r2 = r8.b()
            if (r2 == 0) goto L216
            goto L224
        L216:
            r3 = r7
            r7 = r17
            r4 = r19
            r6 = 1
            r13 = 0
            goto Lf9
        L21f:
            r19 = r4
            r17 = r7
            r7 = r3
        L224:
            if (r8 == 0) goto L32a
            long r2 = r7.f880d
            b0.c r4 = new b0.c
            r4.<init>(r2)
            E2.m r2 = r0.f10190r
            r2.b(r5, r8, r4)
            long r2 = r7.f880d
            b0.c r4 = new b0.c
            r4.<init>(r2)
            D2.e r2 = r0.f10191s
            r2.invoke(r8, r4)
            o0.C r3 = r9.f9434h
            o0.i r3 = r3.f9442v
            long r4 = r8.f9488a
            boolean r3 = p065r.F.f(r3, r4)
            if (r3 == 0) goto L24d
        L24a:
            r14 = 0
            goto L304
        L24d:
            r7 = r17
        L24f:
            E2.v r3 = new E2.v
            r3.<init>()
            r3.f880d = r4
            r4 = r7
            r8 = r9
            r7 = r2
            r2 = r3
            r3 = r8
        L25b:
            r0.f10186n = r8
            r0.f10177e = r7
            r0.f10178f = r4
            r0.f10179g = r3
            r0.f10180h = r2
            r14 = 0
            r0.f10181i = r14
            r0.f10182j = r14
            r5 = 5
            r0.f10185m = r5
            r6 = r19
            java.lang.Object r9 = r3.c(r6, r0)
            if (r9 != r1) goto L276
            return r1
        L276:
            o0.i r9 = (p054o0.i) r9
            java.lang.Object r10 = r9.f9470a
            int r11 = r10.size()
            r12 = 0
        L27f:
            if (r12 >= r11) goto L29d
            java.lang.Object r13 = r10.get(r12)
            r15 = r13
            o0.s r15 = (p054o0.s) r15
            r19 = r6
            long r5 = r15.f9488a
            long r14 = r2.f880d
            boolean r5 = p054o0.r.a(r5, r14)
            if (r5 == 0) goto L296
            r14 = r13
            goto L2a0
        L296:
            int r12 = r12 + 1
            r6 = r19
            r5 = 5
            r14 = 0
            goto L27f
        L29d:
            r19 = r6
            r14 = 0
        L2a0:
            o0.s r14 = (p054o0.s) r14
            if (r14 != 0) goto L2a7
            r5 = 1
            r14 = 0
            goto L2f2
        L2a7:
            boolean r5 = p054o0.q.c(r14)
            if (r5 == 0) goto L2d2
            java.lang.Object r5 = r9.f9470a
            int r6 = r5.size()
            r9 = 0
        L2b4:
            if (r9 >= r6) goto L2c5
            java.lang.Object r10 = r5.get(r9)
            r11 = r10
            o0.s r11 = (p054o0.s) r11
            boolean r11 = r11.f9491d
            if (r11 == 0) goto L2c2
            goto L2c6
        L2c2:
            int r9 = r9 + 1
            goto L2b4
        L2c5:
            r10 = 0
        L2c6:
            o0.s r10 = (p054o0.s) r10
            if (r10 != 0) goto L2cc
            r5 = 1
            goto L2f2
        L2cc:
            long r5 = r10.f9488a
            r2.f880d = r5
            r5 = 1
            goto L25b
        L2d2:
            r5 = 1
            long r9 = p054o0.q.i(r14, r5)
            if (r4 != 0) goto L2de
            float r6 = p005b0.c.c(r9)
            goto L2eb
        L2de:
            r.T r6 = p065r.T.f10318d
            if (r4 != r6) goto L2e7
            float r6 = p005b0.c.e(r9)
            goto L2eb
        L2e7:
            float r6 = p005b0.c.d(r9)
        L2eb:
            r9 = 0
            int r6 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r6 != 0) goto L2f2
            goto L25b
        L2f2:
            if (r14 != 0) goto L2f6
            goto L24a
        L2f6:
            boolean r2 = r14.b()
            if (r2 == 0) goto L2fe
            goto L24a
        L2fe:
            boolean r2 = p054o0.q.c(r14)
            if (r2 == 0) goto L312
        L304:
            if (r14 != 0) goto L30c
            D2.a r1 = r0.f10192t
            r1.a()
            goto L32a
        L30c:
            E2.m r1 = r0.f10193u
            r1.invoke(r14)
            goto L32a
        L312:
            r2 = 0
            long r9 = p054o0.q.i(r14, r2)
            b0.c r3 = new b0.c
            r3.<init>(r9)
            r7.invoke(r14, r3)
            r14.a()
            long r9 = r14.f9488a
            r2 = r7
            r7 = r4
            r4 = r9
            r9 = r8
            goto L24f
        L32a:
            q2.y r1 = p064q2.y.f10150a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p065r.B.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
