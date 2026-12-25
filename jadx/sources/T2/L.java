package T2;

import Q2.AbstractC0180y;

/* JADX INFO: loaded from: classes.dex */
public final class L extends w2.i implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ InterfaceC0193g f3437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ int f3438f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ N f3439g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(N n4, p079u2.d dVar) {
        super(3, dVar);
        this.f3439g = n4;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        L l4 = new L(this.f3439g, (p079u2.d) obj3);
        l4.f3437e = (InterfaceC0193g) obj;
        l4.f3438f = iIntValue;
        return l4.invokeSuspend(p064q2.y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005f  */
    /* JADX WARN: Code duplicated, block: B:28:0x006b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0078 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x0086 A[RETURN] */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        InterfaceC0193g interfaceC0193g;
        H h4;
        long j4;
        H h5;
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f3436d;
        N n4 = this.f3439g;
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 == 2) {
                    interfaceC0193g = this.f3437e;
                    p064q2.a.e(obj);
                    if (n4.f3442b > 0) {
                        h4 = H.f3426e;
                        this.f3437e = interfaceC0193g;
                        this.f3436d = 3;
                        if (interfaceC0193g.emit(h4, this) == aVar) {
                            return aVar;
                        }
                        j4 = n4.f3442b;
                        this.f3437e = interfaceC0193g;
                        this.f3436d = 4;
                        if (AbstractC0180y.f(j4, this) == aVar) {
                            return aVar;
                        }
                    }
                } else if (i4 == 3) {
                    interfaceC0193g = this.f3437e;
                    p064q2.a.e(obj);
                    j4 = n4.f3442b;
                    this.f3437e = interfaceC0193g;
                    this.f3436d = 4;
                    if (AbstractC0180y.f(j4, this) == aVar) {
                        return aVar;
                    }
                } else if (i4 == 4) {
                    interfaceC0193g = this.f3437e;
                    p064q2.a.e(obj);
                } else if (i4 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                h5 = H.f3427f;
                this.f3437e = null;
                this.f3436d = 5;
                if (interfaceC0193g.emit(h5, this) == aVar) {
                    return aVar;
                }
            }
            p064q2.a.e(obj);
        } else {
            p064q2.a.e(obj);
            interfaceC0193g = this.f3437e;
            if (this.f3438f > 0) {
                H h6 = H.f3425d;
                this.f3436d = 1;
                if (interfaceC0193g.emit(h6, this) == aVar) {
                    return aVar;
                }
            } else {
                long j5 = n4.f3441a;
                this.f3437e = interfaceC0193g;
                this.f3436d = 2;
                if (AbstractC0180y.f(j5, this) == aVar) {
                    return aVar;
                }
                if (n4.f3442b > 0) {
                    h4 = H.f3426e;
                    this.f3437e = interfaceC0193g;
                    this.f3436d = 3;
                    if (interfaceC0193g.emit(h4, this) == aVar) {
                        return aVar;
                    }
                    j4 = n4.f3442b;
                    this.f3437e = interfaceC0193g;
                    this.f3436d = 4;
                    if (AbstractC0180y.f(j4, this) == aVar) {
                        return aVar;
                    }
                }
                h5 = H.f3427f;
                this.f3437e = null;
                this.f3436d = 5;
                if (interfaceC0193g.emit(h5, this) == aVar) {
                    return aVar;
                }
            }
        }
        return p064q2.y.f10150a;
    }
}
