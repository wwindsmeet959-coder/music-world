package p028h1;

import D2.e;
import p064q2.a;
import p064q2.y;
import p079u2.d;
import w2.i;

/* JADX INFO: renamed from: h1.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0612w extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f8156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f8157e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0612w(a0 a0Var, d dVar) {
        super(2, dVar);
        this.f8157e = a0Var;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        C0612w c0612w = new C0612w(this.f8157e, dVar);
        c0612w.f8156d = obj;
        return c0612w;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0612w) create((a0) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a.e(obj);
        a0 a0Var = (a0) this.f8156d;
        return Boolean.valueOf((a0Var instanceof C0593c) && a0Var.f8085a <= this.f8157e.f8085a);
    }
}
