package R2;

import A.G;
import E2.l;
import E2.w;
import I0.C0091h;
import I0.E;
import J.C0110g0;
import J.InterfaceC0102c0;
import J.J;
import J.X0;
import T2.Q;
import V1.A;
import V1.I;
import V1.M;
import V1.N;
import V1.S2;
import V1.j4;
import android.app.Activity;
import android.view.Display;
import android.view.ViewTreeObserver;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.ts.PsExtractor;
import androidx.media3.session.MediaUtils;
import com.ar.music.app.data.Settings;
import com.ar.music.app.data.remote.YtMusicClient;
import com.google.common.util.concurrent.u;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import p005b0.f;
import p009c0.AbstractC0514p;
import p009c0.C;
import p009c0.C0507i;
import p009c0.C0518u;
import p015e0.g;
import p064q2.k;
import p064q2.y;
import p067r2.m;
import p090y.Y;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements D2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3033d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3034e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f3035f;

    public /* synthetic */ c(Object obj, Object obj2, int i4) {
        this.f3033d = i4;
        this.f3034e = obj;
        this.f3035f = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0a2d A[PHI: r0 r1 r8 r9 r16
      0x0a2d: PHI (r0v21 V1.I) = (r0v7 V1.I), (r0v11 V1.I), (r0v22 V1.I) binds: [B:51:0x0eda, B:48:0x0a58, B:44:0x0a2b] A[DONT_GENERATE, DONT_INLINE]
      0x0a2d: PHI (r1v41 float) = (r1v6 float), (r1v15 float), (r1v42 float) binds: [B:51:0x0eda, B:48:0x0a58, B:44:0x0a2b] A[DONT_GENERATE, DONT_INLINE]
      0x0a2d: PHI (r8v35 float) = (r8v7 float), (r8v24 float), (r8v36 float) binds: [B:51:0x0eda, B:48:0x0a58, B:44:0x0a2b] A[DONT_GENERATE, DONT_INLINE]
      0x0a2d: PHI (r9v26 float) = (r9v8 float), (r9v15 float), (r9v27 float) binds: [B:51:0x0eda, B:48:0x0a58, B:44:0x0a2b] A[DONT_GENERATE, DONT_INLINE]
      0x0a2d: PHI (r16v8 e0.d) = (r16v6 e0.d), (r16v7 e0.d), (r16v9 e0.d) binds: [B:51:0x0eda, B:48:0x0a58, B:44:0x0a2b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:92:0x1151 A[PHI: r0 r1 r8 r12 r13 r16
      0x1151: PHI (r0v51 V1.I) = (r0v2 V1.I), (r0v3 V1.I), (r0v4 V1.I), (r0v5 V1.I), (r0v6 V1.I), (r0v21 V1.I), (r0v48 V1.I), (r0v49 V1.I), (r0v52 V1.I) binds: [B:91:0x114f, B:87:0x1124, B:83:0x10fa, B:79:0x10cf, B:75:0x10a5, B:45:0x0a2d, B:19:0x071d, B:15:0x040c, B:4:0x00ce] A[DONT_GENERATE, DONT_INLINE]
      0x1151: PHI (r1v113 float) = 
      (r1v1 float)
      (r1v2 float)
      (r1v3 float)
      (r1v4 float)
      (r1v5 float)
      (r1v41 float)
      (r1v80 float)
      (r1v96 float)
      (r1v114 float)
     binds: [B:91:0x114f, B:87:0x1124, B:83:0x10fa, B:79:0x10cf, B:75:0x10a5, B:45:0x0a2d, B:19:0x071d, B:15:0x040c, B:4:0x00ce] A[DONT_GENERATE, DONT_INLINE]
      0x1151: PHI (r8v74 float) = 
      (r8v2 float)
      (r8v3 float)
      (r8v4 float)
      (r8v5 float)
      (r8v6 float)
      (r8v35 float)
      (r8v48 float)
      (r8v62 float)
      (r8v75 float)
     binds: [B:91:0x114f, B:87:0x1124, B:83:0x10fa, B:79:0x10cf, B:75:0x10a5, B:45:0x0a2d, B:19:0x071d, B:15:0x040c, B:4:0x00ce] A[DONT_GENERATE, DONT_INLINE]
      0x1151: PHI (r12v29 float) = 
      (r12v1 float)
      (r12v2 float)
      (r12v3 float)
      (r12v4 float)
      (r12v5 float)
      (r12v14 float)
      (r12v21 float)
      (r12v27 float)
      (r12v30 float)
     binds: [B:91:0x114f, B:87:0x1124, B:83:0x10fa, B:79:0x10cf, B:75:0x10a5, B:45:0x0a2d, B:19:0x071d, B:15:0x040c, B:4:0x00ce] A[DONT_GENERATE, DONT_INLINE]
      0x1151: PHI (r13v20 float) = 
      (r13v0 float)
      (r13v0 float)
      (r13v0 float)
      (r13v0 float)
      (r13v0 float)
      (r13v0 float)
      (r13v0 float)
      (r13v14 float)
      (r13v0 float)
     binds: [B:91:0x114f, B:87:0x1124, B:83:0x10fa, B:79:0x10cf, B:75:0x10a5, B:45:0x0a2d, B:19:0x071d, B:15:0x040c, B:4:0x00ce] A[DONT_GENERATE, DONT_INLINE]
      0x1151: PHI (r16v24 e0.d) = 
      (r16v1 e0.d)
      (r16v2 e0.d)
      (r16v3 e0.d)
      (r16v4 e0.d)
      (r16v5 e0.d)
      (r16v8 e0.d)
      (r16v15 e0.d)
      (r16v17 e0.d)
      (r16v25 e0.d)
     binds: [B:91:0x114f, B:87:0x1124, B:83:0x10fa, B:79:0x10cf, B:75:0x10a5, B:45:0x0a2d, B:19:0x071d, B:15:0x040c, B:4:0x00ce] A[DONT_GENERATE, DONT_INLINE]] */
    private final Object d(Object obj) throws Throwable {
        p015e0.d dVar;
        I i4;
        float f4;
        float f5;
        float f6;
        float f7;
        long j4;
        C0091h c0091h;
        char c4;
        long jC;
        C0091h c0091h2;
        float f8;
        long jC2;
        p015e0.d dVar2 = (p015e0.d) obj;
        l.e("$this$Canvas", dVar2);
        float fMin = Math.min(f.e(dVar2.b()), f.b(dVar2.b()));
        float fE = f.e(dVar2.b());
        float fB = f.b(dVar2.b());
        float f9 = (fE - fMin) / 2.0f;
        float f10 = (fB - fMin) / 2.0f;
        String str = (String) this.f3034e;
        int iHashCode = str.hashCode();
        Float fValueOf = Float.valueOf(0.46f);
        Float fValueOf2 = Float.valueOf(0.84f);
        Float fValueOf3 = Float.valueOf(0.14f);
        Float fValueOf4 = Float.valueOf(0.075f);
        Float fValueOf5 = Float.valueOf(0.07f);
        Float fValueOf6 = Float.valueOf(0.92f);
        Float fValueOf7 = Float.valueOf(0.004f);
        Float fValueOf8 = Float.valueOf(0.62f);
        Float fValueOf9 = Float.valueOf(0.3f);
        Float fValueOf10 = Float.valueOf(1.0f);
        Float fValueOf11 = Float.valueOf(0.82f);
        Float fValueOf12 = Float.valueOf(0.25f);
        Float fValueOf13 = Float.valueOf(0.1f);
        Float fValueOf14 = Float.valueOf(0.8f);
        Float fValueOf15 = Float.valueOf(0.5f);
        I i5 = (I) this.f3035f;
        switch (iHashCode) {
            case -930826704:
                dVar = dVar2;
                i4 = i5;
                f4 = fE;
                f5 = fB;
                f6 = f9;
                if (str.equals("ripple")) {
                    p046m0.d.D(dVar, i4, new N(f6, fMin, 17), new N(f10, fMin, 18), new M(fMin, 10), f4, f5);
                } else {
                    p046m0.d.y(dVar, i4, new N(f6, fMin, 15), new N(f10, fMin, 16), new M(fMin, 8), f4, f5);
                }
                return y.f10150a;
            case -323501548:
                dVar = dVar2;
                i4 = i5;
                f4 = fE;
                f5 = fB;
                f6 = f9;
                if (str.equals("monolith")) {
                    p046m0.d.B(dVar, i4, new N(f6, fMin, 11), new N(f10, fMin, 12), new M(fMin, 6), f4, f5);
                } else {
                    p046m0.d.y(dVar, i4, new N(f6, fMin, 15), new N(f10, fMin, 16), new M(fMin, 8), f4, f5);
                }
                return y.f10150a;
            case 3148801:
                dVar = dVar2;
                i4 = i5;
                f4 = fE;
                f5 = fB;
                f6 = f9;
                if (str.equals("fold")) {
                    p046m0.d.z(dVar, i4, new N(f6, fMin, 4), new N(f10, fMin, 6), new M(fMin, 3), f4, f5);
                } else {
                    p046m0.d.y(dVar, i4, new N(f6, fMin, 15), new N(f10, fMin, 16), new M(fMin, 8), f4, f5);
                }
                return y.f10150a;
            case 3559862:
                dVar = dVar2;
                i4 = i5;
                f4 = fE;
                f5 = fB;
                f6 = f9;
                if (str.equals("tide")) {
                    p046m0.d.E(dVar, i4, new N(f6, fMin, 2), new N(f10, fMin, 3), new M(fMin, 2), f4, f5);
                } else {
                    p046m0.d.y(dVar, i4, new N(f6, fMin, 15), new N(f10, fMin, 16), new M(fMin, 8), f4, f5);
                }
                return y.f10150a;
            case 3615762:
                dVar = dVar2;
                i4 = i5;
                f4 = fE;
                f5 = fB;
                f6 = f9;
                if (str.equals("veil")) {
                    p046m0.d.H(dVar, i4, new N(f6, fMin, 0), new N(f10, fMin, 1), new M(fMin, 1), f4, f5);
                } else {
                    p046m0.d.y(dVar, i4, new N(f6, fMin, 15), new N(f10, fMin, 16), new M(fMin, 8), f4, f5);
                }
                return y.f10150a;
            case 93832707:
                dVar = dVar2;
                i4 = i5;
                f4 = fE;
                f5 = fB;
                f7 = f9;
                if (str.equals("bloom")) {
                    M m4 = new M(fMin, 0);
                    Float f11 = fValueOf;
                    int i6 = 8;
                    p015e0.d.N(dVar, i4.f3907a, 0L, p3.d.m(f4, f5), 122);
                    p046m0.d.e0(dVar, (0.5f * fMin) + f7, (0.5f * fMin) + f10, ((Number) m4.invoke(Float.valueOf(0.6f))).floatValue(), i4.f3909c, 0.85f);
                    float f12 = (0.5f * fMin) + f7;
                    float f13 = (0.5f * fMin) + f10;
                    int i7 = 0;
                    while (i7 < i6) {
                        float f14 = i7 * 45.0f;
                        long jP = p000a.a.P(f12, f13);
                        C0091h c0091hI = dVar.I();
                        long jO = c0091hI.o();
                        c0091hI.j().n();
                        try {
                            ((G) c0091hI.f1744e).w(f14, jP);
                            if (i7 % 2 == 0) {
                                jC = C0518u.c(0.86f, i4.f3910d);
                                c4 = 47186;
                            } else {
                                c4 = 47186;
                                jC = C0518u.c(0.62f, i4.f3911e);
                            }
                            Float f15 = f11;
                            int i8 = i6;
                            try {
                                dVar.g(jC, p000a.a.P(f12 - ((Number) m4.invoke(Float.valueOf(0.085f))).floatValue(), f13 - ((Number) m4.invoke(Float.valueOf(0.37f))).floatValue()), p3.d.m(((Number) m4.invoke(Float.valueOf(0.17f))).floatValue(), ((Number) m4.invoke(Float.valueOf(0.33f))).floatValue()), 1.0f, p015e0.f.f7684b, null, 3);
                                c0091hI.j().l();
                                c0091hI.z(jO);
                                i7++;
                                i6 = i8;
                                f11 = f15;
                            } catch (Throwable th) {
                                th = th;
                                c0091h = c0091hI;
                                j4 = jO;
                                p046m0.a.j(c0091h, j4);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            j4 = jO;
                            c0091h = c0091hI;
                        }
                    }
                    Float f16 = f11;
                    dVar.h0(i4.f3912f, ((Number) m4.invoke(fValueOf4)).floatValue(), (120 & 4) != 0 ? dVar.W() : p000a.a.P(f12, f13), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? p015e0.f.f7684b : null, null, 3);
                    dVar.h0(i4.f3907a, ((Number) m4.invoke(Float.valueOf(0.032f))).floatValue(), (120 & 4) != 0 ? dVar.W() : p000a.a.P(f12, f13), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? p015e0.f.f7684b : null, null, 3);
                    for (int i9 = 0; i9 < 12; i9++) {
                        double d4 = ((double) i9) * 0.5235987755982988d;
                        dVar.h0(C0518u.c(0.35f, i4.f3912f), ((Number) m4.invoke(Float.valueOf(0.008f))).floatValue(), (120 & 4) != 0 ? dVar.W() : p000a.a.P((((Number) m4.invoke(f16)).floatValue() * ((float) Math.cos(d4))) + f12, (((Number) m4.invoke(f16)).floatValue() * ((float) Math.sin(d4))) + f13), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? p015e0.f.f7684b : null, null, 3);
                    }
                } else {
                    f6 = f7;
                    p046m0.d.y(dVar, i4, new N(f6, fMin, 15), new N(f10, fMin, 16), new M(fMin, 8), f4, f5);
                }
                return y.f10150a;
            case 106004554:
                dVar = dVar2;
                i4 = i5;
                f4 = fE;
                f5 = fB;
                f7 = f9;
                if (str.equals("orbit")) {
                    N n4 = new N(f7, fMin, 5);
                    N n5 = new N(f10, fMin, 13);
                    M m5 = new M(fMin, 9);
                    long j5 = i4.f3908b;
                    long jM = p3.d.m(f4, f5);
                    p015e0.d.b0(dVar, new C(m.u(new C0518u(j5), new C0518u(i4.f3909c), new C0518u(j5)), null, 0L, p000a.a.P(f.e(jM), f.b(jM)), 0), 0L, jM, 0.0f, null, 122);
                    p046m0.d.e0(dVar, ((Number) n4.invoke(Float.valueOf(0.78f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.18f))).floatValue(), ((Number) m5.invoke(Float.valueOf(0.42f))).floatValue(), i4.f3911e, 0.9f);
                    long j6 = i4.f3907a;
                    dVar.h0(C0518u.c(0.28f, j6), ((Number) m5.invoke(Float.valueOf(0.353f))).floatValue(), (120 & 4) != 0 ? dVar.W() : p000a.a.P(((Number) n4.invoke(Float.valueOf(0.5f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.53f))).floatValue()), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? p015e0.f.f7684b : new g(0, 0, ((Number) m5.invoke(Float.valueOf(0.006f))).floatValue(), 0.0f, 30), null, 3);
                    dVar.h0(C0518u.c(0.92f, i4.f3912f), ((Number) m5.invoke(Float.valueOf(0.277f))).floatValue(), (120 & 4) != 0 ? dVar.W() : p000a.a.P(((Number) n4.invoke(Float.valueOf(0.5f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.53f))).floatValue()), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? p015e0.f.f7684b : new g(0, 0, ((Number) m5.invoke(Float.valueOf(0.05f))).floatValue(), 0.0f, 30), null, 3);
                    dVar.h0(i4.f3910d, ((Number) m5.invoke(Float.valueOf(0.193f))).floatValue(), (120 & 4) != 0 ? dVar.W() : p000a.a.P(((Number) n4.invoke(Float.valueOf(0.553f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.49f))).floatValue()), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? p015e0.f.f7684b : null, null, 3);
                    p046m0.d.e0(dVar, ((Number) n4.invoke(Float.valueOf(0.553f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.49f))).floatValue(), ((Number) m5.invoke(Float.valueOf(0.24f))).floatValue(), i4.f3911e, 0.42f);
                    dVar.h0(i4.f3912f, ((Number) m5.invoke(Float.valueOf(0.063f))).floatValue(), (120 & 4) != 0 ? dVar.W() : p000a.a.P(((Number) n4.invoke(Float.valueOf(0.61f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.437f))).floatValue()), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? p015e0.f.f7684b : null, null, 3);
                    C0507i c0507iH = AbstractC0514p.h();
                    c0507iH.g(((Number) n4.invoke(Float.valueOf(0.03f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.833f))).floatValue());
                    c0507iH.d(((Number) n4.invoke(Float.valueOf(0.25f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.717f))).floatValue(), ((Number) n4.invoke(Float.valueOf(0.72f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.933f))).floatValue(), ((Number) n4.invoke(Float.valueOf(1.0f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.73f))).floatValue());
                    p015e0.d.n(dVar, c0507iH, C0518u.c(0.55f, j6), new g(0, 0, ((Number) m5.invoke(Float.valueOf(0.006f))).floatValue(), 0.0f, 30), 52);
                    C0507i c0507iH2 = AbstractC0514p.h();
                    c0507iH2.g(((Number) n4.invoke(Float.valueOf(0.0f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.88f))).floatValue());
                    c0507iH2.d(((Number) n4.invoke(Float.valueOf(0.28f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.763f))).floatValue(), ((Number) n4.invoke(Float.valueOf(0.7f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.975f))).floatValue(), ((Number) n4.invoke(Float.valueOf(1.0f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.787f))).floatValue());
                    p015e0.d.n(dVar, c0507iH2, C0518u.c(0.35f, j6), new g(0, 0, ((Number) m5.invoke(Float.valueOf(0.003f))).floatValue(), 0.0f, 30), 52);
                    dVar.h0(i4.f3907a, ((Number) m5.invoke(Float.valueOf(0.02f))).floatValue(), (120 & 4) != 0 ? dVar.W() : p000a.a.P(((Number) n4.invoke(Float.valueOf(0.14f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.187f))).floatValue()), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? p015e0.f.f7684b : null, null, 3);
                    float fFloatValue = ((Number) n4.invoke(Float.valueOf(0.83f))).floatValue();
                    float fFloatValue2 = ((Number) n5.invoke(Float.valueOf(0.82f))).floatValue();
                    float fFloatValue3 = ((Number) m5.invoke(Float.valueOf(0.04f))).floatValue();
                    dVar.r(C0518u.c(0.7f, j6), p000a.a.P(fFloatValue - fFloatValue3, fFloatValue2), p000a.a.P(fFloatValue + fFloatValue3, fFloatValue2), ((Number) m5.invoke(Float.valueOf(0.005f))).floatValue(), (496 & 16) != 0 ? 0 : 1, 1.0f, null, 3);
                    dVar.r(C0518u.c(0.7f, j6), p000a.a.P(fFloatValue, fFloatValue2 - fFloatValue3), p000a.a.P(fFloatValue, fFloatValue2 + fFloatValue3), ((Number) m5.invoke(Float.valueOf(0.005f))).floatValue(), (496 & 16) != 0 ? 0 : 1, 1.0f, null, 3);
                } else {
                    f6 = f7;
                    p046m0.d.y(dVar, i4, new N(f6, fMin, 15), new N(f10, fMin, 16), new M(fMin, 8), f4, f5);
                }
                return y.f10150a;
            case 106434956:
                dVar = dVar2;
                i4 = i5;
                f4 = fE;
                f5 = fB;
                f7 = f9;
                if (str.equals("paper")) {
                    p046m0.d.C(dVar, i4, new N(f7, fMin, 7), new N(f10, fMin, 8), new M(fMin, 4), f4, f5);
                } else {
                    f6 = f7;
                    p046m0.d.y(dVar, i4, new N(f6, fMin, 15), new N(f10, fMin, 16), new M(fMin, 8), f4, f5);
                }
                return y.f10150a;
            case 109618625:
                Float f17 = fValueOf6;
                float f18 = 0.35f;
                I i10 = i5;
                Float f19 = fValueOf3;
                if (str.equals("solar")) {
                    Float f20 = fValueOf9;
                    N n6 = new N(f9, fMin, 9);
                    N n7 = new N(f10, fMin, 10);
                    M m6 = new M(fMin, 5);
                    long j7 = i10.f3907a;
                    long jM2 = p3.d.m(fE, fB);
                    Float f21 = fValueOf2;
                    N n8 = n7;
                    p015e0.d.N(dVar2, j7, 0L, jM2, 122);
                    N n9 = n6;
                    p046m0.d.e0(dVar2, ((Number) n9.invoke(fValueOf15)).floatValue(), ((Number) n8.invoke(fValueOf)).floatValue(), ((Number) m6.invoke(fValueOf8)).floatValue(), i10.f3910d, 0.55f);
                    float fFloatValue4 = ((Number) n9.invoke(fValueOf15)).floatValue();
                    float fFloatValue5 = ((Number) n8.invoke(fValueOf)).floatValue();
                    int i11 = 0;
                    while (true) {
                        long j8 = i10.f3912f;
                        if (i11 < 24) {
                            float f22 = i11 * 15.0f;
                            long jP2 = p000a.a.P(fFloatValue4, fFloatValue5);
                            C0091h c0091hI2 = dVar2.I();
                            Float f23 = f21;
                            N n10 = n9;
                            long jO2 = c0091hI2.o();
                            c0091hI2.j().n();
                            N n11 = n8;
                            try {
                                ((G) c0091hI2.f1744e).w(f22, jP2);
                                if (i11 % 3 == 0) {
                                    jC2 = C0518u.c(0.85f, i10.f3911e);
                                    f8 = f18;
                                } else {
                                    f8 = f18;
                                    jC2 = C0518u.c(f8, j8);
                                }
                                p015e0.d dVar3 = dVar2;
                                int i12 = i11;
                                float f24 = fFloatValue5;
                                Float f25 = f19;
                                M m7 = m6;
                                Float f26 = f20;
                                Float f27 = f17;
                                p015e0.d dVar4 = dVar2;
                                I i13 = i10;
                                try {
                                    dVar3.r(jC2, p000a.a.P(fFloatValue4, fFloatValue5 - ((Number) m6.invoke(Float.valueOf(0.29f))).floatValue()), p000a.a.P(fFloatValue4, fFloatValue5 - ((Number) m6.invoke(Float.valueOf(i11 % 3 == 0 ? 0.49f : 0.41f))).floatValue()), ((Number) m6.invoke(Float.valueOf(0.006f))).floatValue(), (496 & 16) != 0 ? 0 : 1, 1.0f, null, 3);
                                    c0091hI2.j().l();
                                    c0091hI2.z(jO2);
                                    i11 = i12 + 1;
                                    i10 = i13;
                                    fFloatValue5 = f24;
                                    m6 = m7;
                                    dVar2 = dVar4;
                                    f21 = f23;
                                    n8 = n11;
                                    f19 = f25;
                                    n9 = n10;
                                    f17 = f27;
                                    f20 = f26;
                                    f18 = 0.35f;
                                } catch (Throwable th3) {
                                    th = th3;
                                    c0091h2 = c0091hI2;
                                    p046m0.a.j(c0091h2, jO2);
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                c0091h2 = c0091hI2;
                            }
                        } else {
                            N n12 = n9;
                            N n13 = n8;
                            Float f28 = f19;
                            Float f29 = f20;
                            p015e0.d dVar5 = dVar2;
                            float f30 = fFloatValue5;
                            M m8 = m6;
                            I i14 = i10;
                            dVar5.h0(i14.f3911e, ((Number) m8.invoke(fValueOf12)).floatValue(), (120 & 4) != 0 ? dVar5.W() : p000a.a.P(fFloatValue4, f30), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? p015e0.f.f7684b : null, null, 3);
                            dVar5.h0(i14.f3910d, ((Number) m8.invoke(Float.valueOf(0.21f))).floatValue(), (120 & 4) != 0 ? dVar5.W() : p000a.a.P(fFloatValue4, f30), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? p015e0.f.f7684b : null, null, 3);
                            dVar5.h0(i14.f3912f, ((Number) m8.invoke(f28)).floatValue(), (120 & 4) != 0 ? dVar5.W() : p000a.a.P(fFloatValue4, f30), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? p015e0.f.f7684b : null, null, 3);
                            dVar5.h0(i14.f3911e, ((Number) m8.invoke(fValueOf5)).floatValue(), (120 & 4) != 0 ? dVar5.W() : p000a.a.P(fFloatValue4, f30), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? p015e0.f.f7684b : null, null, 3);
                            C0507i c0507iH3 = AbstractC0514p.h();
                            c0507iH3.g(0.0f, ((Number) n13.invoke(Float.valueOf(0.86f))).floatValue());
                            c0507iH3.d(((Number) n12.invoke(f29)).floatValue(), ((Number) n13.invoke(fValueOf14)).floatValue(), ((Number) n12.invoke(Float.valueOf(0.6f))).floatValue(), ((Number) n13.invoke(f17)).floatValue(), ((Number) n12.invoke(fValueOf10)).floatValue(), ((Number) n13.invoke(f21)).floatValue());
                            c0507iH3.f(fE, fB);
                            c0507iH3.f(0.0f, fB);
                            c0507iH3.c();
                            p015e0.d.n(dVar5, c0507iH3, C0518u.c(0.92f, i14.f3907a), null, 60);
                            dVar5.h0(C0518u.c(0.8f, j8), ((Number) m8.invoke(Float.valueOf(0.008f))).floatValue(), (120 & 4) != 0 ? dVar5.W() : p000a.a.P(((Number) n12.invoke(Float.valueOf(0.2f))).floatValue(), ((Number) n13.invoke(Float.valueOf(0.2f))).floatValue()), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? p015e0.f.f7684b : null, null, 3);
                            dVar5.h0(C0518u.c(0.6f, j8), ((Number) m8.invoke(Float.valueOf(0.005f))).floatValue(), (120 & 4) != 0 ? dVar5.W() : p000a.a.P(((Number) n12.invoke(fValueOf11)).floatValue(), ((Number) n13.invoke(Float.valueOf(0.27f))).floatValue()), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? p015e0.f.f7684b : null, null, 3);
                        }
                    }
                } else {
                    dVar = dVar2;
                    i4 = i10;
                    f4 = fE;
                    f5 = fB;
                    f6 = f9;
                    p046m0.d.y(dVar, i4, new N(f6, fMin, 15), new N(f10, fMin, 16), new M(fMin, 8), f4, f5);
                }
                return y.f10150a;
            case 110549953:
                if (str.equals("totem")) {
                    N n14 = new N(f10, fMin, 14);
                    M m9 = new M(fMin, 7);
                    p015e0.d.N(dVar2, i5.f3909c, 0L, p3.d.m(fE, fB), 122);
                    float f31 = (0.5f * fMin) + f9;
                    p046m0.d.G(dVar2, f31, m9, n14, 0.1f, 0.13f, 0.22f, i5.f3911e);
                    p046m0.d.G(dVar2, f31, m9, n14, 0.245f, 0.19f, 0.36f, i5.f3910d);
                    dVar2.h0(i5.f3912f, ((Number) m9.invoke(Float.valueOf(0.036f))).floatValue(), (120 & 4) != 0 ? dVar2.W() : p000a.a.P(f31 - ((Number) m9.invoke(fValueOf5)).floatValue(), ((Number) n14.invoke(Float.valueOf(0.335f))).floatValue()), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? p015e0.f.f7684b : null, null, 3);
                    dVar2.h0(i5.f3912f, ((Number) m9.invoke(Float.valueOf(0.036f))).floatValue(), (120 & 4) != 0 ? dVar2.W() : p000a.a.P(((Number) m9.invoke(fValueOf5)).floatValue() + f31, ((Number) n14.invoke(Float.valueOf(0.335f))).floatValue()), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? p015e0.f.f7684b : null, null, 3);
                    dVar2.P(i5.f3907a, p000a.a.P(f31 - ((Number) m9.invoke(fValueOf4)).floatValue(), ((Number) n14.invoke(Float.valueOf(0.35f))).floatValue()), p3.d.m(((Number) m9.invoke(Float.valueOf(0.15f))).floatValue(), ((Number) m9.invoke(fValueOf13)).floatValue()), 1.0f, new g(0, 0, ((Number) m9.invoke(Float.valueOf(0.012f))).floatValue(), 0.0f, 30), null, 3);
                    p046m0.d.G(dVar2, f31, m9, n14, 0.455f, 0.17f, 0.46f, i5.f3912f);
                    dVar2.r(C0518u.c(0.6f, i5.f3907a), p000a.a.P(f31 - ((Number) m9.invoke(fValueOf3)).floatValue(), ((Number) n14.invoke(Float.valueOf(0.54f))).floatValue()), p000a.a.P(((Number) m9.invoke(fValueOf3)).floatValue() + f31, ((Number) n14.invoke(Float.valueOf(0.54f))).floatValue()), ((Number) m9.invoke(Float.valueOf(0.012f))).floatValue(), (496 & 16) != 0 ? 0 : 1, 1.0f, null, 3);
                    p046m0.d.G(dVar2, f31, m9, n14, 0.645f, 0.18f, 0.3f, i5.f3908b);
                    dVar2.h0(i5.f3907a, ((Number) m9.invoke(Float.valueOf(0.04f))).floatValue(), (120 & 4) != 0 ? dVar2.W() : p000a.a.P(f31, ((Number) n14.invoke(Float.valueOf(0.735f))).floatValue()), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? p015e0.f.f7684b : null, null, 3);
                    long j9 = i5.f3912f;
                    dVar2.h0(C0518u.c(0.4f, j9), ((Number) m9.invoke(Float.valueOf(0.02f))).floatValue(), (120 & 4) != 0 ? dVar2.W() : p000a.a.P(f31, ((Number) n14.invoke(Float.valueOf(0.735f))).floatValue()), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? p015e0.f.f7684b : null, null, 3);
                    p046m0.d.G(dVar2, f31, m9, n14, 0.845f, 0.07f, 0.56f, i5.f3910d);
                    dVar2.h0(C0518u.c(0.55f, j9), ((Number) m9.invoke(Float.valueOf(0.012f))).floatValue(), (120 & 4) != 0 ? dVar2.W() : p000a.a.P((0.16f * fMin) + f9, ((Number) n14.invoke(Float.valueOf(0.18f))).floatValue()), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? p015e0.f.f7684b : null, null, 3);
                    dVar2.h0(C0518u.c(0.4f, j9), ((Number) m9.invoke(Float.valueOf(0.02f))).floatValue(), (120 & 4) != 0 ? dVar2.W() : p000a.a.P((0.84f * fMin) + f9, ((Number) n14.invoke(fValueOf14)).floatValue()), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? p015e0.f.f7684b : new g(0, 0, ((Number) m9.invoke(fValueOf7)).floatValue(), 0.0f, 30), null, 3);
                } else {
                    dVar = dVar2;
                    i4 = i5;
                    f4 = fE;
                    f5 = fB;
                    f6 = f9;
                    fMin = fMin;
                    p046m0.d.y(dVar, i4, new N(f6, fMin, 15), new N(f10, fMin, 16), new M(fMin, 8), f4, f5);
                }
                return y.f10150a;
            case 1097468315:
                if (str.equals("horizon")) {
                    N n15 = new N(f9, fMin, 19);
                    N n16 = new N(f10, fMin, 20);
                    C0518u c0518u = new C0518u(i5.f3907a);
                    long j10 = i5.f3909c;
                    long j11 = j10;
                    p015e0.d.b0(dVar2, E.r(m.u(c0518u, new C0518u(j10), new C0518u(i5.f3910d)), fB, 8), 0L, p3.d.m(fE, fB), 0.0f, null, 122);
                    dVar2.h0(i5.f3911e, 0.19f * fMin, (120 & 4) != 0 ? dVar2.W() : p000a.a.P(((Number) n15.invoke(fValueOf15)).floatValue(), ((Number) n16.invoke(Float.valueOf(0.55f))).floatValue()), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? p015e0.f.f7684b : null, null, 3);
                    dVar2.h0(i5.f3910d, 0.145f * fMin, (120 & 4) != 0 ? dVar2.W() : p000a.a.P(((Number) n15.invoke(fValueOf15)).floatValue(), ((Number) n16.invoke(Float.valueOf(0.55f))).floatValue()), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? p015e0.f.f7684b : null, null, 3);
                    long j12 = i5.f3912f;
                    dVar2.h0(C0518u.c(0.92f, j12), 0.1f * fMin, (120 & 4) != 0 ? dVar2.W() : p000a.a.P(((Number) n15.invoke(fValueOf15)).floatValue(), ((Number) n16.invoke(Float.valueOf(0.55f))).floatValue()), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? p015e0.f.f7684b : null, null, 3);
                    int i15 = 0;
                    while (i15 < 5) {
                        float f32 = i15;
                        long j13 = j11;
                        p015e0.d.N(dVar2, C0518u.c(0.85f, j13), p000a.a.P(0.0f, ((Number) n16.invoke(Float.valueOf((0.055f * f32) + 0.6f))).floatValue()), p3.d.m(fE, ((f32 * 0.006f) + 0.016f) * fMin), 120);
                        i15++;
                        fMin = fMin;
                        j11 = j13;
                    }
                    float f33 = fMin;
                    C0507i c0507iH4 = AbstractC0514p.h();
                    c0507iH4.g(0.0f, ((Number) n16.invoke(Float.valueOf(0.74f))).floatValue());
                    c0507iH4.d(((Number) n15.invoke(fValueOf12)).floatValue(), ((Number) n16.invoke(Float.valueOf(0.66f))).floatValue(), ((Number) n15.invoke(Float.valueOf(0.55f))).floatValue(), ((Number) n16.invoke(fValueOf11)).floatValue(), ((Number) n15.invoke(fValueOf10)).floatValue(), ((Number) n16.invoke(Float.valueOf(0.7f))).floatValue());
                    c0507iH4.f(fE, fB);
                    c0507iH4.f(0.0f, fB);
                    c0507iH4.c();
                    p015e0.d.n(dVar2, c0507iH4, C0518u.c(0.85f, j11), null, 60);
                    C0507i c0507iH5 = AbstractC0514p.h();
                    c0507iH5.g(0.0f, ((Number) n16.invoke(Float.valueOf(0.83f))).floatValue());
                    c0507iH5.d(((Number) n15.invoke(fValueOf9)).floatValue(), ((Number) n16.invoke(Float.valueOf(0.76f))).floatValue(), ((Number) n15.invoke(fValueOf8)).floatValue(), ((Number) n16.invoke(Float.valueOf(0.9f))).floatValue(), ((Number) n15.invoke(fValueOf10)).floatValue(), ((Number) n16.invoke(fValueOf14)).floatValue());
                    c0507iH5.f(fE, fB);
                    c0507iH5.f(0.0f, fB);
                    c0507iH5.c();
                    p015e0.d.n(dVar2, c0507iH5, i5.f3907a, null, 60);
                    dVar2.r(C0518u.c(0.6f, j12), p000a.a.P(((Number) n15.invoke(Float.valueOf(0.08f))).floatValue(), ((Number) n16.invoke(Float.valueOf(0.76f))).floatValue()), p000a.a.P(((Number) n15.invoke(Float.valueOf(0.08f))).floatValue(), ((Number) n16.invoke(Float.valueOf(0.12f))).floatValue()), 0.004f * f33, (496 & 16) != 0 ? 0 : 0, 1.0f, null, 3);
                    dVar2.r(C0518u.c(0.6f, j12), p000a.a.P(((Number) n15.invoke(fValueOf6)).floatValue(), ((Number) n16.invoke(Float.valueOf(0.76f))).floatValue()), p000a.a.P(((Number) n15.invoke(fValueOf6)).floatValue(), ((Number) n16.invoke(Float.valueOf(0.12f))).floatValue()), 0.004f * f33, (496 & 16) != 0 ? 0 : 0, 1.0f, null, 3);
                }
                return y.f10150a;
            default:
                dVar = dVar2;
                i4 = i5;
                f4 = fE;
                f5 = fB;
                f6 = f9;
                p046m0.d.y(dVar, i4, new N(f6, fMin, 15), new N(f10, fMin, 16), new M(fMin, 8), f4, f5);
                return y.f10150a;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v49, resolved type: c0.u[] */
    /* JADX DEBUG: Multi-variable search result rejected for r2v58, resolved type: c0.u[] */
    /* JADX DEBUG: Multi-variable search result rejected for r2v8, resolved type: android.view.ViewTreeObserver */
    /* JADX WARN: Code duplicated, block: B:46:0x0269 A[PHI: r15 r19
      0x0269: PHI (r15v8 int) = (r15v6 int), (r15v9 int), (r15v18 int) binds: [B:45:0x0267, B:37:0x0134, B:18:0x0096] A[DONT_GENERATE, DONT_INLINE]
      0x0269: PHI (r19v6 float) = (r19v5 float), (r19v7 float), (r19v11 float) binds: [B:45:0x0267, B:37:0x0134, B:18:0x0096] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x026d A[LOOP:0: B:47:0x026b->B:48:0x026d, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [U1.e, android.view.ViewTreeObserver$OnDrawListener] */
    @Override // D2.c
    public final Object invoke(Object obj) {
        Object objB;
        Object value;
        j4 j4Var;
        Map map;
        float f4;
        int i4;
        int i5;
        switch (this.f3033d) {
            case 0:
                ((d) this.f3034e).f3036f.removeCallbacks((u) this.f3035f);
                return y.f10150a;
            case 1:
                l.e("$this$DisposableEffect", (J) obj);
                Activity activity = (Activity) this.f3034e;
                if (activity == null) {
                    return new V1.G(0);
                }
                final U1.g gVar = new U1.g(activity);
                gVar.f3575o = new A((S2) this.f3035f, 1);
                if (!gVar.f3571k) {
                    gVar.f3571k = true;
                    try {
                        Display display = activity.getDisplay();
                        objB = Float.valueOf(display != null ? display.getRefreshRate() : 60.0f);
                    } catch (Throwable th) {
                        objB = p064q2.a.b(th);
                    }
                    Object objValueOf = Float.valueOf(60.0f);
                    if (objB instanceof k) {
                        objB = objValueOf;
                    }
                    gVar.f3570j = ((Number) objB).floatValue();
                    try {
                        activity.getWindow().addOnFrameMetricsAvailableListener(gVar.f3576p, gVar.f3562b);
                    } catch (Throwable th2) {
                        p064q2.a.b(th2);
                    }
                    ?? r0 = new ViewTreeObserver.OnDrawListener() { // from class: U1.e
                        @Override // android.view.ViewTreeObserver.OnDrawListener
                        public final void onDraw() {
                            g gVar2 = gVar;
                            if (gVar2.f3569i > 0) {
                                return;
                            }
                            long jNanoTime = System.nanoTime();
                            long j4 = gVar2.f3573m;
                            gVar2.f3573m = jNanoTime;
                            if (j4 != 0) {
                                long j5 = jNanoTime - j4;
                                if (j5 <= 250000000) {
                                    gVar2.a(jNanoTime, j5 / 1000000.0f, b.DRAW_CADENCE);
                                    return;
                                }
                            }
                            gVar2.b(jNanoTime);
                        }
                    };
                    gVar.f3574n = r0;
                    try {
                        activity.getWindow().getDecorView().getViewTreeObserver().addOnDrawListener(r0);
                    } catch (Throwable th3) {
                        p064q2.a.b(th3);
                    }
                    break;
                }
                return new S0.b(1, gVar);
            case 2:
                return d(obj);
            case 3:
                p009c0.M m4 = (p009c0.M) obj;
                l.e("$this$graphicsLayer", m4);
                X0 x3 = (X0) this.f3034e;
                m4.j(((Number) x3.getValue()).floatValue());
                m4.k(((Number) x3.getValue()).floatValue());
                m4.z(AbstractC0514p.i(0.0f, 0.5f));
                m4.c(((Number) ((X0) this.f3035f).getValue()).floatValue());
                return y.f10150a;
            case 4:
                Settings settings = (Settings) obj;
                l.e(CmcdData.Factory.STREAMING_FORMAT_SS, settings);
                String str = (String) this.f3034e;
                int iHashCode = str.hashCode();
                String str2 = (String) this.f3035f;
                switch (iHashCode) {
                    case -977245038:
                        return !str.equals("lyricStyle") ? settings : settings.copy((7864319 & 1) != 0 ? settings.theme : null, (7864319 & 2) != 0 ? settings.quality : null, (7864319 & 4) != 0 ? settings.glassIntensity : 0.0f, (7864319 & 8) != 0 ? settings.frostIntensity : 0.0f, (7864319 & 16) != 0 ? settings.refractionIntensity : 0.0f, (7864319 & 32) != 0 ? settings.reflectionIntensity : 0.0f, (7864319 & 64) != 0 ? settings.thicknessIntensity : 0.0f, (7864319 & 128) != 0 ? settings.animationSpeed : 0.0f, (7864319 & 256) != 0 ? settings.physicsSensitivity : 0.0f, (7864319 & 512) != 0 ? settings.reducedMotion : false, (7864319 & 1024) != 0 ? settings.artworkTransition : null, (7864319 & 2048) != 0 ? settings.lyricStyle : str2, (7864319 & 4096) != 0 ? settings.visualizer : false, (7864319 & 8192) != 0 ? settings.crossfade : 0, (7864319 & 16384) != 0 ? settings.gapless : false, (7864319 & 32768) != 0 ? settings.playbackSpeed : 0.0f, (7864319 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? settings.equalizerEnabled : false, (7864319 & 131072) != 0 ? settings.equalizer : null, (7864319 & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0 ? settings.volume : 0.0f, (7864319 & 524288) != 0 ? settings.muted : false, (7864319 & ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? settings.launchAnimation : false, (7864319 & 2097152) != 0 ? settings.launchSound : false, (7864319 & 4194304) != 0 ? settings.launchDuration : 0.0f);
                    case -597278615:
                        return !str.equals("artworkTransition") ? settings : settings.copy((7864319 & 1) != 0 ? settings.theme : null, (7864319 & 2) != 0 ? settings.quality : null, (7864319 & 4) != 0 ? settings.glassIntensity : 0.0f, (7864319 & 8) != 0 ? settings.frostIntensity : 0.0f, (7864319 & 16) != 0 ? settings.refractionIntensity : 0.0f, (7864319 & 32) != 0 ? settings.reflectionIntensity : 0.0f, (7864319 & 64) != 0 ? settings.thicknessIntensity : 0.0f, (7864319 & 128) != 0 ? settings.animationSpeed : 0.0f, (7864319 & 256) != 0 ? settings.physicsSensitivity : 0.0f, (7864319 & 512) != 0 ? settings.reducedMotion : false, (7864319 & 1024) != 0 ? settings.artworkTransition : str2, (7864319 & 2048) != 0 ? settings.lyricStyle : null, (7864319 & 4096) != 0 ? settings.visualizer : false, (7864319 & 8192) != 0 ? settings.crossfade : 0, (7864319 & 16384) != 0 ? settings.gapless : false, (7864319 & 32768) != 0 ? settings.playbackSpeed : 0.0f, (7864319 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? settings.equalizerEnabled : false, (7864319 & 131072) != 0 ? settings.equalizer : null, (7864319 & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0 ? settings.volume : 0.0f, (7864319 & 524288) != 0 ? settings.muted : false, (7864319 & ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? settings.launchAnimation : false, (7864319 & 2097152) != 0 ? settings.launchSound : false, (7864319 & 4194304) != 0 ? settings.launchDuration : 0.0f);
                    case 110327241:
                        return !str.equals("theme") ? settings : settings.copy((7864319 & 1) != 0 ? settings.theme : str2, (7864319 & 2) != 0 ? settings.quality : null, (7864319 & 4) != 0 ? settings.glassIntensity : 0.0f, (7864319 & 8) != 0 ? settings.frostIntensity : 0.0f, (7864319 & 16) != 0 ? settings.refractionIntensity : 0.0f, (7864319 & 32) != 0 ? settings.reflectionIntensity : 0.0f, (7864319 & 64) != 0 ? settings.thicknessIntensity : 0.0f, (7864319 & 128) != 0 ? settings.animationSpeed : 0.0f, (7864319 & 256) != 0 ? settings.physicsSensitivity : 0.0f, (7864319 & 512) != 0 ? settings.reducedMotion : false, (7864319 & 1024) != 0 ? settings.artworkTransition : null, (7864319 & 2048) != 0 ? settings.lyricStyle : null, (7864319 & 4096) != 0 ? settings.visualizer : false, (7864319 & 8192) != 0 ? settings.crossfade : 0, (7864319 & 16384) != 0 ? settings.gapless : false, (7864319 & 32768) != 0 ? settings.playbackSpeed : 0.0f, (7864319 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? settings.equalizerEnabled : false, (7864319 & 131072) != 0 ? settings.equalizer : null, (7864319 & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0 ? settings.volume : 0.0f, (7864319 & 524288) != 0 ? settings.muted : false, (7864319 & ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? settings.launchAnimation : false, (7864319 & 2097152) != 0 ? settings.launchSound : false, (7864319 & 4194304) != 0 ? settings.launchDuration : 0.0f);
                    case 651215103:
                        return !str.equals("quality") ? settings : settings.copy((7864319 & 1) != 0 ? settings.theme : null, (7864319 & 2) != 0 ? settings.quality : str2, (7864319 & 4) != 0 ? settings.glassIntensity : 0.0f, (7864319 & 8) != 0 ? settings.frostIntensity : 0.0f, (7864319 & 16) != 0 ? settings.refractionIntensity : 0.0f, (7864319 & 32) != 0 ? settings.reflectionIntensity : 0.0f, (7864319 & 64) != 0 ? settings.thicknessIntensity : 0.0f, (7864319 & 128) != 0 ? settings.animationSpeed : 0.0f, (7864319 & 256) != 0 ? settings.physicsSensitivity : 0.0f, (7864319 & 512) != 0 ? settings.reducedMotion : false, (7864319 & 1024) != 0 ? settings.artworkTransition : null, (7864319 & 2048) != 0 ? settings.lyricStyle : null, (7864319 & 4096) != 0 ? settings.visualizer : false, (7864319 & 8192) != 0 ? settings.crossfade : 0, (7864319 & 16384) != 0 ? settings.gapless : false, (7864319 & 32768) != 0 ? settings.playbackSpeed : 0.0f, (7864319 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? settings.equalizerEnabled : false, (7864319 & 131072) != 0 ? settings.equalizer : null, (7864319 & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0 ? settings.volume : 0.0f, (7864319 & 524288) != 0 ? settings.muted : false, (7864319 & ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? settings.launchAnimation : false, (7864319 & 2097152) != 0 ? settings.launchSound : false, (7864319 & 4194304) != 0 ? settings.launchDuration : 0.0f);
                    default:
                        return settings;
                }
            case 5:
                float fFloatValue = ((Float) obj).floatValue();
                Q q4 = ((S2) this.f3034e).f4227m;
                do {
                    value = q4.getValue();
                    j4Var = (j4) value;
                    Map map2 = j4Var.f4706k;
                    Float fValueOf = Float.valueOf(E1.b.B(fFloatValue, 0.0f, 1.0f));
                    l.e("<this>", map2);
                    boolean zIsEmpty = map2.isEmpty();
                    String str3 = (String) this.f3035f;
                    if (zIsEmpty) {
                        Map mapSingletonMap = Collections.singletonMap(str3, fValueOf);
                        l.d("singletonMap(...)", mapSingletonMap);
                        map = mapSingletonMap;
                    } else {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(map2);
                        linkedHashMap.put(str3, fValueOf);
                        map = linkedHashMap;
                    }
                } while (!q4.h(value, j4.a(j4Var, null, false, null, null, null, null, null, null, null, map, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1025, 65535)));
                return y.f10150a;
            case 6:
                l.e("$this$KeyboardActions", (Y) obj);
                android.support.v4.media.session.b.r((InterfaceC0102c0) this.f3035f, (S2) this.f3034e);
                return y.f10150a;
            case 7:
                ((InterfaceC0102c0) this.f3035f).setValue(Float.valueOf(E1.b.B(p005b0.c.d(((p005b0.c) obj).f7060a) / ((C0110g0) this.f3034e).f(), 0.0f, 1.0f)));
                return y.f10150a;
            case 8:
                p015e0.d dVar = (p015e0.d) obj;
                l.e("$this$Canvas", dVar);
                float fE = f.e(dVar.b());
                float fB = f.b(dVar.b());
                String str4 = (String) this.f3034e;
                int iHashCode2 = str4.hashCode();
                List list = (List) this.f3035f;
                int i6 = 4;
                int i7 = 0;
                if (iHashCode2 == -177721437) {
                    f4 = 0.5f;
                    i4 = 0;
                    if (str4.equals("disappear")) {
                        p015e0.d.C(dVar, E.q(m.u(list.get(0), list.get(1), new C0518u(C0518u.f7298g)), 0L, 0.0f, 14), fE * 0.7f, p000a.a.P(fE * 0.45f, fB * 0.5f), 0.0f, 120);
                        dVar.h0(C0518u.c(0.7f, ((C0518u) list.get(2)).f7301a), fE * 0.2f, (120 & 4) != 0 ? dVar.W() : p000a.a.P(fE * 0.72f, fB * 0.42f), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? p015e0.f.f7684b : null, null, 3);
                    } else {
                        i5 = i4;
                        while (i5 < 4) {
                            C0518u[] c0518uArr = new C0518u[2];
                            c0518uArr[i4] = list.get(i5 % list.size());
                            int i8 = i5 + 1;
                            c0518uArr[1] = list.get(i8 % list.size());
                            C c4 = new C(m.u(c0518uArr), null, 0L, 9187343241974906880L, 0);
                            float f5 = i5;
                            p015e0.d.C(dVar, c4, (0.42f - (0.07f * f5)) * fE, p000a.a.P(((f5 * 0.04f) + 0.45f) * fE, fB * f4), 0.0f, 120);
                            i5 = i8;
                        }
                    }
                } else if (iHashCode2 == 1856142138) {
                    f4 = 0.5f;
                    i4 = 0;
                    if (str4.equals("paper-crush")) {
                        List listU = m.u(new p005b0.c(p000a.a.P(0.15f * fE, fB * 0.2f)), new p005b0.c(p000a.a.P(0.75f * fE, fB * 0.1f)), new p005b0.c(p000a.a.P(fE * 0.9f, 0.7f * fB)), new p005b0.c(p000a.a.P(0.4f * fE, 0.9f * fB)), new p005b0.c(p000a.a.P(fE * 0.1f, fB * 0.6f)));
                        C0507i c0507iH = AbstractC0514p.h();
                        c0507iH.g(p005b0.c.d(((p005b0.c) listU.get(0)).f7060a), p005b0.c.e(((p005b0.c) listU.get(0)).f7060a));
                        Iterator it = p067r2.l.F(listU).iterator();
                        while (it.hasNext()) {
                            long j4 = ((p005b0.c) it.next()).f7060a;
                            c0507iH.f(p005b0.c.d(j4), p005b0.c.e(j4));
                        }
                        c0507iH.c();
                        p015e0.d.n(dVar, c0507iH, ((C0518u) list.get(0)).f7301a, null, 60);
                        float f6 = 1;
                        dVar.r(((C0518u) list.get(2)).f7301a, ((p005b0.c) listU.get(0)).f7060a, ((p005b0.c) listU.get(2)).f7060a, dVar.E(f6), (496 & 16) != 0 ? 0 : 0, 1.0f, null, 3);
                        dVar.r(((C0518u) list.get(2)).f7301a, ((p005b0.c) listU.get(1)).f7060a, ((p005b0.c) listU.get(3)).f7060a, dVar.E(f6), (496 & 16) != 0 ? 0 : 0, 1.0f, null, 3);
                        dVar.r(((C0518u) list.get(2)).f7301a, ((p005b0.c) listU.get(2)).f7060a, ((p005b0.c) listU.get(4)).f7060a, dVar.E(f6), (496 & 16) != 0 ? 0 : 0, 1.0f, null, 3);
                    } else {
                        i5 = i4;
                        while (i5 < 4) {
                            C0518u[] c0518uArr2 = new C0518u[2];
                            c0518uArr2[i4] = list.get(i5 % list.size());
                            int i9 = i5 + 1;
                            c0518uArr2[1] = list.get(i9 % list.size());
                            C c5 = new C(m.u(c0518uArr2), null, 0L, 9187343241974906880L, 0);
                            float f7 = i5;
                            p015e0.d.C(dVar, c5, (0.42f - (0.07f * f7)) * fE, p000a.a.P(((f7 * 0.04f) + 0.45f) * fE, fB * f4), 0.0f, 120);
                            i5 = i9;
                        }
                    }
                } else if (iHashCode2 == 1911146174 && str4.equals("scatter")) {
                    float fE2 = dVar.E(3);
                    float f8 = (fE - fE2) / 2.0f;
                    float f9 = (fB - fE2) / 2.0f;
                    int i10 = 0;
                    while (i10 < 2) {
                        int i11 = i7;
                        while (i11 < 2) {
                            long j5 = ((C0518u) list.get(((i10 * 2) + i11) % list.size())).f7301a;
                            float f10 = -2.0f;
                            float f11 = ((f8 + fE2) * i11) + (i11 == 0 ? -2.0f : 2.0f);
                            float f12 = (f9 + fE2) * i10;
                            if (i10 != 0) {
                                f10 = 2.0f;
                            }
                            long jP = p000a.a.P(f11, f12 + f10);
                            long jM = p3.d.m(f8, f9);
                            float fE3 = dVar.E(i6);
                            p015e0.d.Q(dVar, j5, jP, jM, p3.l.f(fE3, fE3), null, PsExtractor.VIDEO_STREAM_MASK);
                            i11++;
                            i7 = i7;
                            i10 = i10;
                            f9 = f9;
                            f8 = f8;
                            i6 = 4;
                            fE2 = fE2;
                        }
                        i10++;
                        i6 = 4;
                        fE2 = fE2;
                    }
                } else {
                    f4 = 0.5f;
                    i4 = 0;
                    i5 = i4;
                    while (i5 < 4) {
                        C0518u[] c0518uArr3 = new C0518u[2];
                        c0518uArr3[i4] = list.get(i5 % list.size());
                        int i12 = i5 + 1;
                        c0518uArr3[1] = list.get(i12 % list.size());
                        C c6 = new C(m.u(c0518uArr3), null, 0L, 9187343241974906880L, 0);
                        float f13 = i5;
                        p015e0.d.C(dVar, c6, (0.42f - (0.07f * f13)) * fE, p000a.a.P(((f13 * 0.04f) + 0.45f) * fE, fB * f4), 0.0f, 120);
                        i5 = i12;
                    }
                }
                return y.f10150a;
            case 9:
                ((Y2.c) this.f3034e).e(((Y2.b) this.f3035f).f5329e);
                return y.f10150a;
            case 10:
                return YtMusicClient.findRenderer$lambda$54((w) this.f3034e, (String) this.f3035f, (JSONObject) obj);
            case 11:
                return YtMusicClient.searchSuggestions$lambda$24((YtMusicClient) this.f3034e, (ArrayList) this.f3035f, (JSONObject) obj);
            default:
                return YtMusicClient.getMoodChips$lambda$81((YtMusicClient) this.f3034e, (LinkedHashMap) this.f3035f, (JSONObject) obj);
        }
    }
}
