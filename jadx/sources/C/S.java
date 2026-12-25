package C;

import androidx.lifecycle.C0427v;
import androidx.lifecycle.EnumC0421o;

/* JADX INFO: loaded from: classes.dex */
public final class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f405d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public S(p008c.l lVar) {
        this.f402a = 2;
        this.f404c = lVar;
        this.f405d = new p088x1.e();
    }

    public static final void a(S s3) {
        ((p041l.A) s3.f404c).a();
        int i4 = 0;
        s3.f403b = false;
        L.d dVar = (L.d) s3.f405d;
        int i5 = dVar.f2478f;
        if (i5 > 0) {
            Object[] objArr = dVar.f2476d;
            do {
                ((D2.a) objArr[i4]).a();
                i4++;
            } while (i4 < i5);
        }
        dVar.h();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0060 A[LOOP:0: B:5:0x000f->B:19:0x0060, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x0063 A[SYNTHETIC] */
    public static final void b(S s3) {
        p041l.A a3 = (p041l.A) s3.f404c;
        Object[] objArr = a3.f8696b;
        long[] jArr = a3.f8695a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i4 = 0;
            while (true) {
                long j4 = jArr[i4];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((255 & j4) < 128) {
                            p001a0.t tVar = (p001a0.t) objArr[(i4 << 3) + i6];
                            tVar.getClass();
                            p001a0.s sVar = (p001a0.s) ((p041l.A) p001a0.d.F(tVar).f404c).e(tVar);
                            if (sVar == null) {
                                p013d1.r.s("committing a node that was not updated in the current transaction");
                                throw null;
                            }
                            tVar.f5596s = sVar;
                        }
                        j4 >>= 8;
                    }
                    if (i5 == 8) {
                        if (i4 != length) {
                            i4++;
                        }
                    }
                } else if (i4 != length) {
                    i4++;
                }
            }
        }
        a3.a();
        s3.f403b = false;
        ((L.d) s3.f405d).h();
    }

    public int c() {
        C0031o c0031o = (C0031o) this.f405d;
        int i4 = c0031o.f514b;
        int i5 = c0031o.f515c;
        if (i4 < i5) {
            return 2;
        }
        return i4 > i5 ? 1 : 3;
    }

    public void d() {
        p008c.l lVar = (p008c.l) this.f404c;
        C0427v c0427v = lVar.f7146d;
        if (c0427v.f6258g != EnumC0421o.f6248e) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        c0427v.a(new p088x1.b(0, lVar));
        p088x1.e eVar = (p088x1.e) this.f405d;
        eVar.getClass();
        if (eVar.f12242b) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        c0427v.a(new p008c.d(2, eVar));
        eVar.f12242b = true;
        this.f403b = true;
    }

    public String toString() {
        String str;
        switch (this.f402a) {
            case 0:
                StringBuilder sb = new StringBuilder("SingleSelectionLayout(isStartHandle=");
                sb.append(this.f403b);
                sb.append(", crossed=");
                int iC = c();
                if (iC == 1) {
                    str = "CROSSED";
                } else if (iC != 2) {
                    str = iC != 3 ? "null" : "COLLAPSED";
                } else {
                    str = "NOT_CROSSED";
                }
                sb.append(str);
                sb.append(", info=\n\t");
                sb.append((C0031o) this.f405d);
                sb.append(')');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public S() {
        this.f402a = 1;
        long[] jArr = p041l.G.f8722a;
        this.f404c = new p041l.A();
        this.f405d = new L.d(new D2.a[16]);
    }

    public S(boolean z3, C0033q c0033q, C0031o c0031o) {
        this.f402a = 0;
        this.f403b = z3;
        this.f404c = c0033q;
        this.f405d = c0031o;
    }
}
