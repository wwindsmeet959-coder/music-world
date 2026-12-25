package C;

import F.C0057a;
import F.C0064h;
import Q2.AbstractC0180y;
import Q2.InterfaceC0178w;
import T2.C0201o;
import T2.InterfaceC0193g;
import U2.C0206a;
import p009c0.C0518u;
import p028h1.C0611v;
import p053o.C0643d;
import p077u0.AbstractC0807f;
import p090y.C0916c0;

/* JADX INFO: loaded from: classes.dex */
public final class J implements InterfaceC0193g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f380d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f381e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f382f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ J(Object obj, Object obj2, int i4) {
        this.f380d = i4;
        this.f382f = obj;
        this.f381e = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0099  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:88:0x0159  */
    /* JADX WARN: Code duplicated, block: B:90:0x015c  */
    /* JADX WARN: Type inference failed for: r14v32, types: [D2.e, w2.i] */
    @Override // T2.InterfaceC0193g
    public final Object emit(Object obj, p079u2.d dVar) {
        C0201o c0201o;
        Object obj2;
        Object obj3;
        J j4;
        T2.r rVar;
        J j5;
        switch (this.f380d) {
            case 0:
                long j6 = ((p005b0.c) obj).f7060a;
                C0643d c0643d = (C0643d) this.f382f;
                boolean zT0 = p000a.a.t0(((p005b0.c) c0643d.d()).f7060a);
                p064q2.y yVar = p064q2.y.f10150a;
                if (zT0 && p000a.a.t0(j6) && p005b0.c.e(((p005b0.c) c0643d.d()).f7060a) != p005b0.c.e(j6)) {
                    AbstractC0180y.q((InterfaceC0178w) this.f381e, null, null, new I(c0643d, j6, null), 3);
                    return yVar;
                }
                Object objE = c0643d.e(new p005b0.c(j6), dVar);
                return objE == p083v2.a.f12117d ? objE : yVar;
            case 1:
                p068s.h hVar = (p068s.h) obj;
                boolean z3 = hVar instanceof p068s.k;
                C0057a c0057a = (C0057a) this.f382f;
                if (z3) {
                    p068s.k kVar = (p068s.k) hVar;
                    F.r rVarA = c0057a.f913k;
                    if (rVarA == null) {
                        rVarA = F.C.a(c0057a.f912j);
                        c0057a.f913k = rVarA;
                        E2.l.b(rVarA);
                    }
                    F.u uVarA = rVarA.a(c0057a);
                    uVarA.b(kVar, c0057a.f908f, c0057a.f916n, c0057a.f917o, ((C0518u) c0057a.f910h.getValue()).f7301a, ((C0064h) c0057a.f911i.getValue()).f937d, c0057a.f918p);
                    c0057a.f914l.setValue(uVarA);
                } else if (hVar instanceof p068s.l) {
                    p068s.k kVar2 = ((p068s.l) hVar).f10592a;
                    F.u uVar = (F.u) c0057a.f914l.getValue();
                    if (uVar != null) {
                        uVar.d();
                    }
                } else if (hVar instanceof p068s.j) {
                    p068s.k kVar3 = ((p068s.j) hVar).f10590a;
                    F.u uVar2 = (F.u) c0057a.f914l.getValue();
                    if (uVar2 != null) {
                        uVar2.d();
                    }
                } else {
                    c0057a.f907e.c(hVar, (InterfaceC0178w) this.f381e);
                }
                return p064q2.y.f10150a;
            case 2:
                p068s.h hVar2 = (p068s.h) obj;
                boolean z4 = hVar2 instanceof p068s.m;
                F.y yVar2 = (F.y) this.f382f;
                if (!z4) {
                    F.F f4 = yVar2.f991v;
                    if (f4 == null) {
                        f4 = new F.F(yVar2.f990u, yVar2.f987r);
                        AbstractC0807f.n(yVar2);
                        yVar2.f991v = f4;
                    }
                    f4.c(hVar2, (InterfaceC0178w) this.f381e);
                } else if (yVar2.f994y) {
                    yVar2.K0((p068s.m) hVar2);
                } else {
                    yVar2.f995z.a(hVar2);
                }
                return p064q2.y.f10150a;
            case 3:
                if (dVar instanceof C0201o) {
                    c0201o = (C0201o) dVar;
                    int i4 = c0201o.f3501f;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        c0201o.f3501f = i4 - Integer.MIN_VALUE;
                    } else {
                        c0201o = new C0201o(this, dVar);
                    }
                } else {
                    c0201o = new C0201o(this, dVar);
                }
                Object obj4 = c0201o.f3500e;
                p083v2.a aVar = p083v2.a.f12117d;
                int i5 = c0201o.f3501f;
                boolean z5 = true;
                if (i5 != 0) {
                    if (i5 == 1) {
                        Object obj5 = c0201o.f3503h;
                        J j7 = c0201o.f3499d;
                        p064q2.a.e(obj4);
                        obj3 = obj5;
                        j4 = j7;
                        obj2 = obj4;
                    } else {
                        if (i5 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j4 = c0201o.f3499d;
                        p064q2.a.e(obj4);
                    }
                    if (z5) {
                        return p064q2.y.f10150a;
                    }
                    throw new C0206a(j4);
                }
                p064q2.a.e(obj4);
                c0201o.f3499d = this;
                c0201o.f3503h = obj;
                c0201o.f3501f = 1;
                Object objInvoke = ((C0611v) this.f382f).invoke(obj, c0201o);
                if (objInvoke == aVar) {
                    return aVar;
                }
                obj2 = objInvoke;
                obj3 = obj;
                j4 = this;
                if (((Boolean) obj2).booleanValue()) {
                    InterfaceC0193g interfaceC0193g = (InterfaceC0193g) j4.f381e;
                    c0201o.f3499d = j4;
                    c0201o.f3503h = null;
                    c0201o.f3501f = 2;
                    if (interfaceC0193g.emit(obj3, c0201o) == aVar) {
                        return aVar;
                    }
                } else {
                    z5 = false;
                }
                if (z5) {
                    return p064q2.y.f10150a;
                }
                throw new C0206a(j4);
            case 4:
                if (dVar instanceof T2.r) {
                    rVar = (T2.r) dVar;
                    int i6 = rVar.f3511f;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        rVar.f3511f = i6 - Integer.MIN_VALUE;
                    } else {
                        rVar = new T2.r(this, dVar);
                    }
                } else {
                    rVar = new T2.r(this, dVar);
                }
                Object objInvoke2 = rVar.f3510e;
                p083v2.a aVar2 = p083v2.a.f12117d;
                int i7 = rVar.f3511f;
                if (i7 == 0) {
                    p064q2.a.e(objInvoke2);
                    rVar.f3509d = this;
                    rVar.f3513h = obj;
                    rVar.f3511f = 1;
                    objInvoke2 = ((w2.i) this.f382f).invoke(obj, rVar);
                    if (objInvoke2 == aVar2) {
                        return aVar2;
                    }
                    j5 = this;
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = rVar.f3513h;
                    j5 = rVar.f3509d;
                    p064q2.a.e(objInvoke2);
                }
                if (!((Boolean) objInvoke2).booleanValue()) {
                    return p064q2.y.f10150a;
                }
                ((E2.w) j5.f381e).f881d = obj;
                throw new C0206a(j5);
            default:
                p068s.h hVar3 = (p068s.h) obj;
                boolean z6 = hVar3 instanceof p068s.f ? true : hVar3 instanceof p068s.d ? true : hVar3 instanceof p068s.k;
                p041l.y yVar3 = (p041l.y) this.f382f;
                if (z6) {
                    yVar3.a(hVar3);
                } else if (hVar3 instanceof p068s.g) {
                    yVar3.c(((p068s.g) hVar3).f10588a);
                } else if (hVar3 instanceof p068s.e) {
                    yVar3.c(((p068s.e) hVar3).f10587a);
                } else if (hVar3 instanceof p068s.l) {
                    yVar3.c(((p068s.l) hVar3).f10592a);
                } else if (hVar3 instanceof p068s.j) {
                    yVar3.c(((p068s.j) hVar3).f10590a);
                }
                Object[] objArr = yVar3.f8812a;
                int i8 = yVar3.f8813b;
                int i9 = 0;
                int i10 = 0;
                while (true) {
                    C0916c0 c0916c0 = (C0916c0) this.f381e;
                    if (i9 >= i8) {
                        c0916c0.f12422a.i(i10);
                        return p064q2.y.f10150a;
                    }
                    p068s.h hVar4 = (p068s.h) objArr[i9];
                    if (hVar4 instanceof p068s.f) {
                        c0916c0.getClass();
                        i10 |= 2;
                    } else if (hVar4 instanceof p068s.d) {
                        c0916c0.getClass();
                        i10 |= 1;
                    } else if (hVar4 instanceof p068s.k) {
                        c0916c0.getClass();
                        i10 |= 4;
                    }
                    i9++;
                }
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: D2.e */
    /* JADX WARN: Multi-variable type inference failed */
    public J(D2.e eVar, E2.w wVar) {
        this.f380d = 4;
        this.f382f = (w2.i) eVar;
        this.f381e = wVar;
    }
}
