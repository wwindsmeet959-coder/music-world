package G;

import p009c0.C0518u;
import p057p.InterfaceC0679e0;
import p077u0.InterfaceC0814m;

/* JADX INFO: loaded from: classes.dex */
public final class C implements InterfaceC0679e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f1051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f1053c;

    public C(boolean z3, float f4, long j4) {
        this.f1051a = z3;
        this.f1052b = f4;
        this.f1053c = j4;
    }

    @Override // p057p.InterfaceC0679e0
    public final InterfaceC0814m b(p068s.i iVar) {
        A.G g4 = new A.G(3, this);
        return new C0076l(iVar, this.f1051a, this.f1052b, g4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C)) {
            return false;
        }
        C c4 = (C) obj;
        if (this.f1051a == c4.f1051a && P0.e.a(this.f1052b, c4.f1052b) && E2.l.a(null, null)) {
            return C0518u.d(this.f1053c, c4.f1053c);
        }
        return false;
    }

    public final int hashCode() {
        int iA = p046m0.a.a(this.f1052b, Boolean.hashCode(this.f1051a) * 31, 961);
        int i4 = C0518u.f7300i;
        return Long.hashCode(this.f1053c) + iA;
    }
}
