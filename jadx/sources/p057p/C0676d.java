package p057p;

import D2.e;
import Q2.AbstractC0180y;
import Q2.InterfaceC0178w;
import Q2.X;
import p064q2.y;
import p065r.W;
import p068s.h;
import p068s.j;
import p068s.k;
import p068s.l;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: renamed from: p.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0676d extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f9836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9837e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f9838f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ W f9839g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f9840h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p068s.i f9841i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ AbstractC0684j f9842j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0676d(W w3, long j4, p068s.i iVar, AbstractC0684j abstractC0684j, d dVar) {
        super(2, dVar);
        this.f9839g = w3;
        this.f9840h = j4;
        this.f9841i = iVar;
        this.f9842j = abstractC0684j;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        C0676d c0676d = new C0676d(this.f9839g, this.f9840h, this.f9841i, this.f9842j, dVar);
        c0676d.f9838f = obj;
        return c0676d;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0676d) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008a  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ac A[RETURN] */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        X xQ;
        Object objD;
        boolean z3;
        k kVar;
        l lVar;
        l lVar2;
        a aVar = a.f12117d;
        int i4 = this.f9837e;
        AbstractC0684j abstractC0684j = this.f9842j;
        p068s.i iVar = this.f9841i;
        if (i4 != 0) {
            if (i4 == 1) {
                xQ = (X) this.f9838f;
                p064q2.a.e(obj);
                objD = obj;
            } else if (i4 == 2) {
                z3 = this.f9836d;
                p064q2.a.e(obj);
                if (z3) {
                    kVar = new k(this.f9840h);
                    lVar = new l(kVar);
                    this.f9838f = lVar;
                    this.f9837e = 3;
                    if (iVar.a(kVar, this) == aVar) {
                        return aVar;
                    }
                    lVar2 = lVar;
                    this.f9838f = null;
                    this.f9837e = 4;
                    if (iVar.a(lVar2, this) == aVar) {
                        return aVar;
                    }
                }
            } else if (i4 == 3) {
                lVar2 = (l) this.f9838f;
                p064q2.a.e(obj);
                this.f9838f = null;
                this.f9837e = 4;
                if (iVar.a(lVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 4 && i4 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p064q2.a.e(obj);
            }
            abstractC0684j.f9879C = null;
            return y.f10150a;
        }
        p064q2.a.e(obj);
        xQ = AbstractC0180y.q((InterfaceC0178w) this.f9838f, null, null, new C0674c(this.f9842j, this.f9840h, this.f9841i, null), 3);
        this.f9838f = xQ;
        this.f9837e = 1;
        objD = this.f9839g.d(this);
        if (objD == aVar) {
            return aVar;
        }
        boolean zBooleanValue = ((Boolean) objD).booleanValue();
        if (xQ.isActive()) {
            this.f9838f = null;
            this.f9836d = zBooleanValue;
            this.f9837e = 2;
            if (AbstractC0180y.d(xQ, this) == aVar) {
                return aVar;
            }
            z3 = zBooleanValue;
            if (z3) {
                kVar = new k(this.f9840h);
                lVar = new l(kVar);
                this.f9838f = lVar;
                this.f9837e = 3;
                if (iVar.a(kVar, this) == aVar) {
                    return aVar;
                }
                lVar2 = lVar;
                this.f9838f = null;
                this.f9837e = 4;
                if (iVar.a(lVar2, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            k kVar2 = abstractC0684j.f9879C;
            if (kVar2 != null) {
                h lVar3 = zBooleanValue ? new l(kVar2) : new j(kVar2);
                this.f9838f = null;
                this.f9837e = 5;
                if (iVar.a(lVar3, this) == aVar) {
                    return aVar;
                }
            }
        }
        abstractC0684j.f9879C = null;
        return y.f10150a;
    }
}
