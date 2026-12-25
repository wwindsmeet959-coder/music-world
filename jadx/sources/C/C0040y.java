package C;

import p077u0.AbstractC0807f;
import p090y.m0;

/* JADX INFO: renamed from: C.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0040y extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ A.G f553f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m0 f554g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0040y(A.G g4, m0 m0Var, p079u2.d dVar) {
        super(2, dVar);
        this.f553f = g4;
        this.f554g = m0Var;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        C0040y c0040y = new C0040y(this.f553f, this.f554g, dVar);
        c0040y.f552e = obj;
        return c0040y;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0040y) create((p054o0.C) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f551d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            p054o0.C c4 = (p054o0.C) this.f552e;
            c4.getClass();
            C0039x c0039x = new C0039x(this.f553f, new C0028l(AbstractC0807f.v(c4).f11145v), this.f554g, null);
            this.f551d = 1;
            if (p018f.b.d(c4, c0039x, this) == aVar) {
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
