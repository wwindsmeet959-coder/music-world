package p057p;

import D2.e;
import E2.s;
import J.C0134t;
import Q2.AbstractC0180y;
import Q2.InterfaceC0178w;
import V.p;
import Y.c;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.media3.session.MediaUtils;
import p064q2.y;
import p065r.C0700a;
import p065r.Y;
import p068s.k;
import p077u0.AbstractC0807f;
import p077u0.AbstractC0815n;
import p077u0.D;
import p077u0.n0;
import p077u0.p0;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: renamed from: p.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0674c extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f9830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AbstractC0684j f9832f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f9833g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p068s.i f9834h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0674c(AbstractC0684j abstractC0684j, long j4, p068s.i iVar, d dVar) {
        super(2, dVar);
        this.f9832f = abstractC0684j;
        this.f9833g = j4;
        this.f9834h = iVar;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new C0674c(this.f9832f, this.f9833g, this.f9834h, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0674c) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:104:0x005a */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:106:0x005a */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:109:0x00b4 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:27:0x0078 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:48:0x00ab */
    /* JADX WARN: Code duplicated, block: B:76:0x00fe  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [V.p] */
    /* JADX WARN: Type inference failed for: r11v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8, types: [V.p] */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [L.d] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r15v8 */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        boolean z3;
        boolean z4;
        C0134t c0134t;
        k kVar;
        a aVar = a.f12117d;
        int i4 = this.f9831e;
        AbstractC0684j abstractC0684j = this.f9832f;
        if (i4 != 0) {
            if (i4 == 1) {
                p064q2.a.e(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kVar = this.f9830d;
                p064q2.a.e(obj);
            }
            abstractC0684j.f9879C = kVar;
            return y.f10150a;
        }
        p064q2.a.e(obj);
        abstractC0684j.getClass();
        s sVar = new s();
        C0700a c0700a = Y.f10356r;
        c cVar = new c(sVar, 2);
        p pVar = abstractC0684j.f3689d;
        if (!pVar.f3701p) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        p pVar2 = pVar.f3693h;
        D dV = AbstractC0807f.v(abstractC0684j);
        loop0: while (dV != null) {
            if ((((p) dV.f11148y.f2110f).f3692g & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0) {
                while (pVar2 != null) {
                    if ((pVar2.f3691f & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0) {
                        ?? F3 = pVar2;
                        ?? dVar = 0;
                        while (F3 != 0) {
                            if (F3 instanceof p0) {
                                p0 p0Var = (p0) F3;
                                if (!(c0700a.equals(p0Var.l()) ? ((Boolean) cVar.invoke(p0Var)).booleanValue() : true)) {
                                    break loop0;
                                }
                            } else {
                                if (((F3.f3691f & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0) && (F3 instanceof AbstractC0815n)) {
                                    p pVar3 = ((AbstractC0815n) F3).f11357r;
                                    int i5 = 0;
                                    F3 = F3;
                                    dVar = dVar;
                                    while (pVar3 != null) {
                                        if ((pVar3.f3691f & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0) {
                                            i5++;
                                            dVar = dVar;
                                            if (i5 == 1) {
                                                F3 = pVar3;
                                            } else {
                                                if (dVar == 0) {
                                                    dVar = new L.d(new p[16]);
                                                }
                                                if (F3 != 0) {
                                                    dVar.c(F3);
                                                    F3 = 0;
                                                }
                                                dVar.c(pVar3);
                                            }
                                        }
                                        pVar3 = pVar3.f3694i;
                                        F3 = F3;
                                        dVar = dVar;
                                    }
                                    if (i5 == 1) {
                                    }
                                }
                            }
                            F3 = AbstractC0807f.f(dVar);
                        }
                    }
                    pVar2 = pVar2.f3693h;
                }
            }
            dV = dV.s();
            pVar2 = (dV == null || (c0134t = dV.f11148y) == null) ? null : (n0) c0134t.f2109e;
        }
        if (sVar.f877d) {
            z3 = true;
        } else {
            int i6 = AbstractC0697x.f9978b;
            ViewParent parent = AbstractC0807f.x(abstractC0684j).getParent();
            while (true) {
                if (parent == null || !(parent instanceof ViewGroup)) {
                    z4 = false;
                    break;
                }
                ViewGroup viewGroup = (ViewGroup) parent;
                if (viewGroup.shouldDelayChildPressedState()) {
                    z4 = true;
                    break;
                }
                parent = viewGroup.getParent();
            }
            if (z4) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        if (z3) {
            long j4 = AbstractC0697x.f9977a;
            this.f9831e = 1;
            if (AbstractC0180y.f(j4, this) == aVar) {
                return aVar;
            }
        }
        k kVar2 = new k(this.f9833g);
        this.f9830d = kVar2;
        this.f9831e = 2;
        if (this.f9834h.a(kVar2, this) == aVar) {
            return aVar;
        }
        kVar = kVar2;
        abstractC0684j.f9879C = kVar;
        return y.f10150a;
    }
}
