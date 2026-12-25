package p065r;

import D2.e;
import E2.w;
import p054o0.A;
import p054o0.i;
import p064q2.y;
import p079u2.d;
import w2.h;

/* JADX INFO: renamed from: r.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0749z extends h implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public i f10540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10542g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f10543h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ w f10544i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ w f10545j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0749z(w wVar, w wVar2, d dVar) {
        super(2, dVar);
        this.f10544i = wVar;
        this.f10545j = wVar2;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        C0749z c0749z = new C0749z(this.f10544i, this.f10545j, dVar);
        c0749z.f10543h = obj;
        return c0749z;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0749z) create((A) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0059  */
    /* JADX WARN: Code duplicated, block: B:20:0x0066 A[LOOP:2: B:16:0x0057->B:20:0x0066, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:70:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x006a A[EDGE_INSN: B:71:0x006a->B:22:0x006a BREAK  A[LOOP:2: B:16:0x0057->B:20:0x0066], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00a4 -> B:35:0x00a7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // w2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            r16 = this;
            r0 = r16
            v2.a r1 = p083v2.a.f12117d
            int r2 = r0.f10542g
            r3 = 1
            r4 = 2
            r5 = 0
            if (r2 == 0) goto L32
            if (r2 == r3) goto L26
            if (r2 != r4) goto L1e
            int r2 = r0.f10541f
            o0.i r7 = r0.f10540e
            java.lang.Object r8 = r0.f10543h
            o0.A r8 = (p054o0.A) r8
            p064q2.a.e(r17)
            r5 = r17
            goto La7
        L1e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L26:
            int r2 = r0.f10541f
            java.lang.Object r7 = r0.f10543h
            o0.A r7 = (p054o0.A) r7
            p064q2.a.e(r17)
            r8 = r17
            goto L4e
        L32:
            p064q2.a.e(r17)
            java.lang.Object r2 = r0.f10543h
            o0.A r2 = (p054o0.A) r2
            r7 = r2
            r2 = 0
        L3b:
            if (r2 != 0) goto L123
            o0.j r8 = p054o0.j.f9474e
            r0.f10543h = r7
            r0.f10540e = r5
            r0.f10541f = r2
            r0.f10542g = r3
            java.lang.Object r8 = r7.c(r8, r0)
            if (r8 != r1) goto L4e
            return r1
        L4e:
            o0.i r8 = (p054o0.i) r8
            java.lang.Object r9 = r8.f9470a
            int r10 = r9.size()
            r11 = 0
        L57:
            if (r11 >= r10) goto L69
            java.lang.Object r12 = r9.get(r11)
            o0.s r12 = (p054o0.s) r12
            boolean r12 = p054o0.q.c(r12)
            if (r12 != 0) goto L66
            goto L6a
        L66:
            int r11 = r11 + 1
            goto L57
        L69:
            r2 = r3
        L6a:
            java.lang.Object r9 = r8.f9470a
            int r10 = r9.size()
            r11 = 0
        L71:
            if (r11 >= r10) goto L93
            java.lang.Object r12 = r9.get(r11)
            o0.s r12 = (p054o0.s) r12
            boolean r13 = r12.b()
            if (r13 != 0) goto L92
            o0.C r13 = r7.f9434h
            long r13 = r13.f9446z
            long r5 = r7.i()
            boolean r5 = p054o0.q.g(r12, r13, r5)
            if (r5 == 0) goto L8e
            goto L92
        L8e:
            int r11 = r11 + 1
            r5 = 0
            goto L71
        L92:
            r2 = r3
        L93:
            o0.j r5 = p054o0.j.f9475f
            r0.f10543h = r7
            r0.f10540e = r8
            r0.f10541f = r2
            r0.f10542g = r4
            java.lang.Object r5 = r7.c(r5, r0)
            if (r5 != r1) goto La4
            return r1
        La4:
            r15 = r8
            r8 = r7
            r7 = r15
        La7:
            o0.i r5 = (p054o0.i) r5
            java.lang.Object r5 = r5.f9470a
            int r6 = r5.size()
            r9 = 0
        Lb0:
            if (r9 >= r6) goto Lc3
            java.lang.Object r10 = r5.get(r9)
            o0.s r10 = (p054o0.s) r10
            boolean r10 = r10.b()
            if (r10 == 0) goto Lc0
            r2 = r3
            goto Lc3
        Lc0:
            int r9 = r9 + 1
            goto Lb0
        Lc3:
            E2.w r5 = r0.f10544i
            java.lang.Object r6 = r5.f881d
            o0.s r6 = (p054o0.s) r6
            long r9 = r6.f9488a
            boolean r6 = p065r.F.f(r7, r9)
            E2.w r9 = r0.f10545j
            java.lang.Object r7 = r7.f9470a
            if (r6 == 0) goto Lfa
            int r6 = r7.size()
            r10 = 0
        Lda:
            if (r10 >= r6) goto Leb
            java.lang.Object r11 = r7.get(r10)
            r12 = r11
            o0.s r12 = (p054o0.s) r12
            boolean r12 = r12.f9491d
            if (r12 == 0) goto Le8
            goto Lec
        Le8:
            int r10 = r10 + 1
            goto Lda
        Leb:
            r11 = 0
        Lec:
            o0.s r11 = (p054o0.s) r11
            if (r11 == 0) goto Lf5
            r5.f881d = r11
            r9.f881d = r11
            goto L11f
        Lf5:
            r2 = r3
            r7 = r8
        Lf7:
            r5 = 0
            goto L3b
        Lfa:
            int r6 = r7.size()
            r10 = 0
        Lff:
            if (r10 >= r6) goto L11c
            java.lang.Object r11 = r7.get(r10)
            r12 = r11
            o0.s r12 = (p054o0.s) r12
            long r12 = r12.f9488a
            java.lang.Object r14 = r5.f881d
            o0.s r14 = (p054o0.s) r14
            long r3 = r14.f9488a
            boolean r3 = p054o0.r.a(r12, r3)
            if (r3 == 0) goto L117
            goto L11d
        L117:
            int r10 = r10 + 1
            r3 = 1
            r4 = 2
            goto Lff
        L11c:
            r11 = 0
        L11d:
            r9.f881d = r11
        L11f:
            r7 = r8
            r3 = 1
            r4 = 2
            goto Lf7
        L123:
            q2.y r1 = p064q2.y.f10150a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p065r.C0749z.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
