package Z1;

/* JADX INFO: loaded from: classes.dex */
public final class F0 extends AbstractC0353i0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Object[] f5411l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final F0 f5412m;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient Object[] f5413g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient int f5414h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final transient Object[] f5415i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final transient int f5416j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final transient int f5417k;

    static {
        Object[] objArr = new Object[0];
        f5411l = objArr;
        f5412m = new F0(0, 0, 0, objArr, objArr);
    }

    public F0(int i4, int i5, int i6, Object[] objArr, Object[] objArr2) {
        this.f5413g = objArr;
        this.f5414h = i4;
        this.f5415i = objArr2;
        this.f5416j = i5;
        this.f5417k = i6;
    }

    @Override // Z1.T, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f5415i;
            if (objArr.length != 0) {
                int iQ = AbstractC0374y.q(obj);
                while (true) {
                    int i4 = iQ & this.f5416j;
                    Object obj2 = objArr[i4];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iQ = i4 + 1;
                }
            }
        }
        return false;
    }

    @Override // Z1.T
    public final int g(Object[] objArr, int i4) {
        Object[] objArr2 = this.f5413g;
        int i5 = this.f5417k;
        System.arraycopy(objArr2, 0, objArr, i4, i5);
        return i4 + i5;
    }

    @Override // Z1.T
    public final Object[] h() {
        return this.f5413g;
    }

    @Override // Z1.AbstractC0353i0, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f5414h;
    }

    @Override // Z1.T
    public final int i() {
        return this.f5417k;
    }

    @Override // Z1.T
    public final int j() {
        return 0;
    }

    @Override // Z1.T
    public final boolean k() {
        return false;
    }

    @Override // Z1.T
    /* JADX INFO: renamed from: l */
    public final O0 iterator() {
        return a().listIterator(0);
    }

    @Override // Z1.AbstractC0353i0
    public final Y p() {
        return Y.m(this.f5413g, this.f5417k);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f5417k;
    }
}
