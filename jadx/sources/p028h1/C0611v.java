package p028h1;

import D2.e;
import p064q2.a;
import p064q2.y;
import p079u2.d;
import w2.i;

/* JADX INFO: renamed from: h1.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0611v extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f8155d;

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        C0611v c0611v = new C0611v(2, dVar);
        c0611v.f8155d = obj;
        return c0611v;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0611v) create((a0) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a.e(obj);
        return Boolean.valueOf(!(((a0) this.f8155d) instanceof Q));
    }
}
