package V1;

import Q2.InterfaceC0178w;
import T2.InterfaceC0192f;

/* JADX INFO: renamed from: V1.n2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0275n2 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S2 f4799e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0275n2(S2 s3, p079u2.d dVar) {
        super(2, dVar);
        this.f4799e = s3;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new C0275n2(this.f4799e, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0275n2) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f4798d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            S2 s3 = this.f4799e;
            InterfaceC0192f activeProfileId = s3.f4218d.getActiveProfileId();
            C0245h2 c0245h2 = new C0245h2(s3, 5);
            this.f4798d = 1;
            if (activeProfileId.collect(c0245h2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        return p064q2.y.f10150a;
    }
}
