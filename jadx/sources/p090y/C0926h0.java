package p090y;

import D2.a;
import E2.m;
import p064q2.y;

/* JADX INFO: renamed from: y.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0926h0 extends m implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f12444e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m0 f12445f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0926h0(m0 m0Var, int i4) {
        super(0);
        this.f12444e = i4;
        this.f12445f = m0Var;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f12444e) {
            case 0:
                this.f12445f.a();
                break;
            default:
                this.f12445f.onCancel();
                break;
        }
        return y.f10150a;
    }
}
