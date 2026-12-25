package Z;

import E2.m;
import I0.E;
import p009c0.AbstractC0514p;
import p009c0.C0513o;
import p009c0.M;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class a extends m implements D2.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f5349e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f5350f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f5351g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f5352h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(float f4, float f5, int i4, boolean z3) {
        super(1);
        this.f5349e = f4;
        this.f5350f = f5;
        this.f5351g = i4;
        this.f5352h = z3;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        E e4 = AbstractC0514p.f7286a;
        M m4 = (M) obj;
        float fA = m4.f7229v.a() * this.f5349e;
        float fA2 = m4.f7229v.a() * this.f5350f;
        m4.h((fA <= 0.0f || fA2 <= 0.0f) ? null : new C0513o(fA, fA2, this.f5351g));
        m4.u(e4);
        m4.e(this.f5352h);
        return y.f10150a;
    }
}
