package p065r;

import D2.e;
import E2.w;
import p054o0.A;
import p054o0.i;
import p054o0.k;
import p054o0.q;
import p054o0.r;
import p054o0.s;
import p081v0.N0;
import p083v2.a;
import w2.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f10224a = ((float) 0.125d) / 18;

    /* JADX WARN: Code duplicated, block: B:24:0x0070  */
    /* JADX WARN: Code duplicated, block: B:27:0x0082 A[LOOP:0: B:23:0x006e->B:27:0x0082, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x0086 A[EDGE_INSN: B:54:0x0086->B:29:0x0086 BREAK  A[LOOP:0: B:23:0x006e->B:27:0x0082], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x005f -> B:22:0x0064). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(p054o0.A r17, long r18, w2.c r20) {
        /*
            r0 = r18
            r2 = r20
            boolean r3 = r2 instanceof p065r.C0743w
            if (r3 == 0) goto L17
            r3 = r2
            r.w r3 = (p065r.C0743w) r3
            int r4 = r3.f10508g
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L17
            int r4 = r4 - r5
            r3.f10508g = r4
            goto L1c
        L17:
            r.w r3 = new r.w
            r3.<init>(r2)
        L1c:
            java.lang.Object r2 = r3.f10507f
            v2.a r4 = p083v2.a.f12117d
            int r5 = r3.f10508g
            r6 = 1
            r7 = 0
            if (r5 == 0) goto L38
            if (r5 != r6) goto L30
            E2.v r0 = r3.f10506e
            o0.A r1 = r3.f10505d
            p064q2.a.e(r2)
            goto L64
        L30:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L38:
            p064q2.a.e(r2)
            r2 = r17
            o0.C r5 = r2.f9434h
            o0.i r5 = r5.f9442v
            boolean r5 = f(r5, r0)
            if (r5 == 0) goto L48
            return r7
        L48:
            E2.v r5 = new E2.v
            r5.<init>()
            r5.f880d = r0
            r0 = r5
        L50:
            r3.f10505d = r2
            r3.f10506e = r0
            r3.f10508g = r6
            o0.j r1 = p054o0.j.f9474e
            java.lang.Object r1 = r2.c(r1, r3)
            if (r1 != r4) goto L5f
            return r4
        L5f:
            r16 = r2
            r2 = r1
            r1 = r16
        L64:
            o0.i r2 = (p054o0.i) r2
            java.lang.Object r5 = r2.f9470a
            int r8 = r5.size()
            r9 = 0
            r10 = r9
        L6e:
            if (r10 >= r8) goto L85
            java.lang.Object r11 = r5.get(r10)
            r12 = r11
            o0.s r12 = (p054o0.s) r12
            long r12 = r12.f9488a
            long r14 = r0.f880d
            boolean r12 = p054o0.r.a(r12, r14)
            if (r12 == 0) goto L82
            goto L86
        L82:
            int r10 = r10 + 1
            goto L6e
        L85:
            r11 = r7
        L86:
            o0.s r11 = (p054o0.s) r11
            if (r11 != 0) goto L8c
            r11 = r7
            goto Lc0
        L8c:
            boolean r5 = p054o0.q.c(r11)
            if (r5 == 0) goto Lb4
            java.lang.Object r2 = r2.f9470a
            int r5 = r2.size()
        L98:
            if (r9 >= r5) goto La9
            java.lang.Object r8 = r2.get(r9)
            r10 = r8
            o0.s r10 = (p054o0.s) r10
            boolean r10 = r10.f9491d
            if (r10 == 0) goto La6
            goto Laa
        La6:
            int r9 = r9 + 1
            goto L98
        La9:
            r8 = r7
        Laa:
            o0.s r8 = (p054o0.s) r8
            if (r8 != 0) goto Laf
            goto Lc0
        Laf:
            long r8 = r8.f9488a
            r0.f880d = r8
            goto Lca
        Lb4:
            long r8 = p054o0.q.i(r11, r6)
            r12 = 0
            boolean r2 = p005b0.c.b(r8, r12)
            if (r2 != 0) goto Lca
        Lc0:
            if (r11 == 0) goto Lc9
            boolean r0 = r11.b()
            if (r0 != 0) goto Lc9
            r7 = r11
        Lc9:
            return r7
        Lca:
            r2 = r1
            goto L50
        */
        throw new UnsupportedOperationException("Method not decompiled: p065r.F.a(o0.A, long, w2.c):java.lang.Object");
    }

    /* JADX DEBUG: Duplicate block (B:55:0x011c) to fix multi-entry loop: BACK_EDGE: B:55:0x011c -> B:20:0x0088 */
    /* JADX WARN: Code duplicated, block: B:25:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:28:0x00bd A[LOOP:0: B:24:0x00a8->B:28:0x00bd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00c4 A[EDGE_INSN: B:67:0x00c4->B:30:0x00c4 BREAK  A[LOOP:0: B:24:0x00a8->B:28:0x00bd], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x0139 -> B:60:0x013d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(p054o0.A r17, long r18, int r20, D0.C0042a r21, w2.a r22) {
        /*
            r0 = r18
            r2 = r22
            boolean r3 = r2 instanceof p065r.C0745x
            if (r3 == 0) goto L17
            r3 = r2
            r.x r3 = (p065r.C0745x) r3
            int r4 = r3.f10526k
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L17
            int r4 = r4 - r5
            r3.f10526k = r4
            goto L1c
        L17:
            r.x r3 = new r.x
            r3.<init>(r2)
        L1c:
            java.lang.Object r2 = r3.f10525j
            v2.a r4 = p083v2.a.f12117d
            int r5 = r3.f10526k
            r6 = 1
            r7 = 2
            r8 = 0
            if (r5 == 0) goto L5c
            if (r5 == r6) goto L47
            if (r5 != r7) goto L3f
            float r0 = r3.f10524i
            o0.s r1 = r3.f10523h
            n3.a r5 = r3.f10522g
            E2.v r9 = r3.f10521f
            o0.A r10 = r3.f10520e
            D2.e r11 = r3.f10519d
            p064q2.a.e(r2)
            r2 = r9
            r9 = r0
            r0 = r11
            goto L13d
        L3f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L47:
            float r0 = r3.f10524i
            n3.a r1 = r3.f10522g
            E2.v r5 = r3.f10521f
            o0.A r9 = r3.f10520e
            D2.e r10 = r3.f10519d
            p064q2.a.e(r2)
            r16 = r9
            r9 = r0
            r0 = r10
            r10 = r5
            r5 = r16
            goto L9f
        L5c:
            p064q2.a.e(r2)
            r.T r2 = p065r.T.f10319e
            r5 = r17
            o0.C r9 = r5.f9434h
            o0.i r9 = r9.f9442v
            boolean r9 = f(r9, r0)
            if (r9 == 0) goto L6f
            goto L144
        L6f:
            v0.N0 r9 = r17.j()
            r10 = r20
            float r9 = g(r9, r10)
            E2.v r10 = new E2.v
            r10.<init>()
            r10.f880d = r0
            n3.a r0 = new n3.a
            r0.<init>(r2)
            r1 = r0
            r0 = r21
        L88:
            r3.f10519d = r0
            r3.f10520e = r5
            r3.f10521f = r10
            r3.f10522g = r1
            r3.f10523h = r8
            r3.f10524i = r9
            r3.f10526k = r6
            o0.j r2 = p054o0.j.f9474e
            java.lang.Object r2 = r5.c(r2, r3)
            if (r2 != r4) goto L9f
            return r4
        L9f:
            o0.i r2 = (p054o0.i) r2
            java.lang.Object r11 = r2.f9470a
            int r12 = r11.size()
            r14 = 0
        La8:
            if (r14 >= r12) goto Lc3
            java.lang.Object r15 = r11.get(r14)
            r6 = r15
            o0.s r6 = (p054o0.s) r6
            long r7 = r6.f9488a
            r6 = r14
            long r13 = r10.f880d
            boolean r7 = p054o0.r.a(r7, r13)
            if (r7 == 0) goto Lbd
            goto Lc4
        Lbd:
            int r14 = r6 + 1
            r6 = 1
            r7 = 2
            r8 = 0
            goto La8
        Lc3:
            r15 = 0
        Lc4:
            r6 = r15
            o0.s r6 = (p054o0.s) r6
            if (r6 != 0) goto Lcc
        Lc9:
            r8 = 0
            goto L144
        Lcc:
            boolean r7 = r6.b()
            if (r7 == 0) goto Ld3
            goto Lc9
        Ld3:
            boolean r7 = p054o0.q.c(r6)
            if (r7 == 0) goto Lfc
            java.lang.Object r2 = r2.f9470a
            int r6 = r2.size()
            r13 = 0
        Le0:
            if (r13 >= r6) goto Lf1
            java.lang.Object r7 = r2.get(r13)
            r8 = r7
            o0.s r8 = (p054o0.s) r8
            boolean r8 = r8.f9491d
            if (r8 == 0) goto Lee
            goto Lf2
        Lee:
            int r13 = r13 + 1
            goto Le0
        Lf1:
            r7 = 0
        Lf2:
            o0.s r7 = (p054o0.s) r7
            if (r7 != 0) goto Lf7
            goto Lc9
        Lf7:
            long r6 = r7.f9488a
            r10.f880d = r6
            goto L11c
        Lfc:
            b0.c r2 = r1.a(r6, r9)
            if (r2 == 0) goto L121
            long r7 = r2.f7060a
            float r2 = p005b0.c.d(r7)
            java.lang.Float r7 = new java.lang.Float
            r7.<init>(r2)
            r0.invoke(r6, r7)
            boolean r2 = r6.b()
            if (r2 == 0) goto L118
            r8 = r6
            goto L144
        L118:
            r6 = 0
            r1.f9137a = r6
        L11c:
            r6 = 1
            r7 = 2
            r8 = 0
            goto L88
        L121:
            o0.j r2 = p054o0.j.f9475f
            r3.f10519d = r0
            r3.f10520e = r5
            r3.f10521f = r10
            r3.f10522g = r1
            r3.f10523h = r6
            r3.f10524i = r9
            r7 = 2
            r3.f10526k = r7
            java.lang.Object r2 = r5.c(r2, r3)
            if (r2 != r4) goto L139
            return r4
        L139:
            r2 = r10
            r10 = r5
            r5 = r1
            r1 = r6
        L13d:
            boolean r1 = r1.b()
            if (r1 == 0) goto L145
            goto Lc9
        L144:
            return r8
        L145:
            r1 = r5
            r5 = r10
            r6 = 1
            r8 = 0
            r10 = r2
            goto L88
        */
        throw new UnsupportedOperationException("Method not decompiled: p065r.F.b(o0.A, long, int, D0.a, w2.a):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.Object, java.util.List] */
    public static final Object c(A a3, long j4, c cVar) {
        C0747y c0747y;
        Object obj;
        s sVar;
        w wVar;
        if (cVar instanceof C0747y) {
            c0747y = (C0747y) cVar;
            int i4 = c0747y.f10535g;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0747y.f10535g = i4 - Integer.MIN_VALUE;
            } else {
                c0747y = new C0747y(cVar);
            }
        } else {
            c0747y = new C0747y(cVar);
        }
        Object obj2 = c0747y.f10534f;
        Object obj3 = a.f12117d;
        int i5 = c0747y.f10535g;
        if (i5 == 0) {
            p064q2.a.e(obj2);
            if (f(a3.f9434h.f9442v, j4)) {
                return null;
            }
            ?? r12 = a3.f9434h.f9442v.f9470a;
            int size = r12.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size) {
                    obj = null;
                    break;
                }
                obj = r12.get(i6);
                if (r.a(((s) obj).f9488a, j4)) {
                    break;
                }
                i6++;
            }
            sVar = (s) obj;
            if (sVar == null) {
                return null;
            }
            w wVar2 = new w();
            w wVar3 = new w();
            wVar3.f881d = sVar;
            long jC = a3.j().c();
            try {
                e c0749z = new C0749z(wVar3, wVar2, null);
                c0747y.f10532d = sVar;
                c0747y.f10533e = wVar2;
                c0747y.f10535g = 1;
                if (a3.k(jC, c0749z, c0747y) == obj3) {
                    return obj3;
                }
                return null;
            } catch (k unused) {
                wVar = wVar2;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wVar = c0747y.f10533e;
            sVar = c0747y.f10532d;
            try {
                p064q2.a.e(obj2);
                return null;
            } catch (k unused2) {
            }
        }
        s sVar2 = (s) wVar.f881d;
        return sVar2 == null ? sVar : sVar2;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0044 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x004c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0052  */
    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0042 -> B:18:0x0045). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object d(p054o0.A r4, long r5, D2.c r7, w2.c r8) {
        /*
            boolean r0 = r8 instanceof p065r.D
            if (r0 == 0) goto L13
            r0 = r8
            r.D r0 = (p065r.D) r0
            int r1 = r0.f10209g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f10209g = r1
            goto L18
        L13:
            r.D r0 = new r.D
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f10208f
            v2.a r1 = p083v2.a.f12117d
            int r2 = r0.f10209g
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            D2.c r4 = r0.f10207e
            o0.A r5 = r0.f10206d
            p064q2.a.e(r8)
            r7 = r4
            r4 = r5
            goto L45
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            p064q2.a.e(r8)
        L38:
            r0.f10206d = r4
            r0.f10207e = r7
            r0.f10209g = r3
            java.lang.Object r8 = a(r4, r5, r0)
            if (r8 != r1) goto L45
            return r1
        L45:
            o0.s r8 = (p054o0.s) r8
            if (r8 != 0) goto L4c
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        L4c:
            boolean r5 = p054o0.q.c(r8)
            if (r5 == 0) goto L55
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
        L55:
            r7.invoke(r8)
            long r5 = r8.f9488a
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: p065r.F.d(o0.A, long, D2.c, w2.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x008a  */
    /* JADX WARN: Code duplicated, block: B:28:0x009f A[LOOP:0: B:24:0x0088->B:28:0x009f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:71:0x00a9 A[EDGE_INSN: B:71:0x00a9->B:30:0x00a9 BREAK  A[LOOP:0: B:24:0x0088->B:28:0x009f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0079 -> B:23:0x007f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object e(p054o0.A r18, long r19, A.J r21, w2.a r22) {
        /*
            r0 = r22
            boolean r1 = r0 instanceof p065r.E
            if (r1 == 0) goto L15
            r1 = r0
            r.E r1 = (p065r.E) r1
            int r2 = r1.f10217j
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f10217j = r2
            goto L1a
        L15:
            r.E r1 = new r.E
            r1.<init>(r0)
        L1a:
            java.lang.Object r0 = r1.f10216i
            v2.a r2 = p083v2.a.f12117d
            int r3 = r1.f10217j
            r4 = 1
            if (r3 == 0) goto L40
            if (r3 != r4) goto L38
            E2.v r3 = r1.f10215h
            o0.A r7 = r1.f10214g
            r.T r8 = r1.f10213f
            o0.A r9 = r1.f10212e
            D2.c r10 = r1.f10211d
            p064q2.a.e(r0)
            r16 = r9
            r9 = r3
            r3 = r16
            goto L7f
        L38:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L40:
            p064q2.a.e(r0)
            r.T r0 = p065r.T.f10319e
            r3 = r18
            o0.C r7 = r3.f9434h
            o0.i r7 = r7.f9442v
            r8 = r19
            boolean r7 = f(r7, r8)
            if (r7 == 0) goto L56
        L53:
            r6 = 0
            goto L10f
        L56:
            r7 = r1
            r1 = r0
            r0 = r21
        L5a:
            E2.v r10 = new E2.v
            r10.<init>()
            r10.f880d = r8
            r8 = r1
            r1 = r7
            r7 = r3
        L64:
            r1.f10211d = r0
            r1.f10212e = r3
            r1.f10213f = r8
            r1.f10214g = r7
            r1.f10215h = r10
            r1.f10217j = r4
            o0.j r9 = p054o0.j.f9474e
            java.lang.Object r9 = r7.c(r9, r1)
            if (r9 != r2) goto L79
            return r2
        L79:
            r16 = r10
            r10 = r0
            r0 = r9
            r9 = r16
        L7f:
            o0.i r0 = (p054o0.i) r0
            java.lang.Object r11 = r0.f9470a
            int r12 = r11.size()
            r13 = 0
        L88:
            if (r13 >= r12) goto La5
            java.lang.Object r14 = r11.get(r13)
            r15 = r14
            o0.s r15 = (p054o0.s) r15
            long r5 = r15.f9488a
            r18 = r1
            r15 = r2
            long r1 = r9.f880d
            boolean r1 = p054o0.r.a(r5, r1)
            if (r1 == 0) goto L9f
            goto La9
        L9f:
            int r13 = r13 + 1
            r1 = r18
            r2 = r15
            goto L88
        La5:
            r18 = r1
            r15 = r2
            r14 = 0
        La9:
            o0.s r14 = (p054o0.s) r14
            if (r14 != 0) goto Laf
            r14 = 0
            goto Lfc
        Laf:
            boolean r1 = p054o0.q.c(r14)
            if (r1 == 0) goto Ld8
            java.lang.Object r0 = r0.f9470a
            int r1 = r0.size()
            r2 = 0
        Lbc:
            if (r2 >= r1) goto Lcd
            java.lang.Object r5 = r0.get(r2)
            r6 = r5
            o0.s r6 = (p054o0.s) r6
            boolean r6 = r6.f9491d
            if (r6 == 0) goto Lca
            goto Lce
        Lca:
            int r2 = r2 + 1
            goto Lbc
        Lcd:
            r5 = 0
        Lce:
            o0.s r5 = (p054o0.s) r5
            if (r5 != 0) goto Ld3
            goto Lfc
        Ld3:
            long r0 = r5.f9488a
            r9.f880d = r0
            goto Lf5
        Ld8:
            long r0 = p054o0.q.i(r14, r4)
            if (r8 != 0) goto Le3
            float r0 = p005b0.c.c(r0)
            goto Lf0
        Le3:
            r.T r2 = p065r.T.f10318d
            if (r8 != r2) goto Lec
            float r0 = p005b0.c.e(r0)
            goto Lf0
        Lec:
            float r0 = p005b0.c.d(r0)
        Lf0:
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto Lfc
        Lf5:
            r1 = r18
            r0 = r10
            r2 = r15
            r10 = r9
            goto L64
        Lfc:
            if (r14 != 0) goto L100
            goto L53
        L100:
            boolean r0 = r14.b()
            if (r0 == 0) goto L108
            goto L53
        L108:
            boolean r0 = p054o0.q.c(r14)
            if (r0 == 0) goto L118
            r6 = r14
        L10f:
            if (r6 == 0) goto L112
            goto L113
        L112:
            r4 = 0
        L113:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            return r0
        L118:
            r10.invoke(r14)
            long r0 = r14.f9488a
            r7 = r18
            r2 = r15
            r16 = r0
            r1 = r8
            r8 = r16
            r0 = r10
            goto L5a
        */
        throw new UnsupportedOperationException("Method not decompiled: p065r.F.e(o0.A, long, A.J, w2.a):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, java.util.List] */
    public static final boolean f(i iVar, long j4) {
        Object obj;
        ?? r6 = iVar.f9470a;
        int size = r6.size();
        boolean z3 = false;
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                obj = null;
                break;
            }
            obj = r6.get(i4);
            if (r.a(((s) obj).f9488a, j4)) {
                break;
            }
            i4++;
        }
        s sVar = (s) obj;
        if (sVar != null && sVar.f9491d) {
            z3 = true;
        }
        return true ^ z3;
    }

    public static final float g(N0 n4, int i4) {
        return q.e(i4, 2) ? n4.d() * f10224a : n4.d();
    }
}
