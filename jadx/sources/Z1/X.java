package Z1;

import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class X extends Y {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f5441f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient int f5442g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Y f5443h;

    public X(int i4, int i5, Y y3) {
        this.f5443h = y3;
        this.f5441f = i4;
        this.f5442g = i5;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        android.support.v4.media.session.b.x(i4, this.f5442g);
        return this.f5443h.get(i4 + this.f5441f);
    }

    @Override // Z1.T
    public final Object[] h() {
        return this.f5443h.h();
    }

    @Override // Z1.T
    public final int i() {
        return this.f5443h.j() + this.f5441f + this.f5442g;
    }

    @Override // Z1.Y, Z1.T, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // Z1.T
    public final int j() {
        return this.f5443h.j() + this.f5441f;
    }

    @Override // Z1.T
    public final boolean k() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // Z1.Y, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f5442g;
    }

    /* JADX DEBUG: Method merged with bridge method: subList(II)Ljava/util/List; */
    @Override // Z1.Y, java.util.List
    /* JADX INFO: renamed from: w */
    public final Y subList(int i4, int i5) {
        android.support.v4.media.session.b.A(i4, i5, this.f5442g);
        int i6 = this.f5441f;
        return this.f5443h.subList(i4 + i6, i5 + i6);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // Z1.Y, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i4) {
        return listIterator(i4);
    }
}
