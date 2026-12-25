package p065r;

import D2.e;
import Q2.AbstractC0180y;
import Q2.InterfaceC0178w;
import Q2.X;
import java.util.concurrent.CancellationException;
import p057p.j0;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: renamed from: r.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0718j extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10409d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f10410e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0720k f10411f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Y0 f10412g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0706d f10413h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0718j(C0720k c0720k, Y0 y3, InterfaceC0706d interfaceC0706d, d dVar) {
        super(2, dVar);
        this.f10411f = c0720k;
        this.f10412g = y3;
        this.f10413h = interfaceC0706d;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        C0718j c0718j = new C0718j(this.f10411f, this.f10412g, this.f10413h, dVar);
        c0718j.f10410e = obj;
        return c0718j;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0718j) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f10409d;
        C0720k c0720k = this.f10411f;
        try {
            try {
                if (i4 == 0) {
                    p064q2.a.e(obj);
                    X xJ = AbstractC0180y.j(((InterfaceC0178w) this.f10410e).n());
                    c0720k.f10425z = true;
                    C0744w0 c0744w0 = c0720k.f10417r;
                    j0 j0Var = j0.f9892d;
                    C0716i c0716i = new C0716i(this.f10412g, c0720k, this.f10413h, xJ, null);
                    this.f10409d = 1;
                    if (c0744w0.e(j0Var, c0716i, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p064q2.a.e(obj);
                }
                c0720k.f10420u.e();
                c0720k.f10425z = false;
                c0720k.f10420u.b(null);
                c0720k.f10423x = false;
                return y.f10150a;
            } catch (CancellationException e4) {
                throw e4;
            }
        } catch (Throwable th) {
            c0720k.f10425z = false;
            c0720k.f10420u.b(null);
            c0720k.f10423x = false;
            throw th;
        }
    }
}
