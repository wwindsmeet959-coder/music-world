package V1;

import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.InterfaceC0124n0;
import com.ar.music.app.data.Settings;
import java.util.Arrays;
import java.util.List;
import p072t.AbstractC0785i;
import p072t.AbstractC0796u;
import p072t.C0782f;
import p072t.C0798w;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: loaded from: classes.dex */
public final class b4 implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4482d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Settings f4483e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S2 f4484f;

    public /* synthetic */ b4(Settings settings, S2 s3, int i4) {
        this.f4482d = i4;
        this.f4483e = settings;
        this.f4484f = s3;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f4482d) {
            case 0:
                C0127p c0127p = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p.C()) {
                    c0127p.Q();
                } else {
                    List listU = p067r2.m.u(new p064q2.i("light", "Light"), new p064q2.i("dark", "Dark"), new p064q2.i("system", "System"));
                    String theme = this.f4483e.getTheme();
                    c0127p.V(261075578);
                    S2 s3 = this.f4484f;
                    boolean zI = c0127p.i(s3);
                    Object objL = c0127p.L();
                    if (zI || objL == C0119l.f2024a) {
                        objL = new A(s3, 6);
                        c0127p.f0(objL);
                    }
                    c0127p.q(false);
                    g4.d(listU, theme, (D2.c) objL, c0127p, 6);
                }
                break;
            case 1:
                C0127p c0127p2 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p2.C()) {
                    c0127p2.Q();
                } else {
                    boolean reducedMotion = this.f4483e.getReducedMotion();
                    c0127p2.V(261085056);
                    S2 s4 = this.f4484f;
                    boolean zI2 = c0127p2.i(s4);
                    Object objL2 = c0127p2.L();
                    if (zI2 || objL2 == C0119l.f2024a) {
                        objL2 = new A(s4, 7);
                        c0127p2.f0(objL2);
                    }
                    c0127p2.q(false);
                    C0.n(reducedMotion, (D2.c) objL2, null, c0127p2, 0);
                }
                break;
            case 2:
                C0127p c0127p3 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p3.C()) {
                    c0127p3.Q();
                } else {
                    Settings settings = this.f4483e;
                    S2 s5 = this.f4484f;
                    g4.e("Theme", "Follows your system automatically when set to System.", R.f.b(1163465472, new b4(settings, s5, 0), c0127p3), c0127p3, 438);
                    g4.e("Reduce motion", "Disables liquid deformation, transitions and auto-playing motion for comfort.", R.f.b(838892393, new b4(settings, s5, 1), c0127p3), c0127p3, 438);
                }
                break;
            case 3:
                C0127p c0127p4 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p4.C()) {
                    c0127p4.Q();
                } else {
                    boolean launchAnimation = this.f4483e.getLaunchAnimation();
                    c0127p4.V(261104002);
                    S2 s6 = this.f4484f;
                    boolean zI3 = c0127p4.i(s6);
                    Object objL3 = c0127p4.L();
                    if (zI3 || objL3 == C0119l.f2024a) {
                        objL3 = new A(s6, 9);
                        c0127p4.f0(objL3);
                    }
                    c0127p4.q(false);
                    C0.n(launchAnimation, (D2.c) objL3, null, c0127p4, 0);
                }
                break;
            case 4:
                C0127p c0127p5 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p5.C()) {
                    c0127p5.Q();
                } else {
                    boolean launchSound = this.f4483e.getLaunchSound();
                    c0127p5.V(261114334);
                    S2 s7 = this.f4484f;
                    boolean zI4 = c0127p5.i(s7);
                    Object objL4 = c0127p5.L();
                    if (zI4 || objL4 == C0119l.f2024a) {
                        objL4 = new A(s7, 10);
                        c0127p5.f0(objL4);
                    }
                    c0127p5.q(false);
                    C0.n(launchSound, (D2.c) objL4, null, c0127p5, 0);
                }
                break;
            case 5:
                C0127p c0127p6 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p6.C()) {
                    c0127p6.Q();
                } else {
                    boolean reducedMotion2 = this.f4483e.getReducedMotion();
                    c0127p6.V(261124704);
                    S2 s8 = this.f4484f;
                    boolean zI5 = c0127p6.i(s8);
                    Object objL5 = c0127p6.L();
                    if (zI5 || objL5 == C0119l.f2024a) {
                        objL5 = new A(s8, 11);
                        c0127p6.f0(objL5);
                    }
                    c0127p6.q(false);
                    C0.n(reducedMotion2, (D2.c) objL5, null, c0127p6, 0);
                }
                break;
            case 6:
                C0127p c0127p7 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p7.C()) {
                    c0127p7.Q();
                } else {
                    Settings settings2 = this.f4483e;
                    S2 s9 = this.f4484f;
                    g4.e("Enable launch animation", "Play the launch take on every fresh app start from the launcher.", R.f.b(-1341177097, new b4(settings2, s9, 3), c0127p7), c0127p7, 438);
                    g4.e("Enable launch sound", "Play the soft glass-pop when the monogram settles. Requests transient audio focus and stays silent in silent/vibrate mode.", R.f.b(276706592, new b4(settings2, s9, 4), c0127p7), c0127p7, 438);
                    g4.e("Reduce motion", "The launch shows a static monogram with a short fade instead of the full take; in-app liquid motion and transitions are simplified.", R.f.b(1510770879, new b4(settings2, s9, 5), c0127p7), c0127p7, 438);
                    float launchDuration = settings2.getLaunchDuration();
                    String str = String.format("%.1f s", Arrays.copyOf(new Object[]{Float.valueOf(settings2.getLaunchDuration())}, 1));
                    K2.a aVar = new K2.a(1.5f, 4.0f);
                    c0127p7.V(1324218288);
                    boolean zI6 = c0127p7.i(s9);
                    Object objL6 = c0127p7.L();
                    if (zI6 || objL6 == C0119l.f2024a) {
                        objL6 = new A(s9, 8);
                        c0127p7.f0(objL6);
                    }
                    c0127p7.q(false);
                    g4.h("Launch duration", "How long the choreography runs before Home appears. Skip is available throughout.", launchDuration, str, aVar, (D2.c) objL6, c0127p7, 54, 0);
                    g4.e("Preview launch animation", "Replay the launch exactly as configured on top of the app.", R.f.b(-1550132130, new C0318w1(s9, 2), c0127p7), c0127p7, 438);
                }
                break;
            case 7:
                C0127p c0127p8 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p8.C()) {
                    c0127p8.Q();
                } else {
                    Settings settings3 = this.f4483e;
                    float glassIntensity = settings3.getGlassIntensity();
                    float f4 = 100;
                    String str2 = ((int) (settings3.getGlassIntensity() * f4)) + "%";
                    c0127p8.V(1324242618);
                    S2 s10 = this.f4484f;
                    boolean zI7 = c0127p8.i(s10);
                    Object objL7 = c0127p8.L();
                    J.W w3 = C0119l.f2024a;
                    if (zI7 || objL7 == w3) {
                        objL7 = new A(s10, 12);
                        c0127p8.f0(objL7);
                    }
                    c0127p8.q(false);
                    g4.h("Glass intensity", "Master strength of the optical layer across every surface.", glassIntensity, str2, null, (D2.c) objL7, c0127p8, 54, 16);
                    float frostIntensity = settings3.getFrostIntensity();
                    String str3 = ((int) (settings3.getFrostIntensity() * f4)) + "%";
                    c0127p8.V(1324249562);
                    boolean zI8 = c0127p8.i(s10);
                    Object objL8 = c0127p8.L();
                    if (zI8 || objL8 == w3) {
                        objL8 = new A(s10, 13);
                        c0127p8.f0(objL8);
                    }
                    c0127p8.q(false);
                    g4.h("Frosting", "Diffusion of the backdrop sampled through each pane.", frostIntensity, str3, null, (D2.c) objL8, c0127p8, 54, 16);
                    float refractionIntensity = settings3.getRefractionIntensity();
                    String str4 = ((int) (settings3.getRefractionIntensity() * f4)) + "%";
                    c0127p8.V(1324256799);
                    boolean zI9 = c0127p8.i(s10);
                    Object objL9 = c0127p8.L();
                    if (zI9 || objL9 == w3) {
                        objL9 = new A(s10, 14);
                        c0127p8.f0(objL9);
                    }
                    c0127p8.q(false);
                    g4.h("Refraction", "Lens-like bend and magnification at curved edges.", refractionIntensity, str4, null, (D2.c) objL9, c0127p8, 54, 16);
                    float reflectionIntensity = settings3.getReflectionIntensity();
                    String str5 = ((int) (settings3.getReflectionIntensity() * f4)) + "%";
                    c0127p8.V(1324264159);
                    boolean zI10 = c0127p8.i(s10);
                    Object objL10 = c0127p8.L();
                    if (zI10 || objL10 == w3) {
                        objL10 = new A(s10, 15);
                        c0127p8.f0(objL10);
                    }
                    c0127p8.q(false);
                    g4.h("Reflection", "Specular highlights, rim light and moving sheen.", reflectionIntensity, str5, null, (D2.c) objL10, c0127p8, 54, 16);
                    float thicknessIntensity = settings3.getThicknessIntensity();
                    String str6 = ((int) (settings3.getThicknessIntensity() * f4)) + "%";
                    c0127p8.V(1324271902);
                    boolean zI11 = c0127p8.i(s10);
                    Object objL11 = c0127p8.L();
                    if (zI11 || objL11 == w3) {
                        objL11 = new A(s10, 16);
                        c0127p8.f0(objL11);
                    }
                    c0127p8.q(false);
                    g4.h("Thickness", "Depth of the glass slab — bevel width, caustics and dispersion.", thicknessIntensity, str6, null, (D2.c) objL11, c0127p8, 54, 16);
                    float animationSpeed = settings3.getAnimationSpeed();
                    String str7 = String.format("%.2f×", Arrays.copyOf(new Object[]{Float.valueOf(settings3.getAnimationSpeed())}, 1));
                    K2.a aVar2 = new K2.a(0.5f, 2.0f);
                    c0127p8.V(1324279267);
                    boolean zI12 = c0127p8.i(s10);
                    Object objL12 = c0127p8.L();
                    if (zI12 || objL12 == w3) {
                        objL12 = new A(s10, 17);
                        c0127p8.f0(objL12);
                    }
                    c0127p8.q(false);
                    g4.h("Animation speed", "Tempo of springs, transitions and artwork effects.", animationSpeed, str7, aVar2, (D2.c) objL12, c0127p8, 54, 0);
                    float physicsSensitivity = settings3.getPhysicsSensitivity();
                    String str8 = ((int) (settings3.getPhysicsSensitivity() * f4)) + "%";
                    c0127p8.V(1324286940);
                    boolean zI13 = c0127p8.i(s10);
                    Object objL13 = c0127p8.L();
                    if (zI13 || objL13 == w3) {
                        objL13 = new A(s10, 18);
                        c0127p8.f0(objL13);
                    }
                    c0127p8.q(false);
                    g4.h("Physics sensitivity", "How strongly glass stretches toward your touch.", physicsSensitivity, str8, null, (D2.c) objL13, c0127p8, 54, 16);
                    V.q qVarR = androidx.compose.foundation.layout.a.r(androidx.compose.foundation.layout.a.h(V.n.f3688a, 1.0f), 0.0f, 4, 0.0f, 0.0f, 13);
                    p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.f10860b, V.b.f3670m, c0127p8, 6);
                    int i4 = c0127p8.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N = c0127p8.n();
                    V.q qVarD = V.a.d(c0127p8, qVarR);
                    InterfaceC0812k.f11355c.getClass();
                    C0810i c0810i = C0811j.f11347b;
                    c0127p8.Z();
                    if (c0127p8.f2058O) {
                        c0127p8.m(c0810i);
                    } else {
                        c0127p8.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p8, e0VarB);
                    C0103d.V(C0811j.f11350e, c0127p8, interfaceC0124n0N);
                    C0809h c0809h = C0811j.f11352g;
                    if (c0127p8.f2058O || !E2.l.a(c0127p8.L(), Integer.valueOf(i4))) {
                        p046m0.a.h(i4, c0127p8, i4, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p8, qVarD);
                    c0127p8.V(261214798);
                    boolean zI14 = c0127p8.i(s10);
                    Object objL14 = c0127p8.L();
                    if (zI14 || objL14 == w3) {
                        objL14 = new a4(s10, 3);
                        c0127p8.f0(objL14);
                    }
                    c0127p8.q(false);
                    C0.j("Reset glass", (D2.a) objL14, null, null, null, false, false, false, false, true, c0127p8, 805306374, 508);
                    c0127p8.q(true);
                }
                break;
            case 8:
                C0127p c0127p9 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p9.C()) {
                    c0127p9.Q();
                } else {
                    C0782f c0782fH = AbstractC0785i.h(8);
                    V.n nVar = V.n.f3688a;
                    C0798w c0798wA = AbstractC0796u.a(c0782fH, V.b.f3673p, c0127p9, 6);
                    int i5 = c0127p9.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N2 = c0127p9.n();
                    V.q qVarD2 = V.a.d(c0127p9, nVar);
                    InterfaceC0812k.f11355c.getClass();
                    C0810i c0810i2 = C0811j.f11347b;
                    c0127p9.Z();
                    if (c0127p9.f2058O) {
                        c0127p9.m(c0810i2);
                    } else {
                        c0127p9.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p9, c0798wA);
                    C0103d.V(C0811j.f11350e, c0127p9, interfaceC0124n0N2);
                    C0809h c0809h2 = C0811j.f11352g;
                    if (c0127p9.f2058O || !E2.l.a(c0127p9.L(), Integer.valueOf(i5))) {
                        p046m0.a.h(i5, c0127p9, i5, c0809h2);
                    }
                    C0103d.V(C0811j.f11349d, c0127p9, qVarD2);
                    c0127p9.V(261422430);
                    for (p064q2.i iVar : g4.f4618a) {
                        p064q2.o oVar = (p064q2.o) iVar.f10128d;
                        String str9 = (String) iVar.f10129e;
                        String str10 = (String) oVar.f10138d;
                        String str11 = (String) oVar.f10139e;
                        String str12 = (String) oVar.f10140f;
                        boolean zA = E2.l.a(this.f4483e.getLyricStyle(), str10);
                        c0127p9.V(524730786);
                        S2 s11 = this.f4484f;
                        boolean zI15 = c0127p9.i(s11) | c0127p9.g(str10);
                        Object objL15 = c0127p9.L();
                        if (zI15 || objL15 == C0119l.f2024a) {
                            objL15 = new P1(s11, str10, 3);
                            c0127p9.f0(objL15);
                        }
                        c0127p9.q(false);
                        g4.a(str10, str11, str12, str9, zA, (D2.a) objL15, c0127p9, 0);
                    }
                    c0127p9.q(false);
                    c0127p9.q(true);
                }
                break;
            case 9:
                C0127p c0127p10 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p10.C()) {
                    c0127p10.Q();
                } else {
                    boolean visualizer = this.f4483e.getVisualizer();
                    c0127p10.V(261513917);
                    S2 s12 = this.f4484f;
                    boolean zI16 = c0127p10.i(s12);
                    Object objL16 = c0127p10.L();
                    if (zI16 || objL16 == C0119l.f2024a) {
                        objL16 = new A(s12, 20);
                        c0127p10.f0(objL16);
                    }
                    c0127p10.q(false);
                    C0.n(visualizer, (D2.c) objL16, null, c0127p10, 0);
                }
                break;
            case 10:
                C0127p c0127p11 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p11.C()) {
                    c0127p11.Q();
                } else {
                    boolean gapless = this.f4483e.getGapless();
                    c0127p11.V(261521594);
                    S2 s13 = this.f4484f;
                    boolean zI17 = c0127p11.i(s13);
                    Object objL17 = c0127p11.L();
                    if (zI17 || objL17 == C0119l.f2024a) {
                        objL17 = new A(s13, 21);
                        c0127p11.f0(objL17);
                    }
                    c0127p11.q(false);
                    C0.n(gapless, (D2.c) objL17, null, c0127p11, 0);
                }
                break;
            case 11:
                C0127p c0127p12 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p12.C()) {
                    c0127p12.Q();
                } else {
                    float playbackSpeed = this.f4483e.getPlaybackSpeed();
                    c0127p12.V(261538711);
                    S2 s14 = this.f4484f;
                    boolean zI18 = c0127p12.i(s14);
                    Object objL18 = c0127p12.L();
                    if (zI18 || objL18 == C0119l.f2024a) {
                        objL18 = new A(s14, 22);
                        c0127p12.f0(objL18);
                    }
                    c0127p12.q(false);
                    g4.i(playbackSpeed, true, (D2.c) objL18, c0127p12, 48);
                }
                break;
            default:
                C0127p c0127p13 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p13.C()) {
                    c0127p13.Q();
                } else {
                    boolean equalizerEnabled = this.f4483e.getEqualizerEnabled();
                    c0127p13.V(261600803);
                    S2 s15 = this.f4484f;
                    boolean zI19 = c0127p13.i(s15);
                    Object objL19 = c0127p13.L();
                    if (zI19 || objL19 == C0119l.f2024a) {
                        objL19 = new A(s15, 24);
                        c0127p13.f0(objL19);
                    }
                    c0127p13.q(false);
                    C0.n(equalizerEnabled, (D2.c) objL19, null, c0127p13, 0);
                }
                break;
        }
        return p064q2.y.f10150a;
    }
}
