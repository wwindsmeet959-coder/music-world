package p069s0;

import J.C0134t;
import L.a;
import L.d;
import V.p;
import androidx.media3.session.MediaUtils;
import p013d1.r;
import p054o0.l;
import p077u0.AbstractC0807f;
import p077u0.AbstractC0815n;
import p077u0.D;
import p077u0.G;
import p077u0.o0;
import p077u0.p0;
import p081v0.C0897t;

/* JADX INFO: loaded from: classes.dex */
public final class C implements X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ D f10595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10596b;

    public C(D d4, Object obj) {
        this.f10595a = d4;
        this.f10596b = obj;
    }

    @Override // p069s0.X
    public final void a() {
        D d4 = this.f10595a;
        d4.e();
        D d5 = (D) d4.f10606m.remove(this.f10596b);
        if (d5 != null) {
            if (d4.f10611r <= 0) {
                throw new IllegalStateException("No pre-composed items to dispose");
            }
            D d6 = d4.f10597d;
            int iK = ((a) d6.p()).f2470d.k(d5);
            int i4 = ((a) d6.p()).f2470d.f2478f;
            int i5 = d4.f10611r;
            if (iK < i4 - i5) {
                throw new IllegalStateException("Item is not in pre-composed item range");
            }
            d4.f10610q++;
            d4.f10611r = i5 - 1;
            int i6 = (((a) d6.p()).f2470d.f2478f - d4.f10611r) - d4.f10610q;
            d6.f11137n = true;
            d6.I(iK, i6, 1);
            d6.f11137n = false;
            d4.d(i6);
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:48:0x009e */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:70:0x00ad */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:74:0x0054 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:76:0x0054 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:79:0x00a7 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [o0.l] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [V.p] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [V.p] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [L.d] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v7 */
    @Override // p069s0.X
    public final void b(l lVar) {
        C0134t c0134t;
        p pVar;
        o0 o0Var;
        D d4 = (D) this.f10595a.f10606m.get(this.f10596b);
        if (d4 == null || (c0134t = d4.f11148y) == null || (pVar = (p) c0134t.f2110f) == null) {
            return;
        }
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
            if ((pVar4.f3692g & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0) {
                p pVar5 = pVar4;
                while (true) {
                    if (pVar5 != null) {
                        if ((pVar5.f3691f & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0) {
                            ?? dVar2 = 0;
                            ?? F3 = pVar5;
                            while (F3 != 0) {
                                if (F3 instanceof p0) {
                                    p0 p0Var = (p0) F3;
                                    boolean zEquals = "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode".equals(p0Var.l());
                                    o0 o0Var2 = o0.f11360e;
                                    if (zEquals) {
                                        lVar.invoke(p0Var);
                                        o0Var = o0Var2;
                                    } else {
                                        o0Var = o0.f11359d;
                                    }
                                    if (o0Var != o0.f11361f) {
                                        if (o0Var == o0Var2) {
                                            break;
                                        }
                                    } else {
                                        return;
                                    }
                                } else if ((F3.f3691f & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0 && (F3 instanceof AbstractC0815n)) {
                                    p pVar6 = ((AbstractC0815n) F3).f11357r;
                                    int i4 = 0;
                                    F3 = F3;
                                    dVar2 = dVar2;
                                    while (pVar6 != null) {
                                        if ((pVar6.f3691f & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0) {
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

    @Override // p069s0.X
    public final int c() {
        D d4 = (D) this.f10595a.f10606m.get(this.f10596b);
        if (d4 != null) {
            return ((a) d4.n()).f2470d.f2478f;
        }
        return 0;
    }

    @Override // p069s0.X
    public final void d(int i4, long j4) {
        D d4 = this.f10595a;
        D d5 = (D) d4.f10606m.get(this.f10596b);
        if (d5 == null || !d5.D()) {
            return;
        }
        int i5 = ((a) d5.n()).f2470d.f2478f;
        if (i4 < 0 || i4 >= i5) {
            throw new IndexOutOfBoundsException("Index (" + i4 + ") is out of bound of [0, " + i5 + ')');
        }
        if (d5.E()) {
            throw new IllegalArgumentException("Pre-measure called on node that is not placed");
        }
        D d6 = d4.f10597d;
        d6.f11137n = true;
        ((C0897t) G.a(d5)).u((D) ((a) d5.n()).get(i4), j4);
        d6.f11137n = false;
    }
}
