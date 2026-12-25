package F1;

import Q2.InterfaceC0178w;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class g extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1017d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f1018e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ P1.i f1019f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(l lVar, P1.i iVar, p079u2.d dVar) {
        super(2, dVar);
        this.f1018e = lVar;
        this.f1019f = iVar;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new g(this.f1018e, this.f1019f, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((g) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f1017d;
        l lVar = this.f1018e;
        if (i4 == 0) {
            p064q2.a.e(obj);
            this.f1017d = 1;
            obj = l.a(lVar, this.f1019f, 0, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        if (((P1.j) obj) instanceof P1.e) {
            lVar.getClass();
        }
        return obj;
    }
}
