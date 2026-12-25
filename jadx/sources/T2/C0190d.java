package T2;

import J.C0126o0;
import J.InterfaceC0102c0;
import p053o.h0;

/* JADX INFO: renamed from: T2.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0190d implements InterfaceC0193g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f3464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f3465f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f3466g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: D2.e */
    /* JADX WARN: Multi-variable type inference failed */
    public C0190d(E2.s sVar, InterfaceC0193g interfaceC0193g, D2.e eVar) {
        this.f3463d = 1;
        this.f3465f = sVar;
        this.f3464e = interfaceC0193g;
        this.f3466g = (w2.i) eVar;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0068  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v14, types: [D2.e, w2.i] */
    @Override // T2.InterfaceC0193g
    public final Object emit(Object obj, p079u2.d dVar) {
        C0189c c0189c;
        C0199m c0199m;
        C0190d c0190d;
        boolean zBooleanValue;
        switch (this.f3463d) {
            case 0:
                if (dVar instanceof C0189c) {
                    c0189c = (C0189c) dVar;
                    int i4 = c0189c.f3462f;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        c0189c.f3462f = i4 - Integer.MIN_VALUE;
                    } else {
                        c0189c = new C0189c(this, dVar);
                    }
                } else {
                    c0189c = new C0189c(this, dVar);
                }
                Object obj2 = c0189c.f3460d;
                p083v2.a aVar = p083v2.a.f12117d;
                int i5 = c0189c.f3462f;
                p064q2.y yVar = p064q2.y.f10150a;
                if (i5 == 0) {
                    p064q2.a.e(obj2);
                    ((C0191e) this.f3465f).getClass();
                    E2.w wVar = (E2.w) this.f3466g;
                    Object obj3 = wVar.f881d;
                    if (obj3 == U2.c.f3607b || !E2.l.a(obj3, obj)) {
                        wVar.f881d = obj;
                        c0189c.f3462f = 1;
                        if (((InterfaceC0193g) this.f3464e).emit(obj, c0189c) == aVar) {
                            return aVar;
                        }
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p064q2.a.e(obj2);
                }
                return yVar;
            case 1:
                if (dVar instanceof C0199m) {
                    c0199m = (C0199m) dVar;
                    int i6 = c0199m.f3494h;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        c0199m.f3494h = i6 - Integer.MIN_VALUE;
                    } else {
                        c0199m = new C0199m(this, dVar);
                    }
                } else {
                    c0199m = new C0199m(this, dVar);
                }
                Object objInvoke = c0199m.f3492f;
                p083v2.a aVar2 = p083v2.a.f12117d;
                int i7 = c0199m.f3494h;
                p064q2.y yVar2 = p064q2.y.f10150a;
                if (i7 != 0) {
                    if (i7 != 1) {
                        if (i7 == 2) {
                            obj = c0199m.f3491e;
                            c0190d = c0199m.f3490d;
                            p064q2.a.e(objInvoke);
                            if (!((Boolean) objInvoke).booleanValue()) {
                                ((E2.s) c0190d.f3465f).f877d = true;
                                c0199m.f3490d = null;
                                c0199m.f3491e = null;
                                c0199m.f3494h = 3;
                                if (((InterfaceC0193g) c0190d.f3464e).emit(obj, c0199m) == aVar2) {
                                    return aVar2;
                                }
                            }
                        } else if (i7 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    }
                    p064q2.a.e(objInvoke);
                } else {
                    p064q2.a.e(objInvoke);
                    if (((E2.s) this.f3465f).f877d) {
                        c0199m.f3494h = 1;
                        if (((InterfaceC0193g) this.f3464e).emit(obj, c0199m) == aVar2) {
                            return aVar2;
                        }
                    } else {
                        c0199m.f3490d = this;
                        c0199m.f3491e = obj;
                        c0199m.f3494h = 2;
                        objInvoke = ((w2.i) this.f3466g).invoke(obj, c0199m);
                        if (objInvoke == aVar2) {
                            return aVar2;
                        }
                        c0190d = this;
                        if (!((Boolean) objInvoke).booleanValue()) {
                            ((E2.s) c0190d.f3465f).f877d = true;
                            c0199m.f3490d = null;
                            c0199m.f3491e = null;
                            c0199m.f3494h = 3;
                            if (((InterfaceC0193g) c0190d.f3464e).emit(obj, c0199m) == aVar2) {
                                return aVar2;
                            }
                        }
                    }
                }
                return yVar2;
            case 2:
                Object objA = U2.c.a((p079u2.i) this.f3465f, obj, this.f3466g, (U2.A) this.f3464e, dVar);
                return objA == p083v2.a.f12117d ? objA : p064q2.y.f10150a;
            default:
                if (((Boolean) obj).booleanValue()) {
                    D2.e eVar = (D2.e) ((InterfaceC0102c0) this.f3464e).getValue();
                    h0 h0Var = (h0) this.f3466g;
                    zBooleanValue = ((Boolean) eVar.invoke(h0Var.c(), h0Var.f9349d.getValue())).booleanValue();
                } else {
                    zBooleanValue = false;
                }
                ((C0126o0) this.f3465f).setValue(Boolean.valueOf(zBooleanValue));
                return p064q2.y.f10150a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ C0190d(Object obj, Object obj2, Object obj3, int i4) {
        this.f3463d = i4;
        this.f3465f = obj;
        this.f3466g = obj2;
        this.f3464e = obj3;
    }

    public C0190d(InterfaceC0193g interfaceC0193g, p079u2.i iVar) {
        this.f3463d = 2;
        this.f3465f = iVar;
        this.f3466g = V2.a.m(iVar);
        this.f3464e = new U2.A(interfaceC0193g, null);
    }
}
