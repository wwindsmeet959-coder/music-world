package Q2;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class Y extends CancellationException {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient f0 f2938d;

    public Y(String str, Throwable th, f0 f0Var) {
        super(str);
        this.f2938d = f0Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Y) {
                Y y3 = (Y) obj;
                if (!E2.l.a(y3.getMessage(), getMessage()) || !E2.l.a(y3.f2938d, this.f2938d) || !E2.l.a(y3.getCause(), getCause())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        E2.l.b(message);
        int iHashCode = (this.f2938d.hashCode() + (message.hashCode() * 31)) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return super.toString() + "; job=" + this.f2938d;
    }
}
