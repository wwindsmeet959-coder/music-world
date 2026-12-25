package p065r;

import D2.a;
import E2.m;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class A extends m implements a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final A f10171f = new A(0, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final A f10172g = new A(0, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final A f10173h = new A(0, 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10174e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A(int i4, int i5) {
        super(i4);
        this.f10174e = i5;
    }

    @Override // D2.a
    public final /* bridge */ /* synthetic */ Object a() {
        switch (this.f10174e) {
            case 0:
                return Boolean.TRUE;
            case 1:
                return y.f10150a;
            default:
                return y.f10150a;
        }
    }
}
