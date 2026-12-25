package p076u;

import D2.c;
import D2.e;
import E2.m;
import J.C0103d;
import J.C0127p;
import V.h;
import V.q;
import p016e1.f;
import p064q2.y;
import p065r.C0724m;
import p072t.InterfaceC0781e;
import p072t.InterfaceC0783g;
import p072t.Z;

/* JADX INFO: loaded from: classes.dex */
public final class b extends m implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10960e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f10961f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w f10962g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Z f10963h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f10964i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C0724m f10965j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f10966k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ c f10967l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f10968m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f10969n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f10970o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(q qVar, w wVar, Z z3, boolean z4, Object obj, Object obj2, C0724m c0724m, boolean z5, c cVar, int i4, int i5) {
        super(2);
        this.f10960e = i5;
        this.f10961f = qVar;
        this.f10962g = wVar;
        this.f10963h = z3;
        this.f10964i = z4;
        this.f10969n = obj;
        this.f10970o = obj2;
        this.f10965j = c0724m;
        this.f10966k = z5;
        this.f10967l = cVar;
        this.f10968m = i4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f10960e) {
            case 0:
                ((Number) obj2).intValue();
                int iZ = C0103d.Z(this.f10968m | 1);
                V.c cVar = (V.c) this.f10970o;
                C0724m c0724m = this.f10965j;
                f.b(this.f10961f, this.f10962g, this.f10963h, this.f10964i, (InterfaceC0783g) this.f10969n, cVar, c0724m, this.f10966k, this.f10967l, (C0127p) obj, iZ);
                break;
            default:
                ((Number) obj2).intValue();
                int iZ2 = C0103d.Z(this.f10968m | 1);
                h hVar = (h) this.f10970o;
                C0724m c0724m2 = this.f10965j;
                f.c(this.f10961f, this.f10962g, this.f10963h, this.f10964i, (InterfaceC0781e) this.f10969n, hVar, c0724m2, this.f10966k, this.f10967l, (C0127p) obj, iZ2);
                break;
        }
        return y.f10150a;
    }
}
