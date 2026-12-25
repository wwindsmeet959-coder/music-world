package T;

import J.C0105e;

/* JADX INFO: loaded from: classes.dex */
public abstract class z implements y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0105e f3344d = new C0105e(0);

    public final boolean d(int i4) {
        return (i4 & this.f3344d.get()) != 0;
    }

    public final void e(int i4) {
        C0105e c0105e;
        int i5;
        do {
            c0105e = this.f3344d;
            i5 = c0105e.get();
            if ((i5 & i4) != 0) {
                return;
            }
        } while (!c0105e.compareAndSet(i5, i5 | i4));
    }
}
