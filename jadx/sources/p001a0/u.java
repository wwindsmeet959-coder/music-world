package p001a0;

import D2.a;
import E2.m;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class u extends m implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f5597e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t f5598f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u(t tVar, int i4) {
        super(0);
        this.f5597e = i4;
        this.f5598f = tVar;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f5597e) {
            case 0:
                this.f5598f.I0();
                break;
            default:
                t tVar = this.f5598f;
                if (tVar.f3689d.f3701p) {
                    d.A(tVar);
                }
                break;
        }
        return y.f10150a;
    }
}
