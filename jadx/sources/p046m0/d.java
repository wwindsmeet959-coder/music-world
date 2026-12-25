package p046m0;

import A.G;
import B.j;
import C.Q;
import C.f0;
import D0.C0042a;
import D0.J;
import E0.B;
import E1.b;
import E2.A;
import E2.z;
import G.AbstractC0078n;
import G1.t;
import I0.C0091h;
import I0.E;
import I0.H;
import I0.y;
import J.C0103d;
import J.C0110g0;
import J.C0119l;
import J.C0127p;
import J.C0133s0;
import J.InterfaceC0102c0;
import J.InterfaceC0124n0;
import J.W;
import P1.h;
import Q2.C0164h;
import V.n;
import V.q;
import V1.A3;
import V1.C0;
import V1.C0211a3;
import V1.C0219c1;
import V1.C0221c3;
import V1.C0236f3;
import V1.C0237g;
import V1.C0238g0;
import V1.C0246h3;
import V1.C0247i;
import V1.C0256j3;
import V1.C0271m3;
import V1.C0276n3;
import V1.C0281o3;
import V1.C0286p3;
import V1.C0291q3;
import V1.C0295r3;
import V1.C0300s3;
import V1.C0310u3;
import V1.C0320w3;
import V1.C0326y;
import V1.C0330y3;
import V1.G1;
import V1.I;
import V1.I1;
import V1.L;
import V1.M;
import V1.N;
import V1.P;
import V1.S2;
import V1.V0;
import V1.X2;
import V1.Y0;
import V1.j4;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.Layout;
import android.view.KeyEvent;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.EnumC0421o;
import androidx.lifecycle.InterfaceC0424s;
import androidx.media3.common.util.Log;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.media3.extractor.ts.PsExtractor;
import com.ar.music.app.data.DownloadRecord;
import com.ar.music.app.data.ModelsKt;
import com.ar.music.app.data.Palette;
import com.ar.music.app.data.Settings;
import com.ar.music.app.data.Track;
import com.google.common.util.concurrent.F;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p000a.a;
import p005b0.c;
import p005b0.e;
import p009c0.AbstractC0514p;
import p009c0.C;
import p009c0.C0507i;
import p009c0.C0518u;
import p009c0.S;
import p013d1.AbstractC0551d;
import p015e0.f;
import p015e0.g;
import p031i0.C0620e;
import p031i0.C0621f;
import p053o.AbstractC0644e;
import p053o.AbstractC0663y;
import p053o.C0643d;
import p054o0.w;
import p064q2.i;
import p064q2.o;
import p067r2.k;
import p067r2.m;
import p072t.AbstractC0778b;
import p072t.AbstractC0785i;
import p072t.AbstractC0790n;
import p072t.AbstractC0796u;
import p072t.C0779c;
import p072t.C0782f;
import p072t.C0798w;
import p072t.Z;
import p072t.d0;
import p072t.e0;
import p072t.g0;
import p072t.m0;
import p072t.o0;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;
import p090y.X;
import p3.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static C0621f f8944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static C0621f f8945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static C0621f f8946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static C0621f f8947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static C0621f f8948e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static C0621f f8949f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static C0621f f8950g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static C0621f f8951h;

    public static final void A(p015e0.d dVar, long j4, long j5, long j6, long j7) {
        C0507i c0507iH = AbstractC0514p.h();
        c0507iH.g(c.d(j4), c.e(j4));
        c0507iH.f(c.d(j5), c.e(j5));
        c0507iH.f(c.d(j6), c.e(j6));
        c0507iH.c();
        p015e0.d.n(dVar, c0507iH, j7, null, 60);
    }

    public static final void B(p015e0.d dVar, I i4, N n4, N n5, M m4, float f4, float f5) {
        p015e0.d.b0(dVar, new C(m.u(new C0518u(i4.f3908b), new C0518u(i4.f3909c)), null, 0L, a.P(f4, f5), 0), 0L, p3.d.m(f4, f5), 0.0f, null, 122);
        e0(dVar, ((Number) n4.invoke(Float.valueOf(0.52f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.36f))).floatValue(), ((Number) m4.invoke(Float.valueOf(0.48f))).floatValue(), i4.f3911e, 0.95f);
        dVar.h0(i4.f3910d, ((Number) m4.invoke(Float.valueOf(0.165f))).floatValue(), (120 & 4) != 0 ? dVar.W() : a.P(((Number) n4.invoke(Float.valueOf(0.56f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.37f))).floatValue()), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? f.f7684b : null, null, 3);
        long j4 = i4.f3912f;
        dVar.h0(C0518u.c(0.85f, j4), ((Number) m4.invoke(Float.valueOf(0.045f))).floatValue(), (120 & 4) != 0 ? dVar.W() : a.P(((Number) n4.invoke(Float.valueOf(0.6f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.33f))).floatValue()), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? f.f7684b : null, null, 3);
        long j5 = i4.f3907a;
        p015e0.d.Q(dVar, C0518u.c(0.94f, j5), a.P(((Number) n4.invoke(Float.valueOf(0.335f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.3f))).floatValue()), p3.d.m(((Number) m4.invoke(Float.valueOf(0.25f))).floatValue(), ((Number) m4.invoke(Float.valueOf(0.62f))).floatValue()), l.f(((Number) m4.invoke(Float.valueOf(0.03f))).floatValue(), ((Number) m4.invoke(Float.valueOf(0.03f))).floatValue()), null, PsExtractor.VIDEO_STREAM_MASK);
        dVar.r(C0518u.c(0.35f, j4), a.P(((Number) n4.invoke(Float.valueOf(0.375f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.35f))).floatValue()), a.P(((Number) n4.invoke(Float.valueOf(0.375f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.86f))).floatValue()), ((Number) m4.invoke(Float.valueOf(0.005f))).floatValue(), (496 & 16) != 0 ? 0 : 0, 1.0f, null, 3);
        dVar.r(C0518u.c(0.5f, j4), a.P(((Number) n4.invoke(Float.valueOf(0.15f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.92f))).floatValue()), a.P(((Number) n4.invoke(Float.valueOf(0.85f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.92f))).floatValue()), ((Number) m4.invoke(Float.valueOf(0.004f))).floatValue(), (496 & 16) != 0 ? 0 : 0, 1.0f, null, 3);
        dVar.h0(C0518u.c(0.25f, j5), ((Number) m4.invoke(Float.valueOf(0.34f))).floatValue(), (120 & 4) != 0 ? dVar.W() : a.P(((Number) n4.invoke(Float.valueOf(0.56f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.37f))).floatValue()), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? f.f7684b : new g(0, 0, ((Number) m4.invoke(Float.valueOf(0.005f))).floatValue(), 0.0f, 30), null, 3);
    }

    public static final void C(p015e0.d dVar, I i4, N n4, N n5, M m4, float f4, float f5) {
        long j4 = i4.f3909c;
        long j5 = i4.f3912f;
        p015e0.d.N(dVar, j4, 0L, p3.d.m(f4, f5), 122);
        C0507i c0507iH = AbstractC0514p.h();
        c0507iH.g(0.0f, 0.0f);
        c0507iH.f(f4, 0.0f);
        c0507iH.f(f4, ((Number) n5.invoke(Float.valueOf(0.417f))).floatValue());
        c0507iH.d(((Number) n4.invoke(Float.valueOf(0.8f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.35f))).floatValue(), ((Number) n4.invoke(Float.valueOf(0.717f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.533f))).floatValue(), ((Number) n4.invoke(Float.valueOf(0.517f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.45f))).floatValue());
        c0507iH.d(((Number) n4.invoke(Float.valueOf(0.333f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.375f))).floatValue(), ((Number) n4.invoke(Float.valueOf(0.183f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.517f))).floatValue(), 0.0f, ((Number) n5.invoke(Float.valueOf(0.417f))).floatValue());
        c0507iH.c();
        p015e0.d.n(dVar, c0507iH, i4.f3912f, null, 60);
        C0507i c0507iH2 = AbstractC0514p.h();
        c0507iH2.g(0.0f, f5);
        c0507iH2.f(f4, f5);
        c0507iH2.f(f4, ((Number) n5.invoke(Float.valueOf(0.717f))).floatValue());
        c0507iH2.d(((Number) n4.invoke(Float.valueOf(0.833f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.783f))).floatValue(), ((Number) n4.invoke(Float.valueOf(0.683f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.6f))).floatValue(), ((Number) n4.invoke(Float.valueOf(0.483f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.7f))).floatValue());
        c0507iH2.d(((Number) n4.invoke(Float.valueOf(0.317f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.783f))).floatValue(), ((Number) n4.invoke(Float.valueOf(0.15f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.667f))).floatValue(), 0.0f, ((Number) n5.invoke(Float.valueOf(0.75f))).floatValue());
        c0507iH2.c();
        p015e0.d.n(dVar, c0507iH2, C0518u.c(0.92f, i4.f3910d), null, 60);
        dVar.h0(i4.f3908b, ((Number) m4.invoke(Float.valueOf(0.153f))).floatValue(), (120 & 4) != 0 ? dVar.W() : a.P(((Number) n4.invoke(Float.valueOf(0.68f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.387f))).floatValue()), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? f.f7684b : null, null, 3);
        long j6 = i4.f3907a;
        dVar.h0(C0518u.c(0.6f, j6), ((Number) m4.invoke(Float.valueOf(0.153f))).floatValue(), (120 & 4) != 0 ? dVar.W() : a.P(((Number) n4.invoke(Float.valueOf(0.68f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.387f))).floatValue()), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? f.f7684b : new g(0, 0, ((Number) m4.invoke(Float.valueOf(0.004f))).floatValue(), 0.0f, 30), null, 3);
        long jP = a.P(((Number) n4.invoke(Float.valueOf(0.583f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.383f))).floatValue());
        C0091h c0091hI = dVar.I();
        long jO = c0091hI.o();
        c0091hI.j().n();
        try {
            ((G) c0091hI.f1744e).w(8.0f, jP);
            p015e0.d.Q(dVar, C0518u.c(0.95f, j5), a.P(((Number) n4.invoke(Float.valueOf(0.437f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.287f))).floatValue()), p3.d.m(((Number) m4.invoke(Float.valueOf(0.3f))).floatValue(), ((Number) m4.invoke(Float.valueOf(0.217f))).floatValue()), l.f(((Number) m4.invoke(Float.valueOf(0.015f))).floatValue(), ((Number) m4.invoke(Float.valueOf(0.015f))).floatValue()), null, PsExtractor.VIDEO_STREAM_MASK);
            for (int i5 = 0; i5 < 4; i5++) {
                float f6 = i5;
                float f7 = (0.04f * f6) + 0.33f;
                dVar.r(C0518u.c(0.4f, j6), a.P(((Number) n4.invoke(Float.valueOf(0.47f))).floatValue(), ((Number) n5.invoke(Float.valueOf(f7))).floatValue()), a.P(((Number) n4.invoke(Float.valueOf(0.7f - (f6 * 0.02f)))).floatValue(), ((Number) n5.invoke(Float.valueOf(f7))).floatValue()), ((Number) m4.invoke(Float.valueOf(0.005f))).floatValue(), (496 & 16) != 0 ? 0 : 1, 1.0f, null, 3);
            }
            c0091hI.j().l();
            c0091hI.z(jO);
            C0507i c0507iH3 = AbstractC0514p.h();
            c0507iH3.g(((Number) n4.invoke(Float.valueOf(0.15f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.807f))).floatValue());
            c0507iH3.d(((Number) n4.invoke(Float.valueOf(0.317f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.7f))).floatValue(), ((Number) n4.invoke(Float.valueOf(0.5f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.867f))).floatValue(), ((Number) n4.invoke(Float.valueOf(0.7f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.76f))).floatValue());
            c0507iH3.d(((Number) n4.invoke(Float.valueOf(0.8f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.708f))).floatValue(), ((Number) n4.invoke(Float.valueOf(0.9f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.717f))).floatValue(), ((Number) n4.invoke(Float.valueOf(1.0f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.743f))).floatValue());
            p015e0.d.n(dVar, c0507iH3, C0518u.c(0.9f, j5), new g(0, 0, ((Number) m4.invoke(Float.valueOf(0.005f))).floatValue(), 0.0f, 30), 52);
        } catch (Throwable th) {
            a.j(c0091hI, jO);
            throw th;
        }
    }

    public static final void D(p015e0.d dVar, I i4, N n4, N n5, M m4, float f4, float f5) {
        p015e0.d.N(dVar, i4.f3909c, 0L, p3.d.m(f4, f5), 122);
        float fFloatValue = ((Number) n4.invoke(Float.valueOf(0.42f))).floatValue();
        float fFloatValue2 = ((Number) n5.invoke(Float.valueOf(0.46f))).floatValue();
        Float fValueOf = Float.valueOf(0.44f);
        long j4 = i4.f3910d;
        o oVar = new o(fValueOf, new C0518u(j4), Float.valueOf(0.75f));
        o oVar2 = new o(Float.valueOf(0.36f), new C0518u(i4.f3911e), Float.valueOf(0.55f));
        Float fValueOf2 = Float.valueOf(0.29f);
        long j5 = i4.f3912f;
        o oVar3 = new o(fValueOf2, new C0518u(j5), Float.valueOf(0.92f));
        o oVar4 = new o(Float.valueOf(0.22f), new C0518u(i4.f3908b), Float.valueOf(0.95f));
        o oVar5 = new o(Float.valueOf(0.15f), new C0518u(j4), Float.valueOf(0.95f));
        Float fValueOf3 = Float.valueOf(0.085f);
        long j6 = i4.f3907a;
        for (o oVar6 : m.u(oVar, oVar2, oVar3, oVar4, oVar5, new o(fValueOf3, new C0518u(j6), Float.valueOf(0.9f)), new o(Float.valueOf(0.035f), new C0518u(j5), Float.valueOf(1.0f)))) {
            float fFloatValue3 = ((Number) oVar6.f10138d).floatValue();
            dVar.h0(C0518u.c(((Number) oVar6.f10140f).floatValue(), ((C0518u) oVar6.f10139e).f7301a), ((Number) m4.invoke(Float.valueOf(fFloatValue3))).floatValue(), (120 & 4) != 0 ? dVar.W() : a.P(fFloatValue, fFloatValue2), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? f.f7684b : new g(0, 0, ((Number) m4.invoke(Float.valueOf(0.014f))).floatValue(), 0.0f, 30), null, 3);
        }
        dVar.h0(C0518u.c(0.55f, j4), ((Number) m4.invoke(Float.valueOf(0.2f))).floatValue(), (120 & 4) != 0 ? dVar.W() : a.P(((Number) n4.invoke(Float.valueOf(0.8f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.76f))).floatValue()), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? f.f7684b : null, null, 3);
        dVar.h0(C0518u.c(0.5f, j5), ((Number) m4.invoke(Float.valueOf(0.08f))).floatValue(), (120 & 4) != 0 ? dVar.W() : a.P(((Number) n4.invoke(Float.valueOf(0.82f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.22f))).floatValue()), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? f.f7684b : new g(0, 0, ((Number) m4.invoke(Float.valueOf(0.008f))).floatValue(), 0.0f, 30), null, 3);
        dVar.r(C0518u.c(0.35f, j6), a.P(((Number) n4.invoke(Float.valueOf(0.08f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.87f))).floatValue()), a.P(((Number) n4.invoke(Float.valueOf(0.92f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.87f))).floatValue()), ((Number) m4.invoke(Float.valueOf(0.004f))).floatValue(), (496 & 16) != 0 ? 0 : 0, 1.0f, null, 3);
    }

    public static final void E(p015e0.d dVar, I i4, N n4, N n5, M m4, float f4, float f5) {
        p015e0.d.N(dVar, i4.f3912f, 0L, p3.d.m(f4, f5), 122);
        dVar.h0(i4.f3911e, ((Number) m4.invoke(Float.valueOf(0.203f))).floatValue(), (120 & 4) != 0 ? dVar.W() : a.P(((Number) n4.invoke(Float.valueOf(0.713f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.283f))).floatValue()), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? f.f7684b : null, null, 3);
        dVar.h0(C0518u.c(0.2f, i4.f3908b), ((Number) m4.invoke(Float.valueOf(0.203f))).floatValue(), (120 & 4) != 0 ? dVar.W() : a.P(((Number) n4.invoke(Float.valueOf(0.713f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.283f))).floatValue()), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? f.f7684b : null, null, 3);
        F(dVar, n5, n4, f4, f5, 0.447f, 0.09f, i4.f3908b, 1.0f);
        F(dVar, n5, n4, f4, f5, 0.57f, 0.1f, i4.f3909c, 0.82f);
        F(dVar, n5, n4, f4, f5, 0.69f, 0.1f, i4.f3910d, 1.0f);
        F(dVar, n5, n4, f4, f5, 0.823f, 0.085f, i4.f3907a, 1.0f);
        int i5 = 0;
        while (i5 < 6) {
            float f6 = i5;
            float f7 = (0.07f * f6) + 0.483f;
            C0507i c0507iH = AbstractC0514p.h();
            c0507iH.g(0.0f, ((Number) n5.invoke(Float.valueOf(f7))).floatValue());
            c0507iH.d(((Number) n4.invoke(Float.valueOf(0.23f))).floatValue(), ((Number) n5.invoke(Float.valueOf(f7 - 0.09f))).floatValue(), ((Number) n4.invoke(Float.valueOf(0.43f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.09f + f7))).floatValue(), ((Number) n4.invoke(Float.valueOf(0.667f))).floatValue(), ((Number) n5.invoke(Float.valueOf(f7))).floatValue());
            c0507iH.d(((Number) n4.invoke(Float.valueOf(0.833f))).floatValue(), ((Number) n5.invoke(Float.valueOf(f7 - 0.06f))).floatValue(), ((Number) n4.invoke(Float.valueOf(0.92f))).floatValue(), ((Number) n5.invoke(Float.valueOf(f7 - 0.03f))).floatValue(), ((Number) n4.invoke(Float.valueOf(1.0f))).floatValue(), ((Number) n5.invoke(Float.valueOf(f7 - 0.05f))).floatValue());
            p015e0.d.n(dVar, c0507iH, C0518u.c(0.55f - (f6 * 0.06f), i4.f3912f), new g(0, 0, ((Number) m4.invoke(Float.valueOf(i5 == 0 ? 0.004f : 0.002f))).floatValue(), 0.0f, 30), 52);
            i5++;
        }
        dVar.h0(i4.f3910d, ((Number) m4.invoke(Float.valueOf(0.014f))).floatValue(), (120 & 4) != 0 ? dVar.W() : a.P(((Number) n4.invoke(Float.valueOf(0.187f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.207f))).floatValue()), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? f.f7684b : null, null, 3);
    }

    public static final void F(p015e0.d dVar, N n4, N n5, float f4, float f5, float f6, float f7, long j4, float f8) {
        C0507i c0507iH = AbstractC0514p.h();
        c0507iH.g(0.0f, ((Number) n4.invoke(Float.valueOf(f6))).floatValue());
        c0507iH.d(((Number) n5.invoke(Float.valueOf(0.23f))).floatValue(), ((Number) n4.invoke(Float.valueOf(f6 - f7))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.43f))).floatValue(), ((Number) n4.invoke(Float.valueOf(f6 + f7))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.667f))).floatValue(), ((Number) n4.invoke(Float.valueOf(f6))).floatValue());
        c0507iH.d(((Number) n5.invoke(Float.valueOf(0.833f))).floatValue(), ((Number) n4.invoke(Float.valueOf(f6 - (0.65f * f7)))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.92f))).floatValue(), ((Number) n4.invoke(Float.valueOf(f6 - (0.2f * f7)))).floatValue(), ((Number) n5.invoke(Float.valueOf(1.0f))).floatValue(), ((Number) n4.invoke(Float.valueOf(f6 - (0.45f * f7)))).floatValue());
        c0507iH.f(f4, f5);
        c0507iH.f(0.0f, f5);
        c0507iH.c();
        p015e0.d.n(dVar, c0507iH, C0518u.c(f8, j4), null, 60);
    }

    public static void G(p015e0.d dVar, float f4, M m4, N n4, float f5, float f6, float f7, long j4) {
        p015e0.d.Q(dVar, j4, a.P(f4 - ((Number) m4.invoke(Float.valueOf(f7 / 2))).floatValue(), ((Number) n4.invoke(Float.valueOf(f5))).floatValue()), p3.d.m(((Number) m4.invoke(Float.valueOf(f7))).floatValue(), ((Number) m4.invoke(Float.valueOf(f6))).floatValue()), l.f(((Number) m4.invoke(Float.valueOf(0.04f))).floatValue(), ((Number) m4.invoke(Float.valueOf(0.04f))).floatValue()), null, PsExtractor.VIDEO_STREAM_MASK);
    }

    public static final void H(p015e0.d dVar, I i4, N n4, N n5, M m4, float f4, float f5) {
        p015e0.d.N(dVar, i4.f3907a, 0L, p3.d.m(f4, f5), 122);
        long j4 = i4.f3910d;
        p015e0.d.N(dVar, C0518u.c(0.55f, j4), 0L, p3.d.m(f4, f5), 122);
        dVar.h0(i4.f3911e, ((Number) m4.invoke(Float.valueOf(0.215f))).floatValue(), (120 & 4) != 0 ? dVar.W() : a.P(((Number) n4.invoke(Float.valueOf(0.7f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.31f))).floatValue()), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? f.f7684b : null, null, 3);
        long j5 = i4.f3912f;
        dVar.h0(C0518u.c(0.3f, j5), ((Number) m4.invoke(Float.valueOf(0.215f))).floatValue(), (120 & 4) != 0 ? dVar.W() : a.P(((Number) n4.invoke(Float.valueOf(0.7f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.31f))).floatValue()), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? f.f7684b : null, null, 3);
        o oVar = new o(Float.valueOf(0.07f), Float.valueOf(0.1f), Float.valueOf(0.143f));
        long j6 = i4.f3908b;
        for (i iVar : m.u(new i(oVar, new C0518u(j6)), new i(new o(Float.valueOf(0.253f), Float.valueOf(0.033f), Float.valueOf(0.097f)), new C0518u(i4.f3911e)), new i(new o(Float.valueOf(0.413f), Float.valueOf(0.167f), Float.valueOf(0.187f)), new C0518u(j4)), new i(new o(Float.valueOf(0.763f), Float.valueOf(0.067f), Float.valueOf(0.117f)), new C0518u(j6)))) {
            o oVar2 = (o) iVar.f10128d;
            long j7 = ((C0518u) iVar.f10129e).f7301a;
            float fFloatValue = ((Number) oVar2.f10138d).floatValue();
            float fFloatValue2 = ((Number) oVar2.f10139e).floatValue();
            p015e0.d.Q(dVar, C0518u.c(0.55f, j7), a.P(((Number) n4.invoke(Float.valueOf(fFloatValue))).floatValue(), ((Number) n5.invoke(Float.valueOf(fFloatValue2))).floatValue()), p3.d.m(((Number) m4.invoke(Float.valueOf(((Number) oVar2.f10140f).floatValue()))).floatValue(), f5 - ((Number) n5.invoke(Float.valueOf(fFloatValue2))).floatValue()), l.f(((Number) m4.invoke(Float.valueOf(0.06f))).floatValue(), ((Number) m4.invoke(Float.valueOf(0.06f))).floatValue()), null, PsExtractor.VIDEO_STREAM_MASK);
        }
        C0507i c0507iH = AbstractC0514p.h();
        c0507iH.g(0.0f, ((Number) n5.invoke(Float.valueOf(0.783f))).floatValue());
        c0507iH.d(((Number) n4.invoke(Float.valueOf(0.3f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.633f))).floatValue(), ((Number) n4.invoke(Float.valueOf(0.63f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.867f))).floatValue(), ((Number) n4.invoke(Float.valueOf(1.0f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.6f))).floatValue());
        c0507iH.f(f4, f5);
        c0507iH.f(0.0f, f5);
        c0507iH.c();
        p015e0.d.n(dVar, c0507iH, C0518u.c(0.9f, i4.f3907a), null, 60);
        C0507i c0507iH2 = AbstractC0514p.h();
        c0507iH2.g(0.0f, ((Number) n5.invoke(Float.valueOf(0.783f))).floatValue());
        c0507iH2.d(((Number) n4.invoke(Float.valueOf(0.3f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.633f))).floatValue(), ((Number) n4.invoke(Float.valueOf(0.63f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.867f))).floatValue(), ((Number) n4.invoke(Float.valueOf(1.0f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.6f))).floatValue());
        p015e0.d.n(dVar, c0507iH2, C0518u.c(0.7f, j6), new g(0, 0, ((Number) m4.invoke(Float.valueOf(0.003f))).floatValue(), 0.0f, 30), 52);
        dVar.h0(C0518u.c(0.7f, j5), ((Number) m4.invoke(Float.valueOf(0.037f))).floatValue(), (120 & 4) != 0 ? dVar.W() : a.P(((Number) n4.invoke(Float.valueOf(0.89f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.89f))).floatValue()), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? f.f7684b : new g(0, 0, ((Number) m4.invoke(Float.valueOf(0.003f))).floatValue(), 0.0f, 30), null, 3);
    }

    public static final boolean I(int i4, int i5) {
        return i4 == i5;
    }

    public static String J(List list, String str, H h4, int i4) {
        if ((i4 & 1) != 0) {
            str = ", ";
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int size = list.size();
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            Object obj = list.get(i6);
            i5++;
            if (i5 > 1) {
                sb.append((CharSequence) str);
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb.append(((Character) obj).charValue());
            } else {
                sb.append((CharSequence) String.valueOf(obj));
            }
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public static final long K(float f4, int i4, long j4, boolean z3) {
        int iMin = Log.LOG_LEVEL_OFF;
        int iH = ((z3 || G2.a.r(i4, 2)) && P0.a.d(j4)) ? P0.a.h(j4) : Integer.MAX_VALUE;
        if (P0.a.j(j4) != iH) {
            iH = b.C(X.n(f4), P0.a.j(j4), iH);
        }
        int iG = P0.a.g(j4);
        int iMin2 = Math.min(0, 262142);
        int iMin3 = iH == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(iH, 262142);
        int iO = l.o(iMin3 == Integer.MAX_VALUE ? iMin2 : iMin3);
        if (iG != Integer.MAX_VALUE) {
            iMin = Math.min(iO, iG);
        }
        return l.d(iMin2, iMin3, Math.min(iO, 0), iMin);
    }

    public static final void L(Z2.b bVar, c3.a aVar, String str) {
        E2.l.e("<this>", bVar);
        aVar.c().getClass();
        bVar.getClass();
        E2.l.e("baseClass", null);
        A.e(1, null);
        d3.M.f(str, null);
        throw null;
    }

    public static final C0621f M() {
        C0621f c0621f = f8944a;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.Close", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = p031i0.G.f8411a;
        S s3 = new S(C0518u.f7293b);
        z zVarD = j.d(18.3f, 5.71f);
        zVarD.h(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        zVarD.k(12.0f, 10.59f);
        zVarD.k(7.11f, 5.7f);
        zVarD.h(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        zVarD.h(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        zVarD.k(10.59f, 12.0f);
        zVarD.k(5.7f, 16.89f);
        zVarD.h(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        zVarD.h(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        zVarD.k(12.0f, 13.41f);
        zVarD.l(4.89f, 4.89f);
        zVarD.h(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        zVarD.h(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        zVarD.k(13.41f, 12.0f);
        zVarD.l(4.89f, -4.89f);
        zVarD.h(0.38f, -0.38f, 0.38f, -1.02f, 0.0f, -1.4f);
        zVarD.f();
        C0620e.a(c0620e, zVarD.f883d, s3);
        C0621f c0621fB = c0620e.b();
        f8944a = c0621fB;
        return c0621fB;
    }

    public static final float N(Layout layout, int i4, Paint paint) {
        float fAbs;
        float width;
        float lineLeft = layout.getLineLeft(i4);
        E0.z zVar = B.f779a;
        if (layout.getEllipsisCount(i4) <= 0 || layout.getParagraphDirection(i4) != 1 || lineLeft >= 0.0f) {
            return 0.0f;
        }
        float fMeasureText = paint.measureText("…") + (layout.getPrimaryHorizontal(layout.getEllipsisStart(i4) + layout.getLineStart(i4)) - lineLeft);
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i4);
        if ((paragraphAlignment == null ? -1 : G0.d.f1288a[paragraphAlignment.ordinal()]) == 1) {
            fAbs = Math.abs(lineLeft);
            width = (layout.getWidth() - fMeasureText) / 2.0f;
        } else {
            fAbs = Math.abs(lineLeft);
            width = layout.getWidth() - fMeasureText;
        }
        return width + fAbs;
    }

    public static final float O(Layout layout, int i4, Paint paint) {
        float width;
        float width2;
        E0.z zVar = B.f779a;
        if (layout.getEllipsisCount(i4) <= 0) {
            return 0.0f;
        }
        if (layout.getParagraphDirection(i4) != -1 || layout.getWidth() >= layout.getLineRight(i4)) {
            return 0.0f;
        }
        float fMeasureText = paint.measureText("…") + (layout.getLineRight(i4) - layout.getPrimaryHorizontal(layout.getEllipsisStart(i4) + layout.getLineStart(i4)));
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i4);
        if ((paragraphAlignment != null ? G0.d.f1288a[paragraphAlignment.ordinal()] : -1) == 1) {
            width = layout.getWidth() - layout.getLineRight(i4);
            width2 = (layout.getWidth() - fMeasureText) / 2.0f;
        } else {
            width = layout.getWidth() - layout.getLineRight(i4);
            width2 = layout.getWidth() - fMeasureText;
        }
        return width - width2;
    }

    public static final long P(KeyEvent keyEvent) {
        return AbstractC0551d.a(keyEvent.getKeyCode());
    }

    public static y Q() {
        return y.f1773i;
    }

    public static final C0621f R() {
        C0621f c0621f = f8947d;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.MenuBook", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = p031i0.G.f8411a;
        long j4 = C0518u.f7293b;
        S s3 = new S(j4);
        z zVarD = j.d(17.5f, 4.5f);
        zVarD.h(-1.95f, 0.0f, -4.05f, 0.4f, -5.5f, 1.5f);
        zVarD.h(-1.45f, -1.1f, -3.55f, -1.5f, -5.5f, -1.5f);
        zVarD.h(-1.45f, 0.0f, -2.99f, 0.22f, -4.28f, 0.79f);
        zVarD.g(1.49f, 5.62f, 1.0f, 6.33f, 1.0f, 7.14f);
        zVarD.l(0.0f, 11.28f);
        zVarD.h(0.0f, 1.3f, 1.22f, 2.26f, 2.48f, 1.94f);
        zVarD.g(4.46f, 20.11f, 5.5f, 20.0f, 6.5f, 20.0f);
        zVarD.h(1.56f, 0.0f, 3.22f, 0.26f, 4.56f, 0.92f);
        zVarD.h(0.6f, 0.3f, 1.28f, 0.3f, 1.87f, 0.0f);
        zVarD.h(1.34f, -0.67f, 3.0f, -0.92f, 4.56f, -0.92f);
        zVarD.h(1.0f, 0.0f, 2.04f, 0.11f, 3.02f, 0.36f);
        zVarD.h(1.26f, 0.33f, 2.48f, -0.63f, 2.48f, -1.94f);
        zVarD.l(0.0f, -11.28f);
        zVarD.h(0.0f, -0.81f, -0.49f, -1.52f, -1.22f, -1.85f);
        zVarD.g(20.49f, 4.72f, 18.95f, 4.5f, 17.5f, 4.5f);
        zVarD.f();
        zVarD.m(21.0f, 17.23f);
        zVarD.h(0.0f, 0.63f, -0.58f, 1.09f, -1.2f, 0.98f);
        zVarD.h(-0.75f, -0.14f, -1.53f, -0.2f, -2.3f, -0.2f);
        zVarD.h(-1.7f, 0.0f, -4.15f, 0.65f, -5.5f, 1.5f);
        zVarD.q(8.0f);
        zVarD.h(1.35f, -0.85f, 3.8f, -1.5f, 5.5f, -1.5f);
        zVarD.h(0.92f, 0.0f, 1.83f, 0.09f, 2.7f, 0.28f);
        zVarD.h(0.46f, 0.1f, 0.8f, 0.51f, 0.8f, 0.98f);
        zVarD.q(17.23f);
        zVarD.f();
        C0620e.a(c0620e, zVarD.f883d, s3);
        S s4 = new S(j4);
        z zVarD2 = j.d(13.98f, 11.01f);
        zVarD2.h(-0.32f, 0.0f, -0.61f, -0.2f, -0.71f, -0.52f);
        zVarD2.h(-0.13f, -0.39f, 0.09f, -0.82f, 0.48f, -0.94f);
        zVarD2.h(1.54f, -0.5f, 3.53f, -0.66f, 5.36f, -0.45f);
        zVarD2.h(0.41f, 0.05f, 0.71f, 0.42f, 0.66f, 0.83f);
        zVarD2.h(-0.05f, 0.41f, -0.42f, 0.71f, -0.83f, 0.66f);
        zVarD2.h(-1.62f, -0.19f, -3.39f, -0.04f, -4.73f, 0.39f);
        zVarD2.g(14.13f, 10.99f, 14.05f, 11.01f, 13.98f, 11.01f);
        zVarD2.f();
        C0620e.a(c0620e, zVarD2.f883d, s4);
        S s5 = new S(j4);
        z zVarD3 = j.d(13.98f, 13.67f);
        zVarD3.h(-0.32f, 0.0f, -0.61f, -0.2f, -0.71f, -0.52f);
        zVarD3.h(-0.13f, -0.39f, 0.09f, -0.82f, 0.48f, -0.94f);
        zVarD3.h(1.53f, -0.5f, 3.53f, -0.66f, 5.36f, -0.45f);
        zVarD3.h(0.41f, 0.05f, 0.71f, 0.42f, 0.66f, 0.83f);
        zVarD3.h(-0.05f, 0.41f, -0.42f, 0.71f, -0.83f, 0.66f);
        zVarD3.h(-1.62f, -0.19f, -3.39f, -0.04f, -4.73f, 0.39f);
        zVarD3.g(14.13f, 13.66f, 14.05f, 13.67f, 13.98f, 13.67f);
        zVarD3.f();
        C0620e.a(c0620e, zVarD3.f883d, s5);
        S s6 = new S(j4);
        z zVarD4 = j.d(13.98f, 16.33f);
        zVarD4.h(-0.32f, 0.0f, -0.61f, -0.2f, -0.71f, -0.52f);
        zVarD4.h(-0.13f, -0.39f, 0.09f, -0.82f, 0.48f, -0.94f);
        zVarD4.h(1.53f, -0.5f, 3.53f, -0.66f, 5.36f, -0.45f);
        zVarD4.h(0.41f, 0.05f, 0.71f, 0.42f, 0.66f, 0.83f);
        zVarD4.h(-0.05f, 0.41f, -0.42f, 0.7f, -0.83f, 0.66f);
        zVarD4.h(-1.62f, -0.19f, -3.39f, -0.04f, -4.73f, 0.39f);
        zVarD4.g(14.13f, 16.32f, 14.05f, 16.33f, 13.98f, 16.33f);
        zVarD4.f();
        C0620e.a(c0620e, zVarD4.f883d, s6);
        C0621f c0621fB = c0620e.b();
        f8947d = c0621fB;
        return c0621fB;
    }

    public static final C0621f S() {
        C0621f c0621f = f8948e;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.Palette", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = p031i0.G.f8411a;
        S s3 = new S(C0518u.f7293b);
        z zVarD = j.d(12.0f, 2.0f);
        zVarD.g(6.49f, 2.0f, 2.0f, 6.49f, 2.0f, 12.0f);
        zVarD.o(4.49f, 10.0f, 10.0f, 10.0f);
        zVarD.h(1.38f, 0.0f, 2.5f, -1.12f, 2.5f, -2.5f);
        zVarD.h(0.0f, -0.61f, -0.23f, -1.2f, -0.64f, -1.67f);
        zVarD.h(-0.08f, -0.1f, -0.13f, -0.21f, -0.13f, -0.33f);
        zVarD.h(0.0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f);
        zVarD.i(16.0f);
        zVarD.h(3.31f, 0.0f, 6.0f, -2.69f, 6.0f, -6.0f);
        zVarD.g(22.0f, 6.04f, 17.51f, 2.0f, 12.0f, 2.0f);
        zVarD.f();
        zVarD.m(17.5f, 13.0f);
        zVarD.h(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        zVarD.h(0.0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
        zVarD.o(1.5f, 0.67f, 1.5f, 1.5f);
        zVarD.g(19.0f, 12.33f, 18.33f, 13.0f, 17.5f, 13.0f);
        zVarD.f();
        zVarD.m(14.5f, 9.0f);
        zVarD.g(13.67f, 9.0f, 13.0f, 8.33f, 13.0f, 7.5f);
        zVarD.g(13.0f, 6.67f, 13.67f, 6.0f, 14.5f, 6.0f);
        zVarD.n(16.0f, 6.67f, 16.0f, 7.5f);
        zVarD.g(16.0f, 8.33f, 15.33f, 9.0f, 14.5f, 9.0f);
        zVarD.f();
        zVarD.m(5.0f, 11.5f);
        zVarD.g(5.0f, 10.67f, 5.67f, 10.0f, 6.5f, 10.0f);
        zVarD.n(8.0f, 10.67f, 8.0f, 11.5f);
        zVarD.g(8.0f, 12.33f, 7.33f, 13.0f, 6.5f, 13.0f);
        zVarD.n(5.0f, 12.33f, 5.0f, 11.5f);
        zVarD.f();
        zVarD.m(11.0f, 7.5f);
        zVarD.g(11.0f, 8.33f, 10.33f, 9.0f, 9.5f, 9.0f);
        zVarD.n(8.0f, 8.33f, 8.0f, 7.5f);
        zVarD.g(8.0f, 6.67f, 8.67f, 6.0f, 9.5f, 6.0f);
        zVarD.n(11.0f, 6.67f, 11.0f, 7.5f);
        zVarD.f();
        C0620e.a(c0620e, zVarD.f883d, s3);
        C0621f c0621fB = c0620e.b();
        f8948e = c0621fB;
        return c0621fB;
    }

    public static final C0621f T() {
        C0621f c0621f = f8949f;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.QueueMusic", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = p031i0.G.f8411a;
        S s3 = new S(C0518u.f7293b);
        z zVar = new z(3, false);
        zVar.m(14.0f, 6.0f);
        zVar.k(4.0f, 6.0f);
        zVar.h(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        zVar.o(0.45f, 1.0f, 1.0f, 1.0f);
        zVar.j(10.0f);
        zVar.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        zVar.o(-0.45f, -1.0f, -1.0f, -1.0f);
        zVar.f();
        zVar.m(14.0f, 10.0f);
        zVar.k(4.0f, 10.0f);
        zVar.h(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        zVar.o(0.45f, 1.0f, 1.0f, 1.0f);
        zVar.j(10.0f);
        zVar.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        zVar.o(-0.45f, -1.0f, -1.0f, -1.0f);
        zVar.f();
        zVar.m(4.0f, 16.0f);
        zVar.j(6.0f);
        zVar.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        zVar.o(-0.45f, -1.0f, -1.0f, -1.0f);
        zVar.k(4.0f, 14.0f);
        zVar.h(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        zVar.o(0.45f, 1.0f, 1.0f, 1.0f);
        zVar.f();
        zVar.m(19.0f, 6.0f);
        zVar.h(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        zVar.r(6.18f);
        zVar.h(-0.31f, -0.11f, -0.65f, -0.18f, -1.0f, -0.18f);
        zVar.h(-1.84f, 0.0f, -3.28f, 1.64f, -2.95f, 3.54f);
        zVar.h(0.21f, 1.21f, 1.2f, 2.2f, 2.41f, 2.41f);
        zVar.h(1.9f, 0.33f, 3.54f, -1.11f, 3.54f, -2.95f);
        zVar.k(19.0f, 8.0f);
        zVar.j(2.0f);
        zVar.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        zVar.o(-0.45f, -1.0f, -1.0f, -1.0f);
        zVar.j(-2.0f);
        zVar.f();
        C0620e.a(c0620e, zVar.f883d, s3);
        C0621f c0621fB = c0620e.b();
        f8949f = c0621fB;
        return c0621fB;
    }

    public static y U() {
        return y.f1774j;
    }

    public static final C0621f V() {
        C0621f c0621f = f8950g;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.Settings", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = p031i0.G.f8411a;
        S s3 = new S(C0518u.f7293b);
        z zVarD = j.d(19.5f, 12.0f);
        zVarD.h(0.0f, -0.23f, -0.01f, -0.45f, -0.03f, -0.68f);
        zVarD.l(1.86f, -1.41f);
        zVarD.h(0.4f, -0.3f, 0.51f, -0.86f, 0.26f, -1.3f);
        zVarD.l(-1.87f, -3.23f);
        zVarD.h(-0.25f, -0.44f, -0.79f, -0.62f, -1.25f, -0.42f);
        zVarD.l(-2.15f, 0.91f);
        zVarD.h(-0.37f, -0.26f, -0.76f, -0.49f, -1.17f, -0.68f);
        zVarD.l(-0.29f, -2.31f);
        zVarD.g(14.8f, 2.38f, 14.37f, 2.0f, 13.87f, 2.0f);
        zVarD.j(-3.73f);
        zVarD.g(9.63f, 2.0f, 9.2f, 2.38f, 9.14f, 2.88f);
        zVarD.k(8.85f, 5.19f);
        zVarD.h(-0.41f, 0.19f, -0.8f, 0.42f, -1.17f, 0.68f);
        zVarD.k(5.53f, 4.96f);
        zVarD.h(-0.46f, -0.2f, -1.0f, -0.02f, -1.25f, 0.42f);
        zVarD.k(2.41f, 8.62f);
        zVarD.h(-0.25f, 0.44f, -0.14f, 0.99f, 0.26f, 1.3f);
        zVarD.l(1.86f, 1.41f);
        zVarD.g(4.51f, 11.55f, 4.5f, 11.77f, 4.5f, 12.0f);
        zVarD.o(0.01f, 0.45f, 0.03f, 0.68f);
        zVarD.l(-1.86f, 1.41f);
        zVarD.h(-0.4f, 0.3f, -0.51f, 0.86f, -0.26f, 1.3f);
        zVarD.l(1.87f, 3.23f);
        zVarD.h(0.25f, 0.44f, 0.79f, 0.62f, 1.25f, 0.42f);
        zVarD.l(2.15f, -0.91f);
        zVarD.h(0.37f, 0.26f, 0.76f, 0.49f, 1.17f, 0.68f);
        zVarD.l(0.29f, 2.31f);
        zVarD.g(9.2f, 21.62f, 9.63f, 22.0f, 10.13f, 22.0f);
        zVarD.j(3.73f);
        zVarD.h(0.5f, 0.0f, 0.93f, -0.38f, 0.99f, -0.88f);
        zVarD.l(0.29f, -2.31f);
        zVarD.h(0.41f, -0.19f, 0.8f, -0.42f, 1.17f, -0.68f);
        zVarD.l(2.15f, 0.91f);
        zVarD.h(0.46f, 0.2f, 1.0f, 0.02f, 1.25f, -0.42f);
        zVarD.l(1.87f, -3.23f);
        zVarD.h(0.25f, -0.44f, 0.14f, -0.99f, -0.26f, -1.3f);
        zVarD.l(-1.86f, -1.41f);
        zVarD.g(19.49f, 12.45f, 19.5f, 12.23f, 19.5f, 12.0f);
        zVarD.f();
        zVarD.m(12.04f, 15.5f);
        zVarD.h(-1.93f, 0.0f, -3.5f, -1.57f, -3.5f, -3.5f);
        zVarD.o(1.57f, -3.5f, 3.5f, -3.5f);
        zVarD.o(3.5f, 1.57f, 3.5f, 3.5f);
        zVarD.n(13.97f, 15.5f, 12.04f, 15.5f);
        zVarD.f();
        C0620e.a(c0620e, zVarD.f883d, s3);
        C0621f c0621fB = c0620e.b();
        f8950g = c0621fB;
        return c0621fB;
    }

    public static final C0621f W() {
        C0621f c0621f = f8951h;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.Tune", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = p031i0.G.f8411a;
        S s3 = new S(C0518u.f7293b);
        z zVarD = j.d(3.0f, 18.0f);
        zVarD.h(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        zVarD.j(5.0f);
        zVarD.r(-2.0f);
        zVarD.k(4.0f, 17.0f);
        zVarD.h(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        zVarD.f();
        zVarD.m(3.0f, 6.0f);
        zVarD.h(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        zVarD.j(9.0f);
        zVarD.k(13.0f, 5.0f);
        zVarD.k(4.0f, 5.0f);
        zVarD.h(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        zVarD.f();
        zVarD.m(13.0f, 20.0f);
        zVarD.r(-1.0f);
        zVarD.j(7.0f);
        zVarD.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        zVarD.o(-0.45f, -1.0f, -1.0f, -1.0f);
        zVarD.j(-7.0f);
        zVarD.r(-1.0f);
        zVarD.h(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        zVarD.o(-1.0f, 0.45f, -1.0f, 1.0f);
        zVarD.r(4.0f);
        zVarD.h(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        zVarD.o(1.0f, -0.45f, 1.0f, -1.0f);
        zVarD.f();
        zVarD.m(7.0f, 10.0f);
        zVarD.r(1.0f);
        zVarD.k(4.0f, 11.0f);
        zVarD.h(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        zVarD.o(0.45f, 1.0f, 1.0f, 1.0f);
        zVarD.j(3.0f);
        zVarD.r(1.0f);
        zVarD.h(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        zVarD.o(1.0f, -0.45f, 1.0f, -1.0f);
        zVarD.r(-4.0f);
        zVarD.h(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        zVarD.o(-1.0f, 0.45f, -1.0f, 1.0f);
        zVarD.f();
        zVarD.m(21.0f, 12.0f);
        zVarD.h(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        zVarD.j(-9.0f);
        zVarD.r(2.0f);
        zVarD.j(9.0f);
        zVarD.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        zVarD.f();
        zVarD.m(16.0f, 9.0f);
        zVarD.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        zVarD.k(17.0f, 7.0f);
        zVarD.j(3.0f);
        zVarD.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        zVarD.o(-0.45f, -1.0f, -1.0f, -1.0f);
        zVarD.j(-3.0f);
        zVarD.k(17.0f, 4.0f);
        zVarD.h(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        zVarD.o(-1.0f, 0.45f, -1.0f, 1.0f);
        zVarD.r(4.0f);
        zVarD.h(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        zVarD.f();
        C0620e.a(c0620e, zVarD.f883d, s3);
        C0621f c0621fB = c0620e.b();
        f8951h = c0621fB;
        return c0621fB;
    }

    public static final int X(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        if (action != 0) {
            return action != 1 ? 0 : 1;
        }
        return 2;
    }

    public static final int Y(int i4, int i5) {
        return (i4 >> i5) & 31;
    }

    public static final boolean Z(e eVar) {
        float fB = p005b0.a.b(eVar.f7070e);
        long j4 = eVar.f7070e;
        if (fB == p005b0.a.c(j4)) {
            float fB2 = p005b0.a.b(j4);
            long j5 = eVar.f7071f;
            if (fB2 == p005b0.a.b(j5) && p005b0.a.b(j4) == p005b0.a.c(j5)) {
                float fB3 = p005b0.a.b(j4);
                long j6 = eVar.f7072g;
                if (fB3 == p005b0.a.b(j6) && p005b0.a.b(j4) == p005b0.a.c(j6)) {
                    float fB4 = p005b0.a.b(j4);
                    long j7 = eVar.f7073h;
                    if (fB4 == p005b0.a.b(j7) && p005b0.a.b(j4) == p005b0.a.c(j7)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final void a(final String str, final Palette palette, final q qVar, final String str2, final float f4, final String str3, C0127p c0127p, final int i4) {
        int i5;
        String strConcat;
        E2.l.e("artStyle", str);
        E2.l.e("palette", palette);
        c0127p.X(-304236165);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.g(str) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.g(palette) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.g(qVar) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= c0127p.g(str2) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= c0127p.d(f4) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i5 |= c0127p.g(str3) ? 131072 : androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((74899 & i5) == 74898 && c0127p.C()) {
            c0127p.Q();
        } else {
            q qVarN = G2.a.n(qVar, p086x.e.a(f4));
            p069s0.H hE = AbstractC0790n.e(V.b.f3661d, false);
            int i6 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            q qVarD = V.a.d(c0127p, qVarN);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, hE);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
            C0809h c0809h = C0811j.f11352g;
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i6))) {
                a.h(i6, c0127p, i6, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD);
            int i7 = (i5 & 14) | RendererCapabilities.DECODER_SUPPORT_MASK | (i5 & 112);
            FillElement fillElement = androidx.compose.foundation.layout.a.f5764c;
            e(str, palette, fillElement, null, c0127p, i7);
            c0127p.V(-621749694);
            if (str2 != null && !N2.o.G0(str2)) {
                h hVar = new h((Context) c0127p.l(AndroidCompositionLocals_androidKt.f5871b));
                hVar.f2813c = str2;
                hVar.b(768);
                hVar.f2819i = R1.b.f3030a;
                hVar.f2815e = new N1.b(str2);
                hVar.f2816f = str2;
                P1.i iVarA = hVar.a();
                if (str3 == null || (strConcat = str3.concat(" cover artwork")) == null) {
                    strConcat = "Cover artwork";
                }
                t.b(iVarA, strConcat, fillElement, c0127p, 1573248);
            }
            c0127p.q(false);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new D2.e() { // from class: V1.K
                @Override // D2.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = C0103d.Z(i4 | 1);
                    float f5 = f4;
                    String str4 = str3;
                    p046m0.d.a(str, palette, qVar, str2, f5, str4, (C0127p) obj, iZ);
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    public static String a0(String str, Object... objArr) {
        int iIndexOf;
        String string;
        int i4 = 0;
        for (int i5 = 0; i5 < objArr.length; i5++) {
            Object obj = objArr[i5];
            if (obj == null) {
                string = "null";
            } else {
                try {
                    string = obj.toString();
                } catch (Exception e4) {
                    String str2 = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
                    Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for " + str2, (Throwable) e4);
                    string = "<" + str2 + " threw " + e4.getClass().getName() + ">";
                }
            }
            objArr[i5] = string;
        }
        StringBuilder sb = new StringBuilder((objArr.length * 16) + str.length());
        int i6 = 0;
        while (i4 < objArr.length && (iIndexOf = str.indexOf("%s", i6)) != -1) {
            sb.append((CharSequence) str, i6, iIndexOf);
            sb.append(objArr[i4]);
            i6 = iIndexOf + 2;
            i4++;
        }
        sb.append((CharSequence) str, i6, str.length());
        if (i4 < objArr.length) {
            sb.append(" [");
            sb.append(objArr[i4]);
            for (int i7 = i4 + 1; i7 < objArr.length; i7++) {
                sb.append(", ");
                sb.append(objArr[i7]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static final void b(Track track, j4 j4Var, S2 s3, q qVar, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(-851900599);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(track) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.i(j4Var) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.i(s3) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= c0127p.g(qVar) ? 2048 : 1024;
        }
        if ((i5 & 1171) == 1170 && c0127p.C()) {
            c0127p.Q();
        } else {
            Palette palette = track.getPalette();
            boolean zW = C0.w(c0127p);
            Object id = track.getId();
            c0127p.V(1033581927);
            boolean zG = c0127p.g(id);
            Object objL = c0127p.L();
            Object obj = C0119l.f2024a;
            W w3 = W.f1975i;
            if (zG || objL == obj) {
                objL = C0103d.N(Float.valueOf(0.0f), w3);
                c0127p.f0(objL);
            }
            InterfaceC0102c0 interfaceC0102c0 = (InterfaceC0102c0) objL;
            c0127p.q(false);
            Object id2 = track.getId();
            c0127p.V(1033583815);
            boolean zG2 = c0127p.g(id2);
            Object objL2 = c0127p.L();
            if (zG2 || objL2 == obj) {
                objL2 = C0103d.N(Float.valueOf(0.0f), w3);
                c0127p.f0(objL2);
            }
            InterfaceC0102c0 interfaceC0102c1 = (InterfaceC0102c0) objL2;
            c0127p.q(false);
            V.g gVar = V.b.f3674q;
            C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, gVar, c0127p, 48);
            int i6 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            q qVarD = V.a.d(c0127p, qVar);
            InterfaceC0812k.f11355c.getClass();
            D2.a aVar = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(aVar);
            } else {
                c0127p.i0();
            }
            C0809h c0809h = C0811j.f11351f;
            C0103d.V(c0809h, c0127p, c0798wA);
            C0809h c0809h2 = C0811j.f11350e;
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N);
            C0809h c0809h3 = C0811j.f11352g;
            int i7 = i5;
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i6))) {
                a.h(i6, c0127p, i6, c0809h3);
            }
            C0809h c0809h4 = C0811j.f11349d;
            C0103d.V(c0809h4, c0127p, qVarD);
            n nVar = n.f3688a;
            q qVarD2 = androidx.compose.foundation.layout.a.d(androidx.compose.foundation.layout.a.h(nVar, 1.0f));
            String id3 = track.getId();
            c0127p.V(-1978678013);
            boolean zG3 = c0127p.g(interfaceC0102c0) | c0127p.g(interfaceC0102c1) | c0127p.i(s3);
            Object objL3 = c0127p.L();
            if (zG3 || objL3 == obj) {
                objL3 = new C0271m3(interfaceC0102c0, interfaceC0102c1, s3, null);
                c0127p.f0(objL3);
            }
            c0127p.q(false);
            q qVarA = w.a(qVarD2, id3, (D2.e) objL3);
            p069s0.H hE = AbstractC0790n.e(V.b.f3665h, false);
            int i8 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
            q qVarD3 = V.a.d(c0127p, qVarA);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(aVar);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h, c0127p, hE);
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N2);
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i8))) {
                a.h(i8, c0127p, i8, c0809h3);
            }
            C0103d.V(c0809h4, c0127p, qVarD3);
            c0127p.V(-1953357893);
            boolean zG4 = c0127p.g(palette);
            Object objL4 = c0127p.L();
            if (zG4 || objL4 == obj) {
                objL4 = new I1(palette, 1);
                c0127p.f0(objL4);
            }
            c0127p.q(false);
            FillElement fillElement = androidx.compose.foundation.layout.a.f5764c;
            p016e1.f.a(fillElement, (D2.c) objL4, c0127p, 6);
            c0127p.V(-1953340119);
            float f4 = zW ? 268 : ((Configuration) c0127p.l(AndroidCompositionLocals_androidKt.f5870a)).screenHeightDp * 0.44f;
            c0127p.q(false);
            q qVarT = androidx.compose.foundation.layout.a.t(nVar, f4);
            c0127p.V(-1953333935);
            boolean zG5 = c0127p.g(interfaceC0102c0) | c0127p.g(interfaceC0102c1);
            Object objL5 = c0127p.L();
            if (zG5 || objL5 == obj) {
                objL5 = new C0211a3(interfaceC0102c0, interfaceC0102c1, 0);
                c0127p.f0(objL5);
            }
            c0127p.q(false);
            float f5 = 32;
            q qVarN = G2.a.n(a.z0(androidx.compose.ui.graphics.a.a(qVarT, (D2.c) objL5), 26, p086x.e.a(f5), 24), p086x.e.a(f5));
            c0127p.V(-1953323142);
            boolean zI = c0127p.i(s3) | c0127p.i(track);
            Object objL6 = c0127p.L();
            if (zI || objL6 == obj) {
                objL6 = new P(s3, track, 8);
                c0127p.f0(objL6);
            }
            c0127p.q(false);
            q qVarF = androidx.compose.foundation.a.f(qVarN, false, null, null, (D2.a) objL6, 7);
            p069s0.H hE2 = AbstractC0790n.e(V.b.f3661d, false);
            int i9 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
            q qVarD4 = V.a.d(c0127p, qVarF);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(aVar);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h, c0127p, hE2);
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N3);
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i9))) {
                a.h(i9, c0127p, i9, c0809h3);
            }
            C0103d.V(c0809h4, c0127p, qVarD4);
            g(track, j4Var.f4697b.getArtworkTransition(), j4Var.f4697b.getReducedMotion(), fillElement, f5, c0127p, (i7 & 14) | 27648);
            Float fValueOf = Float.valueOf(0.0f);
            long j4 = C0518u.f7295d;
            i iVar = new i(fValueOf, new C0518u(C0518u.c(0.22f, j4)));
            Float fValueOf2 = Float.valueOf(0.25f);
            long j5 = C0518u.f7298g;
            AbstractC0790n.a(androidx.compose.foundation.a.a(fillElement, E.p(new i[]{iVar, new i(fValueOf2, new C0518u(j5)), new i(Float.valueOf(0.75f), new C0518u(j5)), new i(Float.valueOf(1.0f), new C0518u(C0518u.c(0.1f, j4)))}, 0L, 0L, 14)), c0127p, 6);
            c0127p.q(true);
            c0127p.q(true);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 8));
            p072t.I.a(androidx.compose.foundation.layout.a.h(nVar, 1.0f), new C0782f(7, new C0042a(9, gVar)), AbstractC0785i.h(6), 0, 0, null, R.f.b(-1033600242, new C0276n3(track, j4Var, 0), c0127p), c0127p, 1573302, 56);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new L(track, j4Var, s3, qVar, i4, 3);
        }
    }

    public static com.google.common.util.concurrent.B b0(ExecutorService executorService) {
        if (executorService instanceof com.google.common.util.concurrent.B) {
            return (com.google.common.util.concurrent.B) executorService;
        }
        return executorService instanceof ScheduledExecutorService ? new F((ScheduledExecutorService) executorService) : new com.google.common.util.concurrent.C(executorService);
    }

    public static final float c(InterfaceC0102c0 interfaceC0102c0) {
        return ((Number) interfaceC0102c0.getValue()).floatValue();
    }

    public static MappedByteBuffer c0(Context context, Uri uri) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return map;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public static final float d(InterfaceC0102c0 interfaceC0102c0) {
        return ((Number) interfaceC0102c0.getValue()).floatValue();
    }

    public static final P0.i d0(p005b0.d dVar) {
        return new P0.i(Math.round(dVar.f7062a), Math.round(dVar.f7063b), Math.round(dVar.f7064c), Math.round(dVar.f7065d));
    }

    public static final void e(String str, Palette palette, q qVar, String str2, C0127p c0127p, int i4) {
        int i5;
        E2.l.e(TtmlNode.TAG_STYLE, str);
        E2.l.e("palette", palette);
        c0127p.X(-492180132);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.g(str) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.g(palette) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.g(qVar) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && c0127p.C()) {
            c0127p.Q();
        } else {
            String key = palette.getKey();
            c0127p.V(205608730);
            int i6 = i5 & 14;
            boolean zG = c0127p.g(key) | (i6 == 4);
            Object objL = c0127p.L();
            W w3 = C0119l.f2024a;
            if (zG || objL == w3) {
                objL = new I(palette);
                c0127p.f0(objL);
            }
            I i7 = (I) objL;
            c0127p.q(false);
            c0127p.V(205612083);
            boolean zG2 = c0127p.g(i7) | (i6 == 4);
            Object objL2 = c0127p.L();
            if (zG2 || objL2 == w3) {
                objL2 = new R2.c(str, i7, 2);
                c0127p.f0(objL2);
            }
            c0127p.q(false);
            p016e1.f.a(qVar, (D2.c) objL2, c0127p, (i5 >> 6) & 14);
            str2 = "";
        }
        String str3 = str2;
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new L(str, palette, qVar, str3, i4);
        }
    }

    public static final void e0(p015e0.d dVar, float f4, float f5, float f6, long j4, float f7) {
        p015e0.d.C(dVar, E.q(m.u(new C0518u(C0518u.c(f7, j4)), new C0518u(C0518u.c(0.0f, j4))), a.P(f4, f5), f6, 8), f6, a.P(f4, f5), 0.0f, 120);
    }

    public static final void f(j4 j4Var, S2 s3, q qVar, C0127p c0127p, int i4) {
        int i5;
        E2.l.e("state", j4Var);
        E2.l.e("vm", s3);
        c0127p.X(-206579656);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(j4Var) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.i(s3) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.g(qVar) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && c0127p.C()) {
            c0127p.Q();
        } else {
            Track track = (Track) j4Var.f4700e.get(j4Var.E);
            if (track == null) {
                C0133s0 c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new C0326y(j4Var, s3, qVar, i4, 1);
                    return;
                }
                return;
            }
            W1.a aVar = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
            boolean zContains = j4Var.f4699d.getLikedTrackIds().contains(track.getId());
            InterfaceC0102c0 interfaceC0102c0X = C0103d.x(s3.f4230p, c0127p);
            double d4 = j4Var.f4680G;
            float fA = d4 > 0.0d ? (float) b.A(((X2) interfaceC0102c0X.getValue()).f4372a / d4, 0.0d, 1.0d) : 0.0f;
            q qVarH = androidx.compose.foundation.layout.a.h(qVar, 1.0f);
            c0127p.V(-286911297);
            boolean zI = c0127p.i(s3);
            Object objL = c0127p.L();
            if (zI || objL == C0119l.f2024a) {
                objL = new C0219c1(s3, 25);
                c0127p.f0(objL);
            }
            c0127p.q(false);
            float f4 = 0;
            C0.l(androidx.compose.foundation.a.f(qVarH, false, null, null, (D2.a) objL, 7), 24, new Z(f4, f4, f4, f4), 14, 0.0f, R.f.b(2114160775, new C0281o3(aVar, track, zContains, s3, j4Var, bVar, fA), c0127p), c0127p, 200112, 16);
        }
        C0133s0 c0133s0U2 = c0127p.u();
        if (c0133s0U2 != null) {
            c0133s0U2.f2101d = new C0326y(j4Var, s3, qVar, i4, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0314  */
    /* JADX WARN: Code duplicated, block: B:124:0x0340  */
    /* JADX WARN: Code duplicated, block: B:125:0x0344  */
    /* JADX WARN: Code duplicated, block: B:130:0x035f  */
    /* JADX WARN: Code duplicated, block: B:146:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:149:0x0419  */
    /* JADX WARN: Code duplicated, block: B:151:0x041e  */
    /* JADX WARN: Code duplicated, block: B:161:0x0445  */
    /* JADX WARN: Code duplicated, block: B:162:0x044c  */
    /* JADX WARN: Code duplicated, block: B:164:0x046f  */
    /* JADX WARN: Code duplicated, block: B:166:0x047b  */
    /* JADX WARN: Code duplicated, block: B:167:0x047e  */
    /* JADX WARN: Code duplicated, block: B:170:0x049b  */
    /* JADX WARN: Code duplicated, block: B:173:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:174:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:179:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:181:0x0501  */
    /* JADX WARN: Code duplicated, block: B:183:0x0510 A[PHI: r1 r5 r10
      0x0510: PHI (r1v22 com.ar.music.app.data.Track) = (r1v16 com.ar.music.app.data.Track), (r1v24 com.ar.music.app.data.Track) binds: [B:182:0x050e, B:155:0x0428] A[DONT_GENERATE, DONT_INLINE]
      0x0510: PHI (r5v11 com.ar.music.app.data.Track) = (r5v10 com.ar.music.app.data.Track), (r5v22 com.ar.music.app.data.Track) binds: [B:182:0x050e, B:155:0x0428] A[DONT_GENERATE, DONT_INLINE]
      0x0510: PHI (r10v3 V.i) = (r10v1 V.i), (r10v7 V.i) binds: [B:182:0x050e, B:155:0x0428] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:185:0x053d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:186:0x053f  */
    /* JADX WARN: Code duplicated, block: B:189:0x0567  */
    /* JADX WARN: Code duplicated, block: B:190:0x056b  */
    /* JADX WARN: Code duplicated, block: B:193:0x0578  */
    /* JADX WARN: Code duplicated, block: B:195:0x0586  */
    /* JADX WARN: Code duplicated, block: B:197:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:200:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:203:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:204:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:209:0x0606  */
    /* JADX WARN: Code duplicated, block: B:216:0x0685  */
    public static final void g(final Track track, final String str, final boolean z3, final q qVar, final float f4, C0127p c0127p, final int i4) {
        int i5;
        C0643d c0643d;
        boolean z4;
        C0809h c0809h;
        C0809h c0809h2;
        FillElement fillElement;
        Object obj;
        C0809h c0809h3;
        C0809h c0809h4;
        Object obj2;
        float f5;
        C0809h c0809h5;
        boolean z5;
        FillElement fillElement2;
        V.i iVar;
        boolean z6;
        Object obj3;
        C0809h c0809h6;
        int i6;
        int iHashCode;
        Track track2;
        V.i iVar2;
        boolean zI;
        Object objL;
        int i7;
        boolean z7;
        boolean zI2;
        Object objL2;
        int i8;
        boolean zD;
        Object objL3;
        int i9;
        float fB;
        V.i iVar3;
        Object obj4;
        Object obj5;
        boolean zD2;
        Object objL4;
        int i10;
        E2.l.e("transition", str);
        c0127p.X(1644133474);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(track) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.g(str) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.h(z3) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= c0127p.g(qVar) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= c0127p.d(f4) ? 16384 : 8192;
        }
        int i11 = i5;
        if ((i11 & 9363) == 9362 && c0127p.C()) {
            c0127p.Q();
        } else {
            c0127p.V(-1291353105);
            Object objL5 = c0127p.L();
            Object obj6 = C0119l.f2024a;
            W w3 = W.f1975i;
            if (objL5 == obj6) {
                objL5 = C0103d.N(null, w3);
                c0127p.f0(objL5);
            }
            InterfaceC0102c0 interfaceC0102c0 = (InterfaceC0102c0) objL5;
            Object objF = j.f(c0127p, false, -1291351256);
            if (objF == obj6) {
                objF = C0103d.N(track, w3);
                c0127p.f0(objF);
            }
            InterfaceC0102c0 interfaceC0102c1 = (InterfaceC0102c0) objF;
            Object objF2 = j.f(c0127p, false, -1291349535);
            if (objF2 == obj6) {
                objF2 = AbstractC0644e.a(1.0f);
                c0127p.f0(objF2);
            }
            C0643d c0643d2 = (C0643d) objF2;
            c0127p.q(false);
            String id = track.getId();
            c0127p.V(-1291347232);
            boolean zI3 = c0127p.i(track) | ((i11 & 896) == 256) | c0127p.i(c0643d2);
            Object objL6 = c0127p.L();
            if (zI3 || objL6 == obj6) {
                c0643d = c0643d2;
                z4 = false;
                Object c0286p3 = new C0286p3(interfaceC0102c1, track, interfaceC0102c0, z3, c0643d, null);
                c0127p.f0(c0286p3);
                objL6 = c0286p3;
            } else {
                c0643d = c0643d2;
                z4 = false;
            }
            c0127p.q(z4);
            C0103d.g((D2.e) objL6, c0127p, id);
            float fFloatValue = ((Number) c0643d.d()).floatValue();
            Track track3 = (Track) interfaceC0102c0.getValue();
            boolean z8 = (track3 == null || fFloatValue >= 1.0f) ? z4 : true;
            q qVarN = G2.a.n(qVar, p086x.e.a(f4));
            V.i iVar4 = V.b.f3661d;
            p069s0.H hE = AbstractC0790n.e(iVar4, z4);
            int i12 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            q qVarD = V.a.d(c0127p, qVarN);
            InterfaceC0812k.f11355c.getClass();
            D2.a aVar = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(aVar);
            } else {
                c0127p.i0();
            }
            C0809h c0809h7 = C0811j.f11351f;
            C0103d.V(c0809h7, c0127p, hE);
            C0809h c0809h8 = C0811j.f11350e;
            C0103d.V(c0809h8, c0127p, interfaceC0124n0N);
            C0809h c0809h9 = C0811j.f11352g;
            if (c0127p.f2058O) {
                c0809h = c0809h7;
            } else {
                c0809h = c0809h7;
                if (!E2.l.a(c0127p.L(), Integer.valueOf(i12))) {
                }
                c0809h2 = C0811j.f11349d;
                C0103d.V(c0809h2, c0127p, qVarD);
                c0127p.V(-650954913);
                fillElement = androidx.compose.foundation.layout.a.f5764c;
                if (z8 || track3 == null) {
                    obj = "disappear";
                    c0809h3 = c0809h9;
                    c0809h4 = c0809h2;
                    obj2 = "scatter";
                    f5 = f4;
                    c0809h5 = c0809h;
                    z5 = true;
                    fillElement2 = fillElement;
                    iVar = iVar4;
                    z6 = false;
                    obj3 = "paper-crush";
                    c0809h6 = c0809h8;
                    i6 = i11;
                } else {
                    int iHashCode2 = str.hashCode();
                    if (iHashCode2 != -177721437) {
                        if (iHashCode2 != 1856142138) {
                            if (iHashCode2 == 1911146174 && str.equals("scatter")) {
                                c0127p.V(-650953346);
                                obj2 = "scatter";
                                fillElement2 = fillElement;
                                i6 = i11;
                                obj = "disappear";
                                C0809h c0809h10 = c0809h;
                                q(track3, fFloatValue, b.B(1.0f - (fFloatValue * fFloatValue), 0.0f, 1.0f), f4, androidx.compose.foundation.layout.a.f5764c, c0127p, ((i11 >> 3) & 7168) | 24576);
                                c0127p.q(false);
                                f5 = f4;
                                iVar = iVar4;
                                obj3 = "paper-crush";
                                c0809h6 = c0809h8;
                                c0809h3 = c0809h9;
                                c0809h5 = c0809h10;
                                c0809h4 = c0809h2;
                                track3 = track3;
                            } else {
                                c0809h4 = c0809h2;
                                obj2 = "scatter";
                                f5 = f4;
                                iVar3 = iVar4;
                                fillElement2 = fillElement;
                                obj4 = "disappear";
                                c0809h3 = c0809h9;
                                c0809h5 = c0809h;
                                obj5 = "paper-crush";
                                c0809h6 = c0809h8;
                                i6 = i11;
                            }
                            z6 = false;
                            z5 = true;
                        } else {
                            obj = "disappear";
                            obj2 = "scatter";
                            iVar3 = iVar4;
                            C0809h c0809h11 = c0809h;
                            fillElement2 = fillElement;
                            i6 = i11;
                            obj5 = "paper-crush";
                            if (str.equals(obj5)) {
                                c0127p.V(-650948030);
                                c0127p.V(-650946191);
                                boolean zD3 = c0127p.d(fFloatValue);
                                Object objL7 = c0127p.L();
                                if (zD3 || objL7 == obj6) {
                                    objL7 = new G1(fFloatValue, 4);
                                    c0127p.f0(objL7);
                                }
                                c0127p.q(false);
                                q qVarA = androidx.compose.ui.graphics.a.a(fillElement2, (D2.c) objL7);
                                p069s0.H hE2 = AbstractC0790n.e(iVar3, false);
                                int i13 = c0127p.f2059P;
                                InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                                q qVarD2 = V.a.d(c0127p, qVarA);
                                c0127p.Z();
                                if (c0127p.f2058O) {
                                    c0127p.m(aVar);
                                } else {
                                    c0127p.i0();
                                }
                                c0809h5 = c0809h11;
                                C0103d.V(c0809h5, c0127p, hE2);
                                c0809h6 = c0809h8;
                                C0103d.V(c0809h6, c0127p, interfaceC0124n0N2);
                                if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i13))) {
                                    c0809h3 = c0809h9;
                                    a.h(i13, c0127p, i13, c0809h3);
                                } else {
                                    c0809h3 = c0809h9;
                                }
                                c0809h4 = c0809h2;
                                C0103d.V(c0809h4, c0127p, qVarD2);
                                f5 = f4;
                                track3 = track3;
                                r(track3, fillElement2, f5, c0127p, ((i6 >> 6) & 896) | 48);
                                z5 = true;
                                c0127p.q(true);
                                c0127p.q(false);
                                iVar = iVar3;
                                obj3 = obj5;
                                z6 = false;
                            } else {
                                f5 = f4;
                                c0809h6 = c0809h8;
                                obj4 = obj;
                                c0809h3 = c0809h9;
                                c0809h5 = c0809h11;
                                c0809h4 = c0809h2;
                                track3 = track3;
                            }
                        }
                        c0127p.V(-650920744);
                        c0127p.V(-650918905);
                        zD2 = c0127p.d(fFloatValue);
                        obj = obj4;
                        objL4 = c0127p.L();
                        if (zD2 || objL4 == obj6) {
                            objL4 = new G1(fFloatValue, 6);
                            c0127p.f0(objL4);
                        }
                        c0127p.q(false);
                        q qVarA2 = androidx.compose.ui.graphics.a.a(fillElement2, (D2.c) objL4);
                        obj3 = obj5;
                        p069s0.H hE3 = AbstractC0790n.e(iVar3, false);
                        i10 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
                        q qVarD3 = V.a.d(c0127p, qVarA2);
                        c0127p.Z();
                        iVar = iVar3;
                        if (c0127p.f2058O) {
                            c0127p.m(aVar);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(c0809h5, c0127p, hE3);
                        C0103d.V(c0809h6, c0127p, interfaceC0124n0N3);
                        if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i10))) {
                            a.h(i10, c0127p, i10, c0809h3);
                        }
                        C0103d.V(c0809h4, c0127p, qVarD3);
                        r(track3, fillElement2, f5, c0127p, ((i6 >> 6) & 896) | 48);
                        c0127p.q(true);
                        c0127p.q(false);
                        z6 = false;
                        z5 = true;
                    } else {
                        c0809h4 = c0809h2;
                        obj2 = "scatter";
                        f5 = f4;
                        iVar3 = iVar4;
                        fillElement2 = fillElement;
                        obj4 = "disappear";
                        c0809h3 = c0809h9;
                        c0809h5 = c0809h;
                        obj5 = "paper-crush";
                        c0809h6 = c0809h8;
                        i6 = i11;
                        if (str.equals(obj4)) {
                            obj = obj4;
                            obj3 = obj5;
                            c0127p.V(-650931897);
                            c0127p.V(-650930058);
                            boolean zD4 = c0127p.d(fFloatValue);
                            Object objL8 = c0127p.L();
                            if (zD4 || objL8 == obj6) {
                                objL8 = new G1(fFloatValue, 5);
                                c0127p.f0(objL8);
                            }
                            c0127p.q(false);
                            q qVarA3 = androidx.compose.ui.graphics.a.a(fillElement2, (D2.c) objL8);
                            p069s0.H hE4 = AbstractC0790n.e(iVar3, false);
                            int i14 = c0127p.f2059P;
                            InterfaceC0124n0 interfaceC0124n0N4 = c0127p.n();
                            q qVarD4 = V.a.d(c0127p, qVarA3);
                            c0127p.Z();
                            iVar = iVar3;
                            if (c0127p.f2058O) {
                                c0127p.m(aVar);
                            } else {
                                c0127p.i0();
                            }
                            C0103d.V(c0809h5, c0127p, hE4);
                            C0103d.V(c0809h6, c0127p, interfaceC0124n0N4);
                            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i14))) {
                                a.h(i14, c0127p, i14, c0809h3);
                            }
                            C0103d.V(c0809h4, c0127p, qVarD4);
                            r(track3, fillElement2, f5, c0127p, ((i6 >> 6) & 896) | 48);
                            z5 = true;
                            c0127p.q(true);
                            z6 = false;
                            c0127p.q(false);
                        } else {
                            c0127p.V(-650920744);
                            c0127p.V(-650918905);
                            zD2 = c0127p.d(fFloatValue);
                            obj = obj4;
                            objL4 = c0127p.L();
                            if (zD2) {
                                objL4 = new G1(fFloatValue, 6);
                                c0127p.f0(objL4);
                            } else {
                                objL4 = new G1(fFloatValue, 6);
                                c0127p.f0(objL4);
                            }
                            c0127p.q(false);
                            q qVarA4 = androidx.compose.ui.graphics.a.a(fillElement2, (D2.c) objL4);
                            obj3 = obj5;
                            p069s0.H hE5 = AbstractC0790n.e(iVar3, false);
                            i10 = c0127p.f2059P;
                            InterfaceC0124n0 interfaceC0124n0N5 = c0127p.n();
                            q qVarD5 = V.a.d(c0127p, qVarA4);
                            c0127p.Z();
                            iVar = iVar3;
                            if (c0127p.f2058O) {
                                c0127p.m(aVar);
                            } else {
                                c0127p.i0();
                            }
                            C0103d.V(c0809h5, c0127p, hE5);
                            C0103d.V(c0809h6, c0127p, interfaceC0124n0N5);
                            if (c0127p.f2058O) {
                                a.h(i10, c0127p, i10, c0809h3);
                            } else {
                                a.h(i10, c0127p, i10, c0809h3);
                            }
                            C0103d.V(c0809h4, c0127p, qVarD5);
                            r(track3, fillElement2, f5, c0127p, ((i6 >> 6) & 896) | 48);
                            c0127p.q(true);
                            c0127p.q(false);
                            z6 = false;
                            z5 = true;
                        }
                    }
                }
                c0127p.q(z6);
                iHashCode = str.hashCode();
                if (iHashCode != -177721437) {
                    track = track;
                    track2 = track3;
                    iVar2 = iVar;
                    if (str.equals(obj)) {
                        c0127p.V(-650882199);
                        c0127p.V(-650880481);
                        zI = c0127p.i(track2) | c0127p.d(fFloatValue);
                        objL = c0127p.L();
                        if (zI || objL == obj6) {
                            objL = new C0221c3(track2, fFloatValue, 1);
                            c0127p.f0(objL);
                        }
                        c0127p.q(false);
                        q qVarA5 = androidx.compose.ui.graphics.a.a(fillElement2, (D2.c) objL);
                        p069s0.H hE6 = AbstractC0790n.e(iVar2, false);
                        i7 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N6 = c0127p.n();
                        q qVarD6 = V.a.d(c0127p, qVarA5);
                        c0127p.Z();
                        if (c0127p.f2058O) {
                            c0127p.m(aVar);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(c0809h5, c0127p, hE6);
                        C0103d.V(c0809h6, c0127p, interfaceC0124n0N6);
                        if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i7))) {
                            a.h(i7, c0127p, i7, c0809h3);
                        }
                        C0103d.V(c0809h4, c0127p, qVarD6);
                        r(track, fillElement2, f5, c0127p, (i6 & 14) | 48 | ((i6 >> 6) & 896));
                        c0127p.q(true);
                        c0127p.q(false);
                    } else {
                        c0127p.V(-650870963);
                        q qVarN2 = G2.a.n(fillElement2, p086x.e.a(((0.55f * fFloatValue) + 0.45f) * f5));
                        c0127p.V(-650865246);
                        zI2 = c0127p.i(track2) | c0127p.d(fFloatValue);
                        objL2 = c0127p.L();
                        if (zI2) {
                            objL2 = new C0221c3(track2, fFloatValue, 2);
                            c0127p.f0(objL2);
                        } else {
                            objL2 = new C0221c3(track2, fFloatValue, 2);
                            c0127p.f0(objL2);
                        }
                        c0127p.q(false);
                        q qVarA6 = androidx.compose.ui.graphics.a.a(qVarN2, (D2.c) objL2);
                        p069s0.H hE7 = AbstractC0790n.e(iVar2, false);
                        i8 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N7 = c0127p.n();
                        q qVarD7 = V.a.d(c0127p, qVarA6);
                        c0127p.Z();
                        if (c0127p.f2058O) {
                            c0127p.m(aVar);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(c0809h5, c0127p, hE7);
                        C0103d.V(c0809h6, c0127p, interfaceC0124n0N7);
                        if (c0127p.f2058O) {
                            a.h(i8, c0127p, i8, c0809h3);
                        } else {
                            a.h(i8, c0127p, i8, c0809h3);
                        }
                        C0103d.V(c0809h4, c0127p, qVarD7);
                        r(track, fillElement2, f5, c0127p, (i6 & 14) | 48 | ((i6 >> 6) & 896));
                        c0127p.q(true);
                        c0127p.q(false);
                    }
                } else if (iHashCode == 1856142138) {
                    track2 = track3;
                    if (str.equals(obj3)) {
                        c0127p.V(-650897710);
                        c0127p.V(-650895992);
                        zD = c0127p.d(fFloatValue) | c0127p.i(track2);
                        objL3 = c0127p.L();
                        if (zD || objL3 == obj6) {
                            objL3 = new C0221c3(fFloatValue, track2);
                            c0127p.f0(objL3);
                        }
                        c0127p.q(false);
                        q qVarA7 = androidx.compose.ui.graphics.a.a(fillElement2, (D2.c) objL3);
                        p069s0.H hE8 = AbstractC0790n.e(iVar, false);
                        i9 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N8 = c0127p.n();
                        q qVarD8 = V.a.d(c0127p, qVarA7);
                        c0127p.Z();
                        if (c0127p.f2058O) {
                            c0127p.m(aVar);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(c0809h5, c0127p, hE8);
                        C0103d.V(c0809h6, c0127p, interfaceC0124n0N8);
                        if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i9))) {
                            a.h(i9, c0127p, i9, c0809h3);
                        }
                        C0103d.V(c0809h4, c0127p, qVarD8);
                        r(track, fillElement2, f5, c0127p, (i6 & 14) | 48 | ((i6 >> 6) & 896));
                        c0127p.q(true);
                        c0127p.q(false);
                    } else {
                        track = track;
                        iVar2 = iVar;
                        c0127p.V(-650870963);
                        q qVarN3 = G2.a.n(fillElement2, p086x.e.a(((0.55f * fFloatValue) + 0.45f) * f5));
                        c0127p.V(-650865246);
                        zI2 = c0127p.i(track2) | c0127p.d(fFloatValue);
                        objL2 = c0127p.L();
                        if (zI2) {
                            objL2 = new C0221c3(track2, fFloatValue, 2);
                            c0127p.f0(objL2);
                        } else {
                            objL2 = new C0221c3(track2, fFloatValue, 2);
                            c0127p.f0(objL2);
                        }
                        c0127p.q(false);
                        q qVarA8 = androidx.compose.ui.graphics.a.a(qVarN3, (D2.c) objL2);
                        p069s0.H hE9 = AbstractC0790n.e(iVar2, false);
                        i8 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N9 = c0127p.n();
                        q qVarD9 = V.a.d(c0127p, qVarA8);
                        c0127p.Z();
                        if (c0127p.f2058O) {
                            c0127p.m(aVar);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(c0809h5, c0127p, hE9);
                        C0103d.V(c0809h6, c0127p, interfaceC0124n0N9);
                        if (c0127p.f2058O) {
                            a.h(i8, c0127p, i8, c0809h3);
                        } else {
                            a.h(i8, c0127p, i8, c0809h3);
                        }
                        C0103d.V(c0809h4, c0127p, qVarD9);
                        r(track, fillElement2, f5, c0127p, (i6 & 14) | 48 | ((i6 >> 6) & 896));
                        c0127p.q(true);
                        c0127p.q(false);
                    }
                } else if (iHashCode == 1911146174 && str.equals(obj2)) {
                    c0127p.V(-650906478);
                    float f6 = 1.0f - fFloatValue;
                    if (track3 != null) {
                        fB = b.B(fFloatValue, 0.0f, 1.0f);
                    } else {
                        fB = 1.0f;
                    }
                    q(track, f6, fB, f4, androidx.compose.foundation.layout.a.f5764c, c0127p, (i6 & 14) | 24576 | ((i6 >> 3) & 7168));
                    c0127p.q(false);
                    track2 = track3;
                } else {
                    track2 = track3;
                    iVar2 = iVar;
                    c0127p.V(-650870963);
                    q qVarN4 = G2.a.n(fillElement2, p086x.e.a(((0.55f * fFloatValue) + 0.45f) * f5));
                    c0127p.V(-650865246);
                    zI2 = c0127p.i(track2) | c0127p.d(fFloatValue);
                    objL2 = c0127p.L();
                    if (zI2 || objL2 == obj6) {
                        objL2 = new C0221c3(track2, fFloatValue, 2);
                        c0127p.f0(objL2);
                    }
                    c0127p.q(false);
                    q qVarA9 = androidx.compose.ui.graphics.a.a(qVarN4, (D2.c) objL2);
                    p069s0.H hE10 = AbstractC0790n.e(iVar2, false);
                    i8 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N10 = c0127p.n();
                    q qVarD10 = V.a.d(c0127p, qVarA9);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(aVar);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h5, c0127p, hE10);
                    C0103d.V(c0809h6, c0127p, interfaceC0124n0N10);
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i8))) {
                        a.h(i8, c0127p, i8, c0809h3);
                    }
                    C0103d.V(c0809h4, c0127p, qVarD10);
                    r(track, fillElement2, f5, c0127p, (i6 & 14) | 48 | ((i6 >> 6) & 896));
                    c0127p.q(true);
                    c0127p.q(false);
                }
                c0127p.V(-650852082);
                if (track2 != null || fFloatValue >= 1.0f) {
                    z7 = false;
                } else {
                    long j4 = C0518u.f7298g;
                    List listU = m.u(new C0518u(j4), new C0518u(C0518u.c(((float) Math.sin(((double) fFloatValue) * 3.141592653589793d)) * 0.28f, C0518u.f7295d)), new C0518u(j4));
                    float f7 = fFloatValue * 1400.0f;
                    z7 = false;
                    AbstractC0790n.a(androidx.compose.foundation.a.a(fillElement2, new C(listU, null, a.P((-200.0f) + f7, 0.0f), a.P(f7 + 200.0f, 900.0f), 0)), c0127p, 0);
                }
                c0127p.q(z7);
                c0127p.q(true);
            }
            a.h(i12, c0127p, i12, c0809h9);
            c0809h2 = C0811j.f11349d;
            C0103d.V(c0809h2, c0127p, qVarD);
            c0127p.V(-650954913);
            fillElement = androidx.compose.foundation.layout.a.f5764c;
            if (z8) {
                obj = "disappear";
                c0809h3 = c0809h9;
                c0809h4 = c0809h2;
                obj2 = "scatter";
                f5 = f4;
                c0809h5 = c0809h;
                z5 = true;
                fillElement2 = fillElement;
                iVar = iVar4;
                z6 = false;
                obj3 = "paper-crush";
                c0809h6 = c0809h8;
                i6 = i11;
            } else {
                obj = "disappear";
                c0809h3 = c0809h9;
                c0809h4 = c0809h2;
                obj2 = "scatter";
                f5 = f4;
                c0809h5 = c0809h;
                z5 = true;
                fillElement2 = fillElement;
                iVar = iVar4;
                z6 = false;
                obj3 = "paper-crush";
                c0809h6 = c0809h8;
                i6 = i11;
            }
            c0127p.q(z6);
            iHashCode = str.hashCode();
            if (iHashCode != -177721437) {
                track = track;
                track2 = track3;
                iVar2 = iVar;
                if (str.equals(obj)) {
                    c0127p.V(-650870963);
                    q qVarN5 = G2.a.n(fillElement2, p086x.e.a(((0.55f * fFloatValue) + 0.45f) * f5));
                    c0127p.V(-650865246);
                    zI2 = c0127p.i(track2) | c0127p.d(fFloatValue);
                    objL2 = c0127p.L();
                    if (zI2) {
                        objL2 = new C0221c3(track2, fFloatValue, 2);
                        c0127p.f0(objL2);
                    } else {
                        objL2 = new C0221c3(track2, fFloatValue, 2);
                        c0127p.f0(objL2);
                    }
                    c0127p.q(false);
                    q qVarA10 = androidx.compose.ui.graphics.a.a(qVarN5, (D2.c) objL2);
                    p069s0.H hE11 = AbstractC0790n.e(iVar2, false);
                    i8 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N11 = c0127p.n();
                    q qVarD11 = V.a.d(c0127p, qVarA10);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(aVar);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h5, c0127p, hE11);
                    C0103d.V(c0809h6, c0127p, interfaceC0124n0N11);
                    if (c0127p.f2058O) {
                        a.h(i8, c0127p, i8, c0809h3);
                    } else {
                        a.h(i8, c0127p, i8, c0809h3);
                    }
                    C0103d.V(c0809h4, c0127p, qVarD11);
                    r(track, fillElement2, f5, c0127p, (i6 & 14) | 48 | ((i6 >> 6) & 896));
                    c0127p.q(true);
                    c0127p.q(false);
                } else {
                    c0127p.V(-650882199);
                    c0127p.V(-650880481);
                    zI = c0127p.i(track2) | c0127p.d(fFloatValue);
                    objL = c0127p.L();
                    if (zI) {
                        objL = new C0221c3(track2, fFloatValue, 1);
                        c0127p.f0(objL);
                    } else {
                        objL = new C0221c3(track2, fFloatValue, 1);
                        c0127p.f0(objL);
                    }
                    c0127p.q(false);
                    q qVarA11 = androidx.compose.ui.graphics.a.a(fillElement2, (D2.c) objL);
                    p069s0.H hE12 = AbstractC0790n.e(iVar2, false);
                    i7 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N12 = c0127p.n();
                    q qVarD12 = V.a.d(c0127p, qVarA11);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(aVar);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h5, c0127p, hE12);
                    C0103d.V(c0809h6, c0127p, interfaceC0124n0N12);
                    if (c0127p.f2058O) {
                        a.h(i7, c0127p, i7, c0809h3);
                    } else {
                        a.h(i7, c0127p, i7, c0809h3);
                    }
                    C0103d.V(c0809h4, c0127p, qVarD12);
                    r(track, fillElement2, f5, c0127p, (i6 & 14) | 48 | ((i6 >> 6) & 896));
                    c0127p.q(true);
                    c0127p.q(false);
                }
            } else if (iHashCode == 1856142138) {
                if (iHashCode == 1911146174) {
                    c0127p.V(-650906478);
                    float f8 = 1.0f - fFloatValue;
                    if (track3 != null) {
                        fB = b.B(fFloatValue, 0.0f, 1.0f);
                    } else {
                        fB = 1.0f;
                    }
                    q(track, f8, fB, f4, androidx.compose.foundation.layout.a.f5764c, c0127p, (i6 & 14) | 24576 | ((i6 >> 3) & 7168));
                    c0127p.q(false);
                    track2 = track3;
                }
                track2 = track3;
                iVar2 = iVar;
                c0127p.V(-650870963);
                q qVarN6 = G2.a.n(fillElement2, p086x.e.a(((0.55f * fFloatValue) + 0.45f) * f5));
                c0127p.V(-650865246);
                zI2 = c0127p.i(track2) | c0127p.d(fFloatValue);
                objL2 = c0127p.L();
                if (zI2) {
                    objL2 = new C0221c3(track2, fFloatValue, 2);
                    c0127p.f0(objL2);
                } else {
                    objL2 = new C0221c3(track2, fFloatValue, 2);
                    c0127p.f0(objL2);
                }
                c0127p.q(false);
                q qVarA12 = androidx.compose.ui.graphics.a.a(qVarN6, (D2.c) objL2);
                p069s0.H hE13 = AbstractC0790n.e(iVar2, false);
                i8 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N13 = c0127p.n();
                q qVarD13 = V.a.d(c0127p, qVarA12);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(aVar);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h5, c0127p, hE13);
                C0103d.V(c0809h6, c0127p, interfaceC0124n0N13);
                if (c0127p.f2058O) {
                    a.h(i8, c0127p, i8, c0809h3);
                } else {
                    a.h(i8, c0127p, i8, c0809h3);
                }
                C0103d.V(c0809h4, c0127p, qVarD13);
                r(track, fillElement2, f5, c0127p, (i6 & 14) | 48 | ((i6 >> 6) & 896));
                c0127p.q(true);
                c0127p.q(false);
            } else {
                track2 = track3;
                if (str.equals(obj3)) {
                    track = track;
                    iVar2 = iVar;
                    c0127p.V(-650870963);
                    q qVarN7 = G2.a.n(fillElement2, p086x.e.a(((0.55f * fFloatValue) + 0.45f) * f5));
                    c0127p.V(-650865246);
                    zI2 = c0127p.i(track2) | c0127p.d(fFloatValue);
                    objL2 = c0127p.L();
                    if (zI2) {
                        objL2 = new C0221c3(track2, fFloatValue, 2);
                        c0127p.f0(objL2);
                    } else {
                        objL2 = new C0221c3(track2, fFloatValue, 2);
                        c0127p.f0(objL2);
                    }
                    c0127p.q(false);
                    q qVarA13 = androidx.compose.ui.graphics.a.a(qVarN7, (D2.c) objL2);
                    p069s0.H hE14 = AbstractC0790n.e(iVar2, false);
                    i8 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N14 = c0127p.n();
                    q qVarD14 = V.a.d(c0127p, qVarA13);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(aVar);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h5, c0127p, hE14);
                    C0103d.V(c0809h6, c0127p, interfaceC0124n0N14);
                    if (c0127p.f2058O) {
                        a.h(i8, c0127p, i8, c0809h3);
                    } else {
                        a.h(i8, c0127p, i8, c0809h3);
                    }
                    C0103d.V(c0809h4, c0127p, qVarD14);
                    r(track, fillElement2, f5, c0127p, (i6 & 14) | 48 | ((i6 >> 6) & 896));
                    c0127p.q(true);
                    c0127p.q(false);
                } else {
                    c0127p.V(-650897710);
                    c0127p.V(-650895992);
                    zD = c0127p.d(fFloatValue) | c0127p.i(track2);
                    objL3 = c0127p.L();
                    if (zD) {
                        objL3 = new C0221c3(fFloatValue, track2);
                        c0127p.f0(objL3);
                    } else {
                        objL3 = new C0221c3(fFloatValue, track2);
                        c0127p.f0(objL3);
                    }
                    c0127p.q(false);
                    q qVarA14 = androidx.compose.ui.graphics.a.a(fillElement2, (D2.c) objL3);
                    p069s0.H hE15 = AbstractC0790n.e(iVar, false);
                    i9 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N15 = c0127p.n();
                    q qVarD15 = V.a.d(c0127p, qVarA14);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(aVar);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h5, c0127p, hE15);
                    C0103d.V(c0809h6, c0127p, interfaceC0124n0N15);
                    if (c0127p.f2058O) {
                        a.h(i9, c0127p, i9, c0809h3);
                    } else {
                        a.h(i9, c0127p, i9, c0809h3);
                    }
                    C0103d.V(c0809h4, c0127p, qVarD15);
                    r(track, fillElement2, f5, c0127p, (i6 & 14) | 48 | ((i6 >> 6) & 896));
                    c0127p.q(true);
                    c0127p.q(false);
                }
            }
            c0127p.V(-650852082);
            if (track2 != null) {
                z7 = false;
            } else {
                z7 = false;
            }
            c0127p.q(z7);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new D2.e() { // from class: V1.d3
                @Override // D2.e
                public final Object invoke(Object obj7, Object obj8) {
                    ((Integer) obj8).getClass();
                    int iZ = C0103d.Z(i4 | 1);
                    Track track4 = track;
                    V.q qVar2 = qVar;
                    float f9 = f4;
                    p046m0.d.g(track4, str, z3, qVar2, f9, (C0127p) obj7, iZ);
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    public static final void h(Track track, j4 j4Var, S2 s3, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(906225167);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(track) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.i(j4Var) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.i(s3) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.a aVar = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
            Settings settings = j4Var.f4697b;
            boolean zContains = j4Var.f4699d.getLikedTrackIds().contains(track.getId());
            boolean z3 = false;
            List list = j4Var.f4702g;
            if (list == null || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (E2.l.a(((DownloadRecord) it.next()).getTrackId(), track.getId())) {
                        z3 = true;
                        break;
                    }
                }
            }
            boolean z4 = z3;
            boolean zContains2 = j4Var.f4705j.contains(track.getId());
            Float f4 = (Float) j4Var.f4706k.get(track.getId());
            int iFloatValue = (int) ((f4 != null ? f4.floatValue() : 0.0f) * 100);
            q qVarH = androidx.compose.foundation.layout.a.h(n.f3688a, 1.0f);
            float f5 = 34;
            float f6 = C0.w(c0127p) ? 16 : 22;
            C0.l(qVarH, f5, new Z(f6, f6, f6, f6), 16, 0.0f, R.f.b(1110159392, new C0291q3(j4Var, aVar, s3, track, bVar, zContains, settings, z4, zContains2, iFloatValue), c0127p), c0127p, 199734, 16);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new V0(track, j4Var, s3, i4, 1);
        }
    }

    public static final void i(Track track, j4 j4Var, S2 s3, C0127p c0127p, int i4) {
        int i5;
        C0810i c0810i;
        C0809h c0809h;
        W1.a aVar;
        c0127p.X(-512031566);
        if ((i4 & 48) == 0) {
            i5 = (c0127p.i(j4Var) ? 32 : 16) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.i(s3) ? 256 : 128;
        }
        if ((i5 & 145) == 144 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.a aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
            n nVar = n.f3688a;
            q qVarH = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
            V.h hVar = V.b.f3671n;
            e0 e0VarB = d0.b(AbstractC0785i.f10859a, hVar, c0127p, 48);
            int i6 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            q qVarD = V.a.d(c0127p, qVarH);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i2 = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i2);
            } else {
                c0127p.i0();
            }
            C0809h c0809h2 = C0811j.f11351f;
            C0103d.V(c0809h2, c0127p, e0VarB);
            C0809h c0809h3 = C0811j.f11350e;
            C0103d.V(c0809h3, c0127p, interfaceC0124n0N);
            C0809h c0809h4 = C0811j.f11352g;
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i6))) {
                a.h(i6, c0127p, i6, c0809h4);
            }
            C0809h c0809h5 = C0811j.f11349d;
            C0103d.V(c0809h5, c0127p, qVarD);
            C0621f c0621fF = l.F();
            float f4 = 42;
            float f5 = 24;
            c0127p.V(515519541);
            boolean zI = c0127p.i(s3);
            Object objL = c0127p.L();
            W w3 = C0119l.f2024a;
            if (zI || objL == w3) {
                objL = new C0219c1(s3, 26);
                c0127p.f0(objL);
            }
            c0127p.q(false);
            C0.k(c0621fF, (D2.a) objL, null, "Minimize player", false, false, f4, f5, null, false, c0127p, 14158848, 820);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 12));
            q qVarG = g0.f10851b.g(1.0f, true);
            C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
            int i7 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
            q qVarD2 = V.a.d(c0127p, qVarG);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0810i = c0810i2;
                c0127p.m(c0810i);
            } else {
                c0810i = c0810i2;
                c0127p.i0();
            }
            C0103d.V(c0809h2, c0127p, c0798wA);
            C0103d.V(c0809h3, c0127p, interfaceC0124n0N2);
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i7))) {
                c0809h = c0809h4;
                a.h(i7, c0127p, i7, c0809h);
            } else {
                c0809h = c0809h4;
            }
            C0103d.V(c0809h5, c0127p, qVarD2);
            C0.i("Now playing", null, null, c0127p, 6, 6);
            float f6 = 2;
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f6));
            e0 e0VarB2 = d0.b(AbstractC0785i.h(6), hVar, c0127p, 54);
            int i8 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
            q qVarD3 = V.a.d(c0127p, nVar);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h2, c0127p, e0VarB2);
            C0103d.V(c0809h3, c0127p, interfaceC0124n0N3);
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i8))) {
                a.h(i8, c0127p, i8, c0809h);
            }
            C0103d.V(c0809h5, c0127p, qVarD3);
            if (j4Var.f4679F) {
                c0127p.V(-1483949933);
                C0.g(true, null, 0L, 4, f6, 11, c0127p, 224262, 6);
                c0127p.q(false);
                aVar = aVar2;
            } else {
                c0127p.V(-1483832660);
                aVar = aVar2;
                AbstractC0078n.a(p3.d.G(), null, androidx.compose.foundation.layout.a.t(nVar, 13), aVar.f5175d, c0127p, 432);
                c0127p.q(false);
            }
            W1.a aVar3 = aVar;
            G.M.b("AR Stream", null, aVar.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, J.b(bVar.f5198e, 0L, l.L(10.5d), null, null, null, l.L(0.5d), 0L, null, null, 16777085), c0127p, 6, 3072, 57338);
            c0127p.q(true);
            c0127p.q(true);
            C0621f c0621fD = p3.d.D();
            float f7 = 19;
            c0127p.V(515546324);
            boolean zI2 = c0127p.i(s3);
            Object objL2 = c0127p.L();
            if (zI2 || objL2 == w3) {
                objL2 = new C0219c1(s3, 27);
                c0127p.f0(objL2);
            }
            c0127p.q(false);
            C0.k(c0621fD, (D2.a) objL2, null, "Open full-screen lyrics", false, false, f4, f7, null, false, c0127p, 14158848, 820);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 8));
            C0621f c0621fT = T();
            float f8 = 20;
            boolean z3 = j4Var.f4711p;
            long j4 = z3 ? aVar3.f5179h : aVar3.f5173b;
            String str = z3 ? "Hide queue" : "Show queue";
            c0127p.V(515553702);
            boolean zI3 = c0127p.i(s3) | c0127p.i(j4Var);
            Object objL3 = c0127p.L();
            if (zI3 || objL3 == w3) {
                objL3 = new Y0(s3, j4Var, 5);
                c0127p.f0(objL3);
            }
            c0127p.q(false);
            C0.k(c0621fT, (D2.a) objL3, null, str, z3, false, f4, f8, new C0518u(j4), false, c0127p, 14155776, 548);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new V0(track, j4Var, s3, i4, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x036f  */
    /* JADX WARN: Code duplicated, block: B:103:0x0373  */
    /* JADX WARN: Code duplicated, block: B:108:0x0390  */
    /* JADX WARN: Code duplicated, block: B:111:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:112:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:117:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:119:0x047f  */
    /* JADX WARN: Code duplicated, block: B:121:0x048b  */
    /* JADX WARN: Code duplicated, block: B:123:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:124:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:129:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:132:0x051b  */
    /* JADX WARN: Code duplicated, block: B:134:0x054a  */
    /* JADX WARN: Code duplicated, block: B:138:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:55:0x017a  */
    /* JADX WARN: Code duplicated, block: B:58:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:60:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:63:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:64:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:69:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:72:0x0206  */
    /* JADX WARN: Code duplicated, block: B:73:0x020c  */
    /* JADX WARN: Code duplicated, block: B:76:0x021d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0246  */
    /* JADX WARN: Code duplicated, block: B:79:0x024a  */
    /* JADX WARN: Code duplicated, block: B:84:0x0265  */
    /* JADX WARN: Code duplicated, block: B:87:0x0297  */
    /* JADX WARN: Code duplicated, block: B:88:0x029b  */
    /* JADX WARN: Code duplicated, block: B:93:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:96:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:98:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:99:0x032d  */
    public static final void j(j4 j4Var, S2 s3, C0127p c0127p, int i4) {
        int i5;
        W1.a aVar;
        C0809h c0809h;
        boolean zG;
        Object objL;
        float f4;
        float f5;
        C0779c c0779c;
        V.g gVar;
        int i6;
        int i7;
        int i8;
        int i9;
        float f6;
        V.g gVar2;
        Settings settings;
        int i10;
        C0127p c0127p2;
        float f7;
        int i11;
        int i12;
        S2 s4;
        boolean z3;
        int i13;
        int i14;
        q qVarH;
        int i15;
        int i16;
        j4 j4Var2 = j4Var;
        int i17 = 18;
        int i18 = 3;
        E2.l.e("state", j4Var2);
        E2.l.e("vm", s3);
        c0127p.X(-190449620);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(j4Var2) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.i(s3) ? 32 : 16;
        }
        int i19 = i5;
        if ((i19 & 19) == 18 && c0127p.C()) {
            c0127p.Q();
            s4 = s3;
            i12 = i4;
        } else {
            Track track = (Track) j4Var2.f4700e.get(j4Var2.E);
            W1.a aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
            boolean z4 = ((Configuration) c0127p.l(AndroidCompositionLocals_androidKt.f5870a)).screenWidthDp >= 980;
            c0127p.V(-130264657);
            boolean zI = c0127p.i(s3);
            Object objL2 = c0127p.L();
            W w3 = C0119l.f2024a;
            if (zI || objL2 == w3) {
                objL2 = new C0246h3(s3, i18);
                c0127p.f0(objL2);
            }
            c0127p.q(false);
            l.c(false, (D2.a) objL2, c0127p, 0, 1);
            c0127p.V(-130263754);
            if (track == null) {
                p064q2.y yVar = p064q2.y.f10150a;
                c0127p.V(-130262225);
                boolean zI2 = c0127p.i(s3);
                Object objL3 = c0127p.L();
                if (zI2 || objL3 == w3) {
                    objL3 = new C0295r3(s3, null);
                    c0127p.f0(objL3);
                }
                c0127p.q(false);
                C0103d.g((D2.e) objL3, c0127p, yVar);
                c0127p.q(false);
                C0133s0 c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new C0237g(j4Var2, s3, i4, i17);
                    return;
                }
                return;
            }
            c0127p.q(false);
            Palette palette = track.getPalette();
            n nVar = n.f3688a;
            boolean z5 = z4;
            C cR = E.r(m.u(new C0518u(aVar2.f5184m), new C0518u(aVar2.f5185n)), 0.0f, 14);
            FillElement fillElement = androidx.compose.foundation.layout.a.f5764c;
            q qVarA = androidx.compose.foundation.a.a(fillElement, cR);
            p069s0.H hE = AbstractC0790n.e(V.b.f3661d, false);
            int i20 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            q qVarD = V.a.d(c0127p, qVarA);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0809h c0809h2 = C0811j.f11351f;
            C0103d.V(c0809h2, c0127p, hE);
            C0809h c0809h3 = C0811j.f11350e;
            C0103d.V(c0809h3, c0127p, interfaceC0124n0N);
            C0809h c0809h4 = C0811j.f11352g;
            if (c0127p.f2058O) {
                aVar = aVar2;
            } else {
                aVar = aVar2;
                if (!E2.l.a(c0127p.L(), Integer.valueOf(i20))) {
                }
                c0809h = C0811j.f11349d;
                C0103d.V(c0809h, c0127p, qVarD);
                c0127p.V(696361313);
                zG = c0127p.g(palette);
                objL = c0127p.L();
                if (zG || objL == w3) {
                    objL = new I1(palette, 2);
                    c0127p.f0(objL);
                }
                c0127p.q(false);
                p016e1.f.a(fillElement, (D2.c) objL, c0127p, 6);
                WeakHashMap weakHashMap = m0.f10883u;
                m0 m0VarF = g0.f(c0127p);
                p073t0.g gVar3 = o0.f10914a;
                q qVarB = V.a.b(fillElement, new f0(3, m0VarF.f10890g));
                if (z5) {
                    f4 = 26;
                } else {
                    f4 = 12;
                }
                f5 = 6;
                q qVarO = androidx.compose.foundation.layout.a.o(qVarB, f4, f5);
                c0779c = AbstractC0785i.f10861c;
                gVar = V.b.f3673p;
                C0798w c0798wA = AbstractC0796u.a(c0779c, gVar, c0127p, 0);
                i6 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                q qVarD2 = V.a.d(c0127p, qVarO);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h2, c0127p, c0798wA);
                C0103d.V(c0809h3, c0127p, interfaceC0124n0N2);
                if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i6))) {
                    a.h(i6, c0127p, i6, c0809h4);
                }
                C0103d.V(c0809h, c0127p, qVarD2);
                int i21 = i19 << 3;
                i7 = i21 & 112;
                i8 = i21 & 896;
                i9 = i21 & AnalyticsListener.EVENT_AUDIO_DECODER_INITIALIZED;
                i(track, j4Var2, s3, c0127p, i9);
                if (z5) {
                    f6 = 14;
                } else {
                    f6 = f5;
                }
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f6));
                gVar2 = V.b.f3674q;
                settings = j4Var2.f4697b;
                if (z5) {
                    c0127p.V(1906418000);
                    e0 e0VarB = d0.b(AbstractC0785i.h(22), V.b.f3670m, c0127p, 6);
                    i13 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
                    q qVarD3 = V.a.d(c0127p, fillElement);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h2, c0127p, e0VarB);
                    C0103d.V(c0809h3, c0127p, interfaceC0124n0N3);
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i13))) {
                        a.h(i13, c0127p, i13, c0809h4);
                    }
                    C0103d.V(c0809h, c0127p, qVarD3);
                    q qVarR = AbstractC0551d.r(androidx.compose.foundation.layout.a.f(g0.f10851b.g(1.05f, true), 1.0f), AbstractC0551d.o(c0127p));
                    C0798w c0798wA2 = AbstractC0796u.a(c0779c, gVar2, c0127p, 48);
                    i14 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N4 = c0127p.n();
                    q qVarD4 = V.a.d(c0127p, qVarR);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h2, c0127p, c0798wA2);
                    C0103d.V(c0809h3, c0127p, interfaceC0124n0N4);
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i14))) {
                        a.h(i14, c0127p, i14, c0809h4);
                    }
                    C0103d.V(c0809h, c0127p, qVarD4);
                    qVarH = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
                    if (1.0f > 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    b(track, j4Var, s3, qVarH.c(new LayoutWeightElement(b.z(1.0f, Float.MAX_VALUE), false)), c0127p, i9);
                    c0127p.V(-1483664321);
                    if (settings.getVisualizer()) {
                        t(j4Var, s3, palette, androidx.compose.foundation.layout.a.j(j.e(nVar, 10, c0127p, nVar, 1.0f), 54), 56, c0127p, (i19 & 14) | 27648 | (i19 & 112));
                    }
                    c0127p.q(false);
                    float f8 = 8;
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(r6, f8));
                    c0127p.q(true);
                    q qVarR2 = AbstractC0551d.r(androidx.compose.foundation.layout.a.f(g0.f10851b.g(1.05f, true), 1.0f), AbstractC0551d.o(c0127p));
                    C0798w c0798wA3 = AbstractC0796u.a(c0779c, gVar, c0127p, 0);
                    i15 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N5 = c0127p.n();
                    q qVarD5 = V.a.d(c0127p, qVarR2);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h2, c0127p, c0798wA3);
                    C0103d.V(c0809h3, c0127p, interfaceC0124n0N5);
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i15))) {
                        a.h(i15, c0127p, i15, c0809h4);
                    }
                    C0103d.V(c0809h, c0127p, qVarD5);
                    j4Var2 = j4Var;
                    h(track, j4Var2, s3, c0127p, i9);
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(r6, 14));
                    c0127p.q(true);
                    q qVarF = androidx.compose.foundation.layout.a.f(androidx.compose.foundation.layout.a.x(r6, 296), 1.0f);
                    C0798w c0798wA4 = AbstractC0796u.a(c0779c, gVar, c0127p, 0);
                    i16 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N6 = c0127p.n();
                    q qVarD6 = V.a.d(c0127p, qVarF);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h2, c0127p, c0798wA4);
                    C0103d.V(c0809h3, c0127p, interfaceC0124n0N6);
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i16))) {
                        a.h(i16, c0127p, i16, c0809h4);
                    }
                    C0103d.V(c0809h, c0127p, qVarD6);
                    C0.i("Up next", null, null, c0127p, 6, 6);
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(r6, 3));
                    G.M.b("Up next", null, aVar.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar.f5201h, c0127p, 6, 0, 65530);
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f8));
                    m(j4Var, s3, fillElement, true, 0, c0127p, (i19 & 14) | 3456 | (i19 & 112), 16);
                    c0127p.q(true);
                    c0127p.q(true);
                    c0127p.q(false);
                    z3 = true;
                    s4 = s3;
                    c0127p2 = c0127p;
                    i12 = i4;
                } else {
                    j4Var2 = j4Var;
                    W1.a aVar3 = aVar;
                    c0127p.V(1907912758);
                    q qVarR3 = AbstractC0551d.r(fillElement, AbstractC0551d.o(c0127p));
                    C0798w c0798wA5 = AbstractC0796u.a(c0779c, gVar2, c0127p, 48);
                    i10 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N7 = c0127p.n();
                    q qVarD7 = V.a.d(c0127p, qVarR3);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h2, c0127p, c0798wA5);
                    C0103d.V(c0809h3, c0127p, interfaceC0124n0N7);
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i10))) {
                        a.h(i10, c0127p, i10, c0809h4);
                    }
                    C0103d.V(c0809h, c0127p, qVarD7);
                    c0127p2 = c0127p;
                    b(track, j4Var, s3, androidx.compose.foundation.layout.a.h(nVar, 1.0f), c0127p, i7 | 3072 | i8);
                    f7 = 10;
                    AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar, f7));
                    c0127p2.V(-1840829452);
                    if (settings.getVisualizer()) {
                        i11 = 12;
                        t(j4Var, s3, palette, androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.a.h(nVar, 1.0f), 44), 44, c0127p, (i19 & 14) | 27648 | (i19 & 112));
                        AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar, f7));
                    } else {
                        i11 = 12;
                    }
                    c0127p2.q(false);
                    h(track, j4Var2, s3, c0127p2, i9);
                    float f9 = 14;
                    i12 = i4;
                    s4 = s3;
                    C0.l(j.e(nVar, i11, c0127p2, nVar, 1.0f), 28, new Z(f9, f9, f9, f9), f5, 0.0f, R.f.b(-1826482523, new C0300s3(j4Var, bVar, aVar3, s3, 0), c0127p2), c0127p, 200118, 16);
                    AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar, 18));
                    z3 = true;
                    c0127p2.q(true);
                    c0127p2.q(false);
                }
                c0127p2.q(z3);
                c0127p2.V(696554820);
                if (j4Var2.f4711p) {
                    n(j4Var2, s4, c0127p2, i19 & 126);
                }
                c0127p2.q(false);
                c0127p2.q(true);
            }
            a.h(i20, c0127p, i20, c0809h4);
            c0809h = C0811j.f11349d;
            C0103d.V(c0809h, c0127p, qVarD);
            c0127p.V(696361313);
            zG = c0127p.g(palette);
            objL = c0127p.L();
            if (zG) {
                objL = new I1(palette, 2);
                c0127p.f0(objL);
            } else {
                objL = new I1(palette, 2);
                c0127p.f0(objL);
            }
            c0127p.q(false);
            p016e1.f.a(fillElement, (D2.c) objL, c0127p, 6);
            WeakHashMap weakHashMap2 = m0.f10883u;
            m0 m0VarF2 = g0.f(c0127p);
            p073t0.g gVar4 = o0.f10914a;
            q qVarB2 = V.a.b(fillElement, new f0(3, m0VarF2.f10890g));
            if (z5) {
                f4 = 26;
            } else {
                f4 = 12;
            }
            f5 = 6;
            q qVarO2 = androidx.compose.foundation.layout.a.o(qVarB2, f4, f5);
            c0779c = AbstractC0785i.f10861c;
            gVar = V.b.f3673p;
            C0798w c0798wA6 = AbstractC0796u.a(c0779c, gVar, c0127p, 0);
            i6 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N8 = c0127p.n();
            q qVarD8 = V.a.d(c0127p, qVarO2);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h2, c0127p, c0798wA6);
            C0103d.V(c0809h3, c0127p, interfaceC0124n0N8);
            if (c0127p.f2058O) {
                a.h(i6, c0127p, i6, c0809h4);
            } else {
                a.h(i6, c0127p, i6, c0809h4);
            }
            C0103d.V(c0809h, c0127p, qVarD8);
            int i22 = i19 << 3;
            i7 = i22 & 112;
            i8 = i22 & 896;
            i9 = i22 & AnalyticsListener.EVENT_AUDIO_DECODER_INITIALIZED;
            i(track, j4Var2, s3, c0127p, i9);
            if (z5) {
                f6 = 14;
            } else {
                f6 = f5;
            }
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f6));
            gVar2 = V.b.f3674q;
            settings = j4Var2.f4697b;
            if (z5) {
                c0127p.V(1906418000);
                e0 e0VarB2 = d0.b(AbstractC0785i.h(22), V.b.f3670m, c0127p, 6);
                i13 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N9 = c0127p.n();
                q qVarD9 = V.a.d(c0127p, fillElement);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h2, c0127p, e0VarB2);
                C0103d.V(c0809h3, c0127p, interfaceC0124n0N9);
                if (c0127p.f2058O) {
                    a.h(i13, c0127p, i13, c0809h4);
                } else {
                    a.h(i13, c0127p, i13, c0809h4);
                }
                C0103d.V(c0809h, c0127p, qVarD9);
                q qVarR4 = AbstractC0551d.r(androidx.compose.foundation.layout.a.f(g0.f10851b.g(1.05f, true), 1.0f), AbstractC0551d.o(c0127p));
                C0798w c0798wA7 = AbstractC0796u.a(c0779c, gVar2, c0127p, 48);
                i14 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N10 = c0127p.n();
                q qVarD10 = V.a.d(c0127p, qVarR4);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h2, c0127p, c0798wA7);
                C0103d.V(c0809h3, c0127p, interfaceC0124n0N10);
                if (c0127p.f2058O) {
                    a.h(i14, c0127p, i14, c0809h4);
                } else {
                    a.h(i14, c0127p, i14, c0809h4);
                }
                C0103d.V(c0809h, c0127p, qVarD10);
                qVarH = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                b(track, j4Var, s3, qVarH.c(new LayoutWeightElement(b.z(1.0f, Float.MAX_VALUE), false)), c0127p, i9);
                c0127p.V(-1483664321);
                if (settings.getVisualizer()) {
                    t(j4Var, s3, palette, androidx.compose.foundation.layout.a.j(j.e(nVar, 10, c0127p, nVar, 1.0f), 54), 56, c0127p, (i19 & 14) | 27648 | (i19 & 112));
                }
                c0127p.q(false);
                float f10 = 8;
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(r6, f10));
                c0127p.q(true);
                q qVarR5 = AbstractC0551d.r(androidx.compose.foundation.layout.a.f(g0.f10851b.g(1.05f, true), 1.0f), AbstractC0551d.o(c0127p));
                C0798w c0798wA8 = AbstractC0796u.a(c0779c, gVar, c0127p, 0);
                i15 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N11 = c0127p.n();
                q qVarD11 = V.a.d(c0127p, qVarR5);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h2, c0127p, c0798wA8);
                C0103d.V(c0809h3, c0127p, interfaceC0124n0N11);
                if (c0127p.f2058O) {
                    a.h(i15, c0127p, i15, c0809h4);
                } else {
                    a.h(i15, c0127p, i15, c0809h4);
                }
                C0103d.V(c0809h, c0127p, qVarD11);
                j4Var2 = j4Var;
                h(track, j4Var2, s3, c0127p, i9);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(r6, 14));
                c0127p.q(true);
                q qVarF2 = androidx.compose.foundation.layout.a.f(androidx.compose.foundation.layout.a.x(r6, 296), 1.0f);
                C0798w c0798wA9 = AbstractC0796u.a(c0779c, gVar, c0127p, 0);
                i16 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N12 = c0127p.n();
                q qVarD12 = V.a.d(c0127p, qVarF2);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h2, c0127p, c0798wA9);
                C0103d.V(c0809h3, c0127p, interfaceC0124n0N12);
                if (c0127p.f2058O) {
                    a.h(i16, c0127p, i16, c0809h4);
                } else {
                    a.h(i16, c0127p, i16, c0809h4);
                }
                C0103d.V(c0809h, c0127p, qVarD12);
                C0.i("Up next", null, null, c0127p, 6, 6);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(r6, 3));
                G.M.b("Up next", null, aVar.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar.f5201h, c0127p, 6, 0, 65530);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f10));
                m(j4Var, s3, fillElement, true, 0, c0127p, (i19 & 14) | 3456 | (i19 & 112), 16);
                c0127p.q(true);
                c0127p.q(true);
                c0127p.q(false);
                z3 = true;
                s4 = s3;
                c0127p2 = c0127p;
                i12 = i4;
            } else {
                j4Var2 = j4Var;
                W1.a aVar4 = aVar;
                c0127p.V(1907912758);
                q qVarR6 = AbstractC0551d.r(fillElement, AbstractC0551d.o(c0127p));
                C0798w c0798wA10 = AbstractC0796u.a(c0779c, gVar2, c0127p, 48);
                i10 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N13 = c0127p.n();
                q qVarD13 = V.a.d(c0127p, qVarR6);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h2, c0127p, c0798wA10);
                C0103d.V(c0809h3, c0127p, interfaceC0124n0N13);
                if (c0127p.f2058O) {
                    a.h(i10, c0127p, i10, c0809h4);
                } else {
                    a.h(i10, c0127p, i10, c0809h4);
                }
                C0103d.V(c0809h, c0127p, qVarD13);
                c0127p2 = c0127p;
                b(track, j4Var, s3, androidx.compose.foundation.layout.a.h(nVar, 1.0f), c0127p, i7 | 3072 | i8);
                f7 = 10;
                AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar, f7));
                c0127p2.V(-1840829452);
                if (settings.getVisualizer()) {
                    i11 = 12;
                    t(j4Var, s3, palette, androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.a.h(nVar, 1.0f), 44), 44, c0127p, (i19 & 14) | 27648 | (i19 & 112));
                    AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar, f7));
                } else {
                    i11 = 12;
                }
                c0127p2.q(false);
                h(track, j4Var2, s3, c0127p2, i9);
                float f11 = 14;
                i12 = i4;
                s4 = s3;
                C0.l(j.e(nVar, i11, c0127p2, nVar, 1.0f), 28, new Z(f11, f11, f11, f11), f5, 0.0f, R.f.b(-1826482523, new C0300s3(j4Var, bVar, aVar4, s3, 0), c0127p2), c0127p, 200118, 16);
                AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar, 18));
                z3 = true;
                c0127p2.q(true);
                c0127p2.q(false);
            }
            c0127p2.q(z3);
            c0127p2.V(696554820);
            if (j4Var2.f4711p) {
                n(j4Var2, s4, c0127p2, i19 & 126);
            }
            c0127p2.q(false);
            c0127p2.q(true);
        }
        C0133s0 c0133s0U2 = c0127p.u();
        if (c0133s0U2 != null) {
            c0133s0U2.f2101d = new C0237g(j4Var2, s4, i12, 19);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x030a  */
    /* JADX WARN: Code duplicated, block: B:102:0x0312  */
    /* JADX WARN: Code duplicated, block: B:105:0x0373  */
    /* JADX WARN: Code duplicated, block: B:60:0x016e  */
    /* JADX WARN: Code duplicated, block: B:61:0x017a  */
    /* JADX WARN: Code duplicated, block: B:67:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:73:0x020c  */
    /* JADX WARN: Code duplicated, block: B:76:0x0246  */
    /* JADX WARN: Code duplicated, block: B:78:0x024e  */
    /* JADX WARN: Code duplicated, block: B:83:0x026e  */
    /* JADX WARN: Code duplicated, block: B:89:0x029c  */
    /* JADX WARN: Code duplicated, block: B:92:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:93:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:98:0x02fc  */
    public static final void k(j4 j4Var, S2 s3, q qVar, C0127p c0127p, int i4) {
        int i5;
        float fA;
        D2.a aVar;
        Object objL;
        boolean zC;
        Object objL2;
        boolean z3;
        boolean zC2;
        Object objL3;
        int i6;
        D2.a aVar2;
        C0809h c0809h;
        boolean zG;
        Object objL4;
        int i7;
        Float f4;
        double dFloatValue;
        E2.l.e("state", j4Var);
        E2.l.e("vm", s3);
        c0127p.X(-1361851426);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(j4Var) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.i(s3) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.g(qVar) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.a aVar3 = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
            c0127p.V(1428393031);
            Object objL5 = c0127p.L();
            Object obj = C0119l.f2024a;
            if (objL5 == obj) {
                objL5 = C0103d.M(1);
                c0127p.f0(objL5);
            }
            C0110g0 c0110g0 = (C0110g0) objL5;
            Object objF = j.f(c0127p, false, 1428394895);
            if (objF == obj) {
                objF = C0103d.N(null, W.f1975i);
                c0127p.f0(objF);
            }
            InterfaceC0102c0 interfaceC0102c0 = (InterfaceC0102c0) objF;
            c0127p.q(false);
            InterfaceC0102c0 interfaceC0102c0X = C0103d.x(s3.f4230p, c0127p);
            double d4 = ((X2) interfaceC0102c0X.getValue()).f4372a;
            Float f5 = (Float) interfaceC0102c0.getValue();
            double d5 = j4Var.f4680G;
            if (f5 != null) {
                fA = f5.floatValue();
            } else {
                fA = d5 > 0.0d ? (float) b.A(d4 / d5, 0.0d, 1.0d) : 0.0f;
            }
            float fA2 = d5 > 0.0d ? (float) b.A(((X2) interfaceC0102c0X.getValue()).f4373b / d5, 0.0d, 1.0d) : 0.0f;
            C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
            int i8 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            q qVarD = V.a.d(c0127p, qVar);
            InterfaceC0812k.f11355c.getClass();
            D2.a aVar4 = C0811j.f11347b;
            c0127p.Z();
            float f6 = fA2;
            if (c0127p.f2058O) {
                c0127p.m(aVar4);
            } else {
                c0127p.i0();
            }
            C0809h c0809h2 = C0811j.f11351f;
            C0103d.V(c0809h2, c0127p, c0798wA);
            C0809h c0809h3 = C0811j.f11350e;
            C0103d.V(c0809h3, c0127p, interfaceC0124n0N);
            C0809h c0809h4 = C0811j.f11352g;
            if (c0127p.f2058O) {
                aVar = aVar4;
            } else {
                aVar = aVar4;
                if (!E2.l.a(c0127p.L(), Integer.valueOf(i8))) {
                }
                C0809h c0809h5 = C0811j.f11349d;
                C0103d.V(c0809h5, c0127p, qVarD);
                n nVar = n.f3688a;
                q qVarJ = androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.a.h(nVar, 1.0f), 30);
                c0127p.V(-380224884);
                objL = c0127p.L();
                if (objL == obj) {
                    objL = new I1.b(7, c0110g0);
                    c0127p.f0(objL);
                }
                c0127p.q(false);
                q qVarC = androidx.compose.ui.layout.a.c(qVarJ, (D2.c) objL);
                c0127p.V(-380221857);
                zC = c0127p.c(d5) | c0127p.i(s3);
                objL2 = c0127p.L();
                if (!zC || objL2 == obj) {
                    z3 = false;
                    objL2 = new C0310u3(d5, s3, c0110g0, null);
                    c0127p.f0(objL2);
                } else {
                    z3 = false;
                }
                c0127p.q(z3);
                String str = j4Var.E;
                q qVarA = w.a(qVarC, str, (D2.e) objL2);
                c0127p.V(-380215792);
                zC2 = c0127p.c(d5) | c0127p.i(s3);
                objL3 = c0127p.L();
                if (zC2 || objL3 == obj) {
                    Object c0320w3 = new C0320w3(c0110g0, interfaceC0102c0, d5, s3, null);
                    c0127p.f0(c0320w3);
                    objL3 = c0320w3;
                }
                c0127p.q(false);
                q qVarA2 = w.a(qVarA, str, (D2.e) objL3);
                p069s0.H hE = AbstractC0790n.e(V.b.f3661d, false);
                i6 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                q qVarD2 = V.a.d(c0127p, qVarA2);
                c0127p.Z();
                if (c0127p.f2058O) {
                    aVar2 = aVar;
                    c0127p.m(aVar2);
                } else {
                    aVar2 = aVar;
                    c0127p.i0();
                }
                C0103d.V(c0809h2, c0127p, hE);
                C0103d.V(c0809h3, c0127p, interfaceC0124n0N2);
                if (c0127p.f2058O && E2.l.a(c0127p.L(), Integer.valueOf(i6))) {
                    c0809h = c0809h4;
                } else {
                    c0809h = c0809h4;
                    a.h(i6, c0127p, i6, c0809h);
                }
                C0103d.V(c0809h5, c0127p, qVarD2);
                c0127p.V(1632142310);
                zG = c0127p.g(aVar3) | c0127p.d(f6) | c0127p.d(fA);
                objL4 = c0127p.L();
                if (zG || objL4 == r7) {
                    objL4 = new C0238g0(aVar3, f6, fA, 1);
                    c0127p.f0(objL4);
                }
                c0127p.q(false);
                p016e1.f.a(androidx.compose.foundation.layout.a.f5764c, (D2.c) objL4, c0127p, 6);
                c0127p.q(true);
                q qVarP = androidx.compose.foundation.layout.a.p(androidx.compose.foundation.layout.a.h(nVar, 1.0f), 2, 0.0f, 2);
                e0 e0VarB = d0.b(AbstractC0785i.f10864f, V.b.f3670m, c0127p, 6);
                i7 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
                q qVarD3 = V.a.d(c0127p, qVarP);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(aVar2);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h2, c0127p, e0VarB);
                C0103d.V(c0809h3, c0127p, interfaceC0124n0N3);
                if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i7))) {
                    a.h(i7, c0127p, i7, c0809h);
                }
                C0103d.V(c0809h5, c0127p, qVarD3);
                f4 = (Float) interfaceC0102c0.getValue();
                if (f4 != null) {
                    dFloatValue = ((double) f4.floatValue()) * d5;
                } else {
                    dFloatValue = d4;
                }
                G.M.b(ModelsKt.formatDuration(Double.valueOf(dFloatValue)), null, aVar3.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5198e, 0L, l.M(10), null, null, null, l.L(0.3d), 0L, null, null, 16777085), c0127p, 0, 0, 65530);
                G.M.b(ModelsKt.formatDuration(Double.valueOf(d5 > 0.0d ? r5 : 0.0d)), null, aVar3.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5198e, 0L, l.M(10), null, null, null, l.L(0.3d), 0L, null, null, 16777085), c0127p, 0, 0, 65530);
                c0127p.q(true);
                c0127p.q(true);
            }
            a.h(i8, c0127p, i8, c0809h4);
            C0809h c0809h6 = C0811j.f11349d;
            C0103d.V(c0809h6, c0127p, qVarD);
            n nVar2 = n.f3688a;
            q qVarJ2 = androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.a.h(nVar2, 1.0f), 30);
            c0127p.V(-380224884);
            objL = c0127p.L();
            if (objL == obj) {
                objL = new I1.b(7, c0110g0);
                c0127p.f0(objL);
            }
            c0127p.q(false);
            q qVarC2 = androidx.compose.ui.layout.a.c(qVarJ2, (D2.c) objL);
            c0127p.V(-380221857);
            zC = c0127p.c(d5) | c0127p.i(s3);
            objL2 = c0127p.L();
            if (zC) {
                z3 = false;
                objL2 = new C0310u3(d5, s3, c0110g0, null);
                c0127p.f0(objL2);
            } else {
                z3 = false;
                objL2 = new C0310u3(d5, s3, c0110g0, null);
                c0127p.f0(objL2);
            }
            c0127p.q(z3);
            String str2 = j4Var.E;
            q qVarA3 = w.a(qVarC2, str2, (D2.e) objL2);
            c0127p.V(-380215792);
            zC2 = c0127p.c(d5) | c0127p.i(s3);
            objL3 = c0127p.L();
            if (zC2) {
                Object c0320w4 = new C0320w3(c0110g0, interfaceC0102c0, d5, s3, null);
                c0127p.f0(c0320w4);
                objL3 = c0320w4;
            } else {
                Object c0320w5 = new C0320w3(c0110g0, interfaceC0102c0, d5, s3, null);
                c0127p.f0(c0320w5);
                objL3 = c0320w5;
            }
            c0127p.q(false);
            q qVarA4 = w.a(qVarA3, str2, (D2.e) objL3);
            p069s0.H hE2 = AbstractC0790n.e(V.b.f3661d, false);
            i6 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N4 = c0127p.n();
            q qVarD4 = V.a.d(c0127p, qVarA4);
            c0127p.Z();
            if (c0127p.f2058O) {
                aVar2 = aVar;
                c0127p.m(aVar2);
            } else {
                aVar2 = aVar;
                c0127p.i0();
            }
            C0103d.V(c0809h2, c0127p, hE2);
            C0103d.V(c0809h3, c0127p, interfaceC0124n0N4);
            if (c0127p.f2058O) {
                c0809h = c0809h4;
                a.h(i6, c0127p, i6, c0809h);
            } else {
                c0809h = c0809h4;
                a.h(i6, c0127p, i6, c0809h);
            }
            C0103d.V(c0809h6, c0127p, qVarD4);
            c0127p.V(1632142310);
            zG = c0127p.g(aVar3) | c0127p.d(f6) | c0127p.d(fA);
            objL4 = c0127p.L();
            if (zG) {
                objL4 = new C0238g0(aVar3, f6, fA, 1);
                c0127p.f0(objL4);
            } else {
                objL4 = new C0238g0(aVar3, f6, fA, 1);
                c0127p.f0(objL4);
            }
            c0127p.q(false);
            p016e1.f.a(androidx.compose.foundation.layout.a.f5764c, (D2.c) objL4, c0127p, 6);
            c0127p.q(true);
            q qVarP2 = androidx.compose.foundation.layout.a.p(androidx.compose.foundation.layout.a.h(nVar2, 1.0f), 2, 0.0f, 2);
            e0 e0VarB2 = d0.b(AbstractC0785i.f10864f, V.b.f3670m, c0127p, 6);
            i7 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N5 = c0127p.n();
            q qVarD5 = V.a.d(c0127p, qVarP2);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(aVar2);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h2, c0127p, e0VarB2);
            C0103d.V(c0809h3, c0127p, interfaceC0124n0N5);
            if (c0127p.f2058O) {
                a.h(i7, c0127p, i7, c0809h);
            } else {
                a.h(i7, c0127p, i7, c0809h);
            }
            C0103d.V(c0809h6, c0127p, qVarD5);
            f4 = (Float) interfaceC0102c0.getValue();
            if (f4 != null) {
                dFloatValue = ((double) f4.floatValue()) * d5;
            } else {
                dFloatValue = d4;
            }
            G.M.b(ModelsKt.formatDuration(Double.valueOf(dFloatValue)), null, aVar3.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5198e, 0L, l.M(10), null, null, null, l.L(0.3d), 0L, null, null, 16777085), c0127p, 0, 0, 65530);
            G.M.b(ModelsKt.formatDuration(Double.valueOf(d5 > 0.0d ? r5 : 0.0d)), null, aVar3.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5198e, 0L, l.M(10), null, null, null, l.L(0.3d), 0L, null, null, 16777085), c0127p, 0, 0, 65530);
            c0127p.q(true);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0326y(j4Var, s3, qVar, i4, 3);
        }
    }

    public static final void l(final boolean z3, final boolean z4, final float[] fArr, Palette palette, q qVar, final int i4, C0127p c0127p, int i5) {
        int i6;
        E2.l.e("waveform", fArr);
        E2.l.e("palette", palette);
        c0127p.X(-215380278);
        if ((i5 & 6) == 0) {
            i6 = (c0127p.h(z3) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0127p.h(z4) ? 32 : 16;
        }
        if ((i5 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i6 |= c0127p.i(fArr) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= c0127p.g(palette) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i6 |= c0127p.g(qVar) ? 16384 : 8192;
        }
        if ((196608 & i5) == 0) {
            i6 |= c0127p.e(i4) ? 131072 : androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        int i7 = i6;
        if ((i7 & 74899) == 74898 && c0127p.C()) {
            c0127p.Q();
        } else {
            boolean z5 = true;
            final p053o.E eD = AbstractC0644e.d(AbstractC0644e.k("visualizer", c0127p), 0.0f, 6.2831855f, AbstractC0644e.j(AbstractC0644e.m(2600, 0, AbstractC0663y.f9429c, 2), 1), "phase", c0127p, 28728);
            final long jAsColor = ModelsKt.asColor(palette.getGlow());
            final long jAsColor2 = ModelsKt.asColor(palette.getAccent());
            c0127p.V(-780840254);
            boolean zI = ((i7 & 458752) == 131072) | ((i7 & 112) == 32) | c0127p.i(fArr);
            if ((i7 & 14) != 4) {
                z5 = false;
            }
            boolean zG = zI | z5 | c0127p.g(eD) | c0127p.f(jAsColor) | c0127p.f(jAsColor2);
            Object objL = c0127p.L();
            if (zG || objL == C0119l.f2024a) {
                Object obj = new D2.c() { // from class: V1.e3
                    /* JADX WARN: Code duplicated, block: B:14:0x0078 A[DONT_INVERT] */
                    /* JADX WARN: Code duplicated, block: B:15:0x007a  */
                    /* JADX WARN: Code duplicated, block: B:16:0x00d3  */
                    @Override // D2.c
                    public final Object invoke(Object obj2) {
                        float fAbs;
                        C0231e3 c0231e3 = this;
                        p015e0.d dVar = (p015e0.d) obj2;
                        E2.l.e("$this$Canvas", dVar);
                        int i8 = i4;
                        int i9 = i8 < 8 ? 8 : i8;
                        float f4 = i9;
                        float fE = p005b0.f.e(dVar.b()) / f4;
                        float fY = E1.b.y(0.52f * fE, dVar.E(2) * 0.5f);
                        float fB = p005b0.f.b(dVar.b()) / 2.0f;
                        float fB2 = p005b0.f.b(dVar.b()) * 0.96f;
                        int i10 = 0;
                        int i11 = 0;
                        while (i11 < i9) {
                            boolean z6 = z4;
                            boolean z7 = z3;
                            if (z6) {
                                float[] fArr2 = fArr;
                                if (fArr2.length != 0) {
                                    fAbs = E1.b.B(Math.abs(fArr2[E1.b.C((fArr2.length * i11) / i9, i10, fArr2.length - 1)]) * 1.35f, 0.06f, 1.0f);
                                } else if (z7) {
                                    p053o.E e4 = eD;
                                    float f5 = i11;
                                    fAbs = E1.b.B((Math.abs((float) Math.sin((0.41f * f5) + ((Number) e4.f9167f.getValue()).floatValue())) * 0.74f * ((Math.abs((float) Math.sin((f5 * 0.19f) + (((Number) e4.f9167f.getValue()).floatValue() * 0.57f))) * 0.45f) + 0.55f)) + 0.16f, 0.08f, 0.95f);
                                } else {
                                    fAbs = (Math.abs((float) Math.sin(i11 * 0.85f)) * 0.07f) + 0.1f;
                                }
                            } else if (z7) {
                                p053o.E e5 = eD;
                                float f6 = i11;
                                fAbs = E1.b.B((Math.abs((float) Math.sin((0.41f * f6) + ((Number) e5.f9167f.getValue()).floatValue())) * 0.74f * ((Math.abs((float) Math.sin((f6 * 0.19f) + (((Number) e5.f9167f.getValue()).floatValue() * 0.57f))) * 0.45f) + 0.55f)) + 0.16f, 0.08f, 0.95f);
                            } else {
                                fAbs = (Math.abs((float) Math.sin(i11 * 0.85f)) * 0.07f) + 0.1f;
                            }
                            float fY2 = E1.b.y(fAbs * fB2, dVar.E(3));
                            float f7 = i11;
                            float f8 = ((fE - fY) / 2.0f) + (f7 * fE);
                            float fY3 = f7 / E1.b.y(f4 - 1.0f, 1.0f);
                            p012d0.l lVar = p012d0.d.f7437t;
                            float f9 = fY;
                            long jB = C0518u.b(jAsColor, lVar);
                            long j4 = jAsColor2;
                            long jB2 = C0518u.b(j4, lVar);
                            float fE2 = C0518u.e(jB);
                            float fI = C0518u.i(jB);
                            int i12 = i11;
                            float fH = C0518u.h(jB);
                            float f10 = C0518u.f(jB);
                            float fE3 = C0518u.e(jB2);
                            int i13 = i9;
                            float fI2 = C0518u.i(jB2);
                            float f11 = f4;
                            float fH2 = C0518u.h(jB2);
                            float f12 = fE;
                            float f13 = C0518u.f(jB2);
                            float f14 = fY3 >= 0.0f ? fY3 : 0.0f;
                            float f15 = f14 <= 1.0f ? f14 : 1.0f;
                            long jB3 = C0518u.b(AbstractC0514p.j(p3.d.L(fI, fI2, f15), p3.d.L(fH, fH2, f15), p3.d.L(f10, f13, f15), p3.d.L(fE2, fE3, f15), lVar), C0518u.g(j4));
                            float f16 = f9 / 2.0f;
                            p015e0.d.Q(dVar, C0518u.c(z7 ? 0.9f : 0.5f, jB3), p000a.a.P(f8, fB - (fY2 / 2.0f)), p3.d.m(f9, fY2), p3.l.f(f16, f16), null, PsExtractor.VIDEO_STREAM_MASK);
                            i11 = i12 + 1;
                            fY = f9;
                            i10 = 0;
                            i9 = i13;
                            f4 = f11;
                            fE = f12;
                            c0231e3 = this;
                        }
                        return p064q2.y.f10150a;
                    }
                };
                c0127p.f0(obj);
                objL = obj;
            }
            c0127p.q(false);
            p016e1.f.a(qVar, (D2.c) objL, c0127p, (i7 >> 12) & 14);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0236f3(z3, z4, fArr, palette, qVar, i4, i5);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v26, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r4v50, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r4v55, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r4v58, resolved type: boolean */
    /* JADX WARN: Code duplicated, block: B:103:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:104:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:107:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:109:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:112:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:113:0x0331  */
    /* JADX WARN: Code duplicated, block: B:116:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:118:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:121:0x0415  */
    /* JADX WARN: Code duplicated, block: B:122:0x041b  */
    /* JADX WARN: Code duplicated, block: B:125:0x042a  */
    /* JADX WARN: Code duplicated, block: B:127:0x0438  */
    /* JADX WARN: Code duplicated, block: B:130:0x0465  */
    /* JADX WARN: Code duplicated, block: B:132:0x046c  */
    /* JADX WARN: Code duplicated, block: B:135:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:137:0x0559  */
    /* JADX WARN: Code duplicated, block: B:141:0x0565  */
    /* JADX WARN: Code duplicated, block: B:144:0x0627  */
    /* JADX WARN: Code duplicated, block: B:145:0x0629  */
    /* JADX WARN: Code duplicated, block: B:148:0x0641 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:151:0x0646  */
    /* JADX WARN: Code duplicated, block: B:154:0x0696  */
    /* JADX WARN: Code duplicated, block: B:155:0x0698  */
    /* JADX WARN: Code duplicated, block: B:158:0x06b0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:161:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:164:0x072f  */
    /* JADX WARN: Code duplicated, block: B:166:0x0733  */
    /* JADX WARN: Code duplicated, block: B:175:0x0792  */
    /* JADX WARN: Code duplicated, block: B:178:0x0778 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0088 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x008a  */
    /* JADX WARN: Code duplicated, block: B:43:0x008d  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:55:0x0117  */
    /* JADX WARN: Code duplicated, block: B:56:0x0159  */
    /* JADX WARN: Code duplicated, block: B:59:0x0172  */
    /* JADX WARN: Code duplicated, block: B:61:0x017a  */
    /* JADX WARN: Code duplicated, block: B:63:0x0188  */
    /* JADX WARN: Code duplicated, block: B:64:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:66:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:70:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:75:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:78:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:80:0x01db  */
    /* JADX WARN: Code duplicated, block: B:81:0x01df  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:86:0x0206 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:89:0x020b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0254  */
    /* JADX WARN: Code duplicated, block: B:93:0x0258  */
    /* JADX WARN: Code duplicated, block: B:96:0x026b  */
    /* JADX WARN: Code duplicated, block: B:99:0x027c  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void m(final j4 j4Var, final S2 s3, final q qVar, boolean z3, int i4, C0127p c0127p, final int i5, final int i6) {
        boolean z4;
        boolean z5;
        W1.a aVar;
        W1.b bVar;
        List listU;
        V.g gVar;
        int i7;
        D2.a aVar2;
        C0809h c0809h;
        boolean zIsEmpty;
        n nVar;
        float f4;
        int i8;
        boolean z6;
        int i9;
        int i10;
        boolean z7;
        int i11;
        final Track track;
        int i12;
        int i13;
        float f5;
        long jC;
        boolean zI;
        Object obj;
        boolean z8;
        Object obj2;
        int i14;
        W1.a aVar3;
        D2.a aVar4;
        C0809h c0809h2;
        int i15;
        int i16;
        W1.b bVar2;
        char c4;
        float f6;
        int i17;
        n nVar2;
        C0809h c0809h3;
        W1.b bVar3;
        W1.a aVar5;
        int i18;
        boolean z9;
        float f7;
        n nVar3;
        int i19;
        int i20;
        W1.b bVar4;
        W1.a aVar6;
        long j4;
        V.g gVar2;
        char c5;
        n nVar4;
        C0621f c0621fB;
        final int i21;
        boolean z10;
        boolean zI2;
        Object obj3;
        boolean z11;
        boolean zI3;
        int i22;
        Object obj4;
        int i23;
        boolean zI4;
        Object objL;
        Object obj5;
        int i24;
        float f8;
        final boolean z12;
        final int i25;
        C0133s0 c0133s0U;
        j4 j4Var2 = j4Var;
        int i26 = 2;
        E2.l.e("state", j4Var2);
        E2.l.e("vm", s3);
        c0127p.X(-732425036);
        int i27 = (i5 & 6) == 0 ? (c0127p.i(j4Var2) ? 4 : 2) | i5 : i5;
        int i28 = 16;
        if ((i5 & 48) == 0) {
            i27 |= c0127p.i(s3) ? 32 : 16;
        }
        if ((i5 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i27 |= c0127p.g(qVar) ? 256 : 128;
        }
        int i29 = i6 & 8;
        if (i29 == 0) {
            if ((i5 & 3072) == 0) {
                z4 = z3;
                i27 |= c0127p.h(z4) ? 2048 : 1024;
            }
            if (((i27 | 24576) & 9363) == 9362 || !c0127p.C()) {
                if (i29 != 0) {
                    z5 = false;
                } else {
                    z5 = z4;
                }
                aVar = (W1.a) c0127p.l(W1.c.f5208c);
                bVar = (W1.b) c0127p.l(W1.c.f5209d);
                listU = p067r2.l.U(j4Var2.f4681H, Log.LOG_LEVEL_OFF);
                q qVarR = AbstractC0551d.r(qVar, AbstractC0551d.o(c0127p));
                C0779c c0779c = AbstractC0785i.f10861c;
                gVar = V.b.f3673p;
                C0798w c0798wA = AbstractC0796u.a(c0779c, gVar, c0127p, 0);
                i7 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
                q qVarD = V.a.d(c0127p, qVarR);
                InterfaceC0812k.f11355c.getClass();
                aVar2 = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(aVar2);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, c0798wA);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i7))) {
                    a.h(i7, c0127p, i7, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD);
                c0127p.V(-1179763287);
                c0127p.V(-1839175748);
                zIsEmpty = listU.isEmpty();
                nVar = n.f3688a;
                f4 = 1.0f;
                if (zIsEmpty) {
                    float f9 = 4;
                    float f10 = 16;
                    Z z13 = new Z(f10, f10, f10, f10);
                    R.a aVarB = R.f.b(-410739754, new C0247i(bVar, aVar, i26), c0127p);
                    i9 = Log.LOG_LEVEL_OFF;
                    C0.l(androidx.compose.foundation.layout.a.r(androidx.compose.foundation.layout.a.h(nVar, 1.0f), 0.0f, f9, 0.0f, 0.0f, 13), 22, z13, f9, 0.0f, aVarB, c0127p, 200118, 16);
                    c0127p.q(false);
                    c0127p.q(false);
                    z7 = 1;
                } else {
                    i8 = 1;
                    z6 = false;
                    i9 = Log.LOG_LEVEL_OFF;
                    c0127p.q(false);
                    c0127p.V(-1839161751);
                    i10 = 0;
                    for (Object obj6 : listU) {
                        i11 = i10 + 1;
                        if (i10 < 0) {
                            m.x();
                            throw null;
                        }
                        String str = (String) obj6;
                        track = (Track) j4Var2.f4700e.get(str);
                        if (track == null) {
                            i24 = i8;
                            i17 = i28;
                            i23 = i26;
                            bVar4 = bVar;
                            f6 = f4;
                            aVar6 = aVar;
                            nVar4 = nVar;
                            gVar2 = gVar;
                            c4 = 22;
                            c5 = 4;
                        } else {
                            if (i10 != j4Var2.f4682I || E2.l.a(str, j4Var2.E)) {
                                i12 = i8;
                            } else {
                                i12 = 0;
                            }
                            if (i12 == 0 && j4Var2.f4679F) {
                                i13 = i8;
                            } else {
                                i13 = 0;
                            }
                            q qVarH = androidx.compose.foundation.layout.a.h(nVar, f4);
                            f5 = i26;
                            V.g gVar3 = gVar;
                            q qVarN = G2.a.n(androidx.compose.foundation.layout.a.p(qVarH, 0.0f, f5, i8), p086x.e.a(i28));
                            if (i12 != 0) {
                                long j5 = aVar.f5181j;
                                if (aVar.f5172a) {
                                    f8 = 0.3f;
                                } else {
                                    f8 = 0.55f;
                                }
                                jC = C0518u.c(f8, j5);
                            } else {
                                jC = C0518u.f7298g;
                            }
                            q qVarB = androidx.compose.foundation.a.b(qVarN, jC, AbstractC0514p.f7286a);
                            c0127p.V(1582825840);
                            zI = c0127p.i(s3) | c0127p.e(i10);
                            Object objL2 = c0127p.L();
                            obj = C0119l.f2024a;
                            if (!zI || objL2 == obj) {
                                z8 = false;
                                Object c0256j3 = new C0256j3(s3, i10, false ? 1 : 0);
                                c0127p.f0(c0256j3);
                                obj2 = c0256j3;
                            } else {
                                z8 = false;
                                obj2 = objL2;
                            }
                            c0127p.q(z8);
                            float f11 = 6;
                            q qVarQ = androidx.compose.foundation.layout.a.q(androidx.compose.foundation.a.f(qVarB, false, null, null, (D2.a) obj2, 7), 8, f11, f5, f11);
                            e0 e0VarB = d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p, 48);
                            i14 = c0127p.f2059P;
                            InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                            q qVarD2 = V.a.d(c0127p, qVarQ);
                            InterfaceC0812k.f11355c.getClass();
                            aVar3 = aVar;
                            aVar4 = C0811j.f11347b;
                            c0127p.Z();
                            if (c0127p.f2058O) {
                                c0127p.m(aVar4);
                            } else {
                                c0127p.i0();
                            }
                            C0809h c0809h4 = C0811j.f11351f;
                            C0103d.V(c0809h4, c0127p, e0VarB);
                            C0809h c0809h5 = C0811j.f11350e;
                            C0103d.V(c0809h5, c0127p, interfaceC0124n0N2);
                            c0809h2 = C0811j.f11352g;
                            if (c0127p.f2058O) {
                                i15 = i10;
                            } else {
                                i15 = i10;
                                if (!E2.l.a(c0127p.L(), Integer.valueOf(i14))) {
                                }
                                C0809h c0809h6 = C0811j.f11349d;
                                C0103d.V(c0809h6, c0127p, qVarD2);
                                q qVarX = androidx.compose.foundation.layout.a.x(nVar, 22);
                                p069s0.H hE = AbstractC0790n.e(V.b.f3665h, false);
                                i16 = c0127p.f2059P;
                                InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
                                q qVarD3 = V.a.d(c0127p, qVarX);
                                c0127p.Z();
                                bVar2 = bVar;
                                if (c0127p.f2058O) {
                                    c0127p.m(aVar4);
                                } else {
                                    c0127p.i0();
                                }
                                C0103d.V(c0809h4, c0127p, hE);
                                C0103d.V(c0809h5, c0127p, interfaceC0124n0N3);
                                if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i16))) {
                                    a.h(i16, c0127p, i16, c0809h2);
                                }
                                C0103d.V(c0809h6, c0127p, qVarD3);
                                if (i12 != 0) {
                                    c0127p.V(-1340368848);
                                    i17 = 16;
                                    c4 = 22;
                                    f6 = 1.0f;
                                    C0.g(i13, null, 0L, 3, f5, 12, c0127p, 224256, 6);
                                    c0127p.q(false);
                                    c0809h3 = c0809h2;
                                    i18 = 0;
                                    nVar2 = nVar;
                                    bVar3 = bVar2;
                                    aVar5 = aVar3;
                                    z9 = true;
                                } else {
                                    c4 = 22;
                                    f6 = 1.0f;
                                    i17 = 16;
                                    c0127p.V(-1340239671);
                                    nVar2 = nVar;
                                    c0809h3 = c0809h2;
                                    bVar3 = bVar2;
                                    aVar5 = aVar3;
                                    G.M.b(N2.o.L0(2, String.valueOf(i11)), null, aVar3.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar2.f5198e, 0L, l.L(9.5d), null, null, null, l.L(0.4d), 0L, null, null, 16777085), c0127p, 0, 0, 65530);
                                    i18 = 0;
                                    c0127p.q(false);
                                    z9 = true;
                                }
                                c0127p.q(z9);
                                f7 = 4;
                                nVar3 = nVar2;
                                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar3, f7));
                                if (z5) {
                                    i19 = 38;
                                } else {
                                    i19 = 44;
                                }
                                r(track, androidx.compose.foundation.layout.a.t(nVar3, i19), 11, c0127p, RendererCapabilities.DECODER_SUPPORT_MASK);
                                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar3, 10));
                                q qVarG = g0.f10851b.g(f6, true);
                                C0798w c0798wA2 = AbstractC0796u.a(AbstractC0785i.f10861c, gVar3, c0127p, i18);
                                i20 = c0127p.f2059P;
                                InterfaceC0124n0 interfaceC0124n0N4 = c0127p.n();
                                q qVarD4 = V.a.d(c0127p, qVarG);
                                c0127p.Z();
                                if (c0127p.f2058O) {
                                    c0127p.m(aVar4);
                                } else {
                                    c0127p.i0();
                                }
                                C0103d.V(c0809h4, c0127p, c0798wA2);
                                C0103d.V(c0809h5, c0127p, interfaceC0124n0N4);
                                if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i20))) {
                                    a.h(i20, c0127p, i20, c0809h3);
                                }
                                C0103d.V(c0809h6, c0127p, qVarD4);
                                String title = track.getTitle();
                                bVar4 = bVar3;
                                J jB = J.b(bVar4.f5204k, 0L, 0L, y.f1774j, null, null, 0L, 0L, null, null, 16777211);
                                if (i12 != 0) {
                                    aVar6 = aVar5;
                                    j4 = aVar6.f5179h;
                                } else {
                                    aVar6 = aVar5;
                                    j4 = aVar6.f5173b;
                                }
                                gVar2 = gVar3;
                                c5 = 4;
                                G.M.b(title, null, j4, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB, c0127p, 0, 3120, 55290);
                                G.M.b(track.getArtistLineDisplay(), null, aVar6.f5174c, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, J.b(bVar4.f5204k, 0L, l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 0, 3120, 55290);
                                c0127p.q(true);
                                c0127p.V(56910654);
                                if (z5) {
                                    nVar4 = nVar3;
                                } else {
                                    nVar4 = nVar3;
                                    G.M.b(ModelsKt.formatDuration(Integer.valueOf(track.getDurationSec())), androidx.compose.foundation.layout.a.p(nVar3, f7, 0.0f, 2), aVar6.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar4.f5198e, 0L, l.L(9.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 48, 0, 65528);
                                }
                                c0127p.q(false);
                                c0621fB = b.f832d;
                                if (c0621fB == null) {
                                    C0620e c0620e = new C0620e("Rounded.KeyboardArrowUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                    int i30 = p031i0.G.f8411a;
                                    S s4 = new S(C0518u.f7293b);
                                    z zVar = new z(3, false);
                                    zVar.m(8.12f, 14.71f);
                                    zVar.k(12.0f, 10.83f);
                                    zVar.l(3.88f, 3.88f);
                                    zVar.h(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
                                    zVar.h(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
                                    zVar.k(12.7f, 8.71f);
                                    zVar.h(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
                                    zVar.k(6.7f, 13.3f);
                                    zVar.h(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                                    zVar.h(0.39f, 0.38f, 1.03f, 0.39f, 1.42f, 0.0f);
                                    zVar.f();
                                    C0620e.a(c0620e, zVar.f883d, s4);
                                    c0621fB = c0620e.b();
                                    b.f832d = c0621fB;
                                }
                                float f12 = 26;
                                float f13 = 17;
                                i21 = i15;
                                if (i21 > 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                c0127p.V(56920725);
                                zI2 = c0127p.i(s3) | c0127p.e(i21);
                                Object objL3 = c0127p.L();
                                if (!zI2 || objL3 == obj) {
                                    Object c0256j4 = new C0256j3(s3, i21, 1);
                                    c0127p.f0(c0256j4);
                                    obj3 = c0256j4;
                                } else {
                                    obj3 = objL3;
                                }
                                D2.a aVar7 = (D2.a) obj3;
                                c0127p.q(false);
                                long j6 = aVar6.f5175d;
                                C0.k(c0621fB, aVar7, null, "Move up", false, z10, f12, f13, new C0518u(j6), false, c0127p, 819465216, 20);
                                C0621f c0621fF = l.F();
                                if (i21 < m.t(listU)) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                c0127p.V(56933909);
                                zI3 = c0127p.i(s3) | c0127p.e(i21);
                                Object objL4 = c0127p.L();
                                if (!zI3 || objL4 == obj) {
                                    i22 = 2;
                                    Object c0256j5 = new C0256j3(s3, i21, i22);
                                    c0127p.f0(c0256j5);
                                    obj4 = c0256j5;
                                } else {
                                    i22 = 2;
                                    obj4 = objL4;
                                }
                                c0127p.q(false);
                                i23 = i22;
                                C0.k(c0621fF, (D2.a) obj4, null, "Move down", false, z11, f12, f13, new C0518u(j6), false, c0127p, 819465216, 20);
                                C0621f c0621fN = b.N();
                                float f14 = 30;
                                float f15 = 18;
                                String str2 = "More options for " + track.getTitle();
                                c0127p.V(56947366);
                                zI4 = c0127p.i(s3) | c0127p.i(track) | c0127p.e(i21);
                                objL = c0127p.L();
                                if (zI4) {
                                    Object obj7 = new D2.a() { // from class: V1.Y2
                                        @Override // D2.a
                                        public final Object a() {
                                            S2.F(s3, track.getId(), Integer.valueOf(i21), 4);
                                            return p064q2.y.f10150a;
                                        }
                                    };
                                    c0127p.f0(obj7);
                                    obj5 = obj7;
                                } else {
                                    obj5 = objL;
                                    if (objL == obj) {
                                        Object obj8 = new D2.a() { // from class: V1.Y2
                                            @Override // D2.a
                                            public final Object a() {
                                                S2.F(s3, track.getId(), Integer.valueOf(i21), 4);
                                                return p064q2.y.f10150a;
                                            }
                                        };
                                        c0127p.f0(obj8);
                                        obj5 = obj8;
                                    }
                                }
                                c0127p.q(false);
                                C0.k(c0621fN, (D2.a) obj5, null, str2, false, false, f14, f15, new C0518u(j6), false, c0127p, 819462144, 52);
                                i24 = 1;
                                c0127p.q(true);
                            }
                            a.h(i14, c0127p, i14, c0809h2);
                            C0809h c0809h7 = C0811j.f11349d;
                            C0103d.V(c0809h7, c0127p, qVarD2);
                            q qVarX2 = androidx.compose.foundation.layout.a.x(nVar, 22);
                            p069s0.H hE2 = AbstractC0790n.e(V.b.f3665h, false);
                            i16 = c0127p.f2059P;
                            InterfaceC0124n0 interfaceC0124n0N5 = c0127p.n();
                            q qVarD5 = V.a.d(c0127p, qVarX2);
                            c0127p.Z();
                            bVar2 = bVar;
                            if (c0127p.f2058O) {
                                c0127p.m(aVar4);
                            } else {
                                c0127p.i0();
                            }
                            C0103d.V(c0809h4, c0127p, hE2);
                            C0103d.V(c0809h5, c0127p, interfaceC0124n0N5);
                            if (c0127p.f2058O) {
                                a.h(i16, c0127p, i16, c0809h2);
                            } else {
                                a.h(i16, c0127p, i16, c0809h2);
                            }
                            C0103d.V(c0809h7, c0127p, qVarD5);
                            if (i12 != 0) {
                                c0127p.V(-1340368848);
                                i17 = 16;
                                c4 = 22;
                                f6 = 1.0f;
                                C0.g(i13, null, 0L, 3, f5, 12, c0127p, 224256, 6);
                                c0127p.q(false);
                                c0809h3 = c0809h2;
                                i18 = 0;
                                nVar2 = nVar;
                                bVar3 = bVar2;
                                aVar5 = aVar3;
                                z9 = true;
                            } else {
                                c4 = 22;
                                f6 = 1.0f;
                                i17 = 16;
                                c0127p.V(-1340239671);
                                nVar2 = nVar;
                                c0809h3 = c0809h2;
                                bVar3 = bVar2;
                                aVar5 = aVar3;
                                G.M.b(N2.o.L0(2, String.valueOf(i11)), null, aVar3.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar2.f5198e, 0L, l.L(9.5d), null, null, null, l.L(0.4d), 0L, null, null, 16777085), c0127p, 0, 0, 65530);
                                i18 = 0;
                                c0127p.q(false);
                                z9 = true;
                            }
                            c0127p.q(z9);
                            f7 = 4;
                            nVar3 = nVar2;
                            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar3, f7));
                            if (z5) {
                                i19 = 38;
                            } else {
                                i19 = 44;
                            }
                            r(track, androidx.compose.foundation.layout.a.t(nVar3, i19), 11, c0127p, RendererCapabilities.DECODER_SUPPORT_MASK);
                            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar3, 10));
                            q qVarG2 = g0.f10851b.g(f6, true);
                            C0798w c0798wA3 = AbstractC0796u.a(AbstractC0785i.f10861c, gVar3, c0127p, i18);
                            i20 = c0127p.f2059P;
                            InterfaceC0124n0 interfaceC0124n0N6 = c0127p.n();
                            q qVarD6 = V.a.d(c0127p, qVarG2);
                            c0127p.Z();
                            if (c0127p.f2058O) {
                                c0127p.m(aVar4);
                            } else {
                                c0127p.i0();
                            }
                            C0103d.V(c0809h4, c0127p, c0798wA3);
                            C0103d.V(c0809h5, c0127p, interfaceC0124n0N6);
                            if (c0127p.f2058O) {
                                a.h(i20, c0127p, i20, c0809h3);
                            } else {
                                a.h(i20, c0127p, i20, c0809h3);
                            }
                            C0103d.V(c0809h7, c0127p, qVarD6);
                            String title2 = track.getTitle();
                            bVar4 = bVar3;
                            J jB2 = J.b(bVar4.f5204k, 0L, 0L, y.f1774j, null, null, 0L, 0L, null, null, 16777211);
                            if (i12 != 0) {
                                aVar6 = aVar5;
                                j4 = aVar6.f5179h;
                            } else {
                                aVar6 = aVar5;
                                j4 = aVar6.f5173b;
                            }
                            gVar2 = gVar3;
                            c5 = 4;
                            G.M.b(title2, null, j4, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB2, c0127p, 0, 3120, 55290);
                            G.M.b(track.getArtistLineDisplay(), null, aVar6.f5174c, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, J.b(bVar4.f5204k, 0L, l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 0, 3120, 55290);
                            c0127p.q(true);
                            c0127p.V(56910654);
                            if (z5) {
                                nVar4 = nVar3;
                                G.M.b(ModelsKt.formatDuration(Integer.valueOf(track.getDurationSec())), androidx.compose.foundation.layout.a.p(nVar3, f7, 0.0f, 2), aVar6.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar4.f5198e, 0L, l.L(9.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 48, 0, 65528);
                            } else {
                                nVar4 = nVar3;
                            }
                            c0127p.q(false);
                            c0621fB = b.f832d;
                            if (c0621fB == null) {
                                C0620e c0620e2 = new C0620e("Rounded.KeyboardArrowUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                int i31 = p031i0.G.f8411a;
                                S s5 = new S(C0518u.f7293b);
                                z zVar2 = new z(3, false);
                                zVar2.m(8.12f, 14.71f);
                                zVar2.k(12.0f, 10.83f);
                                zVar2.l(3.88f, 3.88f);
                                zVar2.h(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
                                zVar2.h(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
                                zVar2.k(12.7f, 8.71f);
                                zVar2.h(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
                                zVar2.k(6.7f, 13.3f);
                                zVar2.h(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                                zVar2.h(0.39f, 0.38f, 1.03f, 0.39f, 1.42f, 0.0f);
                                zVar2.f();
                                C0620e.a(c0620e2, zVar2.f883d, s5);
                                c0621fB = c0620e2.b();
                                b.f832d = c0621fB;
                            }
                            float f16 = 26;
                            float f17 = 17;
                            i21 = i15;
                            if (i21 > 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            c0127p.V(56920725);
                            zI2 = c0127p.i(s3) | c0127p.e(i21);
                            Object objL5 = c0127p.L();
                            if (zI2) {
                                Object c0256j6 = new C0256j3(s3, i21, 1);
                                c0127p.f0(c0256j6);
                                obj3 = c0256j6;
                            } else {
                                Object c0256j7 = new C0256j3(s3, i21, 1);
                                c0127p.f0(c0256j7);
                                obj3 = c0256j7;
                            }
                            D2.a aVar8 = (D2.a) obj3;
                            c0127p.q(false);
                            long j7 = aVar6.f5175d;
                            C0.k(c0621fB, aVar8, null, "Move up", false, z10, f16, f17, new C0518u(j7), false, c0127p, 819465216, 20);
                            C0621f c0621fF2 = l.F();
                            if (i21 < m.t(listU)) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            c0127p.V(56933909);
                            zI3 = c0127p.i(s3) | c0127p.e(i21);
                            Object objL6 = c0127p.L();
                            if (zI3) {
                                i22 = 2;
                                Object c0256j8 = new C0256j3(s3, i21, i22);
                                c0127p.f0(c0256j8);
                                obj4 = c0256j8;
                            } else {
                                i22 = 2;
                                Object c0256j9 = new C0256j3(s3, i21, i22);
                                c0127p.f0(c0256j9);
                                obj4 = c0256j9;
                            }
                            c0127p.q(false);
                            i23 = i22;
                            C0.k(c0621fF2, (D2.a) obj4, null, "Move down", false, z11, f16, f17, new C0518u(j7), false, c0127p, 819465216, 20);
                            C0621f c0621fN2 = b.N();
                            float f18 = 30;
                            float f19 = 18;
                            String str3 = "More options for " + track.getTitle();
                            c0127p.V(56947366);
                            zI4 = c0127p.i(s3) | c0127p.i(track) | c0127p.e(i21);
                            objL = c0127p.L();
                            if (zI4) {
                                obj5 = objL;
                                if (objL == obj) {
                                    Object obj9 = new D2.a() { // from class: V1.Y2
                                        @Override // D2.a
                                        public final Object a() {
                                            S2.F(s3, track.getId(), Integer.valueOf(i21), 4);
                                            return p064q2.y.f10150a;
                                        }
                                    };
                                    c0127p.f0(obj9);
                                    obj5 = obj9;
                                }
                            } else {
                                Object obj10 = new D2.a() { // from class: V1.Y2
                                    @Override // D2.a
                                    public final Object a() {
                                        S2.F(s3, track.getId(), Integer.valueOf(i21), 4);
                                        return p064q2.y.f10150a;
                                    }
                                };
                                c0127p.f0(obj10);
                                obj5 = obj10;
                            }
                            c0127p.q(false);
                            C0.k(c0621fN2, (D2.a) obj5, null, str3, false, false, f18, f19, new C0518u(j7), false, c0127p, 819462144, 52);
                            i24 = 1;
                            c0127p.q(true);
                        }
                        bVar = bVar4;
                        aVar = aVar6;
                        i8 = i24;
                        i26 = i23;
                        i10 = i11;
                        gVar = gVar2;
                        nVar = nVar4;
                        f4 = f6;
                        i28 = i17;
                        z6 = false;
                        j4Var2 = j4Var;
                    }
                    z7 = i8;
                    boolean z14 = z6;
                    c0127p.q(z14);
                    c0127p.q(z14);
                }
                c0127p.q(z7);
                z12 = z5;
                i25 = i9;
            } else {
                c0127p.Q();
                i25 = i4;
                z12 = z4;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new D2.e() { // from class: V1.Z2
                    @Override // D2.e
                    public final Object invoke(Object obj11, Object obj12) {
                        ((Integer) obj12).getClass();
                        int iZ = C0103d.Z(i5 | 1);
                        int i32 = i25;
                        p046m0.d.m(j4Var, s3, qVar, z12, i32, (C0127p) obj11, iZ, i6);
                        return p064q2.y.f10150a;
                    }
                };
            }
        }
        i27 |= 3072;
        z4 = z3;
        if (((i27 | 24576) & 9363) == 9362) {
            if (i29 != 0) {
                z5 = false;
            } else {
                z5 = z4;
            }
            aVar = (W1.a) c0127p.l(W1.c.f5208c);
            bVar = (W1.b) c0127p.l(W1.c.f5209d);
            listU = p067r2.l.U(j4Var2.f4681H, Log.LOG_LEVEL_OFF);
            q qVarR2 = AbstractC0551d.r(qVar, AbstractC0551d.o(c0127p));
            C0779c c0779c2 = AbstractC0785i.f10861c;
            gVar = V.b.f3673p;
            C0798w c0798wA4 = AbstractC0796u.a(c0779c2, gVar, c0127p, 0);
            i7 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N7 = c0127p.n();
            q qVarD7 = V.a.d(c0127p, qVarR2);
            InterfaceC0812k.f11355c.getClass();
            aVar2 = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(aVar2);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, c0798wA4);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N7);
            c0809h = C0811j.f11352g;
            if (c0127p.f2058O) {
                a.h(i7, c0127p, i7, c0809h);
            } else {
                a.h(i7, c0127p, i7, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD7);
            c0127p.V(-1179763287);
            c0127p.V(-1839175748);
            zIsEmpty = listU.isEmpty();
            nVar = n.f3688a;
            f4 = 1.0f;
            if (zIsEmpty) {
                float f20 = 4;
                float f110 = 16;
                Z z15 = new Z(f110, f110, f110, f110);
                R.a aVarB2 = R.f.b(-410739754, new C0247i(bVar, aVar, i26), c0127p);
                i9 = Log.LOG_LEVEL_OFF;
                C0.l(androidx.compose.foundation.layout.a.r(androidx.compose.foundation.layout.a.h(nVar, 1.0f), 0.0f, f20, 0.0f, 0.0f, 13), 22, z15, f20, 0.0f, aVarB2, c0127p, 200118, 16);
                c0127p.q(false);
                c0127p.q(false);
                z7 = 1;
            } else {
                i8 = 1;
                z6 = false;
                i9 = Log.LOG_LEVEL_OFF;
                c0127p.q(false);
                c0127p.V(-1839161751);
                i10 = 0;
                while (r32.hasNext()) {
                    i11 = i10 + 1;
                    if (i10 < 0) {
                        m.x();
                        throw null;
                    }
                    String str4 = (String) obj6;
                    track = (Track) j4Var2.f4700e.get(str4);
                    if (track == null) {
                        i24 = i8;
                        i17 = i28;
                        i23 = i26;
                        bVar4 = bVar;
                        f6 = f4;
                        aVar6 = aVar;
                        nVar4 = nVar;
                        gVar2 = gVar;
                        c4 = 22;
                        c5 = 4;
                    } else {
                        if (i10 != j4Var2.f4682I) {
                            i12 = i8;
                        } else {
                            i12 = i8;
                        }
                        if (i12 == 0) {
                            i13 = 0;
                        } else {
                            i13 = 0;
                        }
                        q qVarH2 = androidx.compose.foundation.layout.a.h(nVar, f4);
                        f5 = i26;
                        V.g gVar4 = gVar;
                        q qVarN2 = G2.a.n(androidx.compose.foundation.layout.a.p(qVarH2, 0.0f, f5, i8), p086x.e.a(i28));
                        if (i12 != 0) {
                            long j8 = aVar.f5181j;
                            if (aVar.f5172a) {
                                f8 = 0.3f;
                            } else {
                                f8 = 0.55f;
                            }
                            jC = C0518u.c(f8, j8);
                        } else {
                            jC = C0518u.f7298g;
                        }
                        q qVarB2 = androidx.compose.foundation.a.b(qVarN2, jC, AbstractC0514p.f7286a);
                        c0127p.V(1582825840);
                        zI = c0127p.i(s3) | c0127p.e(i10);
                        Object objL7 = c0127p.L();
                        obj = C0119l.f2024a;
                        if (zI) {
                            z8 = false;
                            Object c0256j10 = new C0256j3(s3, i10, false ? 1 : 0);
                            c0127p.f0(c0256j10);
                            obj2 = c0256j10;
                        } else {
                            z8 = false;
                            Object c0256j11 = new C0256j3(s3, i10, false ? 1 : 0);
                            c0127p.f0(c0256j11);
                            obj2 = c0256j11;
                        }
                        c0127p.q(z8);
                        float f111 = 6;
                        q qVarQ2 = androidx.compose.foundation.layout.a.q(androidx.compose.foundation.a.f(qVarB2, false, null, null, (D2.a) obj2, 7), 8, f111, f5, f111);
                        e0 e0VarB2 = d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p, 48);
                        i14 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N8 = c0127p.n();
                        q qVarD8 = V.a.d(c0127p, qVarQ2);
                        InterfaceC0812k.f11355c.getClass();
                        aVar3 = aVar;
                        aVar4 = C0811j.f11347b;
                        c0127p.Z();
                        if (c0127p.f2058O) {
                            c0127p.m(aVar4);
                        } else {
                            c0127p.i0();
                        }
                        C0809h c0809h8 = C0811j.f11351f;
                        C0103d.V(c0809h8, c0127p, e0VarB2);
                        C0809h c0809h9 = C0811j.f11350e;
                        C0103d.V(c0809h9, c0127p, interfaceC0124n0N8);
                        c0809h2 = C0811j.f11352g;
                        if (c0127p.f2058O) {
                            i15 = i10;
                            if (!E2.l.a(c0127p.L(), Integer.valueOf(i14))) {
                            }
                            C0809h c0809h10 = C0811j.f11349d;
                            C0103d.V(c0809h10, c0127p, qVarD8);
                            q qVarX3 = androidx.compose.foundation.layout.a.x(nVar, 22);
                            p069s0.H hE3 = AbstractC0790n.e(V.b.f3665h, false);
                            i16 = c0127p.f2059P;
                            InterfaceC0124n0 interfaceC0124n0N9 = c0127p.n();
                            q qVarD9 = V.a.d(c0127p, qVarX3);
                            c0127p.Z();
                            bVar2 = bVar;
                            if (c0127p.f2058O) {
                                c0127p.m(aVar4);
                            } else {
                                c0127p.i0();
                            }
                            C0103d.V(c0809h8, c0127p, hE3);
                            C0103d.V(c0809h9, c0127p, interfaceC0124n0N9);
                            if (c0127p.f2058O) {
                                a.h(i16, c0127p, i16, c0809h2);
                            } else {
                                a.h(i16, c0127p, i16, c0809h2);
                            }
                            C0103d.V(c0809h10, c0127p, qVarD9);
                            if (i12 != 0) {
                                c0127p.V(-1340368848);
                                i17 = 16;
                                c4 = 22;
                                f6 = 1.0f;
                                C0.g(i13, null, 0L, 3, f5, 12, c0127p, 224256, 6);
                                c0127p.q(false);
                                c0809h3 = c0809h2;
                                i18 = 0;
                                nVar2 = nVar;
                                bVar3 = bVar2;
                                aVar5 = aVar3;
                                z9 = true;
                            } else {
                                c4 = 22;
                                f6 = 1.0f;
                                i17 = 16;
                                c0127p.V(-1340239671);
                                nVar2 = nVar;
                                c0809h3 = c0809h2;
                                bVar3 = bVar2;
                                aVar5 = aVar3;
                                G.M.b(N2.o.L0(2, String.valueOf(i11)), null, aVar3.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar2.f5198e, 0L, l.L(9.5d), null, null, null, l.L(0.4d), 0L, null, null, 16777085), c0127p, 0, 0, 65530);
                                i18 = 0;
                                c0127p.q(false);
                                z9 = true;
                            }
                            c0127p.q(z9);
                            f7 = 4;
                            nVar3 = nVar2;
                            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar3, f7));
                            if (z5) {
                                i19 = 38;
                            } else {
                                i19 = 44;
                            }
                            r(track, androidx.compose.foundation.layout.a.t(nVar3, i19), 11, c0127p, RendererCapabilities.DECODER_SUPPORT_MASK);
                            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar3, 10));
                            q qVarG3 = g0.f10851b.g(f6, true);
                            C0798w c0798wA5 = AbstractC0796u.a(AbstractC0785i.f10861c, gVar4, c0127p, i18);
                            i20 = c0127p.f2059P;
                            InterfaceC0124n0 interfaceC0124n0N10 = c0127p.n();
                            q qVarD10 = V.a.d(c0127p, qVarG3);
                            c0127p.Z();
                            if (c0127p.f2058O) {
                                c0127p.m(aVar4);
                            } else {
                                c0127p.i0();
                            }
                            C0103d.V(c0809h8, c0127p, c0798wA5);
                            C0103d.V(c0809h9, c0127p, interfaceC0124n0N10);
                            if (c0127p.f2058O) {
                                a.h(i20, c0127p, i20, c0809h3);
                            } else {
                                a.h(i20, c0127p, i20, c0809h3);
                            }
                            C0103d.V(c0809h10, c0127p, qVarD10);
                            String title3 = track.getTitle();
                            bVar4 = bVar3;
                            J jB3 = J.b(bVar4.f5204k, 0L, 0L, y.f1774j, null, null, 0L, 0L, null, null, 16777211);
                            if (i12 != 0) {
                                aVar6 = aVar5;
                                j4 = aVar6.f5179h;
                            } else {
                                aVar6 = aVar5;
                                j4 = aVar6.f5173b;
                            }
                            gVar2 = gVar4;
                            c5 = 4;
                            G.M.b(title3, null, j4, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB3, c0127p, 0, 3120, 55290);
                            G.M.b(track.getArtistLineDisplay(), null, aVar6.f5174c, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, J.b(bVar4.f5204k, 0L, l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 0, 3120, 55290);
                            c0127p.q(true);
                            c0127p.V(56910654);
                            if (z5) {
                                nVar4 = nVar3;
                                G.M.b(ModelsKt.formatDuration(Integer.valueOf(track.getDurationSec())), androidx.compose.foundation.layout.a.p(nVar3, f7, 0.0f, 2), aVar6.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar4.f5198e, 0L, l.L(9.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 48, 0, 65528);
                            } else {
                                nVar4 = nVar3;
                            }
                            c0127p.q(false);
                            c0621fB = b.f832d;
                            if (c0621fB == null) {
                                C0620e c0620e3 = new C0620e("Rounded.KeyboardArrowUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                int i32 = p031i0.G.f8411a;
                                S s6 = new S(C0518u.f7293b);
                                z zVar3 = new z(3, false);
                                zVar3.m(8.12f, 14.71f);
                                zVar3.k(12.0f, 10.83f);
                                zVar3.l(3.88f, 3.88f);
                                zVar3.h(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
                                zVar3.h(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
                                zVar3.k(12.7f, 8.71f);
                                zVar3.h(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
                                zVar3.k(6.7f, 13.3f);
                                zVar3.h(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                                zVar3.h(0.39f, 0.38f, 1.03f, 0.39f, 1.42f, 0.0f);
                                zVar3.f();
                                C0620e.a(c0620e3, zVar3.f883d, s6);
                                c0621fB = c0620e3.b();
                                b.f832d = c0621fB;
                            }
                            float f112 = 26;
                            float f113 = 17;
                            i21 = i15;
                            if (i21 > 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            c0127p.V(56920725);
                            zI2 = c0127p.i(s3) | c0127p.e(i21);
                            Object objL8 = c0127p.L();
                            if (zI2) {
                                Object c0256j12 = new C0256j3(s3, i21, 1);
                                c0127p.f0(c0256j12);
                                obj3 = c0256j12;
                            } else {
                                Object c0256j13 = new C0256j3(s3, i21, 1);
                                c0127p.f0(c0256j13);
                                obj3 = c0256j13;
                            }
                            D2.a aVar9 = (D2.a) obj3;
                            c0127p.q(false);
                            long j9 = aVar6.f5175d;
                            C0.k(c0621fB, aVar9, null, "Move up", false, z10, f112, f113, new C0518u(j9), false, c0127p, 819465216, 20);
                            C0621f c0621fF3 = l.F();
                            if (i21 < m.t(listU)) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            c0127p.V(56933909);
                            zI3 = c0127p.i(s3) | c0127p.e(i21);
                            Object objL9 = c0127p.L();
                            if (zI3) {
                                i22 = 2;
                                Object c0256j14 = new C0256j3(s3, i21, i22);
                                c0127p.f0(c0256j14);
                                obj4 = c0256j14;
                            } else {
                                i22 = 2;
                                Object c0256j15 = new C0256j3(s3, i21, i22);
                                c0127p.f0(c0256j15);
                                obj4 = c0256j15;
                            }
                            c0127p.q(false);
                            i23 = i22;
                            C0.k(c0621fF3, (D2.a) obj4, null, "Move down", false, z11, f112, f113, new C0518u(j9), false, c0127p, 819465216, 20);
                            C0621f c0621fN3 = b.N();
                            float f114 = 30;
                            float f115 = 18;
                            String str5 = "More options for " + track.getTitle();
                            c0127p.V(56947366);
                            zI4 = c0127p.i(s3) | c0127p.i(track) | c0127p.e(i21);
                            objL = c0127p.L();
                            if (zI4) {
                                obj5 = objL;
                                if (objL == obj) {
                                    Object obj11 = new D2.a() { // from class: V1.Y2
                                        @Override // D2.a
                                        public final Object a() {
                                            S2.F(s3, track.getId(), Integer.valueOf(i21), 4);
                                            return p064q2.y.f10150a;
                                        }
                                    };
                                    c0127p.f0(obj11);
                                    obj5 = obj11;
                                }
                            } else {
                                Object obj12 = new D2.a() { // from class: V1.Y2
                                    @Override // D2.a
                                    public final Object a() {
                                        S2.F(s3, track.getId(), Integer.valueOf(i21), 4);
                                        return p064q2.y.f10150a;
                                    }
                                };
                                c0127p.f0(obj12);
                                obj5 = obj12;
                            }
                            c0127p.q(false);
                            C0.k(c0621fN3, (D2.a) obj5, null, str5, false, false, f114, f115, new C0518u(j9), false, c0127p, 819462144, 52);
                            i24 = 1;
                            c0127p.q(true);
                        } else {
                            i15 = i10;
                        }
                        a.h(i14, c0127p, i14, c0809h2);
                        C0809h c0809h11 = C0811j.f11349d;
                        C0103d.V(c0809h11, c0127p, qVarD8);
                        q qVarX4 = androidx.compose.foundation.layout.a.x(nVar, 22);
                        p069s0.H hE4 = AbstractC0790n.e(V.b.f3665h, false);
                        i16 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N11 = c0127p.n();
                        q qVarD11 = V.a.d(c0127p, qVarX4);
                        c0127p.Z();
                        bVar2 = bVar;
                        if (c0127p.f2058O) {
                            c0127p.m(aVar4);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(c0809h8, c0127p, hE4);
                        C0103d.V(c0809h9, c0127p, interfaceC0124n0N11);
                        if (c0127p.f2058O) {
                            a.h(i16, c0127p, i16, c0809h2);
                        } else {
                            a.h(i16, c0127p, i16, c0809h2);
                        }
                        C0103d.V(c0809h11, c0127p, qVarD11);
                        if (i12 != 0) {
                            c0127p.V(-1340368848);
                            i17 = 16;
                            c4 = 22;
                            f6 = 1.0f;
                            C0.g(i13, null, 0L, 3, f5, 12, c0127p, 224256, 6);
                            c0127p.q(false);
                            c0809h3 = c0809h2;
                            i18 = 0;
                            nVar2 = nVar;
                            bVar3 = bVar2;
                            aVar5 = aVar3;
                            z9 = true;
                        } else {
                            c4 = 22;
                            f6 = 1.0f;
                            i17 = 16;
                            c0127p.V(-1340239671);
                            nVar2 = nVar;
                            c0809h3 = c0809h2;
                            bVar3 = bVar2;
                            aVar5 = aVar3;
                            G.M.b(N2.o.L0(2, String.valueOf(i11)), null, aVar3.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar2.f5198e, 0L, l.L(9.5d), null, null, null, l.L(0.4d), 0L, null, null, 16777085), c0127p, 0, 0, 65530);
                            i18 = 0;
                            c0127p.q(false);
                            z9 = true;
                        }
                        c0127p.q(z9);
                        f7 = 4;
                        nVar3 = nVar2;
                        AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar3, f7));
                        if (z5) {
                            i19 = 38;
                        } else {
                            i19 = 44;
                        }
                        r(track, androidx.compose.foundation.layout.a.t(nVar3, i19), 11, c0127p, RendererCapabilities.DECODER_SUPPORT_MASK);
                        AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar3, 10));
                        q qVarG4 = g0.f10851b.g(f6, true);
                        C0798w c0798wA6 = AbstractC0796u.a(AbstractC0785i.f10861c, gVar4, c0127p, i18);
                        i20 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N12 = c0127p.n();
                        q qVarD12 = V.a.d(c0127p, qVarG4);
                        c0127p.Z();
                        if (c0127p.f2058O) {
                            c0127p.m(aVar4);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(c0809h8, c0127p, c0798wA6);
                        C0103d.V(c0809h9, c0127p, interfaceC0124n0N12);
                        if (c0127p.f2058O) {
                            a.h(i20, c0127p, i20, c0809h3);
                        } else {
                            a.h(i20, c0127p, i20, c0809h3);
                        }
                        C0103d.V(c0809h11, c0127p, qVarD12);
                        String title4 = track.getTitle();
                        bVar4 = bVar3;
                        J jB4 = J.b(bVar4.f5204k, 0L, 0L, y.f1774j, null, null, 0L, 0L, null, null, 16777211);
                        if (i12 != 0) {
                            aVar6 = aVar5;
                            j4 = aVar6.f5179h;
                        } else {
                            aVar6 = aVar5;
                            j4 = aVar6.f5173b;
                        }
                        gVar2 = gVar4;
                        c5 = 4;
                        G.M.b(title4, null, j4, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB4, c0127p, 0, 3120, 55290);
                        G.M.b(track.getArtistLineDisplay(), null, aVar6.f5174c, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, J.b(bVar4.f5204k, 0L, l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 0, 3120, 55290);
                        c0127p.q(true);
                        c0127p.V(56910654);
                        if (z5) {
                            nVar4 = nVar3;
                            G.M.b(ModelsKt.formatDuration(Integer.valueOf(track.getDurationSec())), androidx.compose.foundation.layout.a.p(nVar3, f7, 0.0f, 2), aVar6.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar4.f5198e, 0L, l.L(9.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 48, 0, 65528);
                        } else {
                            nVar4 = nVar3;
                        }
                        c0127p.q(false);
                        c0621fB = b.f832d;
                        if (c0621fB == null) {
                            C0620e c0620e4 = new C0620e("Rounded.KeyboardArrowUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i33 = p031i0.G.f8411a;
                            S s7 = new S(C0518u.f7293b);
                            z zVar4 = new z(3, false);
                            zVar4.m(8.12f, 14.71f);
                            zVar4.k(12.0f, 10.83f);
                            zVar4.l(3.88f, 3.88f);
                            zVar4.h(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
                            zVar4.h(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
                            zVar4.k(12.7f, 8.71f);
                            zVar4.h(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
                            zVar4.k(6.7f, 13.3f);
                            zVar4.h(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                            zVar4.h(0.39f, 0.38f, 1.03f, 0.39f, 1.42f, 0.0f);
                            zVar4.f();
                            C0620e.a(c0620e4, zVar4.f883d, s7);
                            c0621fB = c0620e4.b();
                            b.f832d = c0621fB;
                        }
                        float f116 = 26;
                        float f117 = 17;
                        i21 = i15;
                        if (i21 > 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        c0127p.V(56920725);
                        zI2 = c0127p.i(s3) | c0127p.e(i21);
                        Object objL10 = c0127p.L();
                        if (zI2) {
                            Object c0256j16 = new C0256j3(s3, i21, 1);
                            c0127p.f0(c0256j16);
                            obj3 = c0256j16;
                        } else {
                            Object c0256j17 = new C0256j3(s3, i21, 1);
                            c0127p.f0(c0256j17);
                            obj3 = c0256j17;
                        }
                        D2.a aVar10 = (D2.a) obj3;
                        c0127p.q(false);
                        long j10 = aVar6.f5175d;
                        C0.k(c0621fB, aVar10, null, "Move up", false, z10, f116, f117, new C0518u(j10), false, c0127p, 819465216, 20);
                        C0621f c0621fF4 = l.F();
                        if (i21 < m.t(listU)) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        c0127p.V(56933909);
                        zI3 = c0127p.i(s3) | c0127p.e(i21);
                        Object objL11 = c0127p.L();
                        if (zI3) {
                            i22 = 2;
                            Object c0256j18 = new C0256j3(s3, i21, i22);
                            c0127p.f0(c0256j18);
                            obj4 = c0256j18;
                        } else {
                            i22 = 2;
                            Object c0256j19 = new C0256j3(s3, i21, i22);
                            c0127p.f0(c0256j19);
                            obj4 = c0256j19;
                        }
                        c0127p.q(false);
                        i23 = i22;
                        C0.k(c0621fF4, (D2.a) obj4, null, "Move down", false, z11, f116, f117, new C0518u(j10), false, c0127p, 819465216, 20);
                        C0621f c0621fN4 = b.N();
                        float f118 = 30;
                        float f119 = 18;
                        String str6 = "More options for " + track.getTitle();
                        c0127p.V(56947366);
                        zI4 = c0127p.i(s3) | c0127p.i(track) | c0127p.e(i21);
                        objL = c0127p.L();
                        if (zI4) {
                            obj5 = objL;
                            if (objL == obj) {
                                Object obj13 = new D2.a() { // from class: V1.Y2
                                    @Override // D2.a
                                    public final Object a() {
                                        S2.F(s3, track.getId(), Integer.valueOf(i21), 4);
                                        return p064q2.y.f10150a;
                                    }
                                };
                                c0127p.f0(obj13);
                                obj5 = obj13;
                            }
                        } else {
                            Object obj14 = new D2.a() { // from class: V1.Y2
                                @Override // D2.a
                                public final Object a() {
                                    S2.F(s3, track.getId(), Integer.valueOf(i21), 4);
                                    return p064q2.y.f10150a;
                                }
                            };
                            c0127p.f0(obj14);
                            obj5 = obj14;
                        }
                        c0127p.q(false);
                        C0.k(c0621fN4, (D2.a) obj5, null, str6, false, false, f118, f119, new C0518u(j10), false, c0127p, 819462144, 52);
                        i24 = 1;
                        c0127p.q(true);
                    }
                    bVar = bVar4;
                    aVar = aVar6;
                    i8 = i24;
                    i26 = i23;
                    i10 = i11;
                    gVar = gVar2;
                    nVar = nVar4;
                    f4 = f6;
                    i28 = i17;
                    z6 = false;
                    j4Var2 = j4Var;
                }
                z7 = i8;
                boolean z16 = z6;
                c0127p.q(z16);
                c0127p.q(z16);
            }
            c0127p.q(z7);
            z12 = z5;
            i25 = i9;
        } else {
            if (i29 != 0) {
                z5 = false;
            } else {
                z5 = z4;
            }
            aVar = (W1.a) c0127p.l(W1.c.f5208c);
            bVar = (W1.b) c0127p.l(W1.c.f5209d);
            listU = p067r2.l.U(j4Var2.f4681H, Log.LOG_LEVEL_OFF);
            q qVarR3 = AbstractC0551d.r(qVar, AbstractC0551d.o(c0127p));
            C0779c c0779c3 = AbstractC0785i.f10861c;
            gVar = V.b.f3673p;
            C0798w c0798wA7 = AbstractC0796u.a(c0779c3, gVar, c0127p, 0);
            i7 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N13 = c0127p.n();
            q qVarD13 = V.a.d(c0127p, qVarR3);
            InterfaceC0812k.f11355c.getClass();
            aVar2 = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(aVar2);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, c0798wA7);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N13);
            c0809h = C0811j.f11352g;
            if (c0127p.f2058O) {
                a.h(i7, c0127p, i7, c0809h);
            } else {
                a.h(i7, c0127p, i7, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD13);
            c0127p.V(-1179763287);
            c0127p.V(-1839175748);
            zIsEmpty = listU.isEmpty();
            nVar = n.f3688a;
            f4 = 1.0f;
            if (zIsEmpty) {
                float f21 = 4;
                float f1110 = 16;
                Z z17 = new Z(f1110, f1110, f1110, f1110);
                R.a aVarB3 = R.f.b(-410739754, new C0247i(bVar, aVar, i26), c0127p);
                i9 = Log.LOG_LEVEL_OFF;
                C0.l(androidx.compose.foundation.layout.a.r(androidx.compose.foundation.layout.a.h(nVar, 1.0f), 0.0f, f21, 0.0f, 0.0f, 13), 22, z17, f21, 0.0f, aVarB3, c0127p, 200118, 16);
                c0127p.q(false);
                c0127p.q(false);
                z7 = 1;
            } else {
                i8 = 1;
                z6 = false;
                i9 = Log.LOG_LEVEL_OFF;
                c0127p.q(false);
                c0127p.V(-1839161751);
                i10 = 0;
                while (r32.hasNext()) {
                    i11 = i10 + 1;
                    if (i10 < 0) {
                        m.x();
                        throw null;
                    }
                    String str7 = (String) obj6;
                    track = (Track) j4Var2.f4700e.get(str7);
                    if (track == null) {
                        i24 = i8;
                        i17 = i28;
                        i23 = i26;
                        bVar4 = bVar;
                        f6 = f4;
                        aVar6 = aVar;
                        nVar4 = nVar;
                        gVar2 = gVar;
                        c4 = 22;
                        c5 = 4;
                    } else {
                        if (i10 != j4Var2.f4682I) {
                            i12 = i8;
                        } else {
                            i12 = i8;
                        }
                        if (i12 == 0) {
                            i13 = 0;
                        } else {
                            i13 = 0;
                        }
                        q qVarH3 = androidx.compose.foundation.layout.a.h(nVar, f4);
                        f5 = i26;
                        V.g gVar5 = gVar;
                        q qVarN3 = G2.a.n(androidx.compose.foundation.layout.a.p(qVarH3, 0.0f, f5, i8), p086x.e.a(i28));
                        if (i12 != 0) {
                            long j11 = aVar.f5181j;
                            if (aVar.f5172a) {
                                f8 = 0.3f;
                            } else {
                                f8 = 0.55f;
                            }
                            jC = C0518u.c(f8, j11);
                        } else {
                            jC = C0518u.f7298g;
                        }
                        q qVarB3 = androidx.compose.foundation.a.b(qVarN3, jC, AbstractC0514p.f7286a);
                        c0127p.V(1582825840);
                        zI = c0127p.i(s3) | c0127p.e(i10);
                        Object objL12 = c0127p.L();
                        obj = C0119l.f2024a;
                        if (zI) {
                            z8 = false;
                            Object c0256j110 = new C0256j3(s3, i10, false ? 1 : 0);
                            c0127p.f0(c0256j110);
                            obj2 = c0256j110;
                        } else {
                            z8 = false;
                            Object c0256j111 = new C0256j3(s3, i10, false ? 1 : 0);
                            c0127p.f0(c0256j111);
                            obj2 = c0256j111;
                        }
                        c0127p.q(z8);
                        float f1111 = 6;
                        q qVarQ3 = androidx.compose.foundation.layout.a.q(androidx.compose.foundation.a.f(qVarB3, false, null, null, (D2.a) obj2, 7), 8, f1111, f5, f1111);
                        e0 e0VarB3 = d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p, 48);
                        i14 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N14 = c0127p.n();
                        q qVarD14 = V.a.d(c0127p, qVarQ3);
                        InterfaceC0812k.f11355c.getClass();
                        aVar3 = aVar;
                        aVar4 = C0811j.f11347b;
                        c0127p.Z();
                        if (c0127p.f2058O) {
                            c0127p.m(aVar4);
                        } else {
                            c0127p.i0();
                        }
                        C0809h c0809h12 = C0811j.f11351f;
                        C0103d.V(c0809h12, c0127p, e0VarB3);
                        C0809h c0809h13 = C0811j.f11350e;
                        C0103d.V(c0809h13, c0127p, interfaceC0124n0N14);
                        c0809h2 = C0811j.f11352g;
                        if (c0127p.f2058O) {
                            i15 = i10;
                            if (!E2.l.a(c0127p.L(), Integer.valueOf(i14))) {
                            }
                            C0809h c0809h14 = C0811j.f11349d;
                            C0103d.V(c0809h14, c0127p, qVarD14);
                            q qVarX5 = androidx.compose.foundation.layout.a.x(nVar, 22);
                            p069s0.H hE5 = AbstractC0790n.e(V.b.f3665h, false);
                            i16 = c0127p.f2059P;
                            InterfaceC0124n0 interfaceC0124n0N15 = c0127p.n();
                            q qVarD15 = V.a.d(c0127p, qVarX5);
                            c0127p.Z();
                            bVar2 = bVar;
                            if (c0127p.f2058O) {
                                c0127p.m(aVar4);
                            } else {
                                c0127p.i0();
                            }
                            C0103d.V(c0809h12, c0127p, hE5);
                            C0103d.V(c0809h13, c0127p, interfaceC0124n0N15);
                            if (c0127p.f2058O) {
                                a.h(i16, c0127p, i16, c0809h2);
                            } else {
                                a.h(i16, c0127p, i16, c0809h2);
                            }
                            C0103d.V(c0809h14, c0127p, qVarD15);
                            if (i12 != 0) {
                                c0127p.V(-1340368848);
                                i17 = 16;
                                c4 = 22;
                                f6 = 1.0f;
                                C0.g(i13, null, 0L, 3, f5, 12, c0127p, 224256, 6);
                                c0127p.q(false);
                                c0809h3 = c0809h2;
                                i18 = 0;
                                nVar2 = nVar;
                                bVar3 = bVar2;
                                aVar5 = aVar3;
                                z9 = true;
                            } else {
                                c4 = 22;
                                f6 = 1.0f;
                                i17 = 16;
                                c0127p.V(-1340239671);
                                nVar2 = nVar;
                                c0809h3 = c0809h2;
                                bVar3 = bVar2;
                                aVar5 = aVar3;
                                G.M.b(N2.o.L0(2, String.valueOf(i11)), null, aVar3.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar2.f5198e, 0L, l.L(9.5d), null, null, null, l.L(0.4d), 0L, null, null, 16777085), c0127p, 0, 0, 65530);
                                i18 = 0;
                                c0127p.q(false);
                                z9 = true;
                            }
                            c0127p.q(z9);
                            f7 = 4;
                            nVar3 = nVar2;
                            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar3, f7));
                            if (z5) {
                                i19 = 38;
                            } else {
                                i19 = 44;
                            }
                            r(track, androidx.compose.foundation.layout.a.t(nVar3, i19), 11, c0127p, RendererCapabilities.DECODER_SUPPORT_MASK);
                            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar3, 10));
                            q qVarG5 = g0.f10851b.g(f6, true);
                            C0798w c0798wA8 = AbstractC0796u.a(AbstractC0785i.f10861c, gVar5, c0127p, i18);
                            i20 = c0127p.f2059P;
                            InterfaceC0124n0 interfaceC0124n0N16 = c0127p.n();
                            q qVarD16 = V.a.d(c0127p, qVarG5);
                            c0127p.Z();
                            if (c0127p.f2058O) {
                                c0127p.m(aVar4);
                            } else {
                                c0127p.i0();
                            }
                            C0103d.V(c0809h12, c0127p, c0798wA8);
                            C0103d.V(c0809h13, c0127p, interfaceC0124n0N16);
                            if (c0127p.f2058O) {
                                a.h(i20, c0127p, i20, c0809h3);
                            } else {
                                a.h(i20, c0127p, i20, c0809h3);
                            }
                            C0103d.V(c0809h14, c0127p, qVarD16);
                            String title5 = track.getTitle();
                            bVar4 = bVar3;
                            J jB5 = J.b(bVar4.f5204k, 0L, 0L, y.f1774j, null, null, 0L, 0L, null, null, 16777211);
                            if (i12 != 0) {
                                aVar6 = aVar5;
                                j4 = aVar6.f5179h;
                            } else {
                                aVar6 = aVar5;
                                j4 = aVar6.f5173b;
                            }
                            gVar2 = gVar5;
                            c5 = 4;
                            G.M.b(title5, null, j4, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB5, c0127p, 0, 3120, 55290);
                            G.M.b(track.getArtistLineDisplay(), null, aVar6.f5174c, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, J.b(bVar4.f5204k, 0L, l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 0, 3120, 55290);
                            c0127p.q(true);
                            c0127p.V(56910654);
                            if (z5) {
                                nVar4 = nVar3;
                                G.M.b(ModelsKt.formatDuration(Integer.valueOf(track.getDurationSec())), androidx.compose.foundation.layout.a.p(nVar3, f7, 0.0f, 2), aVar6.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar4.f5198e, 0L, l.L(9.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 48, 0, 65528);
                            } else {
                                nVar4 = nVar3;
                            }
                            c0127p.q(false);
                            c0621fB = b.f832d;
                            if (c0621fB == null) {
                                C0620e c0620e5 = new C0620e("Rounded.KeyboardArrowUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                int i34 = p031i0.G.f8411a;
                                S s8 = new S(C0518u.f7293b);
                                z zVar5 = new z(3, false);
                                zVar5.m(8.12f, 14.71f);
                                zVar5.k(12.0f, 10.83f);
                                zVar5.l(3.88f, 3.88f);
                                zVar5.h(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
                                zVar5.h(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
                                zVar5.k(12.7f, 8.71f);
                                zVar5.h(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
                                zVar5.k(6.7f, 13.3f);
                                zVar5.h(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                                zVar5.h(0.39f, 0.38f, 1.03f, 0.39f, 1.42f, 0.0f);
                                zVar5.f();
                                C0620e.a(c0620e5, zVar5.f883d, s8);
                                c0621fB = c0620e5.b();
                                b.f832d = c0621fB;
                            }
                            float f1112 = 26;
                            float f1113 = 17;
                            i21 = i15;
                            if (i21 > 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            c0127p.V(56920725);
                            zI2 = c0127p.i(s3) | c0127p.e(i21);
                            Object objL13 = c0127p.L();
                            if (zI2) {
                                Object c0256j112 = new C0256j3(s3, i21, 1);
                                c0127p.f0(c0256j112);
                                obj3 = c0256j112;
                            } else {
                                Object c0256j113 = new C0256j3(s3, i21, 1);
                                c0127p.f0(c0256j113);
                                obj3 = c0256j113;
                            }
                            D2.a aVar11 = (D2.a) obj3;
                            c0127p.q(false);
                            long j12 = aVar6.f5175d;
                            C0.k(c0621fB, aVar11, null, "Move up", false, z10, f1112, f1113, new C0518u(j12), false, c0127p, 819465216, 20);
                            C0621f c0621fF5 = l.F();
                            if (i21 < m.t(listU)) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            c0127p.V(56933909);
                            zI3 = c0127p.i(s3) | c0127p.e(i21);
                            Object objL14 = c0127p.L();
                            if (zI3) {
                                i22 = 2;
                                Object c0256j114 = new C0256j3(s3, i21, i22);
                                c0127p.f0(c0256j114);
                                obj4 = c0256j114;
                            } else {
                                i22 = 2;
                                Object c0256j115 = new C0256j3(s3, i21, i22);
                                c0127p.f0(c0256j115);
                                obj4 = c0256j115;
                            }
                            c0127p.q(false);
                            i23 = i22;
                            C0.k(c0621fF5, (D2.a) obj4, null, "Move down", false, z11, f1112, f1113, new C0518u(j12), false, c0127p, 819465216, 20);
                            C0621f c0621fN5 = b.N();
                            float f1114 = 30;
                            float f1115 = 18;
                            String str8 = "More options for " + track.getTitle();
                            c0127p.V(56947366);
                            zI4 = c0127p.i(s3) | c0127p.i(track) | c0127p.e(i21);
                            objL = c0127p.L();
                            if (zI4) {
                                obj5 = objL;
                                if (objL == obj) {
                                    Object obj15 = new D2.a() { // from class: V1.Y2
                                        @Override // D2.a
                                        public final Object a() {
                                            S2.F(s3, track.getId(), Integer.valueOf(i21), 4);
                                            return p064q2.y.f10150a;
                                        }
                                    };
                                    c0127p.f0(obj15);
                                    obj5 = obj15;
                                }
                            } else {
                                Object obj16 = new D2.a() { // from class: V1.Y2
                                    @Override // D2.a
                                    public final Object a() {
                                        S2.F(s3, track.getId(), Integer.valueOf(i21), 4);
                                        return p064q2.y.f10150a;
                                    }
                                };
                                c0127p.f0(obj16);
                                obj5 = obj16;
                            }
                            c0127p.q(false);
                            C0.k(c0621fN5, (D2.a) obj5, null, str8, false, false, f1114, f1115, new C0518u(j12), false, c0127p, 819462144, 52);
                            i24 = 1;
                            c0127p.q(true);
                        } else {
                            i15 = i10;
                        }
                        a.h(i14, c0127p, i14, c0809h2);
                        C0809h c0809h15 = C0811j.f11349d;
                        C0103d.V(c0809h15, c0127p, qVarD14);
                        q qVarX6 = androidx.compose.foundation.layout.a.x(nVar, 22);
                        p069s0.H hE6 = AbstractC0790n.e(V.b.f3665h, false);
                        i16 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N17 = c0127p.n();
                        q qVarD17 = V.a.d(c0127p, qVarX6);
                        c0127p.Z();
                        bVar2 = bVar;
                        if (c0127p.f2058O) {
                            c0127p.m(aVar4);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(c0809h12, c0127p, hE6);
                        C0103d.V(c0809h13, c0127p, interfaceC0124n0N17);
                        if (c0127p.f2058O) {
                            a.h(i16, c0127p, i16, c0809h2);
                        } else {
                            a.h(i16, c0127p, i16, c0809h2);
                        }
                        C0103d.V(c0809h15, c0127p, qVarD17);
                        if (i12 != 0) {
                            c0127p.V(-1340368848);
                            i17 = 16;
                            c4 = 22;
                            f6 = 1.0f;
                            C0.g(i13, null, 0L, 3, f5, 12, c0127p, 224256, 6);
                            c0127p.q(false);
                            c0809h3 = c0809h2;
                            i18 = 0;
                            nVar2 = nVar;
                            bVar3 = bVar2;
                            aVar5 = aVar3;
                            z9 = true;
                        } else {
                            c4 = 22;
                            f6 = 1.0f;
                            i17 = 16;
                            c0127p.V(-1340239671);
                            nVar2 = nVar;
                            c0809h3 = c0809h2;
                            bVar3 = bVar2;
                            aVar5 = aVar3;
                            G.M.b(N2.o.L0(2, String.valueOf(i11)), null, aVar3.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar2.f5198e, 0L, l.L(9.5d), null, null, null, l.L(0.4d), 0L, null, null, 16777085), c0127p, 0, 0, 65530);
                            i18 = 0;
                            c0127p.q(false);
                            z9 = true;
                        }
                        c0127p.q(z9);
                        f7 = 4;
                        nVar3 = nVar2;
                        AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar3, f7));
                        if (z5) {
                            i19 = 38;
                        } else {
                            i19 = 44;
                        }
                        r(track, androidx.compose.foundation.layout.a.t(nVar3, i19), 11, c0127p, RendererCapabilities.DECODER_SUPPORT_MASK);
                        AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar3, 10));
                        q qVarG6 = g0.f10851b.g(f6, true);
                        C0798w c0798wA9 = AbstractC0796u.a(AbstractC0785i.f10861c, gVar5, c0127p, i18);
                        i20 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N18 = c0127p.n();
                        q qVarD18 = V.a.d(c0127p, qVarG6);
                        c0127p.Z();
                        if (c0127p.f2058O) {
                            c0127p.m(aVar4);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(c0809h12, c0127p, c0798wA9);
                        C0103d.V(c0809h13, c0127p, interfaceC0124n0N18);
                        if (c0127p.f2058O) {
                            a.h(i20, c0127p, i20, c0809h3);
                        } else {
                            a.h(i20, c0127p, i20, c0809h3);
                        }
                        C0103d.V(c0809h15, c0127p, qVarD18);
                        String title6 = track.getTitle();
                        bVar4 = bVar3;
                        J jB6 = J.b(bVar4.f5204k, 0L, 0L, y.f1774j, null, null, 0L, 0L, null, null, 16777211);
                        if (i12 != 0) {
                            aVar6 = aVar5;
                            j4 = aVar6.f5179h;
                        } else {
                            aVar6 = aVar5;
                            j4 = aVar6.f5173b;
                        }
                        gVar2 = gVar5;
                        c5 = 4;
                        G.M.b(title6, null, j4, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB6, c0127p, 0, 3120, 55290);
                        G.M.b(track.getArtistLineDisplay(), null, aVar6.f5174c, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, J.b(bVar4.f5204k, 0L, l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 0, 3120, 55290);
                        c0127p.q(true);
                        c0127p.V(56910654);
                        if (z5) {
                            nVar4 = nVar3;
                            G.M.b(ModelsKt.formatDuration(Integer.valueOf(track.getDurationSec())), androidx.compose.foundation.layout.a.p(nVar3, f7, 0.0f, 2), aVar6.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar4.f5198e, 0L, l.L(9.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 48, 0, 65528);
                        } else {
                            nVar4 = nVar3;
                        }
                        c0127p.q(false);
                        c0621fB = b.f832d;
                        if (c0621fB == null) {
                            C0620e c0620e6 = new C0620e("Rounded.KeyboardArrowUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i35 = p031i0.G.f8411a;
                            S s9 = new S(C0518u.f7293b);
                            z zVar6 = new z(3, false);
                            zVar6.m(8.12f, 14.71f);
                            zVar6.k(12.0f, 10.83f);
                            zVar6.l(3.88f, 3.88f);
                            zVar6.h(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
                            zVar6.h(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
                            zVar6.k(12.7f, 8.71f);
                            zVar6.h(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
                            zVar6.k(6.7f, 13.3f);
                            zVar6.h(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                            zVar6.h(0.39f, 0.38f, 1.03f, 0.39f, 1.42f, 0.0f);
                            zVar6.f();
                            C0620e.a(c0620e6, zVar6.f883d, s9);
                            c0621fB = c0620e6.b();
                            b.f832d = c0621fB;
                        }
                        float f1116 = 26;
                        float f1117 = 17;
                        i21 = i15;
                        if (i21 > 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        c0127p.V(56920725);
                        zI2 = c0127p.i(s3) | c0127p.e(i21);
                        Object objL15 = c0127p.L();
                        if (zI2) {
                            Object c0256j116 = new C0256j3(s3, i21, 1);
                            c0127p.f0(c0256j116);
                            obj3 = c0256j116;
                        } else {
                            Object c0256j117 = new C0256j3(s3, i21, 1);
                            c0127p.f0(c0256j117);
                            obj3 = c0256j117;
                        }
                        D2.a aVar12 = (D2.a) obj3;
                        c0127p.q(false);
                        long j13 = aVar6.f5175d;
                        C0.k(c0621fB, aVar12, null, "Move up", false, z10, f1116, f1117, new C0518u(j13), false, c0127p, 819465216, 20);
                        C0621f c0621fF6 = l.F();
                        if (i21 < m.t(listU)) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        c0127p.V(56933909);
                        zI3 = c0127p.i(s3) | c0127p.e(i21);
                        Object objL16 = c0127p.L();
                        if (zI3) {
                            i22 = 2;
                            Object c0256j118 = new C0256j3(s3, i21, i22);
                            c0127p.f0(c0256j118);
                            obj4 = c0256j118;
                        } else {
                            i22 = 2;
                            Object c0256j119 = new C0256j3(s3, i21, i22);
                            c0127p.f0(c0256j119);
                            obj4 = c0256j119;
                        }
                        c0127p.q(false);
                        i23 = i22;
                        C0.k(c0621fF6, (D2.a) obj4, null, "Move down", false, z11, f1116, f1117, new C0518u(j13), false, c0127p, 819465216, 20);
                        C0621f c0621fN6 = b.N();
                        float f1118 = 30;
                        float f1119 = 18;
                        String str9 = "More options for " + track.getTitle();
                        c0127p.V(56947366);
                        zI4 = c0127p.i(s3) | c0127p.i(track) | c0127p.e(i21);
                        objL = c0127p.L();
                        if (zI4) {
                            obj5 = objL;
                            if (objL == obj) {
                                Object obj17 = new D2.a() { // from class: V1.Y2
                                    @Override // D2.a
                                    public final Object a() {
                                        S2.F(s3, track.getId(), Integer.valueOf(i21), 4);
                                        return p064q2.y.f10150a;
                                    }
                                };
                                c0127p.f0(obj17);
                                obj5 = obj17;
                            }
                        } else {
                            Object obj18 = new D2.a() { // from class: V1.Y2
                                @Override // D2.a
                                public final Object a() {
                                    S2.F(s3, track.getId(), Integer.valueOf(i21), 4);
                                    return p064q2.y.f10150a;
                                }
                            };
                            c0127p.f0(obj18);
                            obj5 = obj18;
                        }
                        c0127p.q(false);
                        C0.k(c0621fN6, (D2.a) obj5, null, str9, false, false, f1118, f1119, new C0518u(j13), false, c0127p, 819462144, 52);
                        i24 = 1;
                        c0127p.q(true);
                    }
                    bVar = bVar4;
                    aVar = aVar6;
                    i8 = i24;
                    i26 = i23;
                    i10 = i11;
                    gVar = gVar2;
                    nVar = nVar4;
                    f4 = f6;
                    i28 = i17;
                    z6 = false;
                    j4Var2 = j4Var;
                }
                z7 = i8;
                boolean z18 = z6;
                c0127p.q(z18);
                c0127p.q(z18);
            }
            c0127p.q(z7);
            z12 = z5;
            i25 = i9;
        }
        c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new D2.e() { // from class: V1.Z2
                @Override // D2.e
                public final Object invoke(Object obj19, Object obj110) {
                    ((Integer) obj110).getClass();
                    int iZ = C0103d.Z(i5 | 1);
                    int i36 = i25;
                    p046m0.d.m(j4Var, s3, qVar, z12, i36, (C0127p) obj19, iZ, i6);
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    public static final void n(j4 j4Var, S2 s3, C0127p c0127p, int i4) {
        int i5;
        E2.l.e("state", j4Var);
        E2.l.e("vm", s3);
        c0127p.X(-418435887);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(j4Var) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.i(s3) ? 32 : 16;
        }
        if ((i5 & 19) == 18 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.a aVar = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
            c0127p.V(-890281818);
            Object objL = c0127p.L();
            W w3 = C0119l.f2024a;
            W w4 = W.f1975i;
            if (objL == w3) {
                objL = C0103d.N("queue", w4);
                c0127p.f0(objL);
            }
            InterfaceC0102c0 interfaceC0102c0 = (InterfaceC0102c0) objL;
            Object objF = j.f(c0127p, false, -890279868);
            if (objF == w3) {
                objF = C0103d.N(Boolean.FALSE, w4);
                c0127p.f0(objF);
            }
            InterfaceC0102c0 interfaceC0102c1 = (InterfaceC0102c0) objF;
            c0127p.q(false);
            c0127p.V(-890278244);
            boolean zI = c0127p.i(s3);
            Object objL2 = c0127p.L();
            if (zI || objL2 == w3) {
                objL2 = new C0219c1(s3, 23);
                c0127p.f0(objL2);
            }
            c0127p.q(false);
            l.c(false, (D2.a) objL2, c0127p, 0, 1);
            n nVar = n.f3688a;
            q qVarB = androidx.compose.foundation.a.b(androidx.compose.foundation.layout.a.f5764c, aVar.f5192u, AbstractC0514p.f7286a);
            c0127p.V(-890273207);
            Object objL3 = c0127p.L();
            if (objL3 == w3) {
                objL3 = new p068s.i();
                c0127p.f0(objL3);
            }
            p068s.i iVar = (p068s.i) objL3;
            c0127p.q(false);
            c0127p.V(-890271300);
            boolean zI2 = c0127p.i(s3);
            Object objL4 = c0127p.L();
            if (zI2 || objL4 == w3) {
                objL4 = new C0219c1(s3, 24);
                c0127p.f0(objL4);
            }
            c0127p.q(false);
            q qVarE = androidx.compose.foundation.a.e(qVarB, iVar, null, false, (D2.a) objL4, 28);
            p069s0.H hE = AbstractC0790n.e(V.b.f3668k, false);
            int i6 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            q qVarD = V.a.d(c0127p, qVarE);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, hE);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
            C0809h c0809h = C0811j.f11352g;
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i6))) {
                a.h(i6, c0127p, i6, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD);
            q qVarH = AbstractC0778b.h(androidx.compose.foundation.layout.a.f(androidx.compose.foundation.layout.a.y(androidx.compose.foundation.layout.a.h(nVar, 1.0f), 680), 0.82f));
            c0127p.V(-1217388536);
            Object objL5 = c0127p.L();
            if (objL5 == w3) {
                objL5 = new p068s.i();
                c0127p.f0(objL5);
            }
            p068s.i iVar2 = (p068s.i) objL5;
            Object objF2 = j.f(c0127p, false, -1217386652);
            if (objF2 == w3) {
                objF2 = new F1.e(5);
                c0127p.f0(objF2);
            }
            c0127p.q(false);
            float f4 = 0;
            C0.l(androidx.compose.foundation.a.e(qVarH, iVar2, null, false, (D2.a) objF2, 28), 34, new Z(f4, f4, f4, f4), 22, 0.0f, R.f.b(-460466072, new C0330y3(j4Var, aVar, s3, bVar, interfaceC0102c0, interfaceC0102c1), c0127p), c0127p, 200112, 16);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0237g(j4Var, s3, i4, 17);
        }
    }

    public static final void o(q qVar, R.a aVar, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(-2105228848);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.g(qVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.i(aVar) ? 32 : 16;
        }
        if ((i5 & 19) == 18 && c0127p.C()) {
            c0127p.Q();
        } else {
            C.P p4 = C.P.f397a;
            int i6 = ((i5 << 3) & 112) | ((i5 >> 3) & 14) | RendererCapabilities.DECODER_SUPPORT_MASK;
            int i7 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            q qVarD = V.a.d(c0127p, qVar);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i = C0811j.f11347b;
            int i8 = ((i6 << 6) & 896) | 6;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, p4);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
            C0809h c0809h = C0811j.f11352g;
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i7))) {
                a.h(i7, c0127p, i7, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD);
            aVar.invoke(c0127p, Integer.valueOf((i8 >> 6) & 14));
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new Q(i4, 0, qVar, aVar);
        }
    }

    public static final long p(int i4, int i5) {
        if (i4 < 0) {
            throw new IllegalArgumentException(("start cannot be negative. [start: " + i4 + ", end: " + i5 + ']').toString());
        }
        if (i5 >= 0) {
            long j4 = (((long) i5) & 4294967295L) | (((long) i4) << 32);
            int i6 = D0.I.f626c;
            return j4;
        }
        throw new IllegalArgumentException(("end cannot be negative. [start: " + i4 + ", end: " + i5 + ']').toString());
    }

    public static final void q(final Track track, final float f4, final float f5, final float f6, final q qVar, C0127p c0127p, final int i4) {
        int i5;
        c0127p.X(37430311);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(track) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.d(f4) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.d(f5) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= c0127p.d(f6) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= c0127p.g(qVar) ? 16384 : 8192;
        }
        if ((i5 & 9363) == 9362 && c0127p.C()) {
            c0127p.Q();
        } else {
            AbstractC0778b.a(qVar, null, false, R.f.b(1658043773, new A3(f4, f5, f6, track), c0127p), c0127p, ((i5 >> 12) & 14) | 3072);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new D2.e() { // from class: V1.g3
                @Override // D2.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = C0103d.Z(i4 | 1);
                    Track track2 = track;
                    float f7 = f6;
                    V.q qVar2 = qVar;
                    p046m0.d.q(track2, f4, f5, f7, qVar2, (C0127p) obj, iZ);
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    public static final void r(final Track track, final q qVar, final float f4, C0127p c0127p, final int i4) {
        int i5;
        E2.l.e("track", track);
        c0127p.X(-452986131);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(track) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.g(qVar) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.d(f4) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && c0127p.C()) {
            c0127p.Q();
        } else {
            a(track.getArtStyle(), track.getPalette(), qVar, track.getArtworkUrl(), f4, track.getTitle(), c0127p, ((i5 << 3) & 896) | ((i5 << 6) & 57344));
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new D2.e() { // from class: V1.J
                @Override // D2.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = C0103d.Z(i4 | 1);
                    V.q qVar2 = qVar;
                    float f5 = f4;
                    p046m0.d.r(track, qVar2, f5, (C0127p) obj, iZ);
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r13v20, resolved type: java.lang.Object[] */
    /* JADX WARN: Code duplicated, block: B:104:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:107:0x0401  */
    /* JADX WARN: Code duplicated, block: B:110:0x0407  */
    /* JADX WARN: Code duplicated, block: B:112:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:115:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:118:0x0754  */
    /* JADX WARN: Code duplicated, block: B:119:0x0757  */
    /* JADX WARN: Code duplicated, block: B:122:0x0763  */
    /* JADX WARN: Code duplicated, block: B:124:0x0767  */
    /* JADX WARN: Code duplicated, block: B:126:0x076d  */
    /* JADX WARN: Code duplicated, block: B:127:0x0770  */
    /* JADX WARN: Code duplicated, block: B:132:0x0787  */
    /* JADX WARN: Code duplicated, block: B:79:0x030a  */
    /* JADX WARN: Code duplicated, block: B:82:0x033d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0343  */
    /* JADX WARN: Code duplicated, block: B:91:0x0365  */
    /* JADX WARN: Code duplicated, block: B:94:0x0370  */
    /* JADX WARN: Code duplicated, block: B:95:0x0375  */
    /* JADX WARN: Code duplicated, block: B:97:0x037b  */
    /* JADX WARN: Code duplicated, block: B:98:0x037e  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void s(final j4 j4Var, final S2 s3, final q qVar, final boolean z3, C0127p c0127p, final int i4) {
        int i5;
        W w3;
        long j4;
        boolean zI;
        Object objL;
        boolean z4;
        int i6;
        boolean z5;
        C0621f c0621fN0;
        String str;
        boolean zI2;
        Object objL2;
        String str2;
        C0621f c0621fB;
        long j5;
        String str3;
        boolean zI3;
        Object objL3;
        C0621f c0621fB2;
        E2.l.e("state", j4Var);
        E2.l.e("vm", s3);
        c0127p.X(-444069771);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(j4Var) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.i(s3) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.g(qVar) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= c0127p.h(z3) ? 2048 : 1024;
        }
        if ((i5 & 1171) == 1170 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.a aVar = (W1.a) c0127p.l(W1.c.f5208c);
            float f4 = z3 ? 56 : 64;
            q qVarP = androidx.compose.foundation.layout.a.p(qVar, 0.0f, 2, 1);
            e0 e0VarB = d0.b(AbstractC0785i.f10863e, V.b.f3671n, c0127p, 54);
            int i7 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            q qVarD = V.a.d(c0127p, qVarP);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0809h c0809h = C0811j.f11351f;
            C0103d.V(c0809h, c0127p, e0VarB);
            C0809h c0809h2 = C0811j.f11350e;
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N);
            C0809h c0809h3 = C0811j.f11352g;
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i7))) {
                a.h(i7, c0127p, i7, c0809h3);
            }
            C0809h c0809h4 = C0811j.f11349d;
            C0103d.V(c0809h4, c0127p, qVarD);
            C0621f c0621fH = p3.d.H();
            float f5 = 40;
            float f6 = 19;
            boolean z6 = j4Var.f4683J;
            long j6 = z6 ? aVar.f5179h : aVar.f5174c;
            String str4 = z6 ? "Shuffle on" : "Shuffle off";
            c0127p.V(-2005828902);
            boolean zI4 = c0127p.i(s3);
            Object objL4 = c0127p.L();
            W w4 = C0119l.f2024a;
            if (zI4 || objL4 == w4) {
                objL4 = new C0219c1(s3, 28);
                c0127p.f0(objL4);
            }
            c0127p.q(false);
            C0.k(c0621fH, (D2.a) objL4, null, str4, false, false, f5, f6, new C0518u(j6), z6, c0127p, 14155776, 52);
            C0621f c0621fB3 = b.f836h;
            if (c0621fB3 == null) {
                C0620e c0620e = new C0620e("Rounded.SkipPrevious", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i8 = p031i0.G.f8411a;
                S s4 = new S(C0518u.f7293b);
                z zVarD = j.d(7.0f, 6.0f);
                zVarD.h(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                zVarD.r(10.0f);
                zVarD.h(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
                zVarD.o(-1.0f, -0.45f, -1.0f, -1.0f);
                zVarD.k(6.0f, 7.0f);
                zVarD.h(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
                zVarD.f();
                zVarD.m(10.66f, 12.82f);
                zVarD.l(5.77f, 4.07f);
                zVarD.h(0.66f, 0.47f, 1.58f, -0.01f, 1.58f, -0.82f);
                zVarD.k(18.01f, 7.93f);
                zVarD.h(0.0f, -0.81f, -0.91f, -1.28f, -1.58f, -0.82f);
                zVarD.l(-5.77f, 4.07f);
                zVarD.h(-0.57f, 0.4f, -0.57f, 1.24f, 0.0f, 1.64f);
                zVarD.f();
                C0620e.a(c0620e, zVarD.f883d, s4);
                c0621fB3 = c0620e.b();
                b.f836h = c0621fB3;
            }
            float f7 = 46;
            float f8 = 27;
            long j7 = aVar.f5173b;
            c0127p.V(-2005817355);
            boolean zI5 = c0127p.i(s3);
            Object objL5 = c0127p.L();
            if (zI5) {
                w3 = w4;
            } else {
                w3 = w4;
                if (objL5 == w3) {
                }
                c0127p.q(false);
                W w5 = w3;
                C0.k(c0621fB3, (D2.a) objL5, null, "Previous track", false, false, f7, f8, new C0518u(j7), false, c0127p, 819465216, 52);
                n nVar = n.f3688a;
                p086x.d dVar = p086x.e.f12236a;
                q qVarN = G2.a.n(a.z0(androidx.compose.foundation.layout.a.t(nVar, f4), 12, dVar, 24), dVar);
                j4 = aVar.f5179h;
                long j8 = C0518u.f7295d;
                q qVarD2 = p013d1.S.d(androidx.compose.foundation.a.a(qVarN, new C(m.u(new C0518u(j4), new C0518u(aVar.f5180i)), null, 0L, 9187343241974906880L, 0)), 1, C0518u.c(0.25f, j8), dVar);
                c0127p.V(-2005799945);
                zI = c0127p.i(s3);
                objL = c0127p.L();
                if (!zI || objL == w5) {
                    z4 = false;
                    objL = new C0246h3(s3, 0 == true ? 1 : 0);
                    c0127p.f0(objL);
                } else {
                    z4 = false;
                }
                c0127p.q(z4);
                q qVarF = androidx.compose.foundation.a.f(qVarD2, false, null, null, (D2.a) objL, 7);
                p069s0.H hE = AbstractC0790n.e(V.b.f3665h, z4);
                i6 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                q qVarD3 = V.a.d(c0127p, qVarF);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h, c0127p, hE);
                C0103d.V(c0809h2, c0127p, interfaceC0124n0N2);
                if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i6))) {
                    a.h(i6, c0127p, i6, c0809h3);
                }
                C0103d.V(c0809h4, c0127p, qVarD3);
                z5 = j4Var.f4679F;
                if (z5) {
                    c0621fN0 = p3.d.F();
                } else {
                    c0621fN0 = a.n0();
                }
                if (z5) {
                    str = "Pause";
                } else {
                    str = "Play";
                }
                AbstractC0078n.a(c0621fN0, str, androidx.compose.foundation.layout.a.t(nVar, f4 * 0.5f), j8, c0127p, 3072);
                c0127p.q(true);
                C0621f c0621fK = l.K();
                c0127p.V(-2005784751);
                zI2 = c0127p.i(s3);
                objL2 = c0127p.L();
                if (zI2 || objL2 == w5) {
                    objL2 = new C0246h3(s3, 1);
                    c0127p.f0(objL2);
                }
                c0127p.q(false);
                C0.k(c0621fK, (D2.a) objL2, null, "Next track", false, false, f7, f8, new C0518u(aVar.f5173b), false, c0127p, 819465216, 52);
                str2 = j4Var.f4684K;
                if (E2.l.a(str2, "one")) {
                    c0621fB2 = a.f5550j;
                    if (c0621fB2 == null) {
                        C0620e c0620e2 = new C0620e("Rounded.RepeatOne", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i9 = p031i0.G.f8411a;
                        S s5 = new S(C0518u.f7293b);
                        z zVar = new z(3, false);
                        zVar.m(7.0f, 7.0f);
                        zVar.j(10.0f);
                        zVar.r(1.79f);
                        zVar.h(0.0f, 0.45f, 0.54f, 0.67f, 0.85f, 0.35f);
                        zVar.l(2.79f, -2.79f);
                        zVar.h(0.2f, -0.2f, 0.2f, -0.51f, 0.0f, -0.71f);
                        zVar.l(-2.79f, -2.79f);
                        zVar.h(-0.31f, -0.31f, -0.85f, -0.09f, -0.85f, 0.36f);
                        zVar.k(17.0f, 5.0f);
                        zVar.k(6.0f, 5.0f);
                        zVar.h(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                        zVar.r(4.0f);
                        zVar.h(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                        zVar.o(1.0f, -0.45f, 1.0f, -1.0f);
                        zVar.k(7.0f, 7.0f);
                        zVar.f();
                        zVar.m(17.0f, 17.0f);
                        zVar.k(7.0f, 17.0f);
                        zVar.r(-1.79f);
                        zVar.h(0.0f, -0.45f, -0.54f, -0.67f, -0.85f, -0.35f);
                        zVar.l(-2.79f, 2.79f);
                        zVar.h(-0.2f, 0.2f, -0.2f, 0.51f, 0.0f, 0.71f);
                        zVar.l(2.79f, 2.79f);
                        zVar.h(0.31f, 0.31f, 0.85f, 0.09f, 0.85f, -0.36f);
                        zVar.k(7.0f, 19.0f);
                        zVar.j(11.0f);
                        zVar.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                        zVar.r(-4.0f);
                        zVar.h(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                        zVar.o(-1.0f, 0.45f, -1.0f, 1.0f);
                        zVar.r(3.0f);
                        zVar.f();
                        zVar.m(13.0f, 14.25f);
                        zVar.k(13.0f, 9.81f);
                        zVar.h(0.0f, -0.45f, -0.36f, -0.81f, -0.81f, -0.81f);
                        zVar.h(-0.13f, 0.0f, -0.25f, 0.03f, -0.36f, 0.09f);
                        zVar.l(-1.49f, 0.74f);
                        zVar.h(-0.21f, 0.1f, -0.34f, 0.32f, -0.34f, 0.55f);
                        zVar.h(0.0f, 0.34f, 0.28f, 0.62f, 0.62f, 0.62f);
                        zVar.j(0.88f);
                        zVar.r(3.25f);
                        zVar.h(0.0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f);
                        zVar.o(0.75f, -0.34f, 0.75f, -0.75f);
                        zVar.f();
                        C0620e.a(c0620e2, zVar.f883d, s5);
                        c0621fB2 = c0620e2.b();
                        a.f5550j = c0621fB2;
                    }
                    c0621fB = c0621fB2;
                } else {
                    c0621fB = G2.a.f1413h;
                    if (c0621fB == null) {
                        C0620e c0620e3 = new C0620e("Rounded.Repeat", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i10 = p031i0.G.f8411a;
                        S s6 = new S(C0518u.f7293b);
                        z zVar2 = new z(3, false);
                        zVar2.m(7.0f, 7.0f);
                        zVar2.j(10.0f);
                        zVar2.r(1.79f);
                        zVar2.h(0.0f, 0.45f, 0.54f, 0.67f, 0.85f, 0.35f);
                        zVar2.l(2.79f, -2.79f);
                        zVar2.h(0.2f, -0.2f, 0.2f, -0.51f, 0.0f, -0.71f);
                        zVar2.l(-2.79f, -2.79f);
                        zVar2.h(-0.31f, -0.31f, -0.85f, -0.09f, -0.85f, 0.36f);
                        zVar2.k(17.0f, 5.0f);
                        zVar2.k(6.0f, 5.0f);
                        zVar2.h(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                        zVar2.r(4.0f);
                        zVar2.h(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                        zVar2.o(1.0f, -0.45f, 1.0f, -1.0f);
                        zVar2.k(7.0f, 7.0f);
                        zVar2.f();
                        zVar2.m(17.0f, 17.0f);
                        zVar2.k(7.0f, 17.0f);
                        zVar2.r(-1.79f);
                        zVar2.h(0.0f, -0.45f, -0.54f, -0.67f, -0.85f, -0.35f);
                        zVar2.l(-2.79f, 2.79f);
                        zVar2.h(-0.2f, 0.2f, -0.2f, 0.51f, 0.0f, 0.71f);
                        zVar2.l(2.79f, 2.79f);
                        zVar2.h(0.31f, 0.31f, 0.85f, 0.09f, 0.85f, -0.36f);
                        zVar2.k(7.0f, 19.0f);
                        zVar2.j(11.0f);
                        zVar2.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                        zVar2.r(-4.0f);
                        zVar2.h(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                        zVar2.o(-1.0f, 0.45f, -1.0f, 1.0f);
                        zVar2.r(3.0f);
                        zVar2.f();
                        C0620e.a(c0620e3, zVar2.f883d, s6);
                        c0621fB = c0620e3.b();
                        G2.a.f1413h = c0621fB;
                    }
                }
                float f9 = 20;
                boolean z7 = !E2.l.a(str2, "off");
                if (E2.l.a(str2, "off")) {
                    j5 = aVar.f5174c;
                } else {
                    j5 = j4;
                }
                if (E2.l.a(str2, TtmlNode.COMBINE_ALL)) {
                    str3 = "Repeat all";
                } else if (E2.l.a(str2, "one")) {
                    str3 = "Repeat one";
                } else {
                    str3 = "Repeat off";
                }
                String str5 = str3;
                c0127p.V(-2005774056);
                zI3 = c0127p.i(s3);
                objL3 = c0127p.L();
                if (zI3 || objL3 == w5) {
                    objL3 = new C0246h3(s3, 2);
                    c0127p.f0(objL3);
                }
                c0127p.q(false);
                C0.k(c0621fB, (D2.a) objL3, null, str5, false, false, f5, f9, new C0518u(j5), z7, c0127p, 14155776, 52);
                c0127p.q(true);
            }
            objL5 = new C0219c1(s3, 29);
            c0127p.f0(objL5);
            c0127p.q(false);
            W w6 = w3;
            C0.k(c0621fB3, (D2.a) objL5, null, "Previous track", false, false, f7, f8, new C0518u(j7), false, c0127p, 819465216, 52);
            n nVar2 = n.f3688a;
            p086x.d dVar2 = p086x.e.f12236a;
            q qVarN2 = G2.a.n(a.z0(androidx.compose.foundation.layout.a.t(nVar2, f4), 12, dVar2, 24), dVar2);
            j4 = aVar.f5179h;
            long j9 = C0518u.f7295d;
            q qVarD4 = p013d1.S.d(androidx.compose.foundation.a.a(qVarN2, new C(m.u(new C0518u(j4), new C0518u(aVar.f5180i)), null, 0L, 9187343241974906880L, 0)), 1, C0518u.c(0.25f, j9), dVar2);
            c0127p.V(-2005799945);
            zI = c0127p.i(s3);
            objL = c0127p.L();
            if (zI) {
                z4 = false;
                objL = new C0246h3(s3, 0 == true ? 1 : 0);
                c0127p.f0(objL);
            } else {
                z4 = false;
                objL = new C0246h3(s3, 0 == true ? 1 : 0);
                c0127p.f0(objL);
            }
            c0127p.q(z4);
            q qVarF2 = androidx.compose.foundation.a.f(qVarD4, false, null, null, (D2.a) objL, 7);
            p069s0.H hE2 = AbstractC0790n.e(V.b.f3665h, z4);
            i6 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
            q qVarD5 = V.a.d(c0127p, qVarF2);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h, c0127p, hE2);
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N3);
            if (c0127p.f2058O) {
                a.h(i6, c0127p, i6, c0809h3);
            } else {
                a.h(i6, c0127p, i6, c0809h3);
            }
            C0103d.V(c0809h4, c0127p, qVarD5);
            z5 = j4Var.f4679F;
            if (z5) {
                c0621fN0 = p3.d.F();
            } else {
                c0621fN0 = a.n0();
            }
            if (z5) {
                str = "Pause";
            } else {
                str = "Play";
            }
            AbstractC0078n.a(c0621fN0, str, androidx.compose.foundation.layout.a.t(nVar2, f4 * 0.5f), j9, c0127p, 3072);
            c0127p.q(true);
            C0621f c0621fK2 = l.K();
            c0127p.V(-2005784751);
            zI2 = c0127p.i(s3);
            objL2 = c0127p.L();
            if (zI2) {
                objL2 = new C0246h3(s3, 1);
                c0127p.f0(objL2);
            } else {
                objL2 = new C0246h3(s3, 1);
                c0127p.f0(objL2);
            }
            c0127p.q(false);
            C0.k(c0621fK2, (D2.a) objL2, null, "Next track", false, false, f7, f8, new C0518u(aVar.f5173b), false, c0127p, 819465216, 52);
            str2 = j4Var.f4684K;
            if (E2.l.a(str2, "one")) {
                c0621fB2 = a.f5550j;
                if (c0621fB2 == null) {
                    C0620e c0620e4 = new C0620e("Rounded.RepeatOne", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i11 = p031i0.G.f8411a;
                    S s7 = new S(C0518u.f7293b);
                    z zVar3 = new z(3, false);
                    zVar3.m(7.0f, 7.0f);
                    zVar3.j(10.0f);
                    zVar3.r(1.79f);
                    zVar3.h(0.0f, 0.45f, 0.54f, 0.67f, 0.85f, 0.35f);
                    zVar3.l(2.79f, -2.79f);
                    zVar3.h(0.2f, -0.2f, 0.2f, -0.51f, 0.0f, -0.71f);
                    zVar3.l(-2.79f, -2.79f);
                    zVar3.h(-0.31f, -0.31f, -0.85f, -0.09f, -0.85f, 0.36f);
                    zVar3.k(17.0f, 5.0f);
                    zVar3.k(6.0f, 5.0f);
                    zVar3.h(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                    zVar3.r(4.0f);
                    zVar3.h(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                    zVar3.o(1.0f, -0.45f, 1.0f, -1.0f);
                    zVar3.k(7.0f, 7.0f);
                    zVar3.f();
                    zVar3.m(17.0f, 17.0f);
                    zVar3.k(7.0f, 17.0f);
                    zVar3.r(-1.79f);
                    zVar3.h(0.0f, -0.45f, -0.54f, -0.67f, -0.85f, -0.35f);
                    zVar3.l(-2.79f, 2.79f);
                    zVar3.h(-0.2f, 0.2f, -0.2f, 0.51f, 0.0f, 0.71f);
                    zVar3.l(2.79f, 2.79f);
                    zVar3.h(0.31f, 0.31f, 0.85f, 0.09f, 0.85f, -0.36f);
                    zVar3.k(7.0f, 19.0f);
                    zVar3.j(11.0f);
                    zVar3.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                    zVar3.r(-4.0f);
                    zVar3.h(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                    zVar3.o(-1.0f, 0.45f, -1.0f, 1.0f);
                    zVar3.r(3.0f);
                    zVar3.f();
                    zVar3.m(13.0f, 14.25f);
                    zVar3.k(13.0f, 9.81f);
                    zVar3.h(0.0f, -0.45f, -0.36f, -0.81f, -0.81f, -0.81f);
                    zVar3.h(-0.13f, 0.0f, -0.25f, 0.03f, -0.36f, 0.09f);
                    zVar3.l(-1.49f, 0.74f);
                    zVar3.h(-0.21f, 0.1f, -0.34f, 0.32f, -0.34f, 0.55f);
                    zVar3.h(0.0f, 0.34f, 0.28f, 0.62f, 0.62f, 0.62f);
                    zVar3.j(0.88f);
                    zVar3.r(3.25f);
                    zVar3.h(0.0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f);
                    zVar3.o(0.75f, -0.34f, 0.75f, -0.75f);
                    zVar3.f();
                    C0620e.a(c0620e4, zVar3.f883d, s7);
                    c0621fB2 = c0620e4.b();
                    a.f5550j = c0621fB2;
                }
                c0621fB = c0621fB2;
            } else {
                c0621fB = G2.a.f1413h;
                if (c0621fB == null) {
                    C0620e c0620e5 = new C0620e("Rounded.Repeat", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i12 = p031i0.G.f8411a;
                    S s8 = new S(C0518u.f7293b);
                    z zVar4 = new z(3, false);
                    zVar4.m(7.0f, 7.0f);
                    zVar4.j(10.0f);
                    zVar4.r(1.79f);
                    zVar4.h(0.0f, 0.45f, 0.54f, 0.67f, 0.85f, 0.35f);
                    zVar4.l(2.79f, -2.79f);
                    zVar4.h(0.2f, -0.2f, 0.2f, -0.51f, 0.0f, -0.71f);
                    zVar4.l(-2.79f, -2.79f);
                    zVar4.h(-0.31f, -0.31f, -0.85f, -0.09f, -0.85f, 0.36f);
                    zVar4.k(17.0f, 5.0f);
                    zVar4.k(6.0f, 5.0f);
                    zVar4.h(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                    zVar4.r(4.0f);
                    zVar4.h(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                    zVar4.o(1.0f, -0.45f, 1.0f, -1.0f);
                    zVar4.k(7.0f, 7.0f);
                    zVar4.f();
                    zVar4.m(17.0f, 17.0f);
                    zVar4.k(7.0f, 17.0f);
                    zVar4.r(-1.79f);
                    zVar4.h(0.0f, -0.45f, -0.54f, -0.67f, -0.85f, -0.35f);
                    zVar4.l(-2.79f, 2.79f);
                    zVar4.h(-0.2f, 0.2f, -0.2f, 0.51f, 0.0f, 0.71f);
                    zVar4.l(2.79f, 2.79f);
                    zVar4.h(0.31f, 0.31f, 0.85f, 0.09f, 0.85f, -0.36f);
                    zVar4.k(7.0f, 19.0f);
                    zVar4.j(11.0f);
                    zVar4.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                    zVar4.r(-4.0f);
                    zVar4.h(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                    zVar4.o(-1.0f, 0.45f, -1.0f, 1.0f);
                    zVar4.r(3.0f);
                    zVar4.f();
                    C0620e.a(c0620e5, zVar4.f883d, s8);
                    c0621fB = c0620e5.b();
                    G2.a.f1413h = c0621fB;
                }
            }
            float f10 = 20;
            boolean z8 = !E2.l.a(str2, "off");
            if (E2.l.a(str2, "off")) {
                j5 = j4;
            } else {
                j5 = aVar.f5174c;
            }
            if (E2.l.a(str2, TtmlNode.COMBINE_ALL)) {
                str3 = "Repeat all";
            } else if (E2.l.a(str2, "one")) {
                str3 = "Repeat one";
            } else {
                str3 = "Repeat off";
            }
            String str6 = str3;
            c0127p.V(-2005774056);
            zI3 = c0127p.i(s3);
            objL3 = c0127p.L();
            if (zI3) {
                objL3 = new C0246h3(s3, 2);
                c0127p.f0(objL3);
            } else {
                objL3 = new C0246h3(s3, 2);
                c0127p.f0(objL3);
            }
            c0127p.q(false);
            C0.k(c0621fB, (D2.a) objL3, null, str6, false, false, f5, f10, new C0518u(j5), z8, c0127p, 14155776, 52);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new D2.e() { // from class: V1.i3
                @Override // D2.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = C0103d.Z(i4 | 1);
                    V.q qVar2 = qVar;
                    boolean z9 = z3;
                    p046m0.d.s(j4Var, s3, qVar2, z9, (C0127p) obj, iZ);
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    public static final void t(final j4 j4Var, final S2 s3, final Palette palette, final q qVar, final int i4, C0127p c0127p, final int i5) {
        int i6;
        E2.l.e("state", j4Var);
        E2.l.e("vm", s3);
        E2.l.e("palette", palette);
        c0127p.X(-963732981);
        if ((i5 & 6) == 0) {
            i6 = (c0127p.i(j4Var) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0127p.i(s3) ? 32 : 16;
        }
        if ((i5 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i6 |= c0127p.g(palette) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= c0127p.g(qVar) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i6 |= c0127p.e(i4) ? 16384 : 8192;
        }
        if ((i6 & 9363) == 9362 && c0127p.C()) {
            c0127p.Q();
        } else {
            l(j4Var.f4679F, ((Boolean) C0103d.x(s3.f4234t, c0127p).getValue()).booleanValue(), (float[]) C0103d.x(s3.f4233s, c0127p).getValue(), palette, qVar, i4, c0127p, (i6 << 3) & 523264);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new D2.e() { // from class: V1.b3
                @Override // D2.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = C0103d.Z(i5 | 1);
                    V.q qVar2 = qVar;
                    int i7 = i4;
                    p046m0.d.t(j4Var, s3, palette, qVar2, i7, (C0127p) obj, iZ);
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0077  */
    /* JADX WARN: Code duplicated, block: B:34:0x0086  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object u(androidx.lifecycle.N n4, w2.c cVar) throws Throwable {
        S1.b bVar;
        androidx.lifecycle.N n5;
        E2.w wVar;
        Throwable th;
        InterfaceC0424s interfaceC0424s;
        InterfaceC0424s interfaceC0424s2;
        if (cVar instanceof S1.b) {
            bVar = (S1.b) cVar;
            int i4 = bVar.f3157g;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                bVar.f3157g = i4 - Integer.MIN_VALUE;
            } else {
                bVar = new S1.b(cVar);
            }
        } else {
            bVar = new S1.b(cVar);
        }
        Object obj = bVar.f3156f;
        p083v2.a aVar = p083v2.a.f12117d;
        int i5 = bVar.f3157g;
        p064q2.y yVar = p064q2.y.f10150a;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wVar = bVar.f3155e;
            n5 = bVar.f3154d;
            try {
                p064q2.a.e(obj);
                interfaceC0424s2 = (InterfaceC0424s) wVar.f881d;
                if (interfaceC0424s2 != null) {
                    n5.i(interfaceC0424s2);
                }
                return yVar;
            } catch (Throwable th2) {
                th = th2;
                interfaceC0424s = (InterfaceC0424s) wVar.f881d;
                if (interfaceC0424s != null) {
                    n5.i(interfaceC0424s);
                }
                throw th;
            }
        }
        p064q2.a.e(obj);
        if (n4.f().compareTo(EnumC0421o.f6250g) >= 0) {
            return yVar;
        }
        E2.w wVar2 = new E2.w();
        try {
            bVar.f3154d = n4;
            bVar.f3155e = wVar2;
            bVar.f3157g = 1;
            C0164h c0164h = new C0164h(1, p013d1.S.m(bVar));
            c0164h.r();
            S1.c cVar2 = new S1.c(c0164h);
            wVar2.f881d = cVar2;
            n4.a(cVar2);
            if (c0164h.q() == aVar) {
                return aVar;
            }
            n5 = n4;
            wVar = wVar2;
            interfaceC0424s2 = (InterfaceC0424s) wVar.f881d;
            if (interfaceC0424s2 != null) {
                n5.i(interfaceC0424s2);
            }
            return yVar;
        } catch (Throwable th3) {
            n5 = n4;
            wVar = wVar2;
            th = th3;
            interfaceC0424s = (InterfaceC0424s) wVar.f881d;
            if (interfaceC0424s != null) {
                n5.i(interfaceC0424s);
            }
            throw th;
        }
    }

    public static final b3.f v(String str, p3.d dVar, SerialDescriptor[] serialDescriptorArr, D2.c cVar) {
        E2.l.e("serialName", str);
        E2.l.e("builder", cVar);
        if (N2.o.G0(str)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        if (dVar.equals(b3.h.f7111j)) {
            throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
        }
        b3.a aVar = new b3.a(str);
        cVar.invoke(aVar);
        return new b3.f(str, dVar, aVar.f7083b.size(), k.K(serialDescriptorArr), aVar);
    }

    public static final long w(int i4, long j4) {
        int i5 = D0.I.f626c;
        int i6 = (int) (j4 >> 32);
        int iC = b.C(i6, 0, i4);
        int i7 = (int) (4294967295L & j4);
        int iC2 = b.C(i7, 0, i4);
        return (iC == i6 && iC2 == i7) ? j4 : p(iC, iC2);
    }

    public static final double x(double d4, O2.c cVar, O2.c cVar2) {
        E2.l.e("targetUnit", cVar2);
        TimeUnit timeUnit = cVar2.f2748d;
        TimeUnit timeUnit2 = cVar.f2748d;
        long jConvert = timeUnit.convert(1L, timeUnit2);
        return jConvert > 0 ? d4 * jConvert : d4 / timeUnit2.convert(1L, timeUnit);
    }

    public static final void y(p015e0.d dVar, I i4, N n4, N n5, M m4, float f4, float f5) {
        p015e0.d.N(dVar, i4.f3912f, 0L, p3.d.m(f4, f5), 122);
        C0518u c0518u = new C0518u(i4.f3908b);
        C0518u c0518u2 = new C0518u(i4.f3911e);
        C0518u c0518u3 = new C0518u(i4.f3909c);
        C0518u c0518u4 = new C0518u(i4.f3910d);
        long j4 = i4.f3907a;
        List listU = m.u(c0518u, c0518u2, c0518u3, c0518u4, new C0518u(j4));
        for (int i5 = 0; i5 < 7; i5++) {
            float f6 = i5 / 6.0f;
            p015e0.d.Q(dVar, C0518u.c(0.85f, ((C0518u) listU.get(i5 % listU.size())).f7301a), a.P(((Number) n4.invoke(Float.valueOf((0.2f * f6) + 0.14f))).floatValue(), ((Number) n5.invoke(Float.valueOf((0.17f * f6) + 0.12f))).floatValue()), p3.d.m(((Number) m4.invoke(Float.valueOf(0.62f - (0.3f * f6)))).floatValue(), ((Number) m4.invoke(Float.valueOf(0.62f - (f6 * 0.34f)))).floatValue()), l.f(((Number) m4.invoke(Float.valueOf(0.12f))).floatValue(), ((Number) m4.invoke(Float.valueOf(0.12f))).floatValue()), new g(0, 0, ((Number) m4.invoke(Float.valueOf(0.028f))).floatValue(), 0.0f, 30), 224);
        }
        dVar.h0(i4.f3912f, ((Number) m4.invoke(Float.valueOf(0.105f))).floatValue(), (120 & 4) != 0 ? dVar.W() : a.P(((Number) n4.invoke(Float.valueOf(0.52f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.455f))).floatValue()), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? f.f7684b : null, null, 3);
        dVar.h0(i4.f3910d, ((Number) m4.invoke(Float.valueOf(0.062f))).floatValue(), (120 & 4) != 0 ? dVar.W() : a.P(((Number) n4.invoke(Float.valueOf(0.52f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.455f))).floatValue()), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? f.f7684b : null, null, 3);
        dVar.h0(i4.f3907a, ((Number) m4.invoke(Float.valueOf(0.022f))).floatValue(), (120 & 4) != 0 ? dVar.W() : a.P(((Number) n4.invoke(Float.valueOf(0.52f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.455f))).floatValue()), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? f.f7684b : null, null, 3);
        for (int i6 = 0; i6 < 5; i6++) {
            float f7 = i6;
            float f8 = (0.025f * f7) + 0.82f;
            dVar.r(C0518u.c(0.45f, j4), a.P(((Number) n4.invoke(Float.valueOf(0.14f))).floatValue(), ((Number) n5.invoke(Float.valueOf(f8))).floatValue()), a.P(((Number) n4.invoke(Float.valueOf(0.86f - (f7 * 0.11f)))).floatValue(), ((Number) n5.invoke(Float.valueOf(f8))).floatValue()), ((Number) m4.invoke(Float.valueOf(0.006f))).floatValue(), (496 & 16) != 0 ? 0 : 1, 1.0f, null, 3);
        }
    }

    public static final void z(p015e0.d dVar, I i4, N n4, N n5, M m4, float f4, float f5) {
        p015e0.d.N(dVar, i4.f3909c, 0L, p3.d.m(f4, f5), 122);
        A(dVar, a.P(0.0f, 0.0f), a.P(f4, 0.0f), a.P(((Number) n4.invoke(Float.valueOf(0.38f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.62f))).floatValue()), i4.f3912f);
        A(dVar, a.P(f4, 0.0f), a.P(f4, f5), a.P(((Number) n4.invoke(Float.valueOf(0.38f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.62f))).floatValue()), i4.f3910d);
        A(dVar, a.P(f4, f5), a.P(0.0f, f5), a.P(((Number) n4.invoke(Float.valueOf(0.38f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.62f))).floatValue()), i4.f3908b);
        A(dVar, a.P(0.0f, f5), a.P(0.0f, 0.0f), a.P(((Number) n4.invoke(Float.valueOf(0.38f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.62f))).floatValue()), i4.f3911e);
        A(dVar, a.P(((Number) n4.invoke(Float.valueOf(0.38f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.62f))).floatValue()), a.P(((Number) n4.invoke(Float.valueOf(0.62f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.38f))).floatValue()), a.P(f4, 0.0f), C0518u.c(0.45f, i4.f3912f));
        C0507i c0507iH = AbstractC0514p.h();
        c0507iH.g(0.0f, 0.0f);
        c0507iH.f(((Number) n4.invoke(Float.valueOf(0.38f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.62f))).floatValue());
        c0507iH.f(f4, 0.0f);
        c0507iH.g(((Number) n4.invoke(Float.valueOf(0.38f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.62f))).floatValue());
        c0507iH.f(0.0f, f5);
        c0507iH.g(((Number) n4.invoke(Float.valueOf(0.38f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.62f))).floatValue());
        c0507iH.f(f4, f5);
        p015e0.d.n(dVar, c0507iH, C0518u.c(0.35f, i4.f3907a), new g(0, 0, ((Number) m4.invoke(Float.valueOf(0.004f))).floatValue(), 0.0f, 30), 52);
        dVar.h0(i4.f3912f, ((Number) m4.invoke(Float.valueOf(0.055f))).floatValue(), (120 & 4) != 0 ? dVar.W() : a.P(((Number) n4.invoke(Float.valueOf(0.38f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.62f))).floatValue()), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? f.f7684b : null, null, 3);
        dVar.h0(i4.f3907a, ((Number) m4.invoke(Float.valueOf(0.02f))).floatValue(), (120 & 4) != 0 ? dVar.W() : a.P(((Number) n4.invoke(Float.valueOf(0.38f))).floatValue(), ((Number) n5.invoke(Float.valueOf(0.62f))).floatValue()), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? f.f7684b : null, null, 3);
    }
}
