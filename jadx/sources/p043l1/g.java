package p043l1;

import D2.e;
import p064q2.y;
import p067r2.x;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class g extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f8831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f8832f;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: D2.e */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public g(e eVar, d dVar) {
        super(2, dVar);
        this.f8832f = (i) eVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [D2.e, w2.i] */
    @Override // w2.a
    public final d create(Object obj, d dVar) {
        g gVar = new g(this.f8832f, dVar);
        gVar.f8831e = obj;
        return gVar;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((g) create((b) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [D2.e, w2.i] */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f8830d;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            b bVar = (b) this.f8831e;
            p064q2.a.e(obj);
            return bVar;
        }
        p064q2.a.e(obj);
        b bVar2 = new b(x.t(((b) this.f8831e).a()), false);
        this.f8831e = bVar2;
        this.f8830d = 1;
        return this.f8832f.invoke(bVar2, this) == aVar ? aVar : bVar2;
    }
}
