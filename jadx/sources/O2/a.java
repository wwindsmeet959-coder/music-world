package O2;

import E2.l;
import N2.o;
import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.upstream.CmcdData;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Comparable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f2736e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f2737f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f2738g = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f2739d;

    static {
        int i4 = b.f2740a;
        f2736e = android.support.v4.media.session.b.G(4611686018427387903L);
        f2737f = android.support.v4.media.session.b.G(-4611686018427387903L);
    }

    public static final long a(long j4, long j5) {
        long j6 = PlaybackException.CUSTOM_ERROR_CODE_BASE;
        long j7 = j5 / j6;
        long j8 = j4 + j7;
        if (-4611686018426L > j8 || j8 >= 4611686018427L) {
            return android.support.v4.media.session.b.G(E1.b.D(j8, -4611686018427387903L, 4611686018427387903L));
        }
        long j9 = ((j8 * j6) + (j5 - (j7 * j6))) << 1;
        int i4 = b.f2740a;
        return j9;
    }

    public static final void b(StringBuilder sb, int i4, int i5, int i6, String str, boolean z3) {
        sb.append(i4);
        if (i5 != 0) {
            sb.append('.');
            String strL0 = o.L0(i6, String.valueOf(i5));
            int i7 = -1;
            int length = strL0.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i8 = length - 1;
                    if (strL0.charAt(length) != '0') {
                        i7 = length;
                        break;
                    } else if (i8 < 0) {
                        break;
                    } else {
                        length = i8;
                    }
                }
            }
            int i9 = i7 + 1;
            if (z3 || i9 >= 3) {
                sb.append((CharSequence) strL0, 0, ((i7 + 3) / 3) * 3);
            } else {
                sb.append((CharSequence) strL0, 0, i9);
            }
        }
        sb.append(str);
    }

    public static final int c(long j4) {
        if (d(j4)) {
            return 0;
        }
        return (int) ((((int) j4) & 1) == 1 ? ((j4 >> 1) % ((long) 1000)) * ((long) PlaybackException.CUSTOM_ERROR_CODE_BASE) : (j4 >> 1) % ((long) 1000000000));
    }

    public static final boolean d(long j4) {
        return j4 == f2736e || j4 == f2737f;
    }

    public static final long e(long j4, long j5) {
        if (d(j4)) {
            if (!d(j5) || (j5 ^ j4) >= 0) {
                return j4;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (d(j5)) {
            return j5;
        }
        int i4 = ((int) j4) & 1;
        if (i4 != (((int) j5) & 1)) {
            return i4 == 1 ? a(j4 >> 1, j5 >> 1) : a(j5 >> 1, j4 >> 1);
        }
        long j6 = (j4 >> 1) + (j5 >> 1);
        if (i4 != 0) {
            return android.support.v4.media.session.b.H(j6);
        }
        if (-4611686018426999999L > j6 || j6 >= 4611686018427000000L) {
            return android.support.v4.media.session.b.G(j6 / ((long) PlaybackException.CUSTOM_ERROR_CODE_BASE));
        }
        long j7 = j6 << 1;
        int i5 = b.f2740a;
        return j7;
    }

    public static final long f(long j4, c cVar) {
        l.e("unit", cVar);
        if (j4 == f2736e) {
            return Long.MAX_VALUE;
        }
        if (j4 == f2737f) {
            return Long.MIN_VALUE;
        }
        long j5 = j4 >> 1;
        c cVar2 = (((int) j4) & 1) == 0 ? c.NANOSECONDS : c.MILLISECONDS;
        l.e("sourceUnit", cVar2);
        return cVar.f2748d.convert(j5, cVar2.f2748d);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j4 = ((a) obj).f2739d;
        long j5 = this.f2739d;
        long j6 = j5 ^ j4;
        int i4 = 1;
        if (j6 >= 0 && (((int) j6) & 1) != 0) {
            int i5 = (((int) j5) & 1) - (((int) j4) & 1);
            return j5 < 0 ? -i5 : i5;
        }
        if (j5 < j4) {
            i4 = -1;
        } else if (j5 == j4) {
            i4 = 0;
        }
        return i4;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f2739d == ((a) obj).f2739d;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f2739d);
    }

    public final String toString() {
        int i4;
        StringBuilder sb;
        long j4 = this.f2739d;
        if (j4 == 0) {
            return "0s";
        }
        if (j4 == f2736e) {
            return "Infinity";
        }
        if (j4 == f2737f) {
            return "-Infinity";
        }
        boolean z3 = j4 < 0;
        StringBuilder sb2 = new StringBuilder();
        if (z3) {
            sb2.append('-');
        }
        if (j4 < 0) {
            j4 = ((long) (((int) j4) & 1)) + ((-(j4 >> 1)) << 1);
            int i5 = b.f2740a;
        }
        long jF = f(j4, c.DAYS);
        int iF = d(j4) ? 0 : (int) (f(j4, c.HOURS) % ((long) 24));
        int iF2 = d(j4) ? 0 : (int) (f(j4, c.MINUTES) % ((long) 60));
        int iF3 = d(j4) ? 0 : (int) (f(j4, c.SECONDS) % ((long) 60));
        int iC = c(j4);
        boolean z4 = jF != 0;
        boolean z5 = iF != 0;
        boolean z6 = iF2 != 0;
        boolean z7 = (iF3 == 0 && iC == 0) ? false : true;
        if (z4) {
            sb2.append(jF);
            sb2.append('d');
            i4 = 1;
        } else {
            i4 = 0;
        }
        if (z5 || (z4 && (z6 || z7))) {
            int i6 = i4 + 1;
            if (i4 > 0) {
                sb2.append(' ');
            }
            sb2.append(iF);
            sb2.append('h');
            i4 = i6;
        }
        if (z6 || (z7 && (z5 || z4))) {
            int i7 = i4 + 1;
            if (i4 > 0) {
                sb2.append(' ');
            }
            sb2.append(iF2);
            sb2.append('m');
            i4 = i7;
        }
        if (z7) {
            int i8 = i4 + 1;
            if (i4 > 0) {
                sb2.append(' ');
            }
            if (iF3 != 0 || z4 || z5 || z6) {
                sb = sb2;
                b(sb, iF3, iC, 9, CmcdData.Factory.STREAMING_FORMAT_SS, false);
            } else if (iC >= 1000000) {
                sb = sb2;
                b(sb2, iC / PlaybackException.CUSTOM_ERROR_CODE_BASE, iC % PlaybackException.CUSTOM_ERROR_CODE_BASE, 6, "ms", false);
            } else {
                sb = sb2;
                if (iC >= 1000) {
                    b(sb, iC / 1000, iC % 1000, 3, "us", false);
                } else {
                    sb.append(iC);
                    sb.append("ns");
                }
            }
            i4 = i8;
        } else {
            sb = sb2;
        }
        if (z3 && i4 > 1) {
            sb.insert(1, '(').append(')');
        }
        String string = sb.toString();
        l.d("toString(...)", string);
        return string;
    }
}
