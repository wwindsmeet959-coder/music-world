package K1;

import A.A;
import A.G;
import E2.w;
import F1.l;
import P1.m;
import Q2.AbstractC0174s;
import Q2.AbstractC0180y;
import S1.k;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f2444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f2445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final A f2446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final G f2447d;

    public h(l lVar, k kVar, A a3) {
        this.f2444a = lVar;
        this.f2445b = kVar;
        this.f2446c = a3;
        this.f2447d = new G(lVar, a3);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0077  */
    /* JADX WARN: Code duplicated, block: B:18:0x0095  */
    /* JADX WARN: Code duplicated, block: B:20:0x0098  */
    /* JADX WARN: Code duplicated, block: B:23:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:26:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:29:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:31:0x00df  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00c1 -> B:24:0x00c8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(K1.h r19, J1.m r20, F1.b r21, P1.i r22, java.lang.Object r23, P1.m r24, F1.c r25, w2.c r26) throws java.lang.Throwable {
        /*
            r0 = r26
            r19.getClass()
            boolean r1 = r0 instanceof K1.b
            if (r1 == 0) goto L1a
            r1 = r0
            K1.b r1 = (K1.b) r1
            int r2 = r1.f2401n
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L1a
            int r2 = r2 - r3
            r1.f2401n = r2
            r2 = r19
            goto L21
        L1a:
            K1.b r1 = new K1.b
            r2 = r19
            r1.<init>(r2, r0)
        L21:
            java.lang.Object r0 = r1.f2399l
            v2.a r3 = p083v2.a.f12117d
            int r4 = r1.f2401n
            r5 = 0
            r6 = 1
            if (r4 == 0) goto L5b
            if (r4 != r6) goto L53
            int r2 = r1.f2398k
            F1.c r4 = r1.f2397j
            P1.m r7 = r1.f2396i
            java.lang.Object r8 = r1.f2395h
            P1.i r9 = r1.f2394g
            F1.b r10 = r1.f2393f
            J1.m r11 = r1.f2392e
            K1.h r12 = r1.f2391d
            p064q2.a.e(r0)
            r16 = r12
            r12 = r1
            r1 = r10
            r10 = r2
            r2 = r16
            r17 = r9
            r9 = r4
            r4 = r17
            r18 = r8
            r8 = r7
            r7 = r18
            goto Lc8
        L53:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L5b:
            p064q2.a.e(r0)
            r0 = 0
            r4 = r22
            r7 = r23
            r8 = r24
            r9 = r25
            r10 = r0
            r11 = r1
            r0 = r20
            r1 = r21
        L6d:
            F1.l r12 = r2.f2444a
            java.util.List r12 = r1.f1012e
            int r13 = r12.size()
            if (r10 >= r13) goto L95
            java.lang.Object r12 = r12.get(r10)
            H1.c r12 = (H1.c) r12
            r12.getClass()
            H1.e r13 = new H1.e
            H1.n r14 = r0.f2325a
            Y2.i r15 = r12.f1454b
            H1.j r12 = r12.f1453a
            r13.<init>(r14, r8, r15, r12)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            q2.i r12 = new q2.i
            r12.<init>(r13, r10)
            goto L96
        L95:
            r12 = r5
        L96:
            if (r12 == 0) goto Lec
            java.lang.Object r10 = r12.f10128d
            H1.e r10 = (H1.e) r10
            java.lang.Object r12 = r12.f10129e
            java.lang.Number r12 = (java.lang.Number) r12
            int r12 = r12.intValue()
            int r12 = r12 + r6
            r9.getClass()
            r11.f2391d = r2
            r11.f2392e = r0
            r11.f2393f = r1
            r11.f2394g = r4
            r11.f2395h = r7
            r11.f2396i = r8
            r11.f2397j = r9
            r11.f2398k = r12
            r11.f2401n = r6
            java.lang.Object r10 = r10.a(r11)
            if (r10 != r3) goto Lc1
            goto Le8
        Lc1:
            r16 = r11
            r11 = r0
            r0 = r10
            r10 = r12
            r12 = r16
        Lc8:
            H1.g r0 = (H1.g) r0
            r9.getClass()
            if (r0 == 0) goto Le9
            K1.a r3 = new K1.a
            H1.f r1 = r11.f2327c
            H1.n r2 = r11.f2325a
            boolean r4 = r2 instanceof H1.m
            if (r4 == 0) goto Ldc
            H1.m r2 = (H1.m) r2
            goto Ldd
        Ldc:
            r2 = r5
        Ldd:
            if (r2 == 0) goto Le1
            java.lang.String r5 = r2.f1482f
        Le1:
            android.graphics.drawable.BitmapDrawable r2 = r0.f1469a
            boolean r0 = r0.f1470b
            r3.<init>(r2, r0, r1, r5)
        Le8:
            return r3
        Le9:
            r0 = r11
            r11 = r12
            goto L6d
        Lec:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unable to create a decoder that supports: "
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: K1.h.a(K1.h, J1.m, F1.b, P1.i, java.lang.Object, P1.m, F1.c, w2.c):java.lang.Object");
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:20:0x0053 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:52:0x0173 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: E2.w */
    /* JADX DEBUG: Multi-variable search result rejected for r9v1, resolved type: java.lang.Object */
    /* JADX WARN: Code duplicated, block: B:42:0x013b  */
    /* JADX WARN: Code duplicated, block: B:43:0x013e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0141  */
    /* JADX WARN: Code duplicated, block: B:49:0x0167 A[PHI: r1
      0x0167: PHI (r1v23 java.lang.Object) = (r1v20 java.lang.Object), (r1v1 java.lang.Object) binds: [B:47:0x0164, B:14:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x0170  */
    /* JADX WARN: Code duplicated, block: B:53:0x0175  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r9v0, types: [v2.a] */
    /* JADX WARN: Type inference failed for: r9v3, types: [K1.a] */
    public static final Object b(h hVar, P1.i iVar, Object obj, m mVar, F1.c cVar, w2.c cVar2) throws Throwable {
        c cVar3;
        P1.i iVar2;
        Object obj2;
        F1.c cVar4;
        w wVar;
        w wVar2;
        w wVar3;
        h hVar2;
        w wVar4;
        w wVar5;
        P1.i iVar3;
        h hVar3;
        Object obj3;
        J1.m mVar2;
        BitmapDrawable bitmapDrawable;
        Bitmap bitmap;
        hVar.getClass();
        if (cVar2 instanceof c) {
            cVar3 = (c) cVar2;
            int i4 = cVar3.f2412n;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                cVar3.f2412n = i4 - Integer.MIN_VALUE;
            } else {
                cVar3 = new c(hVar, cVar2);
            }
        } else {
            cVar3 = new c(hVar, cVar2);
        }
        c cVar5 = cVar3;
        Object objC = cVar5.f2410l;
        Object obj4 = p083v2.a.f12117d;
        w wVar6 = cVar5.f2412n;
        try {
            if (wVar6 == 0) {
                p064q2.a.e(objC);
                w wVar7 = new w();
                wVar7.f881d = mVar;
                w wVar8 = new w();
                wVar8.f881d = hVar.f2444a.f1044g;
                w wVar9 = new w();
                try {
                    wVar7.f881d = hVar.f2446c.C((m) wVar7.f881d);
                    iVar.getClass();
                    F1.b bVar = (F1.b) wVar8.f881d;
                    m mVar3 = (m) wVar7.f881d;
                    cVar5.f2402d = hVar;
                    cVar5.f2403e = iVar;
                    cVar5.f2404f = obj;
                    cVar5.f2405g = cVar;
                    cVar5.f2406h = wVar7;
                    cVar5.f2407i = wVar8;
                    cVar5.f2408j = wVar9;
                    cVar5.f2409k = wVar9;
                    cVar5.f2412n = 1;
                    objC = hVar.c(bVar, iVar, obj, mVar3, cVar, cVar5);
                    if (objC != obj4) {
                        iVar2 = iVar;
                        obj2 = obj;
                        cVar4 = cVar;
                        wVar = wVar7;
                        wVar2 = wVar8;
                        wVar3 = wVar9;
                        hVar2 = hVar;
                        wVar4 = wVar3;
                    }
                    return obj4;
                } catch (Throwable th) {
                    th = th;
                    wVar6 = wVar9;
                    Object obj5 = wVar6.f881d;
                    J1.m mVar4 = obj5 instanceof J1.m ? (J1.m) obj5 : null;
                    if (mVar4 != null) {
                        S1.e.a(mVar4.f2325a);
                    }
                    throw th;
                }
            }
            if (wVar6 == 1) {
                wVar4 = cVar5.f2409k;
                wVar3 = cVar5.f2408j;
                w wVar10 = cVar5.f2407i;
                wVar = cVar5.f2406h;
                cVar4 = (F1.c) cVar5.f2405g;
                Object obj6 = cVar5.f2404f;
                iVar2 = cVar5.f2403e;
                hVar2 = cVar5.f2402d;
                p064q2.a.e(objC);
                wVar2 = wVar10;
                obj2 = obj6;
            } else {
                if (wVar6 == 2) {
                    wVar3 = cVar5.f2406h;
                    wVar5 = (w) cVar5.f2405g;
                    iVar3 = cVar5.f2403e;
                    hVar3 = cVar5.f2402d;
                    p064q2.a.e(objC);
                    objC = (a) objC;
                    iVar2 = iVar3;
                    hVar2 = hVar3;
                    wVar = wVar5;
                    obj3 = wVar3.f881d;
                    if (obj3 instanceof J1.m) {
                        mVar2 = (J1.m) obj3;
                    } else {
                        mVar2 = null;
                    }
                    if (mVar2 != null) {
                        S1.e.a(mVar2.f2325a);
                    }
                    cVar5.f2402d = null;
                    cVar5.f2403e = null;
                    cVar5.f2404f = null;
                    cVar5.f2405g = null;
                    cVar5.f2406h = null;
                    cVar5.f2407i = null;
                    cVar5.f2408j = null;
                    cVar5.f2409k = null;
                    cVar5.f2412n = 3;
                    hVar2.getClass();
                    iVar2.f2839h.getClass();
                    if (objC != obj4) {
                    }
                    return obj4;
                }
                if (wVar6 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p064q2.a.e(objC);
            }
            obj4 = (a) objC;
            Drawable drawable = obj4.f2387a;
            bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
            if (bitmapDrawable != null && (bitmap = bitmapDrawable.getBitmap()) != null) {
                bitmap.prepareToDraw();
            }
            return obj4;
            wVar4.f881d = objC;
            Object obj7 = wVar3.f881d;
            J1.e eVar = (J1.e) obj7;
            if (eVar instanceof J1.m) {
                AbstractC0174s abstractC0174s = iVar2.f2852u;
                d dVar = new d(hVar2, wVar3, wVar2, iVar2, obj2, wVar, cVar4, null);
                cVar5.f2402d = hVar2;
                cVar5.f2403e = iVar2;
                cVar5.f2404f = cVar4;
                cVar5.f2405g = wVar;
                cVar5.f2406h = wVar3;
                cVar5.f2407i = null;
                cVar5.f2408j = null;
                cVar5.f2409k = null;
                cVar5.f2412n = 2;
                objC = AbstractC0180y.y(abstractC0174s, dVar, cVar5);
                if (objC != obj4) {
                    wVar5 = wVar;
                    iVar3 = iVar2;
                    hVar3 = hVar2;
                    objC = (a) objC;
                    iVar2 = iVar3;
                    hVar2 = hVar3;
                    wVar = wVar5;
                    obj3 = wVar3.f881d;
                    if (obj3 instanceof J1.m) {
                        mVar2 = (J1.m) obj3;
                    } else {
                        mVar2 = null;
                    }
                    if (mVar2 != null) {
                        S1.e.a(mVar2.f2325a);
                    }
                    cVar5.f2402d = null;
                    cVar5.f2403e = null;
                    cVar5.f2404f = null;
                    cVar5.f2405g = null;
                    cVar5.f2406h = null;
                    cVar5.f2407i = null;
                    cVar5.f2408j = null;
                    cVar5.f2409k = null;
                    cVar5.f2412n = 3;
                    hVar2.getClass();
                    iVar2.f2839h.getClass();
                    if (objC != obj4) {
                        obj4 = (a) objC;
                        Drawable drawable2 = obj4.f2387a;
                        if (drawable2 instanceof BitmapDrawable) {
                        }
                        if (bitmapDrawable != null) {
                            bitmap.prepareToDraw();
                        }
                    }
                }
            } else {
                if (!(eVar instanceof J1.d)) {
                    throw new B1.c();
                }
                objC = new a(((J1.d) obj7).f2302a, ((J1.d) obj7).f2303b, ((J1.d) obj7).f2304c, null);
                obj3 = wVar3.f881d;
                if (obj3 instanceof J1.m) {
                    mVar2 = (J1.m) obj3;
                } else {
                    mVar2 = null;
                }
                if (mVar2 != null) {
                    S1.e.a(mVar2.f2325a);
                }
                cVar5.f2402d = null;
                cVar5.f2403e = null;
                cVar5.f2404f = null;
                cVar5.f2405g = null;
                cVar5.f2406h = null;
                cVar5.f2407i = null;
                cVar5.f2408j = null;
                cVar5.f2409k = null;
                cVar5.f2412n = 3;
                hVar2.getClass();
                iVar2.f2839h.getClass();
                if (objC != obj4) {
                    obj4 = (a) objC;
                    Drawable drawable3 = obj4.f2387a;
                    if (drawable3 instanceof BitmapDrawable) {
                    }
                    if (bitmapDrawable != null) {
                        bitmap.prepareToDraw();
                    }
                }
            }
            return obj4;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x006e  */
    /* JADX WARN: Code duplicated, block: B:19:0x0086  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:46:0x009e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x009b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x009b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00c8 -> B:29:0x00ca). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(F1.b r20, P1.i r21, java.lang.Object r22, P1.m r23, F1.c r24, w2.c r25) {
        /*
            r19 = this;
            r0 = r25
            boolean r1 = r0 instanceof K1.e
            if (r1 == 0) goto L17
            r1 = r0
            K1.e r1 = (K1.e) r1
            int r2 = r1.f2430m
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.f2430m = r2
            r2 = r19
            goto L1e
        L17:
            K1.e r1 = new K1.e
            r2 = r19
            r1.<init>(r2, r0)
        L1e:
            java.lang.Object r0 = r1.f2428k
            v2.a r3 = p083v2.a.f12117d
            int r4 = r1.f2430m
            r5 = 1
            if (r4 == 0) goto L53
            if (r4 != r5) goto L4b
            int r4 = r1.f2427j
            F1.c r7 = r1.f2426i
            P1.m r8 = r1.f2425h
            java.lang.Object r9 = r1.f2424g
            P1.i r10 = r1.f2423f
            F1.b r11 = r1.f2422e
            K1.h r12 = r1.f2421d
            p064q2.a.e(r0)
            r16 = r10
            r10 = r1
            r1 = r16
            r17 = r9
            r9 = r4
            r4 = r17
            r18 = r8
            r8 = r7
            r7 = r18
            goto Lca
        L4b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L53:
            p064q2.a.e(r0)
            r0 = 0
            r4 = r22
            r7 = r23
            r8 = r24
            r9 = r0
            r10 = r1
            r12 = r2
            r0 = r20
            r1 = r21
        L64:
            F1.l r11 = r12.f2444a
            java.util.List r11 = r0.f1011d
            int r13 = r11.size()
        L6c:
            if (r9 >= r13) goto L9e
            java.lang.Object r14 = r11.get(r9)
            q2.i r14 = (p064q2.i) r14
            java.lang.Object r15 = r14.f10128d
            J1.f r15 = (J1.f) r15
            java.lang.Object r14 = r14.f10129e
            java.lang.Class r14 = (java.lang.Class) r14
            java.lang.Class r6 = r4.getClass()
            boolean r6 = r14.isAssignableFrom(r6)
            if (r6 == 0) goto L9b
            java.lang.String r6 = "null cannot be cast to non-null type coil.fetch.Fetcher.Factory<kotlin.Any>"
            E2.l.c(r6, r15)
            J1.g r6 = r15.a(r4, r7)
            if (r6 == 0) goto L9b
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            q2.i r11 = new q2.i
            r11.<init>(r6, r9)
            goto L9f
        L9b:
            int r9 = r9 + 1
            goto L6c
        L9e:
            r11 = 0
        L9f:
            if (r11 == 0) goto Le7
            java.lang.Object r6 = r11.f10128d
            J1.g r6 = (J1.g) r6
            java.lang.Object r9 = r11.f10129e
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            int r9 = r9 + r5
            r8.getClass()
            r10.f2421d = r12
            r10.f2422e = r0
            r10.f2423f = r1
            r10.f2424g = r4
            r10.f2425h = r7
            r10.f2426i = r8
            r10.f2427j = r9
            r10.f2430m = r5
            java.lang.Object r6 = r6.a(r10)
            if (r6 != r3) goto Lc8
            return r3
        Lc8:
            r11 = r0
            r0 = r6
        Lca:
            r6 = r0
            J1.e r6 = (J1.e) r6
            r8.getClass()     // Catch: java.lang.Throwable -> Ld5
            if (r6 == 0) goto Ld3
            return r6
        Ld3:
            r0 = r11
            goto L64
        Ld5:
            r0 = move-exception
            r1 = r0
            boolean r0 = r6 instanceof J1.m
            if (r0 == 0) goto Lde
            J1.m r6 = (J1.m) r6
            goto Ldf
        Lde:
            r6 = 0
        Ldf:
            if (r6 == 0) goto Le6
            H1.n r0 = r6.f2325a
            S1.e.a(r0)
        Le6:
            throw r1
        Le7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unable to create a fetcher that supports: "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: K1.h.c(F1.b, P1.i, java.lang.Object, P1.m, F1.c, w2.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    public final Object d(j jVar, w2.c cVar) throws Throwable {
        f fVar;
        h hVar;
        j jVar2 = jVar;
        G g4 = this.f2447d;
        if (cVar instanceof f) {
            fVar = (f) cVar;
            int i4 = fVar.f2435h;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                fVar.f2435h = i4 - Integer.MIN_VALUE;
            } else {
                fVar = new f(this, cVar);
            }
        } else {
            fVar = new f(this, cVar);
        }
        f fVar2 = fVar;
        Object objY = fVar2.f2433f;
        p083v2.a aVar = p083v2.a.f12117d;
        int i5 = fVar2.f2435h;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j jVar3 = fVar2.f2432e;
            hVar = fVar2.f2431d;
            try {
                p064q2.a.e(objY);
            } catch (Throwable th) {
                th = th;
                jVar2 = jVar3;
                if (!(th instanceof CancellationException)) {
                    throw th;
                }
                A a3 = hVar.f2446c;
                return A.w(jVar2.f2456d, th);
            }
        }
        p064q2.a.e(objY);
        try {
            P1.i iVar = jVar2.f2456d;
            Object obj = iVar.f2833b;
            Q1.g gVar = jVar2.f2457e;
            Bitmap.Config config = S1.e.f3160a;
            F1.c cVar2 = jVar2.f2458f;
            m mVarA = this.f2446c.A(iVar, gVar);
            Q1.f fVar3 = mVarA.f2863e;
            List list = this.f2444a.f1044g.f1009b;
            int size = list.size();
            Object obj2 = obj;
            int i6 = 0;
            while (i6 < size) {
                p064q2.i iVar2 = (p064q2.i) list.get(i6);
                M1.a aVar2 = (M1.a) iVar2.f10128d;
                List list2 = list;
                if (((Class) iVar2.f10129e).isAssignableFrom(obj2.getClass())) {
                    E2.l.c("null cannot be cast to non-null type coil.map.Mapper<kotlin.Any, *>", aVar2);
                    Object objA = aVar2.a(obj2, mVarA);
                    if (objA != null) {
                        obj2 = objA;
                    }
                }
                i6++;
                list = list2;
            }
            N1.b bVarQ = g4.q(iVar, obj2, mVarA, cVar2);
            N1.c cVarK = bVarQ != null ? g4.k(iVar, bVarQ, gVar, fVar3) : null;
            if (cVarK != null) {
                return G.r(jVar2, iVar, bVarQ, cVarK);
            }
            AbstractC0174s abstractC0174s = iVar.f2851t;
            g gVar2 = new g(this, iVar, obj2, mVarA, cVar2, bVarQ, jVar, null);
            fVar2.f2431d = this;
            fVar2.f2432e = jVar2;
            fVar2.f2435h = 1;
            objY = AbstractC0180y.y(abstractC0174s, gVar2, fVar2);
            return objY == aVar ? aVar : objY;
        } catch (Throwable th2) {
            th = th2;
            hVar = this;
            if (!(th instanceof CancellationException)) {
                throw th;
            }
            A a4 = hVar.f2446c;
            return A.w(jVar2.f2456d, th);
        }
    }
}
