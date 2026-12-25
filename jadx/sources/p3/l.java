package p3;

import D0.AbstractC0049h;
import D0.AbstractC0053l;
import D0.C0046e;
import D0.C0048g;
import D0.I;
import D0.J;
import E2.z;
import G.M;
import I0.y;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.C0133s0;
import J.C0146z;
import J.InterfaceC0102c0;
import J.InterfaceC0124n0;
import J.W;
import J.Y0;
import N2.o;
import T1.p;
import V.q;
import V1.C0;
import V1.C0207a;
import V1.C0232f;
import V1.C0236f3;
import V1.C0237g;
import V1.C0248i0;
import V1.C0261k3;
import V1.C0296s;
import V1.C3;
import V1.D3;
import V1.F0;
import V1.G0;
import V1.I0;
import V1.I3;
import V1.J0;
import V1.K0;
import V1.M0;
import V1.N0;
import V1.O;
import V1.O0;
import V1.S2;
import V1.d4;
import V1.j4;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC0425t;
import androidx.media3.common.C;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import androidx.media3.extractor.WavUtil;
import com.ar.music.app.data.Album;
import com.ar.music.app.data.Artist;
import com.ar.music.app.data.ModelsKt;
import com.ar.music.app.data.Palette;
import com.ar.music.app.data.ProfileKt;
import com.ar.music.app.data.ProfileTheme;
import com.ar.music.app.data.Track;
import com.ar.music.app.data.UserPlaylist;
import com.ar.music.app.data.UserProfile;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p008c.A;
import p008c.B;
import p009c0.AbstractC0514p;
import p009c0.C0501c;
import p009c0.C0505g;
import p009c0.C0518u;
import p009c0.S;
import p013d1.AbstractC0551d;
import p031i0.C0620e;
import p031i0.C0621f;
import p031i0.G;
import p067r2.t;
import p069s0.H;
import p072t.AbstractC0778b;
import p072t.AbstractC0785i;
import p072t.AbstractC0790n;
import p072t.AbstractC0796u;
import p072t.C0798w;
import p072t.Z;
import p072t.d0;
import p072t.e0;
import p072t.g0;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;
import p090y.AbstractC0931k;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static C0505g f10036a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static C0501c f10037b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static p015e0.b f10038c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static long f10039d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Method f10040e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static C0621f f10041f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static C0621f f10042g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static C0621f f10043h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static C0621f f10044i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static C0621f f10045j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static C0621f f10046k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static C0621f f10047l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static C0621f f10048m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static C0621f f10049n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f10050o = 66305;

    public static final int A(int i4, long j4) {
        return E1.b.C(i4, P0.a.j(j4), P0.a.h(j4));
    }

    public static final long B(int i4, int i5, int i6, int i7) {
        int i8 = i7 == Integer.MAX_VALUE ? i6 : i7;
        int iR = r(i8);
        int i9 = i5 == Integer.MAX_VALUE ? i4 : i5;
        int iR2 = r(i9);
        if (iR + iR2 > 31) {
            throw new IllegalArgumentException("Can't represent a width of " + i9 + " and height of " + i8 + " in Constraints");
        }
        int i10 = i5 + 1;
        int i11 = i10 & (~(i10 >> 31));
        int i12 = i7 + 1;
        int i13 = i12 & (~(i12 >> 31));
        int i14 = 0;
        if (iR2 != 13) {
            if (iR2 == 18) {
                i14 = 3;
            } else if (iR2 == 15) {
                i14 = 1;
            } else if (iR2 == 16) {
                i14 = 2;
            }
        }
        int i15 = (((i14 & 2) >> 1) * 3) + ((i14 & 1) << 1);
        return (((long) i11) << 33) | ((long) i14) | (((long) i4) << 2) | (((long) i6) << (i15 + 15)) | (((long) i13) << (i15 + 46));
    }

    public static final String C(Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    public static final C0621f D() {
        C0621f c0621f = f10041f;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.Add", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = G.f8411a;
        S s3 = new S(C0518u.f7293b);
        z zVar = new z(3, false);
        zVar.m(18.0f, 13.0f);
        zVar.j(-5.0f);
        zVar.r(5.0f);
        zVar.h(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        zVar.o(-1.0f, -0.45f, -1.0f, -1.0f);
        zVar.r(-5.0f);
        zVar.i(6.0f);
        zVar.h(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        zVar.o(0.45f, -1.0f, 1.0f, -1.0f);
        zVar.j(5.0f);
        zVar.q(6.0f);
        zVar.h(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        zVar.o(1.0f, 0.45f, 1.0f, 1.0f);
        zVar.r(5.0f);
        zVar.j(5.0f);
        zVar.h(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        zVar.o(-0.45f, 1.0f, -1.0f, 1.0f);
        zVar.f();
        C0620e.a(c0620e, zVar.f883d, s3);
        C0621f c0621fB = c0620e.b();
        f10041f = c0621fB;
        return c0621fB;
    }

    public static final C0621f E() {
        C0621f c0621f = f10043h;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.Favorite", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = G.f8411a;
        S s3 = new S(C0518u.f7293b);
        z zVarD = B.j.d(13.35f, 20.13f);
        zVarD.h(-0.76f, 0.69f, -1.93f, 0.69f, -2.69f, -0.01f);
        zVarD.l(-0.11f, -0.1f);
        zVarD.g(5.3f, 15.27f, 1.87f, 12.16f, 2.0f, 8.28f);
        zVarD.h(0.06f, -1.7f, 0.93f, -3.33f, 2.34f, -4.29f);
        zVarD.h(2.64f, -1.8f, 5.9f, -0.96f, 7.66f, 1.1f);
        zVarD.h(1.76f, -2.06f, 5.02f, -2.91f, 7.66f, -1.1f);
        zVarD.h(1.41f, 0.96f, 2.28f, 2.59f, 2.34f, 4.29f);
        zVarD.h(0.14f, 3.88f, -3.3f, 6.99f, -8.55f, 11.76f);
        zVarD.l(-0.1f, 0.09f);
        zVarD.f();
        C0620e.a(c0620e, zVarD.f883d, s3);
        C0621f c0621fB = c0620e.b();
        f10043h = c0621fB;
        return c0621fB;
    }

    public static final C0621f F() {
        C0621f c0621f = f10044i;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.KeyboardArrowDown", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = G.f8411a;
        S s3 = new S(C0518u.f7293b);
        z zVar = new z(3, false);
        zVar.m(8.12f, 9.29f);
        zVar.k(12.0f, 13.17f);
        zVar.l(3.88f, -3.88f);
        zVar.h(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        zVar.h(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        zVar.l(-4.59f, 4.59f);
        zVar.h(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        zVar.k(6.7f, 10.7f);
        zVar.h(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        zVar.h(0.39f, -0.38f, 1.03f, -0.39f, 1.42f, 0.0f);
        zVar.f();
        C0620e.a(c0620e, zVar.f883d, s3);
        C0621f c0621fB = c0620e.b();
        f10044i = c0621fB;
        return c0621fB;
    }

    public static final C0621f G() {
        C0621f c0621f = f10045j;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.MicNone", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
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
        zVarD.m(11.0f, 5.0f);
        zVarD.h(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        zVarD.o(1.0f, 0.45f, 1.0f, 1.0f);
        zVarD.r(6.0f);
        zVarD.h(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        zVarD.o(-1.0f, -0.45f, -1.0f, -1.0f);
        zVarD.k(11.0f, 5.0f);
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
        f10045j = c0621fB;
        return c0621fB;
    }

    public static int H(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return V0.a.e(obj);
        }
        try {
            return ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
        } catch (IllegalAccessException e4) {
            Log.e("IconCompat", "Unable to get icon resource", e4);
            return 0;
        } catch (NoSuchMethodException e5) {
            Log.e("IconCompat", "Unable to get icon resource", e5);
            return 0;
        } catch (InvocationTargetException e6) {
            Log.e("IconCompat", "Unable to get icon resource", e6);
            return 0;
        }
    }

    public static String I(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return V0.a.f(obj);
        }
        try {
            return (String) obj.getClass().getMethod("getResPackage", null).invoke(obj, null);
        } catch (IllegalAccessException e4) {
            Log.e("IconCompat", "Unable to get icon package", e4);
            return null;
        } catch (NoSuchMethodException e5) {
            Log.e("IconCompat", "Unable to get icon package", e5);
            return null;
        } catch (InvocationTargetException e6) {
            Log.e("IconCompat", "Unable to get icon package", e6);
            return null;
        }
    }

    public static long J(double d4) {
        android.support.v4.media.session.b.v("not a normal value", S(d4));
        int exponent = Math.getExponent(d4);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d4) & 4503599627370495L;
        return exponent == -1023 ? jDoubleToRawLongBits << 1 : jDoubleToRawLongBits | 4503599627370496L;
    }

    public static final C0621f K() {
        C0621f c0621f = f10048m;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.SkipNext", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = G.f8411a;
        S s3 = new S(C0518u.f7293b);
        z zVar = new z(3, false);
        zVar.m(7.58f, 16.89f);
        zVar.l(5.77f, -4.07f);
        zVar.h(0.56f, -0.4f, 0.56f, -1.24f, 0.0f, -1.63f);
        zVar.k(7.58f, 7.11f);
        zVar.g(6.91f, 6.65f, 6.0f, 7.12f, 6.0f, 7.93f);
        zVar.r(8.14f);
        zVar.h(0.0f, 0.81f, 0.91f, 1.28f, 1.58f, 0.82f);
        zVar.f();
        zVar.m(16.0f, 7.0f);
        zVar.r(10.0f);
        zVar.h(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        zVar.o(1.0f, -0.45f, 1.0f, -1.0f);
        zVar.q(7.0f);
        zVar.h(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        zVar.o(-1.0f, 0.45f, -1.0f, 1.0f);
        zVar.f();
        C0620e.a(c0620e, zVar.f883d, s3);
        C0621f c0621fB = c0620e.b();
        f10048m = c0621fB;
        return c0621fB;
    }

    public static final long L(double d4) {
        return W((float) d4, 4294967296L);
    }

    public static final long M(int i4) {
        return W(i4, 4294967296L);
    }

    public static int N(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return V0.a.k(obj);
        }
        try {
            return ((Integer) obj.getClass().getMethod("getType", null).invoke(obj, null)).intValue();
        } catch (IllegalAccessException e4) {
            Log.e("IconCompat", "Unable to get icon type " + obj, e4);
            return -1;
        } catch (NoSuchMethodException e5) {
            Log.e("IconCompat", "Unable to get icon type " + obj, e5);
            return -1;
        } catch (InvocationTargetException e6) {
            Log.e("IconCompat", "Unable to get icon type " + obj, e6);
            return -1;
        }
    }

    public static Uri O(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return V0.a.l(obj);
        }
        try {
            return (Uri) obj.getClass().getMethod("getUri", null).invoke(obj, null);
        } catch (IllegalAccessException e4) {
            Log.e("IconCompat", "Unable to get icon uri", e4);
            return null;
        } catch (NoSuchMethodException e5) {
            Log.e("IconCompat", "Unable to get icon uri", e5);
            return null;
        } catch (InvocationTargetException e6) {
            Log.e("IconCompat", "Unable to get icon uri", e6);
            return null;
        }
    }

    public static final C0621f P() {
        C0621f c0621f = f10049n;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.VolumeOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = G.f8411a;
        S s3 = new S(C0518u.f7293b);
        z zVarD = B.j.d(3.63f, 3.63f);
        zVarD.h(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        zVarD.k(7.29f, 8.7f);
        zVarD.k(7.0f, 9.0f);
        zVarD.k(4.0f, 9.0f);
        zVarD.h(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        zVarD.r(4.0f);
        zVarD.h(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        zVarD.j(3.0f);
        zVarD.l(3.29f, 3.29f);
        zVarD.h(0.63f, 0.63f, 1.71f, 0.18f, 1.71f, -0.71f);
        zVarD.r(-4.17f);
        zVarD.l(4.18f, 4.18f);
        zVarD.h(-0.49f, 0.37f, -1.02f, 0.68f, -1.6f, 0.91f);
        zVarD.h(-0.36f, 0.15f, -0.58f, 0.53f, -0.58f, 0.92f);
        zVarD.h(0.0f, 0.72f, 0.73f, 1.18f, 1.39f, 0.91f);
        zVarD.h(0.8f, -0.33f, 1.55f, -0.77f, 2.22f, -1.31f);
        zVarD.l(1.34f, 1.34f);
        zVarD.h(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        zVarD.h(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        zVarD.k(5.05f, 3.63f);
        zVarD.h(-0.39f, -0.39f, -1.02f, -0.39f, -1.42f, 0.0f);
        zVarD.f();
        zVarD.m(19.0f, 12.0f);
        zVarD.h(0.0f, 0.82f, -0.15f, 1.61f, -0.41f, 2.34f);
        zVarD.l(1.53f, 1.53f);
        zVarD.h(0.56f, -1.17f, 0.88f, -2.48f, 0.88f, -3.87f);
        zVarD.h(0.0f, -3.83f, -2.4f, -7.11f, -5.78f, -8.4f);
        zVarD.h(-0.59f, -0.23f, -1.22f, 0.23f, -1.22f, 0.86f);
        zVarD.r(0.19f);
        zVarD.h(0.0f, 0.38f, 0.25f, 0.71f, 0.61f, 0.85f);
        zVarD.g(17.18f, 6.54f, 19.0f, 9.06f, 19.0f, 12.0f);
        zVarD.f();
        zVarD.m(10.29f, 5.71f);
        zVarD.l(-0.17f, 0.17f);
        zVarD.k(12.0f, 7.76f);
        zVarD.k(12.0f, 6.41f);
        zVarD.h(0.0f, -0.89f, -1.08f, -1.33f, -1.71f, -0.7f);
        zVarD.f();
        zVarD.m(16.5f, 12.0f);
        zVarD.h(0.0f, -1.77f, -1.02f, -3.29f, -2.5f, -4.03f);
        zVarD.r(1.79f);
        zVarD.l(2.48f, 2.48f);
        zVarD.h(0.01f, -0.08f, 0.02f, -0.16f, 0.02f, -0.24f);
        zVarD.f();
        C0620e.a(c0620e, zVarD.f883d, s3);
        C0621f c0621fB = c0620e.b();
        f10049n = c0621fB;
        return c0621fB;
    }

    public static final boolean Q(C0048g c0048g) {
        int length = c0048g.f655a.length();
        List list = c0048g.f658d;
        if (list == null) {
            return false;
        }
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            C0046e c0046e = (C0046e) list.get(i4);
            if ((c0046e.f651a instanceof AbstractC0053l) && AbstractC0049h.c(0, length, c0046e.f652b, c0046e.f653c)) {
                return true;
            }
        }
        return false;
    }

    public static boolean R() {
        if (Build.VERSION.SDK_INT >= 29) {
            return C1.a.a();
        }
        try {
            if (f10040e == null) {
                f10039d = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f10040e = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f10040e.invoke(null, Long.valueOf(f10039d))).booleanValue();
        } catch (Exception e4) {
            if (!(e4 instanceof InvocationTargetException)) {
                Log.v("Trace", "Unable to call isTagEnabled via reflection", e4);
                return false;
            }
            Throwable cause = e4.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    public static boolean S(double d4) {
        return Math.getExponent(d4) <= 1023;
    }

    public static final boolean T(long j4, long j5) {
        int iJ = P0.a.j(j4);
        int iH = P0.a.h(j4);
        int i4 = (int) (j5 >> 32);
        if (iJ <= i4 && i4 <= iH) {
            int i5 = P0.a.i(j4);
            int iG = P0.a.g(j4);
            int i6 = (int) (j5 & 4294967295L);
            if (i5 <= i6 && i6 <= iG) {
                return true;
            }
        }
        return false;
    }

    public static final boolean U(long j4) {
        P0.n[] nVarArr = P0.m.f2775b;
        return (j4 & 1095216660480L) == 0;
    }

    public static final long V(int i4, long j4, int i5) {
        int iJ = P0.a.j(j4) + i4;
        if (iJ < 0) {
            iJ = 0;
        }
        int iH = P0.a.h(j4);
        if (iH != Integer.MAX_VALUE && (iH = iH + i4) < 0) {
            iH = 0;
        }
        int i6 = P0.a.i(j4) + i5;
        if (i6 < 0) {
            i6 = 0;
        }
        int iG = P0.a.g(j4);
        if (iG != Integer.MAX_VALUE) {
            int i7 = iG + i5;
            iG = i7 >= 0 ? i7 : 0;
        }
        return d(iJ, iH, i6, iG);
    }

    public static final long W(float f4, long j4) {
        long jFloatToIntBits = j4 | (((long) Float.floatToIntBits(f4)) & 4294967295L);
        P0.n[] nVarArr = P0.m.f2775b;
        return jFloatToIntBits;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v0 ??, still in use, count: 1, list:
          (r8v0 ?? I:java.lang.Object) from 0x004f: INVOKE (r12v0 ?? I:J.p), (r8v0 ?? I:java.lang.Object) VIRTUAL call: J.p.f0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public static final java.lang.Object Z(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v0 ??, still in use, count: 1, list:
          (r8v0 ?? I:java.lang.Object) from 0x004f: INVOKE (r12v0 ?? I:J.p), (r8v0 ?? I:java.lang.Object) VIRTUAL call: J.p.f0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r9v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    public static final void a(Album album, List list, long j4, j4 j4Var, S2 s3, C0127p c0127p, int i4) {
        int i5;
        int i6;
        c0127p.X(-1152454744);
        if ((i4 & 6) == 0) {
            i5 = ((i4 & 8) == 0 ? c0127p.g(album) : c0127p.i(album) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.i(list) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.f(j4) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= (i4 & 4096) == 0 ? c0127p.g(j4Var) : c0127p.i(j4Var) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= (i4 & 32768) == 0 ? c0127p.g(s3) : c0127p.i(s3) ? 16384 : 8192;
        }
        int i7 = i5;
        if ((i7 & 9363) == 9362 && c0127p.C()) {
            c0127p.Q();
        } else {
            boolean zContains = j4Var.f4699d.getSavedAlbumIds().contains(album.getId());
            if (list == null || !list.isEmpty()) {
                Iterator it = list.iterator();
                i6 = 0;
                while (it.hasNext()) {
                    if (j4Var.f4699d.getLikedTrackIds().contains(((Track) it.next()).getId()) && (i6 = i6 + 1) < 0) {
                        throw new ArithmeticException("Count overflow has happened.");
                    }
                }
            } else {
                i6 = 0;
            }
            boolean z3 = !list.isEmpty() && i6 == list.size();
            List<String> trackIds = album.getTrackIds();
            R.a aVarB = R.f.b(-399366112, new p(1, album), c0127p);
            String title = album.getTitle();
            String artistName = album.getArtistName();
            c0127p.V(-1433001609);
            int i8 = i7 & 57344;
            boolean z4 = (i8 == 16384 || ((i7 & 32768) != 0 && c0127p.i(s3))) | ((i7 & 14) == 4 || ((i7 & 8) != 0 && c0127p.i(album)));
            Object objL = c0127p.L();
            W w3 = C0119l.f2024a;
            if (z4 || objL == w3) {
                objL = new O(s3, album, 1);
                c0127p.f0(objL);
            }
            D2.a aVar = (D2.a) objL;
            c0127p.q(false);
            int size = list.size();
            String str = list.size() == 1 ? "song" : "songs";
            boolean z5 = true;
            h(aVarB, "Album · Album", title, artistName, aVar, size + " " + str + " · " + ModelsKt.formatDuration(Long.valueOf(j4)) + " · AR Stream", "Every song on this release, streamed live through AR Stream. Save the album to keep it in your library.", R.f.b(-838684889, new J0(trackIds, s3, z3, zContains, album), c0127p), c0127p, 14155830);
            V.n nVar = V.n.f3688a;
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, (float) 22));
            if (list.isEmpty()) {
                c0127p.V(-1471747588);
                c0127p.V(-1432944004);
                if (i8 != 16384 && ((i7 & 32768) == 0 || !c0127p.i(s3))) {
                    z5 = false;
                }
                Object objL2 = c0127p.L();
                if (z5 || objL2 == w3) {
                    objL2 = new C0232f(s3, 21);
                    c0127p.f0(objL2);
                }
                c0127p.q(false);
                C0.f("No songs found for this album", "Search for it again to reload the songs from AR Stream.", null, "Search", (D2.a) objL2, null, c0127p, 3126, 36);
                c0127p.q(false);
            } else {
                c0127p.V(-1471982289);
                float f4 = 10;
                C0.l(androidx.compose.foundation.layout.a.h(nVar, 1.0f), 30, new Z(f4, f4, f4, f4), 0.0f, 0.0f, R.f.b(-1782017324, new K0(trackIds, j4Var, s3, 0), c0127p), c0127p, 197046, 24);
                c0127p.q(false);
            }
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new G0(album, list, j4, j4Var, s3, i4, 0);
        }
    }

    public static String a0(int i4) {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("LineBreak(strategy=");
        int i5 = i4 & 255;
        String str3 = "Invalid";
        if (p046m0.d.I(i5, 1)) {
            str = "Strategy.Simple";
        } else if (p046m0.d.I(i5, 2)) {
            str = "Strategy.HighQuality";
        } else if (p046m0.d.I(i5, 3)) {
            str = "Strategy.Balanced";
        } else {
            str = p046m0.d.I(i5, 0) ? "Strategy.Unspecified" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(", strictness=");
        int i6 = (i4 >> 8) & 255;
        if (d.w(i6, 1)) {
            str2 = "Strictness.None";
        } else if (d.w(i6, 2)) {
            str2 = "Strictness.Loose";
        } else if (d.w(i6, 3)) {
            str2 = "Strictness.Normal";
        } else if (d.w(i6, 4)) {
            str2 = "Strictness.Strict";
        } else {
            str2 = d.w(i6, 0) ? "Strictness.Unspecified" : "Invalid";
        }
        sb.append((Object) str2);
        sb.append(", wordBreak=");
        int i7 = (i4 >> 16) & 255;
        if (i7 == 1) {
            str3 = "WordBreak.None";
        } else if (i7 == 2) {
            str3 = "WordBreak.Phrase";
        } else if (i7 == 0) {
            str3 = "WordBreak.Unspecified";
        }
        sb.append((Object) str3);
        sb.append(')');
        return sb.toString();
    }

    public static final void b(Artist artist, List list, long j4, j4 j4Var, S2 s3, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(-1007402888);
        if ((i4 & 6) == 0) {
            i5 = ((i4 & 8) == 0 ? c0127p.g(artist) : c0127p.i(artist) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.i(list) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.f(j4) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= (i4 & 4096) == 0 ? c0127p.g(j4Var) : c0127p.i(j4Var) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= (i4 & 32768) == 0 ? c0127p.g(s3) : c0127p.i(s3) ? 16384 : 8192;
        }
        int i6 = i5;
        if ((i6 & 9363) == 9362 && c0127p.C()) {
            c0127p.Q();
        } else {
            boolean zContains = j4Var.f4699d.getFollowedArtistIds().contains(artist.getId());
            List<String> trackIds = artist.getTrackIds();
            Track track = (Track) p067r2.l.I(list);
            R.a aVarB = R.f.b(1156266736, new p(2, artist), c0127p);
            String str = "Artist · " + list.size() + " " + (list.size() == 1 ? "song" : "songs");
            String name = artist.getName();
            int size = list.size();
            String str2 = list.size() == 1 ? "song" : "songs";
            h(aVarB, str, name, null, null, size + " " + str2 + " · " + ModelsKt.formatDuration(Long.valueOf(j4)) + " · Featured on AR Stream", B.j.k("Songs from ", artist.getName(), " found in your listening. Play them in order, or let your saved music and mood radio lead the way."), R.f.b(-122282953, new d4(trackIds, s3, zContains, artist, track), c0127p), c0127p, 12610566);
            V.n nVar = V.n.f3688a;
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, (float) 22));
            if (list.isEmpty()) {
                c0127p.V(-44794064);
                c0127p.V(-139986884);
                boolean z3 = (57344 & i6) == 16384 || ((i6 & 32768) != 0 && c0127p.i(s3));
                Object objL = c0127p.L();
                if (z3 || objL == C0119l.f2024a) {
                    objL = new C0232f(s3, 15);
                    c0127p.f0(objL);
                }
                c0127p.q(false);
                C0.f("No songs found for this artist", "Search for this artist again to reload their songs from AR Stream.", null, "Search", (D2.a) objL, null, c0127p, 3126, 36);
                c0127p.q(false);
            } else {
                c0127p.V(-45038747);
                float f4 = 10;
                C0.l(androidx.compose.foundation.layout.a.h(nVar, 1.0f), 30, new Z(f4, f4, f4, f4), 0.0f, 0.0f, R.f.b(-426653532, new K0(trackIds, j4Var, s3, 1), c0127p), c0127p, 197046, 24);
                c0127p.q(false);
            }
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new G0(artist, list, j4, j4Var, s3, i4, 1);
        }
    }

    public static final long b0(long j4, long j5) {
        int iC;
        int iE = I.e(j4);
        int iD = I.d(j4);
        if (I.e(j5) >= I.d(j4) || I.e(j4) >= I.d(j5)) {
            if (iD > I.e(j5)) {
                iE -= I.c(j5);
                iC = I.c(j5);
                iD -= iC;
            }
        } else if (I.e(j5) > I.e(j4) || I.d(j4) > I.d(j5)) {
            if (I.e(j4) > I.e(j5) || I.d(j5) > I.d(j4)) {
                int iE2 = I.e(j5);
                if (iE >= I.d(j5) || iE2 > iE) {
                    iD = I.e(j5);
                } else {
                    iE = I.e(j5);
                    iC = I.c(j5);
                }
            } else {
                iC = I.c(j5);
            }
            iD -= iC;
        } else {
            iE = I.e(j5);
            iD = iE;
        }
        return p046m0.d.p(iE, iD);
    }

    public static final void c(boolean z3, D2.a aVar, C0127p c0127p, int i4, int i5) {
        int i6;
        c0127p.X(-361453782);
        int i7 = i5 & 1;
        if (i7 != 0) {
            i6 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i6 = (c0127p.h(z3) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= c0127p.g(aVar) ? 32 : 16;
        }
        if ((i6 & 19) == 18 && c0127p.C()) {
            c0127p.Q();
        } else {
            if (i7 != 0) {
                z3 = true;
            }
            InterfaceC0102c0 interfaceC0102c0R = C0103d.R(aVar, c0127p);
            c0127p.W(-971159753);
            Object objL = c0127p.L();
            Object obj = C0119l.f2024a;
            if (objL == obj) {
                objL = new d.e(z3, interfaceC0102c0R);
                c0127p.f0(objL);
            }
            d.e eVar = (d.e) objL;
            c0127p.q(false);
            c0127p.W(-971159481);
            boolean zG = c0127p.g(eVar) | c0127p.h(z3);
            Object objL2 = c0127p.L();
            if (zG || objL2 == obj) {
                objL2 = new d.c(eVar, z3);
                c0127p.f0(objL2);
            }
            c0127p.q(false);
            C0103d.j((D2.a) objL2, c0127p);
            C0146z c0146z = d.h.f7406a;
            c0127p.W(-2068013981);
            A a3 = (A) c0127p.l(d.h.f7406a);
            c0127p.W(1680121597);
            if (a3 == null) {
                View view = (View) c0127p.l(AndroidCompositionLocals_androidKt.f5875f);
                E2.l.e("<this>", view);
                a3 = (A) M2.l.e0(M2.l.g0(M2.l.f0(view, B.f7116g), B.f7117h));
            }
            c0127p.q(false);
            if (a3 == null) {
                Object baseContext = (Context) c0127p.l(AndroidCompositionLocals_androidKt.f5871b);
                while (true) {
                    if (!(baseContext instanceof ContextWrapper)) {
                        baseContext = null;
                        break;
                    } else if (baseContext instanceof A) {
                        break;
                    } else {
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                    }
                }
                a3 = (A) baseContext;
            }
            c0127p.q(false);
            if (a3 == null) {
                throw new IllegalStateException("No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner");
            }
            Object obj2 = (p008c.z) ((p008c.l) a3).f7163u.getValue();
            Object obj3 = (InterfaceC0425t) c0127p.l(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            c0127p.W(-971159120);
            boolean zG2 = c0127p.g(obj2) | c0127p.g(obj3) | c0127p.g(eVar);
            Object objL3 = c0127p.L();
            if (zG2 || objL3 == obj) {
                objL3 = new S.h(obj2, obj3, eVar, 3);
                c0127p.f0(objL3);
            }
            c0127p.q(false);
            C0103d.d(obj3, obj2, (D2.c) objL3, c0127p);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new d.d(z3, aVar, i4, i5);
        }
    }

    public static final long d(int i4, int i5, int i6, int i7) {
        boolean z3 = false;
        if (!(i5 >= i4)) {
            p000a.a.B0("maxWidth(" + i5 + ") must be >= than minWidth(" + i4 + ')');
            throw null;
        }
        if (!(i7 >= i6)) {
            p000a.a.B0("maxHeight(" + i7 + ") must be >= than minHeight(" + i6 + ')');
            throw null;
        }
        if (i4 >= 0 && i6 >= 0) {
            z3 = true;
        }
        if (z3) {
            return B(i4, i5, i6, i7);
        }
        p000a.a.B0("minWidth(" + i4 + ") and minHeight(" + i6 + ") must be >= 0");
        throw null;
    }

    public static /* synthetic */ long e(int i4, int i5, int i6) {
        if ((i6 & 2) != 0) {
            i4 = Integer.MAX_VALUE;
        }
        if ((i6 & 8) != 0) {
            i5 = Integer.MAX_VALUE;
        }
        return d(0, i4, 0, i5);
    }

    public static final long f(float f4, float f5) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f5)) & 4294967295L) | (Float.floatToRawIntBits(f4) << 32);
        int i4 = p005b0.a.f7055b;
        return jFloatToRawIntBits;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x010a  */
    /* JADX WARN: Code duplicated, block: B:71:0x0110  */
    /* JADX WARN: Code duplicated, block: B:74:0x017b  */
    /* JADX WARN: Code duplicated, block: B:75:0x017f  */
    /* JADX WARN: Code duplicated, block: B:80:0x019a  */
    public static final void g(String str, String str2, String str3, String str4, boolean z3, String str5, q qVar, C0127p c0127p, int i4) {
        int i5;
        C0809h c0809h;
        int i6;
        int i7;
        q qVar2;
        c0127p.X(139882864);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.g(str) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.g(str2) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.g(str3) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= c0127p.g(str4) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= c0127p.h(z3) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i5 |= c0127p.g(str5) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        int i8 = i5 | 1572864;
        if ((599187 & i8) == 599186 && c0127p.C()) {
            c0127p.Q();
            qVar2 = qVar;
        } else {
            V.n nVar = V.n.f3688a;
            Palette palettePaletteFor = ModelsKt.paletteFor(str2);
            q qVarT = androidx.compose.foundation.layout.a.t(nVar, C0.w(c0127p) ? 200 : 260);
            V.i iVar = V.b.f3661d;
            H hE = AbstractC0790n.e(iVar, false);
            int i9 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            q qVarD = V.a.d(c0127p, qVarT);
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
                c0809h = c0809h3;
            } else {
                c0809h = c0809h3;
                if (!E2.l.a(c0127p.L(), Integer.valueOf(i9))) {
                }
                C0809h c0809h5 = C0811j.f11349d;
                C0103d.V(c0809h5, c0127p, qVarD);
                androidx.compose.foundation.layout.b bVar = androidx.compose.foundation.layout.b.f5765a;
                if (z3) {
                    i6 = 200;
                } else {
                    i6 = 32;
                }
                C0809h c0809h6 = c0809h;
                p046m0.d.a(str, palettePaletteFor, androidx.compose.foundation.layout.a.f5764c, str3, i6, str4, c0127p, ((i8 << 6) & 458752) | (i8 & 14) | RendererCapabilities.DECODER_SUPPORT_MASK | ((i8 << 3) & 7168));
                q qVarO = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.b(G2.a.n(androidx.compose.foundation.layout.a.n(bVar.a(nVar, iVar), 12), p086x.e.f12236a), C0518u.c(0.45f, C0518u.f7293b), AbstractC0514p.f7286a), 10, 5);
                H hE2 = AbstractC0790n.e(iVar, false);
                i7 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                q qVarD2 = V.a.d(c0127p, qVarO);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h2, c0127p, hE2);
                C0103d.V(c0809h6, c0127p, interfaceC0124n0N2);
                if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i7))) {
                    p046m0.a.h(i7, c0127p, i7, c0809h4);
                }
                C0103d.V(c0809h5, c0127p, qVarD2);
                String upperCase = str5.toUpperCase(Locale.ROOT);
                E2.l.d("toUpperCase(...)", upperCase);
                M.b(upperCase, null, C0518u.f7295d, 0L, null, y.f1774j, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(((W1.b) c0127p.l(W1.c.f5209d)).f5198e, 0L, M(9), null, null, null, L(1.4d), 0L, null, null, 16777085), c0127p, 196992, 0, 65498);
                c0127p.q(true);
                c0127p.q(true);
                qVar2 = nVar;
            }
            p046m0.a.h(i9, c0127p, i9, c0809h4);
            C0809h c0809h7 = C0811j.f11349d;
            C0103d.V(c0809h7, c0127p, qVarD);
            androidx.compose.foundation.layout.b bVar2 = androidx.compose.foundation.layout.b.f5765a;
            if (z3) {
                i6 = 200;
            } else {
                i6 = 32;
            }
            C0809h c0809h8 = c0809h;
            p046m0.d.a(str, palettePaletteFor, androidx.compose.foundation.layout.a.f5764c, str3, i6, str4, c0127p, ((i8 << 6) & 458752) | (i8 & 14) | RendererCapabilities.DECODER_SUPPORT_MASK | ((i8 << 3) & 7168));
            q qVarO2 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.b(G2.a.n(androidx.compose.foundation.layout.a.n(bVar2.a(nVar, iVar), 12), p086x.e.f12236a), C0518u.c(0.45f, C0518u.f7293b), AbstractC0514p.f7286a), 10, 5);
            H hE3 = AbstractC0790n.e(iVar, false);
            i7 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
            q qVarD3 = V.a.d(c0127p, qVarO2);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h2, c0127p, hE3);
            C0103d.V(c0809h8, c0127p, interfaceC0124n0N3);
            if (c0127p.f2058O) {
                p046m0.a.h(i7, c0127p, i7, c0809h4);
            } else {
                p046m0.a.h(i7, c0127p, i7, c0809h4);
            }
            C0103d.V(c0809h7, c0127p, qVarD3);
            String upperCase2 = str5.toUpperCase(Locale.ROOT);
            E2.l.d("toUpperCase(...)", upperCase2);
            M.b(upperCase2, null, C0518u.f7295d, 0L, null, y.f1774j, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(((W1.b) c0127p.l(W1.c.f5209d)).f5198e, 0L, M(9), null, null, null, L(1.4d), 0L, null, null, 16777085), c0127p, 196992, 0, 65498);
            c0127p.q(true);
            c0127p.q(true);
            qVar2 = nVar;
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new I0(str, str2, str3, str4, z3, str5, qVar2, i4);
        }
    }

    public static final void h(final R.a aVar, final String str, final String str2, final String str3, final D2.a aVar2, final String str4, final String str5, final R.a aVar3, C0127p c0127p, final int i4) {
        int i5;
        c0127p.X(329108717);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(aVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.g(str) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.g(str2) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= c0127p.g(str3) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= c0127p.i(aVar2) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i5 |= c0127p.g(str4) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i4) == 0) {
            i5 |= c0127p.g(str5) ? ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((12582912 & i4) == 0) {
            i5 |= c0127p.i(aVar3) ? 8388608 : 4194304;
        }
        if ((i5 & 4793491) == 4793490 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.a aVar4 = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
            Y0 y3 = C0.f3756a;
            c0127p.V(941573801);
            boolean z3 = ((Configuration) c0127p.l(AndroidCompositionLocals_androidKt.f5870a)).screenWidthDp < 720;
            c0127p.q(false);
            boolean z4 = !z3;
            q qVarH = androidx.compose.foundation.layout.a.h(V.n.f3688a, 1.0f);
            float f4 = 34;
            float f5 = !z3 ? 28 : 18;
            C0.l(qVarH, f4, new Z(f5, f5, f5, f5), 0.0f, 0.0f, R.f.b(-860606466, new M0(z4, str, bVar, aVar4, str2, str3, aVar2, str4, str5, aVar3, aVar), c0127p), c0127p, 196662, 24);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new D2.e() { // from class: V1.H0
                @Override // D2.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = C0103d.Z(i4 | 1);
                    R.a aVar5 = aVar;
                    R.a aVar6 = aVar3;
                    p3.l.h(aVar5, str, str2, str3, aVar2, str4, str5, aVar6, (C0127p) obj, iZ);
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    /* JADX DEBUG: Type inference failed for r11v13. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX WARN: Code duplicated, block: B:190:0x047d  */
    /* JADX WARN: Code duplicated, block: B:194:0x0486  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r3v15, types: [J.p] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v20 */
    public static final void i(j4 j4Var, S2 s3, Z z3, C0127p c0127p, int i4) {
        int i5;
        Album album;
        Artist artist;
        UserPlaylist userPlaylist;
        List<String> trackIds;
        Artist artist2;
        boolean z4;
        int i6;
        int i7;
        int i8;
        q qVar;
        ?? r4;
        ?? r5;
        ?? r14;
        Object objL;
        C0127p c0127p2;
        Object next;
        Object next2;
        Object next3;
        E2.l.e("state", j4Var);
        E2.l.e("vm", s3);
        c0127p.X(165510407);
        if ((i4 & 6) == 0) {
            i5 = ((i4 & 8) == 0 ? c0127p.g(j4Var) : c0127p.i(j4Var) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= (i4 & 64) == 0 ? c0127p.g(s3) : c0127p.i(s3) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.g(z3) ? 256 : 128;
        }
        int i9 = i5;
        if ((i9 & 147) == 146 && c0127p.C()) {
            c0127p.Q();
        } else {
            F0 f4 = j4Var.f4709n;
            if (f4 == null) {
                C0133s0 c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new C0296s(j4Var, s3, z3, i4, 1);
                    return;
                }
                return;
            }
            W1.a aVar = (W1.a) c0127p.l(W1.c.f5208c);
            c0127p.V(1436589880);
            Map map = j4Var.f4700e;
            boolean zG = c0127p.g(map) | c0127p.g(f4);
            Object objL2 = c0127p.L();
            W w3 = C0119l.f2024a;
            if (zG || objL2 == w3) {
                objL2 = ModelsKt.albumsFromTracks(map.values());
                c0127p.f0(objL2);
            }
            List list = (List) objL2;
            c0127p.q(false);
            c0127p.V(1436592761);
            boolean zG2 = c0127p.g(map) | c0127p.g(f4);
            Object objL3 = c0127p.L();
            if (zG2 || objL3 == w3) {
                objL3 = ModelsKt.artistsFromTracks(map.values());
                c0127p.f0(objL3);
            }
            List list2 = (List) objL3;
            c0127p.q(false);
            String str = f4.f3829a;
            boolean zEquals = str.equals("album");
            String str2 = f4.f3830b;
            if (zEquals) {
                Iterator it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it.next();
                } while (!E2.l.a(((Album) next3).getId(), str2));
                album = (Album) next3;
            } else {
                album = null;
            }
            if (str.equals("artist")) {
                Iterator it2 = list2.iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (!E2.l.a(((Artist) next2).getId(), str2));
                artist = (Artist) next2;
            } else {
                artist = null;
            }
            if (str.equals("userPlaylist")) {
                Iterator it3 = j4Var.f4701f.iterator();
                do {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it3.next();
                } while (!E2.l.a(((UserPlaylist) next).getId(), str2));
                userPlaylist = (UserPlaylist) next;
            } else {
                userPlaylist = null;
            }
            if (album != null) {
                trackIds = album.getTrackIds();
            } else if (artist != null) {
                trackIds = artist.getTrackIds();
            } else {
                trackIds = userPlaylist != null ? userPlaylist.getTrackIds() : t.f10570d;
            }
            c0127p.V(1436612990);
            boolean zG3 = c0127p.g(trackIds) | c0127p.g(map);
            Object objL4 = c0127p.L();
            Object obj = objL4;
            if (zG3 || objL4 == w3) {
                ArrayList arrayList = new ArrayList();
                Iterator it4 = trackIds.iterator();
                while (it4.hasNext()) {
                    Track track = (Track) map.get((String) it4.next());
                    if (track != null) {
                        arrayList.add(track);
                    }
                }
                c0127p.f0(arrayList);
                obj = arrayList;
            }
            List list3 = (List) obj;
            c0127p.q(false);
            c0127p.V(1436616078);
            boolean zG4 = c0127p.g(list3);
            Object objL5 = c0127p.L();
            if (zG4 || objL5 == w3) {
                Iterator it5 = list3.iterator();
                long durationSec = 0;
                while (it5.hasNext()) {
                    durationSec += (long) ((Track) it5.next()).getDurationSec();
                    artist = artist;
                }
                artist2 = artist;
                objL5 = Long.valueOf(durationSec);
                c0127p.f0(objL5);
            } else {
                artist2 = artist;
            }
            long jLongValue = ((Number) objL5).longValue();
            c0127p.q(false);
            V.n nVar = V.n.f3688a;
            float f5 = 18;
            q qVarO = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.layout.a.m(AbstractC0551d.r(androidx.compose.foundation.layout.a.f5764c, AbstractC0551d.o(c0127p)), z3), C0.w(c0127p) ? 16 : 32, f5);
            C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
            int i10 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            q qVarD = V.a.d(c0127p, qVarO);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i = C0811j.f11347b;
            c0127p.Z();
            UserPlaylist userPlaylist2 = userPlaylist;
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
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i10))) {
                p046m0.a.h(i10, c0127p, i10, c0809h3);
            }
            C0809h c0809h4 = C0811j.f11349d;
            C0103d.V(c0809h4, c0127p, qVarD);
            e0 e0VarB = d0.b(AbstractC0785i.h(8), V.b.f3671n, c0127p, 54);
            int i11 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
            q qVarD2 = V.a.d(c0127p, nVar);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h, c0127p, e0VarB);
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N2);
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i11))) {
                p046m0.a.h(i11, c0127p, i11, c0809h3);
            }
            C0103d.V(c0809h4, c0127p, qVarD2);
            C0621f c0621fW = G2.a.w();
            float f6 = 38;
            c0127p.V(-944530269);
            int i12 = i9 & 112;
            boolean z5 = i12 == 32 || ((i9 & 64) != 0 && c0127p.i(s3));
            Object objL6 = c0127p.L();
            if (z5 || objL6 == w3) {
                objL6 = new C0232f(s3, 16);
                c0127p.f0(objL6);
            }
            c0127p.q(false);
            C0.k(c0621fW, (D2.a) objL6, null, "Back", false, false, f6, f5, null, false, c0127p, 14158848, 820);
            c0127p.V(-944526685);
            boolean z6 = i12 == 32 || ((i9 & 64) != 0 && c0127p.i(s3));
            Object objL7 = c0127p.L();
            if (z6 || objL7 == w3) {
                objL7 = new C0232f(s3, 17);
                c0127p.f0(objL7);
            }
            c0127p.q(false);
            C0.t("Back", (D2.a) objL7, null, null, new C0518u(aVar.f5174c), false, c0127p, 6, 44);
            c0127p.q(true);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 16));
            if (album != null) {
                c0127p.V(1219916095);
                int i13 = i9 << 9;
                z4 = false;
                i6 = i9;
                i7 = 32;
                C0127p c0127p3 = c0127p;
                a(album, list3, jLongValue, j4Var, s3, c0127p, 32768 | Album.$stable | 4096 | (i13 & 7168) | (57344 & i13));
                c0127p3.q(false);
                c0127p2 = c0127p3;
            } else {
                z4 = false;
                i6 = i9;
                i7 = 32;
                C0127p c0127p4 = c0127p;
                if (artist2 != null) {
                    c0127p4.V(1219918593);
                    int i14 = i6 << 9;
                    b(artist2, list3, jLongValue, j4Var, s3, c0127p, 32768 | Artist.$stable | 4096 | (i14 & 7168) | (57344 & i14));
                    c0127p4.q(false);
                    c0127p2 = c0127p4;
                } else {
                    if (userPlaylist2 != null) {
                        c0127p4.V(1219921221);
                        int i15 = i6 << 9;
                        j(userPlaylist2, list3, jLongValue, j4Var, s3, c0127p, 32768 | UserPlaylist.$stable | 4096 | (i15 & 7168) | (57344 & i15));
                        c0127p4.q(false);
                        c0127p2 = c0127p4;
                    } else {
                        c0127p4.V(1219923886);
                        c0127p4.V(1219931422);
                        boolean z7 = i12 == 32 || ((i6 & 64) != 0 && c0127p4.i(s3));
                        Object objL8 = c0127p.L();
                        if (z7 || objL8 == w3) {
                            objL8 = new C0232f(s3, 18);
                            c0127p4.f0(objL8);
                        }
                        c0127p4.q(false);
                        i8 = 32;
                        C0127p c0127p5 = c0127p4;
                        qVar = null;
                        r4 = 0;
                        C0.f("This page has moved", "We couldn't find what you were looking for. It may have been removed or never existed.", null, "Back to Home", (D2.a) objL8, E1.b.H(), c0127p, 3126, 4);
                        c0127p5.q(false);
                        r5 = c0127p5;
                    }
                    r5.V(1219936297);
                    if (i12 != i8 || ((i6 & 64) != 0 && r5.i(s3))) {
                        r14 = 1;
                    } else {
                        r14 = r4;
                    }
                    objL = c0127p.L();
                    if (r14 == 0 || objL == w3) {
                        objL = new C0232f(s3, 19);
                        r5.f0(objL);
                    }
                    r5.q(r4);
                    C0.d((D2.a) objL, qVar, r5, r4);
                    AbstractC0778b.b(r5, androidx.compose.foundation.layout.a.j(nVar, 36));
                    r5.q(true);
                }
            }
            i8 = i7;
            r5 = c0127p2;
            r4 = z4;
            qVar = null;
            r5.V(1219936297);
            if (i12 != i8) {
                r14 = 1;
            } else {
                r14 = 1;
            }
            objL = c0127p.L();
            if (r14 == 0) {
                objL = new C0232f(s3, 19);
                r5.f0(objL);
            } else {
                objL = new C0232f(s3, 19);
                r5.f0(objL);
            }
            r5.q(r4);
            C0.d((D2.a) objL, qVar, r5, r4);
            AbstractC0778b.b(r5, androidx.compose.foundation.layout.a.j(nVar, 36));
            r5.q(true);
        }
        C0133s0 c0133s0U2 = c0127p.u();
        if (c0133s0U2 != null) {
            c0133s0U2.f2101d = new C0296s(j4Var, s3, z3, i4, 2);
        }
    }

    public static final void j(UserPlaylist userPlaylist, List list, long j4, j4 j4Var, S2 s3, C0127p c0127p, int i4) {
        int i5;
        int i6;
        c0127p.X(-1414641469);
        if ((i4 & 6) == 0) {
            i5 = ((i4 & 8) == 0 ? c0127p.g(userPlaylist) : c0127p.i(userPlaylist) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.i(list) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.f(j4) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= (i4 & 4096) == 0 ? c0127p.g(j4Var) : c0127p.i(j4Var) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= (i4 & 32768) == 0 ? c0127p.g(s3) : c0127p.i(s3) ? 16384 : 8192;
        }
        int i7 = i5;
        if ((i7 & 9363) == 9362 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.a aVar = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
            String id = userPlaylist.getId();
            c0127p.V(877205158);
            boolean zG = c0127p.g(id);
            Object objL = c0127p.L();
            W w3 = C0119l.f2024a;
            if (zG || objL == w3) {
                objL = C0103d.N(Boolean.FALSE, W.f1975i);
                c0127p.f0(objL);
            }
            InterfaceC0102c0 interfaceC0102c0 = (InterfaceC0102c0) objL;
            c0127p.q(false);
            List<String> trackIds = userPlaylist.getTrackIds();
            R.a aVarB = R.f.b(723471163, new p(3, userPlaylist), c0127p);
            String name = userPlaylist.getName();
            String description = userPlaylist.getDescription();
            int size = userPlaylist.getTrackIds().size();
            String str = userPlaylist.getTrackIds().size() == 1 ? "track" : "tracks";
            h(aVarB, "Playlist · Made by you", name, description, null, size + " " + str + " · " + ModelsKt.formatDuration(Long.valueOf(j4)) + " · On this device", null, R.f.b(-1183582846, new N0(trackIds, s3, interfaceC0102c0), c0127p), c0127p, 14180406);
            c0127p.V(877244784);
            boolean zBooleanValue = ((Boolean) interfaceC0102c0.getValue()).booleanValue();
            V.n nVar = V.n.f3688a;
            if (zBooleanValue) {
                float f4 = 12;
                float f5 = 16;
                i6 = 22;
                C0.l(B.j.e(nVar, f4, c0127p, nVar, 1.0f), 22, new Z(f5, f4, f5, f4), 0.0f, 0.0f, R.f.b(-1207507729, new O0(userPlaylist, bVar, aVar, s3, interfaceC0102c0), c0127p), c0127p, 197046, 24);
            } else {
                i6 = 22;
            }
            c0127p.q(false);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, i6));
            if (list.isEmpty()) {
                c0127p.V(1426271600);
                c0127p.V(877300007);
                boolean z3 = (i7 & 57344) == 16384 || ((i7 & 32768) != 0 && c0127p.i(s3));
                Object objL2 = c0127p.L();
                if (z3 || objL2 == w3) {
                    objL2 = new C0232f(s3, 20);
                    c0127p.f0(objL2);
                }
                c0127p.q(false);
                C0.f("This playlist is empty", "Find a song you like, open its menu and choose Add to playlist to drop it in here.", null, "Find music", (D2.a) objL2, android.support.v4.media.session.b.P(), c0127p, 3126, 4);
                c0127p.q(false);
            } else {
                c0127p.V(1425571620);
                float f6 = 10;
                C0.l(androidx.compose.foundation.layout.a.h(nVar, 1.0f), 30, new Z(f6, f6, f6, f6), 0.0f, 0.0f, R.f.b(204219814, new O0(list, j4Var, s3, trackIds, userPlaylist, 1), c0127p), c0127p, 197046, 24);
                c0127p.q(false);
            }
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new G0(userPlaylist, list, j4, j4Var, s3, i4, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:104:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:108:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:48:0x0087  */
    /* JADX WARN: Code duplicated, block: B:50:0x008a  */
    /* JADX WARN: Code duplicated, block: B:51:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:55:0x00be  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00cf A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:63:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:66:0x0111  */
    /* JADX WARN: Code duplicated, block: B:67:0x0115  */
    /* JADX WARN: Code duplicated, block: B:70:0x0128  */
    /* JADX WARN: Code duplicated, block: B:72:0x0136  */
    /* JADX WARN: Code duplicated, block: B:75:0x0171  */
    /* JADX WARN: Code duplicated, block: B:76:0x0175  */
    /* JADX WARN: Code duplicated, block: B:79:0x0182  */
    /* JADX WARN: Code duplicated, block: B:81:0x0190  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:89:0x0262  */
    /* JADX WARN: Code duplicated, block: B:90:0x0268  */
    /* JADX WARN: Code duplicated, block: B:93:0x0277  */
    /* JADX WARN: Code duplicated, block: B:95:0x0285  */
    /* JADX WARN: Code duplicated, block: B:98:0x0299  */
    /* JADX WARN: Code duplicated, block: B:99:0x029b  */
    public static final void k(String str, String str2, boolean z3, boolean z4, D2.c cVar, C0127p c0127p, int i4, int i5) {
        int i6;
        boolean z5;
        boolean z6;
        W1.a aVar;
        int i7;
        boolean z7;
        boolean z8;
        boolean z9;
        Object objL;
        int i8;
        C0810i c0810i;
        C0809h c0809h;
        int i9;
        long j4;
        int i10;
        boolean z10;
        Object objL2;
        boolean z11;
        C0133s0 c0133s0U;
        int i11;
        V.n nVar = V.n.f3688a;
        c0127p.X(1501499973);
        if ((i4 & 6) == 0) {
            i6 = (c0127p.g(str) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= c0127p.g(str2) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i6 |= c0127p.h(z3) ? 256 : 128;
        }
        int i12 = i5 & 8;
        if (i12 == 0) {
            if ((i4 & 3072) == 0) {
                z5 = z4;
                i6 |= c0127p.h(z5) ? 2048 : 1024;
            }
            if ((i4 & 24576) == 0) {
                if (c0127p.i(cVar)) {
                    i11 = 16384;
                } else {
                    i11 = 8192;
                }
                i6 |= i11;
            }
            if ((i6 & 9363) == 9362 || !c0127p.C()) {
                if (i12 != 0) {
                    z6 = true;
                } else {
                    z6 = z5;
                }
                aVar = (W1.a) c0127p.l(W1.c.f5208c);
                W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
                q qVarP = androidx.compose.foundation.layout.a.p(androidx.compose.foundation.layout.a.h(nVar, 1.0f), 0.0f, 6, 1);
                c0127p.V(-2094426840);
                i7 = i6 & 57344;
                if (i7 == 16384) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if ((i6 & 896) == 256) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = z7 | z8;
                objL = c0127p.L();
                W w3 = C0119l.f2024a;
                if (z9 || objL == w3) {
                    objL = new C0248i0(cVar, z3, 1);
                    c0127p.f0(objL);
                }
                c0127p.q(false);
                q qVarF = androidx.compose.foundation.a.f(qVarP, z6, null, null, (D2.a) objL, 6);
                e0 e0VarB = d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p, 48);
                i8 = c0127p.f2059P;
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
                C0809h c0809h2 = C0811j.f11351f;
                C0103d.V(c0809h2, c0127p, e0VarB);
                C0809h c0809h3 = C0811j.f11350e;
                C0103d.V(c0809h3, c0127p, interfaceC0124n0N);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i8))) {
                    p046m0.a.h(i8, c0127p, i8, c0809h);
                }
                C0809h c0809h4 = C0811j.f11349d;
                C0103d.V(c0809h4, c0127p, qVarD);
                q qVarR = androidx.compose.foundation.layout.a.r(g0.f10851b.g(1.0f, true), 0.0f, 0.0f, 12, 0.0f, 11);
                C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
                i9 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                q qVarD2 = V.a.d(c0127p, qVarR);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h2, c0127p, c0798wA);
                C0103d.V(c0809h3, c0127p, interfaceC0124n0N2);
                if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i9))) {
                    p046m0.a.h(i9, c0127p, i9, c0809h);
                }
                C0103d.V(c0809h4, c0127p, qVarD2);
                J jB = J.b(bVar.f5204k, 0L, 0L, y.f1773i, null, null, 0L, 0L, null, null, 16777211);
                if (z6) {
                    j4 = aVar.f5173b;
                } else {
                    j4 = aVar.f5175d;
                }
                int i13 = i6;
                M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, jB, c0127p, i6 & 14, 0, 65530);
                M.b(str2, null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5204k, 0L, L(11.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p, (i13 >> 3) & 14, 0, 65530);
                c0127p.q(true);
                H hE = AbstractC0790n.e(V.b.f3661d, false);
                i10 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
                q qVarD3 = V.a.d(c0127p, nVar);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h2, c0127p, hE);
                C0103d.V(c0809h3, c0127p, interfaceC0124n0N3);
                if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i10))) {
                    p046m0.a.h(i10, c0127p, i10, c0809h);
                }
                C0103d.V(c0809h4, c0127p, qVarD3);
                c0127p.V(-394799456);
                if (i7 == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objL2 = c0127p.L();
                if (z10 || objL2 == w3) {
                    objL2 = new I1.b(8, cVar);
                    c0127p.f0(objL2);
                }
                c0127p.q(false);
                C0.n(z3, (D2.c) objL2, null, c0127p, (i13 >> 6) & 14);
                c0127p.q(true);
                c0127p.q(true);
                z11 = z6;
            } else {
                c0127p.Q();
                z11 = z5;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new C0236f3(str, str2, z3, z11, cVar, i4, i5);
            }
        }
        i6 |= 3072;
        z5 = z4;
        if ((i4 & 24576) == 0) {
            if (c0127p.i(cVar)) {
                i11 = 16384;
            } else {
                i11 = 8192;
            }
            i6 |= i11;
        }
        if ((i6 & 9363) == 9362) {
            if (i12 != 0) {
                z6 = true;
            } else {
                z6 = z5;
            }
            aVar = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar2 = (W1.b) c0127p.l(W1.c.f5209d);
            q qVarP2 = androidx.compose.foundation.layout.a.p(androidx.compose.foundation.layout.a.h(nVar, 1.0f), 0.0f, 6, 1);
            c0127p.V(-2094426840);
            i7 = i6 & 57344;
            if (i7 == 16384) {
                z7 = true;
            } else {
                z7 = false;
            }
            if ((i6 & 896) == 256) {
                z8 = true;
            } else {
                z8 = false;
            }
            z9 = z7 | z8;
            objL = c0127p.L();
            W w4 = C0119l.f2024a;
            if (z9) {
                objL = new C0248i0(cVar, z3, 1);
                c0127p.f0(objL);
            } else {
                objL = new C0248i0(cVar, z3, 1);
                c0127p.f0(objL);
            }
            c0127p.q(false);
            q qVarF2 = androidx.compose.foundation.a.f(qVarP2, z6, null, null, (D2.a) objL, 6);
            e0 e0VarB2 = d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p, 48);
            i8 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N4 = c0127p.n();
            q qVarD4 = V.a.d(c0127p, qVarF2);
            InterfaceC0812k.f11355c.getClass();
            c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0809h c0809h5 = C0811j.f11351f;
            C0103d.V(c0809h5, c0127p, e0VarB2);
            C0809h c0809h6 = C0811j.f11350e;
            C0103d.V(c0809h6, c0127p, interfaceC0124n0N4);
            c0809h = C0811j.f11352g;
            if (c0127p.f2058O) {
                p046m0.a.h(i8, c0127p, i8, c0809h);
            } else {
                p046m0.a.h(i8, c0127p, i8, c0809h);
            }
            C0809h c0809h7 = C0811j.f11349d;
            C0103d.V(c0809h7, c0127p, qVarD4);
            q qVarR2 = androidx.compose.foundation.layout.a.r(g0.f10851b.g(1.0f, true), 0.0f, 0.0f, 12, 0.0f, 11);
            C0798w c0798wA2 = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
            i9 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N5 = c0127p.n();
            q qVarD5 = V.a.d(c0127p, qVarR2);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h5, c0127p, c0798wA2);
            C0103d.V(c0809h6, c0127p, interfaceC0124n0N5);
            if (c0127p.f2058O) {
                p046m0.a.h(i9, c0127p, i9, c0809h);
            } else {
                p046m0.a.h(i9, c0127p, i9, c0809h);
            }
            C0103d.V(c0809h7, c0127p, qVarD5);
            J jB2 = J.b(bVar2.f5204k, 0L, 0L, y.f1773i, null, null, 0L, 0L, null, null, 16777211);
            if (z6) {
                j4 = aVar.f5173b;
            } else {
                j4 = aVar.f5175d;
            }
            int i14 = i6;
            M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, jB2, c0127p, i6 & 14, 0, 65530);
            M.b(str2, null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar2.f5204k, 0L, L(11.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p, (i14 >> 3) & 14, 0, 65530);
            c0127p.q(true);
            H hE2 = AbstractC0790n.e(V.b.f3661d, false);
            i10 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N6 = c0127p.n();
            q qVarD6 = V.a.d(c0127p, nVar);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h5, c0127p, hE2);
            C0103d.V(c0809h6, c0127p, interfaceC0124n0N6);
            if (c0127p.f2058O) {
                p046m0.a.h(i10, c0127p, i10, c0809h);
            } else {
                p046m0.a.h(i10, c0127p, i10, c0809h);
            }
            C0103d.V(c0809h7, c0127p, qVarD6);
            c0127p.V(-394799456);
            if (i7 == 16384) {
                z10 = true;
            } else {
                z10 = false;
            }
            objL2 = c0127p.L();
            if (z10) {
                objL2 = new I1.b(8, cVar);
                c0127p.f0(objL2);
            } else {
                objL2 = new I1.b(8, cVar);
                c0127p.f0(objL2);
            }
            c0127p.q(false);
            C0.n(z3, (D2.c) objL2, null, c0127p, (i14 >> 6) & 14);
            c0127p.q(true);
            c0127p.q(true);
            z11 = z6;
        } else {
            if (i12 != 0) {
                z6 = true;
            } else {
                z6 = z5;
            }
            aVar = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar3 = (W1.b) c0127p.l(W1.c.f5209d);
            q qVarP3 = androidx.compose.foundation.layout.a.p(androidx.compose.foundation.layout.a.h(nVar, 1.0f), 0.0f, 6, 1);
            c0127p.V(-2094426840);
            i7 = i6 & 57344;
            if (i7 == 16384) {
                z7 = true;
            } else {
                z7 = false;
            }
            if ((i6 & 896) == 256) {
                z8 = true;
            } else {
                z8 = false;
            }
            z9 = z7 | z8;
            objL = c0127p.L();
            W w5 = C0119l.f2024a;
            if (z9) {
                objL = new C0248i0(cVar, z3, 1);
                c0127p.f0(objL);
            } else {
                objL = new C0248i0(cVar, z3, 1);
                c0127p.f0(objL);
            }
            c0127p.q(false);
            q qVarF3 = androidx.compose.foundation.a.f(qVarP3, z6, null, null, (D2.a) objL, 6);
            e0 e0VarB3 = d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p, 48);
            i8 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N7 = c0127p.n();
            q qVarD7 = V.a.d(c0127p, qVarF3);
            InterfaceC0812k.f11355c.getClass();
            c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0809h c0809h8 = C0811j.f11351f;
            C0103d.V(c0809h8, c0127p, e0VarB3);
            C0809h c0809h9 = C0811j.f11350e;
            C0103d.V(c0809h9, c0127p, interfaceC0124n0N7);
            c0809h = C0811j.f11352g;
            if (c0127p.f2058O) {
                p046m0.a.h(i8, c0127p, i8, c0809h);
            } else {
                p046m0.a.h(i8, c0127p, i8, c0809h);
            }
            C0809h c0809h10 = C0811j.f11349d;
            C0103d.V(c0809h10, c0127p, qVarD7);
            q qVarR3 = androidx.compose.foundation.layout.a.r(g0.f10851b.g(1.0f, true), 0.0f, 0.0f, 12, 0.0f, 11);
            C0798w c0798wA3 = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
            i9 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N8 = c0127p.n();
            q qVarD8 = V.a.d(c0127p, qVarR3);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h8, c0127p, c0798wA3);
            C0103d.V(c0809h9, c0127p, interfaceC0124n0N8);
            if (c0127p.f2058O) {
                p046m0.a.h(i9, c0127p, i9, c0809h);
            } else {
                p046m0.a.h(i9, c0127p, i9, c0809h);
            }
            C0103d.V(c0809h10, c0127p, qVarD8);
            J jB3 = J.b(bVar3.f5204k, 0L, 0L, y.f1773i, null, null, 0L, 0L, null, null, 16777211);
            if (z6) {
                j4 = aVar.f5173b;
            } else {
                j4 = aVar.f5175d;
            }
            int i15 = i6;
            M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, jB3, c0127p, i6 & 14, 0, 65530);
            M.b(str2, null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar3.f5204k, 0L, L(11.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p, (i15 >> 3) & 14, 0, 65530);
            c0127p.q(true);
            H hE3 = AbstractC0790n.e(V.b.f3661d, false);
            i10 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N9 = c0127p.n();
            q qVarD9 = V.a.d(c0127p, nVar);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h8, c0127p, hE3);
            C0103d.V(c0809h9, c0127p, interfaceC0124n0N9);
            if (c0127p.f2058O) {
                p046m0.a.h(i10, c0127p, i10, c0809h);
            } else {
                p046m0.a.h(i10, c0127p, i10, c0809h);
            }
            C0103d.V(c0809h10, c0127p, qVarD9);
            c0127p.V(-394799456);
            if (i7 == 16384) {
                z10 = true;
            } else {
                z10 = false;
            }
            objL2 = c0127p.L();
            if (z10) {
                objL2 = new I1.b(8, cVar);
                c0127p.f0(objL2);
            } else {
                objL2 = new I1.b(8, cVar);
                c0127p.f0(objL2);
            }
            c0127p.q(false);
            C0.n(z3, (D2.c) objL2, null, c0127p, (i15 >> 6) & 14);
            c0127p.q(true);
            c0127p.q(true);
            z11 = z6;
        }
        c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0236f3(str, str2, z3, z11, cVar, i4, i5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:180:0x04b3  */
    public static final void l(j4 j4Var, S2 s3, C0127p c0127p, int i4) {
        int i5;
        Object next;
        String displayName;
        String username;
        String bio;
        String location;
        List<String> genres;
        List<String> favoriteArtists;
        String themeKey;
        Object objN;
        InterfaceC0102c0 interfaceC0102c0;
        InterfaceC0102c0 interfaceC0102c1;
        String id;
        String str;
        E2.l.e("state", j4Var);
        E2.l.e("vm", s3);
        c0127p.X(240727038);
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
            boolean zW = C0.w(c0127p);
            c0127p.V(2074039798);
            boolean z3 = j4Var.f4716u;
            boolean zH = c0127p.h(z3);
            Object obj = j4Var.f4717v;
            boolean zG = zH | c0127p.g(obj);
            List list = j4Var.f4703h;
            boolean zG2 = zG | c0127p.g(list);
            Object objL = c0127p.L();
            Object obj2 = C0119l.f2024a;
            if (zG2 || objL == obj2) {
                if (obj != null) {
                    Iterator it = list.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!E2.l.a(((UserProfile) next).getId(), obj));
                    objL = (UserProfile) next;
                } else {
                    objL = null;
                }
                c0127p.f0(objL);
            }
            UserProfile userProfile = (UserProfile) objL;
            c0127p.q(false);
            c0127p.V(2074045886);
            boolean zH2 = c0127p.h(z3);
            Object objL2 = c0127p.L();
            W w3 = W.f1975i;
            if (zH2 || objL2 == obj2) {
                if (userProfile == null || (displayName = userProfile.getDisplayName()) == null) {
                    displayName = "";
                }
                objL2 = C0103d.N(displayName, w3);
                c0127p.f0(objL2);
            }
            InterfaceC0102c0 interfaceC0102c2 = (InterfaceC0102c0) objL2;
            c0127p.q(false);
            c0127p.V(2074049115);
            boolean zH3 = c0127p.h(z3);
            Object objL3 = c0127p.L();
            if (zH3 || objL3 == obj2) {
                if (userProfile == null || (username = userProfile.getUsername()) == null) {
                    username = "";
                }
                objL3 = C0103d.N(username, w3);
                c0127p.f0(objL3);
            }
            InterfaceC0102c0 interfaceC0102c3 = (InterfaceC0102c0) objL3;
            c0127p.q(false);
            c0127p.V(2074052086);
            boolean zH4 = c0127p.h(z3);
            Object objL4 = c0127p.L();
            if (zH4 || objL4 == obj2) {
                if (userProfile == null || (bio = userProfile.getBio()) == null) {
                    bio = "";
                }
                objL4 = C0103d.N(bio, w3);
                c0127p.f0(objL4);
            }
            InterfaceC0102c0 interfaceC0102c4 = (InterfaceC0102c0) objL4;
            c0127p.q(false);
            c0127p.V(2074055067);
            boolean zH5 = c0127p.h(z3);
            Object objL5 = c0127p.L();
            if (zH5 || objL5 == obj2) {
                if (userProfile == null || (location = userProfile.getLocation()) == null) {
                    location = "";
                }
                objL5 = C0103d.N(location, w3);
                c0127p.f0(objL5);
            }
            InterfaceC0102c0 interfaceC0102c5 = (InterfaceC0102c0) objL5;
            c0127p.q(false);
            c0127p.V(2074058156);
            boolean zH6 = c0127p.h(z3);
            Object objL6 = c0127p.L();
            t tVar = t.f10570d;
            if (zH6 || objL6 == obj2) {
                if (userProfile == null || (genres = userProfile.getGenres()) == null) {
                    genres = tVar;
                }
                objL6 = C0103d.N(p067r2.l.b0(genres), w3);
                c0127p.f0(objL6);
            }
            InterfaceC0102c0 interfaceC0102c6 = (InterfaceC0102c0) objL6;
            c0127p.q(false);
            c0127p.V(2074061803);
            boolean zH7 = c0127p.h(z3);
            Object objL7 = c0127p.L();
            if (zH7 || objL7 == obj2) {
                if (userProfile == null || (favoriteArtists = userProfile.getFavoriteArtists()) == null) {
                    favoriteArtists = tVar;
                }
                objL7 = C0103d.N(favoriteArtists, w3);
                c0127p.f0(objL7);
            }
            InterfaceC0102c0 interfaceC0102c7 = (InterfaceC0102c0) objL7;
            c0127p.q(false);
            c0127p.V(2074065510);
            boolean zH8 = c0127p.h(z3);
            Object objL8 = c0127p.L();
            if (zH8 || objL8 == obj2) {
                objL8 = C0103d.N("", w3);
                c0127p.f0(objL8);
            }
            InterfaceC0102c0 interfaceC0102c8 = (InterfaceC0102c0) objL8;
            c0127p.q(false);
            c0127p.V(2074068000);
            boolean zH9 = c0127p.h(z3);
            Object objL9 = c0127p.L();
            if (zH9 || objL9 == obj2) {
                if (userProfile == null || (themeKey = userProfile.getThemeKey()) == null) {
                    themeKey = "ember";
                }
                objL9 = C0103d.N(themeKey, w3);
                c0127p.f0(objL9);
            }
            InterfaceC0102c0 interfaceC0102c9 = (InterfaceC0102c0) objL9;
            c0127p.q(false);
            c0127p.V(2074071441);
            boolean zH10 = c0127p.h(z3);
            Object objL10 = c0127p.L();
            if (zH10 || objL10 == obj2) {
                objL10 = C0103d.N(null, w3);
                c0127p.f0(objL10);
            }
            InterfaceC0102c0 interfaceC0102c10 = (InterfaceC0102c0) objL10;
            c0127p.q(false);
            c0127p.V(2074074377);
            boolean zH11 = c0127p.h(z3);
            Object objL11 = c0127p.L();
            if (zH11 || objL11 == obj2) {
                objL11 = C0103d.N(Boolean.FALSE, w3);
                c0127p.f0(objL11);
            }
            InterfaceC0102c0 interfaceC0102c11 = (InterfaceC0102c0) objL11;
            c0127p.q(false);
            c0127p.V(2074076991);
            boolean zH12 = c0127p.h(z3);
            Object objL12 = c0127p.L();
            if (zH12 || objL12 == obj2) {
                objL12 = C0103d.N(Boolean.valueOf(userProfile != null ? userProfile.isPrivate() : false), w3);
                c0127p.f0(objL12);
            }
            InterfaceC0102c0 interfaceC0102c12 = (InterfaceC0102c0) objL12;
            c0127p.q(false);
            c0127p.V(2074080361);
            boolean zH13 = c0127p.h(z3);
            Object objL13 = c0127p.L();
            if (zH13 || objL13 == obj2) {
                objL13 = C0103d.N(Boolean.valueOf(userProfile != null ? userProfile.getShowListeningHistory() : true), w3);
                c0127p.f0(objL13);
            }
            InterfaceC0102c0 interfaceC0102c13 = (InterfaceC0102c0) objL13;
            c0127p.q(false);
            c0127p.V(2074084007);
            boolean zH14 = c0127p.h(z3);
            Object objL14 = c0127p.L();
            if (zH14 || objL14 == obj2) {
                objL14 = C0103d.N(Boolean.valueOf(userProfile != null ? userProfile.getShowRecentlyPlayed() : true), w3);
                c0127p.f0(objL14);
            }
            InterfaceC0102c0 interfaceC0102c14 = (InterfaceC0102c0) objL14;
            c0127p.q(false);
            c0127p.V(2074087623);
            boolean zH15 = c0127p.h(z3);
            Object objL15 = c0127p.L();
            if (zH15 || objL15 == obj2) {
                objL15 = C0103d.N(Boolean.valueOf(userProfile != null ? userProfile.getShowProfilePicture() : true), w3);
                c0127p.f0(objL15);
            }
            InterfaceC0102c0 interfaceC0102c15 = (InterfaceC0102c0) objL15;
            c0127p.q(false);
            c0127p.V(2074091025);
            boolean zH16 = c0127p.h(z3);
            Object objL16 = c0127p.L();
            if (zH16 || objL16 == obj2) {
                objN = C0103d.N(null, w3);
                c0127p.f0(objN);
            } else {
                objN = objL16;
            }
            InterfaceC0102c0 interfaceC0102c16 = (InterfaceC0102c0) objN;
            c0127p.q(false);
            c0127p.V(2074093769);
            boolean zH17 = c0127p.h(z3);
            Object objL17 = c0127p.L();
            if (zH17 || objL17 == obj2) {
                objL17 = C0103d.N(Boolean.FALSE, w3);
                c0127p.f0(objL17);
            }
            InterfaceC0102c0 interfaceC0102c17 = (InterfaceC0102c0) objL17;
            c0127p.q(false);
            c0127p.V(2074096233);
            boolean zH18 = c0127p.h(z3);
            Object objL18 = c0127p.L();
            if (zH18 || objL18 == obj2) {
                objL18 = C0103d.N(Boolean.FALSE, w3);
                c0127p.f0(objL18);
            }
            InterfaceC0102c0 interfaceC0102c18 = (InterfaceC0102c0) objL18;
            c0127p.q(false);
            p022g.a aVar2 = new p022g.a(2);
            c0127p.V(2074101495);
            boolean zI = c0127p.i(s3) | c0127p.g(interfaceC0102c10) | c0127p.g(interfaceC0102c11) | c0127p.g(interfaceC0102c16);
            Object objL19 = c0127p.L();
            if (zI || objL19 == obj2) {
                interfaceC0102c0 = interfaceC0102c16;
                interfaceC0102c1 = interfaceC0102c11;
                Object c4 = new C3(s3, interfaceC0102c10, interfaceC0102c1, interfaceC0102c0, 0);
                c0127p.f0(c4);
                objL19 = c4;
            } else {
                interfaceC0102c0 = interfaceC0102c16;
                interfaceC0102c1 = interfaceC0102c11;
            }
            c0127p.q(false);
            d.i iVarN = d.N(aVar2, (D2.c) objL19, c0127p, 0);
            c0127p.V(2074113679);
            boolean zG3 = c0127p.g(interfaceC0102c18) | c0127p.i(s3) | c0127p.g(interfaceC0102c10);
            Object objL20 = c0127p.L();
            if (zG3 || objL20 == obj2) {
                objL20 = new C0261k3(s3, interfaceC0102c18, interfaceC0102c10, 1);
                c0127p.f0(objL20);
            }
            D2.a aVar3 = (D2.a) objL20;
            c0127p.q(false);
            c0127p.V(2074117251);
            boolean zG4 = c0127p.g(aVar3);
            Object objL21 = c0127p.L();
            if (zG4 || objL21 == obj2) {
                objL21 = new C0207a(aVar3, 4);
                c0127p.f0(objL21);
            }
            c0127p.q(false);
            c(false, (D2.a) objL21, c0127p, 0, 1);
            InterfaceC0102c0 interfaceC0102c0R = C0103d.R((String) interfaceC0102c10.getValue(), c0127p);
            Boolean bool = (Boolean) interfaceC0102c18.getValue();
            bool.getClass();
            InterfaceC0102c0 interfaceC0102c0R2 = C0103d.R(bool, c0127p);
            p064q2.y yVar = p064q2.y.f10150a;
            c0127p.V(2074130933);
            boolean zG5 = c0127p.g(interfaceC0102c0R2) | c0127p.g(interfaceC0102c0R) | c0127p.i(s3);
            Object objL22 = c0127p.L();
            if (zG5 || objL22 == obj2) {
                objL22 = new D3(interfaceC0102c0R2, interfaceC0102c0R, s3);
                c0127p.f0(objL22);
            }
            c0127p.q(false);
            C0103d.c(yVar, (D2.c) objL22, c0127p);
            if (userProfile == null || (id = userProfile.getId()) == null) {
                id = "preview";
            }
            String str2 = id;
            String strNormalizeUsername = ProfileKt.normalizeUsername((String) interfaceC0102c3.getValue());
            if (o.G0(strNormalizeUsername)) {
                strNormalizeUsername = "yourname";
            }
            String str3 = strNormalizeUsername;
            String string = o.b1((String) interfaceC0102c2.getValue()).toString();
            if (o.G0(string)) {
                string = "Your name";
            }
            String str4 = string;
            String string2 = o.b1((String) interfaceC0102c4.getValue()).toString();
            String string3 = o.b1((String) interfaceC0102c5.getValue()).toString();
            if (((Boolean) interfaceC0102c1.getValue()).booleanValue()) {
                str = null;
            } else {
                String avatarFile = (String) interfaceC0102c10.getValue();
                if (avatarFile == null) {
                    if (userProfile != null) {
                        avatarFile = userProfile.getAvatarFile();
                    } else {
                        str = null;
                    }
                }
                str = avatarFile;
            }
            UserProfile userProfile2 = new UserProfile(str2, str3, str4, string2, string3, str, (String) interfaceC0102c9.getValue(), p067r2.l.Y((Set) interfaceC0102c6.getValue()), (List) interfaceC0102c7.getValue(), ((Boolean) interfaceC0102c12.getValue()).booleanValue(), ((Boolean) interfaceC0102c13.getValue()).booleanValue(), ((Boolean) interfaceC0102c14.getValue()).booleanValue(), ((Boolean) interfaceC0102c15.getValue()).booleanValue(), userProfile != null ? userProfile.getCreatedAt() : 0L, 0L, 16384, null);
            ProfileTheme profileTheme = ProfileKt.profileTheme((String) interfaceC0102c9.getValue());
            V.n nVar = V.n.f3688a;
            q qVarB = androidx.compose.foundation.a.b(androidx.compose.foundation.layout.a.f5764c, aVar.f5192u, AbstractC0514p.f7286a);
            c0127p.V(2074230133);
            Object objL23 = c0127p.L();
            if (objL23 == obj2) {
                objL23 = new p068s.i();
                c0127p.f0(objL23);
            }
            p068s.i iVar = (p068s.i) objL23;
            c0127p.q(false);
            c0127p.V(2074232035);
            boolean zG6 = c0127p.g(aVar3);
            Object objL24 = c0127p.L();
            if (zG6 || objL24 == obj2) {
                objL24 = new C0207a(aVar3, 5);
                c0127p.f0(objL24);
            }
            c0127p.q(false);
            q qVarH = AbstractC0778b.h(androidx.compose.foundation.a.e(qVarB, iVar, null, false, (D2.a) objL24, 28));
            H hE = AbstractC0790n.e(V.b.f3665h, false);
            int i6 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            q qVarD = V.a.d(c0127p, qVarH);
            InterfaceC0812k.f11355c.getClass();
            D2.a aVar4 = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(aVar4);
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
            q qVarF = androidx.compose.foundation.layout.a.f(androidx.compose.foundation.layout.a.y(androidx.compose.foundation.layout.a.h(androidx.compose.foundation.layout.a.o(nVar, zW ? 8 : 24, zW ? 10 : 26), 1.0f), 820), 0.96f);
            c0127p.V(2042758644);
            Object objL25 = c0127p.L();
            if (objL25 == obj2) {
                objL25 = new p068s.i();
                c0127p.f0(objL25);
            }
            p068s.i iVar2 = (p068s.i) objL25;
            Object objF = B.j.f(c0127p, false, 2042760528);
            if (objF == obj2) {
                objF = new F1.e(5);
                c0127p.f0(objF);
            }
            c0127p.q(false);
            q qVarE = androidx.compose.foundation.a.e(qVarF, iVar2, null, false, (D2.a) objF, 28);
            float f4 = 0;
            C0.l(qVarE, zW ? 28 : 36, new Z(f4, f4, f4, f4), 24, 0.0f, R.f.b(1554222805, new I3(zW, aVar3, userProfile, bVar, aVar, profileTheme, userProfile2, s3, iVarN, interfaceC0102c10, interfaceC0102c1, interfaceC0102c2, interfaceC0102c3, interfaceC0102c4, interfaceC0102c5, interfaceC0102c9, interfaceC0102c6, interfaceC0102c0, interfaceC0102c7, interfaceC0102c8, interfaceC0102c12, interfaceC0102c13, interfaceC0102c14, interfaceC0102c15, interfaceC0102c17, j4Var, interfaceC0102c18), c0127p), c0127p, 200064, 16);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0237g(j4Var, s3, i4, 20);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x018a  */
    /* JADX WARN: Code duplicated, block: B:103:0x0197  */
    /* JADX WARN: Code duplicated, block: B:105:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:108:0x0284  */
    /* JADX WARN: Code duplicated, block: B:110:0x028e  */
    /* JADX WARN: Code duplicated, block: B:113:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:114:0x02af  */
    /* JADX WARN: Code duplicated, block: B:117:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:118:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:121:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:122:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:125:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:127:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:130:0x0302  */
    /* JADX WARN: Code duplicated, block: B:132:0x035a  */
    /* JADX WARN: Code duplicated, block: B:135:0x037c  */
    /* JADX WARN: Code duplicated, block: B:136:0x0380  */
    /* JADX WARN: Code duplicated, block: B:139:0x038d  */
    /* JADX WARN: Code duplicated, block: B:141:0x039b  */
    /* JADX WARN: Code duplicated, block: B:144:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:146:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:147:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:151:0x0409  */
    /* JADX WARN: Code duplicated, block: B:152:0x040b  */
    /* JADX WARN: Code duplicated, block: B:155:0x048d  */
    /* JADX WARN: Code duplicated, block: B:157:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:161:0x0503  */
    /* JADX WARN: Code duplicated, block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0087  */
    /* JADX WARN: Code duplicated, block: B:46:0x008d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0090  */
    /* JADX WARN: Code duplicated, block: B:51:0x0099  */
    /* JADX WARN: Code duplicated, block: B:53:0x009d  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:87:0x0101  */
    /* JADX WARN: Code duplicated, block: B:90:0x0136  */
    /* JADX WARN: Code duplicated, block: B:91:0x013a  */
    /* JADX WARN: Code duplicated, block: B:94:0x014d  */
    /* JADX WARN: Code duplicated, block: B:96:0x015b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0186  */
    public static final void m(final String str, final String str2, final D2.c cVar, final String str3, q qVar, boolean z3, final int i4, String str4, String str5, C0127p c0127p, final int i5, final int i6) {
        int i7;
        boolean z4;
        int i8;
        String str6;
        int i9;
        int i10;
        String str7;
        int i11;
        int i12;
        V.n nVar;
        boolean z5;
        String str8;
        String str9;
        W1.a aVar;
        W1.b bVar;
        int i13;
        C0810i c0810i;
        C0809h c0809h;
        V.h hVar;
        int i14;
        long j4;
        float f4;
        float f5;
        V.h hVar2;
        int i15;
        int i16;
        int i17;
        int i18;
        V.n nVar2;
        final q qVar2;
        final boolean z6;
        final String str10;
        final String str11;
        int i19;
        C0133s0 c0133s0U;
        int i20;
        E2.l.e("value", str2);
        E2.l.e("onValueChange", cVar);
        c0127p.X(-1837427086);
        if ((i5 & 6) == 0) {
            i7 = (c0127p.g(str) ? 4 : 2) | i5;
        } else {
            i7 = i5;
        }
        if ((i5 & 48) == 0) {
            i7 |= c0127p.g(str2) ? 32 : 16;
        }
        if ((i5 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i7 |= c0127p.i(cVar) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i7 |= c0127p.g(str3) ? 2048 : 1024;
        }
        int i21 = i7 | 24576;
        int i22 = i6 & 32;
        if (i22 == 0) {
            if ((196608 & i5) == 0) {
                z4 = z3;
                i21 |= c0127p.h(z4) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            if ((1572864 & i5) == 0) {
                if (c0127p.e(i4)) {
                    i20 = ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i20 = 524288;
                }
                i21 |= i20;
            }
            i8 = i6 & 128;
            if (i8 != 0) {
                if ((12582912 & i5) == 0) {
                    str6 = str4;
                    if (c0127p.g(str6)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i21 |= i9;
                }
                i10 = i6 & 256;
                if (i10 != 0) {
                    i21 |= 100663296;
                    str7 = str5;
                } else {
                    str7 = str5;
                    if ((i5 & 100663296) == 0) {
                        if (c0127p.g(str7)) {
                            i11 = C.BUFFER_FLAG_NOT_DEPENDED_ON;
                        } else {
                            i11 = 33554432;
                        }
                        i21 |= i11;
                    }
                }
                i12 = i21;
                if ((i12 & 38347923) == 38347922 || !c0127p.C()) {
                    nVar = V.n.f3688a;
                    if (i22 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i8 != 0) {
                        str8 = null;
                    } else {
                        str8 = str6;
                    }
                    if (i10 != 0) {
                        str9 = null;
                    } else {
                        str9 = str7;
                    }
                    aVar = (W1.a) c0127p.l(W1.c.f5208c);
                    bVar = (W1.b) c0127p.l(W1.c.f5209d);
                    C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
                    i13 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
                    q qVarD = V.a.d(c0127p, nVar);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0809h c0809h2 = C0811j.f11351f;
                    C0103d.V(c0809h2, c0127p, c0798wA);
                    C0809h c0809h3 = C0811j.f11350e;
                    C0103d.V(c0809h3, c0127p, interfaceC0124n0N);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i13))) {
                        p046m0.a.h(i13, c0127p, i13, c0809h);
                    }
                    C0809h c0809h4 = C0811j.f11349d;
                    C0103d.V(c0809h4, c0127p, qVarD);
                    q qVarH = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
                    hVar = V.b.f3671n;
                    e0 e0VarB = d0.b(AbstractC0785i.f10864f, hVar, c0127p, 54);
                    i14 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                    q qVarD2 = V.a.d(c0127p, qVarH);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h2, c0127p, e0VarB);
                    C0103d.V(c0809h3, c0127p, interfaceC0124n0N2);
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i14))) {
                        p046m0.a.h(i14, c0127p, i14, c0809h);
                    }
                    C0103d.V(c0809h4, c0127p, qVarD2);
                    M.b(str, null, aVar.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5198e, 0L, M(10), null, null, null, L(0.7d), 0L, null, null, 16777085), c0127p, i12 & 14, 0, 65530);
                    M.b(str2.length() + "/" + i4, null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5198e, 0L, M(9), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 0, 0, 65530);
                    c0127p.q(true);
                    float f6 = (float) 14;
                    q qVarN = G2.a.n(B.j.e(nVar, (float) 5, c0127p, nVar, 1.0f), p086x.e.a(f6));
                    if (aVar.f5172a) {
                        j4 = C0518u.f7295d;
                        f4 = 0.06f;
                    } else {
                        j4 = C0518u.f7295d;
                        f4 = 0.62f;
                    }
                    q qVarD3 = p013d1.S.d(androidx.compose.foundation.a.b(qVarN, C0518u.c(f4, j4), AbstractC0514p.f7286a), 1, aVar.f5177f, p086x.e.a(f6));
                    float f7 = 12;
                    if (z5) {
                        f5 = 11;
                    } else {
                        f5 = 10;
                    }
                    q qVarO = androidx.compose.foundation.layout.a.o(qVarD3, f7, f5);
                    if (z5) {
                        hVar2 = hVar;
                    } else {
                        hVar2 = V.b.f3670m;
                    }
                    e0 e0VarB2 = d0.b(AbstractC0785i.f10859a, hVar2, c0127p, 0);
                    i15 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
                    q qVarD4 = V.a.d(c0127p, qVarO);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h2, c0127p, e0VarB2);
                    C0103d.V(c0809h3, c0127p, interfaceC0124n0N3);
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i15))) {
                        p046m0.a.h(i15, c0127p, i15, c0809h);
                    }
                    C0103d.V(c0809h4, c0127p, qVarD4);
                    c0127p.V(-775143316);
                    if (str8 != null) {
                        M.b(str8, null, aVar.f5179h, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5203j, 0L, 0L, y.f1774j, null, null, 0L, 0L, null, null, 16777211), c0127p, (i12 >> 21) & 14, 0, 65530);
                        i16 = 2;
                        AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 2));
                    } else {
                        i16 = 2;
                    }
                    c0127p.q(false);
                    q qVarG = g0.f10851b.g(1.0f, true);
                    H hE = AbstractC0790n.e(V.b.f3661d, false);
                    i17 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N4 = c0127p.n();
                    q qVarD5 = V.a.d(c0127p, qVarG);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h2, c0127p, hE);
                    C0103d.V(c0809h3, c0127p, interfaceC0124n0N4);
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i17))) {
                        p046m0.a.h(i17, c0127p, i17, c0809h);
                    }
                    C0103d.V(c0809h4, c0127p, qVarD5);
                    c0127p.V(-1345458363);
                    if (str2.length() == 0) {
                        J jB = J.b(bVar.f5204k, 0L, L(13.5d), null, null, null, 0L, 0L, null, null, 16777213);
                        if (z5) {
                            i19 = 1;
                        } else {
                            i19 = i16;
                        }
                        M.b(str3, null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 2, false, i19, 0, null, jB, c0127p, (i12 >> 9) & 14, 48, 55290);
                    }
                    c0127p.q(false);
                    if (z5) {
                        i18 = 1;
                    } else {
                        i18 = 4;
                    }
                    int i23 = i12 >> 3;
                    AbstractC0931k.a(str2, cVar, androidx.compose.foundation.layout.a.h(nVar, 1.0f), false, false, new J(aVar.f5173b, M(14), null, null, null, 0L, 0, 0L, 16777212), null, null, z5, i18, 0, null, null, null, new S(aVar.f5179h), null, c0127p, (i23 & 112) | (i23 & 14) | RendererCapabilities.DECODER_SUPPORT_MASK | ((i12 << 9) & 234881024), 0, 48344);
                    c0127p.q(true);
                    c0127p.q(true);
                    c0127p.V(415291898);
                    if (str9 != null) {
                        AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 4));
                        nVar2 = nVar;
                        M.b(str9, null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5204k, 0L, M(11), null, null, null, 0L, 0L, null, null, 16777213), c0127p, (i12 >> 24) & 14, 0, 65530);
                    } else {
                        nVar2 = nVar;
                    }
                    c0127p.q(false);
                    c0127p.q(true);
                    qVar2 = nVar2;
                    z6 = z5;
                    str10 = str8;
                    str11 = str9;
                } else {
                    c0127p.Q();
                    z6 = z4;
                    str11 = str7;
                    str10 = str6;
                    qVar2 = qVar;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new D2.e() { // from class: V1.E3
                        @Override // D2.e
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iZ = C0103d.Z(i5 | 1);
                            String str12 = str;
                            String str13 = str3;
                            String str14 = str11;
                            p3.l.m(str12, str2, cVar, str13, qVar2, z6, i4, str10, str14, (C0127p) obj, iZ, i6);
                            return p064q2.y.f10150a;
                        }
                    };
                }
            }
            i21 |= 12582912;
            str6 = str4;
            i10 = i6 & 256;
            if (i10 != 0) {
                i21 |= 100663296;
                str7 = str5;
            } else {
                str7 = str5;
                if ((i5 & 100663296) == 0) {
                    if (c0127p.g(str7)) {
                        i11 = C.BUFFER_FLAG_NOT_DEPENDED_ON;
                    } else {
                        i11 = 33554432;
                    }
                    i21 |= i11;
                }
            }
            i12 = i21;
            if ((i12 & 38347923) == 38347922) {
                nVar = V.n.f3688a;
                if (i22 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                if (i8 != 0) {
                    str8 = null;
                } else {
                    str8 = str6;
                }
                if (i10 != 0) {
                    str9 = null;
                } else {
                    str9 = str7;
                }
                aVar = (W1.a) c0127p.l(W1.c.f5208c);
                bVar = (W1.b) c0127p.l(W1.c.f5209d);
                C0798w c0798wA2 = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
                i13 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N5 = c0127p.n();
                q qVarD6 = V.a.d(c0127p, nVar);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0809h c0809h5 = C0811j.f11351f;
                C0103d.V(c0809h5, c0127p, c0798wA2);
                C0809h c0809h6 = C0811j.f11350e;
                C0103d.V(c0809h6, c0127p, interfaceC0124n0N5);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i13, c0127p, i13, c0809h);
                } else {
                    p046m0.a.h(i13, c0127p, i13, c0809h);
                }
                C0809h c0809h7 = C0811j.f11349d;
                C0103d.V(c0809h7, c0127p, qVarD6);
                q qVarH2 = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
                hVar = V.b.f3671n;
                e0 e0VarB3 = d0.b(AbstractC0785i.f10864f, hVar, c0127p, 54);
                i14 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N6 = c0127p.n();
                q qVarD7 = V.a.d(c0127p, qVarH2);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h5, c0127p, e0VarB3);
                C0103d.V(c0809h6, c0127p, interfaceC0124n0N6);
                if (c0127p.f2058O) {
                    p046m0.a.h(i14, c0127p, i14, c0809h);
                } else {
                    p046m0.a.h(i14, c0127p, i14, c0809h);
                }
                C0103d.V(c0809h7, c0127p, qVarD7);
                M.b(str, null, aVar.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5198e, 0L, M(10), null, null, null, L(0.7d), 0L, null, null, 16777085), c0127p, i12 & 14, 0, 65530);
                M.b(str2.length() + "/" + i4, null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5198e, 0L, M(9), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 0, 0, 65530);
                c0127p.q(true);
                float f8 = (float) 14;
                q qVarN2 = G2.a.n(B.j.e(nVar, (float) 5, c0127p, nVar, 1.0f), p086x.e.a(f8));
                if (aVar.f5172a) {
                    j4 = C0518u.f7295d;
                    f4 = 0.06f;
                } else {
                    j4 = C0518u.f7295d;
                    f4 = 0.62f;
                }
                q qVarD8 = p013d1.S.d(androidx.compose.foundation.a.b(qVarN2, C0518u.c(f4, j4), AbstractC0514p.f7286a), 1, aVar.f5177f, p086x.e.a(f8));
                float f9 = 12;
                if (z5) {
                    f5 = 11;
                } else {
                    f5 = 10;
                }
                q qVarO2 = androidx.compose.foundation.layout.a.o(qVarD8, f9, f5);
                if (z5) {
                    hVar2 = hVar;
                } else {
                    hVar2 = V.b.f3670m;
                }
                e0 e0VarB4 = d0.b(AbstractC0785i.f10859a, hVar2, c0127p, 0);
                i15 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N7 = c0127p.n();
                q qVarD9 = V.a.d(c0127p, qVarO2);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h5, c0127p, e0VarB4);
                C0103d.V(c0809h6, c0127p, interfaceC0124n0N7);
                if (c0127p.f2058O) {
                    p046m0.a.h(i15, c0127p, i15, c0809h);
                } else {
                    p046m0.a.h(i15, c0127p, i15, c0809h);
                }
                C0103d.V(c0809h7, c0127p, qVarD9);
                c0127p.V(-775143316);
                if (str8 != null) {
                    M.b(str8, null, aVar.f5179h, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5203j, 0L, 0L, y.f1774j, null, null, 0L, 0L, null, null, 16777211), c0127p, (i12 >> 21) & 14, 0, 65530);
                    i16 = 2;
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 2));
                } else {
                    i16 = 2;
                }
                c0127p.q(false);
                q qVarG2 = g0.f10851b.g(1.0f, true);
                H hE2 = AbstractC0790n.e(V.b.f3661d, false);
                i17 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N8 = c0127p.n();
                q qVarD10 = V.a.d(c0127p, qVarG2);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h5, c0127p, hE2);
                C0103d.V(c0809h6, c0127p, interfaceC0124n0N8);
                if (c0127p.f2058O) {
                    p046m0.a.h(i17, c0127p, i17, c0809h);
                } else {
                    p046m0.a.h(i17, c0127p, i17, c0809h);
                }
                C0103d.V(c0809h7, c0127p, qVarD10);
                c0127p.V(-1345458363);
                if (str2.length() == 0) {
                    J jB2 = J.b(bVar.f5204k, 0L, L(13.5d), null, null, null, 0L, 0L, null, null, 16777213);
                    if (z5) {
                        i19 = 1;
                    } else {
                        i19 = i16;
                    }
                    M.b(str3, null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 2, false, i19, 0, null, jB2, c0127p, (i12 >> 9) & 14, 48, 55290);
                }
                c0127p.q(false);
                if (z5) {
                    i18 = 1;
                } else {
                    i18 = 4;
                }
                int i24 = i12 >> 3;
                AbstractC0931k.a(str2, cVar, androidx.compose.foundation.layout.a.h(nVar, 1.0f), false, false, new J(aVar.f5173b, M(14), null, null, null, 0L, 0, 0L, 16777212), null, null, z5, i18, 0, null, null, null, new S(aVar.f5179h), null, c0127p, (i24 & 112) | (i24 & 14) | RendererCapabilities.DECODER_SUPPORT_MASK | ((i12 << 9) & 234881024), 0, 48344);
                c0127p.q(true);
                c0127p.q(true);
                c0127p.V(415291898);
                if (str9 != null) {
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 4));
                    nVar2 = nVar;
                    M.b(str9, null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5204k, 0L, M(11), null, null, null, 0L, 0L, null, null, 16777213), c0127p, (i12 >> 24) & 14, 0, 65530);
                } else {
                    nVar2 = nVar;
                }
                c0127p.q(false);
                c0127p.q(true);
                qVar2 = nVar2;
                z6 = z5;
                str10 = str8;
                str11 = str9;
            } else {
                nVar = V.n.f3688a;
                if (i22 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                if (i8 != 0) {
                    str8 = null;
                } else {
                    str8 = str6;
                }
                if (i10 != 0) {
                    str9 = null;
                } else {
                    str9 = str7;
                }
                aVar = (W1.a) c0127p.l(W1.c.f5208c);
                bVar = (W1.b) c0127p.l(W1.c.f5209d);
                C0798w c0798wA3 = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
                i13 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N9 = c0127p.n();
                q qVarD11 = V.a.d(c0127p, nVar);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0809h c0809h8 = C0811j.f11351f;
                C0103d.V(c0809h8, c0127p, c0798wA3);
                C0809h c0809h9 = C0811j.f11350e;
                C0103d.V(c0809h9, c0127p, interfaceC0124n0N9);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i13, c0127p, i13, c0809h);
                } else {
                    p046m0.a.h(i13, c0127p, i13, c0809h);
                }
                C0809h c0809h10 = C0811j.f11349d;
                C0103d.V(c0809h10, c0127p, qVarD11);
                q qVarH3 = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
                hVar = V.b.f3671n;
                e0 e0VarB5 = d0.b(AbstractC0785i.f10864f, hVar, c0127p, 54);
                i14 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N10 = c0127p.n();
                q qVarD12 = V.a.d(c0127p, qVarH3);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h8, c0127p, e0VarB5);
                C0103d.V(c0809h9, c0127p, interfaceC0124n0N10);
                if (c0127p.f2058O) {
                    p046m0.a.h(i14, c0127p, i14, c0809h);
                } else {
                    p046m0.a.h(i14, c0127p, i14, c0809h);
                }
                C0103d.V(c0809h10, c0127p, qVarD12);
                M.b(str, null, aVar.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5198e, 0L, M(10), null, null, null, L(0.7d), 0L, null, null, 16777085), c0127p, i12 & 14, 0, 65530);
                M.b(str2.length() + "/" + i4, null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5198e, 0L, M(9), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 0, 0, 65530);
                c0127p.q(true);
                float f10 = (float) 14;
                q qVarN3 = G2.a.n(B.j.e(nVar, (float) 5, c0127p, nVar, 1.0f), p086x.e.a(f10));
                if (aVar.f5172a) {
                    j4 = C0518u.f7295d;
                    f4 = 0.06f;
                } else {
                    j4 = C0518u.f7295d;
                    f4 = 0.62f;
                }
                q qVarD13 = p013d1.S.d(androidx.compose.foundation.a.b(qVarN3, C0518u.c(f4, j4), AbstractC0514p.f7286a), 1, aVar.f5177f, p086x.e.a(f10));
                float f11 = 12;
                if (z5) {
                    f5 = 11;
                } else {
                    f5 = 10;
                }
                q qVarO3 = androidx.compose.foundation.layout.a.o(qVarD13, f11, f5);
                if (z5) {
                    hVar2 = hVar;
                } else {
                    hVar2 = V.b.f3670m;
                }
                e0 e0VarB6 = d0.b(AbstractC0785i.f10859a, hVar2, c0127p, 0);
                i15 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N11 = c0127p.n();
                q qVarD14 = V.a.d(c0127p, qVarO3);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h8, c0127p, e0VarB6);
                C0103d.V(c0809h9, c0127p, interfaceC0124n0N11);
                if (c0127p.f2058O) {
                    p046m0.a.h(i15, c0127p, i15, c0809h);
                } else {
                    p046m0.a.h(i15, c0127p, i15, c0809h);
                }
                C0103d.V(c0809h10, c0127p, qVarD14);
                c0127p.V(-775143316);
                if (str8 != null) {
                    M.b(str8, null, aVar.f5179h, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5203j, 0L, 0L, y.f1774j, null, null, 0L, 0L, null, null, 16777211), c0127p, (i12 >> 21) & 14, 0, 65530);
                    i16 = 2;
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 2));
                } else {
                    i16 = 2;
                }
                c0127p.q(false);
                q qVarG3 = g0.f10851b.g(1.0f, true);
                H hE3 = AbstractC0790n.e(V.b.f3661d, false);
                i17 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N12 = c0127p.n();
                q qVarD15 = V.a.d(c0127p, qVarG3);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h8, c0127p, hE3);
                C0103d.V(c0809h9, c0127p, interfaceC0124n0N12);
                if (c0127p.f2058O) {
                    p046m0.a.h(i17, c0127p, i17, c0809h);
                } else {
                    p046m0.a.h(i17, c0127p, i17, c0809h);
                }
                C0103d.V(c0809h10, c0127p, qVarD15);
                c0127p.V(-1345458363);
                if (str2.length() == 0) {
                    J jB3 = J.b(bVar.f5204k, 0L, L(13.5d), null, null, null, 0L, 0L, null, null, 16777213);
                    if (z5) {
                        i19 = 1;
                    } else {
                        i19 = i16;
                    }
                    M.b(str3, null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 2, false, i19, 0, null, jB3, c0127p, (i12 >> 9) & 14, 48, 55290);
                }
                c0127p.q(false);
                if (z5) {
                    i18 = 1;
                } else {
                    i18 = 4;
                }
                int i25 = i12 >> 3;
                AbstractC0931k.a(str2, cVar, androidx.compose.foundation.layout.a.h(nVar, 1.0f), false, false, new J(aVar.f5173b, M(14), null, null, null, 0L, 0, 0L, 16777212), null, null, z5, i18, 0, null, null, null, new S(aVar.f5179h), null, c0127p, (i25 & 112) | (i25 & 14) | RendererCapabilities.DECODER_SUPPORT_MASK | ((i12 << 9) & 234881024), 0, 48344);
                c0127p.q(true);
                c0127p.q(true);
                c0127p.V(415291898);
                if (str9 != null) {
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 4));
                    nVar2 = nVar;
                    M.b(str9, null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5204k, 0L, M(11), null, null, null, 0L, 0L, null, null, 16777213), c0127p, (i12 >> 24) & 14, 0, 65530);
                } else {
                    nVar2 = nVar;
                }
                c0127p.q(false);
                c0127p.q(true);
                qVar2 = nVar2;
                z6 = z5;
                str10 = str8;
                str11 = str9;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new D2.e() { // from class: V1.E3
                    @Override // D2.e
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iZ = C0103d.Z(i5 | 1);
                        String str12 = str;
                        String str13 = str3;
                        String str14 = str11;
                        p3.l.m(str12, str2, cVar, str13, qVar2, z6, i4, str10, str14, (C0127p) obj, iZ, i6);
                        return p064q2.y.f10150a;
                    }
                };
            }
        }
        i21 = 221184 | i7;
        z4 = z3;
        if ((1572864 & i5) == 0) {
            if (c0127p.e(i4)) {
                i20 = ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i20 = 524288;
            }
            i21 |= i20;
        }
        i8 = i6 & 128;
        if (i8 != 0) {
            if ((12582912 & i5) == 0) {
                str6 = str4;
                if (c0127p.g(str6)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i21 |= i9;
            }
            i10 = i6 & 256;
            if (i10 != 0) {
                i21 |= 100663296;
                str7 = str5;
            } else {
                str7 = str5;
                if ((i5 & 100663296) == 0) {
                    if (c0127p.g(str7)) {
                        i11 = C.BUFFER_FLAG_NOT_DEPENDED_ON;
                    } else {
                        i11 = 33554432;
                    }
                    i21 |= i11;
                }
            }
            i12 = i21;
            if ((i12 & 38347923) == 38347922) {
                nVar = V.n.f3688a;
                if (i22 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                if (i8 != 0) {
                    str8 = null;
                } else {
                    str8 = str6;
                }
                if (i10 != 0) {
                    str9 = null;
                } else {
                    str9 = str7;
                }
                aVar = (W1.a) c0127p.l(W1.c.f5208c);
                bVar = (W1.b) c0127p.l(W1.c.f5209d);
                C0798w c0798wA4 = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
                i13 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N13 = c0127p.n();
                q qVarD16 = V.a.d(c0127p, nVar);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0809h c0809h11 = C0811j.f11351f;
                C0103d.V(c0809h11, c0127p, c0798wA4);
                C0809h c0809h12 = C0811j.f11350e;
                C0103d.V(c0809h12, c0127p, interfaceC0124n0N13);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i13, c0127p, i13, c0809h);
                } else {
                    p046m0.a.h(i13, c0127p, i13, c0809h);
                }
                C0809h c0809h13 = C0811j.f11349d;
                C0103d.V(c0809h13, c0127p, qVarD16);
                q qVarH4 = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
                hVar = V.b.f3671n;
                e0 e0VarB7 = d0.b(AbstractC0785i.f10864f, hVar, c0127p, 54);
                i14 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N14 = c0127p.n();
                q qVarD17 = V.a.d(c0127p, qVarH4);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h11, c0127p, e0VarB7);
                C0103d.V(c0809h12, c0127p, interfaceC0124n0N14);
                if (c0127p.f2058O) {
                    p046m0.a.h(i14, c0127p, i14, c0809h);
                } else {
                    p046m0.a.h(i14, c0127p, i14, c0809h);
                }
                C0103d.V(c0809h13, c0127p, qVarD17);
                M.b(str, null, aVar.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5198e, 0L, M(10), null, null, null, L(0.7d), 0L, null, null, 16777085), c0127p, i12 & 14, 0, 65530);
                M.b(str2.length() + "/" + i4, null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5198e, 0L, M(9), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 0, 0, 65530);
                c0127p.q(true);
                float f12 = (float) 14;
                q qVarN4 = G2.a.n(B.j.e(nVar, (float) 5, c0127p, nVar, 1.0f), p086x.e.a(f12));
                if (aVar.f5172a) {
                    j4 = C0518u.f7295d;
                    f4 = 0.06f;
                } else {
                    j4 = C0518u.f7295d;
                    f4 = 0.62f;
                }
                q qVarD18 = p013d1.S.d(androidx.compose.foundation.a.b(qVarN4, C0518u.c(f4, j4), AbstractC0514p.f7286a), 1, aVar.f5177f, p086x.e.a(f12));
                float f13 = 12;
                if (z5) {
                    f5 = 11;
                } else {
                    f5 = 10;
                }
                q qVarO4 = androidx.compose.foundation.layout.a.o(qVarD18, f13, f5);
                if (z5) {
                    hVar2 = hVar;
                } else {
                    hVar2 = V.b.f3670m;
                }
                e0 e0VarB8 = d0.b(AbstractC0785i.f10859a, hVar2, c0127p, 0);
                i15 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N15 = c0127p.n();
                q qVarD19 = V.a.d(c0127p, qVarO4);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h11, c0127p, e0VarB8);
                C0103d.V(c0809h12, c0127p, interfaceC0124n0N15);
                if (c0127p.f2058O) {
                    p046m0.a.h(i15, c0127p, i15, c0809h);
                } else {
                    p046m0.a.h(i15, c0127p, i15, c0809h);
                }
                C0103d.V(c0809h13, c0127p, qVarD19);
                c0127p.V(-775143316);
                if (str8 != null) {
                    M.b(str8, null, aVar.f5179h, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5203j, 0L, 0L, y.f1774j, null, null, 0L, 0L, null, null, 16777211), c0127p, (i12 >> 21) & 14, 0, 65530);
                    i16 = 2;
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 2));
                } else {
                    i16 = 2;
                }
                c0127p.q(false);
                q qVarG4 = g0.f10851b.g(1.0f, true);
                H hE4 = AbstractC0790n.e(V.b.f3661d, false);
                i17 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N16 = c0127p.n();
                q qVarD110 = V.a.d(c0127p, qVarG4);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h11, c0127p, hE4);
                C0103d.V(c0809h12, c0127p, interfaceC0124n0N16);
                if (c0127p.f2058O) {
                    p046m0.a.h(i17, c0127p, i17, c0809h);
                } else {
                    p046m0.a.h(i17, c0127p, i17, c0809h);
                }
                C0103d.V(c0809h13, c0127p, qVarD110);
                c0127p.V(-1345458363);
                if (str2.length() == 0) {
                    J jB4 = J.b(bVar.f5204k, 0L, L(13.5d), null, null, null, 0L, 0L, null, null, 16777213);
                    if (z5) {
                        i19 = 1;
                    } else {
                        i19 = i16;
                    }
                    M.b(str3, null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 2, false, i19, 0, null, jB4, c0127p, (i12 >> 9) & 14, 48, 55290);
                }
                c0127p.q(false);
                if (z5) {
                    i18 = 1;
                } else {
                    i18 = 4;
                }
                int i26 = i12 >> 3;
                AbstractC0931k.a(str2, cVar, androidx.compose.foundation.layout.a.h(nVar, 1.0f), false, false, new J(aVar.f5173b, M(14), null, null, null, 0L, 0, 0L, 16777212), null, null, z5, i18, 0, null, null, null, new S(aVar.f5179h), null, c0127p, (i26 & 112) | (i26 & 14) | RendererCapabilities.DECODER_SUPPORT_MASK | ((i12 << 9) & 234881024), 0, 48344);
                c0127p.q(true);
                c0127p.q(true);
                c0127p.V(415291898);
                if (str9 != null) {
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 4));
                    nVar2 = nVar;
                    M.b(str9, null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5204k, 0L, M(11), null, null, null, 0L, 0L, null, null, 16777213), c0127p, (i12 >> 24) & 14, 0, 65530);
                } else {
                    nVar2 = nVar;
                }
                c0127p.q(false);
                c0127p.q(true);
                qVar2 = nVar2;
                z6 = z5;
                str10 = str8;
                str11 = str9;
            } else {
                nVar = V.n.f3688a;
                if (i22 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                if (i8 != 0) {
                    str8 = null;
                } else {
                    str8 = str6;
                }
                if (i10 != 0) {
                    str9 = null;
                } else {
                    str9 = str7;
                }
                aVar = (W1.a) c0127p.l(W1.c.f5208c);
                bVar = (W1.b) c0127p.l(W1.c.f5209d);
                C0798w c0798wA5 = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
                i13 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N17 = c0127p.n();
                q qVarD111 = V.a.d(c0127p, nVar);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0809h c0809h14 = C0811j.f11351f;
                C0103d.V(c0809h14, c0127p, c0798wA5);
                C0809h c0809h15 = C0811j.f11350e;
                C0103d.V(c0809h15, c0127p, interfaceC0124n0N17);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i13, c0127p, i13, c0809h);
                } else {
                    p046m0.a.h(i13, c0127p, i13, c0809h);
                }
                C0809h c0809h16 = C0811j.f11349d;
                C0103d.V(c0809h16, c0127p, qVarD111);
                q qVarH5 = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
                hVar = V.b.f3671n;
                e0 e0VarB9 = d0.b(AbstractC0785i.f10864f, hVar, c0127p, 54);
                i14 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N18 = c0127p.n();
                q qVarD112 = V.a.d(c0127p, qVarH5);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h14, c0127p, e0VarB9);
                C0103d.V(c0809h15, c0127p, interfaceC0124n0N18);
                if (c0127p.f2058O) {
                    p046m0.a.h(i14, c0127p, i14, c0809h);
                } else {
                    p046m0.a.h(i14, c0127p, i14, c0809h);
                }
                C0103d.V(c0809h16, c0127p, qVarD112);
                M.b(str, null, aVar.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5198e, 0L, M(10), null, null, null, L(0.7d), 0L, null, null, 16777085), c0127p, i12 & 14, 0, 65530);
                M.b(str2.length() + "/" + i4, null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5198e, 0L, M(9), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 0, 0, 65530);
                c0127p.q(true);
                float f14 = (float) 14;
                q qVarN5 = G2.a.n(B.j.e(nVar, (float) 5, c0127p, nVar, 1.0f), p086x.e.a(f14));
                if (aVar.f5172a) {
                    j4 = C0518u.f7295d;
                    f4 = 0.06f;
                } else {
                    j4 = C0518u.f7295d;
                    f4 = 0.62f;
                }
                q qVarD113 = p013d1.S.d(androidx.compose.foundation.a.b(qVarN5, C0518u.c(f4, j4), AbstractC0514p.f7286a), 1, aVar.f5177f, p086x.e.a(f14));
                float f15 = 12;
                if (z5) {
                    f5 = 11;
                } else {
                    f5 = 10;
                }
                q qVarO5 = androidx.compose.foundation.layout.a.o(qVarD113, f15, f5);
                if (z5) {
                    hVar2 = hVar;
                } else {
                    hVar2 = V.b.f3670m;
                }
                e0 e0VarB10 = d0.b(AbstractC0785i.f10859a, hVar2, c0127p, 0);
                i15 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N19 = c0127p.n();
                q qVarD114 = V.a.d(c0127p, qVarO5);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h14, c0127p, e0VarB10);
                C0103d.V(c0809h15, c0127p, interfaceC0124n0N19);
                if (c0127p.f2058O) {
                    p046m0.a.h(i15, c0127p, i15, c0809h);
                } else {
                    p046m0.a.h(i15, c0127p, i15, c0809h);
                }
                C0103d.V(c0809h16, c0127p, qVarD114);
                c0127p.V(-775143316);
                if (str8 != null) {
                    M.b(str8, null, aVar.f5179h, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5203j, 0L, 0L, y.f1774j, null, null, 0L, 0L, null, null, 16777211), c0127p, (i12 >> 21) & 14, 0, 65530);
                    i16 = 2;
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 2));
                } else {
                    i16 = 2;
                }
                c0127p.q(false);
                q qVarG5 = g0.f10851b.g(1.0f, true);
                H hE5 = AbstractC0790n.e(V.b.f3661d, false);
                i17 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N110 = c0127p.n();
                q qVarD115 = V.a.d(c0127p, qVarG5);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h14, c0127p, hE5);
                C0103d.V(c0809h15, c0127p, interfaceC0124n0N110);
                if (c0127p.f2058O) {
                    p046m0.a.h(i17, c0127p, i17, c0809h);
                } else {
                    p046m0.a.h(i17, c0127p, i17, c0809h);
                }
                C0103d.V(c0809h16, c0127p, qVarD115);
                c0127p.V(-1345458363);
                if (str2.length() == 0) {
                    J jB5 = J.b(bVar.f5204k, 0L, L(13.5d), null, null, null, 0L, 0L, null, null, 16777213);
                    if (z5) {
                        i19 = 1;
                    } else {
                        i19 = i16;
                    }
                    M.b(str3, null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 2, false, i19, 0, null, jB5, c0127p, (i12 >> 9) & 14, 48, 55290);
                }
                c0127p.q(false);
                if (z5) {
                    i18 = 1;
                } else {
                    i18 = 4;
                }
                int i27 = i12 >> 3;
                AbstractC0931k.a(str2, cVar, androidx.compose.foundation.layout.a.h(nVar, 1.0f), false, false, new J(aVar.f5173b, M(14), null, null, null, 0L, 0, 0L, 16777212), null, null, z5, i18, 0, null, null, null, new S(aVar.f5179h), null, c0127p, (i27 & 112) | (i27 & 14) | RendererCapabilities.DECODER_SUPPORT_MASK | ((i12 << 9) & 234881024), 0, 48344);
                c0127p.q(true);
                c0127p.q(true);
                c0127p.V(415291898);
                if (str9 != null) {
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 4));
                    nVar2 = nVar;
                    M.b(str9, null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5204k, 0L, M(11), null, null, null, 0L, 0L, null, null, 16777213), c0127p, (i12 >> 24) & 14, 0, 65530);
                } else {
                    nVar2 = nVar;
                }
                c0127p.q(false);
                c0127p.q(true);
                qVar2 = nVar2;
                z6 = z5;
                str10 = str8;
                str11 = str9;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new D2.e() { // from class: V1.E3
                    @Override // D2.e
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iZ = C0103d.Z(i5 | 1);
                        String str12 = str;
                        String str13 = str3;
                        String str14 = str11;
                        p3.l.m(str12, str2, cVar, str13, qVar2, z6, i4, str10, str14, (C0127p) obj, iZ, i6);
                        return p064q2.y.f10150a;
                    }
                };
            }
        }
        i21 |= 12582912;
        str6 = str4;
        i10 = i6 & 256;
        if (i10 != 0) {
            i21 |= 100663296;
            str7 = str5;
        } else {
            str7 = str5;
            if ((i5 & 100663296) == 0) {
                if (c0127p.g(str7)) {
                    i11 = C.BUFFER_FLAG_NOT_DEPENDED_ON;
                } else {
                    i11 = 33554432;
                }
                i21 |= i11;
            }
        }
        i12 = i21;
        if ((i12 & 38347923) == 38347922) {
            nVar = V.n.f3688a;
            if (i22 != 0) {
                z5 = true;
            } else {
                z5 = z4;
            }
            if (i8 != 0) {
                str8 = null;
            } else {
                str8 = str6;
            }
            if (i10 != 0) {
                str9 = null;
            } else {
                str9 = str7;
            }
            aVar = (W1.a) c0127p.l(W1.c.f5208c);
            bVar = (W1.b) c0127p.l(W1.c.f5209d);
            C0798w c0798wA6 = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
            i13 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N111 = c0127p.n();
            q qVarD116 = V.a.d(c0127p, nVar);
            InterfaceC0812k.f11355c.getClass();
            c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0809h c0809h17 = C0811j.f11351f;
            C0103d.V(c0809h17, c0127p, c0798wA6);
            C0809h c0809h18 = C0811j.f11350e;
            C0103d.V(c0809h18, c0127p, interfaceC0124n0N111);
            c0809h = C0811j.f11352g;
            if (c0127p.f2058O) {
                p046m0.a.h(i13, c0127p, i13, c0809h);
            } else {
                p046m0.a.h(i13, c0127p, i13, c0809h);
            }
            C0809h c0809h19 = C0811j.f11349d;
            C0103d.V(c0809h19, c0127p, qVarD116);
            q qVarH6 = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
            hVar = V.b.f3671n;
            e0 e0VarB11 = d0.b(AbstractC0785i.f10864f, hVar, c0127p, 54);
            i14 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N112 = c0127p.n();
            q qVarD117 = V.a.d(c0127p, qVarH6);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h17, c0127p, e0VarB11);
            C0103d.V(c0809h18, c0127p, interfaceC0124n0N112);
            if (c0127p.f2058O) {
                p046m0.a.h(i14, c0127p, i14, c0809h);
            } else {
                p046m0.a.h(i14, c0127p, i14, c0809h);
            }
            C0103d.V(c0809h19, c0127p, qVarD117);
            M.b(str, null, aVar.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5198e, 0L, M(10), null, null, null, L(0.7d), 0L, null, null, 16777085), c0127p, i12 & 14, 0, 65530);
            M.b(str2.length() + "/" + i4, null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5198e, 0L, M(9), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 0, 0, 65530);
            c0127p.q(true);
            float f16 = (float) 14;
            q qVarN6 = G2.a.n(B.j.e(nVar, (float) 5, c0127p, nVar, 1.0f), p086x.e.a(f16));
            if (aVar.f5172a) {
                j4 = C0518u.f7295d;
                f4 = 0.06f;
            } else {
                j4 = C0518u.f7295d;
                f4 = 0.62f;
            }
            q qVarD118 = p013d1.S.d(androidx.compose.foundation.a.b(qVarN6, C0518u.c(f4, j4), AbstractC0514p.f7286a), 1, aVar.f5177f, p086x.e.a(f16));
            float f17 = 12;
            if (z5) {
                f5 = 11;
            } else {
                f5 = 10;
            }
            q qVarO6 = androidx.compose.foundation.layout.a.o(qVarD118, f17, f5);
            if (z5) {
                hVar2 = hVar;
            } else {
                hVar2 = V.b.f3670m;
            }
            e0 e0VarB12 = d0.b(AbstractC0785i.f10859a, hVar2, c0127p, 0);
            i15 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N113 = c0127p.n();
            q qVarD119 = V.a.d(c0127p, qVarO6);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h17, c0127p, e0VarB12);
            C0103d.V(c0809h18, c0127p, interfaceC0124n0N113);
            if (c0127p.f2058O) {
                p046m0.a.h(i15, c0127p, i15, c0809h);
            } else {
                p046m0.a.h(i15, c0127p, i15, c0809h);
            }
            C0103d.V(c0809h19, c0127p, qVarD119);
            c0127p.V(-775143316);
            if (str8 != null) {
                M.b(str8, null, aVar.f5179h, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5203j, 0L, 0L, y.f1774j, null, null, 0L, 0L, null, null, 16777211), c0127p, (i12 >> 21) & 14, 0, 65530);
                i16 = 2;
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 2));
            } else {
                i16 = 2;
            }
            c0127p.q(false);
            q qVarG6 = g0.f10851b.g(1.0f, true);
            H hE6 = AbstractC0790n.e(V.b.f3661d, false);
            i17 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N114 = c0127p.n();
            q qVarD1110 = V.a.d(c0127p, qVarG6);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h17, c0127p, hE6);
            C0103d.V(c0809h18, c0127p, interfaceC0124n0N114);
            if (c0127p.f2058O) {
                p046m0.a.h(i17, c0127p, i17, c0809h);
            } else {
                p046m0.a.h(i17, c0127p, i17, c0809h);
            }
            C0103d.V(c0809h19, c0127p, qVarD1110);
            c0127p.V(-1345458363);
            if (str2.length() == 0) {
                J jB6 = J.b(bVar.f5204k, 0L, L(13.5d), null, null, null, 0L, 0L, null, null, 16777213);
                if (z5) {
                    i19 = 1;
                } else {
                    i19 = i16;
                }
                M.b(str3, null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 2, false, i19, 0, null, jB6, c0127p, (i12 >> 9) & 14, 48, 55290);
            }
            c0127p.q(false);
            if (z5) {
                i18 = 1;
            } else {
                i18 = 4;
            }
            int i28 = i12 >> 3;
            AbstractC0931k.a(str2, cVar, androidx.compose.foundation.layout.a.h(nVar, 1.0f), false, false, new J(aVar.f5173b, M(14), null, null, null, 0L, 0, 0L, 16777212), null, null, z5, i18, 0, null, null, null, new S(aVar.f5179h), null, c0127p, (i28 & 112) | (i28 & 14) | RendererCapabilities.DECODER_SUPPORT_MASK | ((i12 << 9) & 234881024), 0, 48344);
            c0127p.q(true);
            c0127p.q(true);
            c0127p.V(415291898);
            if (str9 != null) {
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 4));
                nVar2 = nVar;
                M.b(str9, null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5204k, 0L, M(11), null, null, null, 0L, 0L, null, null, 16777213), c0127p, (i12 >> 24) & 14, 0, 65530);
            } else {
                nVar2 = nVar;
            }
            c0127p.q(false);
            c0127p.q(true);
            qVar2 = nVar2;
            z6 = z5;
            str10 = str8;
            str11 = str9;
        } else {
            nVar = V.n.f3688a;
            if (i22 != 0) {
                z5 = true;
            } else {
                z5 = z4;
            }
            if (i8 != 0) {
                str8 = null;
            } else {
                str8 = str6;
            }
            if (i10 != 0) {
                str9 = null;
            } else {
                str9 = str7;
            }
            aVar = (W1.a) c0127p.l(W1.c.f5208c);
            bVar = (W1.b) c0127p.l(W1.c.f5209d);
            C0798w c0798wA7 = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
            i13 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N115 = c0127p.n();
            q qVarD1111 = V.a.d(c0127p, nVar);
            InterfaceC0812k.f11355c.getClass();
            c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0809h c0809h110 = C0811j.f11351f;
            C0103d.V(c0809h110, c0127p, c0798wA7);
            C0809h c0809h111 = C0811j.f11350e;
            C0103d.V(c0809h111, c0127p, interfaceC0124n0N115);
            c0809h = C0811j.f11352g;
            if (c0127p.f2058O) {
                p046m0.a.h(i13, c0127p, i13, c0809h);
            } else {
                p046m0.a.h(i13, c0127p, i13, c0809h);
            }
            C0809h c0809h112 = C0811j.f11349d;
            C0103d.V(c0809h112, c0127p, qVarD1111);
            q qVarH7 = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
            hVar = V.b.f3671n;
            e0 e0VarB13 = d0.b(AbstractC0785i.f10864f, hVar, c0127p, 54);
            i14 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N116 = c0127p.n();
            q qVarD1112 = V.a.d(c0127p, qVarH7);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h110, c0127p, e0VarB13);
            C0103d.V(c0809h111, c0127p, interfaceC0124n0N116);
            if (c0127p.f2058O) {
                p046m0.a.h(i14, c0127p, i14, c0809h);
            } else {
                p046m0.a.h(i14, c0127p, i14, c0809h);
            }
            C0103d.V(c0809h112, c0127p, qVarD1112);
            M.b(str, null, aVar.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5198e, 0L, M(10), null, null, null, L(0.7d), 0L, null, null, 16777085), c0127p, i12 & 14, 0, 65530);
            M.b(str2.length() + "/" + i4, null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5198e, 0L, M(9), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 0, 0, 65530);
            c0127p.q(true);
            float f18 = (float) 14;
            q qVarN7 = G2.a.n(B.j.e(nVar, (float) 5, c0127p, nVar, 1.0f), p086x.e.a(f18));
            if (aVar.f5172a) {
                j4 = C0518u.f7295d;
                f4 = 0.06f;
            } else {
                j4 = C0518u.f7295d;
                f4 = 0.62f;
            }
            q qVarD1113 = p013d1.S.d(androidx.compose.foundation.a.b(qVarN7, C0518u.c(f4, j4), AbstractC0514p.f7286a), 1, aVar.f5177f, p086x.e.a(f18));
            float f19 = 12;
            if (z5) {
                f5 = 11;
            } else {
                f5 = 10;
            }
            q qVarO7 = androidx.compose.foundation.layout.a.o(qVarD1113, f19, f5);
            if (z5) {
                hVar2 = hVar;
            } else {
                hVar2 = V.b.f3670m;
            }
            e0 e0VarB14 = d0.b(AbstractC0785i.f10859a, hVar2, c0127p, 0);
            i15 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N117 = c0127p.n();
            q qVarD1114 = V.a.d(c0127p, qVarO7);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h110, c0127p, e0VarB14);
            C0103d.V(c0809h111, c0127p, interfaceC0124n0N117);
            if (c0127p.f2058O) {
                p046m0.a.h(i15, c0127p, i15, c0809h);
            } else {
                p046m0.a.h(i15, c0127p, i15, c0809h);
            }
            C0103d.V(c0809h112, c0127p, qVarD1114);
            c0127p.V(-775143316);
            if (str8 != null) {
                M.b(str8, null, aVar.f5179h, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5203j, 0L, 0L, y.f1774j, null, null, 0L, 0L, null, null, 16777211), c0127p, (i12 >> 21) & 14, 0, 65530);
                i16 = 2;
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 2));
            } else {
                i16 = 2;
            }
            c0127p.q(false);
            q qVarG7 = g0.f10851b.g(1.0f, true);
            H hE7 = AbstractC0790n.e(V.b.f3661d, false);
            i17 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N118 = c0127p.n();
            q qVarD1115 = V.a.d(c0127p, qVarG7);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h110, c0127p, hE7);
            C0103d.V(c0809h111, c0127p, interfaceC0124n0N118);
            if (c0127p.f2058O) {
                p046m0.a.h(i17, c0127p, i17, c0809h);
            } else {
                p046m0.a.h(i17, c0127p, i17, c0809h);
            }
            C0103d.V(c0809h112, c0127p, qVarD1115);
            c0127p.V(-1345458363);
            if (str2.length() == 0) {
                J jB7 = J.b(bVar.f5204k, 0L, L(13.5d), null, null, null, 0L, 0L, null, null, 16777213);
                if (z5) {
                    i19 = 1;
                } else {
                    i19 = i16;
                }
                M.b(str3, null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 2, false, i19, 0, null, jB7, c0127p, (i12 >> 9) & 14, 48, 55290);
            }
            c0127p.q(false);
            if (z5) {
                i18 = 1;
            } else {
                i18 = 4;
            }
            int i29 = i12 >> 3;
            AbstractC0931k.a(str2, cVar, androidx.compose.foundation.layout.a.h(nVar, 1.0f), false, false, new J(aVar.f5173b, M(14), null, null, null, 0L, 0, 0L, 16777212), null, null, z5, i18, 0, null, null, null, new S(aVar.f5179h), null, c0127p, (i29 & 112) | (i29 & 14) | RendererCapabilities.DECODER_SUPPORT_MASK | ((i12 << 9) & 234881024), 0, 48344);
            c0127p.q(true);
            c0127p.q(true);
            c0127p.V(415291898);
            if (str9 != null) {
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 4));
                nVar2 = nVar;
                M.b(str9, null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5204k, 0L, M(11), null, null, null, 0L, 0L, null, null, 16777213), c0127p, (i12 >> 24) & 14, 0, 65530);
            } else {
                nVar2 = nVar;
            }
            c0127p.q(false);
            c0127p.q(true);
            qVar2 = nVar2;
            z6 = z5;
            str10 = str8;
            str11 = str9;
        }
        c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new D2.e() { // from class: V1.E3
                @Override // D2.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = C0103d.Z(i5 | 1);
                    String str12 = str;
                    String str13 = str3;
                    String str14 = str11;
                    p3.l.m(str12, str2, cVar, str13, qVar2, z6, i4, str10, str14, (C0127p) obj, iZ, i6);
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    public static final boolean n(String str) {
        for (int i4 = 0; i4 < str.length(); i4++) {
            char cCharAt = str.charAt(i4);
            if (E2.l.f(cCharAt, 128) >= 0 || Character.isLetter(cCharAt)) {
                return true;
            }
        }
        return false;
    }

    public static final int o(int i4) {
        if (i4 < 8191) {
            return 262142;
        }
        if (i4 < 32767) {
            return WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE;
        }
        if (i4 < 65535) {
            return 32766;
        }
        if (i4 < 262143) {
            return 8190;
        }
        throw new IllegalArgumentException(B.j.j("Can't represent a size of ", " in Constraints", i4));
    }

    public static final q p(q qVar, float f4) {
        return f4 == 1.0f ? qVar : androidx.compose.ui.graphics.a.b(qVar, f4, 0.0f, null, true, 126971);
    }

    public static void q(String str) {
        if (str.length() > 127) {
            str = str.substring(0, 127);
        }
        Trace.beginSection(str);
    }

    public static final int r(int i4) {
        if (i4 < 8191) {
            return 13;
        }
        if (i4 < 32767) {
            return 15;
        }
        if (i4 < 65535) {
            return 16;
        }
        return i4 < 262143 ? 18 : 255;
    }

    public static final void v(long j4) {
        if (U(j4)) {
            throw new IllegalArgumentException("Cannot perform operation for Unspecified type.");
        }
    }

    public static void w(String str, Object obj) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static final long x(long j4, long j5) {
        return d.f(E1.b.C((int) (j5 >> 32), P0.a.j(j4), P0.a.h(j4)), E1.b.C((int) (j5 & 4294967295L), P0.a.i(j4), P0.a.g(j4)));
    }

    public static final long y(long j4, long j5) {
        return d(E1.b.C(P0.a.j(j5), P0.a.j(j4), P0.a.h(j4)), E1.b.C(P0.a.h(j5), P0.a.j(j4), P0.a.h(j4)), E1.b.C(P0.a.i(j5), P0.a.i(j4), P0.a.g(j4)), E1.b.C(P0.a.g(j5), P0.a.i(j4), P0.a.g(j4)));
    }

    public static final int z(int i4, long j4) {
        return E1.b.C(i4, P0.a.i(j4), P0.a.g(j4));
    }

    public abstract void X(T0.f fVar, T0.f fVar2);

    public abstract void Y(T0.f fVar, Thread thread);

    public abstract boolean s(T0.g gVar, T0.c cVar, T0.c cVar2);

    public abstract boolean t(T0.g gVar, Object obj, Object obj2);

    public abstract boolean u(T0.g gVar, T0.f fVar, T0.f fVar2);
}
