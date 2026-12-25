package p001a0;

import D2.a;
import E2.m;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class g extends m implements a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g f5563f = new g(0, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final g f5564g = new g(0, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f5565e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(int i4, int i5) {
        super(i4);
        this.f5565e = i5;
    }

    @Override // D2.a
    public final /* bridge */ /* synthetic */ Object a() {
        switch (this.f5565e) {
            case 0:
                return Boolean.FALSE;
            default:
                return y.f10150a;
        }
    }
}
