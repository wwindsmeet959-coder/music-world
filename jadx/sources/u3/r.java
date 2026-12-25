package u3;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class r extends L {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public L f11511e;

    public r(L l4) {
        E2.l.e("delegate", l4);
        this.f11511e = l4;
    }

    @Override // u3.L
    public final L a() {
        return this.f11511e.a();
    }

    @Override // u3.L
    public final L b() {
        return this.f11511e.b();
    }

    @Override // u3.L
    public final long c() {
        return this.f11511e.c();
    }

    @Override // u3.L
    public final L d(long j4) {
        return this.f11511e.d(j4);
    }

    @Override // u3.L
    public final boolean e() {
        return this.f11511e.e();
    }

    @Override // u3.L
    public final void f() throws InterruptedIOException {
        this.f11511e.f();
    }

    @Override // u3.L
    public final L g(long j4, TimeUnit timeUnit) {
        E2.l.e("unit", timeUnit);
        return this.f11511e.g(j4, timeUnit);
    }
}
