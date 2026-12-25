package p076u;

import D2.e;
import p064q2.a;
import p064q2.y;
import p065r.X;
import p079u2.d;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class t extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f11080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f11081e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f11082f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(w wVar, int i4, int i5, d dVar) {
        super(2, dVar);
        this.f11080d = wVar;
        this.f11081e = i4;
        this.f11082f = i5;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new t(this.f11080d, this.f11081e, this.f11082f, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        t tVar = (t) create((X) obj, (d) obj2);
        y yVar = y.f10150a;
        tVar.invokeSuspend(yVar);
        return yVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a.e(obj);
        this.f11080d.i(this.f11081e, this.f11082f);
        return y.f10150a;
    }
}
