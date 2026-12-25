package p072t;

import D2.e;
import E2.m;
import J.C0103d;
import J.C0127p;
import R.a;
import V.d;
import V.q;
import p064q2.y;

/* JADX INFO: renamed from: t.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0794s extends m implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f10923e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f10924f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f10925g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a f10926h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f10927i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0794s(q qVar, d dVar, boolean z3, a aVar, int i4) {
        super(2);
        this.f10923e = qVar;
        this.f10924f = dVar;
        this.f10925g = z3;
        this.f10926h = aVar;
        this.f10927i = i4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iZ = C0103d.Z(this.f10927i | 1);
        a aVar = this.f10926h;
        AbstractC0778b.a(this.f10923e, this.f10924f, this.f10925g, aVar, (C0127p) obj, iZ);
        return y.f10150a;
    }
}
