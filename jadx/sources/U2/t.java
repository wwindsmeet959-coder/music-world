package U2;

import Q2.AbstractC0180y;
import Q2.C0173q;
import Q2.C0175t;
import Q2.InterfaceC0167k;
import Q2.X;
import Q2.f0;
import T2.InterfaceC0193g;

/* JADX INFO: loaded from: classes.dex */
public final class t extends w2.c implements InterfaceC0193g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC0193g f3645d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p079u2.i f3646e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3647f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p079u2.i f3648g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p079u2.d f3649h;

    public t(InterfaceC0193g interfaceC0193g, p079u2.i iVar) {
        super(r.f3643d, p079u2.j.f11434d);
        this.f3645d = interfaceC0193g;
        this.f3646e = iVar;
        this.f3647f = ((Number) iVar.A(0, new C0173q(3))).intValue();
    }

    @Override // T2.InterfaceC0193g
    public final Object emit(Object obj, p079u2.d dVar) {
        try {
            Object objI = i(dVar, obj);
            return objI == p083v2.a.f12117d ? objI : p064q2.y.f10150a;
        } catch (Throwable th) {
            this.f3648g = new p(th, dVar.getContext());
            throw th;
        }
    }

    @Override // w2.a, w2.d
    public final w2.d getCallerFrame() {
        p079u2.d dVar = this.f3649h;
        if (dVar instanceof w2.d) {
            return (w2.d) dVar;
        }
        return null;
    }

    @Override // w2.c, p079u2.d
    public final p079u2.i getContext() {
        p079u2.i iVar = this.f3648g;
        return iVar == null ? p079u2.j.f11434d : iVar;
    }

    @Override // w2.a
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    public final Object i(p079u2.d dVar, Object obj) {
        p079u2.i context = dVar.getContext();
        AbstractC0180y.g(context);
        p079u2.i iVar = this.f3648g;
        if (iVar != context) {
            if (iVar instanceof p) {
                throw new IllegalStateException(N2.p.i0("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((p) iVar).f3642e + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) context.A(0, new D2.e() { // from class: U2.w
                /* JADX WARN: Code duplicated, block: B:6:0x001d  */
                @Override // D2.e
                public final Object invoke(Object obj2, Object obj3) {
                    int iIntValue = ((Integer) obj2).intValue();
                    p079u2.g gVar = (p079u2.g) obj3;
                    p079u2.h key = gVar.getKey();
                    p079u2.g gVarF = this.f3652d.f3646e.f(key);
                    if (key == C0175t.f2992e) {
                        X x3 = (X) gVarF;
                        X parent = (X) gVar;
                        while (true) {
                            if (parent != null) {
                                if (parent == x3 || !(parent instanceof V2.r)) {
                                    break;
                                }
                                InterfaceC0167k interfaceC0167k = (InterfaceC0167k) f0.f2959e.get((V2.r) parent);
                                parent = interfaceC0167k != null ? interfaceC0167k.getParent() : null;
                            } else {
                                parent = null;
                                break;
                            }
                        }
                        if (parent != x3) {
                            throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + parent + ", expected child of " + x3 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                        }
                        if (x3 != null) {
                            iIntValue++;
                        }
                    } else if (gVar != gVarF) {
                        iIntValue = Integer.MIN_VALUE;
                    } else {
                        iIntValue++;
                    }
                    return Integer.valueOf(iIntValue);
                }
            })).intValue() != this.f3647f) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.f3646e + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.f3648g = context;
        }
        this.f3649h = dVar;
        u uVar = v.f3651a;
        InterfaceC0193g interfaceC0193g = this.f3645d;
        E2.l.c("null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>", interfaceC0193g);
        uVar.getClass();
        Object objEmit = interfaceC0193g.emit(obj, this);
        if (!E2.l.a(objEmit, p083v2.a.f12117d)) {
            this.f3649h = null;
        }
        return objEmit;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        Throwable thA = p064q2.l.a(obj);
        if (thA != null) {
            this.f3648g = new p(thA, getContext());
        }
        p079u2.d dVar = this.f3649h;
        if (dVar != null) {
            dVar.resumeWith(obj);
        }
        return p083v2.a.f12117d;
    }
}
