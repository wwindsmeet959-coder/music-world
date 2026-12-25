package T0;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f3345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f3346c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CancellationException f3347a;

    static {
        if (g.f3360g) {
            f3346c = null;
            f3345b = null;
        } else {
            f3346c = new a(false, null);
            f3345b = new a(true, null);
        }
    }

    public a(boolean z3, CancellationException cancellationException) {
        this.f3347a = cancellationException;
    }
}
