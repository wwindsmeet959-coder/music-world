package p053o;

import D2.e;
import p064q2.a;
import p064q2.y;
import p079u2.d;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class F extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ float f9173d;

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        F f4 = new F(2, dVar);
        f4.f9173d = ((Number) obj).floatValue();
        return f4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((F) create(Float.valueOf(((Number) obj).floatValue()), (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a.e(obj);
        return Boolean.valueOf(this.f9173d > 0.0f);
    }
}
