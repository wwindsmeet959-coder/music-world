package p031i0;

/* JADX INFO: loaded from: classes.dex */
public abstract class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f8384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f8385b;

    public B(boolean z3, int i4, boolean z4) {
        z3 = (i4 & 1) != 0 ? false : z3;
        z4 = (i4 & 2) != 0 ? false : z4;
        this.f8384a = z3;
        this.f8385b = z4;
    }
}
