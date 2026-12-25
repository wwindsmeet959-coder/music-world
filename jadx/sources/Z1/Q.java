package Z1;

import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public abstract class Q extends AbstractC0341c0 {
    @Override // Z1.AbstractC0341c0
    public final T e() {
        throw new AssertionError("should never be called");
    }

    @Override // Z1.AbstractC0341c0
    /* JADX INFO: renamed from: g */
    public final T values() {
        y0 y0Var = ((y0) this).f5533k;
        AbstractC0353i0 abstractC0353i0 = y0Var.f5461e;
        if (abstractC0353i0 != null) {
            return abstractC0353i0;
        }
        C0 c0D = y0Var.d();
        y0Var.f5461e = c0D;
        return c0D;
    }

    @Override // Z1.AbstractC0341c0, java.util.Map
    public final Collection values() {
        y0 y0Var = ((y0) this).f5533k;
        AbstractC0353i0 abstractC0353i0 = y0Var.f5461e;
        if (abstractC0353i0 != null) {
            return abstractC0353i0;
        }
        C0 c0D = y0Var.d();
        y0Var.f5461e = c0D;
        return c0D;
    }
}
