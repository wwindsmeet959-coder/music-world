package p047m1;

import java.nio.ByteBuffer;
import p028h1.C0603m;
import p051n1.a;
import p051n1.b;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ThreadLocal f8994d = new ThreadLocal();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0603m f8996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f8997c = 0;

    public q(C0603m c0603m, int i4) {
        this.f8996b = c0603m;
        this.f8995a = i4;
    }

    public final int a(int i4) {
        a aVarC = c();
        int iA = aVarC.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) aVarC.f9136g;
        int i5 = iA + aVarC.f9133d;
        return byteBuffer.getInt((i4 * 4) + byteBuffer.getInt(i5) + i5 + 4);
    }

    public final int b() {
        a aVarC = c();
        int iA = aVarC.a(16);
        if (iA == 0) {
            return 0;
        }
        int i4 = iA + aVarC.f9133d;
        return ((ByteBuffer) aVarC.f9136g).getInt(((ByteBuffer) aVarC.f9136g).getInt(i4) + i4);
    }

    public final a c() {
        ThreadLocal threadLocal = f8994d;
        a aVar = (a) threadLocal.get();
        if (aVar == null) {
            aVar = new a();
            threadLocal.set(aVar);
        }
        b bVar = (b) this.f8996b.f8133d;
        int iA = bVar.a(6);
        if (iA != 0) {
            int i4 = iA + bVar.f9133d;
            int i5 = (this.f8995a * 4) + ((ByteBuffer) bVar.f9136g).getInt(i4) + i4 + 4;
            int i6 = ((ByteBuffer) bVar.f9136g).getInt(i5) + i5;
            ByteBuffer byteBuffer = (ByteBuffer) bVar.f9136g;
            aVar.f9136g = byteBuffer;
            if (byteBuffer != null) {
                aVar.f9133d = i6;
                int i7 = i6 - byteBuffer.getInt(i6);
                aVar.f9134e = i7;
                aVar.f9135f = ((ByteBuffer) aVar.f9136g).getShort(i7);
            } else {
                aVar.f9133d = 0;
                aVar.f9134e = 0;
                aVar.f9135f = 0;
            }
        }
        return aVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        a aVarC = c();
        int iA = aVarC.a(4);
        sb.append(Integer.toHexString(iA != 0 ? ((ByteBuffer) aVarC.f9136g).getInt(iA + aVarC.f9133d) : 0));
        sb.append(", codepoints:");
        int iB = b();
        for (int i4 = 0; i4 < iB; i4++) {
            sb.append(Integer.toHexString(a(i4)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
