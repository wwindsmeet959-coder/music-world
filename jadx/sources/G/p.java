package G;

import J.C0103d;
import J.C0127p;
import p013d1.AbstractC0551d;

/* JADX INFO: loaded from: classes.dex */
public final class p extends E2.m implements D2.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1235e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f1236f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f1237g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f1238h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f1239i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p064q2.e f1240j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(Object obj, Object obj2, Object obj3, p064q2.e eVar, int i4, int i5) {
        super(2);
        this.f1235e = i5;
        this.f1237g = obj;
        this.f1238h = obj2;
        this.f1239i = obj3;
        this.f1240j = eVar;
        this.f1236f = i4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1235e) {
            case 0:
                ((Number) obj2).intValue();
                int iZ = C0103d.Z(this.f1236f | 1);
                R.a aVar = (R.a) this.f1240j;
                q.a((C0070f) this.f1237g, (E) this.f1238h, (N) this.f1239i, aVar, (C0127p) obj, iZ);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iZ2 = C0103d.Z(this.f1236f | 1);
                A.w wVar = (A.w) this.f1240j;
                p061q.o.c((p061q.g) this.f1237g, (D2.a) this.f1238h, (V.q) this.f1239i, wVar, (C0127p) obj, iZ2);
                break;
            default:
                ((Number) obj2).intValue();
                AbstractC0551d.b((L2.c) this.f1237g, (V.q) this.f1238h, (p080v.E) this.f1239i, (D2.e) this.f1240j, (C0127p) obj, C0103d.Z(this.f1236f | 1));
                break;
        }
        return p064q2.y.f10150a;
    }
}
