package p090y;

import D2.a;
import E2.m;

/* JADX INFO: loaded from: classes.dex */
public final class x0 extends m implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f12655e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ B0 f12656f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x0(B0 b4, int i4) {
        super(0);
        this.f12655e = i4;
        this.f12656f = b4;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f12655e) {
            case 0:
                return Boolean.valueOf(this.f12656f.f12261a.f() > 0.0f);
            default:
                B0 b4 = this.f12656f;
                return Boolean.valueOf(b4.f12261a.f() < b4.f12262b.f());
        }
    }
}
