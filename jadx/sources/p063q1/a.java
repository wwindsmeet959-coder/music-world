package p063q1;

import D2.e;
import J.C0126o0;
import J.R0;
import Q2.InterfaceC0178w;
import T2.A;
import p064q2.y;
import p079u2.d;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class a extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ A f10105e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0126o0 f10106f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(A a3, C0126o0 c0126o0, d dVar) {
        super(2, dVar);
        this.f10105e = a3;
        this.f10106f = c0126o0;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new a(this.f10105e, this.f10106f, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((a) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f10104d;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
            return y.f10150a;
        }
        p064q2.a.e(obj);
        R0 r0 = new R0(this.f10106f, 3);
        this.f10104d = 1;
        this.f10105e.collect(r0, this);
        return aVar;
    }
}
