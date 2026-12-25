package p054o0;

import D2.e;
import Q2.AbstractC0180y;
import Q2.C0164h;
import Q2.InterfaceC0178w;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class y extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f9522e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ A f9523f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(long j4, A a3, d dVar) {
        super(2, dVar);
        this.f9522e = j4;
        this.f9523f = a3;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new y(this.f9522e, this.f9523f, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((y) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        C0164h c0164h;
        a aVar = a.f12117d;
        int i4 = this.f9521d;
        long j4 = this.f9522e;
        if (i4 != 0) {
            if (i4 == 1) {
                p064q2.a.e(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p064q2.a.e(obj);
            }
            c0164h = this.f9523f.f9432f;
            if (c0164h != null) {
                c0164h.resumeWith(p064q2.a.b(new k(j4)));
            }
            return p064q2.y.f10150a;
        }
        p064q2.a.e(obj);
        this.f9521d = 1;
        if (AbstractC0180y.f(j4 - 1, this) == aVar) {
            return aVar;
        }
        this.f9521d = 2;
        if (AbstractC0180y.f(1L, this) == aVar) {
            return aVar;
        }
        c0164h = this.f9523f.f9432f;
        if (c0164h != null) {
            c0164h.resumeWith(p064q2.a.b(new k(j4)));
        }
        return p064q2.y.f10150a;
    }
}
