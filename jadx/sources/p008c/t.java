package p008c;

import D2.a;
import E2.m;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class t extends m implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f7172e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z f7173f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t(z zVar, int i4) {
        super(0);
        this.f7172e = i4;
        this.f7173f = zVar;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f7172e) {
            case 0:
                this.f7173f.b();
                break;
            case 1:
                this.f7173f.a();
                break;
            default:
                this.f7173f.b();
                break;
        }
        return y.f10150a;
    }
}
