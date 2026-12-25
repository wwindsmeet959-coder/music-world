package V1;

import com.ar.music.app.data.Track;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class U0 implements D2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f4287e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S2 f4288f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f4289g;

    public /* synthetic */ U0(boolean z3, S2 s3, Object obj, int i4) {
        this.f4286d = i4;
        this.f4287e = z3;
        this.f4288f = s3;
        this.f4289g = obj;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f4286d) {
            case 0:
                boolean z3 = this.f4287e;
                S2 s3 = this.f4288f;
                if (z3) {
                    s3.f0();
                } else {
                    S2.g0(s3, ((Track) this.f4289g).getId());
                }
                break;
            case 1:
                boolean z4 = this.f4287e;
                S2 s4 = this.f4288f;
                if (z4) {
                    s4.f0();
                } else {
                    S2.g0(s4, ((Track) this.f4289g).getId());
                }
                break;
            case 2:
                boolean z5 = this.f4287e;
                S2 s5 = this.f4288f;
                if (z5) {
                    s5.C();
                } else {
                    S2.g0(s5, ((Track) this.f4289g).getId());
                }
                break;
            case 3:
                boolean z6 = this.f4287e;
                S2 s6 = this.f4288f;
                if (z6) {
                    s6.C();
                } else {
                    S2.g0(s6, ((Track) this.f4289g).getId());
                }
                break;
            default:
                boolean z7 = this.f4287e;
                S2 s7 = this.f4288f;
                List list = (List) this.f4289g;
                s7.getClass();
                if (z7) {
                    E2.l.e("trackIds", list);
                    if (!list.isEmpty()) {
                        s7.k0(new I1.b(6, p067r2.l.b0(list)));
                        s7.Z("Removed songs from Liked Songs", "default");
                    }
                } else {
                    E2.l.e("trackIds", list);
                    if (!list.isEmpty()) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list) {
                            if (!((j4) s7.f4227m.getValue()).f4699d.getLikedTrackIds().contains((String) obj)) {
                                arrayList.add(obj);
                            }
                        }
                        if (arrayList.isEmpty()) {
                            s7.Z("All songs already liked", "default");
                        } else {
                            s7.k0(new C0240g2(0, arrayList));
                            s7.Z("Added " + arrayList.size() + " " + (arrayList.size() == 1 ? "song" : "songs") + " to Liked Songs", "success");
                        }
                    }
                }
                break;
        }
        return p064q2.y.f10150a;
    }
}
