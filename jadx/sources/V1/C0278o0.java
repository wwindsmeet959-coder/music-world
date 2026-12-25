package V1;

import J.InterfaceC0102c0;
import com.ar.music.app.data.MoodDef;
import com.ar.music.app.data.Track;
import com.ar.music.app.data.UserProfile;

/* JADX INFO: renamed from: V1.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0278o0 implements D2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4811d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S2 f4812e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f4813f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f4814g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f4815h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C0278o0(S2 s3, Object obj, Track track, D2.a aVar, int i4) {
        this.f4811d = i4;
        this.f4812e = s3;
        this.f4814g = obj;
        this.f4813f = track;
        this.f4815h = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x011b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0125  */
    /* JADX WARN: Code duplicated, block: B:32:0x012e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0163  */
    /* JADX WARN: Code duplicated, block: B:38:0x0173  */
    /* JADX WARN: Code duplicated, block: B:54:0x0174 A[SYNTHETIC] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v6 java.lang.Object, still in use, count: 2, list:
          (r6v6 java.lang.Object) from 0x0114: PHI (r6 I:??) = (r6v1 java.lang.Object), (r6v6 java.lang.Object) binds: [B:25:0x0113, B:48:0x0114] A[DONT_GENERATE, DONT_INLINE]
          (r6v6 java.lang.Object) from 0x0106: CHECK_CAST (com.ar.music.app.data.UserPlaylist) (r6v6 java.lang.Object)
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
            r59 = this;
            r0 = r59
            int r1 = r0.f4811d
            switch(r1) {
                case 0: goto L20b;
                case 1: goto Lcd;
                case 2: goto La9;
                case 3: goto L5c;
                case 4: goto L35;
                default: goto L7;
            }
        L7:
            java.util.Map r1 = com.ar.music.app.data.MoodsKt.getMOOD_SEARCH_QUERIES()
            java.lang.Object r2 = r0.f4813f
            com.ar.music.app.data.MoodDef r2 = (com.ar.music.app.data.MoodDef) r2
            java.lang.String r3 = r2.getId()
            java.lang.Object r1 = r1.get(r3)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L25
            java.lang.String r1 = r2.getLabel()
            java.lang.String r2 = " songs"
            java.lang.String r1 = B.j.i(r1, r2)
        L25:
            V1.S2 r2 = r0.f4812e
            java.lang.Object r3 = r0.f4814g
            a0.h r3 = (p001a0.h) r3
            java.lang.Object r4 = r0.f4815h
            J.c0 r4 = (J.InterfaceC0102c0) r4
            V1.V3.c(r2, r3, r4, r1)
            q2.y r1 = p064q2.y.f10150a
            return r1
        L35:
            java.lang.Object r1 = r0.f4814g
            J.c0 r1 = (J.InterfaceC0102c0) r1
            java.lang.String r2 = ""
            r1.setValue(r2)
            java.lang.String r1 = "all"
            java.lang.Object r3 = r0.f4815h
            J.c0 r3 = (J.InterfaceC0102c0) r3
            r3.setValue(r1)
            V1.S2 r1 = r0.f4812e
            r1.R(r2)
            java.lang.Object r1 = r0.f4813f
            a0.h r1 = (p001a0.h) r1
            androidx.compose.ui.focus.b r1 = (androidx.compose.ui.focus.b) r1
            r2 = 8
            r3 = 0
            r4 = 1
            r1.a(r3, r2, r4)
            q2.y r1 = p064q2.y.f10150a
            return r1
        L5c:
            java.lang.Object r1 = r0.f4814g
            J.c0 r1 = (J.InterfaceC0102c0) r1
            r2 = 0
            r1.setValue(r2)
            java.lang.Object r1 = r0.f4815h
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r3 = "delete"
            boolean r1 = r1.equals(r3)
            java.lang.Object r3 = r0.f4813f
            com.ar.music.app.data.UserProfile r3 = (com.ar.music.app.data.UserProfile) r3
            r4 = 3
            V1.S2 r5 = r0.f4812e
            java.lang.String r6 = "id"
            if (r1 == 0) goto L90
            java.lang.String r1 = r3.getId()
            r5.getClass()
            E2.l.e(r6, r1)
            s1.a r3 = androidx.lifecycle.N.h(r5)
            V1.w2 r6 = new V1.w2
            r6.<init>(r5, r1, r2)
            Q2.AbstractC0180y.q(r3, r2, r2, r6, r4)
            goto La6
        L90:
            java.lang.String r1 = r3.getId()
            r5.getClass()
            E2.l.e(r6, r1)
            s1.a r3 = androidx.lifecycle.N.h(r5)
            V1.G2 r6 = new V1.G2
            r6.<init>(r5, r1, r2)
            Q2.AbstractC0180y.q(r3, r2, r2, r6, r4)
        La6:
            q2.y r1 = p064q2.y.f10150a
            return r1
        La9:
            java.lang.Object r1 = r0.f4814g
            V1.i4 r1 = (V1.i4) r1
            java.lang.String r1 = r1.f4657c
            java.lang.Object r2 = r0.f4813f
            com.ar.music.app.data.Track r2 = (com.ar.music.app.data.Track) r2
            java.lang.String r2 = r2.getId()
            V1.S2 r3 = r0.f4812e
            r3.N(r1, r2)
            java.lang.String r1 = "Removed from playlist"
            java.lang.String r2 = "default"
            r3.Z(r1, r2)
            java.lang.Object r1 = r0.f4815h
            D2.a r1 = (D2.a) r1
            r1.a()
            q2.y r1 = p064q2.y.f10150a
            return r1
        Lcd:
            java.lang.Object r1 = r0.f4814g
            com.ar.music.app.data.UserPlaylist r1 = (com.ar.music.app.data.UserPlaylist) r1
            java.lang.String r1 = r1.getId()
            java.lang.Object r2 = r0.f4813f
            com.ar.music.app.data.Track r2 = (com.ar.music.app.data.Track) r2
            java.lang.String r2 = r2.getId()
            V1.S2 r3 = r0.f4812e
            r3.getClass()
            java.lang.String r4 = "playlistId"
            E2.l.e(r4, r1)
            java.lang.String r4 = "trackId"
            E2.l.e(r4, r2)
            T2.Q r4 = r3.f4227m
            java.lang.Object r5 = r4.getValue()
            V1.j4 r5 = (V1.j4) r5
            java.util.List r5 = r5.f4701f
            java.util.Iterator r5 = r5.iterator()
        Lfa:
            boolean r6 = r5.hasNext()
            r7 = 0
            if (r6 == 0) goto L113
            java.lang.Object r6 = r5.next()
            r8 = r6
            com.ar.music.app.data.UserPlaylist r8 = (com.ar.music.app.data.UserPlaylist) r8
            java.lang.String r8 = r8.getId()
            boolean r8 = E2.l.a(r8, r1)
            if (r8 == 0) goto Lfa
            goto L114
        L113:
            r6 = r7
        L114:
            r8 = r6
            com.ar.music.app.data.UserPlaylist r8 = (com.ar.music.app.data.UserPlaylist) r8
            if (r8 != 0) goto L11b
            goto L201
        L11b:
            java.util.List r5 = r8.getTrackIds()
            boolean r5 = r5.contains(r2)
            if (r5 == 0) goto L12e
            java.lang.String r1 = "Already in this playlist"
            java.lang.String r2 = "default"
            r3.Z(r1, r2)
            goto L201
        L12e:
            java.util.List r5 = r8.getTrackIds()
            java.util.ArrayList r12 = p067r2.l.R(r5, r2)
            r17 = 119(0x77, float:1.67E-43)
            r18 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            com.ar.music.app.data.UserPlaylist r2 = com.ar.music.app.data.UserPlaylist.copy$default(r8, r9, r10, r11, r12, r13, r14, r15, r17, r18)
        L145:
            java.lang.Object r5 = r4.getValue()
            r8 = r5
            V1.j4 r8 = (V1.j4) r8
            java.util.List r6 = r8.f4701f
            java.util.ArrayList r13 = new java.util.ArrayList
            r9 = 10
            int r9 = p067r2.n.y(r6, r9)
            r13.<init>(r9)
            java.util.Iterator r6 = r6.iterator()
        L15d:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto L178
            java.lang.Object r9 = r6.next()
            com.ar.music.app.data.UserPlaylist r9 = (com.ar.music.app.data.UserPlaylist) r9
            java.lang.String r10 = r9.getId()
            boolean r10 = E2.l.a(r10, r1)
            if (r10 == 0) goto L174
            r9 = r2
        L174:
            r13.add(r9)
            goto L15d
        L178:
            r55 = 0
            r58 = 65535(0xffff, float:9.1834E-41)
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r15 = 0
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
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r56 = 0
            r57 = -33
            V1.j4 r6 = V1.j4.a(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58)
            boolean r5 = r4.h(r5, r6)
            if (r5 == 0) goto L145
            s1.a r1 = androidx.lifecycle.N.h(r3)
            V1.r2 r4 = new V1.r2
            r4.<init>(r3, r2, r7)
            r5 = 3
            Q2.AbstractC0180y.q(r1, r7, r7, r4, r5)
            java.lang.String r1 = r2.getName()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "Added to "
            r2.<init>(r4)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.lang.String r2 = "success"
            r3.Z(r1, r2)
        L201:
            java.lang.Object r1 = r0.f4815h
            D2.a r1 = (D2.a) r1
            r1.a()
            q2.y r1 = p064q2.y.f10150a
            return r1
        L20b:
            java.lang.Object r1 = r0.f4813f
            com.ar.music.app.data.Track r1 = (com.ar.music.app.data.Track) r1
            java.lang.String r1 = r1.getId()
            V1.S2 r2 = r0.f4812e
            java.lang.Object r3 = r0.f4814g
            java.lang.Integer r3 = (java.lang.Integer) r3
            java.lang.Object r4 = r0.f4815h
            java.lang.String r4 = (java.lang.String) r4
            r2.E(r1, r3, r4)
            q2.y r1 = p064q2.y.f10150a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: V1.C0278o0.a():java.lang.Object");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ C0278o0(S2 s3, Object obj, Object obj2, Object obj3, int i4) {
        this.f4811d = i4;
        this.f4812e = s3;
        this.f4813f = obj;
        this.f4814g = obj2;
        this.f4815h = obj3;
    }

    public /* synthetic */ C0278o0(MoodDef moodDef, S2 s3, p001a0.h hVar, InterfaceC0102c0 interfaceC0102c0) {
        this.f4811d = 5;
        this.f4813f = moodDef;
        this.f4812e = s3;
        this.f4814g = hVar;
        this.f4815h = interfaceC0102c0;
    }

    public /* synthetic */ C0278o0(String str, S2 s3, UserProfile userProfile, InterfaceC0102c0 interfaceC0102c0) {
        this.f4811d = 3;
        this.f4815h = str;
        this.f4812e = s3;
        this.f4813f = userProfile;
        this.f4814g = interfaceC0102c0;
    }
}
