package d;

import E2.m;
import J.C0127p;
import p064q2.y;
import p3.l;

/* JADX INFO: loaded from: classes.dex */
public final class d extends m implements D2.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f7396e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ D2.a f7397f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f7398g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f7399h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(boolean z3, D2.a aVar, int i4, int i5) {
        super(2);
        this.f7396e = z3;
        this.f7397f = aVar;
        this.f7398g = i4;
        this.f7399h = i5;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i4 = this.f7398g | 1;
        D2.a aVar = this.f7397f;
        int i5 = this.f7399h;
        l.c(this.f7396e, aVar, (C0127p) obj, i4, i5);
        return y.f10150a;
    }
}
