package A0;

import B0.q;
import p013d1.r;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class g extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f131d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f132e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ float f133f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h f134g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, p079u2.d dVar) {
        super(2, dVar);
        this.f134g = hVar;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        g gVar = new g(this.f134g, dVar);
        gVar.f133f = ((Number) obj).floatValue();
        return gVar;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((g) create(Float.valueOf(((Number) obj).floatValue()), (p079u2.d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        boolean z3;
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f132e;
        if (i4 == 0) {
            p064q2.a.e(obj);
            float f4 = this.f133f;
            h hVar = this.f134g;
            Object obj2 = hVar.f135a.f295d.f284d.get(B0.h.f262e);
            if (obj2 == null) {
                obj2 = null;
            }
            D2.e eVar = (D2.e) obj2;
            if (eVar == null) {
                r.s("Required value was null.");
                throw null;
            }
            boolean z4 = ((B0.g) hVar.f135a.f295d.a(q.f332p)).f256c;
            if (z4) {
                f4 = -f4;
            }
            p005b0.c cVar = new p005b0.c(p000a.a.P(0.0f, f4));
            this.f131d = z4;
            this.f132e = 1;
            obj = eVar.invoke(cVar, this);
            if (obj == aVar) {
                return aVar;
            }
            z3 = z4;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z3 = this.f131d;
            p064q2.a.e(obj);
        }
        float fE = p005b0.c.e(((p005b0.c) obj).f7060a);
        if (z3) {
            fE = -fE;
        }
        return new Float(fE);
    }
}
