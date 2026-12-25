package A;

/* JADX INFO: renamed from: A.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0008e extends E2.j implements D2.c {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C f73l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0008e(C c4) {
        super(1, E2.k.class, "localToScreen", "startInput$localToScreen(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;[F)V", 0);
        this.f73l = c4;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        float[] fArr = ((p009c0.D) obj).f7200a;
        p069s0.r rVar = (p069s0.r) this.f73l.f9t.getValue();
        if (rVar != null) {
            if (!rVar.U()) {
                rVar = null;
            }
            if (rVar != null) {
                rVar.V(fArr);
            }
        }
        return p064q2.y.f10150a;
    }
}
