package G;

import J.C0103d;
import J.C0127p;
import p072t.Z;

/* JADX INFO: renamed from: G.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0068d extends E2.m implements D2.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1156e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ R.a f1157f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ D2.a f1158g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ V.q f1159h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ D2.e f1160i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ D2.e f1161j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f1162k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ s f1163l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Z f1164m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ p068s.i f1165n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f1166o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0068d(R.a aVar, D2.a aVar2, V.q qVar, D2.e eVar, D2.e eVar2, boolean z3, s sVar, Z z4, p068s.i iVar, int i4, int i5) {
        super(2);
        this.f1156e = i5;
        this.f1157f = aVar;
        this.f1158g = aVar2;
        this.f1159h = qVar;
        this.f1160i = eVar;
        this.f1161j = eVar2;
        this.f1162k = z3;
        this.f1163l = sVar;
        this.f1164m = z4;
        this.f1165n = iVar;
        this.f1166o = i4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1156e) {
            case 0:
                ((Number) obj2).intValue();
                int iZ = C0103d.Z(this.f1166o | 1);
                R.a aVar = this.f1157f;
                boolean z3 = this.f1162k;
                s sVar = this.f1163l;
                AbstractC0069e.b(aVar, this.f1158g, this.f1159h, this.f1160i, this.f1161j, z3, sVar, this.f1164m, this.f1165n, (C0127p) obj, iZ);
                break;
            default:
                ((Number) obj2).intValue();
                int iZ2 = C0103d.Z(this.f1166o | 1);
                R.a aVar2 = this.f1157f;
                boolean z4 = this.f1162k;
                s sVar2 = this.f1163l;
                y.b(aVar2, this.f1158g, this.f1159h, this.f1160i, this.f1161j, z4, sVar2, this.f1164m, this.f1165n, (C0127p) obj, iZ2);
                break;
        }
        return p064q2.y.f10150a;
    }
}
