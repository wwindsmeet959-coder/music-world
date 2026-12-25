package p028h1;

import D2.e;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class M extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8033d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f8034e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ P f8035f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(P p4, d dVar) {
        super(2, dVar);
        this.f8035f = p4;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        M m4 = new M(this.f8035f, dVar);
        m4.f8034e = obj;
        return m4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((M) create((S) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f8033d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            S s3 = (S) this.f8034e;
            this.f8033d = 1;
            if (P.c(this.f8035f, s3, this) == aVar) {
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
