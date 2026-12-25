package P2;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f2886f = new a(0, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f2887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f2888e;

    public a(long j4, long j5) {
        this.f2887d = j4;
        this.f2888e = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f2887d == aVar.f2887d && this.f2888e == aVar.f2888e;
    }

    public final int hashCode() {
        long j4 = this.f2887d ^ this.f2888e;
        return ((int) j4) ^ ((int) (j4 >> 32));
    }

    public final String toString() {
        byte[] bArr = new byte[36];
        long j4 = this.f2888e;
        G2.a.j(j4, bArr, 24, 6);
        bArr[23] = 45;
        G2.a.j(j4 >>> 48, bArr, 19, 2);
        bArr[18] = 45;
        long j5 = this.f2887d;
        G2.a.j(j5, bArr, 14, 2);
        bArr[13] = 45;
        G2.a.j(j5 >>> 16, bArr, 9, 2);
        bArr[8] = 45;
        G2.a.j(j5 >>> 32, bArr, 0, 4);
        return new String(bArr, N2.a.f2613a);
    }
}
