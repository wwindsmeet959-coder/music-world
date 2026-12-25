package U2;

import T2.InterfaceC0193g;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: U2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0206a extends CancellationException {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient InterfaceC0193g f3601d;

    public C0206a(InterfaceC0193g interfaceC0193g) {
        super("Flow was aborted, no more elements needed");
        this.f3601d = interfaceC0193g;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
