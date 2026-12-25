package V1;

import J.C0103d;
import J.C0127p;
import com.ar.music.app.data.Settings;

/* JADX INFO: renamed from: V1.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0227e implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4541e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f4542f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f4543g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C0227e(int i4, int i5, Object obj, Object obj2) {
        this.f4540d = i5;
        this.f4542f = obj;
        this.f4543g = obj2;
        this.f4541e = i4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        C0127p c0127p = (C0127p) obj;
        Integer num = (Integer) obj2;
        switch (this.f4540d) {
            case 0:
                num.intValue();
                AbstractC0287q.g((Q0) this.f4542f, (String) this.f4543g, c0127p, C0103d.Z(this.f4541e | 1));
                break;
            case 1:
                num.getClass();
                C0.d((D2.a) this.f4542f, (V.q) this.f4543g, c0127p, C0103d.Z(this.f4541e | 1));
                break;
            case 2:
                num.getClass();
                g4.c((String) this.f4543g, (D2.a) this.f4542f, c0127p, C0103d.Z(this.f4541e | 1));
                break;
            default:
                num.getClass();
                int iZ = C0103d.Z(this.f4541e | 1);
                W1.c.a((Settings) this.f4542f, (R.a) this.f4543g, c0127p, iZ);
                break;
        }
        return p064q2.y.f10150a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ C0227e(String str, D2.a aVar, int i4) {
        this.f4540d = 2;
        this.f4543g = str;
        this.f4542f = aVar;
        this.f4541e = i4;
    }
}
