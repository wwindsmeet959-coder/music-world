package p080v;

import A.A;
import D2.e;
import Q2.InterfaceC0178w;
import p057p.j0;
import p064q2.y;
import p076u.t;
import p076u.w;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class I extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ J f11550e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f11551f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(J j4, int i4, d dVar) {
        super(2, dVar);
        this.f11550e = j4;
        this.f11551f = i4;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new I(this.f11550e, this.f11551f, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((I) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f11549d;
        y yVar = y.f10150a;
        if (i4 == 0) {
            p064q2.a.e(obj);
            p076u.d dVar = this.f11550e.f11553r;
            this.f11549d = 1;
            w wVar = dVar.f10973a;
            A a3 = w.f11087x;
            wVar.getClass();
            Object objB = wVar.b(j0.f9892d, new t(wVar, this.f11551f, 0, null), this);
            if (objB != aVar) {
                objB = yVar;
            }
            if (objB != aVar) {
                objB = yVar;
            }
            if (objB == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        return yVar;
    }
}
