package p090y;

import D2.e;
import E2.m;
import J.C0103d;
import J.C0127p;
import V.q;
import p064q2.y;

/* JADX INFO: renamed from: y.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0915c extends m implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f12419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f12420f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f12421g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0915c(q qVar, int i4, int i5) {
        super(2);
        this.f12419e = qVar;
        this.f12420f = i4;
        this.f12421g = i5;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        AbstractC0921f.b(C0103d.Z(this.f12420f | 1), this.f12421g, (C0127p) obj, this.f12419e);
        return y.f10150a;
    }
}
