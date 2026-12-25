package V1;

import J.C0108f0;
import Q2.InterfaceC0178w;
import android.content.Context;

/* JADX INFO: renamed from: V1.n1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0274n1 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f4788d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4789e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4790f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0108f0 f4791g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean[] f4792h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f4793i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f4794j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f4795k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Context f4796l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ D2.a f4797m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0274n1(C0108f0 c0108f0, boolean[] zArr, boolean z3, float f4, boolean z4, Context context, D2.a aVar, p079u2.d dVar) {
        super(2, dVar);
        this.f4791g = c0108f0;
        this.f4792h = zArr;
        this.f4793i = z3;
        this.f4794j = f4;
        this.f4795k = z4;
        this.f4796l = context;
        this.f4797m = aVar;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new C0274n1(this.f4791g, this.f4792h, this.f4793i, this.f4794j, this.f4795k, this.f4796l, this.f4797m, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0274n1) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004a A[PHI: r1 r7
      0x004a: PHI (r1v5 int) = (r1v4 int), (r1v7 int), (r1v6 int) binds: [B:13:0x0043, B:33:0x00a4, B:22:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x004a: PHI (r7v1 long) = (r7v0 long), (r7v2 long), (r7v2 long) binds: [B:13:0x0043, B:33:0x00a4, B:22:0x0081] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x004e  */
    /* JADX WARN: Code duplicated, block: B:18:0x0068 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0079  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0066 -> B:19:0x0069). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // w2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            v2.a r0 = p083v2.a.f12117d
            int r1 = r11.f4790f
            boolean[] r2 = r11.f4792h
            r3 = 2
            r4 = 0
            J.f0 r5 = r11.f4791g
            r6 = 1
            if (r1 == 0) goto L25
            if (r1 == r6) goto L21
            if (r1 != r3) goto L19
            int r1 = r11.f4789e
            long r7 = r11.f4788d
            p064q2.a.e(r12)
            goto L69
        L19:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L21:
            p064q2.a.e(r12)
            goto L43
        L25:
            p064q2.a.e(r12)
            r12 = 0
            r5.i(r12)
            G1.c r12 = new G1.c
            r1 = 7
            r12.<init>(r1)
            r11.f4790f = r6
            u2.i r1 = r11.getContext()
            J.X r1 = J.C0103d.I(r1)
            java.lang.Object r12 = r1.c(r12, r11)
            if (r12 != r0) goto L43
            return r0
        L43:
            java.lang.Number r12 = (java.lang.Number) r12
            long r7 = r12.longValue()
            r1 = r4
        L4a:
            boolean r12 = r2[r4]
            if (r12 != 0) goto La6
            G1.c r12 = new G1.c
            r9 = 7
            r12.<init>(r9)
            r11.f4788d = r7
            r11.f4789e = r1
            r11.f4790f = r3
            u2.i r9 = r11.getContext()
            J.X r9 = J.C0103d.I(r9)
            java.lang.Object r12 = r9.c(r12, r11)
            if (r12 != r0) goto L69
            return r0
        L69:
            java.lang.Number r12 = (java.lang.Number) r12
            long r9 = r12.longValue()
            long r9 = r9 - r7
            float r12 = (float) r9
            r9 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r12 = r12 / r9
            boolean r9 = r11.f4793i
            if (r9 == 0) goto L84
            r5.i(r12)
            r9 = 1057803469(0x3f0ccccd, float:0.55)
            int r12 = (r12 > r9 ? 1 : (r12 == r9 ? 0 : -1))
            if (r12 < 0) goto L4a
            goto La6
        L84:
            float r9 = r11.f4794j
            float r12 = r12 * r9
            r5.i(r12)
            if (r1 != 0) goto L9f
            r9 = 1084017869(0x409ccccd, float:4.9)
            int r9 = (r12 > r9 ? 1 : (r12 == r9 ? 0 : -1))
            if (r9 < 0) goto L9f
            boolean r1 = r11.f4795k
            if (r1 == 0) goto L9e
            com.ar.music.app.playback.LaunchSound r1 = com.ar.music.app.playback.LaunchSound.INSTANCE
            android.content.Context r9 = r11.f4796l
            r1.play(r9)
        L9e:
            r1 = r6
        L9f:
            r9 = 1087583027(0x40d33333, float:6.6)
            int r12 = (r12 > r9 ? 1 : (r12 == r9 ? 0 : -1))
            if (r12 < 0) goto L4a
        La6:
            boolean r12 = r2[r4]
            if (r12 != 0) goto Laf
            D2.a r12 = r11.f4797m
            r12.a()
        Laf:
            q2.y r12 = p064q2.y.f10150a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: V1.C0274n1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
