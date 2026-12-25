package A;

import Q2.InterfaceC0178w;
import Q2.X;

/* JADX INFO: loaded from: classes.dex */
public final class p extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f94d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ X f95e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r f96f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(X x3, r rVar, p079u2.d dVar) {
        super(2, dVar);
        this.f95e = x3;
        this.f96f = rVar;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new p(this.f95e, this.f96f, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        ((p) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
        return p083v2.a.f12117d;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0049 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0057 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0055 -> B:21:0x003a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:23:0x0049
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // w2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            v2.a r0 = p083v2.a.f12117d
            int r1 = r9.f94d
            r2 = 0
            r3 = 500(0x1f4, double:2.47E-321)
            r5 = 3
            r6 = 2
            r7 = 1
            A.r r8 = r9.f96f
            if (r1 == 0) goto L2a
            if (r1 == r7) goto L26
            if (r1 == r6) goto L22
            if (r1 != r5) goto L1a
            p064q2.a.e(r10)     // Catch: java.lang.Throwable -> L18
            goto L3a
        L18:
            r10 = move-exception
            goto L58
        L1a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L22:
            p064q2.a.e(r10)     // Catch: java.lang.Throwable -> L18
            goto L4a
        L26:
            p064q2.a.e(r10)
            goto L3a
        L2a:
            p064q2.a.e(r10)
            Q2.X r10 = r9.f95e
            if (r10 == 0) goto L3a
            r9.f94d = r7
            java.lang.Object r10 = Q2.AbstractC0180y.d(r10, r9)
            if (r10 != r0) goto L3a
            return r0
        L3a:
            J.f0 r10 = r8.f100b     // Catch: java.lang.Throwable -> L18
            r1 = 1065353216(0x3f800000, float:1.0)
            r10.i(r1)     // Catch: java.lang.Throwable -> L18
            r9.f94d = r6     // Catch: java.lang.Throwable -> L18
            java.lang.Object r10 = Q2.AbstractC0180y.f(r3, r9)     // Catch: java.lang.Throwable -> L18
            if (r10 != r0) goto L4a
            return r0
        L4a:
            J.f0 r10 = r8.f100b     // Catch: java.lang.Throwable -> L18
            r10.i(r2)     // Catch: java.lang.Throwable -> L18
            r9.f94d = r5     // Catch: java.lang.Throwable -> L18
            java.lang.Object r10 = Q2.AbstractC0180y.f(r3, r9)     // Catch: java.lang.Throwable -> L18
            if (r10 != r0) goto L3a
            return r0
        L58:
            J.f0 r0 = r8.f100b
            r0.i(r2)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: A.p.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
