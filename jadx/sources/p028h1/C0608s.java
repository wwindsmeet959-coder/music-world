package p028h1;

import A.A;
import A.C0006c;
import D2.e;
import Q2.AbstractC0180y;
import Q2.B;
import Q2.EnumC0179x;
import S2.r;
import T2.C0197k;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: renamed from: h1.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0608s extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8144d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f8145e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ P f8146f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0608s(P p4, d dVar) {
        super(2, dVar);
        this.f8146f = p4;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        C0608s c0608s = new C0608s(this.f8146f, dVar);
        c0608s.f8145e = obj;
        return c0608s;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0608s) create((r) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f8144d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            r rVar = (r) this.f8145e;
            EnumC0179x enumC0179x = EnumC0179x.f2997e;
            P p4 = this.f8146f;
            B bQ = AbstractC0180y.q(rVar, null, enumC0179x, new r(p4, null), 1);
            C0197k c0197k = new C0197k(new A(new C0605o(bQ, null), p4.f8051e, 10), new C0606p(bQ, null));
            C0006c c0006c = new C0006c(2, rVar);
            this.f8144d = 1;
            if (c0197k.collect(c0006c, this) == aVar) {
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
