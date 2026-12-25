package Z1;

/* JADX INFO: loaded from: classes.dex */
public final class y0 extends Q {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final y0 f5528l = new y0();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient Object f5529g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient Object[] f5530h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final transient int f5531i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final transient int f5532j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final transient y0 f5533k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public y0() {
        this.f5529g = null;
        this.f5530h = new Object[0];
        this.f5531i = 0;
        this.f5532j = 0;
        this.f5533k = this;
    }

    @Override // Z1.AbstractC0341c0
    public final B0 c() {
        return new B0(this, this.f5530h, this.f5531i, this.f5532j);
    }

    @Override // Z1.AbstractC0341c0
    public final C0 d() {
        return new C0(this, new D0(this.f5530h, this.f5531i, this.f5532j));
    }

    @Override // Z1.AbstractC0341c0, java.util.Map
    public final Object get(Object obj) {
        Object objJ = E0.j(this.f5529g, this.f5530h, this.f5532j, this.f5531i, obj);
        if (objJ == null) {
            return null;
        }
        return objJ;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f5532j;
    }

    public y0(Object obj, Object[] objArr, int i4, y0 y0Var) {
        this.f5529g = obj;
        this.f5530h = objArr;
        this.f5531i = 1;
        this.f5532j = i4;
        this.f5533k = y0Var;
    }

    public y0(Object[] objArr, int i4) {
        this.f5530h = objArr;
        this.f5532j = i4;
        this.f5531i = 0;
        int iM = i4 >= 2 ? AbstractC0353i0.m(i4) : 0;
        Object objI = E0.i(objArr, i4, iM, 0);
        if (!(objI instanceof Object[])) {
            this.f5529g = objI;
            Object objI2 = E0.i(objArr, i4, iM, 1);
            if (!(objI2 instanceof Object[])) {
                this.f5533k = new y0(objI2, objArr, i4, this);
                return;
            }
            throw ((C0337a0) ((Object[]) objI2)[2]).a();
        }
        throw ((C0337a0) ((Object[]) objI)[2]).a();
    }
}
