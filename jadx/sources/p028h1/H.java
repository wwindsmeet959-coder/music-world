package p028h1;

import D2.e;
import Q2.InterfaceC0178w;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class H extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8018d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f8019e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0593c f8020f;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: D2.e */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public H(e eVar, C0593c c0593c, d dVar) {
        super(2, dVar);
        this.f8019e = (i) eVar;
        this.f8020f = c0593c;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [D2.e, w2.i] */
    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new H(this.f8019e, this.f8020f, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((H) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [D2.e, w2.i] */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f8018d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            Object obj2 = this.f8020f.f8088b;
            this.f8018d = 1;
            obj = this.f8019e.invoke(obj2, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        return obj;
    }
}
