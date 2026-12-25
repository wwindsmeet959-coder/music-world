package p090y;

import D2.e;
import p054o0.A;
import p054o0.s;
import p064q2.y;
import p079u2.d;
import w2.h;

/* JADX INFO: renamed from: y.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0928i0 extends h implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public s f12460e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12461f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f12462g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ m0 f12463h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0928i0(m0 m0Var, d dVar) {
        super(2, dVar);
        this.f12463h = m0Var;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        C0928i0 c0928i0 = new C0928i0(this.f12463h, dVar);
        c0928i0.f12462g = obj;
        return c0928i0;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0928i0) create((A) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0052 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x005e  */
    /* JADX WARN: Code duplicated, block: B:21:0x006e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0076 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0073 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0050 -> B:17:0x0053). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:29:0x0073
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // w2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            v2.a r0 = p083v2.a.f12117d
            int r1 = r12.f12461f
            r2 = 1
            r3 = 2
            y.m0 r4 = r12.f12463h
            if (r1 == 0) goto L28
            if (r1 == r2) goto L20
            if (r1 != r3) goto L18
            o0.s r1 = r12.f12460e
            java.lang.Object r2 = r12.f12462g
            o0.A r2 = (p054o0.A) r2
            p064q2.a.e(r13)
            goto L53
        L18:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L20:
            java.lang.Object r1 = r12.f12462g
            o0.A r1 = (p054o0.A) r1
            p064q2.a.e(r13)
            goto L3b
        L28:
            p064q2.a.e(r13)
            java.lang.Object r13 = r12.f12462g
            r1 = r13
            o0.A r1 = (p054o0.A) r1
            r12.f12462g = r1
            r12.f12461f = r2
            java.lang.Object r13 = p065r.V0.c(r1, r12, r3)
            if (r13 != r0) goto L3b
            return r0
        L3b:
            o0.s r13 = (p054o0.s) r13
            long r5 = r13.f9490c
            r4.d()
            r2 = r1
            r1 = r13
        L44:
            r12.f12462g = r2
            r12.f12460e = r1
            r12.f12461f = r3
            o0.j r13 = p054o0.j.f9474e
            java.lang.Object r13 = r2.c(r13, r12)
            if (r13 != r0) goto L53
            return r0
        L53:
            o0.i r13 = (p054o0.i) r13
            java.lang.Object r13 = r13.f9470a
            int r5 = r13.size()
            r6 = 0
        L5c:
            if (r6 >= r5) goto L76
            java.lang.Object r7 = r13.get(r6)
            o0.s r7 = (p054o0.s) r7
            long r8 = r7.f9488a
            long r10 = r1.f9488a
            boolean r8 = p054o0.r.a(r8, r10)
            if (r8 == 0) goto L73
            boolean r7 = r7.f9491d
            if (r7 == 0) goto L73
            goto L44
        L73:
            int r6 = r6 + 1
            goto L5c
        L76:
            r4.b()
            q2.y r13 = p064q2.y.f10150a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: p090y.C0928i0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
