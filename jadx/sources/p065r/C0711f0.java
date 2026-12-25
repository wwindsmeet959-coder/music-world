package p065r;

import A.w;
import D2.e;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: renamed from: r.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0711f0 extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f10388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ M f10389f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0744w0 f10390g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0711f0(M m4, C0744w0 c0744w0, d dVar) {
        super(2, dVar);
        this.f10389f = m4;
        this.f10390g = c0744w0;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        C0711f0 c0711f0 = new C0711f0(this.f10389f, this.f10390g, dVar);
        c0711f0.f10388e = obj;
        return c0711f0;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0711f0) create((C0738t0) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f10387d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            w wVar = new w((C0738t0) this.f10388e, this.f10390g, 27);
            this.f10387d = 1;
            if (this.f10389f.invoke(wVar, this) == aVar) {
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
