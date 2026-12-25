package androidx.room;

import Q2.InterfaceC0178w;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class f extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Callable f7003d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Callable callable, p079u2.d dVar) {
        super(2, dVar);
        this.f7003d = callable;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new f(this.f7003d, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((f) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p064q2.a.e(obj);
        return this.f7003d.call();
    }
}
