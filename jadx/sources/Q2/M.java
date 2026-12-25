package Q2;

/* JADX INFO: loaded from: classes.dex */
public abstract class M extends AbstractC0174s {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f2924i = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f2925f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2926g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p067r2.j f2927h;

    public final void V(boolean z3) {
        long j4 = this.f2925f - (z3 ? 4294967296L : 1L);
        this.f2925f = j4;
        if (j4 <= 0 && this.f2926g) {
            shutdown();
        }
    }

    public final void W(E e4) {
        p067r2.j jVar = this.f2927h;
        if (jVar == null) {
            jVar = new p067r2.j();
            this.f2927h = jVar;
        }
        jVar.addLast(e4);
    }

    public abstract Thread X();

    public final void Y(boolean z3) {
        this.f2925f = (z3 ? 4294967296L : 1L) + this.f2925f;
        if (z3) {
            return;
        }
        this.f2926g = true;
    }

    public final boolean Z() {
        return this.f2925f >= 4294967296L;
    }

    public abstract long a0();

    public final boolean b0() {
        p067r2.j jVar = this.f2927h;
        if (jVar == null) {
            return false;
        }
        E e4 = (E) (jVar.isEmpty() ? null : jVar.removeFirst());
        if (e4 == null) {
            return false;
        }
        e4.run();
        return true;
    }

    public void c0(long j4, J j5) {
        RunnableC0181z.f3011m.h0(j4, j5);
    }

    public abstract void shutdown();
}
