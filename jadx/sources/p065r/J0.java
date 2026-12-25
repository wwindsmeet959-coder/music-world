package p065r;

import D2.e;
import p054o0.A;
import p054o0.j;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.h;

/* JADX INFO: loaded from: classes.dex */
public final class J0 extends h implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f10257f;

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        J0 j4 = new J0(2, dVar);
        j4.f10257f = obj;
        return j4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((J0) create((A) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f10256e;
        if (i4 == 0) {
            p064q2.a.e(obj);
            A a3 = (A) this.f10257f;
            this.f10256e = 1;
            obj = V0.e(a3, j.f9474e, this);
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
