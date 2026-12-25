package androidx.lifecycle;

import Q2.C0164h;
import Q2.InterfaceC0178w;

/* JADX INFO: loaded from: classes.dex */
public final class E extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public E2.w f6183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public E2.w f6184e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6185f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ N f6186g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ EnumC0421o f6187h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0178w f6188i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p063q1.b f6189j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(N n4, EnumC0421o enumC0421o, InterfaceC0178w interfaceC0178w, p063q1.b bVar, p079u2.d dVar) {
        super(2, dVar);
        this.f6186g = n4;
        this.f6187h = enumC0421o;
        this.f6188i = interfaceC0178w;
        this.f6189j = bVar;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new E(this.f6186g, this.f6187h, this.f6188i, this.f6189j, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((E) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0093 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x0094  */
    /* JADX WARN: Code duplicated, block: B:33:0x009c  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bd  */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        E2.w wVar;
        E2.w wVar2;
        EnumC0420n enumC0420n;
        EnumC0420n enumC0420n2;
        Q2.X x3;
        r rVar;
        Q2.X x4;
        r rVar2;
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f6185f;
        p064q2.y yVar = p064q2.y.f10150a;
        N n4 = this.f6186g;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wVar2 = this.f6184e;
            wVar = this.f6183d;
            try {
                p064q2.a.e(obj);
                x4 = (Q2.X) wVar.f881d;
                if (x4 != null) {
                    x4.b(null);
                }
                rVar2 = (r) wVar2.f881d;
                if (rVar2 != null) {
                    n4.i(rVar2);
                }
                return yVar;
            } catch (Throwable th) {
                th = th;
                x3 = (Q2.X) wVar.f881d;
                if (x3 != null) {
                    x3.b(null);
                }
                rVar = (r) wVar2.f881d;
                if (rVar != null) {
                    n4.i(rVar);
                }
                throw th;
            }
        }
        p064q2.a.e(obj);
        if (n4.f() == EnumC0421o.f6247d) {
            return yVar;
        }
        E2.w wVar3 = new E2.w();
        E2.w wVar4 = new E2.w();
        try {
            EnumC0421o enumC0421o = this.f6187h;
            InterfaceC0178w interfaceC0178w = this.f6188i;
            p063q1.b bVar = this.f6189j;
            this.f6183d = wVar3;
            this.f6184e = wVar4;
            this.f6185f = 1;
            C0164h c0164h = new C0164h(1, p013d1.S.m(this));
            c0164h.r();
            EnumC0420n.Companion.getClass();
            E2.l.e("state", enumC0421o);
            int iOrdinal = enumC0421o.ordinal();
            if (iOrdinal == 2) {
                enumC0420n = EnumC0420n.ON_CREATE;
            } else {
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        enumC0420n2 = null;
                    } else {
                        enumC0420n = EnumC0420n.ON_RESUME;
                    }
                    D d4 = new D(enumC0420n2, wVar3, interfaceC0178w, C0418l.a(enumC0421o), c0164h, Y2.d.a(), bVar);
                    wVar4.f881d = d4;
                    n4.a(d4);
                    if (c0164h.q() == aVar) {
                        return aVar;
                    }
                    wVar = wVar3;
                    wVar2 = wVar4;
                    x4 = (Q2.X) wVar.f881d;
                    if (x4 != null) {
                        x4.b(null);
                    }
                    rVar2 = (r) wVar2.f881d;
                    if (rVar2 != null) {
                        n4.i(rVar2);
                    }
                    return yVar;
                }
                enumC0420n = EnumC0420n.ON_START;
            }
            enumC0420n2 = enumC0420n;
            D d5 = new D(enumC0420n2, wVar3, interfaceC0178w, C0418l.a(enumC0421o), c0164h, Y2.d.a(), bVar);
            wVar4.f881d = d5;
            n4.a(d5);
            if (c0164h.q() == aVar) {
                return aVar;
            }
            wVar = wVar3;
            wVar2 = wVar4;
            x4 = (Q2.X) wVar.f881d;
            if (x4 != null) {
                x4.b(null);
            }
            rVar2 = (r) wVar2.f881d;
            if (rVar2 != null) {
                n4.i(rVar2);
            }
            return yVar;
        } catch (Throwable th2) {
            th = th2;
            wVar = wVar3;
            wVar2 = wVar4;
            x3 = (Q2.X) wVar.f881d;
            if (x3 != null) {
                x3.b(null);
            }
            rVar = (r) wVar2.f881d;
            if (rVar != null) {
                n4.i(rVar);
            }
            throw th;
        }
    }
}
