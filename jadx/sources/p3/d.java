package p3;

import A.C0004a;
import C.C0017a;
import C.C0020d;
import C.C0021e;
import C.C0022f;
import C.C0023g;
import C.C0026j;
import C.C0029m;
import C.E;
import C.InterfaceC0030n;
import C.X;
import D0.I;
import D0.J;
import E2.z;
import G.AbstractC0078n;
import G.M;
import G1.t;
import I0.InterfaceC0094k;
import I0.y;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.C0133s0;
import J.C0146z;
import J.InterfaceC0124n0;
import J.W;
import K.D;
import S0.x;
import V.q;
import V1.C0;
import V1.C0208a0;
import V1.O;
import V1.P;
import V1.S2;
import V1.T;
import V1.U;
import V1.V;
import V1.Y;
import V1.j4;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.media3.common.C;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import com.ar.music.app.data.Album;
import com.ar.music.app.data.Artist;
import com.ar.music.app.data.ModelsKt;
import com.ar.music.app.data.Palette;
import com.ar.music.app.data.ProfileKt;
import com.ar.music.app.data.ProfileTheme;
import com.ar.music.app.data.Track;
import com.ar.music.app.data.UserPlaylist;
import com.ar.music.app.data.UserProfile;
import d3.K;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlinx.serialization.KSerializer;
import p009c0.AbstractC0514p;
import p009c0.C0501c;
import p009c0.C0505g;
import p009c0.C0518u;
import p009c0.S;
import p031i0.C0620e;
import p031i0.C0621f;
import p031i0.G;
import p054o0.w;
import p069s0.H;
import p069s0.r;
import p072t.AbstractC0778b;
import p072t.AbstractC0785i;
import p072t.AbstractC0790n;
import p072t.AbstractC0796u;
import p072t.C0798w;
import p072t.Z;
import p077u0.AbstractC0807f;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.C0820t;
import p077u0.InterfaceC0812k;
import p081v0.AbstractC0871f0;
import p081v0.N0;
import p090y.C0914b0;
import p090y.m0;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static C0621f f10013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static C0621f f10014c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static C0621f f10015d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static C0621f f10016e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static C0621f f10017f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static C0621f f10018g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static C0621f f10019h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static C0621f f10020i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10021a = 28;

    public static final C0621f A() {
        C0621f c0621f = f10013b;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.Delete", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = G.f8411a;
        S s3 = new S(C0518u.f7293b);
        z zVarD = B.j.d(6.0f, 19.0f);
        zVarD.h(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        zVarD.j(8.0f);
        zVarD.h(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        zVarD.q(9.0f);
        zVarD.h(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        zVarD.i(8.0f);
        zVarD.h(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        zVarD.r(10.0f);
        zVarD.f();
        zVarD.m(18.0f, 4.0f);
        zVarD.j(-2.5f);
        zVarD.l(-0.71f, -0.71f);
        zVarD.h(-0.18f, -0.18f, -0.44f, -0.29f, -0.7f, -0.29f);
        zVarD.i(9.91f);
        zVarD.h(-0.26f, 0.0f, -0.52f, 0.11f, -0.7f, 0.29f);
        zVarD.k(8.5f, 4.0f);
        zVarD.i(6.0f);
        zVarD.h(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        zVarD.o(0.45f, 1.0f, 1.0f, 1.0f);
        zVarD.j(12.0f);
        zVarD.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        zVarD.o(-0.45f, -1.0f, -1.0f, -1.0f);
        zVarD.f();
        C0620e.a(c0620e, zVarD.f883d, s3);
        C0621f c0621fB = c0620e.b();
        f10013b = c0621fB;
        return c0621fB;
    }

    public static final C0621f B() {
        C0621f c0621f = f10014c;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.FavoriteBorder", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = G.f8411a;
        S s3 = new S(C0518u.f7293b);
        z zVarD = B.j.d(19.66f, 3.99f);
        zVarD.h(-2.64f, -1.8f, -5.9f, -0.96f, -7.66f, 1.1f);
        zVarD.h(-1.76f, -2.06f, -5.02f, -2.91f, -7.66f, -1.1f);
        zVarD.h(-1.4f, 0.96f, -2.28f, 2.58f, -2.34f, 4.29f);
        zVarD.h(-0.14f, 3.88f, 3.3f, 6.99f, 8.55f, 11.76f);
        zVarD.l(0.1f, 0.09f);
        zVarD.h(0.76f, 0.69f, 1.93f, 0.69f, 2.69f, -0.01f);
        zVarD.l(0.11f, -0.1f);
        zVarD.h(5.25f, -4.76f, 8.68f, -7.87f, 8.55f, -11.75f);
        zVarD.h(-0.06f, -1.7f, -0.94f, -3.32f, -2.34f, -4.28f);
        zVarD.f();
        zVarD.m(12.1f, 18.55f);
        zVarD.l(-0.1f, 0.1f);
        zVarD.l(-0.1f, -0.1f);
        zVarD.g(7.14f, 14.24f, 4.0f, 11.39f, 4.0f, 8.5f);
        zVarD.g(4.0f, 6.5f, 5.5f, 5.0f, 7.5f, 5.0f);
        zVarD.h(1.54f, 0.0f, 3.04f, 0.99f, 3.57f, 2.36f);
        zVarD.j(1.87f);
        zVarD.g(13.46f, 5.99f, 14.96f, 5.0f, 16.5f, 5.0f);
        zVarD.h(2.0f, 0.0f, 3.5f, 1.5f, 3.5f, 3.5f);
        zVarD.h(0.0f, 2.89f, -3.14f, 5.74f, -7.9f, 10.05f);
        zVarD.f();
        C0620e.a(c0620e, zVarD.f883d, s3);
        C0621f c0621fB = c0620e.b();
        f10014c = c0621fB;
        return c0621fB;
    }

    public static final C0621f C() {
        C0621f c0621f = f10015d;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.Info", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = G.f8411a;
        S s3 = new S(C0518u.f7293b);
        z zVarD = B.j.d(12.0f, 2.0f);
        zVarD.g(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        zVarD.o(4.48f, 10.0f, 10.0f, 10.0f);
        zVarD.o(10.0f, -4.48f, 10.0f, -10.0f);
        zVarD.n(17.52f, 2.0f, 12.0f, 2.0f);
        zVarD.f();
        zVarD.m(12.0f, 17.0f);
        zVarD.h(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        zVarD.r(-4.0f);
        zVarD.h(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        zVarD.o(1.0f, 0.45f, 1.0f, 1.0f);
        zVarD.r(4.0f);
        zVarD.h(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        zVarD.f();
        zVarD.m(13.0f, 9.0f);
        zVarD.j(-2.0f);
        zVarD.k(11.0f, 7.0f);
        zVarD.j(2.0f);
        zVarD.r(2.0f);
        zVarD.f();
        C0620e.a(c0620e, zVarD.f883d, s3);
        C0621f c0621fB = c0620e.b();
        f10015d = c0621fB;
        return c0621fB;
    }

    public static final C0621f D() {
        C0621f c0621f = f10016e;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.Mic", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = G.f8411a;
        S s3 = new S(C0518u.f7293b);
        z zVarD = B.j.d(12.0f, 14.0f);
        zVarD.h(1.66f, 0.0f, 3.0f, -1.34f, 3.0f, -3.0f);
        zVarD.k(15.0f, 5.0f);
        zVarD.h(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
        zVarD.n(9.0f, 3.34f, 9.0f, 5.0f);
        zVarD.r(6.0f);
        zVarD.h(0.0f, 1.66f, 1.34f, 3.0f, 3.0f, 3.0f);
        zVarD.f();
        zVarD.m(17.91f, 11.0f);
        zVarD.h(-0.49f, 0.0f, -0.9f, 0.36f, -0.98f, 0.85f);
        zVarD.g(16.52f, 14.2f, 14.47f, 16.0f, 12.0f, 16.0f);
        zVarD.o(-4.52f, -1.8f, -4.93f, -4.15f);
        zVarD.h(-0.08f, -0.49f, -0.49f, -0.85f, -0.98f, -0.85f);
        zVarD.h(-0.61f, 0.0f, -1.09f, 0.54f, -1.0f, 1.14f);
        zVarD.h(0.49f, 3.0f, 2.89f, 5.35f, 5.91f, 5.78f);
        zVarD.k(11.0f, 20.0f);
        zVarD.h(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        zVarD.o(1.0f, -0.45f, 1.0f, -1.0f);
        zVarD.r(-2.08f);
        zVarD.h(3.02f, -0.43f, 5.42f, -2.78f, 5.91f, -5.78f);
        zVarD.h(0.1f, -0.6f, -0.39f, -1.14f, -1.0f, -1.14f);
        zVarD.f();
        C0620e.a(c0620e, zVarD.f883d, s3);
        C0621f c0621fB = c0620e.b();
        f10016e = c0621fB;
        return c0621fB;
    }

    public static final KSerializer E(KSerializer kSerializer) {
        E2.l.e("<this>", kSerializer);
        return kSerializer.getDescriptor().i() ? kSerializer : new K(kSerializer);
    }

    public static final C0621f F() {
        C0621f c0621f = f10017f;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.Pause", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = G.f8411a;
        S s3 = new S(C0518u.f7293b);
        z zVarD = B.j.d(8.0f, 19.0f);
        zVarD.h(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        zVarD.k(10.0f, 7.0f);
        zVarD.h(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        zVarD.o(-2.0f, 0.9f, -2.0f, 2.0f);
        zVarD.r(10.0f);
        zVarD.h(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        zVarD.f();
        zVarD.m(14.0f, 7.0f);
        zVarD.r(10.0f);
        zVarD.h(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        zVarD.o(2.0f, -0.9f, 2.0f, -2.0f);
        zVarD.k(18.0f, 7.0f);
        zVarD.h(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        zVarD.o(-2.0f, 0.9f, -2.0f, 2.0f);
        zVarD.f();
        C0620e.a(c0620e, zVarD.f883d, s3);
        C0621f c0621fB = c0620e.b();
        f10017f = c0621fB;
        return c0621fB;
    }

    public static final C0621f G() {
        C0621f c0621f = f10018g;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.Radio", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = G.f8411a;
        S s3 = new S(C0518u.f7293b);
        z zVarD = B.j.d(3.24f, 6.15f);
        zVarD.g(2.51f, 6.43f, 2.0f, 7.17f, 2.0f, 8.0f);
        zVarD.r(12.0f);
        zVarD.h(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        zVarD.j(16.0f);
        zVarD.h(1.11f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        zVarD.k(22.0f, 8.0f);
        zVarD.h(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        zVarD.k(8.3f, 6.0f);
        zVarD.l(7.43f, -3.0f);
        zVarD.h(0.46f, -0.19f, 0.68f, -0.71f, 0.49f, -1.17f);
        zVarD.h(-0.19f, -0.46f, -0.71f, -0.68f, -1.17f, -0.49f);
        zVarD.k(3.24f, 6.15f);
        zVarD.f();
        zVarD.m(7.0f, 20.0f);
        zVarD.h(-1.66f, 0.0f, -3.0f, -1.34f, -3.0f, -3.0f);
        zVarD.o(1.34f, -3.0f, 3.0f, -3.0f);
        zVarD.o(3.0f, 1.34f, 3.0f, 3.0f);
        zVarD.o(-1.34f, 3.0f, -3.0f, 3.0f);
        zVarD.f();
        zVarD.m(20.0f, 12.0f);
        zVarD.j(-2.0f);
        zVarD.r(-1.0f);
        zVarD.h(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        zVarD.o(-1.0f, 0.45f, -1.0f, 1.0f);
        zVarD.r(1.0f);
        zVarD.k(4.0f, 12.0f);
        zVarD.k(4.0f, 9.0f);
        zVarD.h(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        zVarD.j(14.0f);
        zVarD.h(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        zVarD.r(3.0f);
        zVarD.f();
        C0620e.a(c0620e, zVarD.f883d, s3);
        C0621f c0621fB = c0620e.b();
        f10018g = c0621fB;
        return c0621fB;
    }

    public static final C0621f H() {
        C0621f c0621f = f10019h;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.Shuffle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = G.f8411a;
        S s3 = new S(C0518u.f7293b);
        z zVar = new z(3, false);
        zVar.m(10.59f, 9.17f);
        zVar.k(6.12f, 4.7f);
        zVar.h(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        zVar.h(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        zVar.l(4.46f, 4.46f);
        zVar.l(1.42f, -1.4f);
        zVar.f();
        zVar.m(15.35f, 4.85f);
        zVar.l(1.19f, 1.19f);
        zVar.k(4.7f, 17.88f);
        zVar.h(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        zVar.h(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        zVar.k(17.96f, 7.46f);
        zVar.l(1.19f, 1.19f);
        zVar.h(0.31f, 0.31f, 0.85f, 0.09f, 0.85f, -0.36f);
        zVar.k(20.0f, 4.5f);
        zVar.h(0.0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f);
        zVar.j(-3.79f);
        zVar.h(-0.45f, 0.0f, -0.67f, 0.54f, -0.36f, 0.85f);
        zVar.f();
        zVar.m(14.83f, 13.41f);
        zVar.l(-1.41f, 1.41f);
        zVar.l(3.13f, 3.13f);
        zVar.l(-1.2f, 1.2f);
        zVar.h(-0.31f, 0.31f, -0.09f, 0.85f, 0.36f, 0.85f);
        zVar.j(3.79f);
        zVar.h(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
        zVar.r(-3.79f);
        zVar.h(0.0f, -0.45f, -0.54f, -0.67f, -0.85f, -0.35f);
        zVar.l(-1.19f, 1.19f);
        zVar.l(-3.13f, -3.14f);
        zVar.f();
        C0620e.a(c0620e, zVar.f883d, s3);
        C0621f c0621fB = c0620e.b();
        f10019h = c0621fB;
        return c0621fB;
    }

    public static final boolean I(X x3, boolean z3) {
        r rVarC;
        C0914b0 c0914b0 = x3.f424d;
        if (c0914b0 == null || (rVarC = c0914b0.c()) == null) {
            return false;
        }
        p005b0.d dVarC0 = android.support.v4.media.session.b.c0(rVarC);
        long jI = x3.i(z3);
        float fD = p005b0.c.d(jI);
        if (dVarC0.f7062a > fD || fD > dVarC0.f7064c) {
            return false;
        }
        float fE = p005b0.c.e(jI);
        return dVarC0.f7063b <= fE && fE <= dVarC0.f7065d;
    }

    public static boolean J() {
        return e.f10022d;
    }

    public static boolean K(char c4) {
        return Character.isWhitespace(c4) || Character.isSpaceChar(c4);
    }

    public static final float L(float f4, float f5, float f6) {
        return (f6 * f5) + ((1 - f6) * f4);
    }

    public static Y1.j M(Y1.j jVar) {
        if ((jVar instanceof Y1.m) || (jVar instanceof Y1.k)) {
            return jVar;
        }
        return jVar instanceof Serializable ? new Y1.k(jVar) : new Y1.m(jVar);
    }

    public static final d.i N(p013d1.S s3, D2.c cVar, C0127p c0127p, int i4) {
        c0127p.W(-1408504823);
        C0103d.R(s3, c0127p);
        Object objR = C0103d.R(cVar, c0127p);
        Object obj = (String) l.Z(new Object[0], null, d.b.f7389f, c0127p, 3072, 6);
        C0146z c0146z = d.g.f7405a;
        c0127p.W(1418020823);
        p018f.f fVar = (p018f.f) c0127p.l(d.g.f7405a);
        if (fVar == null) {
            Object baseContext = (Context) c0127p.l(AndroidCompositionLocals_androidKt.f5871b);
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    baseContext = null;
                    break;
                }
                if (baseContext instanceof p018f.f) {
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            fVar = (p018f.f) baseContext;
        }
        c0127p.q(false);
        if (fVar == null) {
            throw new IllegalStateException("No ActivityResultRegistryOwner was provided via LocalActivityResultRegistryOwner");
        }
        p008c.l lVar = (p008c.l) fVar;
        c0127p.W(-1672765924);
        Object objL = c0127p.L();
        Object obj2 = C0119l.f2024a;
        if (objL == obj2) {
            objL = new d.a();
            c0127p.f0(objL);
        }
        d.a aVar = (d.a) objL;
        c0127p.q(false);
        c0127p.W(-1672765850);
        Object objL2 = c0127p.L();
        if (objL2 == obj2) {
            objL2 = new d.i(aVar);
            c0127p.f0(objL2);
        }
        d.i iVar = (d.i) objL2;
        c0127p.q(false);
        c0127p.W(-1672765582);
        boolean zG = c0127p.g(aVar);
        Object obj3 = lVar.f7153k;
        boolean zG2 = c0127p.g(obj3) | zG | c0127p.g(obj) | c0127p.g(s3) | c0127p.g(objR);
        Object objL3 = c0127p.L();
        if (zG2 || objL3 == obj2) {
            Object c0004a = new C0004a(aVar, obj3, obj, s3, objR, 2);
            c0127p.f0(c0004a);
            objL3 = c0004a;
        }
        c0127p.q(false);
        C0103d.e(obj3, obj, s3, (D2.c) objL3, c0127p);
        c0127p.q(false);
        return iVar;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v0 D0.J, still in use, count: 2, list:
          (r2v0 D0.J) from 0x00d6: MOVE (r24v0 D0.J) = (r2v0 D0.J)
          (r2v0 D0.J) from 0x0085: MOVE (r24v2 D0.J) = (r2v0 D0.J)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:59)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    public static final D0.J O(D0.J r26, P0.k r27) {
        /*
            r0 = r26
            D0.J r2 = new D0.J
            D0.B r3 = r0.f629a
            O0.l r4 = D0.D.f602d
            O0.l r4 = r3.f583a
            D0.C r5 = D0.C.f598e
            O0.j r6 = O0.j.f2701a
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L16
        L14:
            r6 = r4
            goto L1d
        L16:
            java.lang.Object r4 = r5.a()
            O0.l r4 = (O0.l) r4
            goto L14
        L1d:
            long r4 = r3.f584b
            boolean r7 = p3.l.U(r4)
            if (r7 == 0) goto L27
            long r4 = D0.D.f599a
        L27:
            r7 = r4
            I0.y r4 = r3.f585c
            if (r4 != 0) goto L2e
            I0.y r4 = I0.y.f1772h
        L2e:
            r9 = r4
            I0.s r4 = r3.f586d
            if (r4 == 0) goto L36
            int r4 = r4.f1763a
            goto L37
        L36:
            r4 = 0
        L37:
            I0.s r10 = new I0.s
            r10.<init>(r4)
            I0.t r4 = r3.f587e
            if (r4 == 0) goto L43
            int r4 = r4.f1764a
            goto L44
        L43:
            r4 = 1
        L44:
            I0.t r11 = new I0.t
            r11.<init>(r4)
            I0.l r4 = r3.f588f
            if (r4 != 0) goto L4f
            I0.i r4 = I0.AbstractC0095l.f1747d
        L4f:
            r12 = r4
            java.lang.String r4 = r3.f589g
            if (r4 != 0) goto L56
            java.lang.String r4 = ""
        L56:
            r13 = r4
            long r14 = r3.f590h
            boolean r4 = p3.l.U(r14)
            if (r4 == 0) goto L61
            long r14 = D0.D.f600b
        L61:
            O0.a r4 = r3.f591i
            if (r4 == 0) goto L68
            float r4 = r4.f2682a
            goto L69
        L68:
            r4 = 0
        L69:
            O0.a r1 = new O0.a
            r1.<init>(r4)
            O0.m r4 = r3.f592j
            if (r4 != 0) goto L74
            O0.m r4 = O0.m.f2704c
        L74:
            r17 = r4
            K0.b r4 = r3.f593k
            if (r4 != 0) goto Ld4
            K0.b r4 = K0.b.f2383f
            I0.h r4 = K0.c.f2386a
            r4.getClass()
            android.os.LocaleList r5 = android.os.LocaleList.getDefault()
            r24 = r2
            java.lang.Object r2 = r4.f1746g
            I0.E r2 = (I0.E) r2
            monitor-enter(r2)
            java.lang.Object r0 = r4.f1745f     // Catch: java.lang.Throwable -> Lc5
            K0.b r0 = (K0.b) r0     // Catch: java.lang.Throwable -> Lc5
            if (r0 == 0) goto La2
            r18 = r0
            java.lang.Object r0 = r4.f1744e     // Catch: java.lang.Throwable -> Lc5
            android.os.LocaleList r0 = (android.os.LocaleList) r0     // Catch: java.lang.Throwable -> Lc5
            if (r5 != r0) goto La2
            monitor-exit(r2)
            r19 = r14
            r0 = r18
            r18 = r1
            goto Ldb
        La2:
            int r0 = r5.size()     // Catch: java.lang.Throwable -> Lc5
            r18 = r1
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lc5
            r1.<init>(r0)     // Catch: java.lang.Throwable -> Lc5
            r19 = r14
            r14 = 0
        Lb0:
            if (r14 >= r0) goto Lc7
            K0.a r15 = new K0.a     // Catch: java.lang.Throwable -> Lc5
            r16 = r0
            java.util.Locale r0 = r5.get(r14)     // Catch: java.lang.Throwable -> Lc5
            r15.<init>(r0)     // Catch: java.lang.Throwable -> Lc5
            r1.add(r15)     // Catch: java.lang.Throwable -> Lc5
            r0 = 1
            int r14 = r14 + r0
            r0 = r16
            goto Lb0
        Lc5:
            r0 = move-exception
            goto Ld2
        Lc7:
            K0.b r0 = new K0.b     // Catch: java.lang.Throwable -> Lc5
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Lc5
            r4.f1744e = r5     // Catch: java.lang.Throwable -> Lc5
            r4.f1745f = r0     // Catch: java.lang.Throwable -> Lc5
            monitor-exit(r2)
            goto Ldb
        Ld2:
            monitor-exit(r2)
            throw r0
        Ld4:
            r18 = r1
            r24 = r2
            r19 = r14
            r0 = r4
        Ldb:
            long r1 = r3.f594l
            r4 = 16
            int r4 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r4 == 0) goto Le4
            goto Le6
        Le4:
            long r1 = D0.D.f601c
        Le6:
            O0.h r4 = r3.f595m
            if (r4 != 0) goto Lec
            O0.h r4 = O0.h.f2696b
        Lec:
            r21 = r4
            c0.O r4 = r3.f596n
            if (r4 != 0) goto Lf4
            c0.O r4 = p009c0.O.f7235d
        Lf4:
            r22 = r4
            e0.c r3 = r3.f597o
            if (r3 != 0) goto Lfc
            e0.f r3 = p015e0.f.f7684b
        Lfc:
            r23 = r3
            D0.B r3 = new D0.B
            r5 = r3
            r14 = r19
            r16 = r18
            r18 = r0
            r19 = r1
            r5.<init>(r6, r7, r9, r10, r11, r12, r13, r14, r16, r17, r18, r19, r21, r22, r23)
            int r0 = D0.u.f712b
            D0.t r0 = new D0.t
            r1 = r26
            D0.t r2 = r1.f630b
            int r4 = r2.f702a
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            boolean r4 = O0.g.a(r4, r5)
            r6 = 5
            if (r4 == 0) goto L121
            r7 = r6
            goto L124
        L121:
            int r4 = r2.f702a
            r7 = r4
        L124:
            int r4 = r2.f703b
            r8 = 3
            boolean r8 = O0.i.a(r4, r8)
            if (r8 == 0) goto L146
            int r4 = r27.ordinal()
            if (r4 == 0) goto L142
            r8 = 1
            if (r4 != r8) goto L13c
            r25 = r8
            r8 = r6
            r6 = r25
            goto L163
        L13c:
            B1.c r0 = new B1.c
            r0.<init>()
            throw r0
        L142:
            r4 = 4
            r8 = r4
            r6 = 1
            goto L163
        L146:
            boolean r6 = O0.i.a(r4, r5)
            if (r6 == 0) goto L161
            int r4 = r27.ordinal()
            if (r4 == 0) goto L15e
            r6 = 1
            if (r4 != r6) goto L158
            r4 = 2
        L156:
            r8 = r4
            goto L163
        L158:
            B1.c r0 = new B1.c
            r0.<init>()
            throw r0
        L15e:
            r6 = 1
            r8 = r6
            goto L163
        L161:
            r6 = 1
            goto L156
        L163:
            long r9 = r2.f704c
            boolean r4 = p3.l.U(r9)
            if (r4 == 0) goto L16d
            long r9 = D0.u.f711a
        L16d:
            O0.n r4 = r2.f705d
            if (r4 != 0) goto L173
            O0.n r4 = O0.n.f2707c
        L173:
            r11 = r4
            int r4 = r2.f708g
            if (r4 != 0) goto L17a
            int r4 = p3.l.f10050o
        L17a:
            r12 = r4
            int r4 = r2.f709h
            boolean r5 = android.support.v4.media.session.b.J(r4, r5)
            if (r5 == 0) goto L185
            r13 = r6
            goto L186
        L185:
            r13 = r4
        L186:
            O0.o r4 = r2.f710i
            if (r4 != 0) goto L18c
            O0.o r4 = O0.o.f2710c
        L18c:
            r14 = r4
            D0.v r15 = r2.f706e
            O0.e r2 = r2.f707f
            r4 = r0
            r5 = r7
            r6 = r8
            r7 = r9
            r9 = r11
            r10 = r15
            r11 = r2
            r4.<init>(r5, r6, r7, r9, r10, r11, r12, r13, r14)
            D0.w r1 = r1.f631c
            r2 = r24
            r2.<init>(r3, r0, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p3.d.O(D0.J, P0.k):D0.J");
    }

    public static final void P(D d4, int i4, int i5) {
        int i6 = 1 << i4;
        int i7 = d4.f2338v;
        if ((i7 & i6) == 0) {
            d4.f2338v = i6 | i7;
            d4.f2334r[(d4.f2335s - d4.h0().f2330a) + i4] = i5;
        } else {
            C0103d.Y("Already pushed argument " + d4.h0().b(i4));
            throw null;
        }
    }

    public static final void Q(D d4, int i4, Object obj) {
        int i5 = 1 << i4;
        int i6 = d4.f2339w;
        if ((i6 & i5) == 0) {
            d4.f2339w = i5 | i6;
            d4.f2336t[(d4.f2337u - d4.h0().f2331b) + i4] = obj;
        } else {
            C0103d.Y("Already pushed argument " + d4.h0().c(i4));
            throw null;
        }
    }

    public static final long R(long j4) {
        return m((int) (j4 >> 32), (int) (j4 & 4294967295L));
    }

    public static final void a(Album album, j4 j4Var, S2 s3, q qVar, float f4, C0127p c0127p, int i4) {
        int i5;
        q qVar2;
        E2.l.e("album", album);
        E2.l.e("state", j4Var);
        E2.l.e("vm", s3);
        c0127p.X(547084048);
        if ((i4 & 6) == 0) {
            i5 = ((i4 & 8) == 0 ? c0127p.g(album) : c0127p.i(album) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= (i4 & 64) == 0 ? c0127p.g(j4Var) : c0127p.i(j4Var) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= (i4 & 512) == 0 ? c0127p.g(s3) : c0127p.i(s3) ? 256 : 128;
        }
        int i6 = i5 | 3072;
        if ((i4 & 24576) == 0) {
            i6 |= c0127p.d(f4) ? 16384 : 8192;
        }
        if ((i6 & 9363) == 9362 && c0127p.C()) {
            c0127p.Q();
            qVar2 = qVar;
        } else {
            V.n nVar = V.n.f3688a;
            List<String> trackIds = album.getTrackIds();
            boolean z3 = trackIds.contains(j4Var.E) && j4Var.f4679F;
            String title = album.getTitle();
            String artistName = album.getArtistName();
            String artStyle = album.getArtStyle();
            String paletteKey = album.getPaletteKey();
            String artworkUrl = album.getArtworkUrl();
            String str = album.getTrackIds().size() + " " + (album.getTrackIds().size() == 1 ? "song" : "songs") + " · AR Stream";
            c0127p.V(15565807);
            int i7 = i6 & 896;
            boolean z4 = ((i6 & 14) == 4 || ((i6 & 8) != 0 && c0127p.i(album))) | (i7 == 256 || ((i6 & 512) != 0 && c0127p.i(s3)));
            Object objL = c0127p.L();
            W w3 = C0119l.f2024a;
            if (z4 || objL == w3) {
                objL = new O(s3, album, 0);
                c0127p.f0(objL);
            }
            D2.a aVar = (D2.a) objL;
            c0127p.q(false);
            c0127p.V(15567595);
            boolean zI = c0127p.i(trackIds) | (i7 == 256 || ((i6 & 512) != 0 && c0127p.i(s3)));
            Object objL2 = c0127p.L();
            if (zI || objL2 == w3) {
                objL2 = new U(trackIds, s3, 0);
                c0127p.f0(objL2);
            }
            c0127p.q(false);
            g(title, artistName, artStyle, paletteKey, nVar, artworkUrl, "ALBUM", str, f4, aVar, (D2.a) objL2, z3, false, c0127p, ((i6 << 3) & 57344) | 1572864 | ((i6 << 12) & 234881024), 0, 4096);
            qVar2 = nVar;
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new V(album, j4Var, s3, qVar2, f4, i4, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0233  */
    /* JADX WARN: Code duplicated, block: B:108:0x0243  */
    /* JADX WARN: Code duplicated, block: B:111:0x0262  */
    /* JADX WARN: Code duplicated, block: B:114:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:115:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:93:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:96:0x020a  */
    public static final void b(Artist artist, j4 j4Var, S2 s3, q qVar, float f4, C0127p c0127p, int i4) {
        int i5;
        List<String> list;
        int i6;
        androidx.compose.foundation.layout.b bVar;
        List<String> list2;
        String str;
        q qVar2;
        boolean z3;
        boolean zI;
        Object objL;
        E2.l.e("artist", artist);
        E2.l.e("state", j4Var);
        E2.l.e("vm", s3);
        c0127p.X(103131720);
        if ((i4 & 6) == 0) {
            i5 = ((i4 & 8) == 0 ? c0127p.g(artist) : c0127p.i(artist) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= (i4 & 512) == 0 ? c0127p.g(j4Var) : c0127p.i(j4Var) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= (i4 & 4096) == 0 ? c0127p.g(s3) : c0127p.i(s3) ? 2048 : 1024;
        }
        int i7 = i5 | 24576;
        if ((196608 & i4) == 0) {
            i7 |= c0127p.d(f4) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        int i8 = i7;
        if ((74883 & i8) == 74882 && c0127p.C()) {
            c0127p.Q();
            qVar2 = qVar;
        } else {
            V.n nVar = V.n.f3688a;
            W1.a aVar = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar2 = (W1.b) c0127p.l(W1.c.f5209d);
            List<String> trackIds = artist.getTrackIds();
            boolean z4 = trackIds.contains(j4Var.E) && j4Var.f4679F;
            Palette palettePaletteFor = ModelsKt.paletteFor(artist.getPaletteKey());
            q qVarN = G2.a.n(androidx.compose.foundation.layout.a.x(nVar, f4), p086x.e.a(26));
            c0127p.V(785644817);
            int i9 = i8 & 7168;
            boolean z5 = (i9 == 2048 || ((i8 & 4096) != 0 && c0127p.i(s3))) | ((i8 & 14) == 4 || ((i8 & 8) != 0 && c0127p.i(artist)));
            Object objL2 = c0127p.L();
            W w3 = C0119l.f2024a;
            if (z5 || objL2 == w3) {
                objL2 = new V1.W(s3, artist, 0);
                c0127p.f0(objL2);
            }
            c0127p.q(false);
            q qVarN2 = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.a.f(qVarN, false, null, null, (D2.a) objL2, 7), 8);
            C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3674q, c0127p, 48);
            int i10 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            q qVarD = V.a.d(c0127p, qVarN2);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0809h c0809h = C0811j.f11351f;
            C0103d.V(c0809h, c0127p, c0798wA);
            C0809h c0809h2 = C0811j.f11350e;
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N);
            C0809h c0809h3 = C0811j.f11352g;
            if (c0127p.f2058O) {
                list = trackIds;
            } else {
                list = trackIds;
                if (!E2.l.a(c0127p.L(), Integer.valueOf(i10))) {
                }
                C0809h c0809h4 = C0811j.f11349d;
                C0103d.V(c0809h4, c0127p, qVarD);
                float f5 = f4 - 24;
                q qVarT = androidx.compose.foundation.layout.a.t(nVar, f5);
                H hE = AbstractC0790n.e(V.b.f3661d, false);
                i6 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                q qVarD2 = V.a.d(c0127p, qVarT);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h, c0127p, hE);
                C0103d.V(c0809h2, c0127p, interfaceC0124n0N2);
                if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i6))) {
                    p046m0.a.h(i6, c0127p, i6, c0809h3);
                }
                C0103d.V(c0809h4, c0127p, qVarD2);
                bVar = androidx.compose.foundation.layout.b.f5765a;
                list2 = list;
                p046m0.d.a(artist.getArtStyle(), palettePaletteFor, androidx.compose.foundation.layout.a.t(nVar, f5), artist.getArtworkUrl(), 150, artist.getName(), c0127p, 24576);
                c0127p.V(124429342);
                if (list2.isEmpty()) {
                    list2 = list2;
                } else {
                    float f6 = 36;
                    q qVarN3 = androidx.compose.foundation.layout.a.n(bVar.a(nVar, V.b.f3669l), 10);
                    c0127p.V(124432881);
                    if (i9 != 2048 || ((i8 & 4096) != 0 && c0127p.i(s3))) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zI = z3 | c0127p.i(list2);
                    objL = c0127p.L();
                    if (zI || objL == w3) {
                        objL = new U(s3, list2, 1);
                        c0127p.f0(objL);
                    }
                    c0127p.q(false);
                    h(z4, (D2.a) objL, qVarN3, f6, false, null, c0127p, 3072, 48);
                }
                c0127p.q(false);
                c0127p.q(true);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 12));
                M.b(artist.getName(), null, aVar.f5173b, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, J.b(bVar2.f5203j, 0L, l.M(14), y.f1774j, null, null, 0L, 0L, null, null, 16777209), c0127p, 0, 3120, 55290);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 3));
                int size = list2.size();
                if (list2.size() == 1) {
                    str = "song";
                } else {
                    str = "songs";
                }
                M.b(size + " " + str + " · Artist", null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, bVar2.f5204k, c0127p, 0, 3072, 57338);
                c0127p.q(true);
                qVar2 = nVar;
            }
            p046m0.a.h(i10, c0127p, i10, c0809h3);
            C0809h c0809h5 = C0811j.f11349d;
            C0103d.V(c0809h5, c0127p, qVarD);
            float f7 = f4 - 24;
            q qVarT2 = androidx.compose.foundation.layout.a.t(nVar, f7);
            H hE2 = AbstractC0790n.e(V.b.f3661d, false);
            i6 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
            q qVarD3 = V.a.d(c0127p, qVarT2);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h, c0127p, hE2);
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N3);
            if (c0127p.f2058O) {
                p046m0.a.h(i6, c0127p, i6, c0809h3);
            } else {
                p046m0.a.h(i6, c0127p, i6, c0809h3);
            }
            C0103d.V(c0809h5, c0127p, qVarD3);
            bVar = androidx.compose.foundation.layout.b.f5765a;
            list2 = list;
            p046m0.d.a(artist.getArtStyle(), palettePaletteFor, androidx.compose.foundation.layout.a.t(nVar, f7), artist.getArtworkUrl(), 150, artist.getName(), c0127p, 24576);
            c0127p.V(124429342);
            if (list2.isEmpty()) {
                float f8 = 36;
                q qVarN4 = androidx.compose.foundation.layout.a.n(bVar.a(nVar, V.b.f3669l), 10);
                c0127p.V(124432881);
                if (i9 != 2048) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                zI = z3 | c0127p.i(list2);
                objL = c0127p.L();
                if (zI) {
                    objL = new U(s3, list2, 1);
                    c0127p.f0(objL);
                } else {
                    objL = new U(s3, list2, 1);
                    c0127p.f0(objL);
                }
                c0127p.q(false);
                h(z4, (D2.a) objL, qVarN4, f8, false, null, c0127p, 3072, 48);
            } else {
                list2 = list2;
            }
            c0127p.q(false);
            c0127p.q(true);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 12));
            M.b(artist.getName(), null, aVar.f5173b, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, J.b(bVar2.f5203j, 0L, l.M(14), y.f1774j, null, null, 0L, 0L, null, null, 16777209), c0127p, 0, 3120, 55290);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 3));
            int size2 = list2.size();
            if (list2.size() == 1) {
                str = "song";
            } else {
                str = "songs";
            }
            M.b(size2 + " " + str + " · Artist", null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, bVar2.f5204k, c0127p, 0, 3072, 57338);
            c0127p.q(true);
            qVar2 = nVar;
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new V(artist, j4Var, s3, qVar2, f4, i4, 1);
        }
    }

    public static final void c(String str, q qVar, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(1859916958);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.g(str) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.g(qVar) ? 32 : 16;
        }
        if ((i5 & 19) == 18 && c0127p.C()) {
            c0127p.Q();
        } else {
            p086x.d dVar = p086x.e.f12236a;
            long j4 = C0518u.f7295d;
            q qVarO = androidx.compose.foundation.layout.a.o(p013d1.S.d(androidx.compose.foundation.a.b(G2.a.n(qVar, dVar), C0518u.c(0.45f, C0518u.f7293b), AbstractC0514p.f7286a), 1, C0518u.c(0.25f, j4), dVar), 8, 4);
            H hE = AbstractC0790n.e(V.b.f3661d, false);
            int i6 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            q qVarD = V.a.d(c0127p, qVarO);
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
                p046m0.a.h(i6, c0127p, i6, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD);
            String upperCase = str.toUpperCase(Locale.ROOT);
            E2.l.d("toUpperCase(...)", upperCase);
            M.b(upperCase, null, j4, 0L, null, y.f1774j, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(((W1.b) c0127p.l(W1.c.f5209d)).f5198e, 0L, l.M(9), null, null, null, l.L(1.2d), 0L, null, null, 16777085), c0127p, 196992, 0, 65498);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new T(str, qVar, i4, 0);
        }
    }

    public static final P0.d d(Context context) {
        float f4 = context.getResources().getConfiguration().fontScale;
        float f5 = context.getResources().getDisplayMetrics().density;
        Q0.a aVarA = Q0.b.a(f4);
        if (aVarA == null) {
            aVarA = new P0.l(f4);
        }
        return new P0.d(f5, f4, aVarA);
    }

    public static final void e(InterfaceC0030n interfaceC0030n, V.d dVar, R.a aVar, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(476043083);
        if ((i4 & 6) == 0) {
            i5 = ((i4 & 8) == 0 ? c0127p.g(interfaceC0030n) : c0127p.i(interfaceC0030n) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.g(dVar) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.i(aVar) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && c0127p.C()) {
            c0127p.Q();
        } else {
            boolean z3 = false;
            boolean z4 = (i5 & 112) == 32;
            if ((i5 & 14) == 4 || ((i5 & 8) != 0 && c0127p.g(interfaceC0030n))) {
                z3 = true;
            }
            boolean z5 = z4 | z3;
            Object objL = c0127p.L();
            if (z5 || objL == C0119l.f2024a) {
                objL = new C0029m(dVar, interfaceC0030n);
                c0127p.f0(objL);
            }
            S0.k.a((C0029m) objL, null, new x(false, true, true, 1, true, false), aVar, c0127p, ((i5 << 3) & 7168) | RendererCapabilities.DECODER_SUPPORT_MASK, 2);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0017a(interfaceC0030n, dVar, aVar, i4, 0);
        }
    }

    public static final long f(int i4, int i5) {
        return (((long) i5) & 4294967295L) | (((long) i4) << 32);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x013d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0141  */
    /* JADX WARN: Code duplicated, block: B:106:0x0143  */
    /* JADX WARN: Code duplicated, block: B:108:0x0147  */
    /* JADX WARN: Code duplicated, block: B:111:0x0167  */
    /* JADX WARN: Code duplicated, block: B:112:0x017b  */
    /* JADX WARN: Code duplicated, block: B:116:0x01de  */
    /* JADX WARN: Code duplicated, block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x008e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0093  */
    /* JADX WARN: Code duplicated, block: B:47:0x0099  */
    /* JADX WARN: Code duplicated, block: B:49:0x009f  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00df  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:82:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:84:0x0102  */
    /* JADX WARN: Code duplicated, block: B:85:0x0105  */
    /* JADX WARN: Code duplicated, block: B:87:0x010a  */
    /* JADX WARN: Code duplicated, block: B:90:0x0112  */
    /* JADX WARN: Code duplicated, block: B:93:0x0119  */
    public static final void g(final String str, final String str2, final String str3, final String str4, q qVar, String str5, final String str6, final String str7, final float f4, final D2.a aVar, final D2.a aVar2, final boolean z3, boolean z4, C0127p c0127p, final int i4, final int i5, final int i6) {
        int i7;
        int i8;
        String str8;
        int i9;
        int i10;
        q qVarF;
        q qVar2;
        q qVarX;
        q qVar3;
        boolean z5;
        final String str9;
        final q qVar4;
        C0133s0 c0133s0U;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        E2.l.e("title", str);
        E2.l.e("subtitle", str2);
        E2.l.e("artStyle", str3);
        E2.l.e("paletteKey", str4);
        c0127p.X(1011243881);
        if ((i4 & 6) == 0) {
            i7 = (c0127p.g(str) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        if ((i4 & 48) == 0) {
            i7 |= c0127p.g(str2) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i7 |= c0127p.g(str3) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i7 |= c0127p.g(str4) ? 2048 : 1024;
        }
        int i16 = i6 & 16;
        if (i16 == 0) {
            if ((i4 & 24576) == 0) {
                i7 |= c0127p.g(qVar) ? 16384 : 8192;
            }
            i8 = i6 & 32;
            if (i8 != 0) {
                i7 |= 196608;
                str8 = str5;
            } else {
                str8 = str5;
                if ((i4 & 196608) == 0) {
                    if (c0127p.g(str8)) {
                        i9 = 131072;
                    } else {
                        i9 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i7 |= i9;
                }
            }
            if ((i4 & 1572864) == 0) {
                if (c0127p.g(str6)) {
                    i15 = ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i15 = 524288;
                }
                i7 |= i15;
            }
            if ((i4 & 12582912) == 0) {
                if (c0127p.g(str7)) {
                    i14 = 8388608;
                } else {
                    i14 = 4194304;
                }
                i7 |= i14;
            }
            if ((i4 & 100663296) == 0) {
                if (c0127p.d(f4)) {
                    i13 = C.BUFFER_FLAG_NOT_DEPENDED_ON;
                } else {
                    i13 = 33554432;
                }
                i7 |= i13;
            }
            if ((i4 & 805306368) == 0) {
                if (c0127p.i(aVar)) {
                    i12 = C.BUFFER_FLAG_LAST_SAMPLE;
                } else {
                    i12 = 268435456;
                }
                i7 |= i12;
            }
            if ((i5 & 6) == 0) {
                if (c0127p.i(aVar2)) {
                    i11 = 4;
                } else {
                    i11 = 2;
                }
                i10 = i5 | i11;
            } else {
                i10 = i5;
            }
            if ((i5 & 48) == 0) {
                i10 |= c0127p.h(z3) ? 32 : 16;
            }
            int i17 = i10 | RendererCapabilities.DECODER_SUPPORT_MASK;
            if ((i7 & 306783379) != 306783378 && (i17 & 147) == 146 && c0127p.C()) {
                c0127p.Q();
                qVar4 = qVar;
                z5 = z4;
                str9 = str8;
            } else {
                qVarF = V.n.f3688a;
                if (i16 != 0) {
                    qVar2 = qVarF;
                } else {
                    qVar2 = qVar;
                }
                if (i8 != 0) {
                    str8 = null;
                }
                String str10 = str8;
                W1.a aVar3 = (W1.a) c0127p.l(W1.c.f5208c);
                W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
                Palette palettePaletteFor = ModelsKt.paletteFor(str4);
                qVarX = androidx.compose.foundation.layout.a.x(qVar2, f4);
                if (aVar != null) {
                    qVarF = androidx.compose.foundation.a.f(qVarF, false, null, null, aVar, 7);
                    qVar3 = qVarX;
                } else {
                    qVar3 = qVarX;
                }
                float f5 = 10;
                z5 = false;
                C0.l(qVar3.c(qVarF), 26, new Z(f5, f5, f5, f5), 7, 0.0f, R.f.b(-295514630, new Y(bVar, aVar3, str, str2, str7, false, str3, palettePaletteFor, str10, str6, aVar2, z3), c0127p), c0127p, 200112, 16);
                str9 = str10;
                qVar4 = qVar2;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                final boolean z6 = z5;
                c0133s0U.f2101d = new D2.e() { // from class: V1.S
                    @Override // D2.e
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iZ = C0103d.Z(i4 | 1);
                        int iZ2 = C0103d.Z(i5);
                        boolean z7 = z6;
                        int i18 = i6;
                        p3.d.g(str, str2, str3, str4, qVar4, str9, str6, str7, f4, aVar, aVar2, z3, z7, (C0127p) obj, iZ, iZ2, i18);
                        return p064q2.y.f10150a;
                    }
                };
            }
        }
        i7 |= 24576;
        i8 = i6 & 32;
        if (i8 != 0) {
            i7 |= 196608;
            str8 = str5;
        } else {
            str8 = str5;
            if ((i4 & 196608) == 0) {
                if (c0127p.g(str8)) {
                    i9 = 131072;
                } else {
                    i9 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i7 |= i9;
            }
        }
        if ((i4 & 1572864) == 0) {
            if (c0127p.g(str6)) {
                i15 = ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i15 = 524288;
            }
            i7 |= i15;
        }
        if ((i4 & 12582912) == 0) {
            if (c0127p.g(str7)) {
                i14 = 8388608;
            } else {
                i14 = 4194304;
            }
            i7 |= i14;
        }
        if ((i4 & 100663296) == 0) {
            if (c0127p.d(f4)) {
                i13 = C.BUFFER_FLAG_NOT_DEPENDED_ON;
            } else {
                i13 = 33554432;
            }
            i7 |= i13;
        }
        if ((i4 & 805306368) == 0) {
            if (c0127p.i(aVar)) {
                i12 = C.BUFFER_FLAG_LAST_SAMPLE;
            } else {
                i12 = 268435456;
            }
            i7 |= i12;
        }
        if ((i5 & 6) == 0) {
            if (c0127p.i(aVar2)) {
                i11 = 4;
            } else {
                i11 = 2;
            }
            i10 = i5 | i11;
        } else {
            i10 = i5;
        }
        if ((i5 & 48) == 0) {
            i10 |= c0127p.h(z3) ? 32 : 16;
        }
        int i18 = i10 | RendererCapabilities.DECODER_SUPPORT_MASK;
        if ((i7 & 306783379) != 306783378) {
            qVarF = V.n.f3688a;
            if (i16 != 0) {
                qVar2 = qVarF;
            } else {
                qVar2 = qVar;
            }
            if (i8 != 0) {
                str8 = null;
            }
            String str11 = str8;
            W1.a aVar4 = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar2 = (W1.b) c0127p.l(W1.c.f5209d);
            Palette palettePaletteFor2 = ModelsKt.paletteFor(str4);
            qVarX = androidx.compose.foundation.layout.a.x(qVar2, f4);
            if (aVar != null) {
                qVarF = androidx.compose.foundation.a.f(qVarF, false, null, null, aVar, 7);
                qVar3 = qVarX;
            } else {
                qVar3 = qVarX;
            }
            float f6 = 10;
            z5 = false;
            C0.l(qVar3.c(qVarF), 26, new Z(f6, f6, f6, f6), 7, 0.0f, R.f.b(-295514630, new Y(bVar2, aVar4, str, str2, str7, false, str3, palettePaletteFor2, str11, str6, aVar2, z3), c0127p), c0127p, 200112, 16);
            str9 = str11;
            qVar4 = qVar2;
        } else {
            qVarF = V.n.f3688a;
            if (i16 != 0) {
                qVar2 = qVarF;
            } else {
                qVar2 = qVar;
            }
            if (i8 != 0) {
                str8 = null;
            }
            String str12 = str8;
            W1.a aVar5 = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar3 = (W1.b) c0127p.l(W1.c.f5209d);
            Palette palettePaletteFor3 = ModelsKt.paletteFor(str4);
            qVarX = androidx.compose.foundation.layout.a.x(qVar2, f4);
            if (aVar != null) {
                qVarF = androidx.compose.foundation.a.f(qVarF, false, null, null, aVar, 7);
                qVar3 = qVarX;
            } else {
                qVar3 = qVarX;
            }
            float f7 = 10;
            z5 = false;
            C0.l(qVar3.c(qVarF), 26, new Z(f7, f7, f7, f7), 7, 0.0f, R.f.b(-295514630, new Y(bVar3, aVar5, str, str2, str7, false, str3, palettePaletteFor3, str12, str6, aVar2, z3), c0127p), c0127p, 200112, 16);
            str9 = str12;
            qVar4 = qVar2;
        }
        c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            final boolean z7 = z5;
            c0133s0U.f2101d = new D2.e() { // from class: V1.S
                @Override // D2.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = C0103d.Z(i4 | 1);
                    int iZ2 = C0103d.Z(i5);
                    boolean z8 = z7;
                    int i19 = i6;
                    p3.d.g(str, str2, str3, str4, qVar4, str9, str6, str7, f4, aVar, aVar2, z3, z8, (C0127p) obj, iZ, iZ2, i19);
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:32:0x0057  */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:46:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0084  */
    /* JADX WARN: Code duplicated, block: B:49:0x0087  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:68:0x0117  */
    /* JADX WARN: Code duplicated, block: B:69:0x011b  */
    /* JADX WARN: Code duplicated, block: B:72:0x012e  */
    /* JADX WARN: Code duplicated, block: B:74:0x013c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0146  */
    /* JADX WARN: Code duplicated, block: B:79:0x014c  */
    /* JADX WARN: Code duplicated, block: B:83:0x017b  */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    public static final void h(final boolean z3, final D2.a aVar, q qVar, float f4, boolean z4, String str, C0127p c0127p, final int i4, final int i5) {
        int i6;
        q qVar2;
        int i7;
        float f5;
        int i8;
        int i9;
        int i10;
        String str2;
        int i11;
        int i12;
        V.n nVar;
        q qVar3;
        float f6;
        int i13;
        C0810i c0810i;
        C0809h c0809h;
        C0621f c0621fN0;
        final String str3;
        final float f7;
        final q qVar4;
        final boolean z5;
        C0133s0 c0133s0U;
        E2.l.e("onClick", aVar);
        c0127p.X(1724903048);
        if ((i4 & 6) == 0) {
            i6 = (c0127p.h(z3) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= c0127p.i(aVar) ? 32 : 16;
        }
        int i14 = i5 & 4;
        if (i14 == 0) {
            if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                qVar2 = qVar;
                i6 |= c0127p.g(qVar2) ? 256 : 128;
            }
            i7 = i5 & 8;
            if (i7 != 0) {
                if ((i4 & 3072) == 0) {
                    f5 = f4;
                    if (c0127p.d(f5)) {
                        i8 = 2048;
                    } else {
                        i8 = 1024;
                    }
                    i6 |= i8;
                }
                i9 = i6 | 24576;
                i10 = i5 & 32;
                if (i10 != 0) {
                    if ((196608 & i4) == 0) {
                        str2 = str;
                        if (c0127p.g(str2)) {
                            i11 = 131072;
                        } else {
                            i11 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i9 |= i11;
                    }
                    i12 = i9;
                    if ((74899 & i12) == 74898 || !c0127p.C()) {
                        nVar = V.n.f3688a;
                        if (i14 != 0) {
                            qVar3 = nVar;
                        } else {
                            qVar3 = qVar2;
                        }
                        if (i7 != 0) {
                            f6 = 40;
                        } else {
                            f6 = f5;
                        }
                        if (i10 != 0) {
                            str2 = null;
                        }
                        String str4 = str2;
                        W1.a aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                        p086x.d dVar = p086x.e.f12236a;
                        long j4 = C0518u.f7295d;
                        q qVar5 = qVar3;
                        q qVarF = androidx.compose.foundation.a.f(p013d1.S.d(androidx.compose.foundation.a.b(G2.a.n(p000a.a.z0(androidx.compose.foundation.layout.a.t(qVar3, f6), 6, dVar, 24), dVar), aVar2.f5179h, AbstractC0514p.f7286a), 1, C0518u.c(0.3f, j4), dVar), false, null, null, aVar, 7);
                        H hE = AbstractC0790n.e(V.b.f3665h, false);
                        i13 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
                        q qVarD = V.a.d(c0127p, qVarF);
                        InterfaceC0812k.f11355c.getClass();
                        c0810i = C0811j.f11347b;
                        c0127p.Z();
                        if (c0127p.f2058O) {
                            c0127p.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(C0811j.f11351f, c0127p, hE);
                        C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
                        c0809h = C0811j.f11352g;
                        if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i13))) {
                            p046m0.a.h(i13, c0127p, i13, c0809h);
                        }
                        C0103d.V(C0811j.f11349d, c0127p, qVarD);
                        if (z3) {
                            c0621fN0 = F();
                        } else {
                            c0621fN0 = p000a.a.n0();
                        }
                        AbstractC0078n.a(c0621fN0, str4, androidx.compose.foundation.layout.a.t(nVar, 0.52f * f6), j4, c0127p, (i12 >> 12) & 112);
                        c0127p.q(true);
                        str3 = str4;
                        f7 = f6;
                        qVar4 = qVar5;
                        z5 = true;
                    } else {
                        c0127p.Q();
                        z5 = z4;
                        qVar4 = qVar2;
                        f7 = f5;
                        str3 = str2;
                    }
                    c0133s0U = c0127p.u();
                    if (c0133s0U != null) {
                        c0133s0U.f2101d = new D2.e() { // from class: V1.X
                            @Override // D2.e
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iZ = C0103d.Z(i4 | 1);
                                String str5 = str3;
                                p3.d.h(z3, aVar, qVar4, f7, z5, str5, (C0127p) obj, iZ, i5);
                                return p064q2.y.f10150a;
                            }
                        };
                    }
                }
                i9 = 221184 | i6;
                str2 = str;
                i12 = i9;
                if ((74899 & i12) == 74898) {
                    nVar = V.n.f3688a;
                    if (i14 != 0) {
                        qVar3 = nVar;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i7 != 0) {
                        f6 = 40;
                    } else {
                        f6 = f5;
                    }
                    if (i10 != 0) {
                        str2 = null;
                    }
                    String str5 = str2;
                    W1.a aVar3 = (W1.a) c0127p.l(W1.c.f5208c);
                    p086x.d dVar2 = p086x.e.f12236a;
                    long j5 = C0518u.f7295d;
                    q qVar6 = qVar3;
                    q qVarF2 = androidx.compose.foundation.a.f(p013d1.S.d(androidx.compose.foundation.a.b(G2.a.n(p000a.a.z0(androidx.compose.foundation.layout.a.t(qVar3, f6), 6, dVar2, 24), dVar2), aVar3.f5179h, AbstractC0514p.f7286a), 1, C0518u.c(0.3f, j5), dVar2), false, null, null, aVar, 7);
                    H hE2 = AbstractC0790n.e(V.b.f3665h, false);
                    i13 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                    q qVarD2 = V.a.d(c0127p, qVarF2);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, hE2);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N2);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i13, c0127p, i13, c0809h);
                    } else {
                        p046m0.a.h(i13, c0127p, i13, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD2);
                    if (z3) {
                        c0621fN0 = F();
                    } else {
                        c0621fN0 = p000a.a.n0();
                    }
                    AbstractC0078n.a(c0621fN0, str5, androidx.compose.foundation.layout.a.t(nVar, 0.52f * f6), j5, c0127p, (i12 >> 12) & 112);
                    c0127p.q(true);
                    str3 = str5;
                    f7 = f6;
                    qVar4 = qVar6;
                    z5 = true;
                } else {
                    nVar = V.n.f3688a;
                    if (i14 != 0) {
                        qVar3 = nVar;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i7 != 0) {
                        f6 = 40;
                    } else {
                        f6 = f5;
                    }
                    if (i10 != 0) {
                        str2 = null;
                    }
                    String str6 = str2;
                    W1.a aVar4 = (W1.a) c0127p.l(W1.c.f5208c);
                    p086x.d dVar3 = p086x.e.f12236a;
                    long j6 = C0518u.f7295d;
                    q qVar7 = qVar3;
                    q qVarF3 = androidx.compose.foundation.a.f(p013d1.S.d(androidx.compose.foundation.a.b(G2.a.n(p000a.a.z0(androidx.compose.foundation.layout.a.t(qVar3, f6), 6, dVar3, 24), dVar3), aVar4.f5179h, AbstractC0514p.f7286a), 1, C0518u.c(0.3f, j6), dVar3), false, null, null, aVar, 7);
                    H hE3 = AbstractC0790n.e(V.b.f3665h, false);
                    i13 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
                    q qVarD3 = V.a.d(c0127p, qVarF3);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, hE3);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N3);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i13, c0127p, i13, c0809h);
                    } else {
                        p046m0.a.h(i13, c0127p, i13, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD3);
                    if (z3) {
                        c0621fN0 = F();
                    } else {
                        c0621fN0 = p000a.a.n0();
                    }
                    AbstractC0078n.a(c0621fN0, str6, androidx.compose.foundation.layout.a.t(nVar, 0.52f * f6), j6, c0127p, (i12 >> 12) & 112);
                    c0127p.q(true);
                    str3 = str6;
                    f7 = f6;
                    qVar4 = qVar7;
                    z5 = true;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new D2.e() { // from class: V1.X
                        @Override // D2.e
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iZ = C0103d.Z(i4 | 1);
                            String str7 = str3;
                            p3.d.h(z3, aVar, qVar4, f7, z5, str7, (C0127p) obj, iZ, i5);
                            return p064q2.y.f10150a;
                        }
                    };
                }
            }
            i6 |= 3072;
            f5 = f4;
            i9 = i6 | 24576;
            i10 = i5 & 32;
            if (i10 != 0) {
                if ((196608 & i4) == 0) {
                    str2 = str;
                    if (c0127p.g(str2)) {
                        i11 = 131072;
                    } else {
                        i11 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i9 |= i11;
                }
                i12 = i9;
                if ((74899 & i12) == 74898) {
                    nVar = V.n.f3688a;
                    if (i14 != 0) {
                        qVar3 = nVar;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i7 != 0) {
                        f6 = 40;
                    } else {
                        f6 = f5;
                    }
                    if (i10 != 0) {
                        str2 = null;
                    }
                    String str7 = str2;
                    W1.a aVar5 = (W1.a) c0127p.l(W1.c.f5208c);
                    p086x.d dVar4 = p086x.e.f12236a;
                    long j7 = C0518u.f7295d;
                    q qVar8 = qVar3;
                    q qVarF4 = androidx.compose.foundation.a.f(p013d1.S.d(androidx.compose.foundation.a.b(G2.a.n(p000a.a.z0(androidx.compose.foundation.layout.a.t(qVar3, f6), 6, dVar4, 24), dVar4), aVar5.f5179h, AbstractC0514p.f7286a), 1, C0518u.c(0.3f, j7), dVar4), false, null, null, aVar, 7);
                    H hE4 = AbstractC0790n.e(V.b.f3665h, false);
                    i13 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N4 = c0127p.n();
                    q qVarD4 = V.a.d(c0127p, qVarF4);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, hE4);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N4);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i13, c0127p, i13, c0809h);
                    } else {
                        p046m0.a.h(i13, c0127p, i13, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD4);
                    if (z3) {
                        c0621fN0 = F();
                    } else {
                        c0621fN0 = p000a.a.n0();
                    }
                    AbstractC0078n.a(c0621fN0, str7, androidx.compose.foundation.layout.a.t(nVar, 0.52f * f6), j7, c0127p, (i12 >> 12) & 112);
                    c0127p.q(true);
                    str3 = str7;
                    f7 = f6;
                    qVar4 = qVar8;
                    z5 = true;
                } else {
                    nVar = V.n.f3688a;
                    if (i14 != 0) {
                        qVar3 = nVar;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i7 != 0) {
                        f6 = 40;
                    } else {
                        f6 = f5;
                    }
                    if (i10 != 0) {
                        str2 = null;
                    }
                    String str8 = str2;
                    W1.a aVar6 = (W1.a) c0127p.l(W1.c.f5208c);
                    p086x.d dVar5 = p086x.e.f12236a;
                    long j8 = C0518u.f7295d;
                    q qVar9 = qVar3;
                    q qVarF5 = androidx.compose.foundation.a.f(p013d1.S.d(androidx.compose.foundation.a.b(G2.a.n(p000a.a.z0(androidx.compose.foundation.layout.a.t(qVar3, f6), 6, dVar5, 24), dVar5), aVar6.f5179h, AbstractC0514p.f7286a), 1, C0518u.c(0.3f, j8), dVar5), false, null, null, aVar, 7);
                    H hE5 = AbstractC0790n.e(V.b.f3665h, false);
                    i13 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N5 = c0127p.n();
                    q qVarD5 = V.a.d(c0127p, qVarF5);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, hE5);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N5);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i13, c0127p, i13, c0809h);
                    } else {
                        p046m0.a.h(i13, c0127p, i13, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD5);
                    if (z3) {
                        c0621fN0 = F();
                    } else {
                        c0621fN0 = p000a.a.n0();
                    }
                    AbstractC0078n.a(c0621fN0, str8, androidx.compose.foundation.layout.a.t(nVar, 0.52f * f6), j8, c0127p, (i12 >> 12) & 112);
                    c0127p.q(true);
                    str3 = str8;
                    f7 = f6;
                    qVar4 = qVar9;
                    z5 = true;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new D2.e() { // from class: V1.X
                        @Override // D2.e
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iZ = C0103d.Z(i4 | 1);
                            String str9 = str3;
                            p3.d.h(z3, aVar, qVar4, f7, z5, str9, (C0127p) obj, iZ, i5);
                            return p064q2.y.f10150a;
                        }
                    };
                }
            }
            i9 = 221184 | i6;
            str2 = str;
            i12 = i9;
            if ((74899 & i12) == 74898) {
                nVar = V.n.f3688a;
                if (i14 != 0) {
                    qVar3 = nVar;
                } else {
                    qVar3 = qVar2;
                }
                if (i7 != 0) {
                    f6 = 40;
                } else {
                    f6 = f5;
                }
                if (i10 != 0) {
                    str2 = null;
                }
                String str9 = str2;
                W1.a aVar7 = (W1.a) c0127p.l(W1.c.f5208c);
                p086x.d dVar6 = p086x.e.f12236a;
                long j9 = C0518u.f7295d;
                q qVar10 = qVar3;
                q qVarF6 = androidx.compose.foundation.a.f(p013d1.S.d(androidx.compose.foundation.a.b(G2.a.n(p000a.a.z0(androidx.compose.foundation.layout.a.t(qVar3, f6), 6, dVar6, 24), dVar6), aVar7.f5179h, AbstractC0514p.f7286a), 1, C0518u.c(0.3f, j9), dVar6), false, null, null, aVar, 7);
                H hE6 = AbstractC0790n.e(V.b.f3665h, false);
                i13 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N6 = c0127p.n();
                q qVarD6 = V.a.d(c0127p, qVarF6);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, hE6);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N6);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i13, c0127p, i13, c0809h);
                } else {
                    p046m0.a.h(i13, c0127p, i13, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD6);
                if (z3) {
                    c0621fN0 = F();
                } else {
                    c0621fN0 = p000a.a.n0();
                }
                AbstractC0078n.a(c0621fN0, str9, androidx.compose.foundation.layout.a.t(nVar, 0.52f * f6), j9, c0127p, (i12 >> 12) & 112);
                c0127p.q(true);
                str3 = str9;
                f7 = f6;
                qVar4 = qVar10;
                z5 = true;
            } else {
                nVar = V.n.f3688a;
                if (i14 != 0) {
                    qVar3 = nVar;
                } else {
                    qVar3 = qVar2;
                }
                if (i7 != 0) {
                    f6 = 40;
                } else {
                    f6 = f5;
                }
                if (i10 != 0) {
                    str2 = null;
                }
                String str10 = str2;
                W1.a aVar8 = (W1.a) c0127p.l(W1.c.f5208c);
                p086x.d dVar7 = p086x.e.f12236a;
                long j10 = C0518u.f7295d;
                q qVar11 = qVar3;
                q qVarF7 = androidx.compose.foundation.a.f(p013d1.S.d(androidx.compose.foundation.a.b(G2.a.n(p000a.a.z0(androidx.compose.foundation.layout.a.t(qVar3, f6), 6, dVar7, 24), dVar7), aVar8.f5179h, AbstractC0514p.f7286a), 1, C0518u.c(0.3f, j10), dVar7), false, null, null, aVar, 7);
                H hE7 = AbstractC0790n.e(V.b.f3665h, false);
                i13 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N7 = c0127p.n();
                q qVarD7 = V.a.d(c0127p, qVarF7);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, hE7);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N7);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i13, c0127p, i13, c0809h);
                } else {
                    p046m0.a.h(i13, c0127p, i13, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD7);
                if (z3) {
                    c0621fN0 = F();
                } else {
                    c0621fN0 = p000a.a.n0();
                }
                AbstractC0078n.a(c0621fN0, str10, androidx.compose.foundation.layout.a.t(nVar, 0.52f * f6), j10, c0127p, (i12 >> 12) & 112);
                c0127p.q(true);
                str3 = str10;
                f7 = f6;
                qVar4 = qVar11;
                z5 = true;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new D2.e() { // from class: V1.X
                    @Override // D2.e
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iZ = C0103d.Z(i4 | 1);
                        String str11 = str3;
                        p3.d.h(z3, aVar, qVar4, f7, z5, str11, (C0127p) obj, iZ, i5);
                        return p064q2.y.f10150a;
                    }
                };
            }
        }
        i6 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        qVar2 = qVar;
        i7 = i5 & 8;
        if (i7 != 0) {
            if ((i4 & 3072) == 0) {
                f5 = f4;
                if (c0127p.d(f5)) {
                    i8 = 2048;
                } else {
                    i8 = 1024;
                }
                i6 |= i8;
            }
            i9 = i6 | 24576;
            i10 = i5 & 32;
            if (i10 != 0) {
                if ((196608 & i4) == 0) {
                    str2 = str;
                    if (c0127p.g(str2)) {
                        i11 = 131072;
                    } else {
                        i11 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i9 |= i11;
                }
                i12 = i9;
                if ((74899 & i12) == 74898) {
                    nVar = V.n.f3688a;
                    if (i14 != 0) {
                        qVar3 = nVar;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i7 != 0) {
                        f6 = 40;
                    } else {
                        f6 = f5;
                    }
                    if (i10 != 0) {
                        str2 = null;
                    }
                    String str11 = str2;
                    W1.a aVar9 = (W1.a) c0127p.l(W1.c.f5208c);
                    p086x.d dVar8 = p086x.e.f12236a;
                    long j11 = C0518u.f7295d;
                    q qVar12 = qVar3;
                    q qVarF8 = androidx.compose.foundation.a.f(p013d1.S.d(androidx.compose.foundation.a.b(G2.a.n(p000a.a.z0(androidx.compose.foundation.layout.a.t(qVar3, f6), 6, dVar8, 24), dVar8), aVar9.f5179h, AbstractC0514p.f7286a), 1, C0518u.c(0.3f, j11), dVar8), false, null, null, aVar, 7);
                    H hE8 = AbstractC0790n.e(V.b.f3665h, false);
                    i13 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N8 = c0127p.n();
                    q qVarD8 = V.a.d(c0127p, qVarF8);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, hE8);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N8);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i13, c0127p, i13, c0809h);
                    } else {
                        p046m0.a.h(i13, c0127p, i13, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD8);
                    if (z3) {
                        c0621fN0 = F();
                    } else {
                        c0621fN0 = p000a.a.n0();
                    }
                    AbstractC0078n.a(c0621fN0, str11, androidx.compose.foundation.layout.a.t(nVar, 0.52f * f6), j11, c0127p, (i12 >> 12) & 112);
                    c0127p.q(true);
                    str3 = str11;
                    f7 = f6;
                    qVar4 = qVar12;
                    z5 = true;
                } else {
                    nVar = V.n.f3688a;
                    if (i14 != 0) {
                        qVar3 = nVar;
                    } else {
                        qVar3 = qVar2;
                    }
                    if (i7 != 0) {
                        f6 = 40;
                    } else {
                        f6 = f5;
                    }
                    if (i10 != 0) {
                        str2 = null;
                    }
                    String str12 = str2;
                    W1.a aVar10 = (W1.a) c0127p.l(W1.c.f5208c);
                    p086x.d dVar9 = p086x.e.f12236a;
                    long j12 = C0518u.f7295d;
                    q qVar13 = qVar3;
                    q qVarF9 = androidx.compose.foundation.a.f(p013d1.S.d(androidx.compose.foundation.a.b(G2.a.n(p000a.a.z0(androidx.compose.foundation.layout.a.t(qVar3, f6), 6, dVar9, 24), dVar9), aVar10.f5179h, AbstractC0514p.f7286a), 1, C0518u.c(0.3f, j12), dVar9), false, null, null, aVar, 7);
                    H hE9 = AbstractC0790n.e(V.b.f3665h, false);
                    i13 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N9 = c0127p.n();
                    q qVarD9 = V.a.d(c0127p, qVarF9);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, hE9);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N9);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i13, c0127p, i13, c0809h);
                    } else {
                        p046m0.a.h(i13, c0127p, i13, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD9);
                    if (z3) {
                        c0621fN0 = F();
                    } else {
                        c0621fN0 = p000a.a.n0();
                    }
                    AbstractC0078n.a(c0621fN0, str12, androidx.compose.foundation.layout.a.t(nVar, 0.52f * f6), j12, c0127p, (i12 >> 12) & 112);
                    c0127p.q(true);
                    str3 = str12;
                    f7 = f6;
                    qVar4 = qVar13;
                    z5 = true;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new D2.e() { // from class: V1.X
                        @Override // D2.e
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iZ = C0103d.Z(i4 | 1);
                            String str13 = str3;
                            p3.d.h(z3, aVar, qVar4, f7, z5, str13, (C0127p) obj, iZ, i5);
                            return p064q2.y.f10150a;
                        }
                    };
                }
            }
            i9 = 221184 | i6;
            str2 = str;
            i12 = i9;
            if ((74899 & i12) == 74898) {
                nVar = V.n.f3688a;
                if (i14 != 0) {
                    qVar3 = nVar;
                } else {
                    qVar3 = qVar2;
                }
                if (i7 != 0) {
                    f6 = 40;
                } else {
                    f6 = f5;
                }
                if (i10 != 0) {
                    str2 = null;
                }
                String str13 = str2;
                W1.a aVar11 = (W1.a) c0127p.l(W1.c.f5208c);
                p086x.d dVar10 = p086x.e.f12236a;
                long j13 = C0518u.f7295d;
                q qVar14 = qVar3;
                q qVarF10 = androidx.compose.foundation.a.f(p013d1.S.d(androidx.compose.foundation.a.b(G2.a.n(p000a.a.z0(androidx.compose.foundation.layout.a.t(qVar3, f6), 6, dVar10, 24), dVar10), aVar11.f5179h, AbstractC0514p.f7286a), 1, C0518u.c(0.3f, j13), dVar10), false, null, null, aVar, 7);
                H hE10 = AbstractC0790n.e(V.b.f3665h, false);
                i13 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N10 = c0127p.n();
                q qVarD10 = V.a.d(c0127p, qVarF10);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, hE10);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N10);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i13, c0127p, i13, c0809h);
                } else {
                    p046m0.a.h(i13, c0127p, i13, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD10);
                if (z3) {
                    c0621fN0 = F();
                } else {
                    c0621fN0 = p000a.a.n0();
                }
                AbstractC0078n.a(c0621fN0, str13, androidx.compose.foundation.layout.a.t(nVar, 0.52f * f6), j13, c0127p, (i12 >> 12) & 112);
                c0127p.q(true);
                str3 = str13;
                f7 = f6;
                qVar4 = qVar14;
                z5 = true;
            } else {
                nVar = V.n.f3688a;
                if (i14 != 0) {
                    qVar3 = nVar;
                } else {
                    qVar3 = qVar2;
                }
                if (i7 != 0) {
                    f6 = 40;
                } else {
                    f6 = f5;
                }
                if (i10 != 0) {
                    str2 = null;
                }
                String str14 = str2;
                W1.a aVar12 = (W1.a) c0127p.l(W1.c.f5208c);
                p086x.d dVar11 = p086x.e.f12236a;
                long j14 = C0518u.f7295d;
                q qVar15 = qVar3;
                q qVarF11 = androidx.compose.foundation.a.f(p013d1.S.d(androidx.compose.foundation.a.b(G2.a.n(p000a.a.z0(androidx.compose.foundation.layout.a.t(qVar3, f6), 6, dVar11, 24), dVar11), aVar12.f5179h, AbstractC0514p.f7286a), 1, C0518u.c(0.3f, j14), dVar11), false, null, null, aVar, 7);
                H hE11 = AbstractC0790n.e(V.b.f3665h, false);
                i13 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N11 = c0127p.n();
                q qVarD11 = V.a.d(c0127p, qVarF11);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, hE11);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N11);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i13, c0127p, i13, c0809h);
                } else {
                    p046m0.a.h(i13, c0127p, i13, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD11);
                if (z3) {
                    c0621fN0 = F();
                } else {
                    c0621fN0 = p000a.a.n0();
                }
                AbstractC0078n.a(c0621fN0, str14, androidx.compose.foundation.layout.a.t(nVar, 0.52f * f6), j14, c0127p, (i12 >> 12) & 112);
                c0127p.q(true);
                str3 = str14;
                f7 = f6;
                qVar4 = qVar15;
                z5 = true;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new D2.e() { // from class: V1.X
                    @Override // D2.e
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iZ = C0103d.Z(i4 | 1);
                        String str15 = str3;
                        p3.d.h(z3, aVar, qVar4, f7, z5, str15, (C0127p) obj, iZ, i5);
                        return p064q2.y.f10150a;
                    }
                };
            }
        }
        i6 |= 3072;
        f5 = f4;
        i9 = i6 | 24576;
        i10 = i5 & 32;
        if (i10 != 0) {
            if ((196608 & i4) == 0) {
                str2 = str;
                if (c0127p.g(str2)) {
                    i11 = 131072;
                } else {
                    i11 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i9 |= i11;
            }
            i12 = i9;
            if ((74899 & i12) == 74898) {
                nVar = V.n.f3688a;
                if (i14 != 0) {
                    qVar3 = nVar;
                } else {
                    qVar3 = qVar2;
                }
                if (i7 != 0) {
                    f6 = 40;
                } else {
                    f6 = f5;
                }
                if (i10 != 0) {
                    str2 = null;
                }
                String str15 = str2;
                W1.a aVar13 = (W1.a) c0127p.l(W1.c.f5208c);
                p086x.d dVar12 = p086x.e.f12236a;
                long j15 = C0518u.f7295d;
                q qVar16 = qVar3;
                q qVarF12 = androidx.compose.foundation.a.f(p013d1.S.d(androidx.compose.foundation.a.b(G2.a.n(p000a.a.z0(androidx.compose.foundation.layout.a.t(qVar3, f6), 6, dVar12, 24), dVar12), aVar13.f5179h, AbstractC0514p.f7286a), 1, C0518u.c(0.3f, j15), dVar12), false, null, null, aVar, 7);
                H hE12 = AbstractC0790n.e(V.b.f3665h, false);
                i13 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N12 = c0127p.n();
                q qVarD12 = V.a.d(c0127p, qVarF12);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, hE12);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N12);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i13, c0127p, i13, c0809h);
                } else {
                    p046m0.a.h(i13, c0127p, i13, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD12);
                if (z3) {
                    c0621fN0 = F();
                } else {
                    c0621fN0 = p000a.a.n0();
                }
                AbstractC0078n.a(c0621fN0, str15, androidx.compose.foundation.layout.a.t(nVar, 0.52f * f6), j15, c0127p, (i12 >> 12) & 112);
                c0127p.q(true);
                str3 = str15;
                f7 = f6;
                qVar4 = qVar16;
                z5 = true;
            } else {
                nVar = V.n.f3688a;
                if (i14 != 0) {
                    qVar3 = nVar;
                } else {
                    qVar3 = qVar2;
                }
                if (i7 != 0) {
                    f6 = 40;
                } else {
                    f6 = f5;
                }
                if (i10 != 0) {
                    str2 = null;
                }
                String str16 = str2;
                W1.a aVar14 = (W1.a) c0127p.l(W1.c.f5208c);
                p086x.d dVar13 = p086x.e.f12236a;
                long j16 = C0518u.f7295d;
                q qVar17 = qVar3;
                q qVarF13 = androidx.compose.foundation.a.f(p013d1.S.d(androidx.compose.foundation.a.b(G2.a.n(p000a.a.z0(androidx.compose.foundation.layout.a.t(qVar3, f6), 6, dVar13, 24), dVar13), aVar14.f5179h, AbstractC0514p.f7286a), 1, C0518u.c(0.3f, j16), dVar13), false, null, null, aVar, 7);
                H hE13 = AbstractC0790n.e(V.b.f3665h, false);
                i13 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N13 = c0127p.n();
                q qVarD13 = V.a.d(c0127p, qVarF13);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, hE13);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N13);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i13, c0127p, i13, c0809h);
                } else {
                    p046m0.a.h(i13, c0127p, i13, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD13);
                if (z3) {
                    c0621fN0 = F();
                } else {
                    c0621fN0 = p000a.a.n0();
                }
                AbstractC0078n.a(c0621fN0, str16, androidx.compose.foundation.layout.a.t(nVar, 0.52f * f6), j16, c0127p, (i12 >> 12) & 112);
                c0127p.q(true);
                str3 = str16;
                f7 = f6;
                qVar4 = qVar17;
                z5 = true;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new D2.e() { // from class: V1.X
                    @Override // D2.e
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iZ = C0103d.Z(i4 | 1);
                        String str17 = str3;
                        p3.d.h(z3, aVar, qVar4, f7, z5, str17, (C0127p) obj, iZ, i5);
                        return p064q2.y.f10150a;
                    }
                };
            }
        }
        i9 = 221184 | i6;
        str2 = str;
        i12 = i9;
        if ((74899 & i12) == 74898) {
            nVar = V.n.f3688a;
            if (i14 != 0) {
                qVar3 = nVar;
            } else {
                qVar3 = qVar2;
            }
            if (i7 != 0) {
                f6 = 40;
            } else {
                f6 = f5;
            }
            if (i10 != 0) {
                str2 = null;
            }
            String str17 = str2;
            W1.a aVar15 = (W1.a) c0127p.l(W1.c.f5208c);
            p086x.d dVar14 = p086x.e.f12236a;
            long j17 = C0518u.f7295d;
            q qVar18 = qVar3;
            q qVarF14 = androidx.compose.foundation.a.f(p013d1.S.d(androidx.compose.foundation.a.b(G2.a.n(p000a.a.z0(androidx.compose.foundation.layout.a.t(qVar3, f6), 6, dVar14, 24), dVar14), aVar15.f5179h, AbstractC0514p.f7286a), 1, C0518u.c(0.3f, j17), dVar14), false, null, null, aVar, 7);
            H hE14 = AbstractC0790n.e(V.b.f3665h, false);
            i13 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N14 = c0127p.n();
            q qVarD14 = V.a.d(c0127p, qVarF14);
            InterfaceC0812k.f11355c.getClass();
            c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, hE14);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N14);
            c0809h = C0811j.f11352g;
            if (c0127p.f2058O) {
                p046m0.a.h(i13, c0127p, i13, c0809h);
            } else {
                p046m0.a.h(i13, c0127p, i13, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD14);
            if (z3) {
                c0621fN0 = F();
            } else {
                c0621fN0 = p000a.a.n0();
            }
            AbstractC0078n.a(c0621fN0, str17, androidx.compose.foundation.layout.a.t(nVar, 0.52f * f6), j17, c0127p, (i12 >> 12) & 112);
            c0127p.q(true);
            str3 = str17;
            f7 = f6;
            qVar4 = qVar18;
            z5 = true;
        } else {
            nVar = V.n.f3688a;
            if (i14 != 0) {
                qVar3 = nVar;
            } else {
                qVar3 = qVar2;
            }
            if (i7 != 0) {
                f6 = 40;
            } else {
                f6 = f5;
            }
            if (i10 != 0) {
                str2 = null;
            }
            String str18 = str2;
            W1.a aVar16 = (W1.a) c0127p.l(W1.c.f5208c);
            p086x.d dVar15 = p086x.e.f12236a;
            long j18 = C0518u.f7295d;
            q qVar19 = qVar3;
            q qVarF15 = androidx.compose.foundation.a.f(p013d1.S.d(androidx.compose.foundation.a.b(G2.a.n(p000a.a.z0(androidx.compose.foundation.layout.a.t(qVar3, f6), 6, dVar15, 24), dVar15), aVar16.f5179h, AbstractC0514p.f7286a), 1, C0518u.c(0.3f, j18), dVar15), false, null, null, aVar, 7);
            H hE15 = AbstractC0790n.e(V.b.f3665h, false);
            i13 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N15 = c0127p.n();
            q qVarD15 = V.a.d(c0127p, qVarF15);
            InterfaceC0812k.f11355c.getClass();
            c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, hE15);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N15);
            c0809h = C0811j.f11352g;
            if (c0127p.f2058O) {
                p046m0.a.h(i13, c0127p, i13, c0809h);
            } else {
                p046m0.a.h(i13, c0127p, i13, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD15);
            if (z3) {
                c0621fN0 = F();
            } else {
                c0621fN0 = p000a.a.n0();
            }
            AbstractC0078n.a(c0621fN0, str18, androidx.compose.foundation.layout.a.t(nVar, 0.52f * f6), j18, c0127p, (i12 >> 12) & 112);
            c0127p.q(true);
            str3 = str18;
            f7 = f6;
            qVar4 = qVar19;
            z5 = true;
        }
        c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new D2.e() { // from class: V1.X
                @Override // D2.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = C0103d.Z(i4 | 1);
                    String str19 = str3;
                    p3.d.h(z3, aVar, qVar4, f7, z5, str19, (C0127p) obj, iZ, i5);
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    public static final void i(UserPlaylist userPlaylist, j4 j4Var, S2 s3, q qVar, float f4, C0127p c0127p, int i4) {
        int i5;
        boolean z3;
        D2.a aVar;
        q qVar2;
        E2.l.e("playlist", userPlaylist);
        E2.l.e("state", j4Var);
        E2.l.e("vm", s3);
        c0127p.X(-1350717325);
        if ((i4 & 6) == 0) {
            i5 = ((i4 & 8) == 0 ? c0127p.g(userPlaylist) : c0127p.i(userPlaylist) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= (i4 & 64) == 0 ? c0127p.g(j4Var) : c0127p.i(j4Var) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= (i4 & 512) == 0 ? c0127p.g(s3) : c0127p.i(s3) ? 256 : 128;
        }
        int i6 = i5 | 3072;
        if ((i4 & 24576) == 0) {
            i6 |= c0127p.d(f4) ? 16384 : 8192;
        }
        if ((i6 & 9363) == 9362 && c0127p.C()) {
            c0127p.Q();
            qVar2 = qVar;
        } else {
            V.n nVar = V.n.f3688a;
            List<String> trackIds = userPlaylist.getTrackIds();
            boolean z4 = trackIds.contains(j4Var.E) && j4Var.f4679F;
            String name = userPlaylist.getName();
            String description = userPlaylist.getDescription();
            String artStyle = userPlaylist.getArtStyle();
            String paletteKey = userPlaylist.getPaletteKey();
            String str = userPlaylist.getTrackIds().size() + " " + (userPlaylist.getTrackIds().size() == 1 ? "track" : "tracks");
            c0127p.V(603521826);
            boolean zIsEmpty = trackIds.isEmpty();
            W w3 = C0119l.f2024a;
            if (zIsEmpty) {
                z3 = false;
                aVar = null;
            } else {
                c0127p.V(603522590);
                boolean zI = ((i6 & 896) == 256 || ((i6 & 512) != 0 && c0127p.i(s3))) | c0127p.i(trackIds);
                Object objL = c0127p.L();
                if (zI || objL == w3) {
                    objL = new U(s3, trackIds, 2);
                    c0127p.f0(objL);
                }
                z3 = false;
                c0127p.q(false);
                aVar = (D2.a) objL;
            }
            c0127p.q(z3);
            c0127p.V(603519716);
            boolean z5 = ((i6 & 896) == 256 || ((i6 & 512) != 0 && c0127p.i(s3))) | ((i6 & 14) == 4 || ((i6 & 8) != 0 && c0127p.i(userPlaylist)));
            Object objL2 = c0127p.L();
            if (z5 || objL2 == w3) {
                objL2 = new V1.r(s3, userPlaylist, 1);
                c0127p.f0(objL2);
            }
            c0127p.q(false);
            g(name, description, artStyle, paletteKey, nVar, null, "YOURS", str, f4, (D2.a) objL2, aVar, z4, false, c0127p, ((i6 << 3) & 57344) | 1572864 | ((i6 << 12) & 234881024), 0, 4128);
            qVar2 = nVar;
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new V(userPlaylist, j4Var, s3, qVar2, f4, i4, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0257  */
    /* JADX WARN: Code duplicated, block: B:103:0x027b  */
    /* JADX WARN: Code duplicated, block: B:104:0x0281  */
    /* JADX WARN: Code duplicated, block: B:107:0x0295  */
    /* JADX WARN: Code duplicated, block: B:109:0x029b  */
    /* JADX WARN: Code duplicated, block: B:114:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0088  */
    /* JADX WARN: Code duplicated, block: B:51:0x008b  */
    /* JADX WARN: Code duplicated, block: B:55:0x0097  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00be  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00de  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:85:0x0105  */
    /* JADX WARN: Code duplicated, block: B:88:0x0188  */
    /* JADX WARN: Code duplicated, block: B:89:0x018c  */
    /* JADX WARN: Code duplicated, block: B:92:0x019f  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:97:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:98:0x01e9  */
    public static final void j(final UserProfile userProfile, final S2 s3, final float f4, q qVar, boolean z3, final long j4, C0127p c0127p, final int i4, final int i5) {
        int i6;
        q qVar2;
        int i7;
        boolean z4;
        int i8;
        int i9;
        V.n nVar;
        W1.b bVar;
        String themeKey;
        String strProfileInitials;
        File fileAvatarFile;
        p086x.d dVar;
        long j5;
        File file;
        int i10;
        C0810i c0810i;
        C0809h c0809h;
        p086x.d dVar2;
        File file2;
        boolean z5;
        File file3;
        final q qVar3;
        final boolean z6;
        String strY;
        N1.b bVar2;
        String displayName;
        C0133s0 c0133s0U;
        int i11;
        E2.l.e("vm", s3);
        c0127p.X(166583681);
        if ((i4 & 6) == 0) {
            i6 = (c0127p.i(userProfile) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= c0127p.i(s3) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i6 |= c0127p.d(f4) ? 256 : 128;
        }
        int i12 = i5 & 8;
        if (i12 == 0) {
            if ((i4 & 3072) == 0) {
                qVar2 = qVar;
                i6 |= c0127p.g(qVar2) ? 2048 : 1024;
            }
            i7 = i5 & 16;
            if (i7 != 0) {
                if ((i4 & 24576) == 0) {
                    z4 = z3;
                    if (c0127p.h(z4)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i6 |= i8;
                }
                if ((196608 & i4) == 0) {
                    if (c0127p.f(j4)) {
                        i11 = 131072;
                    } else {
                        i11 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i6 |= i11;
                }
                if ((i6 & 74899) == 74898 || !c0127p.C()) {
                    c0127p.S();
                    i9 = i4 & 1;
                    nVar = V.n.f3688a;
                    if (i9 != 0 || c0127p.A()) {
                        if (i12 != 0) {
                            qVar2 = nVar;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        }
                    } else {
                        c0127p.Q();
                    }
                    q qVar4 = qVar2;
                    boolean z7 = z4;
                    c0127p.r();
                    bVar = (W1.b) c0127p.l(W1.c.f5209d);
                    if (userProfile != null || (themeKey = userProfile.getThemeKey()) == null) {
                        themeKey = "ember";
                    }
                    ProfileTheme profileTheme = ProfileKt.profileTheme(themeKey);
                    if (userProfile == null) {
                        strProfileInitials = "";
                    } else {
                        strProfileInitials = ProfileKt.profileInitials(userProfile.getDisplayName(), userProfile.getUsername());
                    }
                    if (userProfile != null || (z7 && !userProfile.getShowProfilePicture())) {
                        fileAvatarFile = null;
                    } else {
                        fileAvatarFile = s3.f4225k.avatarFile(userProfile.getAvatarFile());
                    }
                    q qVarT = androidx.compose.foundation.layout.a.t(qVar4, f4);
                    dVar = p086x.e.f12236a;
                    j5 = C0518u.f7295d;
                    file = fileAvatarFile;
                    q qVarD = p013d1.S.d(androidx.compose.foundation.a.a(G2.a.n(qVarT, dVar), new p009c0.C(p067r2.m.u(new C0518u(AbstractC0514p.d(profileTheme.getC1())), new C0518u(AbstractC0514p.d(profileTheme.getC2())), new C0518u(AbstractC0514p.d(profileTheme.getC3()))), null, 0L, 9187343241974906880L, 0)), 1, C0518u.c(0.28f, j5), dVar);
                    H hE = AbstractC0790n.e(V.b.f3665h, false);
                    i10 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
                    q qVarD2 = V.a.d(c0127p, qVarD);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, hE);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i10))) {
                        p046m0.a.h(i10, c0127p, i10, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD2);
                    if (userProfile == null) {
                        c0127p.V(-2111410810);
                        AbstractC0078n.a(E1.b.P(), null, androidx.compose.foundation.layout.a.t(nVar, 0.46f * f4), C0518u.c(0.9f, j5), c0127p, 3120);
                        c0127p.q(false);
                        z5 = false;
                        file2 = file;
                        dVar2 = dVar;
                    } else {
                        c0127p.V(-2111276332);
                        dVar2 = dVar;
                        file2 = file;
                        M.b(strProfileInitials, null, j5, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, J.b(bVar.f5198e, 0L, j4, y.f1775k, null, null, l.L(0.4d), 0L, null, null, 16777081), c0127p, RendererCapabilities.DECODER_SUPPORT_MASK, 3072, 57338);
                        z5 = false;
                        c0127p.q(false);
                    }
                    c0127p.V(-2007760080);
                    file3 = file2;
                    if (file3 != null) {
                        P1.h hVar = new P1.h((Context) c0127p.l(AndroidCompositionLocals_androidKt.f5871b));
                        hVar.f2813c = file3;
                        hVar.b(RendererCapabilities.DECODER_SUPPORT_MASK);
                        hVar.f2819i = R1.b.f3030a;
                        strY = B.j.y("avatar:", file3.getAbsolutePath());
                        if (strY != null) {
                            bVar2 = new N1.b(strY);
                        } else {
                            bVar2 = null;
                        }
                        hVar.f2815e = bVar2;
                        hVar.f2816f = B.j.y("avatar:", file3.getAbsolutePath());
                        P1.i iVarA = hVar.a();
                        if (userProfile != null || (displayName = userProfile.getDisplayName()) == null) {
                            displayName = "listener";
                        }
                        t.b(iVarA, "Profile picture of ".concat(displayName), G2.a.n(androidx.compose.foundation.layout.a.f5764c, dVar2), c0127p, 1572864);
                    }
                    c0127p.q(z5);
                    c0127p.q(true);
                    qVar3 = qVar4;
                    z6 = z7;
                } else {
                    c0127p.Q();
                    qVar3 = qVar2;
                    z6 = z4;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new D2.e() { // from class: V1.B3
                        @Override // D2.e
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iZ = C0103d.Z(i4 | 1);
                            long j6 = j4;
                            p3.d.j(userProfile, s3, f4, qVar3, z6, j6, (C0127p) obj, iZ, i5);
                            return p064q2.y.f10150a;
                        }
                    };
                }
            }
            i6 |= 24576;
            z4 = z3;
            if ((196608 & i4) == 0) {
                if (c0127p.f(j4)) {
                    i11 = 131072;
                } else {
                    i11 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i6 |= i11;
            }
            if ((i6 & 74899) == 74898) {
                c0127p.S();
                i9 = i4 & 1;
                nVar = V.n.f3688a;
                if (i9 != 0) {
                    if (i12 != 0) {
                        qVar2 = nVar;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                } else {
                    if (i12 != 0) {
                        qVar2 = nVar;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                }
                q qVar5 = qVar2;
                boolean z8 = z4;
                c0127p.r();
                bVar = (W1.b) c0127p.l(W1.c.f5209d);
                if (userProfile != null) {
                    themeKey = "ember";
                } else {
                    themeKey = "ember";
                }
                ProfileTheme profileTheme2 = ProfileKt.profileTheme(themeKey);
                if (userProfile == null) {
                    strProfileInitials = "";
                } else {
                    strProfileInitials = ProfileKt.profileInitials(userProfile.getDisplayName(), userProfile.getUsername());
                }
                if (userProfile != null) {
                    fileAvatarFile = null;
                } else {
                    fileAvatarFile = null;
                }
                q qVarT2 = androidx.compose.foundation.layout.a.t(qVar5, f4);
                dVar = p086x.e.f12236a;
                j5 = C0518u.f7295d;
                file = fileAvatarFile;
                q qVarD3 = p013d1.S.d(androidx.compose.foundation.a.a(G2.a.n(qVarT2, dVar), new p009c0.C(p067r2.m.u(new C0518u(AbstractC0514p.d(profileTheme2.getC1())), new C0518u(AbstractC0514p.d(profileTheme2.getC2())), new C0518u(AbstractC0514p.d(profileTheme2.getC3()))), null, 0L, 9187343241974906880L, 0)), 1, C0518u.c(0.28f, j5), dVar);
                H hE2 = AbstractC0790n.e(V.b.f3665h, false);
                i10 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                q qVarD4 = V.a.d(c0127p, qVarD3);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, hE2);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N2);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i10, c0127p, i10, c0809h);
                } else {
                    p046m0.a.h(i10, c0127p, i10, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD4);
                if (userProfile == null) {
                    c0127p.V(-2111410810);
                    AbstractC0078n.a(E1.b.P(), null, androidx.compose.foundation.layout.a.t(nVar, 0.46f * f4), C0518u.c(0.9f, j5), c0127p, 3120);
                    c0127p.q(false);
                    z5 = false;
                    file2 = file;
                    dVar2 = dVar;
                } else {
                    c0127p.V(-2111276332);
                    dVar2 = dVar;
                    file2 = file;
                    M.b(strProfileInitials, null, j5, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, J.b(bVar.f5198e, 0L, j4, y.f1775k, null, null, l.L(0.4d), 0L, null, null, 16777081), c0127p, RendererCapabilities.DECODER_SUPPORT_MASK, 3072, 57338);
                    z5 = false;
                    c0127p.q(false);
                }
                c0127p.V(-2007760080);
                file3 = file2;
                if (file3 != null) {
                    P1.h hVar2 = new P1.h((Context) c0127p.l(AndroidCompositionLocals_androidKt.f5871b));
                    hVar2.f2813c = file3;
                    hVar2.b(RendererCapabilities.DECODER_SUPPORT_MASK);
                    hVar2.f2819i = R1.b.f3030a;
                    strY = B.j.y("avatar:", file3.getAbsolutePath());
                    if (strY != null) {
                        bVar2 = new N1.b(strY);
                    } else {
                        bVar2 = null;
                    }
                    hVar2.f2815e = bVar2;
                    hVar2.f2816f = B.j.y("avatar:", file3.getAbsolutePath());
                    P1.i iVarA2 = hVar2.a();
                    if (userProfile != null) {
                        displayName = "listener";
                    } else {
                        displayName = "listener";
                    }
                    t.b(iVarA2, "Profile picture of ".concat(displayName), G2.a.n(androidx.compose.foundation.layout.a.f5764c, dVar2), c0127p, 1572864);
                }
                c0127p.q(z5);
                c0127p.q(true);
                qVar3 = qVar5;
                z6 = z8;
            } else {
                c0127p.S();
                i9 = i4 & 1;
                nVar = V.n.f3688a;
                if (i9 != 0) {
                    if (i12 != 0) {
                        qVar2 = nVar;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                } else {
                    if (i12 != 0) {
                        qVar2 = nVar;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                }
                q qVar6 = qVar2;
                boolean z9 = z4;
                c0127p.r();
                bVar = (W1.b) c0127p.l(W1.c.f5209d);
                if (userProfile != null) {
                    themeKey = "ember";
                } else {
                    themeKey = "ember";
                }
                ProfileTheme profileTheme3 = ProfileKt.profileTheme(themeKey);
                if (userProfile == null) {
                    strProfileInitials = "";
                } else {
                    strProfileInitials = ProfileKt.profileInitials(userProfile.getDisplayName(), userProfile.getUsername());
                }
                if (userProfile != null) {
                    fileAvatarFile = null;
                } else {
                    fileAvatarFile = null;
                }
                q qVarT3 = androidx.compose.foundation.layout.a.t(qVar6, f4);
                dVar = p086x.e.f12236a;
                j5 = C0518u.f7295d;
                file = fileAvatarFile;
                q qVarD5 = p013d1.S.d(androidx.compose.foundation.a.a(G2.a.n(qVarT3, dVar), new p009c0.C(p067r2.m.u(new C0518u(AbstractC0514p.d(profileTheme3.getC1())), new C0518u(AbstractC0514p.d(profileTheme3.getC2())), new C0518u(AbstractC0514p.d(profileTheme3.getC3()))), null, 0L, 9187343241974906880L, 0)), 1, C0518u.c(0.28f, j5), dVar);
                H hE3 = AbstractC0790n.e(V.b.f3665h, false);
                i10 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
                q qVarD6 = V.a.d(c0127p, qVarD5);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, hE3);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N3);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i10, c0127p, i10, c0809h);
                } else {
                    p046m0.a.h(i10, c0127p, i10, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD6);
                if (userProfile == null) {
                    c0127p.V(-2111410810);
                    AbstractC0078n.a(E1.b.P(), null, androidx.compose.foundation.layout.a.t(nVar, 0.46f * f4), C0518u.c(0.9f, j5), c0127p, 3120);
                    c0127p.q(false);
                    z5 = false;
                    file2 = file;
                    dVar2 = dVar;
                } else {
                    c0127p.V(-2111276332);
                    dVar2 = dVar;
                    file2 = file;
                    M.b(strProfileInitials, null, j5, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, J.b(bVar.f5198e, 0L, j4, y.f1775k, null, null, l.L(0.4d), 0L, null, null, 16777081), c0127p, RendererCapabilities.DECODER_SUPPORT_MASK, 3072, 57338);
                    z5 = false;
                    c0127p.q(false);
                }
                c0127p.V(-2007760080);
                file3 = file2;
                if (file3 != null) {
                    P1.h hVar3 = new P1.h((Context) c0127p.l(AndroidCompositionLocals_androidKt.f5871b));
                    hVar3.f2813c = file3;
                    hVar3.b(RendererCapabilities.DECODER_SUPPORT_MASK);
                    hVar3.f2819i = R1.b.f3030a;
                    strY = B.j.y("avatar:", file3.getAbsolutePath());
                    if (strY != null) {
                        bVar2 = new N1.b(strY);
                    } else {
                        bVar2 = null;
                    }
                    hVar3.f2815e = bVar2;
                    hVar3.f2816f = B.j.y("avatar:", file3.getAbsolutePath());
                    P1.i iVarA3 = hVar3.a();
                    if (userProfile != null) {
                        displayName = "listener";
                    } else {
                        displayName = "listener";
                    }
                    t.b(iVarA3, "Profile picture of ".concat(displayName), G2.a.n(androidx.compose.foundation.layout.a.f5764c, dVar2), c0127p, 1572864);
                }
                c0127p.q(z5);
                c0127p.q(true);
                qVar3 = qVar6;
                z6 = z9;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new D2.e() { // from class: V1.B3
                    @Override // D2.e
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iZ = C0103d.Z(i4 | 1);
                        long j6 = j4;
                        p3.d.j(userProfile, s3, f4, qVar3, z6, j6, (C0127p) obj, iZ, i5);
                        return p064q2.y.f10150a;
                    }
                };
            }
        }
        i6 |= 3072;
        qVar2 = qVar;
        i7 = i5 & 16;
        if (i7 != 0) {
            if ((i4 & 24576) == 0) {
                z4 = z3;
                if (c0127p.h(z4)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i6 |= i8;
            }
            if ((196608 & i4) == 0) {
                if (c0127p.f(j4)) {
                    i11 = 131072;
                } else {
                    i11 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i6 |= i11;
            }
            if ((i6 & 74899) == 74898) {
                c0127p.S();
                i9 = i4 & 1;
                nVar = V.n.f3688a;
                if (i9 != 0) {
                    if (i12 != 0) {
                        qVar2 = nVar;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                } else {
                    if (i12 != 0) {
                        qVar2 = nVar;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                }
                q qVar7 = qVar2;
                boolean z10 = z4;
                c0127p.r();
                bVar = (W1.b) c0127p.l(W1.c.f5209d);
                if (userProfile != null) {
                    themeKey = "ember";
                } else {
                    themeKey = "ember";
                }
                ProfileTheme profileTheme4 = ProfileKt.profileTheme(themeKey);
                if (userProfile == null) {
                    strProfileInitials = "";
                } else {
                    strProfileInitials = ProfileKt.profileInitials(userProfile.getDisplayName(), userProfile.getUsername());
                }
                if (userProfile != null) {
                    fileAvatarFile = null;
                } else {
                    fileAvatarFile = null;
                }
                q qVarT4 = androidx.compose.foundation.layout.a.t(qVar7, f4);
                dVar = p086x.e.f12236a;
                j5 = C0518u.f7295d;
                file = fileAvatarFile;
                q qVarD7 = p013d1.S.d(androidx.compose.foundation.a.a(G2.a.n(qVarT4, dVar), new p009c0.C(p067r2.m.u(new C0518u(AbstractC0514p.d(profileTheme4.getC1())), new C0518u(AbstractC0514p.d(profileTheme4.getC2())), new C0518u(AbstractC0514p.d(profileTheme4.getC3()))), null, 0L, 9187343241974906880L, 0)), 1, C0518u.c(0.28f, j5), dVar);
                H hE4 = AbstractC0790n.e(V.b.f3665h, false);
                i10 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N4 = c0127p.n();
                q qVarD8 = V.a.d(c0127p, qVarD7);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, hE4);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N4);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i10, c0127p, i10, c0809h);
                } else {
                    p046m0.a.h(i10, c0127p, i10, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD8);
                if (userProfile == null) {
                    c0127p.V(-2111410810);
                    AbstractC0078n.a(E1.b.P(), null, androidx.compose.foundation.layout.a.t(nVar, 0.46f * f4), C0518u.c(0.9f, j5), c0127p, 3120);
                    c0127p.q(false);
                    z5 = false;
                    file2 = file;
                    dVar2 = dVar;
                } else {
                    c0127p.V(-2111276332);
                    dVar2 = dVar;
                    file2 = file;
                    M.b(strProfileInitials, null, j5, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, J.b(bVar.f5198e, 0L, j4, y.f1775k, null, null, l.L(0.4d), 0L, null, null, 16777081), c0127p, RendererCapabilities.DECODER_SUPPORT_MASK, 3072, 57338);
                    z5 = false;
                    c0127p.q(false);
                }
                c0127p.V(-2007760080);
                file3 = file2;
                if (file3 != null) {
                    P1.h hVar4 = new P1.h((Context) c0127p.l(AndroidCompositionLocals_androidKt.f5871b));
                    hVar4.f2813c = file3;
                    hVar4.b(RendererCapabilities.DECODER_SUPPORT_MASK);
                    hVar4.f2819i = R1.b.f3030a;
                    strY = B.j.y("avatar:", file3.getAbsolutePath());
                    if (strY != null) {
                        bVar2 = new N1.b(strY);
                    } else {
                        bVar2 = null;
                    }
                    hVar4.f2815e = bVar2;
                    hVar4.f2816f = B.j.y("avatar:", file3.getAbsolutePath());
                    P1.i iVarA4 = hVar4.a();
                    if (userProfile != null) {
                        displayName = "listener";
                    } else {
                        displayName = "listener";
                    }
                    t.b(iVarA4, "Profile picture of ".concat(displayName), G2.a.n(androidx.compose.foundation.layout.a.f5764c, dVar2), c0127p, 1572864);
                }
                c0127p.q(z5);
                c0127p.q(true);
                qVar3 = qVar7;
                z6 = z10;
            } else {
                c0127p.S();
                i9 = i4 & 1;
                nVar = V.n.f3688a;
                if (i9 != 0) {
                    if (i12 != 0) {
                        qVar2 = nVar;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                } else {
                    if (i12 != 0) {
                        qVar2 = nVar;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                }
                q qVar8 = qVar2;
                boolean z11 = z4;
                c0127p.r();
                bVar = (W1.b) c0127p.l(W1.c.f5209d);
                if (userProfile != null) {
                    themeKey = "ember";
                } else {
                    themeKey = "ember";
                }
                ProfileTheme profileTheme5 = ProfileKt.profileTheme(themeKey);
                if (userProfile == null) {
                    strProfileInitials = "";
                } else {
                    strProfileInitials = ProfileKt.profileInitials(userProfile.getDisplayName(), userProfile.getUsername());
                }
                if (userProfile != null) {
                    fileAvatarFile = null;
                } else {
                    fileAvatarFile = null;
                }
                q qVarT5 = androidx.compose.foundation.layout.a.t(qVar8, f4);
                dVar = p086x.e.f12236a;
                j5 = C0518u.f7295d;
                file = fileAvatarFile;
                q qVarD9 = p013d1.S.d(androidx.compose.foundation.a.a(G2.a.n(qVarT5, dVar), new p009c0.C(p067r2.m.u(new C0518u(AbstractC0514p.d(profileTheme5.getC1())), new C0518u(AbstractC0514p.d(profileTheme5.getC2())), new C0518u(AbstractC0514p.d(profileTheme5.getC3()))), null, 0L, 9187343241974906880L, 0)), 1, C0518u.c(0.28f, j5), dVar);
                H hE5 = AbstractC0790n.e(V.b.f3665h, false);
                i10 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N5 = c0127p.n();
                q qVarD10 = V.a.d(c0127p, qVarD9);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, hE5);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N5);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i10, c0127p, i10, c0809h);
                } else {
                    p046m0.a.h(i10, c0127p, i10, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD10);
                if (userProfile == null) {
                    c0127p.V(-2111410810);
                    AbstractC0078n.a(E1.b.P(), null, androidx.compose.foundation.layout.a.t(nVar, 0.46f * f4), C0518u.c(0.9f, j5), c0127p, 3120);
                    c0127p.q(false);
                    z5 = false;
                    file2 = file;
                    dVar2 = dVar;
                } else {
                    c0127p.V(-2111276332);
                    dVar2 = dVar;
                    file2 = file;
                    M.b(strProfileInitials, null, j5, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, J.b(bVar.f5198e, 0L, j4, y.f1775k, null, null, l.L(0.4d), 0L, null, null, 16777081), c0127p, RendererCapabilities.DECODER_SUPPORT_MASK, 3072, 57338);
                    z5 = false;
                    c0127p.q(false);
                }
                c0127p.V(-2007760080);
                file3 = file2;
                if (file3 != null) {
                    P1.h hVar5 = new P1.h((Context) c0127p.l(AndroidCompositionLocals_androidKt.f5871b));
                    hVar5.f2813c = file3;
                    hVar5.b(RendererCapabilities.DECODER_SUPPORT_MASK);
                    hVar5.f2819i = R1.b.f3030a;
                    strY = B.j.y("avatar:", file3.getAbsolutePath());
                    if (strY != null) {
                        bVar2 = new N1.b(strY);
                    } else {
                        bVar2 = null;
                    }
                    hVar5.f2815e = bVar2;
                    hVar5.f2816f = B.j.y("avatar:", file3.getAbsolutePath());
                    P1.i iVarA5 = hVar5.a();
                    if (userProfile != null) {
                        displayName = "listener";
                    } else {
                        displayName = "listener";
                    }
                    t.b(iVarA5, "Profile picture of ".concat(displayName), G2.a.n(androidx.compose.foundation.layout.a.f5764c, dVar2), c0127p, 1572864);
                }
                c0127p.q(z5);
                c0127p.q(true);
                qVar3 = qVar8;
                z6 = z11;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new D2.e() { // from class: V1.B3
                    @Override // D2.e
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iZ = C0103d.Z(i4 | 1);
                        long j6 = j4;
                        p3.d.j(userProfile, s3, f4, qVar3, z6, j6, (C0127p) obj, iZ, i5);
                        return p064q2.y.f10150a;
                    }
                };
            }
        }
        i6 |= 24576;
        z4 = z3;
        if ((196608 & i4) == 0) {
            if (c0127p.f(j4)) {
                i11 = 131072;
            } else {
                i11 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            i6 |= i11;
        }
        if ((i6 & 74899) == 74898) {
            c0127p.S();
            i9 = i4 & 1;
            nVar = V.n.f3688a;
            if (i9 != 0) {
                if (i12 != 0) {
                    qVar2 = nVar;
                }
                if (i7 != 0) {
                    z4 = true;
                }
            } else {
                if (i12 != 0) {
                    qVar2 = nVar;
                }
                if (i7 != 0) {
                    z4 = true;
                }
            }
            q qVar9 = qVar2;
            boolean z12 = z4;
            c0127p.r();
            bVar = (W1.b) c0127p.l(W1.c.f5209d);
            if (userProfile != null) {
                themeKey = "ember";
            } else {
                themeKey = "ember";
            }
            ProfileTheme profileTheme6 = ProfileKt.profileTheme(themeKey);
            if (userProfile == null) {
                strProfileInitials = "";
            } else {
                strProfileInitials = ProfileKt.profileInitials(userProfile.getDisplayName(), userProfile.getUsername());
            }
            if (userProfile != null) {
                fileAvatarFile = null;
            } else {
                fileAvatarFile = null;
            }
            q qVarT6 = androidx.compose.foundation.layout.a.t(qVar9, f4);
            dVar = p086x.e.f12236a;
            j5 = C0518u.f7295d;
            file = fileAvatarFile;
            q qVarD11 = p013d1.S.d(androidx.compose.foundation.a.a(G2.a.n(qVarT6, dVar), new p009c0.C(p067r2.m.u(new C0518u(AbstractC0514p.d(profileTheme6.getC1())), new C0518u(AbstractC0514p.d(profileTheme6.getC2())), new C0518u(AbstractC0514p.d(profileTheme6.getC3()))), null, 0L, 9187343241974906880L, 0)), 1, C0518u.c(0.28f, j5), dVar);
            H hE6 = AbstractC0790n.e(V.b.f3665h, false);
            i10 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N6 = c0127p.n();
            q qVarD12 = V.a.d(c0127p, qVarD11);
            InterfaceC0812k.f11355c.getClass();
            c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, hE6);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N6);
            c0809h = C0811j.f11352g;
            if (c0127p.f2058O) {
                p046m0.a.h(i10, c0127p, i10, c0809h);
            } else {
                p046m0.a.h(i10, c0127p, i10, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD12);
            if (userProfile == null) {
                c0127p.V(-2111410810);
                AbstractC0078n.a(E1.b.P(), null, androidx.compose.foundation.layout.a.t(nVar, 0.46f * f4), C0518u.c(0.9f, j5), c0127p, 3120);
                c0127p.q(false);
                z5 = false;
                file2 = file;
                dVar2 = dVar;
            } else {
                c0127p.V(-2111276332);
                dVar2 = dVar;
                file2 = file;
                M.b(strProfileInitials, null, j5, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, J.b(bVar.f5198e, 0L, j4, y.f1775k, null, null, l.L(0.4d), 0L, null, null, 16777081), c0127p, RendererCapabilities.DECODER_SUPPORT_MASK, 3072, 57338);
                z5 = false;
                c0127p.q(false);
            }
            c0127p.V(-2007760080);
            file3 = file2;
            if (file3 != null) {
                P1.h hVar6 = new P1.h((Context) c0127p.l(AndroidCompositionLocals_androidKt.f5871b));
                hVar6.f2813c = file3;
                hVar6.b(RendererCapabilities.DECODER_SUPPORT_MASK);
                hVar6.f2819i = R1.b.f3030a;
                strY = B.j.y("avatar:", file3.getAbsolutePath());
                if (strY != null) {
                    bVar2 = new N1.b(strY);
                } else {
                    bVar2 = null;
                }
                hVar6.f2815e = bVar2;
                hVar6.f2816f = B.j.y("avatar:", file3.getAbsolutePath());
                P1.i iVarA6 = hVar6.a();
                if (userProfile != null) {
                    displayName = "listener";
                } else {
                    displayName = "listener";
                }
                t.b(iVarA6, "Profile picture of ".concat(displayName), G2.a.n(androidx.compose.foundation.layout.a.f5764c, dVar2), c0127p, 1572864);
            }
            c0127p.q(z5);
            c0127p.q(true);
            qVar3 = qVar9;
            z6 = z12;
        } else {
            c0127p.S();
            i9 = i4 & 1;
            nVar = V.n.f3688a;
            if (i9 != 0) {
                if (i12 != 0) {
                    qVar2 = nVar;
                }
                if (i7 != 0) {
                    z4 = true;
                }
            } else {
                if (i12 != 0) {
                    qVar2 = nVar;
                }
                if (i7 != 0) {
                    z4 = true;
                }
            }
            q qVar10 = qVar2;
            boolean z13 = z4;
            c0127p.r();
            bVar = (W1.b) c0127p.l(W1.c.f5209d);
            if (userProfile != null) {
                themeKey = "ember";
            } else {
                themeKey = "ember";
            }
            ProfileTheme profileTheme7 = ProfileKt.profileTheme(themeKey);
            if (userProfile == null) {
                strProfileInitials = "";
            } else {
                strProfileInitials = ProfileKt.profileInitials(userProfile.getDisplayName(), userProfile.getUsername());
            }
            if (userProfile != null) {
                fileAvatarFile = null;
            } else {
                fileAvatarFile = null;
            }
            q qVarT7 = androidx.compose.foundation.layout.a.t(qVar10, f4);
            dVar = p086x.e.f12236a;
            j5 = C0518u.f7295d;
            file = fileAvatarFile;
            q qVarD13 = p013d1.S.d(androidx.compose.foundation.a.a(G2.a.n(qVarT7, dVar), new p009c0.C(p067r2.m.u(new C0518u(AbstractC0514p.d(profileTheme7.getC1())), new C0518u(AbstractC0514p.d(profileTheme7.getC2())), new C0518u(AbstractC0514p.d(profileTheme7.getC3()))), null, 0L, 9187343241974906880L, 0)), 1, C0518u.c(0.28f, j5), dVar);
            H hE7 = AbstractC0790n.e(V.b.f3665h, false);
            i10 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N7 = c0127p.n();
            q qVarD14 = V.a.d(c0127p, qVarD13);
            InterfaceC0812k.f11355c.getClass();
            c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, hE7);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N7);
            c0809h = C0811j.f11352g;
            if (c0127p.f2058O) {
                p046m0.a.h(i10, c0127p, i10, c0809h);
            } else {
                p046m0.a.h(i10, c0127p, i10, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD14);
            if (userProfile == null) {
                c0127p.V(-2111410810);
                AbstractC0078n.a(E1.b.P(), null, androidx.compose.foundation.layout.a.t(nVar, 0.46f * f4), C0518u.c(0.9f, j5), c0127p, 3120);
                c0127p.q(false);
                z5 = false;
                file2 = file;
                dVar2 = dVar;
            } else {
                c0127p.V(-2111276332);
                dVar2 = dVar;
                file2 = file;
                M.b(strProfileInitials, null, j5, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, J.b(bVar.f5198e, 0L, j4, y.f1775k, null, null, l.L(0.4d), 0L, null, null, 16777081), c0127p, RendererCapabilities.DECODER_SUPPORT_MASK, 3072, 57338);
                z5 = false;
                c0127p.q(false);
            }
            c0127p.V(-2007760080);
            file3 = file2;
            if (file3 != null) {
                P1.h hVar7 = new P1.h((Context) c0127p.l(AndroidCompositionLocals_androidKt.f5871b));
                hVar7.f2813c = file3;
                hVar7.b(RendererCapabilities.DECODER_SUPPORT_MASK);
                hVar7.f2819i = R1.b.f3030a;
                strY = B.j.y("avatar:", file3.getAbsolutePath());
                if (strY != null) {
                    bVar2 = new N1.b(strY);
                } else {
                    bVar2 = null;
                }
                hVar7.f2815e = bVar2;
                hVar7.f2816f = B.j.y("avatar:", file3.getAbsolutePath());
                P1.i iVarA7 = hVar7.a();
                if (userProfile != null) {
                    displayName = "listener";
                } else {
                    displayName = "listener";
                }
                t.b(iVarA7, "Profile picture of ".concat(displayName), G2.a.n(androidx.compose.foundation.layout.a.f5764c, dVar2), c0127p, 1572864);
            }
            c0127p.q(z5);
            c0127p.q(true);
            qVar3 = qVar10;
            z6 = z13;
        }
        c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new D2.e() { // from class: V1.B3
                @Override // D2.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = C0103d.Z(i4 | 1);
                    long j6 = j4;
                    p3.d.j(userProfile, s3, f4, qVar3, z6, j6, (C0127p) obj, iZ, i5);
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    public static final void k(InterfaceC0030n interfaceC0030n, boolean z3, O0.f fVar, boolean z4, long j4, q qVar, C0127p c0127p, int i4) {
        int i5;
        int i6;
        long j5;
        boolean z5;
        long j6;
        c0127p.X(-843755800);
        if ((i4 & 6) == 0) {
            i5 = ((i4 & 8) == 0 ? c0127p.g(interfaceC0030n) : c0127p.i(interfaceC0030n) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.h(z3) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.g(fVar) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= c0127p.h(z4) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= 8192;
        }
        if ((196608 & i4) == 0) {
            i5 |= c0127p.g(qVar) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((74899 & i5) == 74898 && c0127p.C()) {
            c0127p.Q();
            j6 = j4;
        } else {
            c0127p.S();
            if ((i4 & 1) == 0 || c0127p.A()) {
                i6 = i5 & (-57345);
                j5 = 9205357640488583168L;
            } else {
                c0127p.Q();
                i6 = i5 & (-57345);
                j5 = j4;
            }
            c0127p.r();
            O0.f fVar2 = O0.f.f2693e;
            O0.f fVar3 = O0.f.f2692d;
            if (z3) {
                float f4 = E.f365a;
                z5 = (fVar == fVar3 && !z4) || (fVar == fVar2 && z4);
            } else {
                float f5 = E.f365a;
                z5 = !((fVar == fVar3 && !z4) || (fVar == fVar2 && z4));
            }
            V.f fVar4 = z5 ? V.a.f3657b : V.a.f3656a;
            int i7 = i6 & 14;
            boolean zH = ((i6 & 112) == 32) | (i7 == 4 || ((i6 & 8) != 0 && c0127p.i(interfaceC0030n))) | c0127p.h(z5);
            Object objL = c0127p.L();
            if (zH || objL == C0119l.f2024a) {
                objL = new C0022f(interfaceC0030n, z3, z5);
                c0127p.f0(objL);
            }
            e(interfaceC0030n, fVar4, R.f.b(280174801, new C0020d((N0) c0127p.l(AbstractC0871f0.f11917q), j5, z5, B0.j.a(qVar, (D2.c) objL), interfaceC0030n), c0127p), c0127p, i7 | RendererCapabilities.DECODER_SUPPORT_MASK);
            j6 = j5;
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0021e(interfaceC0030n, z3, fVar, z4, j6, qVar, i4);
        }
    }

    public static final void l(q qVar, D2.a aVar, boolean z3, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(2111672474);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.g(qVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.i(aVar) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.h(z3) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && c0127p.C()) {
            c0127p.Q();
        } else {
            AbstractC0778b.b(c0127p, V.a.b(androidx.compose.foundation.layout.a.u(qVar, E.f365a, E.f366b), new C0026j(aVar, z3)));
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0023g(qVar, aVar, z3, i4);
        }
    }

    public static final long m(float f4, float f5) {
        return (((long) Float.floatToRawIntBits(f5)) & 4294967295L) | (Float.floatToRawIntBits(f4) << 32);
    }

    public static final void n(boolean z3, O0.f fVar, X x3, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(-1344558920);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.h(z3) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.g(fVar) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.i(x3) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && c0127p.C()) {
            c0127p.Q();
        } else {
            int i6 = i5 & 14;
            boolean zG = (i6 == 4) | c0127p.g(x3);
            Object objL = c0127p.L();
            Object obj = C0119l.f2024a;
            if (zG || objL == obj) {
                objL = new C.V(x3, z3);
                c0127p.f0(objL);
            }
            m0 m0Var = (m0) objL;
            boolean zI = c0127p.i(x3) | (i6 == 4);
            Object objL2 = c0127p.L();
            if (zI || objL2 == obj) {
                objL2 = new C.Y(x3, z3);
                c0127p.f0(objL2);
            }
            InterfaceC0030n interfaceC0030n = (InterfaceC0030n) objL2;
            boolean zF = I.f(x3.j().f2272b);
            V.n nVar = V.n.f3688a;
            boolean zI2 = c0127p.i(m0Var);
            Object objL3 = c0127p.L();
            if (zI2 || objL3 == obj) {
                objL3 = new C.Z(m0Var, null);
                c0127p.f0(objL3);
            }
            k(interfaceC0030n, z3, fVar, zF, 0L, w.a(nVar, m0Var, (D2.e) objL3), c0127p, (i5 << 3) & AnalyticsListener.EVENT_AUDIO_DECODER_INITIALIZED);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0023g(z3, fVar, x3, i4);
        }
    }

    public static final void o(final Track track, final ArrayList arrayList, final j4 j4Var, final S2 s3, q qVar, final Integer num, final String str, final boolean z3, final float f4, C0127p c0127p, final int i4) {
        int i5;
        final q qVar2;
        E2.l.e("track", track);
        E2.l.e("state", j4Var);
        E2.l.e("vm", s3);
        c0127p.X(1068680946);
        if ((i4 & 6) == 0) {
            i5 = ((i4 & 8) == 0 ? c0127p.g(track) : c0127p.i(track) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.i(arrayList) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= (i4 & 512) == 0 ? c0127p.g(j4Var) : c0127p.i(j4Var) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= (i4 & 4096) == 0 ? c0127p.g(s3) : c0127p.i(s3) ? 2048 : 1024;
        }
        int i6 = i5 | 24576;
        if ((196608 & i4) == 0) {
            i6 |= c0127p.g(num) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i4) == 0) {
            i6 |= c0127p.g(str) ? ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((12582912 & i4) == 0) {
            i6 |= c0127p.h(z3) ? 8388608 : 4194304;
        }
        if ((100663296 & i4) == 0) {
            i6 |= c0127p.d(f4) ? C.BUFFER_FLAG_NOT_DEPENDED_ON : 33554432;
        }
        if ((38347923 & i6) == 38347922 && c0127p.C()) {
            c0127p.Q();
            qVar2 = qVar;
        } else {
            V.n nVar = V.n.f3688a;
            W1.a aVar = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
            boolean z4 = E2.l.a(j4Var.E, track.getId()) && j4Var.f4679F;
            q qVarX = androidx.compose.foundation.layout.a.x(nVar, f4);
            c0127p.V(2075668368);
            boolean z5 = ((i6 & 7168) == 2048 || ((i6 & 4096) != 0 && c0127p.i(s3))) | ((i6 & 14) == 4 || ((i6 & 8) != 0 && c0127p.i(track)));
            Object objL = c0127p.L();
            if (z5 || objL == C0119l.f2024a) {
                objL = new P(s3, track, 0);
                c0127p.f0(objL);
            }
            c0127p.q(false);
            float f5 = 10;
            C0.l(androidx.compose.foundation.a.f(qVarX, false, null, null, (D2.a) objL, 7), 26, new Z(f5, f5, f5, f5), 7, 0.0f, R.f.b(-1059177919, new C0208a0(track, bVar, aVar, num, str, z4, z3, s3, arrayList), c0127p), c0127p, 200112, 16);
            qVar2 = nVar;
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new D2.e() { // from class: V1.Q
                @Override // D2.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = C0103d.Z(i4 | 1);
                    ArrayList arrayList2 = arrayList;
                    boolean z6 = z3;
                    float f6 = f4;
                    p3.d.o(track, arrayList2, j4Var, s3, qVar2, num, str, z6, f6, (C0127p) obj, iZ);
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    public static final boolean p(Y.e eVar, long j4) {
        if (!eVar.f3689d.f3701p) {
            return false;
        }
        C0820t c0820t = (C0820t) AbstractC0807f.v(eVar).f11148y.f2107c;
        if (!c0820t.f11372M.f3701p) {
            return false;
        }
        long j5 = c0820t.f10626f;
        long jA0 = c0820t.a0(0L);
        float fD = p005b0.c.d(jA0);
        float fE = p005b0.c.e(jA0);
        float f4 = ((int) (j5 >> 32)) + fD;
        float f5 = ((int) (j5 & 4294967295L)) + fE;
        float fD2 = p005b0.c.d(j4);
        if (fD > fD2 || fD2 > f4) {
            return false;
        }
        float fE2 = p005b0.c.e(j4);
        return fE <= fE2 && fE2 <= f5;
    }

    public static void q(int i4) {
        if (2 > i4 || i4 >= 37) {
            StringBuilder sbP = B.j.p("radix ", " was not in valid range ", i4);
            sbP.append(new K2.d(2, 36, 1));
            throw new IllegalArgumentException(sbP.toString());
        }
    }

    public static final double r(int i4, int i5, int i6, int i7, Q1.f fVar) {
        double d4 = ((double) i6) / ((double) i4);
        double d5 = ((double) i7) / ((double) i5);
        int iOrdinal = fVar.ordinal();
        if (iOrdinal == 0) {
            return Math.max(d4, d5);
        }
        if (iOrdinal == 1) {
            return Math.min(d4, d5);
        }
        throw new B1.c();
    }

    public static final boolean s(p005b0.d dVar, float f4, float f5) {
        return f4 <= dVar.f7064c && dVar.f7062a <= f4 && f5 <= dVar.f7065d && dVar.f7063b <= f5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0053, code lost:
    
        if (r(r9, r1, E2.l.a(r7, r2) ? r0.getWidth() : S1.e.d(r7.f2908a, r8), E2.l.a(r7, r2) ? r0.getHeight() : S1.e.d(r7.f2909b, r8), r8) == 1.0d) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap t(android.graphics.drawable.Drawable r5, android.graphics.Bitmap.Config r6, Q1.g r7, Q1.f r8, boolean r9) {
        /*
            boolean r0 = r5 instanceof android.graphics.drawable.BitmapDrawable
            if (r0 == 0) goto L56
            r0 = r5
            android.graphics.drawable.BitmapDrawable r0 = (android.graphics.drawable.BitmapDrawable) r0
            android.graphics.Bitmap r0 = r0.getBitmap()
            android.graphics.Bitmap$Config r1 = r0.getConfig()
            if (r6 == 0) goto L18
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.HARDWARE
            if (r6 != r2) goto L16
            goto L18
        L16:
            r2 = r6
            goto L1a
        L18:
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888
        L1a:
            if (r1 != r2) goto L56
            if (r9 == 0) goto L1f
            goto L55
        L1f:
            int r9 = r0.getWidth()
            int r1 = r0.getHeight()
            Q1.g r2 = Q1.g.f2907c
            boolean r3 = E2.l.a(r7, r2)
            if (r3 == 0) goto L34
            int r3 = r0.getWidth()
            goto L3a
        L34:
            android.support.v4.media.session.b r3 = r7.f2908a
            int r3 = S1.e.d(r3, r8)
        L3a:
            boolean r2 = E2.l.a(r7, r2)
            if (r2 == 0) goto L45
            int r2 = r0.getHeight()
            goto L4b
        L45:
            android.support.v4.media.session.b r2 = r7.f2909b
            int r2 = S1.e.d(r2, r8)
        L4b:
            double r1 = r(r9, r1, r3, r2, r8)
            r3 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r9 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r9 != 0) goto L56
        L55:
            return r0
        L56:
            android.graphics.drawable.Drawable r5 = r5.mutate()
            android.graphics.Bitmap$Config r9 = S1.e.f3160a
            boolean r9 = r5 instanceof android.graphics.drawable.BitmapDrawable
            r0 = 0
            if (r9 == 0) goto L65
            r1 = r5
            android.graphics.drawable.BitmapDrawable r1 = (android.graphics.drawable.BitmapDrawable) r1
            goto L66
        L65:
            r1 = r0
        L66:
            if (r1 == 0) goto L73
            android.graphics.Bitmap r1 = r1.getBitmap()
            if (r1 == 0) goto L73
            int r1 = r1.getWidth()
            goto L77
        L73:
            int r1 = r5.getIntrinsicWidth()
        L77:
            r2 = 512(0x200, float:7.17E-43)
            if (r1 <= 0) goto L7c
            goto L7d
        L7c:
            r1 = r2
        L7d:
            if (r9 == 0) goto L82
            r0 = r5
            android.graphics.drawable.BitmapDrawable r0 = (android.graphics.drawable.BitmapDrawable) r0
        L82:
            if (r0 == 0) goto L8f
            android.graphics.Bitmap r9 = r0.getBitmap()
            if (r9 == 0) goto L8f
            int r9 = r9.getHeight()
            goto L93
        L8f:
            int r9 = r5.getIntrinsicHeight()
        L93:
            if (r9 <= 0) goto L96
            r2 = r9
        L96:
            Q1.g r9 = Q1.g.f2907c
            boolean r0 = E2.l.a(r7, r9)
            if (r0 == 0) goto La0
            r0 = r1
            goto La6
        La0:
            android.support.v4.media.session.b r0 = r7.f2908a
            int r0 = S1.e.d(r0, r8)
        La6:
            boolean r9 = E2.l.a(r7, r9)
            if (r9 == 0) goto Lae
            r7 = r2
            goto Lb4
        Lae:
            android.support.v4.media.session.b r7 = r7.f2909b
            int r7 = S1.e.d(r7, r8)
        Lb4:
            double r7 = r(r1, r2, r0, r7, r8)
            double r0 = (double) r1
            double r0 = r0 * r7
            int r9 = G2.a.G(r0)
            double r0 = (double) r2
            double r7 = r7 * r0
            int r7 = G2.a.G(r7)
            if (r6 == 0) goto Lca
            android.graphics.Bitmap$Config r8 = android.graphics.Bitmap.Config.HARDWARE
            if (r6 != r8) goto Lcc
        Lca:
            android.graphics.Bitmap$Config r6 = android.graphics.Bitmap.Config.ARGB_8888
        Lcc:
            android.graphics.Bitmap r6 = android.graphics.Bitmap.createBitmap(r9, r7, r6)
            android.graphics.Rect r8 = r5.getBounds()
            int r0 = r8.left
            int r1 = r8.top
            int r2 = r8.right
            int r8 = r8.bottom
            r3 = 0
            r5.setBounds(r3, r3, r9, r7)
            android.graphics.Canvas r7 = new android.graphics.Canvas
            r7.<init>(r6)
            r5.draw(r7)
            r5.setBounds(r0, r1, r2, r8)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p3.d.t(android.graphics.drawable.Drawable, android.graphics.Bitmap$Config, Q1.g, Q1.f, boolean):android.graphics.Bitmap");
    }

    /* JADX DEBUG: Class process forced to load method for inline: e0.d.N(e0.d, long, long, long, int):void */
    /* JADX WARN: Code duplicated, block: B:11:0x0029  */
    public static final C0505g u(Z.d dVar, float f4) {
        p015e0.b bVar;
        int iCeil = ((int) Math.ceil(f4)) * 2;
        C0505g c0505gF = l.f10036a;
        C0501c c0501cA = l.f10037b;
        p015e0.b bVar2 = l.f10038c;
        if (c0505gF == null || c0501cA == null) {
            c0505gF = AbstractC0514p.f(iCeil, iCeil, 1);
            l.f10036a = c0505gF;
            c0501cA = AbstractC0514p.a(c0505gF);
            l.f10037b = c0501cA;
        } else {
            Bitmap bitmap = c0505gF.f7270a;
            if (iCeil > bitmap.getWidth() || iCeil > bitmap.getHeight()) {
                c0505gF = AbstractC0514p.f(iCeil, iCeil, 1);
                l.f10036a = c0505gF;
                c0501cA = AbstractC0514p.a(c0505gF);
                l.f10037b = c0501cA;
            }
        }
        C0505g c0505g = c0505gF;
        C0501c c0501c = c0501cA;
        if (bVar2 == null) {
            bVar = new p015e0.b();
            l.f10038c = bVar;
        } else {
            bVar = bVar2;
        }
        P0.k layoutDirection = dVar.f5356d.getLayoutDirection();
        Bitmap bitmap2 = c0505g.f7270a;
        long jM = m(bitmap2.getWidth(), bitmap2.getHeight());
        p015e0.a aVar = bVar.f7679d;
        P0.b bVar3 = aVar.f7675a;
        P0.k kVar = aVar.f7676b;
        p009c0.r rVar = aVar.f7677c;
        long j4 = aVar.f7678d;
        aVar.f7675a = dVar;
        aVar.f7676b = layoutDirection;
        aVar.f7677c = c0501c;
        aVar.f7678d = jM;
        c0501c.n();
        p015e0.b bVar4 = bVar;
        p015e0.d.N(bVar4, C0518u.f7293b, 0L, bVar.b(), 58);
        p015e0.d.N(bVar4, AbstractC0514p.d(4278190080L), 0L, m(f4, f4), 120);
        p015e0.b bVar5 = bVar;
        bVar5.h0(AbstractC0514p.d(4278190080L), f4, (120 & 4) != 0 ? bVar5.W() : p000a.a.P(f4, f4), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? p015e0.f.f7684b : null, null, 3);
        c0501c.l();
        aVar.f7675a = bVar3;
        aVar.f7676b = kVar;
        aVar.f7677c = rVar;
        aVar.f7678d = j4;
        return c0505g;
    }

    public static final boolean v(char c4, char c5, boolean z3) {
        if (c4 == c5) {
            return true;
        }
        if (!z3) {
            return false;
        }
        char upperCase = Character.toUpperCase(c4);
        char upperCase2 = Character.toUpperCase(c5);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static final boolean w(int i4, int i5) {
        return i4 == i5;
    }

    public static final float x(float f4) {
        float fIntBitsToFloat = Float.intBitsToFloat(((int) ((((long) Float.floatToRawIntBits(f4)) & 8589934591L) / ((long) 3))) + 709952852);
        float f5 = fIntBitsToFloat - ((fIntBitsToFloat - (f4 / (fIntBitsToFloat * fIntBitsToFloat))) * 0.33333334f);
        return f5 - ((f5 - (f4 / (f5 * f5))) * 0.33333334f);
    }

    public static B.b y(B.b bVar, P0.k kVar, J j4, P0.b bVar2, InterfaceC0094k interfaceC0094k) {
        if (bVar != null && kVar == bVar.f161a && E2.l.a(j4, bVar.f162b) && bVar2.a() == bVar.f163c.f2756d && interfaceC0094k == bVar.f164d) {
            return bVar;
        }
        B.b bVar3 = B.b.f160h;
        if (bVar3 != null && kVar == bVar3.f161a && E2.l.a(j4, bVar3.f162b) && bVar2.a() == bVar3.f163c.f2756d && interfaceC0094k == bVar3.f164d) {
            return bVar3;
        }
        B.b bVar4 = new B.b(kVar, O(j4, kVar), new P0.c(bVar2.a(), bVar2.p()), interfaceC0094k);
        B.b.f160h = bVar4;
        return bVar4;
    }

    public static final long z(long j4) {
        if (j4 != 9205357640488583168L) {
            return p000a.a.P(Float.intBitsToFloat((int) (j4 >> 32)) / 2.0f, Float.intBitsToFloat((int) (j4 & 4294967295L)) / 2.0f);
        }
        G2.a.L();
        throw null;
    }

    public int hashCode() {
        switch (this.f10021a) {
            case 28:
                return toString().hashCode();
            default:
                return super.hashCode();
        }
    }

    public String toString() {
        switch (this.f10021a) {
            case 28:
                String strB = E2.x.a(getClass()).b();
                E2.l.b(strB);
                return strB;
            default:
                return super.toString();
        }
    }
}
