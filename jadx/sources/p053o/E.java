package p053o;

import J.C0103d;
import J.C0116j0;
import J.W;
import J.X0;

/* JADX INFO: loaded from: classes.dex */
public final class E implements X0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Float f9165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Float f9166e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0116j0 f9167f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Z f9168g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f9169h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f9170i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f9171j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ H f9172k;

    public E(H h4, Float f4, Float f5, D d4) {
        n0 n0Var = o0.f9387a;
        this.f9172k = h4;
        this.f9165d = f4;
        this.f9166e = f5;
        this.f9167f = C0103d.N(f4, W.f1975i);
        this.f9168g = new Z(d4, n0Var, this.f9165d, this.f9166e, null);
    }

    @Override // J.X0
    public final Object getValue() {
        return this.f9167f.getValue();
    }
}
