package Q2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public class Z extends f0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f2939f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z(X x3) {
        super(true);
        boolean z3 = true;
        N(x3);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f0.f2959e;
        InterfaceC0167k interfaceC0167k = (InterfaceC0167k) atomicReferenceFieldUpdater.get(this);
        C0168l c0168l = interfaceC0167k instanceof C0168l ? (C0168l) interfaceC0167k : null;
        if (c0168l == null) {
            z3 = false;
            break;
        }
        f0 f0VarI = c0168l.i();
        while (!f0VarI.H()) {
            InterfaceC0167k interfaceC0167k2 = (InterfaceC0167k) atomicReferenceFieldUpdater.get(f0VarI);
            C0168l c0168l2 = interfaceC0167k2 instanceof C0168l ? (C0168l) interfaceC0167k2 : null;
            if (c0168l2 == null) {
                z3 = false;
                break;
            }
            f0VarI = c0168l2.i();
        }
        this.f2939f = z3;
    }

    @Override // Q2.f0
    public final boolean H() {
        return this.f2939f;
    }

    @Override // Q2.f0
    public final boolean J() {
        return true;
    }
}
