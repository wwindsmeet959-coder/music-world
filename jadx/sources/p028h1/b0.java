package p028h1;

import D2.f;
import p035j1.c;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends i implements f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ c f8087e;

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        ((Boolean) obj2).getClass();
        b0 b0Var = new b0(3, (d) obj3);
        b0Var.f8087e = (c) obj;
        return b0Var.invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f12117d;
        int i4 = this.f8086d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            c cVar = this.f8087e;
            this.f8086d = 1;
            cVar.getClass();
            obj = c.a(cVar, this);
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
