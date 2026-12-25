package p057p;

import D2.e;
import p054o0.C;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: renamed from: p.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0683i extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9872d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f9873e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AbstractC0684j f9874f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0683i(AbstractC0684j abstractC0684j, d dVar) {
        super(2, dVar);
        this.f9874f = abstractC0684j;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        C0683i c0683i = new C0683i(this.f9874f, dVar);
        c0683i.f9873e = obj;
        return c0683i;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0683i) create((C) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f9872d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            C c4 = (C) this.f9873e;
            this.f9872d = 1;
            if (this.f9874f.M0(c4, this) == aVar) {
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
