package T;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: renamed from: T.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0186e extends C0185d {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0185d f3267o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f3268p;

    public C0186e(int i4, n nVar, D2.c cVar, D2.c cVar2, C0185d c0185d) {
        super(i4, nVar, cVar, cVar2);
        this.f3267o = c0185d;
        c0185d.k();
    }

    @Override // T.C0185d, T.i
    public final void c() {
        if (this.f3277c) {
            return;
        }
        super.c();
        if (this.f3268p) {
            return;
        }
        this.f3268p = true;
        this.f3267o.l();
    }

    @Override // T.C0185d
    public final u v() {
        C0185d c0185d = this.f3267o;
        if (c0185d.f3266m || c0185d.f3277c) {
            return new j();
        }
        p041l.D d4 = this.f3261h;
        int i4 = this.f3276b;
        HashMap mapC = d4 != null ? p.c(c0185d, this, c0185d.e()) : null;
        Object obj = p.f3300b;
        synchronized (obj) {
            try {
                p.d(this);
                if (d4 == null || d4.f8718d == 0) {
                    a();
                } else {
                    u uVarY = y(this.f3267o.d(), mapC, this.f3267o.e());
                    if (!uVarY.equals(k.f3279b)) {
                        return uVarY;
                    }
                    p041l.D dW = this.f3267o.w();
                    if (dW != null) {
                        dW.i(d4);
                    } else {
                        this.f3267o.A(d4);
                        this.f3261h = null;
                    }
                }
                if (this.f3267o.d() < i4) {
                    this.f3267o.u();
                }
                C0185d c0185d2 = this.f3267o;
                c0185d2.r(c0185d2.e().g(i4).a(this.f3263j));
                this.f3267o.z(i4);
                C0185d c0185d3 = this.f3267o;
                int i5 = this.f3278d;
                this.f3278d = -1;
                if (i5 >= 0) {
                    int[] iArr = c0185d3.f3264k;
                    E2.l.e("<this>", iArr);
                    int length = iArr.length;
                    int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
                    iArrCopyOf[length] = i5;
                    c0185d3.f3264k = iArrCopyOf;
                } else {
                    c0185d3.getClass();
                }
                C0185d c0185d4 = this.f3267o;
                n nVar = this.f3263j;
                c0185d4.getClass();
                synchronized (obj) {
                    c0185d4.f3263j = c0185d4.f3263j.i(nVar);
                    C0185d c0185d5 = this.f3267o;
                    int[] iArr2 = this.f3264k;
                    c0185d5.getClass();
                    if (iArr2.length != 0) {
                        int[] iArr3 = c0185d5.f3264k;
                        if (iArr3.length != 0) {
                            int length2 = iArr3.length;
                            int length3 = iArr2.length;
                            int[] iArrCopyOf2 = Arrays.copyOf(iArr3, length2 + length3);
                            System.arraycopy(iArr2, 0, iArrCopyOf2, length2, length3);
                            E2.l.b(iArrCopyOf2);
                            iArr2 = iArrCopyOf2;
                        }
                        c0185d5.f3264k = iArr2;
                    }
                }
                this.f3266m = true;
                if (!this.f3268p) {
                    this.f3268p = true;
                    this.f3267o.l();
                }
                return k.f3279b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
