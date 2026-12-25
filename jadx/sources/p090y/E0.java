package p090y;

import C.J;
import D2.e;
import Q2.InterfaceC0178w;
import T2.E;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class E0 extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12297d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0916c0 f12298e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p068s.i f12299f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E0(C0916c0 c0916c0, p068s.i iVar, d dVar) {
        super(2, dVar);
        this.f12298e = c0916c0;
        this.f12299f = iVar;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new E0(this.f12298e, this.f12299f, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((E0) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f12117d;
        int i4 = this.f12297d;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
            return y.f10150a;
        }
        p064q2.a.e(obj);
        this.f12297d = 1;
        C0916c0 c0916c0 = this.f12298e;
        c0916c0.getClass();
        p041l.y yVar = new p041l.y();
        E e4 = this.f12299f.f10589a;
        J j4 = new J(yVar, c0916c0, 5);
        e4.getClass();
        E.k(e4, j4, this);
        return aVar;
    }
}
