package G;

import J.C0103d;
import J.C0127p;
import p031i0.C0621f;

/* JADX INFO: renamed from: G.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0077m extends E2.m implements D2.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1225e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f1226f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ V.q f1227g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f1228h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f1229i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f1230j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0077m(Object obj, String str, V.q qVar, long j4, int i4, int i5) {
        super(2);
        this.f1225e = i5;
        this.f1230j = obj;
        this.f1226f = str;
        this.f1227g = qVar;
        this.f1228h = j4;
        this.f1229i = i4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1225e) {
            case 0:
                ((Number) obj2).intValue();
                AbstractC0078n.a((C0621f) this.f1230j, this.f1226f, this.f1227g, this.f1228h, (C0127p) obj, C0103d.Z(this.f1229i | 1));
                break;
            default:
                ((Number) obj2).intValue();
                AbstractC0078n.b((p031i0.I) this.f1230j, this.f1226f, this.f1227g, this.f1228h, (C0127p) obj, C0103d.Z(this.f1229i | 1));
                break;
        }
        return p064q2.y.f10150a;
    }
}
