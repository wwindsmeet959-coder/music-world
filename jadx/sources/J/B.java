package J;

import Q2.InterfaceC0178w;
import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
public final class B extends w2.i implements D2.e {
    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new B(2, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((B) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p064q2.a.e(obj);
        return Choreographer.getInstance();
    }
}
