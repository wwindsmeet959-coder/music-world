package androidx.room;

import Q2.C0164h;
import Q2.InterfaceC0178w;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class g extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Callable f7004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0164h f7005e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Callable callable, C0164h c0164h, p079u2.d dVar) {
        super(2, dVar);
        this.f7004d = callable;
        this.f7005e = c0164h;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new g(this.f7004d, this.f7005e, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        g gVar = (g) create((InterfaceC0178w) obj, (p079u2.d) obj2);
        p064q2.y yVar = p064q2.y.f10150a;
        gVar.invokeSuspend(yVar);
        return yVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        C0164h c0164h = this.f7005e;
        p064q2.a.e(obj);
        try {
            c0164h.resumeWith(this.f7004d.call());
        } catch (Throwable th) {
            c0164h.resumeWith(p064q2.a.b(th));
        }
        return p064q2.y.f10150a;
    }
}
