package V1;

import com.ar.music.app.data.Track;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class U implements D2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S2 f4284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f4285f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ U(S2 s3, List list, int i4) {
        this.f4283d = i4;
        this.f4284e = s3;
        this.f4285f = list;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f4283d) {
            case 0:
                List list = this.f4285f;
                if (!list.isEmpty()) {
                    this.f4284e.h0((String) p067r2.l.H(list), list);
                }
                break;
            case 1:
                List list2 = this.f4285f;
                this.f4284e.h0((String) p067r2.l.H(list2), list2);
                break;
            case 2:
                List list3 = this.f4285f;
                this.f4284e.h0((String) p067r2.l.H(list3), list3);
                break;
            case 3:
                List list4 = this.f4285f;
                if (!list4.isEmpty()) {
                    this.f4284e.K((String) p067r2.l.H(list4), list4);
                }
                break;
            case 4:
                this.f4284e.J(this.f4285f);
                break;
            case 5:
                List list5 = this.f4285f;
                if (!list5.isEmpty()) {
                    this.f4284e.K((String) p067r2.l.H(list5), list5);
                }
                break;
            case 6:
                this.f4284e.J(this.f4285f);
                break;
            case 7:
                List list6 = this.f4285f;
                if (!list6.isEmpty()) {
                    this.f4284e.K((String) p067r2.l.H(list6), list6);
                }
                break;
            case 8:
                this.f4284e.J(this.f4285f);
                break;
            case 9:
                this.f4284e.I(((Track) p067r2.l.H(this.f4285f)).getId(), null);
                break;
            case 10:
                List list7 = this.f4285f;
                if (!list7.isEmpty()) {
                    this.f4284e.K((String) p067r2.l.H(list7), list7);
                }
                break;
            default:
                this.f4284e.J(this.f4285f);
                break;
        }
        return p064q2.y.f10150a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ U(List list, S2 s3, int i4) {
        this.f4283d = i4;
        this.f4285f = list;
        this.f4284e = s3;
    }
}
