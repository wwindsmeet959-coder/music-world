package L;

import M2.k;
import p064q2.y;
import w2.h;

/* JADX INFO: loaded from: classes.dex */
public final class e extends h implements D2.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object[] f2479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long[] f2480f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2481g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2482h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2483i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2484j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f2485k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2486l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f2487m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ f f2488n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, p079u2.d dVar) {
        super(2, dVar);
        this.f2488n = fVar;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        e eVar = new e(this.f2488n, dVar);
        eVar.f2487m = obj;
        return eVar;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((e) create((k) obj, (p079u2.d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0051  */
    /* JADX WARN: Code duplicated, block: B:20:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x008d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0093  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004f -> B:22:0x0091). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0051 -> B:14:0x0062). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006b -> B:19:0x0088). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // w2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            r20 = this;
            r0 = r20
            v2.a r1 = p083v2.a.f12117d
            int r2 = r0.f2486l
            r3 = 1
            r4 = 0
            r5 = 8
            if (r2 == 0) goto L2c
            if (r2 != r3) goto L24
            int r2 = r0.f2484j
            int r6 = r0.f2483i
            long r7 = r0.f2485k
            int r9 = r0.f2482h
            int r10 = r0.f2481g
            long[] r11 = r0.f2480f
            java.lang.Object[] r12 = r0.f2479e
            java.lang.Object r13 = r0.f2487m
            M2.k r13 = (M2.k) r13
            p064q2.a.e(r21)
            goto L88
        L24:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L2c:
            p064q2.a.e(r21)
            java.lang.Object r2 = r0.f2487m
            M2.k r2 = (M2.k) r2
            L.f r6 = r0.f2488n
            l.D r6 = r6.f2489d
            java.lang.Object[] r7 = r6.f8716b
            long[] r6 = r6.f8715a
            int r8 = r6.length
            int r8 = r8 + (-2)
            if (r8 < 0) goto L96
            r9 = r4
        L41:
            r10 = r6[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L91
            int r12 = r9 - r8
            int r12 = ~r12
            int r12 = r12 >>> 31
            int r12 = 8 - r12
            r13 = r2
            r2 = r4
            r18 = r10
            r11 = r6
            r10 = r8
            r6 = r12
            r12 = r7
            r7 = r18
        L62:
            if (r2 >= r6) goto L8b
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r7
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L88
            int r4 = r9 << 3
            int r4 = r4 + r2
            r4 = r12[r4]
            r0.f2487m = r13
            r0.f2479e = r12
            r0.f2480f = r11
            r0.f2481g = r10
            r0.f2482h = r9
            r0.f2485k = r7
            r0.f2483i = r6
            r0.f2484j = r2
            r0.f2486l = r3
            r13.b(r4, r0)
            return r1
        L88:
            long r7 = r7 >> r5
            int r2 = r2 + r3
            goto L62
        L8b:
            if (r6 != r5) goto L96
            r8 = r10
            r6 = r11
            r7 = r12
            r2 = r13
        L91:
            if (r9 == r8) goto L96
            int r9 = r9 + 1
            goto L41
        L96:
            q2.y r1 = p064q2.y.f10150a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: L.e.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
