package p065r;

import D2.e;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: renamed from: r.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0726n extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f10445e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0732q f10446f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e f10447g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0726n(C0732q c0732q, e eVar, d dVar) {
        super(2, dVar);
        this.f10446f = c0732q;
        this.f10447g = eVar;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        C0726n c0726n = new C0726n(this.f10446f, this.f10447g, dVar);
        c0726n.f10445e = obj;
        return c0726n;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0726n) create((X) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f10444d;
        C0732q c0732q = this.f10446f;
        try {
            if (i4 == 0) {
                p064q2.a.e(obj);
                X x3 = (X) this.f10445e;
                c0732q.f10475d.setValue(Boolean.TRUE);
                e eVar = this.f10447g;
                this.f10444d = 1;
                if (eVar.invoke(x3, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p064q2.a.e(obj);
            }
            c0732q.f10475d.setValue(Boolean.FALSE);
            return y.f10150a;
        } catch (Throwable th) {
            c0732q.f10475d.setValue(Boolean.FALSE);
            throw th;
        }
    }
}
