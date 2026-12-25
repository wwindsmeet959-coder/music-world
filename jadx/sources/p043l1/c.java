package p043l1;

import D2.e;
import E2.l;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class c extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8825d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f8826e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f8827f;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: D2.e */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c(e eVar, d dVar) {
        super(2, dVar);
        this.f8827f = (i) eVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [D2.e, w2.i] */
    @Override // w2.a
    public final d create(Object obj, d dVar) {
        c cVar = new c(this.f8827f, dVar);
        cVar.f8826e = obj;
        return cVar;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((c) create((b) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [D2.e, w2.i] */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f8825d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            b bVar = (b) this.f8826e;
            this.f8825d = 1;
            obj = this.f8827f.invoke(bVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        b bVar2 = (b) obj;
        l.c("null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences", bVar2);
        bVar2.f8824b.f8594a.set(true);
        return bVar2;
    }
}
