package p057p;

import p000a.a;
import p005b0.c;

/* JADX INFO: loaded from: classes.dex */
public final class v0 extends t0 {
    @Override // p057p.t0, p057p.r0
    public final void a(long j4, long j5, float f4) {
        if (!Float.isNaN(f4)) {
            this.f9965a.setZoom(f4);
        }
        if (a.t0(j5)) {
            this.f9965a.show(c.d(j4), c.e(j4), c.d(j5), c.e(j5));
        } else {
            this.f9965a.show(c.d(j4), c.e(j4));
        }
    }
}
