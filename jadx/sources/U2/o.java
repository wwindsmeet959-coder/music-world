package U2;

import Q2.AbstractC0180y;
import T2.InterfaceC0192f;
import T2.InterfaceC0193g;

/* JADX INFO: loaded from: classes.dex */
public final class o extends i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final w2.i f3640h;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: D2.f */
    /* JADX WARN: Multi-variable type inference failed */
    public o(D2.f fVar, InterfaceC0192f interfaceC0192f, p079u2.i iVar, int i4, S2.a aVar) {
        super(i4, aVar, interfaceC0192f, iVar);
        this.f3640h = (w2.i) fVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [D2.f, w2.i] */
    @Override // U2.g
    public final g b(p079u2.i iVar, int i4, S2.a aVar) {
        return new o(this.f3640h, this.f3621g, iVar, i4, aVar);
    }

    @Override // U2.i
    public final Object d(InterfaceC0193g interfaceC0193g, p079u2.d dVar) {
        Object objE = AbstractC0180y.e(new n(this, interfaceC0193g, null), dVar);
        return objE == p083v2.a.f12117d ? objE : p064q2.y.f10150a;
    }
}
