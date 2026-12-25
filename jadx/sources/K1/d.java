package K1;

import E2.w;
import J1.m;
import Q2.InterfaceC0178w;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class d extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2413d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f2414e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w f2415f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w f2416g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ P1.i f2417h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f2418i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ w f2419j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ F1.c f2420k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h hVar, w wVar, w wVar2, P1.i iVar, Object obj, w wVar3, F1.c cVar, p079u2.d dVar) {
        super(2, dVar);
        this.f2414e = hVar;
        this.f2415f = wVar;
        this.f2416g = wVar2;
        this.f2417h = iVar;
        this.f2418i = obj;
        this.f2419j = wVar3;
        this.f2420k = cVar;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new d(this.f2414e, this.f2415f, this.f2416g, this.f2417h, this.f2418i, this.f2419j, this.f2420k, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((d) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f2413d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            m mVar = (m) this.f2415f.f881d;
            F1.b bVar = (F1.b) this.f2416g.f881d;
            P1.m mVar2 = (P1.m) this.f2419j.f881d;
            this.f2413d = 1;
            obj = h.a(this.f2414e, mVar, bVar, this.f2417h, this.f2418i, mVar2, this.f2420k, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        return obj;
    }
}
