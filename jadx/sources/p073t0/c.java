package p073t0;

import L.d;
import V.p;
import java.util.HashSet;
import p013d1.r;
import p057p.K;
import p072t.T;
import p077u0.AbstractC0807f;
import p077u0.AbstractC0815n;
import p077u0.C0804c;
import p077u0.D;
import p081v0.C0897t;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0897t f10942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f10943b = new d(new C0804c[16]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f10944c = new d(new g[16]);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f10945d = new d(new D[16]);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f10946e = new d(new g[16]);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f10947f;

    public c(C0897t c0897t) {
        this.f10942a = c0897t;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:43:0x008e */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:67:0x009d */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:68:0x003c */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:70:0x003c */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:73:0x0097 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [V.p] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [V.p] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [L.d] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public static void b(p pVar, g gVar, HashSet hashSet) {
        p pVar2 = pVar.f3689d;
        if (!pVar2.f3701p) {
            r.r("visitSubtreeIf called on an unattached node");
            throw null;
        }
        d dVar = new d(new p[16]);
        p pVar3 = pVar2.f3694i;
        if (pVar3 == null) {
            AbstractC0807f.b(dVar, pVar2);
        } else {
            dVar.c(pVar3);
        }
        while (dVar.m()) {
            p pVar4 = (p) dVar.o(dVar.f2478f - 1);
            if ((pVar4.f3692g & 32) != 0) {
                p pVar5 = pVar4;
                while (true) {
                    if (pVar5 != null) {
                        if ((pVar5.f3691f & 32) != 0) {
                            ?? dVar2 = 0;
                            ?? F3 = pVar5;
                            while (F3 != 0) {
                                if (F3 instanceof d) {
                                    d dVar3 = (d) F3;
                                    if (dVar3 instanceof C0804c) {
                                        C0804c c0804c = (C0804c) dVar3;
                                        if ((c0804c.f11305q instanceof T) && c0804c.f11307s.contains(gVar)) {
                                            hashSet.add(dVar3);
                                        }
                                    }
                                    if (dVar3.i().e(gVar)) {
                                        break;
                                    }
                                } else if ((F3.f3691f & 32) != 0 && (F3 instanceof AbstractC0815n)) {
                                    p pVar6 = ((AbstractC0815n) F3).f11357r;
                                    int i4 = 0;
                                    F3 = F3;
                                    dVar2 = dVar2;
                                    while (pVar6 != null) {
                                        if ((pVar6.f3691f & 32) != 0) {
                                            i4++;
                                            dVar2 = dVar2;
                                            if (i4 == 1) {
                                                F3 = pVar6;
                                            } else {
                                                if (dVar2 == 0) {
                                                    dVar2 = new d(new p[16]);
                                                }
                                                if (F3 != 0) {
                                                    dVar2.c(F3);
                                                    F3 = 0;
                                                }
                                                dVar2.c(pVar6);
                                            }
                                        }
                                        pVar6 = pVar6.f3694i;
                                        F3 = F3;
                                        dVar2 = dVar2;
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                F3 = AbstractC0807f.f(dVar2);
                            }
                        }
                        pVar5 = pVar5.f3694i;
                    }
                }
            }
            AbstractC0807f.b(dVar, pVar4);
        }
    }

    public final void a() {
        if (this.f10947f) {
            return;
        }
        this.f10947f = true;
        K k4 = new K(3, this);
        d dVar = this.f10942a.f12068s0;
        if (dVar.i(k4)) {
            return;
        }
        dVar.c(k4);
    }
}
