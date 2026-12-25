package okhttp3.internal.publicsuffix;

import E1.b;
import E2.l;
import I0.E;
import M2.c;
import M2.d;
import M2.g;
import M2.j;
import N2.o;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import p013d1.r;
import p016e1.f;
import p067r2.t;
import p3.n;
import u3.D;
import u3.s;

/* JADX INFO: loaded from: classes.dex */
public final class PublicSuffixDatabase {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f9723e = {42};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final List f9724f = f.l("*");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final PublicSuffixDatabase f9725g = new PublicSuffixDatabase();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f9726a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CountDownLatch f9727b = new CountDownLatch(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f9728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f9729d;

    public static List c(String str) {
        List listS0 = o.S0(str, new char[]{'.'});
        if (!l.a(p067r2.l.N(listS0), "")) {
            return listS0;
        }
        int size = listS0.size() - 1;
        return p067r2.l.U(listS0, size >= 0 ? size : 0);
    }

    public final String a(String str) {
        String strF;
        String strF2;
        String strF3;
        List listS0;
        int size;
        int size2;
        int i4 = 0;
        String unicode = IDN.toUnicode(str);
        l.d("unicodeDomain", unicode);
        List listC = c(unicode);
        if (this.f9726a.get() || !this.f9726a.compareAndSet(false, true)) {
            try {
                this.f9727b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            boolean z3 = false;
            while (true) {
                try {
                    try {
                        b();
                        break;
                    } catch (InterruptedIOException unused2) {
                        Thread.interrupted();
                        z3 = true;
                    } catch (IOException e4) {
                        n nVar = n.f10053a;
                        n.f10053a.getClass();
                        n.i("Failed to read public suffix list", e4, 5);
                        if (z3) {
                        }
                    }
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
        }
        if (this.f9728c == null) {
            throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
        }
        int size3 = listC.size();
        byte[][] bArr = new byte[size3][];
        for (int i5 = 0; i5 < size3; i5++) {
            String str2 = (String) listC.get(i5);
            Charset charset = StandardCharsets.UTF_8;
            l.d("UTF_8", charset);
            byte[] bytes = str2.getBytes(charset);
            l.d("this as java.lang.String).getBytes(charset)", bytes);
            bArr[i5] = bytes;
        }
        int i6 = 0;
        while (true) {
            if (i6 >= size3) {
                strF = null;
                break;
            }
            byte[] bArr2 = this.f9728c;
            if (bArr2 == null) {
                l.i("publicSuffixListBytes");
                throw null;
            }
            strF = E.f(bArr2, bArr, i6);
            if (strF != null) {
                break;
            }
            i6++;
        }
        if (size3 <= 1) {
            strF2 = null;
            break;
        }
        byte[][] bArr3 = (byte[][]) bArr.clone();
        int length = bArr3.length - 1;
        int i7 = 0;
        while (true) {
            if (i7 >= length) {
                strF2 = null;
                break;
            }
            bArr3[i7] = f9723e;
            byte[] bArr4 = this.f9728c;
            if (bArr4 == null) {
                l.i("publicSuffixListBytes");
                throw null;
            }
            strF2 = E.f(bArr4, bArr3, i7);
            if (strF2 != null) {
                break;
            }
            i7++;
        }
        if (strF2 == null) {
            strF3 = null;
            break;
        }
        int i8 = size3 - 1;
        int i9 = 0;
        while (true) {
            if (i9 >= i8) {
                strF3 = null;
                break;
            }
            byte[] bArr5 = this.f9729d;
            if (bArr5 == null) {
                l.i("publicSuffixExceptionListBytes");
                throw null;
            }
            strF3 = E.f(bArr5, bArr, i9);
            if (strF3 != null) {
                break;
            }
            i9++;
        }
        if (strF3 != null) {
            listS0 = o.S0("!".concat(strF3), new char[]{'.'});
        } else if (strF == null && strF2 == null) {
            listS0 = f9724f;
        } else {
            List listS1 = t.f10570d;
            List listS2 = strF != null ? o.S0(strF, new char[]{'.'}) : listS1;
            if (strF2 != null) {
                listS1 = o.S0(strF2, new char[]{'.'});
            }
            listS0 = listS2.size() > listS1.size() ? listS2 : listS1;
        }
        if (listC.size() == listS0.size() && ((String) listS0.get(0)).charAt(0) != '!') {
            return null;
        }
        if (((String) listS0.get(0)).charAt(0) == '!') {
            size = listC.size();
            size2 = listS0.size();
        } else {
            size = listC.size();
            size2 = listS0.size() + 1;
        }
        int i10 = size - size2;
        j gVar = new g(2, c(str));
        if (i10 < 0) {
            throw new IllegalArgumentException(B.j.j("Requested element count ", " is less than zero.", i10).toString());
        }
        if (i10 != 0) {
            gVar = gVar instanceof d ? ((d) gVar).a(i10) : new c(gVar, i10);
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        for (Object obj : gVar) {
            i4++;
            if (i4 > 1) {
                sb.append((CharSequence) ".");
            }
            b.s(sb, obj, null);
        }
        sb.append((CharSequence) "");
        String string = sb.toString();
        l.d("toString(...)", string);
        return string;
    }

    public final void b() {
        try {
            InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
            if (resourceAsStream == null) {
                this.f9727b.countDown();
                return;
            }
            D d4 = r.d(new s(r.o(resourceAsStream)));
            try {
                long j4 = d4.j();
                d4.C(j4);
                byte[] bArrZ = d4.f11448e.z(j4);
                long j5 = d4.j();
                d4.C(j5);
                byte[] bArrZ2 = d4.f11448e.z(j5);
                android.support.v4.media.session.b.C(d4, null);
                synchronized (this) {
                    this.f9728c = bArrZ;
                    this.f9729d = bArrZ2;
                }
                this.f9727b.countDown();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    android.support.v4.media.session.b.C(d4, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            this.f9727b.countDown();
            throw th3;
        }
    }
}
