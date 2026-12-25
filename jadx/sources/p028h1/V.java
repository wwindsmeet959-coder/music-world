package p028h1;

import D2.e;
import Q2.InterfaceC0178w;
import p064q2.y;
import p079u2.d;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class V extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public M f8069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8070e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0603m f8071f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(C0603m c0603m, d dVar) {
        super(2, dVar);
        this.f8071f = c0603m;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new V(this.f8071f, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((V) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x005b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x006a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0059 -> B:18:0x005c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // w2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            v2.a r0 = p083v2.a.f12117d
            int r1 = r6.f8070e
            r2 = 2
            r3 = 1
            h1.m r4 = r6.f8071f
            if (r1 == 0) goto L20
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            p064q2.a.e(r7)
            goto L5c
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1a:
            h1.M r1 = r6.f8069d
            p064q2.a.e(r7)
            goto L50
        L20:
            p064q2.a.e(r7)
            java.lang.Object r7 = r4.f8136g
            A.G r7 = (A.G) r7
            java.lang.Object r7 = r7.f30e
            java.util.concurrent.atomic.AtomicInteger r7 = (java.util.concurrent.atomic.AtomicInteger) r7
            int r7 = r7.get()
            if (r7 <= 0) goto L6d
        L31:
            java.lang.Object r7 = r4.f8133d
            Q2.w r7 = (Q2.InterfaceC0178w) r7
            u2.i r7 = r7.n()
            Q2.AbstractC0180y.g(r7)
            java.lang.Object r7 = r4.f8134e
            r1 = r7
            h1.M r1 = (p028h1.M) r1
            r6.f8069d = r1
            r6.f8070e = r3
            java.lang.Object r7 = r4.f8135f
            S2.e r7 = (S2.e) r7
            java.lang.Object r7 = r7.a(r6)
            if (r7 != r0) goto L50
            return r0
        L50:
            r5 = 0
            r6.f8069d = r5
            r6.f8070e = r2
            java.lang.Object r7 = r1.invoke(r7, r6)
            if (r7 != r0) goto L5c
            return r0
        L5c:
            java.lang.Object r7 = r4.f8136g
            A.G r7 = (A.G) r7
            java.lang.Object r7 = r7.f30e
            java.util.concurrent.atomic.AtomicInteger r7 = (java.util.concurrent.atomic.AtomicInteger) r7
            int r7 = r7.decrementAndGet()
            if (r7 != 0) goto L31
            q2.y r7 = p064q2.y.f10150a
            return r7
        L6d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p028h1.V.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
