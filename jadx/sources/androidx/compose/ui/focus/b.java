package androidx.compose.ui.focus;

import C.S;
import D2.c;
import E2.w;
import J.C0134t;
import L.d;
import P0.k;
import Q2.a0;
import T.s;
import V.p;
import V.q;
import android.view.KeyEvent;
import f3.j;
import java.util.ArrayList;
import p001a0.e;
import p001a0.f;
import p001a0.g;
import p001a0.h;
import p001a0.l;
import p001a0.m;
import p001a0.t;
import p013d1.r;
import p041l.G;
import p041l.v;
import p053o.AbstractC0649j;
import p077u0.AbstractC0807f;
import p077u0.AbstractC0815n;
import p077u0.D;
import p077u0.n0;
import p081v0.C0886n;

/* JADX INFO: loaded from: classes.dex */
public final class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f5831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a0 f5832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f5833c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f5834d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0886n f5835e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f f5837g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public v f5840j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t f5836f = new t();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final S f5838h = new S();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q f5839i = new FocusPropertiesElement(new m()).c(new p077u0.S() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$modifier$2
        public final boolean equals(Object obj) {
            return obj == this;
        }

        @Override // p077u0.S
        public final p f() {
            return this.f5828a.f5836f;
        }

        @Override // p077u0.S
        public final /* bridge */ /* synthetic */ void g(p pVar) {
        }

        public final int hashCode() {
            return this.f5828a.f5836f.hashCode();
        }
    });

    public b(a0 a0Var, j jVar, a0 a0Var2, e eVar, e eVar2, C0886n c0886n) {
        this.f5831a = jVar;
        this.f5832b = a0Var2;
        this.f5833c = eVar;
        this.f5834d = eVar2;
        this.f5835e = c0886n;
        this.f5837g = new f(a0Var, new e(0, this, b.class, "invalidateOwnerFocusState", "invalidateOwnerFocusState()V", 0, 1));
    }

    public final boolean a(boolean z3, int i4, boolean z4) {
        int iB;
        S s3 = this.f5838h;
        g gVar = g.f5564g;
        try {
            if (s3.f403b) {
                S.a(s3);
            }
            s3.f403b = true;
            ((d) s3.f405d).c(gVar);
            t tVar = this.f5836f;
            boolean zE = (z3 || !((iB = AbstractC0649j.b(p001a0.d.u(tVar, i4))) == 1 || iB == 2 || iB == 3)) ? p001a0.d.e(tVar, z3, true) : false;
            S.b(s3);
            if (zE && z4) {
                this.f5833c.a();
            }
            return zE;
        } catch (Throwable th) {
            S.b(s3);
            throw th;
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:140:0x03ff */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:189:0x0493 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:288:0x05b9 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:321:0x061b */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:380:0x05cb */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:382:0x057f */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:384:0x057f */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:387:0x05c2 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:394:0x062e */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:396:0x05e2 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:398:0x05e2 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:401:0x0624 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:408:0x042c */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:416:0x0412 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:420:0x03cc */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:421:0x03cc */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:425:0x0408 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:430:0x04c0 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:439:0x04a6 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:442:0x0460 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:443:0x0460 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:447:0x049c */
    /* JADX WARN: Code duplicated, block: B:100:0x038f  */
    /* JADX WARN: Code duplicated, block: B:102:0x0395  */
    /* JADX WARN: Code duplicated, block: B:105:0x039a  */
    /* JADX WARN: Code duplicated, block: B:107:0x039e  */
    /* JADX WARN: Code duplicated, block: B:110:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:112:0x03a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:115:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:117:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:119:0x03c2 A[ADDED_TO_REGION, LOOP:14: B:119:0x03c2->B:149:0x0417, LOOP_START, PHI: r6
      0x03c2: PHI (r6v31 V.p) = (r6v25 V.p), (r6v32 V.p) binds: [B:118:0x03c0, B:149:0x0417] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:120:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:122:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:124:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:127:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:129:0x03da  */
    /* JADX WARN: Code duplicated, block: B:152:0x0420  */
    /* JADX WARN: Code duplicated, block: B:159:0x0430  */
    /* JADX WARN: Code duplicated, block: B:160:0x0436  */
    /* JADX WARN: Code duplicated, block: B:162:0x043c  */
    /* JADX WARN: Code duplicated, block: B:164:0x0442  */
    /* JADX WARN: Code duplicated, block: B:166:0x044a  */
    /* JADX WARN: Code duplicated, block: B:168:0x0456 A[ADDED_TO_REGION, LOOP:18: B:168:0x0456->B:198:0x04ab, LOOP_START, PHI: r2
      0x0456: PHI (r2v25 V.p) = (r2v19 V.p), (r2v26 V.p) binds: [B:167:0x0454, B:198:0x04ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:169:0x0458  */
    /* JADX WARN: Code duplicated, block: B:171:0x045e  */
    /* JADX WARN: Code duplicated, block: B:173:0x0462  */
    /* JADX WARN: Code duplicated, block: B:176:0x0468  */
    /* JADX WARN: Code duplicated, block: B:178:0x046e  */
    /* JADX WARN: Code duplicated, block: B:201:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:208:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:209:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:211:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:213:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:215:0x04db  */
    /* JADX WARN: Code duplicated, block: B:217:0x04e7 A[ADDED_TO_REGION, LOOP:4: B:217:0x04e7->B:249:0x0545, LOOP_START, PHI: r0 r5
      0x04e7: PHI (r0v64 V.p) = (r0v18 V.p), (r0v65 V.p) binds: [B:216:0x04e5, B:249:0x0545] A[DONT_GENERATE, DONT_INLINE]
      0x04e7: PHI (r5v9 java.util.ArrayList) = (r5v7 java.util.ArrayList), (r5v10 java.util.ArrayList) binds: [B:216:0x04e5, B:249:0x0545] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:218:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:220:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:222:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:225:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:227:0x0502  */
    /* JADX WARN: Code duplicated, block: B:266:0x057a  */
    /* JADX WARN: Code duplicated, block: B:269:0x0581  */
    /* JADX WARN: Code duplicated, block: B:275:0x058f  */
    /* JADX WARN: Code duplicated, block: B:299:0x05dc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:301:0x05de  */
    /* JADX WARN: Code duplicated, block: B:303:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:308:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:331:0x0636  */
    /* JADX WARN: Code duplicated, block: B:333:0x063d  */
    /* JADX WARN: Code duplicated, block: B:337:0x064b A[LOOP:12: B:332:0x063b->B:337:0x064b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:338:0x064f A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:339:0x0651  */
    /* JADX WARN: Code duplicated, block: B:342:0x0658  */
    /* JADX WARN: Code duplicated, block: B:348:0x039f A[EDGE_INSN: B:348:0x039f->B:108:0x039f BREAK  A[LOOP:2: B:99:0x038d->B:106:0x039b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:350:0x039b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:359:0x0545 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:365:0x04f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:376:0x058d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:379:0x0585 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:391:0x05f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:393:0x05e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:404:0x0649 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:405:0x0429 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:407:0x042b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:408:0x042c A[EDGE_INSN: B:408:0x042c->B:157:0x042c BREAK  A[LOOP:13: B:116:0x03b4->B:410:0x03b4, LOOP_LABEL: LOOP:13: B:116:0x03b4->B:410:0x03b4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:414:0x0417 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:416:0x0412 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:427:0x04bd A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:429:0x04bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:430:0x04c0 A[EDGE_INSN: B:430:0x04c0->B:206:0x04c0 BREAK  A[LOOP:17: B:165:0x0448->B:432:0x0448, LOOP_LABEL: LOOP:17: B:165:0x0448->B:432:0x0448], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:436:0x04ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:439:0x04a6 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:465:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x037e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0384  */
    /* JADX WARN: Code duplicated, block: B:98:0x038a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v105 */
    /* JADX WARN: Type inference failed for: r0v106 */
    /* JADX WARN: Type inference failed for: r0v19, types: [V.p] */
    /* JADX WARN: Type inference failed for: r0v20, types: [V.p] */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v44, types: [V.p] */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v46, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v47 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v49 */
    /* JADX WARN: Type inference failed for: r0v50 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35, types: [V.p] */
    /* JADX WARN: Type inference failed for: r2v36, types: [V.p] */
    /* JADX WARN: Type inference failed for: r2v42, types: [V.p] */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v49, types: [L.d] */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16, types: [V.p] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18, types: [V.p] */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [L.d] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34, types: [V.p] */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36, types: [V.p] */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45, types: [L.d] */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v48, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v51 */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX WARN: Type inference failed for: r7v53 */
    /* JADX WARN: Type inference failed for: r7v54 */
    /* JADX WARN: Type inference failed for: r7v75 */
    /* JADX WARN: Type inference failed for: r7v76 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v100 */
    /* JADX WARN: Type inference failed for: r8v101 */
    /* JADX WARN: Type inference failed for: r8v102 */
    /* JADX WARN: Type inference failed for: r8v103 */
    /* JADX WARN: Type inference failed for: r8v104 */
    /* JADX WARN: Type inference failed for: r8v105 */
    /* JADX WARN: Type inference failed for: r8v106 */
    /* JADX WARN: Type inference failed for: r8v107 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21, types: [L.d] */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26, types: [L.d] */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v39, types: [L.d] */
    /* JADX WARN: Type inference failed for: r8v45 */
    /* JADX WARN: Type inference failed for: r8v48 */
    /* JADX WARN: Type inference failed for: r8v49 */
    /* JADX WARN: Type inference failed for: r8v50 */
    /* JADX WARN: Type inference failed for: r8v51, types: [L.d] */
    /* JADX WARN: Type inference failed for: r8v98 */
    /* JADX WARN: Type inference failed for: r8v99 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17, types: [L.d] */
    /* JADX WARN: Type inference failed for: r9v50 */
    /* JADX WARN: Type inference failed for: r9v51 */
    /* JADX WARN: Type inference failed for: r9v52 */
    public final boolean b(KeyEvent keyEvent, D2.a aVar) {
        b bVar;
        int iNumberOfTrailingZeros;
        t tVar;
        t tVarG;
        p pVar;
        p pVar2;
        D dV;
        ?? F3;
        Object obj;
        p pVar3;
        C0134t c0134t;
        ?? r7;
        p pVar4;
        D dV2;
        ?? F4;
        Object obj2;
        C0134t c0134t2;
        ?? r8;
        p pVar5;
        p pVar6;
        D dV3;
        ArrayList arrayList;
        KeyEvent keyEvent2;
        ?? F5;
        ?? r4;
        boolean z3;
        ?? F6;
        ?? r9;
        int size;
        int i4;
        int size2;
        C0134t c0134t3;
        p pVarF;
        d dVar;
        p pVar7;
        p pVar8;
        int i5;
        long j4;
        long j5;
        int iB;
        if (this.f5837g.a()) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching key event while focus system is invalidated.");
            return false;
        }
        long jP = p046m0.d.P(keyEvent);
        int iX = p046m0.d.X(keyEvent);
        if (!p018f.b.f(iX, 2)) {
            if (p018f.b.f(iX, 1)) {
                bVar = this;
                v vVar = bVar.f5840j;
                if (vVar == null || !vVar.a(jP)) {
                    return false;
                }
                v vVar2 = bVar.f5840j;
                if (vVar2 != null) {
                    int iHashCode = Long.hashCode(jP) * (-862048943);
                    int i6 = iHashCode ^ (iHashCode << 16);
                    int i7 = i6 & 127;
                    int i8 = vVar2.f8797c;
                    int i9 = (i6 >>> 7) & i8;
                    int i10 = 0;
                    loop23: while (true) {
                        long[] jArr = vVar2.f8795a;
                        int i11 = i9 >> 3;
                        int i12 = (i9 & 7) << 3;
                        long j6 = ((jArr[i11 + 1] << (64 - i12)) & ((-i12) >> 63)) | (jArr[i11] >>> i12);
                        long j7 = (((long) i7) * 72340172838076673L) ^ j6;
                        for (long j8 = (~j7) & (j7 - 72340172838076673L) & (-9187201950435737472L); j8 != 0; j8 &= j8 - 1) {
                            iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j8) >> 3) + i9) & i8;
                            if (vVar2.f8796b[iNumberOfTrailingZeros] == jP) {
                                break loop23;
                            }
                        }
                        if ((j6 & ((~j6) << 6) & (-9187201950435737472L)) != 0) {
                            iNumberOfTrailingZeros = -1;
                            break;
                        }
                        i10 += 8;
                        i9 = (i9 + i10) & i8;
                    }
                    if (iNumberOfTrailingZeros >= 0) {
                        vVar2.f8798d--;
                        long[] jArr2 = vVar2.f8795a;
                        int i13 = vVar2.f8797c;
                        int i14 = iNumberOfTrailingZeros >> 3;
                        int i15 = (iNumberOfTrailingZeros & 7) << 3;
                        long j9 = (jArr2[i14] & (~(255 << i15))) | (254 << i15);
                        jArr2[i14] = j9;
                        jArr2[(((iNumberOfTrailingZeros - 7) & i13) + (i13 & 7)) >> 3] = j9;
                    }
                }
            }
            tVar = bVar.f5836f;
            tVarG = p001a0.d.g(tVar);
            if (tVarG != null) {
                pVar7 = tVarG.f3689d;
                if (pVar7.f3701p) {
                    r.r("visitLocalDescendants called on an unattached node");
                    throw null;
                }
                if ((pVar7.f3692g & 9216) != 0) {
                    pVar3 = null;
                    for (pVar8 = pVar7.f3694i; pVar8 != null; pVar8 = pVar8.f3694i) {
                        i5 = pVar8.f3691f;
                        if ((i5 & 9216) == 0) {
                            if ((i5 & 1024) != 0) {
                                break;
                            }
                            pVar3 = pVar8;
                        }
                    }
                } else {
                    pVar3 = null;
                }
                if (pVar3 == null) {
                    if (tVarG != null) {
                        pVar4 = tVarG.f3689d;
                        if (pVar4.f3701p) {
                            throw new IllegalStateException("visitAncestors called on an unattached node");
                        }
                        dV2 = AbstractC0807f.v(tVarG);
                        loop13: while (true) {
                            if (dV2 != null) {
                                F4 = 0;
                                break;
                            }
                            if ((((p) dV2.f11148y.f2110f).f3692g & 8192) != 0) {
                                while (pVar4 != null) {
                                    if ((pVar4.f3691f & 8192) != 0) {
                                        r8 = 0;
                                        F4 = pVar4;
                                        while (F4 != 0) {
                                            if (F4 instanceof p046m0.e) {
                                                break loop13;
                                            }
                                            if ((F4.f3691f & 8192) == 0 && (F4 instanceof AbstractC0815n)) {
                                                p pVar9 = ((AbstractC0815n) F4).f11357r;
                                                ?? dVar2 = r8;
                                                ?? r10 = F4;
                                                int i16 = 0;
                                                while (pVar9 != null) {
                                                    if ((pVar9.f3691f & 8192) != 0) {
                                                        i16++;
                                                        dVar2 = dVar2;
                                                        if (i16 == 1) {
                                                            r10 = pVar9;
                                                        } else {
                                                            if (dVar2 == 0) {
                                                                dVar2 = new d(new p[16]);
                                                            }
                                                            if (r10 != 0) {
                                                                dVar2.c(r10);
                                                                r10 = 0;
                                                            }
                                                            dVar2.c(pVar9);
                                                        }
                                                    }
                                                    pVar9 = pVar9.f3694i;
                                                    r10 = r10;
                                                    dVar2 = dVar2;
                                                }
                                                if (i16 == 1) {
                                                    F4 = r10;
                                                    r8 = dVar2;
                                                } else {
                                                    r8 = dVar2;
                                                }
                                            }
                                            F4 = AbstractC0807f.f(r8);
                                        }
                                    }
                                    pVar4 = pVar4.f3693h;
                                }
                            }
                            dV2 = dV2.s();
                            pVar4 = (dV2 != null || (c0134t2 = dV2.f11148y) == null) ? null : (n0) c0134t2.f2109e;
                        }
                        obj2 = (p046m0.e) F4;
                        if (obj2 != null) {
                            pVar3 = ((p) obj2).f3689d;
                        } else {
                            pVar = tVar.f3689d;
                            if (pVar.f3701p) {
                                throw new IllegalStateException("visitAncestors called on an unattached node");
                            }
                            pVar2 = pVar.f3693h;
                            dV = AbstractC0807f.v(tVar);
                            loop17: while (true) {
                                if (dV != null) {
                                    F3 = 0;
                                    break;
                                }
                                if ((((p) dV.f11148y.f2110f).f3692g & 8192) != 0) {
                                    while (pVar2 != null) {
                                        if ((pVar2.f3691f & 8192) != 0) {
                                            F3 = pVar2;
                                            r7 = 0;
                                            while (F3 != 0) {
                                                if (F3 instanceof p046m0.e) {
                                                    break loop17;
                                                }
                                                if ((F3.f3691f & 8192) == 0 && (F3 instanceof AbstractC0815n)) {
                                                    p pVar10 = ((AbstractC0815n) F3).f11357r;
                                                    ?? dVar3 = r7;
                                                    ?? r11 = F3;
                                                    int i17 = 0;
                                                    while (pVar10 != null) {
                                                        if ((pVar10.f3691f & 8192) != 0) {
                                                            i17++;
                                                            dVar3 = dVar3;
                                                            if (i17 == 1) {
                                                                r11 = pVar10;
                                                            } else {
                                                                if (dVar3 == 0) {
                                                                    dVar3 = new d(new p[16]);
                                                                }
                                                                if (r11 != 0) {
                                                                    dVar3.c(r11);
                                                                    r11 = 0;
                                                                }
                                                                dVar3.c(pVar10);
                                                            }
                                                        }
                                                        pVar10 = pVar10.f3694i;
                                                        r11 = r11;
                                                        dVar3 = dVar3;
                                                    }
                                                    if (i17 == 1) {
                                                        F3 = r11;
                                                        r7 = dVar3;
                                                    } else {
                                                        r7 = dVar3;
                                                    }
                                                }
                                                F3 = AbstractC0807f.f(r7);
                                            }
                                        }
                                        pVar2 = pVar2.f3693h;
                                    }
                                }
                                dV = dV.s();
                                pVar2 = (dV != null || (c0134t = dV.f11148y) == null) ? null : (n0) c0134t.f2109e;
                            }
                            obj = (p046m0.e) F3;
                            if (obj != null) {
                                pVar3 = ((p) obj).f3689d;
                            } else {
                                pVar3 = null;
                            }
                        }
                    } else {
                        pVar = tVar.f3689d;
                        if (pVar.f3701p) {
                            throw new IllegalStateException("visitAncestors called on an unattached node");
                        }
                        pVar2 = pVar.f3693h;
                        dV = AbstractC0807f.v(tVar);
                        loop17: while (true) {
                            if (dV != null) {
                                F3 = 0;
                                break;
                            }
                            if ((((p) dV.f11148y.f2110f).f3692g & 8192) != 0) {
                                while (pVar2 != null) {
                                    if ((pVar2.f3691f & 8192) != 0) {
                                        F3 = pVar2;
                                        r7 = 0;
                                        while (F3 != 0) {
                                            if (F3 instanceof p046m0.e) {
                                                break loop17;
                                                break loop17;
                                            }
                                            if ((F3.f3691f & 8192) == 0) {
                                            }
                                            F3 = AbstractC0807f.f(r7);
                                        }
                                    }
                                    pVar2 = pVar2.f3693h;
                                }
                            }
                            dV = dV.s();
                            if (dV != null) {
                            }
                        }
                        obj = (p046m0.e) F3;
                        if (obj != null) {
                            pVar3 = ((p) obj).f3689d;
                        } else {
                            pVar3 = null;
                        }
                    }
                }
            } else if (tVarG != null) {
                pVar4 = tVarG.f3689d;
                if (pVar4.f3701p) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                dV2 = AbstractC0807f.v(tVarG);
                loop13: while (true) {
                    if (dV2 != null) {
                        F4 = 0;
                        break;
                    }
                    if ((((p) dV2.f11148y.f2110f).f3692g & 8192) != 0) {
                        while (pVar4 != null) {
                            if ((pVar4.f3691f & 8192) != 0) {
                                r8 = 0;
                                F4 = pVar4;
                                while (F4 != 0) {
                                    if (F4 instanceof p046m0.e) {
                                        break loop13;
                                        break loop13;
                                    }
                                    if ((F4.f3691f & 8192) == 0) {
                                    }
                                    F4 = AbstractC0807f.f(r8);
                                }
                            }
                            pVar4 = pVar4.f3693h;
                        }
                    }
                    dV2 = dV2.s();
                    if (dV2 != null) {
                    }
                }
                obj2 = (p046m0.e) F4;
                if (obj2 != null) {
                    pVar3 = ((p) obj2).f3689d;
                } else {
                    pVar = tVar.f3689d;
                    if (pVar.f3701p) {
                        throw new IllegalStateException("visitAncestors called on an unattached node");
                    }
                    pVar2 = pVar.f3693h;
                    dV = AbstractC0807f.v(tVar);
                    loop17: while (true) {
                        if (dV != null) {
                            F3 = 0;
                            break;
                        }
                        if ((((p) dV.f11148y.f2110f).f3692g & 8192) != 0) {
                            while (pVar2 != null) {
                                if ((pVar2.f3691f & 8192) != 0) {
                                    F3 = pVar2;
                                    r7 = 0;
                                    while (F3 != 0) {
                                        if (F3 instanceof p046m0.e) {
                                            break loop17;
                                            break loop17;
                                        }
                                        if ((F3.f3691f & 8192) == 0) {
                                        }
                                        F3 = AbstractC0807f.f(r7);
                                    }
                                }
                                pVar2 = pVar2.f3693h;
                            }
                        }
                        dV = dV.s();
                        if (dV != null) {
                        }
                    }
                    obj = (p046m0.e) F3;
                    if (obj != null) {
                        pVar3 = ((p) obj).f3689d;
                    } else {
                        pVar3 = null;
                    }
                }
            } else {
                pVar = tVar.f3689d;
                if (pVar.f3701p) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                pVar2 = pVar.f3693h;
                dV = AbstractC0807f.v(tVar);
                loop17: while (true) {
                    if (dV != null) {
                        F3 = 0;
                        break;
                    }
                    if ((((p) dV.f11148y.f2110f).f3692g & 8192) != 0) {
                        while (pVar2 != null) {
                            if ((pVar2.f3691f & 8192) != 0) {
                                F3 = pVar2;
                                r7 = 0;
                                while (F3 != 0) {
                                    if (F3 instanceof p046m0.e) {
                                        break loop17;
                                        break loop17;
                                    }
                                    if ((F3.f3691f & 8192) == 0) {
                                    }
                                    F3 = AbstractC0807f.f(r7);
                                }
                            }
                            pVar2 = pVar2.f3693h;
                        }
                    }
                    dV = dV.s();
                    if (dV != null) {
                    }
                }
                obj = (p046m0.e) F3;
                if (obj != null) {
                    pVar3 = ((p) obj).f3689d;
                } else {
                    pVar3 = null;
                }
            }
            if (pVar3 != null) {
                return false;
            }
            pVar5 = pVar3.f3689d;
            if (pVar5.f3701p) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            pVar6 = pVar5.f3693h;
            dV3 = AbstractC0807f.v(pVar3);
            arrayList = null;
            while (dV3 != null) {
                if ((((p) dV3.f11148y.f2110f).f3692g & 8192) != 0) {
                    while (pVar6 != null) {
                        if ((pVar6.f3691f & 8192) != 0) {
                            pVarF = pVar6;
                            dVar = null;
                            while (pVarF != null) {
                                if (pVarF instanceof p046m0.e) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(pVarF);
                                } else if ((pVarF.f3691f & 8192) == 0 && (pVarF instanceof AbstractC0815n)) {
                                    d dVar4 = dVar;
                                    p pVar11 = pVarF;
                                    int i18 = 0;
                                    for (p pVar12 = ((AbstractC0815n) pVarF).f11357r; pVar12 != null; pVar12 = pVar12.f3694i) {
                                        if ((pVar12.f3691f & 8192) != 0) {
                                            i18++;
                                            if (i18 == 1) {
                                                pVar11 = pVar12;
                                            } else {
                                                if (dVar4 == null) {
                                                    dVar4 = new d(new p[16]);
                                                }
                                                if (pVar11 != null) {
                                                    dVar4.c(pVar11);
                                                    pVar11 = null;
                                                }
                                                dVar4.c(pVar12);
                                            }
                                        }
                                    }
                                    if (i18 == 1) {
                                        pVarF = pVar11;
                                        dVar = dVar4;
                                    } else {
                                        dVar = dVar4;
                                    }
                                }
                                pVarF = AbstractC0807f.f(dVar);
                            }
                        }
                        pVar6 = pVar6.f3693h;
                    }
                }
                dV3 = dV3.s();
                pVar6 = (dV3 != null || (c0134t3 = dV3.f11148y) == null) ? null : (n0) c0134t3.f2109e;
            }
            if (arrayList != null || (size2 = arrayList.size() - 1) < 0) {
                keyEvent2 = keyEvent;
            } else {
                while (true) {
                    int i19 = size2 - 1;
                    keyEvent2 = keyEvent;
                    if (((p046m0.e) arrayList.get(size2)).k(keyEvent2)) {
                        return true;
                    }
                    if (i19 < 0) {
                        break;
                    }
                    size2 = i19;
                }
            }
            F5 = pVar3.f3689d;
            r4 = 0;
            while (F5 != 0) {
                if (F5 instanceof p046m0.e) {
                    if (((p046m0.e) F5).k(keyEvent2)) {
                        return true;
                    }
                } else if ((F5.f3691f & 8192) == 0 && (F5 instanceof AbstractC0815n)) {
                    p pVar13 = ((AbstractC0815n) F5).f11357r;
                    ?? dVar5 = r4;
                    int i20 = 0;
                    F5 = F5;
                    while (pVar13 != null) {
                        if ((pVar13.f3691f & 8192) != 0) {
                            i20++;
                            dVar5 = dVar5;
                            if (i20 == 1) {
                                F5 = pVar13;
                            } else {
                                if (dVar5 == 0) {
                                    dVar5 = new d(new p[16]);
                                }
                                if (F5 != 0) {
                                    dVar5.c(F5);
                                    F5 = 0;
                                }
                                dVar5.c(pVar13);
                            }
                        }
                        pVar13 = pVar13.f3694i;
                        F5 = F5;
                        dVar5 = dVar5;
                    }
                    if (i20 == 1) {
                        r4 = dVar5;
                    } else {
                        r4 = dVar5;
                    }
                }
                F5 = AbstractC0807f.f(r4);
            }
            if (((Boolean) aVar.a()).booleanValue()) {
                return true;
            }
            z3 = true;
            F6 = pVar3.f3689d;
            r9 = 0;
            while (F6 != 0) {
                if (F6 instanceof p046m0.e) {
                    if (((p046m0.e) F6).U(keyEvent2)) {
                        return z3;
                    }
                } else if ((F6.f3691f & 8192) == 0 && (F6 instanceof AbstractC0815n)) {
                    p pVar14 = ((AbstractC0815n) F6).f11357r;
                    ?? dVar6 = r9;
                    ?? r12 = F6;
                    int i21 = 0;
                    while (pVar14 != null) {
                        if ((pVar14.f3691f & 8192) != 0) {
                            i21++;
                            dVar6 = dVar6;
                            if (i21 == 1) {
                                r12 = pVar14;
                            } else {
                                if (dVar6 == 0) {
                                    dVar6 = new d(new p[16]);
                                }
                                if (r12 != 0) {
                                    dVar6.c(r12);
                                    r12 = 0;
                                }
                                dVar6.c(pVar14);
                            }
                        }
                        pVar14 = pVar14.f3694i;
                        r12 = r12;
                        dVar6 = dVar6;
                    }
                    z3 = true;
                    if (i21 == 1) {
                        F6 = r12;
                        r9 = dVar6;
                    } else {
                        r9 = dVar6;
                    }
                }
                F6 = AbstractC0807f.f(r9);
                z3 = true;
            }
            if (arrayList != null) {
                return false;
            }
            size = arrayList.size();
            for (i4 = 0; i4 < size; i4++) {
                if (((p046m0.e) arrayList.get(i4)).U(keyEvent2)) {
                    return true;
                }
            }
            return false;
        }
        v vVar3 = this.f5840j;
        if (vVar3 == null) {
            vVar3 = new v(3);
            this.f5840j = vVar3;
        }
        v vVar4 = vVar3;
        int iHashCode2 = Long.hashCode(jP) * (-862048943);
        int i22 = iHashCode2 ^ (iHashCode2 << 16);
        int i23 = i22 >>> 7;
        int i24 = i22 & 127;
        int i25 = vVar4.f8797c;
        int i26 = i23 & i25;
        int i27 = 0;
        loop0: while (true) {
            long[] jArr3 = vVar4.f8795a;
            int i28 = i26 >> 3;
            int i29 = (i26 & 7) << 3;
            long j10 = (jArr3[i28] >>> i29) | ((jArr3[i28 + 1] << (64 - i29)) & ((-i29) >> 63));
            long j11 = i24;
            long j12 = j10 ^ (j11 * 72340172838076673L);
            for (long j13 = (j12 - 72340172838076673L) & (~j12) & (-9187201950435737472L); j13 != 0; j13 &= j13 - 1) {
                iB = (i26 + (Long.numberOfTrailingZeros(j13) >> 3)) & i25;
                if (vVar4.f8796b[iB] == jP) {
                    j4 = jP;
                    break loop0;
                }
            }
            if ((((~j10) << 6) & j10 & (-9187201950435737472L)) != 0) {
                int iB2 = vVar4.b(i23);
                long j14 = 128;
                if (vVar4.f8799e != 0 || ((vVar4.f8795a[iB2 >> 3] >> ((iB2 & 7) << 3)) & 255) == 254) {
                    j4 = jP;
                    j5 = j11;
                    iB = iB2;
                } else {
                    int i30 = vVar4.f8797c;
                    if (i30 <= 8 || Long.compareUnsigned(((long) vVar4.f8798d) * 32, ((long) i30) * 25) > 0) {
                        j4 = jP;
                        j5 = j11;
                        int iD = G.d(vVar4.f8797c);
                        long[] jArr4 = vVar4.f8795a;
                        long[] jArr5 = vVar4.f8796b;
                        int i31 = vVar4.f8797c;
                        vVar4.c(iD);
                        long[] jArr6 = vVar4.f8795a;
                        long[] jArr7 = vVar4.f8796b;
                        int i32 = vVar4.f8797c;
                        int i33 = 0;
                        while (i33 < i31) {
                            if (((jArr4[i33 >> 3] >> ((i33 & 7) << 3)) & 255) < 128) {
                                long j15 = jArr5[i33];
                                int iHashCode3 = Long.hashCode(j15) * (-862048943);
                                int i34 = iHashCode3 ^ (iHashCode3 << 16);
                                int iB3 = vVar4.b(i34 >>> 7);
                                long j16 = i34 & 127;
                                int i35 = iB3 >> 3;
                                int i36 = (iB3 & 7) << 3;
                                long j17 = (jArr6[i35] & (~(255 << i36))) | (j16 << i36);
                                jArr6[i35] = j17;
                                jArr6[(((iB3 - 7) & i32) + (i32 & 7)) >> 3] = j17;
                                jArr7[iB3] = j15;
                            }
                            i33++;
                            jArr4 = jArr4;
                            jArr5 = jArr5;
                        }
                    } else {
                        long[] jArr8 = vVar4.f8795a;
                        int i37 = vVar4.f8797c;
                        long[] jArr9 = vVar4.f8796b;
                        G.a(jArr8, i37);
                        int i38 = 0;
                        int iB4 = -1;
                        while (i38 != i37) {
                            int i39 = i38 >> 3;
                            int i40 = (i38 & 7) << 3;
                            long j18 = (jArr8[i39] >> i40) & 255;
                            if (j18 == j14) {
                                iB4 = i38;
                                i38++;
                            } else if (j18 != 254) {
                                i38++;
                            } else {
                                int iHashCode4 = Long.hashCode(jArr9[i38]) * (-862048943);
                                int i41 = iHashCode4 ^ (iHashCode4 << 16);
                                int i42 = i41 >>> 7;
                                int iB5 = vVar4.b(i42);
                                int i43 = i42 & i37;
                                if (((iB5 - i43) & i37) / 8 == ((i38 - i43) & i37) / 8) {
                                    jArr8[i39] = (jArr8[i39] & (~(255 << i40))) | (((long) (i41 & 127)) << i40);
                                    jArr8[jArr8.length - 1] = (jArr8[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    i38++;
                                } else {
                                    int i44 = iB5 >> 3;
                                    long j19 = jArr8[i44];
                                    int i45 = (iB5 & 7) << 3;
                                    if (((j19 >> i45) & 255) == 128) {
                                        jArr8[i44] = ((~(255 << i45)) & j19) | (((long) (i41 & 127)) << i45);
                                        jArr8[i39] = (jArr8[i39] & (~(255 << i40))) | (128 << i40);
                                        jArr9[iB5] = jArr9[i38];
                                        jArr9[i38] = 0;
                                        iB4 = i38;
                                    } else {
                                        jArr8[i44] = (((long) (i41 & 127)) << i45) | (j19 & (~(255 << i45)));
                                        if (iB4 == -1) {
                                            iB4 = G.b(jArr8, i38 + 1, i37);
                                        }
                                        jArr9[iB4] = jArr9[iB5];
                                        jArr9[iB5] = jArr9[i38];
                                        jArr9[i38] = jArr9[iB4];
                                        i38--;
                                    }
                                    jArr8[jArr8.length - 1] = (jArr8[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    i38++;
                                    jP = jP;
                                    j11 = j11;
                                }
                                j14 = 128;
                            }
                        }
                        j4 = jP;
                        j5 = j11;
                        vVar4.f8799e = G.c(vVar4.f8797c) - vVar4.f8798d;
                    }
                    iB = vVar4.b(i23);
                }
                vVar4.f8798d++;
                int i46 = vVar4.f8799e;
                long[] jArr10 = vVar4.f8795a;
                int i47 = iB >> 3;
                long j20 = jArr10[i47];
                int i48 = (iB & 7) << 3;
                vVar4.f8799e = i46 - (((j20 >> i48) & 255) == 128 ? 1 : 0);
                int i49 = vVar4.f8797c;
                long j21 = (j20 & (~(255 << i48))) | (j5 << i48);
                jArr10[i47] = j21;
                jArr10[(((iB - 7) & i49) + (i49 & 7)) >> 3] = j21;
                break;
            }
            i27 += 8;
            i26 = (i26 + i27) & i25;
        }
        vVar4.f8796b[iB] = j4;
        bVar = this;
        tVar = bVar.f5836f;
        tVarG = p001a0.d.g(tVar);
        if (tVarG != null) {
            pVar7 = tVarG.f3689d;
            if (pVar7.f3701p) {
                r.r("visitLocalDescendants called on an unattached node");
                throw null;
            }
            if ((pVar7.f3692g & 9216) != 0) {
                pVar3 = null;
                while (pVar8 != null) {
                    i5 = pVar8.f3691f;
                    if ((i5 & 9216) == 0) {
                        if ((i5 & 1024) != 0) {
                            break;
                            break;
                        }
                        pVar3 = pVar8;
                    }
                }
            } else {
                pVar3 = null;
            }
            if (pVar3 == null) {
                if (tVarG != null) {
                    pVar4 = tVarG.f3689d;
                    if (pVar4.f3701p) {
                        throw new IllegalStateException("visitAncestors called on an unattached node");
                    }
                    dV2 = AbstractC0807f.v(tVarG);
                    loop13: while (true) {
                        if (dV2 != null) {
                            F4 = 0;
                            break;
                        }
                        if ((((p) dV2.f11148y.f2110f).f3692g & 8192) != 0) {
                            while (pVar4 != null) {
                                if ((pVar4.f3691f & 8192) != 0) {
                                    r8 = 0;
                                    F4 = pVar4;
                                    while (F4 != 0) {
                                        if (F4 instanceof p046m0.e) {
                                            break loop13;
                                            break loop13;
                                        }
                                        if ((F4.f3691f & 8192) == 0) {
                                        }
                                        F4 = AbstractC0807f.f(r8);
                                    }
                                }
                                pVar4 = pVar4.f3693h;
                            }
                        }
                        dV2 = dV2.s();
                        if (dV2 != null) {
                        }
                    }
                    obj2 = (p046m0.e) F4;
                    if (obj2 != null) {
                        pVar3 = ((p) obj2).f3689d;
                    } else {
                        pVar = tVar.f3689d;
                        if (pVar.f3701p) {
                            throw new IllegalStateException("visitAncestors called on an unattached node");
                        }
                        pVar2 = pVar.f3693h;
                        dV = AbstractC0807f.v(tVar);
                        loop17: while (true) {
                            if (dV != null) {
                                F3 = 0;
                                break;
                            }
                            if ((((p) dV.f11148y.f2110f).f3692g & 8192) != 0) {
                                while (pVar2 != null) {
                                    if ((pVar2.f3691f & 8192) != 0) {
                                        F3 = pVar2;
                                        r7 = 0;
                                        while (F3 != 0) {
                                            if (F3 instanceof p046m0.e) {
                                                break loop17;
                                                break loop17;
                                            }
                                            if ((F3.f3691f & 8192) == 0) {
                                            }
                                            F3 = AbstractC0807f.f(r7);
                                        }
                                    }
                                    pVar2 = pVar2.f3693h;
                                }
                            }
                            dV = dV.s();
                            if (dV != null) {
                            }
                        }
                        obj = (p046m0.e) F3;
                        if (obj != null) {
                            pVar3 = ((p) obj).f3689d;
                        } else {
                            pVar3 = null;
                        }
                    }
                } else {
                    pVar = tVar.f3689d;
                    if (pVar.f3701p) {
                        throw new IllegalStateException("visitAncestors called on an unattached node");
                    }
                    pVar2 = pVar.f3693h;
                    dV = AbstractC0807f.v(tVar);
                    loop17: while (true) {
                        if (dV != null) {
                            F3 = 0;
                            break;
                        }
                        if ((((p) dV.f11148y.f2110f).f3692g & 8192) != 0) {
                            while (pVar2 != null) {
                                if ((pVar2.f3691f & 8192) != 0) {
                                    F3 = pVar2;
                                    r7 = 0;
                                    while (F3 != 0) {
                                        if (F3 instanceof p046m0.e) {
                                            break loop17;
                                            break loop17;
                                        }
                                        if ((F3.f3691f & 8192) == 0) {
                                        }
                                        F3 = AbstractC0807f.f(r7);
                                    }
                                }
                                pVar2 = pVar2.f3693h;
                            }
                        }
                        dV = dV.s();
                        if (dV != null) {
                        }
                    }
                    obj = (p046m0.e) F3;
                    if (obj != null) {
                        pVar3 = ((p) obj).f3689d;
                    } else {
                        pVar3 = null;
                    }
                }
            }
        } else if (tVarG != null) {
            pVar4 = tVarG.f3689d;
            if (pVar4.f3701p) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            dV2 = AbstractC0807f.v(tVarG);
            loop13: while (true) {
                if (dV2 != null) {
                    F4 = 0;
                    break;
                }
                if ((((p) dV2.f11148y.f2110f).f3692g & 8192) != 0) {
                    while (pVar4 != null) {
                        if ((pVar4.f3691f & 8192) != 0) {
                            r8 = 0;
                            F4 = pVar4;
                            while (F4 != 0) {
                                if (F4 instanceof p046m0.e) {
                                    break loop13;
                                    break loop13;
                                }
                                if ((F4.f3691f & 8192) == 0) {
                                }
                                F4 = AbstractC0807f.f(r8);
                            }
                        }
                        pVar4 = pVar4.f3693h;
                    }
                }
                dV2 = dV2.s();
                if (dV2 != null) {
                }
            }
            obj2 = (p046m0.e) F4;
            if (obj2 != null) {
                pVar3 = ((p) obj2).f3689d;
            } else {
                pVar = tVar.f3689d;
                if (pVar.f3701p) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                pVar2 = pVar.f3693h;
                dV = AbstractC0807f.v(tVar);
                loop17: while (true) {
                    if (dV != null) {
                        F3 = 0;
                        break;
                    }
                    if ((((p) dV.f11148y.f2110f).f3692g & 8192) != 0) {
                        while (pVar2 != null) {
                            if ((pVar2.f3691f & 8192) != 0) {
                                F3 = pVar2;
                                r7 = 0;
                                while (F3 != 0) {
                                    if (F3 instanceof p046m0.e) {
                                        break loop17;
                                        break loop17;
                                    }
                                    if ((F3.f3691f & 8192) == 0) {
                                    }
                                    F3 = AbstractC0807f.f(r7);
                                }
                            }
                            pVar2 = pVar2.f3693h;
                        }
                    }
                    dV = dV.s();
                    if (dV != null) {
                    }
                }
                obj = (p046m0.e) F3;
                if (obj != null) {
                    pVar3 = ((p) obj).f3689d;
                } else {
                    pVar3 = null;
                }
            }
        } else {
            pVar = tVar.f3689d;
            if (pVar.f3701p) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            pVar2 = pVar.f3693h;
            dV = AbstractC0807f.v(tVar);
            loop17: while (true) {
                if (dV != null) {
                    F3 = 0;
                    break;
                }
                if ((((p) dV.f11148y.f2110f).f3692g & 8192) != 0) {
                    while (pVar2 != null) {
                        if ((pVar2.f3691f & 8192) != 0) {
                            F3 = pVar2;
                            r7 = 0;
                            while (F3 != 0) {
                                if (F3 instanceof p046m0.e) {
                                    break loop17;
                                    break loop17;
                                }
                                if ((F3.f3691f & 8192) == 0) {
                                }
                                F3 = AbstractC0807f.f(r7);
                            }
                        }
                        pVar2 = pVar2.f3693h;
                    }
                }
                dV = dV.s();
                if (dV != null) {
                }
            }
            obj = (p046m0.e) F3;
            if (obj != null) {
                pVar3 = ((p) obj).f3689d;
            } else {
                pVar3 = null;
            }
        }
        if (pVar3 != null) {
            return false;
        }
        pVar5 = pVar3.f3689d;
        if (pVar5.f3701p) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        pVar6 = pVar5.f3693h;
        dV3 = AbstractC0807f.v(pVar3);
        arrayList = null;
        while (dV3 != null) {
            if ((((p) dV3.f11148y.f2110f).f3692g & 8192) != 0) {
                while (pVar6 != null) {
                    if ((pVar6.f3691f & 8192) != 0) {
                        pVarF = pVar6;
                        dVar = null;
                        while (pVarF != null) {
                            if (pVarF instanceof p046m0.e) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                arrayList.add(pVarF);
                            } else if ((pVarF.f3691f & 8192) == 0) {
                            }
                            pVarF = AbstractC0807f.f(dVar);
                        }
                    }
                    pVar6 = pVar6.f3693h;
                }
            }
            dV3 = dV3.s();
            if (dV3 != null) {
            }
        }
        if (arrayList != null) {
            keyEvent2 = keyEvent;
        } else {
            keyEvent2 = keyEvent;
        }
        F5 = pVar3.f3689d;
        r4 = 0;
        while (F5 != 0) {
            if (F5 instanceof p046m0.e) {
                if (((p046m0.e) F5).k(keyEvent2)) {
                    return true;
                }
            } else if ((F5.f3691f & 8192) == 0) {
            }
            F5 = AbstractC0807f.f(r4);
        }
        if (((Boolean) aVar.a()).booleanValue()) {
            return true;
        }
        z3 = true;
        F6 = pVar3.f3689d;
        r9 = 0;
        while (F6 != 0) {
            if (F6 instanceof p046m0.e) {
                if (((p046m0.e) F6).U(keyEvent2)) {
                    return z3;
                }
            } else if ((F6.f3691f & 8192) == 0) {
            }
            F6 = AbstractC0807f.f(r9);
            z3 = true;
        }
        if (arrayList != null) {
            return false;
        }
        size = arrayList.size();
        while (i4 < size) {
            if (((p046m0.e) arrayList.get(i4)).U(keyEvent2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:172:0x01d8 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:174:0x018e */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:176:0x018e */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:179:0x01d2 */
    /* JADX WARN: Code duplicated, block: B:30:0x0070 A[PHI: r11
      0x0070: PHI (r11v14 a0.p) = (r11v11 a0.p), (r11v18 a0.p) binds: [B:43:0x0090, B:28:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v4, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [L.d] */
    public final Boolean c(int i4, p005b0.d dVar, c cVar) {
        t tVar;
        t tVar2;
        C0134t c0134t;
        boolean zA;
        p001a0.p pVar;
        p001a0.p pVar2;
        t tVar3 = this.f5836f;
        t tVarG = p001a0.d.g(tVar3);
        C0886n c0886n = this.f5835e;
        int i5 = 4;
        if (tVarG != null) {
            k kVar = (k) c0886n.get();
            l lVarI0 = tVarG.I0();
            if (p001a0.b.a(i4, 1)) {
                pVar = lVarI0.f5575b;
            } else if (p001a0.b.a(i4, 2)) {
                pVar = lVarI0.f5576c;
            } else if (p001a0.b.a(i4, 5)) {
                pVar = lVarI0.f5577d;
            } else if (p001a0.b.a(i4, 6)) {
                pVar = lVarI0.f5578e;
            } else if (p001a0.b.a(i4, 3)) {
                int iOrdinal = kVar.ordinal();
                if (iOrdinal == 0) {
                    pVar2 = lVarI0.f5581h;
                } else {
                    if (iOrdinal != 1) {
                        throw new B1.c();
                    }
                    pVar2 = lVarI0.f5582i;
                }
                if (pVar2 == p001a0.p.f5586b) {
                    pVar2 = null;
                }
                if (pVar2 == null) {
                    pVar = lVarI0.f5579f;
                } else {
                    pVar = pVar2;
                }
            } else if (p001a0.b.a(i4, 4)) {
                int iOrdinal2 = kVar.ordinal();
                if (iOrdinal2 == 0) {
                    pVar2 = lVarI0.f5582i;
                } else {
                    if (iOrdinal2 != 1) {
                        throw new B1.c();
                    }
                    pVar2 = lVarI0.f5581h;
                }
                if (pVar2 == p001a0.p.f5586b) {
                    pVar2 = null;
                }
                if (pVar2 == null) {
                    pVar = lVarI0.f5580g;
                } else {
                    pVar = pVar2;
                }
            } else if (p001a0.b.a(i4, 7)) {
                lVarI0.f5583j.getClass();
                pVar = p001a0.p.f5586b;
            } else {
                if (!p001a0.b.a(i4, 8)) {
                    throw new IllegalStateException("invalid FocusDirection");
                }
                lVarI0.f5584k.getClass();
                pVar = p001a0.p.f5586b;
            }
            if (E2.l.a(pVar, p001a0.p.f5587c)) {
                return null;
            }
            tVar = null;
            if (!E2.l.a(pVar, p001a0.p.f5586b)) {
                return Boolean.valueOf(pVar.a(cVar));
            }
        } else {
            tVar = null;
            tVarG = null;
        }
        k kVar2 = (k) c0886n.get();
        S.h hVar = new S.h(tVarG, this, cVar);
        if (p001a0.b.a(i4, 1) ? true : p001a0.b.a(i4, 2)) {
            if (p001a0.b.a(i4, 1)) {
                zA = p001a0.d.k(tVar3, hVar);
            } else {
                if (!p001a0.b.a(i4, 2)) {
                    throw new IllegalStateException("This function should only be used for 1-D focus search");
                }
                zA = p001a0.d.a(tVar3, hVar);
            }
            return Boolean.valueOf(zA);
        }
        if (p001a0.b.a(i4, 3) ? true : p001a0.b.a(i4, 4) ? true : p001a0.b.a(i4, 5) ? true : p001a0.b.a(i4, 6)) {
            return p001a0.d.L(i4, hVar, tVar3, dVar);
        }
        if (p001a0.b.a(i4, 7)) {
            int iOrdinal3 = kVar2.ordinal();
            if (iOrdinal3 != 0) {
                if (iOrdinal3 != 1) {
                    throw new B1.c();
                }
                i5 = 3;
            }
            t tVarG2 = p001a0.d.g(tVar3);
            return tVarG2 != null ? p001a0.d.L(i5, hVar, tVarG2, dVar) : tVar;
        }
        if (!p001a0.b.a(i4, 8)) {
            throw new IllegalStateException(("Focus search invoked with invalid FocusDirection " + ((Object) p001a0.b.b(i4))).toString());
        }
        t tVarG3 = p001a0.d.g(tVar3);
        boolean zBooleanValue = false;
        if (tVarG3 == null) {
            tVar2 = tVar;
            break;
        }
        p pVar3 = tVarG3.f3689d;
        if (!pVar3.f3701p) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        p pVar4 = pVar3.f3693h;
        D dV = AbstractC0807f.v(tVarG3);
        loop0: while (true) {
            if (dV == null) {
                tVar2 = tVar;
                break;
            }
            if ((((p) dV.f11148y.f2110f).f3692g & 1024) != 0) {
                while (pVar4 != null) {
                    if ((pVar4.f3691f & 1024) != 0) {
                        p pVarF = pVar4;
                        ?? dVar2 = tVar;
                        while (pVarF != null) {
                            if (pVarF instanceof t) {
                                t tVar4 = (t) pVarF;
                                if (tVar4.I0().f5574a) {
                                    tVar2 = tVar4;
                                    break loop0;
                                }
                            } else if ((pVarF.f3691f & 1024) != 0 && (pVarF instanceof AbstractC0815n)) {
                                p pVar5 = ((AbstractC0815n) pVarF).f11357r;
                                int i6 = 0;
                                dVar2 = dVar2;
                                while (pVar5 != null) {
                                    if ((pVar5.f3691f & 1024) != 0) {
                                        i6++;
                                        dVar2 = dVar2;
                                        if (i6 == 1) {
                                            pVarF = pVar5;
                                        } else {
                                            if (dVar2 == 0) {
                                                dVar2 = new d(new p[16]);
                                            }
                                            if (pVarF != null) {
                                                dVar2.c(pVarF);
                                                pVarF = tVar;
                                            }
                                            dVar2.c(pVar5);
                                        }
                                    }
                                    pVar5 = pVar5.f3694i;
                                    dVar2 = dVar2;
                                }
                                if (i6 == 1) {
                                }
                            }
                            pVarF = AbstractC0807f.f(dVar2);
                        }
                    }
                    pVar4 = pVar4.f3693h;
                }
            }
            dV = dV.s();
            pVar4 = (dV == null || (c0134t = dV.f11148y) == null) ? tVar : (n0) c0134t.f2109e;
        }
        if (tVar2 != null && !tVar2.equals(tVar3)) {
            zBooleanValue = ((Boolean) hVar.invoke(tVar2)).booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public final boolean d(int i4) {
        w wVar = new w();
        wVar.f881d = Boolean.FALSE;
        Boolean boolC = c(i4, (p005b0.d) this.f5834d.a(), new s(wVar, i4, 1));
        if (boolC == null || wVar.f881d == null) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        if (boolC.equals(bool) && E2.l.a(wVar.f881d, bool)) {
            return true;
        }
        if (!(p001a0.b.a(i4, 1) ? true : p001a0.b.a(i4, 2))) {
            return ((Boolean) this.f5832b.invoke(new p001a0.b(i4))).booleanValue();
        }
        if (!a(false, i4, false)) {
            return false;
        }
        Boolean boolC2 = c(i4, null, new p001a0.j(i4, 0));
        return boolC2 != null ? boolC2.booleanValue() : false;
    }
}
