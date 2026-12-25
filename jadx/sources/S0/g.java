package S0;

import android.os.Handler;
import android.os.Looper;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class g extends E2.m implements D2.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3102e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t f3103f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(t tVar, int i4) {
        super(1);
        this.f3102e = i4;
        this.f3103f = tVar;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f3102e) {
            case 0:
                p069s0.r rVarK = ((p069s0.r) obj).k();
                E2.l.b(rVarK);
                this.f3103f.k(rVarK);
                break;
            case 1:
                P0.j jVar = new P0.j(((P0.j) obj).f2770a);
                t tVar = this.f3103f;
                tVar.m1setPopupContentSizefhxjrPA(jVar);
                tVar.l();
                break;
            default:
                D2.a aVar = (D2.a) obj;
                t tVar2 = this.f3103f;
                Handler handler = tVar2.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    aVar.a();
                } else {
                    Handler handler2 = tVar2.getHandler();
                    if (handler2 != null) {
                        handler2.post(new r(aVar, 0));
                    }
                }
                break;
        }
        return y.f10150a;
    }
}
