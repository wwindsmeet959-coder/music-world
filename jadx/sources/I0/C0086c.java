package I0;

/* JADX INFO: renamed from: I0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0086c implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1727a;

    public C0086c(int i4) {
        this.f1727a = i4;
    }

    @Override // I0.D
    public final y a(y yVar) {
        int i4 = this.f1727a;
        return (i4 == 0 || i4 == Integer.MAX_VALUE) ? yVar : new y(E1.b.C(yVar.f1776d + i4, 1, 1000));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0086c) && this.f1727a == ((C0086c) obj).f1727a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1727a);
    }

    public final String toString() {
        return B.j.l(new StringBuilder("AndroidFontResolveInterceptor(fontWeightAdjustment="), this.f1727a, ')');
    }
}
