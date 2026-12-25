package p078u1;

import E2.l;
import N2.a;
import N2.v;
import android.util.Log;
import java.io.File;
import java.io.Serializable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import u3.C0828b;
import u3.C0831e;
import u3.C0834h;
import u3.C0837k;
import u3.z;
import v3.b;
import v3.f;

/* JADX INFO: loaded from: classes.dex */
public final class c implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f11404d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [u1.e.<clinit>():void, u1.k.b():u1.c] */
    public /* synthetic */ c(int i4) {
        this.f11404d = i4;
    }

    public static final void a(C0831e c0831e, long j4, boolean z3) {
        C0831e c0831e2;
        ReentrantLock reentrantLock = C0831e.f11478h;
        if (C0831e.f11482l == null) {
            C0831e.f11482l = new C0831e();
            C0828b c0828b = new C0828b("Okio Watchdog");
            c0828b.setDaemon(true);
            c0828b.start();
        }
        long jNanoTime = System.nanoTime();
        if (j4 != 0 && z3) {
            c0831e.f11485g = Math.min(j4, c0831e.c() - jNanoTime) + jNanoTime;
        } else if (j4 != 0) {
            c0831e.f11485g = j4 + jNanoTime;
        } else {
            if (!z3) {
                throw new AssertionError();
            }
            c0831e.f11485g = c0831e.c();
        }
        long j5 = c0831e.f11485g - jNanoTime;
        C0831e c0831e3 = C0831e.f11482l;
        l.b(c0831e3);
        while (true) {
            c0831e2 = c0831e3.f11484f;
            if (c0831e2 == null || j5 < c0831e2.f11485g - jNanoTime) {
                break;
            }
            l.b(c0831e2);
            c0831e3 = c0831e2;
        }
        c0831e.f11484f = c0831e2;
        c0831e3.f11484f = c0831e;
        if (c0831e3 == C0831e.f11482l) {
            C0831e.f11479i.signal();
        }
    }

    public static final boolean c(z zVar) {
        z zVar2 = f.f12139e;
        return !v.l0(zVar.b(), true, ".class");
    }

    public static C0831e e() throws InterruptedException {
        C0831e c0831e = C0831e.f11482l;
        l.b(c0831e);
        C0831e c0831e2 = c0831e.f11484f;
        if (c0831e2 == null) {
            long jNanoTime = System.nanoTime();
            C0831e.f11479i.await(C0831e.f11480j, TimeUnit.MILLISECONDS);
            C0831e c0831e3 = C0831e.f11482l;
            l.b(c0831e3);
            if (c0831e3.f11484f != null || System.nanoTime() - jNanoTime < C0831e.f11481k) {
                return null;
            }
            return C0831e.f11482l;
        }
        long jNanoTime2 = c0831e2.f11485g - System.nanoTime();
        if (jNanoTime2 > 0) {
            C0831e.f11479i.await(jNanoTime2, TimeUnit.NANOSECONDS);
            return null;
        }
        C0831e c0831e4 = C0831e.f11482l;
        l.b(c0831e4);
        c0831e4.f11484f = c0831e2.f11484f;
        c0831e2.f11484f = null;
        c0831e2.f11483e = 2;
        return c0831e2;
    }

    public static C0837k f(String str) {
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: ".concat(str).toString());
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = i4 * 2;
            bArr[i4] = (byte) (b.a(str.charAt(i5 + 1)) + (b.a(str.charAt(i5)) << 4));
        }
        return new C0837k(bArr);
    }

    public static C0837k g(String str) {
        l.e("<this>", str);
        byte[] bytes = str.getBytes(a.f2613a);
        l.d("getBytes(...)", bytes);
        C0837k c0837k = new C0837k(bytes);
        c0837k.f11493f = str;
        return c0837k;
    }

    public static z h(String str, boolean z3) {
        l.e("<this>", str);
        C0837k c0837k = v3.c.f12129a;
        C0834h c0834h = new C0834h();
        c0834h.c0(str);
        return v3.c.d(c0834h, z3);
    }

    public static z i(File file) {
        String str = z.f11529e;
        String string = file.toString();
        l.d("toString(...)", string);
        return h(string, false);
    }

    private final void j() {
    }

    private final void k(int i4, Serializable serializable) {
    }

    @Override // p078u1.d
    public void b(int i4, Serializable serializable) {
        String str;
        switch (this.f11404d) {
            case 0:
                break;
            default:
                switch (i4) {
                    case 1:
                        str = "RESULT_INSTALL_SUCCESS";
                        break;
                    case 2:
                        str = "RESULT_ALREADY_INSTALLED";
                        break;
                    case 3:
                        str = "RESULT_UNSUPPORTED_ART_VERSION";
                        break;
                    case 4:
                        str = "RESULT_NOT_WRITABLE";
                        break;
                    case 5:
                        str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                        break;
                    case 6:
                        str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                        break;
                    case 7:
                        str = "RESULT_IO_EXCEPTION";
                        break;
                    case 8:
                        str = "RESULT_PARSE_EXCEPTION";
                        break;
                    case 9:
                    default:
                        str = "";
                        break;
                    case 10:
                        str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                        break;
                    case 11:
                        str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                        break;
                }
                if (i4 == 6 || i4 == 7 || i4 == 8) {
                    Log.e("ProfileInstaller", str, (Throwable) serializable);
                } else {
                    Log.d("ProfileInstaller", str);
                }
                break;
        }
    }

    @Override // p078u1.d
    public void d() {
        switch (this.f11404d) {
            case 0:
                break;
            default:
                Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
                break;
        }
    }
}
