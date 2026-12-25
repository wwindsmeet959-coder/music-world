package p081v0;

import android.view.MotionEvent;

/* JADX INFO: renamed from: v0.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0900u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0900u0 f12084a = new C0900u0();

    public final boolean a(MotionEvent motionEvent, int i4) {
        float rawX = motionEvent.getRawX(i4);
        if (!Float.isInfinite(rawX) && !Float.isNaN(rawX)) {
            float rawY = motionEvent.getRawY(i4);
            if (!Float.isInfinite(rawY) && !Float.isNaN(rawY)) {
                return true;
            }
        }
        return false;
    }
}
