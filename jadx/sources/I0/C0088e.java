package I0;

import J.C0103d;
import J.C0116j0;
import J.W;
import J.X0;
import java.util.List;

/* JADX INFO: renamed from: I0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0088e implements X0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f1736d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final J f1737e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final D2.c f1738f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0116j0 f1739g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1740h = true;

    public C0088e(List list, Object obj, J j4, C0091h c0091h, D2.c cVar, C0085b c0085b) {
        this.f1736d = list;
        this.f1737e = j4;
        this.f1738f = cVar;
        this.f1739g = C0103d.N(obj, W.f1975i);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00a5 A[Catch: all -> 0x0036, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0036, blocks: (B:14:0x0031, B:39:0x00a5), top: B:47:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00a5 -> B:40:0x00ae). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(w2.c r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof I0.C0087d
            if (r0 == 0) goto L13
            r0 = r12
            I0.d r0 = (I0.C0087d) r0
            int r1 = r0.f1735k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1735k = r1
            goto L18
        L13:
            I0.d r0 = new I0.d
            r0.<init>(r11, r12)
        L18:
            java.lang.Object r12 = r0.f1733i
            v2.a r1 = p083v2.a.f12117d
            int r2 = r0.f1735k
            q2.y r3 = p064q2.y.f10150a
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L97
            r6 = 2
            if (r2 == r4) goto L41
            if (r2 != r6) goto L39
            int r1 = r0.f1732h
            int r2 = r0.f1731g
            java.util.List r6 = r0.f1729e
            I0.e r7 = r0.f1728d
            p064q2.a.e(r12)     // Catch: java.lang.Throwable -> L36
            goto Lae
        L36:
            r12 = move-exception
            goto Lcd
        L39:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L41:
            int r2 = r0.f1732h
            int r7 = r0.f1731g
            I0.a r8 = r0.f1730f
            java.util.List r9 = r0.f1729e
            I0.e r10 = r0.f1728d
            p064q2.a.e(r12)     // Catch: java.lang.Throwable -> L7c
            if (r12 == 0) goto L7e
            I0.J r1 = r10.f1737e     // Catch: java.lang.Throwable -> L7c
            int r2 = r1.f1714d     // Catch: java.lang.Throwable -> L7c
            I0.y r4 = r1.f1712b     // Catch: java.lang.Throwable -> L7c
            int r1 = r1.f1713c     // Catch: java.lang.Throwable -> L7c
            java.lang.Object r12 = android.support.v4.media.session.b.Y(r2, r12, r8, r4, r1)     // Catch: java.lang.Throwable -> L7c
            J.j0 r1 = r10.f1739g
            r1.setValue(r12)     // Catch: java.lang.Throwable -> L7c
            u2.i r12 = r0.getContext()
            boolean r12 = Q2.AbstractC0180y.o(r12)
            r10.f1740h = r5
            I0.L r0 = new I0.L
            java.lang.Object r1 = r1.getValue()
            r0.<init>(r1, r12)
            D2.c r12 = r10.f1738f
            r12.invoke(r0)
            return r3
        L7a:
            r7 = r10
            goto Lcd
        L7c:
            r12 = move-exception
            goto L7a
        L7e:
            r0.f1728d = r10     // Catch: java.lang.Throwable -> L7c
            r0.f1729e = r9     // Catch: java.lang.Throwable -> L7c
            r12 = 0
            r0.f1730f = r12     // Catch: java.lang.Throwable -> L7c
            r0.f1731g = r7     // Catch: java.lang.Throwable -> L7c
            r0.f1732h = r2     // Catch: java.lang.Throwable -> L7c
            r0.f1735k = r6     // Catch: java.lang.Throwable -> L7c
            java.lang.Object r12 = Q2.AbstractC0180y.z(r0)     // Catch: java.lang.Throwable -> L7c
            if (r12 != r1) goto L92
            return r1
        L92:
            r1 = r2
            r2 = r7
            r6 = r9
            r7 = r10
            goto Lae
        L97:
            p064q2.a.e(r12)
            java.util.List r12 = r11.f1736d     // Catch: java.lang.Throwable -> Lcb
            int r1 = r12.size()     // Catch: java.lang.Throwable -> Lcb
            r7 = r11
            r6 = r12
            r2 = r5
        La3:
            if (r2 >= r1) goto Lb0
            java.lang.Object r12 = r6.get(r2)     // Catch: java.lang.Throwable -> L36
            I0.a r12 = (I0.C0084a) r12     // Catch: java.lang.Throwable -> L36
            r12.getClass()     // Catch: java.lang.Throwable -> L36
        Lae:
            int r2 = r2 + r4
            goto La3
        Lb0:
            u2.i r12 = r0.getContext()
            boolean r12 = Q2.AbstractC0180y.o(r12)
            r7.f1740h = r5
            I0.L r0 = new I0.L
            J.j0 r1 = r7.f1739g
            java.lang.Object r1 = r1.getValue()
            r0.<init>(r1, r12)
            D2.c r12 = r7.f1738f
            r12.invoke(r0)
            return r3
        Lcb:
            r12 = move-exception
            r7 = r11
        Lcd:
            u2.i r0 = r0.getContext()
            boolean r0 = Q2.AbstractC0180y.o(r0)
            r7.f1740h = r5
            I0.L r1 = new I0.L
            J.j0 r2 = r7.f1739g
            java.lang.Object r2 = r2.getValue()
            r1.<init>(r2, r0)
            D2.c r0 = r7.f1738f
            r0.invoke(r1)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.C0088e.a(w2.c):java.lang.Object");
    }

    @Override // J.X0
    public final Object getValue() {
        return this.f1739g.getValue();
    }
}
