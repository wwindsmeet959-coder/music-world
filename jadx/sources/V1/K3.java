package V1;

import com.ar.music.app.data.UserProfile;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class K3 implements D2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S2 f4002e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ UserProfile f4003f;

    public /* synthetic */ K3(S2 s3, UserProfile userProfile, int i4) {
        this.f4001d = i4;
        this.f4002e = s3;
        this.f4003f = userProfile;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0055 A[LOOP:1: B:16:0x0055->B:21:0x00f5, LOOP_START, PHI: r10 r15
      0x0055: PHI (r10v1 V1.S2) = (r10v0 V1.S2), (r10v3 V1.S2) binds: [B:14:0x0051, B:21:0x00f5] A[DONT_GENERATE, DONT_INLINE]
      0x0055: PHI (r15v1 T2.Q) = (r15v0 T2.Q), (r15v3 T2.Q) binds: [B:14:0x0051, B:21:0x00f5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x00f5 A[LOOP:1: B:16:0x0055->B:21:0x00f5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x00cb A[SYNTHETIC] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v7 java.lang.Object, still in use, count: 2, list:
          (r3v7 java.lang.Object) from 0x004d: PHI (r3 I:??) = (r3v1 java.lang.Object), (r3v7 java.lang.Object) binds: [B:12:0x004c, B:23:0x004d] A[DONT_GENERATE, DONT_INLINE]
          (r3v7 java.lang.Object) from 0x003f: CHECK_CAST (com.ar.music.app.data.UserProfile) (r3v7 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // D2.a
    public final java.lang.Object a() {
        /*
            r57 = this;
            r0 = r57
            int r1 = r0.f4001d
            switch(r1) {
                case 0: goto L15;
                default: goto L7;
            }
        L7:
            com.ar.music.app.data.UserProfile r1 = r0.f4003f
            java.lang.String r1 = r1.getId()
            V1.S2 r2 = r0.f4002e
            r2.D(r1)
            q2.y r1 = p064q2.y.f10150a
            return r1
        L15:
            com.ar.music.app.data.UserProfile r1 = r0.f4003f
            java.lang.String r1 = r1.getId()
            V1.S2 r10 = r0.f4002e
            r10.getClass()
            java.lang.String r2 = "id"
            E2.l.e(r2, r1)
            T2.Q r15 = r10.f4227m
            java.lang.Object r2 = r15.getValue()
            V1.j4 r2 = (V1.j4) r2
            java.util.List r2 = r2.f4703h
            java.util.Iterator r2 = r2.iterator()
        L33:
            boolean r3 = r2.hasNext()
            r14 = 0
            if (r3 == 0) goto L4c
            java.lang.Object r3 = r2.next()
            r4 = r3
            com.ar.music.app.data.UserProfile r4 = (com.ar.music.app.data.UserProfile) r4
            java.lang.String r4 = r4.getId()
            boolean r4 = E2.l.a(r4, r1)
            if (r4 == 0) goto L33
            goto L4d
        L4c:
            r3 = r14
        L4d:
            r53 = r3
            com.ar.music.app.data.UserProfile r53 = (com.ar.music.app.data.UserProfile) r53
            if (r53 != 0) goto L55
            goto Lf2
        L55:
            java.lang.Object r13 = r15.getValue()
            r2 = r13
            V1.j4 r2 = (V1.j4) r2
            r49 = 0
            r52 = 65535(0xffff, float:9.1834E-41)
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r16 = 0
            r54 = r13
            r13 = r16
            r14 = r16
            r55 = r15
            r15 = r16
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r50 = 0
            r51 = -257(0xfffffffffffffeff, float:NaN)
            r56 = r10
            r10 = r1
            V1.j4 r2 = V1.j4.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52)
            r4 = r54
            r3 = r55
            boolean r2 = r3.h(r4, r2)
            if (r2 == 0) goto Lf5
            s1.a r2 = androidx.lifecycle.N.h(r56)
            V1.J2 r3 = new V1.J2
            r4 = r56
            r5 = 0
            r3.<init>(r4, r1, r5)
            r1 = 3
            Q2.AbstractC0180y.q(r2, r5, r5, r3, r1)
            java.lang.String r1 = r53.getUsername()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Switched to @"
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.lang.String r2 = "success"
            r4.Z(r1, r2)
        Lf2:
            q2.y r1 = p064q2.y.f10150a
            return r1
        Lf5:
            r15 = r3
            r10 = r56
            r14 = 0
            goto L55
        */
        throw new UnsupportedOperationException("Method not decompiled: V1.K3.a():java.lang.Object");
    }
}
