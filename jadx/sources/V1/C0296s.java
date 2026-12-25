package V1;

import J.C0103d;
import J.C0127p;

/* JADX INFO: renamed from: V1.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0296s implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4892d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j4 f4893e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S2 f4894f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p072t.Z f4895g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f4896h;

    public /* synthetic */ C0296s(j4 j4Var, S2 s3, p072t.Z z3, int i4, int i5) {
        this.f4892d = i5;
        this.f4893e = j4Var;
        this.f4894f = s3;
        this.f4895g = z3;
        this.f4896h = i4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        int i4 = this.f4892d;
        C0127p c0127p = (C0127p) obj;
        ((Integer) obj2).getClass();
        switch (i4) {
            case 0:
                int iZ = C0103d.Z(this.f4896h | 1);
                android.support.v4.media.session.b.e(this.f4893e, this.f4894f, this.f4895g, c0127p, iZ);
                break;
            case 1:
                int iZ2 = C0103d.Z(this.f4896h | 1);
                p3.l.i(this.f4893e, this.f4894f, this.f4895g, c0127p, iZ2);
                break;
            case 2:
                int iZ3 = C0103d.Z(this.f4896h | 1);
                p3.l.i(this.f4893e, this.f4894f, this.f4895g, c0127p, iZ3);
                break;
            case 3:
                int iZ4 = C0103d.Z(this.f4896h | 1);
                E1.b.i(this.f4893e, this.f4894f, this.f4895g, c0127p, iZ4);
                break;
            case 4:
                int iZ5 = C0103d.Z(this.f4896h | 1);
                B1.e(this.f4893e, this.f4894f, this.f4895g, c0127p, iZ5);
                break;
            case 5:
                int iZ6 = C0103d.Z(this.f4896h | 1);
                E1.b.j(this.f4893e, this.f4894f, this.f4895g, c0127p, iZ6);
                break;
            default:
                int iZ7 = C0103d.Z(this.f4896h | 1);
                V3.b(this.f4893e, this.f4894f, this.f4895g, c0127p, iZ7);
                break;
        }
        return p064q2.y.f10150a;
    }
}
