package V1;

import Q2.InterfaceC0178w;

/* JADX INFO: loaded from: classes.dex */
public final class N2 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S2 f4074d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N2(S2 s3, p079u2.d dVar) {
        super(2, dVar);
        this.f4074d = s3;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new N2(this.f4074d, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        N2 n4 = (N2) create((InterfaceC0178w) obj, (p079u2.d) obj2);
        p064q2.y yVar = p064q2.y.f10150a;
        n4.invokeSuspend(yVar);
        return yVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p064q2.a.e(obj);
        this.f4074d.Z("Removed download", "success");
        return p064q2.y.f10150a;
    }
}
