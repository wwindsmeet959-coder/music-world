package p057p;

import D2.e;
import Q2.InterfaceC0178w;
import p064q2.y;
import p068s.g;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: renamed from: p.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0672b extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p068s.i f9825e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f9826f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0672b(p068s.i iVar, g gVar, d dVar) {
        super(2, dVar);
        this.f9825e = iVar;
        this.f9826f = gVar;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new C0672b(this.f9825e, this.f9826f, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0672b) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f9824d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            this.f9824d = 1;
            if (this.f9825e.a(this.f9826f, this) == aVar) {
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
