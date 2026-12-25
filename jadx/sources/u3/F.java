package u3;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final E f11457a = new E(new byte[0], 0, 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f11458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicReference[] f11459c;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f11458b = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i4 = 0; i4 < iHighestOneBit; i4++) {
            atomicReferenceArr[i4] = new AtomicReference();
        }
        f11459c = atomicReferenceArr;
    }

    public static final void a(E e4) {
        E2.l.e("segment", e4);
        if (e4.f11455f != null || e4.f11456g != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (e4.f11453d) {
            return;
        }
        AtomicReference atomicReference = f11459c[(int) (Thread.currentThread().getId() & (((long) f11458b) - 1))];
        E e5 = f11457a;
        E e6 = (E) atomicReference.getAndSet(e5);
        if (e6 == e5) {
            return;
        }
        int i4 = e6 != null ? e6.f11452c : 0;
        if (i4 >= 65536) {
            atomicReference.set(e6);
            return;
        }
        e4.f11455f = e6;
        e4.f11451b = 0;
        e4.f11452c = i4 + 8192;
        atomicReference.set(e4);
    }

    public static final E b() {
        AtomicReference atomicReference = f11459c[(int) (Thread.currentThread().getId() & (((long) f11458b) - 1))];
        E e4 = f11457a;
        E e5 = (E) atomicReference.getAndSet(e4);
        if (e5 == e4) {
            return new E();
        }
        if (e5 == null) {
            atomicReference.set(null);
            return new E();
        }
        atomicReference.set(e5.f11455f);
        e5.f11455f = null;
        e5.f11452c = 0;
        return e5;
    }
}
