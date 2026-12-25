package p084w;

import D2.a;
import E2.j;
import E2.k;
import E2.m;
import p077u0.Z;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e extends j implements a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ i f12183l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Z f12184m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ m f12185n;

    /* JADX DEBUG: Multi-variable search result rejected for r9v0, resolved type: D2.a */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public e(i iVar, Z z3, a aVar) {
        super(0, k.class, "localRect", "bringChildIntoView$localRect(Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;Landroidx/compose/ui/layout/LayoutCoordinates;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/geometry/Rect;", 0);
        this.f12183l = iVar;
        this.f12184m = z3;
        this.f12185n = (m) aVar;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [D2.a, E2.m] */
    @Override // D2.a
    public final Object a() {
        ?? r0 = this.f12185n;
        return i.I0(this.f12183l, this.f12184m, r0);
    }
}
