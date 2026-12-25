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
public final class B0 extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10194d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f10195e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ W f10196f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s f10197g;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: D2.f */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public B0(f fVar, W w3, s sVar, d dVar) {
        super(2, dVar);
        this.f10195e = (i) fVar;
        this.f10196f = w3;
        this.f10197g = sVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [D2.f, w2.i] */
    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new B0(this.f10195e, this.f10196f, this.f10197g, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((B0) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [D2.f, w2.i] */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f10194d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            c cVar = new c(this.f10197g.f9490c);
            this.f10194d = 1;
            if (this.f10195e.b(this.f10196f, cVar, this) == aVar) {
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
