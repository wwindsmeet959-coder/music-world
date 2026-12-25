package p076u;

import P0.k;
import V.c;
import V.h;
import android.support.v4.media.session.b;
import androidx.compose.foundation.lazy.layout.a;
import java.util.List;
import p069s0.P;
import p069s0.Q;
import p069s0.S;
import p069s0.T;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f11055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f11056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f11057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f11058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f11059f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f11060g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f11061h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f11062i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f11063j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f11064k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final a f11065l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f11066m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f11067n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f11068o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f11069p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f11070q = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int[] f11071r;

    public p(int i4, List list, boolean z3, c cVar, h hVar, k kVar, boolean z4, int i5, int i6, int i7, long j4, Object obj, Object obj2, a aVar, long j5) {
        this.f11054a = i4;
        this.f11055b = list;
        this.f11056c = z3;
        this.f11057d = cVar;
        this.f11058e = hVar;
        this.f11059f = kVar;
        this.f11060g = z4;
        this.f11061h = i7;
        this.f11062i = j4;
        this.f11063j = obj;
        this.f11064k = obj2;
        this.f11065l = aVar;
        int size = list.size();
        int i8 = 0;
        int iMax = 0;
        for (int i9 = 0; i9 < size; i9++) {
            Q q4 = (Q) list.get(i9);
            boolean z5 = this.f11056c;
            i8 += z5 ? q4.f10625e : q4.f10624d;
            iMax = Math.max(iMax, !z5 ? q4.f10625e : q4.f10624d);
        }
        this.f11067n = i8;
        int i10 = i8 + this.f11061h;
        this.f11068o = i10 >= 0 ? i10 : 0;
        this.f11069p = iMax;
        this.f11071r = new int[this.f11055b.size() * 2];
    }

    public final long a(int i4) {
        int i5 = i4 * 2;
        int[] iArr = this.f11071r;
        return b.d(iArr[i5], iArr[i5 + 1]);
    }

    public final void b(P p4) {
        if (this.f11070q == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("position() should be called first");
        }
        List list = this.f11055b;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            Q q4 = (Q) list.get(i4);
            boolean z3 = this.f11056c;
            if (z3) {
                int i5 = q4.f10625e;
            } else {
                int i6 = q4.f10624d;
            }
            long jA = a(i4);
            p046m0.a.k(this.f11065l.f5773a.e(this.f11063j));
            if (this.f11060g) {
                jA = b.d(z3 ? (int) (jA >> 32) : (this.f11070q - ((int) (jA >> 32))) - (z3 ? q4.f10625e : q4.f10624d), z3 ? (this.f11070q - ((int) (jA & 4294967295L))) - (z3 ? q4.f10625e : q4.f10624d) : (int) (jA & 4294967295L));
            }
            long jC = P0.h.c(jA, this.f11062i);
            S s3 = S.f10629f;
            if (z3) {
                int i7 = T.f10633b;
                p4.getClass();
                P.a(p4, q4);
                q4.q0(P0.h.c(jC, q4.f10628h), 0.0f, s3);
            } else {
                int i8 = T.f10633b;
                if (p4.b() == k.f2771d || p4.c() == 0) {
                    P.a(p4, q4);
                    q4.q0(P0.h.c(jC, q4.f10628h), 0.0f, s3);
                } else {
                    long jD = b.d((p4.c() - q4.f10624d) - ((int) (jC >> 32)), (int) (jC & 4294967295L));
                    P.a(p4, q4);
                    q4.q0(P0.h.c(jD, q4.f10628h), 0.0f, s3);
                }
            }
        }
    }

    public final void c(int i4, int i5, int i6) {
        int i7;
        this.f11066m = i4;
        boolean z3 = this.f11056c;
        this.f11070q = z3 ? i6 : i5;
        List list = this.f11055b;
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            Q q4 = (Q) list.get(i8);
            int i9 = i8 * 2;
            int[] iArr = this.f11071r;
            if (z3) {
                c cVar = this.f11057d;
                if (cVar == null) {
                    throw new IllegalArgumentException("null horizontalAlignment when isVertical == true");
                }
                iArr[i9] = cVar.a(q4.f10624d, i5, this.f11059f);
                iArr[i9 + 1] = i4;
                i7 = q4.f10625e;
            } else {
                iArr[i9] = i4;
                int i10 = i9 + 1;
                h hVar = this.f11058e;
                if (hVar == null) {
                    throw new IllegalArgumentException("null verticalAlignment when isVertical == false");
                }
                iArr[i10] = hVar.a(q4.f10625e, i6);
                i7 = q4.f10624d;
            }
            i4 += i7;
        }
    }
}
