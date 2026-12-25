package U2;

import Q2.AbstractC0180y;
import Q2.EnumC0179x;
import Q2.InterfaceC0178w;
import T2.F;
import T2.InterfaceC0193g;

/* JADX INFO: loaded from: classes.dex */
public final class e extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f3609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0193g f3610f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g f3611g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(InterfaceC0193g interfaceC0193g, g gVar, p079u2.d dVar) {
        super(2, dVar);
        this.f3610f = interfaceC0193g;
        this.f3611g = gVar;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        e eVar = new e(this.f3610f, this.f3611g, dVar);
        eVar.f3609e = obj;
        return eVar;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((e) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f3608d;
        p064q2.y yVar = p064q2.y.f10150a;
        if (i4 == 0) {
            p064q2.a.e(obj);
            InterfaceC0178w interfaceC0178w = (InterfaceC0178w) this.f3609e;
            g gVar = this.f3611g;
            int i5 = gVar.f3616e;
            if (i5 == -3) {
                i5 = -2;
            }
            EnumC0179x enumC0179x = EnumC0179x.f2998f;
            D2.e fVar = new f(gVar, null);
            S2.q qVar = new S2.q(AbstractC0180y.r(interfaceC0178w, gVar.f3615d), S2.l.a(i5, 4, gVar.f3617f));
            qVar.e0(enumC0179x, qVar, fVar);
            this.f3608d = 1;
            Object objH = F.h(this.f3610f, qVar, true, this);
            if (objH != aVar) {
                objH = yVar;
            }
            if (objH == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        return yVar;
    }
}
