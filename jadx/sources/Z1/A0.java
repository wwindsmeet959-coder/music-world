package Z1;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class A0 extends Y {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ B0 f5373f;

    public A0(B0 b4) {
        this.f5373f = b4;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        B0 b4 = this.f5373f;
        android.support.v4.media.session.b.x(i4, b4.f5380j);
        int i5 = i4 * 2;
        int i6 = b4.f5379i;
        Object[] objArr = b4.f5378h;
        Object obj = objArr[i5 + i6];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i5 + (i6 ^ 1)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // Z1.T
    public final boolean k() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f5373f.f5380j;
    }
}
