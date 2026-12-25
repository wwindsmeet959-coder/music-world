package V1;

import Q2.InterfaceC0178w;
import T2.InterfaceC0192f;

/* JADX INFO: renamed from: V1.l2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0265l2 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S2 f4759e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0265l2(S2 s3, p079u2.d dVar) {
        super(2, dVar);
        this.f4759e = s3;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new C0265l2(this.f4759e, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0265l2) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f4758d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            S2 s3 = this.f4759e;
            InterfaceC0192f settings = s3.f4218d.getSettings();
            C0245h2 c0245h2 = new C0245h2(s3, 3);
            this.f4758d = 1;
            if (settings.collect(c0245h2, this) == aVar) {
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
