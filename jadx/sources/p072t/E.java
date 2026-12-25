package p072t;

import B0.n;
import B1.c;
import E2.l;
import P0.a;
import p041l.C0634i;
import p053o.AbstractC0649j;
import p054o0.C0667c;
import p069s0.G;
import p069s0.Q;

/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f10745e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f10746f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public E(int i4, K k4, long j4, int i5, int i6, int i7) {
        this.f10741a = i4;
        this.f10746f = k4;
        this.f10745e = j4;
        this.f10742b = i5;
        this.f10743c = i6;
        this.f10744d = i7;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x003f  */
    public D a(C0667c c0667c, boolean z3, int i4, int i5, int i6, int i7) {
        D d4;
        G g4;
        C0634i c0634i;
        Q q4;
        if (!c0667c.f9450b) {
            return null;
        }
        K k4 = (K) this.f10746f;
        k4.getClass();
        int iB = AbstractC0649j.b(2);
        boolean z4 = true;
        if (iB == 0 || iB == 1) {
            d4 = null;
        } else {
            if (iB != 2 && iB != 3) {
                throw new c();
            }
            if (z3) {
                g4 = k4.f10766c;
                c0634i = k4.f10770g;
                q4 = k4.f10767d;
            } else {
                g4 = (i4 < k4.f10764a - 1 || i5 < k4.f10765b) ? null : k4.f10768e;
                c0634i = k4.f10771h;
                q4 = k4.f10769f;
            }
            if (g4 == null) {
                d4 = null;
            } else {
                l.b(c0634i);
                d4 = new D(g4, q4, c0634i.f8752a);
            }
        }
        if (d4 == null) {
            return null;
        }
        if (i4 < 0 || (i7 != 0 && (i6 - ((int) (d4.f10739c >> 32)) < 0 || i7 >= this.f10741a))) {
            z4 = false;
        }
        d4.f10740d = z4;
        return d4;
    }

    public C0667c b(boolean z3, int i4, long j4, C0634i c0634i, int i5, int i6, int i7, boolean z4, boolean z5) {
        long j5;
        long j6;
        int i8 = i6 + i7;
        if (c0634i == null) {
            return new C0667c(true, true);
        }
        K k4 = (K) this.f10746f;
        k4.getClass();
        if (i5 < this.f10742b) {
            long j7 = c0634i.f8752a;
            if (((int) (j4 & 4294967295L)) - ((int) (j7 & 4294967295L)) >= 0) {
                int i9 = this.f10743c;
                int i10 = this.f10744d;
                long j8 = this.f10745e;
                int i11 = this.f10741a;
                if (i4 != 0) {
                    if (i4 >= i11) {
                        j5 = j8;
                    } else {
                        j5 = j8;
                        j6 = ((int) (j4 >> 32)) - ((int) (j7 >> 32)) >= 0 ? 4294967295L : 4294967295L;
                    }
                    return z4 ? new C0667c(true, true) : new C0667c(true, b(z3, 0, C0634i.a(a.h(j5), (((int) (j4 & 4294967295L)) - i10) - i7), new C0634i(C0634i.a(((int) (j7 >> 32)) - i9, (int) (4294967295L & j7))), i5 + 1, i8, 0, true, false).f9450b);
                }
                j5 = j8;
                int i12 = (int) (j7 & j6);
                int iMax = Math.max(i7, i12) + i6;
                C0634i c0634iA = z5 ? null : k4.a(i5, iMax, z3);
                if (c0634iA == null || (i4 + 1 < i11 && ((((int) (j4 >> 32)) - ((int) (j7 >> 32))) - i9) - ((int) (c0634iA.f8752a >> 32)) >= 0)) {
                    return new C0667c(false, false);
                }
                if (z5) {
                    return new C0667c(true, true);
                }
                boolean z6 = b(false, 0, C0634i.a(a.h(j5), (((int) (j4 & 4294967295L)) - i10) - Math.max(i7, i12)), c0634iA, i5 + 1, iMax, 0, true, true).f9450b;
                return new C0667c(z6, z6);
            }
        }
        return new C0667c(true, true);
    }

    public E(n nVar, int i4, int i5, int i6, int i7, long j4) {
        this.f10746f = nVar;
        this.f10741a = i4;
        this.f10742b = i5;
        this.f10743c = i6;
        this.f10744d = i7;
        this.f10745e = j4;
    }
}
