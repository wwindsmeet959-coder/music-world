package V1;

import J.C0103d;
import J.C0127p;

/* JADX INFO: renamed from: V1.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0268m0 implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ V.q f4766e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4767f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f4768g;

    public /* synthetic */ C0268m0(V.q qVar, int i4, int i5, int i6) {
        this.f4765d = i6;
        this.f4766e = qVar;
        this.f4767f = i4;
        this.f4768g = i5;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        int i4 = this.f4765d;
        C0127p c0127p = (C0127p) obj;
        ((Integer) obj2).getClass();
        switch (i4) {
            case 0:
                C0.p(this.f4767f, C0103d.Z(this.f4768g | 1), c0127p, this.f4766e);
                break;
            default:
                C0.e(C0103d.Z(this.f4767f | 1), this.f4768g, c0127p, this.f4766e);
                break;
        }
        return p064q2.y.f10150a;
    }
}
