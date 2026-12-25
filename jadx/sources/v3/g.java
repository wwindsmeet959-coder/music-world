package v3;

import E2.l;
import java.util.ArrayList;
import u3.z;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f12143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f12144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f12145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f12146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f12147e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f12148f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f12149g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f12150h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f12151i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f12152j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Long f12153k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Long f12154l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Long f12155m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Integer f12156n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Integer f12157o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Integer f12158p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ArrayList f12159q;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public g(z zVar, boolean z3, String str, long j4, long j5, long j6, int i4, long j7, int i5, int i6, Long l4, Long l5, Long l6, Integer num, Integer num2, Integer num3) {
        l.e("canonicalPath", zVar);
        l.e("comment", str);
        this.f12143a = zVar;
        this.f12144b = z3;
        this.f12145c = str;
        this.f12146d = j4;
        this.f12147e = j5;
        this.f12148f = j6;
        this.f12149g = i4;
        this.f12150h = j7;
        this.f12151i = i5;
        this.f12152j = i6;
        this.f12153k = l4;
        this.f12154l = l5;
        this.f12155m = l6;
        this.f12156n = num;
        this.f12157o = num2;
        this.f12158p = num3;
        this.f12159q = new ArrayList();
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0070: CONSTRUCTOR 
      (r24v0 u3.z)
      (r25v0 boolean)
      (wrap java.lang.String:?: TERNARY null = ((wrap int:0x0002: ARITH (r41v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? ("") : (r26v0 java.lang.String))
      (wrap long:?: TERNARY null = ((wrap int:0x000c: ARITH (r41v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (-1 long) : (r27v0 long))
      (wrap long:?: TERNARY null = ((wrap int:0x0016: ARITH (r41v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? (-1 long) : (r29v0 long))
      (wrap long:?: TERNARY null = ((wrap int:0x001e: ARITH (r41v0 int) & (32 int) A[WRAPPED]) != (0 int)) ? (-1 long) : (r31v0 long))
      (wrap int:?: TERNARY null = ((wrap int:0x0026: ARITH (r41v0 int) & (64 int) A[WRAPPED]) != (0 int)) ? (-1 int) : (r33v0 int))
      (wrap long:?: TERNARY null = ((wrap int:0x002f: ARITH (r41v0 int) & (128 int) A[WRAPPED]) != (0 int)) ? (-1 long) : (r34v0 long))
      (wrap int:?: TERNARY null = ((wrap int:0x0037: ARITH (r41v0 int) & (256 int) A[WRAPPED]) != (0 int)) ? (-1 int) : (r36v0 int))
      (wrap int:?: TERNARY null = ((wrap int:0x003f: ARITH (r41v0 int) & (512 int) A[WRAPPED]) != (0 int)) ? (-1 int) : (r37v0 int))
      (wrap java.lang.Long:?: TERNARY null = ((wrap int:0x0048: ARITH (r41v0 int) & (1024 int) A[WRAPPED]) != (0 int)) ? (null java.lang.Long) : (r38v0 java.lang.Long))
      (wrap java.lang.Long:?: TERNARY null = ((wrap int:0x0052: ARITH (r41v0 int) & (2048 int) A[WRAPPED]) != (0 int)) ? (null java.lang.Long) : (r39v0 java.lang.Long))
      (wrap java.lang.Long:?: TERNARY null = ((wrap int:0x005b: ARITH (r41v0 int) & (4096 int) A[WRAPPED]) != (0 int)) ? (null java.lang.Long) : (r40v0 java.lang.Long))
      (null java.lang.Integer)
      (null java.lang.Integer)
      (null java.lang.Integer)
     A[MD:(u3.z, boolean, java.lang.String, long, long, long, int, long, int, int, java.lang.Long, java.lang.Long, java.lang.Long, java.lang.Integer, java.lang.Integer, java.lang.Integer):void (m)] (LINE:20) call: v3.g.<init>(u3.z, boolean, java.lang.String, long, long, long, int, long, int, int, java.lang.Long, java.lang.Long, java.lang.Long, java.lang.Integer, java.lang.Integer, java.lang.Integer):void type: THIS */
    public /* synthetic */ g(z zVar, boolean z3, String str, long j4, long j5, long j6, int i4, long j7, int i5, int i6, Long l4, Long l5, Long l6, int i7) {
        this(zVar, z3, (i7 & 4) != 0 ? "" : str, (i7 & 8) != 0 ? -1L : j4, (i7 & 16) != 0 ? -1L : j5, (i7 & 32) != 0 ? -1L : j6, (i7 & 64) != 0 ? -1 : i4, (i7 & 128) != 0 ? -1L : j7, (i7 & 256) != 0 ? -1 : i5, (i7 & 512) != 0 ? -1 : i6, (i7 & 1024) != 0 ? null : l4, (i7 & 2048) != 0 ? null : l5, (i7 & 4096) != 0 ? null : l6, null, null, null);
    }
}
