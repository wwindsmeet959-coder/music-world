package p065r;

/* JADX INFO: renamed from: r.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0730p implements X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0732q f10469a;

    public C0730p(C0732q c0732q) {
        this.f10469a = c0732q;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [D2.c, E2.m] */
    @Override // p065r.X
    public final float a(float f4) {
        if (Float.isNaN(f4)) {
            return 0.0f;
        }
        C0732q c0732q = this.f10469a;
        float fFloatValue = ((Number) c0732q.f10472a.invoke(Float.valueOf(f4))).floatValue();
        c0732q.f10476e.setValue(Boolean.valueOf(fFloatValue > 0.0f));
        c0732q.f10477f.setValue(Boolean.valueOf(fFloatValue < 0.0f));
        return fFloatValue;
    }
}
