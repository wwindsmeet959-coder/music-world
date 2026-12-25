package p053o;

import D2.e;
import J.InterfaceC0102c0;
import Q2.InterfaceC0178w;
import S2.c;
import p064q2.y;
import p079u2.d;
import w2.i;

/* JADX INFO: renamed from: o.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0646g extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f9338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9339e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f9340f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ S2.i f9341g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0643d f9342h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f9343i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f9344j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0646g(S2.i iVar, C0643d c0643d, InterfaceC0102c0 interfaceC0102c0, InterfaceC0102c0 interfaceC0102c1, d dVar) {
        super(2, dVar);
        this.f9341g = iVar;
        this.f9342h = c0643d;
        this.f9343i = interfaceC0102c0;
        this.f9344j = interfaceC0102c1;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        C0646g c0646g = new C0646g(this.f9341g, this.f9342h, this.f9343i, this.f9344j, dVar);
        c0646g.f9340f = obj;
        return c0646g;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0646g) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0035 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x003e  */
    /* JADX WARN: Code duplicated, block: B:17:0x004c  */
    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    /* JADX WARN: Code duplicated, block: B:20:0x0051  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0033 -> B:12:0x0036). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:14:0x003e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // w2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            v2.a r0 = p083v2.a.f12117d
            int r1 = r14.f9339e
            S2.i r2 = r14.f9341g
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 != r3) goto L15
            S2.c r1 = r14.f9338d
            java.lang.Object r4 = r14.f9340f
            Q2.w r4 = (Q2.InterfaceC0178w) r4
            p064q2.a.e(r15)
            goto L36
        L15:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L1d:
            p064q2.a.e(r15)
            java.lang.Object r15 = r14.f9340f
            Q2.w r15 = (Q2.InterfaceC0178w) r15
            S2.c r1 = r2.iterator()
            r4 = r15
        L29:
            r14.f9340f = r4
            r14.f9338d = r1
            r14.f9339e = r3
            java.lang.Object r15 = r1.b(r14)
            if (r15 != r0) goto L36
            return r0
        L36:
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            boolean r15 = r15.booleanValue()
            if (r15 == 0) goto L64
            java.lang.Object r15 = r1.c()
            java.lang.Object r5 = r2.g()
            boolean r6 = r5 instanceof S2.k
            r7 = 0
            if (r6 != 0) goto L4c
            goto L4d
        L4c:
            r5 = r7
        L4d:
            if (r5 != 0) goto L51
            r9 = r15
            goto L52
        L51:
            r9 = r5
        L52:
            o.f r15 = new o.f
            J.c0 r12 = r14.f9344j
            J.c0 r11 = r14.f9343i
            o.d r10 = r14.f9342h
            r13 = 0
            r8 = r15
            r8.<init>(r9, r10, r11, r12, r13)
            r5 = 3
            Q2.AbstractC0180y.q(r4, r7, r7, r15, r5)
            goto L29
        L64:
            q2.y r15 = p064q2.y.f10150a
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: p053o.C0646g.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
