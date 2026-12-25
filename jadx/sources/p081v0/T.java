package p081v0;

import D2.e;
import Q2.InterfaceC0178w;
import android.view.Choreographer;
import p064q2.a;
import p064q2.y;
import p079u2.d;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class T extends i implements e {
    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new T(2, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((T) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a.e(obj);
        return Choreographer.getInstance();
    }
}
