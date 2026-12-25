package V1;

/* JADX INFO: renamed from: V1.o1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0279o1 extends w2.h implements D2.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f4817f;

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        C0279o1 c0279o1 = new C0279o1(2, dVar);
        c0279o1.f4817f = obj;
        return c0279o1;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        ((C0279o1) create((p054o0.A) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
        return p083v2.a.f12117d;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x003c A[LOOP:0: B:13:0x0036->B:15:0x003c, LOOP_END] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002b -> B:12:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // w2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            v2.a r0 = p083v2.a.f12117d
            int r1 = r4.f4816e
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r4.f4817f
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
            java.lang.Object r5 = r4.f4817f
            o0.A r5 = (p054o0.A) r5
            r1 = r5
        L21:
            o0.j r5 = p054o0.j.f9473d
            r4.f4817f = r1
            r4.f4816e = r2
            java.lang.Object r5 = r1.c(r5, r4)
            if (r5 != r0) goto L2e
            return r0
        L2e:
            o0.i r5 = (p054o0.i) r5
            java.lang.Object r5 = r5.f9470a
            java.util.Iterator r5 = r5.iterator()
        L36:
            boolean r3 = r5.hasNext()
            if (r3 == 0) goto L21
            java.lang.Object r3 = r5.next()
            o0.s r3 = (p054o0.s) r3
            r3.a()
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: V1.C0279o1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
