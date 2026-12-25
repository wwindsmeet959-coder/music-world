package A;

/* JADX INFO: loaded from: classes.dex */
public final class z extends E2.m implements D2.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f109e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f110f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z(int i4, Object obj) {
        super(0);
        this.f109e = i4;
        this.f110f = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.room.A.access$createNewStatement(androidx.room.A):y1.e */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:153:0x02de */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:198:0x019c */
    /* JADX WARN: Bottom block not found for handler: all -> 0x01b2 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [D2.a, E2.m] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [int] */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r6v1, types: [J.S, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object[]] */
    @Override // D2.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a() {
        /*
            r21 = this;
            r1 = r21
            r0 = 0
            r3 = 1
            int r4 = r1.f109e
            switch(r4) {
                case 0: goto L38e;
                case 1: goto L381;
                case 2: goto L36f;
                case 3: goto L35d;
                case 4: goto L349;
                case 5: goto L32b;
                case 6: goto L321;
                case 7: goto L318;
                case 8: goto L299;
                case 9: goto L261;
                case 10: goto L247;
                case 11: goto L23a;
                case 12: goto L237;
                case 13: goto L1ff;
                case 14: goto L1e8;
                case 15: goto L1c7;
                case 16: goto L112;
                case 17: goto L108;
                case 18: goto Lff;
                case 19: goto Lf6;
                case 20: goto Lf1;
                case 21: goto Le3;
                case 22: goto Lca;
                case 23: goto L7a;
                case 24: goto L46;
                case 25: goto L3d;
                case 26: goto L34;
                case 27: goto L23;
                case 28: goto L17;
                default: goto L9;
            }
        L9:
            java.lang.Object r0 = r1.f110f
            p.A r0 = (p057p.A) r0
            D2.a r0 = r0.f9731L
            if (r0 == 0) goto L14
            r0.a()
        L14:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L17:
            java.lang.Object r0 = r1.f110f
            p.j r0 = (p057p.AbstractC0684j) r0
            D2.a r0 = r0.f9889x
            r0.a()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L23:
            java.lang.Object r0 = r1.f110f
            Q2.w r0 = (Q2.InterfaceC0178w) r0
            u2.i r0 = r0.n()
            float r0 = p053o.AbstractC0644e.i(r0)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            return r0
        L34:
            java.lang.Object r0 = r1.f110f
            n0.e r0 = (p050n0.e) r0
            Q2.w r0 = r0.I0()
            return r0
        L3d:
            java.lang.Object r0 = r1.f110f
            I0.h r0 = (I0.C0091h) r0
            java.lang.Object r0 = r0.f1746g
            Q2.w r0 = (Q2.InterfaceC0178w) r0
            return r0
        L46:
            java.lang.Object r0 = r1.f110f
            l3.j r0 = (l3.j) r0
            h3.l r0 = r0.f8900e
            E2.l.b(r0)
            java.util.List r0 = r0.a()
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = p067r2.n.y(r0, r3)
            r2.<init>(r3)
            java.util.Iterator r0 = r0.iterator()
        L62:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L79
            java.lang.Object r3 = r0.next()
            java.security.cert.Certificate r3 = (java.security.cert.Certificate) r3
            java.lang.String r4 = "null cannot be cast to non-null type java.security.cert.X509Certificate"
            E2.l.c(r4, r3)
            java.security.cert.X509Certificate r3 = (java.security.cert.X509Certificate) r3
            r2.add(r3)
            goto L62
        L79:
            return r2
        L7a:
            java.lang.Object r0 = r1.f110f
            C.c0 r0 = (C.c0) r0
            java.lang.Object r0 = r0.a()
            java.io.File r0 = (java.io.File) r0
            java.lang.String r2 = r0.getName()
            java.lang.String r3 = "getName(...)"
            E2.l.d(r3, r2)
            r3 = 46
            java.lang.String r4 = ""
            java.lang.String r2 = N2.o.X0(r2, r3, r4)
            java.lang.String r3 = "preferences_pb"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto Lad
            java.lang.String r2 = u3.z.f11529e
            java.io.File r0 = r0.getAbsoluteFile()
            java.lang.String r2 = "file.absoluteFile"
            E2.l.d(r2, r0)
            u3.z r0 = p078u1.c.i(r0)
            return r0
        Lad:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "File extension for file: "
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = " does not match required extension for Preferences file: preferences_pb"
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.toString()
            r2.<init>(r0)
            throw r2
        Lca:
            java.lang.Object r0 = r1.f110f
            i0.I r0 = (p031i0.I) r0
            int r2 = r0.f8418n
            J.g0 r0 = r0.f8415k
            int r4 = r0.f()
            if (r2 != r4) goto Le0
            int r2 = r0.f()
            int r2 = r2 + r3
            r0.i(r2)
        Le0:
            q2.y r0 = p064q2.y.f10150a
            return r0
        Le3:
            java.lang.Object r0 = r1.f110f     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lee
            E2.m r0 = (E2.m) r0     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lee
            java.lang.Object r0 = r0.a()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lee
            java.util.List r0 = (java.util.List) r0     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lee
            goto Lf0
        Lee:
            r2.t r0 = p067r2.t.f10570d
        Lf0:
            return r0
        Lf1:
            java.lang.Object r0 = r1.f110f
            java.util.List r0 = (java.util.List) r0
            return r0
        Lf6:
            java.lang.Object r0 = r1.f110f
            androidx.room.A r0 = (androidx.room.A) r0
            y1.e r0 = androidx.room.A.access$createNewStatement(r0)
            return r0
        Lff:
            java.lang.Object r0 = r1.f110f
            c.l r0 = (p008c.l) r0
            androidx.lifecycle.P r0 = androidx.lifecycle.N.g(r0)
            return r0
        L108:
            X1.a r0 = new X1.a
            java.lang.Object r2 = r1.f110f
            X1.b r2 = (X1.b) r2
            r0.<init>(r2)
            return r0
        L112:
            java.lang.Object r0 = r1.f110f
            r4 = r0
            T.w r4 = (T.w) r4
            L.d r5 = r4.f3335f
            monitor-enter(r5)
            boolean r0 = r4.f3332c     // Catch: java.lang.Throwable -> L1b2
            if (r0 != 0) goto L1b4
            r4.f3332c = r3     // Catch: java.lang.Throwable -> L1b2
            L.d r0 = r4.f3335f     // Catch: java.lang.Throwable -> L1aa
            int r6 = r0.f2478f     // Catch: java.lang.Throwable -> L1aa
            if (r6 <= 0) goto L1a2
            java.lang.Object[] r0 = r0.f2476d     // Catch: java.lang.Throwable -> L1aa
            r7 = 0
        L129:
            r8 = r0[r7]     // Catch: java.lang.Throwable -> L1aa
            T.v r8 = (T.v) r8     // Catch: java.lang.Throwable -> L1aa
            l.D r9 = r8.f3324g     // Catch: java.lang.Throwable -> L1aa
            java.lang.Object[] r10 = r9.f8716b     // Catch: java.lang.Throwable -> L1aa
            long[] r11 = r9.f8715a     // Catch: java.lang.Throwable -> L1aa
            int r12 = r11.length     // Catch: java.lang.Throwable -> L1aa
            int r12 = r12 + (-2)
            if (r12 < 0) goto L199
            r13 = 0
        L139:
            r14 = r11[r13]     // Catch: java.lang.Throwable -> L1aa
            long r2 = ~r14     // Catch: java.lang.Throwable -> L1aa
            r16 = 7
            long r2 = r2 << r16
            long r2 = r2 & r14
            r16 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r2 = r2 & r16
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 == 0) goto L18b
            int r2 = r13 - r12
            int r2 = ~r2     // Catch: java.lang.Throwable -> L1aa
            int r2 = r2 >>> 31
            r3 = 8
            int r2 = 8 - r2
            r3 = 0
        L156:
            if (r3 >= r2) goto L181
            r17 = 255(0xff, double:1.26E-321)
            long r17 = r14 & r17
            r19 = 128(0x80, double:6.3E-322)
            int r17 = (r17 > r19 ? 1 : (r17 == r19 ? 0 : -1))
            if (r17 >= 0) goto L174
            int r17 = r13 << 3
            int r17 = r17 + r3
            r18 = r0
            r0 = r10[r17]     // Catch: java.lang.Throwable -> L1aa
            r17 = r10
            D2.c r10 = r8.f3318a     // Catch: java.lang.Throwable -> L1aa
            r10.invoke(r0)     // Catch: java.lang.Throwable -> L1aa
        L171:
            r0 = 8
            goto L179
        L174:
            r18 = r0
            r17 = r10
            goto L171
        L179:
            long r14 = r14 >> r0
            r10 = 1
            int r3 = r3 + r10
            r10 = r17
            r0 = r18
            goto L156
        L181:
            r18 = r0
            r17 = r10
            r0 = 8
            r10 = 1
            if (r2 != r0) goto L19c
            goto L190
        L18b:
            r18 = r0
            r17 = r10
            r10 = 1
        L190:
            if (r13 == r12) goto L19c
            int r13 = r13 + r10
            r3 = r10
            r10 = r17
            r0 = r18
            goto L139
        L199:
            r18 = r0
            r10 = r3
        L19c:
            r9.b()     // Catch: java.lang.Throwable -> L1aa
            int r7 = r7 + r10
            if (r7 < r6) goto L1a4
        L1a2:
            r2 = 0
            goto L1ac
        L1a4:
            r0 = r18
            r3 = 1
            goto L129
        L1a8:
            r2 = 0
            goto L1af
        L1aa:
            r0 = move-exception
            goto L1a8
        L1ac:
            r4.f3332c = r2     // Catch: java.lang.Throwable -> L1b2
            goto L1b4
        L1af:
            r4.f3332c = r2     // Catch: java.lang.Throwable -> L1b2
            throw r0     // Catch: java.lang.Throwable -> L1b2
        L1b2:
            r0 = move-exception
            goto L1c5
        L1b4:
            monitor-exit(r5)
            java.lang.Object r0 = r1.f110f
            T.w r0 = (T.w) r0
            boolean r0 = T.w.a(r0)
            if (r0 != 0) goto L1c2
            q2.y r0 = p064q2.y.f10150a
            return r0
        L1c2:
            r3 = 1
            goto L112
        L1c5:
            monitor-exit(r5)
            throw r0
        L1c7:
            java.lang.Object r2 = r1.f110f
            S0.t r2 = (S0.t) r2
            s0.r r3 = S0.t.g(r2)
            if (r3 == 0) goto L1d8
            boolean r4 = r3.U()
            if (r4 == 0) goto L1d8
            r0 = r3
        L1d8:
            if (r0 == 0) goto L1e2
            P0.j r0 = r2.m0getPopupContentSizebOM6tXw()
            if (r0 == 0) goto L1e2
            r2 = 1
            goto L1e3
        L1e2:
            r2 = 0
        L1e3:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            return r0
        L1e8:
            java.lang.Object r0 = r1.f110f
            S.b r0 = (S.b) r0
            S.n r2 = r0.f3047d
            java.lang.Object r3 = r0.f3050g
            if (r3 == 0) goto L1f7
            java.lang.Object r0 = r2.c(r0, r3)
            return r0
        L1f7:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Value should be initialized"
            r0.<init>(r2)
            throw r0
        L1ff:
            java.lang.Object r2 = r1.f110f
            N0.b r2 = (N0.b) r2
            J.j0 r3 = r2.f2590c
            java.lang.Object r3 = r3.getValue()
            b0.f r3 = (p005b0.f) r3
            long r3 = r3.f7074a
            r5 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L217
            goto L236
        L217:
            J.j0 r3 = r2.f2590c
            java.lang.Object r4 = r3.getValue()
            b0.f r4 = (p005b0.f) r4
            long r4 = r4.f7074a
            boolean r4 = p005b0.f.f(r4)
            if (r4 == 0) goto L228
            goto L236
        L228:
            java.lang.Object r0 = r3.getValue()
            b0.f r0 = (p005b0.f) r0
            long r3 = r0.f7074a
            c0.N r0 = r2.f2588a
            android.graphics.Shader r0 = r0.M(r3)
        L236:
            return r0
        L237:
            java.lang.Object r0 = r1.f110f
            return r0
        L23a:
            android.view.inputmethod.BaseInputConnection r0 = new android.view.inputmethod.BaseInputConnection
            java.lang.Object r2 = r1.f110f
            J0.z r2 = (J0.z) r2
            android.view.View r2 = r2.f2281a
            r3 = 0
            r0.<init>(r2, r3)
            return r0
        L247:
            java.lang.Object r0 = r1.f110f
            I0.h r0 = (I0.C0091h) r0
            java.lang.Object r0 = r0.f1744e
            android.view.View r0 = (android.view.View) r0
            android.content.Context r0 = r0.getContext()
            java.lang.String r2 = "input_method"
            java.lang.Object r0 = r0.getSystemService(r2)
            java.lang.String r2 = "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager"
            E2.l.c(r2, r0)
            android.view.inputmethod.InputMethodManager r0 = (android.view.inputmethod.InputMethodManager) r0
            return r0
        L261:
            java.lang.Object r0 = r1.f110f
            J.z0 r0 = (J.C0147z0) r0
            java.lang.Object r2 = r0.f2180b
            monitor-enter(r2)
            Q2.f r3 = r0.t()     // Catch: java.lang.Throwable -> L296
            T2.Q r4 = r0.f2196r     // Catch: java.lang.Throwable -> L296
            java.lang.Object r4 = r4.getValue()     // Catch: java.lang.Throwable -> L296
            J.t0 r4 = (J.EnumC0135t0) r4     // Catch: java.lang.Throwable -> L296
            J.t0 r5 = J.EnumC0135t0.f2115e     // Catch: java.lang.Throwable -> L296
            int r4 = r4.compareTo(r5)     // Catch: java.lang.Throwable -> L296
            if (r4 <= 0) goto L289
            monitor-exit(r2)
            if (r3 == 0) goto L286
            q2.y r0 = p064q2.y.f10150a
            Q2.h r3 = (Q2.C0164h) r3
            r3.resumeWith(r0)
        L286:
            q2.y r0 = p064q2.y.f10150a
            return r0
        L289:
            java.lang.String r3 = "Recomposer shutdown; frame clock awaiter will never resume"
            java.lang.Throwable r0 = r0.f2182d     // Catch: java.lang.Throwable -> L296
            java.util.concurrent.CancellationException r4 = new java.util.concurrent.CancellationException     // Catch: java.lang.Throwable -> L296
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L296
            r4.initCause(r0)     // Catch: java.lang.Throwable -> L296
            throw r4     // Catch: java.lang.Throwable -> L296
        L296:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        L299:
            java.lang.Object r2 = r1.f110f
            J.m0 r2 = (J.C0122m0) r2
            java.util.ArrayList r3 = r2.f2029a
            int r3 = r3.size()
            l.A r4 = new l.A
            r4.<init>(r3)
            java.util.ArrayList r2 = r2.f2029a
            int r3 = r2.size()
            r5 = 0
        L2af:
            if (r5 >= r3) goto L312
            java.lang.Object r6 = r2.get(r5)
            J.S r6 = (J.S) r6
            java.lang.Object r7 = r6.f1946b
            int r8 = r6.f1945a
            if (r7 == 0) goto L2c9
            J.Q r7 = new J.Q
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.Object r9 = r6.f1946b
            r7.<init>(r8, r9)
            goto L2cd
        L2c9:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r8)
        L2cd:
            int r8 = r4.d(r7)
            if (r8 >= 0) goto L2d5
            r9 = 1
            goto L2d6
        L2d5:
            r9 = 0
        L2d6:
            if (r9 == 0) goto L2da
            r10 = r0
            goto L2de
        L2da:
            java.lang.Object[] r10 = r4.f8697c
            r10 = r10[r8]
        L2de:
            if (r10 != 0) goto L2e1
            goto L2fe
        L2e1:
            boolean r11 = r10 instanceof java.util.List
            if (r11 == 0) goto L2f6
            boolean r11 = r10 instanceof F2.a
            if (r11 == 0) goto L2ed
            boolean r11 = r10 instanceof F2.c
            if (r11 == 0) goto L2f6
        L2ed:
            java.util.List r10 = E2.A.b(r10)
            r10.add(r6)
            r6 = r10
            goto L2fe
        L2f6:
            java.lang.Object[] r6 = new java.lang.Object[]{r10, r6}
            java.util.ArrayList r6 = p067r2.m.v(r6)
        L2fe:
            if (r9 == 0) goto L30b
            int r8 = ~r8
            java.lang.Object[] r9 = r4.f8696b
            r9[r8] = r7
            java.lang.Object[] r7 = r4.f8697c
            r7[r8] = r6
        L309:
            r6 = 1
            goto L310
        L30b:
            java.lang.Object[] r7 = r4.f8697c
            r7[r8] = r6
            goto L309
        L310:
            int r5 = r5 + r6
            goto L2af
        L312:
            J.b0 r0 = new J.b0
            r0.<init>(r4)
            return r0
        L318:
            java.lang.Object r0 = r1.f110f
            u0.i r0 = (p077u0.C0810i) r0
            java.lang.Object r0 = r0.a()
            return r0
        L321:
            java.lang.Object r0 = r1.f110f
            F.b r0 = (F.C0058b) r0
            p077u0.AbstractC0807f.n(r0)
            q2.y r0 = p064q2.y.f10150a
            return r0
        L32b:
            java.lang.Object r0 = r1.f110f
            F.a r0 = (F.C0057a) r0
            J.j0 r2 = r0.f915m
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            r3 = 1
            r2 = r2 ^ r3
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            J.j0 r0 = r0.f915m
            r0.setValue(r2)
            q2.y r0 = p064q2.y.f10150a
            return r0
        L349:
            o.o r0 = C.L.f387a
            java.lang.Object r0 = r1.f110f
            J.X0 r0 = (J.X0) r0
            java.lang.Object r0 = r0.getValue()
            b0.c r0 = (p005b0.c) r0
            long r2 = r0.f7060a
            b0.c r0 = new b0.c
            r0.<init>(r2)
            return r0
        L35d:
            java.lang.Object r2 = r1.f110f
            B.m r2 = (B.m) r2
            r2.f233B = r0
            p077u0.AbstractC0807f.p(r2)
            p077u0.AbstractC0807f.o(r2)
            p077u0.AbstractC0807f.n(r2)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L36f:
            java.lang.Object r2 = r1.f110f
            B.i r2 = (B.i) r2
            r2.f215F = r0
            p077u0.AbstractC0807f.p(r2)
            p077u0.AbstractC0807f.o(r2)
            p077u0.AbstractC0807f.n(r2)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L381:
            android.view.inputmethod.BaseInputConnection r0 = new android.view.inputmethod.BaseInputConnection
            java.lang.Object r2 = r1.f110f
            A.H r2 = (A.H) r2
            android.view.View r2 = r2.f31a
            r3 = 0
            r0.<init>(r2, r3)
            return r0
        L38e:
            java.lang.Object r0 = r1.f110f
            A.A r0 = (A.A) r0
            java.lang.Object r0 = r0.f1e
            android.view.View r0 = (android.view.View) r0
            android.content.Context r0 = r0.getContext()
            java.lang.String r2 = "input_method"
            java.lang.Object r0 = r0.getSystemService(r2)
            java.lang.String r2 = "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager"
            E2.l.c(r2, r0)
            android.view.inputmethod.InputMethodManager r0 = (android.view.inputmethod.InputMethodManager) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: A.z.a():java.lang.Object");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: D2.a */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public z(D2.a aVar) {
        super(0);
        this.f109e = 21;
        this.f110f = (E2.m) aVar;
    }
}
