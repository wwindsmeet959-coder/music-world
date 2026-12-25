package p083v2;

import D2.e;
import E2.A;
import E2.l;
import p064q2.a;
import p079u2.d;
import p079u2.i;

/* JADX INFO: loaded from: classes.dex */
public final class c extends w2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12124d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f12125e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f12126f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, i iVar, e eVar, d dVar2) {
        super(dVar, iVar);
        this.f12125e = eVar;
        this.f12126f = dVar2;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        int i4 = this.f12124d;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f12124d = 2;
            a.e(obj);
            return obj;
        }
        this.f12124d = 1;
        a.e(obj);
        e eVar = this.f12125e;
        l.c("null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>", eVar);
        A.d(2, eVar);
        return eVar.invoke(this.f12126f, this);
    }
}
