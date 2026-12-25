package p008c;

import B.j;
import E2.l;
import android.window.BackEvent;

/* JADX INFO: renamed from: c.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0497b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f7122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f7123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7125d;

    public C0497b(BackEvent backEvent) {
        l.e("backEvent", backEvent);
        C0496a c0496a = C0496a.f7121a;
        float fD = c0496a.d(backEvent);
        float fE = c0496a.e(backEvent);
        float fB = c0496a.b(backEvent);
        int iC = c0496a.c(backEvent);
        this.f7122a = fD;
        this.f7123b = fE;
        this.f7124c = fB;
        this.f7125d = iC;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackEventCompat{touchX=");
        sb.append(this.f7122a);
        sb.append(", touchY=");
        sb.append(this.f7123b);
        sb.append(", progress=");
        sb.append(this.f7124c);
        sb.append(", swipeEdge=");
        return j.l(sb, this.f7125d, '}');
    }
}
