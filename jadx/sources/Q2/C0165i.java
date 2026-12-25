package Q2;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: Q2.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0165i extends C0172p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f2968c = AtomicIntegerFieldUpdater.newUpdater(C0165i.class, "_resumed$volatile");
    private volatile /* synthetic */ int _resumed$volatile;

    public C0165i(C0164h c0164h, Throwable th, boolean z3) {
        if (th == null) {
            th = new CancellationException("Continuation " + c0164h + " was cancelled normally");
        }
        super(th, z3);
        this._resumed$volatile = 0;
    }
}
