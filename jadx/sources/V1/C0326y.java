package V1;

import J.C0103d;
import J.C0127p;

/* JADX INFO: renamed from: V1.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0326y implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f5039d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j4 f5040e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S2 f5041f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ V.q f5042g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f5043h;

    public /* synthetic */ C0326y(j4 j4Var, S2 s3, V.q qVar, int i4, int i5) {
        this.f5039d = i5;
        this.f5040e = j4Var;
        this.f5041f = s3;
        this.f5042g = qVar;
        this.f5043h = i4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        int i4 = this.f5039d;
        C0127p c0127p = (C0127p) obj;
        ((Integer) obj2).getClass();
        switch (i4) {
            case 0:
                int iZ = C0103d.Z(this.f5043h | 1);
                android.support.v4.media.session.b.b(this.f5040e, this.f5041f, this.f5042g, c0127p, iZ);
                break;
            case 1:
                int iZ2 = C0103d.Z(this.f5043h | 1);
                p046m0.d.f(this.f5040e, this.f5041f, this.f5042g, c0127p, iZ2);
                break;
            case 2:
                int iZ3 = C0103d.Z(this.f5043h | 1);
                p046m0.d.f(this.f5040e, this.f5041f, this.f5042g, c0127p, iZ3);
                break;
            default:
                int iZ4 = C0103d.Z(this.f5043h | 1);
                p046m0.d.k(this.f5040e, this.f5041f, this.f5042g, c0127p, iZ4);
                break;
        }
        return p064q2.y.f10150a;
    }
}
