package u3;

/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f11450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11453d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f11454e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public E f11455f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public E f11456g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public E() {
        this.f11450a = new byte[8192];
        this.f11454e = true;
        this.f11453d = false;
    }

    public final E a() {
        E e4 = this.f11455f;
        if (e4 == this) {
            e4 = null;
        }
        E e5 = this.f11456g;
        E2.l.b(e5);
        e5.f11455f = this.f11455f;
        E e6 = this.f11455f;
        E2.l.b(e6);
        e6.f11456g = this.f11456g;
        this.f11455f = null;
        this.f11456g = null;
        return e4;
    }

    public final void b(E e4) {
        E2.l.e("segment", e4);
        e4.f11456g = this;
        e4.f11455f = this.f11455f;
        E e5 = this.f11455f;
        E2.l.b(e5);
        e5.f11456g = e4;
        this.f11455f = e4;
    }

    public final E c() {
        this.f11453d = true;
        return new E(this.f11450a, this.f11451b, this.f11452c, true);
    }

    public final void d(E e4, int i4) {
        E2.l.e("sink", e4);
        if (!e4.f11454e) {
            throw new IllegalStateException("only owner can write");
        }
        int i5 = e4.f11452c;
        int i6 = i5 + i4;
        byte[] bArr = e4.f11450a;
        if (i6 > 8192) {
            if (e4.f11453d) {
                throw new IllegalArgumentException();
            }
            int i7 = e4.f11451b;
            if (i6 - i7 > 8192) {
                throw new IllegalArgumentException();
            }
            p067r2.k.z(bArr, 0, i7, bArr, i5);
            e4.f11452c -= e4.f11451b;
            e4.f11451b = 0;
        }
        int i8 = e4.f11452c;
        int i9 = this.f11451b;
        p067r2.k.z(this.f11450a, i8, i9, bArr, i9 + i4);
        e4.f11452c += i4;
        this.f11451b += i4;
    }

    public E(byte[] bArr, int i4, int i5, boolean z3) {
        E2.l.e("data", bArr);
        this.f11450a = bArr;
        this.f11451b = i4;
        this.f11452c = i5;
        this.f11453d = z3;
        this.f11454e = false;
    }
}
