package T;

/* JADX INFO: renamed from: T.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0183b extends E2.m implements D2.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3255e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ D2.c f3256f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0183b(int i4, D2.c cVar) {
        super(1);
        this.f3255e = i4;
        this.f3256f = cVar;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        int i4;
        switch (this.f3255e) {
            case 0:
                n nVar = (n) obj;
                synchronized (p.f3300b) {
                    i4 = p.f3302d;
                    p.f3302d = i4 + 1;
                }
                return new g(i4, nVar, this.f3256f);
            case 1:
                return new P0.h(android.support.v4.media.session.b.d(0, ((Number) this.f3256f.invoke(Integer.valueOf((int) (((P0.j) obj).f2770a & 4294967295L)))).intValue()));
            default:
                return new P0.h(android.support.v4.media.session.b.d(0, ((Number) this.f3256f.invoke(Integer.valueOf((int) (((P0.j) obj).f2770a & 4294967295L)))).intValue()));
        }
    }
}
