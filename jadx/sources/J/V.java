package J;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class V extends CancellationException {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1962d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ V(String str, int i4) {
        super(str);
        this.f1962d = i4;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        switch (this.f1962d) {
            case 0:
                setStackTrace(new StackTraceElement[0]);
                break;
            case 1:
                setStackTrace(new StackTraceElement[0]);
                break;
            case 2:
                setStackTrace(V.a.f3660e);
                break;
            case 3:
                setStackTrace(new StackTraceElement[0]);
                break;
            case 4:
                setStackTrace(p054o0.q.f9486c);
                break;
            default:
                setStackTrace(new StackTraceElement[0]);
                break;
        }
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V() {
        super("The coroutine scope left the composition");
        this.f1962d = 0;
    }
}
