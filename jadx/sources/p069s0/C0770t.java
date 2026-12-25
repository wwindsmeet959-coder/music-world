package p069s0;

import D2.f;
import P0.a;
import V.p;
import p077u0.InterfaceC0823w;

/* JADX INFO: renamed from: s0.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0770t extends p implements InterfaceC0823w {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public f f10671q;

    @Override // p077u0.InterfaceC0823w
    public final I e(J j4, G g4, long j5) {
        return (I) this.f10671q.b(j4, g4, new a(j5));
    }

    public final String toString() {
        return "LayoutModifierImpl(measureBlock=" + this.f10671q + ')';
    }
}
