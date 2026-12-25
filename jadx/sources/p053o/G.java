package p053o;

import D2.e;
import E2.t;
import J.InterfaceC0102c0;
import Q2.InterfaceC0178w;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class G extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public t f9174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f9176f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f9177g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ H f9178h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(InterfaceC0102c0 interfaceC0102c0, H h4, d dVar) {
        super(2, dVar);
        this.f9177g = interfaceC0102c0;
        this.f9178h = h4;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        G g4 = new G(this.f9177g, this.f9178h, dVar);
        g4.f9176f = obj;
        return g4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        ((G) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
        return a.f12117d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0059  */
    /* JADX WARN: Code duplicated, block: B:15:0x0067 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x006f  */
    /* JADX WARN: Code duplicated, block: B:20:0x008c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x008d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x006d -> B:11:0x003a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x008a -> B:11:0x003a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:13:0x0059
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // w2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            v2.a r0 = p083v2.a.f12117d
            int r1 = r11.f9175e
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L2a
            if (r1 == r2) goto L1f
            if (r1 != r3) goto L17
            E2.t r1 = r11.f9174d
            java.lang.Object r4 = r11.f9176f
            Q2.w r4 = (Q2.InterfaceC0178w) r4
            p064q2.a.e(r12)
            r12 = r4
            goto L3a
        L17:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L1f:
            E2.t r1 = r11.f9174d
            java.lang.Object r4 = r11.f9176f
            Q2.w r4 = (Q2.InterfaceC0178w) r4
            p064q2.a.e(r12)
            r12 = r4
            goto L68
        L2a:
            p064q2.a.e(r12)
            java.lang.Object r12 = r11.f9176f
            Q2.w r12 = (Q2.InterfaceC0178w) r12
            E2.t r1 = new E2.t
            r1.<init>()
            r4 = 1065353216(0x3f800000, float:1.0)
            r1.f878d = r4
        L3a:
            o.a r4 = new o.a
            J.c0 r6 = r11.f9177g
            o.H r7 = r11.f9178h
            r10 = 1
            r5 = r4
            r8 = r1
            r9 = r12
            r5.<init>(r6, r7, r8, r9, r10)
            r11.f9176f = r12
            r11.f9174d = r1
            r11.f9175e = r2
            u2.i r5 = r11.getContext()
            v0.p0 r6 = p081v0.C0891p0.f11989d
            u2.g r5 = r5.f(r6)
            if (r5 != 0) goto L8d
            u2.i r5 = r11.getContext()
            J.X r5 = J.C0103d.I(r5)
            java.lang.Object r4 = r5.c(r4, r11)
            if (r4 != r0) goto L68
            return r0
        L68:
            float r4 = r1.f878d
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L3a
            A.z r4 = new A.z
            r5 = 27
            r4.<init>(r5, r12)
            A.G r4 = J.C0103d.W(r4)
            o.F r5 = new o.F
            r6 = 0
            r5.<init>(r3, r6)
            r11.f9176f = r12
            r11.f9174d = r1
            r11.f9175e = r3
            java.lang.Object r4 = T2.F.i(r4, r5, r11)
            if (r4 != r0) goto L3a
            return r0
        L8d:
            java.lang.ClassCastException r12 = new java.lang.ClassCastException
            r12.<init>()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: p053o.G.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
