package Q2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: Q2.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0172p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f2980b = AtomicIntegerFieldUpdater.newUpdater(C0172p.class, "_handled$volatile");
    private volatile /* synthetic */ int _handled$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f2981a;

    public C0172p(Throwable th, boolean z3) {
        this.f2981a = th;
        this._handled$volatile = z3 ? 1 : 0;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.f2981a + ']';
    }
}
