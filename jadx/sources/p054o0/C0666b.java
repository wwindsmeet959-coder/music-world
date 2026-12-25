package p054o0;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: o0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0666b extends CancellationException {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0666b f9448d = new C0666b();

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(q.f9486c);
        return this;
    }
}
