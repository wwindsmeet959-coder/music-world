package i3;

import N2.l;
import N2.o;
import androidx.media3.common.util.Log;
import androidx.media3.session.legacy.PlaybackStateCompat;
import h3.m;
import h3.s;
import h3.w;
import h3.x;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import o3.C0669b;
import p013d1.L;
import p016e1.f;
import p067r2.i;
import p067r2.q;
import p078u1.c;
import u3.C0834h;
import u3.C0837k;
import u3.D;
import u3.InterfaceC0836j;
import u3.J;
import u3.y;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f8574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m f8575b = f.m(new String[0]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final x f8576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final y f8577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final TimeZone f8578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l f8579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f8580g;

    static {
        byte[] bArr = new byte[0];
        f8574a = bArr;
        C0834h c0834h = new C0834h();
        c0834h.W(bArr, 0, 0);
        long j4 = 0;
        f8576c = new x(null, j4, c0834h, 0);
        c(j4, j4, j4);
        C0837k c0837k = C0837k.f11490g;
        C0837k[] c0837kArr = {c.f("efbbbf"), c.f("feff"), c.f("fffe"), c.f("0000ffff"), c.f("ffff0000")};
        ArrayList arrayList = new ArrayList(new i(c0837kArr, false));
        q.z(arrayList);
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i4 = 0; i4 < size; i4++) {
            arrayList2.add(-1);
        }
        int i5 = 0;
        int i6 = 0;
        while (i5 < 5) {
            arrayList2.set(p067r2.m.s(arrayList, c0837kArr[i5]), Integer.valueOf(i6));
            i5++;
            i6++;
        }
        if (((C0837k) arrayList.get(0)).c() <= 0) {
            throw new IllegalArgumentException("the empty byte string is not a supported option");
        }
        int i7 = 0;
        while (i7 < arrayList.size()) {
            C0837k c0837k2 = (C0837k) arrayList.get(i7);
            int i8 = i7 + 1;
            int i9 = i8;
            while (i9 < arrayList.size()) {
                C0837k c0837k3 = (C0837k) arrayList.get(i9);
                c0837k3.getClass();
                E2.l.e("prefix", c0837k2);
                if (!c0837k3.k(0, c0837k2, c0837k2.c())) {
                    break;
                }
                if (c0837k3.c() == c0837k2.c()) {
                    throw new IllegalArgumentException(("duplicate option: " + c0837k3).toString());
                }
                if (((Number) arrayList2.get(i9)).intValue() > ((Number) arrayList2.get(i7)).intValue()) {
                    arrayList.remove(i9);
                    arrayList2.remove(i9);
                } else {
                    i9++;
                }
            }
            i7 = i8;
        }
        C0834h c0834h2 = new C0834h();
        L.c(0L, c0834h2, 0, arrayList, 0, arrayList.size(), arrayList2);
        int i10 = (int) (c0834h2.f11489e / ((long) 4));
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr[i11] = c0834h2.C();
        }
        Object[] objArrCopyOf = Arrays.copyOf(c0837kArr, 5);
        E2.l.d("copyOf(...)", objArrCopyOf);
        f8577d = new y((C0837k[]) objArrCopyOf, iArr);
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        E2.l.b(timeZone);
        f8578e = timeZone;
        f8579f = new l("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        f8580g = o.P0(o.O0(s.class.getName(), "okhttp3."), "Client");
    }

    public static final boolean a(h3.o oVar, h3.o oVar2) {
        E2.l.e("<this>", oVar);
        E2.l.e("other", oVar2);
        return E2.l.a(oVar.f8265d, oVar2.f8265d) && oVar.f8266e == oVar2.f8266e && E2.l.a(oVar.f8262a, oVar2.f8262a);
    }

    public static final int b(long j4, TimeUnit timeUnit) {
        if (j4 < 0) {
            throw new IllegalStateException("timeout".concat(" < 0").toString());
        }
        long millis = timeUnit.toMillis(j4);
        if (millis > 2147483647L) {
            throw new IllegalArgumentException("timeout".concat(" too large.").toString());
        }
        if (millis != 0 || j4 <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException("timeout".concat(" too small.").toString());
    }

    public static final void c(long j4, long j5, long j6) {
        if ((j5 | j6) < 0 || j5 > j4 || j4 - j5 < j6) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static final void d(Closeable closeable) {
        E2.l.e("<this>", closeable);
        try {
            closeable.close();
        } catch (RuntimeException e4) {
            throw e4;
        } catch (Exception unused) {
        }
    }

    public static final void e(Socket socket) {
        E2.l.e("<this>", socket);
        try {
            socket.close();
        } catch (AssertionError e4) {
            throw e4;
        } catch (RuntimeException e5) {
            if (!E2.l.a(e5.getMessage(), "bio == null")) {
                throw e5;
            }
        } catch (Exception unused) {
        }
    }

    public static final int f(int i4, int i5, String str, String str2) {
        while (i4 < i5) {
            if (o.w0(str2, str.charAt(i4))) {
                return i4;
            }
            i4++;
        }
        return i5;
    }

    public static final int g(String str, char c4, int i4, int i5) {
        while (i4 < i5) {
            if (str.charAt(i4) == c4) {
                return i4;
            }
            i4++;
        }
        return i5;
    }

    public static final boolean h(J j4, TimeUnit timeUnit) {
        E2.l.e("timeUnit", timeUnit);
        try {
            return u(j4, 100, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    public static final String i(String str, Object... objArr) {
        E2.l.e("format", str);
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    public static final boolean j(String[] strArr, String[] strArr2, Comparator comparator) {
        E2.l.e("<this>", strArr);
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                E2.b bVarG = E2.l.g(strArr2);
                while (bVarG.hasNext()) {
                    if (comparator.compare(str, (String) bVarG.next()) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final long k(w wVar) {
        String strA = wVar.f8354i.a("Content-Length");
        if (strA == null) {
            return -1L;
        }
        try {
            return Long.parseLong(strA);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static final List l(Object... objArr) {
        E2.l.e("elements", objArr);
        Object[] objArr2 = (Object[]) objArr.clone();
        List listUnmodifiableList = Collections.unmodifiableList(p067r2.m.u(Arrays.copyOf(objArr2, objArr2.length)));
        E2.l.d("unmodifiableList(listOf(*elements.clone()))", listUnmodifiableList);
        return listUnmodifiableList;
    }

    public static final int m(String str) {
        int length = str.length();
        for (int i4 = 0; i4 < length; i4++) {
            char cCharAt = str.charAt(i4);
            if (E2.l.f(cCharAt, 31) <= 0 || E2.l.f(cCharAt, 127) >= 0) {
                return i4;
            }
        }
        return -1;
    }

    public static final int n(int i4, int i5, String str) {
        while (i4 < i5) {
            char cCharAt = str.charAt(i4);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i4;
            }
            i4++;
        }
        return i5;
    }

    public static final int o(int i4, int i5, String str) {
        int i6 = i5 - 1;
        if (i4 <= i6) {
            while (true) {
                char cCharAt = str.charAt(i6);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i6 + 1;
                }
                if (i6 != i4) {
                    i6--;
                }
            }
        }
        return i4;
    }

    public static final String[] p(String[] strArr, String[] strArr2, Comparator comparator) {
        E2.l.e("other", strArr2);
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            for (String str2 : strArr2) {
                if (comparator.compare(str, str2) == 0) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final boolean q(String str) {
        E2.l.e("name", str);
        return str.equalsIgnoreCase("Authorization") || str.equalsIgnoreCase("Cookie") || str.equalsIgnoreCase("Proxy-Authorization") || str.equalsIgnoreCase("Set-Cookie");
    }

    public static final int r(char c4) {
        if ('0' <= c4 && c4 < ':') {
            return c4 - '0';
        }
        if ('a' <= c4 && c4 < 'g') {
            return c4 - 'W';
        }
        if ('A' > c4 || c4 >= 'G') {
            return -1;
        }
        return c4 - '7';
    }

    public static final Charset s(InterfaceC0836j interfaceC0836j, Charset charset) {
        Charset charsetForName;
        E2.l.e("<this>", interfaceC0836j);
        E2.l.e("default", charset);
        int iL = interfaceC0836j.L(f8577d);
        if (iL == -1) {
            return charset;
        }
        if (iL == 0) {
            Charset charset2 = StandardCharsets.UTF_8;
            E2.l.d("UTF_8", charset2);
            return charset2;
        }
        if (iL == 1) {
            Charset charset3 = StandardCharsets.UTF_16BE;
            E2.l.d("UTF_16BE", charset3);
            return charset3;
        }
        if (iL == 2) {
            Charset charset4 = StandardCharsets.UTF_16LE;
            E2.l.d("UTF_16LE", charset4);
            return charset4;
        }
        if (iL == 3) {
            Charset charset5 = N2.a.f2613a;
            charsetForName = N2.a.f2615c;
            if (charsetForName == null) {
                charsetForName = Charset.forName("UTF-32BE");
                E2.l.d("forName(...)", charsetForName);
                N2.a.f2615c = charsetForName;
            }
        } else {
            if (iL != 4) {
                throw new AssertionError();
            }
            Charset charset6 = N2.a.f2613a;
            charsetForName = N2.a.f2614b;
            if (charsetForName == null) {
                charsetForName = Charset.forName("UTF-32LE");
                E2.l.d("forName(...)", charsetForName);
                N2.a.f2614b = charsetForName;
            }
        }
        return charsetForName;
    }

    public static final int t(D d4) {
        E2.l.e("<this>", d4);
        return (d4.f() & 255) | ((d4.f() & 255) << 16) | ((d4.f() & 255) << 8);
    }

    public static final boolean u(J j4, int i4, TimeUnit timeUnit) {
        E2.l.e("timeUnit", timeUnit);
        long jNanoTime = System.nanoTime();
        long jC = j4.a().e() ? j4.a().c() - jNanoTime : Long.MAX_VALUE;
        j4.a().d(Math.min(jC, timeUnit.toNanos(i4)) + jNanoTime);
        try {
            C0834h c0834h = new C0834h();
            while (j4.m(c0834h, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1) {
                c0834h.S(c0834h.f11489e);
            }
            if (jC == Long.MAX_VALUE) {
                j4.a().a();
            } else {
                j4.a().d(jNanoTime + jC);
            }
            return true;
        } catch (InterruptedIOException unused) {
            if (jC == Long.MAX_VALUE) {
                j4.a().a();
            } else {
                j4.a().d(jNanoTime + jC);
            }
            return false;
        } catch (Throwable th) {
            if (jC == Long.MAX_VALUE) {
                j4.a().a();
            } else {
                j4.a().d(jNanoTime + jC);
            }
            throw th;
        }
    }

    public static final m v(List list) {
        ArrayList arrayList = new ArrayList(20);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0669b c0669b = (C0669b) it.next();
            String strP = c0669b.f9595a.p();
            String strP2 = c0669b.f9596b.p();
            arrayList.add(strP);
            arrayList.add(o.b1(strP2).toString());
        }
        return new m((String[]) arrayList.toArray(new String[0]));
    }

    public static final String w(h3.o oVar, boolean z3) {
        int i4;
        E2.l.e("<this>", oVar);
        String str = oVar.f8265d;
        if (o.v0(str, ":", false)) {
            str = "[" + str + ']';
        }
        int i5 = oVar.f8266e;
        if (!z3) {
            String str2 = oVar.f8262a;
            E2.l.e("scheme", str2);
            if (str2.equals("http")) {
                i4 = 80;
            } else {
                i4 = str2.equals("https") ? 443 : -1;
            }
            if (i5 == i4) {
                return str;
            }
        }
        return str + ':' + i5;
    }

    public static final List x(List list) {
        E2.l.e("<this>", list);
        List listUnmodifiableList = Collections.unmodifiableList(p067r2.l.Z(list));
        E2.l.d("unmodifiableList(toMutableList())", listUnmodifiableList);
        return listUnmodifiableList;
    }

    public static final int y(int i4, String str) {
        if (str == null) {
            return i4;
        }
        try {
            long j4 = Long.parseLong(str);
            if (j4 > 2147483647L) {
                return Log.LOG_LEVEL_OFF;
            }
            if (j4 < 0) {
                return 0;
            }
            return (int) j4;
        } catch (NumberFormatException unused) {
            return i4;
        }
    }

    public static final String z(int i4, int i5, String str) {
        int iN = n(i4, i5, str);
        String strSubstring = str.substring(iN, o(iN, i5, str));
        E2.l.d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
        return strSubstring;
    }
}
