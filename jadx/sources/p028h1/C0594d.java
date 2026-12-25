package p028h1;

import D2.e;
import java.util.List;
import p018f.b;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: renamed from: h1.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0594d extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8091d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f8092e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f8093f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0594d(List list, d dVar) {
        super(2, dVar);
        this.f8093f = list;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        C0594d c0594d = new C0594d(this.f8093f, dVar);
        c0594d.f8092e = obj;
        return c0594d;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0594d) create((C0601k) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f8091d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            C0601k c0601k = (C0601k) this.f8092e;
            this.f8091d = 1;
            if (b.b(this.f8093f, c0601k, this) == aVar) {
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
