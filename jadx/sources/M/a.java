package M;

import N.c;
import java.util.List;
import p067r2.d;

/* JADX INFO: loaded from: classes.dex */
public final class a extends d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f2524d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2525e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2526f;

    public a(c cVar, int i4, int i5) {
        this.f2524d = cVar;
        this.f2525e = i4;
        p000a.a.Z(i4, i5, cVar.a());
        this.f2526f = i5 - i4;
    }

    @Override // p067r2.AbstractC0750a
    public final int a() {
        return this.f2526f;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        p000a.a.W(i4, this.f2526f);
        return this.f2524d.get(this.f2525e + i4);
    }

    @Override // p067r2.d, java.util.List
    public final List subList(int i4, int i5) {
        p000a.a.Z(i4, i5, this.f2526f);
        int i6 = this.f2525e;
        return new a(this.f2524d, i4 + i6, i6 + i5);
    }
}
