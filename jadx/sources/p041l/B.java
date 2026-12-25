package p041l;

import D2.e;
import M2.k;
import p064q2.y;
import p079u2.d;
import w2.h;

/* JADX INFO: loaded from: classes.dex */
public final class B extends h implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public M2.h f8701e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public D f8702f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long[] f8703g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8704h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8705i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f8706j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8707k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f8708l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f8709m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f8710n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ D f8711o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ M2.h f8712p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(D d4, M2.h hVar, d dVar) {
        super(2, dVar);
        this.f8711o = d4;
        this.f8712p = hVar;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        B b4 = new B(this.f8711o, this.f8712p, dVar);
        b4.f8710n = obj;
        return b4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((B) create((k) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0052  */
    /* JADX WARN: Code duplicated, block: B:20:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0096  */
    /* JADX WARN: Code duplicated, block: B:23:0x009e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0050 -> B:22:0x009c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0052 -> B:14:0x0065). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006e -> B:19:0x0091). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // w2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            r21 = this;
            r0 = r21
            v2.a r1 = p083v2.a.f12117d
            int r2 = r0.f8709m
            r3 = 1
            r4 = 0
            r5 = 8
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            int r2 = r0.f8707k
            int r6 = r0.f8706j
            long r7 = r0.f8708l
            int r9 = r0.f8705i
            int r10 = r0.f8704h
            long[] r11 = r0.f8703g
            l.D r12 = r0.f8702f
            M2.h r13 = r0.f8701e
            java.lang.Object r14 = r0.f8710n
            M2.k r14 = (M2.k) r14
            p064q2.a.e(r22)
            goto L91
        L27:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L2f:
            p064q2.a.e(r22)
            java.lang.Object r2 = r0.f8710n
            M2.k r2 = (M2.k) r2
            l.D r6 = r0.f8711o
            long[] r7 = r6.f8715a
            int r8 = r7.length
            int r8 = r8 + (-2)
            if (r8 < 0) goto La1
            M2.h r9 = r0.f8712p
            r10 = r4
        L42:
            r11 = r7[r10]
            long r13 = ~r11
            r15 = 7
            long r13 = r13 << r15
            long r13 = r13 & r11
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r15
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 == 0) goto L9c
            int r13 = r10 - r8
            int r13 = ~r13
            int r13 = r13 >>> 31
            int r13 = 8 - r13
            r14 = r2
            r2 = r4
            r19 = r11
            r12 = r6
            r11 = r7
            r6 = r13
            r13 = r9
            r9 = r10
            r10 = r8
            r7 = r19
        L65:
            if (r2 >= r6) goto L94
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r7
            r17 = 128(0x80, double:6.3E-322)
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 >= 0) goto L91
            int r4 = r9 << 3
            int r4 = r4 + r2
            r13.f2544f = r4
            java.lang.Object[] r5 = r12.f8716b
            r4 = r5[r4]
            r0.f8710n = r14
            r0.f8701e = r13
            r0.f8702f = r12
            r0.f8703g = r11
            r0.f8704h = r10
            r0.f8705i = r9
            r0.f8708l = r7
            r0.f8706j = r6
            r0.f8707k = r2
            r0.f8709m = r3
            r14.b(r4, r0)
            return r1
        L91:
            long r7 = r7 >> r5
            int r2 = r2 + r3
            goto L65
        L94:
            if (r6 != r5) goto La1
            r8 = r10
            r7 = r11
            r6 = r12
            r2 = r14
            r10 = r9
            r9 = r13
        L9c:
            if (r10 == r8) goto La1
            int r10 = r10 + 1
            goto L42
        La1:
            q2.y r1 = p064q2.y.f10150a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p041l.B.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
