package V1;

import J.C0103d;
import J.C0127p;
import java.util.List;

/* JADX INFO: renamed from: V1.s1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0298s1 implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f4899e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j4 f4900f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ S2 f4901g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f4902h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C0298s1(j4 j4Var, S2 s3, List list, int i4, int i5) {
        this.f4898d = i5;
        this.f4900f = j4Var;
        this.f4901g = s3;
        this.f4899e = list;
        this.f4902h = i4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        int i4 = this.f4898d;
        C0127p c0127p = (C0127p) obj;
        ((Integer) obj2).intValue();
        switch (i4) {
            case 0:
                B1.c(C0103d.Z(this.f4902h | 1), c0127p, this.f4901g, this.f4900f, this.f4899e);
                break;
            case 1:
                int iZ = C0103d.Z(this.f4902h | 1);
                List list = this.f4899e;
                B1.a(iZ, c0127p, this.f4901g, this.f4900f, list);
                break;
            case 2:
                int iZ2 = C0103d.Z(this.f4902h | 1);
                List list2 = this.f4899e;
                B1.h(iZ2, c0127p, this.f4901g, this.f4900f, list2);
                break;
            default:
                B1.b(C0103d.Z(this.f4902h | 1), c0127p, this.f4901g, this.f4900f, this.f4899e);
                break;
        }
        return p064q2.y.f10150a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ C0298s1(List list, j4 j4Var, S2 s3, int i4, int i5) {
        this.f4898d = i5;
        this.f4899e = list;
        this.f4900f = j4Var;
        this.f4901g = s3;
        this.f4902h = i4;
    }
}
