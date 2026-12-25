package p057p;

import D2.e;
import Q2.InterfaceC0178w;
import p064q2.y;
import p068s.f;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: renamed from: p.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0670a extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9821d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p068s.i f9822e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f9823f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0670a(p068s.i iVar, f fVar, d dVar) {
        super(2, dVar);
        this.f9822e = iVar;
        this.f9823f = fVar;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new C0670a(this.f9822e, this.f9823f, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0670a) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f9821d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            this.f9821d = 1;
            if (this.f9822e.a(this.f9823f, this) == aVar) {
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
