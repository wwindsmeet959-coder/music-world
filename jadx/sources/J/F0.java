package J;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class F0 implements Iterable, F2.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1867e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1869g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1870h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1871i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1872j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public HashMap f1874l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public p041l.s f1875m;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f1866d = new int[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object[] f1868f = new Object[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList f1873k = new ArrayList();

    public final int a(C0101c c0101c) {
        if (this.f1871i) {
            C0103d.y("Use active SlotWriter to determine anchor location instead");
            throw null;
        }
        if (c0101c.a()) {
            return c0101c.f1989a;
        }
        C0103d.X("Anchor refers to a group that was removed");
        throw null;
    }

    public final void g() {
        this.f1874l = new HashMap();
    }

    public final E0 h() {
        if (this.f1871i) {
            throw new IllegalStateException("Cannot read while a writer is pending");
        }
        this.f1870h++;
        return new E0(this);
    }

    public final H0 i() {
        if (this.f1871i) {
            C0103d.y("Cannot start a writer when another writer is pending");
            throw null;
        }
        if (this.f1870h > 0) {
            C0103d.y("Cannot start a writer when a reader is pending");
            throw null;
        }
        this.f1871i = true;
        this.f1872j++;
        return new H0(this);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new M(this, 0, this.f1867e);
    }
}
