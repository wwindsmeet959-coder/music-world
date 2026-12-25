package p065r;

import D2.e;
import p005b0.c;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: renamed from: r.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0725m0 extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10441d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ long f10442e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0727n0 f10443f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0725m0(C0727n0 c0727n0, d dVar) {
        super(2, dVar);
        this.f10443f = c0727n0;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        C0725m0 c0725m0 = new C0725m0(this.f10443f, dVar);
        c0725m0.f10442e = ((c) obj).f7060a;
        return c0725m0;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        long j4 = ((c) obj).f7060a;
        C0725m0 c0725m0 = new C0725m0(this.f10443f, (d) obj2);
        c0725m0.f10442e = j4;
        return c0725m0.invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f10441d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            long j4 = this.f10442e;
            C0744w0 c0744w0 = this.f10443f.f10451F;
            this.f10441d = 1;
            obj = androidx.compose.foundation.gestures.a.a(c0744w0, j4, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        return obj;
    }
}
