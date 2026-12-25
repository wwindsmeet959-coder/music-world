package p085w1;

import E2.l;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Comparable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f12214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f12215e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f12216f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f12217g;

    public c(int i4, int i5, String str, String str2) {
        this.f12214d = i4;
        this.f12215e = i5;
        this.f12216f = str;
        this.f12217g = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        c cVar = (c) obj;
        l.e("other", cVar);
        int i4 = this.f12214d - cVar.f12214d;
        return i4 == 0 ? this.f12215e - cVar.f12215e : i4;
    }
}
