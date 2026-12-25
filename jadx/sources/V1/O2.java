package V1;

import Q2.AbstractC0180y;
import Q2.InterfaceC0178w;
import com.ar.music.app.playback.OfflineDownloadManager;

/* JADX INFO: loaded from: classes.dex */
public final class O2 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4092d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f4093e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S2 f4094f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f4095g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O2(S2 s3, String str, p079u2.d dVar) {
        super(2, dVar);
        this.f4094f = s3;
        this.f4095g = str;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        O2 o4 = new O2(this.f4094f, this.f4095g, dVar);
        o4.f4093e = obj;
        return o4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((O2) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f4092d;
        S2 s3 = this.f4094f;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    p064q2.a.e(obj);
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p064q2.a.e(obj);
                }
                return p064q2.y.f10150a;
            }
            p064q2.a.e(obj);
            String str = this.f4095g;
            OfflineDownloadManager offlineDownloadManager = s3.f4222h;
            this.f4092d = 1;
            obj = offlineDownloadManager.delete(str, this);
            if (obj == aVar) {
                return aVar;
            }
        } catch (Throwable th) {
            p064q2.a.b(th);
        }
        X2.e eVar = Q2.F.f2914a;
        R2.d dVar = V2.n.f5124a;
        N2 n4 = new N2(s3, null);
        this.f4092d = 2;
        if (AbstractC0180y.y(dVar, n4, this) == aVar) {
            return aVar;
        }
        return p064q2.y.f10150a;
    }
}
