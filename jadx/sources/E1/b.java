package E1;

import B.j;
import B0.i;
import B0.t;
import C.C0031o;
import C.C0032p;
import C.C0033q;
import C.C0035t;
import C.C0036u;
import C.InterfaceC0027k;
import D0.E;
import D0.I;
import D0.J;
import D0.n;
import E2.l;
import E2.z;
import G.AbstractC0078n;
import G.M;
import I0.C0084a;
import I0.s;
import I0.u;
import I0.v;
import I0.x;
import I0.y;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.C0133s0;
import J.InterfaceC0102c0;
import J.InterfaceC0124n0;
import J.W;
import J0.w;
import N2.o;
import O0.g;
import Q2.AbstractC0180y;
import R.f;
import V.h;
import V.q;
import V1.C0;
import V1.C0222d;
import V1.C0224d1;
import V1.C0239g1;
import V1.C0244h1;
import V1.C0246h3;
import V1.C0249i1;
import V1.C0282p;
import V1.C0296s;
import V1.C0316w;
import V1.C0318w1;
import V1.L;
import V1.L3;
import V1.O0;
import V1.O3;
import V1.P;
import V1.P3;
import V1.S2;
import V1.U0;
import V1.V0;
import V1.X2;
import V1.Z0;
import V1.j4;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.inputmethod.ExtractedText;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.media3.common.C;
import androidx.media3.common.util.Log;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.session.legacy.MediaSessionCompat;
import androidx.versionedparcelable.ParcelImpl;
import com.ar.music.app.data.ImportedPayload;
import com.ar.music.app.data.LibrarySnapshot;
import com.ar.music.app.data.ModelsKt;
import com.ar.music.app.data.MoodDef;
import com.ar.music.app.data.MoodsKt;
import com.ar.music.app.data.ProfileKt;
import com.ar.music.app.data.ProfileTheme;
import com.ar.music.app.data.Track;
import com.ar.music.app.data.UserProfile;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p009c0.S;
import p013d1.AbstractC0551d;
import p031i0.C0620e;
import p031i0.C0621f;
import p031i0.G;
import p064q2.k;
import p067r2.m;
import p069s0.H;
import p069s0.r;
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
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;
import p081v0.N0;
import p090y.C0914b0;
import p090y.D0;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static C0621f f829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static C0621f f830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static C0621f f831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static C0621f f832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static C0621f f833e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static C0621f f834f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static C0621f f835g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static C0621f f836h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static C0621f f837i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f838j = 0;

    public static double A(double d4, double d5, double d6) {
        if (d5 <= d6) {
            if (d4 < d5) {
                return d5;
            }
            return d4 > d6 ? d6 : d4;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d6 + " is less than minimum " + d5 + '.');
    }

    public static float B(float f4, float f5, float f6) {
        if (f5 <= f6) {
            if (f4 < f5) {
                return f5;
            }
            return f4 > f6 ? f6 : f4;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f6 + " is less than minimum " + f5 + '.');
    }

    public static int C(int i4, int i5, int i6) {
        if (i5 <= i6) {
            if (i4 < i5) {
                return i5;
            }
            return i4 > i6 ? i6 : i4;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i6 + " is less than minimum " + i5 + '.');
    }

    public static long D(long j4, long j5, long j6) {
        if (j5 <= j6) {
            if (j4 < j5) {
                return j5;
            }
            return j4 > j6 ? j6 : j4;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j6 + " is less than minimum " + j5 + '.');
    }

    public static int E(int i4, int i5) {
        if (i5 <= 1073741823) {
            return Math.min(Math.max(i4, i5), 1073741823);
        }
        throw new IllegalArgumentException(p046m0.d.a0("min (%s) must be less than or equal to max (%s)", Integer.valueOf(i5), 1073741823));
    }

    public static boolean F(String str, String str2) {
        char c4;
        int length = str.length();
        if (str == str2) {
            return true;
        }
        if (length != str2.length()) {
            return false;
        }
        for (int i4 = 0; i4 < length; i4++) {
            char cCharAt = str.charAt(i4);
            char cCharAt2 = str2.charAt(i4);
            if (cCharAt != cCharAt2 && ((c4 = (char) ((cCharAt | ' ') - 97)) >= 26 || c4 != ((char) ((cCharAt2 | ' ') - 97)))) {
                return false;
            }
        }
        return true;
    }

    public static int G(byte[] bArr) {
        boolean z3 = bArr.length >= 4;
        int length = bArr.length;
        if (!z3) {
            throw new IllegalArgumentException(p046m0.d.a0("array too small: %s < %s", Integer.valueOf(length), 4));
        }
        return (bArr[3] & 255) | (bArr[0] << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8);
    }

    public static final C0621f H() {
        C0621f c0621f = f829a;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.Album", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = G.f8411a;
        S s3 = new S(C0518u.f7293b);
        z zVarD = j.d(12.0f, 2.0f);
        zVarD.g(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        zVarD.o(4.48f, 10.0f, 10.0f, 10.0f);
        zVarD.o(10.0f, -4.48f, 10.0f, -10.0f);
        zVarD.n(17.52f, 2.0f, 12.0f, 2.0f);
        zVarD.f();
        zVarD.m(12.0f, 16.5f);
        zVarD.h(-2.49f, 0.0f, -4.5f, -2.01f, -4.5f, -4.5f);
        zVarD.n(9.51f, 7.5f, 12.0f, 7.5f);
        zVarD.o(4.5f, 2.01f, 4.5f, 4.5f);
        zVarD.o(-2.01f, 4.5f, -4.5f, 4.5f);
        zVarD.f();
        zVarD.m(12.0f, 11.0f);
        zVarD.h(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        zVarD.o(0.45f, 1.0f, 1.0f, 1.0f);
        zVarD.o(1.0f, -0.45f, 1.0f, -1.0f);
        zVarD.o(-0.45f, -1.0f, -1.0f, -1.0f);
        zVarD.f();
        C0620e.a(c0620e, zVarD.f883d, s3);
        C0621f c0621fB = c0620e.b();
        f829a = c0621fB;
        return c0621fB;
    }

    public static final int I(Bitmap bitmap) {
        int i4;
        if (bitmap.isRecycled()) {
            throw new IllegalStateException(("Cannot obtain size for recycled bitmap: " + bitmap + " [" + bitmap.getWidth() + " x " + bitmap.getHeight() + "] + " + bitmap.getConfig()).toString());
        }
        try {
            return bitmap.getAllocationByteCount();
        } catch (Exception unused) {
            int height = bitmap.getHeight() * bitmap.getWidth();
            Bitmap.Config config = bitmap.getConfig();
            if (config == Bitmap.Config.ALPHA_8) {
                i4 = 1;
            } else if (config == Bitmap.Config.RGB_565 || config == Bitmap.Config.ARGB_4444) {
                i4 = 2;
            } else {
                i4 = config == Bitmap.Config.RGBA_F16 ? 8 : 4;
            }
            return i4 * height;
        }
    }

    public static final C0621f J() {
        C0621f c0621f = f830b;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.DownloadDone", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = G.f8411a;
        S s3 = new S(C0518u.f7293b);
        z zVar = new z(3, false);
        zVar.m(6.0f, 18.0f);
        zVar.j(12.0f);
        zVar.h(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        zVar.o(-0.45f, 1.0f, -1.0f, 1.0f);
        zVar.k(6.0f, 20.0f);
        zVar.h(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        zVar.o(0.45f, -1.0f, 1.0f, -1.0f);
        zVar.f();
        zVar.m(11.01f, 13.9f);
        zVar.h(-0.78f, 0.77f, -2.04f, 0.77f, -2.82f, -0.01f);
        zVar.k(6.0f, 11.7f);
        zVar.h(-0.55f, -0.55f, -0.54f, -1.44f, 0.03f, -1.97f);
        zVar.h(0.54f, -0.52f, 1.4f, -0.5f, 1.92f, 0.02f);
        zVar.k(9.6f, 11.4f);
        zVar.l(6.43f, -6.43f);
        zVar.h(0.54f, -0.54f, 1.41f, -0.54f, 1.95f, 0.0f);
        zVar.l(0.04f, 0.04f);
        zVar.h(0.54f, 0.54f, 0.54f, 1.42f, -0.01f, 1.96f);
        zVar.l(-7.0f, 6.93f);
        zVar.f();
        C0620e.a(c0620e, zVar.f883d, s3);
        C0621f c0621fB = c0620e.b();
        f830b = c0621fB;
        return c0621fB;
    }

    public static final Class K(L2.b bVar) {
        l.e("<this>", bVar);
        Class clsA = ((E2.e) bVar).a();
        l.c("null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>", clsA);
        return clsA;
    }

    public static final Class L(L2.b bVar) {
        l.e("<this>", bVar);
        Class clsA = ((E2.e) bVar).a();
        if (!clsA.isPrimitive()) {
            return clsA;
        }
        String name = clsA.getName();
        switch (name.hashCode()) {
            case -1325958191:
                return !name.equals("double") ? clsA : Double.class;
            case 104431:
                return !name.equals("int") ? clsA : Integer.class;
            case 3039496:
                return !name.equals("byte") ? clsA : Byte.class;
            case 3052374:
                return !name.equals("char") ? clsA : Character.class;
            case 3327612:
                return !name.equals("long") ? clsA : Long.class;
            case 3625364:
                return !name.equals("void") ? clsA : Void.class;
            case 64711720:
                return !name.equals("boolean") ? clsA : Boolean.class;
            case 97526364:
                return !name.equals("float") ? clsA : Float.class;
            case 109413500:
                return !name.equals("short") ? clsA : Short.class;
            default:
                return clsA;
        }
    }

    public static final int M(n nVar, long j4, N0 n4) {
        float f4 = n4 != null ? n4.f() : 0.0f;
        int iC = nVar.c(p005b0.c.e(j4));
        if (p005b0.c.e(j4) < nVar.d(iC) - f4 || p005b0.c.e(j4) > nVar.b(iC) + f4 || p005b0.c.d(j4) < (-f4) || p005b0.c.d(j4) > nVar.f680d + f4) {
            return -1;
        }
        return iC;
    }

    public static final C0621f N() {
        C0621f c0621f = f833e;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.MoreHoriz", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = G.f8411a;
        S s3 = new S(C0518u.f7293b);
        z zVarD = j.d(6.0f, 10.0f);
        zVarD.h(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        zVarD.o(0.9f, 2.0f, 2.0f, 2.0f);
        zVarD.o(2.0f, -0.9f, 2.0f, -2.0f);
        zVarD.o(-0.9f, -2.0f, -2.0f, -2.0f);
        zVarD.f();
        zVarD.m(18.0f, 10.0f);
        zVarD.h(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        zVarD.o(0.9f, 2.0f, 2.0f, 2.0f);
        zVarD.o(2.0f, -0.9f, 2.0f, -2.0f);
        zVarD.o(-0.9f, -2.0f, -2.0f, -2.0f);
        zVarD.f();
        zVarD.m(12.0f, 10.0f);
        zVarD.h(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        zVarD.o(0.9f, 2.0f, 2.0f, 2.0f);
        zVarD.o(2.0f, -0.9f, 2.0f, -2.0f);
        zVarD.o(-0.9f, -2.0f, -2.0f, -2.0f);
        zVarD.f();
        C0620e.a(c0620e, zVarD.f883d, s3);
        C0621f c0621fB = c0620e.b();
        f833e = c0621fB;
        return c0621fB;
    }

    public static final Object O(i iVar, t tVar) {
        Object obj = iVar.f284d.get(tVar);
        if (obj == null) {
            return null;
        }
        return obj;
    }

    public static final C0621f P() {
        C0621f c0621f = f834f;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.Person", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = G.f8411a;
        S s3 = new S(C0518u.f7293b);
        z zVarD = j.d(12.0f, 12.0f);
        zVarD.h(2.21f, 0.0f, 4.0f, -1.79f, 4.0f, -4.0f);
        zVarD.o(-1.79f, -4.0f, -4.0f, -4.0f);
        zVarD.o(-4.0f, 1.79f, -4.0f, 4.0f);
        zVarD.o(1.79f, 4.0f, 4.0f, 4.0f);
        zVarD.f();
        zVarD.m(12.0f, 14.0f);
        zVarD.h(-2.67f, 0.0f, -8.0f, 1.34f, -8.0f, 4.0f);
        zVarD.r(1.0f);
        zVarD.h(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        zVarD.j(14.0f);
        zVarD.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        zVarD.r(-1.0f);
        zVarD.h(0.0f, -2.66f, -5.33f, -4.0f, -8.0f, -4.0f);
        zVarD.f();
        C0620e.a(c0620e, zVarD.f883d, s3);
        C0621f c0621fB = c0620e.b();
        f834f = c0621fB;
        return c0621fB;
    }

    public static final long Q(C0914b0 c0914b0, p005b0.d dVar, int i4) {
        D0 d0D = c0914b0.d();
        n nVar = d0D != null ? d0D.f12288a.f616b : null;
        r rVarC = c0914b0.c();
        return (nVar == null || rVarC == null) ? I.f625b : nVar.f(dVar.h(rVarC.M(0L)), i4, E.f604b);
    }

    public static final C0621f R() {
        C0621f c0621f = f835g;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.RemoveCircleOutline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = G.f8411a;
        S s3 = new S(C0518u.f7293b);
        z zVarD = j.d(7.0f, 12.0f);
        zVarD.h(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        zVarD.j(8.0f);
        zVarD.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        zVarD.o(-0.45f, -1.0f, -1.0f, -1.0f);
        zVarD.k(8.0f, 11.0f);
        zVarD.h(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        zVarD.f();
        zVarD.m(12.0f, 2.0f);
        zVarD.g(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        zVarD.o(4.48f, 10.0f, 10.0f, 10.0f);
        zVarD.o(10.0f, -4.48f, 10.0f, -10.0f);
        zVarD.n(17.52f, 2.0f, 12.0f, 2.0f);
        zVarD.f();
        zVarD.m(12.0f, 20.0f);
        zVarD.h(-4.41f, 0.0f, -8.0f, -3.59f, -8.0f, -8.0f);
        zVarD.o(3.59f, -8.0f, 8.0f, -8.0f);
        zVarD.o(8.0f, 3.59f, 8.0f, 8.0f);
        zVarD.o(-3.59f, 8.0f, -8.0f, 8.0f);
        zVarD.f();
        C0620e.a(c0620e, zVarD.f883d, s3);
        C0621f c0621fB = c0620e.b();
        f835g = c0621fB;
        return c0621fB;
    }

    public static e S(Bundle bundle) {
        try {
            Bundle bundle2 = (Bundle) bundle.getParcelable(MediaSessionCompat.KEY_SESSION2_TOKEN);
            if (bundle2 == null) {
                return null;
            }
            bundle2.setClassLoader(b.class.getClassLoader());
            Parcelable parcelable = bundle2.getParcelable(CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY);
            if (parcelable instanceof ParcelImpl) {
                return ((ParcelImpl) parcelable).f7050d;
            }
            throw new IllegalArgumentException("Invalid parcel");
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public static final C0621f T() {
        C0621f c0621f = f837i;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.VolumeUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = G.f8411a;
        S s3 = new S(C0518u.f7293b);
        z zVar = new z(3, false);
        zVar.m(3.0f, 10.0f);
        zVar.r(4.0f);
        zVar.h(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        zVar.j(3.0f);
        zVar.l(3.29f, 3.29f);
        zVar.h(0.63f, 0.63f, 1.71f, 0.18f, 1.71f, -0.71f);
        zVar.k(12.0f, 6.41f);
        zVar.h(0.0f, -0.89f, -1.08f, -1.34f, -1.71f, -0.71f);
        zVar.k(7.0f, 9.0f);
        zVar.k(4.0f, 9.0f);
        zVar.h(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        zVar.f();
        zVar.m(16.5f, 12.0f);
        zVar.h(0.0f, -1.77f, -1.02f, -3.29f, -2.5f, -4.03f);
        zVar.r(8.05f);
        zVar.h(1.48f, -0.73f, 2.5f, -2.25f, 2.5f, -4.02f);
        zVar.f();
        zVar.m(14.0f, 4.45f);
        zVar.r(0.2f);
        zVar.h(0.0f, 0.38f, 0.25f, 0.71f, 0.6f, 0.85f);
        zVar.g(17.18f, 6.53f, 19.0f, 9.06f, 19.0f, 12.0f);
        zVar.o(-1.82f, 5.47f, -4.4f, 6.5f);
        zVar.h(-0.36f, 0.14f, -0.6f, 0.47f, -0.6f, 0.85f);
        zVar.r(0.2f);
        zVar.h(0.0f, 0.63f, 0.63f, 1.07f, 1.21f, 0.85f);
        zVar.g(18.6f, 19.11f, 21.0f, 15.84f, 21.0f, 12.0f);
        zVar.o(-2.4f, -7.11f, -5.79f, -8.4f);
        zVar.h(-0.58f, -0.23f, -1.21f, 0.22f, -1.21f, 0.85f);
        zVar.f();
        C0620e.a(c0620e, zVar.f883d, s3);
        C0621f c0621fB = c0620e.b();
        f837i = c0621fB;
        return c0621fB;
    }

    public static final boolean U(int i4) {
        int type = Character.getType(i4);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    public static final boolean V(int i4) {
        return Character.isWhitespace(i4) || i4 == 160;
    }

    public static final boolean W(int i4) {
        int type;
        return (!V(i4) || (type = Character.getType(i4)) == 14 || type == 13 || i4 == 10) ? false : true;
    }

    public static final long X(float f4, long j4) {
        return (Float.isNaN(f4) || f4 >= 1.0f) ? j4 : C0518u.c(C0518u.e(j4) * f4, j4);
    }

    public static final String Y(List list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strResolveTrackMood = MoodsKt.resolveTrackMood((Track) it.next());
            Integer num = (Integer) linkedHashMap.get(strResolveTrackMood);
            linkedHashMap.put(strResolveTrackMood, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        }
        Set setEntrySet = linkedHashMap.entrySet();
        l.d("<get-entries>(...)", setEntrySet);
        List listU = p067r2.l.U(p067r2.l.T(setEntrySet, new C0249i1(new C0244h1(0), 0)), 2);
        ArrayList arrayList = new ArrayList(p067r2.n.y(listU, 10));
        Iterator it2 = listU.iterator();
        while (it2.hasNext()) {
            arrayList.add(ModelsKt.moodLabel((String) ((Map.Entry) it2.next()).getKey()));
        }
        String strM = p067r2.l.M(arrayList, " & ", null, null, null, 62);
        if (o.G0(strM)) {
            strM = "Your";
        }
        return strM + " picks · from your last " + list.size() + " " + (list.size() == 1 ? "play" : "plays");
    }

    public static int Z(long j4) {
        if (j4 > 2147483647L) {
            return Log.LOG_LEVEL_OFF;
        }
        if (j4 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j4;
    }

    public static final void a(String str, String str2, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(-592802923);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.g(str) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.g(str2) ? 32 : 16;
        }
        int i6 = i5;
        if ((i6 & 19) == 18 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.a aVar = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
            q qVarP = androidx.compose.foundation.layout.a.p(androidx.compose.foundation.layout.a.h(V.n.f3688a, 1.0f), 0.0f, 6, 1);
            e0 e0VarB = d0.b(AbstractC0785i.f10864f, V.b.f3670m, c0127p, 54);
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
            C0103d.V(C0811j.f11351f, c0127p, e0VarB);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
            C0809h c0809h = C0811j.f11352g;
            if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i7))) {
                p046m0.a.h(i7, c0127p, i7, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD);
            M.b(str, g0.f10851b.g(1.0f, true), aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar.f5204k, c0127p, i6 & 14, 0, 65528);
            M.b(str2, g0.f10851b.g(1.2f, true), aVar.f5173b, 0L, null, null, null, 0L, null, new g(6), 0L, 0, false, 2, 0, null, J.b(bVar.f5204k, 0L, 0L, y.f1773i, null, null, 0L, 0L, null, null, 16777211), c0127p, (i6 >> 3) & 14, 3072, 56824);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0222d(i4, 1, str, str2);
        }
    }

    public static K2.b a0(K2.d dVar, int i4) {
        l.e("<this>", dVar);
        boolean z3 = i4 > 0;
        Integer numValueOf = Integer.valueOf(i4);
        if (z3) {
            if (dVar.f2464f <= 0) {
                i4 = -i4;
            }
            return new K2.b(dVar.f2462d, dVar.f2463e, i4);
        }
        throw new IllegalArgumentException("Step must be positive, was: " + numValueOf + '.');
    }

    public static P0.c b() {
        return new P0.c(1.0f, 1.0f);
    }

    public static int[] b0(Collection collection) {
        if (collection instanceof p011c2.b) {
            p011c2.b bVar = (p011c2.b) collection;
            return Arrays.copyOfRange(bVar.f7312d, bVar.f7313e, bVar.f7314f);
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i4 = 0; i4 < length; i4++) {
            Object obj = array[i4];
            obj.getClass();
            iArr[i4] = ((Number) obj).intValue();
        }
        return iArr;
    }

    public static final void c(String str, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(-1640017712);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.g(str) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i5 & 3) == 2 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.a aVar = (W1.a) c0127p.l(W1.c.f5208c);
            h hVar = V.b.f3671n;
            C0782f c0782fH = AbstractC0785i.h(7);
            V.n nVar = V.n.f3688a;
            e0 e0VarB = d0.b(c0782fH, hVar, c0127p, 54);
            int i6 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            q qVarD = V.a.d(c0127p, nVar);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, e0VarB);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
            C0809h c0809h = C0811j.f11352g;
            if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i6))) {
                p046m0.a.h(i6, c0127p, i6, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD);
            AbstractC0078n.a(android.support.v4.media.session.b.M(), null, androidx.compose.foundation.layout.a.t(nVar, 13), aVar.f5182k, c0127p, 432);
            M.b(str, null, aVar.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((W1.b) c0127p.l(W1.c.f5209d)).f5204k, c0127p, i5 & 14, 0, 65530);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0316w(str, i4, 3);
        }
    }

    public static final ExtractedText c0(w wVar) {
        ExtractedText extractedText = new ExtractedText();
        String str = wVar.f2271a.f655a;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j4 = wVar.f2272b;
        extractedText.selectionStart = I.e(j4);
        extractedText.selectionEnd = I.d(j4);
        extractedText.flags = !o.w0(wVar.f2271a.f655a, '\n') ? 1 : 0;
        return extractedText;
    }

    public static C0084a d(String str, AssetManager assetManager, y yVar, int i4, int i5) {
        int i6 = (i5 & 8) != 0 ? 0 : i4;
        u[] uVarArr = new u[0];
        z zVar = new z(3);
        int i7 = yVar.f1776d;
        if (1 > i7 || i7 >= 1001) {
            throw new IllegalArgumentException(j.g(i7, "'wght' value must be in [1, 1000]. Actual: ").toString());
        }
        I0.w wVar = new I0.w(i7);
        ArrayList arrayList = zVar.f883d;
        arrayList.add(wVar);
        float f4 = i6;
        if (0.0f > f4 || f4 > 1.0f) {
            throw new IllegalArgumentException(("'ital' must be in 0.0f..1.0f. Actual: " + f4).toString());
        }
        arrayList.add(new v(f4));
        zVar.b(uVarArr);
        return new C0084a(assetManager, str, yVar, i6, new x((u[]) arrayList.toArray(new u[arrayList.size()])));
    }

    public static String d0(String str) {
        int length = str.length();
        int i4 = 0;
        while (i4 < length) {
            char cCharAt = str.charAt(i4);
            if (cCharAt >= 'A' && cCharAt <= 'Z') {
                char[] charArray = str.toCharArray();
                while (i4 < length) {
                    char c4 = charArray[i4];
                    if (c4 >= 'A' && c4 <= 'Z') {
                        charArray[i4] = (char) (c4 ^ ' ');
                    }
                    i4++;
                }
                return String.valueOf(charArray);
            }
            i4++;
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:129:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:131:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:134:0x03de  */
    /* JADX WARN: Code duplicated, block: B:136:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:140:0x03f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:141:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:144:0x0427  */
    /* JADX WARN: Code duplicated, block: B:150:0x0435  */
    /* JADX WARN: Code duplicated, block: B:152:0x0439  */
    /* JADX WARN: Code duplicated, block: B:158:0x0446  */
    /* JADX WARN: Code duplicated, block: B:161:0x044e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:162:0x0450  */
    /* JADX WARN: Code duplicated, block: B:165:0x0480  */
    /* JADX WARN: Code duplicated, block: B:166:0x0485  */
    /* JADX WARN: Code duplicated, block: B:169:0x048c  */
    /* JADX WARN: Code duplicated, block: B:170:0x048f  */
    /* JADX WARN: Code duplicated, block: B:173:0x0496  */
    /* JADX WARN: Code duplicated, block: B:174:0x0499  */
    /* JADX WARN: Code duplicated, block: B:177:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:184:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:186:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:192:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:195:0x04cc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:196:0x04ce  */
    public static final void e(final Track track, final String str, final String str2, final String str3, final boolean z3, final boolean z4, final j4 j4Var, final S2 s3, final q qVar, C0127p c0127p, final int i4) {
        int i5;
        S2 s4;
        boolean z5;
        int i6;
        Track track2;
        boolean z6;
        boolean z7;
        Object objL;
        int i7;
        boolean z8;
        boolean z9;
        boolean z10;
        Object objL2;
        C0621f c0621fB;
        long j4;
        String str4;
        boolean z11;
        boolean z12;
        boolean z13;
        Object objL3;
        c0127p.X(1889063569);
        if ((i4 & 6) == 0) {
            i5 = ((i4 & 8) == 0 ? c0127p.g(track) : c0127p.i(track) ? 4 : 2) | i4;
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
            i5 |= c0127p.h(z3) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i5 |= c0127p.h(z4) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((12582912 & i4) == 0) {
            i5 |= (i4 & 16777216) == 0 ? c0127p.g(s3) : c0127p.i(s3) ? 8388608 : 4194304;
        }
        if ((100663296 & i4) == 0) {
            i5 |= c0127p.g(qVar) ? C.BUFFER_FLAG_NOT_DEPENDED_ON : 33554432;
        }
        int i8 = i5;
        if ((i8 & 37823635) == 37823634 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.a aVar = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
            C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
            int i9 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            q qVarD = V.a.d(c0127p, qVar);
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
            if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i9))) {
                p046m0.a.h(i9, c0127p, i9, c0809h3);
            }
            C0809h c0809h4 = C0811j.f11349d;
            C0103d.V(c0809h4, c0127p, qVarD);
            V.n nVar = V.n.f3688a;
            float f4 = 10;
            q qVarO = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.b(G2.a.n(nVar, p086x.e.f12236a), aVar.f5181j, AbstractC0514p.f7286a), f4, 5);
            h hVar = V.b.f3671n;
            e0 e0VarB = d0.b(AbstractC0785i.h(6), hVar, c0127p, 54);
            int i10 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
            q qVarD2 = V.a.d(c0127p, qVarO);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h, c0127p, e0VarB);
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N2);
            if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i10))) {
                p046m0.a.h(i10, c0127p, i10, c0809h3);
            }
            C0103d.V(c0809h4, c0127p, qVarD2);
            AbstractC0078n.a(G2.a.x(), null, androidx.compose.foundation.layout.a.t(nVar, 13), aVar.f5179h, c0127p, 432);
            String upperCase = str.toUpperCase(Locale.ROOT);
            l.d("toUpperCase(...)", upperCase);
            M.b(upperCase, null, aVar.f5179h, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5198e, 0L, p3.l.L(9.5d), null, null, null, p3.l.L(1.4d), 0L, null, null, 16777085), c0127p, 0, 0, 65530);
            c0127p.q(true);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 12));
            M.b(track.getTitle(), null, aVar.f5173b, 0L, null, null, null, 0L, null, null, 0L, 2, false, 3, 0, null, J.b(bVar.f5200g, 0L, p3.l.M(C0.w(c0127p) ? 30 : 38), null, null, null, 0L, p3.l.M(C0.w(c0127p) ? 33 : 41), null, null, 16646141), c0127p, 0, 3120, 55290);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 7));
            M.b(track.getArtistLineDisplay() + " · " + track.getAlbumTitle() + " · " + str2, null, aVar.f5174c, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, J.b(bVar.f5203j, 0L, 0L, y.f1773i, null, null, 0L, 0L, null, null, 16777211), c0127p, 0, 3120, 55290);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f4));
            M.b(str3, null, aVar.f5174c, 0L, null, null, null, 0L, null, null, 0L, 2, false, 4, 0, null, bVar.f5203j, c0127p, (i8 >> 9) & 14, 3120, 55290);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, (float) 16));
            e0 e0VarB2 = d0.b(AbstractC0785i.h((float) 9), hVar, c0127p, 54);
            int i11 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
            q qVarD3 = V.a.d(c0127p, nVar);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h, c0127p, e0VarB2);
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N3);
            if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i11))) {
                p046m0.a.h(i11, c0127p, i11, c0809h3);
            }
            C0103d.V(c0809h4, c0127p, qVarD3);
            String str5 = z4 ? "Pause" : "Play radio";
            c0127p.V(147832609);
            boolean z14 = (i8 & 458752) == 131072;
            int i12 = i8 & 29360128;
            if (i12 != 8388608) {
                s4 = s3;
                if ((i8 & 16777216) == 0 || !c0127p.i(s4)) {
                    z5 = false;
                }
                boolean z15 = z14 | z5;
                i6 = i8 & 14;
                if (i6 != 4) {
                    if ((i8 & 8) != 0) {
                        track2 = track;
                        if (c0127p.i(track2)) {
                        }
                        z7 = z15 | z6;
                        objL = c0127p.L();
                        W w3 = C0119l.f2024a;
                        if (z7 || objL == w3) {
                            objL = new U0(z4, s4, track2, 1);
                            c0127p.f0(objL);
                        }
                        c0127p.q(false);
                        C0.j(str5, (D2.a) objL, null, p000a.a.n0(), null, true, false, false, true, false, c0127p, 100859904, 724);
                        c0127p.V(147841577);
                        if (i12 != 8388608 || ((i8 & 16777216) != 0 && c0127p.i(s4))) {
                            i7 = 4;
                            z8 = true;
                        } else {
                            z8 = false;
                            i7 = 4;
                        }
                        if (i6 != i7 || ((i8 & 8) != 0 && c0127p.i(track2))) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        z10 = z9 | z8;
                        objL2 = c0127p.L();
                        if (z10 || objL2 == w3) {
                            objL2 = new P(s4, track2, 3);
                            c0127p.f0(objL2);
                        }
                        c0127p.q(false);
                        C0.j("View album", (D2.a) objL2, null, null, p000a.a.m0(), false, false, false, true, false, c0127p, 100663302, 748);
                        if (z3) {
                            c0621fB = p3.l.E();
                        } else {
                            c0621fB = p3.d.B();
                        }
                        if (z3) {
                            j4 = aVar.f5179h;
                        } else {
                            j4 = aVar.f5173b;
                        }
                        float f5 = 44;
                        if (z3) {
                            str4 = "Remove from Liked Songs";
                        } else {
                            str4 = "Add to Liked Songs";
                        }
                        c0127p.V(147850683);
                        if (i12 != 8388608 || ((i8 & 16777216) != 0 && c0127p.i(s4))) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (i6 != 4 || ((i8 & 8) != 0 && c0127p.i(track2))) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        z13 = z11 | z12;
                        objL3 = c0127p.L();
                        if (z13 || objL3 == w3) {
                            objL3 = new P(s4, track2, 4);
                            c0127p.f0(objL3);
                        }
                        c0127p.q(false);
                        C0.k(c0621fB, (D2.a) objL3, null, str4, z3, false, f5, 0.0f, new C0518u(j4), false, c0127p, (i8 & 57344) | 1572864, 676);
                        c0127p.q(true);
                        AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 14));
                        M.b(ModelsKt.formatDuration(Integer.valueOf(track.getDurationSec())) + " · " + str2 + " mood · Mood radio · AR Stream", null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, J.b(bVar.f5198e, 0L, p3.l.M(10), null, null, null, p3.l.L(0.4d), 0L, null, null, 16777085), c0127p, 0, 3072, 57338);
                        c0127p.q(true);
                    } else {
                        track2 = track;
                    }
                    z6 = false;
                    z7 = z15 | z6;
                    objL = c0127p.L();
                    W w4 = C0119l.f2024a;
                    if (z7) {
                        objL = new U0(z4, s4, track2, 1);
                        c0127p.f0(objL);
                    } else {
                        objL = new U0(z4, s4, track2, 1);
                        c0127p.f0(objL);
                    }
                    c0127p.q(false);
                    C0.j(str5, (D2.a) objL, null, p000a.a.n0(), null, true, false, false, true, false, c0127p, 100859904, 724);
                    c0127p.V(147841577);
                    if (i12 != 8388608) {
                        i7 = 4;
                        z8 = true;
                    } else {
                        i7 = 4;
                        z8 = true;
                    }
                    if (i6 != i7) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    z10 = z9 | z8;
                    objL2 = c0127p.L();
                    if (z10) {
                        objL2 = new P(s4, track2, 3);
                        c0127p.f0(objL2);
                    } else {
                        objL2 = new P(s4, track2, 3);
                        c0127p.f0(objL2);
                    }
                    c0127p.q(false);
                    C0.j("View album", (D2.a) objL2, null, null, p000a.a.m0(), false, false, false, true, false, c0127p, 100663302, 748);
                    if (z3) {
                        c0621fB = p3.l.E();
                    } else {
                        c0621fB = p3.d.B();
                    }
                    if (z3) {
                        j4 = aVar.f5179h;
                    } else {
                        j4 = aVar.f5173b;
                    }
                    float f6 = 44;
                    if (z3) {
                        str4 = "Remove from Liked Songs";
                    } else {
                        str4 = "Add to Liked Songs";
                    }
                    c0127p.V(147850683);
                    if (i12 != 8388608) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    if (i6 != 4) {
                        z12 = true;
                    } else {
                        z12 = true;
                    }
                    z13 = z11 | z12;
                    objL3 = c0127p.L();
                    if (z13) {
                        objL3 = new P(s4, track2, 4);
                        c0127p.f0(objL3);
                    } else {
                        objL3 = new P(s4, track2, 4);
                        c0127p.f0(objL3);
                    }
                    c0127p.q(false);
                    C0.k(c0621fB, (D2.a) objL3, null, str4, z3, false, f6, 0.0f, new C0518u(j4), false, c0127p, (i8 & 57344) | 1572864, 676);
                    c0127p.q(true);
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 14));
                    M.b(ModelsKt.formatDuration(Integer.valueOf(track.getDurationSec())) + " · " + str2 + " mood · Mood radio · AR Stream", null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, J.b(bVar.f5198e, 0L, p3.l.M(10), null, null, null, p3.l.L(0.4d), 0L, null, null, 16777085), c0127p, 0, 3072, 57338);
                    c0127p.q(true);
                } else {
                    track2 = track;
                }
                z6 = true;
                z7 = z15 | z6;
                objL = c0127p.L();
                W w5 = C0119l.f2024a;
                if (z7) {
                    objL = new U0(z4, s4, track2, 1);
                    c0127p.f0(objL);
                } else {
                    objL = new U0(z4, s4, track2, 1);
                    c0127p.f0(objL);
                }
                c0127p.q(false);
                C0.j(str5, (D2.a) objL, null, p000a.a.n0(), null, true, false, false, true, false, c0127p, 100859904, 724);
                c0127p.V(147841577);
                if (i12 != 8388608) {
                    i7 = 4;
                    z8 = true;
                } else {
                    i7 = 4;
                    z8 = true;
                }
                if (i6 != i7) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                z10 = z9 | z8;
                objL2 = c0127p.L();
                if (z10) {
                    objL2 = new P(s4, track2, 3);
                    c0127p.f0(objL2);
                } else {
                    objL2 = new P(s4, track2, 3);
                    c0127p.f0(objL2);
                }
                c0127p.q(false);
                C0.j("View album", (D2.a) objL2, null, null, p000a.a.m0(), false, false, false, true, false, c0127p, 100663302, 748);
                if (z3) {
                    c0621fB = p3.l.E();
                } else {
                    c0621fB = p3.d.B();
                }
                if (z3) {
                    j4 = aVar.f5179h;
                } else {
                    j4 = aVar.f5173b;
                }
                float f7 = 44;
                if (z3) {
                    str4 = "Remove from Liked Songs";
                } else {
                    str4 = "Add to Liked Songs";
                }
                c0127p.V(147850683);
                if (i12 != 8388608) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                if (i6 != 4) {
                    z12 = true;
                } else {
                    z12 = true;
                }
                z13 = z11 | z12;
                objL3 = c0127p.L();
                if (z13) {
                    objL3 = new P(s4, track2, 4);
                    c0127p.f0(objL3);
                } else {
                    objL3 = new P(s4, track2, 4);
                    c0127p.f0(objL3);
                }
                c0127p.q(false);
                C0.k(c0621fB, (D2.a) objL3, null, str4, z3, false, f7, 0.0f, new C0518u(j4), false, c0127p, (i8 & 57344) | 1572864, 676);
                c0127p.q(true);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 14));
                M.b(ModelsKt.formatDuration(Integer.valueOf(track.getDurationSec())) + " · " + str2 + " mood · Mood radio · AR Stream", null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, J.b(bVar.f5198e, 0L, p3.l.M(10), null, null, null, p3.l.L(0.4d), 0L, null, null, 16777085), c0127p, 0, 3072, 57338);
                c0127p.q(true);
            } else {
                s4 = s3;
            }
            z5 = true;
            boolean z16 = z14 | z5;
            i6 = i8 & 14;
            if (i6 != 4) {
                if ((i8 & 8) != 0) {
                    track2 = track;
                    if (c0127p.i(track2)) {
                    }
                    z7 = z16 | z6;
                    objL = c0127p.L();
                    W w6 = C0119l.f2024a;
                    if (z7) {
                        objL = new U0(z4, s4, track2, 1);
                        c0127p.f0(objL);
                    } else {
                        objL = new U0(z4, s4, track2, 1);
                        c0127p.f0(objL);
                    }
                    c0127p.q(false);
                    C0.j(str5, (D2.a) objL, null, p000a.a.n0(), null, true, false, false, true, false, c0127p, 100859904, 724);
                    c0127p.V(147841577);
                    if (i12 != 8388608) {
                        i7 = 4;
                        z8 = true;
                    } else {
                        i7 = 4;
                        z8 = true;
                    }
                    if (i6 != i7) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    z10 = z9 | z8;
                    objL2 = c0127p.L();
                    if (z10) {
                        objL2 = new P(s4, track2, 3);
                        c0127p.f0(objL2);
                    } else {
                        objL2 = new P(s4, track2, 3);
                        c0127p.f0(objL2);
                    }
                    c0127p.q(false);
                    C0.j("View album", (D2.a) objL2, null, null, p000a.a.m0(), false, false, false, true, false, c0127p, 100663302, 748);
                    if (z3) {
                        c0621fB = p3.l.E();
                    } else {
                        c0621fB = p3.d.B();
                    }
                    if (z3) {
                        j4 = aVar.f5179h;
                    } else {
                        j4 = aVar.f5173b;
                    }
                    float f8 = 44;
                    if (z3) {
                        str4 = "Remove from Liked Songs";
                    } else {
                        str4 = "Add to Liked Songs";
                    }
                    c0127p.V(147850683);
                    if (i12 != 8388608) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    if (i6 != 4) {
                        z12 = true;
                    } else {
                        z12 = true;
                    }
                    z13 = z11 | z12;
                    objL3 = c0127p.L();
                    if (z13) {
                        objL3 = new P(s4, track2, 4);
                        c0127p.f0(objL3);
                    } else {
                        objL3 = new P(s4, track2, 4);
                        c0127p.f0(objL3);
                    }
                    c0127p.q(false);
                    C0.k(c0621fB, (D2.a) objL3, null, str4, z3, false, f8, 0.0f, new C0518u(j4), false, c0127p, (i8 & 57344) | 1572864, 676);
                    c0127p.q(true);
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 14));
                    M.b(ModelsKt.formatDuration(Integer.valueOf(track.getDurationSec())) + " · " + str2 + " mood · Mood radio · AR Stream", null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, J.b(bVar.f5198e, 0L, p3.l.M(10), null, null, null, p3.l.L(0.4d), 0L, null, null, 16777085), c0127p, 0, 3072, 57338);
                    c0127p.q(true);
                } else {
                    track2 = track;
                }
                z6 = false;
                z7 = z16 | z6;
                objL = c0127p.L();
                W w7 = C0119l.f2024a;
                if (z7) {
                    objL = new U0(z4, s4, track2, 1);
                    c0127p.f0(objL);
                } else {
                    objL = new U0(z4, s4, track2, 1);
                    c0127p.f0(objL);
                }
                c0127p.q(false);
                C0.j(str5, (D2.a) objL, null, p000a.a.n0(), null, true, false, false, true, false, c0127p, 100859904, 724);
                c0127p.V(147841577);
                if (i12 != 8388608) {
                    i7 = 4;
                    z8 = true;
                } else {
                    i7 = 4;
                    z8 = true;
                }
                if (i6 != i7) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                z10 = z9 | z8;
                objL2 = c0127p.L();
                if (z10) {
                    objL2 = new P(s4, track2, 3);
                    c0127p.f0(objL2);
                } else {
                    objL2 = new P(s4, track2, 3);
                    c0127p.f0(objL2);
                }
                c0127p.q(false);
                C0.j("View album", (D2.a) objL2, null, null, p000a.a.m0(), false, false, false, true, false, c0127p, 100663302, 748);
                if (z3) {
                    c0621fB = p3.l.E();
                } else {
                    c0621fB = p3.d.B();
                }
                if (z3) {
                    j4 = aVar.f5179h;
                } else {
                    j4 = aVar.f5173b;
                }
                float f9 = 44;
                if (z3) {
                    str4 = "Remove from Liked Songs";
                } else {
                    str4 = "Add to Liked Songs";
                }
                c0127p.V(147850683);
                if (i12 != 8388608) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                if (i6 != 4) {
                    z12 = true;
                } else {
                    z12 = true;
                }
                z13 = z11 | z12;
                objL3 = c0127p.L();
                if (z13) {
                    objL3 = new P(s4, track2, 4);
                    c0127p.f0(objL3);
                } else {
                    objL3 = new P(s4, track2, 4);
                    c0127p.f0(objL3);
                }
                c0127p.q(false);
                C0.k(c0621fB, (D2.a) objL3, null, str4, z3, false, f9, 0.0f, new C0518u(j4), false, c0127p, (i8 & 57344) | 1572864, 676);
                c0127p.q(true);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 14));
                M.b(ModelsKt.formatDuration(Integer.valueOf(track.getDurationSec())) + " · " + str2 + " mood · Mood radio · AR Stream", null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, J.b(bVar.f5198e, 0L, p3.l.M(10), null, null, null, p3.l.L(0.4d), 0L, null, null, 16777085), c0127p, 0, 3072, 57338);
                c0127p.q(true);
            } else {
                track2 = track;
            }
            z6 = true;
            z7 = z16 | z6;
            objL = c0127p.L();
            W w8 = C0119l.f2024a;
            if (z7) {
                objL = new U0(z4, s4, track2, 1);
                c0127p.f0(objL);
            } else {
                objL = new U0(z4, s4, track2, 1);
                c0127p.f0(objL);
            }
            c0127p.q(false);
            C0.j(str5, (D2.a) objL, null, p000a.a.n0(), null, true, false, false, true, false, c0127p, 100859904, 724);
            c0127p.V(147841577);
            if (i12 != 8388608) {
                i7 = 4;
                z8 = true;
            } else {
                i7 = 4;
                z8 = true;
            }
            if (i6 != i7) {
                z9 = true;
            } else {
                z9 = true;
            }
            z10 = z9 | z8;
            objL2 = c0127p.L();
            if (z10) {
                objL2 = new P(s4, track2, 3);
                c0127p.f0(objL2);
            } else {
                objL2 = new P(s4, track2, 3);
                c0127p.f0(objL2);
            }
            c0127p.q(false);
            C0.j("View album", (D2.a) objL2, null, null, p000a.a.m0(), false, false, false, true, false, c0127p, 100663302, 748);
            if (z3) {
                c0621fB = p3.l.E();
            } else {
                c0621fB = p3.d.B();
            }
            if (z3) {
                j4 = aVar.f5179h;
            } else {
                j4 = aVar.f5173b;
            }
            float f10 = 44;
            if (z3) {
                str4 = "Remove from Liked Songs";
            } else {
                str4 = "Add to Liked Songs";
            }
            c0127p.V(147850683);
            if (i12 != 8388608) {
                z11 = true;
            } else {
                z11 = true;
            }
            if (i6 != 4) {
                z12 = true;
            } else {
                z12 = true;
            }
            z13 = z11 | z12;
            objL3 = c0127p.L();
            if (z13) {
                objL3 = new P(s4, track2, 4);
                c0127p.f0(objL3);
            } else {
                objL3 = new P(s4, track2, 4);
                c0127p.f0(objL3);
            }
            c0127p.q(false);
            C0.k(c0621fB, (D2.a) objL3, null, str4, z3, false, f10, 0.0f, new C0518u(j4), false, c0127p, (i8 & 57344) | 1572864, 676);
            c0127p.q(true);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 14));
            M.b(ModelsKt.formatDuration(Integer.valueOf(track.getDurationSec())) + " · " + str2 + " mood · Mood radio · AR Stream", null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, J.b(bVar.f5198e, 0L, p3.l.M(10), null, null, null, p3.l.L(0.4d), 0L, null, null, 16777085), c0127p, 0, 3072, 57338);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new D2.e() { // from class: V1.W0
                @Override // D2.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = C0103d.Z(i4 | 1);
                    Track track3 = track;
                    String str6 = str;
                    String str7 = str2;
                    S2 s5 = s3;
                    V.q qVar2 = qVar;
                    E1.b.e(track3, str6, str7, str3, z3, z4, j4Var, s5, qVar2, (C0127p) obj, iZ);
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    public static final String e0(float f4) {
        if (Float.isNaN(f4)) {
            return "NaN";
        }
        if (Float.isInfinite(f4)) {
            return f4 < 0.0f ? "-Infinity" : "Infinity";
        }
        int iMax = Math.max(1, 0);
        float fPow = (float) Math.pow(10.0f, iMax);
        float f5 = f4 * fPow;
        int i4 = (int) f5;
        if (f5 - i4 >= 0.5f) {
            i4++;
        }
        float f6 = i4 / fPow;
        return iMax > 0 ? String.valueOf(f6) : String.valueOf((int) f6);
    }

    public static final void f(final Track track, final boolean z3, final boolean z4, final j4 j4Var, final S2 s3, final boolean z5, C0127p c0127p, final int i4) {
        int i5;
        String label;
        String str;
        String str2;
        c0127p.X(-1445791242);
        if ((i4 & 6) == 0) {
            i5 = ((i4 & 8) == 0 ? c0127p.g(track) : c0127p.i(track) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.h(z3) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.h(z4) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= (i4 & 4096) == 0 ? c0127p.g(j4Var) : c0127p.i(j4Var) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= (32768 & i4) == 0 ? c0127p.g(s3) : c0127p.i(s3) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i5 |= c0127p.h(z5) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((i5 & 74899) == 74898 && c0127p.C()) {
            c0127p.Q();
        } else {
            MoodDef moodDef = ModelsKt.getMOOD_DEFS().get(MoodsKt.resolveTrackMood(track));
            if (moodDef == null || (label = moodDef.getLabel()) == null) {
                label = "Normal";
            }
            String str3 = label;
            if (z3) {
                str = "Continue listening";
            } else {
                str = z4 ? "Fresh release" : "Popular right now";
            }
            String str4 = str;
            if (z3) {
                String lowerCase = str3.toLowerCase(Locale.ROOT);
                l.d("toLowerCase(...)", lowerCase);
                str2 = "Pick up where you left off — this starts a fresh " + lowerCase + " radio with songs from different artists.";
            } else {
                String lowerCase2 = str3.toLowerCase(Locale.ROOT);
                l.d("toLowerCase(...)", lowerCase2);
                str2 = "Fresh in the catalogue — play it to start a random, artist-diverse " + lowerCase2 + " radio built around this mood.";
            }
            String str5 = str2;
            boolean zContains = j4Var.f4699d.getLikedTrackIds().contains(track.getId());
            boolean z6 = l.a(j4Var.E, track.getId()) && j4Var.f4679F && !j4Var.f4710o;
            q qVarH = androidx.compose.foundation.layout.a.h(V.n.f3688a, 1.0f);
            float f4 = 34;
            float f5 = z5 ? 30 : 20;
            C0.l(qVarH, f4, new Z(f5, f5, f5, f5), 0.0f, 0.0f, f.b(-1537601145, new Z0(z5, track, str4, str3, str5, zContains, z6, j4Var, s3), c0127p), c0127p, 196662, 24);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new D2.e() { // from class: V1.S0
                @Override // D2.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    E1.b.f(track, z3, z4, j4Var, s3, z5, (C0127p) obj, C0103d.Z(i4 | 1));
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    public static String f0(String str) {
        int length = str.length();
        int i4 = 0;
        while (i4 < length) {
            char cCharAt = str.charAt(i4);
            if (cCharAt >= 'a' && cCharAt <= 'z') {
                char[] charArray = str.toCharArray();
                while (i4 < length) {
                    char c4 = charArray[i4];
                    if (c4 >= 'a' && c4 <= 'z') {
                        charArray[i4] = (char) (c4 ^ ' ');
                    }
                    i4++;
                }
                return String.valueOf(charArray);
            }
            i4++;
        }
        return str;
    }

    public static final void g(Track track, String str, q qVar, D2.a aVar, C0127p c0127p, int i4) {
        int i5;
        C0810i c0810i;
        c0127p.X(1301728720);
        if ((i4 & 6) == 0) {
            i5 = ((i4 & 8) == 0 ? c0127p.g(track) : c0127p.i(track) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.g(str) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.g(qVar) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= c0127p.i(aVar) ? 2048 : 1024;
        }
        if ((i5 & 1171) == 1170 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
            H hE = AbstractC0790n.e(V.b.f3665h, false);
            int i6 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            q qVarD = V.a.d(c0127p, qVar);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i2 = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i2);
            } else {
                c0127p.i0();
            }
            C0809h c0809h = C0811j.f11351f;
            C0103d.V(c0809h, c0127p, hE);
            C0809h c0809h2 = C0811j.f11350e;
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N);
            C0809h c0809h3 = C0811j.f11352g;
            if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i6))) {
                p046m0.a.h(i6, c0127p, i6, c0809h3);
            }
            C0809h c0809h4 = C0811j.f11349d;
            C0103d.V(c0809h4, c0127p, qVarD);
            androidx.compose.foundation.layout.b bVar2 = androidx.compose.foundation.layout.b.f5765a;
            V.n nVar = V.n.f3688a;
            AbstractC0790n.a(androidx.compose.foundation.a.a(G2.a.n(bVar2.a(androidx.compose.foundation.layout.a.t(nVar, 190), V.b.f3666i), p086x.e.f12236a), I0.E.q(m.u(new C0518u(t(track.getPalette().getPaper())), new C0518u(t(track.getPalette().getInk())), new C0518u(AbstractC0514p.d(4280032286L))), 0L, 600.0f, 10)), c0127p, 0);
            float f4 = 26;
            q qVarF = androidx.compose.foundation.a.f(G2.a.n(bVar2.a(androidx.compose.foundation.layout.a.t(nVar, C0.w(c0127p) ? 230 : 250), V.b.f3664g), p086x.e.a(f4)), false, null, null, aVar, 7);
            H hE2 = AbstractC0790n.e(V.b.f3661d, false);
            int i7 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
            q qVarD2 = V.a.d(c0127p, qVarF);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0810i = c0810i2;
                c0127p.m(c0810i);
            } else {
                c0810i = c0810i2;
                c0127p.i0();
            }
            C0103d.V(c0809h, c0127p, hE2);
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N2);
            if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i7))) {
                p046m0.a.h(i7, c0127p, i7, c0809h3);
            }
            C0103d.V(c0809h4, c0127p, qVarD2);
            p046m0.d.r(track, androidx.compose.foundation.layout.a.f5764c, f4, c0127p, Track.$stable | 432 | (i5 & 14));
            AbstractC0790n.a(androidx.compose.foundation.a.a(bVar2.a(androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.a.h(nVar, 1.0f), 92), V.b.f3668k), I0.E.r(m.u(new C0518u(C0518u.f7298g), new C0518u(C0518u.c(0.62f, C0518u.f7293b))), 0.0f, 14)), c0127p, 0);
            q qVarN = androidx.compose.foundation.layout.a.n(bVar2.a(nVar, V.b.f3667j), 14);
            C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
            int i8 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
            q qVarD3 = V.a.d(c0127p, qVarN);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h, c0127p, c0798wA);
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N3);
            if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i8))) {
                p046m0.a.h(i8, c0127p, i8, c0809h3);
            }
            C0103d.V(c0809h4, c0127p, qVarD3);
            String upperCase = str.toUpperCase(Locale.ROOT);
            l.d("toUpperCase(...)", upperCase);
            String strConcat = "AR / ".concat(upperCase);
            J jB = J.b(bVar.f5198e, 0L, p3.l.M(9), null, null, null, p3.l.M(2), 0L, null, null, 16777085);
            long j4 = C0518u.f7295d;
            M.b(strConcat, null, C0518u.c(0.8f, j4), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, jB, c0127p, RendererCapabilities.DECODER_SUPPORT_MASK, 0, 65530);
            M.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5201h, 0L, p3.l.M(24), null, new s(1), null, 0L, 0L, null, null, 16777205), c0127p, ((i5 >> 3) & 14) | RendererCapabilities.DECODER_SUPPORT_MASK, 0, 65530);
            c0127p.q(true);
            c0127p.q(true);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new L(track, str, qVar, aVar, i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000c  */
    public static Integer g0(String str) {
        byte b4;
        Long lValueOf;
        byte b5;
        str.getClass();
        if (!str.isEmpty()) {
            int i4 = str.charAt(0) == '-' ? 1 : 0;
            if (i4 != str.length()) {
                int i5 = i4 + 1;
                char cCharAt = str.charAt(i4);
                if (cCharAt < 128) {
                    b4 = p011c2.c.f7315a[cCharAt];
                } else {
                    byte[] bArr = p011c2.c.f7315a;
                    b4 = -1;
                }
                if (b4 >= 0 && b4 < 10) {
                    long j4 = -b4;
                    long j5 = 10;
                    long j6 = Long.MIN_VALUE / j5;
                    while (true) {
                        if (i5 >= str.length()) {
                            if (i4 == 0) {
                                if (j4 != Long.MIN_VALUE) {
                                    lValueOf = Long.valueOf(-j4);
                                    break;
                                }
                                break;
                            }
                            lValueOf = Long.valueOf(j4);
                            break;
                        }
                        int i6 = i5 + 1;
                        char cCharAt2 = str.charAt(i5);
                        if (cCharAt2 < 128) {
                            b5 = p011c2.c.f7315a[cCharAt2];
                        } else {
                            byte[] bArr2 = p011c2.c.f7315a;
                            b5 = -1;
                        }
                        if (b5 >= 0 && b5 < 10 && j4 >= j6) {
                            long j7 = j4 * j5;
                            long j8 = b5;
                            if (j7 >= j8 - Long.MIN_VALUE) {
                                j4 = j7 - j8;
                                i5 = i6;
                            }
                        }
                        lValueOf = null;
                        break;
                    }
                }
                lValueOf = null;
                break;
            }
            lValueOf = null;
            break;
        }
        lValueOf = null;
        break;
        if (lValueOf == null || lValueOf.longValue() != lValueOf.intValue()) {
            return null;
        }
        return Integer.valueOf(lValueOf.intValue());
    }

    public static final void h(String str, String str2, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(-673552413);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.g(str) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.g(str2) ? 32 : 16;
        }
        if ((i5 & 19) == 18 && c0127p.C()) {
            c0127p.Q();
        } else {
            float f4 = 18;
            C0.l(androidx.compose.foundation.layout.a.h(V.n.f3688a, 1.0f), 28, new Z(f4, f4, f4, f4), 4, 0.0f, f.b(1742951092, new C0282p((W1.a) c0127p.l(W1.c.f5208c), (W1.b) c0127p.l(W1.c.f5209d), str, str2), c0127p), c0127p, 200118, 16);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0222d(i4, 2, str, str2);
        }
    }

    public static K2.d h0(int i4, int i5) {
        if (i5 > Integer.MIN_VALUE) {
            return new K2.d(i4, i5 - 1, 1);
        }
        K2.d dVar = K2.d.f2469g;
        return K2.d.f2469g;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r43v1 java.lang.Object
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public static final void i(V1.j4 r76, V1.S2 r77, p072t.Z r78, J.C0127p r79, int r80) {
        /*
            r8 = r76
            r9 = r77
            r10 = r78
            r7 = r79
            r6 = r80
            r13 = 48
            r5 = 1
            r4 = 0
            r3 = 8
            java.lang.String r0 = "state"
            E2.l.e(r0, r8)
            java.lang.String r0 = "vm"
            E2.l.e(r0, r9)
            r0 = 1733071367(0x674c9207, float:9.660565E23)
            r7.X(r0)
            r2 = 6
            r0 = r6 & 6
            if (r0 != 0) goto L39
            r0 = r6 & 8
            if (r0 != 0) goto L2e
            boolean r0 = r7.g(r8)
            goto L32
        L2e:
            boolean r0 = r7.i(r8)
        L32:
            if (r0 == 0) goto L36
            r0 = 4
            goto L37
        L36:
            r0 = 2
        L37:
            r0 = r0 | r6
            goto L3a
        L39:
            r0 = r6
        L3a:
            r17 = r6 & 48
            if (r17 != 0) goto L54
            r17 = r6 & 64
            if (r17 != 0) goto L47
            boolean r17 = r7.g(r9)
            goto L4b
        L47:
            boolean r17 = r7.i(r9)
        L4b:
            if (r17 == 0) goto L50
            r17 = 32
            goto L52
        L50:
            r17 = 16
        L52:
            r0 = r0 | r17
        L54:
            r2 = r6 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L64
            boolean r2 = r7.g(r10)
            if (r2 == 0) goto L61
            r2 = 256(0x100, float:3.59E-43)
            goto L63
        L61:
            r2 = 128(0x80, float:1.8E-43)
        L63:
            r0 = r0 | r2
        L64:
            r2 = r0
            r0 = r2 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            if (r0 != r3) goto L78
            boolean r0 = r79.C()
            if (r0 != 0) goto L72
            goto L78
        L72:
            r79.Q()
            r4 = r8
            goto Lf45
        L78:
            J.Y0 r0 = W1.c.c()
            java.lang.Object r0 = r7.l(r0)
            r3 = r0
            W1.a r3 = (W1.a) r3
            J.Y0 r0 = W1.c.d()
            java.lang.Object r0 = r7.l(r0)
            W1.b r0 = (W1.b) r0
            J.Y0 r21 = V1.C0.f3756a
            r11 = 941573801(0x381f46a9, float:3.797436E-5)
            r7.V(r11)
            J.z r11 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f5870a
            java.lang.Object r11 = r7.l(r11)
            android.content.res.Configuration r11 = (android.content.res.Configuration) r11
            int r11 = r11.screenWidthDp
            r12 = 720(0x2d0, float:1.009E-42)
            if (r11 >= r12) goto La6
            r36 = r5
            goto La8
        La6:
            r36 = r4
        La8:
            r7.q(r4)
            r37 = r36 ^ 1
            com.ar.music.app.data.LibrarySnapshot r11 = r76.c()
            java.util.List r11 = r11.getRecentlyPlayedIds()
            java.util.Map r12 = r76.f()
            r5 = 2011250191(0x77e13e0f, float:9.136918E33)
            r7.V(r5)
            boolean r5 = r7.g(r11)
            boolean r11 = r7.g(r12)
            r5 = r5 | r11
            java.lang.Object r11 = r79.L()
            J.W r12 = J.C0119l.f2024a
            r13 = 12
            if (r5 != 0) goto Ld4
            if (r11 != r12) goto L10b
        Ld4:
            com.ar.music.app.data.LibrarySnapshot r5 = r76.c()
            java.util.List r5 = r5.getRecentlyPlayedIds()
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.Iterator r5 = r5.iterator()
        Le5:
            boolean r25 = r5.hasNext()
            if (r25 == 0) goto L104
            java.lang.Object r25 = r5.next()
            r14 = r25
            java.lang.String r14 = (java.lang.String) r14
            java.util.Map r4 = r76.f()
            java.lang.Object r4 = r4.get(r14)
            com.ar.music.app.data.Track r4 = (com.ar.music.app.data.Track) r4
            if (r4 == 0) goto L102
            r11.add(r4)
        L102:
            r4 = 0
            goto Le5
        L104:
            java.util.List r11 = p067r2.l.U(r11, r13)
            r7.f0(r11)
        L10b:
            java.util.List r11 = (java.util.List) r11
            r79.t()
            V1.R0 r14 = r76.b()
            java.util.List r4 = r14.f4154b
            java.util.Map r5 = r76.f()
            r15 = 2011256280(0x77e155d8, float:9.140687E33)
            r7.V(r15)
            boolean r4 = r7.g(r4)
            boolean r5 = r7.g(r5)
            r4 = r4 | r5
            java.lang.Object r5 = r79.L()
            java.util.List r15 = r14.f4154b
            if (r4 != 0) goto L133
            if (r5 != r12) goto L15f
        L133:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r4 = r15.iterator()
        L13c:
            boolean r28 = r4.hasNext()
            if (r28 == 0) goto L15c
            java.lang.Object r28 = r4.next()
            r1 = r28
            java.lang.String r1 = (java.lang.String) r1
            java.util.Map r13 = r76.f()
            java.lang.Object r1 = r13.get(r1)
            com.ar.music.app.data.Track r1 = (com.ar.music.app.data.Track) r1
            if (r1 == 0) goto L159
            r5.add(r1)
        L159:
            r13 = 12
            goto L13c
        L15c:
            r7.f0(r5)
        L15f:
            r38 = r5
            java.util.List r38 = (java.util.List) r38
            r79.t()
            java.util.Map r1 = r76.f()
            r4 = 2011259772(0x77e1637c, float:9.142848E33)
            r7.V(r4)
            java.util.List r4 = r14.f4155c
            boolean r5 = r7.g(r4)
            boolean r1 = r7.g(r1)
            r1 = r1 | r5
            java.lang.Object r5 = r79.L()
            if (r1 != 0) goto L183
            if (r5 != r12) goto L1ab
        L183:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r1 = r4.iterator()
        L18c:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L1a8
            java.lang.Object r4 = r1.next()
            java.lang.String r4 = (java.lang.String) r4
            java.util.Map r13 = r76.f()
            java.lang.Object r4 = r13.get(r4)
            com.ar.music.app.data.Track r4 = (com.ar.music.app.data.Track) r4
            if (r4 == 0) goto L18c
            r5.add(r4)
            goto L18c
        L1a8:
            r7.f0(r5)
        L1ab:
            r13 = r5
            java.util.List r13 = (java.util.List) r13
            r79.t()
            java.lang.Object r1 = p067r2.l.I(r11)
            com.ar.music.app.data.Track r1 = (com.ar.music.app.data.Track) r1
            if (r1 == 0) goto L1bf
            java.lang.String r1 = r1.getId()
            if (r1 != 0) goto L1d6
        L1bf:
            java.lang.Object r1 = p067r2.l.I(r38)
            com.ar.music.app.data.Track r1 = (com.ar.music.app.data.Track) r1
            if (r1 == 0) goto L1cc
        L1c7:
            java.lang.String r1 = r1.getId()
            goto L1d6
        L1cc:
            java.lang.Object r1 = p067r2.l.I(r13)
            com.ar.music.app.data.Track r1 = (com.ar.music.app.data.Track) r1
            if (r1 == 0) goto L1d5
            goto L1c7
        L1d5:
            r1 = 0
        L1d6:
            if (r1 == 0) goto L1e5
            java.util.Map r4 = r76.f()
            java.lang.Object r1 = r4.get(r1)
            com.ar.music.app.data.Track r1 = (com.ar.music.app.data.Track) r1
            r39 = r1
            goto L1e7
        L1e5:
            r39 = 0
        L1e7:
            if (r39 == 0) goto L202
            com.ar.music.app.data.LibrarySnapshot r1 = r76.c()
            java.util.List r1 = r1.getRecentlyPlayedIds()
            java.lang.Object r1 = p067r2.l.I(r1)
            java.lang.String r4 = r39.getId()
            boolean r1 = E2.l.a(r1, r4)
            if (r1 == 0) goto L202
            r40 = 1
            goto L204
        L202:
            r40 = 0
        L204:
            r1 = 2011271633(0x77e191d1, float:9.15019E33)
            r7.V(r1)
            java.lang.Object r1 = r79.L()
            r4 = 11
            if (r1 != r12) goto L250
            java.util.Calendar r1 = java.util.Calendar.getInstance()
            int r1 = r1.get(r4)
            r4 = 5
            if (r1 < 0) goto L222
            if (r1 >= r4) goto L222
            r31 = 1
            goto L224
        L222:
            r31 = 0
        L224:
            if (r31 == 0) goto L229
            java.lang.String r1 = "Still up"
            goto L24d
        L229:
            if (r4 > r1) goto L235
            r4 = 12
            if (r1 >= r4) goto L232
            r28 = 1
            goto L238
        L232:
            r28 = 0
            goto L238
        L235:
            r4 = 12
            goto L232
        L238:
            if (r28 == 0) goto L23d
            java.lang.String r1 = "Good morning"
            goto L24d
        L23d:
            if (r4 > r1) goto L245
            r4 = 17
            if (r1 >= r4) goto L245
            r1 = 1
            goto L246
        L245:
            r1 = 0
        L246:
            if (r1 == 0) goto L24b
            java.lang.String r1 = "Good afternoon"
            goto L24d
        L24b:
            java.lang.String r1 = "Good evening"
        L24d:
            r7.f0(r1)
        L250:
            java.lang.String r1 = (java.lang.String) r1
            r79.t()
            r4 = 2011279856(0x77e1b1f0, float:9.1552796E33)
            r7.V(r4)
            java.lang.Object r4 = r79.L()
            if (r4 != r12) goto L27b
            java.text.SimpleDateFormat r4 = new java.text.SimpleDateFormat
            java.lang.String r5 = "EEEE, MMMM d"
            r32 = r0
            java.util.Locale r0 = java.util.Locale.getDefault()
            r4.<init>(r5, r0)
            java.util.Date r0 = new java.util.Date
            r0.<init>()
            java.lang.String r4 = r4.format(r0)
            r7.f0(r4)
            goto L27d
        L27b:
            r32 = r0
        L27d:
            r41 = r4
            java.lang.String r41 = (java.lang.String) r41
            r79.t()
            V.n r5 = V.n.f3688a
            V.q r0 = androidx.compose.foundation.layout.a.g(r5)
            p.C0 r4 = p013d1.AbstractC0551d.o(r79)
            V.q r0 = p013d1.AbstractC0551d.r(r0, r4)
            V.q r0 = androidx.compose.foundation.layout.a.m(r0, r10)
            boolean r4 = V1.C0.w(r79)
            if (r4 == 0) goto L2a3
            r4 = 16
            float r4 = (float) r4
            r27 = r2
            r2 = r4
            goto L2a8
        L2a3:
            r27 = r2
            r4 = 32
            float r2 = (float) r4
        L2a8:
            r4 = 22
            float r4 = (float) r4
            V.q r0 = androidx.compose.foundation.layout.a.o(r0, r2, r4)
            t.c r2 = p072t.AbstractC0785i.f10861c
            r34 = r15
            V.g r15 = V.b.f3673p
            r33 = r3
            r35 = r4
            r3 = 0
            t.w r4 = p072t.AbstractC0796u.a(r2, r15, r7, r3)
            int r3 = J.C0103d.H(r79)
            J.n0 r6 = r79.y()
            V.q r0 = V.a.d(r7, r0)
            u0.j r42 = p077u0.InterfaceC0812k.f11355c
            r42.getClass()
            u0.i r10 = p077u0.C0811j.a()
            r79.Z()
            boolean r42 = r79.B()
            if (r42 == 0) goto L2e0
            r7.m(r10)
            goto L2e3
        L2e0:
            r79.i0()
        L2e3:
            u0.h r10 = p077u0.C0811j.c()
            J.C0103d.V(r10, r7, r4)
            u0.h r4 = p077u0.C0811j.e()
            J.C0103d.V(r4, r7, r6)
            u0.h r4 = p077u0.C0811j.b()
            boolean r6 = r79.B()
            if (r6 != 0) goto L309
            java.lang.Object r6 = r79.L()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r3)
            boolean r6 = E2.l.a(r6, r10)
            if (r6 != 0) goto L30c
        L309:
            p046m0.a.h(r3, r7, r3, r4)
        L30c:
            u0.h r3 = p077u0.C0811j.d()
            J.C0103d.V(r3, r7, r0)
            V.q r0 = androidx.compose.foundation.layout.a.i(r5)
            V.h r6 = V.b.f3672o
            t.d r3 = p072t.AbstractC0785i.a()
            r10 = 54
            t.e0 r3 = p072t.d0.b(r3, r6, r7, r10)
            int r4 = J.C0103d.H(r79)
            J.n0 r10 = r79.y()
            V.q r0 = V.a.d(r7, r0)
            r43 = r5
            u0.i r5 = p077u0.C0811j.a()
            r79.Z()
            boolean r44 = r79.B()
            if (r44 == 0) goto L342
            r7.m(r5)
            goto L345
        L342:
            r79.i0()
        L345:
            u0.h r5 = p077u0.C0811j.c()
            J.C0103d.V(r5, r7, r3)
            u0.h r3 = p077u0.C0811j.e()
            J.C0103d.V(r3, r7, r10)
            u0.h r3 = p077u0.C0811j.b()
            boolean r5 = r79.B()
            if (r5 != 0) goto L36b
            java.lang.Object r5 = r79.L()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r4)
            boolean r5 = E2.l.a(r5, r10)
            if (r5 != 0) goto L36e
        L36b:
            p046m0.a.h(r4, r7, r4, r3)
        L36e:
            u0.h r3 = p077u0.C0811j.d()
            J.C0103d.V(r3, r7, r0)
            r0 = 1065353216(0x3f800000, float:1.0)
            V.q r0 = p072t.f0.c(r0)
            r4 = 0
            t.w r2 = p072t.AbstractC0796u.a(r2, r15, r7, r4)
            int r3 = J.C0103d.H(r79)
            J.n0 r5 = r79.y()
            V.q r0 = V.a.d(r7, r0)
            u0.i r10 = p077u0.C0811j.a()
            r79.Z()
            boolean r25 = r79.B()
            if (r25 == 0) goto L39d
            r7.m(r10)
            goto L3a0
        L39d:
            r79.i0()
        L3a0:
            u0.h r10 = p077u0.C0811j.c()
            J.C0103d.V(r10, r7, r2)
            u0.h r2 = p077u0.C0811j.e()
            J.C0103d.V(r2, r7, r5)
            u0.h r2 = p077u0.C0811j.b()
            boolean r5 = r79.B()
            if (r5 != 0) goto L3c6
            java.lang.Object r5 = r79.L()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r3)
            boolean r5 = E2.l.a(r5, r10)
            if (r5 != 0) goto L3c9
        L3c6:
            p046m0.a.h(r3, r7, r3, r2)
        L3c9:
            u0.h r2 = p077u0.C0811j.d()
            J.C0103d.V(r2, r7, r0)
            r2 = 0
            r3 = 0
            r5 = 6
            r10 = 6
            r25 = r15
            r15 = r32
            r0 = r1
            r1 = r2
            r18 = r12
            r44 = r27
            r12 = 6
            r2 = r3
            r45 = r33
            r3 = r79
            r46 = r35
            r17 = 32
            r20 = 12
            r4 = r5
            r47 = r43
            r5 = r10
            V1.C0.i(r0, r1, r2, r3, r4, r5)
            float r0 = (float) r12
            r10 = r47
            V.q r1 = androidx.compose.foundation.layout.a.j(r10, r0)
            p072t.AbstractC0778b.b(r7, r1)
            t.g0 r1 = p072t.AbstractC0785i.f10859a
            r2 = 48
            t.e0 r1 = p072t.d0.b(r1, r6, r7, r2)
            int r2 = J.C0103d.H(r79)
            J.n0 r3 = r79.y()
            V.q r4 = V.a.d(r7, r10)
            u0.i r5 = p077u0.C0811j.a()
            r79.Z()
            boolean r6 = r79.B()
            if (r6 == 0) goto L420
            r7.m(r5)
            goto L423
        L420:
            r79.i0()
        L423:
            u0.h r5 = p077u0.C0811j.c()
            J.C0103d.V(r5, r7, r1)
            u0.h r1 = p077u0.C0811j.e()
            J.C0103d.V(r1, r7, r3)
            u0.h r1 = p077u0.C0811j.b()
            boolean r3 = r79.B()
            if (r3 != 0) goto L449
            java.lang.Object r3 = r79.L()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
            boolean r3 = E2.l.a(r3, r5)
            if (r3 != 0) goto L44c
        L449:
            p046m0.a.h(r2, r7, r2, r1)
        L44c:
            u0.h r1 = p077u0.C0811j.d()
            J.C0103d.V(r1, r7, r4)
            D0.J r1 = r15.f5199f
            boolean r2 = V1.C0.w(r79)
            r3 = 50
            r4 = 38
            if (r2 == 0) goto L466
            long r5 = p3.l.M(r4)
        L463:
            r50 = r5
            goto L46b
        L466:
            long r5 = p3.l.M(r3)
            goto L463
        L46b:
            boolean r2 = V1.C0.w(r79)
            r5 = 52
            r6 = 40
            if (r2 == 0) goto L47c
            long r23 = p3.l.M(r6)
        L479:
            r57 = r23
            goto L481
        L47c:
            long r23 = p3.l.M(r5)
            goto L479
        L481:
            r59 = 0
            r60 = 0
            r48 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r61 = 16646141(0xfdfffd, float:2.3326212E-38)
            r47 = r1
            D0.J r31 = D0.J.b(r47, r48, r50, r52, r53, r54, r55, r57, r59, r60, r61)
            long r1 = r45.b()
            r47 = r0
            r43 = r13
            r62 = r14
            r0 = 14
            r13 = r1
            r30 = 0
            r33 = 6
            java.lang.String r1 = "Sound, held"
            r2 = r11
            r11 = r1
            r1 = 0
            r63 = r18
            r12 = r1
            r20 = 0
            r48 = r2
            r2 = r15
            r64 = r25
            r49 = r34
            r1 = 4
            r15 = r20
            r17 = 0
            r18 = 0
            r19 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r34 = 0
            r35 = 65530(0xfffa, float:9.1827E-41)
            r32 = r79
            G.M.b(r11, r12, r13, r15, r17, r18, r19, r20, r22, r23, r24, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35)
            boolean r11 = V1.C0.w(r79)
            if (r11 == 0) goto L4e7
            long r3 = p3.l.M(r4)
        L4e5:
            r14 = r3
            goto L4ec
        L4e7:
            long r3 = p3.l.M(r3)
            goto L4e5
        L4ec:
            boolean r3 = V1.C0.w(r79)
            if (r3 == 0) goto L4f9
            long r3 = p3.l.M(r6)
        L4f6:
            r21 = r3
            goto L4fe
        L4f9:
            long r3 = p3.l.M(r5)
            goto L4f6
        L4fe:
            I0.s r3 = new I0.s
            r6 = 1
            r3.<init>(r6)
            r23 = 0
            r24 = 0
            D0.J r11 = r2.f5199f
            r12 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r25 = 16646133(0xfdfff5, float:2.33262E-38)
            r17 = r3
            D0.J r31 = D0.J.b(r11, r12, r14, r16, r17, r18, r19, r21, r23, r24, r25)
            long r13 = r45.a()
            r30 = 0
            r33 = 6
            java.lang.String r11 = " in glass."
            r12 = 0
            r15 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            r22 = 0
            r24 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r34 = 0
            r35 = 65530(0xfffa, float:9.1827E-41)
            r32 = r79
            G.M.b(r11, r12, r13, r15, r17, r18, r19, r20, r22, r23, r24, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35)
            r79.s()
            r79.s()
            r3 = -1151442557(0xffffffffbb5e6183, float:-0.0033932633)
            r7.V(r3)
            V.h r11 = V.b.f3671n
            if (r36 != 0) goto L6ae
            x.d r3 = p086x.e.b()
            V.q r3 = G2.a.n(r10, r3)
            boolean r4 = r45.f()
            if (r4 == 0) goto L570
            int r4 = p009c0.C0518u.f7300i
            long r4 = p009c0.AbstractC0514p.w()
            r12 = 1034147594(0x3da3d70a, float:0.08)
        L56b:
            long r4 = p009c0.C0518u.c(r12, r4)
            goto L57a
        L570:
            int r4 = p009c0.C0518u.f7300i
            long r4 = p009c0.AbstractC0514p.w()
            r12 = 1058977874(0x3f1eb852, float:0.62)
            goto L56b
        L57a:
            V.q r3 = androidx.compose.foundation.a.c(r4, r3)
            float r4 = (float) r6
            long r12 = r45.e()
            x.d r5 = p086x.e.b()
            V.q r3 = p013d1.S.d(r3, r4, r12, r5)
            float r4 = (float) r0
            r15 = 8
            float r5 = (float) r15
            V.q r3 = androidx.compose.foundation.layout.a.o(r3, r4, r5)
            t.f r4 = p072t.AbstractC0785i.h(r5)
            r5 = 54
            t.e0 r4 = p072t.d0.b(r4, r11, r7, r5)
            int r5 = J.C0103d.H(r79)
            J.n0 r12 = r79.y()
            V.q r3 = V.a.d(r7, r3)
            u0.i r13 = p077u0.C0811j.a()
            r79.Z()
            boolean r14 = r79.B()
            if (r14 == 0) goto L5ba
            r7.m(r13)
            goto L5bd
        L5ba:
            r79.i0()
        L5bd:
            u0.h r13 = p077u0.C0811j.c()
            J.C0103d.V(r13, r7, r4)
            u0.h r4 = p077u0.C0811j.e()
            J.C0103d.V(r4, r7, r12)
            u0.h r4 = p077u0.C0811j.b()
            boolean r12 = r79.B()
            if (r12 != 0) goto L5e3
            java.lang.Object r12 = r79.L()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r5)
            boolean r12 = E2.l.a(r12, r13)
            if (r12 != 0) goto L5e6
        L5e3:
            p046m0.a.h(r5, r7, r5, r4)
        L5e6:
            u0.h r4 = p077u0.C0811j.d()
            J.C0103d.V(r4, r7, r3)
            boolean r12 = r8.f4685L
            if (r12 == 0) goto L611
            r3 = 720765413(0x2af601e5, float:4.3699693E-13)
            r7.V(r3)
            r3 = 0
            r5 = 0
            r13 = 0
            r14 = 3
            r0 = r3
            r4 = r2
            r3 = r48
            r2 = r5
            r5 = r3
            r3 = r79
            r36 = r4
            r4 = r13
            r13 = r5
            r5 = r14
            V1.C0.o(r0, r2, r3, r4, r5)
            r79.t()
            r5 = 0
            goto L638
        L611:
            r36 = r2
            r13 = r48
            r0 = 720765945(0x2af603f9, float:4.3701135E-13)
            r7.V(r0)
            r0 = r47
            V.q r0 = androidx.compose.foundation.layout.a.t(r10, r0)
            x.d r1 = p086x.e.b()
            V.q r0 = G2.a.n(r0, r1)
            long r1 = r45.d()
            V.q r0 = androidx.compose.foundation.a.c(r1, r0)
            r5 = 0
            p072t.AbstractC0790n.a(r0, r7, r5)
            r79.t()
        L638:
            if (r12 == 0) goto L652
            java.lang.String r0 = r76.d()
            java.lang.String r0 = com.ar.music.app.data.ModelsKt.moodLabel(r0)
            boolean r1 = r8.f4687N
            if (r1 == 0) goto L649
            java.lang.String r1 = " · adding more…"
            goto L64b
        L649:
            java.lang.String r1 = ""
        L64b:
            java.lang.String r2 = "Radio · "
            java.lang.String r0 = B.j.k(r2, r0, r1)
            goto L654
        L652:
            r0 = r41
        L654:
            E2.l.b(r0)
            D0.J r16 = r36.d()
            r1 = 4622100592565682176(0x4025000000000000, double:10.5)
            long r19 = p3.l.L(r1)
            r1 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            long r24 = p3.l.L(r1)
            r28 = 0
            r29 = 0
            r17 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r26 = 0
            r30 = 16777085(0xffff7d, float:2.3509703E-38)
            D0.J r31 = D0.J.b(r16, r17, r19, r21, r22, r23, r24, r26, r28, r29, r30)
            long r1 = r45.c()
            r4 = r13
            r13 = r1
            r30 = 0
            r33 = 0
            r12 = 0
            r1 = 0
            r41 = r15
            r15 = r1
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r24 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r34 = 0
            r35 = 65530(0xfffa, float:9.1827E-41)
            r3 = r11
            r11 = r0
            r32 = r79
            G.M.b(r11, r12, r13, r15, r17, r18, r19, r20, r22, r23, r24, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35)
            r79.s()
            goto L6b6
        L6ae:
            r36 = r2
            r3 = r11
            r4 = r48
            r5 = 0
            r41 = 8
        L6b6:
            r79.t()
            r79.s()
            r0 = r46
            V.q r0 = androidx.compose.foundation.layout.a.j(r10, r0)
            p072t.AbstractC0778b.b(r7, r0)
            if (r39 == 0) goto L72e
            r0 = -435412070(0xffffffffe60c239a, float:-1.6544701E23)
            r7.V(r0)
            if (r38 == 0) goto L6d7
            boolean r0 = r38.isEmpty()
            if (r0 == 0) goto L6d7
        L6d5:
            r2 = r5
            goto L6f6
        L6d7:
            java.util.Iterator r0 = r38.iterator()
        L6db:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L6d5
            java.lang.Object r1 = r0.next()
            com.ar.music.app.data.Track r1 = (com.ar.music.app.data.Track) r1
            java.lang.String r1 = r1.getId()
            java.lang.String r2 = r39.getId()
            boolean r1 = E2.l.a(r1, r2)
            if (r1 == 0) goto L6db
            r2 = r6
        L6f6:
            int r0 = com.ar.music.app.data.Track.$stable
            r0 = r0 | 4096(0x1000, float:5.74E-42)
            r15 = 9
            int r1 = r44 << 9
            r11 = r1 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r11
            r11 = 32768(0x8000, float:4.5918E-41)
            r0 = r0 | r11
            r11 = 57344(0xe000, float:8.0356E-41)
            r1 = r1 & r11
            r11 = r0 | r1
            r0 = r39
            r1 = r40
            r14 = r3
            r3 = r76
            r13 = r4
            r4 = r77
            r12 = r5
            r5 = r37
            r6 = r79
            r15 = r7
            r7 = r11
            f(r0, r1, r2, r3, r4, r5, r6, r7)
            r79.t()
            r0 = r13
            r1 = r14
            r2 = r15
            r5 = r36
            r6 = r45
            r4 = r62
            r7 = 26
            goto L76e
        L72e:
            r14 = r3
            r13 = r4
            r12 = r5
            r15 = r7
            r0 = -435261813(0xffffffffe60e6e8b, float:-1.681538E23)
            r15.V(r0)
            V.q r11 = androidx.compose.foundation.layout.a.i(r10)
            r0 = 34
            float r0 = (float) r0
            r7 = 26
            float r1 = (float) r7
            t.Z r1 = androidx.compose.foundation.layout.a.a(r1)
            V1.a1 r2 = new V1.a1
            r5 = r36
            r6 = r45
            r4 = r62
            r2.<init>(r5, r6, r9, r4)
            r3 = -17236676(0xfffffffffef8fd3c, float:-1.6548171E38)
            R.a r16 = R.f.b(r3, r2, r15)
            r2 = 0
            r3 = 0
            r18 = 197046(0x301b6, float:2.7612E-40)
            r19 = 24
            r12 = r0
            r0 = r13
            r13 = r1
            r1 = r14
            r14 = r2
            r2 = r15
            r15 = r3
            r17 = r79
            V1.C0.l(r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r79.t()
        L76e:
            r3 = -1399468128(0xffffffffac95cfa0, float:-4.2578857E-12)
            r2.V(r3)
            boolean r3 = r0.isEmpty()
            r15 = 0
            if (r3 != 0) goto L862
            r14 = 28
            float r3 = (float) r14
            V.q r3 = androidx.compose.foundation.layout.a.j(r10, r3)
            p072t.AbstractC0778b.b(r2, r3)
            r3 = -1399462499(0xffffffffac95e59d, float:-4.260327E-12)
            r2.V(r3)
            r11 = r44 & 112(0x70, float:1.57E-43)
            r13 = 32
            if (r11 == r13) goto L79e
            r3 = r44 & 64
            if (r3 == 0) goto L79c
            boolean r3 = r2.i(r9)
            if (r3 == 0) goto L79c
            goto L79e
        L79c:
            r3 = 0
            goto L79f
        L79e:
            r3 = 1
        L79f:
            java.lang.Object r12 = r79.L()
            if (r3 != 0) goto L7aa
            r3 = r63
            if (r12 != r3) goto L7b6
            goto L7ac
        L7aa:
            r3 = r63
        L7ac:
            V1.f r12 = new V1.f
            r7 = 23
            r12.<init>(r9, r7)
            r2.f0(r12)
        L7b6:
            r7 = r12
            D2.a r7 = (D2.a) r7
            r79.t()
            r12 = 0
            java.lang.String r16 = "Your library"
            java.lang.String r17 = "Pick up where you left off"
            java.lang.String r18 = "Recently played"
            r19 = 3126(0xc36, float:4.38E-42)
            r20 = 4
            r14 = r0
            r0 = r17
            r65 = r1
            r1 = r18
            r13 = r2
            r2 = r12
            r12 = r3
            r3 = r16
            r66 = r4
            r4 = r7
            r7 = r5
            r5 = r79
            r67 = r6
            r6 = r19
            r68 = r7
            r7 = r20
            V1.C0.r(r0, r1, r2, r3, r4, r5, r6, r7)
            r7 = 12
            float r0 = (float) r7
            t.f r1 = p072t.AbstractC0785i.h(r0)
            r6 = 11
            t.Z r0 = androidx.compose.foundation.layout.a.c(r15, r0, r15, r6)
            r2 = -1399456048(0xffffffffac95fed0, float:-4.2631246E-12)
            r13.V(r2)
            boolean r2 = r13.i(r14)
            r5 = 14
            r3 = r44 & 14
            r4 = 4
            if (r3 == r4) goto L80f
            r3 = r44 & 8
            if (r3 == 0) goto L80d
            boolean r3 = r13.i(r8)
            if (r3 == 0) goto L80d
            goto L80f
        L80d:
            r3 = 0
            goto L810
        L80f:
            r3 = 1
        L810:
            r2 = r2 | r3
            r3 = 32
            if (r11 == r3) goto L822
            r11 = r44 & 64
            if (r11 == 0) goto L820
            boolean r11 = r13.i(r9)
            if (r11 == 0) goto L820
            goto L822
        L820:
            r11 = 0
            goto L823
        L822:
            r11 = 1
        L823:
            r2 = r2 | r11
            java.lang.Object r11 = r79.L()
            if (r2 != 0) goto L82f
            if (r11 != r12) goto L82d
            goto L82f
        L82d:
            r2 = 0
            goto L838
        L82f:
            V1.X0 r11 = new V1.X0
            r2 = 0
            r11.<init>()
            r13.f0(r11)
        L838:
            r19 = r11
            D2.c r19 = (D2.c) r19
            r79.t()
            r17 = 0
            r18 = 0
            r11 = 0
            r16 = 0
            r20 = 0
            r21 = 0
            r22 = 24960(0x6180, float:3.4976E-41)
            r7 = r12
            r12 = r16
            r6 = r3
            r3 = r13
            r13 = r0
            r0 = r14
            r2 = 28
            r14 = r20
            r15 = r1
            r16 = r21
            r20 = r79
            r21 = r22
            p016e1.f.c(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            goto L874
        L862:
            r65 = r1
            r3 = r2
            r66 = r4
            r68 = r5
            r67 = r6
            r7 = r63
            r2 = 28
            r4 = 4
            r5 = 14
            r6 = 32
        L874:
            r79.t()
            int r1 = r0.size()
            r11 = -1399445309(0xffffffffac9628c3, float:-4.267782E-12)
            r3.V(r11)
            java.lang.String r14 = "error"
            java.lang.String r13 = "loading"
            r11 = 2
            if (r1 < r11) goto L9bf
            float r12 = (float) r2
            V.q r1 = androidx.compose.foundation.layout.a.j(r10, r12)
            p072t.AbstractC0778b.b(r3, r1)
            V1.Q3 r11 = r76.e()
            java.lang.String r0 = Y(r0)
            java.lang.String r1 = r11.f4150a
            boolean r1 = E2.l.a(r1, r13)
            if (r1 == 0) goto L8a5
            java.lang.String r1 = "Finding songs…"
        L8a2:
            r16 = r1
            goto L8a8
        L8a5:
            java.lang.String r1 = "Refresh"
            goto L8a2
        L8a8:
            r1 = -1399435651(0xffffffffac964e7d, float:-4.2719704E-12)
            r3.V(r1)
            r1 = r44 & 112(0x70, float:1.57E-43)
            if (r1 == r6) goto L8bf
            r1 = r44 & 64
            if (r1 == 0) goto L8bd
            boolean r1 = r3.i(r9)
            if (r1 == 0) goto L8bd
            goto L8bf
        L8bd:
            r1 = 0
            goto L8c0
        L8bf:
            r1 = 1
        L8c0:
            java.lang.Object r2 = r79.L()
            if (r1 != 0) goto L8c8
            if (r2 != r7) goto L8d2
        L8c8:
            V1.f r2 = new V1.f
            r1 = 25
            r2.<init>(r9, r1)
            r3.f0(r2)
        L8d2:
            r17 = r2
            D2.a r17 = (D2.a) r17
            r79.t()
            java.lang.String r1 = "Similar to your listening"
            r2 = 0
            r18 = 48
            r19 = 4
            r15 = r3
            r3 = r16
            r4 = r17
            r5 = r79
            r6 = r18
            r69 = r7
            r7 = r19
            V1.C0.r(r0, r1, r2, r3, r4, r5, r6, r7)
            java.lang.String r0 = r11.f4150a
            boolean r0 = E2.l.a(r0, r14)
            if (r0 == 0) goto L935
            r0 = -1399431786(0xffffffffac965d96, float:-4.2736465E-12)
            r15.V(r0)
            V.q r0 = androidx.compose.foundation.layout.a.i(r10)
            V1.p r1 = new V1.p
            r7 = r67
            r6 = r68
            r1.<init>(r11, r6, r7, r9)
            r2 = -463235531(0xffffffffe4639635, float:-1.6792938E22)
            R.a r16 = R.f.b(r2, r1, r15)
            r1 = 0
            r2 = 0
            r3 = 0
            r18 = 196662(0x30036, float:2.75582E-40)
            r19 = 28
            r11 = r0
            r5 = r13
            r13 = r3
            r4 = r14
            r14 = r1
            r3 = r15
            r1 = 10
            r15 = r2
            r17 = r79
            V1.C0.l(r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r79.t()
            r70 = r4
            r71 = r5
            r45 = r7
        L931:
            r5 = 0
        L932:
            r7 = r3
            goto L9cb
        L935:
            r5 = r13
            r4 = r14
            r3 = r15
            r7 = r67
            r6 = r68
            r1 = 10
            java.util.List r0 = r11.a()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L97a
            r0 = -1399415583(0xffffffffac969ce1, float:-4.2806735E-12)
            r3.V(r0)
            V.q r0 = androidx.compose.foundation.layout.a.i(r10)
            V1.d1 r2 = new V1.d1
            r15 = 0
            r2.<init>(r11, r6, r7, r15)
            r11 = -1543060948(0xffffffffa406c22c, float:-2.9221088E-17)
            R.a r16 = R.f.b(r11, r2, r3)
            r14 = 0
            r2 = 0
            r13 = 0
            r18 = 196662(0x30036, float:2.75582E-40)
            r19 = 28
            r11 = r0
            r0 = r15
            r15 = r2
            r17 = r79
            V1.C0.l(r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r79.t()
            r70 = r4
            r71 = r5
            r45 = r7
            r5 = r0
            goto L932
        L97a:
            r0 = 0
            r2 = -1399403545(0xffffffffac96cbe7, float:-4.285894E-12)
            r3.V(r2)
            V.q r13 = androidx.compose.foundation.layout.a.i(r10)
            float r2 = (float) r1
            t.Z r14 = androidx.compose.foundation.layout.a.b(r2, r2)
            V1.j r15 = new V1.j
            r16 = 2
            r2 = r0
            r0 = r15
            r1 = r11
            r11 = r2
            r2 = r76
            r45 = r7
            r7 = r3
            r3 = r77
            r70 = r4
            r4 = r37
            r71 = r5
            r5 = r16
            r0.<init>(r1, r2, r3, r4, r5)
            r0 = 1313940108(0x4e51228c, float:8.7717555E8)
            R.a r16 = R.f.b(r0, r15, r7)
            r0 = 0
            r15 = 0
            r18 = 197046(0x301b6, float:2.7612E-40)
            r19 = 24
            r5 = r11
            r11 = r13
            r13 = r14
            r14 = r0
            r17 = r79
            V1.C0.l(r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r79.t()
            goto L9cb
        L9bf:
            r69 = r7
            r71 = r13
            r70 = r14
            r45 = r67
            r6 = r68
            goto L931
        L9cb:
            r79.t()
            r15 = 28
            float r14 = (float) r15
            V.q r0 = androidx.compose.foundation.layout.a.j(r10, r14)
            p072t.AbstractC0778b.b(r7, r0)
            boolean r0 = r49.isEmpty()
            if (r0 != 0) goto L9e2
            java.lang.String r0 = "Play radio"
            r3 = r0
            goto L9e3
        L9e2:
            r3 = 0
        L9e3:
            r0 = -1399385549(0xffffffffac971233, float:-4.2936986E-12)
            r7.V(r0)
            boolean r0 = r49.isEmpty()
            if (r0 != 0) goto La2b
            r0 = -1399384506(0xffffffffac971646, float:-4.294151E-12)
            r7.V(r0)
            r0 = r44 & 112(0x70, float:1.57E-43)
            r13 = 32
            if (r0 == r13) goto La0a
            r0 = r44 & 64
            if (r0 == 0) goto La06
            boolean r0 = r7.i(r9)
            if (r0 == 0) goto La06
            goto La0a
        La06:
            r0 = r5
            r12 = r66
            goto La0d
        La0a:
            r12 = r66
            r0 = 1
        La0d:
            boolean r1 = r7.i(r12)
            r0 = r0 | r1
            java.lang.Object r1 = r79.L()
            r11 = r69
            if (r0 != 0) goto La1c
            if (r1 != r11) goto La24
        La1c:
            V1.Y0 r1 = new V1.Y0
            r1.<init>(r9, r12, r5)
            r7.f0(r1)
        La24:
            D2.a r1 = (D2.a) r1
            r79.t()
            r4 = r1
            goto La32
        La2b:
            r12 = r66
            r11 = r69
            r13 = 32
            r4 = 0
        La32:
            r79.t()
            java.lang.String r1 = "Latest songs"
            r2 = 0
            java.lang.String r0 = "Fresh this week"
            r16 = 54
            r17 = 4
            r5 = r79
            r72 = r6
            r6 = r16
            r15 = r7
            r8 = r45
            r7 = r17
            V1.C0.r(r0, r1, r2, r3, r4, r5, r6, r7)
            boolean r0 = r38.isEmpty()
            java.lang.String r7 = r12.f4153a
            if (r0 != 0) goto Laa2
            r0 = -1399380679(0xffffffffac972539, float:-4.2958107E-12)
            r15.V(r0)
            V.q r6 = androidx.compose.foundation.layout.a.i(r10)
            r0 = 10
            float r0 = (float) r0
            t.Z r16 = androidx.compose.foundation.layout.a.b(r0, r0)
            V1.j r5 = new V1.j
            r17 = 1
            r0 = r5
            r1 = r38
            r2 = r76
            r3 = r77
            r4 = r37
            r13 = r5
            r5 = r17
            r0.<init>(r1, r2, r3, r4, r5)
            r0 = 1261550952(0x4b31bd68, float:1.164836E7)
            R.a r0 = R.f.b(r0, r13, r15)
            r1 = 0
            r2 = 0
            r18 = 197046(0x301b6, float:2.7612E-40)
            r19 = 24
            r5 = r11
            r11 = r6
            r3 = r12
            r12 = r14
            r6 = 32
            r13 = r16
            r4 = r14
            r14 = r1
            r1 = r15
            r15 = r2
            r16 = r0
            r17 = r79
            V1.C0.l(r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r79.t()
            r2 = r71
            r0 = r72
            goto Lb1a
        Laa2:
            r5 = r11
            r3 = r12
            r6 = r13
            r4 = r14
            r1 = r15
            r2 = r71
            boolean r0 = E2.l.a(r7, r2)
            if (r0 == 0) goto Ladf
            r0 = -1399371442(0xffffffffac97494e, float:-4.2998166E-12)
            r1.V(r0)
            V.q r11 = androidx.compose.foundation.layout.a.i(r10)
            V1.i r0 = new V1.i
            r15 = r72
            r14 = 1
            r0.<init>(r15, r8, r14)
            r12 = 1056302047(0x3ef5e3df, float:0.48025414)
            R.a r16 = R.f.b(r12, r0, r1)
            r0 = 0
            r17 = 0
            r13 = 0
            r18 = 196662(0x30036, float:2.75582E-40)
            r19 = 28
            r12 = r4
            r14 = r0
            r0 = r15
            r15 = r17
            r17 = r79
            V1.C0.l(r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r79.t()
            goto Lb1a
        Ladf:
            r11 = r70
            r0 = r72
            boolean r11 = E2.l.a(r7, r11)
            if (r11 == 0) goto Lb11
            r11 = -1399365292(0xffffffffac976154, float:-4.3024837E-12)
            r1.V(r11)
            V.q r11 = androidx.compose.foundation.layout.a.i(r10)
            V1.a1 r12 = new V1.a1
            r12.<init>(r3, r0, r8, r9)
            r13 = 1228716128(0x493cb860, float:772998.0)
            R.a r16 = R.f.b(r13, r12, r1)
            r14 = 0
            r15 = 0
            r13 = 0
            r18 = 196662(0x30036, float:2.75582E-40)
            r19 = 28
            r12 = r4
            r17 = r79
            V1.C0.l(r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r79.t()
            goto Lb1a
        Lb11:
            r11 = -430220252(0xffffffffe65b5c24, float:-2.5897449E23)
            r1.V(r11)
            r79.t()
        Lb1a:
            r11 = -1399347419(0xffffffffac97a725, float:-4.310235E-12)
            r1.V(r11)
            boolean r11 = r43.isEmpty()
            if (r11 != 0) goto Lc26
            V.q r11 = androidx.compose.foundation.layout.a.j(r10, r4)
            p072t.AbstractC0778b.b(r1, r11)
            java.lang.String r3 = r3.a()
            boolean r11 = N2.o.G0(r3)
            if (r11 == 0) goto Lb39
            java.lang.String r3 = "Charts"
        Lb39:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "Most searched · "
            r11.<init>(r12)
            r11.append(r3)
            java.lang.String r3 = r11.toString()
            r11 = -1399338685(0xffffffffac97c943, float:-4.3140227E-12)
            r1.V(r11)
            r11 = r44 & 112(0x70, float:1.57E-43)
            if (r11 == r6) goto Lb60
            r12 = r44 & 64
            if (r12 == 0) goto Lb5c
            boolean r12 = r1.i(r9)
            if (r12 == 0) goto Lb5c
            goto Lb60
        Lb5c:
            r15 = r43
            r12 = 0
            goto Lb63
        Lb60:
            r15 = r43
            r12 = 1
        Lb63:
            boolean r13 = r1.i(r15)
            r12 = r12 | r13
            java.lang.Object r13 = r79.L()
            if (r12 != 0) goto Lb70
            if (r13 != r5) goto Lb7a
        Lb70:
            V1.U r13 = new V1.U
            r12 = 9
            r13.<init>(r9, r15, r12)
            r1.f0(r13)
        Lb7a:
            r12 = r13
            D2.a r12 = (D2.a) r12
            r79.t()
            r13 = 0
            java.lang.String r14 = "Play radio"
            java.lang.String r16 = "Most searched songs"
            r17 = 3120(0xc30, float:4.372E-42)
            r18 = 4
            r36 = r0
            r0 = r3
            r3 = r1
            r1 = r16
            r73 = r2
            r2 = r13
            r13 = r3
            r3 = r14
            r14 = r4
            r4 = r12
            r12 = r5
            r5 = r79
            r16 = r14
            r14 = r6
            r6 = r17
            r74 = r7
            r7 = r18
            V1.C0.r(r0, r1, r2, r3, r4, r5, r6, r7)
            r0 = 14
            float r1 = (float) r0
            t.f r1 = p072t.AbstractC0785i.h(r1)
            r2 = 12
            float r2 = (float) r2
            r3 = 11
            r4 = 0
            t.Z r2 = androidx.compose.foundation.layout.a.c(r4, r2, r4, r3)
            r3 = -1399332673(0xffffffffac97e0bf, float:-4.31663E-12)
            r13.V(r3)
            boolean r3 = r13.i(r15)
            r4 = r44 & 14
            r5 = 4
            if (r4 == r5) goto Lbd8
            r4 = r44 & 8
            if (r4 == 0) goto Lbd3
            r4 = r76
            r6 = r8
            boolean r7 = r13.i(r4)
            if (r7 == 0) goto Lbd6
            goto Lbdb
        Lbd3:
            r4 = r76
            r6 = r8
        Lbd6:
            r7 = 0
            goto Lbdc
        Lbd8:
            r4 = r76
            r6 = r8
        Lbdb:
            r7 = 1
        Lbdc:
            r3 = r3 | r7
            if (r11 == r14) goto Lbec
            r7 = r44 & 64
            if (r7 == 0) goto Lbea
            boolean r7 = r13.i(r9)
            if (r7 == 0) goto Lbea
            goto Lbec
        Lbea:
            r7 = 0
            goto Lbed
        Lbec:
            r7 = 1
        Lbed:
            r3 = r3 | r7
            java.lang.Object r7 = r79.L()
            if (r3 != 0) goto Lbf9
            if (r7 != r12) goto Lbf7
            goto Lbf9
        Lbf7:
            r3 = 1
            goto Lc02
        Lbf9:
            V1.X0 r7 = new V1.X0
            r3 = 1
            r7.<init>()
            r13.f0(r7)
        Lc02:
            r19 = r7
            D2.c r19 = (D2.c) r19
            r79.t()
            r17 = 0
            r18 = 0
            r11 = 0
            r7 = 0
            r8 = 0
            r20 = 0
            r21 = 24960(0x6180, float:3.4976E-41)
            r3 = r12
            r12 = r7
            r7 = r13
            r13 = r2
            r2 = r14
            r75 = r16
            r14 = r8
            r8 = r15
            r15 = r1
            r16 = r20
            r20 = r79
            p016e1.f.c(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            goto Lc39
        Lc26:
            r36 = r0
            r73 = r2
            r75 = r4
            r3 = r5
            r2 = r6
            r74 = r7
            r6 = r8
            r8 = r43
            r0 = 14
            r5 = 4
            r4 = r76
            r7 = r1
        Lc39:
            r79.t()
            r1 = -1399313936(0xffffffffac9829f0, float:-4.324756E-12)
            r7.V(r1)
            r1 = r73
            r11 = r74
            boolean r1 = E2.l.a(r11, r1)
            if (r1 == 0) goto Lc91
            boolean r1 = r38.isEmpty()
            if (r1 == 0) goto Lc58
            boolean r1 = r8.isEmpty()
            if (r1 != 0) goto Lc91
        Lc58:
            float r1 = (float) r0
            V.q r1 = androidx.compose.foundation.layout.a.j(r10, r1)
            p072t.AbstractC0778b.b(r7, r1)
            D0.J r31 = r36.b()
            long r13 = r6.d()
            r30 = 0
            r33 = 6
            java.lang.String r11 = "Updating fresh picks…"
            r12 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r34 = 0
            r35 = 65530(0xfffa, float:9.1827E-41)
            r32 = r79
            G.M.b(r11, r12, r13, r15, r17, r18, r19, r20, r22, r23, r24, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35)
        Lc91:
            r79.t()
            r1 = 36
            float r1 = (float) r1
            V.q r1 = androidx.compose.foundation.layout.a.j(r10, r1)
            p072t.AbstractC0778b.b(r7, r1)
            V.q r11 = androidx.compose.foundation.layout.a.i(r10)
            float r13 = (float) r0
            r14 = 0
            r15 = 0
            r12 = 0
            r16 = 13
            V.q r0 = androidx.compose.foundation.layout.a.r(r11, r12, r13, r14, r15, r16)
            t.d r1 = p072t.AbstractC0785i.a()
            r11 = r65
            r8 = 54
            t.e0 r1 = p072t.d0.b(r1, r11, r7, r8)
            int r8 = J.C0103d.H(r79)
            J.n0 r11 = r79.y()
            V.q r0 = V.a.d(r7, r0)
            u0.j r12 = p077u0.InterfaceC0812k.f11355c
            r12.getClass()
            u0.i r12 = p077u0.C0811j.a()
            r79.Z()
            boolean r13 = r79.B()
            if (r13 == 0) goto Lcda
            r7.m(r12)
            goto Lcdd
        Lcda:
            r79.i0()
        Lcdd:
            u0.h r12 = p077u0.C0811j.c()
            J.C0103d.V(r12, r7, r1)
            u0.h r1 = p077u0.C0811j.e()
            J.C0103d.V(r1, r7, r11)
            u0.h r1 = p077u0.C0811j.b()
            boolean r11 = r79.B()
            if (r11 != 0) goto Ld03
            java.lang.Object r11 = r79.L()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r8)
            boolean r11 = E2.l.a(r11, r12)
            if (r11 != 0) goto Ld06
        Ld03:
            p046m0.a.h(r8, r7, r8, r1)
        Ld06:
            u0.h r1 = p077u0.C0811j.d()
            J.C0103d.V(r1, r7, r0)
            t.c r0 = p072t.AbstractC0785i.f10861c
            r1 = r64
            r8 = 0
            t.w r0 = p072t.AbstractC0796u.a(r0, r1, r7, r8)
            int r1 = J.C0103d.H(r79)
            J.n0 r11 = r79.y()
            V.q r12 = V.a.d(r7, r10)
            u0.i r13 = p077u0.C0811j.a()
            r79.Z()
            boolean r14 = r79.B()
            if (r14 == 0) goto Ld33
            r7.m(r13)
            goto Ld36
        Ld33:
            r79.i0()
        Ld36:
            u0.h r13 = p077u0.C0811j.c()
            J.C0103d.V(r13, r7, r0)
            u0.h r0 = p077u0.C0811j.e()
            J.C0103d.V(r0, r7, r11)
            u0.h r0 = p077u0.C0811j.b()
            boolean r11 = r79.B()
            if (r11 != 0) goto Ld5c
            java.lang.Object r11 = r79.L()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r1)
            boolean r11 = E2.l.a(r11, r13)
            if (r11 != 0) goto Ld5f
        Ld5c:
            p046m0.a.h(r1, r7, r1, r0)
        Ld5f:
            u0.h r0 = p077u0.C0811j.d()
            J.C0103d.V(r0, r7, r12)
            D0.J r13 = r36.d()
            r0 = 3
            long r21 = p3.l.M(r0)
            r25 = 0
            r26 = 0
            r14 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r23 = 0
            r27 = 16777087(0xffff7f, float:2.3509706E-38)
            D0.J r31 = D0.J.b(r13, r14, r16, r18, r19, r20, r21, r23, r25, r26, r27)
            long r13 = r6.c()
            I0.y r1 = I0.y.f1769e
            I0.y r18 = p046m0.d.U()
            r33 = 196614(0x30006, float:2.75515E-40)
            java.lang.String r11 = "AR MUSIC"
            r12 = 0
            r15 = 0
            r17 = 0
            r20 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r34 = 0
            r35 = 65498(0xffda, float:9.1782E-41)
            r32 = r79
            G.M.b(r11, r12, r13, r15, r17, r18, r19, r20, r22, r23, r24, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35)
            float r0 = (float) r0
            V.q r0 = androidx.compose.foundation.layout.a.j(r10, r0)
            p072t.AbstractC0778b.b(r7, r0)
            D0.J r31 = r36.b()
            long r13 = r6.d()
            r33 = 6
            java.lang.String r11 = "Sound in glass · Native Android edition"
            r18 = 0
            r35 = 65530(0xfffa, float:9.1827E-41)
            G.M.b(r11, r12, r13, r15, r17, r18, r19, r20, r22, r23, r24, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35)
            r79.s()
            float r0 = (float) r5
            t.f r0 = p072t.AbstractC0785i.h(r0)
            V.h r1 = V.b.f3670m
            r5 = 6
            t.e0 r0 = p072t.d0.b(r0, r1, r7, r5)
            int r1 = J.C0103d.H(r79)
            J.n0 r5 = r79.y()
            V.q r11 = V.a.d(r7, r10)
            u0.i r12 = p077u0.C0811j.a()
            r79.Z()
            boolean r13 = r79.B()
            if (r13 == 0) goto Ldfe
            r7.m(r12)
            goto Le01
        Ldfe:
            r79.i0()
        Le01:
            u0.h r12 = p077u0.C0811j.c()
            J.C0103d.V(r12, r7, r0)
            u0.h r0 = p077u0.C0811j.e()
            J.C0103d.V(r0, r7, r5)
            u0.h r0 = p077u0.C0811j.b()
            boolean r5 = r79.B()
            if (r5 != 0) goto Le27
            java.lang.Object r5 = r79.L()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r1)
            boolean r5 = E2.l.a(r5, r12)
            if (r5 != 0) goto Le2a
        Le27:
            p046m0.a.h(r1, r7, r1, r0)
        Le2a:
            u0.h r0 = p077u0.C0811j.d()
            J.C0103d.V(r0, r7, r11)
            r0 = 721018267(0x2af9dd9b, float:4.4385055E-13)
            r7.V(r0)
            r0 = r44 & 112(0x70, float:1.57E-43)
            if (r0 == r2) goto Le48
            r1 = r44 & 64
            if (r1 == 0) goto Le46
            boolean r1 = r7.i(r9)
            if (r1 == 0) goto Le46
            goto Le48
        Le46:
            r5 = r8
            goto Le49
        Le48:
            r5 = 1
        Le49:
            java.lang.Object r1 = r79.L()
            if (r5 != 0) goto Le51
            if (r1 != r3) goto Le5b
        Le51:
            V1.f r1 = new V1.f
            r5 = 26
            r1.<init>(r9, r5)
            r7.f0(r1)
        Le5b:
            r12 = r1
            D2.a r12 = (D2.a) r12
            r79.t()
            long r13 = r6.c()
            c0.u r15 = p009c0.C0518u.a(r13)
            r14 = 0
            r16 = 0
            java.lang.String r11 = "Library"
            r13 = 0
            r18 = 6
            r19 = 44
            r17 = r79
            V1.C0.t(r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r1 = 721020888(0x2af9e7d8, float:4.439216E-13)
            r7.V(r1)
            if (r0 == r2) goto Le8d
            r1 = r44 & 64
            if (r1 == 0) goto Le8b
            boolean r1 = r7.i(r9)
            if (r1 == 0) goto Le8b
            goto Le8d
        Le8b:
            r5 = r8
            goto Le8e
        Le8d:
            r5 = 1
        Le8e:
            java.lang.Object r1 = r79.L()
            if (r5 != 0) goto Le96
            if (r1 != r3) goto Lea0
        Le96:
            V1.f r1 = new V1.f
            r5 = 27
            r1.<init>(r9, r5)
            r7.f0(r1)
        Lea0:
            r12 = r1
            D2.a r12 = (D2.a) r12
            r79.t()
            long r13 = r6.c()
            c0.u r15 = p009c0.C0518u.a(r13)
            r14 = 0
            r16 = 0
            java.lang.String r11 = "Home"
            r13 = 0
            r18 = 6
            r19 = 44
            r17 = r79
            V1.C0.t(r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r1 = 721023544(0x2af9f238, float:4.4399358E-13)
            r7.V(r1)
            if (r0 == r2) goto Led2
            r1 = r44 & 64
            if (r1 == 0) goto Led0
            boolean r1 = r7.i(r9)
            if (r1 == 0) goto Led0
            goto Led2
        Led0:
            r5 = r8
            goto Led3
        Led2:
            r5 = 1
        Led3:
            java.lang.Object r1 = r79.L()
            if (r5 != 0) goto Ledb
            if (r1 != r3) goto Lee5
        Ledb:
            V1.f r1 = new V1.f
            r5 = 28
            r1.<init>(r9, r5)
            r7.f0(r1)
        Lee5:
            r12 = r1
            D2.a r12 = (D2.a) r12
            r79.t()
            long r5 = r6.c()
            c0.u r15 = p009c0.C0518u.a(r5)
            r14 = 0
            r16 = 0
            java.lang.String r11 = "Settings"
            r13 = 0
            r18 = 6
            r19 = 44
            r17 = r79
            V1.C0.t(r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r79.s()
            r79.s()
            r1 = -1399276521(0xffffffffac98bc17, float:-4.340982E-12)
            r7.V(r1)
            if (r0 == r2) goto Lf1d
            r0 = r44 & 64
            if (r0 == 0) goto Lf1b
            boolean r0 = r7.i(r9)
            if (r0 == 0) goto Lf1b
            goto Lf1d
        Lf1b:
            r5 = r8
            goto Lf1e
        Lf1d:
            r5 = 1
        Lf1e:
            java.lang.Object r0 = r79.L()
            if (r5 != 0) goto Lf26
            if (r0 != r3) goto Lf30
        Lf26:
            V1.f r0 = new V1.f
            r1 = 24
            r0.<init>(r9, r1)
            r7.f0(r0)
        Lf30:
            D2.a r0 = (D2.a) r0
            r79.t()
            r1 = 0
            V1.C0.d(r0, r1, r7, r8)
            r0 = r75
            V.q r0 = androidx.compose.foundation.layout.a.j(r10, r0)
            p072t.AbstractC0778b.b(r7, r0)
            r79.s()
        Lf45:
            J.s0 r6 = r79.u()
            if (r6 == 0) goto Lf5d
            V1.s r7 = new V1.s
            r5 = 3
            r0 = r7
            r1 = r76
            r2 = r77
            r3 = r78
            r4 = r80
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f(r7)
        Lf5d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: E1.b.i(V1.j4, V1.S2, t.Z, J.p, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:174:0x040a  */
    /* JADX WARN: Code duplicated, block: B:181:0x041b  */
    /* JADX WARN: Code duplicated, block: B:220:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:221:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:224:0x0561  */
    /* JADX WARN: Code duplicated, block: B:226:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:229:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:231:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:232:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:234:0x0626  */
    /* JADX WARN: Code duplicated, block: B:236:0x063f  */
    /* JADX WARN: Code duplicated, block: B:237:0x0641  */
    /* JADX WARN: Code duplicated, block: B:241:0x06de  */
    /* JADX WARN: Code duplicated, block: B:243:0x0706  */
    /* JADX WARN: Code duplicated, block: B:245:0x070e  */
    /* JADX WARN: Code duplicated, block: B:250:0x072e  */
    /* JADX WARN: Code duplicated, block: B:256:0x075e  */
    /* JADX WARN: Code duplicated, block: B:257:0x0762  */
    /* JADX WARN: Code duplicated, block: B:262:0x077d  */
    /* JADX WARN: Code duplicated, block: B:265:0x07ab  */
    /* JADX WARN: Code duplicated, block: B:266:0x07af  */
    /* JADX WARN: Code duplicated, block: B:271:0x07ca  */
    /* JADX WARN: Code duplicated, block: B:273:0x07e3  */
    /* JADX WARN: Code duplicated, block: B:276:0x0811  */
    /* JADX WARN: Code duplicated, block: B:282:0x0820  */
    /* JADX WARN: Code duplicated, block: B:286:0x0829  */
    /* JADX WARN: Code duplicated, block: B:288:0x082d  */
    public static final void j(j4 j4Var, final S2 s3, Z z3, C0127p c0127p, int i4) {
        String themeKey;
        List<String> list;
        int i5;
        boolean z4;
        int i6;
        boolean z5;
        boolean z6;
        Object objB;
        float f4;
        C0809h c0809h;
        String strY;
        int i7;
        float f5;
        float f6;
        V.n nVar;
        W1.a aVar;
        W1.b bVar;
        float f7;
        C0127p c0127p2;
        V.n nVar2;
        R.a aVarB;
        R.a aVarB2;
        boolean z7;
        S2 s4;
        boolean z8;
        Object objL;
        int i8;
        C0810i c0810i;
        C0809h c0809h2;
        int i9;
        int i10;
        float f8;
        Integer num;
        l.e("state", j4Var);
        l.e("vm", s3);
        c0127p.X(754478777);
        int i11 = (i4 & 6) == 0 ? ((i4 & 8) == 0 ? c0127p.g(j4Var) : c0127p.i(j4Var) ? 4 : 2) | i4 : i4;
        if ((i4 & 48) == 0) {
            i11 |= (i4 & 64) == 0 ? c0127p.g(s3) : c0127p.i(s3) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i11 |= c0127p.g(z3) ? 256 : 128;
        }
        int i12 = i11;
        if ((i12 & 147) == 146 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.a aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar2 = (W1.b) c0127p.l(W1.c.f5209d);
            final Context context = (Context) c0127p.l(AndroidCompositionLocals_androidKt.f5871b);
            boolean z9 = ((Configuration) c0127p.l(AndroidCompositionLocals_androidKt.f5870a)).screenWidthDp >= 1040;
            p022g.a aVar3 = new p022g.a(0);
            c0127p.V(1982626617);
            int i13 = i12 & 112;
            boolean zI = c0127p.i(context) | (i13 == 32 || ((i12 & 64) != 0 && c0127p.i(s3)));
            Object objL2 = c0127p.L();
            W w3 = C0119l.f2024a;
            if (zI || objL2 == w3) {
                final int i14 = 0;
                objL2 = new D2.c() { // from class: V1.J3
                    @Override // D2.c
                    public final Object invoke(Object obj) {
                        Object objB2;
                        Object objB3;
                        Object objB4;
                        switch (i14) {
                            case 0:
                                S2 s5 = s3;
                                Context context2 = context;
                                Uri uri = (Uri) obj;
                                if (uri != null) {
                                    try {
                                        OutputStream outputStreamOpenOutputStream = context2.getContentResolver().openOutputStream(uri);
                                        if (outputStreamOpenOutputStream != null) {
                                            try {
                                                byte[] bytes = s5.q().getBytes(N2.a.f2613a);
                                                E2.l.d("getBytes(...)", bytes);
                                                outputStreamOpenOutputStream.write(bytes);
                                                android.support.v4.media.session.b.C(outputStreamOpenOutputStream, null);
                                            } catch (Throwable th) {
                                                try {
                                                    throw th;
                                                } catch (Throwable th2) {
                                                    android.support.v4.media.session.b.C(outputStreamOpenOutputStream, th);
                                                    throw th2;
                                                }
                                            }
                                        }
                                        objB2 = Boolean.TRUE;
                                    } catch (Throwable th3) {
                                        objB2 = p064q2.a.b(th3);
                                    }
                                    Object obj2 = Boolean.FALSE;
                                    if (objB2 instanceof p064q2.k) {
                                        objB2 = obj2;
                                    }
                                    boolean zBooleanValue = ((Boolean) objB2).booleanValue();
                                    s5.Z(zBooleanValue ? "Library exported as JSON" : "Could not write the export file.", zBooleanValue ? "success" : "warning");
                                }
                                return p064q2.y.f10150a;
                            default:
                                Context context3 = context;
                                Uri uri2 = (Uri) obj;
                                if (uri2 != null) {
                                    try {
                                        InputStream inputStreamOpenInputStream = context3.getContentResolver().openInputStream(uri2);
                                        if (inputStreamOpenInputStream != null) {
                                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenInputStream, N2.a.f2613a), 8192);
                                            try {
                                                StringWriter stringWriter = new StringWriter();
                                                char[] cArr = new char[8192];
                                                for (int i15 = bufferedReader.read(cArr); i15 >= 0; i15 = bufferedReader.read(cArr)) {
                                                    stringWriter.write(cArr, 0, i15);
                                                }
                                                objB3 = stringWriter.toString();
                                                E2.l.d("toString(...)", objB3);
                                                android.support.v4.media.session.b.C(bufferedReader, null);
                                            } catch (Throwable th4) {
                                                try {
                                                    throw th4;
                                                } catch (Throwable th5) {
                                                    android.support.v4.media.session.b.C(bufferedReader, th4);
                                                    throw th5;
                                                }
                                            }
                                        } else {
                                            objB3 = null;
                                        }
                                    } catch (Throwable th6) {
                                        objB3 = p064q2.a.b(th6);
                                    }
                                    if (objB3 instanceof p064q2.k) {
                                        objB3 = null;
                                    }
                                    String str = (String) objB3;
                                    S2 s6 = s3;
                                    if (str == null || N2.o.G0(str)) {
                                        s6.Z("Could not read that file.", "warning");
                                    } else {
                                        s6.getClass();
                                        try {
                                            e3.c cVar = s6.f4224j;
                                            cVar.getClass();
                                            objB4 = (ImportedPayload) cVar.a(str, ImportedPayload.Companion.serializer());
                                        } catch (Throwable th7) {
                                            objB4 = p064q2.a.b(th7);
                                        }
                                        if (objB4 instanceof p064q2.k) {
                                            objB4 = null;
                                        }
                                        ImportedPayload importedPayload = (ImportedPayload) objB4;
                                        if (importedPayload == null) {
                                            s6.Z("That file is not an AR MUSIC library export.", "warning");
                                        } else {
                                            AbstractC0180y.q(androidx.lifecycle.N.h(s6), null, null, new C0324x2(importedPayload, s6, null), 3);
                                        }
                                    }
                                    break;
                                }
                                return p064q2.y.f10150a;
                        }
                    }
                };
                c0127p.f0(objL2);
            }
            c0127p.q(false);
            d.i iVarN = p3.d.N(aVar3, (D2.c) objL2, c0127p, 0);
            p022g.a aVar4 = new p022g.a(1);
            c0127p.V(1982642779);
            boolean zI2 = c0127p.i(context) | (i13 == 32 || ((i12 & 64) != 0 && c0127p.i(s3)));
            Object objL3 = c0127p.L();
            if (zI2 || objL3 == w3) {
                final int i15 = 1;
                objL3 = new D2.c() { // from class: V1.J3
                    @Override // D2.c
                    public final Object invoke(Object obj) {
                        Object objB2;
                        Object objB3;
                        Object objB4;
                        switch (i15) {
                            case 0:
                                S2 s5 = s3;
                                Context context2 = context;
                                Uri uri = (Uri) obj;
                                if (uri != null) {
                                    try {
                                        OutputStream outputStreamOpenOutputStream = context2.getContentResolver().openOutputStream(uri);
                                        if (outputStreamOpenOutputStream != null) {
                                            try {
                                                byte[] bytes = s5.q().getBytes(N2.a.f2613a);
                                                E2.l.d("getBytes(...)", bytes);
                                                outputStreamOpenOutputStream.write(bytes);
                                                android.support.v4.media.session.b.C(outputStreamOpenOutputStream, null);
                                            } catch (Throwable th) {
                                                try {
                                                    throw th;
                                                } catch (Throwable th2) {
                                                    android.support.v4.media.session.b.C(outputStreamOpenOutputStream, th);
                                                    throw th2;
                                                }
                                            }
                                        }
                                        objB2 = Boolean.TRUE;
                                    } catch (Throwable th3) {
                                        objB2 = p064q2.a.b(th3);
                                    }
                                    Object obj2 = Boolean.FALSE;
                                    if (objB2 instanceof p064q2.k) {
                                        objB2 = obj2;
                                    }
                                    boolean zBooleanValue = ((Boolean) objB2).booleanValue();
                                    s5.Z(zBooleanValue ? "Library exported as JSON" : "Could not write the export file.", zBooleanValue ? "success" : "warning");
                                }
                                return p064q2.y.f10150a;
                            default:
                                Context context3 = context;
                                Uri uri2 = (Uri) obj;
                                if (uri2 != null) {
                                    try {
                                        InputStream inputStreamOpenInputStream = context3.getContentResolver().openInputStream(uri2);
                                        if (inputStreamOpenInputStream != null) {
                                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenInputStream, N2.a.f2613a), 8192);
                                            try {
                                                StringWriter stringWriter = new StringWriter();
                                                char[] cArr = new char[8192];
                                                for (int i16 = bufferedReader.read(cArr); i16 >= 0; i16 = bufferedReader.read(cArr)) {
                                                    stringWriter.write(cArr, 0, i16);
                                                }
                                                objB3 = stringWriter.toString();
                                                E2.l.d("toString(...)", objB3);
                                                android.support.v4.media.session.b.C(bufferedReader, null);
                                            } catch (Throwable th4) {
                                                try {
                                                    throw th4;
                                                } catch (Throwable th5) {
                                                    android.support.v4.media.session.b.C(bufferedReader, th4);
                                                    throw th5;
                                                }
                                            }
                                        } else {
                                            objB3 = null;
                                        }
                                    } catch (Throwable th6) {
                                        objB3 = p064q2.a.b(th6);
                                    }
                                    if (objB3 instanceof p064q2.k) {
                                        objB3 = null;
                                    }
                                    String str = (String) objB3;
                                    S2 s6 = s3;
                                    if (str == null || N2.o.G0(str)) {
                                        s6.Z("Could not read that file.", "warning");
                                    } else {
                                        s6.getClass();
                                        try {
                                            e3.c cVar = s6.f4224j;
                                            cVar.getClass();
                                            objB4 = (ImportedPayload) cVar.a(str, ImportedPayload.Companion.serializer());
                                        } catch (Throwable th7) {
                                            objB4 = p064q2.a.b(th7);
                                        }
                                        if (objB4 instanceof p064q2.k) {
                                            objB4 = null;
                                        }
                                        ImportedPayload importedPayload = (ImportedPayload) objB4;
                                        if (importedPayload == null) {
                                            s6.Z("That file is not an AR MUSIC library export.", "warning");
                                        } else {
                                            AbstractC0180y.q(androidx.lifecycle.N.h(s6), null, null, new C0324x2(importedPayload, s6, null), 3);
                                        }
                                    }
                                    break;
                                }
                                return p064q2.y.f10150a;
                        }
                    }
                };
                c0127p.f0(objL3);
            }
            c0127p.q(false);
            d.i iVarN2 = p3.d.N(aVar4, (D2.c) objL3, c0127p, 0);
            UserProfile userProfileU = G2.a.u(j4Var);
            if (userProfileU == null || (themeKey = userProfileU.getThemeKey()) == null) {
                themeKey = "ember";
            }
            ProfileTheme profileTheme = ProfileKt.profileTheme(themeKey);
            String id = userProfileU != null ? userProfileU.getId() : null;
            c0127p.V(1982656536);
            boolean zG = c0127p.g(id);
            Object objL4 = c0127p.L();
            if (zG || objL4 == w3) {
                objL4 = C0103d.N(null, W.f1975i);
                c0127p.f0(objL4);
            }
            InterfaceC0102c0 interfaceC0102c0 = (InterfaceC0102c0) objL4;
            c0127p.q(false);
            LibrarySnapshot librarySnapshot = j4Var.f4699d;
            List<String> likedTrackIds = librarySnapshot.getLikedTrackIds();
            List<String> recentlyPlayedIds = librarySnapshot.getRecentlyPlayedIds();
            c0127p.V(1982662356);
            boolean zG2 = c0127p.g(likedTrackIds) | c0127p.g(recentlyPlayedIds);
            Map map = j4Var.f4700e;
            boolean zG3 = zG2 | c0127p.g(map);
            Object objL5 = c0127p.L();
            Object obj = objL5;
            if (zG3 || objL5 == w3) {
                List listE = p067r2.l.E(p067r2.l.Q(likedTrackIds, recentlyPlayedIds));
                ArrayList arrayList = new ArrayList();
                Iterator it = listE.iterator();
                while (it.hasNext()) {
                    Track track = (Track) map.get((String) it.next());
                    if (track != null) {
                        arrayList.add(track);
                    }
                }
                c0127p.f0(arrayList);
                obj = arrayList;
            }
            List list2 = (List) obj;
            c0127p.q(false);
            c0127p.V(1982667754);
            boolean zG4 = c0127p.g(list2);
            Object objL6 = c0127p.L();
            if (zG4 || objL6 == w3) {
                Iterator it2 = list2.iterator();
                long durationSec = 0;
                while (it2.hasNext()) {
                    durationSec += (long) ((Track) it2.next()).getDurationSec();
                }
                objL6 = Long.valueOf(durationSec);
                c0127p.f0(objL6);
            }
            long jLongValue = ((Number) objL6).longValue();
            c0127p.q(false);
            c0127p.V(1982670987);
            boolean zG5 = c0127p.g(list2);
            Object objL7 = c0127p.L();
            if (zG5 || objL7 == w3) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj2 : list2) {
                    List<String> list3 = likedTrackIds;
                    String artistId = ((Track) obj2).getArtistId();
                    Object obj3 = linkedHashMap.get(artistId);
                    if (obj3 == null) {
                        ArrayList arrayList2 = new ArrayList();
                        linkedHashMap.put(artistId, arrayList2);
                        obj3 = arrayList2;
                    }
                    ((List) obj3).add(obj2);
                    likedTrackIds = list3;
                    i13 = i13;
                }
                list = likedTrackIds;
                i5 = i13;
                ArrayList arrayList3 = new ArrayList(linkedHashMap.size());
                Iterator it3 = linkedHashMap.entrySet().iterator();
                while (it3.hasNext()) {
                    Map.Entry entry = (Map.Entry) it3.next();
                    String str = (String) entry.getKey();
                    List list4 = (List) entry.getValue();
                    String primaryArtist = ((Track) p067r2.l.H(list4)).getPrimaryArtist();
                    Iterator it4 = list4.iterator();
                    long durationSec2 = 0;
                    while (it4.hasNext()) {
                        durationSec2 += (long) ((Track) it4.next()).getDurationSec();
                        it3 = it3;
                    }
                    arrayList3.add(new p064q2.o(str, primaryArtist, Long.valueOf(durationSec2)));
                    it3 = it3;
                }
                objL7 = p067r2.l.U(p067r2.l.T(arrayList3, new C0244h1(7)), 5);
                c0127p.f0(objL7);
            } else {
                list = likedTrackIds;
                i5 = i13;
            }
            List list5 = (List) objL7;
            c0127p.q(false);
            p064q2.o oVar = (p064q2.o) p067r2.l.I(list5);
            long j4 = 1;
            if (oVar != null) {
                long jLongValue2 = ((Number) oVar.f10140f).longValue();
                if (jLongValue2 >= 1) {
                    j4 = jLongValue2;
                }
            }
            long j5 = j4;
            c0127p.V(1982682644);
            boolean zG6 = c0127p.g(list2);
            Object objL8 = c0127p.L();
            Object obj4 = objL8;
            if (zG6 || objL8 == w3) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                Iterator it5 = list2.iterator();
                while (it5.hasNext()) {
                    String strResolveTrackMood = MoodsKt.resolveTrackMood((Track) it5.next());
                    Integer num2 = (Integer) linkedHashMap2.get(strResolveTrackMood);
                    linkedHashMap2.put(strResolveTrackMood, Integer.valueOf((num2 != null ? num2.intValue() : 0) + 1));
                }
                Set setEntrySet = linkedHashMap2.entrySet();
                l.d("<get-entries>(...)", setEntrySet);
                List<Map.Entry> listU = p067r2.l.U(p067r2.l.T(setEntrySet, new C0244h1(8)), 6);
                ArrayList arrayList4 = new ArrayList(p067r2.n.y(listU, 10));
                for (Map.Entry entry2 : listU) {
                    arrayList4.add(new p064q2.i(entry2.getKey(), entry2.getValue()));
                }
                c0127p.f0(arrayList4);
                obj4 = arrayList4;
            }
            List list6 = (List) obj4;
            c0127p.q(false);
            p064q2.i iVar = (p064q2.i) p067r2.l.I(list6);
            if (iVar == null || (num = (Integer) iVar.f10129e) == null) {
                z4 = true;
                i6 = 1;
            } else {
                int iIntValue = num.intValue();
                z4 = true;
                if (iIntValue < 1) {
                    iIntValue = 1;
                }
                i6 = iIntValue;
            }
            c0127p.V(1982695320);
            boolean zG7 = c0127p.g(recentlyPlayedIds) | c0127p.g(map);
            Object objL9 = c0127p.L();
            if (zG7 || objL9 == w3) {
                ArrayList arrayList5 = new ArrayList();
                Iterator<T> it6 = recentlyPlayedIds.iterator();
                while (it6.hasNext()) {
                    Track track2 = (Track) map.get((String) it6.next());
                    if (track2 != null) {
                        arrayList5.add(track2);
                    }
                }
                objL9 = p067r2.l.U(arrayList5, 8);
                c0127p.f0(objL9);
            }
            List list7 = (List) objL9;
            c0127p.q(false);
            boolean z10 = (userProfileU == null || !userProfileU.isPrivate()) ? z4 : false;
            if (!z10) {
                z5 = false;
            } else if (userProfileU != null ? userProfileU.getShowListeningHistory() : z4) {
                z5 = z4;
            } else {
                z5 = false;
            }
            if (!z10) {
                z6 = false;
            } else if (userProfileU != null ? userProfileU.getShowRecentlyPlayed() : z4) {
                z6 = z4;
            } else {
                z6 = false;
            }
            Long lValueOf = userProfileU != null ? Long.valueOf(userProfileU.getCreatedAt()) : null;
            c0127p.V(1982707694);
            boolean zG8 = c0127p.g(lValueOf);
            Object objL10 = c0127p.L();
            if (zG8 || objL10 == w3) {
                long createdAt = userProfileU != null ? userProfileU.getCreatedAt() : 0L;
                if (createdAt > 0) {
                    try {
                        objB = new SimpleDateFormat("MMMM yyyy", Locale.getDefault()).format(new Date(createdAt));
                    } catch (Throwable th) {
                        objB = p064q2.a.b(th);
                    }
                    if (objB instanceof k) {
                        objB = null;
                    }
                    objL10 = (String) objB;
                } else {
                    objL10 = null;
                }
                c0127p.f0(objL10);
            }
            String str2 = (String) objL10;
            c0127p.q(false);
            V.n nVar3 = V.n.f3688a;
            float f9 = 22;
            q qVarO = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.layout.a.m(AbstractC0551d.r(androidx.compose.foundation.layout.a.f5764c, AbstractC0551d.o(c0127p)), z3), C0.w(c0127p) ? 16 : 32, f9);
            C0779c c0779c = AbstractC0785i.f10861c;
            V.g gVar = V.b.f3673p;
            C0798w c0798wA = AbstractC0796u.a(c0779c, gVar, c0127p, 0);
            int i16 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            q qVarD = V.a.d(c0127p, qVarO);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i2 = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i2);
            } else {
                c0127p.i0();
            }
            C0809h c0809h3 = C0811j.f11351f;
            C0103d.V(c0809h3, c0127p, c0798wA);
            C0809h c0809h4 = C0811j.f11350e;
            C0103d.V(c0809h4, c0127p, interfaceC0124n0N);
            C0809h c0809h5 = C0811j.f11352g;
            if (c0127p.f2058O) {
                f4 = f9;
            } else {
                f4 = f9;
                if (!l.a(c0127p.L(), Integer.valueOf(i16))) {
                }
                c0809h = C0811j.f11349d;
                C0103d.V(c0809h, c0127p, qVarD);
                if (userProfileU == null) {
                    strY = "Profile";
                } else {
                    strY = j.y("@", userProfileU.getUsername());
                }
                i7 = i5;
                f5 = f4;
                C0.q(strY, "Your listening ", "glass.", null, f.b(-692489466, new C0318w1(s3, 1), c0127p), c0127p, 25008, 8);
                f6 = 14;
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar3, f6));
                c0127p.V(10999742);
                if (j4Var.f4703h.isEmpty()) {
                    nVar = nVar3;
                } else {
                    float f10 = 8;
                    nVar = nVar3;
                    p072t.I.a(androidx.compose.foundation.layout.a.h(nVar3, 1.0f), AbstractC0785i.h(f10), AbstractC0785i.h(f10), 0, 0, null, f.b(587754499, new O0(j4Var, s3, userProfileU, aVar2, bVar2), c0127p), c0127p, 1573302, 56);
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f6));
                }
                c0127p.q(false);
                if (userProfileU == null) {
                    c0127p.V(342787524);
                    q qVarH = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
                    float f11 = 34;
                    if (C0.w(c0127p)) {
                        f8 = 18;
                    } else {
                        f8 = 26;
                    }
                    bVar = bVar2;
                    aVar = aVar2;
                    C0.l(qVarH, f11, new Z(f8, f8, f8, f8), 0.0f, 0.0f, f.b(-1393156672, new C0224d1(bVar2, aVar2, (Object) s3, 3), c0127p), c0127p, 196662, 24);
                    c0127p.q(false);
                    c0127p2 = c0127p;
                } else {
                    aVar = aVar2;
                    bVar = bVar2;
                    c0127p.V(344741857);
                    q qVarH2 = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
                    float f12 = 34;
                    if (C0.w(c0127p)) {
                        f7 = 18;
                    } else {
                        f7 = 26;
                    }
                    C0127p c0127p3 = c0127p;
                    C0.l(qVarH2, f12, new Z(f7, f7, f7, f7), 0.0f, 0.0f, f.b(-910330025, new L3(profileTheme, userProfileU, z10, list, s3, j4Var, recentlyPlayedIds, jLongValue, bVar, aVar, str2, interfaceC0102c0), c0127p3), c0127p, 196662, 24);
                    c0127p3.q(false);
                    c0127p2 = c0127p3;
                }
                nVar2 = nVar;
                AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar2, 24));
                aVarB = f.b(1992930480, new O3(z5, z10, z6, s3, list7, list5, bVar, aVar, j5, list6, list2, i6), c0127p);
                aVarB2 = f.b(-1614280238, new P3(s3, j4Var, aVar, bVar, iVarN, iVarN2), c0127p);
                if (z9) {
                    c0127p.V(368711832);
                    q qVarH3 = androidx.compose.foundation.layout.a.h(nVar2, 1.0f);
                    e0 e0VarB = d0.b(AbstractC0785i.h(f5), V.b.f3670m, c0127p, 6);
                    i8 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                    q qVarD2 = V.a.d(c0127p, qVarH3);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0810i = c0810i2;
                        c0127p.m(c0810i);
                    } else {
                        c0810i = r47;
                        c0127p.i0();
                    }
                    C0103d.V(c0809h3, c0127p, e0VarB);
                    C0103d.V(c0809h4, c0127p, interfaceC0124n0N2);
                    if (c0127p.f2058O && l.a(c0127p.L(), Integer.valueOf(i8))) {
                        c0809h2 = c0809h5;
                    } else {
                        c0809h2 = c0809h5;
                        p046m0.a.h(i8, c0127p, i8, c0809h2);
                    }
                    C0103d.V(c0809h, c0127p, qVarD2);
                    q qVarG = g0.f10851b.g(1.65f, true);
                    C0798w c0798wA2 = AbstractC0796u.a(c0779c, gVar, c0127p, 0);
                    i9 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
                    q qVarD3 = V.a.d(c0127p, qVarG);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h3, c0127p, c0798wA2);
                    C0103d.V(c0809h4, c0127p, interfaceC0124n0N3);
                    if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i9))) {
                        p046m0.a.h(i9, c0127p, i9, c0809h2);
                    }
                    C0103d.V(c0809h, c0127p, qVarD3);
                    aVarB.invoke(c0127p, 6);
                    z7 = true;
                    c0127p.q(true);
                    q qVarG2 = g0.f10851b.g(1.0f, true);
                    C0798w c0798wA3 = AbstractC0796u.a(c0779c, gVar, c0127p, 0);
                    i10 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N4 = c0127p.n();
                    q qVarD4 = V.a.d(c0127p, qVarG2);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h3, c0127p, c0798wA3);
                    C0103d.V(c0809h4, c0127p, interfaceC0124n0N4);
                    if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i10))) {
                        p046m0.a.h(i10, c0127p, i10, c0809h2);
                    }
                    C0103d.V(c0809h, c0127p, qVarD4);
                    aVarB2.invoke(c0127p, 6);
                    c0127p.q(true);
                    c0127p.q(true);
                    c0127p.q(false);
                } else {
                    z7 = true;
                    c0127p.V(368945479);
                    aVarB.invoke(c0127p, 6);
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar2, 6));
                    aVarB2.invoke(c0127p, 6);
                    c0127p.q(false);
                }
                c0127p.V(11905529);
                if (i7 != 32) {
                    s4 = s3;
                    if ((i12 & 64) != 0 || !c0127p.i(s4)) {
                        z8 = false;
                    }
                    objL = c0127p.L();
                    if (z8 || objL == w3) {
                        objL = new C0246h3(s4, 11);
                        c0127p.f0(objL);
                    }
                    c0127p.q(false);
                    C0.d((D2.a) objL, null, c0127p, 0);
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar2, 34));
                    c0127p.q(z7);
                } else {
                    s4 = s3;
                }
                z8 = z7;
                objL = c0127p.L();
                if (z8) {
                    objL = new C0246h3(s4, 11);
                    c0127p.f0(objL);
                } else {
                    objL = new C0246h3(s4, 11);
                    c0127p.f0(objL);
                }
                c0127p.q(false);
                C0.d((D2.a) objL, null, c0127p, 0);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar2, 34));
                c0127p.q(z7);
            }
            p046m0.a.h(i16, c0127p, i16, c0809h5);
            c0809h = C0811j.f11349d;
            C0103d.V(c0809h, c0127p, qVarD);
            if (userProfileU == null) {
                strY = "Profile";
            } else {
                strY = j.y("@", userProfileU.getUsername());
            }
            i7 = i5;
            f5 = f4;
            C0.q(strY, "Your listening ", "glass.", null, f.b(-692489466, new C0318w1(s3, 1), c0127p), c0127p, 25008, 8);
            f6 = 14;
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar3, f6));
            c0127p.V(10999742);
            if (j4Var.f4703h.isEmpty()) {
                float f13 = 8;
                nVar = nVar3;
                p072t.I.a(androidx.compose.foundation.layout.a.h(nVar3, 1.0f), AbstractC0785i.h(f13), AbstractC0785i.h(f13), 0, 0, null, f.b(587754499, new O0(j4Var, s3, userProfileU, aVar2, bVar2), c0127p), c0127p, 1573302, 56);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f6));
            } else {
                nVar = nVar3;
            }
            c0127p.q(false);
            if (userProfileU == null) {
                c0127p.V(342787524);
                q qVarH4 = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
                float f14 = 34;
                if (C0.w(c0127p)) {
                    f8 = 18;
                } else {
                    f8 = 26;
                }
                bVar = bVar2;
                aVar = aVar2;
                C0.l(qVarH4, f14, new Z(f8, f8, f8, f8), 0.0f, 0.0f, f.b(-1393156672, new C0224d1(bVar2, aVar2, (Object) s3, 3), c0127p), c0127p, 196662, 24);
                c0127p.q(false);
                c0127p2 = c0127p;
            } else {
                aVar = aVar2;
                bVar = bVar2;
                c0127p.V(344741857);
                q qVarH5 = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
                float f15 = 34;
                if (C0.w(c0127p)) {
                    f7 = 18;
                } else {
                    f7 = 26;
                }
                C0127p c0127p4 = c0127p;
                C0.l(qVarH5, f15, new Z(f7, f7, f7, f7), 0.0f, 0.0f, f.b(-910330025, new L3(profileTheme, userProfileU, z10, list, s3, j4Var, recentlyPlayedIds, jLongValue, bVar, aVar, str2, interfaceC0102c0), c0127p4), c0127p, 196662, 24);
                c0127p4.q(false);
                c0127p2 = c0127p4;
            }
            nVar2 = nVar;
            AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar2, 24));
            aVarB = f.b(1992930480, new O3(z5, z10, z6, s3, list7, list5, bVar, aVar, j5, list6, list2, i6), c0127p);
            aVarB2 = f.b(-1614280238, new P3(s3, j4Var, aVar, bVar, iVarN, iVarN2), c0127p);
            if (z9) {
                c0127p.V(368711832);
                q qVarH6 = androidx.compose.foundation.layout.a.h(nVar2, 1.0f);
                e0 e0VarB2 = d0.b(AbstractC0785i.h(f5), V.b.f3670m, c0127p, 6);
                i8 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N5 = c0127p.n();
                q qVarD5 = V.a.d(c0127p, qVarH6);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0810i = c0810i2;
                    c0127p.m(c0810i);
                } else {
                    c0810i = r47;
                    c0127p.i0();
                }
                C0103d.V(c0809h3, c0127p, e0VarB2);
                C0103d.V(c0809h4, c0127p, interfaceC0124n0N5);
                if (c0127p.f2058O) {
                    c0809h2 = c0809h5;
                    p046m0.a.h(i8, c0127p, i8, c0809h2);
                } else {
                    c0809h2 = c0809h5;
                    p046m0.a.h(i8, c0127p, i8, c0809h2);
                }
                C0103d.V(c0809h, c0127p, qVarD5);
                q qVarG3 = g0.f10851b.g(1.65f, true);
                C0798w c0798wA4 = AbstractC0796u.a(c0779c, gVar, c0127p, 0);
                i9 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N6 = c0127p.n();
                q qVarD6 = V.a.d(c0127p, qVarG3);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h3, c0127p, c0798wA4);
                C0103d.V(c0809h4, c0127p, interfaceC0124n0N6);
                if (c0127p.f2058O) {
                    p046m0.a.h(i9, c0127p, i9, c0809h2);
                } else {
                    p046m0.a.h(i9, c0127p, i9, c0809h2);
                }
                C0103d.V(c0809h, c0127p, qVarD6);
                aVarB.invoke(c0127p, 6);
                z7 = true;
                c0127p.q(true);
                q qVarG4 = g0.f10851b.g(1.0f, true);
                C0798w c0798wA5 = AbstractC0796u.a(c0779c, gVar, c0127p, 0);
                i10 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N7 = c0127p.n();
                q qVarD7 = V.a.d(c0127p, qVarG4);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h3, c0127p, c0798wA5);
                C0103d.V(c0809h4, c0127p, interfaceC0124n0N7);
                if (c0127p.f2058O) {
                    p046m0.a.h(i10, c0127p, i10, c0809h2);
                } else {
                    p046m0.a.h(i10, c0127p, i10, c0809h2);
                }
                C0103d.V(c0809h, c0127p, qVarD7);
                aVarB2.invoke(c0127p, 6);
                c0127p.q(true);
                c0127p.q(true);
                c0127p.q(false);
            } else {
                z7 = true;
                c0127p.V(368945479);
                aVarB.invoke(c0127p, 6);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar2, 6));
                aVarB2.invoke(c0127p, 6);
                c0127p.q(false);
            }
            c0127p.V(11905529);
            if (i7 != 32) {
                s4 = s3;
                if ((i12 & 64) != 0) {
                }
                z8 = false;
                objL = c0127p.L();
                if (z8) {
                    objL = new C0246h3(s4, 11);
                    c0127p.f0(objL);
                } else {
                    objL = new C0246h3(s4, 11);
                    c0127p.f0(objL);
                }
                c0127p.q(false);
                C0.d((D2.a) objL, null, c0127p, 0);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar2, 34));
                c0127p.q(z7);
            } else {
                s4 = s3;
            }
            z8 = z7;
            objL = c0127p.L();
            if (z8) {
                objL = new C0246h3(s4, 11);
                c0127p.f0(objL);
            } else {
                objL = new C0246h3(s4, 11);
                c0127p.f0(objL);
            }
            c0127p.q(false);
            C0.d((D2.a) objL, null, c0127p, 0);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar2, 34));
            c0127p.q(z7);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0296s(j4Var, s3, z3, i4, 5);
        }
    }

    public static final void k(Track track, j4 j4Var, S2 s3, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(-15887265);
        if ((i4 & 6) == 0) {
            i5 = ((i4 & 8) == 0 ? c0127p.g(track) : c0127p.i(track) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= (i4 & 64) == 0 ? c0127p.g(j4Var) : c0127p.i(j4Var) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= (i4 & 512) == 0 ? c0127p.g(s3) : c0127p.i(s3) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.a aVar = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
            boolean zA = l.a(j4Var.E, track.getId());
            c0127p.V(-1867478636);
            float fA = zA ? (float) A(((X2) C0103d.x(s3.f4230p, c0127p).getValue()).f4372a / Math.max(1.0d, j4Var.f4680G), 0.0d, 1.0d) : 0.0f;
            c0127p.q(false);
            q qVarX = androidx.compose.foundation.layout.a.x(V.n.f3688a, C0.w(c0127p) ? 260 : 300);
            c0127p.V(-1867470085);
            boolean z3 = true;
            boolean zH = c0127p.h(zA) | ((i5 & 896) == 256 || ((i5 & 512) != 0 && c0127p.i(s3)));
            if ((i5 & 14) != 4 && ((i5 & 8) == 0 || !c0127p.i(track))) {
                z3 = false;
            }
            boolean z4 = zH | z3;
            Object objL = c0127p.L();
            if (z4 || objL == C0119l.f2024a) {
                objL = new U0(zA, s3, track, 0);
                c0127p.f0(objL);
            }
            c0127p.q(false);
            float f4 = 10;
            C0.l(androidx.compose.foundation.a.f(qVarX, false, null, null, (D2.a) objL, 7), 24, new Z(f4, f4, f4, f4), 6, 0.0f, f.b(2093181934, new C0239g1(aVar, track, s3, bVar, zA, fA), c0127p), c0127p, 200112, 16);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new V0(track, j4Var, s3, i4, 0);
        }
    }

    public static final void l(final List list, final j4 j4Var, final S2 s3, final List list2, final boolean z3, final boolean z4, String str, q qVar, C0127p c0127p, final int i4) {
        q qVar2;
        String str2;
        boolean z5;
        final String str3;
        final q qVar3;
        C0127p c0127p2 = c0127p;
        l.e("trackIds", list);
        l.e("state", j4Var);
        l.e("vm", s3);
        c0127p2.X(1563411008);
        int i5 = (i4 & 6) == 0 ? (c0127p2.i(list) ? 4 : 2) | i4 : i4;
        if ((i4 & 48) == 0) {
            i5 |= (i4 & 64) == 0 ? c0127p2.g(j4Var) : c0127p2.i(j4Var) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= (i4 & 512) == 0 ? c0127p2.g(s3) : c0127p2.i(s3) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= c0127p2.i(list2) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= c0127p2.h(z3) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i5 |= c0127p2.h(z4) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        int i6 = i5 | 14155776;
        if ((i6 & 4793491) == 4793490 && c0127p.C()) {
            c0127p.Q();
            str3 = str;
            qVar3 = qVar;
        } else {
            c0127p.S();
            int i7 = i4 & 1;
            V.n nVar = V.n.f3688a;
            if (i7 == 0 || c0127p.A()) {
                qVar2 = nVar;
                str2 = null;
            } else {
                c0127p.Q();
                str2 = str;
                qVar2 = qVar;
            }
            c0127p.r();
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Track track = (Track) j4Var.f4700e.get((String) it.next());
                if (track != null) {
                    arrayList.add(track);
                }
            }
            int i8 = C0.w(c0127p) ? 50 : 100;
            C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p2, 0);
            int i9 = c0127p2.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            q qVarD = V.a.d(c0127p2, qVar2);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p2.f2058O) {
                c0127p2.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p2, c0798wA);
            C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N);
            C0809h c0809h = C0811j.f11352g;
            if (c0127p2.f2058O || !l.a(c0127p.L(), Integer.valueOf(i9))) {
                p046m0.a.h(i9, c0127p2, i9, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p2, qVarD);
            c0127p2.V(865259134);
            int i10 = 0;
            for (Object obj : p067r2.l.U(arrayList, i8)) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    m.x();
                    throw null;
                }
                Track track2 = (Track) obj;
                int i12 = i6 << 3;
                int i13 = Track.$stable | 512 | (i12 & 896) | 4096 | (i12 & 7168) | (i12 & 57344);
                int i14 = i6 << 6;
                C0.u(track2, i10, j4Var, s3, list2, null, z3, z4, null, str2, null, c0127p, i13 | (3670016 & i14) | (i14 & 29360128) | ((i6 << 9) & 1879048192), 0, 1312);
                c0127p2 = c0127p;
                i10 = i11;
                arrayList = arrayList;
                qVar2 = qVar2;
                nVar = nVar;
            }
            q qVar4 = qVar2;
            V.n nVar2 = nVar;
            C0127p c0127p3 = c0127p2;
            c0127p3.q(false);
            c0127p3.V(865269906);
            if (arrayList.isEmpty()) {
                q qVarN = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.a.h(nVar2, 1.0f), 20);
                H hE = AbstractC0790n.e(V.b.f3665h, false);
                int i15 = c0127p3.f2059P;
                InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                q qVarD2 = V.a.d(c0127p3, qVarN);
                InterfaceC0812k.f11355c.getClass();
                C0810i c0810i2 = C0811j.f11347b;
                c0127p.Z();
                if (c0127p3.f2058O) {
                    c0127p3.m(c0810i2);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p3, hE);
                C0103d.V(C0811j.f11350e, c0127p3, interfaceC0124n0N2);
                C0809h c0809h2 = C0811j.f11352g;
                if (c0127p3.f2058O || !l.a(c0127p.L(), Integer.valueOf(i15))) {
                    p046m0.a.h(i15, c0127p3, i15, c0809h2);
                }
                C0103d.V(C0811j.f11349d, c0127p3, qVarD2);
                z5 = true;
                M.b("Nothing here yet.", null, ((W1.a) c0127p3.l(W1.c.f5208c)).f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((W1.b) c0127p3.l(W1.c.f5209d)).f5203j, c0127p, 6, 0, 65530);
                c0127p3.q(true);
            } else {
                z5 = true;
            }
            c0127p3.q(false);
            c0127p3.q(z5);
            str3 = str2;
            qVar3 = qVar4;
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new D2.e() { // from class: V1.T0
                @Override // D2.e
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iZ = C0103d.Z(i4 | 1);
                    String str4 = str3;
                    V.q qVar5 = qVar3;
                    E1.b.l(list, j4Var, s3, list2, z3, z4, str4, qVar5, (C0127p) obj2, iZ);
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    public static final long m(float f4, float f5) {
        return (((long) Float.floatToRawIntBits(f5)) & 4294967295L) | (Float.floatToRawIntBits(f4) << 32);
    }

    public static final C0033q n(C.S s3, InterfaceC0027k interfaceC0027k) {
        boolean z3 = s3.c() == 1;
        C0031o c0031o = (C0031o) s3.f405d;
        return new C0033q(r(c0031o, z3, true, interfaceC0027k), r(c0031o, z3, false, interfaceC0027k), z3);
    }

    public static final long o(C0914b0 c0914b0, p005b0.d dVar, p005b0.d dVar2, int i4) {
        long jQ = Q(c0914b0, dVar, i4);
        if (I.b(jQ)) {
            return I.f625b;
        }
        long jQ2 = Q(c0914b0, dVar2, i4);
        if (I.b(jQ2)) {
            return I.f625b;
        }
        int i5 = (int) (jQ >> 32);
        int i6 = (int) (jQ2 & 4294967295L);
        return p046m0.d.p(Math.min(i5, i5), Math.max(i6, i6));
    }

    public static final boolean p(D0.G g4, int i4) {
        int iE = g4.e(i4);
        if (i4 == g4.h(iE) || i4 == g4.d(iE, false)) {
            if (g4.i(i4) == g4.a(i4)) {
                return false;
            }
        } else if (g4.a(i4) == g4.a(i4 - 1)) {
            return false;
        }
        return true;
    }

    public static final C0032p q(C.S s3, C0031o c0031o, C0032p c0032p) {
        boolean z3 = s3.f403b;
        int i4 = c0031o.f515c;
        int i5 = c0031o.f514b;
        int i6 = z3 ? i5 : i4;
        p064q2.g gVar = p064q2.g.f10126e;
        p064q2.f fVarC = p064q2.a.c(gVar, new C0036u(c0031o, i6));
        p064q2.f fVarC2 = p064q2.a.c(gVar, new C0035t(c0031o, i6, z3 ? i4 : i5, s3, fVarC));
        if (1 != c0032p.f520c) {
            return (C0032p) fVarC2.getValue();
        }
        int i7 = c0031o.f516d;
        if (i6 == i7) {
            return c0032p;
        }
        D0.G g4 = (D0.G) c0031o.f517e;
        if (((Number) fVarC.getValue()).intValue() != g4.e(i7)) {
            return (C0032p) fVarC2.getValue();
        }
        int i8 = c0032p.f519b;
        long jK = g4.k(i8);
        if (i7 != -1) {
            if (i6 != i7) {
                if (!(z3 ^ (i5 >= i4 && i5 > i4))) {
                }
            }
            return c0031o.a(i6);
        }
        int i9 = I.f626c;
        return (i8 == ((int) (jK >> 32)) || i8 == ((int) (4294967295L & jK))) ? (C0032p) fVarC2.getValue() : c0031o.a(i6);
    }

    public static final C0032p r(C0031o c0031o, boolean z3, boolean z4, InterfaceC0027k interfaceC0027k) {
        long j4;
        long jA = interfaceC0027k.a(c0031o, z4 ? c0031o.f514b : c0031o.f515c);
        if (z3 ^ z4) {
            int i4 = I.f626c;
            j4 = jA >> 32;
        } else {
            int i5 = I.f626c;
            j4 = 4294967295L & jA;
        }
        return c0031o.a((int) j4);
    }

    public static void s(StringBuilder sb, Object obj, D2.c cVar) {
        if (cVar != null) {
            sb.append((CharSequence) cVar.invoke(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append((CharSequence) String.valueOf(obj));
        }
    }

    public static final long t(String str) {
        Object objB;
        try {
            objB = new C0518u(AbstractC0514p.c(Color.parseColor(str)));
        } catch (Throwable th) {
            objB = p064q2.a.b(th);
        }
        Object c0518u = new C0518u(C0518u.f7294c);
        if (objB instanceof k) {
            objB = c0518u;
        }
        return ((C0518u) objB).f7301a;
    }

    public static List u(int... iArr) {
        return iArr.length == 0 ? Collections.emptyList() : new p011c2.b(0, iArr.length, iArr);
    }

    public static final C0032p v(C0032p c0032p, C0031o c0031o, int i4) {
        return new C0032p(((D0.G) c0031o.f517e).a(i4), i4, c0032p.f520c);
    }

    public static int w(int i4, int i5) {
        long j4 = ((long) i4) + ((long) i5);
        int i6 = (int) j4;
        if (j4 == ((long) i6)) {
            return i6;
        }
        throw new ArithmeticException("overflow: checkedAdd(" + i4 + ", " + i5 + ")");
    }

    public static int x(long j4) {
        int i4 = (int) j4;
        android.support.v4.media.session.b.w(((long) i4) == j4, "Out of range: %s", j4);
        return i4;
    }

    public static float y(float f4, float f5) {
        return f4 < f5 ? f5 : f4;
    }

    public static float z(float f4, float f5) {
        return f4 > f5 ? f5 : f4;
    }
}
