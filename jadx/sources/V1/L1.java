package V1;

import J.C0103d;
import J.C0127p;
import com.ar.music.app.data.LyricsDoc;
import com.ar.music.app.data.Track;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class L1 implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4019d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f4020e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f4021f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f4022g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f4023h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f4024i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f4025j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f4026k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ L1(Track track, LyricsDoc lyricsDoc, String str, j4 j4Var, S2 s3, boolean z3, int i4) {
        this.f4023h = track;
        this.f4024i = lyricsDoc;
        this.f4020e = str;
        this.f4025j = j4Var;
        this.f4026k = s3;
        this.f4021f = z3;
        this.f4022g = i4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f4019d) {
            case 0:
                ((Integer) obj2).getClass();
                int iZ = C0103d.Z(this.f4022g | 1);
                Track track = (Track) this.f4023h;
                S2 s3 = (S2) this.f4026k;
                boolean z3 = this.f4021f;
                p000a.a.K(track, (LyricsDoc) this.f4024i, this.f4020e, (j4) this.f4025j, s3, z3, (C0127p) obj, iZ);
                break;
            default:
                ((Integer) obj2).intValue();
                g4.a(this.f4020e, (String) this.f4023h, (String) this.f4024i, (String) this.f4025j, this.f4021f, (D2.a) this.f4026k, (C0127p) obj, C0103d.Z(this.f4022g | 1));
                break;
        }
        return p064q2.y.f10150a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ L1(String str, String str2, String str3, String str4, boolean z3, D2.a aVar, int i4) {
        this.f4020e = str;
        this.f4023h = str2;
        this.f4024i = str3;
        this.f4025j = str4;
        this.f4021f = z3;
        this.f4026k = aVar;
        this.f4022g = i4;
    }
}
