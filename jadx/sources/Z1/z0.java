package Z1;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class z0 extends Y {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final z0 f5540h = new z0(new Object[0], 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient Object[] f5541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient int f5542g;

    public z0(Object[] objArr, int i4) {
        this.f5541f = objArr;
        this.f5542g = i4;
    }

    @Override // Z1.Y, Z1.T
    public final int g(Object[] objArr, int i4) {
        Object[] objArr2 = this.f5541f;
        int i5 = this.f5542g;
        System.arraycopy(objArr2, 0, objArr, i4, i5);
        return i4 + i5;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        android.support.v4.media.session.b.x(i4, this.f5542g);
        Object obj = this.f5541f[i4];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // Z1.T
    public final Object[] h() {
        return this.f5541f;
    }

    @Override // Z1.T
    public final int i() {
        return this.f5542g;
    }

    @Override // Z1.T
    public final int j() {
        return 0;
    }

    @Override // Z1.T
    public final boolean k() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f5542g;
    }
}
