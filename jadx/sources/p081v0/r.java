package p081v0;

import D2.a;
import E2.m;
import android.os.SystemClock;
import android.view.MotionEvent;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class r extends m implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f11997e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0897t f11998f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(C0897t c0897t, int i4) {
        super(0);
        this.f11997e = i4;
        this.f11998f = c0897t;
    }

    @Override // D2.a
    public final Object a() {
        int actionMasked;
        switch (this.f11997e) {
            case 0:
                C0897t c0897t = this.f11998f;
                MotionEvent motionEvent = c0897t.f12063p0;
                if (motionEvent != null && ((actionMasked = motionEvent.getActionMasked()) == 7 || actionMasked == 9)) {
                    c0897t.f12065q0 = SystemClock.uptimeMillis();
                    c0897t.post(c0897t.f12070t0);
                }
                return y.f10150a;
            default:
                return this.f11998f.get_viewTreeOwners();
        }
    }
}
