package J;

/* JADX INFO: renamed from: J.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0125o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2043b;

    public /* synthetic */ C0125o(int i4, Object obj) {
        this.f2042a = i4;
        this.f2043b = obj;
    }

    public final void a() {
        switch (this.f2042a) {
            case 0:
                ((C0127p) this.f2043b).f2085z--;
                break;
            default:
                ((T.v) this.f2043b).f3327j--;
                break;
        }
    }

    public final void b() {
        switch (this.f2042a) {
            case 0:
                ((C0127p) this.f2043b).f2085z++;
                break;
            default:
                ((T.v) this.f2043b).f3327j++;
                break;
        }
    }
}
