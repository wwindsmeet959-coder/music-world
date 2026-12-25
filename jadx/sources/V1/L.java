package V1;

import J.C0103d;
import J.C0127p;
import com.ar.music.app.data.Palette;
import com.ar.music.app.data.Track;
import java.util.List;
import p031i0.C0621f;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class L implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f4005e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f4006f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f4007g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f4008h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f4009i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ L(Track track, j4 j4Var, S2 s3, Object obj, int i4, int i5) {
        this.f4004d = i5;
        this.f4005e = track;
        this.f4008h = j4Var;
        this.f4009i = s3;
        this.f4006f = obj;
        this.f4007g = i4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f4004d) {
            case 0:
                ((Integer) obj2).getClass();
                int iZ = C0103d.Z(this.f4007g | 1);
                V.q qVar = (V.q) this.f4006f;
                String str = (String) this.f4008h;
                p046m0.d.e((String) this.f4005e, (Palette) this.f4009i, qVar, str, (C0127p) obj, iZ);
                break;
            case 1:
                ((Integer) obj2).getClass();
                E1.b.g((Track) this.f4008h, (String) this.f4005e, (V.q) this.f4006f, (D2.a) this.f4009i, (C0127p) obj, C0103d.Z(this.f4007g | 1));
                break;
            case 2:
                ((Integer) obj2).intValue();
                B1.f((Track) this.f4005e, (j4) this.f4008h, (S2) this.f4009i, (List) this.f4006f, (C0127p) obj, C0103d.Z(this.f4007g | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iZ2 = C0103d.Z(this.f4007g | 1);
                Track track = (Track) this.f4005e;
                S2 s3 = (S2) this.f4009i;
                V.q qVar2 = (V.q) this.f4006f;
                p046m0.d.b(track, (j4) this.f4008h, s3, qVar2, (C0127p) obj, iZ2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iZ3 = C0103d.Z(this.f4007g | 1);
                C0621f c0621f = (C0621f) this.f4009i;
                String str2 = (String) this.f4005e;
                R.a aVar = (R.a) this.f4006f;
                g4.g(c0621f, str2, (String) this.f4008h, aVar, (C0127p) obj, iZ3);
                break;
        }
        return p064q2.y.f10150a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ L(Track track, String str, V.q qVar, D2.a aVar, int i4) {
        this.f4004d = 1;
        this.f4008h = track;
        this.f4005e = str;
        this.f4006f = qVar;
        this.f4009i = aVar;
        this.f4007g = i4;
    }

    public /* synthetic */ L(C0621f c0621f, String str, String str2, R.a aVar, int i4) {
        this.f4004d = 4;
        this.f4009i = c0621f;
        this.f4005e = str;
        this.f4008h = str2;
        this.f4006f = aVar;
        this.f4007g = i4;
    }

    public /* synthetic */ L(String str, Palette palette, V.q qVar, String str2, int i4) {
        this.f4004d = 0;
        this.f4005e = str;
        this.f4009i = palette;
        this.f4006f = qVar;
        this.f4008h = str2;
        this.f4007g = i4;
    }
}
