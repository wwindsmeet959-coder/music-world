package Q2;

/* JADX INFO: loaded from: classes.dex */
public final class H implements S {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f2915d;

    public H(boolean z3) {
        this.f2915d = z3;
    }

    @Override // Q2.S
    public final h0 c() {
        return null;
    }

    @Override // Q2.S
    public final boolean isActive() {
        return this.f2915d;
    }

    public final String toString() {
        return B.j.m(new StringBuilder("Empty{"), this.f2915d ? "Active" : "New", '}');
    }
}
