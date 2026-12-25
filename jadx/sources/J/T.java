package J;

import Q2.AbstractC0180y;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class T implements A0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final D2.e f1952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final V2.c f1953e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Q2.B f1954f;

    public T(p079u2.i iVar, D2.e eVar) {
        this.f1952d = eVar;
        this.f1953e = AbstractC0180y.a(iVar);
    }

    @Override // J.A0
    public final void a() {
        Q2.B b4 = this.f1954f;
        if (b4 != null) {
            CancellationException cancellationException = new CancellationException("Old job was still running!");
            cancellationException.initCause(null);
            b4.b(cancellationException);
        }
        this.f1954f = AbstractC0180y.q(this.f1953e, null, null, this.f1952d, 3);
    }

    @Override // J.A0
    public final void c() {
        Q2.B b4 = this.f1954f;
        if (b4 != null) {
            b4.s(new V());
        }
        this.f1954f = null;
    }

    @Override // J.A0
    public final void d() {
        Q2.B b4 = this.f1954f;
        if (b4 != null) {
            b4.s(new V());
        }
        this.f1954f = null;
    }
}
