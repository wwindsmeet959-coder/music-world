package Z1;

/* JADX INFO: loaded from: classes.dex */
public final class W extends AbstractC0336a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Y f5440f;

    public W(int i4, Y y3) {
        super(y3.size(), i4);
        this.f5440f = y3;
    }

    @Override // Z1.AbstractC0336a
    public final Object a(int i4) {
        return this.f5440f.get(i4);
    }
}
