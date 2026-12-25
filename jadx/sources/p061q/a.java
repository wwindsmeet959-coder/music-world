package p061q;

import A.w;
import D2.e;
import E2.m;
import J.C0103d;
import J.C0127p;
import V.q;
import p013d1.S;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class a extends m implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10055e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n f10056f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ D2.a f10057g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ q f10058h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ w f10059i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f10060j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(n nVar, D2.a aVar, q qVar, w wVar, int i4, int i5) {
        super(2);
        this.f10055e = i5;
        this.f10056f = nVar;
        this.f10057g = aVar;
        this.f10058h = qVar;
        this.f10059i = wVar;
        this.f10060j = i4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f10055e) {
            case 0:
                ((Number) obj2).intValue();
                int iZ = C0103d.Z(this.f10060j | 1);
                w wVar = this.f10059i;
                S.a(this.f10056f, this.f10057g, this.f10058h, wVar, (C0127p) obj, iZ);
                break;
            default:
                ((Number) obj2).intValue();
                int iZ2 = C0103d.Z(this.f10060j | 1);
                w wVar2 = this.f10059i;
                S.a(this.f10056f, this.f10057g, this.f10058h, wVar2, (C0127p) obj, iZ2);
                break;
        }
        return y.f10150a;
    }
}
