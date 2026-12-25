package p065r;

import D2.e;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: renamed from: r.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0742v0 extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10501d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f10502e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0744w0 f10503f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i f10504g;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: D2.e */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0742v0(C0744w0 c0744w0, e eVar, d dVar) {
        super(2, dVar);
        this.f10503f = c0744w0;
        this.f10504g = (i) eVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [D2.e, w2.i] */
    @Override // w2.a
    public final d create(Object obj, d dVar) {
        C0742v0 c0742v0 = new C0742v0(this.f10503f, this.f10504g, dVar);
        c0742v0.f10502e = obj;
        return c0742v0;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0742v0) create((X) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [D2.e, w2.i] */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f10501d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            X x3 = (X) this.f10502e;
            C0744w0 c0744w0 = this.f10503f;
            c0744w0.f10516h = x3;
            this.f10501d = 1;
            if (this.f10504g.invoke(c0744w0.f10517i, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        return y.f10150a;
    }
}
