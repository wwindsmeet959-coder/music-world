package p069s0;

/* JADX INFO: loaded from: classes.dex */
public final class Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c0 f10640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public D f10641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Y f10642c = new Y(this, 2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Y f10643d = new Y(this, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Y f10644e = new Y(this, 1);

    public Z(c0 c0Var) {
        this.f10640a = c0Var;
    }

    public final D a() {
        D d4 = this.f10641b;
        if (d4 != null) {
            return d4;
        }
        throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout");
    }
}
