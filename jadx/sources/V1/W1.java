package V1;

import J.C0112h0;

/* JADX INFO: loaded from: classes.dex */
public final class W1 extends w2.h implements D2.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4342e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f4343f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0112h0 f4344g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W1(C0112h0 c0112h0, p079u2.d dVar) {
        super(2, dVar);
        this.f4344g = c0112h0;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        W1 w3 = new W1(this.f4344g, dVar);
        w3.f4343f = obj;
        return w3;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        ((W1) create((p054o0.A) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
        return p083v2.a.f12117d;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0038  */
    /* JADX WARN: Code duplicated, block: B:16:0x0041  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002b -> B:12:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // w2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            v2.a r0 = p083v2.a.f12117d
            int r1 = r5.f4342e
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r5.f4343f
            o0.A r1 = (p054o0.A) r1
            p064q2.a.e(r6)
            goto L2e
        L11:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L19:
            p064q2.a.e(r6)
            java.lang.Object r6 = r5.f4343f
            o0.A r6 = (p054o0.A) r6
            r1 = r6
        L21:
            o0.j r6 = p054o0.j.f9473d
            r5.f4343f = r1
            r5.f4342e = r2
            java.lang.Object r6 = r1.c(r6, r5)
            if (r6 != r0) goto L2e
            return r0
        L2e:
            o0.i r6 = (p054o0.i) r6
            int r3 = r6.f9472c
            boolean r3 = p054o0.q.d(r3, r2)
            if (r3 != 0) goto L41
            int r6 = r6.f9472c
            r3 = 3
            boolean r6 = p054o0.q.d(r6, r3)
            if (r6 == 0) goto L21
        L41:
            long r3 = java.lang.System.currentTimeMillis()
            J.h0 r6 = r5.f4344g
            r6.i(r3)
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: V1.W1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
