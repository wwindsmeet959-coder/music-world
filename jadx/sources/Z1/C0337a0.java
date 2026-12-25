package Z1;

/* JADX INFO: renamed from: Z1.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0337a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f5450c;

    public C0337a0(Object obj, Object obj2, Object obj3) {
        this.f5448a = obj;
        this.f5449b = obj2;
        this.f5450c = obj3;
    }

    public final IllegalArgumentException a() {
        StringBuilder sb = new StringBuilder("Multiple entries with same key: ");
        Object obj = this.f5448a;
        sb.append(obj);
        sb.append("=");
        sb.append(this.f5449b);
        sb.append(" and ");
        sb.append(obj);
        sb.append("=");
        sb.append(this.f5450c);
        return new IllegalArgumentException(sb.toString());
    }
}
