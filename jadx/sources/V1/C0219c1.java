package V1;

import androidx.media3.session.MediaController;
import com.ar.music.app.data.Track;

/* JADX INFO: renamed from: V1.c1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0219c1 implements D2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S2 f4501e;

    public /* synthetic */ C0219c1(S2 s3, int i4) {
        this.f4500d = i4;
        this.f4501e = s3;
    }

    @Override // D2.a
    public final Object a() {
        Object value;
        Object value2;
        switch (this.f4500d) {
            case 0:
                this.f4501e.w(T2.SEARCH);
                break;
            case 1:
                S2 s3 = this.f4501e;
                s3.f4208I = "";
                s3.v();
                break;
            case 2:
                this.f4501e.w(T2.SEARCH);
                break;
            case 3:
                this.f4501e.W(true);
                break;
            case 4:
                this.f4501e.W(true);
                break;
            case 5:
                this.f4501e.w(T2.SEARCH);
                break;
            case 6:
                this.f4501e.T(true);
                break;
            case 7:
                this.f4501e.w(T2.SEARCH);
                break;
            case 8:
                this.f4501e.w(T2.SEARCH);
                break;
            case 9:
                this.f4501e.W(true);
                break;
            case 10:
                this.f4501e.W(true);
                break;
            case 11:
                this.f4501e.B();
                break;
            case 12:
                S2 s4 = this.f4501e;
                j4 j4Var = (j4) s4.f4227m.getValue();
                Track track = (Track) j4Var.f4700e.get(j4Var.E);
                if (track != null) {
                    s4.f4214O.remove(track.getId());
                    s4.s(track);
                }
                break;
            case 13:
                this.f4501e.l();
                break;
            case 14:
                this.f4501e.Q();
                break;
            case 15:
                this.f4501e.Q();
                break;
            case 16:
                S2 s5 = this.f4501e;
                j4 j4Var2 = (j4) s5.f4227m.getValue();
                Track track2 = (Track) j4Var2.f4700e.get(j4Var2.E);
                if (track2 != null) {
                    s5.f4214O.remove(track2.getId());
                    s5.s(track2);
                }
                break;
            case 17:
                this.f4501e.W(false);
                break;
            case 18:
                this.f4501e.W(false);
                break;
            case 19:
                T2.Q q4 = this.f4501e.f4227m;
                do {
                    value = q4.getValue();
                } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -8388609, 65535)));
                break;
            case 20:
                this.f4501e.W(false);
                break;
            case 21:
                this.f4501e.W(false);
                break;
            case 22:
                T2.Q q5 = this.f4501e.f4227m;
                do {
                    value2 = q5.getValue();
                } while (!q5.h(value2, j4.a((j4) value2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -134217729, 65535)));
                break;
            case 23:
                this.f4501e.X(false);
                break;
            case 24:
                this.f4501e.X(false);
                break;
            case 25:
                this.f4501e.C();
                break;
            case 26:
                this.f4501e.m();
                break;
            case 27:
                this.f4501e.B();
                break;
            case 28:
                S2 s6 = this.f4501e;
                MediaController mediaController = s6.f4235u;
                if (mediaController != null) {
                    boolean shuffleModeEnabled = mediaController.getShuffleModeEnabled();
                    boolean z3 = !shuffleModeEnabled;
                    mediaController.setShuffleModeEnabled(z3);
                    while (true) {
                        T2.Q q6 = s6.f4227m;
                        Object value3 = q6.getValue();
                        boolean z4 = z3;
                        if (q6.h(value3, j4.a((j4) value3, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, z4, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65527))) {
                            s6.G();
                            s6.Z(!shuffleModeEnabled ? "Shuffle on" : "Shuffle off", "default");
                        } else {
                            z3 = z4;
                        }
                    }
                }
                break;
            default:
                this.f4501e.L();
                break;
        }
        return p064q2.y.f10150a;
    }
}
