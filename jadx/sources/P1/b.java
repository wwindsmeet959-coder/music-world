package P1;

/* JADX INFO: loaded from: classes.dex */
public enum b {
    ENABLED(true, true),
    /* JADX INFO: Fake field, exist only in values array */
    READ_ONLY(true, false),
    /* JADX INFO: Fake field, exist only in values array */
    WRITE_ONLY(false, true),
    DISABLED(false, false);


    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f2785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2786e;

    b(boolean z3, boolean z4) {
        this.f2785d = z3;
        this.f2786e = z4;
    }
}
