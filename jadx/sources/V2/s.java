package V2;

import Q2.k0;
import androidx.media3.common.C;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class s extends b implements k0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f5130d = AtomicIntegerFieldUpdater.newUpdater(s.class, "cleanedAndPointers$volatile");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5131c;
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    public s(long j4, s sVar, int i4) {
        super(sVar);
        this.f5131c = j4;
        this.cleanedAndPointers$volatile = i4 << 16;
    }

    @Override // V2.b
    public final boolean c() {
        return f5130d.get(this) == f() && b() != null;
    }

    public final boolean e() {
        return f5130d.addAndGet(this, -65536) == f() && b() != null;
    }

    public abstract int f();

    public abstract void g(int i4, p079u2.i iVar);

    public final void h() {
        if (f5130d.incrementAndGet(this) == f()) {
            d();
        }
    }

    public final boolean i() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i4;
        do {
            atomicIntegerFieldUpdater = f5130d;
            i4 = atomicIntegerFieldUpdater.get(this);
            if (i4 == f() && b() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i4, C.DEFAULT_BUFFER_SEGMENT_SIZE + i4));
        return true;
    }
}
