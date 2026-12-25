package V1;

/* JADX INFO: renamed from: V1.p1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0284p1 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f4847e;

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        C0284p1 c0284p1 = new C0284p1(2, dVar);
        c0284p1.f4847e = obj;
        return c0284p1;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0284p1) create((p054o0.C) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f4846d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            p054o0.C c4 = (p054o0.C) this.f4847e;
            C0279o1 c0279o1 = new C0279o1(2, null);
            this.f4846d = 1;
            if (c4.I0(c0279o1, this) == aVar) {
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
