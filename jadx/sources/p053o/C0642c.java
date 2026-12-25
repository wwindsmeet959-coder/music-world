package p053o;

import D2.c;
import p064q2.a;
import p064q2.y;
import p079u2.d;
import w2.i;

/* JADX INFO: renamed from: o.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0642c extends i implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0643d f9292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f9293e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0642c(C0643d c0643d, Object obj, d dVar) {
        super(1, dVar);
        this.f9292d = c0643d;
        this.f9293e = obj;
    }

    @Override // w2.a
    public final d create(d dVar) {
        return new C0642c(this.f9292d, this.f9293e, dVar);
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        C0642c c0642c = (C0642c) create((d) obj);
        y yVar = y.f10150a;
        c0642c.invokeSuspend(yVar);
        return yVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a.e(obj);
        C0643d c0643d = this.f9292d;
        C0643d.b(c0643d);
        Object objA = C0643d.a(c0643d, this.f9293e);
        c0643d.f9298c.f9374e.setValue(objA);
        c0643d.f9300e.setValue(objA);
        return y.f10150a;
    }
}
