package V1;

import G1.C0082c;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.media3.session.MediaController;
import com.ar.music.app.data.MoodsKt;
import java.util.List;

/* JADX INFO: renamed from: V1.h3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0246h3 implements D2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S2 f4636e;

    public /* synthetic */ C0246h3(S2 s3, int i4) {
        this.f4635d = i4;
        this.f4636e = s3;
    }

    @Override // D2.a
    public final Object a() {
        Object value;
        String str;
        switch (this.f4635d) {
            case 0:
                this.f4636e.f0();
                break;
            case 1:
                this.f4636e.x();
                break;
            case 2:
                S2 s3 = this.f4636e;
                MediaController mediaController = s3.f4235u;
                if (mediaController != null) {
                    List listU = p067r2.m.u("off", TtmlNode.COMBINE_ALL, "one");
                    T2.Q q4 = s3.f4227m;
                    int iIndexOf = listU.indexOf(((j4) q4.getValue()).f4684K);
                    if (iIndexOf < 0) {
                        iIndexOf = 0;
                    }
                    String str2 = (String) listU.get((iIndexOf + 1) % listU.size());
                    mediaController.setRepeatMode(S2.P(str2));
                    do {
                        value = q4.getValue();
                    } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, str2, false, null, false, null, null, null, null, null, null, false, null, -1, 65519)));
                    s3.G();
                    if (E2.l.a(str2, TtmlNode.COMBINE_ALL)) {
                        str = "Repeat queue";
                    } else {
                        str = E2.l.a(str2, "one") ? "Repeat one" : "Repeat off";
                    }
                    s3.Z(str, "default");
                }
                break;
            case 3:
                this.f4636e.m();
                break;
            case 4:
                this.f4636e.f0();
                break;
            case 5:
                this.f4636e.x();
                break;
            case 6:
                this.f4636e.Q();
                break;
            case 7:
                this.f4636e.n0(new C0082c(13));
                break;
            case 8:
                this.f4636e.X(true);
                break;
            case 9:
                this.f4636e.X(false);
                break;
            case 10:
                S2 s4 = this.f4636e;
                j4 j4Var = (j4) s4.f4227m.getValue();
                if (j4Var.f4685L && !j4Var.f4687N) {
                    String str3 = j4Var.f4686M;
                    if (!MoodsKt.isMoodId(str3)) {
                        str3 = null;
                    }
                    if (str3 == null) {
                        str3 = "normal";
                    }
                    s4.r(s4.D, str3);
                }
                break;
            case 11:
                this.f4636e.T(true);
                break;
            case 12:
                this.f4636e.Y(true);
                break;
            case 13:
                this.f4636e.D(null);
                break;
            case 14:
                this.f4636e.D(null);
                break;
            case 15:
                this.f4636e.A(C1.f3757d);
                break;
            case 16:
                this.f4636e.A(C1.f3758e);
                break;
            case 17:
                this.f4636e.A(C1.f3757d);
                break;
            case 18:
                this.f4636e.T(true);
                break;
            case 19:
                this.f4636e.U(true);
                break;
            case 20:
                this.f4636e.A(C1.f3757d);
                break;
            case 21:
                this.f4636e.w(T2.SEARCH);
                break;
            case 22:
                this.f4636e.Y(true);
                break;
            case 23:
                C0082c c0082c = new C0082c(10);
                S2 s5 = this.f4636e;
                s5.k0(c0082c);
                s5.Z("Recent searches cleared", "default");
                break;
            case 24:
                C0082c c0082c2 = new C0082c(10);
                S2 s6 = this.f4636e;
                s6.k0(c0082c2);
                s6.Z("Recent searches cleared", "default");
                break;
            case 25:
                S2 s7 = this.f4636e;
                s7.R(((j4) s7.f4227m.getValue()).f4692S.f4353a);
                break;
            case 26:
                this.f4636e.T(true);
                break;
            case 27:
                this.f4636e.Y(false);
                break;
            case 28:
                this.f4636e.Y(false);
                break;
            default:
                this.f4636e.Y(false);
                break;
        }
        return p064q2.y.f10150a;
    }
}
