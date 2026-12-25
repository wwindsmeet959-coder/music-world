package p094z;

import D2.e;
import p054o0.C;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class b extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12709d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f12710e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f12711f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, d dVar) {
        super(2, dVar);
        this.f12711f = cVar;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        b bVar = new b(this.f12711f, dVar);
        bVar.f12710e = obj;
        return bVar;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((b) create((C) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f12709d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            C c4 = (C) this.f12710e;
            a aVar2 = new a(this.f12711f, null);
            this.f12709d = 1;
            if (p018f.b.d(c4, aVar2, this) == aVar) {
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
