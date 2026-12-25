package f3;

import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class n extends w2.h implements D2.f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7921e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ p064q2.b f7922f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p f7923g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar, p079u2.d dVar) {
        super(3, dVar);
        this.f7923g = pVar;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        n nVar = new n(this.f7923g, (p079u2.d) obj3);
        nVar.f7922f = (p064q2.b) obj;
        return nVar.invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f7921e;
        if (i4 == 0) {
            p064q2.a.e(obj);
            p064q2.b bVar = this.f7922f;
            p pVar = this.f7923g;
            byte bR = ((t) pVar.f7934d).r();
            if (bR == 1) {
                return pVar.e(true);
            }
            if (bR == 0) {
                return pVar.e(false);
            }
            if (bR != 6) {
                if (bR == 8) {
                    return pVar.d();
                }
                t.n((t) pVar.f7934d, "Can't begin reading element, unexpected token", 0, null, 6);
                throw null;
            }
            this.f7921e = 1;
            obj = p.a(pVar, bVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        return (kotlinx.serialization.json.b) obj;
    }
}
