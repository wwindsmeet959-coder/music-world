package p016e1;

import A.A;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;
import p081v0.D;

/* JADX INFO: loaded from: classes.dex */
public final class e extends AccessibilityNodeProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f7705a;

    public e(A a3) {
        this.f7705a = a3;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final void addExtraDataToAccessibilityNodeInfo(int i4, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
        ((D) this.f7705a.f2f).b(i4, new d(accessibilityNodeInfo), str, bundle);
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i4) {
        d dVarU = this.f7705a.u(i4);
        if (dVarU == null) {
            return null;
        }
        return dVarU.f7702a;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final List findAccessibilityNodeInfosByText(String str, int i4) {
        this.f7705a.getClass();
        return null;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo findFocus(int i4) {
        A a3 = this.f7705a;
        d dVarU = a3.u(((D) a3.f2f).f11724n);
        if (dVarU == null) {
            return null;
        }
        return dVarU.f7702a;
    }

    /* JADX DEBUG: Duplicate block (B:108:0x0182) to fix multi-entry loop: BACK_EDGE: B:108:0x0182 -> B:109:0x0183 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:132:0x01df  */
    /* JADX WARN: Code duplicated, block: B:230:0x035a  */
    /* JADX WARN: Code duplicated, block: B:232:0x035e  */
    /* JADX WARN: Code duplicated, block: B:233:0x0360  */
    /* JADX WARN: Code duplicated, block: B:236:0x0365  */
    /* JADX WARN: Code duplicated, block: B:237:0x0367  */
    /* JADX WARN: Code duplicated, block: B:240:0x036d  */
    /* JADX WARN: Code duplicated, block: B:241:0x036f  */
    /* JADX WARN: Code duplicated, block: B:244:0x0375  */
    /* JADX WARN: Code duplicated, block: B:245:0x0377  */
    /* JADX WARN: Code duplicated, block: B:248:0x037d  */
    /* JADX WARN: Code duplicated, block: B:249:0x037f  */
    /* JADX WARN: Code duplicated, block: B:252:0x0385  */
    /* JADX WARN: Code duplicated, block: B:253:0x0387  */
    /* JADX WARN: Code duplicated, block: B:260:0x0393  */
    /* JADX WARN: Code duplicated, block: B:267:0x039f  */
    /* JADX WARN: Code duplicated, block: B:270:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:272:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:275:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:278:0x03bc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:281:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:283:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:285:0x03db  */
    /* JADX WARN: Code duplicated, block: B:288:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:291:0x0418  */
    /* JADX WARN: Code duplicated, block: B:299:0x0436  */
    /* JADX WARN: Code duplicated, block: B:302:0x043f  */
    /* JADX WARN: Code duplicated, block: B:306:0x0446  */
    /* JADX WARN: Code duplicated, block: B:308:0x044e  */
    /* JADX WARN: Code duplicated, block: B:352:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:354:0x04df  */
    /* JADX WARN: Code duplicated, block: B:357:0x04e4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:359:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:360:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:362:0x04f3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:363:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:366:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:369:0x0501  */
    /* JADX WARN: Code duplicated, block: B:371:0x0509  */
    /* JADX WARN: Code duplicated, block: B:377:0x052a  */
    /* JADX WARN: Code duplicated, block: B:379:0x052e  */
    /* JADX WARN: Code duplicated, block: B:381:0x0536  */
    /* JADX WARN: Code duplicated, block: B:382:0x0538  */
    /* JADX WARN: Code duplicated, block: B:384:0x053c  */
    /* JADX WARN: Code duplicated, block: B:386:0x0542  */
    /* JADX WARN: Code duplicated, block: B:387:0x0544  */
    /* JADX WARN: Code duplicated, block: B:390:0x0549  */
    /* JADX WARN: Code duplicated, block: B:482:0x0691  */
    /* JADX WARN: Code duplicated, block: B:488:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:495:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:497:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:500:0x06d7  */
    /* JADX WARN: Code duplicated, block: B:502:0x06db  */
    /* JADX WARN: Code duplicated, block: B:613:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:633:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:564:0x0183, code lost:
    
        r1 = null;
     */
    @Override // android.view.accessibility.AccessibilityNodeProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean performAction(int r19, int r20, android.os.Bundle r21) {
        /*
            r18 = this;
            r0 = r19
            r1 = r20
            r2 = r18
            r3 = r21
            A.A r4 = r2.f7705a
            java.lang.Object r4 = r4.f2f
            v0.D r4 = (p081v0.D) r4
            l.s r5 = r4.l()
            java.lang.Object r5 = r5.f(r0)
            v0.H0 r5 = (p081v0.H0) r5
            r6 = 0
            if (r5 == 0) goto L1f
            B0.n r5 = r5.f11751a
            if (r5 != 0) goto L22
        L1f:
            r9 = r6
            goto L7b7
        L22:
            r7 = 65536(0x10000, float:9.1835E-41)
            r15 = 1
            r9 = 0
            r10 = 64
            r11 = -2147483648(0xffffffff80000000, float:-0.0)
            v0.t r12 = r4.f11714d
            if (r1 == r10) goto L7cd
            r10 = 128(0x80, float:1.8E-43)
            if (r1 == r10) goto L7b9
            B0.i r7 = r5.f295d
            r11 = 2
            r13 = 512(0x200, float:7.17E-43)
            r14 = 256(0x100, float:3.59E-43)
            int r10 = r5.f298g
            java.util.LinkedHashMap r8 = r7.f284d
            if (r1 == r14) goto L63f
            if (r1 == r13) goto L63f
            r7 = 16384(0x4000, float:2.2959E-41)
            if (r1 == r7) goto L61e
            r7 = 131072(0x20000, float:1.83671E-40)
            if (r1 == r7) goto L5f1
            boolean r7 = p081v0.K.f(r5)
            if (r7 != 0) goto L51
            goto L7f6
        L51:
            if (r1 == r15) goto L5d0
            if (r1 == r11) goto L5ae
            r7 = 0
            switch(r1) {
                case 16: goto L57f;
                case 32: goto L55e;
                case 4096: goto L35a;
                case 8192: goto L35a;
                case 32768: goto L33a;
                case 65536: goto L31a;
                case 262144: goto L2fa;
                case 524288: goto L2da;
                case 1048576: goto L2ba;
                case 2097152: goto L287;
                case 16908342: goto L16c;
                case 16908349: goto L138;
                case 16908372: goto L118;
                default: goto L59;
            }
        L59:
            switch(r1) {
                case 16908344: goto L35a;
                case 16908345: goto L35a;
                case 16908346: goto L35a;
                case 16908347: goto L35a;
                default: goto L5c;
            }
        L5c:
            switch(r1) {
                case 16908358: goto Lf8;
                case 16908359: goto Ld8;
                case 16908360: goto Lb8;
                case 16908361: goto L98;
                default: goto L5f;
            }
        L5f:
            l.I r3 = r4.f11729s
            java.lang.Object r0 = r3.b(r0)
            l.I r0 = (p041l.I) r0
            if (r0 == 0) goto L7f6
            java.lang.Object r0 = r0.b(r1)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            if (r0 != 0) goto L73
            goto L7f6
        L73:
            B0.t r0 = B0.h.f279v
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto L7c
            goto L7d
        L7c:
            r9 = r0
        L7d:
            java.util.List r9 = (java.util.List) r9
            if (r9 != 0) goto L83
            goto L7f6
        L83:
            int r0 = r9.size()
            if (r0 > 0) goto L8b
            goto L7f6
        L8b:
            java.lang.Object r0 = r9.get(r6)
            r0.getClass()
            java.lang.ClassCastException r0 = new java.lang.ClassCastException
            r0.<init>()
            throw r0
        L98:
            B0.t r0 = B0.h.f283z
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto La1
            goto La2
        La1:
            r9 = r0
        La2:
            B0.a r9 = (B0.a) r9
            if (r9 == 0) goto L7f6
            q2.e r0 = r9.f245b
            D2.a r0 = (D2.a) r0
            if (r0 == 0) goto L7f6
            java.lang.Object r0 = r0.a()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f6
        Lb8:
            B0.t r0 = B0.h.f281x
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto Lc1
            goto Lc2
        Lc1:
            r9 = r0
        Lc2:
            B0.a r9 = (B0.a) r9
            if (r9 == 0) goto L7f6
            q2.e r0 = r9.f245b
            D2.a r0 = (D2.a) r0
            if (r0 == 0) goto L7f6
            java.lang.Object r0 = r0.a()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f6
        Ld8:
            B0.t r0 = B0.h.f282y
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto Le1
            goto Le2
        Le1:
            r9 = r0
        Le2:
            B0.a r9 = (B0.a) r9
            if (r9 == 0) goto L7f6
            q2.e r0 = r9.f245b
            D2.a r0 = (D2.a) r0
            if (r0 == 0) goto L7f6
            java.lang.Object r0 = r0.a()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f6
        Lf8:
            B0.t r0 = B0.h.f280w
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto L101
            goto L102
        L101:
            r9 = r0
        L102:
            B0.a r9 = (B0.a) r9
            if (r9 == 0) goto L7f6
            q2.e r0 = r9.f245b
            D2.a r0 = (D2.a) r0
            if (r0 == 0) goto L7f6
            java.lang.Object r0 = r0.a()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f6
        L118:
            B0.t r0 = B0.h.f271n
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto L121
            goto L122
        L121:
            r9 = r0
        L122:
            B0.a r9 = (B0.a) r9
            if (r9 == 0) goto L7f6
            q2.e r0 = r9.f245b
            D2.a r0 = (D2.a) r0
            if (r0 == 0) goto L7f6
            java.lang.Object r0 = r0.a()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f6
        L138:
            if (r3 == 0) goto L7f6
            java.lang.String r0 = "android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"
            boolean r1 = r3.containsKey(r0)
            if (r1 != 0) goto L144
            goto L7f6
        L144:
            B0.t r1 = B0.h.f264g
            java.lang.Object r1 = r8.get(r1)
            if (r1 != 0) goto L14d
            goto L14e
        L14d:
            r9 = r1
        L14e:
            B0.a r9 = (B0.a) r9
            if (r9 == 0) goto L7f6
            q2.e r1 = r9.f245b
            D2.c r1 = (D2.c) r1
            if (r1 == 0) goto L7f6
            float r0 = r3.getFloat(r0)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object r0 = r1.invoke(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f6
        L16c:
            B0.n r0 = r5.j()
            if (r0 == 0) goto L182
            B0.i r1 = r0.f295d
            B0.t r3 = B0.h.f261d
            java.util.LinkedHashMap r1 = r1.f284d
            java.lang.Object r1 = r1.get(r3)
            if (r1 != 0) goto L17f
            r1 = r9
        L17f:
            B0.a r1 = (B0.a) r1
            goto L183
        L182:
            r1 = r9
        L183:
            if (r0 == 0) goto L19e
            if (r1 == 0) goto L188
            goto L19e
        L188:
            B0.n r0 = r0.j()
            if (r0 == 0) goto L182
            B0.i r1 = r0.f295d
            B0.t r3 = B0.h.f261d
            java.util.LinkedHashMap r1 = r1.f284d
            java.lang.Object r1 = r1.get(r3)
            if (r1 != 0) goto L19b
            r1 = r9
        L19b:
            B0.a r1 = (B0.a) r1
            goto L183
        L19e:
            if (r0 != 0) goto L1a2
            goto L7f6
        L1a2:
            u0.D r3 = r0.f294c
            J.t r4 = r3.f11148y
            java.lang.Object r4 = r4.f2107c
            u0.t r4 = (p077u0.C0820t) r4
            b0.d r4 = p069s0.W.d(r4)
            J.t r3 = r3.f11148y
            java.lang.Object r3 = r3.f2107c
            u0.t r3 = (p077u0.C0820t) r3
            s0.r r3 = r3.k()
            r10 = 0
            if (r3 == 0) goto L1c3
            u0.Z r3 = (p077u0.Z) r3
            long r12 = r3.a0(r10)
            goto L1c4
        L1c3:
            r12 = r10
        L1c4:
            b0.d r3 = r4.h(r12)
            u0.Z r4 = r5.c()
            if (r4 == 0) goto L1df
            V.p r8 = r4.V0()
            boolean r8 = r8.f3701p
            if (r8 == 0) goto L1d7
            goto L1d8
        L1d7:
            r4 = r9
        L1d8:
            if (r4 == 0) goto L1df
            long r12 = r4.a0(r10)
            goto L1e0
        L1df:
            r12 = r10
        L1e0:
            u0.Z r4 = r5.c()
            if (r4 == 0) goto L1e8
            long r10 = r4.f10626f
        L1e8:
            long r10 = p3.d.R(r10)
            b0.d r4 = android.support.v4.media.session.b.k(r12, r10)
            B0.t r8 = B0.q.f331o
            B0.i r0 = r0.f295d
            java.util.LinkedHashMap r0 = r0.f284d
            java.lang.Object r8 = r0.get(r8)
            if (r8 != 0) goto L1fd
            r8 = r9
        L1fd:
            B0.g r8 = (B0.g) r8
            B0.t r10 = B0.q.f332p
            java.lang.Object r0 = r0.get(r10)
            if (r0 != 0) goto L208
            goto L209
        L208:
            r9 = r0
        L209:
            B0.g r9 = (B0.g) r9
            float r0 = r4.f7062a
            float r10 = r3.f7062a
            float r0 = r0 - r10
            float r10 = r4.f7064c
            float r11 = r3.f7064c
            float r10 = r10 - r11
            float r11 = java.lang.Math.signum(r0)
            float r12 = java.lang.Math.signum(r10)
            int r11 = (r11 > r12 ? 1 : (r11 == r12 ? 0 : -1))
            if (r11 != 0) goto L230
            float r11 = java.lang.Math.abs(r0)
            float r12 = java.lang.Math.abs(r10)
            int r11 = (r11 > r12 ? 1 : (r11 == r12 ? 0 : -1))
            if (r11 >= 0) goto L22e
            goto L231
        L22e:
            r0 = r10
            goto L231
        L230:
            r0 = r7
        L231:
            if (r8 == 0) goto L238
            boolean r8 = r8.f256c
            if (r8 != r15) goto L238
            float r0 = -r0
        L238:
            boolean r5 = p081v0.K.g(r5)
            if (r5 == 0) goto L23f
            float r0 = -r0
        L23f:
            float r5 = r4.f7063b
            float r8 = r3.f7063b
            float r5 = r5 - r8
            float r4 = r4.f7065d
            float r3 = r3.f7065d
            float r4 = r4 - r3
            float r3 = java.lang.Math.signum(r5)
            float r8 = java.lang.Math.signum(r4)
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r3 != 0) goto L264
            float r3 = java.lang.Math.abs(r5)
            float r7 = java.lang.Math.abs(r4)
            int r3 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r3 >= 0) goto L263
            r7 = r5
            goto L264
        L263:
            r7 = r4
        L264:
            if (r9 == 0) goto L26b
            boolean r3 = r9.f256c
            if (r3 != r15) goto L26b
            float r7 = -r7
        L26b:
            if (r1 == 0) goto L7f6
            q2.e r1 = r1.f245b
            D2.e r1 = (D2.e) r1
            if (r1 == 0) goto L7f6
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Float r3 = java.lang.Float.valueOf(r7)
            java.lang.Object r0 = r1.invoke(r0, r3)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f6
        L287:
            if (r3 == 0) goto L290
            java.lang.String r0 = "ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE"
            java.lang.String r0 = r3.getString(r0)
            goto L291
        L290:
            r0 = r9
        L291:
            B0.t r1 = B0.h.f266i
            java.lang.Object r1 = r8.get(r1)
            if (r1 != 0) goto L29a
            r1 = r9
        L29a:
            B0.a r1 = (B0.a) r1
            if (r1 == 0) goto L7f6
            q2.e r1 = r1.f245b
            D2.c r1 = (D2.c) r1
            if (r1 == 0) goto L7f6
            D0.g r3 = new D0.g
            if (r0 != 0) goto L2aa
            java.lang.String r0 = ""
        L2aa:
            r4 = 6
            r3.<init>(r0, r9, r4)
            java.lang.Object r0 = r1.invoke(r3)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f6
        L2ba:
            B0.t r0 = B0.h.f277t
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto L2c3
            goto L2c4
        L2c3:
            r9 = r0
        L2c4:
            B0.a r9 = (B0.a) r9
            if (r9 == 0) goto L7f6
            q2.e r0 = r9.f245b
            D2.a r0 = (D2.a) r0
            if (r0 == 0) goto L7f6
            java.lang.Object r0 = r0.a()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f6
        L2da:
            B0.t r0 = B0.h.f276s
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto L2e3
            goto L2e4
        L2e3:
            r9 = r0
        L2e4:
            B0.a r9 = (B0.a) r9
            if (r9 == 0) goto L7f6
            q2.e r0 = r9.f245b
            D2.a r0 = (D2.a) r0
            if (r0 == 0) goto L7f6
            java.lang.Object r0 = r0.a()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f6
        L2fa:
            B0.t r0 = B0.h.f275r
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto L303
            goto L304
        L303:
            r9 = r0
        L304:
            B0.a r9 = (B0.a) r9
            if (r9 == 0) goto L7f6
            q2.e r0 = r9.f245b
            D2.a r0 = (D2.a) r0
            if (r0 == 0) goto L7f6
            java.lang.Object r0 = r0.a()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f6
        L31a:
            B0.t r0 = B0.h.f273p
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto L323
            goto L324
        L323:
            r9 = r0
        L324:
            B0.a r9 = (B0.a) r9
            if (r9 == 0) goto L7f6
            q2.e r0 = r9.f245b
            D2.a r0 = (D2.a) r0
            if (r0 == 0) goto L7f6
            java.lang.Object r0 = r0.a()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f6
        L33a:
            B0.t r0 = B0.h.f274q
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto L343
            goto L344
        L343:
            r9 = r0
        L344:
            B0.a r9 = (B0.a) r9
            if (r9 == 0) goto L7f6
            q2.e r0 = r9.f245b
            D2.a r0 = (D2.a) r0
            if (r0 == 0) goto L7f6
            java.lang.Object r0 = r0.a()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f6
        L35a:
            r0 = 4096(0x1000, float:5.74E-42)
            if (r1 != r0) goto L360
            r0 = r15
            goto L361
        L360:
            r0 = r6
        L361:
            r3 = 8192(0x2000, float:1.148E-41)
            if (r1 != r3) goto L367
            r3 = r15
            goto L368
        L367:
            r3 = r6
        L368:
            r4 = 16908345(0x1020039, float:2.387739E-38)
            if (r1 != r4) goto L36f
            r4 = r15
            goto L370
        L36f:
            r4 = r6
        L370:
            r10 = 16908347(0x102003b, float:2.3877394E-38)
            if (r1 != r10) goto L377
            r10 = r15
            goto L378
        L377:
            r10 = r6
        L378:
            r11 = 16908344(0x1020038, float:2.3877386E-38)
            if (r1 != r11) goto L37f
            r11 = r15
            goto L380
        L37f:
            r11 = r6
        L380:
            r12 = 16908346(0x102003a, float:2.3877392E-38)
            if (r1 != r12) goto L387
            r1 = r15
            goto L388
        L387:
            r1 = r6
        L388:
            if (r4 != 0) goto L393
            if (r10 != 0) goto L393
            if (r0 != 0) goto L393
            if (r3 == 0) goto L391
            goto L393
        L391:
            r12 = r6
            goto L394
        L393:
            r12 = r15
        L394:
            if (r11 != 0) goto L39f
            if (r1 != 0) goto L39f
            if (r0 != 0) goto L39f
            if (r3 == 0) goto L39d
            goto L39f
        L39d:
            r1 = r6
            goto L3a0
        L39f:
            r1 = r15
        L3a0:
            if (r0 != 0) goto L3a4
            if (r3 == 0) goto L3f3
        L3a4:
            B0.t r0 = B0.q.f319c
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto L3ad
            r0 = r9
        L3ad:
            B0.e r0 = (B0.e) r0
            B0.t r13 = B0.h.f264g
            java.lang.Object r13 = r8.get(r13)
            if (r13 != 0) goto L3b8
            r13 = r9
        L3b8:
            B0.a r13 = (B0.a) r13
            if (r0 == 0) goto L3f3
            if (r13 == 0) goto L3f3
            K2.a r1 = r0.f251a
            float r4 = r1.f2461b
            float r1 = r1.f2460a
            float r5 = E1.b.y(r4, r1)
            float r1 = E1.b.z(r1, r4)
            int r0 = r0.f252b
            if (r0 <= 0) goto L3d5
            float r5 = r5 - r1
            int r0 = r0 + r15
        L3d2:
            float r0 = (float) r0
            float r5 = r5 / r0
            goto L3d9
        L3d5:
            float r5 = r5 - r1
            r0 = 20
            goto L3d2
        L3d9:
            if (r3 == 0) goto L3dc
            float r5 = -r5
        L3dc:
            q2.e r0 = r13.f245b
            D2.c r0 = (D2.c) r0
            if (r0 == 0) goto L7f6
            float r7 = r7 + r5
            java.lang.Float r1 = java.lang.Float.valueOf(r7)
            java.lang.Object r0 = r0.invoke(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f6
        L3f3:
            u0.D r0 = r5.f294c
            J.t r0 = r0.f11148y
            java.lang.Object r0 = r0.f2107c
            u0.t r0 = (p077u0.C0820t) r0
            b0.d r0 = p069s0.W.d(r0)
            float r13 = r0.c()
            float r0 = r0.b()
            long r13 = p3.d.m(r13, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            B0.t r15 = B0.h.f257A
            java.lang.Object r15 = r8.get(r15)
            if (r15 != 0) goto L419
            r15 = r9
        L419:
            B0.a r15 = (B0.a) r15
            if (r15 == 0) goto L436
            q2.e r15 = r15.f245b
            D2.c r15 = (D2.c) r15
            if (r15 == 0) goto L436
            java.lang.Object r15 = r15.invoke(r0)
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            boolean r15 = r15.booleanValue()
            if (r15 == 0) goto L436
            java.lang.Object r0 = r0.get(r6)
            java.lang.Float r0 = (java.lang.Float) r0
            goto L437
        L436:
            r0 = r9
        L437:
            B0.t r15 = B0.h.f261d
            java.lang.Object r15 = r8.get(r15)
            if (r15 != 0) goto L440
            r15 = r9
        L440:
            B0.a r15 = (B0.a) r15
            if (r15 != 0) goto L446
            goto L7f6
        L446:
            B0.t r6 = B0.q.f331o
            java.lang.Object r6 = r8.get(r6)
            if (r6 != 0) goto L44f
            r6 = r9
        L44f:
            B0.g r6 = (B0.g) r6
            q2.e r15 = r15.f245b
            if (r6 == 0) goto L4d7
            if (r12 == 0) goto L4d7
            if (r0 == 0) goto L45e
            float r12 = r0.floatValue()
            goto L462
        L45e:
            float r12 = p005b0.f.e(r13)
        L462:
            if (r4 != 0) goto L466
            if (r3 == 0) goto L467
        L466:
            float r12 = -r12
        L467:
            boolean r9 = r6.f256c
            if (r9 == 0) goto L46c
            float r12 = -r12
        L46c:
            boolean r5 = p081v0.K.g(r5)
            if (r5 == 0) goto L477
            if (r4 != 0) goto L476
            if (r10 == 0) goto L477
        L476:
            float r12 = -r12
        L477:
            boolean r4 = p081v0.D.t(r6, r12)
            if (r4 == 0) goto L4d7
            B0.t r0 = B0.h.f281x
            boolean r1 = r8.containsKey(r0)
            if (r1 != 0) goto L4a6
            B0.t r1 = B0.h.f283z
            boolean r1 = r8.containsKey(r1)
            if (r1 == 0) goto L48e
            goto L4a6
        L48e:
            D2.e r15 = (D2.e) r15
            if (r15 == 0) goto L55b
            java.lang.Float r0 = java.lang.Float.valueOf(r12)
            java.lang.Float r1 = java.lang.Float.valueOf(r7)
            java.lang.Object r0 = r15.invoke(r0, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f6
        L4a6:
            int r1 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
            if (r1 <= 0) goto L4b8
            B0.t r0 = B0.h.f283z
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto L4b4
            r9 = 0
            goto L4b5
        L4b4:
            r9 = r0
        L4b5:
            B0.a r9 = (B0.a) r9
            goto L4c3
        L4b8:
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto L4c0
            r9 = 0
            goto L4c1
        L4c0:
            r9 = r0
        L4c1:
            B0.a r9 = (B0.a) r9
        L4c3:
            if (r9 == 0) goto L55b
            q2.e r0 = r9.f245b
            D2.a r0 = (D2.a) r0
            if (r0 == 0) goto L55b
            java.lang.Object r0 = r0.a()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f6
        L4d7:
            B0.t r4 = B0.q.f332p
            java.lang.Object r4 = r8.get(r4)
            if (r4 != 0) goto L4e0
            r4 = 0
        L4e0:
            B0.g r4 = (B0.g) r4
            if (r4 == 0) goto L55b
            if (r1 == 0) goto L55b
            if (r0 == 0) goto L4ed
            float r0 = r0.floatValue()
            goto L4f1
        L4ed:
            float r0 = p005b0.f.b(r13)
        L4f1:
            if (r11 != 0) goto L4f5
            if (r3 == 0) goto L4f6
        L4f5:
            float r0 = -r0
        L4f6:
            boolean r1 = r4.f256c
            if (r1 == 0) goto L4fb
            float r0 = -r0
        L4fb:
            boolean r1 = p081v0.D.t(r4, r0)
            if (r1 == 0) goto L55b
            B0.t r1 = B0.h.f280w
            boolean r3 = r8.containsKey(r1)
            if (r3 != 0) goto L52a
            B0.t r3 = B0.h.f282y
            boolean r3 = r8.containsKey(r3)
            if (r3 == 0) goto L512
            goto L52a
        L512:
            D2.e r15 = (D2.e) r15
            if (r15 == 0) goto L55b
            java.lang.Float r1 = java.lang.Float.valueOf(r7)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object r0 = r15.invoke(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f6
        L52a:
            int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r0 <= 0) goto L53c
            B0.t r0 = B0.h.f282y
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto L538
            r9 = 0
            goto L539
        L538:
            r9 = r0
        L539:
            B0.a r9 = (B0.a) r9
            goto L547
        L53c:
            java.lang.Object r0 = r8.get(r1)
            if (r0 != 0) goto L544
            r9 = 0
            goto L545
        L544:
            r9 = r0
        L545:
            B0.a r9 = (B0.a) r9
        L547:
            if (r9 == 0) goto L55b
            q2.e r0 = r9.f245b
            D2.a r0 = (D2.a) r0
            if (r0 == 0) goto L55b
            java.lang.Object r0 = r0.a()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f6
        L55b:
            r6 = 0
            goto L7f6
        L55e:
            B0.t r0 = B0.h.f260c
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto L568
            r9 = 0
            goto L569
        L568:
            r9 = r0
        L569:
            B0.a r9 = (B0.a) r9
            if (r9 == 0) goto L55b
            q2.e r0 = r9.f245b
            D2.a r0 = (D2.a) r0
            if (r0 == 0) goto L55b
            java.lang.Object r0 = r0.a()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f6
        L57f:
            B0.t r1 = B0.h.f259b
            java.lang.Object r1 = r8.get(r1)
            if (r1 != 0) goto L588
            r1 = 0
        L588:
            B0.a r1 = (B0.a) r1
            if (r1 == 0) goto L59e
            q2.e r1 = r1.f245b
            D2.a r1 = (D2.a) r1
            if (r1 == 0) goto L59e
            java.lang.Object r1 = r1.a()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            r17 = r1
            r1 = 12
            r3 = 0
            goto L5a3
        L59e:
            r1 = 12
            r3 = 0
            r17 = 0
        L5a3:
            p081v0.D.A(r4, r0, r15, r3, r1)
            if (r17 == 0) goto L55b
            boolean r6 = r17.booleanValue()
            goto L7f6
        L5ae:
            B0.t r0 = B0.q.f327k
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto L5b8
            r9 = 0
            goto L5b9
        L5b8:
            r9 = r0
        L5b9:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = E2.l.a(r9, r0)
            if (r0 == 0) goto L55b
            a0.h r0 = r12.getFocusOwner()
            androidx.compose.ui.focus.b r0 = (androidx.compose.ui.focus.b) r0
            r1 = 0
            r3 = 8
            r0.a(r1, r3, r15)
        L5cd:
            r6 = r15
            goto L7f6
        L5d0:
            B0.t r0 = B0.h.f278u
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto L5da
            r9 = 0
            goto L5db
        L5da:
            r9 = r0
        L5db:
            B0.a r9 = (B0.a) r9
            if (r9 == 0) goto L55b
            q2.e r0 = r9.f245b
            D2.a r0 = (D2.a) r0
            if (r0 == 0) goto L55b
            java.lang.Object r0 = r0.a()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f6
        L5f1:
            if (r3 == 0) goto L5fd
            java.lang.String r0 = "ACTION_ARGUMENT_SELECTION_START_INT"
            r1 = -1
            int r16 = r3.getInt(r0, r1)
            r0 = r16
            goto L5ff
        L5fd:
            r1 = -1
            r0 = r1
        L5ff:
            if (r3 == 0) goto L609
            java.lang.String r6 = "ACTION_ARGUMENT_SELECTION_END_INT"
            int r1 = r3.getInt(r6, r1)
        L607:
            r3 = 0
            goto L60b
        L609:
            r1 = -1
            goto L607
        L60b:
            boolean r0 = r4.G(r5, r0, r1, r3)
            if (r0 == 0) goto L61b
            int r1 = r4.w(r10)
            r5 = 12
            r6 = 0
            p081v0.D.A(r4, r1, r3, r6, r5)
        L61b:
            r6 = r0
            goto L7f6
        L61e:
            B0.t r0 = B0.h.f272o
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto L628
            r9 = 0
            goto L629
        L628:
            r9 = r0
        L629:
            B0.a r9 = (B0.a) r9
            if (r9 == 0) goto L55b
            q2.e r0 = r9.f245b
            D2.a r0 = (D2.a) r0
            if (r0 == 0) goto L55b
            java.lang.Object r0 = r0.a()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f6
        L63f:
            if (r3 == 0) goto L7b6
            java.lang.String r0 = "ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT"
            int r0 = r3.getInt(r0)
            java.lang.String r6 = "ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN"
            boolean r3 = r3.getBoolean(r6)
            if (r1 != r14) goto L651
            r1 = r15
            goto L652
        L651:
            r1 = 0
        L652:
            java.lang.Integer r6 = r4.f11732v
            if (r6 != 0) goto L658
        L656:
            r6 = -1
            goto L65f
        L658:
            int r6 = r6.intValue()
            if (r10 == r6) goto L667
            goto L656
        L65f:
            r4.f11731u = r6
            java.lang.Integer r6 = java.lang.Integer.valueOf(r10)
            r4.f11732v = r6
        L667:
            java.lang.String r6 = p081v0.D.p(r5)
            if (r6 == 0) goto L7b6
            int r9 = r6.length()
            if (r9 != 0) goto L675
            goto L7b6
        L675:
            java.lang.String r9 = p081v0.D.p(r5)
            if (r9 == 0) goto L691
            int r10 = r9.length()
            if (r10 != 0) goto L682
            goto L691
        L682:
            if (r0 == r15) goto L720
            if (r0 == r11) goto L6f5
            r10 = 4
            if (r0 == r10) goto L6ab
            r11 = 8
            if (r0 == r11) goto L694
            r11 = 16
            if (r0 == r11) goto L6ab
        L691:
            r9 = 0
            goto L74c
        L694:
            v0.e r7 = p081v0.C0868e.f11897c
            if (r7 != 0) goto L69f
            v0.e r7 = new v0.e
            r7.<init>()
            p081v0.C0868e.f11897c = r7
        L69f:
            v0.e r7 = p081v0.C0868e.f11897c
            java.lang.String r10 = "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.ParagraphTextSegmentIterator"
            E2.l.c(r10, r7)
            r7.f11864a = r9
        L6a8:
            r9 = r7
            goto L74c
        L6ab:
            B0.t r11 = B0.h.f258a
            boolean r11 = r8.containsKey(r11)
            if (r11 != 0) goto L6b4
            goto L691
        L6b4:
            D0.G r7 = p081v0.K.l(r7)
            if (r7 != 0) goto L6bb
            goto L691
        L6bb:
            if (r0 != r10) goto L6d7
            v0.c r10 = p081v0.C0864c.f11877g
            if (r10 != 0) goto L6c9
            v0.c r10 = new v0.c
            r11 = 2
            r10.<init>(r11)
            p081v0.C0864c.f11877g = r10
        L6c9:
            v0.c r10 = p081v0.C0864c.f11877g
            java.lang.String r11 = "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator"
            E2.l.c(r11, r10)
            r10.f11864a = r9
            r10.f11879d = r7
        L6d4:
            r9 = r10
            goto L74c
        L6d7:
            v0.d r10 = p081v0.C0866d.f11885e
            if (r10 != 0) goto L6e7
            v0.d r10 = new v0.d
            r10.<init>()
            android.graphics.Rect r11 = new android.graphics.Rect
            r11.<init>()
            p081v0.C0866d.f11885e = r10
        L6e7:
            v0.d r10 = p081v0.C0866d.f11885e
            java.lang.String r11 = "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator"
            E2.l.c(r11, r10)
            r10.f11864a = r9
            r10.f11886c = r7
            r10.f11887d = r5
            goto L6d4
        L6f5:
            android.content.Context r7 = r12.getContext()
            android.content.res.Resources r7 = r7.getResources()
            android.content.res.Configuration r7 = r7.getConfiguration()
            java.util.Locale r7 = r7.locale
            v0.c r10 = p081v0.C0864c.f11876f
            if (r10 != 0) goto L715
            v0.c r10 = new v0.c
            r11 = 1
            r10.<init>(r11)
            java.text.BreakIterator r7 = java.text.BreakIterator.getWordInstance(r7)
            r10.f11879d = r7
            p081v0.C0864c.f11876f = r10
        L715:
            v0.c r7 = p081v0.C0864c.f11876f
            java.lang.String r10 = "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator"
            E2.l.c(r10, r7)
            r7.f(r9)
            goto L6a8
        L720:
            android.content.Context r7 = r12.getContext()
            android.content.res.Resources r7 = r7.getResources()
            android.content.res.Configuration r7 = r7.getConfiguration()
            java.util.Locale r7 = r7.locale
            v0.c r10 = p081v0.C0864c.f11875e
            if (r10 != 0) goto L740
            v0.c r10 = new v0.c
            r11 = 0
            r10.<init>(r11)
            java.text.BreakIterator r7 = java.text.BreakIterator.getCharacterInstance(r7)
            r10.f11879d = r7
            p081v0.C0864c.f11875e = r10
        L740:
            v0.c r7 = p081v0.C0864c.f11875e
            java.lang.String r10 = "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator"
            E2.l.c(r10, r7)
            r7.f(r9)
            goto L6a8
        L74c:
            if (r9 != 0) goto L750
            goto L55b
        L750:
            int r7 = r4.j(r5)
            r10 = -1
            if (r7 != r10) goto L760
            if (r1 == 0) goto L75b
            r6 = 0
            goto L75f
        L75b:
            int r6 = r6.length()
        L75f:
            r7 = r6
        L760:
            if (r1 == 0) goto L767
            int[] r6 = r9.a(r7)
            goto L76b
        L767:
            int[] r6 = r9.d(r7)
        L76b:
            if (r6 != 0) goto L76f
            goto L55b
        L76f:
            r9 = 0
            r11 = r6[r9]
            r12 = r6[r15]
            if (r3 == 0) goto L798
            B0.t r3 = B0.q.f317a
            boolean r3 = r8.containsKey(r3)
            if (r3 != 0) goto L798
            B0.t r3 = B0.q.f339w
            boolean r3 = r8.containsKey(r3)
            if (r3 == 0) goto L798
            int r3 = r4.k(r5)
            r6 = -1
            if (r3 != r6) goto L792
            if (r1 == 0) goto L791
            r3 = r11
            goto L792
        L791:
            r3 = r12
        L792:
            if (r1 == 0) goto L796
            r6 = r12
            goto L79e
        L796:
            r6 = r11
            goto L79e
        L798:
            if (r1 == 0) goto L79c
            r3 = r12
            goto L79d
        L79c:
            r3 = r11
        L79d:
            r6 = r3
        L79e:
            if (r1 == 0) goto L7a2
            r9 = r14
            goto L7a3
        L7a2:
            r9 = r13
        L7a3:
            t.E r1 = new t.E
            long r13 = android.os.SystemClock.uptimeMillis()
            r7 = r1
            r8 = r5
            r10 = r0
            r7.<init>(r8, r9, r10, r11, r12, r13)
            r4.f11736z = r1
            r4.G(r5, r3, r6, r15)
            goto L5cd
        L7b6:
            r9 = 0
        L7b7:
            r6 = r9
            goto L7f6
        L7b9:
            r9 = r6
            int r1 = r4.f11724n
            if (r1 != r0) goto L7b7
            r4.f11724n = r11
            r1 = 0
            r4.f11725o = r1
            r12.invalidate()
            r3 = 12
            p081v0.D.A(r4, r0, r7, r1, r3)
            goto L5cd
        L7cd:
            r9 = r6
            android.view.accessibility.AccessibilityManager r1 = r4.f11717g
            boolean r3 = r1.isEnabled()
            if (r3 == 0) goto L7b7
            boolean r1 = r1.isTouchExplorationEnabled()
            if (r1 == 0) goto L7b7
            int r1 = r4.f11724n
            if (r1 != r0) goto L7e1
            goto L7b7
        L7e1:
            r3 = 12
            r5 = 0
            if (r1 == r11) goto L7e9
            p081v0.D.A(r4, r1, r7, r5, r3)
        L7e9:
            r4.f11724n = r0
            r12.invalidate()
            r1 = 32768(0x8000, float:4.5918E-41)
            p081v0.D.A(r4, r0, r1, r5, r3)
            goto L5cd
        L7f6:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p016e1.e.performAction(int, int, android.os.Bundle):boolean");
    }
}
