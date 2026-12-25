package o3;

import V1.Y1;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class j extends k3.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9627e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f9628f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f9629g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(String str, Object obj, Object obj2, int i4) {
        super(str, true);
        this.f9627e = i4;
        this.f9628f = obj;
        this.f9629g = obj2;
    }

    @Override // k3.a
    public final long a() {
        long jA;
        w[] wVarArr;
        int i4 = 0;
        switch (this.f9627e) {
            case 0:
                o oVar = (o) this.f9628f;
                oVar.f9647d.a(oVar, (A) ((E2.w) this.f9629g).f881d);
                return -1L;
            case 1:
                try {
                    ((o) this.f9628f).f9647d.b((w) this.f9629g);
                    return -1L;
                } catch (IOException e4) {
                    p3.n nVar = p3.n.f10053a;
                    p3.n nVar2 = p3.n.f10053a;
                    String str = "Http2Connection.Listener failure for " + ((o) this.f9628f).f9649f;
                    nVar2.getClass();
                    p3.n.i(str, e4, 4);
                    try {
                        ((w) this.f9629g).c(e4, 2);
                        return -1L;
                    } catch (IOException unused) {
                        return -1L;
                    }
                }
            default:
                Y1 y3 = (Y1) this.f9628f;
                A a3 = (A) this.f9629g;
                y3.getClass();
                E2.w wVar = new E2.w();
                o oVar2 = (o) y3.f4393f;
                synchronized (oVar2.f9669z) {
                    synchronized (oVar2) {
                        try {
                            A a4 = oVar2.f9663t;
                            A a5 = new A();
                            a5.b(a4);
                            a5.b(a3);
                            wVar.f881d = a5;
                            jA = ((long) a5.a()) - ((long) a4.a());
                            wVarArr = (jA == 0 || oVar2.f9648e.isEmpty()) ? null : (w[]) oVar2.f9648e.values().toArray(new w[0]);
                            A a6 = (A) wVar.f881d;
                            E2.l.e("<set-?>", a6);
                            oVar2.f9663t = a6;
                            oVar2.f9656m.c(new j(oVar2.f9649f + " onSettings", oVar2, wVar, i4), 0L);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    try {
                        oVar2.f9669z.b((A) wVar.f881d);
                    } catch (IOException e5) {
                        oVar2.b(2, 2, e5);
                    }
                    break;
                }
                if (wVarArr == null) {
                    return -1L;
                }
                int length = wVarArr.length;
                while (i4 < length) {
                    w wVar2 = wVarArr[i4];
                    synchronized (wVar2) {
                        wVar2.f9704f += jA;
                        if (jA > 0) {
                            wVar2.notifyAll();
                        }
                        break;
                    }
                    i4++;
                }
                return -1L;
        }
    }
}
