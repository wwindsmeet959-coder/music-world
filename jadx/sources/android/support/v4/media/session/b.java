package android.support.v4.media.session;

import B0.g;
import B0.h;
import C.f0;
import D0.C0043b;
import D0.J;
import D2.e;
import E2.l;
import G.AbstractC0078n;
import G.M;
import G1.C0082c;
import I0.C0084a;
import I0.E;
import I0.I;
import I0.InterfaceC0094k;
import I0.s;
import I0.t;
import I0.y;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.C0130q0;
import J.C0133s0;
import J.InterfaceC0102c0;
import J.InterfaceC0124n0;
import J.Q0;
import J.T;
import J.W;
import M2.k;
import N2.v;
import Q2.AbstractC0180y;
import R.f;
import T.C0183b;
import T2.A;
import T2.Q;
import U1.m;
import V.n;
import V.q;
import V1.B1;
import V1.C0;
import V1.C0207a;
import V1.C0218c0;
import V1.C0219c1;
import V1.C0224d1;
import V1.C0232f;
import V1.C0237g;
import V1.C0282p;
import V1.C0296s;
import V1.C0306u;
import V1.C0309u2;
import V1.C0316w;
import V1.C0321x;
import V1.C0326y;
import V1.C0331z;
import V1.C1;
import V1.F0;
import V1.H;
import V1.O0;
import V1.S2;
import V1.T2;
import V1.U2;
import V1.V3;
import V1.W2;
import V1.Y0;
import V1.h4;
import V1.i4;
import V1.j4;
import android.content.Context;
import android.graphics.Typeface;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.lifecycle.EnumC0421o;
import androidx.lifecycle.InterfaceC0425t;
import androidx.lifecycle.N;
import androidx.media3.common.C;
import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import com.ar.music.app.data.ModelsKt;
import com.ar.music.app.data.Palette;
import com.ar.music.app.data.Track;
import com.ar.music.app.data.UserPlaylist;
import com.ar.music.app.data.UserProfile;
import com.google.common.util.concurrent.u;
import com.google.common.util.concurrent.w;
import d3.V;
import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p001a0.p;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p009c0.S;
import p013d1.AbstractC0551d;
import p031i0.C0620e;
import p031i0.C0621f;
import p031i0.G;
import p046m0.d;
import p049n.x;
import p053o.AbstractC0644e;
import p053o.InterfaceC0664z;
import p069s0.C0760i;
import p069s0.r;
import p072t.AbstractC0778b;
import p072t.AbstractC0785i;
import p072t.AbstractC0790n;
import p072t.AbstractC0796u;
import p072t.C0779c;
import p072t.C0798w;
import p072t.C0799x;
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
import p079u2.i;
import p079u2.j;
import p081v0.K;
import u3.o;
import u3.z;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static C0621f f5654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static C0621f f5655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static C0621f f5656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static C0621f f5657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static C0621f f5658e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static C0621f f5659f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static C0621f f5660g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static C0621f f5661h;

    public b() {
        new ConcurrentHashMap();
    }

    public static void A(int i4, int i5, int i6) {
        String strU;
        if (i4 < 0 || i5 < i4 || i5 > i6) {
            if (i4 < 0 || i4 > i6) {
                strU = u(i4, i6, "start index");
            } else {
                strU = (i5 < 0 || i5 > i6) ? u(i5, i6, "end index") : d.a0("end index (%s) must not be less than start index (%s)", Integer.valueOf(i5), Integer.valueOf(i4));
            }
            throw new IndexOutOfBoundsException(strU);
        }
    }

    public static void B(String str, boolean z3) {
        if (!z3) {
            throw new IllegalStateException(str);
        }
    }

    public static final void C(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                p064q2.a.a(th, th2);
            }
        }
    }

    public static Handler D(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return V0.a.b(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException e4) {
            e = e4;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InstantiationException e5) {
            e = e5;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (NoSuchMethodException e6) {
            e = e6;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InvocationTargetException e7) {
            Throwable cause = e7.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    public static final void F(o oVar, z zVar) throws IOException {
        try {
            IOException iOException = null;
            for (z zVar2 : oVar.f(zVar)) {
                try {
                    if (oVar.g(zVar2).f11501b) {
                        F(oVar, zVar2);
                    }
                    oVar.c(zVar2);
                } catch (IOException e4) {
                    if (iOException == null) {
                        iOException = e4;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    public static final long G(long j4) {
        long j5 = (j4 << 1) + 1;
        int i4 = O2.a.f2738g;
        int i5 = O2.b.f2740a;
        return j5;
    }

    public static final long H(long j4) {
        if (-4611686018426L > j4 || j4 >= 4611686018427L) {
            return G(E1.b.D(j4, -4611686018427387903L, 4611686018427387903L));
        }
        long j5 = (j4 * ((long) PlaybackException.CUSTOM_ERROR_CODE_BASE)) << 1;
        int i4 = O2.a.f2738g;
        int i5 = O2.b.f2740a;
        return j5;
    }

    public static final boolean I(int i4, int i5) {
        return i4 == i5;
    }

    public static final boolean J(int i4, int i5) {
        return i4 == i5;
    }

    public static final L2.b L(SerialDescriptor serialDescriptor) {
        l.e("<this>", serialDescriptor);
        if (serialDescriptor instanceof b3.b) {
            ((b3.b) serialDescriptor).getClass();
            return null;
        }
        if (serialDescriptor instanceof V) {
            return L(((V) serialDescriptor).f7601a);
        }
        return null;
    }

    public static final C0621f M() {
        C0621f c0621f = f5654a;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.Check", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = G.f8411a;
        S s3 = new S(C0518u.f7293b);
        E2.z zVar = new E2.z(3, false);
        zVar.m(9.0f, 16.17f);
        zVar.k(5.53f, 12.7f);
        zVar.h(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        zVar.h(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        zVar.l(4.18f, 4.18f);
        zVar.h(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        zVar.k(20.29f, 7.71f);
        zVar.h(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        zVar.h(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        zVar.k(9.0f, 16.17f);
        zVar.f();
        C0620e.a(c0620e, zVar.f883d, s3);
        C0621f c0621fB = c0620e.b();
        f5654a = c0621fB;
        return c0621fB;
    }

    public static Object N(Future future) {
        Object obj;
        if (!future.isDone()) {
            throw new IllegalStateException(d.a0("Future was expected to be done: %s", future));
        }
        boolean z3 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z3 = true;
            } catch (Throwable th) {
                if (z3) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z3) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static final C0621f O() {
        C0621f c0621f = f5658e;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.OpenInNew", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = G.f8411a;
        S s3 = new S(C0518u.f7293b);
        E2.z zVar = new E2.z(3, false);
        zVar.m(18.0f, 19.0f);
        zVar.i(6.0f);
        zVar.h(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        zVar.q(6.0f);
        zVar.h(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        zVar.j(5.0f);
        zVar.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        zVar.o(-0.45f, -1.0f, -1.0f, -1.0f);
        zVar.i(5.0f);
        zVar.h(-1.11f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        zVar.r(14.0f);
        zVar.h(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        zVar.j(14.0f);
        zVar.h(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        zVar.r(-6.0f);
        zVar.h(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        zVar.o(-1.0f, 0.45f, -1.0f, 1.0f);
        zVar.r(5.0f);
        zVar.h(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        zVar.f();
        zVar.m(14.0f, 4.0f);
        zVar.h(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        zVar.j(2.59f);
        zVar.l(-9.13f, 9.13f);
        zVar.h(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        zVar.h(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        zVar.k(19.0f, 6.41f);
        zVar.q(9.0f);
        zVar.h(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        zVar.o(1.0f, -0.45f, 1.0f, -1.0f);
        zVar.q(4.0f);
        zVar.h(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        zVar.j(-5.0f);
        zVar.h(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        zVar.f();
        C0620e.a(c0620e, zVar.f883d, s3);
        C0621f c0621fB = c0620e.b();
        f5658e = c0621fB;
        return c0621fB;
    }

    public static final C0621f P() {
        C0621f c0621f = f5659f;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.PlaylistAdd", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = G.f8411a;
        S s3 = new S(C0518u.f7293b);
        E2.z zVar = new E2.z(3, false);
        zVar.m(13.0f, 10.0f);
        zVar.k(3.0f, 10.0f);
        zVar.h(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        zVar.o(0.45f, 1.0f, 1.0f, 1.0f);
        zVar.j(10.0f);
        zVar.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        zVar.o(-0.45f, -1.0f, -1.0f, -1.0f);
        zVar.f();
        zVar.m(13.0f, 6.0f);
        zVar.k(3.0f, 6.0f);
        zVar.h(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        zVar.o(0.45f, 1.0f, 1.0f, 1.0f);
        zVar.j(10.0f);
        zVar.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        zVar.o(-0.45f, -1.0f, -1.0f, -1.0f);
        zVar.f();
        zVar.m(18.0f, 14.0f);
        zVar.r(-3.0f);
        zVar.h(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        zVar.o(-1.0f, 0.45f, -1.0f, 1.0f);
        zVar.r(3.0f);
        zVar.j(-3.0f);
        zVar.h(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        zVar.o(0.45f, 1.0f, 1.0f, 1.0f);
        zVar.j(3.0f);
        zVar.r(3.0f);
        zVar.h(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        zVar.o(1.0f, -0.45f, 1.0f, -1.0f);
        zVar.r(-3.0f);
        zVar.j(3.0f);
        zVar.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        zVar.o(-0.45f, -1.0f, -1.0f, -1.0f);
        zVar.j(-3.0f);
        zVar.f();
        zVar.m(3.0f, 16.0f);
        zVar.j(6.0f);
        zVar.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        zVar.o(-0.45f, -1.0f, -1.0f, -1.0f);
        zVar.k(3.0f, 14.0f);
        zVar.h(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        zVar.o(0.45f, 1.0f, 1.0f, 1.0f);
        zVar.f();
        C0620e.a(c0620e, zVar.f883d, s3);
        C0621f c0621fB = c0620e.b();
        f5659f = c0621fB;
        return c0621fB;
    }

    public static final C0621f Q() {
        C0621f c0621f = f5660g;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.Search", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = G.f8411a;
        S s3 = new S(C0518u.f7293b);
        E2.z zVar = new E2.z(3, false);
        zVar.m(15.5f, 14.0f);
        zVar.j(-0.79f);
        zVar.l(-0.28f, -0.27f);
        zVar.h(1.2f, -1.4f, 1.82f, -3.31f, 1.48f, -5.34f);
        zVar.h(-0.47f, -2.78f, -2.79f, -5.0f, -5.59f, -5.34f);
        zVar.h(-4.23f, -0.52f, -7.79f, 3.04f, -7.27f, 7.27f);
        zVar.h(0.34f, 2.8f, 2.56f, 5.12f, 5.34f, 5.59f);
        zVar.h(2.03f, 0.34f, 3.94f, -0.28f, 5.34f, -1.48f);
        zVar.l(0.27f, 0.28f);
        zVar.r(0.79f);
        zVar.l(4.25f, 4.25f);
        zVar.h(0.41f, 0.41f, 1.08f, 0.41f, 1.49f, 0.0f);
        zVar.h(0.41f, -0.41f, 0.41f, -1.08f, 0.0f, -1.49f);
        zVar.k(15.5f, 14.0f);
        zVar.f();
        zVar.m(9.5f, 14.0f);
        zVar.g(7.01f, 14.0f, 5.0f, 11.99f, 5.0f, 9.5f);
        zVar.n(7.01f, 5.0f, 9.5f, 5.0f);
        zVar.n(14.0f, 7.01f, 14.0f, 9.5f);
        zVar.n(11.99f, 14.0f, 9.5f, 14.0f);
        zVar.f();
        C0620e.a(c0620e, zVar.f883d, s3);
        C0621f c0621fB = c0620e.b();
        f5660g = c0621fB;
        return c0621fB;
    }

    public static final C0621f R() {
        C0621f c0621f = f5661h;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.TrendingUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = G.f8411a;
        S s3 = new S(C0518u.f7293b);
        E2.z zVar = new E2.z(3, false);
        zVar.m(16.85f, 6.85f);
        zVar.l(1.44f, 1.44f);
        zVar.l(-4.88f, 4.88f);
        zVar.l(-3.29f, -3.29f);
        zVar.h(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        zVar.l(-6.0f, 6.01f);
        zVar.h(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        zVar.h(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        zVar.k(9.41f, 12.0f);
        zVar.l(3.29f, 3.29f);
        zVar.h(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        zVar.l(5.59f, -5.58f);
        zVar.l(1.44f, 1.44f);
        zVar.h(0.31f, 0.31f, 0.85f, 0.09f, 0.85f, -0.35f);
        zVar.q(6.5f);
        zVar.h(0.01f, -0.28f, -0.21f, -0.5f, -0.49f, -0.5f);
        zVar.j(-4.29f);
        zVar.h(-0.45f, 0.0f, -0.67f, 0.54f, -0.36f, 0.85f);
        zVar.f();
        C0620e.a(c0620e, zVar.f883d, s3);
        C0621f c0621fB = c0620e.b();
        f5661h = c0621fB;
        return c0621fB;
    }

    public static w S(Object obj) {
        return obj == null ? w.f7380e : new w(obj);
    }

    public static boolean T(int i4) {
        int type = Character.getType(i4);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    public static k U(e eVar) {
        k kVar = new k();
        kVar.f2551f = p013d1.S.h(eVar, kVar, kVar);
        return kVar;
    }

    public static final C0621f V(T2 t4) {
        int iOrdinal = t4.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return Q();
            }
            if (iOrdinal == 2) {
                return G2.a.z();
            }
            if (iOrdinal == 3) {
                return E1.b.P();
            }
            throw new B1.c();
        }
        C0621f c0621f = f5656c;
        if (c0621f != null) {
            return c0621f;
        }
        C0620e c0620e = new C0620e("Rounded.Home", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = G.f8411a;
        S s3 = new S(C0518u.f7293b);
        E2.z zVar = new E2.z(3, false);
        zVar.m(10.0f, 19.0f);
        zVar.r(-5.0f);
        zVar.j(4.0f);
        zVar.r(5.0f);
        zVar.h(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        zVar.j(3.0f);
        zVar.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        zVar.r(-7.0f);
        zVar.j(1.7f);
        zVar.h(0.46f, 0.0f, 0.68f, -0.57f, 0.33f, -0.87f);
        zVar.k(12.67f, 3.6f);
        zVar.h(-0.38f, -0.34f, -0.96f, -0.34f, -1.34f, 0.0f);
        zVar.l(-8.36f, 7.53f);
        zVar.h(-0.34f, 0.3f, -0.13f, 0.87f, 0.33f, 0.87f);
        zVar.i(5.0f);
        zVar.r(7.0f);
        zVar.h(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        zVar.j(3.0f);
        zVar.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        zVar.f();
        C0620e.a(c0620e, zVar.f883d, s3);
        C0621f c0621fB = c0620e.b();
        f5656c = c0621fB;
        return c0621fB;
    }

    public static final long W(String str) {
        int length = str.length();
        int i4 = (length <= 0 || !N2.o.w0("+-", str.charAt(0))) ? 0 : 1;
        if (length - i4 > 16) {
            Iterable dVar = new K2.d(i4, N2.o.A0(str), 1);
            if (!(dVar instanceof Collection) || !((Collection) dVar).isEmpty()) {
                Iterator it = dVar.iterator();
                while (true) {
                    if (((K2.c) it).f2467f) {
                        char cCharAt = str.charAt(((K2.c) it).a());
                        if ('0' > cCharAt || cCharAt >= ':') {
                        }
                    }
                }
            }
            return str.charAt(0) == '-' ? Long.MIN_VALUE : Long.MAX_VALUE;
        }
        if (v.s0(str, false, "+")) {
            str = N2.o.x0(1, str);
        }
        return Long.parseLong(str);
    }

    public static final long X(long j4) {
        int iRound = Math.round(p005b0.c.d(j4));
        return (((long) Math.round(p005b0.c.e(j4))) & 4294967295L) | (((long) iRound) << 32);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    public static final Object Y(int i4, Object obj, C0084a c0084a, y yVar, int i5) {
        boolean z3;
        if (!(obj instanceof Typeface)) {
            return obj;
        }
        int i6 = 1;
        if ((t.a(i4, 1) || t.a(i4, 2)) && !l.a(c0084a.f1720b, yVar)) {
            y yVar2 = y.f1771g;
            if (yVar.compareTo(yVar2) < 0 || l.f(c0084a.f1720b.f1776d, yVar2.f1776d) >= 0) {
                z3 = false;
            } else {
                z3 = true;
            }
        } else {
            z3 = false;
        }
        boolean z4 = (t.a(i4, 1) || t.a(i4, 3)) && !s.a(i5, c0084a.f1721c);
        if (!z4 && !z3) {
            return obj;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            return I.f1710a.a((Typeface) obj, z3 ? yVar.f1776d : c0084a.f1720b.f1776d, z4 ? s.a(i5, 1) : s.a(c0084a.f1721c, 1));
        }
        boolean z5 = z4 && s.a(i5, 1);
        if (z5 && z3) {
            i6 = 3;
        } else if (!z3) {
            i6 = z5 ? 2 : 0;
        }
        return Typeface.create((Typeface) obj, i6);
    }

    public static final long Z(long j4, O2.c cVar) {
        l.e("unit", cVar);
        O2.c cVar2 = O2.c.NANOSECONDS;
        l.e("sourceUnit", cVar2);
        TimeUnit timeUnit = cVar.f2748d;
        TimeUnit timeUnit2 = cVar2.f2748d;
        long jConvert = timeUnit.convert(4611686018426999999L, timeUnit2);
        if ((-jConvert) > j4 || j4 > jConvert) {
            O2.c cVar3 = O2.c.MILLISECONDS;
            l.e("targetUnit", cVar3);
            return G(E1.b.D(cVar3.f2748d.convert(j4, timeUnit), -4611686018427387903L, 4611686018427387903L));
        }
        long jConvert2 = timeUnit2.convert(j4, timeUnit) << 1;
        int i4 = O2.a.f2738g;
        int i5 = O2.b.f2740a;
        return jConvert2;
    }

    public static final void a(S2 s3, C0127p c0127p, int i4) {
        l.e("vm", s3);
        c0127p.X(641019458);
        if ((((i4 & 6) == 0 ? (c0127p.i(s3) ? 4 : 2) | i4 : i4) & 3) == 2 && c0127p.C()) {
            c0127p.Q();
        } else {
            InterfaceC0425t interfaceC0425t = (InterfaceC0425t) c0127p.l(p063q1.e.f10118a);
            EnumC0421o enumC0421o = EnumC0421o.f6250g;
            j jVar = j.f11434d;
            A a3 = s3.f4228n;
            Object value = a3.getValue();
            N nA = interfaceC0425t.a();
            Object[] objArr = {a3, nA, enumC0421o, jVar};
            boolean zI = c0127p.i(nA) | c0127p.g(enumC0421o) | c0127p.i(jVar) | c0127p.i(a3);
            Object objL = c0127p.L();
            Object obj = C0119l.f2024a;
            if (zI || objL == obj) {
                Object cVar = new p063q1.c(nA, enumC0421o, jVar, a3, null);
                c0127p.f0(cVar);
                objL = cVar;
            }
            e eVar = (e) objL;
            Object objL2 = c0127p.L();
            if (objL2 == obj) {
                objL2 = C0103d.N(value, W.f1975i);
                c0127p.f0(objL2);
            }
            InterfaceC0102c0 interfaceC0102c0 = (InterfaceC0102c0) objL2;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, 4);
            boolean zI2 = c0127p.i(eVar);
            Object objL3 = c0127p.L();
            if (zI2 || objL3 == obj) {
                objL3 = new Q0(eVar, interfaceC0102c0, null);
                c0127p.f0(objL3);
            }
            e eVar2 = (e) objL3;
            i iVarH = c0127p.f2061b.h();
            boolean zG = false;
            for (Object obj2 : Arrays.copyOf(objArrCopyOf, objArrCopyOf.length)) {
                zG |= c0127p.g(obj2);
            }
            Object objL4 = c0127p.L();
            if (zG || objL4 == obj) {
                c0127p.f0(new T(iVarH, eVar2));
            }
            C0103d.b(new C0130q0[]{m.f3587a.a(((j4) interfaceC0102c0.getValue()).f4695V), C0.f3756a.a(Boolean.valueOf(((j4) interfaceC0102c0.getValue()).f4697b.getReducedMotion() || ((j4) interfaceC0102c0.getValue()).f4695V.f3589b == U1.o.BATTERY))}, f.b(850284930, new H(interfaceC0102c0, s3), c0127p), c0127p, 56);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0316w(s3, i4, 0);
        }
    }

    public static String a0(int i4) {
        if (J(i4, 1)) {
            return "Hyphens.None";
        }
        if (J(i4, 2)) {
            return "Hyphens.Auto";
        }
        return J(i4, Integer.MIN_VALUE) ? "Hyphens.Unspecified" : "Invalid";
    }

    public static final void b(j4 j4Var, S2 s3, q qVar, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(-1533601272);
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
            float f4 = 5;
            C0.l(androidx.compose.foundation.layout.a.h(qVar, 1.0f), androidx.room.v.MAX_BIND_PARAMETER_CNT, new Z(f4, f4, f4, f4), 16, 0.0f, f.b(1443927193, new C0282p((Object) (j4Var.f4709n == null ? j4Var.f4707l : null), (W1.a) c0127p.l(W1.c.f5208c), (Object) s3, (W1.b) c0127p.l(W1.c.f5209d), 1), c0127p), c0127p, 200112, 16);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0326y(j4Var, s3, qVar, i4, 0);
        }
    }

    public static Bundle b0(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        bundle.setClassLoader(b.class.getClassLoader());
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }

    public static final void c(boolean z3, D2.a aVar, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(-661446584);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.h(z3) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.i(aVar) ? 32 : 16;
        }
        if ((i5 & 19) == 18 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.a aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
            n nVar = n.f3688a;
            float f4 = 4;
            q qVarO = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(G2.a.n(nVar, p086x.e.a(16)), false, null, null, aVar, 7), f4, f4);
            e0 e0VarB = d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p, 48);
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
            C0809h c0809h = C0811j.f11351f;
            C0103d.V(c0809h, c0127p, e0VarB);
            C0809h c0809h2 = C0811j.f11350e;
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N);
            C0809h c0809h3 = C0811j.f11352g;
            if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i6))) {
                p046m0.a.h(i6, c0127p, i6, c0809h3);
            }
            C0809h c0809h4 = C0811j.f11349d;
            C0103d.V(c0809h4, c0127p, qVarD);
            p018f.b.a(p018f.b.l(c0127p), "AR MUSIC", G2.a.n(androidx.compose.foundation.layout.a.t(nVar, z3 ? 32 : 42), p086x.e.a(z3 ? 10 : 13)), null, C0760i.f10656a, 0.0f, null, c0127p, 24624);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, z3 ? 8 : 11));
            C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
            int i7 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
            q qVarD2 = V.a.d(c0127p, nVar);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h, c0127p, c0798wA);
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N2);
            if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i7))) {
                p046m0.a.h(i7, c0127p, i7, c0809h3);
            }
            C0103d.V(c0809h4, c0127p, qVarD2);
            M.b("AR MUSIC", null, aVar2.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, J.b(bVar.f5202i, 0L, p3.l.M(z3 ? 15 : 17), y.f1775k, null, null, z3 ? p3.l.L(1.6d) : p3.l.M(2), 0L, null, null, 16777081), c0127p, 6, 3072, 57338);
            M.b("LIQUID SOUND SYSTEM", null, aVar2.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, J.b(bVar.f5198e, 0L, z3 ? p3.l.L(6.8d) : p3.l.M(8), null, null, null, p3.l.L(z3 ? 1.2d : 1.6d), 0L, null, null, 16777085), c0127p, 6, 3072, 57338);
            c0127p.q(true);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0306u(z3, aVar, i4, 0);
        }
    }

    public static final p005b0.d c0(r rVar) {
        p005b0.d dVarE = p069s0.W.e(rVar);
        long jE = rVar.e(p000a.a.P(dVarE.f7062a, dVarE.f7063b));
        long jE2 = rVar.e(p000a.a.P(dVarE.f7064c, dVarE.f7065d));
        return new p005b0.d(p005b0.c.d(jE), p005b0.c.e(jE), p005b0.c.d(jE2), p005b0.c.e(jE2));
    }

    public static final long d(int i4, int i5) {
        return (((long) i5) & 4294967295L) | (((long) i4) << 32);
    }

    /* JADX WARN: Type inference failed for: r3v5, types: [D2.a, E2.m] */
    public static final void d0(B0.n nVar, int i4, A0.l lVar) {
        L.d dVar = new L.d(new B0.n[16]);
        List listG = nVar.g(false, false, false);
        while (true) {
            dVar.e(dVar.f2478f, listG);
            while (dVar.m()) {
                B0.n nVar2 = (B0.n) dVar.o(dVar.f2478f - 1);
                if (K.q(nVar2)) {
                    B0.t tVar = B0.q.f325i;
                    B0.i iVar = nVar2.f295d;
                    LinkedHashMap linkedHashMap = iVar.f284d;
                    if (linkedHashMap.containsKey(tVar)) {
                        continue;
                    } else {
                        p077u0.Z zC = nVar2.c();
                        if (zC == null) {
                            p013d1.r.s("Expected semantics node to have a coordinator.");
                            throw null;
                        }
                        P0.i iVarD0 = d.d0(p069s0.W.e(zC));
                        if (iVarD0.f2766a < iVarD0.f2768c && iVarD0.f2767b < iVarD0.f2769d) {
                            Object obj = iVar.f284d.get(h.f262e);
                            if (obj == null) {
                                obj = null;
                            }
                            e eVar = (e) obj;
                            Object obj2 = linkedHashMap.get(B0.q.f332p);
                            g gVar = (g) (obj2 != null ? obj2 : null);
                            if (eVar == null || gVar == null || ((Number) gVar.f255b.a()).floatValue() <= 0.0f) {
                                listG = nVar2.g(false, false, false);
                            } else {
                                int i5 = i4 + 1;
                                lVar.invoke(new A0.n(nVar2, i5, iVarD0, zC));
                                d0(nVar2, i5, lVar);
                            }
                        }
                    }
                }
            }
            return;
        }
    }

    public static final void e(j4 j4Var, S2 s3, Z z3, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(838282208);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(j4Var) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.i(s3) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.g(z3) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && c0127p.C()) {
            c0127p.Q();
        } else if (j4Var.f4709n != null) {
            c0127p.V(-465244653);
            p3.l.i(j4Var, s3, z3, c0127p, i5 & AnalyticsListener.EVENT_DRM_SESSION_ACQUIRED);
            c0127p.q(false);
        } else {
            T2 t4 = T2.HOME;
            T2 t5 = j4Var.f4707l;
            if (t5 == t4) {
                c0127p.V(-465242223);
                E1.b.i(j4Var, s3, z3, c0127p, i5 & AnalyticsListener.EVENT_DRM_SESSION_ACQUIRED);
                c0127p.q(false);
            } else if (t5 == T2.SEARCH) {
                c0127p.V(-465239789);
                V3.b(j4Var, s3, z3, c0127p, i5 & AnalyticsListener.EVENT_DRM_SESSION_ACQUIRED);
                c0127p.q(false);
            } else if (t5 == T2.LIBRARY) {
                c0127p.V(-465237260);
                B1.e(j4Var, s3, z3, c0127p, i5 & AnalyticsListener.EVENT_DRM_SESSION_ACQUIRED);
                c0127p.q(false);
            } else {
                c0127p.V(-465235436);
                E1.b.j(j4Var, s3, z3, c0127p, i5 & AnalyticsListener.EVENT_DRM_SESSION_ACQUIRED);
                c0127p.q(false);
            }
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0296s(j4Var, s3, z3, i4, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:104:0x0201  */
    /* JADX WARN: Code duplicated, block: B:107:0x0248  */
    /* JADX WARN: Code duplicated, block: B:111:0x0276  */
    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x004d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0052  */
    /* JADX WARN: Code duplicated, block: B:34:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0061  */
    /* JADX WARN: Code duplicated, block: B:41:0x0068  */
    /* JADX WARN: Code duplicated, block: B:43:0x006d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0071  */
    /* JADX WARN: Code duplicated, block: B:47:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x007c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0086  */
    /* JADX WARN: Code duplicated, block: B:54:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x008f  */
    /* JADX WARN: Code duplicated, block: B:59:0x009e  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:71:0x00be  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:75:0x0120  */
    /* JADX WARN: Code duplicated, block: B:76:0x0124  */
    /* JADX WARN: Code duplicated, block: B:79:0x0139  */
    /* JADX WARN: Code duplicated, block: B:81:0x0147  */
    /* JADX WARN: Code duplicated, block: B:84:0x0160  */
    /* JADX WARN: Code duplicated, block: B:85:0x0163  */
    /* JADX WARN: Code duplicated, block: B:88:0x0188  */
    /* JADX WARN: Code duplicated, block: B:89:0x018c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0199  */
    /* JADX WARN: Code duplicated, block: B:94:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:97:0x01af  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b5  */
    public static final void f(C0621f c0621f, String str, C0621f c0621f2, boolean z3, C0518u c0518u, D2.a aVar, C0127p c0127p, int i4, int i5) {
        int i6;
        C0621f c0621f3;
        int i7;
        boolean z4;
        int i8;
        int i9;
        C0518u c0518u2;
        int i10;
        int i11;
        C0621f c0621f4;
        boolean z5;
        C0518u c0518u3;
        W1.a aVar2;
        n nVar;
        int i12;
        C0810i c0810i;
        C0809h c0809h;
        float f4;
        int i13;
        long j4;
        float f5;
        long j5;
        boolean z6;
        C0518u c0518u4;
        C0133s0 c0133s0U;
        int i14;
        c0127p.X(-136366138);
        if ((i4 & 6) == 0) {
            i6 = (c0127p.g(c0621f) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= c0127p.g(str) ? 32 : 16;
        }
        int i15 = i5 & 4;
        if (i15 == 0) {
            if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                c0621f3 = c0621f2;
                i6 |= c0127p.g(c0621f3) ? 256 : 128;
            }
            i7 = i5 & 8;
            if (i7 != 0) {
                if ((i4 & 3072) == 0) {
                    z4 = z3;
                    if (c0127p.h(z4)) {
                        i8 = 2048;
                    } else {
                        i8 = 1024;
                    }
                    i6 |= i8;
                }
                i9 = i5 & 16;
                if (i9 != 0) {
                    if ((i4 & 24576) == 0) {
                        c0518u2 = c0518u;
                        if (c0127p.g(c0518u2)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i6 |= i10;
                    }
                    if ((196608 & i4) == 0) {
                        if (c0127p.i(aVar)) {
                            i14 = 131072;
                        } else {
                            i14 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i6 |= i14;
                    }
                    i11 = i6;
                    if ((i11 & 74899) == 74898 || !c0127p.C()) {
                        if (i15 != 0) {
                            c0621f4 = null;
                        } else {
                            c0621f4 = c0621f3;
                        }
                        if (i7 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i9 != 0) {
                            c0518u3 = null;
                        } else {
                            c0518u3 = c0518u2;
                        }
                        aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                        W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
                        nVar = n.f3688a;
                        float f6 = 12;
                        q qVarO = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(G2.a.n(androidx.compose.foundation.layout.a.h(nVar, 1.0f), p086x.e.a(14)), z5, null, null, aVar, 6), f6, 11);
                        e0 e0VarB = d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p, 48);
                        i12 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
                        q qVarD = V.a.d(c0127p, qVarO);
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
                        if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i12))) {
                            p046m0.a.h(i12, c0127p, i12, c0809h);
                        }
                        C0809h c0809h4 = C0811j.f11349d;
                        C0103d.V(c0809h4, c0127p, qVarD);
                        q qVarN = G2.a.n(androidx.compose.foundation.layout.a.t(nVar, 30), p086x.e.f12236a);
                        long j6 = aVar2.f5181j;
                        if (z5) {
                            f4 = 1.0f;
                        } else {
                            f4 = 0.4f;
                        }
                        q qVarB = androidx.compose.foundation.a.b(qVarN, C0518u.c(f4, j6), AbstractC0514p.f7286a);
                        p069s0.H hE = AbstractC0790n.e(V.b.f3665h, false);
                        i13 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                        q qVarD2 = V.a.d(c0127p, qVarB);
                        c0127p.Z();
                        if (c0127p.f2058O) {
                            c0127p.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(c0809h2, c0127p, hE);
                        C0103d.V(c0809h3, c0127p, interfaceC0124n0N2);
                        if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i13))) {
                            p046m0.a.h(i13, c0127p, i13, c0809h);
                        }
                        C0103d.V(c0809h4, c0127p, qVarD2);
                        if (c0518u3 != null) {
                            j4 = c0518u3.f7301a;
                        } else {
                            j4 = aVar2.f5179h;
                        }
                        f5 = 16;
                        AbstractC0078n.a(c0621f, null, androidx.compose.foundation.layout.a.t(nVar, f5), j4, c0127p, (i11 & 14) | 432);
                        c0127p.q(true);
                        AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, f6));
                        J jB = J.b(bVar.f5203j, 0L, 0L, y.f1773i, null, null, 0L, 0L, null, null, 16777211);
                        if (z5) {
                            j5 = aVar2.f5173b;
                        } else {
                            j5 = aVar2.f5175d;
                        }
                        C0518u c0518u5 = c0518u3;
                        M.b(str, g0.f10851b.g(1.0f, true), j5, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB, c0127p, (i11 >> 3) & 14, 3120, 55288);
                        c0127p.V(-1038233768);
                        if (c0621f4 != null) {
                            AbstractC0078n.a(c0621f4, null, androidx.compose.foundation.layout.a.t(nVar, f5), aVar2.f5175d, c0127p, ((i11 >> 6) & 14) | 432);
                        }
                        c0127p.q(false);
                        c0127p.q(true);
                        c0621f3 = c0621f4;
                        z6 = z5;
                        c0518u4 = c0518u5;
                    } else {
                        c0127p.Q();
                        z6 = z4;
                        c0518u4 = c0518u2;
                    }
                    c0133s0U = c0127p.u();
                    if (c0133s0U != null) {
                        c0133s0U.f2101d = new C0218c0(c0621f, str, c0621f3, z6, c0518u4, aVar, i4, i5);
                    }
                }
                i6 |= 24576;
                c0518u2 = c0518u;
                if ((196608 & i4) == 0) {
                    if (c0127p.i(aVar)) {
                        i14 = 131072;
                    } else {
                        i14 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i6 |= i14;
                }
                i11 = i6;
                if ((i11 & 74899) == 74898) {
                    if (i15 != 0) {
                        c0621f4 = null;
                    } else {
                        c0621f4 = c0621f3;
                    }
                    if (i7 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i9 != 0) {
                        c0518u3 = null;
                    } else {
                        c0518u3 = c0518u2;
                    }
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    W1.b bVar2 = (W1.b) c0127p.l(W1.c.f5209d);
                    nVar = n.f3688a;
                    float f7 = 12;
                    q qVarO2 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(G2.a.n(androidx.compose.foundation.layout.a.h(nVar, 1.0f), p086x.e.a(14)), z5, null, null, aVar, 6), f7, 11);
                    e0 e0VarB2 = d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p, 48);
                    i12 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
                    q qVarD3 = V.a.d(c0127p, qVarO2);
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
                    C0103d.V(c0809h6, c0127p, interfaceC0124n0N3);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i12, c0127p, i12, c0809h);
                    } else {
                        p046m0.a.h(i12, c0127p, i12, c0809h);
                    }
                    C0809h c0809h7 = C0811j.f11349d;
                    C0103d.V(c0809h7, c0127p, qVarD3);
                    q qVarN2 = G2.a.n(androidx.compose.foundation.layout.a.t(nVar, 30), p086x.e.f12236a);
                    long j7 = aVar2.f5181j;
                    if (z5) {
                        f4 = 1.0f;
                    } else {
                        f4 = 0.4f;
                    }
                    q qVarB2 = androidx.compose.foundation.a.b(qVarN2, C0518u.c(f4, j7), AbstractC0514p.f7286a);
                    p069s0.H hE2 = AbstractC0790n.e(V.b.f3665h, false);
                    i13 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N4 = c0127p.n();
                    q qVarD4 = V.a.d(c0127p, qVarB2);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h5, c0127p, hE2);
                    C0103d.V(c0809h6, c0127p, interfaceC0124n0N4);
                    if (c0127p.f2058O) {
                        p046m0.a.h(i13, c0127p, i13, c0809h);
                    } else {
                        p046m0.a.h(i13, c0127p, i13, c0809h);
                    }
                    C0103d.V(c0809h7, c0127p, qVarD4);
                    if (c0518u3 != null) {
                        j4 = c0518u3.f7301a;
                    } else {
                        j4 = aVar2.f5179h;
                    }
                    f5 = 16;
                    AbstractC0078n.a(c0621f, null, androidx.compose.foundation.layout.a.t(nVar, f5), j4, c0127p, (i11 & 14) | 432);
                    c0127p.q(true);
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, f7));
                    J jB2 = J.b(bVar2.f5203j, 0L, 0L, y.f1773i, null, null, 0L, 0L, null, null, 16777211);
                    if (z5) {
                        j5 = aVar2.f5173b;
                    } else {
                        j5 = aVar2.f5175d;
                    }
                    C0518u c0518u6 = c0518u3;
                    M.b(str, g0.f10851b.g(1.0f, true), j5, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB2, c0127p, (i11 >> 3) & 14, 3120, 55288);
                    c0127p.V(-1038233768);
                    if (c0621f4 != null) {
                        AbstractC0078n.a(c0621f4, null, androidx.compose.foundation.layout.a.t(nVar, f5), aVar2.f5175d, c0127p, ((i11 >> 6) & 14) | 432);
                    }
                    c0127p.q(false);
                    c0127p.q(true);
                    c0621f3 = c0621f4;
                    z6 = z5;
                    c0518u4 = c0518u6;
                } else {
                    if (i15 != 0) {
                        c0621f4 = null;
                    } else {
                        c0621f4 = c0621f3;
                    }
                    if (i7 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i9 != 0) {
                        c0518u3 = null;
                    } else {
                        c0518u3 = c0518u2;
                    }
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    W1.b bVar3 = (W1.b) c0127p.l(W1.c.f5209d);
                    nVar = n.f3688a;
                    float f8 = 12;
                    q qVarO3 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(G2.a.n(androidx.compose.foundation.layout.a.h(nVar, 1.0f), p086x.e.a(14)), z5, null, null, aVar, 6), f8, 11);
                    e0 e0VarB3 = d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p, 48);
                    i12 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N5 = c0127p.n();
                    q qVarD5 = V.a.d(c0127p, qVarO3);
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
                    C0103d.V(c0809h9, c0127p, interfaceC0124n0N5);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i12, c0127p, i12, c0809h);
                    } else {
                        p046m0.a.h(i12, c0127p, i12, c0809h);
                    }
                    C0809h c0809h10 = C0811j.f11349d;
                    C0103d.V(c0809h10, c0127p, qVarD5);
                    q qVarN3 = G2.a.n(androidx.compose.foundation.layout.a.t(nVar, 30), p086x.e.f12236a);
                    long j8 = aVar2.f5181j;
                    if (z5) {
                        f4 = 1.0f;
                    } else {
                        f4 = 0.4f;
                    }
                    q qVarB3 = androidx.compose.foundation.a.b(qVarN3, C0518u.c(f4, j8), AbstractC0514p.f7286a);
                    p069s0.H hE3 = AbstractC0790n.e(V.b.f3665h, false);
                    i13 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N6 = c0127p.n();
                    q qVarD6 = V.a.d(c0127p, qVarB3);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h8, c0127p, hE3);
                    C0103d.V(c0809h9, c0127p, interfaceC0124n0N6);
                    if (c0127p.f2058O) {
                        p046m0.a.h(i13, c0127p, i13, c0809h);
                    } else {
                        p046m0.a.h(i13, c0127p, i13, c0809h);
                    }
                    C0103d.V(c0809h10, c0127p, qVarD6);
                    if (c0518u3 != null) {
                        j4 = c0518u3.f7301a;
                    } else {
                        j4 = aVar2.f5179h;
                    }
                    f5 = 16;
                    AbstractC0078n.a(c0621f, null, androidx.compose.foundation.layout.a.t(nVar, f5), j4, c0127p, (i11 & 14) | 432);
                    c0127p.q(true);
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, f8));
                    J jB3 = J.b(bVar3.f5203j, 0L, 0L, y.f1773i, null, null, 0L, 0L, null, null, 16777211);
                    if (z5) {
                        j5 = aVar2.f5173b;
                    } else {
                        j5 = aVar2.f5175d;
                    }
                    C0518u c0518u7 = c0518u3;
                    M.b(str, g0.f10851b.g(1.0f, true), j5, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB3, c0127p, (i11 >> 3) & 14, 3120, 55288);
                    c0127p.V(-1038233768);
                    if (c0621f4 != null) {
                        AbstractC0078n.a(c0621f4, null, androidx.compose.foundation.layout.a.t(nVar, f5), aVar2.f5175d, c0127p, ((i11 >> 6) & 14) | 432);
                    }
                    c0127p.q(false);
                    c0127p.q(true);
                    c0621f3 = c0621f4;
                    z6 = z5;
                    c0518u4 = c0518u7;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new C0218c0(c0621f, str, c0621f3, z6, c0518u4, aVar, i4, i5);
                }
            }
            i6 |= 3072;
            z4 = z3;
            i9 = i5 & 16;
            if (i9 != 0) {
                if ((i4 & 24576) == 0) {
                    c0518u2 = c0518u;
                    if (c0127p.g(c0518u2)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i6 |= i10;
                }
                if ((196608 & i4) == 0) {
                    if (c0127p.i(aVar)) {
                        i14 = 131072;
                    } else {
                        i14 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i6 |= i14;
                }
                i11 = i6;
                if ((i11 & 74899) == 74898) {
                    if (i15 != 0) {
                        c0621f4 = null;
                    } else {
                        c0621f4 = c0621f3;
                    }
                    if (i7 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i9 != 0) {
                        c0518u3 = null;
                    } else {
                        c0518u3 = c0518u2;
                    }
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    W1.b bVar4 = (W1.b) c0127p.l(W1.c.f5209d);
                    nVar = n.f3688a;
                    float f9 = 12;
                    q qVarO4 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(G2.a.n(androidx.compose.foundation.layout.a.h(nVar, 1.0f), p086x.e.a(14)), z5, null, null, aVar, 6), f9, 11);
                    e0 e0VarB4 = d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p, 48);
                    i12 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N7 = c0127p.n();
                    q qVarD7 = V.a.d(c0127p, qVarO4);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0809h c0809h11 = C0811j.f11351f;
                    C0103d.V(c0809h11, c0127p, e0VarB4);
                    C0809h c0809h12 = C0811j.f11350e;
                    C0103d.V(c0809h12, c0127p, interfaceC0124n0N7);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i12, c0127p, i12, c0809h);
                    } else {
                        p046m0.a.h(i12, c0127p, i12, c0809h);
                    }
                    C0809h c0809h13 = C0811j.f11349d;
                    C0103d.V(c0809h13, c0127p, qVarD7);
                    q qVarN4 = G2.a.n(androidx.compose.foundation.layout.a.t(nVar, 30), p086x.e.f12236a);
                    long j9 = aVar2.f5181j;
                    if (z5) {
                        f4 = 1.0f;
                    } else {
                        f4 = 0.4f;
                    }
                    q qVarB4 = androidx.compose.foundation.a.b(qVarN4, C0518u.c(f4, j9), AbstractC0514p.f7286a);
                    p069s0.H hE4 = AbstractC0790n.e(V.b.f3665h, false);
                    i13 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N8 = c0127p.n();
                    q qVarD8 = V.a.d(c0127p, qVarB4);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h11, c0127p, hE4);
                    C0103d.V(c0809h12, c0127p, interfaceC0124n0N8);
                    if (c0127p.f2058O) {
                        p046m0.a.h(i13, c0127p, i13, c0809h);
                    } else {
                        p046m0.a.h(i13, c0127p, i13, c0809h);
                    }
                    C0103d.V(c0809h13, c0127p, qVarD8);
                    if (c0518u3 != null) {
                        j4 = c0518u3.f7301a;
                    } else {
                        j4 = aVar2.f5179h;
                    }
                    f5 = 16;
                    AbstractC0078n.a(c0621f, null, androidx.compose.foundation.layout.a.t(nVar, f5), j4, c0127p, (i11 & 14) | 432);
                    c0127p.q(true);
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, f9));
                    J jB4 = J.b(bVar4.f5203j, 0L, 0L, y.f1773i, null, null, 0L, 0L, null, null, 16777211);
                    if (z5) {
                        j5 = aVar2.f5173b;
                    } else {
                        j5 = aVar2.f5175d;
                    }
                    C0518u c0518u8 = c0518u3;
                    M.b(str, g0.f10851b.g(1.0f, true), j5, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB4, c0127p, (i11 >> 3) & 14, 3120, 55288);
                    c0127p.V(-1038233768);
                    if (c0621f4 != null) {
                        AbstractC0078n.a(c0621f4, null, androidx.compose.foundation.layout.a.t(nVar, f5), aVar2.f5175d, c0127p, ((i11 >> 6) & 14) | 432);
                    }
                    c0127p.q(false);
                    c0127p.q(true);
                    c0621f3 = c0621f4;
                    z6 = z5;
                    c0518u4 = c0518u8;
                } else {
                    if (i15 != 0) {
                        c0621f4 = null;
                    } else {
                        c0621f4 = c0621f3;
                    }
                    if (i7 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i9 != 0) {
                        c0518u3 = null;
                    } else {
                        c0518u3 = c0518u2;
                    }
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    W1.b bVar5 = (W1.b) c0127p.l(W1.c.f5209d);
                    nVar = n.f3688a;
                    float f10 = 12;
                    q qVarO5 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(G2.a.n(androidx.compose.foundation.layout.a.h(nVar, 1.0f), p086x.e.a(14)), z5, null, null, aVar, 6), f10, 11);
                    e0 e0VarB5 = d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p, 48);
                    i12 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N9 = c0127p.n();
                    q qVarD9 = V.a.d(c0127p, qVarO5);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0809h c0809h14 = C0811j.f11351f;
                    C0103d.V(c0809h14, c0127p, e0VarB5);
                    C0809h c0809h15 = C0811j.f11350e;
                    C0103d.V(c0809h15, c0127p, interfaceC0124n0N9);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i12, c0127p, i12, c0809h);
                    } else {
                        p046m0.a.h(i12, c0127p, i12, c0809h);
                    }
                    C0809h c0809h16 = C0811j.f11349d;
                    C0103d.V(c0809h16, c0127p, qVarD9);
                    q qVarN5 = G2.a.n(androidx.compose.foundation.layout.a.t(nVar, 30), p086x.e.f12236a);
                    long j10 = aVar2.f5181j;
                    if (z5) {
                        f4 = 1.0f;
                    } else {
                        f4 = 0.4f;
                    }
                    q qVarB5 = androidx.compose.foundation.a.b(qVarN5, C0518u.c(f4, j10), AbstractC0514p.f7286a);
                    p069s0.H hE5 = AbstractC0790n.e(V.b.f3665h, false);
                    i13 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N10 = c0127p.n();
                    q qVarD10 = V.a.d(c0127p, qVarB5);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h14, c0127p, hE5);
                    C0103d.V(c0809h15, c0127p, interfaceC0124n0N10);
                    if (c0127p.f2058O) {
                        p046m0.a.h(i13, c0127p, i13, c0809h);
                    } else {
                        p046m0.a.h(i13, c0127p, i13, c0809h);
                    }
                    C0103d.V(c0809h16, c0127p, qVarD10);
                    if (c0518u3 != null) {
                        j4 = c0518u3.f7301a;
                    } else {
                        j4 = aVar2.f5179h;
                    }
                    f5 = 16;
                    AbstractC0078n.a(c0621f, null, androidx.compose.foundation.layout.a.t(nVar, f5), j4, c0127p, (i11 & 14) | 432);
                    c0127p.q(true);
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, f10));
                    J jB5 = J.b(bVar5.f5203j, 0L, 0L, y.f1773i, null, null, 0L, 0L, null, null, 16777211);
                    if (z5) {
                        j5 = aVar2.f5173b;
                    } else {
                        j5 = aVar2.f5175d;
                    }
                    C0518u c0518u9 = c0518u3;
                    M.b(str, g0.f10851b.g(1.0f, true), j5, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB5, c0127p, (i11 >> 3) & 14, 3120, 55288);
                    c0127p.V(-1038233768);
                    if (c0621f4 != null) {
                        AbstractC0078n.a(c0621f4, null, androidx.compose.foundation.layout.a.t(nVar, f5), aVar2.f5175d, c0127p, ((i11 >> 6) & 14) | 432);
                    }
                    c0127p.q(false);
                    c0127p.q(true);
                    c0621f3 = c0621f4;
                    z6 = z5;
                    c0518u4 = c0518u9;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new C0218c0(c0621f, str, c0621f3, z6, c0518u4, aVar, i4, i5);
                }
            }
            i6 |= 24576;
            c0518u2 = c0518u;
            if ((196608 & i4) == 0) {
                if (c0127p.i(aVar)) {
                    i14 = 131072;
                } else {
                    i14 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i6 |= i14;
            }
            i11 = i6;
            if ((i11 & 74899) == 74898) {
                if (i15 != 0) {
                    c0621f4 = null;
                } else {
                    c0621f4 = c0621f3;
                }
                if (i7 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                if (i9 != 0) {
                    c0518u3 = null;
                } else {
                    c0518u3 = c0518u2;
                }
                aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                W1.b bVar6 = (W1.b) c0127p.l(W1.c.f5209d);
                nVar = n.f3688a;
                float f11 = 12;
                q qVarO6 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(G2.a.n(androidx.compose.foundation.layout.a.h(nVar, 1.0f), p086x.e.a(14)), z5, null, null, aVar, 6), f11, 11);
                e0 e0VarB6 = d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p, 48);
                i12 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N11 = c0127p.n();
                q qVarD11 = V.a.d(c0127p, qVarO6);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0809h c0809h17 = C0811j.f11351f;
                C0103d.V(c0809h17, c0127p, e0VarB6);
                C0809h c0809h18 = C0811j.f11350e;
                C0103d.V(c0809h18, c0127p, interfaceC0124n0N11);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i12, c0127p, i12, c0809h);
                } else {
                    p046m0.a.h(i12, c0127p, i12, c0809h);
                }
                C0809h c0809h19 = C0811j.f11349d;
                C0103d.V(c0809h19, c0127p, qVarD11);
                q qVarN6 = G2.a.n(androidx.compose.foundation.layout.a.t(nVar, 30), p086x.e.f12236a);
                long j11 = aVar2.f5181j;
                if (z5) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.4f;
                }
                q qVarB6 = androidx.compose.foundation.a.b(qVarN6, C0518u.c(f4, j11), AbstractC0514p.f7286a);
                p069s0.H hE6 = AbstractC0790n.e(V.b.f3665h, false);
                i13 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N12 = c0127p.n();
                q qVarD12 = V.a.d(c0127p, qVarB6);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h17, c0127p, hE6);
                C0103d.V(c0809h18, c0127p, interfaceC0124n0N12);
                if (c0127p.f2058O) {
                    p046m0.a.h(i13, c0127p, i13, c0809h);
                } else {
                    p046m0.a.h(i13, c0127p, i13, c0809h);
                }
                C0103d.V(c0809h19, c0127p, qVarD12);
                if (c0518u3 != null) {
                    j4 = c0518u3.f7301a;
                } else {
                    j4 = aVar2.f5179h;
                }
                f5 = 16;
                AbstractC0078n.a(c0621f, null, androidx.compose.foundation.layout.a.t(nVar, f5), j4, c0127p, (i11 & 14) | 432);
                c0127p.q(true);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, f11));
                J jB6 = J.b(bVar6.f5203j, 0L, 0L, y.f1773i, null, null, 0L, 0L, null, null, 16777211);
                if (z5) {
                    j5 = aVar2.f5173b;
                } else {
                    j5 = aVar2.f5175d;
                }
                C0518u c0518u10 = c0518u3;
                M.b(str, g0.f10851b.g(1.0f, true), j5, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB6, c0127p, (i11 >> 3) & 14, 3120, 55288);
                c0127p.V(-1038233768);
                if (c0621f4 != null) {
                    AbstractC0078n.a(c0621f4, null, androidx.compose.foundation.layout.a.t(nVar, f5), aVar2.f5175d, c0127p, ((i11 >> 6) & 14) | 432);
                }
                c0127p.q(false);
                c0127p.q(true);
                c0621f3 = c0621f4;
                z6 = z5;
                c0518u4 = c0518u10;
            } else {
                if (i15 != 0) {
                    c0621f4 = null;
                } else {
                    c0621f4 = c0621f3;
                }
                if (i7 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                if (i9 != 0) {
                    c0518u3 = null;
                } else {
                    c0518u3 = c0518u2;
                }
                aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                W1.b bVar7 = (W1.b) c0127p.l(W1.c.f5209d);
                nVar = n.f3688a;
                float f12 = 12;
                q qVarO7 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(G2.a.n(androidx.compose.foundation.layout.a.h(nVar, 1.0f), p086x.e.a(14)), z5, null, null, aVar, 6), f12, 11);
                e0 e0VarB7 = d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p, 48);
                i12 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N13 = c0127p.n();
                q qVarD13 = V.a.d(c0127p, qVarO7);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0809h c0809h110 = C0811j.f11351f;
                C0103d.V(c0809h110, c0127p, e0VarB7);
                C0809h c0809h111 = C0811j.f11350e;
                C0103d.V(c0809h111, c0127p, interfaceC0124n0N13);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i12, c0127p, i12, c0809h);
                } else {
                    p046m0.a.h(i12, c0127p, i12, c0809h);
                }
                C0809h c0809h112 = C0811j.f11349d;
                C0103d.V(c0809h112, c0127p, qVarD13);
                q qVarN7 = G2.a.n(androidx.compose.foundation.layout.a.t(nVar, 30), p086x.e.f12236a);
                long j12 = aVar2.f5181j;
                if (z5) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.4f;
                }
                q qVarB7 = androidx.compose.foundation.a.b(qVarN7, C0518u.c(f4, j12), AbstractC0514p.f7286a);
                p069s0.H hE7 = AbstractC0790n.e(V.b.f3665h, false);
                i13 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N14 = c0127p.n();
                q qVarD14 = V.a.d(c0127p, qVarB7);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h110, c0127p, hE7);
                C0103d.V(c0809h111, c0127p, interfaceC0124n0N14);
                if (c0127p.f2058O) {
                    p046m0.a.h(i13, c0127p, i13, c0809h);
                } else {
                    p046m0.a.h(i13, c0127p, i13, c0809h);
                }
                C0103d.V(c0809h112, c0127p, qVarD14);
                if (c0518u3 != null) {
                    j4 = c0518u3.f7301a;
                } else {
                    j4 = aVar2.f5179h;
                }
                f5 = 16;
                AbstractC0078n.a(c0621f, null, androidx.compose.foundation.layout.a.t(nVar, f5), j4, c0127p, (i11 & 14) | 432);
                c0127p.q(true);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, f12));
                J jB7 = J.b(bVar7.f5203j, 0L, 0L, y.f1773i, null, null, 0L, 0L, null, null, 16777211);
                if (z5) {
                    j5 = aVar2.f5173b;
                } else {
                    j5 = aVar2.f5175d;
                }
                C0518u c0518u11 = c0518u3;
                M.b(str, g0.f10851b.g(1.0f, true), j5, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB7, c0127p, (i11 >> 3) & 14, 3120, 55288);
                c0127p.V(-1038233768);
                if (c0621f4 != null) {
                    AbstractC0078n.a(c0621f4, null, androidx.compose.foundation.layout.a.t(nVar, f5), aVar2.f5175d, c0127p, ((i11 >> 6) & 14) | 432);
                }
                c0127p.q(false);
                c0127p.q(true);
                c0621f3 = c0621f4;
                z6 = z5;
                c0518u4 = c0518u11;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new C0218c0(c0621f, str, c0621f3, z6, c0518u4, aVar, i4, i5);
            }
        }
        i6 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        c0621f3 = c0621f2;
        i7 = i5 & 8;
        if (i7 != 0) {
            if ((i4 & 3072) == 0) {
                z4 = z3;
                if (c0127p.h(z4)) {
                    i8 = 2048;
                } else {
                    i8 = 1024;
                }
                i6 |= i8;
            }
            i9 = i5 & 16;
            if (i9 != 0) {
                if ((i4 & 24576) == 0) {
                    c0518u2 = c0518u;
                    if (c0127p.g(c0518u2)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i6 |= i10;
                }
                if ((196608 & i4) == 0) {
                    if (c0127p.i(aVar)) {
                        i14 = 131072;
                    } else {
                        i14 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i6 |= i14;
                }
                i11 = i6;
                if ((i11 & 74899) == 74898) {
                    if (i15 != 0) {
                        c0621f4 = null;
                    } else {
                        c0621f4 = c0621f3;
                    }
                    if (i7 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i9 != 0) {
                        c0518u3 = null;
                    } else {
                        c0518u3 = c0518u2;
                    }
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    W1.b bVar8 = (W1.b) c0127p.l(W1.c.f5209d);
                    nVar = n.f3688a;
                    float f13 = 12;
                    q qVarO8 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(G2.a.n(androidx.compose.foundation.layout.a.h(nVar, 1.0f), p086x.e.a(14)), z5, null, null, aVar, 6), f13, 11);
                    e0 e0VarB8 = d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p, 48);
                    i12 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N15 = c0127p.n();
                    q qVarD15 = V.a.d(c0127p, qVarO8);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0809h c0809h113 = C0811j.f11351f;
                    C0103d.V(c0809h113, c0127p, e0VarB8);
                    C0809h c0809h114 = C0811j.f11350e;
                    C0103d.V(c0809h114, c0127p, interfaceC0124n0N15);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i12, c0127p, i12, c0809h);
                    } else {
                        p046m0.a.h(i12, c0127p, i12, c0809h);
                    }
                    C0809h c0809h115 = C0811j.f11349d;
                    C0103d.V(c0809h115, c0127p, qVarD15);
                    q qVarN8 = G2.a.n(androidx.compose.foundation.layout.a.t(nVar, 30), p086x.e.f12236a);
                    long j13 = aVar2.f5181j;
                    if (z5) {
                        f4 = 1.0f;
                    } else {
                        f4 = 0.4f;
                    }
                    q qVarB8 = androidx.compose.foundation.a.b(qVarN8, C0518u.c(f4, j13), AbstractC0514p.f7286a);
                    p069s0.H hE8 = AbstractC0790n.e(V.b.f3665h, false);
                    i13 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N16 = c0127p.n();
                    q qVarD16 = V.a.d(c0127p, qVarB8);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h113, c0127p, hE8);
                    C0103d.V(c0809h114, c0127p, interfaceC0124n0N16);
                    if (c0127p.f2058O) {
                        p046m0.a.h(i13, c0127p, i13, c0809h);
                    } else {
                        p046m0.a.h(i13, c0127p, i13, c0809h);
                    }
                    C0103d.V(c0809h115, c0127p, qVarD16);
                    if (c0518u3 != null) {
                        j4 = c0518u3.f7301a;
                    } else {
                        j4 = aVar2.f5179h;
                    }
                    f5 = 16;
                    AbstractC0078n.a(c0621f, null, androidx.compose.foundation.layout.a.t(nVar, f5), j4, c0127p, (i11 & 14) | 432);
                    c0127p.q(true);
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, f13));
                    J jB8 = J.b(bVar8.f5203j, 0L, 0L, y.f1773i, null, null, 0L, 0L, null, null, 16777211);
                    if (z5) {
                        j5 = aVar2.f5173b;
                    } else {
                        j5 = aVar2.f5175d;
                    }
                    C0518u c0518u12 = c0518u3;
                    M.b(str, g0.f10851b.g(1.0f, true), j5, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB8, c0127p, (i11 >> 3) & 14, 3120, 55288);
                    c0127p.V(-1038233768);
                    if (c0621f4 != null) {
                        AbstractC0078n.a(c0621f4, null, androidx.compose.foundation.layout.a.t(nVar, f5), aVar2.f5175d, c0127p, ((i11 >> 6) & 14) | 432);
                    }
                    c0127p.q(false);
                    c0127p.q(true);
                    c0621f3 = c0621f4;
                    z6 = z5;
                    c0518u4 = c0518u12;
                } else {
                    if (i15 != 0) {
                        c0621f4 = null;
                    } else {
                        c0621f4 = c0621f3;
                    }
                    if (i7 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i9 != 0) {
                        c0518u3 = null;
                    } else {
                        c0518u3 = c0518u2;
                    }
                    aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                    W1.b bVar9 = (W1.b) c0127p.l(W1.c.f5209d);
                    nVar = n.f3688a;
                    float f14 = 12;
                    q qVarO9 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(G2.a.n(androidx.compose.foundation.layout.a.h(nVar, 1.0f), p086x.e.a(14)), z5, null, null, aVar, 6), f14, 11);
                    e0 e0VarB9 = d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p, 48);
                    i12 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N17 = c0127p.n();
                    q qVarD17 = V.a.d(c0127p, qVarO9);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0809h c0809h116 = C0811j.f11351f;
                    C0103d.V(c0809h116, c0127p, e0VarB9);
                    C0809h c0809h117 = C0811j.f11350e;
                    C0103d.V(c0809h117, c0127p, interfaceC0124n0N17);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i12, c0127p, i12, c0809h);
                    } else {
                        p046m0.a.h(i12, c0127p, i12, c0809h);
                    }
                    C0809h c0809h118 = C0811j.f11349d;
                    C0103d.V(c0809h118, c0127p, qVarD17);
                    q qVarN9 = G2.a.n(androidx.compose.foundation.layout.a.t(nVar, 30), p086x.e.f12236a);
                    long j14 = aVar2.f5181j;
                    if (z5) {
                        f4 = 1.0f;
                    } else {
                        f4 = 0.4f;
                    }
                    q qVarB9 = androidx.compose.foundation.a.b(qVarN9, C0518u.c(f4, j14), AbstractC0514p.f7286a);
                    p069s0.H hE9 = AbstractC0790n.e(V.b.f3665h, false);
                    i13 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N18 = c0127p.n();
                    q qVarD18 = V.a.d(c0127p, qVarB9);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h116, c0127p, hE9);
                    C0103d.V(c0809h117, c0127p, interfaceC0124n0N18);
                    if (c0127p.f2058O) {
                        p046m0.a.h(i13, c0127p, i13, c0809h);
                    } else {
                        p046m0.a.h(i13, c0127p, i13, c0809h);
                    }
                    C0103d.V(c0809h118, c0127p, qVarD18);
                    if (c0518u3 != null) {
                        j4 = c0518u3.f7301a;
                    } else {
                        j4 = aVar2.f5179h;
                    }
                    f5 = 16;
                    AbstractC0078n.a(c0621f, null, androidx.compose.foundation.layout.a.t(nVar, f5), j4, c0127p, (i11 & 14) | 432);
                    c0127p.q(true);
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, f14));
                    J jB9 = J.b(bVar9.f5203j, 0L, 0L, y.f1773i, null, null, 0L, 0L, null, null, 16777211);
                    if (z5) {
                        j5 = aVar2.f5173b;
                    } else {
                        j5 = aVar2.f5175d;
                    }
                    C0518u c0518u13 = c0518u3;
                    M.b(str, g0.f10851b.g(1.0f, true), j5, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB9, c0127p, (i11 >> 3) & 14, 3120, 55288);
                    c0127p.V(-1038233768);
                    if (c0621f4 != null) {
                        AbstractC0078n.a(c0621f4, null, androidx.compose.foundation.layout.a.t(nVar, f5), aVar2.f5175d, c0127p, ((i11 >> 6) & 14) | 432);
                    }
                    c0127p.q(false);
                    c0127p.q(true);
                    c0621f3 = c0621f4;
                    z6 = z5;
                    c0518u4 = c0518u13;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new C0218c0(c0621f, str, c0621f3, z6, c0518u4, aVar, i4, i5);
                }
            }
            i6 |= 24576;
            c0518u2 = c0518u;
            if ((196608 & i4) == 0) {
                if (c0127p.i(aVar)) {
                    i14 = 131072;
                } else {
                    i14 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i6 |= i14;
            }
            i11 = i6;
            if ((i11 & 74899) == 74898) {
                if (i15 != 0) {
                    c0621f4 = null;
                } else {
                    c0621f4 = c0621f3;
                }
                if (i7 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                if (i9 != 0) {
                    c0518u3 = null;
                } else {
                    c0518u3 = c0518u2;
                }
                aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                W1.b bVar10 = (W1.b) c0127p.l(W1.c.f5209d);
                nVar = n.f3688a;
                float f15 = 12;
                q qVarO10 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(G2.a.n(androidx.compose.foundation.layout.a.h(nVar, 1.0f), p086x.e.a(14)), z5, null, null, aVar, 6), f15, 11);
                e0 e0VarB10 = d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p, 48);
                i12 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N19 = c0127p.n();
                q qVarD19 = V.a.d(c0127p, qVarO10);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0809h c0809h119 = C0811j.f11351f;
                C0103d.V(c0809h119, c0127p, e0VarB10);
                C0809h c0809h1110 = C0811j.f11350e;
                C0103d.V(c0809h1110, c0127p, interfaceC0124n0N19);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i12, c0127p, i12, c0809h);
                } else {
                    p046m0.a.h(i12, c0127p, i12, c0809h);
                }
                C0809h c0809h1111 = C0811j.f11349d;
                C0103d.V(c0809h1111, c0127p, qVarD19);
                q qVarN10 = G2.a.n(androidx.compose.foundation.layout.a.t(nVar, 30), p086x.e.f12236a);
                long j15 = aVar2.f5181j;
                if (z5) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.4f;
                }
                q qVarB10 = androidx.compose.foundation.a.b(qVarN10, C0518u.c(f4, j15), AbstractC0514p.f7286a);
                p069s0.H hE10 = AbstractC0790n.e(V.b.f3665h, false);
                i13 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N110 = c0127p.n();
                q qVarD110 = V.a.d(c0127p, qVarB10);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h119, c0127p, hE10);
                C0103d.V(c0809h1110, c0127p, interfaceC0124n0N110);
                if (c0127p.f2058O) {
                    p046m0.a.h(i13, c0127p, i13, c0809h);
                } else {
                    p046m0.a.h(i13, c0127p, i13, c0809h);
                }
                C0103d.V(c0809h1111, c0127p, qVarD110);
                if (c0518u3 != null) {
                    j4 = c0518u3.f7301a;
                } else {
                    j4 = aVar2.f5179h;
                }
                f5 = 16;
                AbstractC0078n.a(c0621f, null, androidx.compose.foundation.layout.a.t(nVar, f5), j4, c0127p, (i11 & 14) | 432);
                c0127p.q(true);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, f15));
                J jB10 = J.b(bVar10.f5203j, 0L, 0L, y.f1773i, null, null, 0L, 0L, null, null, 16777211);
                if (z5) {
                    j5 = aVar2.f5173b;
                } else {
                    j5 = aVar2.f5175d;
                }
                C0518u c0518u14 = c0518u3;
                M.b(str, g0.f10851b.g(1.0f, true), j5, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB10, c0127p, (i11 >> 3) & 14, 3120, 55288);
                c0127p.V(-1038233768);
                if (c0621f4 != null) {
                    AbstractC0078n.a(c0621f4, null, androidx.compose.foundation.layout.a.t(nVar, f5), aVar2.f5175d, c0127p, ((i11 >> 6) & 14) | 432);
                }
                c0127p.q(false);
                c0127p.q(true);
                c0621f3 = c0621f4;
                z6 = z5;
                c0518u4 = c0518u14;
            } else {
                if (i15 != 0) {
                    c0621f4 = null;
                } else {
                    c0621f4 = c0621f3;
                }
                if (i7 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                if (i9 != 0) {
                    c0518u3 = null;
                } else {
                    c0518u3 = c0518u2;
                }
                aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                W1.b bVar11 = (W1.b) c0127p.l(W1.c.f5209d);
                nVar = n.f3688a;
                float f16 = 12;
                q qVarO11 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(G2.a.n(androidx.compose.foundation.layout.a.h(nVar, 1.0f), p086x.e.a(14)), z5, null, null, aVar, 6), f16, 11);
                e0 e0VarB11 = d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p, 48);
                i12 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N111 = c0127p.n();
                q qVarD111 = V.a.d(c0127p, qVarO11);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0809h c0809h1112 = C0811j.f11351f;
                C0103d.V(c0809h1112, c0127p, e0VarB11);
                C0809h c0809h1113 = C0811j.f11350e;
                C0103d.V(c0809h1113, c0127p, interfaceC0124n0N111);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i12, c0127p, i12, c0809h);
                } else {
                    p046m0.a.h(i12, c0127p, i12, c0809h);
                }
                C0809h c0809h1114 = C0811j.f11349d;
                C0103d.V(c0809h1114, c0127p, qVarD111);
                q qVarN11 = G2.a.n(androidx.compose.foundation.layout.a.t(nVar, 30), p086x.e.f12236a);
                long j16 = aVar2.f5181j;
                if (z5) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.4f;
                }
                q qVarB11 = androidx.compose.foundation.a.b(qVarN11, C0518u.c(f4, j16), AbstractC0514p.f7286a);
                p069s0.H hE11 = AbstractC0790n.e(V.b.f3665h, false);
                i13 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N112 = c0127p.n();
                q qVarD112 = V.a.d(c0127p, qVarB11);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h1112, c0127p, hE11);
                C0103d.V(c0809h1113, c0127p, interfaceC0124n0N112);
                if (c0127p.f2058O) {
                    p046m0.a.h(i13, c0127p, i13, c0809h);
                } else {
                    p046m0.a.h(i13, c0127p, i13, c0809h);
                }
                C0103d.V(c0809h1114, c0127p, qVarD112);
                if (c0518u3 != null) {
                    j4 = c0518u3.f7301a;
                } else {
                    j4 = aVar2.f5179h;
                }
                f5 = 16;
                AbstractC0078n.a(c0621f, null, androidx.compose.foundation.layout.a.t(nVar, f5), j4, c0127p, (i11 & 14) | 432);
                c0127p.q(true);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, f16));
                J jB11 = J.b(bVar11.f5203j, 0L, 0L, y.f1773i, null, null, 0L, 0L, null, null, 16777211);
                if (z5) {
                    j5 = aVar2.f5173b;
                } else {
                    j5 = aVar2.f5175d;
                }
                C0518u c0518u15 = c0518u3;
                M.b(str, g0.f10851b.g(1.0f, true), j5, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB11, c0127p, (i11 >> 3) & 14, 3120, 55288);
                c0127p.V(-1038233768);
                if (c0621f4 != null) {
                    AbstractC0078n.a(c0621f4, null, androidx.compose.foundation.layout.a.t(nVar, f5), aVar2.f5175d, c0127p, ((i11 >> 6) & 14) | 432);
                }
                c0127p.q(false);
                c0127p.q(true);
                c0621f3 = c0621f4;
                z6 = z5;
                c0518u4 = c0518u15;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new C0218c0(c0621f, str, c0621f3, z6, c0518u4, aVar, i4, i5);
            }
        }
        i6 |= 3072;
        z4 = z3;
        i9 = i5 & 16;
        if (i9 != 0) {
            if ((i4 & 24576) == 0) {
                c0518u2 = c0518u;
                if (c0127p.g(c0518u2)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i6 |= i10;
            }
            if ((196608 & i4) == 0) {
                if (c0127p.i(aVar)) {
                    i14 = 131072;
                } else {
                    i14 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i6 |= i14;
            }
            i11 = i6;
            if ((i11 & 74899) == 74898) {
                if (i15 != 0) {
                    c0621f4 = null;
                } else {
                    c0621f4 = c0621f3;
                }
                if (i7 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                if (i9 != 0) {
                    c0518u3 = null;
                } else {
                    c0518u3 = c0518u2;
                }
                aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                W1.b bVar12 = (W1.b) c0127p.l(W1.c.f5209d);
                nVar = n.f3688a;
                float f17 = 12;
                q qVarO12 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(G2.a.n(androidx.compose.foundation.layout.a.h(nVar, 1.0f), p086x.e.a(14)), z5, null, null, aVar, 6), f17, 11);
                e0 e0VarB12 = d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p, 48);
                i12 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N113 = c0127p.n();
                q qVarD113 = V.a.d(c0127p, qVarO12);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0809h c0809h1115 = C0811j.f11351f;
                C0103d.V(c0809h1115, c0127p, e0VarB12);
                C0809h c0809h1116 = C0811j.f11350e;
                C0103d.V(c0809h1116, c0127p, interfaceC0124n0N113);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i12, c0127p, i12, c0809h);
                } else {
                    p046m0.a.h(i12, c0127p, i12, c0809h);
                }
                C0809h c0809h1117 = C0811j.f11349d;
                C0103d.V(c0809h1117, c0127p, qVarD113);
                q qVarN12 = G2.a.n(androidx.compose.foundation.layout.a.t(nVar, 30), p086x.e.f12236a);
                long j17 = aVar2.f5181j;
                if (z5) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.4f;
                }
                q qVarB12 = androidx.compose.foundation.a.b(qVarN12, C0518u.c(f4, j17), AbstractC0514p.f7286a);
                p069s0.H hE12 = AbstractC0790n.e(V.b.f3665h, false);
                i13 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N114 = c0127p.n();
                q qVarD114 = V.a.d(c0127p, qVarB12);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h1115, c0127p, hE12);
                C0103d.V(c0809h1116, c0127p, interfaceC0124n0N114);
                if (c0127p.f2058O) {
                    p046m0.a.h(i13, c0127p, i13, c0809h);
                } else {
                    p046m0.a.h(i13, c0127p, i13, c0809h);
                }
                C0103d.V(c0809h1117, c0127p, qVarD114);
                if (c0518u3 != null) {
                    j4 = c0518u3.f7301a;
                } else {
                    j4 = aVar2.f5179h;
                }
                f5 = 16;
                AbstractC0078n.a(c0621f, null, androidx.compose.foundation.layout.a.t(nVar, f5), j4, c0127p, (i11 & 14) | 432);
                c0127p.q(true);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, f17));
                J jB12 = J.b(bVar12.f5203j, 0L, 0L, y.f1773i, null, null, 0L, 0L, null, null, 16777211);
                if (z5) {
                    j5 = aVar2.f5173b;
                } else {
                    j5 = aVar2.f5175d;
                }
                C0518u c0518u16 = c0518u3;
                M.b(str, g0.f10851b.g(1.0f, true), j5, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB12, c0127p, (i11 >> 3) & 14, 3120, 55288);
                c0127p.V(-1038233768);
                if (c0621f4 != null) {
                    AbstractC0078n.a(c0621f4, null, androidx.compose.foundation.layout.a.t(nVar, f5), aVar2.f5175d, c0127p, ((i11 >> 6) & 14) | 432);
                }
                c0127p.q(false);
                c0127p.q(true);
                c0621f3 = c0621f4;
                z6 = z5;
                c0518u4 = c0518u16;
            } else {
                if (i15 != 0) {
                    c0621f4 = null;
                } else {
                    c0621f4 = c0621f3;
                }
                if (i7 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                if (i9 != 0) {
                    c0518u3 = null;
                } else {
                    c0518u3 = c0518u2;
                }
                aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                W1.b bVar13 = (W1.b) c0127p.l(W1.c.f5209d);
                nVar = n.f3688a;
                float f18 = 12;
                q qVarO13 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(G2.a.n(androidx.compose.foundation.layout.a.h(nVar, 1.0f), p086x.e.a(14)), z5, null, null, aVar, 6), f18, 11);
                e0 e0VarB13 = d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p, 48);
                i12 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N115 = c0127p.n();
                q qVarD115 = V.a.d(c0127p, qVarO13);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0809h c0809h1118 = C0811j.f11351f;
                C0103d.V(c0809h1118, c0127p, e0VarB13);
                C0809h c0809h1119 = C0811j.f11350e;
                C0103d.V(c0809h1119, c0127p, interfaceC0124n0N115);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i12, c0127p, i12, c0809h);
                } else {
                    p046m0.a.h(i12, c0127p, i12, c0809h);
                }
                C0809h c0809h11110 = C0811j.f11349d;
                C0103d.V(c0809h11110, c0127p, qVarD115);
                q qVarN13 = G2.a.n(androidx.compose.foundation.layout.a.t(nVar, 30), p086x.e.f12236a);
                long j18 = aVar2.f5181j;
                if (z5) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.4f;
                }
                q qVarB13 = androidx.compose.foundation.a.b(qVarN13, C0518u.c(f4, j18), AbstractC0514p.f7286a);
                p069s0.H hE13 = AbstractC0790n.e(V.b.f3665h, false);
                i13 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N116 = c0127p.n();
                q qVarD116 = V.a.d(c0127p, qVarB13);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h1118, c0127p, hE13);
                C0103d.V(c0809h1119, c0127p, interfaceC0124n0N116);
                if (c0127p.f2058O) {
                    p046m0.a.h(i13, c0127p, i13, c0809h);
                } else {
                    p046m0.a.h(i13, c0127p, i13, c0809h);
                }
                C0103d.V(c0809h11110, c0127p, qVarD116);
                if (c0518u3 != null) {
                    j4 = c0518u3.f7301a;
                } else {
                    j4 = aVar2.f5179h;
                }
                f5 = 16;
                AbstractC0078n.a(c0621f, null, androidx.compose.foundation.layout.a.t(nVar, f5), j4, c0127p, (i11 & 14) | 432);
                c0127p.q(true);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, f18));
                J jB13 = J.b(bVar13.f5203j, 0L, 0L, y.f1773i, null, null, 0L, 0L, null, null, 16777211);
                if (z5) {
                    j5 = aVar2.f5173b;
                } else {
                    j5 = aVar2.f5175d;
                }
                C0518u c0518u17 = c0518u3;
                M.b(str, g0.f10851b.g(1.0f, true), j5, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB13, c0127p, (i11 >> 3) & 14, 3120, 55288);
                c0127p.V(-1038233768);
                if (c0621f4 != null) {
                    AbstractC0078n.a(c0621f4, null, androidx.compose.foundation.layout.a.t(nVar, f5), aVar2.f5175d, c0127p, ((i11 >> 6) & 14) | 432);
                }
                c0127p.q(false);
                c0127p.q(true);
                c0621f3 = c0621f4;
                z6 = z5;
                c0518u4 = c0518u17;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new C0218c0(c0621f, str, c0621f3, z6, c0518u4, aVar, i4, i5);
            }
        }
        i6 |= 24576;
        c0518u2 = c0518u;
        if ((196608 & i4) == 0) {
            if (c0127p.i(aVar)) {
                i14 = 131072;
            } else {
                i14 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            i6 |= i14;
        }
        i11 = i6;
        if ((i11 & 74899) == 74898) {
            if (i15 != 0) {
                c0621f4 = null;
            } else {
                c0621f4 = c0621f3;
            }
            if (i7 != 0) {
                z5 = true;
            } else {
                z5 = z4;
            }
            if (i9 != 0) {
                c0518u3 = null;
            } else {
                c0518u3 = c0518u2;
            }
            aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar14 = (W1.b) c0127p.l(W1.c.f5209d);
            nVar = n.f3688a;
            float f19 = 12;
            q qVarO14 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(G2.a.n(androidx.compose.foundation.layout.a.h(nVar, 1.0f), p086x.e.a(14)), z5, null, null, aVar, 6), f19, 11);
            e0 e0VarB14 = d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p, 48);
            i12 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N117 = c0127p.n();
            q qVarD117 = V.a.d(c0127p, qVarO14);
            InterfaceC0812k.f11355c.getClass();
            c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0809h c0809h11111 = C0811j.f11351f;
            C0103d.V(c0809h11111, c0127p, e0VarB14);
            C0809h c0809h11112 = C0811j.f11350e;
            C0103d.V(c0809h11112, c0127p, interfaceC0124n0N117);
            c0809h = C0811j.f11352g;
            if (c0127p.f2058O) {
                p046m0.a.h(i12, c0127p, i12, c0809h);
            } else {
                p046m0.a.h(i12, c0127p, i12, c0809h);
            }
            C0809h c0809h11113 = C0811j.f11349d;
            C0103d.V(c0809h11113, c0127p, qVarD117);
            q qVarN14 = G2.a.n(androidx.compose.foundation.layout.a.t(nVar, 30), p086x.e.f12236a);
            long j19 = aVar2.f5181j;
            if (z5) {
                f4 = 1.0f;
            } else {
                f4 = 0.4f;
            }
            q qVarB14 = androidx.compose.foundation.a.b(qVarN14, C0518u.c(f4, j19), AbstractC0514p.f7286a);
            p069s0.H hE14 = AbstractC0790n.e(V.b.f3665h, false);
            i13 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N118 = c0127p.n();
            q qVarD118 = V.a.d(c0127p, qVarB14);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h11111, c0127p, hE14);
            C0103d.V(c0809h11112, c0127p, interfaceC0124n0N118);
            if (c0127p.f2058O) {
                p046m0.a.h(i13, c0127p, i13, c0809h);
            } else {
                p046m0.a.h(i13, c0127p, i13, c0809h);
            }
            C0103d.V(c0809h11113, c0127p, qVarD118);
            if (c0518u3 != null) {
                j4 = c0518u3.f7301a;
            } else {
                j4 = aVar2.f5179h;
            }
            f5 = 16;
            AbstractC0078n.a(c0621f, null, androidx.compose.foundation.layout.a.t(nVar, f5), j4, c0127p, (i11 & 14) | 432);
            c0127p.q(true);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, f19));
            J jB14 = J.b(bVar14.f5203j, 0L, 0L, y.f1773i, null, null, 0L, 0L, null, null, 16777211);
            if (z5) {
                j5 = aVar2.f5173b;
            } else {
                j5 = aVar2.f5175d;
            }
            C0518u c0518u18 = c0518u3;
            M.b(str, g0.f10851b.g(1.0f, true), j5, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB14, c0127p, (i11 >> 3) & 14, 3120, 55288);
            c0127p.V(-1038233768);
            if (c0621f4 != null) {
                AbstractC0078n.a(c0621f4, null, androidx.compose.foundation.layout.a.t(nVar, f5), aVar2.f5175d, c0127p, ((i11 >> 6) & 14) | 432);
            }
            c0127p.q(false);
            c0127p.q(true);
            c0621f3 = c0621f4;
            z6 = z5;
            c0518u4 = c0518u18;
        } else {
            if (i15 != 0) {
                c0621f4 = null;
            } else {
                c0621f4 = c0621f3;
            }
            if (i7 != 0) {
                z5 = true;
            } else {
                z5 = z4;
            }
            if (i9 != 0) {
                c0518u3 = null;
            } else {
                c0518u3 = c0518u2;
            }
            aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar15 = (W1.b) c0127p.l(W1.c.f5209d);
            nVar = n.f3688a;
            float f110 = 12;
            q qVarO15 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(G2.a.n(androidx.compose.foundation.layout.a.h(nVar, 1.0f), p086x.e.a(14)), z5, null, null, aVar, 6), f110, 11);
            e0 e0VarB15 = d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p, 48);
            i12 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N119 = c0127p.n();
            q qVarD119 = V.a.d(c0127p, qVarO15);
            InterfaceC0812k.f11355c.getClass();
            c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0809h c0809h11114 = C0811j.f11351f;
            C0103d.V(c0809h11114, c0127p, e0VarB15);
            C0809h c0809h11115 = C0811j.f11350e;
            C0103d.V(c0809h11115, c0127p, interfaceC0124n0N119);
            c0809h = C0811j.f11352g;
            if (c0127p.f2058O) {
                p046m0.a.h(i12, c0127p, i12, c0809h);
            } else {
                p046m0.a.h(i12, c0127p, i12, c0809h);
            }
            C0809h c0809h11116 = C0811j.f11349d;
            C0103d.V(c0809h11116, c0127p, qVarD119);
            q qVarN15 = G2.a.n(androidx.compose.foundation.layout.a.t(nVar, 30), p086x.e.f12236a);
            long j110 = aVar2.f5181j;
            if (z5) {
                f4 = 1.0f;
            } else {
                f4 = 0.4f;
            }
            q qVarB15 = androidx.compose.foundation.a.b(qVarN15, C0518u.c(f4, j110), AbstractC0514p.f7286a);
            p069s0.H hE15 = AbstractC0790n.e(V.b.f3665h, false);
            i13 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N1110 = c0127p.n();
            q qVarD1110 = V.a.d(c0127p, qVarB15);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h11114, c0127p, hE15);
            C0103d.V(c0809h11115, c0127p, interfaceC0124n0N1110);
            if (c0127p.f2058O) {
                p046m0.a.h(i13, c0127p, i13, c0809h);
            } else {
                p046m0.a.h(i13, c0127p, i13, c0809h);
            }
            C0103d.V(c0809h11116, c0127p, qVarD1110);
            if (c0518u3 != null) {
                j4 = c0518u3.f7301a;
            } else {
                j4 = aVar2.f5179h;
            }
            f5 = 16;
            AbstractC0078n.a(c0621f, null, androidx.compose.foundation.layout.a.t(nVar, f5), j4, c0127p, (i11 & 14) | 432);
            c0127p.q(true);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, f110));
            J jB15 = J.b(bVar15.f5203j, 0L, 0L, y.f1773i, null, null, 0L, 0L, null, null, 16777211);
            if (z5) {
                j5 = aVar2.f5173b;
            } else {
                j5 = aVar2.f5175d;
            }
            C0518u c0518u19 = c0518u3;
            M.b(str, g0.f10851b.g(1.0f, true), j5, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB15, c0127p, (i11 >> 3) & 14, 3120, 55288);
            c0127p.V(-1038233768);
            if (c0621f4 != null) {
                AbstractC0078n.a(c0621f4, null, androidx.compose.foundation.layout.a.t(nVar, f5), aVar2.f5175d, c0127p, ((i11 >> 6) & 14) | 432);
            }
            c0127p.q(false);
            c0127p.q(true);
            c0621f3 = c0621f4;
            z6 = z5;
            c0518u4 = c0518u19;
        }
        c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0218c0(c0621f, str, c0621f3, z6, c0518u4, aVar, i4, i5);
        }
    }

    public static C0043b g(String str, J j4, long j5, P0.b bVar, InterfaceC0094k interfaceC0094k, p067r2.t tVar, int i4, int i5) {
        int i6 = i5 & 32;
        p067r2.t tVar2 = p067r2.t.f10570d;
        return new C0043b(new L0.d(str, j4, i6 != 0 ? tVar2 : tVar, tVar2, interfaceC0094k, bVar), i4, false, j5);
    }

    /* JADX WARN: Code duplicated, block: B:75:0x02c4  */
    public static final void h(j4 j4Var, S2 s3, C0127p c0127p, int i4) {
        int i5;
        long j4;
        float f4;
        n nVar;
        boolean z3;
        String str;
        W w3;
        boolean zI;
        Object objL;
        int i6;
        S2 s4;
        c0127p.X(1445390651);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(j4Var) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.i(s3) ? 32 : 16;
        }
        int i7 = i5;
        if ((i7 & 19) == 18 && c0127p.C()) {
            c0127p.Q();
            i6 = i4;
            s4 = s3;
        } else {
            W1.a aVar = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
            Boolean bool = j4Var.D;
            n nVar2 = n.f3688a;
            float f5 = 4;
            q qVarQ = androidx.compose.foundation.layout.a.q(V.a.b(androidx.compose.foundation.layout.a.h(nVar2, 1.0f), new p072t.M(3, 5)), 14, f5, 10, f5);
            V.h hVar = V.b.f3671n;
            e0 e0VarB = d0.b(AbstractC0785i.f10859a, hVar, c0127p, 48);
            int i8 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            q qVarD = V.a.d(c0127p, qVarQ);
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
            if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i8))) {
                p046m0.a.h(i8, c0127p, i8, c0809h3);
            }
            C0809h c0809h4 = C0811j.f11349d;
            C0103d.V(c0809h4, c0127p, qVarD);
            c0127p.V(1653712883);
            boolean zI2 = c0127p.i(s3);
            Object objL2 = c0127p.L();
            W w4 = C0119l.f2024a;
            if (zI2 || objL2 == w4) {
                objL2 = new C0232f(s3, 8);
                c0127p.f0(objL2);
            }
            c0127p.q(false);
            c(true, (D2.a) objL2, c0127p, 6);
            AbstractC0778b.b(c0127p, g0.f10851b.g(1.0f, true));
            p086x.d dVar = p086x.e.f12236a;
            q qVarN = G2.a.n(nVar2, dVar);
            if (aVar.f5172a) {
                j4 = C0518u.f7295d;
                f4 = 0.06f;
            } else {
                j4 = C0518u.f7295d;
                f4 = 0.55f;
            }
            long jC = C0518u.c(f4, j4);
            E e4 = AbstractC0514p.f7286a;
            q qVarO = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.b(qVarN, jC, e4), 9, 5);
            float f6 = 6;
            e0 e0VarB2 = d0.b(AbstractC0785i.h(f6), hVar, c0127p, 54);
            int i9 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
            q qVarD2 = V.a.d(c0127p, qVarO);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h, c0127p, e0VarB2);
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N2);
            if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i9))) {
                p046m0.a.h(i9, c0127p, i9, c0809h3);
            }
            C0103d.V(c0809h4, c0127p, qVarD2);
            Boolean bool2 = Boolean.TRUE;
            if (l.a(bool, bool2)) {
                c0127p.V(-1887291598);
                z3 = false;
                nVar = nVar2;
                C0.o(aVar.f5182k, f6, c0127p, 48, 0);
                c0127p.q(false);
            } else {
                nVar = nVar2;
                z3 = false;
                if (l.a(bool, Boolean.FALSE)) {
                    c0127p.V(-1887289837);
                    AbstractC0790n.a(androidx.compose.foundation.a.b(G2.a.n(androidx.compose.foundation.layout.a.t(nVar, f6), dVar), aVar.f5183l, e4), c0127p, 0);
                    c0127p.q(false);
                } else {
                    c0127p.V(-1887287085);
                    AbstractC0790n.a(androidx.compose.foundation.a.b(G2.a.n(androidx.compose.foundation.layout.a.t(nVar, f6), dVar), aVar.f5175d, e4), c0127p, 0);
                    c0127p.q(false);
                }
            }
            if (l.a(bool, bool2)) {
                str = "Live";
            } else {
                str = l.a(bool, Boolean.FALSE) ? "Offline" : "…";
            }
            M.b(str, null, aVar.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5198e, 0L, p3.l.L(8.5d), null, null, null, p3.l.L(0.8d), 0L, null, null, 16777085), c0127p, 0, 0, 65530);
            c0127p.q(true);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, f6));
            C0621f c0621fV = d.V();
            float f7 = 36;
            float f8 = 18;
            c0127p.V(1653746771);
            boolean zI3 = c0127p.i(s3);
            Object objL3 = c0127p.L();
            if (zI3) {
                w3 = w4;
            } else {
                w3 = w4;
                if (objL3 == w3) {
                }
                c0127p.q(z3);
                C0.k(c0621fV, (D2.a) objL3, null, "Settings", false, false, f7, f8, new C0518u(aVar.f5174c), false, c0127p, 819465216, 52);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 2));
                UserProfile userProfileU = G2.a.u(j4Var);
                float f9 = 34;
                long jL = p3.l.L(9.5d);
                c0127p.V(1653758198);
                zI = c0127p.i(s3);
                objL = c0127p.L();
                if (zI || objL == w3) {
                    objL = new C0232f(s3, 10);
                    c0127p.f0(objL);
                }
                c0127p.q(z3);
                i6 = i4;
                s4 = s3;
                p3.d.j(userProfileU, s3, f9, androidx.compose.foundation.a.f(nVar, false, null, null, (D2.a) objL, 7), false, jL, c0127p, (i7 & 112) | 196992, 16);
                c0127p.q(true);
            }
            objL3 = new C0232f(s3, 9);
            c0127p.f0(objL3);
            c0127p.q(z3);
            C0.k(c0621fV, (D2.a) objL3, null, "Settings", false, false, f7, f8, new C0518u(aVar.f5174c), false, c0127p, 819465216, 52);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 2));
            UserProfile userProfileU2 = G2.a.u(j4Var);
            float f10 = 34;
            long jL2 = p3.l.L(9.5d);
            c0127p.V(1653758198);
            zI = c0127p.i(s3);
            objL = c0127p.L();
            if (zI) {
                objL = new C0232f(s3, 10);
                c0127p.f0(objL);
            } else {
                objL = new C0232f(s3, 10);
                c0127p.f0(objL);
            }
            c0127p.q(z3);
            i6 = i4;
            s4 = s3;
            p3.d.j(userProfileU2, s3, f10, androidx.compose.foundation.a.f(nVar, false, null, null, (D2.a) objL, 7), false, jL2, c0127p, (i7 & 112) | 196992, 16);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0237g(j4Var, s4, i6, 3);
        }
    }

    public static final void i(j4 j4Var, S2 s3, C0127p c0127p, int i4) {
        int i5;
        l.e("state", j4Var);
        l.e("vm", s3);
        c0127p.X(1478309820);
        if ((i4 & 6) == 0) {
            i5 = ((i4 & 8) == 0 ? c0127p.g(j4Var) : c0127p.i(j4Var) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= (i4 & 64) == 0 ? c0127p.g(s3) : c0127p.i(s3) ? 32 : 16;
        }
        if ((i5 & 19) == 18 && c0127p.C()) {
            c0127p.Q();
        } else {
            boolean z3 = j4Var.f4718w;
            if (!z3) {
                C0133s0 c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new C0237g(j4Var, s3, i4, 11);
                    return;
                }
                return;
            }
            W1.a aVar = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
            boolean zW = C0.w(c0127p);
            c0127p.V(-2103228321);
            boolean zH = c0127p.h(z3);
            Object objL = c0127p.L();
            W w3 = C0119l.f2024a;
            if (zH || objL == w3) {
                objL = C0103d.N("", W.f1975i);
                c0127p.f0(objL);
            }
            InterfaceC0102c0 interfaceC0102c0 = (InterfaceC0102c0) objL;
            Object objF = B.j.f(c0127p, false, -2103225724);
            if (objF == w3) {
                objF = new p();
                c0127p.f0(objF);
            }
            p pVar = (p) objF;
            c0127p.q(false);
            Boolean boolValueOf = Boolean.valueOf(z3);
            c0127p.V(-2103223239);
            boolean z4 = (i5 & 14) == 4 || ((i5 & 8) != 0 && c0127p.i(j4Var));
            Object objL2 = c0127p.L();
            if (z4 || objL2 == w3) {
                objL2 = new U2(j4Var, pVar, null);
                c0127p.f0(objL2);
            }
            c0127p.q(false);
            C0103d.g((e) objL2, c0127p, boolValueOf);
            c0127p.V(-2103210263);
            int i6 = i5 & 112;
            boolean z5 = i6 == 32 || ((i5 & 64) != 0 && c0127p.i(s3));
            Object objL3 = c0127p.L();
            if (z5 || objL3 == w3) {
                objL3 = new C0219c1(s3, 17);
                c0127p.f0(objL3);
            }
            c0127p.q(false);
            p3.l.c(false, (D2.a) objL3, c0127p, 0, 1);
            n nVar = n.f3688a;
            q qVarB = androidx.compose.foundation.a.b(androidx.compose.foundation.layout.a.f5764c, aVar.f5192u, AbstractC0514p.f7286a);
            c0127p.V(-2103204978);
            Object objL4 = c0127p.L();
            if (objL4 == w3) {
                objL4 = new p068s.i();
                c0127p.f0(objL4);
            }
            p068s.i iVar = (p068s.i) objL4;
            c0127p.q(false);
            c0127p.V(-2103203063);
            boolean z6 = i6 == 32 || ((i5 & 64) != 0 && c0127p.i(s3));
            Object objL5 = c0127p.L();
            if (z6 || objL5 == w3) {
                objL5 = new C0219c1(s3, 18);
                c0127p.f0(objL5);
            }
            c0127p.q(false);
            q qVarH = AbstractC0778b.h(androidx.compose.foundation.a.e(qVarB, iVar, null, false, (D2.a) objL5, 28));
            p069s0.H hE = AbstractC0790n.e(V.b.f3665h, false);
            int i7 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            q qVarD = V.a.d(c0127p, qVarH);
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
            if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i7))) {
                p046m0.a.h(i7, c0127p, i7, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD);
            q qVarP = androidx.compose.foundation.layout.a.p(androidx.compose.foundation.layout.a.y(androidx.compose.foundation.layout.a.h(nVar, 1.0f), 470), zW ? 14 : 24, 0.0f, 2);
            c0127p.V(-1052170963);
            Object objL6 = c0127p.L();
            if (objL6 == w3) {
                objL6 = new p068s.i();
                c0127p.f0(objL6);
            }
            p068s.i iVar2 = (p068s.i) objL6;
            Object objF2 = B.j.f(c0127p, false, -1052169079);
            if (objF2 == w3) {
                objF2 = new F1.e(5);
                c0127p.f0(objF2);
            }
            c0127p.q(false);
            q qVarE = androidx.compose.foundation.a.e(qVarP, iVar2, null, false, (D2.a) objF2, 28);
            float f4 = 30;
            float f5 = zW ? 18 : 24;
            C0.l(qVarE, f4, new Z(f5, f5, f5, f5), 24, 0.0f, f.b(-273687277, new O0(bVar, aVar, s3, interfaceC0102c0, pVar, 4), c0127p), c0127p, 199728, 16);
            c0127p.q(true);
        }
        C0133s0 c0133s0U2 = c0127p.u();
        if (c0133s0U2 != null) {
            c0133s0U2.f2101d = new C0237g(j4Var, s3, i4, 14);
        }
    }

    public static final void j(j4 j4Var, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(1029028685);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(j4Var) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i5 & 3) == 2 && c0127p.C()) {
            c0127p.Q();
        } else {
            float f4 = 12;
            float f5 = 9;
            C0.l(androidx.compose.foundation.layout.a.h(n.f3688a, 1.0f), 18, new Z(f4, f5, f4, f5), 4, 0.0f, f.b(-918591394, new C0282p((Object) j4Var.D, (W1.a) c0127p.l(W1.c.f5208c), (Object) j4Var, (W1.b) c0127p.l(W1.c.f5209d), 2), c0127p), c0127p, 200118, 16);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0316w(j4Var, i4, 1);
        }
    }

    public static final p005b0.d k(long j4, long j5) {
        return new p005b0.d(p005b0.c.d(j4), p005b0.c.e(j4), p005b0.f.e(j5) + p005b0.c.d(j4), p005b0.f.b(j5) + p005b0.c.e(j4));
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:163:0x01ef */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:166:0x0355 */
    /* JADX WARN: Code duplicated, block: B:149:0x05c7  */
    public static final void l(j4 j4Var, S2 s3, C0127p c0127p, int i4) {
        String strValueOf;
        F0 f4;
        C0809h c0809h;
        String str;
        String strY;
        String displayName;
        boolean z3;
        boolean z4;
        int i5 = 3;
        c0127p.X(-1971046293);
        int i6 = (i4 & 6) == 0 ? (c0127p.i(j4Var) ? 4 : 2) | i4 : i4;
        if ((i4 & 48) == 0) {
            i6 |= c0127p.i(s3) ? 32 : 16;
        }
        int i7 = i6;
        if ((i7 & 19) == 18 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.a aVar = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
            Track track = (Track) j4Var.f4700e.get(j4Var.E);
            int size = j4Var.f4699d.getLikedTrackIds().size();
            n nVar = n.f3688a;
            q qVarF = androidx.compose.foundation.layout.a.f(androidx.compose.foundation.layout.a.x(nVar, 282), 1.0f);
            WeakHashMap weakHashMap = m0.f10883u;
            m0 m0VarF = g0.f(c0127p);
            p073t0.g gVar = o0.f10914a;
            q qVarB = V.a.b(qVarF, new f0(i5, m0VarF.f10890g));
            float f5 = 14;
            float f6 = 8;
            q qVarO = androidx.compose.foundation.layout.a.o(qVarB, f5, f6);
            C0779c c0779c = AbstractC0785i.f10861c;
            V.g gVar2 = V.b.f3673p;
            C0798w c0798wA = AbstractC0796u.a(c0779c, gVar2, c0127p, 0);
            int i8 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            q qVarD = V.a.d(c0127p, qVarO);
            InterfaceC0812k.f11355c.getClass();
            D2.a aVar2 = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(aVar2);
            } else {
                c0127p.i0();
            }
            C0809h c0809h2 = C0811j.f11351f;
            C0103d.V(c0809h2, c0127p, c0798wA);
            C0809h c0809h3 = C0811j.f11350e;
            C0103d.V(c0809h3, c0127p, interfaceC0124n0N);
            C0809h c0809h4 = C0811j.f11352g;
            if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i8))) {
                p046m0.a.h(i8, c0127p, i8, c0809h4);
            }
            C0809h c0809h5 = C0811j.f11349d;
            C0103d.V(c0809h5, c0127p, qVarD);
            q qVarR = AbstractC0551d.r(C0799x.a(nVar), AbstractC0551d.o(c0127p));
            C0798w c0798wA2 = AbstractC0796u.a(c0779c, gVar2, c0127p, 0);
            int i9 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
            q qVarD2 = V.a.d(c0127p, qVarR);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(aVar2);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h2, c0127p, c0798wA2);
            C0103d.V(c0809h3, c0127p, interfaceC0124n0N2);
            if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i9))) {
                p046m0.a.h(i9, c0127p, i9, c0809h4);
            }
            C0103d.V(c0809h5, c0127p, qVarD2);
            c0127p.V(-859958590);
            boolean zI = c0127p.i(s3);
            Object objL = c0127p.L();
            Object obj = C0119l.f2024a;
            Object obj2 = objL;
            if (zI || objL == obj) {
                Object c0232f = new C0232f(s3, 11);
                c0127p.f0(c0232f);
                obj2 = c0232f;
            }
            c0127p.q(false);
            c(false, (D2.a) obj2, c0127p, 6);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 20));
            float f7 = 10;
            C0.i("Listen", androidx.compose.foundation.layout.a.p(nVar, f7, 0.0f, 2), null, c0127p, 54, 4);
            char c4 = 7;
            float f8 = 7;
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f8));
            c0127p.V(-859951510);
            p089x2.a aVar3 = T2.f4276j;
            aVar3.getClass();
            E2.b bVar2 = new E2.b(5, aVar3);
            while (true) {
                boolean zHasNext = bVar2.hasNext();
                strValueOf = null;
                f4 = j4Var.f4709n;
                if (!zHasNext) {
                    break;
                }
                T2 t4 = (T2) bVar2.next();
                C0621f c0621fV = V(t4);
                boolean z5 = f4 == null && j4Var.f4707l == t4;
                if (t4 == T2.LIBRARY && size > 0) {
                    strValueOf = String.valueOf(size);
                }
                c0127p.V(-1913180199);
                boolean zI2 = c0127p.i(s3) | c0127p.g(t4);
                Object objL2 = c0127p.L();
                if (zI2 || objL2 == obj) {
                    z4 = false;
                    objL2 = new C0331z(s3, t4, false ? 1 : 0);
                    c0127p.f0(objL2);
                } else {
                    z4 = false;
                }
                c0127p.q(z4);
                n(c0621fV, t4.f4277d, z5, strValueOf, (D2.a) objL2, c0127p, 0);
                bVar2 = bVar2;
                c4 = 7;
                f8 = f8;
            }
            c0127p.q(false);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f5));
            float f9 = 4;
            C0.e(6, 0, c0127p, androidx.compose.foundation.layout.a.p(nVar, f9, 0.0f, 2));
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f5));
            F0 f10 = f4;
            C0.i("Your collection", androidx.compose.foundation.layout.a.p(nVar, f7, 0.0f, 2), null, c0127p, 54, 4);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f8));
            C0621f c0621fE = p3.l.E();
            String strValueOf2 = String.valueOf(size);
            C0518u c0518u = new C0518u(aVar.f5179h);
            c0127p.V(-859927287);
            boolean zI3 = c0127p.i(s3);
            Object objL3 = c0127p.L();
            Object obj3 = objL3;
            if (zI3 || objL3 == obj) {
                Object c0232f2 = new C0232f(s3, 12);
                c0127p.f0(c0232f2);
                obj3 = c0232f2;
            }
            c0127p.q(false);
            int i10 = 4;
            m(c0621fE, "Liked Songs", strValueOf2, c0518u, (D2.a) obj3, c0127p, 48, 0);
            C0621f c0621fY = G2.a.y();
            c0127p.V(-859922739);
            boolean zI4 = c0127p.i(s3);
            Object objL4 = c0127p.L();
            Object obj4 = objL4;
            if (zI4 || objL4 == obj) {
                Object c0232f3 = new C0232f(s3, i10);
                c0127p.f0(c0232f3);
                obj4 = c0232f3;
            }
            boolean z6 = false;
            c0127p.q(false);
            m(c0621fY, "Offline", null, null, (D2.a) obj4, c0127p, 432, 8);
            c0127p.V(-859918918);
            for (UserPlaylist userPlaylist : p067r2.l.U(j4Var.f4701f, 3)) {
                long jAsColor = ModelsKt.asColor(ModelsKt.paletteFor(userPlaylist.getPaletteKey()).getAccent());
                F0 f11 = f10;
                boolean z7 = (l.a(f11 != null ? f11.f3829a : null, "userPlaylist") && l.a(f11.f3830b, userPlaylist.getId())) ? true : z6;
                String name = userPlaylist.getName();
                int size2 = userPlaylist.getTrackIds().size();
                c0127p.V(-1913150068);
                boolean zI5 = c0127p.i(s3) | c0127p.i(userPlaylist);
                Object objL5 = c0127p.L();
                if (zI5 || objL5 == obj) {
                    z3 = false;
                    objL5 = new V1.r(s3, userPlaylist, false ? 1 : 0);
                    c0127p.f0(objL5);
                } else {
                    z3 = false;
                }
                c0127p.q(z3);
                o(name, size2, jAsColor, z7, (D2.a) objL5, c0127p, 0);
                f10 = f11;
                z6 = false;
            }
            c0127p.q(z6);
            C0621f c0621fD = p3.l.D();
            c0127p.V(-859906617);
            boolean zI6 = c0127p.i(s3);
            Object objL6 = c0127p.L();
            Object obj5 = objL6;
            if (zI6 || objL6 == obj) {
                Object c0232f4 = new C0232f(s3, 5);
                c0127p.f0(c0232f4);
                obj5 = c0232f4;
            }
            c0127p.q(false);
            m(c0621fD, "New playlist", null, null, (D2.a) obj5, c0127p, 432, 8);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f7));
            c0127p.q(true);
            c0127p.V(1305463481);
            if (track != null) {
                d.f(j4Var, s3, androidx.compose.foundation.layout.a.r(androidx.compose.foundation.layout.a.h(nVar, 1.0f), 0.0f, 0.0f, 0.0f, f6, 7), c0127p, (i7 & 14) | RendererCapabilities.DECODER_SUPPORT_MASK | (i7 & 112));
            }
            c0127p.q(false);
            j(j4Var, c0127p, i7 & 14);
            q qVarE = B.j.e(nVar, f6, c0127p, nVar, 1.0f);
            V.h hVar = V.b.f3671n;
            g0 g0Var = AbstractC0785i.f10859a;
            e0 e0VarB = d0.b(g0Var, hVar, c0127p, 48);
            int i11 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
            q qVarD3 = V.a.d(c0127p, qVarE);
            InterfaceC0812k.f11355c.getClass();
            D2.a aVar4 = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(aVar4);
            } else {
                c0127p.i0();
            }
            C0809h c0809h6 = C0811j.f11351f;
            C0103d.V(c0809h6, c0127p, e0VarB);
            C0809h c0809h7 = C0811j.f11350e;
            C0103d.V(c0809h7, c0127p, interfaceC0124n0N3);
            C0809h c0809h8 = C0811j.f11352g;
            if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i11))) {
                p046m0.a.h(i11, c0127p, i11, c0809h8);
            }
            C0809h c0809h9 = C0811j.f11349d;
            C0103d.V(c0809h9, c0127p, qVarD3);
            C0621f c0621fV2 = d.V();
            float f12 = 38;
            float f13 = 18;
            c0127p.V(-859891678);
            boolean zI7 = c0127p.i(s3);
            Object objL7 = c0127p.L();
            Object obj6 = objL7;
            if (zI7 || objL7 == obj) {
                Object c0232f5 = new C0232f(s3, 6);
                c0127p.f0(c0232f5);
                obj6 = c0232f5;
            }
            c0127p.q(false);
            C0.k(c0621fV2, (D2.a) obj6, null, "Settings", false, false, f12, f13, null, false, c0127p, 14158848, 820);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, f6));
            q qVarN = G2.a.n(g0.f10851b.g(1.0f, true), p086x.e.a(16));
            c0127p.V(-859882299);
            boolean zI8 = c0127p.i(s3);
            Object objL8 = c0127p.L();
            Object obj7 = objL8;
            if (zI8 || objL8 == obj) {
                Object c0232f6 = new C0232f(s3, 7);
                c0127p.f0(c0232f6);
                obj7 = c0232f6;
            }
            c0127p.q(false);
            q qVarO2 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(qVarN, false, null, null, (D2.a) obj7, 7), f9, f9);
            e0 e0VarB2 = d0.b(g0Var, hVar, c0127p, 48);
            int i12 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N4 = c0127p.n();
            q qVarD4 = V.a.d(c0127p, qVarO2);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(aVar4);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h6, c0127p, e0VarB2);
            C0103d.V(c0809h7, c0127p, interfaceC0124n0N4);
            if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i12))) {
                c0809h = c0809h8;
                p046m0.a.h(i12, c0127p, i12, c0809h);
            } else {
                c0809h = c0809h8;
            }
            C0103d.V(r30, c0127p, qVarD4);
            p3.d.j(G2.a.u(j4Var), s3, 34, null, false, p3.l.M(10), c0127p, (i7 & 112) | 196992, 24);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 9));
            q qVarG = g0.f10851b.g(1.0f, true);
            C0798w c0798wA3 = AbstractC0796u.a(AbstractC0785i.f10861c, gVar2, c0127p, 0);
            int i13 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N5 = c0127p.n();
            q qVarD5 = V.a.d(c0127p, qVarG);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(aVar4);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h6, c0127p, c0798wA3);
            C0103d.V(c0809h7, c0127p, interfaceC0124n0N5);
            if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i13))) {
                p046m0.a.h(i13, c0127p, i13, c0809h);
            }
            C0103d.V(c0809h9, c0127p, qVarD5);
            UserProfile userProfileU = G2.a.u(j4Var);
            if (userProfileU == null || (displayName = userProfileU.getDisplayName()) == null) {
                str = "Your profile";
            } else {
                strValueOf = N2.o.G0(displayName) ? null : displayName;
                if (strValueOf == null) {
                    str = "Your profile";
                } else {
                    str = strValueOf;
                }
            }
            M.b(str, null, aVar.f5173b, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, J.b(bVar.f5204k, 0L, 0L, y.f1774j, null, null, 0L, 0L, null, null, 16777211), c0127p, 0, 3120, 55290);
            UserProfile userProfileU2 = G2.a.u(j4Var);
            if (userProfileU2 == null || (strY = B.j.y("@", userProfileU2.getUsername())) == null) {
                strY = "Set up your profile";
            }
            M.b(strY, null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, J.b(bVar.f5204k, 0L, p3.l.L(10.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 0, 3120, 55290);
            c0127p.q(true);
            c0127p.q(true);
            c0127p.q(true);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0237g(j4Var, s3, i4, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x005f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0067  */
    /* JADX WARN: Code duplicated, block: B:40:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x006e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0083 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:57:0x0104  */
    /* JADX WARN: Code duplicated, block: B:59:0x0112  */
    /* JADX WARN: Code duplicated, block: B:62:0x011c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0121  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:71:0x020e  */
    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    public static final void m(C0621f c0621f, String str, String str2, C0518u c0518u, D2.a aVar, C0127p c0127p, int i4, int i5) {
        int i6;
        C0518u c0518u2;
        W1.a aVar2;
        W1.b bVar;
        int i7;
        C0810i c0810i;
        C0809h c0809h;
        long j4;
        int i8;
        C0133s0 c0133s0U;
        int i9;
        c0127p.X(-1677634746);
        if ((i4 & 6) == 0) {
            i6 = (c0127p.g(c0621f) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= c0127p.g(str) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i6 |= c0127p.g(str2) ? 256 : 128;
        }
        int i10 = i5 & 8;
        if (i10 == 0) {
            if ((i4 & 3072) == 0) {
                c0518u2 = c0518u;
                i6 |= c0127p.g(c0518u2) ? 2048 : 1024;
            }
            if ((i4 & 24576) != 0) {
                if (c0127p.i(aVar)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i6 |= i9;
            }
            if ((i6 & 9363) == 9362 || !c0127p.C()) {
                if (i10 != 0) {
                    c0518u2 = null;
                }
                aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
                bVar = (W1.b) c0127p.l(W1.c.f5209d);
                n nVar = n.f3688a;
                float f4 = 12;
                q qVarO = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(G2.a.n(androidx.compose.foundation.layout.a.h(nVar, 1.0f), p086x.e.a(f4)), false, null, null, aVar, 7), f4, 8);
                e0 e0VarB = d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p, 48);
                i7 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
                q qVarD = V.a.d(c0127p, qVarO);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, e0VarB);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i7))) {
                    p046m0.a.h(i7, c0127p, i7, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD);
                if (c0518u2 != null) {
                    j4 = c0518u2.f7301a;
                } else {
                    j4 = aVar2.f5175d;
                }
                i8 = i6;
                C0518u c0518u3 = c0518u2;
                AbstractC0078n.a(c0621f, null, androidx.compose.foundation.layout.a.t(nVar, 16), j4, c0127p, (i6 & 14) | 432);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 11));
                M.b(str, g0.f10851b.g(1.0f, true), aVar2.f5174c, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, J.b(bVar.f5204k, 0L, 0L, y.f1773i, null, null, 0L, 0L, null, null, 16777211), c0127p, (i8 >> 3) & 14, 3120, 55288);
                c0127p.V(1103341880);
                if (str2 != null) {
                    M.b(str2, null, aVar2.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5198e, 0L, p3.l.L(9.5d), null, null, null, p3.l.L(0.3d), 0L, null, null, 16777085), c0127p, (i8 >> 6) & 14, 0, 65530);
                }
                c0127p.q(false);
                c0127p.q(true);
                c0518u2 = c0518u3;
            } else {
                c0127p.Q();
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new C0321x(c0621f, str, str2, c0518u2, aVar, i4, i5);
            }
        }
        i6 |= 3072;
        c0518u2 = c0518u;
        if ((i4 & 24576) != 0) {
            if (c0127p.i(aVar)) {
                i9 = 16384;
            } else {
                i9 = 8192;
            }
            i6 |= i9;
        }
        if ((i6 & 9363) == 9362) {
            if (i10 != 0) {
                c0518u2 = null;
            }
            aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
            bVar = (W1.b) c0127p.l(W1.c.f5209d);
            n nVar2 = n.f3688a;
            float f5 = 12;
            q qVarO2 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(G2.a.n(androidx.compose.foundation.layout.a.h(nVar2, 1.0f), p086x.e.a(f5)), false, null, null, aVar, 7), f5, 8);
            e0 e0VarB2 = d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p, 48);
            i7 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
            q qVarD2 = V.a.d(c0127p, qVarO2);
            InterfaceC0812k.f11355c.getClass();
            c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, e0VarB2);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N2);
            c0809h = C0811j.f11352g;
            if (c0127p.f2058O) {
                p046m0.a.h(i7, c0127p, i7, c0809h);
            } else {
                p046m0.a.h(i7, c0127p, i7, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD2);
            if (c0518u2 != null) {
                j4 = c0518u2.f7301a;
            } else {
                j4 = aVar2.f5175d;
            }
            i8 = i6;
            C0518u c0518u4 = c0518u2;
            AbstractC0078n.a(c0621f, null, androidx.compose.foundation.layout.a.t(nVar2, 16), j4, c0127p, (i6 & 14) | 432);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar2, 11));
            M.b(str, g0.f10851b.g(1.0f, true), aVar2.f5174c, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, J.b(bVar.f5204k, 0L, 0L, y.f1773i, null, null, 0L, 0L, null, null, 16777211), c0127p, (i8 >> 3) & 14, 3120, 55288);
            c0127p.V(1103341880);
            if (str2 != null) {
                M.b(str2, null, aVar2.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5198e, 0L, p3.l.L(9.5d), null, null, null, p3.l.L(0.3d), 0L, null, null, 16777085), c0127p, (i8 >> 6) & 14, 0, 65530);
            }
            c0127p.q(false);
            c0127p.q(true);
            c0518u2 = c0518u4;
        } else {
            if (i10 != 0) {
                c0518u2 = null;
            }
            aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
            bVar = (W1.b) c0127p.l(W1.c.f5209d);
            n nVar3 = n.f3688a;
            float f6 = 12;
            q qVarO3 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(G2.a.n(androidx.compose.foundation.layout.a.h(nVar3, 1.0f), p086x.e.a(f6)), false, null, null, aVar, 7), f6, 8);
            e0 e0VarB3 = d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p, 48);
            i7 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
            q qVarD3 = V.a.d(c0127p, qVarO3);
            InterfaceC0812k.f11355c.getClass();
            c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, e0VarB3);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N3);
            c0809h = C0811j.f11352g;
            if (c0127p.f2058O) {
                p046m0.a.h(i7, c0127p, i7, c0809h);
            } else {
                p046m0.a.h(i7, c0127p, i7, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD3);
            if (c0518u2 != null) {
                j4 = c0518u2.f7301a;
            } else {
                j4 = aVar2.f5175d;
            }
            i8 = i6;
            C0518u c0518u5 = c0518u2;
            AbstractC0078n.a(c0621f, null, androidx.compose.foundation.layout.a.t(nVar3, 16), j4, c0127p, (i6 & 14) | 432);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar3, 11));
            M.b(str, g0.f10851b.g(1.0f, true), aVar2.f5174c, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, J.b(bVar.f5204k, 0L, 0L, y.f1773i, null, null, 0L, 0L, null, null, 16777211), c0127p, (i8 >> 3) & 14, 3120, 55288);
            c0127p.V(1103341880);
            if (str2 != null) {
                M.b(str2, null, aVar2.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5198e, 0L, p3.l.L(9.5d), null, null, null, p3.l.L(0.3d), 0L, null, null, 16777085), c0127p, (i8 >> 6) & 14, 0, 65530);
            }
            c0127p.q(false);
            c0127p.q(true);
            c0518u2 = c0518u5;
        }
        c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0321x(c0621f, str, str2, c0518u2, aVar, i4, i5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0137  */
    /* JADX WARN: Code duplicated, block: B:66:0x013b  */
    /* JADX WARN: Code duplicated, block: B:69:0x018c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0190  */
    /* JADX WARN: Code duplicated, block: B:74:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:76:0x0206  */
    /* JADX WARN: Code duplicated, block: B:78:0x020e  */
    /* JADX WARN: Code duplicated, block: B:83:0x022c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0288  */
    public static final void n(final C0621f c0621f, final String str, final boolean z3, final String str2, final D2.a aVar, C0127p c0127p, final int i4) {
        int i5;
        long jC;
        float f4;
        C0809h c0809h;
        long j4;
        float f5;
        long j5;
        boolean z4;
        int i6;
        c0127p.X(1380468930);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.g(c0621f) ? 4 : 2) | i4;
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
            i5 |= c0127p.g(str2) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= c0127p.i(aVar) ? 16384 : 8192;
        }
        int i7 = i5;
        if ((i7 & 9363) == 9362 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.a aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
            n nVar = n.f3688a;
            float f6 = 2;
            q qVarN = G2.a.n(androidx.compose.foundation.layout.a.p(androidx.compose.foundation.layout.a.h(nVar, 1.0f), 0.0f, f6, 1), p086x.e.a(14));
            if (z3) {
                jC = C0518u.c(aVar2.f5172a ? 0.55f : 0.85f, aVar2.f5181j);
            } else {
                jC = C0518u.f7298g;
            }
            E e4 = AbstractC0514p.f7286a;
            q qVarO = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(androidx.compose.foundation.a.b(qVarN, jC, e4), false, null, null, aVar, 7), 12, 10);
            e0 e0VarB = d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p, 48);
            int i8 = c0127p.f2059P;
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
            C0809h c0809h2 = C0811j.f11351f;
            C0103d.V(c0809h2, c0127p, e0VarB);
            C0809h c0809h3 = C0811j.f11350e;
            C0103d.V(c0809h3, c0127p, interfaceC0124n0N);
            C0809h c0809h4 = C0811j.f11352g;
            if (c0127p.f2058O) {
                f4 = f6;
            } else {
                f4 = f6;
                if (!l.a(c0127p.L(), Integer.valueOf(i8))) {
                }
                c0809h = C0811j.f11349d;
                C0103d.V(c0809h, c0127p, qVarD);
                if (z3) {
                    j4 = aVar2.f5179h;
                } else {
                    j4 = aVar2.f5174c;
                }
                f5 = f4;
                AbstractC0078n.a(c0621f, null, androidx.compose.foundation.layout.a.t(nVar, 19), j4, c0127p, (i7 & 14) | 432);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 11));
                J jB = J.b(bVar.f5203j, 0L, 0L, y.f1773i, null, null, 0L, 0L, null, null, 16777211);
                if (z3) {
                    j5 = aVar2.f5173b;
                } else {
                    j5 = aVar2.f5174c;
                }
                M.b(str, g0.f10851b.g(1.0f, true), j5, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB, c0127p, (i7 >> 3) & 14, 3120, 55288);
                c0127p.V(-1289160354);
                if (str2 != null) {
                    q qVarO2 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.b(G2.a.n(nVar, p086x.e.f12236a), aVar2.f5181j, e4), 7, f5);
                    p069s0.H hE = AbstractC0790n.e(V.b.f3665h, false);
                    i6 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                    q qVarD2 = V.a.d(c0127p, qVarO2);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h2, c0127p, hE);
                    C0103d.V(c0809h3, c0127p, interfaceC0124n0N2);
                    if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i6))) {
                        p046m0.a.h(i6, c0127p, i6, c0809h4);
                    }
                    C0103d.V(c0809h, c0127p, qVarD2);
                    M.b(str2, null, aVar2.f5179h, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5198e, 0L, p3.l.M(9), null, null, null, p3.l.L(0.3d), 0L, null, null, 16777085), c0127p, (i7 >> 9) & 14, 0, 65530);
                    z4 = true;
                    c0127p.q(true);
                } else {
                    z4 = true;
                }
                c0127p.q(false);
                c0127p.q(z4);
            }
            p046m0.a.h(i8, c0127p, i8, c0809h4);
            c0809h = C0811j.f11349d;
            C0103d.V(c0809h, c0127p, qVarD);
            if (z3) {
                j4 = aVar2.f5179h;
            } else {
                j4 = aVar2.f5174c;
            }
            f5 = f4;
            AbstractC0078n.a(c0621f, null, androidx.compose.foundation.layout.a.t(nVar, 19), j4, c0127p, (i7 & 14) | 432);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 11));
            J jB2 = J.b(bVar.f5203j, 0L, 0L, y.f1773i, null, null, 0L, 0L, null, null, 16777211);
            if (z3) {
                j5 = aVar2.f5173b;
            } else {
                j5 = aVar2.f5174c;
            }
            M.b(str, g0.f10851b.g(1.0f, true), j5, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB2, c0127p, (i7 >> 3) & 14, 3120, 55288);
            c0127p.V(-1289160354);
            if (str2 != null) {
                q qVarO3 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.b(G2.a.n(nVar, p086x.e.f12236a), aVar2.f5181j, e4), 7, f5);
                p069s0.H hE2 = AbstractC0790n.e(V.b.f3665h, false);
                i6 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
                q qVarD3 = V.a.d(c0127p, qVarO3);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h2, c0127p, hE2);
                C0103d.V(c0809h3, c0127p, interfaceC0124n0N3);
                if (c0127p.f2058O) {
                    p046m0.a.h(i6, c0127p, i6, c0809h4);
                } else {
                    p046m0.a.h(i6, c0127p, i6, c0809h4);
                }
                C0103d.V(c0809h, c0127p, qVarD3);
                M.b(str2, null, aVar2.f5179h, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5198e, 0L, p3.l.M(9), null, null, null, p3.l.L(0.3d), 0L, null, null, 16777085), c0127p, (i7 >> 9) & 14, 0, 65530);
                z4 = true;
                c0127p.q(true);
            } else {
                z4 = true;
            }
            c0127p.q(false);
            c0127p.q(z4);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new e() { // from class: V1.v
                @Override // D2.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = C0103d.Z(i4 | 1);
                    C0621f c0621f2 = c0621f;
                    String str3 = str;
                    String str4 = str2;
                    D2.a aVar3 = aVar;
                    android.support.v4.media.session.b.n(c0621f2, str3, z3, str4, aVar3, (C0127p) obj, iZ);
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    public static final void o(final String str, final int i4, final long j4, final boolean z3, final D2.a aVar, C0127p c0127p, final int i5) {
        int i6;
        long jC;
        W1.a aVar2;
        long j5;
        c0127p.X(-579884820);
        if ((i5 & 6) == 0) {
            i6 = (c0127p.g(str) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0127p.e(i4) ? 32 : 16;
        }
        if ((i5 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i6 |= c0127p.f(j4) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= c0127p.h(z3) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i6 |= c0127p.i(aVar) ? 16384 : 8192;
        }
        if ((i6 & 9363) == 9362 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.a aVar3 = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
            n nVar = n.f3688a;
            float f4 = 12;
            q qVarN = G2.a.n(androidx.compose.foundation.layout.a.h(nVar, 1.0f), p086x.e.a(f4));
            if (z3) {
                jC = C0518u.c(aVar3.f5172a ? 0.45f : 0.7f, aVar3.f5181j);
            } else {
                jC = C0518u.f7298g;
            }
            E e4 = AbstractC0514p.f7286a;
            q qVarO = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(androidx.compose.foundation.a.b(qVarN, jC, e4), false, null, null, aVar, 7), f4, 8);
            e0 e0VarB = d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p, 48);
            int i7 = c0127p.f2059P;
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
            C0809h c0809h = C0811j.f11351f;
            C0103d.V(c0809h, c0127p, e0VarB);
            C0809h c0809h2 = C0811j.f11350e;
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N);
            C0809h c0809h3 = C0811j.f11352g;
            if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i7))) {
                p046m0.a.h(i7, c0127p, i7, c0809h3);
            }
            C0809h c0809h4 = C0811j.f11349d;
            C0103d.V(c0809h4, c0127p, qVarD);
            q qVarT = androidx.compose.foundation.layout.a.t(nVar, f4);
            p086x.d dVar = p086x.e.f12236a;
            int i8 = i6;
            q qVarB = androidx.compose.foundation.a.b(G2.a.n(qVarT, dVar), C0518u.c(0.18f, j4), e4);
            p069s0.H hE = AbstractC0790n.e(V.b.f3665h, false);
            int i9 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
            q qVarD2 = V.a.d(c0127p, qVarB);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h, c0127p, hE);
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N2);
            if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i9))) {
                p046m0.a.h(i9, c0127p, i9, c0809h3);
            }
            C0103d.V(c0809h4, c0127p, qVarD2);
            AbstractC0790n.a(androidx.compose.foundation.a.b(G2.a.n(androidx.compose.foundation.layout.a.t(nVar, 7), dVar), j4, e4), c0127p, 0);
            c0127p.q(true);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, f4));
            J jB = J.b(bVar.f5204k, 0L, 0L, y.f1773i, null, null, 0L, 0L, null, null, 16777211);
            if (z3) {
                aVar2 = aVar3;
                j5 = aVar2.f5173b;
            } else {
                aVar2 = aVar3;
                j5 = aVar2.f5174c;
            }
            M.b(str, g0.f10851b.g(1.0f, true), j5, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB, c0127p, i8 & 14, 3120, 55288);
            M.b(String.valueOf(i4), null, aVar2.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, J.b(bVar.f5198e, 0L, p3.l.L(9.5d), null, null, null, p3.l.L(0.3d), 0L, null, null, 16777085), c0127p, 0, 0, 65530);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new e() { // from class: V1.t
                @Override // D2.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    android.support.v4.media.session.b.o(str, i4, j4, z3, aVar, (C0127p) obj, C0103d.Z(i5 | 1));
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    public static final void p(j4 j4Var, S2 s3, C0127p c0127p, int i4) {
        int i5;
        l.e("state", j4Var);
        l.e("vm", s3);
        c0127p.X(-2019995856);
        if ((i4 & 6) == 0) {
            i5 = ((i4 & 8) == 0 ? c0127p.g(j4Var) : c0127p.i(j4Var) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= (i4 & 64) == 0 ? c0127p.g(s3) : c0127p.i(s3) ? 32 : 16;
        }
        if ((i5 & 19) == 18 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
            c0127p.V(39594727);
            Object objL = c0127p.L();
            W w3 = C0119l.f2024a;
            if (objL == w3) {
                objL = C0103d.N(null, W.f1975i);
                c0127p.f0(objL);
            }
            InterfaceC0102c0 interfaceC0102c0 = (InterfaceC0102c0) objL;
            c0127p.q(false);
            h4 h4Var = j4Var.f4677B;
            if (h4Var != null) {
                interfaceC0102c0.setValue(h4Var);
            }
            h4 h4Var2 = h4Var == null ? (h4) interfaceC0102c0.getValue() : h4Var;
            float f4 = 16;
            q qVarR = androidx.compose.foundation.layout.a.r(V.a.b(androidx.compose.foundation.layout.a.f5764c, new p072t.M(3, 4)), f4, 0.0f, f4, C0.w(c0127p) ? 164 : 28, 2);
            p069s0.H hE = AbstractC0790n.e(V.b.f3668k, false);
            int i6 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            q qVarD = V.a.d(c0127p, qVarR);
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
            if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i6))) {
                p046m0.a.h(i6, c0127p, i6, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD);
            boolean z3 = h4Var != null;
            p049n.v vVarA = p049n.q.a(AbstractC0644e.m(180, 0, null, 6), 2);
            p053o.m0 m0VarM = AbstractC0644e.m(220, 0, null, 6);
            c0127p.V(651111684);
            Object objL2 = c0127p.L();
            if (objL2 == w3) {
                objL2 = new C0082c(15);
                c0127p.f0(objL2);
            }
            c0127p.q(false);
            p049n.v vVarA2 = vVarA.a(new p049n.v(new p049n.E(null, new p049n.C(new C0183b(1, (D2.c) objL2), m0VarM), null, false, null, 61)));
            InterfaceC0664z interfaceC0664zM = AbstractC0644e.m(180, 0, null, 6);
            if ((2 & 1) != 0) {
                interfaceC0664zM = AbstractC0644e.l(0.0f, 400.0f, null, 5);
            }
            p049n.w wVar = new p049n.w(new p049n.E(new x(0.0f, interfaceC0664zM), null, null, false, null, 62));
            p053o.m0 m0VarM2 = AbstractC0644e.m(200, 0, null, 6);
            c0127p.V(651114372);
            Object objL3 = c0127p.L();
            if (objL3 == w3) {
                objL3 = new C0082c(16);
                c0127p.f0(objL3);
            }
            c0127p.q(false);
            androidx.compose.animation.a.b(z3, null, vVarA2, wVar.a(new p049n.w(new p049n.E(null, new p049n.C(new C0183b(2, (D2.c) objL3), m0VarM2), null, false, null, 61))), null, f.b(-1633637106, new C0224d1(h4Var2, s3, bVar), c0127p), c0127p, 200064);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0237g(j4Var, s3, i4, 13);
        }
    }

    public static final void q(j4 j4Var, S2 s3, C0127p c0127p, int i4) {
        int i5;
        l.e("state", j4Var);
        l.e("vm", s3);
        c0127p.X(-1288706429);
        if ((i4 & 6) == 0) {
            i5 = ((i4 & 8) == 0 ? c0127p.g(j4Var) : c0127p.i(j4Var) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= (i4 & 64) == 0 ? c0127p.g(s3) : c0127p.i(s3) ? 32 : 16;
        }
        if ((i5 & 19) == 18 && c0127p.C()) {
            c0127p.Q();
        } else {
            i4 i4Var = j4Var.f4719x;
            if (i4Var == null) {
                C0133s0 c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new C0237g(j4Var, s3, i4, 15);
                    return;
                }
                return;
            }
            Map map = j4Var.f4700e;
            Object obj = i4Var.f4655a;
            Track track = (Track) map.get(obj);
            if (track == null) {
                C0133s0 c0133s0U2 = c0127p.u();
                if (c0133s0U2 != null) {
                    c0133s0U2.f2101d = new C0237g(j4Var, s3, i4, 16);
                    return;
                }
                return;
            }
            W1.a aVar = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
            boolean zW = C0.w(c0127p);
            c0127p.V(1159268939);
            boolean zG = c0127p.g(obj);
            Object objL = c0127p.L();
            Object obj2 = C0119l.f2024a;
            if (zG || objL == obj2) {
                objL = C0103d.N("root", W.f1975i);
                c0127p.f0(objL);
            }
            InterfaceC0102c0 interfaceC0102c0 = (InterfaceC0102c0) objL;
            c0127p.q(false);
            c0127p.V(1159271025);
            boolean z3 = (i5 & 112) == 32 || ((i5 & 64) != 0 && c0127p.i(s3));
            Object objL2 = c0127p.L();
            if (z3 || objL2 == obj2) {
                objL2 = new C0219c1(s3, 19);
                c0127p.f0(objL2);
            }
            D2.a aVar2 = (D2.a) objL2;
            c0127p.q(false);
            c0127p.V(1159272381);
            boolean zG2 = c0127p.g(interfaceC0102c0) | c0127p.g(aVar2);
            Object objL3 = c0127p.L();
            if (zG2 || objL3 == obj2) {
                objL3 = new Y0(aVar2, interfaceC0102c0, 3);
                c0127p.f0(objL3);
            }
            c0127p.q(false);
            p3.l.c(false, (D2.a) objL3, c0127p, 0, 1);
            n nVar = n.f3688a;
            q qVarB = androidx.compose.foundation.a.b(androidx.compose.foundation.layout.a.f5764c, aVar.f5192u, AbstractC0514p.f7286a);
            c0127p.V(1159278689);
            Object objL4 = c0127p.L();
            if (objL4 == obj2) {
                objL4 = new p068s.i();
                c0127p.f0(objL4);
            }
            p068s.i iVar = (p068s.i) objL4;
            c0127p.q(false);
            c0127p.V(1159280581);
            boolean zG3 = c0127p.g(aVar2);
            Object objL5 = c0127p.L();
            if (zG3 || objL5 == obj2) {
                objL5 = new C0207a(aVar2, 2);
                c0127p.f0(objL5);
            }
            c0127p.q(false);
            q qVarE = androidx.compose.foundation.a.e(qVarB, iVar, null, false, (D2.a) objL5, 28);
            p069s0.H hE = AbstractC0790n.e(zW ? V.b.f3668k : V.b.f3665h, false);
            int i6 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            q qVarD = V.a.d(c0127p, qVarE);
            InterfaceC0812k.f11355c.getClass();
            D2.a aVar3 = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(aVar3);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, hE);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
            C0809h c0809h = C0811j.f11352g;
            if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i6))) {
                p046m0.a.h(i6, c0127p, i6, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD);
            q qVarH = AbstractC0778b.h(androidx.compose.foundation.layout.a.o(androidx.compose.foundation.layout.a.y(androidx.compose.foundation.layout.a.h(nVar, 1.0f), 420), zW ? 10 : 24, zW ? 14 : 24));
            c0127p.V(-1255484160);
            Object objL6 = c0127p.L();
            if (objL6 == obj2) {
                objL6 = new p068s.i();
                c0127p.f0(objL6);
            }
            p068s.i iVar2 = (p068s.i) objL6;
            Object objF = B.j.f(c0127p, false, -1255482276);
            if (objF == obj2) {
                objF = new F1.e(5);
                c0127p.f0(objF);
            }
            c0127p.q(false);
            float f4 = 0;
            C0.l(androidx.compose.foundation.a.e(qVarH, iVar2, null, false, (D2.a) objF, 28), 28, new Z(f4, f4, f4, f4), 24, 0.0f, f.b(1703325132, new W2(j4Var, track, aVar2, bVar, aVar, interfaceC0102c0, s3, i4Var), c0127p), c0127p, 200112, 16);
            c0127p.q(true);
        }
        C0133s0 c0133s0U3 = c0127p.u();
        if (c0133s0U3 != null) {
            c0133s0U3.f2101d = new C0237g(j4Var, s3, i4, 12);
        }
    }

    public static final void r(InterfaceC0102c0 interfaceC0102c0, S2 s3) {
        Object value;
        j4 j4Var;
        if (N2.o.G0((String) interfaceC0102c0.getValue())) {
            return;
        }
        String str = (String) interfaceC0102c0.getValue();
        s3.getClass();
        l.e("name", str);
        String strA1 = N2.o.a1(42, N2.o.b1(str).toString());
        String id = null;
        if (strA1.length() != 0) {
            Q q4 = s3.f4227m;
            int size = ((j4) q4.getValue()).f4701f.size();
            Palette palette = ModelsKt.getPALETTES().get(size % ModelsKt.getPALETTES().size());
            List listU = p067r2.m.u("ripple", "orbit", "veil", "bloom", "fold", "tide", "totem", "solar");
            long jCurrentTimeMillis = System.currentTimeMillis();
            p3.d.q(36);
            String string = Long.toString(jCurrentTimeMillis, 36);
            l.d("toString(...)", string);
            UserPlaylist userPlaylist = new UserPlaylist("up-".concat(string), strA1, "Personal playlist", p067r2.t.f10570d, palette.getKey(), (String) listU.get(size % listU.size()), System.currentTimeMillis());
            do {
                value = q4.getValue();
                j4Var = (j4) value;
            } while (!q4.h(value, j4.a(j4Var, null, false, null, null, p067r2.l.Q(p016e1.f.l(userPlaylist), j4Var.f4701f), null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -33, 65535)));
            AbstractC0180y.q(N.h(s3), null, null, new C0309u2(s3, userPlaylist, null), 3);
            s3.Z("Created “" + userPlaylist.getName() + "”", "success");
            id = userPlaylist.getId();
        }
        if (id == null) {
            return;
        }
        s3.W(false);
        s3.w(T2.LIBRARY);
        s3.V(C1.f3758e);
        s3.z("userPlaylist", id);
    }

    public static final long s(String str) {
        O2.c cVar;
        long jH;
        char cCharAt;
        int length = str.length();
        if (length == 0) {
            throw new IllegalArgumentException("The string is empty");
        }
        int i4 = O2.a.f2738g;
        char cCharAt2 = str.charAt(0);
        int i5 = (cCharAt2 == '+' || cCharAt2 == '-') ? 1 : 0;
        boolean z3 = (i5 > 0) && N2.o.T0(str, '-');
        if (length <= i5) {
            throw new IllegalArgumentException("No components");
        }
        if (str.charAt(i5) != 'P') {
            throw new IllegalArgumentException();
        }
        int i6 = i5 + 1;
        if (i6 == length) {
            throw new IllegalArgumentException();
        }
        O2.c cVar2 = null;
        long jE = 0;
        boolean z4 = false;
        while (i6 < length) {
            if (str.charAt(i6) != 'T') {
                int i7 = i6;
                while (i7 < str.length() && (('0' <= (cCharAt = str.charAt(i7)) && cCharAt < ':') || N2.o.w0("+-.", cCharAt))) {
                    i7++;
                }
                String strSubstring = str.substring(i6, i7);
                l.d("substring(...)", strSubstring);
                if (strSubstring.length() == 0) {
                    throw new IllegalArgumentException();
                }
                int length2 = strSubstring.length() + i6;
                if (length2 < 0 || length2 >= str.length()) {
                    throw new IllegalArgumentException("Missing unit for value ".concat(strSubstring));
                }
                char cCharAt3 = str.charAt(length2);
                int i8 = length2 + 1;
                if (z4) {
                    if (cCharAt3 == 'H') {
                        cVar = O2.c.HOURS;
                    } else if (cCharAt3 == 'M') {
                        cVar = O2.c.MINUTES;
                    } else {
                        if (cCharAt3 != 'S') {
                            throw new IllegalArgumentException("Invalid duration ISO time unit: " + cCharAt3);
                        }
                        cVar = O2.c.SECONDS;
                    }
                } else {
                    if (cCharAt3 != 'D') {
                        throw new IllegalArgumentException("Invalid or unsupported duration ISO non-time unit: " + cCharAt3);
                    }
                    cVar = O2.c.DAYS;
                }
                if (cVar2 != null && cVar2.compareTo(cVar) <= 0) {
                    throw new IllegalArgumentException("Unexpected order of duration components");
                }
                int iD0 = N2.o.D0(strSubstring, '.', 0, false, 6);
                if (cVar != O2.c.SECONDS || iD0 <= 0) {
                    jE = O2.a.e(jE, Z(W(strSubstring), cVar));
                } else {
                    String strSubstring2 = strSubstring.substring(0, iD0);
                    l.d("substring(...)", strSubstring2);
                    long jE2 = O2.a.e(jE, Z(W(strSubstring2), cVar));
                    String strSubstring3 = strSubstring.substring(iD0);
                    l.d("substring(...)", strSubstring3);
                    double d4 = Double.parseDouble(strSubstring3);
                    double dX = d.x(d4, cVar, O2.c.NANOSECONDS);
                    if (Double.isNaN(dX)) {
                        throw new IllegalArgumentException("Duration value cannot be NaN.");
                    }
                    long jI = G2.a.I(dX);
                    if (-4611686018426999999L > jI || jI >= 4611686018427000000L) {
                        jH = H(G2.a.I(d.x(d4, cVar, O2.c.MILLISECONDS)));
                    } else {
                        jH = jI << 1;
                        int i9 = O2.a.f2738g;
                        int i10 = O2.b.f2740a;
                    }
                    jE = O2.a.e(jE2, jH);
                }
                cVar2 = cVar;
                i6 = i8;
            } else {
                if (z4 || (i6 = i6 + 1) == length) {
                    throw new IllegalArgumentException();
                }
                z4 = true;
            }
        }
        if (!z3) {
            return jE;
        }
        long j4 = ((-(jE >> 1)) << 1) + ((long) (((int) jE) & 1));
        int i11 = O2.b.f2740a;
        return j4;
    }

    public static void t(com.google.common.util.concurrent.A a3, com.google.common.util.concurrent.t tVar, Executor executor) {
        tVar.getClass();
        a3.addListener(new u(a3, tVar, 0), executor);
    }

    public static String u(int i4, int i5, String str) {
        if (i4 < 0) {
            return d.a0("%s (%s) must not be negative", str, Integer.valueOf(i4));
        }
        if (i5 >= 0) {
            return d.a0("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i4), Integer.valueOf(i5));
        }
        throw new IllegalArgumentException(B.j.g(i5, "negative size: "));
    }

    public static void v(String str, boolean z3) {
        if (!z3) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void w(boolean z3, String str, long j4) {
        if (!z3) {
            throw new IllegalArgumentException(d.a0(str, Long.valueOf(j4)));
        }
    }

    public static void x(int i4, int i5) {
        String strA0;
        if (i4 < 0 || i4 >= i5) {
            if (i4 < 0) {
                strA0 = d.a0("%s (%s) must not be negative", "index", Integer.valueOf(i4));
            } else {
                if (i5 < 0) {
                    throw new IllegalArgumentException(B.j.g(i5, "negative size: "));
                }
                strA0 = d.a0("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i4), Integer.valueOf(i5));
            }
            throw new IndexOutOfBoundsException(strA0);
        }
    }

    public static void y(String str, Object obj) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void z(int i4, int i5) {
        if (i4 < 0 || i4 > i5) {
            throw new IndexOutOfBoundsException(u(i4, i5, "index"));
        }
    }

    public abstract Typeface E(Context context, p002a1.d[] dVarArr);

    public p002a1.d K(p002a1.d[] dVarArr) {
        p002a1.d dVar = null;
        int i4 = androidx.media3.common.util.Log.LOG_LEVEL_OFF;
        for (p002a1.d dVar2 : dVarArr) {
            int iAbs = (dVar2.f5612d ? 1 : 0) + (Math.abs(dVar2.f5611c - 400) * 2);
            if (dVar == null || i4 > iAbs) {
                dVar = dVar2;
                i4 = iAbs;
            }
        }
        return dVar;
    }
}
