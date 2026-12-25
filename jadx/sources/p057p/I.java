package p057p;

import D2.e;
import Q2.G;
import Q2.InterfaceC0178w;
import p064q2.y;
import p068s.h;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class I extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p068s.i f9775e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f9776f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ G f9777g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(p068s.i iVar, h hVar, G g4, d dVar) {
        super(2, dVar);
        this.f9775e = iVar;
        this.f9776f = hVar;
        this.f9777g = g4;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new I(this.f9775e, this.f9776f, this.f9777g, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((I) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f9774d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            this.f9774d = 1;
            if (this.f9775e.a(this.f9776f, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        G g4 = this.f9777g;
        if (g4 != null) {
            g4.a();
        }
        return y.f10150a;
    }
}
