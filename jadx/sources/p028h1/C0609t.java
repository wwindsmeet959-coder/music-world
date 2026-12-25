package p028h1;

import D2.c;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: renamed from: h1.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0609t extends i implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ F f8148e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0609t(F f4, d dVar) {
        super(1, dVar);
        this.f8148e = f4;
    }

    @Override // w2.a
    public final d create(d dVar) {
        return new C0609t(this.f8148e, dVar);
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        return ((C0609t) create((d) obj)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f8147d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            this.f8147d = 1;
            obj = this.f8148e.invoke(this);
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
