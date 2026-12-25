package p094z;

import D2.e;
import p054o0.A;
import p054o0.j;
import p054o0.s;
import p064q2.y;
import p079u2.d;
import w2.h;

/* JADX INFO: loaded from: classes.dex */
public final class a extends h implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public s f12704e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public j f12705f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12706g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f12707h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c f12708i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, d dVar) {
        super(2, dVar);
        this.f12708i = cVar;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        a aVar = new a(this.f12708i, dVar);
        aVar.f12707h = obj;
        return aVar;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((a) create((A) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:56:0x0106  */
    /* JADX WARN: Code duplicated, block: B:58:0x0117  */
    /* JADX WARN: Code duplicated, block: B:59:0x0119  */
    /* JADX WARN: Code duplicated, block: B:85:0x0190  */
    /* JADX WARN: Code duplicated, block: B:92:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x00f6 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r6v22, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00c6 -> B:41:0x00c9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x0156 -> B:69:0x0159). Please report as a decompilation issue!!! */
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
            int r2 = r0.f12706g
            z.c r3 = r0.f12708i
            q2.y r4 = p064q2.y.f10150a
            o0.j r5 = p054o0.j.f9473d
            r6 = 1
            r7 = 2
            r9 = 3
            if (r2 == 0) goto L47
            if (r2 == r6) goto L3d
            if (r2 == r7) goto L2e
            if (r2 != r9) goto L26
            o0.s r2 = r0.f12704e
            java.lang.Object r3 = r0.f12707h
            o0.A r3 = (p054o0.A) r3
            p064q2.a.e(r19)
            r6 = r19
            r8 = r9
            r7 = 0
            goto L159
        L26:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L2e:
            o0.j r2 = r0.f12705f
            o0.s r6 = r0.f12704e
            java.lang.Object r11 = r0.f12707h
            o0.A r11 = (p054o0.A) r11
            p064q2.a.e(r19)
            r8 = r19
            goto Lc9
        L3d:
            java.lang.Object r2 = r0.f12707h
            o0.A r2 = (p054o0.A) r2
            p064q2.a.e(r19)
            r11 = r19
            goto L59
        L47:
            p064q2.a.e(r19)
            java.lang.Object r2 = r0.f12707h
            o0.A r2 = (p054o0.A) r2
            r0.f12707h = r2
            r0.f12706g = r6
            java.lang.Object r11 = p065r.V0.b(r2, r6, r5, r0)
            if (r11 != r1) goto L59
            return r1
        L59:
            o0.s r11 = (p054o0.s) r11
            int r12 = r11.f9496i
            boolean r12 = p054o0.q.e(r12, r9)
            if (r12 != 0) goto L6e
            r12 = 4
            int r13 = r11.f9496i
            boolean r12 = p054o0.q.e(r13, r12)
            if (r12 == 0) goto L6d
            goto L6e
        L6d:
            return r4
        L6e:
            long r12 = r11.f9490c
            float r14 = p005b0.c.d(r12)
            r15 = 0
            int r14 = (r14 > r15 ? 1 : (r14 == r15 ? 0 : -1))
            if (r14 < 0) goto La8
            float r14 = p005b0.c.d(r12)
            o0.C r6 = r2.f9434h
            long r8 = r6.f9446z
            r6 = 32
            long r8 = r8 >> r6
            int r6 = (int) r8
            float r6 = (float) r6
            int r6 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
            if (r6 >= 0) goto La8
            float r6 = p005b0.c.e(r12)
            int r6 = (r6 > r15 ? 1 : (r6 == r15 ? 0 : -1))
            if (r6 < 0) goto La8
            float r6 = p005b0.c.e(r12)
            o0.C r8 = r2.f9434h
            long r8 = r8.f9446z
            r12 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r8 = r8 & r12
            int r8 = (int) r8
            float r8 = (float) r8
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 >= 0) goto La8
            r6 = 1
            goto La9
        La8:
            r6 = 0
        La9:
            boolean r8 = r3.f12713t
            if (r8 != 0) goto Lb3
            if (r6 == 0) goto Lb0
            goto Lb3
        Lb0:
            o0.j r6 = p054o0.j.f9474e
            goto Lb4
        Lb3:
            r6 = r5
        Lb4:
            r17 = r11
            r11 = r2
            r2 = r6
            r6 = r17
        Lba:
            r0.f12707h = r11
            r0.f12704e = r6
            r0.f12705f = r2
            r0.f12706g = r7
            java.lang.Object r8 = r11.c(r2, r0)
            if (r8 != r1) goto Lc9
            return r1
        Lc9:
            o0.i r8 = (p054o0.i) r8
            java.lang.Object r8 = r8.f9470a
            int r9 = r8.size()
            r12 = 0
        Ld2:
            if (r12 >= r9) goto Lfe
            java.lang.Object r13 = r8.get(r12)
            r14 = r13
            o0.s r14 = (p054o0.s) r14
            boolean r15 = r14.b()
            r16 = r8
            if (r15 != 0) goto Lf4
            long r7 = r6.f9488a
            r19 = r11
            long r10 = r14.f9488a
            boolean r7 = p054o0.r.a(r10, r7)
            if (r7 == 0) goto Lf6
            boolean r7 = r14.f9491d
            if (r7 == 0) goto Lf6
            goto L101
        Lf4:
            r19 = r11
        Lf6:
            int r12 = r12 + 1
            r11 = r19
            r8 = r16
            r7 = 2
            goto Ld2
        Lfe:
            r19 = r11
            r13 = 0
        L101:
            o0.s r13 = (p054o0.s) r13
            if (r13 != 0) goto L106
            goto L117
        L106:
            long r7 = r6.f9489b
            long r9 = r13.f9489b
            long r9 = r9 - r7
            v0.N0 r7 = r19.j()
            long r7 = r7.c()
            int r7 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r7 < 0) goto L119
        L117:
            r13 = 0
            goto L131
        L119:
            long r7 = r13.f9490c
            long r9 = r6.f9490c
            long r7 = p005b0.c.g(r7, r9)
            float r7 = p005b0.c.c(r7)
            v0.N0 r8 = r19.j()
            float r8 = r8.e()
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r7 <= 0) goto L190
        L131:
            if (r13 == 0) goto L18f
            D2.a r2 = r3.f12712s
            java.lang.Object r2 = r2.a()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L142
            goto L18f
        L142:
            r13.a()
            r3 = r19
            r2 = r6
        L148:
            r0.f12707h = r3
            r0.f12704e = r2
            r7 = 0
            r0.f12705f = r7
            r8 = 3
            r0.f12706g = r8
            java.lang.Object r6 = r3.c(r5, r0)
            if (r6 != r1) goto L159
            return r1
        L159:
            o0.i r6 = (p054o0.i) r6
            java.lang.Object r6 = r6.f9470a
            int r9 = r6.size()
            r10 = 0
        L162:
            if (r10 >= r9) goto L185
            java.lang.Object r11 = r6.get(r10)
            r12 = r11
            o0.s r12 = (p054o0.s) r12
            boolean r13 = r12.b()
            if (r13 != 0) goto L180
            long r13 = r2.f9488a
            long r7 = r12.f9488a
            boolean r7 = p054o0.r.a(r7, r13)
            if (r7 == 0) goto L180
            boolean r7 = r12.f9491d
            if (r7 == 0) goto L180
            goto L186
        L180:
            int r10 = r10 + 1
            r7 = 0
            r8 = 3
            goto L162
        L185:
            r11 = 0
        L186:
            o0.s r11 = (p054o0.s) r11
            if (r11 != 0) goto L18b
            return r4
        L18b:
            r11.a()
            goto L148
        L18f:
            return r4
        L190:
            r11 = r19
            r7 = 2
            goto Lba
        */
        throw new UnsupportedOperationException("Method not decompiled: p094z.a.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
