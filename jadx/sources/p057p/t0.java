package p057p;

import android.widget.Magnifier;
import p005b0.c;
import p3.d;

/* JADX INFO: loaded from: classes.dex */
public class t0 implements r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Magnifier f9965a;

    public t0(Magnifier magnifier) {
        this.f9965a = magnifier;
    }

    @Override // p057p.r0
    public void a(long j4, long j5, float f4) {
        this.f9965a.show(c.d(j4), c.e(j4));
    }

    public final void b() {
        this.f9965a.dismiss();
    }

    public final long c() {
        return d.f(this.f9965a.getWidth(), this.f9965a.getHeight());
    }

    public final void d() {
        this.f9965a.update();
    }
}
