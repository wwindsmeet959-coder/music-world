package V1;

import J.C0119l;
import J.C0127p;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import p031i0.C0621f;

/* JADX INFO: renamed from: V1.w1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0318w1 implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S2 f4996e;

    public /* synthetic */ C0318w1(S2 s3, int i4) {
        this.f4995d = i4;
        this.f4996e = s3;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f4995d) {
            case 0:
                C0127p c0127p = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p.C()) {
                    c0127p.Q();
                } else {
                    c0127p.V(-583167086);
                    S2 s3 = this.f4996e;
                    boolean zI = c0127p.i(s3);
                    Object objL = c0127p.L();
                    if (zI || objL == C0119l.f2024a) {
                        objL = new C0219c1(s3, 9);
                        c0127p.f0(objL);
                    }
                    c0127p.q(false);
                    C0.j("New playlist", (D2.a) objL, null, p3.l.D(), null, false, false, false, false, C0.w(c0127p), c0127p, 6, 500);
                }
                break;
            case 1:
                C0127p c0127p2 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p2.C()) {
                    c0127p2.Q();
                } else if (!C0.w(c0127p2)) {
                    c0127p2.V(-320497765);
                    S2 s4 = this.f4996e;
                    boolean zI2 = c0127p2.i(s4);
                    Object objL2 = c0127p2.L();
                    if (zI2 || objL2 == C0119l.f2024a) {
                        objL2 = new C0246h3(s4, 12);
                        c0127p2.f0(objL2);
                    }
                    c0127p2.q(false);
                    C0.j("Open settings", (D2.a) objL2, null, p046m0.d.V(), null, false, false, false, false, false, c0127p2, 6, AnalyticsListener.EVENT_AUDIO_DECODER_RELEASED);
                }
                break;
            case 2:
                C0127p c0127p3 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p3.C()) {
                    c0127p3.Q();
                } else {
                    c0127p3.V(261145993);
                    S2 s5 = this.f4996e;
                    boolean zI3 = c0127p3.i(s5);
                    Object objL3 = c0127p3.L();
                    if (zI3 || objL3 == C0119l.f2024a) {
                        objL3 = new a4(s5, 2);
                        c0127p3.f0(objL3);
                    }
                    c0127p3.q(false);
                    C0.j("Preview", (D2.a) objL3, null, p000a.a.n0(), null, false, false, false, false, true, c0127p3, 805306374, 500);
                }
                break;
            case 3:
                C0127p c0127p4 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p4.C()) {
                    c0127p4.Q();
                } else {
                    C0621f c0621fC = p3.d.C();
                    V.q qVarA = androidx.compose.ui.platform.a.a(V.n.f3688a, "open-about");
                    c0127p4.V(261678892);
                    S2 s6 = this.f4996e;
                    boolean zI4 = c0127p4.i(s6);
                    Object objL4 = c0127p4.L();
                    if (zI4 || objL4 == C0119l.f2024a) {
                        objL4 = new a4(s6, 9);
                        c0127p4.f0(objL4);
                    }
                    c0127p4.q(false);
                    C0.j("Open", (D2.a) objL4, qVarA, c0621fC, null, false, false, false, false, true, c0127p4, 805306758, 496);
                }
                break;
            case 4:
                C0127p c0127p5 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p5.C()) {
                    c0127p5.Q();
                } else {
                    C0621f c0621fR = p046m0.d.R();
                    V.q qVarA2 = androidx.compose.ui.platform.a.a(V.n.f3688a, "open-guide");
                    c0127p5.V(261690316);
                    S2 s7 = this.f4996e;
                    boolean zI5 = c0127p5.i(s7);
                    Object objL5 = c0127p5.L();
                    if (zI5 || objL5 == C0119l.f2024a) {
                        objL5 = new a4(s7, 10);
                        c0127p5.f0(objL5);
                    }
                    c0127p5.q(false);
                    C0.j("Open guide", (D2.a) objL5, qVarA2, c0621fR, null, false, false, false, false, true, c0127p5, 805306758, 496);
                }
                break;
            default:
                C0127p c0127p6 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p6.C()) {
                    c0127p6.Q();
                } else {
                    S2 s8 = this.f4996e;
                    g4.e("About the Creator", "The story, vision and message from Nishant, founder and creator of AR MUSIC.", R.f.b(-1595774402, new C0318w1(s8, 3), c0127p6), c0127p6, 438);
                    g4.e("Help & Guide", "Getting started, playback, library, lyrics, personalization, customization, troubleshooting and privacy.", R.f.b(22109287, new C0318w1(s8, 4), c0127p6), c0127p6, 438);
                }
                break;
        }
        return p064q2.y.f10150a;
    }
}
