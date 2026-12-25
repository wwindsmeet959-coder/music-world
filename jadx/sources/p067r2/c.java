package p067r2;

import E2.l;
import java.util.RandomAccess;
import p013d1.L;
import p046m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class c extends d implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f10560d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10561e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10562f;

    public c(d dVar, int i4, int i5) {
        l.e("list", dVar);
        this.f10560d = dVar;
        this.f10561e = i4;
        L.g(i4, i5, dVar.a());
        this.f10562f = i5 - i4;
    }

    @Override // p067r2.AbstractC0750a
    public final int a() {
        return this.f10562f;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        int i5 = this.f10562f;
        if (i4 < 0 || i4 >= i5) {
            throw new IndexOutOfBoundsException(a.d(i4, i5, "index: ", ", size: "));
        }
        return this.f10560d.get(this.f10561e + i4);
    }
}
