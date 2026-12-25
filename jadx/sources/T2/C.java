package T2;

import Q2.C0164h;

/* JADX INFO: loaded from: classes.dex */
public final class C implements Q2.G {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final E f3401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f3402e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f3403f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0164h f3404g;

    public C(E e4, long j4, Object obj, C0164h c0164h) {
        this.f3401d = e4;
        this.f3402e = j4;
        this.f3403f = obj;
        this.f3404g = c0164h;
    }

    @Override // Q2.G
    public final void a() {
        E e4 = this.f3401d;
        synchronized (e4) {
            if (this.f3402e < e4.o()) {
                return;
            }
            Object[] objArr = e4.f3415k;
            E2.l.b(objArr);
            long j4 = this.f3402e;
            if (objArr[((int) j4) & (objArr.length - 1)] != this) {
                return;
            }
            F.d(objArr, j4, F.f3420a);
            e4.i();
        }
    }
}
