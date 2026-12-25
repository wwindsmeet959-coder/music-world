package p065r;

import D2.e;
import D2.f;
import Q2.InterfaceC0178w;
import p005b0.c;
import p054o0.s;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class I0 extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f10249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ W f10250f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s f10251g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I0(f fVar, W w3, s sVar, d dVar) {
        super(2, dVar);
        this.f10249e = fVar;
        this.f10250f = w3;
        this.f10251g = sVar;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new I0(this.f10249e, this.f10250f, this.f10251g, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((I0) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f10248d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            c cVar = new c(this.f10251g.f9490c);
            this.f10248d = 1;
            if (this.f10249e.b(this.f10250f, cVar, this) == aVar) {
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
