package Z1;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class D0 extends Y {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient Object[] f5395f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient int f5396g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient int f5397h;

    public D0(Object[] objArr, int i4, int i5) {
        this.f5395f = objArr;
        this.f5396g = i4;
        this.f5397h = i5;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        android.support.v4.media.session.b.x(i4, this.f5397h);
        Object obj = this.f5395f[(i4 * 2) + this.f5396g];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // Z1.T
    public final boolean k() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f5397h;
    }
}
