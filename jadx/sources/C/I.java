package C;

import Q2.InterfaceC0178w;
import p053o.C0643d;

/* JADX INFO: loaded from: classes.dex */
public final class I extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0643d f378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f379f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(C0643d c0643d, long j4, p079u2.d dVar) {
        super(2, dVar);
        this.f378e = c0643d;
        this.f379f = j4;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new I(this.f378e, this.f379f, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((I) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f377d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            p005b0.c cVar = new p005b0.c(this.f379f);
            p053o.S s3 = L.f390d;
            this.f377d = 1;
            if (C0643d.c(this.f378e, cVar, s3, null, this, 12) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        return p064q2.y.f10150a;
    }
}
