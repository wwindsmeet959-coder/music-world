package p057p;

import D2.e;
import Q2.InterfaceC0178w;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9853d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f9854e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(h0 h0Var, d dVar) {
        super(2, dVar);
        this.f9854e = h0Var;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new g0(this.f9854e, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        ((g0) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
        return a.f12117d;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    /* JADX WARN: Code duplicated, block: B:15:0x002d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x0032  */
    /* JADX WARN: Code duplicated, block: B:20:0x004a A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0030 -> B:11:0x0021). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0048 -> B:21:0x004b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:18:0x0032
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // w2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            v2.a r0 = p083v2.a.f12117d
            int r1 = r7.f9853d
            r2 = 2
            r3 = 1
            p.h0 r4 = r7.f9854e
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            p064q2.a.e(r8)
            goto L4b
        L12:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1a:
            p064q2.a.e(r8)
            goto L2e
        L1e:
            p064q2.a.e(r8)
        L21:
            S2.e r8 = r4.f9861H
            if (r8 == 0) goto L2e
            r7.f9853d = r3
            java.lang.Object r8 = r8.a(r7)
            if (r8 != r0) goto L2e
            return r0
        L2e:
            p.r0 r8 = r4.f9858C
            if (r8 == 0) goto L21
            p.r r8 = p057p.r.f9949h
            r7.f9853d = r2
            u2.i r1 = r7.getContext()
            J.X r1 = J.C0103d.I(r1)
            J.Y r5 = new J.Y
            r6 = 0
            r5.<init>(r6, r8)
            java.lang.Object r8 = r1.c(r5, r7)
            if (r8 != r0) goto L4b
            return r0
        L4b:
            p.r0 r8 = r4.f9858C
            if (r8 == 0) goto L21
            p.t0 r8 = (p057p.t0) r8
            r8.d()
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: p057p.g0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
