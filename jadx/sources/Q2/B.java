package Q2;

/* JADX INFO: loaded from: classes.dex */
public class B extends AbstractC0157a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f2911g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ B(p079u2.i iVar, boolean z3, int i4) {
        super(iVar, z3);
        this.f2911g = i4;
    }

    @Override // Q2.f0
    public boolean L(Throwable th) {
        switch (this.f2911g) {
            case 1:
                AbstractC0180y.l(th, this.f2940f);
                return true;
            default:
                return super.L(th);
        }
    }
}
