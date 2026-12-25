package V1;

import J.C0103d;
import J.C0127p;
import com.ar.music.app.data.Album;
import com.ar.music.app.data.Artist;
import com.ar.music.app.data.UserPlaylist;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class V implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4303d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j4 f4304e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S2 f4305f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ V.q f4306g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f4307h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f4308i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f4309j;

    public /* synthetic */ V(Object obj, j4 j4Var, S2 s3, V.q qVar, float f4, int i4, int i5) {
        this.f4303d = i5;
        this.f4309j = obj;
        this.f4304e = j4Var;
        this.f4305f = s3;
        this.f4306g = qVar;
        this.f4307h = f4;
        this.f4308i = i4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f4303d) {
            case 0:
                ((Integer) obj2).getClass();
                int iZ = C0103d.Z(this.f4308i | 1);
                V.q qVar = this.f4306g;
                float f4 = this.f4307h;
                p3.d.a((Album) this.f4309j, this.f4304e, this.f4305f, qVar, f4, (C0127p) obj, iZ);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iZ2 = C0103d.Z(this.f4308i | 1);
                V.q qVar2 = this.f4306g;
                float f5 = this.f4307h;
                p3.d.b((Artist) this.f4309j, this.f4304e, this.f4305f, qVar2, f5, (C0127p) obj, iZ2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iZ3 = C0103d.Z(this.f4308i | 1);
                V.q qVar3 = this.f4306g;
                float f6 = this.f4307h;
                p3.d.i((UserPlaylist) this.f4309j, this.f4304e, this.f4305f, qVar3, f6, (C0127p) obj, iZ3);
                break;
        }
        return p064q2.y.f10150a;
    }
}
