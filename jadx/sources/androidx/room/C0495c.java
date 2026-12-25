package androidx.room;

import Q2.InterfaceC0178w;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: androidx.room.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0495c extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public S2.c f6985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f6987f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ A.A f6988g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ S2.e f6989h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Callable f6990i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ S2.e f6991j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0495c(v vVar, A.A a3, S2.e eVar, Callable callable, S2.e eVar2, p079u2.d dVar) {
        super(2, dVar);
        this.f6987f = vVar;
        this.f6988g = a3;
        this.f6989h = eVar;
        this.f6990i = callable;
        this.f6991j = eVar2;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        Callable callable = this.f6990i;
        S2.e eVar = this.f6991j;
        return new C0495c(this.f6987f, this.f6988g, this.f6989h, callable, eVar, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0495c) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0155 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x015e A[Catch: all -> 0x001b, TRY_LEAVE, TryCatch #2 {all -> 0x001b, blocks: (B:7:0x0014, B:63:0x014b, B:66:0x0156, B:68:0x015e, B:14:0x0028, B:62:0x0144), top: B:82:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0174 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x0172 -> B:63:0x014b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // w2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            r18 = this;
            r1 = r18
            v2.a r0 = p083v2.a.f12117d
            int r2 = r1.f6986e
            A.A r3 = r1.f6988g
            androidx.room.v r4 = r1.f6987f
            r5 = 1
            r6 = 2
            if (r2 == 0) goto L30
            if (r2 == r5) goto L26
            if (r2 != r6) goto L1e
            S2.c r2 = r1.f6985d
            p064q2.a.e(r19)     // Catch: java.lang.Throwable -> L1b
            r8 = r6
            r6 = r2
            goto L14b
        L1b:
            r0 = move-exception
            goto L17f
        L1e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L26:
            S2.c r2 = r1.f6985d
            p064q2.a.e(r19)     // Catch: java.lang.Throwable -> L1b
            r6 = r2
            r2 = r19
            goto L156
        L30:
            p064q2.a.e(r19)
            androidx.room.r r2 = r4.getInvalidationTracker()
            r2.getClass()
            java.lang.Object r7 = r3.f1e
            java.lang.String[] r7 = (java.lang.String[]) r7
            s2.g r8 = new s2.g
            r8.<init>()
            int r9 = r7.length
            r10 = 0
            r11 = r10
        L46:
            if (r11 >= r9) goto L7d
            r12 = r7[r11]
            java.util.Locale r13 = java.util.Locale.US
            java.lang.String r14 = "US"
            E2.l.d(r14, r13)
            java.lang.String r14 = r12.toLowerCase(r13)
            java.lang.String r15 = "this as java.lang.String).toLowerCase(locale)"
            E2.l.d(r15, r14)
            java.util.HashMap r6 = r2.f7026c
            boolean r14 = r6.containsKey(r14)
            if (r14 == 0) goto L76
            java.lang.String r12 = r12.toLowerCase(r13)
            E2.l.d(r15, r12)
            java.lang.Object r6 = r6.get(r12)
            E2.l.b(r6)
            java.util.Collection r6 = (java.util.Collection) r6
            r8.addAll(r6)
            goto L79
        L76:
            r8.add(r12)
        L79:
            int r11 = r11 + 1
            r6 = 2
            goto L46
        L7d:
            s2.g r6 = p018f.b.e(r8)
            java.lang.String[] r7 = new java.lang.String[r10]
            java.lang.Object[] r6 = r6.toArray(r7)
            java.lang.String[] r6 = (java.lang.String[]) r6
            java.util.ArrayList r7 = new java.util.ArrayList
            int r8 = r6.length
            r7.<init>(r8)
            int r8 = r6.length
            r9 = r10
        L91:
            if (r9 >= r8) goto Lc1
            r11 = r6[r9]
            java.util.LinkedHashMap r12 = r2.f7027d
            java.util.Locale r13 = java.util.Locale.US
            java.lang.String r14 = "US"
            E2.l.d(r14, r13)
            java.lang.String r13 = r11.toLowerCase(r13)
            java.lang.String r14 = "this as java.lang.String).toLowerCase(locale)"
            E2.l.d(r14, r13)
            java.lang.Object r12 = r12.get(r13)
            java.lang.Integer r12 = (java.lang.Integer) r12
            if (r12 == 0) goto Lb5
            r7.add(r12)
            int r9 = r9 + 1
            goto L91
        Lb5:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "There is no table with name "
            java.lang.String r2 = r2.concat(r11)
            r0.<init>(r2)
            throw r0
        Lc1:
            int[] r7 = p067r2.l.X(r7)
            androidx.room.p r8 = new androidx.room.p
            r8.<init>(r3, r7, r6)
            k.f r6 = r2.f7033j
            monitor-enter(r6)
            k.f r9 = r2.f7033j     // Catch: java.lang.Throwable -> L187
            k.c r11 = r9.a(r3)     // Catch: java.lang.Throwable -> L187
            if (r11 == 0) goto Ld8
            java.lang.Object r8 = r11.f8642e     // Catch: java.lang.Throwable -> L187
            goto Lf2
        Ld8:
            k.c r11 = new k.c     // Catch: java.lang.Throwable -> L187
            r11.<init>(r3, r8)     // Catch: java.lang.Throwable -> L187
            int r8 = r9.f8651g     // Catch: java.lang.Throwable -> L187
            int r8 = r8 + r5
            r9.f8651g = r8     // Catch: java.lang.Throwable -> L187
            k.c r8 = r9.f8649e     // Catch: java.lang.Throwable -> L187
            if (r8 != 0) goto Leb
            r9.f8648d = r11     // Catch: java.lang.Throwable -> L187
            r9.f8649e = r11     // Catch: java.lang.Throwable -> L187
            goto Lf1
        Leb:
            r8.f8643f = r11     // Catch: java.lang.Throwable -> L187
            r11.f8644g = r8     // Catch: java.lang.Throwable -> L187
            r9.f8649e = r11     // Catch: java.lang.Throwable -> L187
        Lf1:
            r8 = 0
        Lf2:
            androidx.room.p r8 = (androidx.room.p) r8     // Catch: java.lang.Throwable -> L187
            monitor-exit(r6)
            if (r8 != 0) goto L144
            I1.c r6 = r2.f7032i
            int r8 = r7.length
            int[] r7 = java.util.Arrays.copyOf(r7, r8)
            r6.getClass()
            java.lang.String r8 = "tableIds"
            E2.l.e(r8, r7)
            monitor-enter(r6)
            int r8 = r7.length     // Catch: java.lang.Throwable -> L123
            r9 = r10
        L109:
            if (r10 >= r8) goto L128
            r11 = r7[r10]     // Catch: java.lang.Throwable -> L123
            java.lang.Object r12 = r6.f1788b     // Catch: java.lang.Throwable -> L123
            long[] r12 = (long[]) r12     // Catch: java.lang.Throwable -> L123
            r13 = r12[r11]     // Catch: java.lang.Throwable -> L123
            r16 = 1
            long r16 = r13 + r16
            r12[r11] = r16     // Catch: java.lang.Throwable -> L123
            r11 = 0
            int r11 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r11 != 0) goto L125
            r6.f1787a = r5     // Catch: java.lang.Throwable -> L123
            r9 = r5
            goto L125
        L123:
            r0 = move-exception
            goto L142
        L125:
            int r10 = r10 + 1
            goto L109
        L128:
            monitor-exit(r6)
            if (r9 == 0) goto L144
            com.ar.music.app.data.db.ArDatabase_Impl r6 = r2.f7024a
            boolean r7 = r6.isOpenInternal()
            if (r7 != 0) goto L134
            goto L144
        L134:
            y1.b r6 = r6.getOpenHelper()
            z1.g r6 = (p096z1.g) r6
            y1.a r6 = r6.b()
            r2.d(r6)
            goto L144
        L142:
            monitor-exit(r6)
            throw r0
        L144:
            S2.e r2 = r1.f6989h     // Catch: java.lang.Throwable -> L1b
            S2.c r6 = new S2.c     // Catch: java.lang.Throwable -> L1b
            r6.<init>(r2)     // Catch: java.lang.Throwable -> L1b
        L14b:
            r1.f6985d = r6     // Catch: java.lang.Throwable -> L1b
            r1.f6986e = r5     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r2 = r6.b(r1)     // Catch: java.lang.Throwable -> L1b
            if (r2 != r0) goto L156
            return r0
        L156:
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.Throwable -> L1b
            boolean r2 = r2.booleanValue()     // Catch: java.lang.Throwable -> L1b
            if (r2 == 0) goto L175
            r6.c()     // Catch: java.lang.Throwable -> L1b
            java.util.concurrent.Callable r2 = r1.f6990i     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r2 = r2.call()     // Catch: java.lang.Throwable -> L1b
            S2.e r7 = r1.f6991j     // Catch: java.lang.Throwable -> L1b
            r1.f6985d = r6     // Catch: java.lang.Throwable -> L1b
            r8 = 2
            r1.f6986e = r8     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r2 = r7.m(r2, r1)     // Catch: java.lang.Throwable -> L1b
            if (r2 != r0) goto L14b
            return r0
        L175:
            androidx.room.r r0 = r4.getInvalidationTracker()
            r0.b(r3)
            q2.y r0 = p064q2.y.f10150a
            return r0
        L17f:
            androidx.room.r r2 = r4.getInvalidationTracker()
            r2.b(r3)
            throw r0
        L187:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.C0495c.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
