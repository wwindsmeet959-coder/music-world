package J;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class G0 implements Iterable, F2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final F0 f1879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1880e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1881f;

    public G0(F0 f4, int i4, int i5) {
        this.f1879d = f4;
        this.f1880e = i4;
        this.f1881f = i5;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int i4;
        ArrayList arrayList;
        int iU;
        F0 f4 = this.f1879d;
        if (f4.f1872j != this.f1881f) {
            throw new ConcurrentModificationException();
        }
        HashMap map = f4.f1874l;
        C0101c c0101c = null;
        int i5 = this.f1880e;
        if (map != null) {
            if (f4.f1871i) {
                C0103d.y("use active SlotWriter to crate an anchor for location instead");
                throw null;
            }
            if (i5 >= 0 && i5 < (i4 = f4.f1867e) && (iU = C0103d.U((arrayList = f4.f1873k), i5, i4)) >= 0) {
                c0101c = (C0101c) arrayList.get(iU);
            }
            if (c0101c != null) {
            }
        }
        return new M(f4, i5 + 1, f4.f1866d[(i5 * 5) + 3] + i5);
    }
}
