package u3;

import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class y extends p067r2.d implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0837k[] f11527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f11528e;

    public y(C0837k[] c0837kArr, int[] iArr) {
        this.f11527d = c0837kArr;
        this.f11528e = iArr;
    }

    @Override // p067r2.AbstractC0750a
    public final int a() {
        return this.f11527d.length;
    }

    @Override // p067r2.AbstractC0750a, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C0837k) {
            return super.contains((C0837k) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        return this.f11527d[i4];
    }

    @Override // p067r2.d, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof C0837k) {
            return super.indexOf((C0837k) obj);
        }
        return -1;
    }

    @Override // p067r2.d, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof C0837k) {
            return super.lastIndexOf((C0837k) obj);
        }
        return -1;
    }
}
