package V1;

import J.C0112h0;
import Q2.InterfaceC0178w;
import java.util.List;
import p080v.AbstractC0851l;
import p080v.C0850k;

/* JADX INFO: loaded from: classes.dex */
public final class V1 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f4316e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4317f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f4318g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p076u.w f4319h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f4320i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C0112h0 f4321j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f4322k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V1(int i4, List list, p076u.w wVar, boolean z3, C0112h0 c0112h0, boolean z4, p079u2.d dVar) {
        super(2, dVar);
        this.f4317f = i4;
        this.f4318g = list;
        this.f4319h = wVar;
        this.f4320i = z3;
        this.f4321j = c0112h0;
        this.f4322k = z4;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        V1 v4 = new V1(this.f4317f, this.f4318g, this.f4319h, this.f4320i, this.f4321j, this.f4322k, dVar);
        v4.f4316e = obj;
        return v4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((V1) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f4315d;
        p064q2.y yVar = p064q2.y.f10150a;
        try {
            if (i4 == 0) {
                p064q2.a.e(obj);
                if (this.f4317f < 0 || this.f4318g.isEmpty() || System.currentTimeMillis() - this.f4321j.f() < 2800) {
                    return yVar;
                }
                p076u.w wVar = this.f4319h;
                p069s0.I i5 = wVar.g().f11053q;
                int i6 = -((int) (((int) (p3.d.f(i5.k(), i5.d()) & 4294967295L)) * (this.f4320i ? 0.26f : 0.34f)));
                p057p.j0 j0Var = p057p.j0.f9892d;
                boolean z3 = this.f4322k;
                int i7 = this.f4317f;
                if (z3) {
                    this.f4315d = 1;
                    Object objB = wVar.b(j0Var, new p076u.t(wVar, i7, i6, null), this);
                    if (objB != aVar) {
                        objB = yVar;
                    }
                    if (objB == aVar) {
                        return aVar;
                    }
                } else {
                    this.f4315d = 2;
                    P0.b bVar = ((p076u.o) wVar.f11093f.getValue()).f11044h;
                    float f4 = AbstractC0851l.f11635a;
                    p076u.e eVar = wVar.f11092e;
                    Object objB2 = eVar.f10975a.b(j0Var, new C0850k(i7, bVar, eVar, i6, null), this);
                    if (objB2 != aVar) {
                        objB2 = yVar;
                    }
                    if (objB2 != aVar) {
                        objB2 = yVar;
                    }
                    if (objB2 != aVar) {
                        objB2 = yVar;
                    }
                    if (objB2 == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i4 != 1 && i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p064q2.a.e(obj);
            }
        } catch (Throwable th) {
            p064q2.a.b(th);
        }
        return yVar;
    }
}
