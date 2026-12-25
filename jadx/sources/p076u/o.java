package p076u;

import P0.b;
import V2.c;
import java.util.List;
import java.util.Map;
import p046m0.a;
import p065r.T;
import p067r2.l;
import p069s0.I;

/* JADX INFO: loaded from: classes.dex */
public final class o implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f11037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f11040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f11041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f11042f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f11043g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f11044h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f11045i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f11046j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f11047k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f11048l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f11049m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final T f11050n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f11051o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f11052p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ I f11053q;

    public o(p pVar, int i4, boolean z3, float f4, I i5, float f5, boolean z4, c cVar, b bVar, long j4, List list, int i6, int i7, int i8, T t4, int i9, int i10) {
        this.f11037a = pVar;
        this.f11038b = i4;
        this.f11039c = z3;
        this.f11040d = f4;
        this.f11041e = f5;
        this.f11042f = z4;
        this.f11043g = cVar;
        this.f11044h = bVar;
        this.f11045i = j4;
        this.f11046j = list;
        this.f11047k = i6;
        this.f11048l = i7;
        this.f11049m = i8;
        this.f11050n = t4;
        this.f11051o = i9;
        this.f11052p = i10;
        this.f11053q = i5;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    public final boolean a(int i4, boolean z3) {
        p pVar;
        int i5;
        if (this.f11042f) {
            return false;
        }
        ?? r0 = this.f11046j;
        if (r0.isEmpty() || (pVar = this.f11037a) == null || (i5 = this.f11038b - i4) < 0 || i5 >= pVar.f11068o) {
            return false;
        }
        p pVar2 = (p) l.H(r0);
        p pVar3 = (p) l.N(r0);
        pVar2.getClass();
        pVar3.getClass();
        int i6 = this.f11048l;
        int i7 = this.f11047k;
        if (i4 < 0) {
            if (Math.min((pVar2.f11066m + pVar2.f11068o) - i7, (pVar3.f11066m + pVar3.f11068o) - i6) <= (-i4)) {
                return false;
            }
        } else if (Math.min(i7 - pVar2.f11066m, i6 - pVar3.f11066m) <= i4) {
            return false;
        }
        this.f11038b -= i4;
        int size = r0.size();
        for (int i8 = 0; i8 < size; i8++) {
            p pVar4 = (p) r0.get(i8);
            pVar4.getClass();
            pVar4.f11066m += i4;
            int[] iArr = pVar4.f11071r;
            int length = iArr.length;
            for (int i9 = 0; i9 < length; i9++) {
                boolean z4 = pVar4.f11056c;
                if ((z4 && i9 % 2 == 1) || (!z4 && i9 % 2 == 0)) {
                    iArr[i9] = iArr[i9] + i4;
                }
            }
            if (z3) {
                int size2 = pVar4.f11055b.size();
                for (int i10 = 0; i10 < size2; i10++) {
                    a.k(pVar4.f11065l.f5773a.e(pVar4.f11063j));
                }
            }
        }
        this.f11040d = i4;
        if (!this.f11039c && i4 > 0) {
            this.f11039c = true;
        }
        return true;
    }

    @Override // p069s0.I
    public final int d() {
        return this.f11053q.d();
    }

    @Override // p069s0.I
    public final int k() {
        return this.f11053q.k();
    }

    @Override // p069s0.I
    public final Map l() {
        return this.f11053q.l();
    }

    @Override // p069s0.I
    public final void m() {
        this.f11053q.m();
    }

    @Override // p069s0.I
    public final D2.c n() {
        return this.f11053q.n();
    }
}
