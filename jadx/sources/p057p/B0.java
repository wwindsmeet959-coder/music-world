package p057p;

import D2.a;
import E2.m;

/* JADX INFO: loaded from: classes.dex */
public final class B0 extends m implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9736e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0 f9737f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ B0(C0 c4, int i4) {
        super(0);
        this.f9736e = i4;
        this.f9737f = c4;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f9736e) {
            case 0:
                return Boolean.valueOf(this.f9737f.f9743a.f() > 0);
            default:
                C0 c4 = this.f9737f;
                return Boolean.valueOf(c4.f9743a.f() < c4.f9746d.f());
        }
    }
}
