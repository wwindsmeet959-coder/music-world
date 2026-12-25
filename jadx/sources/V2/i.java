package V2;

import J.X0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i extends E2.r implements L2.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f5111k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(int i4, int i5, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, i4);
        this.f5111k = i5;
    }

    @Override // D2.a
    public final Object a() {
        return get();
    }

    @Override // E2.d
    public final L2.a d() {
        E2.x.f882a.getClass();
        return this;
    }

    @Override // L2.c
    public final Object get() {
        switch (this.f5111k) {
            case 0:
                return this.f862e.getClass().getSimpleName();
            default:
                return ((X0) this.f862e).getValue();
        }
    }
}
