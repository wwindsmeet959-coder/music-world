package p028h1;

import D2.c;
import p064q2.a;
import p064q2.y;
import p079u2.d;
import w2.i;

/* JADX INFO: renamed from: h1.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0596f extends i implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8101d;

    @Override // w2.a
    public final d create(d dVar) {
        return new C0596f(1, dVar);
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        C0596f c0596f = (C0596f) create((d) obj);
        y yVar = y.f10150a;
        c0596f.invokeSuspend(yVar);
        return yVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        int i4 = this.f8101d;
        if (i4 == 0) {
            a.e(obj);
            this.f8101d = 1;
            throw null;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        a.e(obj);
        return y.f10150a;
    }
}
