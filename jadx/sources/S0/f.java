package S0;

import Q2.InterfaceC0178w;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class f extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f3100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t f3101f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(t tVar, p079u2.d dVar) {
        super(2, dVar);
        this.f3101f = tVar;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        f fVar = new f(this.f3101f, dVar);
        fVar.f3100e = obj;
        return fVar;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((f) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX WARN: Code duplicated, block: B:13:0x0039  */
    /* JADX WARN: Code duplicated, block: B:15:0x0047 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x005a  */
    /* JADX WARN: Code duplicated, block: B:20:0x005e  */
    /* JADX WARN: Code duplicated, block: B:21:0x0062  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0045 -> B:16:0x0048). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // w2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            v2.a r0 = p083v2.a.f12117d
            int r1 = r8.f3099d
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r8.f3100e
            Q2.w r1 = (Q2.InterfaceC0178w) r1
            p064q2.a.e(r9)
            goto L48
        L11:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L19:
            p064q2.a.e(r9)
            java.lang.Object r9 = r8.f3100e
            Q2.w r9 = (Q2.InterfaceC0178w) r9
            r1 = r9
        L21:
            boolean r9 = Q2.AbstractC0180y.n(r1)
            if (r9 == 0) goto L68
            S0.e r9 = S0.e.f3093f
            r8.f3100e = r1
            r8.f3099d = r2
            u2.i r3 = r8.getContext()
            v0.p0 r4 = p081v0.C0891p0.f11989d
            u2.g r3 = r3.f(r4)
            if (r3 != 0) goto L62
            u2.i r3 = r8.getContext()
            J.X r3 = J.C0103d.I(r3)
            java.lang.Object r9 = r3.c(r9, r8)
            if (r9 != r0) goto L48
            return r0
        L48:
            S0.t r9 = r8.f3101f
            int[] r3 = r9.D
            r4 = 0
            r5 = r3[r4]
            r6 = r3[r2]
            android.view.View r7 = r9.f3136o
            r7.getLocationOnScreen(r3)
            r4 = r3[r4]
            if (r5 != r4) goto L5e
            r3 = r3[r2]
            if (r6 == r3) goto L21
        L5e:
            r9.j()
            goto L21
        L62:
            java.lang.ClassCastException r9 = new java.lang.ClassCastException
            r9.<init>()
            throw r9
        L68:
            q2.y r9 = p064q2.y.f10150a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: S0.f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
