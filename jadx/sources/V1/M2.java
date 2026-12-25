package V1;

import Q2.AbstractC0180y;
import Q2.InterfaceC0178w;

/* JADX INFO: loaded from: classes.dex */
public final class M2 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f4060e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S2 f4061f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M2(S2 s3, p079u2.d dVar) {
        super(2, dVar);
        this.f4061f = s3;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        M2 m4 = new M2(this.f4061f, dVar);
        m4.f4060e = obj;
        return m4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((M2) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        InterfaceC0178w interfaceC0178w;
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f4059d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            interfaceC0178w = (InterfaceC0178w) this.f4060e;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC0178w = (InterfaceC0178w) this.f4060e;
            p064q2.a.e(obj);
        }
        while (AbstractC0180y.n(interfaceC0178w)) {
            S2 s3 = this.f4061f;
            S2.h(s3);
            long j4 = ((j4) s3.f4227m.getValue()).f4679F ? 250L : 1000L;
            this.f4060e = interfaceC0178w;
            this.f4059d = 1;
            if (AbstractC0180y.f(j4, this) == aVar) {
                return aVar;
            }
        }
        return p064q2.y.f10150a;
    }
}
