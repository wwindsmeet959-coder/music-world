package p028h1;

import B1.c;
import D2.e;
import Q2.InterfaceC0178w;
import T2.z;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class r extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ P f8143e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(P p4, d dVar) {
        super(2, dVar);
        this.f8143e = p4;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new r(this.f8143e, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((r) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
        return a.f12117d;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f12117d;
        int i4 = this.f8142d;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
            throw new c();
        }
        p064q2.a.e(obj);
        z zVar = this.f8143e.f8050d;
        C0607q c0607q = C0607q.f8141d;
        this.f8142d = 1;
        zVar.f3534d.collect(c0607q, this);
        return aVar;
    }
}
