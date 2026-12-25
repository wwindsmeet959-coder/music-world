package p065r;

import D2.e;
import p054o0.A;
import p054o0.s;
import p064q2.y;
import p079u2.d;
import w2.h;

/* JADX INFO: renamed from: r.y0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0748y0 extends h implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f10536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10537f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f10538g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ s f10539h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0748y0(s sVar, d dVar) {
        super(2, dVar);
        this.f10539h = sVar;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        C0748y0 c0748y0 = new C0748y0(this.f10539h, dVar);
        c0748y0.f10538g = obj;
        return c0748y0;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0748y0) create((A) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX DEBUG: Class process forced to load method for inline: r.V0.c(o0.A, w2.h, int):java.lang.Object */
    /* JADX WARN: Code duplicated, block: B:11:0x003f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0048 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x003d -> B:12:0x0040). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // w2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            v2.a r0 = p083v2.a.f12117d
            int r1 = r7.f10537f
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            long r3 = r7.f10536e
            java.lang.Object r1 = r7.f10538g
            o0.A r1 = (p054o0.A) r1
            p064q2.a.e(r8)
            goto L40
        L13:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1b:
            p064q2.a.e(r8)
            java.lang.Object r8 = r7.f10538g
            o0.A r8 = (p054o0.A) r8
            o0.s r1 = r7.f10539h
            long r3 = r1.f9489b
            v0.N0 r1 = r8.j()
            r1.getClass()
            r5 = 40
            long r5 = r5 + r3
            r1 = r8
            r3 = r5
        L32:
            r7.f10538g = r1
            r7.f10536e = r3
            r7.f10537f = r2
            r8 = 3
            java.lang.Object r8 = p065r.V0.c(r1, r7, r8)
            if (r8 != r0) goto L40
            return r0
        L40:
            o0.s r8 = (p054o0.s) r8
            long r5 = r8.f9489b
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 < 0) goto L32
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p065r.C0748y0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
