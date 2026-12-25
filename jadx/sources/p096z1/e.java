package p096z1;

import B.j;

/* JADX INFO: loaded from: classes.dex */
public final class e extends RuntimeException {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f12728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Throwable f12729e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Throwable th, int i4) {
        super(th);
        j.s(i4, "callbackName");
        this.f12728d = i4;
        this.f12729e = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f12729e;
    }
}
