package C;

/* JADX INFO: loaded from: classes.dex */
public final class B extends w2.h implements D2.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f355e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f356f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ D2.c f357g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(D2.c cVar, p079u2.d dVar) {
        super(2, dVar);
        this.f357g = cVar;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        B b4 = new B(this.f357g, dVar);
        b4.f356f = obj;
        return b4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        ((B) create((p054o0.A) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
        return p083v2.a.f12117d;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002d A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002b -> B:12:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x002d
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // w2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            v2.a r0 = p083v2.a.f12117d
            int r1 = r4.f355e
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r4.f356f
            o0.A r1 = (p054o0.A) r1
            p064q2.a.e(r5)
            goto L2e
        L11:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L19:
            p064q2.a.e(r5)
            java.lang.Object r5 = r4.f356f
            o0.A r5 = (p054o0.A) r5
            r1 = r5
        L21:
            o0.j r5 = p054o0.j.f9473d
            r4.f356f = r1
            r4.f355e = r2
            java.lang.Object r5 = r1.c(r5, r4)
            if (r5 != r0) goto L2e
            return r0
        L2e:
            o0.i r5 = (p054o0.i) r5
            boolean r5 = G2.a.F(r5)
            r5 = r5 ^ r2
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            D2.c r3 = r4.f357g
            r3.invoke(r5)
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: C.B.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
