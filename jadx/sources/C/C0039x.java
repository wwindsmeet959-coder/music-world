package C;

import p090y.m0;

/* JADX INFO: renamed from: C.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0039x extends w2.h implements D2.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f546e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f547f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ A.G f548g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0028l f549h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ m0 f550i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0039x(A.G g4, C0028l c0028l, m0 m0Var, p079u2.d dVar) {
        super(2, dVar);
        this.f548g = g4;
        this.f549h = c0028l;
        this.f550i = m0Var;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        C0039x c0039x = new C0039x(this.f548g, this.f549h, this.f550i, dVar);
        c0039x.f547f = obj;
        return c0039x;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0039x) create((p054o0.A) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Code duplicated, block: B:32:0x0080 A[RETURN] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object, java.util.List] */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p054o0.A a3;
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f546e;
        if (i4 != 0) {
            if (i4 == 1) {
                a3 = (p054o0.A) this.f547f;
                p064q2.a.e(obj);
            } else {
                if (i4 != 2 && i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p064q2.a.e(obj);
            }
            return p064q2.y.f10150a;
        }
        p064q2.a.e(obj);
        a3 = (p054o0.A) this.f547f;
        this.f547f = a3;
        this.f546e = 1;
        obj = G2.a.f(a3, this);
        if (obj == aVar) {
            return aVar;
        }
        p054o0.i iVar = (p054o0.i) obj;
        if (G2.a.F(iVar) && (iVar.f9471b & 33) != 0) {
            ?? r4 = iVar.f9470a;
            int size = r4.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    this.f547f = null;
                    this.f546e = 2;
                    if (G2.a.k(a3, this.f548g, this.f549h, iVar, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (((p054o0.s) r4.get(i5)).b()) {
                        break;
                    }
                    i5++;
                }
            }
            if (!G2.a.F(iVar)) {
                this.f547f = null;
                this.f546e = 3;
                if (G2.a.l(a3, this.f550i, iVar, this) == aVar) {
                    return aVar;
                }
            }
        } else if (!G2.a.F(iVar)) {
            this.f547f = null;
            this.f546e = 3;
            if (G2.a.l(a3, this.f550i, iVar, this) == aVar) {
                return aVar;
            }
        }
        return p064q2.y.f10150a;
    }
}
