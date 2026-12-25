package p065r;

import D2.e;
import E2.w;
import Q2.InterfaceC0178w;
import p064q2.y;
import p079u2.d;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class N extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public w f10277d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public w f10278e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10279f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f10280g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0727n0 f10281h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(C0727n0 c0727n0, d dVar) {
        super(2, dVar);
        this.f10281h = c0727n0;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        N n4 = new N(this.f10281h, dVar);
        n4.f10280g = obj;
        return n4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((N) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0058 A[PHI: r6
      0x0058: PHI (r6v8 Q2.w) = (r6v0 Q2.w), (r6v3 Q2.w), (r6v3 Q2.w), (r6v3 Q2.w), (r6v6 Q2.w), (r6v9 Q2.w) binds: [B:18:0x0050, B:48:0x00d8, B:50:0x00e5, B:44:0x00d1, B:30:0x0083, B:11:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x005e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0067  */
    /* JADX WARN: Code duplicated, block: B:25:0x0076 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0077  */
    /* JADX WARN: Code duplicated, block: B:28:0x007b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0085  */
    /* JADX WARN: Code duplicated, block: B:33:0x0096 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x0097  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00bf A[Catch: CancellationException -> 0x00d4, TryCatch #2 {CancellationException -> 0x00d4, blocks: (B:41:0x00b9, B:43:0x00bf, B:47:0x00d6, B:49:0x00da), top: B:61:0x00b9 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d6 A[Catch: CancellationException -> 0x00d4, TryCatch #2 {CancellationException -> 0x00d4, blocks: (B:41:0x00b9, B:43:0x00bf, B:47:0x00d6, B:49:0x00da), top: B:61:0x00b9 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00da A[Catch: CancellationException -> 0x00d4, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x00d4, blocks: (B:41:0x00b9, B:43:0x00bf, B:47:0x00d6, B:49:0x00da), top: B:61:0x00b9 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00e7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x00f6 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0083 -> B:19:0x0058). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00d1 -> B:19:0x0058). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00d8 -> B:19:0x0058). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00e5 -> B:19:0x0058). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x00f3 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:19:0x0058
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // w2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            v2.a r0 = p083v2.a.f12117d
            int r1 = r9.f10279f
            q2.y r2 = p064q2.y.f10150a
            r.n0 r3 = r9.f10281h
            r4 = 0
            switch(r1) {
                case 0: goto L50;
                case 1: goto L44;
                case 2: goto L3a;
                case 3: goto L2b;
                case 4: goto L24;
                case 5: goto L1c;
                case 6: goto L14;
                default: goto Lc;
            }
        Lc:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L14:
            java.lang.Object r1 = r9.f10280g
            Q2.w r1 = (Q2.InterfaceC0178w) r1
            p064q2.a.e(r10)
            goto L29
        L1c:
            java.lang.Object r1 = r9.f10280g
            Q2.w r1 = (Q2.InterfaceC0178w) r1
        L20:
            p064q2.a.e(r10)     // Catch: java.util.concurrent.CancellationException -> Le8
            goto L29
        L24:
            java.lang.Object r1 = r9.f10280g
            Q2.w r1 = (Q2.InterfaceC0178w) r1
            goto L20
        L29:
            r6 = r1
            goto L58
        L2b:
            E2.w r1 = r9.f10277d
            java.lang.Object r5 = r9.f10280g
            Q2.w r5 = (Q2.InterfaceC0178w) r5
            p064q2.a.e(r10)     // Catch: java.util.concurrent.CancellationException -> L37
        L34:
            r6 = r5
            goto Lb9
        L37:
            r1 = r5
            goto Le8
        L3a:
            E2.w r1 = r9.f10277d
            java.lang.Object r5 = r9.f10280g
            Q2.w r5 = (Q2.InterfaceC0178w) r5
            p064q2.a.e(r10)
            goto L99
        L44:
            E2.w r1 = r9.f10278e
            E2.w r5 = r9.f10277d
            java.lang.Object r6 = r9.f10280g
            Q2.w r6 = (Q2.InterfaceC0178w) r6
            p064q2.a.e(r10)
            goto L78
        L50:
            p064q2.a.e(r10)
            java.lang.Object r10 = r9.f10280g
            Q2.w r10 = (Q2.InterfaceC0178w) r10
            r6 = r10
        L58:
            boolean r10 = Q2.AbstractC0180y.n(r6)
            if (r10 == 0) goto Lf6
            E2.w r1 = new E2.w
            r1.<init>()
            S2.e r10 = r3.f10461w
            if (r10 == 0) goto L7b
            r9.f10280g = r6
            r9.f10277d = r1
            r9.f10278e = r1
            r5 = 1
            r9.f10279f = r5
            java.lang.Object r10 = r10.a(r9)
            if (r10 != r0) goto L77
            return r0
        L77:
            r5 = r1
        L78:
            r.v r10 = (p065r.AbstractC0741v) r10
            goto L7d
        L7b:
            r5 = r1
            r10 = r4
        L7d:
            r1.f881d = r10
            java.lang.Object r10 = r5.f881d
            boolean r1 = r10 instanceof p065r.C0737t
            if (r1 == 0) goto L58
            r.t r10 = (p065r.C0737t) r10
            r9.f10280g = r6
            r9.f10277d = r5
            r9.f10278e = r4
            r1 = 2
            r9.f10279f = r1
            java.lang.Object r10 = p065r.C0727n0.M0(r3, r10, r9)
            if (r10 != r0) goto L97
            return r0
        L97:
            r1 = r5
            r5 = r6
        L99:
            r.M r10 = new r.M     // Catch: java.util.concurrent.CancellationException -> L37
            r10.<init>(r1, r3, r4)     // Catch: java.util.concurrent.CancellationException -> L37
            r9.f10280g = r5     // Catch: java.util.concurrent.CancellationException -> L37
            r9.f10277d = r1     // Catch: java.util.concurrent.CancellationException -> L37
            r6 = 3
            r9.f10279f = r6     // Catch: java.util.concurrent.CancellationException -> L37
            p.j0 r6 = p057p.j0.f9893e     // Catch: java.util.concurrent.CancellationException -> L37
            r.f0 r7 = new r.f0     // Catch: java.util.concurrent.CancellationException -> L37
            r.w0 r8 = r3.f10451F     // Catch: java.util.concurrent.CancellationException -> L37
            r7.<init>(r10, r8, r4)     // Catch: java.util.concurrent.CancellationException -> L37
            java.lang.Object r10 = r8.e(r6, r7, r9)     // Catch: java.util.concurrent.CancellationException -> L37
            if (r10 != r0) goto Lb5
            goto Lb6
        Lb5:
            r10 = r2
        Lb6:
            if (r10 != r0) goto L34
            return r0
        Lb9:
            java.lang.Object r10 = r1.f881d     // Catch: java.util.concurrent.CancellationException -> Ld4
            boolean r1 = r10 instanceof p065r.C0739u     // Catch: java.util.concurrent.CancellationException -> Ld4
            if (r1 == 0) goto Ld6
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.foundation.gestures.DragEvent.DragStopped"
            E2.l.c(r1, r10)     // Catch: java.util.concurrent.CancellationException -> Ld4
            r.u r10 = (p065r.C0739u) r10     // Catch: java.util.concurrent.CancellationException -> Ld4
            r9.f10280g = r6     // Catch: java.util.concurrent.CancellationException -> Ld4
            r9.f10277d = r4     // Catch: java.util.concurrent.CancellationException -> Ld4
            r1 = 4
            r9.f10279f = r1     // Catch: java.util.concurrent.CancellationException -> Ld4
            java.lang.Object r10 = p065r.C0727n0.N0(r3, r10, r9)     // Catch: java.util.concurrent.CancellationException -> Ld4
            if (r10 != r0) goto L58
            return r0
        Ld4:
            r1 = r6
            goto Le8
        Ld6:
            boolean r10 = r10 instanceof p065r.r     // Catch: java.util.concurrent.CancellationException -> Ld4
            if (r10 == 0) goto L58
            r9.f10280g = r6     // Catch: java.util.concurrent.CancellationException -> Ld4
            r9.f10277d = r4     // Catch: java.util.concurrent.CancellationException -> Ld4
            r10 = 5
            r9.f10279f = r10     // Catch: java.util.concurrent.CancellationException -> Ld4
            java.lang.Object r10 = p065r.C0727n0.L0(r3, r9)     // Catch: java.util.concurrent.CancellationException -> Ld4
            if (r10 != r0) goto L58
            return r0
        Le8:
            r9.f10280g = r1
            r9.f10277d = r4
            r10 = 6
            r9.f10279f = r10
            java.lang.Object r10 = p065r.C0727n0.L0(r3, r9)
            if (r10 != r0) goto L29
            return r0
        Lf6:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p065r.N.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
