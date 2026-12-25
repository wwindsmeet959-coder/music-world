package J;

/* JADX INFO: renamed from: J.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0117k extends IllegalStateException {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f2018d;

    public C0117k(String str) {
        this.f2018d = str;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f2018d;
    }
}
