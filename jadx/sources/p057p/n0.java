package p057p;

import A.J;
import P0.b;
import P0.k;
import V.n;
import V.q;
import p005b0.c;
import p005b0.d;
import p005b0.f;
import p009c0.H;
import p009c0.P;
import p064q2.y;
import p065r.C0740u0;
import p065r.C0744w0;
import p077u0.F;
import p083v2.a;

/* JADX INFO: loaded from: classes.dex */
public final class n0 implements InterfaceC0671a0, q0, P {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final n0 f9928e = new n0(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final n0 f9929f = new n0(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f9930d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [p.O.<clinit>():void, p.P.<clinit>():void, p.j.<clinit>():void, p.n0.<clinit>():void, p.y.<clinit>():void] */
    public /* synthetic */ n0(int i4) {
        this.f9930d = i4;
    }

    @Override // p057p.q0
    public boolean a() {
        return false;
    }

    @Override // p057p.InterfaceC0671a0
    public void b(F f4) {
        f4.c();
    }

    @Override // p009c0.P
    public H c(long j4, k kVar, b bVar) {
        switch (this.f9930d) {
            case 3:
                float fS = bVar.S(AbstractC0698y.f9980a);
                return new p009c0.F(new d(0.0f, -fS, f.e(j4), f.b(j4) + fS));
            default:
                float fS2 = bVar.S(AbstractC0698y.f9980a);
                return new p009c0.F(new d(-fS2, 0.0f, f.e(j4) + fS2, f.b(j4)));
        }
    }

    @Override // p057p.q0
    public q d() {
        return n.f3688a;
    }

    @Override // p057p.q0
    public long e(long j4, int i4, J j5) {
        j5.getClass();
        C0744w0 c0744w0 = (C0744w0) j5.f46f;
        return new c(C0744w0.a(c0744w0, c0744w0.f10516h, j4, c0744w0.f10515g)).f7060a;
    }

    @Override // p057p.q0
    public Object f(long j4, C0740u0 c0740u0, p079u2.d dVar) {
        C0740u0 c0740u1 = new C0740u0(c0740u0.f10500g, dVar);
        c0740u1.f10499f = j4;
        y yVar = y.f10150a;
        Object objInvokeSuspend = c0740u1.invokeSuspend(yVar);
        return objInvokeSuspend == a.f12117d ? objInvokeSuspend : yVar;
    }
}
