package o3;

import androidx.media3.common.util.Log;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Arrays;
import u3.C0834h;
import u3.C0837k;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0834h f9606b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f9608d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9612h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9613i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f9605a = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9607c = Log.LOG_LEVEL_OFF;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9609e = 4096;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0669b[] f9610f = new C0669b[8];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9611g = 7;

    public d(C0834h c0834h) {
        this.f9606b = c0834h;
    }

    public final void a(int i4) {
        int i5;
        if (i4 > 0) {
            int length = this.f9610f.length - 1;
            int i6 = 0;
            while (true) {
                i5 = this.f9611g;
                if (length < i5 || i4 <= 0) {
                    break;
                }
                C0669b c0669b = this.f9610f[length];
                E2.l.b(c0669b);
                i4 -= c0669b.f9597c;
                int i7 = this.f9613i;
                C0669b c0669b2 = this.f9610f[length];
                E2.l.b(c0669b2);
                this.f9613i = i7 - c0669b2.f9597c;
                this.f9612h--;
                i6++;
                length--;
            }
            C0669b[] c0669bArr = this.f9610f;
            int i8 = i5 + 1;
            System.arraycopy(c0669bArr, i8, c0669bArr, i8 + i6, this.f9612h);
            C0669b[] c0669bArr2 = this.f9610f;
            int i9 = this.f9611g + 1;
            Arrays.fill(c0669bArr2, i9, i9 + i6, (Object) null);
            this.f9611g += i6;
        }
    }

    public final void b(C0669b c0669b) {
        int i4 = this.f9609e;
        int i5 = c0669b.f9597c;
        if (i5 > i4) {
            C0669b[] c0669bArr = this.f9610f;
            p067r2.k.F(c0669bArr, 0, c0669bArr.length);
            this.f9611g = this.f9610f.length - 1;
            this.f9612h = 0;
            this.f9613i = 0;
            return;
        }
        a((this.f9613i + i5) - i4);
        int i6 = this.f9612h + 1;
        C0669b[] c0669bArr2 = this.f9610f;
        if (i6 > c0669bArr2.length) {
            C0669b[] c0669bArr3 = new C0669b[c0669bArr2.length * 2];
            System.arraycopy(c0669bArr2, 0, c0669bArr3, c0669bArr2.length, c0669bArr2.length);
            this.f9611g = this.f9610f.length - 1;
            this.f9610f = c0669bArr3;
        }
        int i7 = this.f9611g;
        this.f9611g = i7 - 1;
        this.f9610f[i7] = c0669b;
        this.f9612h++;
        this.f9613i += i5;
    }

    public final void c(C0837k c0837k) throws EOFException {
        E2.l.e("data", c0837k);
        C0834h c0834h = this.f9606b;
        if (this.f9605a) {
            int[] iArr = y.f9719a;
            int iC = c0837k.c();
            long j4 = 0;
            for (int i4 = 0; i4 < iC; i4++) {
                byte bH = c0837k.h(i4);
                byte[] bArr = i3.b.f8574a;
                j4 += (long) y.f9720b[bH & 255];
            }
            if (((int) ((j4 + ((long) 7)) >> 3)) < c0837k.c()) {
                C0834h c0834h2 = new C0834h();
                int[] iArr2 = y.f9719a;
                int iC2 = c0837k.c();
                long j5 = 0;
                int i5 = 0;
                for (int i6 = 0; i6 < iC2; i6++) {
                    byte bH2 = c0837k.h(i6);
                    byte[] bArr2 = i3.b.f8574a;
                    int i7 = bH2 & 255;
                    int i8 = y.f9719a[i7];
                    byte b4 = y.f9720b[i7];
                    j5 = (j5 << b4) | ((long) i8);
                    i5 += b4;
                    while (i5 >= 8) {
                        i5 -= 8;
                        c0834h2.Y((int) (j5 >> i5));
                    }
                }
                if (i5 > 0) {
                    c0834h2.Y((int) ((255 >>> i5) | (j5 << (8 - i5))));
                }
                C0837k c0837kA = c0834h2.A(c0834h2.f11489e);
                e(c0837kA.c(), 127, 128);
                c0834h.V(c0837kA);
                return;
            }
        }
        e(c0837k.c(), 127, 0);
        c0834h.V(c0837k);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    public final void d(ArrayList arrayList) throws EOFException {
        int length;
        int length2;
        if (this.f9608d) {
            int i4 = this.f9607c;
            if (i4 < this.f9609e) {
                e(i4, 31, 32);
            }
            this.f9608d = false;
            this.f9607c = Log.LOG_LEVEL_OFF;
            e(this.f9609e, 31, 32);
        }
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            C0669b c0669b = (C0669b) arrayList.get(i5);
            C0837k c0837kO = c0669b.f9595a.o();
            Integer num = (Integer) e.f9615b.get(c0837kO);
            C0837k c0837k = c0669b.f9596b;
            if (num != null) {
                int iIntValue = num.intValue();
                length2 = iIntValue + 1;
                if (2 > length2 || length2 >= 8) {
                    length = length2;
                    length2 = -1;
                } else {
                    C0669b[] c0669bArr = e.f9614a;
                    if (E2.l.a(c0669bArr[iIntValue].f9596b, c0837k)) {
                        length = length2;
                    } else if (E2.l.a(c0669bArr[length2].f9596b, c0837k)) {
                        length2 = iIntValue + 2;
                        length = length2;
                    } else {
                        length = length2;
                        length2 = -1;
                    }
                }
            } else {
                length = -1;
                length2 = -1;
            }
            if (length2 == -1) {
                int length3 = this.f9610f.length;
                for (int i6 = this.f9611g + 1; i6 < length3; i6++) {
                    C0669b c0669b2 = this.f9610f[i6];
                    E2.l.b(c0669b2);
                    if (E2.l.a(c0669b2.f9595a, c0837kO)) {
                        C0669b c0669b3 = this.f9610f[i6];
                        E2.l.b(c0669b3);
                        if (E2.l.a(c0669b3.f9596b, c0837k)) {
                            length2 = e.f9614a.length + (i6 - this.f9611g);
                            break;
                        } else if (length == -1) {
                            length = (i6 - this.f9611g) + e.f9614a.length;
                        }
                    }
                }
            }
            if (length2 != -1) {
                e(length2, 127, 128);
            } else if (length == -1) {
                this.f9606b.Y(64);
                c(c0837kO);
                c(c0837k);
                b(c0669b);
            } else {
                C0837k c0837k2 = C0669b.f9589d;
                c0837kO.getClass();
                E2.l.e("prefix", c0837k2);
                if (!c0837kO.k(0, c0837k2, c0837k2.c()) || E2.l.a(C0669b.f9594i, c0837kO)) {
                    e(length, 63, 64);
                    c(c0837k);
                    b(c0669b);
                } else {
                    e(length, 15, 0);
                    c(c0837k);
                }
            }
        }
    }

    public final void e(int i4, int i5, int i6) {
        C0834h c0834h = this.f9606b;
        if (i4 < i5) {
            c0834h.Y(i4 | i6);
            return;
        }
        c0834h.Y(i6 | i5);
        int i7 = i4 - i5;
        while (i7 >= 128) {
            c0834h.Y(128 | (i7 & 127));
            i7 >>>= 7;
        }
        c0834h.Y(i7);
    }
}
