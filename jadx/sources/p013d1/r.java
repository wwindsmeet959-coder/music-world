package p013d1;

import D2.c;
import E2.l;
import I0.E;
import J.AbstractC0128p0;
import J.C0103d;
import J.C0110g0;
import J.C0116j0;
import J.C0119l;
import J.C0127p;
import J.C0133s0;
import R.a;
import T.i;
import T.u;
import V.q;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.Window;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.media3.exoplayer.RendererCapabilities;
import h3.z;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.logging.Logger;
import p047m1.b;
import p047m1.n;
import p047m1.o;
import p057p.AbstractC0698y;
import p057p.C0688n;
import p057p.n0;
import p057p.o0;
import p057p.p0;
import p057p.q0;
import p065r.C0724m;
import p065r.InterfaceC0729o0;
import p065r.T;
import p067r2.k;
import p069s0.O;
import p073t0.g;
import p080v.A;
import p080v.B;
import p080v.w;
import p081v0.AbstractC0871f0;
import u3.AbstractC0827a;
import u3.C;
import u3.C0829c;
import u3.C0830d;
import u3.C0837k;
import u3.D;
import u3.H;
import u3.I;
import u3.J;
import u3.L;
import u3.x;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {
    public static final void a(Object obj, int i4, B b4, a aVar, C0127p c0127p, int i5) {
        int i6;
        c0127p.X(-2079116560);
        if ((i5 & 6) == 0) {
            i6 = (c0127p.i(obj) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0127p.e(i4) ? 32 : 16;
        }
        if ((i5 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i6 |= c0127p.i(b4) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= c0127p.i(aVar) ? 2048 : 1024;
        }
        if ((i6 & 1171) == 1170 && c0127p.C()) {
            c0127p.Q();
        } else {
            boolean zG = c0127p.g(obj) | c0127p.g(b4);
            Object objL = c0127p.L();
            Object obj2 = C0119l.f2024a;
            if (zG || objL == obj2) {
                objL = new A(obj, b4);
                c0127p.f0(objL);
            }
            A a3 = (A) objL;
            C0110g0 c0110g0 = a3.f11533c;
            C0116j0 c0116j0 = a3.f11535e;
            C0116j0 c0116j1 = a3.f11536f;
            c0110g0.i(i4);
            AbstractC0128p0 abstractC0128p0 = O.f10622a;
            A a4 = (A) c0127p.l(abstractC0128p0);
            i iVarC = u.c();
            c cVarF = iVarC != null ? iVarC.f() : null;
            i iVarD = u.d(iVarC);
            try {
                if (a4 != ((A) c0116j1.getValue())) {
                    c0116j1.setValue(a4);
                    if (a3.f11534d.f() > 0) {
                        A a5 = (A) c0116j0.getValue();
                        if (a5 != null) {
                            a5.b();
                        }
                        if (a4 != null) {
                            a4.a();
                        } else {
                            a4 = null;
                        }
                        c0116j0.setValue(a4);
                    }
                }
                u.f(iVarC, iVarD, cVarF);
                boolean zG2 = c0127p.g(a3);
                Object objL2 = c0127p.L();
                if (zG2 || objL2 == obj2) {
                    objL2 = new p069s0.A(4, a3);
                    c0127p.f0(objL2);
                }
                C0103d.c(a3, (c) objL2, c0127p);
                C0103d.a(abstractC0128p0.a(a3), aVar, c0127p, ((i6 >> 6) & 112) | 8);
            } catch (Throwable th) {
                u.f(iVarC, iVarD, cVarF);
                throw th;
            }
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new w(obj, i4, b4, aVar, i5);
        }
    }

    public static final void b(int i4, StringBuilder sb) {
        for (int i5 = 0; i5 < i4; i5++) {
            sb.append("?");
            if (i5 < i4 - 1) {
                sb.append(",");
            }
        }
    }

    public static final C c(H h4) {
        l.e("<this>", h4);
        return new C(h4);
    }

    public static final D d(J j4) {
        l.e("<this>", j4);
        return new D(j4);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: java.io.Serializable */
    /* JADX WARN: Multi-variable type inference failed */
    public static long[] f(Serializable serializable) {
        if (!(serializable instanceof int[])) {
            if (serializable instanceof long[]) {
                return (long[]) serializable;
            }
            return null;
        }
        int[] iArr = (int[]) serializable;
        long[] jArr = new long[iArr.length];
        for (int i4 = 0; i4 < iArr.length; i4++) {
            jArr[i4] = iArr[i4];
        }
        return jArr;
    }

    public static o g(Context context) {
        ProviderInfo providerInfo;
        p002a1.c cVar;
        ApplicationInfo applicationInfo;
        E bVar = Build.VERSION.SDK_INT >= 28 ? new b(22) : new E(22);
        PackageManager packageManager = context.getPackageManager();
        p3.l.w("Package manager required to locate emoji font provider", packageManager);
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            cVar = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArrL = bVar.l(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArrL) {
                    arrayList.add(signature.toByteArray());
                }
                cVar = new p002a1.c(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList));
            } catch (PackageManager.NameNotFoundException e4) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e4);
                cVar = null;
            }
        }
        if (cVar == null) {
            return null;
        }
        return new o(new n(context, cVar));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static z h(String str) {
        l.e("javaName", str);
        int iHashCode = str.hashCode();
        if (iHashCode != 79201641) {
            if (iHashCode != 79923350) {
                switch (iHashCode) {
                    case -503070503:
                        if (str.equals("TLSv1.1")) {
                            return z.TLS_1_1;
                        }
                        break;
                    case -503070502:
                        if (str.equals("TLSv1.2")) {
                            return z.TLS_1_2;
                        }
                        break;
                    case -503070501:
                        if (str.equals("TLSv1.3")) {
                            return z.TLS_1_3;
                        }
                        break;
                }
            } else if (str.equals("TLSv1")) {
                return z.TLS_1_0;
            }
        } else if (str.equals("SSLv3")) {
            return z.SSL_3_0;
        }
        throw new IllegalArgumentException("Unexpected TLS version: ".concat(str));
    }

    public static final boolean j(AssertionError assertionError) {
        Logger logger = x.f11526a;
        if (assertionError.getCause() == null) {
            return false;
        }
        String message = assertionError.getMessage();
        return message != null ? N2.o.v0(message, "getsockname failed", false) : false;
    }

    public static String k(X509Certificate x509Certificate) {
        StringBuilder sb = new StringBuilder("sha256/");
        C0837k c0837k = C0837k.f11490g;
        byte[] encoded = x509Certificate.getPublicKey().getEncoded();
        l.d("publicKey.encoded", encoded);
        int length = encoded.length;
        int i4 = 0;
        AbstractC0551d.f(encoded.length, 0, length);
        C0837k c0837kB = new C0837k(k.D(encoded, 0, length)).b("SHA-256");
        byte[] bArr = AbstractC0827a.f11471a;
        byte[] bArr2 = c0837kB.f11491d;
        l.e("<this>", bArr2);
        l.e("map", bArr);
        byte[] bArr3 = new byte[((bArr2.length + 2) / 3) * 4];
        int length2 = bArr2.length - (bArr2.length % 3);
        int i5 = 0;
        while (i4 < length2) {
            byte b4 = bArr2[i4];
            int i6 = i4 + 2;
            byte b5 = bArr2[i4 + 1];
            i4 += 3;
            byte b6 = bArr2[i6];
            bArr3[i5] = bArr[(b4 & 255) >> 2];
            bArr3[i5 + 1] = bArr[((b4 & 3) << 4) | ((b5 & 255) >> 4)];
            int i7 = i5 + 3;
            bArr3[i5 + 2] = bArr[((b5 & 15) << 2) | ((b6 & 255) >> 6)];
            i5 += 4;
            bArr3[i7] = bArr[b6 & 63];
        }
        int length3 = bArr2.length - length2;
        if (length3 == 1) {
            byte b7 = bArr2[i4];
            bArr3[i5] = bArr[(b7 & 255) >> 2];
            bArr3[1 + i5] = bArr[(b7 & 3) << 4];
            bArr3[2 + i5] = 61;
            bArr3[i5 + 3] = 61;
        } else if (length3 == 2) {
            int i8 = i4 + 1;
            byte b8 = bArr2[i4];
            byte b9 = bArr2[i8];
            bArr3[i5] = bArr[(b8 & 255) >> 2];
            bArr3[1 + i5] = bArr[((b8 & 3) << 4) | ((b9 & 255) >> 4)];
            bArr3[i5 + 2] = bArr[(b9 & 15) << 2];
            bArr3[i5 + 3] = 61;
        }
        sb.append(new String(bArr3, N2.a.f2613a));
        return sb.toString();
    }

    public static final q l(q qVar, InterfaceC0729o0 interfaceC0729o0, T t4, boolean z3, boolean z4, C0724m c0724m, p068s.i iVar, C0127p c0127p) {
        q0 q0Var;
        Context context = (Context) c0127p.l(AndroidCompositionLocals_androidKt.f5871b);
        o0 o0Var = (o0) c0127p.l(p0.f9942a);
        if (o0Var != null) {
            c0127p.V(1586021609);
            boolean zG = c0127p.g(context) | c0127p.g(o0Var);
            Object objL = c0127p.L();
            if (zG || objL == C0119l.f2024a) {
                objL = new C0688n(context, o0Var);
                c0127p.f0(objL);
            }
            c0127p.q(false);
            q0Var = (C0688n) objL;
        } else {
            c0127p.V(1586120933);
            c0127p.q(false);
            q0Var = n0.f9929f;
        }
        T t5 = T.f10318d;
        q qVarC = qVar.c(t4 == t5 ? AbstractC0698y.f9982c : AbstractC0698y.f9981b).c(q0Var.d());
        boolean z5 = !z4;
        if (((P0.k) c0127p.l(AbstractC0871f0.f11912l)) == P0.k.f2772e && t4 != t5) {
            z5 = z4;
        }
        return androidx.compose.foundation.gestures.a.b(qVarC, interfaceC0729o0, t4, q0Var, z3, z5, c0724m, iVar, null);
    }

    public static void m(Window window) {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 35) {
            Y0.a.f(window);
        } else if (i4 >= 30) {
            Y0.a.e(window);
        } else {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1792);
        }
    }

    public static final C0829c n(Socket socket) throws IOException {
        Logger logger = x.f11526a;
        I i4 = new I(socket);
        OutputStream outputStream = socket.getOutputStream();
        l.d("getOutputStream(...)", outputStream);
        return new C0829c(i4, new C0829c(outputStream, i4, 1), 0);
    }

    public static final C0830d o(InputStream inputStream) {
        Logger logger = x.f11526a;
        l.e("<this>", inputStream);
        return new C0830d(inputStream, new L());
    }

    public static final C0830d p(Socket socket) throws IOException {
        Logger logger = x.f11526a;
        I i4 = new I(socket);
        InputStream inputStream = socket.getInputStream();
        l.d("getInputStream(...)", inputStream);
        return new C0830d(i4, new C0830d(inputStream, i4));
    }

    public static final void q(String str) {
        throw new IllegalArgumentException(str);
    }

    public static final void r(String str) {
        throw new IllegalStateException(str);
    }

    public static final void s(String str) {
        throw new IllegalStateException(str);
    }

    public abstract boolean e(g gVar);

    public abstract Object i(g gVar);
}
