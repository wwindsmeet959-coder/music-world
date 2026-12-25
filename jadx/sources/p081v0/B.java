package p081v0;

import C.c0;
import D2.c;
import E2.m;
import android.view.accessibility.AccessibilityEvent;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class B extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f11681e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ D f11682f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ B(D d4, int i4) {
        super(1);
        this.f11681e = i4;
        this.f11682f = d4;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f11681e) {
            case 0:
                D d4 = this.f11682f;
                return Boolean.valueOf(d4.f11714d.getParent().requestSendAccessibilityEvent(d4.f11714d, (AccessibilityEvent) obj));
            default:
                F0 f4 = (F0) obj;
                D d5 = this.f11682f;
                d5.getClass();
                if (f4.f11742e.contains(f4)) {
                    d5.f11714d.getSnapshotObserver().a(f4, d5.f11713M, new c0(f4, d5, 11));
                }
                return y.f10150a;
        }
    }
}
