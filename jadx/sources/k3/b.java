package k3;

import E2.l;
import V1.Y1;
import java.io.IOException;
import java.net.Socket;
import l3.j;
import l3.k;
import o3.o;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f8674e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f8675f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(String str, Object obj, int i4) {
        super(str, true);
        this.f8674e = i4;
        this.f8675f = obj;
    }

    @Override // k3.a
    public final long a() {
        switch (this.f8674e) {
            case 0:
                ((Y1) this.f8675f).a();
                return -1L;
            case 1:
                k kVar = (k) this.f8675f;
                long jNanoTime = System.nanoTime();
                int i4 = 0;
                long j4 = Long.MIN_VALUE;
                j jVar = null;
                int i5 = 0;
                for (j jVar2 : kVar.f8916d) {
                    l.d("connection", jVar2);
                    synchronized (jVar2) {
                        if (kVar.b(jVar2, jNanoTime) > 0) {
                            i5++;
                        } else {
                            i4++;
                            long j5 = jNanoTime - jVar2.f8912q;
                            if (j5 > j4) {
                                jVar = jVar2;
                                j4 = j5;
                            }
                        }
                    }
                }
                long j6 = kVar.f8913a;
                if (j4 < j6 && i4 <= 5) {
                    if (i4 > 0) {
                        return j6 - j4;
                    }
                    if (i5 > 0) {
                        return j6;
                    }
                    return -1L;
                }
                l.b(jVar);
                synchronized (jVar) {
                    if (!jVar.f8911p.isEmpty()) {
                        return 0L;
                    }
                    if (jVar.f8912q + j4 != jNanoTime) {
                        return 0L;
                    }
                    jVar.f8905j = true;
                    kVar.f8916d.remove(jVar);
                    Socket socket = jVar.f8899d;
                    l.b(socket);
                    i3.b.e(socket);
                    if (!kVar.f8916d.isEmpty()) {
                        return 0L;
                    }
                    kVar.f8914b.a();
                    return 0L;
                }
            default:
                o oVar = (o) this.f8675f;
                oVar.getClass();
                try {
                    oVar.f9669z.k(2, 0, false);
                    return -1L;
                } catch (IOException e4) {
                    oVar.b(2, 2, e4);
                    return -1L;
                }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(k kVar, String str) {
        super(str, true);
        this.f8674e = 1;
        this.f8675f = kVar;
    }
}
