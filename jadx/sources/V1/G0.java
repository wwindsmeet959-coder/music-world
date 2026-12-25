package V1;

import J.C0103d;
import J.C0127p;
import com.ar.music.app.data.Album;
import com.ar.music.app.data.Artist;
import com.ar.music.app.data.UserPlaylist;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class G0 implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f3865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f3866f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j4 f3867g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ S2 f3868h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f3869i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f3870j;

    public /* synthetic */ G0(Object obj, List list, long j4, j4 j4Var, S2 s3, int i4, int i5) {
        this.f3864d = i5;
        this.f3870j = obj;
        this.f3865e = list;
        this.f3866f = j4;
        this.f3867g = j4Var;
        this.f3868h = s3;
        this.f3869i = i4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f3864d) {
            case 0:
                ((Integer) obj2).intValue();
                p3.l.a((Album) this.f3870j, this.f3865e, this.f3866f, this.f3867g, this.f3868h, (C0127p) obj, C0103d.Z(this.f3869i | 1));
                break;
            case 1:
                ((Integer) obj2).intValue();
                p3.l.b((Artist) this.f3870j, this.f3865e, this.f3866f, this.f3867g, this.f3868h, (C0127p) obj, C0103d.Z(this.f3869i | 1));
                break;
            default:
                ((Integer) obj2).intValue();
                p3.l.j((UserPlaylist) this.f3870j, this.f3865e, this.f3866f, this.f3867g, this.f3868h, (C0127p) obj, C0103d.Z(this.f3869i | 1));
                break;
        }
        return p064q2.y.f10150a;
    }
}
