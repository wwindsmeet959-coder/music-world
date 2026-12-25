package p001a0;

import D2.c;
import E2.m;

/* JADX INFO: loaded from: classes.dex */
public final class j extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f5572e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f5573f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(int i4, int i5) {
        super(1);
        this.f5572e = i5;
        this.f5573f = i4;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f5572e) {
            case 0:
                Boolean boolC = d.C((t) obj, this.f5573f);
                return Boolean.valueOf(boolC != null ? boolC.booleanValue() : false);
            default:
                Boolean boolC2 = d.C((t) obj, this.f5573f);
                return Boolean.valueOf(boolC2 != null ? boolC2.booleanValue() : false);
        }
    }
}
