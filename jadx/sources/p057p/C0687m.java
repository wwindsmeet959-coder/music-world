package p057p;

import D2.e;
import p018f.b;
import p054o0.C;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: renamed from: p.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0687m extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9915d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f9916e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0688n f9917f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0687m(C0688n c0688n, d dVar) {
        super(2, dVar);
        this.f9917f = c0688n;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        C0687m c0687m = new C0687m(this.f9917f, dVar);
        c0687m.f9916e = obj;
        return c0687m;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0687m) create((C) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f9915d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            C c4 = (C) this.f9916e;
            C0686l c0686l = new C0686l(this.f9917f, null);
            this.f9915d = 1;
            if (b.d(c4, c0686l, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        return y.f10150a;
    }
}
