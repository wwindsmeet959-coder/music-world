package M2;

/* JADX INFO: loaded from: classes.dex */
public final class o extends E2.m implements D2.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final o f2554f = new o(1, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2555e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(int i4, int i5) {
        super(i4);
        this.f2555e = i5;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f2555e) {
            case 0:
                return Boolean.valueOf(obj == null);
            default:
                E2.l.e("it", obj);
                return p018f.d.f7773e.a();
        }
    }
}
