package p057p;

import D2.e;
import Q2.InterfaceC0178w;
import p064q2.y;
import p068s.k;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: renamed from: p.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0678e extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractC0684j f9845e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f9846f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0678e(AbstractC0684j abstractC0684j, k kVar, d dVar) {
        super(2, dVar);
        this.f9845e = abstractC0684j;
        this.f9846f = kVar;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new C0678e(this.f9845e, this.f9846f, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0678e) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f9844d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            p068s.i iVar = this.f9845e.f9884s;
            if (iVar != null) {
                this.f9844d = 1;
                if (iVar.a(this.f9846f, this) == aVar) {
                    return aVar;
                }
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
