package o3;

import V1.Y1;
import androidx.media3.common.util.Log;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import p053o.AbstractC0649j;
import u3.C0834h;
import u3.C0837k;
import u3.D;

/* JADX INFO: loaded from: classes.dex */
public final class s implements Closeable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Logger f9684g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final D f9685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r f9686e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f9687f;

    static {
        Logger logger = Logger.getLogger(f.class.getName());
        E2.l.d("getLogger(Http2::class.java.name)", logger);
        f9684g = logger;
    }

    public s(D d4) {
        E2.l.e("source", d4);
        this.f9685d = d4;
        r rVar = new r(d4);
        this.f9686e = rVar;
        this.f9687f = new c(rVar);
    }

    public final boolean b(boolean z3, Y1 y3) throws IOException {
        int i4;
        int iJ;
        int i5;
        Object[] array;
        E2.l.e("handler", y3);
        int i6 = 0;
        try {
            this.f9685d.C(9L);
            int iT = i3.b.t(this.f9685d);
            if (iT > 16384) {
                throw new IOException(B.j.g(iT, "FRAME_SIZE_ERROR: "));
            }
            int iF = this.f9685d.f() & 255;
            byte bF = this.f9685d.f();
            int i7 = bF & 255;
            int iJ2 = this.f9685d.j();
            int i8 = Integer.MAX_VALUE & iJ2;
            Logger logger = f9684g;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(f.a(true, i8, iT, iF, i7));
            }
            if (z3 && iF != 4) {
                StringBuilder sb = new StringBuilder("Expected a SETTINGS frame but was ");
                String[] strArr = f.f9617b;
                sb.append(iF < strArr.length ? strArr[iF] : i3.b.i("0x%02x", Integer.valueOf(iF)));
                throw new IOException(sb.toString());
            }
            switch (iF) {
                case 0:
                    c(y3, iT, i7, i8);
                    return true;
                case 1:
                    i(y3, iT, i7, i8);
                    return true;
                case 2:
                    if (iT != 5) {
                        throw new IOException(B.j.j("TYPE_PRIORITY length: ", " != 5", iT));
                    }
                    if (i8 == 0) {
                        throw new IOException("TYPE_PRIORITY streamId == 0");
                    }
                    D d4 = this.f9685d;
                    d4.j();
                    d4.f();
                    return true;
                case 3:
                    if (iT != 4) {
                        throw new IOException(B.j.j("TYPE_RST_STREAM length: ", " != 4", iT));
                    }
                    if (i8 == 0) {
                        throw new IOException("TYPE_RST_STREAM streamId == 0");
                    }
                    int iJ3 = this.f9685d.j();
                    int[] iArrC = AbstractC0649j.c(14);
                    int length = iArrC.length;
                    int i9 = 0;
                    while (true) {
                        if (i9 < length) {
                            i4 = iArrC[i9];
                            if (AbstractC0649j.b(i4) != iJ3) {
                                i9++;
                            }
                        } else {
                            i4 = 0;
                        }
                    }
                    if (i4 == 0) {
                        throw new IOException(B.j.g(iJ3, "TYPE_RST_STREAM unexpected error code: "));
                    }
                    o oVar = (o) y3.f4393f;
                    oVar.getClass();
                    if (i8 != 0 && (iJ2 & 1) == 0) {
                        i6 = 1;
                    }
                    if (i6 != 0) {
                        oVar.f9655l.c(new k(oVar.f9649f + '[' + i8 + "] onReset", oVar, i8, i4, 1), 0L);
                    } else {
                        w wVarF = oVar.f(i8);
                        if (wVarF != null) {
                            wVarF.j(i4);
                        }
                    }
                    return true;
                case 4:
                    if (i8 != 0) {
                        throw new IOException("TYPE_SETTINGS streamId != 0");
                    }
                    if ((bF & 1) == 0) {
                        if (iT % 6 != 0) {
                            throw new IOException(B.j.g(iT, "TYPE_SETTINGS length % 6 != 0: "));
                        }
                        A a3 = new A();
                        K2.b bVarA0 = E1.b.a0(E1.b.h0(0, iT), 6);
                        int i10 = bVarA0.f2462d;
                        int i11 = bVarA0.f2463e;
                        int i12 = bVarA0.f2464f;
                        if ((i12 > 0 && i10 <= i11) || (i12 < 0 && i11 <= i10)) {
                            while (true) {
                                D d5 = this.f9685d;
                                short sU = d5.u();
                                byte[] bArr = i3.b.f8574a;
                                int i13 = sU & 65535;
                                iJ = d5.j();
                                if (i13 != 2) {
                                    if (i13 == 3) {
                                        i13 = 4;
                                    } else if (i13 == 4) {
                                        if (iJ < 0) {
                                            throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                        }
                                        i13 = 7;
                                    } else if (i13 == 5 && (iJ < 16384 || iJ > 16777215)) {
                                    }
                                } else if (iJ != 0 && iJ != 1) {
                                    throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                                }
                                a3.c(i13, iJ);
                                if (i10 != i11) {
                                    i10 += i12;
                                }
                            }
                            throw new IOException(B.j.g(iJ, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "));
                        }
                        o oVar2 = (o) y3.f4393f;
                        oVar2.f9654k.c(new j(B.j.n(new StringBuilder(), oVar2.f9649f, " applyAndAckSettings"), y3, a3, 2), 0L);
                    } else if (iT != 0) {
                        throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
                    }
                    return true;
                case 5:
                    j(y3, iT, i7, i8);
                    return true;
                case 6:
                    if (iT != 8) {
                        throw new IOException(B.j.g(iT, "TYPE_PING length != 8: "));
                    }
                    if (i8 != 0) {
                        throw new IOException("TYPE_PING streamId != 0");
                    }
                    int iJ4 = this.f9685d.j();
                    int iJ5 = this.f9685d.j();
                    if ((bF & 1) != 0) {
                        o oVar3 = (o) y3.f4393f;
                        synchronized (oVar3) {
                            try {
                                if (iJ4 == 1) {
                                    oVar3.f9658o++;
                                } else if (iJ4 == 2) {
                                    oVar3.f9660q++;
                                } else if (iJ4 == 3) {
                                    oVar3.notifyAll();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } else {
                        ((o) y3.f4393f).f9654k.c(new k(B.j.n(new StringBuilder(), ((o) y3.f4393f).f9649f, " ping"), (o) y3.f4393f, iJ4, iJ5, 0), 0L);
                    }
                    return true;
                case 7:
                    if (iT < 8) {
                        throw new IOException(B.j.g(iT, "TYPE_GOAWAY length < 8: "));
                    }
                    if (i8 != 0) {
                        throw new IOException("TYPE_GOAWAY streamId != 0");
                    }
                    int iJ6 = this.f9685d.j();
                    int iJ7 = this.f9685d.j();
                    int i14 = iT - 8;
                    int[] iArrC2 = AbstractC0649j.c(14);
                    int length2 = iArrC2.length;
                    int i15 = 0;
                    while (true) {
                        if (i15 < length2) {
                            i5 = iArrC2[i15];
                            if (AbstractC0649j.b(i5) != iJ7) {
                                i15++;
                            }
                        } else {
                            i5 = 0;
                        }
                    }
                    if (i5 == 0) {
                        throw new IOException(B.j.g(iJ7, "TYPE_GOAWAY unexpected error code: "));
                    }
                    C0837k c0837kI = C0837k.f11490g;
                    if (i14 > 0) {
                        c0837kI = this.f9685d.i(i14);
                    }
                    E2.l.e("debugData", c0837kI);
                    c0837kI.c();
                    o oVar4 = (o) y3.f4393f;
                    synchronized (oVar4) {
                        array = oVar4.f9648e.values().toArray(new w[0]);
                        oVar4.f9652i = true;
                    }
                    w[] wVarArr = (w[]) array;
                    int length3 = wVarArr.length;
                    while (i6 < length3) {
                        w wVar = wVarArr[i6];
                        if (wVar.f9699a > iJ6 && wVar.g()) {
                            wVar.j(8);
                            ((o) y3.f4393f).f(wVar.f9699a);
                        }
                        i6++;
                    }
                    return true;
                case 8:
                    if (iT != 4) {
                        throw new IOException(B.j.g(iT, "TYPE_WINDOW_UPDATE length !=4: "));
                    }
                    long j4 = ((long) this.f9685d.j()) & 2147483647L;
                    if (j4 == 0) {
                        throw new IOException("windowSizeIncrement was 0");
                    }
                    if (i8 != 0) {
                        w wVarC = ((o) y3.f4393f).c(i8);
                        if (wVarC != null) {
                            synchronized (wVarC) {
                                wVarC.f9704f += j4;
                                if (j4 > 0) {
                                    wVarC.notifyAll();
                                }
                            }
                        }
                        break;
                    } else {
                        o oVar5 = (o) y3.f4393f;
                        synchronized (oVar5) {
                            oVar5.f9667x += j4;
                            oVar5.notifyAll();
                        }
                    }
                    return true;
                default:
                    this.f9685d.G(iT);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    public final void c(Y1 y3, int i4, int i5, int i6) throws IOException {
        int i7;
        w wVar;
        boolean z3;
        boolean z4;
        if (i6 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
        }
        boolean z5 = (i5 & 1) != 0;
        if ((i5 & 32) != 0) {
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        if ((i5 & 8) != 0) {
            byte bF = this.f9685d.f();
            byte[] bArr = i3.b.f8574a;
            i7 = bF & 255;
        } else {
            i7 = 0;
        }
        int iA = q.a(i4, i5, i7);
        D d4 = this.f9685d;
        y3.getClass();
        E2.l.e("source", d4);
        ((o) y3.f4393f).getClass();
        long j4 = 0;
        if (i6 != 0 && (i6 & 1) == 0) {
            o oVar = (o) y3.f4393f;
            oVar.getClass();
            C0834h c0834h = new C0834h();
            long j5 = iA;
            d4.C(j5);
            d4.m(c0834h, j5);
            oVar.f9655l.c(new l(oVar.f9649f + '[' + i6 + "] onData", oVar, i6, c0834h, iA, z5), 0L);
        } else {
            w wVarC = ((o) y3.f4393f).c(i6);
            if (wVarC == null) {
                ((o) y3.f4393f).n(i6, 2);
                long j6 = iA;
                ((o) y3.f4393f).j(j6);
                d4.G(j6);
            } else {
                byte[] bArr2 = i3.b.f8574a;
                u uVar = wVarC.f9707i;
                long j7 = iA;
                uVar.getClass();
                long j8 = j7;
                while (true) {
                    if (j8 <= j4) {
                        wVar = wVarC;
                        byte[] bArr3 = i3.b.f8574a;
                        uVar.f9697i.f9700b.j(j7);
                        break;
                    }
                    synchronized (uVar.f9697i) {
                        z3 = uVar.f9693e;
                        wVar = wVarC;
                        z4 = uVar.f9695g.f11489e + j8 > uVar.f9692d;
                    }
                    if (z4) {
                        d4.G(j8);
                        uVar.f9697i.e(4);
                        break;
                    }
                    if (z3) {
                        d4.G(j8);
                        break;
                    }
                    long jM = d4.m(uVar.f9694f, j8);
                    if (jM == -1) {
                        throw new EOFException();
                    }
                    j8 -= jM;
                    w wVar2 = uVar.f9697i;
                    synchronized (wVar2) {
                        try {
                            if (uVar.f9696h) {
                                C0834h c0834h2 = uVar.f9694f;
                                c0834h2.S(c0834h2.f11489e);
                                j4 = 0;
                            } else {
                                C0834h c0834h3 = uVar.f9695g;
                                j4 = 0;
                                boolean z6 = c0834h3.f11489e == 0;
                                c0834h3.X(uVar.f9694f);
                                if (z6) {
                                    wVar2.notifyAll();
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    wVarC = wVar;
                }
                if (z5) {
                    wVar.i(i3.b.f8575b, true);
                }
            }
        }
        this.f9685d.G(i7);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f9685d.close();
    }

    public final List f(int i4, int i5, int i6, int i7) throws IOException {
        r rVar = this.f9686e;
        rVar.f9682h = i4;
        rVar.f9679e = i4;
        rVar.f9683i = i5;
        rVar.f9680f = i6;
        rVar.f9681g = i7;
        while (true) {
            c cVar = this.f9687f;
            D d4 = cVar.f9600c;
            boolean zB = d4.b();
            ArrayList arrayList = cVar.f9599b;
            if (zB) {
                List listY = p067r2.l.Y(arrayList);
                arrayList.clear();
                return listY;
            }
            byte bF = d4.f();
            byte[] bArr = i3.b.f8574a;
            int i8 = bF & 255;
            if (i8 == 128) {
                throw new IOException("index == 0");
            }
            if ((bF & 128) == 128) {
                int iE = cVar.e(i8, 127);
                int i9 = iE - 1;
                if (i9 >= 0) {
                    C0669b[] c0669bArr = e.f9614a;
                    if (i9 <= c0669bArr.length - 1) {
                        arrayList.add(c0669bArr[i9]);
                    }
                }
                int length = cVar.f9602e + 1 + (i9 - e.f9614a.length);
                if (length >= 0) {
                    C0669b[] c0669bArr2 = cVar.f9601d;
                    if (length < c0669bArr2.length) {
                        C0669b c0669b = c0669bArr2[length];
                        E2.l.b(c0669b);
                        arrayList.add(c0669b);
                    }
                }
                throw new IOException(B.j.g(iE, "Header index too large "));
            }
            if (i8 == 64) {
                C0669b[] c0669bArr3 = e.f9614a;
                C0837k c0837kD = cVar.d();
                e.a(c0837kD);
                cVar.c(new C0669b(c0837kD, cVar.d()));
            } else if ((bF & 64) == 64) {
                cVar.c(new C0669b(cVar.b(cVar.e(i8, 63) - 1), cVar.d()));
            } else if ((bF & 32) == 32) {
                int iE2 = cVar.e(i8, 31);
                cVar.f9598a = iE2;
                if (iE2 < 0 || iE2 > 4096) {
                    throw new IOException("Invalid dynamic table size update " + cVar.f9598a);
                }
                int i10 = cVar.f9604g;
                if (iE2 < i10) {
                    if (iE2 == 0) {
                        C0669b[] c0669bArr4 = cVar.f9601d;
                        p067r2.k.F(c0669bArr4, 0, c0669bArr4.length);
                        cVar.f9602e = cVar.f9601d.length - 1;
                        cVar.f9603f = 0;
                        cVar.f9604g = 0;
                    } else {
                        cVar.a(i10 - iE2);
                    }
                }
            } else if (i8 == 16 || i8 == 0) {
                C0669b[] c0669bArr5 = e.f9614a;
                C0837k c0837kD2 = cVar.d();
                e.a(c0837kD2);
                arrayList.add(new C0669b(c0837kD2, cVar.d()));
            } else {
                arrayList.add(new C0669b(cVar.b(cVar.e(i8, 15) - 1), cVar.d()));
            }
        }
    }

    public final void i(Y1 y3, int i4, int i5, int i6) throws IOException {
        int i7;
        int i8 = 1;
        if (i6 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        boolean z3 = false;
        boolean z4 = (i5 & 1) != 0;
        if ((i5 & 8) != 0) {
            byte bF = this.f9685d.f();
            byte[] bArr = i3.b.f8574a;
            i7 = bF & 255;
        } else {
            i7 = 0;
        }
        if ((i5 & 32) != 0) {
            D d4 = this.f9685d;
            d4.j();
            d4.f();
            byte[] bArr2 = i3.b.f8574a;
            y3.getClass();
            i4 -= 5;
        }
        List listF = f(q.a(i4, i5, i7), i7, i5, i6);
        y3.getClass();
        ((o) y3.f4393f).getClass();
        if (i6 != 0 && (i6 & 1) == 0) {
            z3 = true;
        }
        if (z3) {
            o oVar = (o) y3.f4393f;
            oVar.getClass();
            oVar.f9655l.c(new m(oVar.f9649f + '[' + i6 + "] onHeaders", oVar, i6, listF, z4), 0L);
            return;
        }
        o oVar2 = (o) y3.f4393f;
        synchronized (oVar2) {
            w wVarC = oVar2.c(i6);
            if (wVarC != null) {
                wVarC.i(i3.b.v(listF), z4);
                return;
            }
            if (oVar2.f9652i) {
                return;
            }
            if (i6 <= oVar2.f9650g) {
                return;
            }
            if (i6 % 2 == oVar2.f9651h % 2) {
                return;
            }
            w wVar = new w(i6, oVar2, false, z4, i3.b.v(listF));
            oVar2.f9650g = i6;
            oVar2.f9648e.put(Integer.valueOf(i6), wVar);
            oVar2.f9653j.e().c(new j(oVar2.f9649f + '[' + i6 + "] onStream", oVar2, wVar, i8), 0L);
        }
    }

    public final void j(Y1 y3, int i4, int i5, int i6) throws IOException {
        int i7;
        if (i6 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        if ((i5 & 8) != 0) {
            byte bF = this.f9685d.f();
            byte[] bArr = i3.b.f8574a;
            i7 = bF & 255;
        } else {
            i7 = 0;
        }
        int iJ = this.f9685d.j() & Log.LOG_LEVEL_OFF;
        List listF = f(q.a(i4 - 4, i5, i7), i7, i5, i6);
        y3.getClass();
        o oVar = (o) y3.f4393f;
        oVar.getClass();
        synchronized (oVar) {
            if (oVar.f9646B.contains(Integer.valueOf(iJ))) {
                oVar.n(iJ, 2);
                return;
            }
            oVar.f9646B.add(Integer.valueOf(iJ));
            oVar.f9655l.c(new m(oVar.f9649f + '[' + iJ + "] onRequest", oVar, iJ, listF), 0L);
        }
    }
}
