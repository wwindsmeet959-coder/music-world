package p076u;

import D2.a;
import E2.m;

/* JADX INFO: loaded from: classes.dex */
public final class y extends m implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f11111e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f11112f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(int i4, int i5) {
        super(0);
        this.f11111e = i4;
        this.f11112f = i5;
    }

    @Override // D2.a
    public final Object a() {
        return new w(this.f11111e, this.f11112f);
    }
}
