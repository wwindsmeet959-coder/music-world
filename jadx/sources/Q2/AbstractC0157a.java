package Q2;

/* JADX INFO: renamed from: Q2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0157a extends f0 implements p079u2.d, InterfaceC0178w {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p079u2.i f2940f;

    public AbstractC0157a(p079u2.i iVar, boolean z3) {
        super(z3);
        N((X) iVar.f(C0175t.f2992e));
        this.f2940f = iVar.z(this);
    }

    @Override // Q2.f0
    public final void M(B1.c cVar) {
        AbstractC0180y.l(cVar, this.f2940f);
    }

    @Override // Q2.f0
    public final void U(Object obj) {
        if (!(obj instanceof C0172p)) {
            d0(obj);
        } else {
            C0172p c0172p = (C0172p) obj;
            c0(c0172p.f2981a, C0172p.f2980b.get(c0172p) != 0);
        }
    }

    public void c0(Throwable th, boolean z3) {
    }

    public void d0(Object obj) {
    }

    public final void e0(EnumC0179x enumC0179x, AbstractC0157a abstractC0157a, D2.e eVar) {
        Object objInvoke;
        int iOrdinal = enumC0179x.ordinal();
        p064q2.y yVar = p064q2.y.f10150a;
        if (iOrdinal == 0) {
            try {
                V2.a.j(yVar, p013d1.S.m(p013d1.S.h(eVar, abstractC0157a, this)));
                return;
            } catch (Throwable th) {
                resumeWith(p064q2.a.b(th));
                throw th;
            }
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                E2.l.e("<this>", eVar);
                p013d1.S.m(p013d1.S.h(eVar, abstractC0157a, this)).resumeWith(yVar);
                return;
            }
            if (iOrdinal != 3) {
                throw new B1.c();
            }
            try {
                p079u2.i iVar = this.f2940f;
                Object objN = V2.a.n(iVar, null);
                try {
                    if (eVar instanceof w2.a) {
                        E2.A.d(2, eVar);
                        objInvoke = eVar.invoke(abstractC0157a, this);
                    } else {
                        objInvoke = p013d1.S.t(eVar, abstractC0157a, this);
                    }
                    V2.a.i(iVar, objN);
                    if (objInvoke != p083v2.a.f12117d) {
                        resumeWith(objInvoke);
                    }
                } catch (Throwable th2) {
                    V2.a.i(iVar, objN);
                    throw th2;
                }
            } catch (Throwable th3) {
                resumeWith(p064q2.a.b(th3));
            }
        }
    }

    @Override // p079u2.d
    public final p079u2.i getContext() {
        return this.f2940f;
    }

    @Override // Q2.InterfaceC0178w
    public final p079u2.i n() {
        return this.f2940f;
    }

    @Override // p079u2.d
    public final void resumeWith(Object obj) {
        Throwable thA = p064q2.l.a(obj);
        if (thA != null) {
            obj = new C0172p(thA, false);
        }
        Object objR = R(obj);
        if (objR == AbstractC0180y.f3005e) {
            return;
        }
        p(objR);
    }

    @Override // Q2.f0
    public final String w() {
        return getClass().getSimpleName().concat(" was cancelled");
    }
}
