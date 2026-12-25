package p090y;

import C.X;
import D2.c;
import E2.m;
import S0.b;
import p064q2.y;

/* JADX INFO: renamed from: y.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0940t extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f12598e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ X f12599f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0940t(X x3, int i4) {
        super(1);
        this.f12598e = i4;
        this.f12599f = x3;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f12598e) {
            case 0:
                return new b(8, this.f12599f);
            default:
                long j4 = ((p005b0.c) obj).f7060a;
                this.f12599f.o();
                return y.f10150a;
        }
    }
}
