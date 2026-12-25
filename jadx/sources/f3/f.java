package f3;

/* JADX INFO: loaded from: classes.dex */
public final class f extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f7911c;

    public f(N1.h hVar, boolean z3) {
        super(hVar);
        this.f7911c = z3;
    }

    @Override // f3.d
    public final void e(byte b4) {
        if (this.f7911c) {
            k(String.valueOf(b4 & 255));
        } else {
            i(String.valueOf(b4 & 255));
        }
    }

    @Override // f3.d
    public final void g(int i4) {
        boolean z3 = this.f7911c;
        String unsignedString = Integer.toUnsignedString(i4);
        if (z3) {
            k(unsignedString);
        } else {
            i(unsignedString);
        }
    }

    @Override // f3.d
    public final void h(long j4) {
        boolean z3 = this.f7911c;
        String unsignedString = Long.toUnsignedString(j4);
        if (z3) {
            k(unsignedString);
        } else {
            i(unsignedString);
        }
    }

    @Override // f3.d
    public final void j(short s3) {
        if (this.f7911c) {
            k(String.valueOf(s3 & 65535));
        } else {
            i(String.valueOf(s3 & 65535));
        }
    }
}
