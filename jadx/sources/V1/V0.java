package V1;

import J.C0103d;
import J.C0127p;
import com.ar.music.app.data.Track;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class V0 implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4310d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Track f4311e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j4 f4312f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ S2 f4313g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f4314h;

    public /* synthetic */ V0(Track track, j4 j4Var, S2 s3, int i4, int i5) {
        this.f4310d = i5;
        this.f4311e = track;
        this.f4312f = j4Var;
        this.f4313g = s3;
        this.f4314h = i4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        int i4 = this.f4310d;
        C0127p c0127p = (C0127p) obj;
        ((Integer) obj2).intValue();
        switch (i4) {
            case 0:
                E1.b.k(this.f4311e, this.f4312f, this.f4313g, c0127p, C0103d.Z(this.f4314h | 1));
                break;
            case 1:
                p046m0.d.h(this.f4311e, this.f4312f, this.f4313g, c0127p, C0103d.Z(this.f4314h | 1));
                break;
            default:
                p046m0.d.i(this.f4311e, this.f4312f, this.f4313g, c0127p, C0103d.Z(this.f4314h | 1));
                break;
        }
        return p064q2.y.f10150a;
    }
}
