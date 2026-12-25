package Z1;

import java.util.Objects;

/* JADX INFO: renamed from: Z1.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0351h0 extends S {
    @Override // Z1.S
    public final S b(Object obj) {
        obj.getClass();
        a(obj);
        return this;
    }

    public final AbstractC0353i0 h() {
        int i4 = this.f5435b;
        if (i4 == 0) {
            int i5 = AbstractC0353i0.f5483f;
            return F0.f5412m;
        }
        if (i4 != 1) {
            AbstractC0353i0 abstractC0353i0N = AbstractC0353i0.n(this.f5434a, i4);
            this.f5435b = abstractC0353i0N.size();
            this.f5436c = true;
            return abstractC0353i0N;
        }
        Object obj = this.f5434a[0];
        Objects.requireNonNull(obj);
        int i6 = AbstractC0353i0.f5483f;
        return new M0(obj);
    }
}
