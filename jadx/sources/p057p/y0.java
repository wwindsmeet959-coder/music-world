package p057p;

import D2.a;
import E2.m;

/* JADX INFO: loaded from: classes.dex */
public final class y0 extends m implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z0 f9984f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y0(z0 z0Var, int i4) {
        super(0);
        this.f9983e = i4;
        this.f9984f = z0Var;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f9983e) {
            case 0:
                return Float.valueOf(this.f9984f.f9987q.f9743a.f());
            default:
                return Float.valueOf(this.f9984f.f9987q.f9746d.f());
        }
    }
}
