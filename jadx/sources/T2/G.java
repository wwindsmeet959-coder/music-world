package T2;

import Q2.C0164h;

/* JADX INFO: loaded from: classes.dex */
public final class G extends U2.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f3423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0164h f3424b;

    @Override // U2.d
    public final boolean a(U2.b bVar) {
        E e4 = (E) bVar;
        if (this.f3423a >= 0) {
            return false;
        }
        long j4 = e4.f3416l;
        if (j4 < e4.f3417m) {
            e4.f3417m = j4;
        }
        this.f3423a = j4;
        return true;
    }

    @Override // U2.d
    public final p079u2.d[] b(U2.b bVar) {
        long j4 = this.f3423a;
        this.f3423a = -1L;
        this.f3424b = null;
        return ((E) bVar).u(j4);
    }
}
