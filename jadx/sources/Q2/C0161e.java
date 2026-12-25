package Q2;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: renamed from: Q2.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0161e implements k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2953b;

    public /* synthetic */ C0161e(int i4, Object obj) {
        this.f2952a = i4;
        this.f2953b = obj;
    }

    public final String toString() {
        switch (this.f2952a) {
            case 0:
                return "CancelFutureOnCancel[" + ((ScheduledFuture) this.f2953b) + ']';
            case 1:
                return "CancelHandler.UserSupplied[" + ((D2.c) this.f2953b).getClass().getSimpleName() + '@' + AbstractC0180y.i(this) + ']';
            default:
                return "DisposeOnCancel[" + ((G) this.f2953b) + ']';
        }
    }
}
