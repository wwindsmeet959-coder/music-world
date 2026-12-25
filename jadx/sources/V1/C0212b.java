package V1;

import J.C0103d;
import J.C0127p;

/* JADX INFO: renamed from: V1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0212b implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ D2.a f4463e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4464f;

    public /* synthetic */ C0212b(int i4, int i5, D2.a aVar) {
        this.f4462d = i5;
        this.f4463e = aVar;
        this.f4464f = i4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        int i4 = this.f4462d;
        C0127p c0127p = (C0127p) obj;
        ((Integer) obj2).intValue();
        switch (i4) {
            case 0:
                AbstractC0287q.e(this.f4463e, c0127p, C0103d.Z(this.f4464f | 1));
                break;
            case 1:
                AbstractC0287q.a(this.f4463e, c0127p, C0103d.Z(this.f4464f | 1));
                break;
            default:
                G2.a.c(this.f4463e, c0127p, C0103d.Z(this.f4464f | 1));
                break;
        }
        return p064q2.y.f10150a;
    }
}
