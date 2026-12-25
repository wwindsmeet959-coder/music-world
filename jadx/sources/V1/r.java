package V1;

import Q2.AbstractC0180y;
import com.ar.music.app.data.UserPlaylist;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements D2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4875d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S2 f4876e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ UserPlaylist f4877f;

    public /* synthetic */ r(S2 s3, UserPlaylist userPlaylist, int i4) {
        this.f4875d = i4;
        this.f4876e = s3;
        this.f4877f = userPlaylist;
    }

    @Override // D2.a
    public final Object a() {
        T2.Q q4;
        Object value;
        j4 j4Var;
        ArrayList arrayList;
        F0 f4;
        switch (this.f4875d) {
            case 0:
                this.f4876e.z("userPlaylist", this.f4877f.getId());
                break;
            case 1:
                this.f4876e.z("userPlaylist", this.f4877f.getId());
                break;
            default:
                String id = this.f4877f.getId();
                S2 s3 = this.f4876e;
                s3.getClass();
                E2.l.e("playlistId", id);
                do {
                    q4 = s3.f4227m;
                    value = q4.getValue();
                    j4Var = (j4) value;
                    List list = j4Var.f4701f;
                    arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (!E2.l.a(((UserPlaylist) obj).getId(), id)) {
                            arrayList.add(obj);
                        }
                    }
                    f4 = j4Var.f4709n;
                } while (!q4.h(value, j4.a(j4Var, null, false, null, null, arrayList, null, null, null, null, null, null, null, (E2.l.a(f4 != null ? f4.f3829a : null, "userPlaylist") && E2.l.a(f4.f3830b, id)) ? null : f4, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -8225, 65535)));
                AbstractC0180y.q(androidx.lifecycle.N.h(s3), null, null, new C0314v2(s3, id, null), 3);
                s3.Z("Playlist deleted", "default");
                s3.k();
                break;
        }
        return p064q2.y.f10150a;
    }
}
