package V1;

import G1.C0082c;
import com.ar.music.app.data.Settings;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a4 implements D2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S2 f4461e;

    public /* synthetic */ a4(S2 s3, int i4) {
        this.f4460d = i4;
        this.f4461e = s3;
    }

    @Override // D2.a
    public final Object a() {
        Object value;
        j4 j4Var;
        Object value2;
        j4 j4Var2;
        switch (this.f4460d) {
            case 0:
                C0082c c0082c = new C0082c(9);
                S2 s3 = this.f4461e;
                s3.n0(c0082c);
                s3.Z("All settings restored to defaults", "default");
                break;
            case 1:
                this.f4461e.Y(false);
                break;
            case 2:
                T2.Q q4 = this.f4461e.f4227m;
                if (((j4) q4.getValue()).f4721z) {
                    do {
                        value2 = q4.getValue();
                        j4Var2 = (j4) value2;
                    } while (!q4.h(value2, j4.a(j4Var2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, j4Var2.f4676A + 1, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -67108865, 65535)));
                } else {
                    do {
                        value = q4.getValue();
                        j4Var = (j4) value;
                    } while (!q4.h(value, j4.a(j4Var, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, true, j4Var.f4676A + 1, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -100663297, 65535)));
                }
                break;
            case 3:
                C0082c c0082c2 = new C0082c(8);
                S2 s4 = this.f4461e;
                s4.n0(c0082c2);
                s4.Z("Glass controls reset to defaults", "default");
                break;
            case 4:
                this.f4461e.n0(new C0082c(13));
                break;
            case 5:
                this.f4461e.i0(Settings.Companion.getEQ_FLAT());
                break;
            case 6:
                this.f4461e.i0(Settings.Companion.getEQ_WARM());
                break;
            case 7:
                this.f4461e.i0(Settings.Companion.getEQ_BRIGHT());
                break;
            case 8:
                this.f4461e.i0(Settings.Companion.getEQ_BASS());
                break;
            case 9:
                this.f4461e.T(true);
                break;
            default:
                this.f4461e.U(true);
                break;
        }
        return p064q2.y.f10150a;
    }
}
