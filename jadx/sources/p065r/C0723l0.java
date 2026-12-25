package p065r;

import D2.e;
import Q2.InterfaceC0178w;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: renamed from: r.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0723l0 extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10435d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0727n0 f10436e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f10437f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f10438g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0723l0(C0727n0 c0727n0, float f4, float f5, d dVar) {
        super(2, dVar);
        this.f10436e = c0727n0;
        this.f10437f = f4;
        this.f10438g = f5;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new C0723l0(this.f10436e, this.f10437f, this.f10438g, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0723l0) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f10435d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            C0744w0 c0744w0 = this.f10436e.f10451F;
            long jP = p000a.a.P(this.f10437f, this.f10438g);
            this.f10435d = 1;
            if (androidx.compose.foundation.gestures.a.a(c0744w0, jP, this) == aVar) {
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
